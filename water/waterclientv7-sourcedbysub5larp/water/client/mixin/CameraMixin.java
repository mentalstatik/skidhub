package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FreelookCameraAccess;
import water.client.internal.FreelookState;

@org.spongepowered.asm.mixin.Mixin(Camera.class)
public abstract class CameraMixin {
  @Unique private boolean freelookFirstTime = true;
  @Shadow private Entity focusedEntity;

  @Shadow
  protected abstract void setRotation(float floatValue, float floatValue2);

  @Inject(
      method = "update",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V",
              ordinal = 1,
              shift = Shift.AFTER),
      require = 0)
  public void freelook_lockRotation(CallbackInfo callbackInfo) {
    if (FreelookState.enabled && this.focusedEntity instanceof ClientPlayerEntity) {
      FreelookCameraAccess freelookCameraAccess = (FreelookCameraAccess) this.focusedEntity;
      if (this.freelookFirstTime && MinecraftClient.getInstance().player != null) {
        freelookCameraAccess.freelook_setCameraPitch(
            MinecraftClient.getInstance().player.getPitch());
        freelookCameraAccess.freelook_setCameraYaw(MinecraftClient.getInstance().player.getYaw());
        this.freelookFirstTime = false;
      }
      this.setRotation(
          freelookCameraAccess.freelook_getCameraYaw(),
          freelookCameraAccess.freelook_getCameraPitch());
    }
    if (!FreelookState.enabled && this.focusedEntity instanceof ClientPlayerEntity) {
      this.freelookFirstTime = true;
    }
  }
}
