package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ShulkerTooltipAccess;

@org.spongepowered.asm.mixin.Mixin(Screen.class)
public abstract class ScreenMixin {
  @Inject(method = "renderWithTooltip", at = @At("HEAD"), require = 0)
  private void waterclient_shulkerPreviewCaptureMouse(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    ((ShulkerTooltipAccess) drawContext).waterclient_setMouse(intValue, intValue2);
  }
}
