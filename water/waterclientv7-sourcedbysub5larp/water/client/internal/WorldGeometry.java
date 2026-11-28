package water.client.internal;

import dev.wateroffline.OfflineReflection;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3f;
import org.joml.Matrix4f;
import org.joml.Vector3f;

@Environment(EnvType.CLIENT)
public final class WorldGeometry {
  private final Camera camera;
  private final Matrix4f matrix;
  private final Matrix3f matrix3F;
  private final VertexConsumer vertexConsumer;
  private final Vec3d cameraPos;

  public WorldGeometry(
      WorldRenderBuffers worldRenderBuffers, Entry entry, VertexConsumer vertexConsumer2) {
    this(Objects.requireNonNull(worldRenderBuffers, "renderer").camera(), entry, vertexConsumer2);
  }

  public WorldGeometry(Camera camera2, Entry entry, VertexConsumer vertexConsumer2) {
    this.camera = Objects.requireNonNull(camera2, "camera");
    Objects.requireNonNull(entry, "entry");
    this.vertexConsumer = Objects.requireNonNull(vertexConsumer2, "consumer");
    this.cameraPos = this.camera.getCameraPos();
    this.matrix = new Matrix4f(entry.getPositionMatrix());
    this.matrix3F = new Matrix3f(entry.getNormalMatrix());
  }

  public void applyWorldGeometry(
      Vec3d vec3d, Vec3d vec3d2, Vec3d vec3d3, Vec3d vec3d4, int intValue) {
    this.computeCount(vec3d, vec3d2, vec3d3, vec3d4, intValue, intValue, intValue, intValue);
  }

  public void computeCount(
      Vec3d vec3d,
      Vec3d vec3d2,
      Vec3d vec3d3,
      Vec3d vec3d4,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    Objects.requireNonNull(vec3d, "v0");
    Objects.requireNonNull(vec3d2, "v1");
    Objects.requireNonNull(vec3d3, "v2");
    Objects.requireNonNull(vec3d4, "v3");
    this.computeCount(vec3d, intValue);
    this.computeCount(vec3d2, intValue2);
    this.computeCount(vec3d3, intValue3);
    this.computeCount(vec3d4, intValue4);
  }

  public void applyWorldGeometry(Vec3d vec3d, Vec3d vec3d2, int intValue) {
    Objects.requireNonNull(vec3d, "min");
    Objects.requireNonNull(vec3d2, "max");
    if (!(vec3d.x > vec3d2.x) && !(vec3d.y > vec3d2.y) && !(vec3d.z > vec3d2.z)) {
      Vec3d vec3d3 = new Vec3d(vec3d.x, vec3d.y, vec3d.z);
      Vec3d vec3d4 = new Vec3d(vec3d.x, vec3d.y, vec3d2.z);
      Vec3d vec3d5 = new Vec3d(vec3d.x, vec3d2.y, vec3d.z);
      Vec3d vec3d6 = new Vec3d(vec3d.x, vec3d2.y, vec3d2.z);
      Vec3d vec3d7 = new Vec3d(vec3d2.x, vec3d.y, vec3d.z);
      Vec3d vec3d8 = new Vec3d(vec3d2.x, vec3d.y, vec3d2.z);
      Vec3d vec3d9 = new Vec3d(vec3d2.x, vec3d2.y, vec3d.z);
      Vec3d vec3d10 = new Vec3d(vec3d2.x, vec3d2.y, vec3d2.z);
      this.applyWorldGeometry(vec3d3, vec3d7, vec3d9, vec3d5, intValue);
      this.applyWorldGeometry(vec3d4, vec3d6, vec3d10, vec3d8, intValue);
      this.applyWorldGeometry(vec3d3, vec3d4, vec3d8, vec3d7, intValue);
      this.applyWorldGeometry(vec3d5, vec3d9, vec3d10, vec3d6, intValue);
      this.applyWorldGeometry(vec3d3, vec3d5, vec3d6, vec3d4, intValue);
      this.applyWorldGeometry(vec3d7, vec3d8, vec3d10, vec3d9, intValue);
    } else {
      throw new IllegalArgumentException(
          "Minimum corner must be less than or equal to maximum corner.");
    }
  }

  public void applyWorldGeometryWithVec3DVec3DCount(Vec3d vec, Vec3d vec3d, int intValue) {
    this.computeCount(vec, vec3d, intValue, intValue);
  }

