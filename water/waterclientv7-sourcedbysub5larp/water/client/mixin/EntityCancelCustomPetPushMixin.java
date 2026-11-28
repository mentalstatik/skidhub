package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.PlayerMoveEvent;
import water.client.legacy.module.FakePlayerModule;

@org.spongepowered.asm.mixin.Mixin(Entity.class)
public abstract class EntityCancelCustomPetPushMixin {
  @Inject(method = "pushAwayFrom", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_cancelCustomPetPush(Entity entity, CallbackInfo callbackInfo) {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if ((player != null) && ((Object) this == player || entity == player)) {
      if (FakePlayerModule.matchesEntity(
              ((net.minecraft.entity.Entity)
                  (net.minecraft.entity.Entity)
                      (net.minecraft.entity.Entity) (net.minecraft.entity.Entity) (Object) this))
          || FakePlayerModule.matchesEntity(entity)) {
        callbackInfo.cancel();
      }
    }
  }

  @Redirect(
      method = "updateVelocity",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/entity/Entity;movementInputToVelocity(Lnet/minecraft/util/math/Vec3d;FF)Lnet/minecraft/util/math/Vec3d;"),
      require = 0)
  private Vec3d waterclient_fixMoveRelative(Vec3d vec3d, float floatValue, float floatValue2) {
    if (this.waterclient_isLocalPlayer()) {
      PlayerMoveEvent enabled =
          EventBus.getINSTANCE()
              .isEnabled(
                  new PlayerMoveEvent(
                      waterclient_computeInputVector(vec3d, floatValue, floatValue2),
                      vec3d,
                      floatValue));
      return enabled.getVec3D();
    } else {
      return waterclient_computeInputVector(vec3d, floatValue, floatValue2);
    }
  }

  @Unique
  private boolean waterclient_isLocalPlayer() {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    return (player != null) && (Object) this == player;
  }

  @Unique
  private static Vec3d waterclient_computeInputVector(Vec3d vec3d, float value2, float floatValue) {
    double doubleValue = vec3d.lengthSquared();
    if (doubleValue < 1.0E-7) {
      return Vec3d.ZERO;
    }
    Vec3d vec3d2 = (doubleValue > 1.0 ? vec3d.normalize() : vec3d).multiply(value2);
    float floatValue2 = MathHelper.sin(floatValue * 0.017453292F);
    float floatValue3 = MathHelper.cos(floatValue * 0.017453292F);
    return new Vec3d(
        vec3d2.x * floatValue3 - vec3d2.z * floatValue2,
        vec3d2.y,
        vec3d2.z * floatValue3 + vec3d2.x * floatValue2);
  }
}
