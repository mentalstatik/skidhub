package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.Mouse;
import net.minecraft.client.gui.screen.option.KeybindsScreen;
import net.minecraft.client.input.MouseInput;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.WaterRuntime;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClickGuiScreen;
import water.client.internal.KeyBind;
import water.client.internal.MultiSelectComponent;
import water.client.module.features.WaterModule;

@org.spongepowered.asm.mixin.Mixin(value = Mouse.class, priority = 2000)
public class MouseMouseMenuMixin {
  @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
  private void water$mouseMenu(
      long longValue, MouseInput buttonInfo, int intValue, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    KeyBind keyBind = new KeyBind(WaterModule.getCode());
    if (instance.getWindow() != null
        && longValue == instance.getWindow().getHandle()
        && !keyBind.canBindDevice(buttonInfo.button())
        && ClickGuiInput.canWindow(buttonInfo, intValue)) {
      callbackInfo.cancel();
    } else if (!(instance.currentScreen instanceof KeybindsScreen)) {
      if (instance.getWindow() != null
          && longValue == instance.getWindow().getHandle()
          && intValue == 1
          && !MultiSelectComponent.matchesStateForMultiSelectComponent()) {
        KeyBind keyBind2 = new KeyBind(WaterModule.getCode());
        if (keyBind2.canBindDevice(buttonInfo.button())) {
          if (instance.currentScreen != null && ClickGuiInput.getScreen() == null) {
            if (instance.currentScreen instanceof ClickGuiScreen clickGuiScreen
                && buttonInfo.button() > 1
                && !clickGuiScreen.isTyping()) {
              clickGuiScreen.close();
              callbackInfo.cancel();
            }
          } else {
            WaterRuntime.toggleClickGui();
            callbackInfo.cancel();
          }
        }
      }
    }
  }

  @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
  private void water$overlayScroll(
      long longValue, double doubleValue, double doubleValue2, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.getWindow() != null
        && longValue == instance.getWindow().getHandle()
        && ClickGuiInput.canWindow(doubleValue, doubleValue2)) {
      callbackInfo.cancel();
    }
  }
}
