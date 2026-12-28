package main.java.model.animation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.lwjgl.PointerBuffer;
import org.lwjgl.assimp.AIAnimation;
import org.lwjgl.assimp.AIBone;
import org.lwjgl.assimp.AIMatrix4x4;
import org.lwjgl.assimp.AIMesh;
import org.lwjgl.assimp.AINode;
import org.lwjgl.assimp.AINodeAnim;
import org.lwjgl.assimp.AIQuatKey;
import org.lwjgl.assimp.AIQuaternion;
import org.lwjgl.assimp.AIScene;
import org.lwjgl.assimp.AIVector3D;
import org.lwjgl.assimp.AIVectorKey;
import org.lwjgl.assimp.AIVertexWeight;

/**
 * Skeletal (skinned) animation of one mesh, read from an Assimp scene.
 * <p>
 * Everything is copied out of the native scene on construction. Each frame,
 * {@link #update(double, boolean)} computes one matrix per bone, which the
 * AssimpModel vertex shader ({@code boneMatrices}) applies to the vertices.
 * <p>
 * Assimp's bone offsets expect vertices that have already been moved by the
 * transform of the mesh's own node (relative to the scene root). The engine draws
 * the raw vertices, so each bone matrix moves a vertex into that space, poses it
 * there and moves it back: {@code meshSpace^-1 * root^-1 * bone * offset * meshSpace}.
 * In the rest pose every bone matrix is the identity, so the mesh looks exactly as
 * it does without animation, and the joints rotate around the right points.
 */
public class SkeletalAnimation {

	/** Bone influences per vertex, as the vertex shader expects (ivec4 boneIds / vec4 weights). */
	public static final int BONES_PER_VERTEX = 4;
	/** Must match MAX_BONES in shader/AssimpModel/vertex.glsl. */
	public static final int MAX_BONES = 100;

	private final Map<String, Integer> boneIndices = new HashMap<>();
	private final Matrix4f[] boneOffsets;
	private final Matrix4f[] boneMatrices;
	private final float[] boneMatrixData;

	private final int[] vertexBoneIds;
	private final float[] vertexWeights;

	private final Node root;
	/** Transform of the mesh's node relative to the scene root. */
	private final Matrix4f meshSpace;
	/** meshSpace^-1 * root^-1, see class comment. */
	private final Matrix4f toBoneSpace;

	private final Map<String, Channel> channels = new HashMap<>();
	private final double ticksPerSecond;
	private final double firstKeyTime;
	private final double lastKeyTime;

	/**
	 * @param scene     the imported scene; must contain at least one animation
	 * @param aiMesh    a mesh of that scene with bones
	 * @param animation index of the animation to play
	 */
	public SkeletalAnimation(AIScene scene, AIMesh aiMesh, int animation) {
		int boneCount = aiMesh.mNumBones();
		if (boneCount > MAX_BONES) {
			throw new IllegalArgumentException("Mesh has " + boneCount + " bones, the shader supports " + MAX_BONES);
		}

		boneOffsets = new Matrix4f[boneCount];
		boneMatrices = new Matrix4f[boneCount];
		boneMatrixData = new float[boneCount * 16];

		int vertexCount = aiMesh.mNumVertices();
		vertexBoneIds = new int[vertexCount * BONES_PER_VERTEX];
		vertexWeights = new float[vertexCount * BONES_PER_VERTEX];

		PointerBuffer bones = aiMesh.mBones();
		for (int b = 0; b < boneCount; b++) {
			AIBone bone = AIBone.create(bones.get(b));
			boneIndices.put(bone.mName().dataString(), b);
			boneOffsets[b] = toMatrix(bone.mOffsetMatrix());
			boneMatrices[b] = new Matrix4f();

			AIVertexWeight.Buffer weights = bone.mWeights();
			for (int w = 0; w < bone.mNumWeights(); w++) {
				AIVertexWeight weight = weights.get(w);
				addInfluence(weight.mVertexId(), b, weight.mWeight());
			}
		}

		root = new Node(scene.mRootNode(), null);

		Matrix4f rootInverse = new Matrix4f(root.transform).invert();
		Matrix4f meshNode = findMeshNodeTransform(scene.mRootNode(), new Matrix4f(), scene, aiMesh);
		meshSpace = meshNode == null ? new Matrix4f() : new Matrix4f(rootInverse).mul(meshNode);
		toBoneSpace = new Matrix4f(meshSpace).invert().mul(rootInverse);

		AIAnimation aiAnimation = AIAnimation.create(scene.mAnimations().get(animation));
		ticksPerSecond = aiAnimation.mTicksPerSecond() > 0 ? aiAnimation.mTicksPerSecond() : 25.0;

		double first = Double.MAX_VALUE, last = 0;
		PointerBuffer aiChannels = aiAnimation.mChannels();
		for (int c = 0; c < aiAnimation.mNumChannels(); c++) {
			Channel channel = new Channel(AINodeAnim.create(aiChannels.get(c)));
			channels.put(channel.nodeName, channel);
			first = Math.min(first, channel.firstTime());
			last = Math.max(last, channel.lastTime());
		}
		firstKeyTime = channels.isEmpty() ? 0 : first;
		lastKeyTime = channels.isEmpty() ? 0 : last;

		update(0, false);
	}

