package water.client.mixin;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.CrosshairModule;
import water.client.legacy.module.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudHideScoreboardMixin {
  @Inject(method = "renderScoreboardSidebar", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_hideScoreboard(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (NoRenderModule.isElements("Таблица счёта")) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "renderBossBarHud", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_hideBossBar(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (NoRenderModule.isElements("Полоса босса")) {
      callbackInfo.cancel();
    }
  }

  @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_hideVanillaCrosshair(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    CrosshairModule instance = LegacyModuleManager.getINSTANCE().isInstance(CrosshairModule.class);
    if (instance != null && instance.isEnabled()) {
      callbackInfo.cancel();
    }
  }
}
