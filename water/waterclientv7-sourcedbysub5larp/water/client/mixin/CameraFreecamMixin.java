package water.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.FreeLookModule;
import water.client.module.features.FreecamModule;

@org.spongepowered.asm.mixin.Mixin(value = Camera.class, priority = 500)
public abstract class CameraFreecamMixin {
  @Shadow
  protected abstract void setPos(double doubleValue, double doubleValue2, double doubleValue3);

  @Shadow
  protected abstract void setRotation(float floatValue, float floatValue2);

  @Shadow
  protected abstract float clipToSpace(float floatValue);

  @Shadow
  protected abstract void moveBy(float floatValue, float floatValue2, float floatValue3);

  @Inject(method = "update", at = @At("TAIL"))
  private void onUpdate(
      World world,
      Entity entity,
      boolean flag,
      boolean flag2,
      float tickProgress,
      CallbackInfo callbackInfo) {
    if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
      double x = FreecamModule.INSTANCE.getX();
      double y = FreecamModule.INSTANCE.getY();
      double z = FreecamModule.INSTANCE.getZ();
      float yaw = FreecamModule.INSTANCE.getYaw();
      float pitch = FreecamModule.INSTANCE.getPitch();
      this.setPos(x, y, z);
      this.setRotation(yaw, pitch);
    } else {
      FreeLookModule INSTANCE = FreeLookModule.INSTANCE;
      if (INSTANCE != null && INSTANCE.isEnabledForFreeLookModule() && entity != null) {
        Vec3d cameraPosVec = entity.getCameraPosVec(tickProgress);
        this.setRotation(INSTANCE.getYaw(), INSTANCE.getPitch());
        this.setPos(cameraPosVec.x, cameraPosVec.y, cameraPosVec.z);
        float floatValue = INSTANCE.clampForDistanceSetting();
        if (!INSTANCE.isWallClip()) {
          floatValue = this.clipToSpace(floatValue);
        }
        this.moveBy(-floatValue, 0.0F, 0.0F);
      }
    }
  }

  @Inject(method = "isThirdPerson", at = @At("HEAD"), cancellable = true)
  private void onIsThirdPerson(CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
    if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
      callbackInfoReturnable.setReturnValue(true);
    } else {
      if (FreeLookModule.INSTANCE != null && FreeLookModule.INSTANCE.isEnabledForFreeLookModule()) {
        callbackInfoReturnable.setReturnValue(true);
      }
    }
  }
}
