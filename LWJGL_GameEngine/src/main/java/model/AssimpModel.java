package main.java.model;

import static org.lwjgl.opengl.GL11.GL_TEXTURE_2D;
import static org.lwjgl.opengl.GL11.GL_TRIANGLES;
import static org.lwjgl.opengl.GL11.GL_UNSIGNED_INT;
import static org.lwjgl.opengl.GL11.glBindTexture;
import static org.lwjgl.opengl.GL11.glDrawElements;
import static org.lwjgl.opengl.GL13.GL_TEXTURE0;
import static org.lwjgl.opengl.GL13.glActiveTexture;
import static org.lwjgl.opengl.GL20.glUniform1i;
import static org.lwjgl.opengl.GL20.glUniform3fv;
import static org.lwjgl.opengl.GL20.glUniform4fv;
import static org.lwjgl.opengl.GL20.glUniformMatrix4fv;
import static org.lwjgl.opengl.GL20.glUseProgram;
import static org.lwjgl.opengl.GL30.glBindVertexArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.joml.FrustumIntersection;
import org.joml.Matrix4f;
import org.lwjgl.PointerBuffer;
import org.lwjgl.assimp.AIMesh;
import org.lwjgl.assimp.AINode;
import org.lwjgl.assimp.AIScene;

import glm.mat._4.Mat4;
import glm.vec._3.Vec3;
import glm.vec._4.Vec4;
import main.java.data.Material;
import main.java.gui.Engine_Main;
import main.java.model.animation.SkeletalAnimation;
import main.java.model.objects.Mesh;
import main.java.render.Renderer;
import main.java.render.passes.framebuffers.IFramebuffer;
import main.java.render.renderobject.IRenderObject;
import main.java.shader.ShaderProgram;
import main.java.utils.model.ModelUtils;

public abstract class AssimpModel implements IRenderObject {

	private AIScene scene;
	private List<Mesh> meshes;

	protected boolean init;
	protected boolean render = true;

	private ShaderProgram program;
	protected Map<String, Integer> uniforms = new HashMap<>();

	protected Mat4[] modelMatrices = new Mat4[] { new Mat4(1.0f) };
	private Map<Mesh, Mat4[]> meshMatrices = new HashMap<>();

	protected Mat4 modelMatrix;
	
	protected Material material;

	protected float[] minmax = new float[6];
	protected float[] startMinmax = new float[6];

	/** Whether skinned meshes play their animation (true) or show the rest pose (false). */
	protected boolean animate = true;
	private final long animationStart = System.nanoTime();

	/** Per mesh instance (mesh * instances + instance): inside the camera frustum this frame. */
	private boolean[] visible;
	private final FrustumIntersection frustum = new FrustumIntersection();
	private final Matrix4f cullingMatrix = new Matrix4f();
	private final Matrix4f cullingModel = new Matrix4f();

	public AssimpModel(AIScene scene, Mat4[] matrices) {
		if (scene == null) {
			System.err.println("Failed to load: " + this);
			return;
		}

		this.scene = scene;

		minmax[0] = Float.MAX_VALUE;
		minmax[1] = -Float.MAX_VALUE;
		minmax[2] = Float.MAX_VALUE;
		minmax[3] = -Float.MAX_VALUE;
		minmax[4] = Float.MAX_VALUE;
		minmax[5] = -Float.MAX_VALUE;

		this.modelMatrices = matrices;
	}

	public AssimpModel(AIScene scene) {
		this(scene, new Mat4[] { new Mat4(1.0f) });
		this.modelMatrix = modelMatrices[0];
	}

	@Override
	public void init() {

		loadMeshes();
		loadMaterials();

		initShader();

		afterInit();

		init = true;
	}

