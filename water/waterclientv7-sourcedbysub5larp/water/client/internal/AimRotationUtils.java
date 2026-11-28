package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector2f;
import org.joml.Vector4f;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AimRotationUtils implements AlternateMinecraftAccess {
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  public static double length(Entity entity) {
    return subtract(entity).length();
  }

  public static Rotation getYaw() {
    return new Rotation(instance.player.getYaw(), instance.player.getPitch());
  }

  public static boolean matchesEntity(Entity entity, float floatValue) {
    return length(entity) < floatValue;
  }

  public static Vec3d subtract(Entity entity) {
    Vec3d eyePos = instance.player.getEyePos();
    return computeVec3D(eyePos, entity).subtract(eyePos);
  }

  public static Vec3d computeVec3D(Vec3d vec3d, Box box) {
    return new Vec3d(
        MathUtils.max(vec3d.x, box.minX, box.maxX),
        MathUtils.max(vec3d.y, box.minY, box.maxY),
        MathUtils.max(vec3d.z, box.minZ, box.maxZ));
  }

  public static Vec3d computeVec3D(Vec3d vec3d, Entity entity) {
    return computeVec3D(vec3d, entity.getBoundingBox());
  }

  public static Vec3d getX(LivingEntity livingEntity) {
    double doubleValue = livingEntity.getWidth() / 2.0F;
    MathUtils.max(livingEntity.getY() - 6.0, 0.0, livingEntity.getHeight());
    double doubleValue2 =
        MathUtils.max(instance.player.getX() - livingEntity.getX(), -doubleValue, doubleValue);
    double doubleValue3 =
        MathUtils.max(instance.player.getZ() - livingEntity.getZ(), -doubleValue, doubleValue);
    return new Vec3d(
        livingEntity.getX() - instance.player.getX() + doubleValue2,
        livingEntity.getY() - instance.player.getY() - 0.8F,
        livingEntity.getZ() - instance.player.getZ() + doubleValue3);
  }

  public static Vec3d getY(LivingEntity livingEntity) {
    MathUtils.max(livingEntity.getY() - livingEntity.getY(), 0.0, livingEntity.getHeight());
    double doubleValue = MathUtils.max(instance.player.getX() - livingEntity.getX(), 0.0, 0.0);
    double doubleValue2 = MathUtils.max(instance.player.getZ() - livingEntity.getZ(), 0.0, 0.0);
    return new Vec3d(
        livingEntity.getX() - instance.player.getX() + doubleValue,
        livingEntity.getY() - instance.player.getY() - 0.8F,
        livingEntity.getZ() - instance.player.getZ() + doubleValue2);
  }

  public static Vec3d getXForPlayer(LivingEntity livingEntity) {
    double doubleValue =
        MathUtils.max(livingEntity.getEyeY() - livingEntity.getY(), 0.0, livingEntity.getHeight());
    double doubleValue2 = MathUtils.max(instance.player.getX() - livingEntity.getX(), 0.0, 0.0);
    double doubleValue3 = MathUtils.max(instance.player.getZ() - livingEntity.getZ(), 0.0, 0.0);
    return new Vec3d(
        livingEntity.getX() - instance.player.getX() + doubleValue2,
        livingEntity.getY() - instance.player.getEyeY() + doubleValue,
        livingEntity.getZ() - instance.player.getZ() + doubleValue3);
  }

  public static Vec3d getXWithLivingEntity(LivingEntity livingEntity) {
    double doubleValue = livingEntity.getWidth() / 2.0F;
    double doubleValue2 =
        MathUtils.max(livingEntity.getEyeY() - livingEntity.getY(), 0.0, livingEntity.getHeight());
    double doubleValue3 =
        MathUtils.max(instance.player.getX() - livingEntity.getX(), -doubleValue, doubleValue);
    double doubleValue4 =
        MathUtils.max(instance.player.getZ() - livingEntity.getZ(), -doubleValue, doubleValue);
    Vec3d vec3d =
        new Vec3d(
            livingEntity.getX() - instance.player.getX() + doubleValue3,
            livingEntity.getY() - instance.player.getEyeY() + doubleValue2,
            livingEntity.getZ() - instance.player.getZ() + doubleValue4);
    FeatureModule.ensureInitialized();
    return vec3d;
  }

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

  public static Vec3d getBoundingBox(Vec3d vec3d, Entity entity, float floatValue) {
    if (entity == null) {
      return Vec3d.ZERO;
    }
    Box box = entity.getBoundingBox().expand(-floatValue);
    Vec3d center = box.getCenter();
    Vec3d vec3d2 = null;
    double MAX_VALUE = Double.MAX_VALUE;
    for (double doubleValue = 0.0; doubleValue <= (box.maxX - box.minX) / 2.0; doubleValue += 0.1) {
      for (double doubleValue2 = 0.0;
          doubleValue2 <= (box.maxY - box.minY) / 2.0;
          doubleValue2 += 0.1) {
        for (double doubleValue3 = 0.0;
            doubleValue3 <= (box.maxZ - box.minZ) / 2.0;
            doubleValue3 += 0.1) {
          for (int intValue : new int[] {-1, 1}) {
            for (int intValue2 : new int[] {-1, 1}) {
              for (int intValue3 : new int[] {-1, 1}) {
                double x = center.x + intValue * doubleValue;
                double y = center.y + intValue2 * doubleValue2;
                double z = center.z + intValue3 * doubleValue3;
                Vec3d vec = new Vec3d(x, y, z);
                Vector2f vector2f = isNaN(vec);
                ClientPlayerEntity player = instance.player;
                float y2 = vector2f.y;
                float x2 = vector2f.x;
                if (CombatRaytrace.calculateRayTrace(x2, y2, player)
                        instanceof EntityHitResult entityHitResult
                    && entityHitResult.getEntity().equals(entity)) {
                  double doubleValue4 = vec3d.distanceTo(vec);
                  if (doubleValue4 < MAX_VALUE) {
                    MAX_VALUE = doubleValue4;
                    vec3d2 = vec;
                  }
                }
              }
            }
          }
        }
      }
    }
    if (vec3d2 != null) {
      return vec3d2;
    }
    double x3 = MathUtils.max(vec3d.x, box.minX, box.maxX);
    double y3 = MathUtils.max(vec3d.y, box.minY, box.maxY);
    double z2 = MathUtils.max(vec3d.z, box.minZ, box.maxZ);
    return new Vec3d(x3, y3, z2);
  }

  public static Vector2f isNaN(Vec3d vec3d) {
    return isNaN(
        new Vec3d(instance.player.getX(), instance.player.getY(), instance.player.getZ())
            .add(0.0, instance.player.getEyeY(), 0.0),
        vec3d);
  }

  public static Vector2f isNaN(Vec3d vec, Vec3d vec3d) {
    Vec3d vec3d2 = vec3d.subtract(vec);
    double doubleValue = Math.hypot(vec3d2.x, vec3d2.z);
    float x = (float) (MathUtils.isNaN(vec3d2.z, vec3d2.x) * 57.29577951308232) - 90.0F;
    float y = (float) (-(MathUtils.isNaN(vec3d2.y, doubleValue) * 57.29577951308232));
    return new Vector2f(x, y);
  }

  public static Vec3d getBoundingBox(Entity entity) {
    float tickProgress = instance.getRenderTickCounter().getTickProgress(false);
    return getBoundingBox(
        instance.player.getCameraPosVec(tickProgress),
        entity,
        Math.min(entity.getWidth(), entity.getHeight()) / 4.0F);
  }

  public static Vector4f computeAmount(LivingEntity livingEntity) {
    float tickProgress = instance.getRenderTickCounter().getTickProgress(false);
    Vec3d cameraPosVec = instance.player.getCameraPosVec(tickProgress);
    Vec3d vec3d = getBoundingBox(livingEntity).subtract(cameraPosVec);
    float x =
        MathUtils.primaryComputeAmount(
            (float) (Math.toDegrees(Math.atan2(vec3d.z, vec3d.x)) - 90.0));
    float y =
        (float)
            (-Math.toDegrees(
                Math.atan2(vec3d.y, Math.sqrt(vec3d.x * vec3d.x + vec3d.z * vec3d.z))));
    float z = MathUtils.primaryComputeAmount(x - instance.player.getYaw());
    float w = y - instance.player.getPitch();
    return new Vector4f(x, y, z, w);
  }

  public static double sqrt(LivingEntity livingEntity) {
    Vector4f vector4f = computeAmount(livingEntity);
    float z = vector4f.z;
    float w = vector4f.w;
    return Math.sqrt(z * z + w * w);
  }

  private AimRotationUtils() {
    throw new UnsupportedOperationException(elementCodec);
  }
}
