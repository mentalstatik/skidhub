package com.drdonut.mixin;

import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import net.minecraft.client.gl.RenderPipelines;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(RenderPipelines.class)
public interface RenderPipelinesAccessor {

    @Accessor("field_56860")
    static Snippet sixsevenclient$getSnippet56860() {
        throw new AssertionError();
    }

    @Accessor("field_56859")
    static Snippet sixsevenclient$getSnippet56859() {
        throw new AssertionError();
    }
}
