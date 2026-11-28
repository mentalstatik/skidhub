package water.client.mixin;

import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.option.KeybindsScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.WaterRuntime;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClickGuiScreen;
import water.client.internal.MultiSelectComponent;

@org.spongepowered.asm.mixin.Mixin(value = Keyboard.class, priority = 2000)
public class KeyboardOpenClickGuiFromAnyScreenMixin {
  @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
  private void water$openClickGuiFromAnyScreen(
      long longValue, int intValue, KeyInput key, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.getWindow() != null
        && longValue == instance.getWindow().getHandle()
        && ClickGuiInput.canCapturesOverlayInput()) {
      ClickGuiScreen screen = ClickGuiInput.getScreen();
      if (key.isEscape() && intValue == 1) {
        screen.dismissOverlayFocus();
        callbackInfo.cancel();
      } else {
        if (intValue == 0) {
          KeyBinding.setKeyPressed(InputUtil.fromKeyCode(key), false);
          screen.keyReleased(key);
        } else {
          screen.keyPressed(key);
        }
        callbackInfo.cancel();
      }
    } else if (!MultiSelectComponent.matchesStateForMultiSelectComponent()) {
      if (!(instance.currentScreen instanceof KeybindsScreen)) {
        if (instance.getWindow() != null
            && longValue == instance.getWindow().getHandle()
            && WaterRuntime.matchesKey(key.key(), key.scancode())) {
          if (intValue == 1) {
            WaterRuntime.toggleClickGui();
          }
          callbackInfo.cancel();
        }
      }
    }
  }

  @Inject(method = "onChar", at = @At("HEAD"), cancellable = true)
  private void water$overlayCharacter(
      long longValue, CharInput charInput, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.getWindow() != null
        && longValue == instance.getWindow().getHandle()
        && ClickGuiInput.canCapturesOverlayInput()) {
      ClickGuiInput.getScreen().charTyped(charInput);
      callbackInfo.cancel();
    }
  }
}
