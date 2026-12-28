package main.java.utils.math;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.java.utils.math.PerlinNoise.GPT_Generated;

public class Noise {
	public static BufferedImage createNoiseImage(float width, float height, float offsetX, float offsetY) {
		return createNoiseImage(width, height, offsetX, offsetY, null);
	}

	/**
	 * Like {@link #createNoiseImage(float, float, float, float)}, but with a fixed value range so
	 * that neighbouring images (e.g. a terrain that follows the player) share one height scale.
	 *
	 * @param range {min, max} noise values mapped to 0..255; NaN entries are filled from this
	 *              image's own min/max on first use. Values outside the range are clamped.
	 *              Null normalizes every image to its own min/max.
	 */
	public static BufferedImage createNoiseImage(float width, float height, float offsetX, float offsetY, double[] range) {
		final int WIDTH = (int)width, HEIGHT = (int)height;

		double[] data = new double[WIDTH * HEIGHT];
		int count = 0;

		for (int y = 0; y < HEIGHT; y++) {
			for (int x = 0; x < WIDTH; x++) {
				data[count++] = GPT_Generated.perlinNoise2D(8.0 * (x+offsetX) / WIDTH, 8.0 * (y+offsetY) / HEIGHT);
			}
		}

		double minValue = data[0], maxValue = data[0];
		for (int i = 0; i < data.length; i++) {
			minValue = Math.min(data[i], minValue);
			maxValue = Math.max(data[i], maxValue);
		}

		if (range != null) {
			if (Double.isNaN(range[0]) || Double.isNaN(range[1])) {
				range[0] = minValue;
				range[1] = maxValue;
			}
			minValue = range[0];
			maxValue = range[1];
		}

		int[] pixelData = new int[WIDTH * HEIGHT];
		for (int i = 0; i < data.length; i++) {
			int value = (int) (255 * (data[i] - minValue) / (maxValue - minValue));
			pixelData[i] = Math.max(0, Math.min(255, value));
		}

		BufferedImage img = new BufferedImage(WIDTH, HEIGHT, BufferedImage.TYPE_BYTE_GRAY);
		img.getRaster().setPixels(0, 0, WIDTH, HEIGHT, pixelData);
		
		return img;
	}

	public static void main(String[] args) {
		for (int i = 0; i < 20; i++) {

			BufferedImage img = Noise.createNoiseImage(200, 200, i, 0);
			try {
				ImageIO.write(img, "PNG", new File("imageOutputs/testImage" + i + ".png"));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
	}

}
