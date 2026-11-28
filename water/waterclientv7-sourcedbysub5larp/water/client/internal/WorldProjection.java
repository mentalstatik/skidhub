package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3fc;

public final class WorldProjection {
  private static final Matrix4f mat = new Matrix4f();
  private static final Matrix4f right = new Matrix4f();
  private static Vec3d vec3D;
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static boolean secondaryEnabled;
  private static long updatedAtNanos;
  private static float amount;
  private static float primaryAmount;
  private static Vec3d primaryVec3D;
  private static float yaw;
  private static float pitch;
  private static float x;
  private static float y;
  private static int framebufferWidth;
  private static int framebufferHeight;
  private static float secondaryAmount = 1.0F;
  private static float tertiaryAmount = 1.0F;
  private static Vec3d secondaryVec3D;
  private static float quaternaryAmount;
  private static float quinaryAmount;

  private WorldProjection() {}

  private static float max() {
    float floatValue = (float) (System.nanoTime() - updatedAtNanos) / 1000000.0F;
    if (secondaryEnabled) {
      float floatValue2 = amount;
      float floatValue3 = 1.0F - amount;
      float floatValue4 = floatValue / 250.0F;
      float floatValue5 = max(floatValue4);
      return floatValue2 + floatValue3 * computeAmountWithAmount(floatValue5);
    } else {
      return Math.max(0.0F, amount - floatValue / 50.0F * 0.08F);
    }
  }

  public static void resetSecondaryEnabled() {
    GuiShatterEffect.ensureInitialized();
    if (primaryEnabled && !secondaryEnabled) {
      secondaryEnabled = true;
      float floatValue = primaryAmount;
      amount = max(floatValue);
      updatedAtNanos = System.nanoTime();
      secondaryVec3D = primaryVec3D;
      quaternaryAmount = yaw;
      quinaryAmount = pitch;
    }
  }

