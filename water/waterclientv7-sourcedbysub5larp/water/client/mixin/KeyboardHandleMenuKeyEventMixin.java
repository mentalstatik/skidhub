package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateEventManager;
import water.client.internal.ClientBootstrap;
import water.client.internal.GuiKeyboardEvent;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Keyboard.class)
public class KeyboardHandleMenuKeyEventMixin {
  @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
  private void handleMenuKeyEvent(
      long longValue, int intValue, KeyInput keyInput, CallbackInfo callbackInfo) {
    if (ClientBootstrap.isPrimaryEnabled() && ClientBootstrap.INSTANCE != null) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getWindow() != null && instance.currentScreen == null) {
        GuiKeyboardEvent guiKeyboardEvent =
            new GuiKeyboardEvent(
                longValue, keyInput.key(), keyInput.scancode(), intValue, keyInput.modifiers());
        AlternateEventManager.computeGetClass(guiKeyboardEvent);
        if (guiKeyboardEvent.isCancelled()) {
          callbackInfo.cancel();
        }
      }
    }
  }
}
