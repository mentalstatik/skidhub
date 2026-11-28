package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

public final class AimFeatureExtractor {
  private final int count;
  private static final float[] AMOUNT_ARRAY;
  private final AimFeatureScales aimFeatureScales;
  private final MinecraftClient instance = MinecraftClient.getInstance();
  private float prevYaw;
  private float prevPitch;
  private double x;
  private double y;
  private double z;
  private boolean hasPrev;

  public AimFeatureExtractor(int count2, AimFeatureScales aimFeatureScales2) {
    this.count = count2;
    this.aimFeatureScales = aimFeatureScales2;
  }

  public AimFeatureExtractor(AimFeatureScales aimFeatureScales2) {
    this(35, aimFeatureScales2);
  }

  public AimFeatureExtractor(NeuralAimModel neuralAimModel) {
    this(
        neuralAimModel.getCount(),
        new AimFeatureScales(
            neuralAimModel.getAmount(),
            neuralAimModel.getPrimaryAmount(),
            neuralAimModel.getSecondaryAmount(),
            neuralAimModel.getTertiaryAmount(),
            neuralAimModel.getQuaternaryAmount(),
            neuralAimModel.getQuinaryAmount()));
  }

  public void resetHasPrev() {
    this.hasPrev = false;
  }

  public AimFeatureExtractor.PreviousFrame getPreviousFrame() {
    return new AimFeatureExtractor.PreviousFrame(
        this.hasPrev, this.prevYaw, this.prevPitch, this.x, this.y, this.z);
  }

  public void updateHasPrev(AimFeatureExtractor.PreviousFrame previousFrame) {
    this.hasPrev = previousFrame.hasPrev;
    this.prevYaw = previousFrame.prevYaw;
    this.prevPitch = previousFrame.prevPitch;
    this.x = previousFrame.prevX;
    this.y = previousFrame.prevY;
    this.z = previousFrame.prevZ;
  }

  public float[] getX(LivingEntity entity, boolean flag, float prevYaw2, float prevPitch2) {
    NeuralAimModel.ensureInitialized();
    float[] floatValues = new float[this.count];
    ClientPlayerEntity player = this.instance.player;
    if (player == null) {
      this.hasPrev = false;
      return floatValues;
    }
    double doubleValue = Math.toRadians(prevYaw2);
    if (this.count > 0) {
      floatValues[0] = (float) Math.sin(doubleValue);
    }
    if (this.count > 1) {
      floatValues[1] = (float) Math.cos(doubleValue);
    }
    if (this.count > 2) {
      floatValues[2] = prevPitch2 / 90.0F;
    }
    if (this.hasPrev) {
      float floatValue = MathHelper.wrapDegrees(prevYaw2 - this.prevYaw);
      float floatValue2 = prevPitch2 - this.prevPitch;
      double x2 = player.getX();
      double doubleValue2 = x2 - this.x;
      x2 = player.getY();
      double doubleValue3 = x2 - this.y;
      x2 = player.getZ();
      double doubleValue4 = x2 - this.z;
      double doubleValue5 =
          Math.sqrt(
              doubleValue2 * doubleValue2
                  + doubleValue3 * doubleValue3
                  + doubleValue4 * doubleValue4);
      if (this.count > 3) {
        floatValues[3] = floatValue / this.aimFeatureScales.dyawScale();
      }
      if (this.count > 4) {
        floatValues[4] = floatValue2 / this.aimFeatureScales.dpitchScale();
      }
      if (this.count > 5) {
        floatValues[5] = (float) (doubleValue5 / this.aimFeatureScales.speedScale());
      }
      if (this.count > 6) {
        floatValues[6] = (float) player.getVelocity().y;
      }
    }
    this.prevYaw = prevYaw2;
    this.prevPitch = prevPitch2;
    this.x = player.getX();
    this.y = player.getY();
    this.z = player.getZ();
    this.hasPrev = true;
    if (this.count > 7) {
      floatValues[7] = player.isOnGround() ? 1.0F : 0.0F;
    }
    if (this.count > 8) {
      floatValues[8] = player.isSprinting() ? 1.0F : 0.0F;
    }
    if (this.count > 9) {
      floatValues[9] = player.handSwinging ? 1.0F : 0.0F;
    }
    if (this.count > 10) {
      floatValues[10] = player.getAttackCooldownProgress(0.0F);
    }
    if (this.count > 11) {
      floatValues[11] = flag ? 1.0F : 0.0F;
    }
    if (entity != null) {
      if (this.instance.world != null) {
        Vec3d eyePos = player.getEyePos();
        Box boundingBox = entity.getBoundingBox();
        double x4 = (boundingBox.minX + boundingBox.maxX) * 0.5;
        double z3 = (boundingBox.minZ + boundingBox.maxZ) * 0.5;
        double y3 = (boundingBox.minY + boundingBox.maxY) * 0.5;
        Vec3d end = new Vec3d(x4, y3, z3);
        double doubleValue6 = player.distanceTo(entity);
        double doubleValue7 =
            Math.sqrt(
                (x4 - player.getX()) * (x4 - player.getX())
                    + (z3 - player.getZ()) * (z3 - player.getZ()));
        double[] doubleValues = computeDistanceArray(eyePos, end);
        float floatValue3 = MathHelper.wrapDegrees((float) (doubleValues[0] - prevYaw2));
        float floatValue4 = (float) (doubleValues[1] - prevPitch2);
        double doubleValue8 = Math.toRadians(floatValue3);
        if (this.count > 12) {
          floatValues[12] = (float) Math.sin(doubleValue8);
        }
        if (this.count > 13) {
          floatValues[13] = (float) Math.cos(doubleValue8);
        }
        if (this.count > 14) {
          floatValues[14] = floatValue4 / this.aimFeatureScales.pitchDiffScale();
        }
        if (this.count > 15) {
          floatValues[15] = (float) (doubleValue6 / this.aimFeatureScales.distScale());
        }
        if (this.count > 16) {
          floatValues[16] = (float) (doubleValue7 / this.aimFeatureScales.distScale());
        }
        Vec3d velocity = entity.getVelocity();
        if (this.count > 17) {
          floatValues[17] = (float) velocity.x;
        }
        if (this.count > 18) {
          floatValues[18] = (float) velocity.y;
        }
        if (this.count > 19) {
          floatValues[19] = (float) velocity.z;
        }
        if (this.count > 20) {
          floatValues[20] = this.canType(eyePos, end) ? 1.0F : 0.0F;
        }
        if (this.count > 21) {
          floatValues[21] = (float) (boundingBox.maxX - boundingBox.minX);
        }
        if (this.count > 22) {
          floatValues[22] = (float) (boundingBox.maxY - boundingBox.minY);
        }
        if (this.count > 23) {
          floatValues[23] = entity.getStandingEyeHeight();
        }
        for (int index = 0; index < AMOUNT_ARRAY.length; index++) {
          double y4 =
              boundingBox.minY + (boundingBox.maxY - boundingBox.minY) * AMOUNT_ARRAY[index];
          Vec3d vec3d = new Vec3d(x4, y4, z3);
          double[] doubleValues2 = computeDistanceArray(eyePos, vec3d);
          double doubleValue9 =
              Math.toRadians(MathHelper.wrapDegrees((float) (doubleValues2[0] - prevYaw2)));
          double doubleValue10 = doubleValues2[1] - prevPitch2;
          int index2 = 24 + 3 * index;
          if (index2 < this.count) {
            floatValues[index2] = (float) Math.sin(doubleValue9);
          }
          int intValue = index2 + 1;
          if (intValue < this.count) {
            floatValues[index2 + 1] = (float) Math.cos(doubleValue9);
          }
          intValue = index2 + 2;
          if (intValue < this.count) {
            floatValues[(index2 + 2)] =
                (float) (doubleValue10 / this.aimFeatureScales.pitchDiffScale());
          }
        }
        if (this.count > 33) {
          floatValues[33] = floatValue3 / 180.0F;
        }
        if (this.count > 34) {
          floatValues[34] = floatValue4 / 90.0F;
        }
      }
    }
    return floatValues;
  }