	private void loadMeshes() {
		int meshCount = scene.mNumMeshes();

		PointerBuffer aiMeshes = scene.mMeshes();

		AINode root = scene.mRootNode();
		
		meshes = new ArrayList<>();
		for (int i = 0; i < meshCount; ++i) {
			AIMesh aiMesh = AIMesh.create(aiMeshes.get(i));

			AINode parent = ModelUtils.getMeshParentNode(root, aiMesh, 0);
			Mat4 meshMatrix = new Mat4(1.0f);
			if(parent != null) {
				meshMatrix = ModelUtils.assimpMatrixToMat4(parent.mTransformation());
			}
			Mesh mesh = new Mesh(this, aiMesh, meshMatrix);
			meshes.add(mesh);
		}

		updateMeshMatrices();
	}
	
	protected void updateMeshMatrices() {
		if(meshes == null) {
			return;
		}
		for (Mesh mesh : meshes) {
			Mat4[] tempMeshMatrices = new Mat4[modelMatrices.length];
			for(int j = 0; j < modelMatrices.length; j++) {
				tempMeshMatrices[j] = new Mat4(mesh.getModelMatrix()).mul(modelMatrices[j]);
			}
			meshMatrices.put(mesh, tempMeshMatrices);
		}
	}

	private void loadMaterials() {
	}

	private void initShader() {
		program = new ShaderProgram("AssimpModel");
		ModelUtils.createUniform(program, uniforms, "modelMatrix");
		ModelUtils.createUniform(program, uniforms, "viewMatrix");
		ModelUtils.createUniform(program, uniforms, "projectionMatrix");
		ModelUtils.createUniform(program, uniforms, "cameraPos");
		ModelUtils.createUniform(program, uniforms, "selected");

		ModelUtils.createUniform(program, uniforms, "selected");

		ModelUtils.createUniform(program, uniforms, "bufferID");

		ModelUtils.createUniform(program, uniforms, "colorID");

		ModelUtils.createUniform(program, uniforms, "useBones");
		ModelUtils.createUniform(program, uniforms, "boneMatrices");
	}

	/** Uploads the mesh's current bone matrices, or turns skinning off for meshes without a skeleton. */
	private void uploadSkeleton(Mesh mesh) {
		SkeletalAnimation skeleton = mesh.getSkeleton();
		if (skeleton == null) {
			glUniform1i(uniforms.get("useBones"), 0);
			return;
		}
		glUniform1i(uniforms.get("useBones"), 1);
		glUniformMatrix4fv(uniforms.get("boneMatrices"), false, skeleton.getBoneMatrixData());
	}

	public AIScene getScene() {
		return scene;
	}

	/** Camera uniforms are the same for every mesh, so they are uploaded once per model and frame. */
	private void uploadCameraMatrices(float[] view, float[] projection) {
		glUniformMatrix4fv(uniforms.get("viewMatrix"), false, view);
		glUniformMatrix4fv(uniforms.get("projectionMatrix"), false, projection);
		glUniform4fv(uniforms.get("cameraPos"), new Vec4(Renderer.camera.getCameraPosition(), 1.0f).toFA_());
	}

	protected void uploadLighting() {

		Engine_Main.lightManager.update(program, uniforms);
		Engine_Main.lightManager.uploadData(program, uniforms);

	}

	protected abstract void afterInit();

	protected abstract void renderProcessBegin();

	protected abstract void renderProcessEnd();

