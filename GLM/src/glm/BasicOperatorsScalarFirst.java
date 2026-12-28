/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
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
abstract class BasicOperatorsScalarFirst extends BasicOperators {

    public static Vec2 add_(float a, Vec2 b) {
        return BasicOperators.add(new Vec2(), b, a, a);
    }

    public static Vec2 add(float a, Vec2 b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2 add(Vec2 res, float a, Vec2 b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2 add(Vec2 res, float aX, float aY, Vec2 b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec2b add_(byte a, Vec2b b) {
        return BasicOperators.add(new Vec2b(), b, (int) a, a);
    }

    public static Vec2b add_(int a, Vec2b b) {
        return BasicOperators.add(new Vec2b(), b, a, a);
    }

    public static Vec2b add(byte a, Vec2b b) {
        return BasicOperators.add(b, b, (int) a, a);
    }

    public static Vec2b add(int a, Vec2b b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2b add(Vec2b res, byte a, Vec2b b) {
        return BasicOperators.add(res, b, (int) a, a);
    }

    public static Vec2b add(Vec2b res, int a, Vec2b b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2b add(Vec2b res, byte aX, byte aY, Vec2b b) {
        return BasicOperators.add(res, b, (int) aX, aY);
    }

    public static Vec2b add(Vec2b res, int aX, int aY, Vec2b b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec2d add_(double a, Vec2d b) {
        return BasicOperators.add(new Vec2d(), b, a, a);
    }

    public static Vec2d add(double a, Vec2d b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2d add(Vec2d res, double a, Vec2d b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2d add(Vec2d res, double aX, double aY, Vec2d b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec2i add_(int a, Vec2i b) {
        return BasicOperators.add(new Vec2i(), b, a, a);
    }

    public static Vec2i add(int a, Vec2i b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2i add(Vec2i res, int a, Vec2i b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2i add(Vec2i res, int aX, int aY, Vec2i b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec2l add_(long a, Vec2l b) {
        return BasicOperators.add(new Vec2l(), b, a, a);
    }

    public static Vec2l add(long a, Vec2l b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2l add(Vec2l res, long a, Vec2l b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2l add(Vec2l res, long aX, long aY, Vec2l b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec2s add_(short a, Vec2s b) {
        return BasicOperators.add(new Vec2s(), b, a, a);
    }

    public static Vec2s add(short a, Vec2s b) {
        return BasicOperators.add(b, b, a, a);
    }

    public static Vec2s add(Vec2s res, short a, Vec2s b) {
        return BasicOperators.add(res, b, a, a);
    }

    public static Vec2s add(Vec2s res, short aX, short aY, Vec2s b) {
        return BasicOperators.add(res, b, aX, aY);
    }

    public static Vec3 add_(float a, Vec3 b) {
        return BasicOperators.add(new Vec3(), b, a, a, a);
    }

    public static Vec3 add(float a, Vec3 b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3 add(Vec3 res, float a, Vec3 b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3 add(Vec3 res, float aX, float aY, float aZ, Vec3 b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec3b add_(byte a, Vec3b b) {
        return BasicOperators.add(new Vec3b(), b, (int) a, a, a);
    }

    public static Vec3b add_(int a, Vec3b b) {
        return BasicOperators.add(new Vec3b(), b, a, a, a);
    }

    public static Vec3b add(byte a, Vec3b b) {
        return BasicOperators.add(b, b, (int) a, a, a);
    }

    public static Vec3b add(int a, Vec3b b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3b add(Vec3b res, byte a, Vec3b b) {
        return BasicOperators.add(res, b, (int) a, a, a);
    }

    public static Vec3b add(Vec3b res, int a, Vec3b b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3b add(Vec3b res, byte aX, byte aY, byte aZ, Vec3b b) {
        return BasicOperators.add(res, b, (int) aX, aY, aZ);
    }

    public static Vec3b add(Vec3b res, int aX, int aY, int aZ, Vec3b b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec3d add_(double a, Vec3d b) {
        return BasicOperators.add(new Vec3d(), b, a, a, a);
    }

    public static Vec3d add(double a, Vec3d b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3d add(Vec3d res, double a, Vec3d b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3d add(Vec3d res, double aX, double aY, double aZ, Vec3d b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec3i add_(int a, Vec3i b) {
        return BasicOperators.add(new Vec3i(), b, a, a, a);
    }

    public static Vec3i add(int a, Vec3i b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3i add(Vec3i res, int a, Vec3i b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3i add(Vec3i res, int aX, int aY, int aZ, Vec3i b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec3l add_(long a, Vec3l b) {
        return BasicOperators.add(new Vec3l(), b, a, a, a);
    }

    public static Vec3l add(long a, Vec3l b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3l add(Vec3l res, long a, Vec3l b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3l add(Vec3l res, long aX, long aY, long aZ, Vec3l b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec3s add_(short a, Vec3s b) {
        return BasicOperators.add(new Vec3s(), b, a, a, a);
    }

    public static Vec3s add(short a, Vec3s b) {
        return BasicOperators.add(b, b, a, a, a);
    }

    public static Vec3s add(Vec3s res, short a, Vec3s b) {
        return BasicOperators.add(res, b, a, a, a);
    }

    public static Vec3s add(Vec3s res, short aX, short aY, short aZ, Vec3s b) {
        return BasicOperators.add(res, b, aX, aY, aZ);
    }

    public static Vec4 add_(float a, Vec4 b) {
        return BasicOperators.add(new Vec4(), b, a, a, a, a);
    }

    public static Vec4 add(float a, Vec4 b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4 add(Vec4 res, float a, Vec4 b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4 add(Vec4 res, float aX, float aY, float aZ, float aW, Vec4 b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec4b add_(byte a, Vec4b b) {
        return BasicOperators.add(new Vec4b(), b, (int) a, a, a, a);
    }

    public static Vec4b add_(int a, Vec4b b) {
        return BasicOperators.add(new Vec4b(), b, a, a, a, a);
    }

    public static Vec4b add(byte a, Vec4b b) {
        return BasicOperators.add(b, b, (int) a, a, a, a);
    }

    public static Vec4b add(int a, Vec4b b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4b add(Vec4b res, byte a, Vec4b b) {
        return BasicOperators.add(res, b, (int) a, a, a, a);
    }

    public static Vec4b add(Vec4b res, int a, Vec4b b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4b add(Vec4b res, byte aX, byte aY, byte aZ, byte aW, Vec4b b) {
        return BasicOperators.add(res, b, (int) aX, aY, aZ, aW);
    }

    public static Vec4b add(Vec4b res, int aX, int aY, int aZ, int aW, Vec4b b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec4d add_(double a, Vec4d b) {
        return BasicOperators.add(new Vec4d(), b, a, a, a, a);
    }

    public static Vec4d add(double a, Vec4d b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4d add(Vec4d res, double a, Vec4d b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4d add(Vec4d res, double aX, double aY, double aZ, double aW, Vec4d b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec4i add_(int a, Vec4i b) {
        return BasicOperators.add(new Vec4i(), b, a, a, a, a);
    }

    public static Vec4i add(int a, Vec4i b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4i add(Vec4i res, int a, Vec4i b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4i add(Vec4i res, int aX, int aY, int aZ, int aW, Vec4i b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec4l add_(long a, Vec4l b) {
        return BasicOperators.add(new Vec4l(), b, a, a, a, a);
    }

    public static Vec4l add(long a, Vec4l b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4l add(Vec4l res, long a, Vec4l b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4l add(Vec4l res, long aX, long aY, long aZ, long aW, Vec4l b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec4s add_(short a, Vec4s b) {
        return BasicOperators.add(new Vec4s(), b, a, a, a, a);
    }

    public static Vec4s add(short a, Vec4s b) {
        return BasicOperators.add(b, b, a, a, a, a);
    }

    public static Vec4s add(Vec4s res, short a, Vec4s b) {
        return BasicOperators.add(res, b, a, a, a, a);
    }

    public static Vec4s add(Vec4s res, short aX, short aY, short aZ, short aW, Vec4s b) {
        return BasicOperators.add(res, b, aX, aY, aZ, aW);
    }

    public static Vec2 sub_(float a, Vec2 b) {
        return sub(new Vec2(), a, a, b);
    }

    public static Vec2 sub(float a, Vec2 b) {
        return sub(b, a, a, b);
    }

    public static Vec2 sub(Vec2 res, float a, Vec2 b) {
        return sub(res, a, a, b);
    }

    public static Vec2 sub(Vec2 res, float aX, float aY, Vec2 b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        return res;
    }

    public static Vec2b sub_(byte a, Vec2b b) {
        return sub(new Vec2b(), (int) a, a, b);
    }

    public static Vec2b sub_(int a, Vec2b b) {
        return sub(new Vec2b(), a, a, b);
    }

    public static Vec2b sub(byte a, Vec2b b) {
        return sub(b, (int) a, a, b);
    }

    public static Vec2b sub(int a, Vec2b b) {
        return sub(b, a, a, b);
    }

    public static Vec2b sub(Vec2b res, byte a, Vec2b b) {
        return sub(res, (int) a, a, b);
    }

    public static Vec2b sub(Vec2b res, int a, Vec2b b) {
        return sub(res, a, a, b);
    }

    public static Vec2b sub(Vec2b res, byte aX, byte aY, Vec2b b) {
        return sub(res, (int) aX, aY, b);
    }

    public static Vec2b sub(Vec2b res, int aX, int aY, Vec2b b) {
        res.x = (byte) (aX - b.x);
        res.y = (byte) (aY - b.y);
        return res;
    }

    public static Vec2d sub_(double a, Vec2d b) {
        return sub(new Vec2d(), a, a, b);
    }

    public static Vec2d sub(double a, Vec2d b) {
        return sub(b, a, a, b);
    }

    public static Vec2d sub(Vec2d res, double a, Vec2d b) {
        return sub(res, a, a, b);
    }

    public static Vec2d sub(Vec2d res, double aX, double aY, Vec2d b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        return res;
    }

    public static Vec2i sub_(int a, Vec2i b) {
        return sub(new Vec2i(), a, a, b);
    }

    public static Vec2i sub(int a, Vec2i b) {
        return sub(b, a, a, b);
    }

    public static Vec2i sub(Vec2i res, int a, Vec2i b) {
        return sub(res, a, a, b);
    }

    public static Vec2i sub(Vec2i res, int aX, int aY, Vec2i b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        return res;
    }

    public static Vec2l sub_(long a, Vec2l b) {
        return sub(new Vec2l(), a, a, b);
    }

    public static Vec2l sub(long a, Vec2l b) {
        return sub(b, a, a, b);
    }

    public static Vec2l sub(Vec2l res, long a, Vec2l b) {
        return sub(res, a, a, b);
    }

    public static Vec2l sub(Vec2l res, long aX, long aY, Vec2l b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        return res;
    }

    public static Vec2s sub_(short a, Vec2s b) {
        return sub(new Vec2s(), a, a, b);
    }

    public static Vec2s sub(short a, Vec2s b) {
        return sub(b, a, a, b);
    }

    public static Vec2s sub(Vec2s res, short a, Vec2s b) {
        return sub(res, a, a, b);
    }

    public static Vec2s sub(Vec2s res, short aX, short aY, Vec2s b) {
        res.x = (short) (aX - b.x);
        res.y = (short) (aY - b.y);
        return res;
    }

    public static Vec3 sub_(float a, Vec3 b) {
        return sub(new Vec3(), a, a, a, b);
    }

    public static Vec3 sub(float a, Vec3 b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3 sub(Vec3 res, float a, Vec3 b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3 sub(Vec3 res, float aX, float aY, float aZ, Vec3 b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        return res;
    }

    public static Vec3b sub_(byte a, Vec3b b) {
        return sub(new Vec3b(), (int) a, a, a, b);
    }

    public static Vec3b sub_(int a, Vec3b b) {
        return sub(new Vec3b(), a, a, a, b);
    }

    public static Vec3b sub(byte a, Vec3b b) {
        return sub(b, (int) a, a, a, b);
    }

    public static Vec3b sub(int a, Vec3b b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3b sub(Vec3b res, byte a, Vec3b b) {
        return sub(res, (int) a, a, a, b);
    }

    public static Vec3b sub(Vec3b res, int a, Vec3b b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3b sub(Vec3b res, byte aX, byte aY, byte aZ, Vec3b b) {
        return sub(res, (int) aX, aY, aZ, b);
    }

    public static Vec3b sub(Vec3b res, int aX, int aY, int aZ, Vec3b b) {
        res.x = (byte) (aX - b.x);
        res.y = (byte) (aY - b.y);
        res.z = (byte) (aZ - b.z);
        return res;
    }

    public static Vec3d sub_(double a, Vec3d b) {
        return sub(new Vec3d(), a, a, a, b);
    }

    public static Vec3d sub(double a, Vec3d b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3d sub(Vec3d res, double a, Vec3d b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3d sub(Vec3d res, double aX, double aY, double aZ, Vec3d b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        return res;
    }

    public static Vec3i sub_(int a, Vec3i b) {
        return sub(new Vec3i(), a, a, a, b);
    }

    public static Vec3i sub(int a, Vec3i b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3i sub(Vec3i res, int a, Vec3i b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3i sub(Vec3i res, int aX, int aY, int aZ, Vec3i b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        return res;
    }

    public static Vec3l sub_(long a, Vec3l b) {
        return sub(new Vec3l(), a, a, a, b);
    }

    public static Vec3l sub(long a, Vec3l b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3l sub(Vec3l res, long a, Vec3l b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3l sub(Vec3l res, long aX, long aY, long aZ, Vec3l b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        return res;
    }

    public static Vec3s sub_(short a, Vec3s b) {
        return sub(new Vec3s(), a, a, a, b);
    }

    public static Vec3s sub(short a, Vec3s b) {
        return sub(b, a, a, a, b);
    }

    public static Vec3s sub(Vec3s res, short a, Vec3s b) {
        return sub(res, a, a, a, b);
    }

    public static Vec3s sub(Vec3s res, short aX, short aY, short aZ, Vec3s b) {
        res.x = (short) (aX - b.x);
        res.y = (short) (aY - b.y);
        res.z = (short) (aZ - b.z);
        return res;
    }

    public static Vec4 sub_(float a, Vec4 b) {
        return sub(new Vec4(), a, a, a, a, b);
    }

    public static Vec4 sub(float a, Vec4 b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4 sub(Vec4 res, float a, Vec4 b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4 sub(Vec4 res, float aX, float aY, float aZ, float aW, Vec4 b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        res.w = aW - b.w;
        return res;
    }

    public static Vec4b sub_(byte a, Vec4b b) {
        return sub(new Vec4b(), (int) a, a, a, a, b);
    }

    public static Vec4b sub_(int a, Vec4b b) {
        return sub(new Vec4b(), a, a, a, a, b);
    }

    public static Vec4b sub(byte a, Vec4b b) {
        return sub(b, (int) a, a, a, a, b);
    }

    public static Vec4b sub(int a, Vec4b b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4b sub(Vec4b res, byte a, Vec4b b) {
        return sub(res, (int) a, a, a, a, b);
    }

    public static Vec4b sub(Vec4b res, int a, Vec4b b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4b sub(Vec4b res, byte aX, byte aY, byte aZ, byte aW, Vec4b b) {
        return sub(res, (int) aX, aY, aZ, aW, b);
    }

    public static Vec4b sub(Vec4b res, int aX, int aY, int aZ, int aW, Vec4b b) {
        res.x = (byte) (aX - b.x);
        res.y = (byte) (aY - b.y);
        res.z = (byte) (aZ - b.z);
        res.w = (byte) (aW - b.w);
        return res;
    }

    public static Vec4d sub_(double a, Vec4d b) {
        return sub(new Vec4d(), a, a, a, a, b);
    }

    public static Vec4d sub(double a, Vec4d b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4d sub(Vec4d res, double a, Vec4d b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4d sub(Vec4d res, double aX, double aY, double aZ, double aW, Vec4d b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        res.w = aW - b.w;
        return res;
    }

    public static Vec4i sub_(int a, Vec4i b) {
        return sub(new Vec4i(), a, a, a, a, b);
    }

    public static Vec4i sub(int a, Vec4i b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4i sub(Vec4i res, int a, Vec4i b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4i sub(Vec4i res, int aX, int aY, int aZ, int aW, Vec4i b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        res.w = aW - b.w;
        return res;
    }

    public static Vec4l sub_(long a, Vec4l b) {
        return sub(new Vec4l(), a, a, a, a, b);
    }

    public static Vec4l sub(long a, Vec4l b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4l sub(Vec4l res, long a, Vec4l b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4l sub(Vec4l res, long aX, long aY, long aZ, long aW, Vec4l b) {
        res.x = aX - b.x;
        res.y = aY - b.y;
        res.z = aZ - b.z;
        res.w = aW - b.w;
        return res;
    }

    public static Vec4s sub_(short a, Vec4s b) {
        return sub(new Vec4s(), a, a, a, a, b);
    }

    public static Vec4s sub(short a, Vec4s b) {
        return sub(b, a, a, a, a, b);
    }

    public static Vec4s sub(Vec4s res, short a, Vec4s b) {
        return sub(res, a, a, a, a, b);
    }

    public static Vec4s sub(Vec4s res, short aX, short aY, short aZ, short aW, Vec4s b) {
        res.x = (short) (aX - b.x);
        res.y = (short) (aY - b.y);
        res.z = (short) (aZ - b.z);
        res.w = (short) (aW - b.w);
        return res;
    }

    public static Vec2 mul_(float a, Vec2 b) {
        return BasicOperators.mul(new Vec2(), b, a, a);
    }

    public static Vec2 mul(float a, Vec2 b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2 mul(Vec2 res, float a, Vec2 b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2 mul(Vec2 res, float aX, float aY, Vec2 b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec2b mul_(byte a, Vec2b b) {
        return BasicOperators.mul(new Vec2b(), b, (int) a, a);
    }

    public static Vec2b mul_(int a, Vec2b b) {
        return BasicOperators.mul(new Vec2b(), b, a, a);
    }

    public static Vec2b mul(byte a, Vec2b b) {
        return BasicOperators.mul(b, b, (int) a, a);
    }

    public static Vec2b mul(int a, Vec2b b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2b mul(Vec2b res, byte a, Vec2b b) {
        return BasicOperators.mul(res, b, (int) a, a);
    }

    public static Vec2b mul(Vec2b res, int a, Vec2b b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2b mul(Vec2b res, byte aX, byte aY, Vec2b b) {
        return BasicOperators.mul(res, b, (int) aX, aY);
    }

    public static Vec2b mul(Vec2b res, int aX, int aY, Vec2b b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec2d mul_(double a, Vec2d b) {
        return BasicOperators.mul(new Vec2d(), b, a, a);
    }

    public static Vec2d mul(double a, Vec2d b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2d mul(Vec2d res, double a, Vec2d b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2d mul(Vec2d res, double aX, double aY, Vec2d b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec2i mul_(int a, Vec2i b) {
        return BasicOperators.mul(new Vec2i(), b, a, a);
    }

    public static Vec2i mul(int a, Vec2i b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2i mul(Vec2i res, int a, Vec2i b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2i mul(Vec2i res, int aX, int aY, Vec2i b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec2l mul_(long a, Vec2l b) {
        return BasicOperators.mul(new Vec2l(), b, a, a);
    }

    public static Vec2l mul(long a, Vec2l b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2l mul(Vec2l res, long a, Vec2l b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2l mul(Vec2l res, long aX, long aY, Vec2l b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec2s mul_(short a, Vec2s b) {
        return BasicOperators.mul(new Vec2s(), b, a, a);
    }

    public static Vec2s mul(short a, Vec2s b) {
        return BasicOperators.mul(b, b, a, a);
    }

    public static Vec2s mul(Vec2s res, short a, Vec2s b) {
        return BasicOperators.mul(res, b, a, a);
    }

    public static Vec2s mul(Vec2s res, short aX, short aY, Vec2s b) {
        return BasicOperators.mul(res, b, aX, aY);
    }

    public static Vec3 mul_(float a, Vec3 b) {
        return BasicOperators.mul(new Vec3(), b, a, a, a);
    }

    public static Vec3 mul(float a, Vec3 b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3 mul(Vec3 res, float a, Vec3 b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3 mul(Vec3 res, float aX, float aY, float aZ, Vec3 b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec3b mul_(byte a, Vec3b b) {
        return BasicOperators.mul(new Vec3b(), b, (int) a, a, a);
    }

    public static Vec3b mul_(int a, Vec3b b) {
        return BasicOperators.mul(new Vec3b(), b, a, a, a);
    }

    public static Vec3b mul(byte a, Vec3b b) {
        return BasicOperators.mul(b, b, (int) a, a, a);
    }

    public static Vec3b mul(int a, Vec3b b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3b mul(Vec3b res, byte a, Vec3b b) {
        return BasicOperators.mul(res, b, (int) a, a, a);
    }

    public static Vec3b mul(Vec3b res, int a, Vec3b b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3b mul(Vec3b res, byte aX, byte aY, byte aZ, Vec3b b) {
        return BasicOperators.mul(res, b, (int) aX, aY, aZ);
    }

    public static Vec3b mul(Vec3b res, int aX, int aY, int aZ, Vec3b b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec3d mul_(double a, Vec3d b) {
        return BasicOperators.mul(new Vec3d(), b, a, a, a);
    }

    public static Vec3d mul(double a, Vec3d b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3d mul(Vec3d res, double a, Vec3d b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3d mul(Vec3d res, double aX, double aY, double aZ, Vec3d b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec3i mul_(int a, Vec3i b) {
        return BasicOperators.mul(new Vec3i(), b, a, a, a);
    }

    public static Vec3i mul(int a, Vec3i b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3i mul(Vec3i res, int a, Vec3i b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3i mul(Vec3i res, int aX, int aY, int aZ, Vec3i b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec3l mul_(long a, Vec3l b) {
        return BasicOperators.mul(new Vec3l(), b, a, a, a);
    }

    public static Vec3l mul(long a, Vec3l b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3l mul(Vec3l res, long a, Vec3l b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3l mul(Vec3l res, long aX, long aY, long aZ, Vec3l b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec3s mul_(short a, Vec3s b) {
        return BasicOperators.mul(new Vec3s(), b, a, a, a);
    }

    public static Vec3s mul(short a, Vec3s b) {
        return BasicOperators.mul(b, b, a, a, a);
    }

    public static Vec3s mul(Vec3s res, short a, Vec3s b) {
        return BasicOperators.mul(res, b, a, a, a);
    }

    public static Vec3s mul(Vec3s res, short aX, short aY, short aZ, Vec3s b) {
        return BasicOperators.mul(res, b, aX, aY, aZ);
    }

    public static Vec4 mul_(float a, Vec4 b) {
        return BasicOperators.mul(new Vec4(), b, a, a, a, a);
    }

    public static Vec4 mul(float a, Vec4 b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4 mul(Vec4 res, float a, Vec4 b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4 mul(Vec4 res, float aX, float aY, float aZ, float aW, Vec4 b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec4b mul_(byte a, Vec4b b) {
        return BasicOperators.mul(new Vec4b(), b, (int) a, a, a, a);
    }

    public static Vec4b mul_(int a, Vec4b b) {
        return BasicOperators.mul(new Vec4b(), b, a, a, a, a);
    }

    public static Vec4b mul(byte a, Vec4b b) {
        return BasicOperators.mul(b, b, (int) a, a, a, a);
    }

    public static Vec4b mul(int a, Vec4b b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4b mul(Vec4b res, byte a, Vec4b b) {
        return BasicOperators.mul(res, b, (int) a, a, a, a);
    }

    public static Vec4b mul(Vec4b res, int a, Vec4b b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4b mul(Vec4b res, byte aX, byte aY, byte aZ, byte aW, Vec4b b) {
        return BasicOperators.mul(res, b, (int) aX, aY, aZ, aW);
    }

    public static Vec4b mul(Vec4b res, int aX, int aY, int aZ, int aW, Vec4b b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec4d mul_(double a, Vec4d b) {
        return BasicOperators.mul(new Vec4d(), b, a, a, a, a);
    }

    public static Vec4d mul(double a, Vec4d b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4d mul(Vec4d res, double a, Vec4d b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4d mul(Vec4d res, double aX, double aY, double aZ, double aW, Vec4d b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec4i mul_(int a, Vec4i b) {
        return BasicOperators.mul(new Vec4i(), b, a, a, a, a);
    }

    public static Vec4i mul(int a, Vec4i b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4i mul(Vec4i res, int a, Vec4i b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4i mul(Vec4i res, int aX, int aY, int aZ, int aW, Vec4i b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec4l mul_(long a, Vec4l b) {
        return BasicOperators.mul(new Vec4l(), b, a, a, a, a);
    }

    public static Vec4l mul(long a, Vec4l b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4l mul(Vec4l res, long a, Vec4l b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4l mul(Vec4l res, long aX, long aY, long aZ, long aW, Vec4l b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec4s mul_(short a, Vec4s b) {
        return BasicOperators.mul(new Vec4s(), b, a, a, a, a);
    }

    public static Vec4s mul(short a, Vec4s b) {
        return BasicOperators.mul(b, b, a, a, a, a);
    }

    public static Vec4s mul(Vec4s res, short a, Vec4s b) {
        return BasicOperators.mul(res, b, a, a, a, a);
    }

    public static Vec4s mul(Vec4s res, short aX, short aY, short aZ, short aW, Vec4s b) {
        return BasicOperators.mul(res, b, aX, aY, aZ, aW);
    }

    public static Vec2 div_(float a, Vec2 b) {
        return div(new Vec2(), a, a, b);
    }

    public static Vec2 div(float a, Vec2 b) {
        return div(b, a, a, b);
    }

    public static Vec2 div(Vec2 res, float a, Vec2 b) {
        return div(res, a, a, b);
    }

    public static Vec2 div(Vec2 res, float aX, float aY, Vec2 b) {
        res.x = aX / b.x;
        res.y = aY / b.y;
        return res;
    }

    public static Vec2b div_(byte a, Vec2b b) {
        return div(new Vec2b(), (int) a, a, b);
    }

    public static Vec2b div_(int a, Vec2b b) {
        return div(new Vec2b(), a, a, b);
    }

    public static Vec2b div(byte a, Vec2b b) {
        return div(b, (int) a, a, b);
    }

    public static Vec2b div(int a, Vec2b b) {
        return div(b, a, a, b);
    }

    public static Vec2b div(Vec2b res, byte a, Vec2b b) {
        return div(res, (int) a, a, b);
    }

    public static Vec2b div(Vec2b res, int a, Vec2b b) {
        return div(res, a, a, b);
    }

    public static Vec2b div(Vec2b res, byte aX, byte aY, Vec2b b) {
        return div(res, (int) aX, aY, b);
    }

    public static Vec2b div(Vec2b res, int aX, int aY, Vec2b b) {
        res.x = (byte) (aX / b.x);
        res.y = (byte) (aY / b.y);
        return res;
    }

    public static Vec2d div_(double a, Vec2d b) {
        return div(new Vec2d(), a, a, b);
    }

    public static Vec2d div(double a, Vec2d b) {
        return div(b, a, a, b);
    }

    public static Vec2d div(Vec2d res, double a, Vec2d b) {
        return div(res, a, a, b);
    }

    public static Vec2d div(Vec2d res, double aX, double aY, Vec2d b) {
        res.x = aX / b.x;
        res.y = aY / b.y;
        return res;
    }

    public static Vec2i div_(int a, Vec2i b) {
        return div(new Vec2i(), a, a, b);
    }

    public static Vec2i div(int a, Vec2i b) {
        return div(b, a, a, b);
    }

    public static Vec2i div(Vec2i res, int a, Vec2i b) {
        return div(res, a, a, b);
    }

    public static Vec2i div(Vec2i res, int aX, int aY, Vec2i b) {
        res.x = aX / b.x;
        res.y = aY / b.y;
        return res;
    }

    public static Vec2l div_(long a, Vec2l b) {
        return div(new Vec2l(), a, a, b);
    }

    public static Vec2l div(long a, Vec2l b) {
        return div(b, a, a, b);
    }

    public static Vec2l div(Vec2l res, long a, Vec2l b) {
        return div(res, a, a, b);
    }

    public static Vec2l div(Vec2l res, long aX, long aY, Vec2l b) {
        res.x = aX / b.x;
        res.y = aY / b.y;
        return res;
    }

    public static Vec2s div_(short a, Vec2s b) {
        return div(new Vec2s(), a, a, b);
    }

    public static Vec2s div(short a, Vec2s b) {
        return div(b, a, a, b);
    }

    public static Vec2s div(Vec2s res, short a, Vec2s b) {
        return div(res, a, a, b);
    }

    public static Vec2s div(Vec2s res, short aX, short aY, Vec2s b) {
        res.x = (short) (aX / b.x);
        res.y = (short) (aY / b.y);
        return res;
    }

    public static Vec3 div_(float a, Vec3 b) {
        return BasicOperators.div(new Vec3(), b, a, a, a);
    }

    public static Vec3 div(float a, Vec3 b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3 div(Vec3 res, float a, Vec3 b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3 div(Vec3 res, float aX, float aY, float aZ, Vec3 b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec3b div_(byte a, Vec3b b) {
        return BasicOperators.div(new Vec3b(), b, (int) a, a, a);
    }

    public static Vec3b div_(int a, Vec3b b) {
        return BasicOperators.div(new Vec3b(), b, a, a, a);
    }

    public static Vec3b div(byte a, Vec3b b) {
        return BasicOperators.div(b, b, (int) a, a, a);
    }

    public static Vec3b div(int a, Vec3b b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3b div(Vec3b res, byte a, Vec3b b) {
        return BasicOperators.div(res, b, (int) a, a, a);
    }

    public static Vec3b div(Vec3b res, int a, Vec3b b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3b div(Vec3b res, byte aX, byte aY, byte aZ, Vec3b b) {
        return BasicOperators.div(res, b, (int) aX, aY, aZ);
    }

    public static Vec3b div(Vec3b res, int aX, int aY, int aZ, Vec3b b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec3d div_(double a, Vec3d b) {
        return BasicOperators.div(new Vec3d(), b, a, a, a);
    }

    public static Vec3d div(double a, Vec3d b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3d div(Vec3d res, double a, Vec3d b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3d div(Vec3d res, double aX, double aY, double aZ, Vec3d b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec3i div_(int a, Vec3i b) {
        return BasicOperators.div(new Vec3i(), b, a, a, a);
    }

    public static Vec3i div(int a, Vec3i b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3i div(Vec3i res, int a, Vec3i b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3i div(Vec3i res, int aX, int aY, int aZ, Vec3i b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec3l div_(long a, Vec3l b) {
        return BasicOperators.div(new Vec3l(), b, a, a, a);
    }

    public static Vec3l div(long a, Vec3l b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3l div(Vec3l res, long a, Vec3l b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3l div(Vec3l res, long aX, long aY, long aZ, Vec3l b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec3s div_(short a, Vec3s b) {
        return BasicOperators.div(new Vec3s(), b, a, a, a);
    }

    public static Vec3s div(short a, Vec3s b) {
        return BasicOperators.div(b, b, a, a, a);
    }

    public static Vec3s div(Vec3s res, short a, Vec3s b) {
        return BasicOperators.div(res, b, a, a, a);
    }

    public static Vec3s div(Vec3s res, short aX, short aY, short aZ, Vec3s b) {
        return BasicOperators.div(res, b, aX, aY, aZ);
    }

    public static Vec4 div_(float a, Vec4 b) {
        return BasicOperators.div(new Vec4(), b, a, a, a, a);
    }

    public static Vec4 div(float a, Vec4 b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4 div(Vec4 res, float a, Vec4 b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4 div(Vec4 res, float aX, float aY, float aZ, float aW, Vec4 b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }

    public static Vec4b div_(byte a, Vec4b b) {
        return BasicOperators.div(new Vec4b(), b, (int) a, a, a, a);
    }

    public static Vec4b div_(int a, Vec4b b) {
        return BasicOperators.div(new Vec4b(), b, a, a, a, a);
    }

    public static Vec4b div(byte a, Vec4b b) {
        return BasicOperators.div(b, b, (int) a, a, a, a);
    }

    public static Vec4b div(int a, Vec4b b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4b div(Vec4b res, byte a, Vec4b b) {
        return BasicOperators.div(res, b, (int) a, a, a, a);
    }

    public static Vec4b div(Vec4b res, int a, Vec4b b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4b div(Vec4b res, byte aX, byte aY, byte aZ, byte aW, Vec4b b) {
        return BasicOperators.div(res, b, (int) aX, aY, aZ, aW);
    }

    public static Vec4b div(Vec4b res, int aX, int aY, int aZ, int aW, Vec4b b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }

    public static Vec4d div_(double a, Vec4d b) {
        return BasicOperators.div(new Vec4d(), b, a, a, a, a);
    }

    public static Vec4d div(double a, Vec4d b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4d div(Vec4d res, double a, Vec4d b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4d div(Vec4d res, double aX, double aY, double aZ, double aW, Vec4d b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }

    public static Vec4i div_(int a, Vec4i b) {
        return BasicOperators.div(new Vec4i(), b, a, a, a, a);
    }

    public static Vec4i div(int a, Vec4i b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4i div(Vec4i res, int a, Vec4i b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4i div(Vec4i res, int aX, int aY, int aZ, int aW, Vec4i b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }

    public static Vec4l div_(long a, Vec4l b) {
        return BasicOperators.div(new Vec4l(), b, a, a, a, a);
    }

    public static Vec4l div(long a, Vec4l b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4l div(Vec4l res, long a, Vec4l b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4l div(Vec4l res, long aX, long aY, long aZ, long aW, Vec4l b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }

    public static Vec4s div_(short a, Vec4s b) {
        return BasicOperators.div(new Vec4s(), b, a, a, a, a);
    }

    public static Vec4s div(short a, Vec4s b) {
        return BasicOperators.div(b, b, a, a, a, a);
    }

    public static Vec4s div(Vec4s res, short a, Vec4s b) {
        return BasicOperators.div(res, b, a, a, a, a);
    }

    public static Vec4s div(Vec4s res, short aX, short aY, short aZ, short aW, Vec4s b) {
        return BasicOperators.div(res, b, aX, aY, aZ, aW);
    }
}
