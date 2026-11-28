package com.zenya.mixin;

import com.zenya.module.modules.render.PerformanceMode;
import net.minecraft.block.BlockState;
import net.minecraft.client.render.block.BlockModels;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Also covers meshers that obtain models directly, including plant models. */
@Mixin(BlockModels.class)
public abstract class PerformanceBlockModelsMixin {
    @ModifyVariable(method = "getModel", at = @At("HEAD"), argsOnly = true)
    private BlockState frost$hideModels(BlockState state) {
        return PerformanceMode.filter(state);
    }
}