	/** Keeps the {@link #BONES_PER_VERTEX} strongest influences of a vertex. */
	private void addInfluence(int vertex, int bone, float weight) {
		int base = vertex * BONES_PER_VERTEX;
		int weakest = base;
		for (int i = base; i < base + BONES_PER_VERTEX; i++) {
			if (vertexWeights[i] == 0) {
				weakest = i;
				break;
			}
			if (vertexWeights[i] < vertexWeights[weakest]) {
				weakest = i;
			}
		}
		if (weight > vertexWeights[weakest]) {
			vertexBoneIds[weakest] = bone;
			vertexWeights[weakest] = weight;
		}
	}

	/** Global transform of the node that references this mesh, or null if none does. */
	private static Matrix4f findMeshNodeTransform(AINode node, Matrix4f parent, AIScene scene, AIMesh aiMesh) {
		Matrix4f global = new Matrix4f(parent).mul(toMatrix(node.mTransformation()));
		for (int i = 0; i < node.mNumMeshes(); i++) {
			if (scene.mMeshes().get(node.mMeshes().get(i)) == aiMesh.address()) {
				return global;
			}
		}
		PointerBuffer children = node.mChildren();
		for (int i = 0; i < node.mNumChildren(); i++) {
			Matrix4f found = findMeshNodeTransform(AINode.create(children.get(i)), global, scene, aiMesh);
			if (found != null) {
				return found;
			}
		}
		return null;
	}

	/**
	 * Computes the bone matrices.
	 *
	 * @param seconds time since the animation started
	 * @param animate true to pose the skeleton from the animation; false for the rest pose
	 */
	public void update(double seconds, boolean animate) {
		double time = firstKeyTime;
		double length = lastKeyTime - firstKeyTime;
		if (animate && length > 0) {
			time = firstKeyTime + (seconds * ticksPerSecond) % length;
		}
		updateNode(root, new Matrix4f(), time, animate);

		for (int b = 0; b < boneMatrices.length; b++) {
			boneMatrices[b].get(boneMatrixData, b * 16);
		}
	}

	private void updateNode(Node node, Matrix4f parentTransform, double time, boolean animate) {
		Channel channel = animate ? channels.get(node.name) : null;
		Matrix4f local = channel != null ? channel.transformAt(time) : node.transform;
		Matrix4f global = new Matrix4f(parentTransform).mul(local);

		Integer bone = boneIndices.get(node.name);
		if (bone != null) {
			boneMatrices[bone].set(toBoneSpace).mul(global).mul(boneOffsets[bone]).mul(meshSpace);
		}
		for (Node child : node.children) {
			updateNode(child, global, time, animate);
		}
	}

	/** Column-major bone matrices, ready for glUniformMatrix4fv. */
	public float[] getBoneMatrixData() {
		return boneMatrixData;
	}

	public int[] getVertexBoneIds() {
		return vertexBoneIds;
	}

	public float[] getVertexWeights() {
		return vertexWeights;
	}

	/** Assimp matrices are row-major, JOML's constructor takes columns. */
	private static Matrix4f toMatrix(AIMatrix4x4 m) {
		return new Matrix4f(
				m.a1(), m.b1(), m.c1(), m.d1(),
				m.a2(), m.b2(), m.c2(), m.d2(),
				m.a3(), m.b3(), m.c3(), m.d3(),
				m.a4(), m.b4(), m.c4(), m.d4());
	}

	private static final class Node {
		final String name;
		final Matrix4f transform;
		final List<Node> children = new ArrayList<>();

