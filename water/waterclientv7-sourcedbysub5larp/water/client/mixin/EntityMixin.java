package water.client.mixin;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FreelookCameraAccess;
import water.client.internal.FreelookState;

@org.spongepowered.asm.mixin.Mixin(Entity.class)
public class EntityMixin implements FreelookCameraAccess {
  @Unique private float freelookCameraPitch;
  @Unique private float freelookCameraYaw;
  @Unique private float freelookAnchorYaw;
  @Unique private boolean freelookHasAnchor = false;

  @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true, require = 0)
  public void freelook_changeCameraLookDirection(
      double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    if (FreelookState.enabled && (Object) this instanceof ClientPlayerEntity) {
      if (!this.freelookHasAnchor) {
        this.freelookAnchorYaw = this.freelookCameraYaw;
        this.freelookHasAnchor = true;
      }
      this.freelookCameraPitch =
          MathHelper.clamp(this.freelookCameraPitch + (float) (doubleValue2 * 0.15), -90.0F, 90.0F);
      this.freelookCameraYaw =
          FreelookState.amount >= 360.0F
              ? this.freelookCameraYaw + (float) (doubleValue * 0.15)
              : MathHelper.clamp(
                  this.freelookCameraYaw + (float) (doubleValue * 0.15),
                  this.freelookAnchorYaw - FreelookState.amount,
                  this.freelookAnchorYaw + FreelookState.amount);
      callbackInfo.cancel();
    } else if (this.freelookHasAnchor) {
      this.freelookHasAnchor = false;
    }
  }

  @Unique
  @Override
  public float freelook_getCameraPitch() {
    return this.freelookCameraPitch;
  }

  @Unique
  @Override
  public float freelook_getCameraYaw() {
    return this.freelookCameraYaw;
  }

  @Unique
  @Override
  public void freelook_setCameraPitch(float freelookCameraPitch2) {
    this.freelookCameraPitch = freelookCameraPitch2;
  }

  @Unique
  @Override
  public void freelook_setCameraYaw(float freelookCameraYaw2) {
    this.freelookCameraYaw = freelookCameraYaw2;
    this.freelookAnchorYaw = freelookCameraYaw2;
    this.freelookHasAnchor = true;
  }
}
