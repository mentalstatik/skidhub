package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.EntityRenderEvent;
import water.client.internal.EventBus;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public abstract class MinecraftClientClientAttackFallbackMixin {
  @Inject(method = "doAttack", at = @At("HEAD"), require = 0)
  private void waterclient_clientAttackFallback(
      CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    try {
      MinecraftClient minecraftClient =
          ((net.minecraft.client.MinecraftClient)
              (net.minecraft.client.MinecraftClient)
                  (net.minecraft.client.MinecraftClient)
                      (net.minecraft.client.MinecraftClient) (Object) this);
      ClientPlayerEntity player = minecraftClient.player;
      if (player == null || minecraftClient.world == null) {
        return;
      }
      if (minecraftClient.crosshairTarget != null
          && minecraftClient.crosshairTarget.getType() == Type.ENTITY) {
        return;
      }
      double entityInteractionRange = player.getEntityInteractionRange();
      if (entityInteractionRange <= 0.0) {
        return;
      }
      Vec3d cameraPosVec = player.getCameraPosVec(1.0F);
      Vec3d rotationVec = player.getRotationVec(1.0F);
      Vec3d to =
          cameraPosVec.add(
              rotationVec.x * entityInteractionRange,
              rotationVec.y * entityInteractionRange,
              rotationVec.z * entityInteractionRange);
      Entity entity = null;
      double MAX_VALUE = Double.MAX_VALUE;
      for (Entity entity2 :
          minecraftClient.world.getOtherEntities(
              player,
              player
                  .getBoundingBox()
                  .stretch(
                      rotationVec.x * entityInteractionRange,
                      rotationVec.y * entityInteractionRange,
                      rotationVec.z * entityInteractionRange)
                  .expand(1.0),
              entity3 -> entity3 != null && entity3 != player && !entity3.isSpectator())) {
        var optional = entity2.getBoundingBox().expand(0.1).raycast(cameraPosVec, to);
        double doubleValue;
        if (optional.isPresent()
            && (doubleValue = cameraPosVec.squaredDistanceTo(optional.get())) < MAX_VALUE) {
          MAX_VALUE = doubleValue;
          entity = entity2;
        }
      }
      if (entity != null) {
        EventBus.getINSTANCE().isEnabled(new EntityRenderEvent(entity, true));
      }
    } catch (Throwable failure) {
    }
  }

  @Unique
  private static Throwable computeThrowable(Throwable throwable) {
    return throwable;
  }

  @Unique
  private static Throwable computeThrowableWithThrowable(Throwable throwable) {
    return throwable;
  }
}
