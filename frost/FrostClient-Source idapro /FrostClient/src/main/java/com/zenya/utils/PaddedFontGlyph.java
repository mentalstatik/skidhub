package com.zenya.utils;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import net.minecraft.client.font.UploadableGlyph;
import net.minecraft.client.texture.NativeImage;

/** Transparent gutters let the coverage filter read a whole pixel without adjacent-glyph bleed. */
public record PaddedFontGlyph(UploadableGlyph source) implements UploadableGlyph {
    private static final int PADDING = 8;
    @Override public int getWidth() { return source.getWidth() + 2 * PADDING; }
    @Override public int getHeight() { return source.getHeight() + 2 * PADDING; }
    @Override public float getOversample() { return source.getOversample(); }
    @Override public boolean hasColor() { return false; }
    @Override public float getXMin() { return source.getXMin() - PADDING / getOversample(); }
    @Override public float getXMax() { return source.getXMax() + PADDING / getOversample(); }
    @Override public float getYMin() { return source.getYMin() - PADDING / getOversample(); }
    @Override public float getYMax() { return source.getYMax() + PADDING / getOversample(); }
    @Override public void upload(int x, int y, GpuTexture texture) {
        // Once per cached glyph, not once per frame. Explicit zeroing avoids
        // depending on uninitialized GPU texture contents for the gutters.
        try (NativeImage blank = new NativeImage(NativeImage.Format.LUMINANCE, getWidth(), getHeight(), true)) {
            RenderSystem.getDevice().createCommandEncoder().writeToTexture(
                    texture, blank, 0, 0, x, y, getWidth(), getHeight(), 0, 0);
        }
        source.upload(x + PADDING, y + PADDING, texture);
    }
}
