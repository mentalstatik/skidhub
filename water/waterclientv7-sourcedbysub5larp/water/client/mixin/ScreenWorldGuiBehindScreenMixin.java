package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ClickGuiInput;
import water.client.internal.Render2D;

@org.spongepowered.asm.mixin.Mixin(Screen.class)
public abstract class ScreenWorldGuiBehindScreenMixin {
  @Inject(method = "renderWithTooltip", at = @At("HEAD"))
  private void water$worldGuiBehindScreen(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    ClickGuiInput.getWindow(drawContext, floatValue);
  }

  @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_r2dBegin(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    Render2D.getBatchedBlurRenderer(drawContext);
  }

  @Inject(
      method = "render(Lnet/minecraft/client/gui/DrawContext;IIF)V",
      at = @At("RETURN"),
      require = 0)
  private void waterclient_r2dFlush(
      DrawContext drawContext,
      int intValue,
      int intValue2,
      float floatValue,
      CallbackInfo callbackInfo) {
    Render2D.flush();
  }
}