  public void computeCount(Vec3d vec, Vec3d vec3d, int intValue, int intValue2) {
    Objects.requireNonNull(vec, "start");
    Objects.requireNonNull(vec3d, "end");
    Vector3f set = this.getSet(vec, vec3d);
    this.computeCount(vec, intValue, set);
    this.computeCount(vec3d, intValue2, set);
  }

  public void applyWorldGeometry(
      Vec3d vec3d,
      Vec3d vec3d2,
      Vec3d vec3d3,
      Vec3d vec3d4,
      float u,
      float v,
      float u2,
      float v2,
      float u3,
      float v3,
      float u4,
      float v4,
      int intValue) {
    this.computeCount(
        vec3d, vec3d2, vec3d3, vec3d4, u, v, u2, v2, u3, v3, u4, v4, intValue, intValue, intValue,
        intValue);
  }

  public void computeCount(
      Vec3d vec3d,
      Vec3d vec3d2,
      Vec3d vec3d3,
      Vec3d vec3d4,
      float u,
      float v,
      float u2,
      float v2,
      float u3,
      float v3,
      float u4,
      float v4,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    Objects.requireNonNull(vec3d, "v0");
    Objects.requireNonNull(vec3d2, "v1");
    Objects.requireNonNull(vec3d3, "v2");
    Objects.requireNonNull(vec3d4, "v3");
    this.computeCount(vec3d, u, v, intValue);
    this.computeCount(vec3d2, u2, v2, intValue2);
    this.computeCount(vec3d3, u3, v3, intValue3);
    this.computeCount(vec3d4, u4, v4, intValue4);
  }

  private void computeCount(Vec3d vec3d, int intValue) {
    Vec3d vec3d2 = this.subtract(vec3d);
    VertexConsumer vertexConsumer2 =
        this.vertexConsumer.vertex(
            this.matrix, (float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z);
    vertexConsumer2.color(
        WorldColors.red(intValue),
        WorldColors.green(intValue),
        WorldColors.blue(intValue),
        WorldColors.alpha(intValue));
    this.computeGetClass(vertexConsumer2);
  }

  private void computeCount(Vec3d vec3d, float u, float v, int intValue) {
    Vec3d vec3d2 = this.subtract(vec3d);
    VertexConsumer vertexConsumer2 =
        this.vertexConsumer.vertex(
            this.matrix, (float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z);
    vertexConsumer2.texture(u, v);
    vertexConsumer2.color(
        WorldColors.red(intValue),
        WorldColors.green(intValue),
        WorldColors.blue(intValue),
        WorldColors.alpha(intValue));
    this.computeGetClass(vertexConsumer2);
  }

  private void computeCount(Vec3d vec3d, int intValue, Vector3f vector3f) {
    Vec3d vec3d2 = this.subtract(vec3d);
    VertexConsumer vertexConsumer2 =
        this.vertexConsumer.vertex(
            this.matrix, (float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z);
    vertexConsumer2.color(
        WorldColors.red(intValue),
        WorldColors.green(intValue),
        WorldColors.blue(intValue),
        WorldColors.alpha(intValue));
    vertexConsumer2.normal(vector3f.x, vector3f.y, vector3f.z);
    this.computeGetClass(vertexConsumer2);
  }

  private void computeGetClass(VertexConsumer vertexConsumer2) {
    Objects.requireNonNull(vertexConsumer2, "vertex");
    try {
      Method method = vertexConsumer2.getClass().getMethod("next");
      OfflineReflection.invoke(method, vertexConsumer2, new Object[0]);
    } catch (NoSuchMethodException failure) {
    } catch (IllegalAccessException failure2) {
      throw new IllegalStateException("Unable to access vertex finalization method", failure2);
    } catch (InvocationTargetException failure3) {
      Throwable cause = failure3.getCause();
      if (cause instanceof RuntimeException runtimeException) {
        throw runtimeException;
      }
      if (cause instanceof Error error) {
        throw error;
      }
      throw new IllegalStateException("Vertex finalization failed", cause);
    }
  }

  private Vec3d subtract(Vec3d vec3d) {
    return vec3d.subtract(this.cameraPos);
  }

  private Vector3f getSet(Vec3d vec, Vec3d vec3d) {
    Vec3d vec3d2 = vec3d.subtract(vec);
    Vector3f v = new Vector3f((float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z);
    if (v.lengthSquared() <= 1.0E-6F) {
      v.set(0.0F, 1.0F, 0.0F);
    }
    v.normalize();
    this.matrix3F.transform(v);
    if (v.lengthSquared() <= 1.0E-6F) {
      v.set(0.0F, 1.0F, 0.0F);
    }
    v.normalize();
    return v;
  }
}
