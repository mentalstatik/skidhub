package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ClientPopupScreen;
import water.client.internal.EmotionOverlay;
import water.client.internal.EventBus;
import water.client.internal.GuiRenderEvent;
import water.client.internal.GuiResourceWarmup;
import water.client.internal.HudRenderEvent;
import water.client.internal.HudRenderLayers;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.PotionHudModule;
import water.client.internal.WorldGuiRenderer;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.BetterMinecraftModule;

@org.spongepowered.asm.mixin.Mixin(InGameHud.class)
public abstract class InGameHudRenderHudUnderVanillaMixin {
  @Shadow @Final private MinecraftClient client;
  @Unique private boolean waterclient_debugEarly;

  @Shadow
  public abstract void renderDebugHud(DrawContext drawContext);

  @Inject(
      method =
          "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/hud/InGameHud;renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
              shift = Shift.BEFORE),
      require = 0)
  private void waterclient_renderHudUnderVanilla(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (!HudRenderLayers.canOverlay(this.client)) {
      EventBus.getINSTANCE().isEnabled(new GuiRenderEvent(drawContext, renderTickCounter));
      drawContext.createNewRootLayer();
    }
  }

  @Inject(
      method =
          "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_renderRemoteGuiPanels(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (!HudRenderLayers.canOverlay(this.client)) {
      WorldGuiRenderer.getMatrices(drawContext);
    }
  }

  @Inject(
      method =
          "render(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At("RETURN"),
      require = 0)
  private void waterclient_renderTopLayer(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    if (HudRenderLayers.canOverlay(this.client)) {
      GuiResourceWarmup.applyRender2D(drawContext);
    } else {
      EventBus.getINSTANCE().isEnabled(new HudRenderEvent(drawContext, renderTickCounter));
      LegacyClickGuiScreen.quinaryInitialize();
      ClientPopupScreen.renderScreen(drawContext);
      EmotionOverlay.isEnabled(drawContext);
      if (LegacyClickGuiScreen.matchesState()
          && this.client.getDebugHud() != null
          && this.client.getDebugHud().shouldShowDebugHud()) {
        this.waterclient_debugEarly = true;
        this.renderDebugHud(drawContext);
        this.waterclient_debugEarly = false;
      }
    }
  }

  @Inject(
      method = "renderDebugHud(Lnet/minecraft/client/gui/DrawContext;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private void waterclient_moveDebugUnderClickGui(
      DrawContext drawContext, CallbackInfo callbackInfo) {
    if (!this.waterclient_debugEarly && LegacyClickGuiScreen.matchesState()) {
      callbackInfo.cancel();
    }
  }

  @Inject(
      method =
          "renderStatusEffectOverlay(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private void waterclient_hideVanillaEffects(
      DrawContext drawContext, RenderTickCounter renderTickCounter, CallbackInfo callbackInfo) {
    PotionHudModule instance = LegacyModuleManager.getINSTANCE().isInstance(PotionHudModule.class);
    if (instance != null && instance.isEnabled()) {
      callbackInfo.cancel();
    }
  }

  @Inject(
      method =
          "renderFood(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/entity/player/PlayerEntity;II)V",
      at = @At("RETURN"),
      require = 0)
  private void waterclient_renderSaturation(
      DrawContext drawContext,
      PlayerEntity playerEntity,
      int intValue,
      int intValue2,
      CallbackInfo callbackInfo) {
    BetterMinecraftModule.getINSTANCE(drawContext, playerEntity, intValue, intValue2);
  }
}
