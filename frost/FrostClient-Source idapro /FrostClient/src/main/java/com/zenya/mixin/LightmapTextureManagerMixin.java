package com.zenya.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.zenya.module.modules.render.FullBright;
import net.minecraft.client.render.LightmapTextureManager;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LightmapTextureManager.class)
public abstract class LightmapTextureManagerMixin {

    @Shadow @Final private GpuTexture glTexture;

    /**
     * Make every sky/block-light combination fully white. This operates on
     * the final GPU lightmap and therefore cannot be weakened by gamma clamps,
     * moonlight, weather, dimensions, or shader-side light calculations.
     */
    @Inject(method = "update", at = @At("HEAD"), cancellable = true)
    private void zenya$uploadMaximumLightmap(float tickProgress, CallbackInfo ci) {
        if (!FullBright.isActive()) return;
        RenderSystem.getDevice().createCommandEncoder().clearColorTexture(this.glTexture, -1);
        ci.cancel();
    }

    /**
     * Bypass SimpleOption's normal 0..1 gamma clamp at the point where the
     * value is written into the lightmap uniform buffer.
     */
    @ModifyVariable(method = "update", at = @At(value = "STORE"), index = 16)
    private float zenya$forceMaximumRenderGamma(float gamma) {
        return FullBright.isActive() ? FullBright.MAX_RENDER_GAMMA : gamma;
    }

    /** Prevent the Darkness effect from dimming a fullbright lightmap. */
    @Inject(method = "getDarkness", at = @At("HEAD"), cancellable = true)
    private void zenya$removeDarknessDimming(
            LivingEntity entity,
            float darknessFactor,
            float tickProgress,
            CallbackInfoReturnable<Float> cir
    ) {
        if (FullBright.isActive()) {
            cir.setReturnValue(0.0F);
        }
    }
}
