package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.CameraPositionEvent;
import water.client.internal.CameraRotationEvent;
import water.client.module.features.FreecamModule;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Camera.class)
public abstract class CameraRotationEventsMixin {
  @Unique private CameraRotationEvent waterclient$rotationEvent;
  @Unique private float waterclient$originalYaw;
  @Unique private float waterclient$originalPitch;

  @Shadow
  protected abstract void setRotation(float floatValue, float floatValue2);

  @Shadow
  public abstract Vec3d getCameraPos();

  @Inject(method = "update", at = @At("HEAD"))
  private void onUpdateHead(
      World world,
      Entity entity,
      boolean flag,
      boolean flag2,
      float tickProgress,
      CallbackInfo callbackInfo) {
    if (entity != null) {
      this.waterclient$originalYaw = entity.getYaw(tickProgress);
      this.waterclient$originalPitch = entity.getPitch(tickProgress);
      this.waterclient$rotationEvent =
          new CameraRotationEvent(
              this.waterclient$originalYaw, this.waterclient$originalPitch, tickProgress);
      AlternateEventManager.computeGetClass(this.waterclient$rotationEvent);
    } else {
      this.waterclient$rotationEvent = null;
    }
  }

  @Redirect(
      method = "update",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/Camera;setRotation(FF)V"))
  private void redirectSetRotation(Camera camera, float floatValue, float floatValue2) {
    if (this.waterclient$rotationEvent != null
        && (this.waterclient$rotationEvent.getWaterclient$originalYaw()
                != this.waterclient$originalYaw
            || this.waterclient$rotationEvent.getWaterclient$originalPitch()
                != this.waterclient$originalPitch)) {
      this.setRotation(
          this.waterclient$rotationEvent.getWaterclient$originalYaw(),
          this.waterclient$rotationEvent.getWaterclient$originalPitch());
    } else {
      this.setRotation(floatValue, floatValue2);
    }
  }

  @Inject(method = "update", at = @At("RETURN"))
  private void onUpdateReturn(
      World world,
      Entity entity,
      boolean flag,
      boolean flag2,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (FreecamModule.INSTANCE != null && FreecamModule.INSTANCE.isEnabled()) {
      this.waterclient$rotationEvent = null;
    } else {
      CameraPositionEvent cameraPositionEvent =
          new CameraPositionEvent(this.getCameraPos(), floatValue);
      AlternateEventManager.computeGetClass(cameraPositionEvent);
      Vec3d vec3D = cameraPositionEvent.getVec3D();
      if (vec3D != null) {
        ((CameraInvokeSetPosMixin) this).invokeSetPos(vec3D.x, vec3D.y, vec3D.z);
      }
      this.waterclient$rotationEvent = null;
    }
  }
}
