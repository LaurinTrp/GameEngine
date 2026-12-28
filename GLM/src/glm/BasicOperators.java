
package glm;

import glm.vec._2.Vec2;
import glm.vec._2.b.Vec2b;
import glm.vec._2.d.Vec2d;
import glm.vec._2.i.Vec2i;
import glm.vec._2.l.Vec2l;
import glm.vec._2.s.Vec2s;
import glm.vec._3.Vec3;
import glm.vec._3.b.Vec3b;
import glm.vec._3.d.Vec3d;
import glm.vec._3.i.Vec3i;
import glm.vec._3.l.Vec3l;
import glm.vec._3.s.Vec3s;
import glm.vec._4.Vec4;
import glm.vec._4.b.Vec4b;
import glm.vec._4.d.Vec4d;
import glm.vec._4.i.Vec4i;
import glm.vec._4.l.Vec4l;
import glm.vec._4.s.Vec4s;

/**
 *
 * @author GBarbieri
 */
abstract class BasicOperators extends SpecialOperators {

    public static Vec2 add_(Vec2 a, float b) {
        return add(new Vec2(), a, b, b);
    }

    public static Vec2 add_(Vec2 a, Vec2 b) {
        return add(new Vec2(), a, b.x, b.y);
    }

    public static Vec2 add(Vec2 a, float b) {
        return add(a, a, b, b);
    }

    public static Vec2 add(Vec2 a, Vec2 b) {
        return add(a, a, b.x, b.y);
    }

    public static Vec2 add(Vec2 res, Vec2 a, float b) {
        return add(res, a, b, b);
    }

    public static Vec2 add(Vec2 res, Vec2 a, Vec2 b) {
        return add(res, a, b.x, b.y);
    }

