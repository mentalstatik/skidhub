package com.zenya.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.font.TextDrawable;
import net.minecraft.client.gui.render.state.GlyphGuiElementRenderState;
import net.minecraft.client.texture.TextureSetup;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** GUI glyph states choose their own sampler in 1.21.11, bypassing the atlas sampler. */
@Mixin(GlyphGuiElementRenderState.class)
public abstract class CustomFontGuiMixin {
    @Shadow @Final private TextDrawable renderable;

    @Inject(method = "textureSetup", at = @At("HEAD"), cancellable = true)
    private void frost$filterFont(CallbackInfoReturnable<TextureSetup> cir) {
        var view = renderable.textureView();
        if (com.zenya.utils.FontCoveragePipeline.isCustomFont(view)) {
            cir.setReturnValue(TextureSetup.withLightmap(view,
                    RenderSystem.getSamplerCache().get(FilterMode.LINEAR)));
        }
    }

    @Inject(method = "pipeline", at = @At("HEAD"), cancellable = true)
    private void frost$coverage(CallbackInfoReturnable<com.mojang.blaze3d.pipeline.RenderPipeline> cir) {
        if (com.zenya.utils.FontCoveragePipeline.isCustomFont(renderable.textureView())) {
            cir.setReturnValue(com.zenya.utils.FontCoveragePipeline.GUI);
        }
    }
}
