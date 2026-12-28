package main.java.utils.constants;

public class Constants {
	/** Turn per frame while the mouse moves sideways (fixed step, not scaled by mouse distance). */
	public static final double PLAYER_ROTATION_SPEED = Math.toRadians(3.0d);
	public static final float PLAYER_WALKING_SPEED = 0.4f;
	/** Look up/down step per frame while the mouse moves vertically. */
	public static final float POV_CAM_VERTICAL_SPEED = 3.0f;
}
