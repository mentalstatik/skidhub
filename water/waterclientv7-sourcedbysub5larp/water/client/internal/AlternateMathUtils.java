package water.client.internal;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateMathUtils implements AlternateMinecraftAccess {
  public static final Matrix4f mat = new Matrix4f();
  public static final Matrix4f matMatrix4F = new Matrix4f();
  public static final Matrix4f primaryMat = new Matrix4f();

  public static float computeAmount(float floatValue, float floatValue2) {
    return floatValue - floatValue2 / 2.0F;
  }

  public static float computeAmount(float floatValue) {
    floatValue %= 360.0F;
    if (floatValue >= 180.0F) {
      floatValue -= 360.0F;
    }
    if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  public static Vec3d getCameraPos(Vec3d vec3d) {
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
        winCoordsDest.x / getWindow(), (height - winCoordsDest.y) / getWindow(), winCoordsDest.z);
  }

  public static double getWindow() {
    return instance.getWindow().getScaleFactor();
  }

  public static float computeAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    return floatValue3 - floatValue2 == 0.0F
        ? floatValue4
        : floatValue4
            + (floatValue5 - floatValue4)
                * ((floatValue - floatValue2) / (floatValue3 - floatValue2));
  }

  private static void applyAlternateMathUtils(double doubleValue, double doubleValue2) {
    if (doubleValue2 < doubleValue) {
      throw new IllegalArgumentException("max cannot be less than min.");
    }
  }

  public static double computeDistance(double doubleValue, int intValue) {
    return Math.round(doubleValue * Math.pow(10.0, intValue)) / Math.pow(10.0, intValue);
  }

  public static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    return (floatValue - floatValue2) / (floatValue3 - floatValue2);
  }

  public static Vector2f getX(Entity entity) {
    Vec3d vec3d =
        new Vec3d(entity.getX(), entity.getY(), entity.getZ())
            .subtract(
                new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ()));
    double doubleValue = Math.hypot(vec3d.x, vec3d.z);
    Vector2f vector2f =
        new Vector2f(
            (float) Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0F,
            (float) (-Math.toDegrees(Math.atan2(vec3d.y, doubleValue))));
    FeatureModule.ensureInitialized();
    return vector2f;
  }

  static float computeAmountWithAmount(float floatValue) {
    if ((floatValue = floatValue % 360.0F) >= 180.0F) {
      floatValue -= 360.0F;
    }
    if (floatValue < -180.0F) {
      floatValue += 360.0F;
    }
    return floatValue;
  }

  public static float computeAmountForAlternateMathUtils(float floatValue) {
    return (floatValue > 0.5 ? 1.0F - floatValue : floatValue) * 2.0F;
  }

  public static double computeDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue + doubleValue3 * (doubleValue2 - doubleValue);
  }

  public static int computeCount(int intValue, int intValue2, float floatValue) {
    return intValue + (int) (floatValue * (intValue2 - intValue));
  }

  public static float computeAmountWithAmountAmountAmount(
      float floatValue, float floatValue2, float floatValue3) {
    return floatValue + floatValue3 * (floatValue2 - floatValue);
  }

  public static boolean matchesDistance(
      double doubleValue,
      double doubleValue2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    return doubleValue >= floatValue
        && doubleValue <= floatValue + floatValue3
        && doubleValue2 >= floatValue2
        && doubleValue2 <= floatValue2 + floatValue4;
  }

  public static double computeDistanceWithDistanceDistanceDistance(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + (doubleValue - doubleValue2) * doubleValue3;
  }

  public static Vec3d computeDistance(Vec3d vec3d, Vec3d vec3d2, float floatValue) {
    return new Vec3d(
        computeDistanceWithDistanceDistanceDistance(vec3d.getX(), vec3d2.getX(), floatValue),
        computeDistanceWithDistanceDistanceDistance(vec3d.getY(), vec3d2.getY(), floatValue),
        computeDistanceWithDistanceDistanceDistance(vec3d.getZ(), vec3d2.getZ(), floatValue));
  }

  public static double computeDistanceForAlternateMathUtils(
      double doubleValue, double doubleValue2, double doubleValue3) {
    return doubleValue2 + doubleValue * (doubleValue3 - doubleValue2);
  }

  public static int computeCount(int intValue, int intValue2) {
    return intValue + (int) (Math.random() * (intValue2 - intValue + 1));
  }

  public static boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue > floatValue3
        && floatValue < floatValue3 + floatValue5
        && floatValue2 > floatValue4
        && floatValue2 < floatValue4 + floatValue6;
  }

  public static float computeAmountWithAmountAmount(float floatValue, float floatValue2) {
    return (float) (Math.random() * (floatValue2 - floatValue) + floatValue);
  }

  public static double computeAmount(
      double doubleValue,
      double doubleValue2,
      long longValue,
      RotationController rotationController) {
    double doubleValue3 = 0.0;
    if (rotationController.matchesTimestamp(longValue)) {
      doubleValue3 = computeAmountWithAmountAmount((float) doubleValue, (float) doubleValue2);
      rotationController.resetUpdatedAtMillis();
    }
    return doubleValue3;
  }

  public static float clamp(float floatValue, float floatValue2, float floatValue3) {
    return (1.0F - MathHelper.clamp(getCurrentFps() * floatValue3, 0.0F, 1.0F)) * floatValue
        + MathHelper.clamp(getCurrentFps() * floatValue3, 0.0F, 1.0F) * floatValue2;
  }

  public static double computeDistance(double doubleValue, double doubleValue2) {
    if (doubleValue == doubleValue2) {
      return doubleValue;
    }
    if (doubleValue > doubleValue2) {
      double doubleValue3 = doubleValue;
      doubleValue = doubleValue2;
      doubleValue2 = doubleValue3;
    }
    return ThreadLocalRandom.current().nextDouble() * (doubleValue2 - doubleValue) + doubleValue;
  }

  public static float computeAmountAndRandom(float floatValue, float floatValue2) {
    return (float) (Math.random() * (floatValue2 - floatValue) + floatValue);
  }

  public static double getApplyAlternateMathUtils() {
    applyAlternateMathUtils(-0.2, 0.2);
    return -0.2 + ThreadLocalRandom.current().nextDouble() * 0.4;
  }

  public static float getApplyAlternateMathUtils(float floatValue, float floatValue2) {
    double doubleValue = floatValue;
    double doubleValue2 = floatValue2;
    applyAlternateMathUtils(doubleValue, doubleValue2);
    return floatValue + ThreadLocalRandom.current().nextFloat() * (floatValue2 - floatValue);
  }

  public static double computeDistanceWithDistanceDistance(
      double doubleValue, double doubleValue2) {
    return doubleValue - doubleValue2;
  }

  public static float getCurrentFps() {
    float currentFps = instance.getCurrentFps();
    return currentFps > 0.0F ? 1.0F / currentFps : 1.0F;
  }

  public static String format(long longValue) {
    long longValue2 = longValue / 3600000L;
    long longValue3 = longValue % 3600000L / 60000L;
    long longValue4 = longValue % 360000L % 60000L / 1000L;
    return String.format("%02d:%02d:%02d", longValue2, longValue3, longValue4);
  }

  public static double computeDistanceWithDistanceCount(double doubleValue, int intValue) {
    double doubleValue2 = Math.pow(10.0, intValue);
    return Math.round(doubleValue * doubleValue2) / doubleValue2;
  }

  public static double getScale(double doubleValue, double doubleValue2) {
    double doubleValue3 = Math.round(doubleValue / doubleValue2) * doubleValue2;
    BigDecimal bigDecimal = new BigDecimal(doubleValue3);
    bigDecimal = bigDecimal.setScale(2, RoundingMode.HALF_UP);
    return bigDecimal.doubleValue();
  }

  public static double computeDistance(double doubleValue) {
    return Math.round(doubleValue * 100.0) / 100.0;
  }

  public static double computeDistanceWithDistance(double doubleValue) {
    double doubleValue2 = Math.round(doubleValue / 15.0) * 15.0;
    return Math.round(doubleValue2 * 100.0) / 100.0;
  }

  public static double max(double fly) {
    return Math.max(0.0, Math.min(1.0, fly));
  }

  public static float max(float rainGradient, float floatValue, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue, floatValue2));
  }

  public static int max(int intValue, int intValue2, int intValue3) {
    return Math.max(intValue, Math.min(intValue2, intValue3));
  }

  public static double maxWithDistance(double fly) {
    return max(fly);
  }

  public static float max(float floatValue) {
    return max(0.0F, 1.0F, floatValue);
  }

  public static double computeDistance(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6) {
    double doubleValue7 = computeDistanceWithDistanceDistance(doubleValue4, doubleValue);
    double doubleValue8 = computeDistanceWithDistanceDistance(doubleValue5, doubleValue2);
    double doubleValue9 = computeDistanceWithDistanceDistance(doubleValue6, doubleValue3);
    return MathHelper.sqrt(
        (float)
            (doubleValue7 * doubleValue7
                + doubleValue8 * doubleValue8
                + doubleValue9 * doubleValue9));
  }

  public static double computeDistance(BlockPos blockPos, BlockPos blockPos2) {
    double doubleValue = computeDistanceWithDistanceDistance(blockPos.getX(), blockPos2.getX());
    double doubleValue2 = computeDistanceWithDistanceDistance(blockPos.getY(), blockPos2.getY());
    double doubleValue3 = computeDistanceWithDistanceDistance(blockPos.getZ(), blockPos2.getZ());
    return MathHelper.sqrt(
        (float)
            (doubleValue * doubleValue
                + doubleValue2 * doubleValue2
                + doubleValue3 * doubleValue3));
  }

  public static float computeGetClass(
      float floatValue,
      float rainGradient,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    floatValue = max(rainGradient, floatValue2, floatValue);
    float floatValue5 = (floatValue - rainGradient) / (floatValue2 - rainGradient);
    return PrimitiveBufferWriter.computeGetClass(floatValue3, floatValue4, floatValue5);
  }

  private AlternateMathUtils() {
    throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
  }

  public static void ensureInitialized() {}
}
