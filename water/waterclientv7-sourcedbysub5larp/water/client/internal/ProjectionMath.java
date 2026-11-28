package water.client.internal;

import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;

public final class ProjectionMath {
  private ProjectionMath() {}

  public static Vector3f getTransform(Matrix4f mat) {
    Vector4f vector4f = new Matrix4f(mat).invert().transform(new Vector4f(0.0F, 0.0F, 0.0F, 1.0F));
    vector4f.div(vector4f.w);
    return new Vector3f(vector4f.x, vector4f.y, vector4f.z);
  }
}
