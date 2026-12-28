/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package glm;

import glm.vec._2.b.Vec2b;
import glm.vec._2.i.Vec2i;
import glm.vec._2.l.Vec2l;
import glm.vec._2.s.Vec2s;
import glm.vec._3.b.Vec3b;
import glm.vec._3.i.Vec3i;
import glm.vec._3.l.Vec3l;
import glm.vec._3.s.Vec3s;
import glm.vec._4.b.Vec4b;
import glm.vec._4.i.Vec4i;
import glm.vec._4.l.Vec4l;
import glm.vec._4.s.Vec4s;

/**
 *
 * @author GBarbieri
 */
abstract class SpecialOperators extends BooleansOperators {

	public static Vec2b mod_(Vec2b a, byte b) {
		return mod(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b mod_(Vec2b a, int b) {
		return mod(new Vec2b(), a, b, b);
	}

	public static Vec2b mod_(Vec2b a, Vec2b b) {
		return mod(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b mod(Vec2b a, byte b) {
		return mod(a, a, (int) b, b);
	}

	public static Vec2b mod(Vec2b a, int b) {
		return mod(a, a, b, b);
	}

	public static Vec2b mod(Vec2b a, Vec2b b) {
		return mod(a, a, (int) b.x, b.y);
	}

	public static Vec2b mod(Vec2b res, Vec2b a, byte b) {
		return mod(res, a, (int) b, b);
	}

	public static Vec2b mod(Vec2b res, Vec2b a, int b) {
		return mod(res, a, b, b);
	}

	public static Vec2b mod(Vec2b res, Vec2b a, Vec2b b) {
		return mod(res, a, (int) b.x, b.y);
	}

	public static Vec2b mod(Vec2b res, Vec2b a, byte bX, byte bY) {
		return mod(res, a, (int) bX, bY);
	}

	public static Vec2b mod(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x % bX);
		res.y = (byte) (a.y % bY);
		return res;
	}

	public static Vec2i mod_(Vec2i a, int b) {
		return mod(new Vec2i(), a, b, b);
	}

	public static Vec2i mod_(Vec2i a, Vec2i b) {
		return mod(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i mod(Vec2i a, int b) {
		return mod(a, a, b, b);
	}

	public static Vec2i mod(Vec2i a, Vec2i b) {
		return mod(a, a, b.x, b.y);
	}

	public static Vec2i mod(Vec2i res, Vec2i a, int b) {
		return mod(res, a, b, b);
	}

	public static Vec2i mod(Vec2i res, Vec2i a, Vec2i b) {
		return mod(res, a, b.x, b.y);
	}

	public static Vec2i mod(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		return res;
	}

	public static Vec2l mod_(Vec2l a, long b) {
		return mod(new Vec2l(), a, b, b);
	}

	public static Vec2l mod_(Vec2l a, Vec2l b) {
		return mod(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l mod(Vec2l a, long b) {
		return mod(a, a, b, b);
	}

	public static Vec2l mod(Vec2l a, Vec2l b) {
		return mod(a, a, b.x, b.y);
	}

	public static Vec2l mod(Vec2l res, Vec2l a, long b) {
		return mod(res, a, b, b);
	}

	public static Vec2l mod(Vec2l res, Vec2l a, Vec2l b) {
		return mod(res, a, b.x, b.y);
	}

	public static Vec2l mod(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		return res;
	}

	public static Vec2s mod_(Vec2s a, short b) {
		return mod(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s mod_(Vec2s a, int b) {
		return mod(new Vec2s(), a, b, b);
	}

	public static Vec2s mod_(Vec2s a, Vec2s b) {
		return mod(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s mod(Vec2s a, short b) {
		return mod(a, a, (int) b, b);
	}

	public static Vec2s mod(Vec2s a, int b) {
		return mod(a, a, b, b);
	}

	public static Vec2s mod(Vec2s a, Vec2s b) {
		return mod(a, a, (int) b.x, b.y);
	}

	public static Vec2s mod(Vec2s res, Vec2s a, short b) {
		return mod(res, a, (int) b, b);
	}

	public static Vec2s mod(Vec2s res, Vec2s a, int b) {
		return mod(res, a, b, b);
	}

	public static Vec2s mod(Vec2s res, Vec2s a, Vec2s b) {
		return mod(res, a, (int) b.x, b.y);
	}

	public static Vec2s mod(Vec2s res, Vec2s a, short bX, short bY) {
		return mod(res, a, (int) bX, bY);
	}

	public static Vec2s mod(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x % bX);
		res.y = (short) (a.y % bY);
		return res;
	}

	public static Vec3b mod_(Vec3b a, byte b) {
		return mod(new Vec3b(), a, b, b, b);
	}

	public static Vec3b mod_(Vec3b a, int b) {
		return mod(new Vec3b(), a, b, b, b);
	}

	public static Vec3b mod_(Vec3b a, Vec3b b) {
		return mod(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b mod(Vec3b a, byte b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3b mod(Vec3b a, int b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3b mod(Vec3b a, Vec3b b) {
		return mod(a, a, b.x, b.y, b.z);
	}

	public static Vec3b mod(Vec3b res, Vec3b a, byte b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3b mod(Vec3b res, Vec3b a, int b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3b mod(Vec3b res, Vec3b a, Vec3b b) {
		return mod(res, a, b.x, b.y, b.z);
	}

	public static Vec3b mod(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return mod(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b mod(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x % bX);
		res.y = (byte) (a.y % bY);
		res.z = (byte) (a.z % bZ);
		return res;
	}

	public static Vec3i mod_(Vec3i a, int b) {
		return mod(new Vec3i(), a, b, b, b);
	}

	public static Vec3i mod_(Vec3i a, Vec3i b) {
		return mod(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i mod(Vec3i a, int b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3i mod(Vec3i a, Vec3i b) {
		return mod(a, a, b.x, b.y, b.z);
	}

	public static Vec3i mod(Vec3i res, Vec3i a, int b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3i mod(Vec3i res, Vec3i a, Vec3i b) {
		return mod(res, a, b.x, b.y, b.z);
	}

	public static Vec3i mod(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		res.z = a.z % bZ;
		return res;
	}

	public static Vec3l mod_(Vec3l a, long b) {
		return mod(new Vec3l(), a, b, b, b);
	}

	public static Vec3l mod_(Vec3l a, Vec3l b) {
		return mod(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l mod(Vec3l a, long b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3l mod(Vec3l a, Vec3l b) {
		return mod(a, a, b.x, b.y, b.z);
	}

	public static Vec3l mod(Vec3l res, Vec3l a, long b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3l mod(Vec3l res, Vec3l a, Vec3l b) {
		return mod(res, a, b.x, b.y, b.z);
	}

	public static Vec3l mod(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		res.z = a.z % bZ;
		return res;
	}

	public static Vec3s mod_(Vec3s a, short b) {
		return mod(new Vec3s(), a, b, b, b);
	}

	public static Vec3s mod_(Vec3s a, int b) {
		return mod(new Vec3s(), a, b, b, b);
	}

	public static Vec3s mod_(Vec3s a, Vec3s b) {
		return mod(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s mod(Vec3s a, short b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3s mod(Vec3s a, int b) {
		return mod(a, a, b, b, b);
	}

	public static Vec3s mod(Vec3s a, Vec3s b) {
		return mod(a, a, b.x, b.y, b.z);
	}

	public static Vec3s mod(Vec3s res, Vec3s a, short b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3s mod(Vec3s res, Vec3s a, int b) {
		return mod(res, a, b, b, b);
	}

	public static Vec3s mod(Vec3s res, Vec3s a, Vec3s b) {
		return mod(res, a, b.x, b.y, b.z);
	}

	public static Vec3s mod(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return mod(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s mod(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x % bX);
		res.y = (short) (a.y % bY);
		res.z = (short) (a.z % bZ);
		return res;
	}

	public static Vec4b mod_(Vec4b a, byte b) {
		return mod(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b mod_(Vec4b a, int b) {
		return mod(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b mod_(Vec4b a, Vec4b b) {
		return mod(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b mod(Vec4b a, byte b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4b mod(Vec4b a, int b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4b mod(Vec4b a, Vec4b b) {
		return mod(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b mod(Vec4b res, Vec4b a, byte b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4b mod(Vec4b res, Vec4b a, int b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4b mod(Vec4b res, Vec4b a, Vec4b b) {
		return mod(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b mod(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return mod(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b mod(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x % bX);
		res.y = (byte) (a.y % bY);
		res.z = (byte) (a.z % bZ);
		res.w = (byte) (a.w % bW);
		return res;
	}

	public static Vec4i mod_(Vec4i a, int b) {
		return mod(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i mod_(Vec4i a, Vec4i b) {
		return mod(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i mod(Vec4i a, int b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4i mod(Vec4i a, Vec4i b) {
		return mod(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i mod(Vec4i res, Vec4i a, int b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4i mod(Vec4i res, Vec4i a, Vec4i b) {
		return mod(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i mod(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		res.z = a.z % bZ;
		res.w = a.w % bW;
		return res;
	}

	public static Vec4l mod_(Vec4l a, long b) {
		return mod(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l mod_(Vec4l a, Vec4l b) {
		return mod(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l mod(Vec4l a, long b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4l mod(Vec4l a, Vec4l b) {
		return mod(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l mod(Vec4l res, Vec4l a, long b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4l mod(Vec4l res, Vec4l a, Vec4l b) {
		return mod(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l mod(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x % bX;
		res.y = a.y % bY;
		res.z = a.z % bZ;
		res.w = a.w % bW;
		return res;
	}

	public static Vec4s mod_(Vec4s a, short b) {
		return mod(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s mod_(Vec4s a, int b) {
		return mod(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s mod_(Vec4s a, Vec4s b) {
		return mod(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s mod(Vec4s a, short b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4s mod(Vec4s a, int b) {
		return mod(a, a, b, b, b, b);
	}

	public static Vec4s mod(Vec4s a, Vec4s b) {
		return mod(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s mod(Vec4s res, Vec4s a, short b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4s mod(Vec4s res, Vec4s a, int b) {
		return mod(res, a, b, b, b, b);
	}

	public static Vec4s mod(Vec4s res, Vec4s a, Vec4s b) {
		return mod(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s mod(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return mod(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s mod(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x % bX);
		res.y = (short) (a.y % bY);
		res.z = (short) (a.z % bZ);
		res.w = (short) (a.w % bW);
		return res;
	}

	public static Vec2b and_(Vec2b a, byte b) {
		return and(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b and_(Vec2b a, int b) {
		return and(new Vec2b(), a, b, b);
	}

	public static Vec2b and_(Vec2b a, Vec2b b) {
		return and(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b and(Vec2b a, byte b) {
		return and(a, a, (int) b, b);
	}

	public static Vec2b and(Vec2b a, int b) {
		return and(a, a, b, b);
	}

	public static Vec2b and(Vec2b a, Vec2b b) {
		return and(a, a, (int) b.x, b.y);
	}

	public static Vec2b and(Vec2b res, Vec2b a, byte b) {
		return and(res, a, (int) b, b);
	}

	public static Vec2b and(Vec2b res, Vec2b a, int b) {
		return and(res, a, b, b);
	}

	public static Vec2b and(Vec2b res, Vec2b a, Vec2b b) {
		return and(res, a, (int) b.x, b.y);
	}

	public static Vec2b and(Vec2b res, Vec2b a, byte bX, byte bY) {
		return and(res, a, (int) bX, bY);
	}

	public static Vec2b and(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x & bX);
		res.y = (byte) (a.y & bY);
		return res;
	}

	public static Vec2i and_(Vec2i a, int b) {
		return and(new Vec2i(), a, b, b);
	}

	public static Vec2i and_(Vec2i a, Vec2i b) {
		return and(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i and(Vec2i a, int b) {
		return and(a, a, b, b);
	}

	public static Vec2i and(Vec2i a, Vec2i b) {
		return and(a, a, b.x, b.y);
	}

	public static Vec2i and(Vec2i res, Vec2i a, int b) {
		return and(res, a, b, b);
	}

	public static Vec2i and(Vec2i res, Vec2i a, Vec2i b) {
		return and(res, a, b.x, b.y);
	}

	public static Vec2i and(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		return res;
	}

	public static Vec2l and_(Vec2l a, long b) {
		return and(new Vec2l(), a, b, b);
	}

	public static Vec2l and_(Vec2l a, Vec2l b) {
		return and(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l and(Vec2l a, long b) {
		return and(a, a, b, b);
	}

	public static Vec2l and(Vec2l a, Vec2l b) {
		return and(a, a, b.x, b.y);
	}

	public static Vec2l and(Vec2l res, Vec2l a, long b) {
		return and(res, a, b, b);
	}

	public static Vec2l and(Vec2l res, Vec2l a, Vec2l b) {
		return and(res, a, b.x, b.y);
	}

	public static Vec2l and(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		return res;
	}

	public static Vec2s and_(Vec2s a, short b) {
		return and(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s and_(Vec2s a, int b) {
		return and(new Vec2s(), a, b, b);
	}

	public static Vec2s and_(Vec2s a, Vec2s b) {
		return and(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s and(Vec2s a, short b) {
		return and(a, a, (int) b, b);
	}

	public static Vec2s and(Vec2s a, int b) {
		return and(a, a, b, b);
	}

	public static Vec2s and(Vec2s a, Vec2s b) {
		return and(a, a, (int) b.x, b.y);
	}

	public static Vec2s and(Vec2s res, Vec2s a, short b) {
		return and(res, a, (int) b, b);
	}

	public static Vec2s and(Vec2s res, Vec2s a, int b) {
		return and(res, a, b, b);
	}

	public static Vec2s and(Vec2s res, Vec2s a, Vec2s b) {
		return and(res, a, (int) b.x, b.y);
	}

	public static Vec2s and(Vec2s res, Vec2s a, short bX, short bY) {
		return and(res, a, (int) bX, bY);
	}

	public static Vec2s and(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x & bX);
		res.y = (short) (a.y & bY);
		return res;
	}

	public static Vec3b and_(Vec3b a, byte b) {
		return and(new Vec3b(), a, b, b, b);
	}

	public static Vec3b and_(Vec3b a, int b) {
		return and(new Vec3b(), a, b, b, b);
	}

	public static Vec3b and_(Vec3b a, Vec3b b) {
		return and(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b and(Vec3b a, byte b) {
		return and(a, a, b, b, b);
	}

	public static Vec3b and(Vec3b a, int b) {
		return and(a, a, b, b, b);
	}

	public static Vec3b and(Vec3b a, Vec3b b) {
		return and(a, a, b.x, b.y, b.z);
	}

	public static Vec3b and(Vec3b res, Vec3b a, byte b) {
		return and(res, a, b, b, b);
	}

	public static Vec3b and(Vec3b res, Vec3b a, int b) {
		return and(res, a, b, b, b);
	}

	public static Vec3b and(Vec3b res, Vec3b a, Vec3b b) {
		return and(res, a, b.x, b.y, b.z);
	}

	public static Vec3b and(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return and(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b and(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x & bX);
		res.y = (byte) (a.y & bY);
		res.z = (byte) (a.z & bZ);
		return res;
	}

	public static Vec3i and_(Vec3i a, int b) {
		return and(new Vec3i(), a, b, b, b);
	}

	public static Vec3i and_(Vec3i a, Vec3i b) {
		return and(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i and(Vec3i a, int b) {
		return and(a, a, b, b, b);
	}

	public static Vec3i and(Vec3i a, Vec3i b) {
		return and(a, a, b.x, b.y, b.z);
	}

	public static Vec3i and(Vec3i res, Vec3i a, int b) {
		return and(res, a, b, b, b);
	}

	public static Vec3i and(Vec3i res, Vec3i a, Vec3i b) {
		return and(res, a, b.x, b.y, b.z);
	}

	public static Vec3i and(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		res.z = a.z & bZ;
		return res;
	}

	public static Vec3l and_(Vec3l a, long b) {
		return and(new Vec3l(), a, b, b, b);
	}

	public static Vec3l and_(Vec3l a, Vec3l b) {
		return and(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l and(Vec3l a, long b) {
		return and(a, a, b, b, b);
	}

	public static Vec3l and(Vec3l a, Vec3l b) {
		return and(a, a, b.x, b.y, b.z);
	}

	public static Vec3l and(Vec3l res, Vec3l a, long b) {
		return and(res, a, b, b, b);
	}

	public static Vec3l and(Vec3l res, Vec3l a, Vec3l b) {
		return and(res, a, b.x, b.y, b.z);
	}

	public static Vec3l and(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		res.z = a.z & bZ;
		return res;
	}

	public static Vec3s and_(Vec3s a, short b) {
		return and(new Vec3s(), a, b, b, b);
	}

	public static Vec3s and_(Vec3s a, int b) {
		return and(new Vec3s(), a, b, b, b);
	}

	public static Vec3s and_(Vec3s a, Vec3s b) {
		return and(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s and(Vec3s a, short b) {
		return and(a, a, b, b, b);
	}

	public static Vec3s and(Vec3s a, int b) {
		return and(a, a, b, b, b);
	}

	public static Vec3s and(Vec3s a, Vec3s b) {
		return and(a, a, b.x, b.y, b.z);
	}

	public static Vec3s and(Vec3s res, Vec3s a, short b) {
		return and(res, a, b, b, b);
	}

	public static Vec3s and(Vec3s res, Vec3s a, int b) {
		return and(res, a, b, b, b);
	}

	public static Vec3s and(Vec3s res, Vec3s a, Vec3s b) {
		return and(res, a, b.x, b.y, b.z);
	}

	public static Vec3s and(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return and(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s and(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x & bX);
		res.y = (short) (a.y & bY);
		res.z = (short) (a.z & bZ);
		return res;
	}

	public static Vec4b and_(Vec4b a, byte b) {
		return and(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b and_(Vec4b a, int b) {
		return and(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b and_(Vec4b a, Vec4b b) {
		return and(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b and(Vec4b a, byte b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4b and(Vec4b a, int b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4b and(Vec4b a, Vec4b b) {
		return and(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b and(Vec4b res, Vec4b a, byte b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4b and(Vec4b res, Vec4b a, int b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4b and(Vec4b res, Vec4b a, Vec4b b) {
		return and(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b and(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return and(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b and(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x & bX);
		res.y = (byte) (a.y & bY);
		res.z = (byte) (a.z & bZ);
		res.w = (byte) (a.w & bW);
		return res;
	}

	public static Vec4i and_(Vec4i a, int b) {
		return and(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i and_(Vec4i a, Vec4i b) {
		return and(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i and(Vec4i a, int b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4i and(Vec4i a, Vec4i b) {
		return and(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i and(Vec4i res, Vec4i a, int b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4i and(Vec4i res, Vec4i a, Vec4i b) {
		return and(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i and(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		res.z = a.z & bZ;
		res.w = a.w & bW;
		return res;
	}

	public static Vec4l and_(Vec4l a, long b) {
		return and(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l and_(Vec4l a, Vec4l b) {
		return and(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l and(Vec4l a, long b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4l and(Vec4l a, Vec4l b) {
		return and(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l and(Vec4l res, Vec4l a, long b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4l and(Vec4l res, Vec4l a, Vec4l b) {
		return and(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l and(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x & bX;
		res.y = a.y & bY;
		res.z = a.z & bZ;
		res.w = a.w & bW;
		return res;
	}

	public static Vec4s and_(Vec4s a, short b) {
		return and(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s and_(Vec4s a, int b) {
		return and(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s and_(Vec4s a, Vec4s b) {
		return and(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s and(Vec4s a, short b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4s and(Vec4s a, int b) {
		return and(a, a, b, b, b, b);
	}

	public static Vec4s and(Vec4s a, Vec4s b) {
		return and(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s and(Vec4s res, Vec4s a, short b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4s and(Vec4s res, Vec4s a, int b) {
		return and(res, a, b, b, b, b);
	}

	public static Vec4s and(Vec4s res, Vec4s a, Vec4s b) {
		return and(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s and(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return and(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s and(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x & bX);
		res.y = (short) (a.y & bY);
		res.z = (short) (a.z & bZ);
		res.w = (short) (a.w & bW);
		return res;
	}

	public static Vec2b or_(Vec2b a, byte b) {
		return or(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b or_(Vec2b a, int b) {
		return or(new Vec2b(), a, b, b);
	}

	public static Vec2b or_(Vec2b a, Vec2b b) {
		return or(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b or(Vec2b a, byte b) {
		return or(a, a, (int) b, b);
	}

	public static Vec2b or(Vec2b a, int b) {
		return or(a, a, b, b);
	}

	public static Vec2b or(Vec2b a, Vec2b b) {
		return or(a, a, (int) b.x, b.y);
	}

	public static Vec2b or(Vec2b res, Vec2b a, byte b) {
		return or(res, a, (int) b, b);
	}

	public static Vec2b or(Vec2b res, Vec2b a, int b) {
		return or(res, a, b, b);
	}

	public static Vec2b or(Vec2b res, Vec2b a, Vec2b b) {
		return or(res, a, (int) b.x, b.y);
	}

	public static Vec2b or(Vec2b res, Vec2b a, byte bX, byte bY) {
		return or(res, a, (int) bX, bY);
	}

	public static Vec2b or(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x | bX);
		res.y = (byte) (a.y | bY);
		return res;
	}

	public static Vec2i or_(Vec2i a, int b) {
		return or(new Vec2i(), a, b, b);
	}

	public static Vec2i or_(Vec2i a, Vec2i b) {
		return or(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i or(Vec2i a, int b) {
		return or(a, a, b, b);
	}

	public static Vec2i or(Vec2i a, Vec2i b) {
		return or(a, a, b.x, b.y);
	}

	public static Vec2i or(Vec2i res, Vec2i a, int b) {
		return or(res, a, b, b);
	}

	public static Vec2i or(Vec2i res, Vec2i a, Vec2i b) {
		return or(res, a, b.x, b.y);
	}

	public static Vec2i or(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		return res;
	}

	public static Vec2l or_(Vec2l a, long b) {
		return or(new Vec2l(), a, b, b);
	}

	public static Vec2l or_(Vec2l a, Vec2l b) {
		return or(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l or(Vec2l a, long b) {
		return or(a, a, b, b);
	}

	public static Vec2l or(Vec2l a, Vec2l b) {
		return or(a, a, b.x, b.y);
	}

	public static Vec2l or(Vec2l res, Vec2l a, long b) {
		return or(res, a, b, b);
	}

	public static Vec2l or(Vec2l res, Vec2l a, Vec2l b) {
		return or(res, a, b.x, b.y);
	}

	public static Vec2l or(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		return res;
	}

	public static Vec2s or_(Vec2s a, short b) {
		return or(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s or_(Vec2s a, int b) {
		return or(new Vec2s(), a, b, b);
	}

	public static Vec2s or_(Vec2s a, Vec2s b) {
		return or(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s or(Vec2s a, short b) {
		return or(a, a, (int) b, b);
	}

	public static Vec2s or(Vec2s a, int b) {
		return or(a, a, b, b);
	}

	public static Vec2s or(Vec2s a, Vec2s b) {
		return or(a, a, (int) b.x, b.y);
	}

	public static Vec2s or(Vec2s res, Vec2s a, short b) {
		return or(res, a, (int) b, b);
	}

	public static Vec2s or(Vec2s res, Vec2s a, int b) {
		return or(res, a, b, b);
	}

	public static Vec2s or(Vec2s res, Vec2s a, Vec2s b) {
		return or(res, a, (int) b.x, b.y);
	}

	public static Vec2s or(Vec2s res, Vec2s a, short bX, short bY) {
		return or(res, a, (int) bX, bY);
	}

	public static Vec2s or(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x | bX);
		res.y = (short) (a.y | bY);
		return res;
	}

	public static Vec3b or_(Vec3b a, byte b) {
		return or(new Vec3b(), a, b, b, b);
	}

	public static Vec3b or_(Vec3b a, int b) {
		return or(new Vec3b(), a, b, b, b);
	}

	public static Vec3b or_(Vec3b a, Vec3b b) {
		return or(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b or(Vec3b a, byte b) {
		return or(a, a, b, b, b);
	}

	public static Vec3b or(Vec3b a, int b) {
		return or(a, a, b, b, b);
	}

	public static Vec3b or(Vec3b a, Vec3b b) {
		return or(a, a, b.x, b.y, b.z);
	}

	public static Vec3b or(Vec3b res, Vec3b a, byte b) {
		return or(res, a, b, b, b);
	}

	public static Vec3b or(Vec3b res, Vec3b a, int b) {
		return or(res, a, b, b, b);
	}

	public static Vec3b or(Vec3b res, Vec3b a, Vec3b b) {
		return or(res, a, b.x, b.y, b.z);
	}

	public static Vec3b or(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return or(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b or(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x | bX);
		res.y = (byte) (a.y | bY);
		res.z = (byte) (a.z | bZ);
		return res;
	}

	public static Vec3i or_(Vec3i a, int b) {
		return or(new Vec3i(), a, b, b, b);
	}

	public static Vec3i or_(Vec3i a, Vec3i b) {
		return or(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i or(Vec3i a, int b) {
		return or(a, a, b, b, b);
	}

	public static Vec3i or(Vec3i a, Vec3i b) {
		return or(a, a, b.x, b.y, b.z);
	}

	public static Vec3i or(Vec3i res, Vec3i a, int b) {
		return or(res, a, b, b, b);
	}

	public static Vec3i or(Vec3i res, Vec3i a, Vec3i b) {
		return or(res, a, b.x, b.y, b.z);
	}

	public static Vec3i or(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		res.z = a.z | bZ;
		return res;
	}

	public static Vec3l or_(Vec3l a, long b) {
		return or(new Vec3l(), a, b, b, b);
	}

	public static Vec3l or_(Vec3l a, Vec3l b) {
		return or(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l or(Vec3l a, long b) {
		return or(a, a, b, b, b);
	}

	public static Vec3l or(Vec3l a, Vec3l b) {
		return or(a, a, b.x, b.y, b.z);
	}

	public static Vec3l or(Vec3l res, Vec3l a, long b) {
		return or(res, a, b, b, b);
	}

	public static Vec3l or(Vec3l res, Vec3l a, Vec3l b) {
		return or(res, a, b.x, b.y, b.z);
	}

	public static Vec3l or(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		res.z = a.z | bZ;
		return res;
	}

	public static Vec3s or_(Vec3s a, short b) {
		return or(new Vec3s(), a, b, b, b);
	}

	public static Vec3s or_(Vec3s a, int b) {
		return or(new Vec3s(), a, b, b, b);
	}

	public static Vec3s or_(Vec3s a, Vec3s b) {
		return or(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s or(Vec3s a, short b) {
		return or(a, a, b, b, b);
	}

	public static Vec3s or(Vec3s a, int b) {
		return or(a, a, b, b, b);
	}

	public static Vec3s or(Vec3s a, Vec3s b) {
		return or(a, a, b.x, b.y, b.z);
	}

	public static Vec3s or(Vec3s res, Vec3s a, short b) {
		return or(res, a, b, b, b);
	}

	public static Vec3s or(Vec3s res, Vec3s a, int b) {
		return or(res, a, b, b, b);
	}

	public static Vec3s or(Vec3s res, Vec3s a, Vec3s b) {
		return or(res, a, b.x, b.y, b.z);
	}

	public static Vec3s or(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return or(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s or(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x | bX);
		res.y = (short) (a.y | bY);
		res.z = (short) (a.z | bZ);
		return res;
	}

	public static Vec4b or_(Vec4b a, byte b) {
		return or(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b or_(Vec4b a, int b) {
		return or(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b or_(Vec4b a, Vec4b b) {
		return or(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b or(Vec4b a, byte b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4b or(Vec4b a, int b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4b or(Vec4b a, Vec4b b) {
		return or(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b or(Vec4b res, Vec4b a, byte b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4b or(Vec4b res, Vec4b a, int b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4b or(Vec4b res, Vec4b a, Vec4b b) {
		return or(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b or(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return or(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b or(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x | bX);
		res.y = (byte) (a.y | bY);
		res.z = (byte) (a.z | bZ);
		res.w = (byte) (a.w | bW);
		return res;
	}

	public static Vec4i or_(Vec4i a, int b) {
		return or(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i or_(Vec4i a, Vec4i b) {
		return or(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i or(Vec4i a, int b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4i or(Vec4i a, Vec4i b) {
		return or(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i or(Vec4i res, Vec4i a, int b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4i or(Vec4i res, Vec4i a, Vec4i b) {
		return or(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i or(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		res.z = a.z | bZ;
		res.w = a.w | bW;
		return res;
	}

	public static Vec4l or_(Vec4l a, long b) {
		return or(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l or_(Vec4l a, Vec4l b) {
		return or(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l or(Vec4l a, long b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4l or(Vec4l a, Vec4l b) {
		return or(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l or(Vec4l res, Vec4l a, long b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4l or(Vec4l res, Vec4l a, Vec4l b) {
		return or(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l or(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x | bX;
		res.y = a.y | bY;
		res.z = a.z | bZ;
		res.w = a.w | bW;
		return res;
	}

	public static Vec4s or_(Vec4s a, short b) {
		return or(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s or_(Vec4s a, int b) {
		return or(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s or_(Vec4s a, Vec4s b) {
		return or(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s or(Vec4s a, short b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4s or(Vec4s a, int b) {
		return or(a, a, b, b, b, b);
	}

	public static Vec4s or(Vec4s a, Vec4s b) {
		return or(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s or(Vec4s res, Vec4s a, short b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4s or(Vec4s res, Vec4s a, int b) {
		return or(res, a, b, b, b, b);
	}

	public static Vec4s or(Vec4s res, Vec4s a, Vec4s b) {
		return or(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s or(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return or(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s or(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x | bX);
		res.y = (short) (a.y | bY);
		res.z = (short) (a.z | bZ);
		res.w = (short) (a.w | bW);
		return res;
	}

	public static Vec2b xor_(Vec2b a, byte b) {
		return xor(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b xor_(Vec2b a, int b) {
		return xor(new Vec2b(), a, b, b);
	}

	public static Vec2b xor_(Vec2b a, Vec2b b) {
		return xor(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b xor(Vec2b a, byte b) {
		return xor(a, a, (int) b, b);
	}

	public static Vec2b xor(Vec2b a, int b) {
		return xor(a, a, b, b);
	}

	public static Vec2b xor(Vec2b a, Vec2b b) {
		return xor(a, a, (int) b.x, b.y);
	}

	public static Vec2b xor(Vec2b res, Vec2b a, byte b) {
		return xor(res, a, (int) b, b);
	}

	public static Vec2b xor(Vec2b res, Vec2b a, int b) {
		return xor(res, a, b, b);
	}

	public static Vec2b xor(Vec2b res, Vec2b a, Vec2b b) {
		return xor(res, a, (int) b.x, b.y);
	}

	public static Vec2b xor(Vec2b res, Vec2b a, byte bX, byte bY) {
		return xor(res, a, (int) bX, bY);
	}

	public static Vec2b xor(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x ^ bX);
		res.y = (byte) (a.y ^ bY);
		return res;
	}

	public static Vec2i xor_(Vec2i a, int b) {
		return xor(new Vec2i(), a, b, b);
	}

	public static Vec2i xor_(Vec2i a, Vec2i b) {
		return xor(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i xor(Vec2i a, int b) {
		return xor(a, a, b, b);
	}

	public static Vec2i xor(Vec2i a, Vec2i b) {
		return xor(a, a, b.x, b.y);
	}

	public static Vec2i xor(Vec2i res, Vec2i a, int b) {
		return xor(res, a, b, b);
	}

	public static Vec2i xor(Vec2i res, Vec2i a, Vec2i b) {
		return xor(res, a, b.x, b.y);
	}

	public static Vec2i xor(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		return res;
	}

	public static Vec2l xor_(Vec2l a, long b) {
		return xor(new Vec2l(), a, b, b);
	}

	public static Vec2l xor_(Vec2l a, Vec2l b) {
		return xor(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l xor(Vec2l a, long b) {
		return xor(a, a, b, b);
	}

	public static Vec2l xor(Vec2l a, Vec2l b) {
		return xor(a, a, b.x, b.y);
	}

	public static Vec2l xor(Vec2l res, Vec2l a, long b) {
		return xor(res, a, b, b);
	}

	public static Vec2l xor(Vec2l res, Vec2l a, Vec2l b) {
		return xor(res, a, b.x, b.y);
	}

	public static Vec2l xor(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		return res;
	}

	public static Vec2s xor_(Vec2s a, short b) {
		return xor(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s xor_(Vec2s a, int b) {
		return xor(new Vec2s(), a, b, b);
	}

	public static Vec2s xor_(Vec2s a, Vec2s b) {
		return xor(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s xor(Vec2s a, short b) {
		return xor(a, a, (int) b, b);
	}

	public static Vec2s xor(Vec2s a, int b) {
		return xor(a, a, b, b);
	}

	public static Vec2s xor(Vec2s a, Vec2s b) {
		return xor(a, a, (int) b.x, b.y);
	}

	public static Vec2s xor(Vec2s res, Vec2s a, short b) {
		return xor(res, a, (int) b, b);
	}

	public static Vec2s xor(Vec2s res, Vec2s a, int b) {
		return xor(res, a, b, b);
	}

	public static Vec2s xor(Vec2s res, Vec2s a, Vec2s b) {
		return xor(res, a, (int) b.x, b.y);
	}

	public static Vec2s xor(Vec2s res, Vec2s a, short bX, short bY) {
		return xor(res, a, (int) bX, bY);
	}

	public static Vec2s xor(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x ^ bX);
		res.y = (short) (a.y ^ bY);
		return res;
	}

	public static Vec3b xor_(Vec3b a, byte b) {
		return xor(new Vec3b(), a, b, b, b);
	}

	public static Vec3b xor_(Vec3b a, int b) {
		return xor(new Vec3b(), a, b, b, b);
	}

	public static Vec3b xor_(Vec3b a, Vec3b b) {
		return xor(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b xor(Vec3b a, byte b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3b xor(Vec3b a, int b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3b xor(Vec3b a, Vec3b b) {
		return xor(a, a, b.x, b.y, b.z);
	}

	public static Vec3b xor(Vec3b res, Vec3b a, byte b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3b xor(Vec3b res, Vec3b a, int b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3b xor(Vec3b res, Vec3b a, Vec3b b) {
		return xor(res, a, b.x, b.y, b.z);
	}

	public static Vec3b xor(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return xor(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b xor(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x ^ bX);
		res.y = (byte) (a.y ^ bY);
		res.z = (byte) (a.z ^ bZ);
		return res;
	}

	public static Vec3i xor_(Vec3i a, int b) {
		return xor(new Vec3i(), a, b, b, b);
	}

	public static Vec3i xor_(Vec3i a, Vec3i b) {
		return xor(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i xor(Vec3i a, int b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3i xor(Vec3i a, Vec3i b) {
		return xor(a, a, b.x, b.y, b.z);
	}

	public static Vec3i xor(Vec3i res, Vec3i a, int b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3i xor(Vec3i res, Vec3i a, Vec3i b) {
		return xor(res, a, b.x, b.y, b.z);
	}

	public static Vec3i xor(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		res.z = a.z ^ bZ;
		return res;
	}

	public static Vec3l xor_(Vec3l a, long b) {
		return xor(new Vec3l(), a, b, b, b);
	}

	public static Vec3l xor_(Vec3l a, Vec3l b) {
		return xor(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l xor(Vec3l a, long b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3l xor(Vec3l a, Vec3l b) {
		return xor(a, a, b.x, b.y, b.z);
	}

	public static Vec3l xor(Vec3l res, Vec3l a, long b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3l xor(Vec3l res, Vec3l a, Vec3l b) {
		return xor(res, a, b.x, b.y, b.z);
	}

	public static Vec3l xor(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		res.z = a.z ^ bZ;
		return res;
	}

	public static Vec3s xor_(Vec3s a, short b) {
		return xor(new Vec3s(), a, b, b, b);
	}

	public static Vec3s xor_(Vec3s a, int b) {
		return xor(new Vec3s(), a, b, b, b);
	}

	public static Vec3s xor_(Vec3s a, Vec3s b) {
		return xor(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s xor(Vec3s a, short b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3s xor(Vec3s a, int b) {
		return xor(a, a, b, b, b);
	}

	public static Vec3s xor(Vec3s a, Vec3s b) {
		return xor(a, a, b.x, b.y, b.z);
	}

	public static Vec3s xor(Vec3s res, Vec3s a, short b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3s xor(Vec3s res, Vec3s a, int b) {
		return xor(res, a, b, b, b);
	}

	public static Vec3s xor(Vec3s res, Vec3s a, Vec3s b) {
		return xor(res, a, b.x, b.y, b.z);
	}

	public static Vec3s xor(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return xor(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s xor(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x ^ bX);
		res.y = (short) (a.y ^ bY);
		res.z = (short) (a.z ^ bZ);
		return res;
	}

	public static Vec4b xor_(Vec4b a, byte b) {
		return xor(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b xor_(Vec4b a, int b) {
		return xor(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b xor_(Vec4b a, Vec4b b) {
		return xor(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b xor(Vec4b a, byte b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4b xor(Vec4b a, int b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4b xor(Vec4b a, Vec4b b) {
		return xor(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b xor(Vec4b res, Vec4b a, byte b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4b xor(Vec4b res, Vec4b a, int b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4b xor(Vec4b res, Vec4b a, Vec4b b) {
		return xor(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b xor(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return xor(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b xor(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x ^ bX);
		res.y = (byte) (a.y ^ bY);
		res.z = (byte) (a.z ^ bZ);
		res.w = (byte) (a.w ^ bW);
		return res;
	}

	public static Vec4i xor_(Vec4i a, int b) {
		return xor(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i xor_(Vec4i a, Vec4i b) {
		return xor(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i xor(Vec4i a, int b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4i xor(Vec4i a, Vec4i b) {
		return xor(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i xor(Vec4i res, Vec4i a, int b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4i xor(Vec4i res, Vec4i a, Vec4i b) {
		return xor(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i xor(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		res.z = a.z ^ bZ;
		res.w = a.w ^ bW;
		return res;
	}

	public static Vec4l xor_(Vec4l a, long b) {
		return xor(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l xor_(Vec4l a, Vec4l b) {
		return xor(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l xor(Vec4l a, long b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4l xor(Vec4l a, Vec4l b) {
		return xor(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l xor(Vec4l res, Vec4l a, long b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4l xor(Vec4l res, Vec4l a, Vec4l b) {
		return xor(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l xor(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x ^ bX;
		res.y = a.y ^ bY;
		res.z = a.z ^ bZ;
		res.w = a.w ^ bW;
		return res;
	}

	public static Vec4s xor_(Vec4s a, short b) {
		return xor(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s xor_(Vec4s a, int b) {
		return xor(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s xor_(Vec4s a, Vec4s b) {
		return xor(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s xor(Vec4s a, short b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4s xor(Vec4s a, int b) {
		return xor(a, a, b, b, b, b);
	}

	public static Vec4s xor(Vec4s a, Vec4s b) {
		return xor(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s xor(Vec4s res, Vec4s a, short b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4s xor(Vec4s res, Vec4s a, int b) {
		return xor(res, a, b, b, b, b);
	}

	public static Vec4s xor(Vec4s res, Vec4s a, Vec4s b) {
		return xor(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s xor(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return xor(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s xor(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x ^ bX);
		res.y = (short) (a.y ^ bY);
		res.z = (short) (a.z ^ bZ);
		res.w = (short) (a.w ^ bW);
		return res;
	}

	public static Vec2b shL_(Vec2b a, byte b) {
		return shL(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b shL_(Vec2b a, int b) {
		return shL(new Vec2b(), a, b, b);
	}

	public static Vec2b shL_(Vec2b a, Vec2b b) {
		return shL(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b shL(Vec2b a, byte b) {
		return shL(a, a, (int) b, b);
	}

	public static Vec2b shL(Vec2b a, int b) {
		return shL(a, a, b, b);
	}

	public static Vec2b shL(Vec2b a, Vec2b b) {
		return shL(a, a, (int) b.x, b.y);
	}

	public static Vec2b shL(Vec2b res, Vec2b a, byte b) {
		return shL(res, a, (int) b, b);
	}

	public static Vec2b shL(Vec2b res, Vec2b a, int b) {
		return shL(res, a, b, b);
	}

	public static Vec2b shL(Vec2b res, Vec2b a, Vec2b b) {
		return shL(res, a, (int) b.x, b.y);
	}

	public static Vec2b shL(Vec2b res, Vec2b a, byte bX, byte bY) {
		return shL(res, a, (int) bX, bY);
	}

	public static Vec2b shL(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x << bX);
		res.y = (byte) (a.y << bY);
		return res;
	}

	public static Vec2i shL_(Vec2i a, int b) {
		return shL(new Vec2i(), a, b, b);
	}

	public static Vec2i shL_(Vec2i a, Vec2i b) {
		return shL(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i shL(Vec2i a, int b) {
		return shL(a, a, b, b);
	}

	public static Vec2i shL(Vec2i a, Vec2i b) {
		return shL(a, a, b.x, b.y);
	}

	public static Vec2i shL(Vec2i res, Vec2i a, int b) {
		return shL(res, a, b, b);
	}

	public static Vec2i shL(Vec2i res, Vec2i a, Vec2i b) {
		return shL(res, a, b.x, b.y);
	}

	public static Vec2i shL(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		return res;
	}

	public static Vec2l shL_(Vec2l a, long b) {
		return shL(new Vec2l(), a, b, b);
	}

	public static Vec2l shL_(Vec2l a, Vec2l b) {
		return shL(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l shL(Vec2l a, long b) {
		return shL(a, a, b, b);
	}

	public static Vec2l shL(Vec2l a, Vec2l b) {
		return shL(a, a, b.x, b.y);
	}

	public static Vec2l shL(Vec2l res, Vec2l a, long b) {
		return shL(res, a, b, b);
	}

	public static Vec2l shL(Vec2l res, Vec2l a, Vec2l b) {
		return shL(res, a, b.x, b.y);
	}

	public static Vec2l shL(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		return res;
	}

	public static Vec2s shL_(Vec2s a, short b) {
		return shL(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s shL_(Vec2s a, int b) {
		return shL(new Vec2s(), a, b, b);
	}

	public static Vec2s shL_(Vec2s a, Vec2s b) {
		return shL(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s shL(Vec2s a, short b) {
		return shL(a, a, (int) b, b);
	}

	public static Vec2s shL(Vec2s a, int b) {
		return shL(a, a, b, b);
	}

	public static Vec2s shL(Vec2s a, Vec2s b) {
		return shL(a, a, (int) b.x, b.y);
	}

	public static Vec2s shL(Vec2s res, Vec2s a, short b) {
		return shL(res, a, (int) b, b);
	}

	public static Vec2s shL(Vec2s res, Vec2s a, int b) {
		return shL(res, a, b, b);
	}

	public static Vec2s shL(Vec2s res, Vec2s a, Vec2s b) {
		return shL(res, a, (int) b.x, b.y);
	}

	public static Vec2s shL(Vec2s res, Vec2s a, short bX, short bY) {
		return shL(res, a, (int) bX, bY);
	}

	public static Vec2s shL(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x << bX);
		res.y = (short) (a.y << bY);
		return res;
	}

	public static Vec3b shL_(Vec3b a, byte b) {
		return shL(new Vec3b(), a, b, b, b);
	}

	public static Vec3b shL_(Vec3b a, int b) {
		return shL(new Vec3b(), a, b, b, b);
	}

	public static Vec3b shL_(Vec3b a, Vec3b b) {
		return shL(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b shL(Vec3b a, byte b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3b shL(Vec3b a, int b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3b shL(Vec3b a, Vec3b b) {
		return shL(a, a, b.x, b.y, b.z);
	}

	public static Vec3b shL(Vec3b res, Vec3b a, byte b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3b shL(Vec3b res, Vec3b a, int b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3b shL(Vec3b res, Vec3b a, Vec3b b) {
		return shL(res, a, b.x, b.y, b.z);
	}

	public static Vec3b shL(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return shL(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b shL(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x << bX);
		res.y = (byte) (a.y << bY);
		res.z = (byte) (a.z << bZ);
		return res;
	}

	public static Vec3i shL_(Vec3i a, int b) {
		return shL(new Vec3i(), a, b, b, b);
	}

	public static Vec3i shL_(Vec3i a, Vec3i b) {
		return shL(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i shL(Vec3i a, int b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3i shL(Vec3i a, Vec3i b) {
		return shL(a, a, b.x, b.y, b.z);
	}

	public static Vec3i shL(Vec3i res, Vec3i a, int b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3i shL(Vec3i res, Vec3i a, Vec3i b) {
		return shL(res, a, b.x, b.y, b.z);
	}

	public static Vec3i shL(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		res.z = a.z << bZ;
		return res;
	}

	public static Vec3l shL_(Vec3l a, long b) {
		return shL(new Vec3l(), a, b, b, b);
	}

	public static Vec3l shL_(Vec3l a, Vec3l b) {
		return shL(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l shL(Vec3l a, long b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3l shL(Vec3l a, Vec3l b) {
		return shL(a, a, b.x, b.y, b.z);
	}

	public static Vec3l shL(Vec3l res, Vec3l a, long b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3l shL(Vec3l res, Vec3l a, Vec3l b) {
		return shL(res, a, b.x, b.y, b.z);
	}

	public static Vec3l shL(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		res.z = a.z << bZ;
		return res;
	}

	public static Vec3s shL_(Vec3s a, short b) {
		return shL(new Vec3s(), a, b, b, b);
	}

	public static Vec3s shL_(Vec3s a, int b) {
		return shL(new Vec3s(), a, b, b, b);
	}

	public static Vec3s shL_(Vec3s a, Vec3s b) {
		return shL(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s shL(Vec3s a, short b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3s shL(Vec3s a, int b) {
		return shL(a, a, b, b, b);
	}

	public static Vec3s shL(Vec3s a, Vec3s b) {
		return shL(a, a, b.x, b.y, b.z);
	}

	public static Vec3s shL(Vec3s res, Vec3s a, short b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3s shL(Vec3s res, Vec3s a, int b) {
		return shL(res, a, b, b, b);
	}

	public static Vec3s shL(Vec3s res, Vec3s a, Vec3s b) {
		return shL(res, a, b.x, b.y, b.z);
	}

	public static Vec3s shL(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return shL(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s shL(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x << bX);
		res.y = (short) (a.y << bY);
		res.z = (short) (a.z << bZ);
		return res;
	}

	public static Vec4b shL_(Vec4b a, byte b) {
		return shL(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b shL_(Vec4b a, int b) {
		return shL(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b shL_(Vec4b a, Vec4b b) {
		return shL(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shL(Vec4b a, byte b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4b shL(Vec4b a, int b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4b shL(Vec4b a, Vec4b b) {
		return shL(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shL(Vec4b res, Vec4b a, byte b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4b shL(Vec4b res, Vec4b a, int b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4b shL(Vec4b res, Vec4b a, Vec4b b) {
		return shL(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shL(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return shL(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b shL(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x << bX);
		res.y = (byte) (a.y << bY);
		res.z = (byte) (a.z << bZ);
		res.w = (byte) (a.w << bW);
		return res;
	}

	public static Vec4i shL_(Vec4i a, int b) {
		return shL(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i shL_(Vec4i a, Vec4i b) {
		return shL(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shL(Vec4i a, int b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4i shL(Vec4i a, Vec4i b) {
		return shL(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shL(Vec4i res, Vec4i a, int b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4i shL(Vec4i res, Vec4i a, Vec4i b) {
		return shL(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shL(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		res.z = a.z << bZ;
		res.w = a.w << bW;
		return res;
	}

	public static Vec4l shL_(Vec4l a, long b) {
		return shL(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l shL_(Vec4l a, Vec4l b) {
		return shL(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shL(Vec4l a, long b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4l shL(Vec4l a, Vec4l b) {
		return shL(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shL(Vec4l res, Vec4l a, long b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4l shL(Vec4l res, Vec4l a, Vec4l b) {
		return shL(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shL(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x << bX;
		res.y = a.y << bY;
		res.z = a.z << bZ;
		res.w = a.w << bW;
		return res;
	}

	public static Vec4s shL_(Vec4s a, short b) {
		return shL(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s shL_(Vec4s a, int b) {
		return shL(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s shL_(Vec4s a, Vec4s b) {
		return shL(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shL(Vec4s a, short b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4s shL(Vec4s a, int b) {
		return shL(a, a, b, b, b, b);
	}

	public static Vec4s shL(Vec4s a, Vec4s b) {
		return shL(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shL(Vec4s res, Vec4s a, short b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4s shL(Vec4s res, Vec4s a, int b) {
		return shL(res, a, b, b, b, b);
	}

	public static Vec4s shL(Vec4s res, Vec4s a, Vec4s b) {
		return shL(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shL(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return shL(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s shL(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x << bX);
		res.y = (short) (a.y << bY);
		res.z = (short) (a.z << bZ);
		res.w = (short) (a.w << bW);
		return res;
	}

	public static Vec2b shR_(Vec2b a, byte b) {
		return shR(new Vec2b(), a, (int) b, b);
	}

	public static Vec2b shR_(Vec2b a, int b) {
		return shR(new Vec2b(), a, b, b);
	}

	public static Vec2b shR_(Vec2b a, Vec2b b) {
		return shR(new Vec2b(), a, (int) b.x, b.y);
	}

	public static Vec2b shR(Vec2b a, byte b) {
		return shR(a, a, (int) b, b);
	}

	public static Vec2b shR(Vec2b a, int b) {
		return shR(a, a, b, b);
	}

	public static Vec2b shR(Vec2b a, Vec2b b) {
		return shR(a, a, (int) b.x, b.y);
	}

	public static Vec2b shR(Vec2b res, Vec2b a, byte b) {
		return shR(res, a, (int) b, b);
	}

	public static Vec2b shR(Vec2b res, Vec2b a, int b) {
		return shR(res, a, b, b);
	}

	public static Vec2b shR(Vec2b res, Vec2b a, Vec2b b) {
		return shR(res, a, (int) b.x, b.y);
	}

	public static Vec2b shR(Vec2b res, Vec2b a, byte bX, byte bY) {
		return shR(res, a, (int) bX, bY);
	}

	public static Vec2b shR(Vec2b res, Vec2b a, int bX, int bY) {
		res.x = (byte) (a.x >> bX);
		res.y = (byte) (a.y >> bY);
		return res;
	}

	public static Vec2i shR_(Vec2i a, int b) {
		return shR(new Vec2i(), a, b, b);
	}

	public static Vec2i shR_(Vec2i a, Vec2i b) {
		return shR(new Vec2i(), a, b.x, b.y);
	}

	public static Vec2i shR(Vec2i a, int b) {
		return shR(a, a, b, b);
	}

	public static Vec2i shR(Vec2i a, Vec2i b) {
		return shR(a, a, b.x, b.y);
	}

	public static Vec2i shR(Vec2i res, Vec2i a, int b) {
		return shR(res, a, b, b);
	}

	public static Vec2i shR(Vec2i res, Vec2i a, Vec2i b) {
		return shR(res, a, b.x, b.y);
	}

	public static Vec2i shR(Vec2i res, Vec2i a, int bX, int bY) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		return res;
	}

	public static Vec2l shR_(Vec2l a, long b) {
		return shR(new Vec2l(), a, b, b);
	}

	public static Vec2l shR_(Vec2l a, Vec2l b) {
		return shR(new Vec2l(), a, b.x, b.y);
	}

	public static Vec2l shR(Vec2l a, long b) {
		return shR(a, a, b, b);
	}

	public static Vec2l shR(Vec2l a, Vec2l b) {
		return shR(a, a, b.x, b.y);
	}

	public static Vec2l shR(Vec2l res, Vec2l a, long b) {
		return shR(res, a, b, b);
	}

	public static Vec2l shR(Vec2l res, Vec2l a, Vec2l b) {
		return shR(res, a, b.x, b.y);
	}

	public static Vec2l shR(Vec2l res, Vec2l a, long bX, long bY) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		return res;
	}

	public static Vec2s shR_(Vec2s a, short b) {
		return shR(new Vec2s(), a, (int) b, b);
	}

	public static Vec2s shR_(Vec2s a, int b) {
		return shR(new Vec2s(), a, b, b);
	}

	public static Vec2s shR_(Vec2s a, Vec2s b) {
		return shR(new Vec2s(), a, (int) b.x, b.y);
	}

	public static Vec2s shR(Vec2s a, short b) {
		return shR(a, a, (int) b, b);
	}

	public static Vec2s shR(Vec2s a, int b) {
		return shR(a, a, b, b);
	}

	public static Vec2s shR(Vec2s a, Vec2s b) {
		return shR(a, a, (int) b.x, b.y);
	}

	public static Vec2s shR(Vec2s res, Vec2s a, short b) {
		return shR(res, a, (int) b, b);
	}

	public static Vec2s shR(Vec2s res, Vec2s a, int b) {
		return shR(res, a, b, b);
	}

	public static Vec2s shR(Vec2s res, Vec2s a, Vec2s b) {
		return shR(res, a, (int) b.x, b.y);
	}

	public static Vec2s shR(Vec2s res, Vec2s a, short bX, short bY) {
		return shR(res, a, (int) bX, bY);
	}

	public static Vec2s shR(Vec2s res, Vec2s a, int bX, int bY) {
		res.x = (short) (a.x >> bX);
		res.y = (short) (a.y >> bY);
		return res;
	}

	public static Vec3b shR_(Vec3b a, byte b) {
		return shR(new Vec3b(), a, b, b, b);
	}

	public static Vec3b shR_(Vec3b a, int b) {
		return shR(new Vec3b(), a, b, b, b);
	}

	public static Vec3b shR_(Vec3b a, Vec3b b) {
		return shR(new Vec3b(), a, b.x, b.y, b.z);
	}

	public static Vec3b shR(Vec3b a, byte b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3b shR(Vec3b a, int b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3b shR(Vec3b a, Vec3b b) {
		return shR(a, a, b.x, b.y, b.z);
	}

	public static Vec3b shR(Vec3b res, Vec3b a, byte b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3b shR(Vec3b res, Vec3b a, int b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3b shR(Vec3b res, Vec3b a, Vec3b b) {
		return shR(res, a, b.x, b.y, b.z);
	}

	public static Vec3b shR(Vec3b res, Vec3b a, byte bX, byte bY, byte bZ) {
		return shR(res, a, (int) bX, bY, bZ);
	}

	public static Vec3b shR(Vec3b res, Vec3b a, int bX, int bY, int bZ) {
		res.x = (byte) (a.x >> bX);
		res.y = (byte) (a.y >> bY);
		res.z = (byte) (a.z >> bZ);
		return res;
	}

	public static Vec3i shR_(Vec3i a, int b) {
		return shR(new Vec3i(), a, b, b, b);
	}

	public static Vec3i shR_(Vec3i a, Vec3i b) {
		return shR(new Vec3i(), a, b.x, b.y, b.z);
	}

	public static Vec3i shR(Vec3i a, int b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3i shR(Vec3i a, Vec3i b) {
		return shR(a, a, b.x, b.y, b.z);
	}

	public static Vec3i shR(Vec3i res, Vec3i a, int b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3i shR(Vec3i res, Vec3i a, Vec3i b) {
		return shR(res, a, b.x, b.y, b.z);
	}

	public static Vec3i shR(Vec3i res, Vec3i a, int bX, int bY, int bZ) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		res.z = a.z >> bZ;
		return res;
	}

	public static Vec3l shR_(Vec3l a, long b) {
		return shR(new Vec3l(), a, b, b, b);
	}

	public static Vec3l shR_(Vec3l a, Vec3l b) {
		return shR(new Vec3l(), a, b.x, b.y, b.z);
	}

	public static Vec3l shR(Vec3l a, long b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3l shR(Vec3l a, Vec3l b) {
		return shR(a, a, b.x, b.y, b.z);
	}

	public static Vec3l shR(Vec3l res, Vec3l a, long b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3l shR(Vec3l res, Vec3l a, Vec3l b) {
		return shR(res, a, b.x, b.y, b.z);
	}

	public static Vec3l shR(Vec3l res, Vec3l a, long bX, long bY, long bZ) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		res.z = a.z >> bZ;
		return res;
	}

	public static Vec3s shR_(Vec3s a, short b) {
		return shR(new Vec3s(), a, b, b, b);
	}

	public static Vec3s shR_(Vec3s a, int b) {
		return shR(new Vec3s(), a, b, b, b);
	}

	public static Vec3s shR_(Vec3s a, Vec3s b) {
		return shR(new Vec3s(), a, b.x, b.y, b.z);
	}

	public static Vec3s shR(Vec3s a, short b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3s shR(Vec3s a, int b) {
		return shR(a, a, b, b, b);
	}

	public static Vec3s shR(Vec3s a, Vec3s b) {
		return shR(a, a, b.x, b.y, b.z);
	}

	public static Vec3s shR(Vec3s res, Vec3s a, short b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3s shR(Vec3s res, Vec3s a, int b) {
		return shR(res, a, b, b, b);
	}

	public static Vec3s shR(Vec3s res, Vec3s a, Vec3s b) {
		return shR(res, a, b.x, b.y, b.z);
	}

	public static Vec3s shR(Vec3s res, Vec3s a, short bX, short bY, short bZ) {
		return shR(res, a, (int) bX, bY, bZ);
	}

	public static Vec3s shR(Vec3s res, Vec3s a, int bX, int bY, int bZ) {
		res.x = (short) (a.x >> bX);
		res.y = (short) (a.y >> bY);
		res.z = (short) (a.z >> bZ);
		return res;
	}

	public static Vec4b shR_(Vec4b a, byte b) {
		return shR(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b shR_(Vec4b a, int b) {
		return shR(new Vec4b(), a, b, b, b, b);
	}

	public static Vec4b shR_(Vec4b a, Vec4b b) {
		return shR(new Vec4b(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shR(Vec4b a, byte b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4b shR(Vec4b a, int b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4b shR(Vec4b a, Vec4b b) {
		return shR(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shR(Vec4b res, Vec4b a, byte b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4b shR(Vec4b res, Vec4b a, int b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4b shR(Vec4b res, Vec4b a, Vec4b b) {
		return shR(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4b shR(Vec4b res, Vec4b a, byte bX, byte bY, byte bZ, byte bW) {
		return shR(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4b shR(Vec4b res, Vec4b a, int bX, int bY, int bZ, int bW) {
		res.x = (byte) (a.x >> bX);
		res.y = (byte) (a.y >> bY);
		res.z = (byte) (a.z >> bZ);
		res.w = (byte) (a.w >> bW);
		return res;
	}

	public static Vec4i shR_(Vec4i a, int b) {
		return shR(new Vec4i(), a, b, b, b, b);
	}

	public static Vec4i shR_(Vec4i a, Vec4i b) {
		return shR(new Vec4i(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shR(Vec4i a, int b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4i shR(Vec4i a, Vec4i b) {
		return shR(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shR(Vec4i res, Vec4i a, int b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4i shR(Vec4i res, Vec4i a, Vec4i b) {
		return shR(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4i shR(Vec4i res, Vec4i a, int bX, int bY, int bZ, int bW) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		res.z = a.z >> bZ;
		res.w = a.w >> bW;
		return res;
	}

	public static Vec4l shR_(Vec4l a, long b) {
		return shR(new Vec4l(), a, b, b, b, b);
	}

	public static Vec4l shR_(Vec4l a, Vec4l b) {
		return shR(new Vec4l(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shR(Vec4l a, long b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4l shR(Vec4l a, Vec4l b) {
		return shR(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shR(Vec4l res, Vec4l a, long b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4l shR(Vec4l res, Vec4l a, Vec4l b) {
		return shR(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4l shR(Vec4l res, Vec4l a, long bX, long bY, long bZ, long bW) {
		res.x = a.x >> bX;
		res.y = a.y >> bY;
		res.z = a.z >> bZ;
		res.w = a.w >> bW;
		return res;
	}

	public static Vec4s shR_(Vec4s a, short b) {
		return shR(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s shR_(Vec4s a, int b) {
		return shR(new Vec4s(), a, b, b, b, b);
	}

	public static Vec4s shR_(Vec4s a, Vec4s b) {
		return shR(new Vec4s(), a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shR(Vec4s a, short b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4s shR(Vec4s a, int b) {
		return shR(a, a, b, b, b, b);
	}

	public static Vec4s shR(Vec4s a, Vec4s b) {
		return shR(a, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shR(Vec4s res, Vec4s a, short b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4s shR(Vec4s res, Vec4s a, int b) {
		return shR(res, a, b, b, b, b);
	}

	public static Vec4s shR(Vec4s res, Vec4s a, Vec4s b) {
		return shR(res, a, b.x, b.y, b.z, b.w);
	}

	public static Vec4s shR(Vec4s res, Vec4s a, short bX, short bY, short bZ, short bW) {
		return shR(res, a, (int) bX, bY, bZ, bW);
	}

	public static Vec4s shR(Vec4s res, Vec4s a, int bX, int bY, int bZ, int bW) {
		res.x = (short) (a.x >> bX);
		res.y = (short) (a.y >> bY);
		res.z = (short) (a.z >> bZ);
		res.w = (short) (a.w >> bW);
		return res;
	}

	public static Vec2b compl_(Vec2b a) {
		return compl(new Vec2b(), a);
	}

	public static Vec2b compl(Vec2b res, Vec2b a) {
		res.x = (byte) ~(a.x & 0xff);
		res.y = (byte) ~(a.y & 0xff);
		return res;
	}

	public static Vec2i compl_(Vec2i a) {
		return compl(new Vec2i(), a);
	}

	public static Vec2i compl(Vec2i res, Vec2i a) {
		res.x = ~a.x;
		res.y = ~a.y;
		return res;
	}

	public static Vec2l compl_(Vec2l a, long b) {
		return compl(new Vec2l(), a);
	}

	public static Vec2l compl(Vec2l res, Vec2l a) {
		res.x = ~a.x;
		res.y = ~a.y;
		return res;
	}

	public static Vec2s compl_(Vec2s a) {
		return compl(new Vec2s(), a);
	}

	public static Vec2s compl(Vec2s res, Vec2s a) {
		res.x = (short) ~a.x;
		res.y = (short) ~a.y;
		return res;
	}

	public static Vec3b compl_(Vec3b a) {
		return compl(new Vec3b(), a);
	}

	public static Vec3b compl(Vec3b res, Vec3b a) {
		res.x = (byte) ~a.x;
		res.y = (byte) ~a.y;
		res.z = (byte) ~a.z;
		return res;
	}

	public static Vec3i compl_(Vec3i a) {
		return compl(new Vec3i(), a);
	}

	public static Vec3i compl(Vec3i res, Vec3i a) {
		res.x = ~a.x;
		res.y = ~a.y;
		res.z = ~a.z;
		return res;
	}

	public static Vec3l compl_(Vec3l a) {
		return compl(new Vec3l(), a);
	}

	public static Vec3l compl(Vec3l res, Vec3l a) {
		res.x = ~a.x;
		res.y = ~a.y;
		res.z = ~a.z;
		return res;
	}

	public static Vec3s compl_(Vec3s a) {
		return compl(new Vec3s(), a);
	}

	public static Vec3s compl(Vec3s res, Vec3s a) {
		res.x = (short) ~a.x;
		res.y = (short) ~a.y;
		res.z = (short) ~a.z;
		return res;
	}

	public static Vec4b compl_(Vec4b a) {
		return compl(new Vec4b(), a);
	}

	public static Vec4b compl(Vec4b res, Vec4b a) {
		res.x = (byte) ~a.x;
		res.y = (byte) ~a.y;
		res.z = (byte) ~a.z;
		res.w = (byte) ~a.w;
		return res;
	}

	public static Vec4i compl_(Vec4i a) {
		return compl(new Vec4i(), a);
	}

	public static Vec4i compl(Vec4i res, Vec4i a) {
		res.x = ~a.x;
		res.y = ~a.y;
		res.z = ~a.z;
		res.w = ~a.w;
		return res;
	}

	public static Vec4l compl_(Vec4l a) {
		return compl(new Vec4l(), a);
	}

	public static Vec4l compl(Vec4l res, Vec4l a) {
		res.x = ~a.x;
		res.y = ~a.y;
		res.z = ~a.z;
		res.w = ~a.w;
		return res;
	}

	public static Vec4s compl_(Vec4s a) {
		return compl(new Vec4s(), a);
	}

	public static Vec4s compl(Vec4s res, Vec4s a) {
		res.x = (short) ~a.x;
		res.y = (short) ~a.y;
		res.z = (short) ~a.z;
		res.w = (short) ~a.w;
		return res;
	}

	public static void main(String[] args) {
		int a = 0b1100;
		int b = 0b1001;
		int c = Integer.remainderUnsigned(a, b);
		System.out.println(Integer.toUnsignedString(c));
	}
}
