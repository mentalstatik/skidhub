package water.client.internal;

import java.security.SecureRandom;
import java.util.concurrent.ThreadLocalRandom;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import water.client.internal.alternate.AuraModule;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AimSmoothing implements AlternateMinecraftAccess {
  static int count;
  static float amount;
  static RotationController rotationController = new RotationController();
  static RotationController primaryRotationController = new RotationController();
  private static float primaryAmount = 0.0F;
  private static float secondaryAmount = 0.0F;
  private static int primaryCount = 0;
  private static int secondaryCount = 0;
  private static float tertiaryAmount = 0.0F;
  private static float quaternaryAmount = 0.0F;
  private static int tertiaryCount = 0;
  private static int quaternaryCount = 0;
  private static float quinaryAmount = 0.0F;
  private static float senaryAmount = 0.0F;
  private static int quinaryCount = 99;

  public static void getApplyAlternateMathUtils(
      LivingEntity livingEntity, boolean flag, float floatValue, boolean flag2) {
    CombatUtils.ensureInitialized();
    long updatedAtMillisTimestamp = System.currentTimeMillis();
    if (!AuraModule.primaryEnabled
        && updatedAtMillisTimestamp - AuraModule.updatedAtMillis >= AuraModule.timestamp) {
      AuraModule.primaryEnabled = true;
      AuraModule.updatedAtMillisTimestamp = updatedAtMillisTimestamp;
      AuraModule.primaryCount = ThreadLocalRandom.current().nextInt(270, 390);
      AuraModule.updatedAtMillis = updatedAtMillisTimestamp;
      AuraModule.timestamp = ThreadLocalRandom.current().nextLong(6500L, 7200L);
    }
    boolean flag3 = false;
    if (AuraModule.primaryEnabled
        && updatedAtMillisTimestamp - AuraModule.updatedAtMillisTimestamp
            >= AuraModule.primaryCount) {
      AuraModule.primaryEnabled = false;
    }
    if (updatedAtMillisTimestamp - AuraModule.updatedAtMillisTimestamp
        >= AuraModule.primaryCount + 40L) {
      flag3 = true;
    }
    instance.player.getEyePos();
    Math.cos(System.currentTimeMillis() / 450.0);
    Math.cos(System.currentTimeMillis() / 500.0);
    Math.cos(System.currentTimeMillis() / 14000.0);
    Math.cos(System.currentTimeMillis() / 2500L);
    Vec3d y = AimRotationUtils.getY(livingEntity);
    float yaw = InstantRotation.yaw;
    if (flag && AimRotationUtils.length(livingEntity) < floatValue && !flag2) {
      amount = AlternateMathUtils.getApplyAlternateMathUtils(6.0F, 7.0F);
    }
    float applyAlternateMathUtils = AlternateMathUtils.getApplyAlternateMathUtils(22.0F, 28.0F);
    float floatValue2 = 0.0F;
    AlternateMathUtils.getApplyAlternateMathUtils(0.0F, 3.5F);
    float floatValue3 = (float) Math.cos(System.currentTimeMillis() / 40.0);
    float floatValue4 = (float) Math.sin(System.currentTimeMillis() / 70.0);
    if (amount > 0.0F) {
      applyAlternateMathUtils = AlternateMathUtils.getApplyAlternateMathUtils(70.0F, 120.0F);
      yaw = (float) Math.toDegrees(Math.atan2(-y.x, y.z));
      floatValue2 = (floatValue3 + floatValue4) * computeGetClass(1.0F, 2.0F);
      amount--;
    }
    float floatValue5 =
        (float)
            MathHelper.clamp(-Math.toDegrees(Math.atan2(y.y, Math.hypot(y.x, y.z))), -90.0, 90.0);
    float floatValue6 = floatValue3 * computeGetClass(13.0F, 15.0F) + floatValue2;
    float floatValue7 = floatValue4 * computeGetClass(5.0F, 7.0F) + floatValue2;
    float floatValue8 =
        AuraModule.primaryEnabled
            ? -AlternateMathUtils.getApplyAlternateMathUtils(80.0F, 90.0F)
            : floatValue5;
    Rotation rotation = new Rotation(yaw + floatValue6, floatValue8 + floatValue7);
    float floatValue9 =
        AuraModule.primaryEnabled
            ? computeGetClass(120.0F, 170.0F)
            : (flag3 ? computeGetClass(120.0F, 170.0F) : computeGetClass(6.0F, 8.0F));
    SmoothRotation.canComputeAmount(
        rotation, applyAlternateMathUtils, floatValue9, 25.0F, 25.0F, 0, 15);
  }

  public static float computeGetClass(float floatValue, float floatValue2) {
    return PrimitiveBufferWriter.computeGetClass(
        floatValue2, floatValue, new SecureRandom().nextFloat());
  }

  public static void computeAmount(LivingEntity livingEntity, boolean flag) {
    Math.sin(System.currentTimeMillis() / 1200.0);
    Math.sin(System.currentTimeMillis() / 900.0);
    Math.cos(System.currentTimeMillis() / 1200.0);
    CombatUtils.ensureInitialized();
    Math.cos(System.currentTimeMillis() / 700L);
    Math.sin(System.currentTimeMillis() / 900.0);
    Vec3d vec3d =
        TargetSelector.getBestVector3dOnEntityBox(livingEntity.getBoundingBox(), false)
            .subtract(instance.player.getEyePos());
    boolean flag2 = false;
    if (flag) {
      count = 4;
    }
    if (count > 0) {
      flag2 = true;
      count--;
    }
    float floatValue = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float floatValue2 =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    float floatValue3 = 0.0F;
    if (flag2) {
      floatValue3 =
          AlternateMathUtils.computeAmountAndRandom(-3.0F, 4.0F)
              + (float) (2.0 * Math.sin(System.currentTimeMillis() / 30.0));
    }
    float floatValue4 =
        AlternateMathUtils.computeAmountAndRandom(-3.0F, 3.0F)
            + (float) (3.0 * Math.cos(System.currentTimeMillis() / 40.0));
    float floatValue5 =
        AlternateMathUtils.computeAmountAndRandom(-1.0F, 1.0F)
            + (float) (6.0 * Math.sin(System.currentTimeMillis() / 240.0));
    Rotation rotation =
        new Rotation(floatValue + floatValue4 + floatValue3, floatValue2 + floatValue5);
    float count2 = AlternateMathUtils.computeCount(90, 110);
    float applyAlternateMathUtils = AlternateMathUtils.getApplyAlternateMathUtils(16.0F, 21.0F);
    SmoothRotation.canComputeAmount(rotation, count2, applyAlternateMathUtils, 30.0F, 30.0F, 1, 15);
  }

  public static void computeAmountForPlayer(LivingEntity livingEntity, boolean flag) {
    float floatValue = 0.3F * (float) Math.cos(System.currentTimeMillis() / 2200.0);
    float z =
        0.03F * (float) Math.sin(System.currentTimeMillis() / 900.0)
            + 0.06F * (float) Math.cos(System.currentTimeMillis() / 1200.0);
    float x =
        0.2F * (float) Math.cos(System.currentTimeMillis() / 700.0)
            + 0.04F * (float) Math.sin(System.currentTimeMillis() / 900.0);
    Vec3d eyePos = instance.player.getEyePos();
    CombatUtils.ensureInitialized();
    Vec3d vec3d =
        new Vec3d(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ())
            .add(x, livingEntity.getHeight() - 0.35F - floatValue, z)
            .subtract(eyePos)
            .normalize();
    boolean flag2 = false;
    if (flag) {
      count = 4;
    }
    if (count > 0) {
      flag2 = true;
      count--;
    }
    float floatValue2 = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float floatValue3 =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    float floatValue4 = 0.0F;
    if (flag2) {
      floatValue4 =
          (float) (3.0 * Math.sin(System.currentTimeMillis() / 30.0))
              + (float)
                  (AlternateMathUtils.computeCount(3, 4)
                      * Math.cos(System.currentTimeMillis() / 60.0));
    }
    Rotation rotation =
        new Rotation(
            floatValue2 + floatValue4 + ThreadLocalRandom.current().nextFloat(-2.0F, 2.0F),
            floatValue3 + ThreadLocalRandom.current().nextFloat(-2.0F, 2.0F) + floatValue4);
    float floatValue5 =
        (float) AlternateMathUtils.computeAmount(60.0, 80.0, 70L, rotationController);
    float floatValue6 =
        (float) AlternateMathUtils.computeAmount(10.0, 20.0, 240L, primaryRotationController);
    SmoothRotation.canComputeAmount(rotation, floatValue5, floatValue6, 30.0F, 30.0F, 1, 15);
    FeatureModule.ensureInitialized();
  }

  public static void getEyePos(LivingEntity livingEntity) {
    Vec3d eyePos = instance.player.getEyePos();
    Vec3d vec3d =
        new Vec3d(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ())
            .add(0.0, livingEntity.getHeight() / 2.0F, 0.0)
            .subtract(eyePos)
            .normalize();
    float floatValue = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float floatValue2 =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    Rotation rotation =
        new Rotation(
            floatValue + ThreadLocalRandom.current().nextFloat(-2.0F, 2.0F),
            floatValue2 + ThreadLocalRandom.current().nextFloat(-1.0F, 1.0F));
    SmoothRotation.canComputeAmount(rotation, 45.0F, 180.0F, 45.0F, 180.0F, 0, 15);
  }

  public static void computeCount(LivingEntity livingEntity) {
    float y =
        livingEntity.getHeight() / 2.0F * (float) Math.cos(System.currentTimeMillis() / 2200.0);
    float z = 0.16F * (float) Math.cos(System.currentTimeMillis() / 1250.0);
    float x = 0.22F * (float) Math.sin(System.currentTimeMillis() / 1700.0);
    Vec3d vec3d =
        TargetSelector.getBestVector3dOnEntityBox(livingEntity.getBoundingBox(), false)
            .add(x, y, z)
            .subtract(instance.player.getEyePos());
    float floatValue = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float pitch =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    float amountAndRandom = AlternateMathUtils.computeAmountAndRandom(7.0F, 9.0F);
    float count2 = AlternateMathUtils.computeCount(60, 80);
    Rotation rotation = new Rotation(floatValue + AlternateMathUtils.computeCount(-1, 2), pitch);
    float floatValue2;
    float floatValue3 = floatValue2 = AlternateMathUtils.computeCount(20, 30);
    SmoothRotation.canComputeAmount(
        rotation, count2, amountAndRandom, floatValue3, floatValue2, 1, 15);
  }

  public static void acceptLivingEntity(LivingEntity livingEntity, boolean flag) {}

  public static void computeAmountWithLivingEntityEnabled(LivingEntity livingEntity, boolean flag) {
    double x = livingEntity.getX() - livingEntity.lastX;
    double doubleValue = livingEntity.getY() - livingEntity.lastY;
    CombatUtils.ensureInitialized();
    double z = livingEntity.getZ() - livingEntity.lastZ;
    Box box = livingEntity.getBoundingBox().offset(x, doubleValue * 0.5, z);
    Vec3d bestVector3dOnEntityBox = TargetSelector.getBestVector3dOnEntityBox(box, false);
    Vec3d vec3d = bestVector3dOnEntityBox.subtract(instance.player.getEyePos());
    float floatValue = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float floatValue2 =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    boolean flag2 = false;
    if (flag) {
      count = 3;
    }
    if (count > 0) {
      flag2 = true;
      count--;
    }
    float floatValue3 = flag2 ? AlternateMathUtils.computeAmountAndRandom(-1.5F, 1.5F) : 0.0F;
    float floatValue4 = flag2 ? AlternateMathUtils.computeAmountAndRandom(-0.8F, 0.8F) : 0.0F;
    float count2 = AlternateMathUtils.computeCount(200, 260);
    float count3 = AlternateMathUtils.computeCount(160, 220);
    Rotation rotation = new Rotation(floatValue + floatValue3, floatValue2 + floatValue4);
    SmoothRotation.canComputeAmount(rotation, count2, count3, 50.0F, 50.0F, 2, 15);
  }

  public static void computeAmount(LivingEntity livingEntity) {
    Vec3d bestVector3dOnEntityBox =
        TargetSelector.getBestVector3dOnEntityBox(livingEntity.getBoundingBox(), false);
    CombatUtils.ensureInitialized();
    Vec3d vec3d = bestVector3dOnEntityBox.subtract(instance.player.getEyePos());
    float yaw = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
    float pitch =
        (float)
            MathHelper.clamp(
                -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))), -90.0, 90.0);
    float age = instance.player.age;
    float floatValue =
        (float) (Math.sin(age * 0.08) * 0.04)
            + AlternateMathUtils.computeAmountAndRandom(-0.5F, 0.5F);
    float floatValue2 =
        (float) (Math.cos(age * 0.11) * 0.025)
            + AlternateMathUtils.computeAmountAndRandom(-0.5F, 0.5F);
    yaw += floatValue;
    pitch += floatValue2;
    float mouseSensitivity = CombatCooldown.getMouseSensitivity();
    if (mouseSensitivity > 0.0F) {
      yaw -= (yaw - instance.player.getYaw()) % mouseSensitivity;
      pitch -= (pitch - instance.player.getPitch()) % mouseSensitivity;
    }
    Rotation rotation = new Rotation(yaw, pitch);
    SmoothRotation.canComputeAmount(rotation, 360.0F, 360.0F, 360.0F, 360.0F, 2, 15);
  }

  public static void computeAmount(LivingEntity livingEntity, boolean flag, String text) {
    float floatValue = 0.25F * (float) Math.cos(System.currentTimeMillis() / 1500L);
    float z = 0.2F * (float) Math.cos(System.currentTimeMillis() / 700L);
    float x = 0.2F * (float) Math.cos(System.currentTimeMillis() / 900L);
    CombatUtils.ensureInitialized();
    Vec3d eyePos = instance.player.getEyePos();
    Vec3d vec3d =
        new Vec3d(livingEntity.getX(), livingEntity.getY(), livingEntity.getZ())
            .add(x, MathHelper.clamp(eyePos.y - livingEntity.getY(), 0.0, 0.8) - floatValue, z)
            .subtract(eyePos)
            .normalize();
    if (text.contains("Fast")) {
      float yaw = InstantRotation.yaw;
      float pitch = InstantRotation.pitch;
      float amountAndRandom = AlternateMathUtils.computeAmountAndRandom(190.0F, 245.0F);
      if (flag) {
        yaw = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
        pitch =
            (float)
                MathHelper.clamp(
                    -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))),
                    -90.0,
                    90.0);
      }
      Rotation rotation = new Rotation(yaw + 0.0F, pitch + 0.0F);
      SmoothRotation.canComputeAmount(
          rotation, amountAndRandom, amountAndRandom, 40.0F, 40.0F, 1, 7);
    } else if (text.contains("Smooth")) {
      float yaw2 = InstantRotation.yaw;
      float pitch2 = InstantRotation.pitch;
      float floatValue2 = 24.0F;
      if (flag) {
        count = 3;
        floatValue2 = 88.0F;
      }
      if (count > 0) {
        yaw2 = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
        pitch2 =
            (float)
                MathHelper.clamp(
                    -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))),
                    -90.0,
                    90.0);
        count--;
      }
      Rotation rotation2 = new Rotation(yaw2 + 0.0F, pitch2 + 0.0F);
      SmoothRotation.canComputeAmount(rotation2, floatValue2, floatValue2, 40.0F, 40.0F, 1, 7);
    } else if (text.contains("Random")) {
      float yaw3 = InstantRotation.yaw;
      float pitch3 = InstantRotation.pitch;
      float amountAndRandom2 = AlternateMathUtils.computeAmountAndRandom(30.0F, 35.0F);
      if (flag) {
        count = AlternateMathUtils.computeCount(2, 4);
      }
      if (count > 0) {
        amountAndRandom2 = AlternateMathUtils.computeAmountAndRandom(140.0F, 220.0F);
        yaw3 = (float) Math.toDegrees(Math.atan2(-vec3d.x, vec3d.z));
        pitch3 =
            (float)
                MathHelper.clamp(
                    -Math.toDegrees(Math.atan2(vec3d.y, Math.hypot(vec3d.x, vec3d.z))),
                    -90.0,
                    90.0);
        count--;
      }
      float floatValue5 =
          ThreadLocalRandom.current().nextFloat(-3.0F, 3.0F)
              + (float)
                  (AlternateMathUtils.computeAmountAndRandom(4.0F, 5.0F)
                      * Math.cos(System.currentTimeMillis() / 150.0))
              + (float)
                  (AlternateMathUtils.computeAmountAndRandom(4.0F, 5.0F)
                      * Math.sin(System.currentTimeMillis() / 50.0))
              + (float)
                      (AlternateMathUtils.computeAmountAndRandom(5.0F, 8.0F)
                          * Math.sin(System.currentTimeMillis() / 130.0))
                  * (float)
                      (AlternateMathUtils.computeAmountAndRandom(4.0F, 7.0F)
                          * Math.cos(System.currentTimeMillis() / 650.0))
              + (float)
                      (AlternateMathUtils.computeAmountAndRandom(12.0F, 18.0F)
                          * Math.sin(System.currentTimeMillis() / 80.0))
                  * (float)
                      (AlternateMathUtils.computeAmountAndRandom(2.0F, 3.0F)
                          * Math.cos(System.currentTimeMillis() / 2650.0));
      float floatValue6 =
          ThreadLocalRandom.current().nextFloat(-1.0F, 1.0F)
              + (float)
                  (AlternateMathUtils.computeAmountAndRandom(2.0F, 3.0F)
                      * Math.cos(System.currentTimeMillis() / 170.0))
              + (float)
                  (AlternateMathUtils.computeAmountAndRandom(3.0F, 4.0F)
                      * Math.sin(System.currentTimeMillis() / 70.0))
              + (float)
                      (AlternateMathUtils.computeAmountAndRandom(1.0F, 2.0F)
                          * Math.sin(System.currentTimeMillis() / 110.0))
                  * (float)
                      (AlternateMathUtils.computeAmountAndRandom(1.0F, 2.0F)
                          * Math.cos(System.currentTimeMillis() / 350.0));
      Rotation rotation3 = new Rotation(yaw3 + floatValue5 / 4.0F, pitch3 + floatValue6);
      SmoothRotation.canComputeAmount(
          rotation3, amountAndRandom2, amountAndRandom2, 40.0F, 40.0F, 1, 7);
    }
  }

  public static void getAmount(LivingEntity livingEntity, boolean flag) {
    NeuralAimEngine instance2 = NeuralAimEngine.getINSTANCE();
    CombatUtils.ensureInitialized();
    instance2.canMessage();
    float yaw = instance.player.getYaw();
    float pitch = instance.player.getPitch();
    instance2.canCopyOf(livingEntity, flag, yaw, pitch);
    if (instance2.matchesState() && instance2.isEnabled()) {
      float count2 = instance2.computeCount();
      float countAndSenaryCount = instance2.computeCountAndSenaryCount();
      count2 = MathHelper.clamp(count2, -60.0F, 60.0F);
      countAndSenaryCount = MathHelper.clamp(countAndSenaryCount, -40.0F, 40.0F);
      float floatValue = Math.abs(count2);
      float floatValue2 = Math.abs(countAndSenaryCount);
      boolean flag2 = ThreadLocalRandom.current().nextFloat() < 0.12F;
      boolean flag3 = ThreadLocalRandom.current().nextFloat() < 0.12F;
      float floatValue3 = count2 - primaryAmount;
      boolean flag4 =
          Math.signum(floatValue3) != 0.0F
              && Math.signum(floatValue3) == Math.signum(tertiaryAmount);
      if (flag4) {
        primaryCount = (primaryCount + 1);
      } else {
        primaryCount = 0;
      }
      if (floatValue > 0.05F && floatValue < 32.0F) {
        float floatValue4 = Math.max(0.45F, 0.12F * floatValue);
        if (flag2) {
          floatValue4 *= 2.0F;
        }
        float floatValue5 =
            (ThreadLocalRandom.current().nextFloat() - ThreadLocalRandom.current().nextFloat())
                * floatValue4;
        if (primaryCount >= 2) {
          float floatValue6 = -Math.signum(floatValue3) * Math.abs(floatValue5) * 0.65F;
          floatValue5 = floatValue5 * 0.5F + floatValue6;
          primaryCount = 0;
        }
        if (Math.signum(floatValue5) == Math.signum(quinaryAmount) && tertiaryCount >= 3) {
          floatValue5 = -floatValue5;
          tertiaryCount = 0;
        } else if (Math.signum(floatValue5) == Math.signum(quinaryAmount)) {
          tertiaryCount = (tertiaryCount + 1);
        } else {
          tertiaryCount = 0;
        }
        quinaryAmount = floatValue5;
        count2 += floatValue5;
      } else {
        tertiaryCount = 0;
      }
      float floatValue7 = countAndSenaryCount - secondaryAmount;
      boolean flag5 =
          Math.signum(floatValue7) != 0.0F
              && Math.signum(floatValue7) == Math.signum(quaternaryAmount);
      if (flag5) {
        secondaryCount = (secondaryCount + 1);
      } else {
        secondaryCount = 0;
      }
      if (floatValue2 > 0.05F && floatValue2 < 22.0F) {
        float floatValue8 = Math.max(0.3F, 0.12F * floatValue2);
        if (flag3) {
          floatValue8 *= 2.0F;
        }
        float floatValue9 =
            (ThreadLocalRandom.current().nextFloat() - ThreadLocalRandom.current().nextFloat())
                * floatValue8;
        if (secondaryCount >= 2) {
          float floatValue10 = -Math.signum(floatValue7) * Math.abs(floatValue9) * 0.65F;
          floatValue9 = floatValue9 * 0.5F + floatValue10;
          secondaryCount = 0;
        }
        if (Math.signum(floatValue9) == Math.signum(senaryAmount) && quaternaryCount >= 3) {
          floatValue9 = -floatValue9;
          quaternaryCount = 0;
        } else if (Math.signum(floatValue9) == Math.signum(senaryAmount)) {
          quaternaryCount = (quaternaryCount + 1);
        } else {
          quaternaryCount = 0;
        }
        senaryAmount = floatValue9;
        countAndSenaryCount += floatValue9;
      } else {
        quaternaryCount = 0;
      }
      tertiaryAmount = (count2 - primaryAmount);
      quaternaryAmount = (countAndSenaryCount - secondaryAmount);
      primaryAmount = count2;
      secondaryAmount = countAndSenaryCount;
      boolean flag6 = Math.abs(count2) > 16.0F || Math.abs(countAndSenaryCount) > 11.0F;
      if (flag6) {
        quinaryCount = 0;
      } else if (quinaryCount < 99) {
        quinaryCount = (quinaryCount + 1);
      }
      Rotation rotation = new Rotation(yaw + count2, pitch + countAndSenaryCount);
      SmoothRotation.canComputeAmount(rotation, 360.0F, 360.0F, 360.0F, 360.0F, 1, 15);
    }
  }

  private AimSmoothing() {
    throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
  }
}
