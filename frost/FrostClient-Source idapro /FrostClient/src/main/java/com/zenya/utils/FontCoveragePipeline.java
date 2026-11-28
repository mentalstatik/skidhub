package com.zenya.utils;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.TextureFormat;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.util.Identifier;

/** Native TTF coverage downsampling; retains Minecraft's vertex format and GUI batching. */
public final class FontCoveragePipeline {
    // GPU debug labels may be numeric when debug labeling is disabled. Track
    // the actual texture identity from the resource supplier instead.
    private static final java.util.Map<GpuTexture, String> ATLASES =
            java.util.Collections.synchronizedMap(new java.util.WeakHashMap<>());
    public static final RenderPipeline GUI = RenderPipeline.builder(RenderPipelines.GUI_TEXT_SNIPPET)
            .withLocation(Identifier.of("zenya", "pipeline/font_coverage"))
            .withVertexShader(Identifier.of("zenya", "font_coverage_vertex"))
            .withFragmentShader(Identifier.of("zenya", "font_coverage_fragment"))
            .withSampler("Sampler0")
            .build();
    private FontCoveragePipeline() {}
    public static void register(GpuTexture texture, String resourceId) {
        if (texture.getFormat() == TextureFormat.RED8 && resourceId.startsWith("zenya:")) {
            ATLASES.put(texture, resourceId);
        }
    }
    public static String resourceId(GpuTextureView view) {
        return view == null ? null : ATLASES.get(view.texture());
    }
    public static boolean isCustomFont(GpuTextureView view) {
        if (view == null) return false;
        return ATLASES.containsKey(view.texture());
    }
}
