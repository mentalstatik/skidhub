package com.zenya.mixin;

import com.zenya.module.modules.client.Hud;
import com.zenya.module.modules.render.NoRender;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Locale;

@Mixin(InGameHud.class)
public abstract class InGameHudMixin {

    @Inject(method = "render", at = @At("HEAD"))
    private void frost$beginBetterGameFrame(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        com.zenya.module.modules.render.BetterGame.beginFrame();
    }

    @Inject(method = "render", at = @At("TAIL"))
    private void zenya$renderCustomCrosshair(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        com.zenya.module.modules.misc.AutoMiner.renderHud(context);
        com.zenya.module.modules.render.PlayerLocator.render(context, tickCounter.getTickProgress(false));
        com.zenya.module.modules.render.CustomCrosshair cc = com.zenya.module.modules.render.CustomCrosshair.getInstance();
        if (cc != null && cc.isEnabled()) {
            cc.renderCrosshair(context);
        }
        com.zenya.module.modules.render.Indicator.render(context);
        com.zenya.module.modules.render.GtaDeath.renderHud(context);
        com.zenya.module.modules.render.BetterGame.endFrame();
    }

    @Inject(method = "renderHotbar", at = @At("HEAD"))
    private void frost$betterHotbar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        com.zenya.module.modules.render.BetterGame.renderHotbar(context);
    }

    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"), require = 0)
    private void frost$hideHotbarTextures(DrawContext context, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                                          Identifier texture, int x, int y, int width, int height) {
        String path = texture.getPath();
        boolean hotbarTexture = path.equals("hud/hotbar") || path.equals("hud/hotbar_selection")
                || path.equals("hud/hotbar_offhand_left") || path.equals("hud/hotbar_offhand_right");
        boolean vanillaIndicator = path.contains("hotbar_attack_indicator")
                && com.zenya.module.modules.render.Indicator.active();
        if ((!com.zenya.module.modules.render.BetterGame.customHotbar() || !hotbarTexture) && !vanillaIndicator)
            context.drawGuiTexture(pipeline, texture, x, y, width, height);
    }

    @Redirect(method = "renderHotbar", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIII)V"), require = 0)
    private void frost$hideHotbarIndicatorProgress(DrawContext context, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                                                   Identifier texture, int textureWidth, int textureHeight, int u, int v,
                                                   int x, int y, int width, int height) {
        if (!com.zenya.module.modules.render.Indicator.active() || !texture.getPath().contains("hotbar_attack_indicator"))
            context.drawGuiTexture(pipeline, texture, textureWidth, textureHeight, u, v, x, y, width, height);
    }

    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIII)V"), require = 0)
    private void frost$hideCrosshairIndicator(DrawContext context, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                                              Identifier texture, int x, int y, int width, int height) {
        if (!com.zenya.module.modules.render.Indicator.active() || !texture.getPath().contains("attack_indicator"))
            context.drawGuiTexture(pipeline, texture, x, y, width, height);
    }

    @Redirect(method = "renderCrosshair", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/gui/DrawContext;drawGuiTexture(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/util/Identifier;IIIIIIII)V"), require = 0)
    private void frost$hideCrosshairIndicatorProgress(DrawContext context, com.mojang.blaze3d.pipeline.RenderPipeline pipeline,
                                                       Identifier texture, int textureWidth, int textureHeight, int u, int v,
                                                       int x, int y, int width, int height) {
        if (!com.zenya.module.modules.render.Indicator.active() || !texture.getPath().contains("attack_indicator"))
            context.drawGuiTexture(pipeline, texture, textureWidth, textureHeight, u, v, x, y, width, height);
    }

    @Inject(method = "renderStatusBars", at = @At("HEAD"))
    private void frost$betterStatusBars(DrawContext context, CallbackInfo ci) {
        com.zenya.module.modules.render.BetterGame.renderStatus(context);
    }

    @Inject(method = "renderStatusEffectOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelVanillaEffectOverlay(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (NoRender.hidePotionIcons() || Hud.hideVanillaPotionEffects()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderCrosshair", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelCrosshairInZenyaGui(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.currentScreen instanceof com.zenya.gui.ClickGUI
                || client.currentScreen instanceof com.zenya.gui.BlockPickerScreen
                || client.currentScreen instanceof com.zenya.gui.StoragePickerScreen
                || client.currentScreen instanceof com.zenya.gui.MobPickerScreen) {
            ci.cancel();
        }
        if (NoRender.hideCrosshair()) {
            ci.cancel();
            return;
        }
        // Suppress vanilla crosshair when Custom Crosshair module is on
        if (com.zenya.module.modules.render.CustomCrosshair.customCrosshairActive()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderBossBarHud", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelBossBar(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (NoRender.hideBossBar()) {
            ci.cancel();
        }
    }

    @Inject(
            method = "renderScoreboardSidebar(Lnet/minecraft/client/gui/DrawContext;Lnet/minecraft/client/render/RenderTickCounter;)V",
            at = @At("HEAD"),
            cancellable = true
    )
    private void zenya$cancelScoreboard(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (NoRender.hideScoreboard()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderTitleAndSubtitle", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelTitle(DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        if (NoRender.hideTitle()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderHeldItemTooltip", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelHeldItemTooltip(DrawContext context, CallbackInfo ci) {
        if (NoRender.hideHeldItemName()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderVignetteOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelVignette(DrawContext context, Entity entity, CallbackInfo ci) {
        if (NoRender.hideVignette()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderSpyglassOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelSpyglass(DrawContext context, float scale, CallbackInfo ci) {
        if (NoRender.hideSpyglassOverlay()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderPortalOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelPortal(DrawContext context, float nauseaStrength, CallbackInfo ci) {
        if (NoRender.hidePortalOverlay()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderNauseaOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelNausea(DrawContext context, float nauseaStrength, CallbackInfo ci) {
        if (NoRender.hideNausea()) {
            ci.cancel();
        }
    }

    @Inject(method = "renderOverlay", at = @At("HEAD"), cancellable = true)
    private void zenya$cancelEquipmentOverlays(DrawContext context, Identifier texture, float opacity, CallbackInfo ci) {
        String path = texture == null ? "" : texture.getPath().toLowerCase(Locale.ROOT);
        if (NoRender.hidePumpkinOverlay() && path.contains("pumpkin")) {
            ci.cancel();
            return;
        }
        if (NoRender.hidePowderedSnowOverlay() && path.contains("powder_snow")) {
            ci.cancel();
        }
    }
}
