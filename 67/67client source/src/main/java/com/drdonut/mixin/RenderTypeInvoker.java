package com.drdonut.mixin;

import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(RenderLayer.class)
public interface RenderTypeInvoker {

    @Invoker("method_75940")
    static RenderLayer sixsevenclient$create(String name, RenderSetup state) {
        throw new AssertionError();
    }
}
