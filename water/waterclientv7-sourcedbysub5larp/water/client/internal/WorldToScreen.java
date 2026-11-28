package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.Pair;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;

public class WorldToScreen {
  public static final Matrix4f mat = new Matrix4f();
  public static final Matrix4f matMatrix4F = new Matrix4f();
  public static final Matrix4f primaryMat = new Matrix4f();
  static MinecraftClient instance = MinecraftClient.getInstance();

  public static Vec3d getWindow(Vec3d vec3d) {
    Camera camera = instance.getEntityRenderDispatcher().camera;
    int height = instance.getWindow().getHeight();
    int[] params = new int[4];
    GL11.glGetIntegerv(2978, params);
    Vector3f winCoordsDest = new Vector3f();
    double doubleValue = vec3d.x - camera.getCameraPos().x;
    double doubleValue2 = vec3d.y - camera.getCameraPos().y;
    double doubleValue3 = vec3d.z - camera.getCameraPos().z;
    Vector4f vector4f =
        new Vector4f((float) doubleValue, (float) doubleValue2, (float) doubleValue3, 1.0F)
            .mul(primaryMat);
    Matrix4f matrix4f = new Matrix4f(mat);
    Matrix4f right = new Matrix4f(matMatrix4F);
    matrix4f.mul(right).project(vector4f.x(), vector4f.y(), vector4f.z(), params, winCoordsDest);
    return new Vec3d(
        winCoordsDest.x / instance.getWindow().getScaleFactor(),
        (height - winCoordsDest.y) / instance.getWindow().getScaleFactor(),
        winCoordsDest.z);
  }

  public static Pair<Vec3d, Boolean> getCameraEntity(
      Matrix4f matrix4f, Matrix4f matrix4f2, Vec3d vec3d) {
    Immediate2D.ensureInitialized();
    if (instance.gameRenderer != null && instance.getCameraEntity() != null) {
      WorldToScreen.ScreenBounds screenBounds = new WorldToScreen.ScreenBounds();
      return !canWindow(matrix4f, matrix4f2, vec3d.x, vec3d.y, vec3d.z, screenBounds)
          ? null
          : new Pair<>(
              new Vec3d(screenBounds.x, screenBounds.y, screenBounds.z), screenBounds.enabled);
    } else {
      return null;
    }
  }

  public static boolean canWindow(
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      WorldToScreen.ScreenBounds screenBounds) {
    Immediate2D.ensureInitialized();
    if (instance.gameRenderer != null
        && instance.getCameraEntity() != null
        && screenBounds != null) {
      Vec3d cameraPos = instance.gameRenderer.getCamera().getCameraPos();
      double doubleValue4 = doubleValue - cameraPos.x;
      double doubleValue5 = doubleValue2 - cameraPos.y;
      double doubleValue6 = doubleValue3 - cameraPos.z;
      double doubleValue7 =
          matrix4f.m00() * doubleValue4
              + matrix4f.m10() * doubleValue5
              + matrix4f.m20() * doubleValue6
              + matrix4f.m30();
      double doubleValue8 =
          matrix4f.m01() * doubleValue4
              + matrix4f.m11() * doubleValue5
              + matrix4f.m21() * doubleValue6
              + matrix4f.m31();
      double doubleValue9 =
          matrix4f.m02() * doubleValue4
              + matrix4f.m12() * doubleValue5
              + matrix4f.m22() * doubleValue6
              + matrix4f.m32();
      double doubleValue10 =
          matrix4f.m03() * doubleValue4
              + matrix4f.m13() * doubleValue5
              + matrix4f.m23() * doubleValue6
              + matrix4f.m33();
      double doubleValue11 =
          matrix4f2.m00() * doubleValue7
              + matrix4f2.m10() * doubleValue8
              + matrix4f2.m20() * doubleValue9
              + matrix4f2.m30() * doubleValue10;
      double doubleValue12 =
          matrix4f2.m01() * doubleValue7
              + matrix4f2.m11() * doubleValue8
              + matrix4f2.m21() * doubleValue9
              + matrix4f2.m31() * doubleValue10;
      double doubleValue13 =
          matrix4f2.m02() * doubleValue7
              + matrix4f2.m12() * doubleValue8
              + matrix4f2.m22() * doubleValue9
              + matrix4f2.m32() * doubleValue10;
      double doubleValue14 =
          matrix4f2.m03() * doubleValue7
              + matrix4f2.m13() * doubleValue8
              + matrix4f2.m23() * doubleValue9
              + matrix4f2.m33() * doubleValue10;
      double doubleValue15 = doubleValue14 != 0.0 ? 1.0 / doubleValue14 : 0.0;
      double x2 =
          ((doubleValue11 * doubleValue15) * 0.5 + 0.5) * instance.getWindow().getScaledWidth();
      double y2 =
          (0.5 - (doubleValue12 * doubleValue15) * 0.5) * instance.getWindow().getScaledHeight();
      screenBounds.updateX(
          x2, y2, (doubleValue13 * doubleValue15), doubleValue14, (doubleValue14 > 0.0));
      return true;
    } else {
      return false;
    }
  }

