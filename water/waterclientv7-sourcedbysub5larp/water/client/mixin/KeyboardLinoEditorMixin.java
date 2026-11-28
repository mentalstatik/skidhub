package water.client.mixin;

import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyInput;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.module.features.LinoZoomModule;

@org.spongepowered.asm.mixin.Mixin(value = Keyboard.class, priority = 1100)
public class KeyboardLinoEditorMixin {
  @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
  private void water$linoEditor(
      long longValue, int intValue, KeyInput keyInput, CallbackInfo callbackInfo) {
    if (longValue == MinecraftClient.getInstance().getWindow().getHandle()
        && LinoZoomModule.isEnabled(keyInput.key(), intValue, keyInput.modifiers())) {
      callbackInfo.cancel();
    }
  }
}
