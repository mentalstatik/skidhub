package water.client.internal;

import org.joml.Matrix4f;

public final class ZoomProjection {
  private ZoomProjection() {}

  public static Matrix4f isFinite(Matrix4f mat, float floatValue) {
    return mat != null && Float.isFinite(floatValue) && !(floatValue <= 0.0F)
        ? new Matrix4f(mat).m00(mat.m11() / floatValue)
        : mat;
  }
}
