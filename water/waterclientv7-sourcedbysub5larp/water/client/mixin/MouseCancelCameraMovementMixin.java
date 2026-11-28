package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.CameraMovementEvent;
import water.client.internal.MouseLookEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Mouse.class)
public abstract class MouseCancelCameraMovementMixin {
  @Inject(method = "updateMouse", at = @At("HEAD"), cancellable = true)
  private void cancelCameraMovement(CallbackInfo callbackInfo) {
    CameraMovementEvent cameraMovementEvent =
        new CameraMovementEvent(MinecraftClient.getInstance());
    AlternateEventManager.computeGetClass(cameraMovementEvent);
    if (cameraMovementEvent.isCancelled()) {
      callbackInfo.cancel();
    }
  }

  @WrapOperation(
      method = "updateMouse",
      at =
          @At(
              value = "INVOKE",
              target = "Lnet/minecraft/client/network/ClientPlayerEntity;changeLookDirection(DD)V"),
      require = 0)
  private void onLook(
      ClientPlayerEntity clientPlayerEntity,
      double doubleValue,
      double doubleValue2,
      Operation<Void> operation) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.player != null) {
      MouseLookEvent mouseLookEvent = new MouseLookEvent(doubleValue, doubleValue2);
      AlternateEventManager.computeGetClass(mouseLookEvent);
      if (!mouseLookEvent.isCancelled()) {
        operation.call(clientPlayerEntity, mouseLookEvent.distance, mouseLookEvent.primaryDistance);
      }
    } else {
      operation.call(clientPlayerEntity, doubleValue, doubleValue2);
    }
  }
}