    public static Vec2 add(Vec2 res, Vec2 a, float bX, float bY) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        return res;
    }
    
    public static float distance(Vec2 v1, Vec2 v2) {
        double dx = v1.x - v2.x;
        double dy = v1.y - v2.y;
        return (float) Math.sqrt(dx * dx + dy * dy);
    }

    public static Vec2b add_(Vec2b a, byte b) {
        return add(new Vec2b(), a, (int) b, b);
    }

    public static Vec2b add_(Vec2b a, int b) {
        return add(new Vec2b(), a, b, b);
    }

    public static Vec2b add_(Vec2b a, Vec2b b) {
        return add(new Vec2b(), a, (int) b.x, b.y);
    }

    public static Vec2b add(Vec2b a, byte b) {
        return add(a, a, (int) b, b);
    }

    public static Vec2b add(Vec2b a, int b) {
        return add(a, a, b, b);
    }

    public static Vec2b add(Vec2b a, Vec2b b) {
        return add(a, a, (int) b.x, b.y);
    }

    public static Vec2b add(Vec2b res, Vec2b a, byte b) {
        return add(res, a, (int) b, b);
    }

    public static Vec2b add(Vec2b res, Vec2b a, int b) {
        return add(res, a, b, b);
    }

    public static Vec2b add(Vec2b res, Vec2b a, Vec2b b) {
        return add(res, a, (int) b.x, b.y);
    }

    public static Vec2b add(Vec2b res, Vec2b a, byte bX, byte bY) {
        return add(res, a, (int) bX, bY);
    }

    public static Vec2b add(Vec2b res, Vec2b a, int bX, int bY) {
        res.x = (byte) (a.x + bX);
        res.y = (byte) (a.y + bY);
        return res;
    }

    public static Vec2d add_(Vec2d a, double b) {
        return add(new Vec2d(), a, b, b);
    }

    public static Vec2d add_(Vec2d a, Vec2d b) {
        return add(new Vec2d(), a, b.x, b.y);
    }

    public static Vec2d add(Vec2d a, double b) {
        return add(a, a, b, b);
    }

    public static Vec2d add(Vec2d a, Vec2d b) {
        return add(a, a, b.x, b.y);
    }

    public static Vec2d add(Vec2d res, Vec2d a, double b) {
        return add(res, a, b, b);
    }

    public static Vec2d add(Vec2d res, Vec2d a, Vec2d b) {
        return add(res, a, b.x, b.y);
    }

    public static Vec2d add(Vec2d res, Vec2d a, double bX, double bY) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        return res;
    }

    public static Vec2i add_(Vec2i a, int b) {
        return add(new Vec2i(), a, b, b);
    }

    public static Vec2i add_(Vec2i a, Vec2i b) {
        return add(new Vec2i(), a, b.x, b.y);
    }

    public static Vec2i add(Vec2i a, int b) {
        return add(a, a, b, b);
    }

    public static Vec2i add(Vec2i a, Vec2i b) {
        return add(a, a, b.x, b.y);
    }

    public static Vec2i add(Vec2i res, Vec2i a, int b) {
        return add(res, a, b, b);
    }

    public static Vec2i add(Vec2i res, Vec2i a, Vec2i b) {
        return add(res, a, b.x, b.y);
    }

    public static Vec2i add(Vec2i res, Vec2i a, int bX, int bY) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        return res;
    }

    public static Vec2l add_(Vec2l a, long b) {
        return add(new Vec2l(), a, b, b);
    }

    public static Vec2l add_(Vec2l a, Vec2l b) {
        return add(new Vec2l(), a, b.x, b.y);
    }

    public static Vec2l add(Vec2l a, long b) {
        return add(a, a, b, b);
    }

    public static Vec2l add(Vec2l a, Vec2l b) {
        return add(a, a, b.x, b.y);
    }

    public static Vec2l add(Vec2l res, Vec2l a, long b) {
        return add(res, a, b, b);
    }

    public static Vec2l add(Vec2l res, Vec2l a, Vec2l b) {
        return add(res, a, b.x, b.y);
    }

    public static Vec2l add(Vec2l res, Vec2l a, long bX, long bY) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        return res;
    }

    public static Vec2s add_(Vec2s a, short b) {
        return add(new Vec2s(), a, (int) b, b);
    }

    public static Vec2s add_(Vec2s a, int b) {
        return add(new Vec2s(), a, b, b);
    }

    public static Vec2s add_(Vec2s a, Vec2s b) {
        return add(new Vec2s(), a, (int) b.x, b.y);
    }

    public static Vec2s add(Vec2s a, short b) {
        return add(a, a, (int) b, b);
    }

    public static Vec2s add(Vec2s a, int b) {
        return add(a, a, b, b);
    }

    public static Vec2s add(Vec2s a, Vec2s b) {
        return add(a, a, (int) b.x, b.y);
    }

    public static Vec2s add(Vec2s res, Vec2s a, short b) {
        return add(res, a, (int) b, b);
    }

    public static Vec2s add(Vec2s res, Vec2s a, int b) {
        return add(res, a, b, b);
    }

    public static Vec2s add(Vec2s res, Vec2s a, Vec2s b) {
        return add(res, a, (int) b.x, b.y);
    }

    public static Vec2s add(Vec2s res, Vec2s a, short bX, short bY) {
        return add(res, a, (int) bX, bY);
    }

    public static Vec2s add(Vec2s res, Vec2s a, int bX, int bY) {
        res.x = (short) (a.x + bX);
        res.y = (short) (a.y + bY);
        return res;
    }

    public static Vec3 add_(Vec3 a, float b) {
        return add(new Vec3(), a, b, b, b);
    }

    public static Vec3 add_(Vec3 a, Vec3 b) {
        return add(new Vec3(), a, b.x, b.y, b.z);
    }

    public static Vec3 add(Vec3 a, float b) {
        return add(a, a, b, b, b);
    }

    public static Vec3 add(Vec3 a, Vec3 b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3 add(Vec3 res, Vec3 a, float b) {
        return add(res, a, b, b, b);
    }

    public static Vec3 add(Vec3 res, Vec3 a, Vec3 b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3 add(Vec3 res, Vec3 a, float bX, float bY, float bZ) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        return res;
    }

    public static Vec3b add_(Vec3b a, byte b) {
        return add(new Vec3b(), a, b, b, b);
    }

    public static Vec3b add_(Vec3b a, int b) {
        return add(new Vec3b(), a, b, b, b);
    }

    public static Vec3b add_(Vec3b a, Vec3b b) {
        return add(new Vec3b(), a, b.x, b.y, b.z);
    }

    public static Vec3b add(Vec3b a, byte b) {
        return add(a, a, b, b, b);
    }

    public static Vec3b add(Vec3b a, int b) {
        return add(a, a, b, b, b);
    }

    public static Vec3b add(Vec3b a, Vec3b b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3b add(Vec3b res, Vec3b a, byte b) {
        return add(res, a, b, b, b);
    }

    public static Vec3b add(Vec3b res, Vec3b a, int b) {
        return add(res, a, b, b, b);
    }

    public static Vec3b add(Vec3b res, Vec3b a, Vec3b b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3b add(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
        return add(res, a, (int) bX, bY, bZ);
    }

    public static Vec3b add(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
        res.x = (byte) (a.x + bX);
        res.y = (byte) (a.y + bY);
        res.z = (byte) (a.z + bZ);
        return res;
    }

    public static Vec3d add_(Vec3d a, double b) {
        return add(new Vec3d(), a, b, b, b);
    }

    public static Vec3d add_(Vec3d a, Vec3d b) {
        return add(new Vec3d(), a, b.x, b.y, b.z);
    }

    public static Vec3d add(Vec3d a, double b) {
        return add(a, a, b, b, b);
    }

    public static Vec3d add(Vec3d a, Vec3d b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3d add(Vec3d res, Vec3d a, double b) {
        return add(res, a, b, b, b);
    }

    public static Vec3d add(Vec3d res, Vec3d a, Vec3d b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3d add(Vec3d res, Vec3d a, double bX, double bY, double bZ) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        return res;
    }

    public static Vec3i add_(Vec3i a, int b) {
        return add(new Vec3i(), a, b, b, b);
    }

    public static Vec3i add_(Vec3i a, Vec3i b) {
        return add(new Vec3i(), a, b.x, b.y, b.z);
    }

    public static Vec3i add(Vec3i a, int b) {
        return add(a, a, b, b, b);
    }

    public static Vec3i add(Vec3i a, Vec3i b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3i add(Vec3i res, Vec3i a, int b) {
        return add(res, a, b, b, b);
    }

    public static Vec3i add(Vec3i res, Vec3i a, Vec3i b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3i add(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        return res;
    }

    public static Vec3l add_(Vec3l a, long b) {
        return add(new Vec3l(), a, b, b, b);
    }

    public static Vec3l add_(Vec3l a, Vec3l b) {
        return add(new Vec3l(), a, b.x, b.y, b.z);
    }

    public static Vec3l add(Vec3l a, long b) {
        return add(a, a, b, b, b);
    }

    public static Vec3l add(Vec3l a, Vec3l b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3l add(Vec3l res, Vec3l a, long b) {
        return add(res, a, b, b, b);
    }

    public static Vec3l add(Vec3l res, Vec3l a, Vec3l b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3l add(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        return res;
    }

    public static Vec3s add_(Vec3s a, short b) {
        return add(new Vec3s(), a, b, b, b);
    }

    public static Vec3s add_(Vec3s a, int b) {
        return add(new Vec3s(), a, b, b, b);
    }

    public static Vec3s add_(Vec3s a, Vec3s b) {
        return add(new Vec3s(), a, b.x, b.y, b.z);
    }

    public static Vec3s add(Vec3s a, short b) {
        return add(a, a, b, b, b);
    }

    public static Vec3s add(Vec3s a, int b) {
        return add(a, a, b, b, b);
    }

    public static Vec3s add(Vec3s a, Vec3s b) {
        return add(a, a, b.x, b.y, b.z);
    }

    public static Vec3s add(Vec3s res, Vec3s a, short b) {
        return add(res, a, b, b, b);
    }

    public static Vec3s add(Vec3s res, Vec3s a, int b) {
        return add(res, a, b, b, b);
    }

    public static Vec3s add(Vec3s res, Vec3s a, Vec3s b) {
        return add(res, a, b.x, b.y, b.z);
    }

    public static Vec3s add(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
        return add(res, a, (int) bX, bY, bZ);
    }

    public static Vec3s add(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
        res.x = (short) (a.x + bX);
        res.y = (short) (a.y + bY);
        res.z = (short) (a.z + bZ);
        return res;
    }

    public static Vec4 add_(Vec4 a, float b) {
        return add(new Vec4(), a, b, b, b, b);
    }

    public static Vec4 add_(Vec4 a, Vec4 b) {
        return add(new Vec4(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 add(Vec4 a, float b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4 add(Vec4 a, Vec4 b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 add(Vec4 res, Vec4 a, float b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4 add(Vec4 res, Vec4 a, Vec4 b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 add(Vec4 res, Vec4 a, float bX, float bY, float bZ, float bW) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        res.w = a.w + bW;
        return res;
    }

    public static Vec4b add_(Vec4b a, byte b) {
        return add(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b add_(Vec4b a, int b) {
        return add(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b add_(Vec4b a, Vec4b b) {
        return add(new Vec4b(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b add(Vec4b a, byte b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4b add(Vec4b a, int b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4b add(Vec4b a, Vec4b b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b add(Vec4b res, Vec4b a, byte b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4b add(Vec4b res, Vec4b a, int b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4b add(Vec4b res, Vec4b a, Vec4b b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b add(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
        return add(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4b add(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
        res.x = (byte) (a.x + bX);
        res.y = (byte) (a.y + bY);
        res.z = (byte) (a.z + bZ);
        res.w = (byte) (a.w + bW);
        return res;
    }

    public static Vec4d add_(Vec4d a, double b) {
        return add(new Vec4d(), a, b, b, b, b);
    }

    public static Vec4d add_(Vec4d a, Vec4d b) {
        return add(new Vec4d(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d add(Vec4d a, double b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4d add(Vec4d a, Vec4d b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d add(Vec4d res, Vec4d a, double b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4d add(Vec4d res, Vec4d a, Vec4d b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d add(Vec4d res, Vec4d a, double bX, double bY, double bZ, double bW) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        res.w = a.w + bW;
        return res;
    }

    public static Vec4i add_(Vec4i a, int b) {
        return add(new Vec4i(), a, b, b, b, b);
    }

    public static Vec4i add_(Vec4i a, Vec4i b) {
        return add(new Vec4i(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i add(Vec4i a, int b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4i add(Vec4i a, Vec4i b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i add(Vec4i res, Vec4i a, int b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4i add(Vec4i res, Vec4i a, Vec4i b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i add(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        res.w = a.w + bW;
        return res;
    }

    public static Vec4l add_(Vec4l a, long b) {
        return add(new Vec4l(), a, b, b, b, b);
    }

    public static Vec4l add_(Vec4l a, Vec4l b) {
        return add(new Vec4l(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l add(Vec4l a, long b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4l add(Vec4l a, Vec4l b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l add(Vec4l res, Vec4l a, long b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4l add(Vec4l res, Vec4l a, Vec4l b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l add(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
        res.x = a.x + bX;
        res.y = a.y + bY;
        res.z = a.z + bZ;
        res.w = a.w + bW;
        return res;
    }

    public static Vec4s add_(Vec4s a, short b) {
        return add(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s add_(Vec4s a, int b) {
        return add(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s add_(Vec4s a, Vec4s b) {
        return add(new Vec4s(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s add(Vec4s a, short b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4s add(Vec4s a, int b) {
        return add(a, a, b, b, b, b);
    }

    public static Vec4s add(Vec4s a, Vec4s b) {
        return add(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s add(Vec4s res, Vec4s a, short b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4s add(Vec4s res, Vec4s a, int b) {
        return add(res, a, b, b, b, b);
    }

    public static Vec4s add(Vec4s res, Vec4s a, Vec4s b) {
        return add(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s add(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
        return add(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4s add(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
        res.x = (short) (a.x + bX);
        res.y = (short) (a.y + bY);
        res.z = (short) (a.z + bZ);
        res.w = (short) (a.w + bW);
        return res;
    }

    public static Vec2 sub_(Vec2 a, float b) {
        return sub(new Vec2(), a, b, b);
    }

    public static Vec2 sub_(Vec2 a, Vec2 b) {
        return sub(new Vec2(), a, b.x, b.y);
    }

    public static Vec2 sub(Vec2 a, float b) {
        return sub(a, a, b, b);
    }

    public static Vec2 sub(Vec2 a, Vec2 b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2 sub(Vec2 res, Vec2 a, float b) {
        return sub(res, a, b, b);
    }

    public static Vec2 sub(Vec2 res, Vec2 a, Vec2 b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2 sub(Vec2 res, Vec2 a, float bX, float bY) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        return res;
    }

    public static Vec2b sub_(Vec2b a, byte b) {
        return sub(new Vec2b(), a, b, b);
    }

    public static Vec2b sub_(Vec2b a, int b) {
        return sub(new Vec2b(), a, b, b);
    }

    public static Vec2b sub_(Vec2b a, Vec2b b) {
        return sub(new Vec2b(), a, b.x, b.y);
    }

    public static Vec2b sub(Vec2b a, byte b) {
        return sub(a, a, b, b);
    }

    public static Vec2b sub(Vec2b a, int b) {
        return sub(a, a, b, b);
    }

    public static Vec2b sub(Vec2b a, Vec2b b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2b sub(Vec2b res, Vec2b a, byte b) {
        return sub(res, a, b, b);
    }

    public static Vec2b sub(Vec2b res, Vec2b a, int b) {
        return sub(res, a, b, b);
    }

    public static Vec2b sub(Vec2b res, Vec2b a, Vec2b b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2b sub(Vec2b res, Vec2b a, byte bX, byte bY) {
        return sub(res, a, (int) bX, bY);
    }

    public static Vec2b sub(Vec2b res, Vec2b a, int bX, int bY) {
        res.x = (byte) (a.x - bX);
        res.y = (byte) (a.y - bY);
        return res;
    }

    public static Vec2d sub_(Vec2d a, double b) {
        return sub(new Vec2d(), a, b, b);
    }

    public static Vec2d sub_(Vec2d a, Vec2d b) {
        return sub(new Vec2d(), a, b.x, b.y);
    }

    public static Vec2d sub(Vec2d a, double b) {
        return sub(a, a, b, b);
    }

    public static Vec2d sub(Vec2d a, Vec2d b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2d sub(Vec2d res, Vec2d a, double b) {
        return sub(res, a, b, b);
    }

    public static Vec2d sub(Vec2d res, Vec2d a, Vec2d b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2d sub(Vec2d res, Vec2d a, double bX, double bY) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        return res;
    }

    public static Vec2i sub_(Vec2i a, int b) {
        return sub(new Vec2i(), a, b, b);
    }

    public static Vec2i sub_(Vec2i a, Vec2i b) {
        return sub(new Vec2i(), a, b.x, b.y);
    }

    public static Vec2i sub(Vec2i a, int b) {
        return sub(a, a, b, b);
    }

    public static Vec2i sub(Vec2i a, Vec2i b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2i sub(Vec2i res, Vec2i a, int b) {
        return sub(res, a, b, b);
    }

    public static Vec2i sub(Vec2i res, Vec2i a, Vec2i b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2i sub(Vec2i res, Vec2i a, int bX, int bY) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        return res;
    }

    public static Vec2l sub_(Vec2l a, long b) {
        return sub(new Vec2l(), a, b, b);
    }

    public static Vec2l sub_(Vec2l a, Vec2l b) {
        return sub(new Vec2l(), a, b.x, b.y);
    }

    public static Vec2l sub(Vec2l a, long b) {
        return sub(a, a, b, b);
    }

    public static Vec2l sub(Vec2l a, Vec2l b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2l sub(Vec2l res, Vec2l a, long b) {
        return sub(res, a, b, b);
    }

    public static Vec2l sub(Vec2l res, Vec2l a, Vec2l b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2l sub(Vec2l res, Vec2l a, long bX, long bY) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        return res;
    }

    public static Vec2s sub_(Vec2s a, short b) {
        return sub(new Vec2s(), a, b, b);
    }

    public static Vec2s sub_(Vec2s a, int b) {
        return sub(new Vec2s(), a, b, b);
    }

    public static Vec2s sub_(Vec2s a, Vec2s b) {
        return sub(new Vec2s(), a, b.x, b.y);
    }

    public static Vec2s sub(Vec2s a, short b) {
        return sub(a, a, b, b);
    }

    public static Vec2s sub(Vec2s a, int b) {
        return sub(a, a, b, b);
    }

    public static Vec2s sub(Vec2s a, Vec2s b) {
        return sub(a, a, b.x, b.y);
    }

    public static Vec2s sub(Vec2s res, Vec2s a, short b) {
        return sub(res, a, b, b);
    }

    public static Vec2s sub(Vec2s res, Vec2s a, int b) {
        return sub(res, a, b, b);
    }

    public static Vec2s sub(Vec2s res, Vec2s a, Vec2s b) {
        return sub(res, a, b.x, b.y);
    }

    public static Vec2s sub(Vec2s res, Vec2s a, short bX, short bY) {
        return sub(res, a, (int) bX, bY);
    }

    public static Vec2s sub(Vec2s res, Vec2s a, int bX, int bY) {
        res.x = (short) (a.x - bX);
        res.y = (short) (a.y - bY);
        return res;
    }

    public static Vec3 sub_(Vec3 a, float b) {
        return sub(new Vec3(), a, b, b, b);
    }

    public static Vec3 sub_(Vec3 a, Vec3 b) {
        return sub(new Vec3(), a, b.x, b.y, b.z);
    }

    public static Vec3 sub(Vec3 a, float b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3 sub(Vec3 a, Vec3 b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3 sub(Vec3 res, Vec3 a, float b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3 sub(Vec3 res, Vec3 a, Vec3 b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3 sub(Vec3 res, Vec3 a, float bX, float bY, float bZ) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        return res;
    }

    public static Vec3b sub_(Vec3b a, byte b) {
        return sub(new Vec3b(), a, b, b, b);
    }

    public static Vec3b sub_(Vec3b a, int b) {
        return sub(new Vec3b(), a, b, b, b);
    }

    public static Vec3b sub_(Vec3b a, Vec3b b) {
        return sub(new Vec3b(), a, b.x, b.y, b.z);
    }

    public static Vec3b sub(Vec3b a, byte b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3b sub(Vec3b a, int b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3b sub(Vec3b a, Vec3b b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3b sub(Vec3b res, Vec3b a, byte b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3b sub(Vec3b res, Vec3b a, int b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3b sub(Vec3b res, Vec3b a, Vec3b b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3b sub(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
        return sub(res, a, (int) bX, bY, bZ);
    }

    public static Vec3b sub(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
        res.x = (byte) (a.x - bX);
        res.y = (byte) (a.y - bY);
        res.z = (byte) (a.z - bZ);
        return res;
    }

    public static Vec3d sub_(Vec3d a, double b) {
        return sub(new Vec3d(), a, b, b, b);
    }

    public static Vec3d sub_(Vec3d a, Vec3d b) {
        return sub(new Vec3d(), a, b.x, b.y, b.z);
    }

    public static Vec3d sub(Vec3d a, double b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3d sub(Vec3d a, Vec3d b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3d sub(Vec3d res, Vec3d a, double b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3d sub(Vec3d res, Vec3d a, Vec3d b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3d sub(Vec3d res, Vec3d a, double bX, double bY, double bZ) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        return res;
    }

    public static Vec3i sub_(Vec3i a, int b) {
        return sub(new Vec3i(), a, b, b, b);
    }

    public static Vec3i sub_(Vec3i a, Vec3i b) {
        return sub(new Vec3i(), a, b.x, b.y, b.z);
    }

    public static Vec3i sub(Vec3i a, int b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3i sub(Vec3i a, Vec3i b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3i sub(Vec3i res, Vec3i a, int b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3i sub(Vec3i res, Vec3i a, Vec3i b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3i sub(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        return res;
    }

    public static Vec3l sub_(Vec3l a, long b) {
        return sub(new Vec3l(), a, b, b, b);
    }

    public static Vec3l sub_(Vec3l a, Vec3l b) {
        return sub(new Vec3l(), a, b.x, b.y, b.z);
    }

    public static Vec3l sub(Vec3l a, long b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3l sub(Vec3l a, Vec3l b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3l sub(Vec3l res, Vec3l a, long b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3l sub(Vec3l res, Vec3l a, Vec3l b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3l sub(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        return res;
    }

    public static Vec3s sub_(Vec3s a, short b) {
        return sub(new Vec3s(), a, b, b, b);
    }

    public static Vec3s sub_(Vec3s a, int b) {
        return sub(new Vec3s(), a, b, b, b);
    }

    public static Vec3s sub_(Vec3s a, Vec3s b) {
        return sub(new Vec3s(), a, b.x, b.y, b.z);
    }

    public static Vec3s sub(Vec3s a, short b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3s sub(Vec3s a, int b) {
        return sub(a, a, b, b, b);
    }

    public static Vec3s sub(Vec3s a, Vec3s b) {
        return sub(a, a, b.x, b.y, b.z);
    }

    public static Vec3s sub(Vec3s res, Vec3s a, short b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3s sub(Vec3s res, Vec3s a, int b) {
        return sub(res, a, b, b, b);
    }

    public static Vec3s sub(Vec3s res, Vec3s a, Vec3s b) {
        return sub(res, a, b.x, b.y, b.z);
    }

    public static Vec3s sub(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
        return sub(res, a, (int) bX, bY, bZ);
    }

    public static Vec3s sub(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
        res.x = (short) (a.x - bX);
        res.y = (short) (a.y - bY);
        res.z = (short) (a.z - bZ);
        return res;
    }

    public static Vec4 sub_(Vec4 a, float b) {
        return sub(new Vec4(), a, b, b, b, b);
    }

    public static Vec4 sub_(Vec4 a, Vec4 b) {
        return sub(new Vec4(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 sub(Vec4 a, float b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4 sub(Vec4 a, Vec4 b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 sub(Vec4 res, Vec4 a, float b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4 sub(Vec4 res, Vec4 a, Vec4 b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 sub(Vec4 res, Vec4 a, float bX, float bY, float bZ, float bW) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        res.w = a.w - bW;
        return res;
    }

    public static Vec4b sub_(Vec4b a, byte b) {
        return sub(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b sub_(Vec4b a, int b) {
        return sub(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b sub_(Vec4b a, Vec4b b) {
        return sub(new Vec4b(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b sub(Vec4b a, byte b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4b sub(Vec4b a, int b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4b sub(Vec4b a, Vec4b b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b sub(Vec4b res, Vec4b a, byte b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4b sub(Vec4b res, Vec4b a, int b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4b sub(Vec4b res, Vec4b a, Vec4b b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b sub(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
        return sub(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4b sub(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
        res.x = (byte) (a.x - bX);
        res.y = (byte) (a.y - bY);
        res.z = (byte) (a.z - bZ);
        res.w = (byte) (a.w - bW);
        return res;
    }

    public static Vec4d sub_(Vec4d a, double b) {
        return sub(new Vec4d(), a, b, b, b, b);
    }

    public static Vec4d sub_(Vec4d a, Vec4d b) {
        return sub(new Vec4d(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d sub(Vec4d a, double b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4d sub(Vec4d a, Vec4d b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d sub(Vec4d res, Vec4d a, double b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4d sub(Vec4d res, Vec4d a, Vec4d b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d sub(Vec4d res, Vec4d a, double bX, double bY, double bZ, double bW) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        res.w = a.w - bW;
        return res;
    }

    public static Vec4i sub_(Vec4i a, int b) {
        return sub(new Vec4i(), a, b, b, b, b);
    }

    public static Vec4i sub_(Vec4i a, Vec4i b) {
        return sub(new Vec4i(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i sub(Vec4i a, int b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4i sub(Vec4i a, Vec4i b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i sub(Vec4i res, Vec4i a, int b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4i sub(Vec4i res, Vec4i a, Vec4i b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i sub(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        res.w = a.w - bW;
        return res;
    }

    public static Vec4l sub_(Vec4l a, long b) {
        return sub(new Vec4l(), a, b, b, b, b);
    }

    public static Vec4l sub_(Vec4l a, Vec4l b) {
        return sub(new Vec4l(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l sub(Vec4l a, long b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4l sub(Vec4l a, Vec4l b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l sub(Vec4l res, Vec4l a, long b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4l sub(Vec4l res, Vec4l a, Vec4l b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l sub(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
        res.x = a.x - bX;
        res.y = a.y - bY;
        res.z = a.z - bZ;
        res.w = a.w - bW;
        return res;
    }

    public static Vec4s sub_(Vec4s a, short b) {
        return sub(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s sub_(Vec4s a, int b) {
        return sub(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s sub_(Vec4s a, Vec4s b) {
        return sub(new Vec4s(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s sub(Vec4s a, short b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4s sub(Vec4s a, int b) {
        return sub(a, a, b, b, b, b);
    }

    public static Vec4s sub(Vec4s a, Vec4s b) {
        return sub(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s sub(Vec4s res, Vec4s a, short b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4s sub(Vec4s res, Vec4s a, int b) {
        return sub(res, a, b, b, b, b);
    }

    public static Vec4s sub(Vec4s res, Vec4s a, Vec4s b) {
        return sub(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s sub(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
        return sub(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4s sub(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
        res.x = (short) (a.x - bX);
        res.y = (short) (a.y - bY);
        res.z = (short) (a.z - bZ);
        res.w = (short) (a.w - bW);
        return res;
    }

    public static Vec2 mul_(Vec2 a, float b) {
        return mul(new Vec2(), a, b, b);
    }

    public static Vec2 mul_(Vec2 a, Vec2 b) {
        return mul(new Vec2(), a, b.x, b.y);
    }

    public static Vec2 mul(Vec2 a, float b) {
        return mul(a, a, b, b);
    }

    public static Vec2 mul(Vec2 a, Vec2 b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2 mul(Vec2 res, Vec2 a, float b) {
        return mul(res, a, b, b);
    }

    public static Vec2 mul(Vec2 res, Vec2 a, Vec2 b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2 mul(Vec2 res, Vec2 a, float bX, float bY) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        return res;
    }

    public static Vec2b mul_(Vec2b a, byte b) {
        return mul(new Vec2b(), a, b, b);
    }

    public static Vec2b mul_(Vec2b a, int b) {
        return mul(new Vec2b(), a, b, b);
    }

    public static Vec2b mul_(Vec2b a, Vec2b b) {
        return mul(new Vec2b(), a, b.x, b.y);
    }

    public static Vec2b mul(Vec2b a, byte b) {
        return mul(a, a, b, b);
    }

    public static Vec2b mul(Vec2b a, int b) {
        return mul(a, a, b, b);
    }

    public static Vec2b mul(Vec2b a, Vec2b b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2b mul(Vec2b res, Vec2b a, byte b) {
        return mul(res, a, b, b);
    }

    public static Vec2b mul(Vec2b res, Vec2b a, int b) {
        return mul(res, a, b, b);
    }

    public static Vec2b mul(Vec2b res, Vec2b a, Vec2b b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2b mul(Vec2b res, Vec2b a, byte bX, byte bY) {
        return mul(res, a, (int) bX, bY);
    }

    public static Vec2b mul(Vec2b res, Vec2b a, int bX, int bY) {
        res.x = (byte) (a.x * bX);
        res.y = (byte) (a.y * bY);
        return res;
    }

    public static Vec2d mul_(Vec2d a, double b) {
        return mul(new Vec2d(), a, b, b);
    }

    public static Vec2d mul_(Vec2d a, Vec2d b) {
        return mul(new Vec2d(), a, b.x, b.y);
    }

    public static Vec2d mul(Vec2d a, double b) {
        return mul(a, a, b, b);
    }

    public static Vec2d mul(Vec2d a, Vec2d b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2d mul(Vec2d res, Vec2d a, double b) {
        return mul(res, a, b, b);
    }

    public static Vec2d mul(Vec2d res, Vec2d a, Vec2d b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2d mul(Vec2d res, Vec2d a, double bX, double bY) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        return res;
    }

    public static Vec2i mul_(Vec2i a, int b) {
        return mul(new Vec2i(), a, b, b);
    }

    public static Vec2i mul_(Vec2i a, Vec2i b) {
        return mul(new Vec2i(), a, b.x, b.y);
    }

    public static Vec2i mul(Vec2i a, int b) {
        return mul(a, a, b, b);
    }

    public static Vec2i mul(Vec2i a, Vec2i b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2i mul(Vec2i res, Vec2i a, int b) {
        return mul(res, a, b, b);
    }

    public static Vec2i mul(Vec2i res, Vec2i a, Vec2i b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2i mul(Vec2i res, Vec2i a, int bX, int bY) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        return res;
    }

    public static Vec2l mul_(Vec2l a, long b) {
        return mul(new Vec2l(), a, b, b);
    }

    public static Vec2l mul_(Vec2l a, Vec2l b) {
        return mul(new Vec2l(), a, b.x, b.y);
    }

    public static Vec2l mul(Vec2l a, long b) {
        return mul(a, a, b, b);
    }

    public static Vec2l mul(Vec2l a, Vec2l b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2l mul(Vec2l res, Vec2l a, long b) {
        return mul(res, a, b, b);
    }

    public static Vec2l mul(Vec2l res, Vec2l a, Vec2l b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2l mul(Vec2l res, Vec2l a, long bX, long bY) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        return res;
    }

    public static Vec2s mul_(Vec2s a, short b) {
        return mul(new Vec2s(), a, b, b);
    }

    public static Vec2s mul_(Vec2s a, int b) {
        return mul(new Vec2s(), a, b, b);
    }

    public static Vec2s mul_(Vec2s a, Vec2s b) {
        return mul(new Vec2s(), a, b.x, b.y);
    }

    public static Vec2s mul(Vec2s a, short b) {
        return mul(a, a, b, b);
    }

    public static Vec2s mul(Vec2s a, int b) {
        return mul(a, a, b, b);
    }

    public static Vec2s mul(Vec2s a, Vec2s b) {
        return mul(a, a, b.x, b.y);
    }

    public static Vec2s mul(Vec2s res, Vec2s a, short b) {
        return mul(res, a, b, b);
    }

    public static Vec2s mul(Vec2s res, Vec2s a, int b) {
        return mul(res, a, b, b);
    }

    public static Vec2s mul(Vec2s res, Vec2s a, Vec2s b) {
        return mul(res, a, b.x, b.y);
    }

    public static Vec2s mul(Vec2s res, Vec2s a, short bX, short bY) {
        return mul(res, a, (int) bX, bY);
    }

    public static Vec2s mul(Vec2s res, Vec2s a, int bX, int bY) {
        res.x = (short) (a.x * bX);
        res.y = (short) (a.y * bY);
        return res;
    }

    public static Vec3 mul_(Vec3 a, float b) {
        return mul(new Vec3(), a, b, b, b);
    }

    public static Vec3 mul_(Vec3 a, Vec3 b) {
        return mul(new Vec3(), a, b.x, b.y, b.z);
    }

    public static Vec3 mul(Vec3 a, float b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3 mul(Vec3 a, Vec3 b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3 mul(Vec3 res, Vec3 a, float b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3 mul(Vec3 res, Vec3 a, Vec3 b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3 mul(Vec3 res, Vec3 a, float bX, float bY, float bZ) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        return res;
    }

    public static Vec3b mul_(Vec3b a, byte b) {
        return mul(new Vec3b(), a, b, b, b);
    }

    public static Vec3b mul_(Vec3b a, int b) {
        return mul(new Vec3b(), a, b, b, b);
    }

    public static Vec3b mul_(Vec3b a, Vec3b b) {
        return mul(new Vec3b(), a, b.x, b.y, b.z);
    }

    public static Vec3b mul(Vec3b a, byte b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3b mul(Vec3b a, int b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3b mul(Vec3b a, Vec3b b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3b mul(Vec3b res, Vec3b a, byte b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3b mul(Vec3b res, Vec3b a, int b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3b mul(Vec3b res, Vec3b a, Vec3b b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3b mul(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
        return mul(res, a, (int) bX, bY, bZ);
    }

    public static Vec3b mul(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
        res.x = (byte) (a.x * bX);
        res.y = (byte) (a.y * bY);
        res.z = (byte) (a.z * bZ);
        return res;
    }

    public static Vec3d mul_(Vec3d a, double b) {
        return mul(new Vec3d(), a, b, b, b);
    }

    public static Vec3d mul_(Vec3d a, Vec3d b) {
        return mul(new Vec3d(), a, b.x, b.y, b.z);
    }

    public static Vec3d mul(Vec3d a, double b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3d mul(Vec3d a, Vec3d b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3d mul(Vec3d res, Vec3d a, double b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3d mul(Vec3d res, Vec3d a, Vec3d b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3d mul(Vec3d res, Vec3d a, double bX, double bY, double bZ) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        return res;
    }

    public static Vec3i mul_(Vec3i a, int b) {
        return mul(new Vec3i(), a, b, b, b);
    }

    public static Vec3i mul_(Vec3i a, Vec3i b) {
        return mul(new Vec3i(), a, b.x, b.y, b.z);
    }

    public static Vec3i mul(Vec3i a, int b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3i mul(Vec3i a, Vec3i b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3i mul(Vec3i res, Vec3i a, int b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3i mul(Vec3i res, Vec3i a, Vec3i b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3i mul(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        return res;
    }

    public static Vec3l mul_(Vec3l a, long b) {
        return mul(new Vec3l(), a, b, b, b);
    }

    public static Vec3l mul_(Vec3l a, Vec3l b) {
        return mul(new Vec3l(), a, b.x, b.y, b.z);
    }

    public static Vec3l mul(Vec3l a, long b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3l mul(Vec3l a, Vec3l b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3l mul(Vec3l res, Vec3l a, long b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3l mul(Vec3l res, Vec3l a, Vec3l b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3l mul(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        return res;
    }

    public static Vec3s mul_(Vec3s a, short b) {
        return mul(new Vec3s(), a, b, b, b);
    }

    public static Vec3s mul_(Vec3s a, int b) {
        return mul(new Vec3s(), a, b, b, b);
    }

    public static Vec3s mul_(Vec3s a, Vec3s b) {
        return mul(new Vec3s(), a, b.x, b.y, b.z);
    }

    public static Vec3s mul(Vec3s a, short b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3s mul(Vec3s a, int b) {
        return mul(a, a, b, b, b);
    }

    public static Vec3s mul(Vec3s a, Vec3s b) {
        return mul(a, a, b.x, b.y, b.z);
    }

    public static Vec3s mul(Vec3s res, Vec3s a, short b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3s mul(Vec3s res, Vec3s a, int b) {
        return mul(res, a, b, b, b);
    }

    public static Vec3s mul(Vec3s res, Vec3s a, Vec3s b) {
        return mul(res, a, b.x, b.y, b.z);
    }

    public static Vec3s mul(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
        return mul(res, a, (int) bX, bY, bZ);
    }

    public static Vec3s mul(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
        res.x = (short) (a.x * bX);
        res.y = (short) (a.y * bY);
        res.z = (short) (a.z * bZ);
        return res;
    }

    public static Vec4 mul_(Vec4 a, float b) {
        return mul(new Vec4(), a, b, b, b, b);
    }

    public static Vec4 mul_(Vec4 a, Vec4 b) {
        return mul(new Vec4(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 mul(Vec4 a, float b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4 mul(Vec4 a, Vec4 b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 mul(Vec4 res, Vec4 a, float b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4 mul(Vec4 res, Vec4 a, Vec4 b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 mul(Vec4 res, Vec4 a, float bX, float bY, float bZ, float bW) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        res.w = a.w * bW;
        return res;
    }

    public static Vec4b mul_(Vec4b a, byte b) {
        return mul(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b mul_(Vec4b a, int b) {
        return mul(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b mul_(Vec4b a, Vec4b b) {
        return mul(new Vec4b(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b mul(Vec4b a, byte b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4b mul(Vec4b a, int b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4b mul(Vec4b a, Vec4b b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b mul(Vec4b res, Vec4b a, byte b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4b mul(Vec4b res, Vec4b a, int b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4b mul(Vec4b res, Vec4b a, Vec4b b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b mul(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
        return mul(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4b mul(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
        res.x = (byte) (a.x * bX);
        res.y = (byte) (a.y * bY);
        res.z = (byte) (a.z * bZ);
        res.w = (byte) (a.w * bW);
        return res;
    }

    public static Vec4d mul_(Vec4d a, double b) {
        return mul(new Vec4d(), a, b, b, b, b);
    }

    public static Vec4d mul_(Vec4d a, Vec4d b) {
        return mul(new Vec4d(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d mul(Vec4d a, double b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4d mul(Vec4d a, Vec4d b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d mul(Vec4d res, Vec4d a, double b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4d mul(Vec4d res, Vec4d a, Vec4d b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d mul(Vec4d res, Vec4d a, double bX, double bY, double bZ, double bW) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        res.w = a.w * bW;
        return res;
    }

    public static Vec4i mul_(Vec4i a, int b) {
        return mul(new Vec4i(), a, b, b, b, b);
    }

    public static Vec4i mul_(Vec4i a, Vec4i b) {
        return mul(new Vec4i(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i mul(Vec4i a, int b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4i mul(Vec4i a, Vec4i b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i mul(Vec4i res, Vec4i a, int b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4i mul(Vec4i res, Vec4i a, Vec4i b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i mul(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        res.w = a.w * bW;
        return res;
    }

    public static Vec4l mul_(Vec4l a, long b) {
        return mul(new Vec4l(), a, b, b, b, b);
    }

    public static Vec4l mul_(Vec4l a, Vec4l b) {
        return mul(new Vec4l(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l mul(Vec4l a, long b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4l mul(Vec4l a, Vec4l b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l mul(Vec4l res, Vec4l a, long b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4l mul(Vec4l res, Vec4l a, Vec4l b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l mul(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
        res.x = a.x * bX;
        res.y = a.y * bY;
        res.z = a.z * bZ;
        res.w = a.w * bW;
        return res;
    }

    public static Vec4s mul_(Vec4s a, short b) {
        return mul(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s mul_(Vec4s a, int b) {
        return mul(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s mul_(Vec4s a, Vec4s b) {
        return mul(new Vec4s(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s mul(Vec4s a, short b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4s mul(Vec4s a, int b) {
        return mul(a, a, b, b, b, b);
    }

    public static Vec4s mul(Vec4s a, Vec4s b) {
        return mul(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s mul(Vec4s res, Vec4s a, short b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4s mul(Vec4s res, Vec4s a, int b) {
        return mul(res, a, b, b, b, b);
    }

    public static Vec4s mul(Vec4s res, Vec4s a, Vec4s b) {
        return mul(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s mul(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
        return mul(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4s mul(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
        res.x = (short) (a.x * bX);
        res.y = (short) (a.y * bY);
        res.z = (short) (a.z * bZ);
        res.w = (short) (a.w * bW);
        return res;
    }

    public static Vec2 div_(Vec2 a, float b) {
        return div(new Vec2(), a, b, b);
    }

    public static Vec2 div_(Vec2 a, Vec2 b) {
        return div(new Vec2(), a, b.x, b.y);
    }

    public static Vec2 div(Vec2 a, float b) {
        return div(a, a, b, b);
    }

    public static Vec2 div(Vec2 a, Vec2 b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2 div(Vec2 res, Vec2 a, float b) {
        return div(res, a, b, b);
    }

    public static Vec2 div(Vec2 res, Vec2 a, Vec2 b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2 div(Vec2 res, Vec2 a, float bX, float bY) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        return res;
    }

    public static Vec2b div_(Vec2b a, byte b) {
        return div(new Vec2b(), a, b, b);
    }

    public static Vec2b div_(Vec2b a, int b) {
        return div(new Vec2b(), a, b, b);
    }

    public static Vec2b div_(Vec2b a, Vec2b b) {
        return div(new Vec2b(), a, b.x, b.y);
    }

    public static Vec2b div(Vec2b a, byte b) {
        return div(a, a, b, b);
    }

    public static Vec2b div(Vec2b a, int b) {
        return div(a, a, b, b);
    }

    public static Vec2b div(Vec2b a, Vec2b b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2b div(Vec2b res, Vec2b a, byte b) {
        return div(res, a, b, b);
    }

    public static Vec2b div(Vec2b res, Vec2b a, int b) {
        return div(res, a, b, b);
    }

    public static Vec2b div(Vec2b res, Vec2b a, Vec2b b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2b div(Vec2b res, Vec2b a, byte bX, byte bY) {
        return div(res, a, (int) bX, bY);
    }

    public static Vec2b div(Vec2b res, Vec2b a, int bX, int bY) {
        res.x = (byte) (a.x / bX);
        res.y = (byte) (a.y / bY);
        return res;
    }

    public static Vec2d div_(Vec2d a, double b) {
        return div(new Vec2d(), a, b, b);
    }

    public static Vec2d div_(Vec2d a, Vec2d b) {
        return div(new Vec2d(), a, b.x, b.y);
    }

    public static Vec2d div(Vec2d a, double b) {
        return div(a, a, b, b);
    }

    public static Vec2d div(Vec2d a, Vec2d b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2d div(Vec2d res, Vec2d a, double b) {
        return div(res, a, b, b);
    }

    public static Vec2d div(Vec2d res, Vec2d a, Vec2d b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2d div(Vec2d res, Vec2d a, double bX, double bY) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        return res;
    }

    public static Vec2i div_(Vec2i a, int b) {
        return div(new Vec2i(), a, b, b);
    }

    public static Vec2i div_(Vec2i a, Vec2i b) {
        return div(new Vec2i(), a, b.x, b.y);
    }

    public static Vec2i div(Vec2i a, int b) {
        return div(a, a, b, b);
    }

    public static Vec2i div(Vec2i a, Vec2i b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2i div(Vec2i res, Vec2i a, int b) {
        return div(res, a, b, b);
    }

    public static Vec2i div(Vec2i res, Vec2i a, Vec2i b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2i div(Vec2i res, Vec2i a, int bX, int bY) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        return res;
    }

    public static Vec2l div_(Vec2l a, long b) {
        return div(new Vec2l(), a, b, b);
    }

    public static Vec2l div_(Vec2l a, Vec2l b) {
        return div(new Vec2l(), a, b.x, b.y);
    }

    public static Vec2l div(Vec2l a, long b) {
        return div(a, a, b, b);
    }

    public static Vec2l div(Vec2l a, Vec2l b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2l div(Vec2l res, Vec2l a, long b) {
        return div(res, a, b, b);
    }

    public static Vec2l div(Vec2l res, Vec2l a, Vec2l b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2l div(Vec2l res, Vec2l a, long bX, long bY) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        return res;
    }

    public static Vec2s div_(Vec2s a, short b) {
        return div(new Vec2s(), a, b, b);
    }

    public static Vec2s div_(Vec2s a, int b) {
        return div(new Vec2s(), a, b, b);
    }

    public static Vec2s div_(Vec2s a, Vec2s b) {
        return div(new Vec2s(), a, b.x, b.y);
    }

    public static Vec2s div(Vec2s a, short b) {
        return div(a, a, b, b);
    }

    public static Vec2s div(Vec2s a, int b) {
        return div(a, a, b, b);
    }

    public static Vec2s div(Vec2s a, Vec2s b) {
        return div(a, a, b.x, b.y);
    }

    public static Vec2s div(Vec2s res, Vec2s a, short b) {
        return div(res, a, b, b);
    }

    public static Vec2s div(Vec2s res, Vec2s a, int b) {
        return div(res, a, b, b);
    }

    public static Vec2s div(Vec2s res, Vec2s a, Vec2s b) {
        return div(res, a, b.x, b.y);
    }

    public static Vec2s div(Vec2s res, Vec2s a, short bX, short bY) {
        return div(res, a, (int) bX, bY);
    }

    public static Vec2s div(Vec2s res, Vec2s a, int bX, int bY) {
        res.x = (short) (a.x / bX);
        res.y = (short) (a.y / bY);
        return res;
    }

    public static Vec3 div_(Vec3 a, float b) {
        return div(new Vec3(), a, b, b, b);
    }

    public static Vec3 div_(Vec3 a, Vec3 b) {
        return div(new Vec3(), a, b.x, b.y, b.z);
    }

    public static Vec3 div(Vec3 a, float b) {
        return div(a, a, b, b, b);
    }

    public static Vec3 div(Vec3 a, Vec3 b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3 div(Vec3 res, Vec3 a, float b) {
        return div(res, a, b, b, b);
    }

    public static Vec3 div(Vec3 res, Vec3 a, Vec3 b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3 div(Vec3 res, Vec3 a, float bX, float bY, float bZ) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        return res;
    }

    public static Vec3b div_(Vec3b a, byte b) {
        return div(new Vec3b(), a, b, b, b);
    }

    public static Vec3b div_(Vec3b a, int b) {
        return div(new Vec3b(), a, b, b, b);
    }

    public static Vec3b div_(Vec3b a, Vec3b b) {
        return div(new Vec3b(), a, b.x, b.y, b.z);
    }

    public static Vec3b div(Vec3b a, byte b) {
        return div(a, a, b, b, b);
    }

    public static Vec3b div(Vec3b a, int b) {
        return div(a, a, b, b, b);
    }

    public static Vec3b div(Vec3b a, Vec3b b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3b div(Vec3b res, Vec3b a, byte b) {
        return div(res, a, b, b, b);
    }

    public static Vec3b div(Vec3b res, Vec3b a, int b) {
        return div(res, a, b, b, b);
    }

    public static Vec3b div(Vec3b res, Vec3b a, Vec3b b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3b div(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
        return div(res, a, (int) bX, bY, bZ);
    }

    public static Vec3b div(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
        res.x = (byte) (a.x / bX);
        res.y = (byte) (a.y / bY);
        res.z = (byte) (a.z / bZ);
        return res;
    }

    public static Vec3d div_(Vec3d a, double b) {
        return div(new Vec3d(), a, b, b, b);
    }

    public static Vec3d div_(Vec3d a, Vec3d b) {
        return div(new Vec3d(), a, b.x, b.y, b.z);
    }

    public static Vec3d div(Vec3d a, double b) {
        return div(a, a, b, b, b);
    }

    public static Vec3d div(Vec3d a, Vec3d b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3d div(Vec3d res, Vec3d a, double b) {
        return div(res, a, b, b, b);
    }

    public static Vec3d div(Vec3d res, Vec3d a, Vec3d b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3d div(Vec3d res, Vec3d a, double bX, double bY, double bZ) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        return res;
    }

    public static Vec3i div_(Vec3i a, int b) {
        return div(new Vec3i(), a, b, b, b);
    }

    public static Vec3i div_(Vec3i a, Vec3i b) {
        return div(new Vec3i(), a, b.x, b.y, b.z);
    }

    public static Vec3i div(Vec3i a, int b) {
        return div(a, a, b, b, b);
    }

    public static Vec3i div(Vec3i a, Vec3i b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3i div(Vec3i res, Vec3i a, int b) {
        return div(res, a, b, b, b);
    }

    public static Vec3i div(Vec3i res, Vec3i a, Vec3i b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3i div(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        return res;
    }

    public static Vec3l div_(Vec3l a, long b) {
        return div(new Vec3l(), a, b, b, b);
    }

    public static Vec3l div_(Vec3l a, Vec3l b) {
        return div(new Vec3l(), a, b.x, b.y, b.z);
    }

    public static Vec3l div(Vec3l a, long b) {
        return div(a, a, b, b, b);
    }

    public static Vec3l div(Vec3l a, Vec3l b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3l div(Vec3l res, Vec3l a, long b) {
        return div(res, a, b, b, b);
    }

    public static Vec3l div(Vec3l res, Vec3l a, Vec3l b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3l div(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        return res;
    }

    public static Vec3s div_(Vec3s a, short b) {
        return div(new Vec3s(), a, b, b, b);
    }

    public static Vec3s div_(Vec3s a, int b) {
        return div(new Vec3s(), a, b, b, b);
    }

    public static Vec3s div_(Vec3s a, Vec3s b) {
        return div(new Vec3s(), a, b.x, b.y, b.z);
    }

    public static Vec3s div(Vec3s a, short b) {
        return div(a, a, b, b, b);
    }

    public static Vec3s div(Vec3s a, int b) {
        return div(a, a, b, b, b);
    }

    public static Vec3s div(Vec3s a, Vec3s b) {
        return div(a, a, b.x, b.y, b.z);
    }

    public static Vec3s div(Vec3s res, Vec3s a, short b) {
        return div(res, a, b, b, b);
    }

    public static Vec3s div(Vec3s res, Vec3s a, int b) {
        return div(res, a, b, b, b);
    }

    public static Vec3s div(Vec3s res, Vec3s a, Vec3s b) {
        return div(res, a, b.x, b.y, b.z);
    }

    public static Vec3s div(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
        return div(res, a, (int) bX, bY, bZ);
    }

    public static Vec3s div(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
        res.x = (short) (a.x / bX);
        res.y = (short) (a.y / bY);
        res.z = (short) (a.z / bZ);
        return res;
    }

    public static Vec4 div_(Vec4 a, float b) {
        return div(new Vec4(), a, b, b, b, b);
    }

    public static Vec4 div_(Vec4 a, Vec4 b) {
        return div(new Vec4(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 div(Vec4 a, float b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4 div(Vec4 a, Vec4 b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 div(Vec4 res, Vec4 a, float b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4 div(Vec4 res, Vec4 a, Vec4 b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4 div(Vec4 res, Vec4 a, float bX, float bY, float bZ, float bW) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        res.w = a.w / bW;
        return res;
    }

    public static Vec4b div_(Vec4b a, byte b) {
        return div(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b div_(Vec4b a, int b) {
        return div(new Vec4b(), a, b, b, b, b);
    }

    public static Vec4b div_(Vec4b a, Vec4b b) {
        return div(new Vec4b(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b div(Vec4b a, byte b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4b div(Vec4b a, int b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4b div(Vec4b a, Vec4b b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b div(Vec4b res, Vec4b a, byte b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4b div(Vec4b res, Vec4b a, int b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4b div(Vec4b res, Vec4b a, Vec4b b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4b div(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
        return div(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4b div(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
        res.x = (byte) (a.x / bX);
        res.y = (byte) (a.y / bY);
        res.z = (byte) (a.z / bZ);
        res.w = (byte) (a.w / bW);
        return res;
    }

    public static Vec4d div_(Vec4d a, double b) {
        return div(new Vec4d(), a, b, b, b, b);
    }

    public static Vec4d div_(Vec4d a, Vec4d b) {
        return div(new Vec4d(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d div(Vec4d a, double b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4d div(Vec4d a, Vec4d b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d div(Vec4d res, Vec4d a, double b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4d div(Vec4d res, Vec4d a, Vec4d b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4d div(Vec4d res, Vec4d a, double bX, double bY, double bZ, double bW) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        res.w = a.w / bW;
        return res;
    }

    public static Vec4i div_(Vec4i a, int b) {
        return div(new Vec4i(), a, b, b, b, b);
    }

    public static Vec4i div_(Vec4i a, Vec4i b) {
        return div(new Vec4i(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i div(Vec4i a, int b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4i div(Vec4i a, Vec4i b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i div(Vec4i res, Vec4i a, int b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4i div(Vec4i res, Vec4i a, Vec4i b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4i div(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        res.w = a.w / bW;
        return res;
    }

    public static Vec4l div_(Vec4l a, long b) {
        return div(new Vec4l(), a, b, b, b, b);
    }

    public static Vec4l div_(Vec4l a, Vec4l b) {
        return div(new Vec4l(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l div(Vec4l a, long b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4l div(Vec4l a, Vec4l b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l div(Vec4l res, Vec4l a, long b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4l div(Vec4l res, Vec4l a, Vec4l b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4l div(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
        res.x = a.x / bX;
        res.y = a.y / bY;
        res.z = a.z / bZ;
        res.w = a.w / bW;
        return res;
    }

    public static Vec4s div_(Vec4s a, short b) {
        return div(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s div_(Vec4s a, int b) {
        return div(new Vec4s(), a, b, b, b, b);
    }

    public static Vec4s div_(Vec4s a, Vec4s b) {
        return div(new Vec4s(), a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s div(Vec4s a, short b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4s div(Vec4s a, int b) {
        return div(a, a, b, b, b, b);
    }

    public static Vec4s div(Vec4s a, Vec4s b) {
        return div(a, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s div(Vec4s res, Vec4s a, short b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4s div(Vec4s res, Vec4s a, int b) {
        return div(res, a, b, b, b, b);
    }

    public static Vec4s div(Vec4s res, Vec4s a, Vec4s b) {
        return div(res, a, b.x, b.y, b.z, b.w);
    }

    public static Vec4s div(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
        return div(res, a, (int) bX, bY, bZ, bW);
    }

    public static Vec4s div(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
        res.x = (short) (a.x / bX);
        res.y = (short) (a.y / bY);
        res.z = (short) (a.z / bZ);
        res.w = (short) (a.w / bW);
        return res;
    }

    public static Vec2 incr_(Vec2 v) {
        return incr(new Vec2(), v);
    }

    public static Vec2 incr(Vec2 v) {
        return incr(v, v);
    }

    public static Vec2 incr(Vec2 res, Vec2 a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        return res;
    }

    public static Vec2b incr_(Vec2b v) {
        return incr(new Vec2b(), v);
    }

    public static Vec2b incr(Vec2b v) {
        return incr(v, v);
    }

    public static Vec2b incr(Vec2b res, Vec2b a) {
        res.x = (byte) (a.x + 1);
        res.y = (byte) (a.y + 1);
        return res;
    }

    public static Vec2d incr_(Vec2d v) {
        return incr(new Vec2d(), v);
    }

    public static Vec2d incr(Vec2d v) {
        return incr(v, v);
    }

    public static Vec2d incr(Vec2d res, Vec2d a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        return res;
    }

    public static Vec2i incr_(Vec2i v) {
        return incr(new Vec2i(), v);
    }

    public static Vec2i incr(Vec2i v) {
        return incr(v, v);
    }

    public static Vec2i incr(Vec2i res, Vec2i a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        return res;
    }

    public static Vec2l incr_(Vec2l v) {
        return incr(new Vec2l(), v);
    }

    public static Vec2l incr(Vec2l v) {
        return incr(v, v);
    }

    public static Vec2l incr(Vec2l res, Vec2l a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        return res;
    }

    public static Vec2s incr_(Vec2s v) {
        return incr(new Vec2s(), v);
    }

    public static Vec2s incr(Vec2s v) {
        return incr(v, v);
    }

    public static Vec2s incr(Vec2s res, Vec2s a) {
        res.x = (short) (a.x + 1);
        res.y = (short) (a.y + 1);
        return res;
    }

    public static Vec3 incr_(Vec3 v) {
        return incr(new Vec3(), v);
    }

    public static Vec3 incr(Vec3 v) {
        return incr(v, v);
    }

    public static Vec3 incr(Vec3 res, Vec3 a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        return res;
    }

    public static Vec3b incr_(Vec3b v) {
        return incr(new Vec3b(), v);
    }

    public static Vec3b incr(Vec3b v) {
        return incr(v, v);
    }

    public static Vec3b incr(Vec3b res, Vec3b a) {
        res.x = (byte) (a.x + 1);
        res.y = (byte) (a.y + 1);
        res.z = (byte) (a.z + 1);
        return res;
    }

    public static Vec3d incr_(Vec3d v) {
        return incr(new Vec3d(), v);
    }

    public static Vec3d incr(Vec3d v) {
        return incr(v, v);
    }

    public static Vec3d incr(Vec3d res, Vec3d a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        return res;
    }

    public static Vec3i incr_(Vec3i v) {
        return incr(new Vec3i(), v);
    }

    public static Vec3i incr(Vec3i v) {
        return incr(v, v);
    }

    public static Vec3i incr(Vec3i res, Vec3i a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        return res;
    }

    public static Vec3l incr_(Vec3l v) {
        return incr(new Vec3l(), v);
    }

    public static Vec3l incr(Vec3l v) {
        return incr(v, v);
    }

    public static Vec3l incr(Vec3l res, Vec3l a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        return res;
    }

    public static Vec3s incr_(Vec3s v) {
        return incr(new Vec3s(), v);
    }

    public static Vec3s incr(Vec3s v) {
        return incr(v, v);
    }

    public static Vec3s incr(Vec3s res, Vec3s a) {
        res.x = (short) (a.x + 1);
        res.y = (short) (a.y + 1);
        res.z = (short) (a.z + 1);
        return res;
    }

    public static Vec4 incr_(Vec4 v) {
        return incr(new Vec4(), v);
    }

    public static Vec4 incr(Vec4 v) {
        return incr(v, v);
    }

    public static Vec4 incr(Vec4 res, Vec4 a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        res.w = a.w + 1;
        return res;
    }

    public static Vec4b incr_(Vec4b v) {
        return incr(new Vec4b(), v);
    }

    public static Vec4b incr(Vec4b v) {
        return incr(v, v);
    }

    public static Vec4b incr(Vec4b res, Vec4b a) {
        res.x = (byte) (a.x + 1);
        res.y = (byte) (a.y + 1);
        res.z = (byte) (a.z + 1);
        res.w = (byte) (a.w + 1);
        return res;
    }

    public static Vec4d incr_(Vec4d v) {
        return incr(new Vec4d(), v);
    }

    public static Vec4d incr(Vec4d v) {
        return incr(v, v);
    }

    public static Vec4d incr(Vec4d res, Vec4d a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        res.w = a.w + 1;
        return res;
    }

    public static Vec4i incr_(Vec4i v) {
        return incr(new Vec4i(), v);
    }

    public static Vec4i incr(Vec4i v) {
        return incr(v, v);
    }

    public static Vec4i incr(Vec4i res, Vec4i a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        res.w = a.w + 1;
        return res;
    }

    public static Vec4l incr_(Vec4l v) {
        return incr(new Vec4l(), v);
    }

    public static Vec4l incr(Vec4l v) {
        return incr(v, v);
    }

    public static Vec4l incr(Vec4l res, Vec4l a) {
        res.x = a.x + 1;
        res.y = a.y + 1;
        res.z = a.z + 1;
        res.w = a.w + 1;
        return res;
    }

    public static Vec4s incr_(Vec4s v) {
        return incr(new Vec4s(), v);
    }

    public static Vec4s incr(Vec4s v) {
        return incr(v, v);
    }

    public static Vec4s incr(Vec4s res, Vec4s a) {
        res.x = (short) (a.x + 1);
        res.y = (short) (a.y + 1);
        res.z = (short) (a.z + 1);
        res.w = (short) (a.w + 1);
        return res;
    }

    public static Vec2 decr_(Vec2 v) {
        return decr(new Vec2(), v);
    }

    public static Vec2 decr(Vec2 v) {
        return decr(v, v);
    }

    public static Vec2 decr(Vec2 res, Vec2 a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        return res;
    }

    public static Vec2b decr_(Vec2b v) {
        return decr(new Vec2b(), v);
    }

    public static Vec2b decr(Vec2b v) {
        return decr(v, v);
    }

    public static Vec2b decr(Vec2b res, Vec2b a) {
        res.x = (byte) (a.x - 1);
        res.y = (byte) (a.y - 1);
        return res;
    }

    public static Vec2d decr_(Vec2d v) {
        return decr(new Vec2d(), v);
    }

    public static Vec2d decr(Vec2d v) {
        return decr(v, v);
    }

    public static Vec2d decr(Vec2d res, Vec2d a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        return res;
    }

    public static Vec2i decr_(Vec2i v) {
        return decr(new Vec2i(), v);
    }

    public static Vec2i decr(Vec2i v) {
        return decr(v, v);
    }

    public static Vec2i decr(Vec2i res, Vec2i a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        return res;
    }

    public static Vec2l decr_(Vec2l v) {
        return decr(new Vec2l(), v);
    }

    public static Vec2l decr(Vec2l v) {
        return decr(v, v);
    }

    public static Vec2l decr(Vec2l res, Vec2l a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        return res;
    }

    public static Vec2s decr_(Vec2s v) {
        return decr(new Vec2s(), v);
    }

    public static Vec2s decr(Vec2s v) {
        return decr(v, v);
    }

    public static Vec2s decr(Vec2s res, Vec2s a) {
        res.x = (short) (a.x - 1);
        res.y = (short) (a.y - 1);
        return res;
    }

    public static Vec3 decr_(Vec3 v) {
        return decr(new Vec3(), v);
    }

    public static Vec3 decr(Vec3 v) {
        return decr(v, v);
    }

    public static Vec3 decr(Vec3 res, Vec3 a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        return res;
    }

    public static Vec3b decr_(Vec3b v) {
        return decr(new Vec3b(), v);
    }

    public static Vec3b decr(Vec3b v) {
        return decr(v, v);
    }

    public static Vec3b decr(Vec3b res, Vec3b a) {
        res.x = (byte) (a.x - 1);
        res.y = (byte) (a.y - 1);
        res.z = (byte) (a.z - 1);
        return res;
    }

    public static Vec3d decr_(Vec3d v) {
        return decr(new Vec3d(), v);
    }

    public static Vec3d decr(Vec3d v) {
        return decr(v, v);
    }

    public static Vec3d decr(Vec3d res, Vec3d a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        return res;
    }

    public static Vec3i decr_(Vec3i v) {
        return decr(new Vec3i(), v);
    }

    public static Vec3i decr(Vec3i v) {
        return decr(v, v);
    }

    public static Vec3i decr(Vec3i res, Vec3i a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        return res;
    }

    public static Vec3l decr_(Vec3l v) {
        return decr(new Vec3l(), v);
    }

    public static Vec3l decr(Vec3l v) {
        return decr(v, v);
    }

    public static Vec3l decr(Vec3l res, Vec3l a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        return res;
    }

    public static Vec3s decr_(Vec3s v) {
        return decr(new Vec3s(), v);
    }

    public static Vec3s decr(Vec3s v) {
        return decr(v, v);
    }

    public static Vec3s decr(Vec3s res, Vec3s a) {
        res.x = (short) (a.x - 1);
        res.y = (short) (a.y - 1);
        res.z = (short) (a.z - 1);
        return res;
    }

    public static Vec4 decr_(Vec4 v) {
        return decr(new Vec4(), v);
    }

    public static Vec4 decr(Vec4 v) {
        return decr(v, v);
    }

    public static Vec4 decr(Vec4 res, Vec4 a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        res.w = a.w - 1;
        return res;
    }

    public static Vec4b decr_(Vec4b v) {
        return decr(new Vec4b(), v);
    }

    public static Vec4b decr(Vec4b v) {
        return decr(v, v);
    }

    public static Vec4b decr(Vec4b res, Vec4b a) {
        res.x = (byte) (a.x - 1);
        res.y = (byte) (a.y - 1);
        res.z = (byte) (a.z - 1);
        res.w = (byte) (a.w - 1);
        return res;
    }

    public static Vec4d decr_(Vec4d v) {
        return decr(new Vec4d(), v);
    }

    public static Vec4d decr(Vec4d v) {
        return decr(v, v);
    }

    public static Vec4d decr(Vec4d res, Vec4d a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        res.w = a.w - 1;
        return res;
    }

    public static Vec4i decr_(Vec4i v) {
        return decr(new Vec4i(), v);
    }

    public static Vec4i decr(Vec4i v) {
        return decr(v, v);
    }

    public static Vec4i decr(Vec4i res, Vec4i a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        res.w = a.w - 1;
        return res;
    }

    public static Vec4l decr_(Vec4l v) {
        return decr(new Vec4l(), v);
    }

    public static Vec4l decr(Vec4l v) {
        return decr(v, v);
    }

    public static Vec4l decr(Vec4l res, Vec4l a) {
        res.x = a.x - 1;
        res.y = a.y - 1;
        res.z = a.z - 1;
        res.w = a.w - 1;
        return res;
    }

    public static Vec4s decr_(Vec4s v) {
        return decr(new Vec4s(), v);
    }

    public static Vec4s decr(Vec4s v) {
        return decr(v, v);
    }

    public static Vec4s decr(Vec4s res, Vec4s a) {
        res.x = (short) (a.x - 1);
        res.y = (short) (a.y - 1);
        res.z = (short) (a.z - 1);
        res.w = (short) (a.w - 1);
        return res;
    }	
}
