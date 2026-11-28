package com.zenya.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import net.minecraft.client.font.GlyphAtlasTexture;
import net.minecraft.client.font.TextRenderLayerSet;
import net.minecraft.client.texture.AbstractTexture;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import java.util.function.Supplier;

/** Keep the native intensity/alpha pipeline, filtering only Frost's font atlases. */
@Mixin(GlyphAtlasTexture.class)
public abstract class CustomFontAtlasMixin extends AbstractTexture {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void frost$filterFont(Supplier<String> name, TextRenderLayerSet layers,
                                  boolean hasColor, CallbackInfo ci) {
        String resourceId = name.get();
        if (!hasColor && resourceId.startsWith("zenya:")) {
            com.zenya.utils.FontCoveragePipeline.register(glTexture, resourceId);
            sampler = RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
        }
    }
}