  public static Vector3f getCameraEntityWithMatrix4FMatrix4FVec3D(
      Matrix4f matrix4f, Matrix4f matrix4f2, Vec3d vec3d) {
    Immediate2D.ensureInitialized();
    var pair = getCameraEntity(matrix4f, matrix4f2, vec3d);
    if (pair == null) {
      return null;
    }
    Vec3d vec3d2 = pair.getLeft();
    return new Vector3f((float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z);
  }

  public static Vector3f getCameraEntity(double x2, double y2, double z2) {
    Immediate2D.ensureInitialized();
    return instance.gameRenderer != null && instance.getCameraEntity() != null
        ? getCameraEntity(new Vec3d(x2, y2, z2))
        : null;
  }

  public static Vector3f getCameraEntity(Vec3d vec3d) {
    Immediate2D.ensureInitialized();
    if (instance.gameRenderer != null && instance.getCameraEntity() != null) {
      Vec3d vec3d2 = getWindow(vec3d);
      return !(vec3d2.z < 0.0) && !(vec3d2.z > 1.0)
          ? new Vector3f((float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z)
          : null;
    } else {
      return null;
    }
  }

  public static Vector3f getWindow(Matrix4f mat2, Matrix4f mat3, Vec3d vec3d) {
    Immediate2D.ensureInitialized();
    if (instance.gameRenderer != null && instance.getCameraEntity() != null) {
      Vec3d vec3d2 = vec3d.subtract(instance.gameRenderer.getCamera().getCameraPos());
      if (vec3d2.lengthSquared() < 1.0E-4) {
        return new Vector3f(
            instance.getWindow().getScaledWidth() / 2.0F,
            instance.getWindow().getScaledHeight() / 2.0F,
            0.0F);
      }
      Vector4f vector4f = new Vector4f((float) vec3d2.x, (float) vec3d2.y, (float) vec3d2.z, 1.0F);
      vector4f.mul(mat2);
      vector4f.mul(mat3);
      boolean flag = vector4f.w() <= 0.0F;
      float floatValue = Math.abs(vector4f.w());
      if (floatValue < 0.001F) {
        floatValue = 0.001F;
      }
      float floatValue2 = vector4f.x() / floatValue;
      float floatValue3 = vector4f.y() / floatValue;
      float scaledWidth = instance.getWindow().getScaledWidth();
      float scaledHeight = instance.getWindow().getScaledHeight();
      float floatValue4 = scaledWidth / 2.0F;
      float floatValue5 = scaledHeight / 2.0F;
      float x2 = (floatValue2 * 0.5F + 0.5F) * scaledWidth;
      float y2 = (0.5F - floatValue3 * 0.5F) * scaledHeight;
      if (!flag && x2 >= 0.0F && x2 <= scaledWidth && y2 >= 0.0F && y2 <= scaledHeight) {
        return new Vector3f(x2, y2, 0.0F);
      }
      float floatValue6 = x2 - floatValue4;
      float floatValue7 = y2 - floatValue5;
      if (floatValue6 == 0.0F && floatValue7 == 0.0F) {
        floatValue7 = 1.0F;
      }
      float floatValue8 = scaledWidth / 2.0F - 10.0F;
      float floatValue9 = scaledHeight / 2.0F - 10.0F;
      float MAX_VALUE = Float.MAX_VALUE;
      float MAX_VALUE2 = Float.MAX_VALUE;
      if (floatValue6 != 0.0F) {
        MAX_VALUE = Math.abs(floatValue8 / floatValue6);
      }
      if (floatValue7 != 0.0F) {
        MAX_VALUE2 = Math.abs(floatValue9 / floatValue7);
      }
      float floatValue10 = Math.min(MAX_VALUE, MAX_VALUE2);
      return new Vector3f(
          floatValue4 + floatValue6 * floatValue10, floatValue5 + floatValue7 * floatValue10, 0.0F);
    } else {
      return null;
    }
  }

  public static final class ScreenBounds {
    public double x;
    public double y;
    public double z;
    public double distance;
    public boolean enabled;

    public void updateX(double x2, double y2, double z2, double distance2, boolean enabled2) {
      this.x = x2;
      this.y = y2;
      this.z = z2;
      this.distance = distance2;
      this.enabled = enabled2;
    }
  }
}
