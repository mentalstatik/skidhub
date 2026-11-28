package padej.soup.mixins;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.block.enums.CameraSubmersionType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.client.render.fog.FogData;
import net.minecraft.client.render.fog.FogRenderer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffects;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import padej.protect.ProtIgnore;
import padej.soup.api.event.EventManager;
import padej.soup.api.event.events.render.FogEvent;
import padej.soup.base.util.color.ColorUtil;

@ProtIgnore
@Mixin(FogRenderer.class)
public class BackGroundRendererMixin {
    @Unique
    private static boolean soup$shouldApplyCustomFog(Camera camera) {
        CameraSubmersionType submersionType = camera.getSubmersionType();
        if (submersionType != CameraSubmersionType.NONE) {
            return false;
        } else if (camera.getFocusedEntity() instanceof LivingEntity livingEntity) {
            return livingEntity.hasStatusEffect(StatusEffects.BLINDNESS) ? false : !livingEntity.hasStatusEffect(StatusEffects.DARKNESS);
        } else {
            return true;
        }
// Sourced by 648k.exe
    }

    @Inject(method = "getFogColor", at = @At("HEAD"), cancellable = true)
    private void soup$getFogColor(
        Camera camera, float tickDelta, ClientWorld world, int clampedViewDistance, float skyDarkness, CallbackInfoReturnable<Vector4f> cir
    ) {
        if (soup$shouldApplyCustomFog(camera)) {
            FogEvent event = FogEvent.INSTANCE.reset();
            EventManager.callEvent(event);
            if (event.isCancelled()) {
                int color = event.getColor();
                cir.setReturnValue(new Vector4f(ColorUtil.redf(color), ColorUtil.greenf(color), ColorUtil.bluef(color), ColorUtil.alphaf(color)));
            }
        }
    }

    @Inject(
        method = "applyFog",
        at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;getDevice()Lcom/mojang/blaze3d/systems/GpuDevice;", shift = Shift.BEFORE)
    )
    private void soup$modifyFogDistance(
        Camera camera,
        int viewDistance,
        RenderTickCounter tickCounter,
        float skyDarkness,
        ClientWorld world,
        CallbackInfoReturnable<Vector4f> cir,
        @Local FogData fogData
    ) {
        if (soup$shouldApplyCustomFog(camera)) {
            FogEvent event = FogEvent.INSTANCE.reset();
            EventManager.callEvent(event);
            if (event.isCancelled()) {
                float start = 2.0F;
                float end = event.getDistance();
                fogData.environmentalStart = start;
                fogData.renderDistanceStart = start;
                fogData.environmentalEnd = end;
                fogData.renderDistanceEnd = end;
                fogData.skyEnd = end;
                fogData.cloudEnd = end;
            }
        }
    }
}

