package com.zenya.mixin;

import com.zenya.utils.PaddedFontGlyph;
import net.minecraft.client.font.GlyphBaker;
import net.minecraft.client.font.UploadableGlyph;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(GlyphBaker.class)
public abstract class CustomFontBakerMixin {
    @Shadow @Final private Identifier fontId;
    @ModifyVariable(method = "bake", at = @At("HEAD"), argsOnly = true)
    private UploadableGlyph frost$padGlyph(UploadableGlyph glyph) {
        if (fontId.getNamespace().equals("zenya") && !glyph.hasColor()
                && glyph.getOversample() > 1 && glyph.getWidth() <= 240 && glyph.getHeight() <= 240) {
            return new PaddedFontGlyph(glyph);
        }
        return glyph;
    }
}
