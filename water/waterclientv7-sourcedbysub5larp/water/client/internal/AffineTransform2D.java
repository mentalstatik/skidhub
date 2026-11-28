package water.client.internal;

import org.joml.Matrix3x2f;

public record AffineTransform2D(float m00, float m01, float m10, float m11, float m20, float m21) {
  public static AffineTransform2D computeAffineTransform2D(Matrix3x2f matrix3x2f) {
    return new AffineTransform2D(
        matrix3x2f.m00,
        matrix3x2f.m01,
        matrix3x2f.m10,
        matrix3x2f.m11,
        matrix3x2f.m20,
        matrix3x2f.m21);
  }

  public float m00() {
    return this.m00;
  }

  public float m01() {
    return this.m01;
  }

  public float m10() {
    return this.m10;
  }

  public float m11() {
    return this.m11;
  }

  public float m20() {
    return this.m20;
  }

  public float m21() {
    return this.m21;
  }
}