	@Override
	public void render() {
		if (!init) {
			init();
		}
		if (!init) {
			return;
		}

		if (!render) {
			return;
		}
		float[] view = Renderer.camera.getView().toFa_();
		float[] projection = Renderer.camera.getProjectionMatrix().toFa_();

		glUseProgram(program.getProgramID());
		if (material != null) {
			glActiveTexture(GL_TEXTURE0 + 0);
			glBindTexture(GL_TEXTURE_2D, material.getTexture());
		}
		uploadCameraMatrices(view, projection);
		uploadLighting();

		updateVisibility(view, projection);

		double seconds = (System.nanoTime() - animationStart) / 1e9;
		for (Mesh mesh : meshes) {
			if (mesh.getSkeleton() != null) {
				mesh.getSkeleton().update(seconds, animate);
			}
		}

		// Each pass binds its framebuffer once for all meshes: switching per mesh is very slow,
		// especially on macOS where every switch can start a new Metal render pass.
		if (Renderer.objectPickBuffer.isPickPending()) {
			glUniform1i(uniforms.get("bufferID"), IFramebuffer.objectPickBufferID);
			Renderer.objectPickBuffer.bindFbo();
			drawMeshes(true);
			Renderer.objectPickBuffer.unbindFbo();
		}

		glUniform1i(uniforms.get("bufferID"), IFramebuffer.framebufferID);
		renderProcessBegin();
		Renderer.framebuffer.bindFbo();
		drawMeshes(false);
		Renderer.framebuffer.unbindFbo();
		renderProcessEnd();

		glUseProgram(0);

		for (Mesh mesh : meshes) {
			if (Renderer.showBoundingBoxes || mesh.isSelected()) {
				mesh.getBoundingBox().render();
			}
		}
	}

	/** Draws every visible mesh instance into the currently bound framebuffer. */
	private void drawMeshes(boolean pickPass) {
		int instances = modelMatrices.length;
		for (int m = 0; m < meshes.size(); m++) {
			Mesh mesh = meshes.get(m);
			if (!anyVisible(m * instances, instances)) {
				continue;
			}
			glBindVertexArray(mesh.vao);
			uploadSkeleton(mesh);
			if (pickPass) {
				glUniform3fv(uniforms.get("colorID"),
						new Vec3(ModelUtils.getObjectIdAsColor(mesh.getId())).div(255f).toFa_());
			} else {
				glUniform1i(uniforms.get("selected"), mesh.isSelected() ? 1 : 0);
			}
			Mat4[] matrices = meshMatrices.get(mesh);
			for (int i = 0; i < instances; i++) {
				if (visible[m * instances + i]) {
					glUniformMatrix4fv(uniforms.get("modelMatrix"), false, matrices[i].toFa_());
					glDrawElements(GL_TRIANGLES, mesh.elements, GL_UNSIGNED_INT, 0);
				}
			}
		}
		glBindVertexArray(0);
	}

	/**
	 * Frustum culling: marks each mesh instance whose bounding box is inside the camera's view.
	 * Skinned meshes are always drawn, since animation can move them outside their rest-pose bounds.
	 */
	private void updateVisibility(float[] view, float[] projection) {
		int instances = modelMatrices.length;
		if (visible == null || visible.length != meshes.size() * instances) {
			visible = new boolean[meshes.size() * instances];
		}
		Matrix4f projView = new Matrix4f().set(projection).mul(new Matrix4f().set(view));
		for (int m = 0; m < meshes.size(); m++) {
			Mesh mesh = meshes.get(m);
			Mat4[] matrices = meshMatrices.get(mesh);
			for (int i = 0; i < instances; i++) {
				if (mesh.getSkeleton() != null || mesh.getLocalMin() == null) {
					visible[m * instances + i] = true;
					continue;
				}
				cullingMatrix.set(projView).mul(cullingModel.set(matrices[i].toFa_()));
				frustum.set(cullingMatrix, false);
				visible[m * instances + i] = frustum.testAab(mesh.getLocalMin(), mesh.getLocalMax());
			}
		}
	}

	private boolean anyVisible(int from, int count) {
		for (int i = from; i < from + count; i++) {
			if (visible[i]) {
				return true;
			}
		}
		return false;
	}

	protected void scale(float scale) {
		for (int i = 0; i < modelMatrices.length; i++) {
			modelMatrices[i] = modelMatrices[i].scale(scale);
		}

		for (int i = 0; i < startMinmax.length; i++) {
			startMinmax[i] *= scale;
		}
	}

	public void clicked(Mesh mesh) {
	}

	@Override
	public void dispose() {
		scene = null;
		meshes = null;
	}
	
}
