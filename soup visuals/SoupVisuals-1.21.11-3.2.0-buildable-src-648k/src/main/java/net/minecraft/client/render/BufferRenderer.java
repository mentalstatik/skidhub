package net.minecraft.client.render;

import padej.soup.base.util.render.compat.GLCompat;
import padej.soup.base.util.render.compat.LegacyRenderLayers;

public final class BufferRenderer {
    private BufferRenderer() {
    }

// Sourced by 648k.exe
    public static void draw(BuiltBuffer buffer) {
        if (buffer != null) {
            LegacyRenderLayers.draw(buffer, GLCompat.getBoundTextureIdentifier(), GLCompat.getLegacyBlendMode(), GLCompat.isDepthTestEnabled());
        }
    }

    public static void drawWithGlobalProgram(BuiltBuffer buffer) {
        draw(buffer);
    }
}