  public static void getWindow(float floatValue, float floatValue2) {
    GuiShatterEffect.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null
        && instance.world != null
        && instance.player != null
        && instance.getWindow() != null
        && enabled) {
      Camera camera = instance.gameRenderer.getCamera();
      Vector3fc horizontalPlane = camera.getHorizontalPlane();
      double doubleValue = 7.5 * instance.getWindow().getFramebufferHeight() / 1080.0;
      primaryVec3D =
          camera
              .getCameraPos()
              .add(
                  horizontalPlane.x() * doubleValue,
                  horizontalPlane.y() * doubleValue,
                  horizontalPlane.z() * doubleValue);
      yaw = camera.getYaw();
      pitch = camera.getPitch();
      float framebufferHeight2 = instance.getWindow().getFramebufferHeight();
      float framebufferWidth2 = instance.getWindow().getFramebufferWidth();
      float[] floatValues = computeAmountArray(framebufferWidth2, framebufferHeight2);
      if (floatValues == null) {
        resetPrimaryEnabled();
      } else {
        x = floatValues[0];
        y = floatValues[1];
        framebufferWidth = instance.getWindow().getFramebufferWidth();
        framebufferHeight = instance.getWindow().getFramebufferHeight();
        secondaryAmount = max((floatValue <= 0.0F ? 1.0F : floatValue));
        tertiaryAmount =
            (Float.isFinite(floatValue2) && floatValue2 > 1.0E-4F ? floatValue2 : 1.0F);
        amount = 1.0F;
        updatedAtNanos = System.nanoTime();
        primaryAmount = amount;
        secondaryEnabled = false;
        primaryEnabled = true;
      }
    } else {
      resetPrimaryEnabled();
    }
  }

  public static void resetPrimaryEnabled() {
    primaryEnabled = false;
    secondaryEnabled = false;
  }

  public static long getTimestamp() {
    GuiShatterEffect.ensureInitialized();
    if (!primaryEnabled) {
      return 0L;
    } else if (secondaryEnabled) {
      float floatValue = (float) (System.nanoTime() - updatedAtNanos) / 1000000.0F;
      return (long) (Math.max(0.0F, 250.0F - floatValue) * 1000000.0F);
    } else {
      float floatValue2 = primaryAmount;
      return (long) (max(floatValue2) / 0.08F * 50.0F * 1000000.0F);
    }
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  private static float computeAmount(float floatValue) {
    float floatValue2 = 1.0F - floatValue;
    return 1.0F
        + -0.3F
            * (2.70158F * floatValue2 * floatValue2 * floatValue2
                - 1.70158F * floatValue2 * floatValue2);
  }

  public static long getUpdatedAtNanos() {
    return updatedAtNanos;
  }

  public static float getAmount() {
    if (!primaryEnabled) {
      return 0.0F;
    }
    float floatValue = primaryAmount;
    float floatValue2 = 1.0F - max(floatValue);
    float floatValue3 = secondaryAmount * (1.0F - floatValue2 * floatValue2 * floatValue2);
    return max(floatValue3);
  }

  private static float max(float floatValue) {
    return Math.max(0.0F, Math.min(1.0F, floatValue));
  }

  public static boolean matchesState() {
    GuiShatterEffect.ensureInitialized();
    return !primaryEnabled || (secondaryEnabled ? primaryAmount >= 1.0F : primaryAmount <= 0.0F);
  }

  public static float getAmountAndMax() {
    if (!primaryEnabled) {
      return 0.0F;
    }
    float floatValue = primaryAmount;
    float floatValue2 = 1.0F - max(floatValue);
    return 9.0F * Math.max(floatValue2 * floatValue2, 1.0F - secondaryAmount);
  }

  private static float computeAmountWithAmount(float floatValue) {
    return floatValue * floatValue * (3.0F - 2.0F * floatValue);
  }

  public static void set(Matrix4f matrix4f, Matrix4f matrix4f2, Vec3d vec3D2) {
    mat.set(matrix4f);
    right.set(matrix4f2);
    vec3D = vec3D2;
    enabled = true;
  }

  public static WorldPanelProjection.ProjectedPanel isFinite(int intValue) {
    if (!enabled) {
      return null;
    }
    Matrix4f matrix4f = mat;
    Matrix4f mat2 = right;
    Vector3d v = new Vector3d(vec3D.x, vec3D.y, vec3D.z);
    return WorldPanelProjection.isFinite(matrix4f, mat2, v, intValue);
  }

  public static Matrix4f getScale(
      WorldPanelProjection.ProjectedPanel projectedPanel, int intValue, int intValue2) {
    return !enabled
        ? null
        : WorldPanelProjection.getScale(
            projectedPanel,
            mat,
            right,
            new Vector3d(vec3D.x, vec3D.y, vec3D.z),
            intValue,
            intValue2);
  }

  private static float[] computeAmountArray(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float floatValue5 = matrix4f.m00() * floatValue + matrix4f.m10() * floatValue2 + matrix4f.m30();
    GuiShatterEffect.ensureInitialized();
    float floatValue6 = matrix4f.m01() * floatValue + matrix4f.m11() * floatValue2 + matrix4f.m31();
    float floatValue7 = matrix4f.m03() * floatValue + matrix4f.m13() * floatValue2 + matrix4f.m33();
    if (floatValue7 <= 0.05F) {
      return null;
    }
    float floatValue8 = 1.0F / floatValue7;
    return new float[] {
      (floatValue5 * floatValue8 * 0.5F + 0.5F) * floatValue3,
      (1.0F - (floatValue6 * floatValue8 * 0.5F + 0.5F)) * floatValue4
    };
  }

  public static boolean matchesStateForWorldProjection() {
    GuiShatterEffect.ensureInitialized();
    return primaryEnabled && secondaryEnabled;
  }

  public static float getAmountForTertiaryAmount() {
    return primaryEnabled ? tertiaryAmount : 1.0F;
  }

  public static boolean primaryMatchesState() {
    GuiShatterEffect.ensureInitialized();
    return primaryEnabled
        && primaryAmount > 0.0F
        && (secondaryEnabled || MinecraftClient.getInstance().currentScreen == null);
  }

  public static void getWindow() {
    GuiShatterEffect.ensureInitialized();
    if (primaryEnabled) {
      primaryAmount = max();
      if (secondaryEnabled) {
        getWindowForGameRenderer();
      }
    }
  }

  public static boolean canWindow() {
    GuiShatterEffect.ensureInitialized();
    if (!primaryEnabled) {
      return false;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance == null
        || instance.getWindow() == null
        || instance.getWindow().getFramebufferWidth() != framebufferWidth
        || instance.getWindow().getFramebufferHeight() != framebufferHeight;
  }

  public static Matrix4f computeAmount(float floatValue, float floatValue2) {
    GuiShatterEffect.ensureInitialized();
    if (primaryEnabled && enabled) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null
          && instance.world != null
          && (instance.currentScreen == null || secondaryEnabled)) {
        if ((int) floatValue == framebufferWidth && (int) floatValue2 == framebufferHeight) {
          float floatValue3 = primaryAmount;
          float floatValue4 = max(floatValue3);
          float floatValue5 = computeAmount(floatValue4);
          if (floatValue5 <= 0.001F) {
            return null;
          }
          return mul(floatValue5, floatValue, floatValue2);
        } else {
          return null;
        }
      } else {
        return null;
      }
    } else {
      return null;
    }
  }

  public static float getAmountForWorldProjection() {
    float floatValue;
    if (primaryEnabled) {
      float floatValue2 = primaryAmount;
      floatValue = 1.0F - max(floatValue2);
    } else {
      floatValue = 0.0F;
    }
    return floatValue;
  }

  private static float[] computeAmountArray(float floatValue, float floatValue2) {
    float floatValue3 = floatValue / 2.0F;
    GuiShatterEffect.ensureInitialized();
    float floatValue4 = floatValue2 / 2.0F;
    float x2 = (float) (primaryVec3D.x - vec3D.x);
    float y2 = (float) (primaryVec3D.y - vec3D.y);
    float z = (float) (primaryVec3D.z - vec3D.z);
    Matrix4f matrix4f =
        new Matrix4f(mat)
            .mul(right)
            .mul(
                new Matrix4f()
                    .translate(x2, y2, z)
                    .rotateY((float) Math.toRadians(-yaw + 180.0F))
                    .rotateX((float) Math.toRadians(-pitch + 180.0F))
                    .translate(-floatValue3, -floatValue4, 0.0F));
    Matrix4f matrix4f2 = matrix4f;
    float[] floatValues = computeAmountArray(matrix4f, 0.0F, floatValue4, floatValue, floatValue2);
    matrix4f2 = matrix4f;
    float[] floatValues2 =
        computeAmountArray(matrix4f, floatValue, floatValue4, floatValue, floatValue2);
    matrix4f2 = matrix4f;
    float[] floatValues3 = computeAmountArray(matrix4f, floatValue3, 0.0F, floatValue, floatValue2);
    matrix4f2 = matrix4f;
    float[] floatValues4 =
        computeAmountArray(matrix4f, floatValue3, floatValue2, floatValue, floatValue2);
    float NaN = Float.NaN;
    float floatValue5;
    if (floatValues != null
        && floatValues2 != null
        && Float.isFinite(
            floatValue5 =
                floatValue / Math.max(1.0E-4F, Math.abs(floatValues2[0] - floatValues[0])))
        && floatValue5 > 0.0F) {
      NaN = floatValue5;
    }
    floatValue5 = Float.NaN;
    float floatValue6;
    if (floatValues3 != null
        && floatValues4 != null
        && Float.isFinite(
            floatValue6 =
                floatValue2 / Math.max(1.0E-4F, Math.abs(floatValues4[1] - floatValues3[1])))
        && floatValue6 > 0.0F) {
      floatValue5 = floatValue6;
    }
    if (Float.isNaN(NaN) && Float.isNaN(floatValue5)) {
      return null;
    }
    if (Float.isNaN(NaN)) {
      NaN = floatValue5;
    }
    if (Float.isNaN(floatValue5)) {
      floatValue5 = NaN;
    }
    return new float[] {NaN, floatValue5};
  }

  private static float computeAmountForWorldProjection(float floatValue) {
    GuiShatterEffect.ensureInitialized();
    float floatValue2 = floatValue % 360.0F;
    if (floatValue2 >= 180.0F) {
      floatValue2 -= 360.0F;
    }
    if (floatValue2 < -180.0F) {
      floatValue2 += 360.0F;
    }
    return floatValue2;
  }

  private static void getWindowForGameRenderer() {
    GuiShatterEffect.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null
        && instance.world != null
        && instance.gameRenderer != null
        && instance.getWindow() != null) {
      Camera camera = instance.gameRenderer.getCamera();
      Vector3fc horizontalPlane = camera.getHorizontalPlane();
      double doubleValue = 7.5 * instance.getWindow().getFramebufferHeight() / 1080.0;
      Vec3d vec3d =
          camera
              .getCameraPos()
              .add(
                  horizontalPlane.x() * doubleValue,
                  horizontalPlane.y() * doubleValue,
                  horizontalPlane.z() * doubleValue);
      float floatValue = primaryGetAmount();
      primaryVec3D =
          new Vec3d(
              secondaryVec3D.x + (vec3d.x - secondaryVec3D.x) * floatValue,
              secondaryVec3D.y + (vec3d.y - secondaryVec3D.y) * floatValue,
              secondaryVec3D.z + (vec3d.z - secondaryVec3D.z) * floatValue);
      float floatValue2 = quaternaryAmount;
      float floatValue3 = camera.getYaw() - quaternaryAmount;
      yaw = (floatValue2 + computeAmountForWorldProjection(floatValue3) * floatValue);
      pitch = (quinaryAmount + (camera.getPitch() - quinaryAmount) * floatValue);
    }
  }

  private static float primaryGetAmount() {
    GuiShatterEffect.ensureInitialized();
    float floatValue = 1.0F - amount;
    if (floatValue <= 1.0E-4F) {
      return 1.0F;
    }
    float floatValue2 = (primaryAmount - amount) / floatValue;
    return max(floatValue2);
  }

  public static boolean isEnabled() {
    return enabled;
  }

  public static Matrix4f getTranslate(
      Vec3d vec3d,
      float floatValue,
      float floatValue2,
      float x2,
      float floatValue3,
      float floatValue4) {
    GuiShatterEffect.ensureInitialized();
    if (enabled && vec3d != null) {
      Float.isFinite(1.0F);
      if (true) {
        float x3 = (float) (vec3d.x - vec3D.x);
        float y2 = (float) (vec3d.y - vec3D.y);
        float z = (float) (vec3d.z - vec3D.z);
        Matrix4f right2 =
            new Matrix4f()
                .translate(x3, y2, z)
                .rotateY((float) Math.toRadians(-floatValue + 180.0F))
                .rotateX((float) Math.toRadians(-floatValue2 + 180.0F))
                .scale(x2, x2, x2)
                .scale(1.0F, 1.0F, 1.0F)
                .translate(-floatValue3, -floatValue4, 0.0F);
        return new Matrix4f(mat).mul(right).mul(right2);
      }
    }
    return null;
  }

  private static Matrix4f mul(float x2, float floatValue, float floatValue2) {
    float floatValue3 = floatValue / 2.0F;
    float floatValue4 = floatValue2 / 2.0F;
    float x3 = (float) (primaryVec3D.x - vec3D.x);
    float y2 = (float) (primaryVec3D.y - vec3D.y);
    float z = (float) (primaryVec3D.z - vec3D.z);
    Matrix4f right2 =
        new Matrix4f()
            .translate(x3, y2, z)
            .rotateY((float) Math.toRadians(-yaw + 180.0F))
            .rotateX((float) Math.toRadians(-pitch + 180.0F))
            .scale(x, y, (x + y) * 0.5F)
            .scale(x2, x2, 1.0F)
            .translate(-floatValue3, -floatValue4, 0.0F);
    return new Matrix4f(mat).mul(right).mul(right2);
  }

  public static float getYaw() {
    return yaw;
  }

  public static Vec3d getPrimaryVec3D() {
    return primaryVec3D;
  }

  public static float getPitch() {
    return pitch;
  }

  static {
    vec3D = Vec3d.ZERO;
    primaryVec3D = Vec3d.ZERO;
    secondaryVec3D = Vec3d.ZERO;
  }
}