  private boolean canType(Vec3d start, Vec3d end) {
    try {
      BlockHitResult blockHitResult =
          this.instance.world.raycast(
              new RaycastContext(
                  start, end, ShapeType.COLLIDER, FluidHandling.NONE, this.instance.player));
      return blockHitResult.getType() == Type.MISS;
    } catch (Throwable failure) {
      return false;
    }
  }

  private static double[] computeDistanceArray(Vec3d vec3d, Vec3d vec3d2) {
    double doubleValue = vec3d2.x - vec3d.x;
    double doubleValue2 = vec3d2.y - vec3d.y;
    double doubleValue3 = vec3d2.z - vec3d.z;
    double doubleValue4 = Math.toDegrees(Math.atan2(-doubleValue, doubleValue3));
    double doubleValue5 = Math.sqrt(doubleValue * doubleValue + doubleValue3 * doubleValue3);
    double doubleValue6 = Math.toDegrees(-Math.atan2(doubleValue2, doubleValue5));
    return new double[] {doubleValue4, doubleValue6};
  }

  static {
    float[] floatValues;
    float[] AMOUNT_ARRAY2 = floatValues = new float[3];
    floatValues[0] = 0.95F;
    AMOUNT_ARRAY2[1] = 0.62F;
    AMOUNT_ARRAY2[2] = 0.22F;
    AMOUNT_ARRAY = AMOUNT_ARRAY2;
  }

  public record PreviousFrame(
      boolean hasPrev, float prevYaw, float prevPitch, double prevX, double prevY, double prevZ) {
    public boolean hasPrev() {
      return this.hasPrev;
    }

    public float prevYaw() {
      return this.prevYaw;
    }

    public float prevPitch() {
      return this.prevPitch;
    }

    public double prevX() {
      return this.prevX;
    }

    public double prevY() {
      return this.prevY;
    }

    public double prevZ() {
      return this.prevZ;
    }
  }
}