		Node(AINode aiNode, Node parent) {
			name = aiNode.mName().dataString();
			transform = toMatrix(aiNode.mTransformation());
			PointerBuffer aiChildren = aiNode.mChildren();
			for (int i = 0; i < aiNode.mNumChildren(); i++) {
				children.add(new Node(AINode.create(aiChildren.get(i)), this));
			}
		}
	}

	/** Keyframes of one node. */
	private static final class Channel {
		final String nodeName;
		final double[] positionTimes, rotationTimes, scalingTimes;
		final Vector3f[] positions, scalings;
		final Quaternionf[] rotations;

		Channel(AINodeAnim aiChannel) {
			nodeName = aiChannel.mNodeName().dataString();

			AIVectorKey.Buffer posKeys = aiChannel.mPositionKeys();
			positionTimes = new double[aiChannel.mNumPositionKeys()];
			positions = new Vector3f[positionTimes.length];
			for (int i = 0; i < positionTimes.length; i++) {
				AIVectorKey key = posKeys.get(i);
				positionTimes[i] = key.mTime();
				positions[i] = toVector(key.mValue());
			}

			AIQuatKey.Buffer rotKeys = aiChannel.mRotationKeys();
			rotationTimes = new double[aiChannel.mNumRotationKeys()];
			rotations = new Quaternionf[rotationTimes.length];
			for (int i = 0; i < rotationTimes.length; i++) {
				AIQuatKey key = rotKeys.get(i);
				rotationTimes[i] = key.mTime();
				AIQuaternion q = key.mValue();
				rotations[i] = new Quaternionf(q.x(), q.y(), q.z(), q.w());
			}

			AIVectorKey.Buffer scaleKeys = aiChannel.mScalingKeys();
			scalingTimes = new double[aiChannel.mNumScalingKeys()];
			scalings = new Vector3f[scalingTimes.length];
			for (int i = 0; i < scalingTimes.length; i++) {
				AIVectorKey key = scaleKeys.get(i);
				scalingTimes[i] = key.mTime();
				scalings[i] = toVector(key.mValue());
			}
		}

		double firstTime() {
			return Math.min(first(positionTimes), Math.min(first(rotationTimes), first(scalingTimes)));
		}

		double lastTime() {
			return Math.max(last(positionTimes), Math.max(last(rotationTimes), last(scalingTimes)));
		}

		Matrix4f transformAt(double time) {
			Vector3f position = interpolate(positionTimes, positions, time);
			Vector3f scaling = interpolate(scalingTimes, scalings, time);

			Quaternionf rotation;
			int i = keyBefore(rotationTimes, time);
			if (i < 0) {
				rotation = new Quaternionf();
			} else if (i == rotationTimes.length - 1) {
				rotation = new Quaternionf(rotations[i]);
			} else {
				float f = factor(rotationTimes, i, time);
				rotation = new Quaternionf(rotations[i]).slerp(rotations[i + 1], f).normalize();
			}

			return new Matrix4f().translationRotateScale(position, rotation, scaling);
		}

		private static Vector3f interpolate(double[] times, Vector3f[] values, double time) {
			int i = keyBefore(times, time);
			if (i < 0) {
				return times.length == 0 ? new Vector3f() : new Vector3f(values[0]);
			}
			if (i == times.length - 1) {
				return new Vector3f(values[i]);
			}
			return new Vector3f(values[i]).lerp(values[i + 1], factor(times, i, time));
		}

		/** Index of the last key at or before time; the first key if time is earlier; -1 if there are no keys. */
		private static int keyBefore(double[] times, double time) {
			if (times.length == 0) {
				return -1;
			}
			for (int i = times.length - 1; i >= 0; i--) {
				if (times[i] <= time) {
					return i;
				}
			}
			return 0;
		}

		private static float factor(double[] times, int i, double time) {
			double span = times[i + 1] - times[i];
			return span <= 0 ? 0 : (float) Math.max(0, Math.min(1, (time - times[i]) / span));
		}

		private static Vector3f toVector(AIVector3D v) {
			return new Vector3f(v.x(), v.y(), v.z());
		}

		private static double first(double[] t) {
			return t.length == 0 ? Double.MAX_VALUE : t[0];
		}

		private static double last(double[] t) {
			return t.length == 0 ? 0 : t[t.length - 1];
		}
	}
}
