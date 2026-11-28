package water.client.mixin;

import net.minecraft.client.Mouse;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.MouseButtonEvent;
import water.client.internal.MouseScrollEvent;

@org.spongepowered.asm.mixin.Mixin(Mouse.class)
public abstract class MouseMixin {
  @Inject(
      method = "onMouseButton(JLnet/minecraft/client/input/MouseInput;I)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private void waterclient_onMouseButton(
      long longValue, MouseInput mouseInput, int intValue, CallbackInfo callbackInfo) {
    MouseButtonEvent enabled =
        EventBus.getINSTANCE()
            .isEnabled(
                new MouseButtonEvent(
                    mouseInput.button(),
                    mouseInput.modifiers(),
                    MouseButtonEvent.Action.computeAction(intValue)));
    if (enabled.isEnabled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "onMouseScroll(JDD)V", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_onScroll(
      long longValue, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    MouseScrollEvent enabled = EventBus.getINSTANCE().isEnabled(new MouseScrollEvent(doubleValue2));
    if (enabled.isEnabled()) {
      callbackInfo.cancel();
    }
  }
}
