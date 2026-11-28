package water.client.mixin;

import net.minecraft.client.Keyboard;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.KeyboardEvent;

@org.spongepowered.asm.mixin.Mixin(Keyboard.class)
public abstract class KeyboardMixin {
  @Inject(method = "onKey", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_onKeyPress(
      long longValue, int intValue, KeyInput keyInput, CallbackInfo callbackInfo) {
    KeyboardEvent enabled =
        EventBus.getINSTANCE()
            .isEnabled(
                new KeyboardEvent(
                    keyInput.key(),
                    keyInput.scancode(),
                    keyInput.modifiers(),
                    KeyboardEvent.Action.computeAction(intValue)));
    if (enabled.isEnabled()) {
      callbackInfo.cancel();
    }
  }
}
