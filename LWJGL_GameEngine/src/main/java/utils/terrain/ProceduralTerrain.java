package main.java.utils.terrain;

import java.awt.image.BufferedImage;
import java.nio.ByteBuffer;

import main.java.utils.ImageUtils;
import main.java.utils.math.Noise;

public class ProceduralTerrain {

	private BufferedImage heightMap;
	private int size;
	private float density;
	private int heightMapID = -1;
	private final double[] noiseRange = { Double.NaN, Double.NaN };
	private ByteBuffer uploadBuffer;
	
	public ProceduralTerrain(int size, float density) {
		heightMap = new BufferedImage(size, size, BufferedImage.TYPE_BYTE_GRAY);
		this.size = size;
		this.density = density;
	}
	
	public void generateHeightMap(float offsetX, float offsetY) {
		// One height scale for every regeneration: re-normalizing each image to its own
		// min/max made the whole terrain shift up and down while walking.
		heightMap = Noise.createNoiseImage(size/density, size/density, offsetX, offsetY, noiseRange);
		if(heightMapID == -1) {
			heightMapID = ImageUtils.createTextureFromImage(heightMap);
		}
	}

	public int getHeightMapID() {
		uploadBuffer = ImageUtils.updateGrayTexture(heightMapID, heightMap, uploadBuffer);
		return heightMapID;
	}
	
	public BufferedImage getHeightMap() {
		return heightMap;
	}

}
