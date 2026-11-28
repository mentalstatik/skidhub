package water.client.internal;

import java.util.function.Predicate;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;

@Environment(EnvType.CLIENT)
public final class CombatRaytrace implements AlternateMinecraftAccess {
  private static final String elementCodec = "This is a utility class and cannot be instantiated";

  public static EntityHitResult getRootVehicle(
      Entity except,
      Vec3d from,
      Vec3d to,
      Box box,
      Predicate<Entity> predicate,
      double doubleValue) {
    ClientWorld world = MinecraftClient.getInstance().world;
    double doubleValue2 = doubleValue;
    Entity entity = null;
    Vec3d pos = null;
    for (Entity entity2 : world.getOtherEntities(except, box, predicate)) {
      Box box2 = entity2.getBoundingBox().expand(entity2.getTargetingMargin());
      var optional = box2.raycast(from, to);
      if (box2.contains(from) || optional.isPresent()) {
        double doubleValue3 = optional.map(from::squaredDistanceTo).orElse(0.0);
        doubleValue3 = Math.sqrt(doubleValue3);
        if ((doubleValue3 < doubleValue2 || doubleValue2 == 0.0)
            && entity2.getRootVehicle() != except.getRootVehicle()) {
          entity = entity2;
          pos = optional.orElse(from);
          doubleValue2 = doubleValue3;
        }
      }
    }
    return entity == null ? null : new EntityHitResult(entity, pos);
  }

  public static HitResult calculateRayTrace(float floatValue, float floatValue2, Entity entity) {
    float tickProgress = instance.getRenderTickCounter().getTickProgress(true);
    Vec3d cameraPosVec = instance.player.getCameraPosVec(tickProgress);
    Vec3d vec3d = computeVec3D(floatValue2, floatValue);
    Vec3d end = cameraPosVec.add(vec3d.multiply(6.0));
    HitResult hitResult = raycast(cameraPosVec, end, ShapeType.COLLIDER, FluidHandling.NONE);
    double doubleValue = hitResult.getPos().squaredDistanceTo(cameraPosVec);
    Box box = entity.getBoundingBox().stretch(vec3d.multiply(6.0)).expand(1.0);
    EntityHitResult entityHitResult =
        ProjectileUtil.raycast(
            entity,
            cameraPosVec,
            end,
            box,
            entity2 -> !entity2.isSpectator() && entity2.isAlive() && entity2.canHit(),
            36.0);
    return entityHitResult != null
            && entityHitResult.getPos().squaredDistanceTo(cameraPosVec) < doubleValue
        ? entityHitResult
        : hitResult;
  }

  public static boolean canRenderTickCounter(
      float floatValue, float floatValue2, double value2, Entity entity) {
    float tickProgress = instance.getRenderTickCounter().getTickProgress(true);
    Vec3d cameraPosVec = instance.player.getCameraPosVec(tickProgress);
    Vec3d vec3d = computeVec3D(floatValue2, floatValue);
    Vec3d to = cameraPosVec.add(vec3d.multiply(value2));
    Box boundingBox = entity.getBoundingBox();
    return boundingBox.contains(cameraPosVec) || boundingBox.raycast(cameraPosVec, to).isPresent();
  }

  public static Vec3d computeVec3D(float floatValue, float floatValue2) {
    float floatValue3 = -floatValue2 * 0.017453292F - 3.1415927F;
    float floatValue4 = -floatValue * 0.017453292F;
    float floatValue5 = (float) Math.cos(floatValue3);
    float floatValue6 = (float) Math.sin(floatValue3);
    float floatValue7 = -((float) Math.cos(floatValue4));
    float y = (float) Math.sin(floatValue4);
    return new Vec3d(floatValue6 * floatValue7, y, floatValue5 * floatValue7);
  }

  public static HitResult raycast(
      Vec3d start, Vec3d end, ShapeType shapeType, FluidHandling fluidHandling) {
    return instance.world.raycast(
        new RaycastContext(start, end, shapeType, fluidHandling, instance.player));
  }

  public static Vec3d computeVec3DWithAmountAmount(float floatValue, float floatValue2) {
    float floatValue3 = (float) (floatValue2 * 0.017453292519943295);
    float floatValue4 = (float) (-floatValue * 0.017453292519943295);
    float floatValue5 = (float) Math.cos(floatValue4);
    float floatValue6 = (float) Math.sin(floatValue4);
    float floatValue7 = (float) Math.cos(floatValue3);
    float floatValue8 = (float) Math.sin(floatValue3);
    return new Vec3d(floatValue6 * floatValue7, -floatValue8, floatValue5 * floatValue7);
  }

  private CombatRaytrace() {
    throw new UnsupportedOperationException(elementCodec);
  }
}
