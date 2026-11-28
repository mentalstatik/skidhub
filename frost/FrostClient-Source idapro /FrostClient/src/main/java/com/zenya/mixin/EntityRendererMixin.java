package com.zenya.mixin;

import com.zenya.module.modules.render.NoRender;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.EntityRenderer;
import net.minecraft.client.render.entity.state.EntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
    @Inject(method="shouldRender",at=@At("HEAD"),cancellable=true)
    private void frost$hideEffectEntities(Entity entity, net.minecraft.client.render.Frustum frustum, double x, double y, double z,
            org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable<Boolean> ci) {
        if(com.zenya.module.modules.render.PerformanceMode.active() && (entity instanceof net.minecraft.entity.ExperienceOrbEntity
                || entity instanceof net.minecraft.entity.TntEntity
                || entity instanceof net.minecraft.entity.projectile.FireworkRocketEntity)) ci.setReturnValue(false);
    }

    @Inject(method = "updateRenderState", at = @At("TAIL"))
    private void zenya$updateNametagState(Entity entity, EntityRenderState state, float tickDelta, CallbackInfo ci) {
        if(com.zenya.module.modules.render.PerformanceMode.active())state.onFire=false;
        if (entity instanceof net.minecraft.entity.player.PlayerEntity && state.displayName != null) {
            state.displayName = com.zenya.presence.FrostBadgeRenderer.decorate(state.displayName, entity.getUuid());
        }
    }

    @Inject(method = "renderLabelIfPresent", at = @At("HEAD"), cancellable = true)
    private void zenya$renderCustomNametag(
            EntityRenderState state,
            MatrixStack matrices,
            OrderedRenderCommandQueue queue,
            CameraRenderState cameraRenderState,
            CallbackInfo ci
    ) {
        if (NoRender.hideNametags()) {
            ci.cancel();
        }
    }
}
