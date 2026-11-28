package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import water.client.internal.alternate.AuraModule;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class MovementUtils implements AlternateMinecraftAccess {
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  public static double toRadians(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue2 < 0.0F) {
      floatValue += 180.0F;
    }
    float floatValue4 = 1.0F;
    if (floatValue2 < 0.0F) {
      floatValue4 = -0.5F;
    }
    if (floatValue2 > 0.0F) {
      floatValue4 = 0.5F;
    }
    if (floatValue3 > 0.0F) {
      floatValue -= 90.0F * floatValue4;
    }
    if (floatValue3 < 0.0F) {
      floatValue += 90.0F * floatValue4;
    }
    return Math.toRadians(floatValue);
  }

  public static boolean isPressed() {
    return instance.options.forwardKey.isPressed()
        || instance.options.backKey.isPressed()
        || instance.options.leftKey.isPressed()
        || instance.options.rightKey.isPressed();
  }

  public static double[] getYaw(double doubleValue) {
    float[] floatValues = getWindow();
    return getYaw(floatValues[0], floatValues[1], doubleValue);
  }

  public static double[] getYaw(float floatValue, float floatValue2, double doubleValue) {
    float yaw = instance.player.getYaw();
    if (floatValue != 0.0F) {
      if (floatValue2 > 0.0F) {
        yaw += floatValue > 0.0F ? -45.0F : 45.0F;
      } else if (floatValue2 < 0.0F) {
        yaw += floatValue > 0.0F ? 45.0F : -45.0F;
      }
      floatValue2 = 0.0F;
      floatValue = floatValue > 0.0F ? 1.0F : -1.0F;
    }
    double doubleValue2 = Math.sin(Math.toRadians(yaw + 90.0F));
    double doubleValue3 = Math.cos(Math.toRadians(yaw + 90.0F));
    double doubleValue4 =
        floatValue * doubleValue * doubleValue3 + floatValue2 * doubleValue * doubleValue2;
    double doubleValue5 =
        floatValue * doubleValue * doubleValue2 - floatValue2 * doubleValue * doubleValue3;
    double[] doubleValues = new double[] {doubleValue4, doubleValue5};
    FeatureModule.ensureInitialized();
    return doubleValues;
  }

  public static void getYaw(AlternatePlayerInputEvent alternatePlayerInputEvent, float floatValue) {
    float amount = alternatePlayerInputEvent.getAmount();
    float primaryAmount = alternatePlayerInputEvent.getPrimaryAmount();
    double doubleValue =
        MathHelper.wrapDegrees(
            Math.toDegrees(
                toRadians(
                    instance.player.isFlyingVehicle() ? instance.player.getYaw() : floatValue,
                    amount,
                    primaryAmount)));
    if (amount != 0.0F || primaryAmount != 0.0F) {
      float floatValue2 = 0.0F;
      float floatValue3 = 0.0F;
      float MAX_VALUE = Float.MAX_VALUE;
      for (float index = -1.0F; index <= 1.0F; index++) {
        for (float index2 = -1.0F; index2 <= 1.0F; index2++) {
          if (index2 != 0.0F || index != 0.0F) {
            double doubleValue2 =
                MathHelper.wrapDegrees(
                    Math.toDegrees(toRadians(instance.player.getYaw(), index, index2)));
            double doubleValue3 = Math.abs(doubleValue - doubleValue2);
            if (doubleValue3 < MAX_VALUE) {
              MAX_VALUE = (float) doubleValue3;
              floatValue2 = index;
              floatValue3 = index2;
            }
          }
        }
      }
      alternatePlayerInputEvent.setAmount(floatValue2);
      alternatePlayerInputEvent.setPrimaryAmount(floatValue3);
    }
  }

  public static float[] getWindow() {
    float index = 0.0F;
    float index2 = 0.0F;
    instance.getWindow().getHandle();
    if (InputUtil.isKeyPressed(
        MinecraftClient.getInstance().getWindow(),
        instance.options.forwardKey.getDefaultKey().getCode())) {
      index = 1.0F;
    }
    if (InputUtil.isKeyPressed(
        MinecraftClient.getInstance().getWindow(),
        instance.options.backKey.getDefaultKey().getCode())) {
      index--;
    }
    if (InputUtil.isKeyPressed(
        MinecraftClient.getInstance().getWindow(),
        instance.options.leftKey.getDefaultKey().getCode())) {
      index2 = 1.0F;
    }
    if (InputUtil.isKeyPressed(
        MinecraftClient.getInstance().getWindow(),
        instance.options.rightKey.getDefaultKey().getCode())) {
      index2--;
    }
    return new float[] {index, index2};
  }

  public static void setPressed() {
    float[] floatValues = getWindow();
    float floatValue = floatValues[0];
    float floatValue2 = floatValues[1];
    if (floatValue != 0.0F || floatValue2 != 0.0F) {
      Box boundingBox = AuraModule.get.getBoundingBox();
      double x = MathHelper.lerp(Math.random(), boundingBox.minX, boundingBox.maxX);
      double value2 = MathHelper.lerp(Math.random(), boundingBox.minY, boundingBox.maxY);
      double z = MathHelper.lerp(Math.random(), boundingBox.minZ, boundingBox.maxZ);
      value2 =
          MathHelper.clamp(
              value2,
              AuraModule.get.getY() + 0.2,
              AuraModule.get.getY() + AuraModule.get.getHeight() - 0.2);
      Vec3d vec3d = new Vec3d(x, value2, z);
      Vec3d vec3d2 = vec3d.subtract(instance.player.getEyePos()).normalize();
      float floatValue3 =
          (float) MathHelper.wrapDegrees(Math.toDegrees(Math.atan2(vec3d2.z, vec3d2.x)) - 90.0);
      double doubleValue =
          MathHelper.wrapDegrees(
              Math.toDegrees(
                  toRadians(
                      instance.player.isFlyingVehicle() ? instance.player.getYaw() : floatValue3,
                      floatValue,
                      floatValue2)));
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float MAX_VALUE = Float.MAX_VALUE;
      for (float index = -1.0F; index <= 1.0F; index++) {
        for (float index2 = -1.0F; index2 <= 1.0F; index2++) {
          if (index2 != 0.0F || index != 0.0F) {
            double doubleValue2 =
                MathHelper.wrapDegrees(
                    Math.toDegrees(toRadians(instance.player.getYaw(), index, index2)));
            double doubleValue3 = Math.abs(doubleValue - doubleValue2);
            if (doubleValue3 < MAX_VALUE) {
              MAX_VALUE = (float) doubleValue3;
              floatValue4 = index;
              floatValue5 = index2;
            }
          }
        }
      }
      instance.options.forwardKey.setPressed(floatValue4 > 0.0F);
      instance.options.backKey.setPressed(floatValue4 < 0.0F);
      instance.options.leftKey.setPressed(floatValue5 > 0.0F);
      instance.options.rightKey.setPressed(floatValue5 < 0.0F);
    }
  }

  public static void setPressed(float floatValue) {
    float[] floatValues = getWindow();
    float floatValue2 = floatValues[0];
    float floatValue3 = floatValues[1];
    if (floatValue2 != 0.0F || floatValue3 != 0.0F) {
      double doubleValue =
          MathHelper.wrapDegrees(
              Math.toDegrees(
                  toRadians(
                      instance.player.isFlyingVehicle() ? instance.player.getYaw() : floatValue,
                      floatValue2,
                      floatValue3)));
      float floatValue4 = 0.0F;
      float floatValue5 = 0.0F;
      float MAX_VALUE = Float.MAX_VALUE;
      for (float index = -1.0F; index <= 1.0F; index++) {
        for (float index2 = -1.0F; index2 <= 1.0F; index2++) {
          if (index2 != 0.0F || index != 0.0F) {
            double doubleValue2 =
                MathHelper.wrapDegrees(
                    Math.toDegrees(toRadians(instance.player.getYaw(), index, index2)));
            double doubleValue3 = Math.abs(doubleValue - doubleValue2);
            if (doubleValue3 < MAX_VALUE) {
              MAX_VALUE = (float) doubleValue3;
              floatValue4 = index;
              floatValue5 = index2;
            }
          }
        }
      }
      instance.options.forwardKey.setPressed(floatValue4 > 0.0F);
      instance.options.backKey.setPressed(floatValue4 < 0.0F);
      instance.options.leftKey.setPressed(floatValue5 > 0.0F);
      instance.options.rightKey.setPressed(floatValue5 < 0.0F);
    }
  }

  public static float[] computeAmountArray(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    double doubleValue = toRadians(floatValue4, floatValue, floatValue2);
    double doubleValue2 = Math.toRadians(floatValue3);
    float floatValue5 = (float) Math.cos((doubleValue - doubleValue2));
    float floatValue6 = (float) Math.sin((doubleValue - doubleValue2));
    float floatValue7 = Math.max(Math.abs(floatValue), Math.abs(floatValue2));
    float floatValue8 = (float) Math.hypot(floatValue5, floatValue6);
    if (floatValue8 != 0.0F) {
      floatValue5 = floatValue5 / floatValue8 * floatValue7;
      floatValue6 = floatValue6 / floatValue8 * floatValue7;
    }
    return new float[] {floatValue5, floatValue6};
  }

  private MovementUtils() {
    throw new UnsupportedOperationException(elementCodec);
  }
}
