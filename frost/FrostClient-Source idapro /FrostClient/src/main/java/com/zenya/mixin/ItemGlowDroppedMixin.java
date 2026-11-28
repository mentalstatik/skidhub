package com.zenya.mixin;

import com.zenya.utils.renderer.itemglow.ItemGlowRenderer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.entity.ItemEntityRenderer;
import net.minecraft.client.render.entity.state.ItemEntityRenderState;
import net.minecraft.client.render.state.CameraRenderState;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Shares the actual dropped model pose, including Item Physics and resource-pack transforms. */
@Mixin(ItemEntityRenderer.class)
public abstract class ItemGlowDroppedMixin {
    @ModifyVariable(method = "render(Lnet/minecraft/client/render/entity/state/ItemEntityRenderState;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/render/state/CameraRenderState;)V",
            at = @At("HEAD"), argsOnly = true)
    private OrderedRenderCommandQueue frost$captureDrop(OrderedRenderCommandQueue original, ItemEntityRenderState state,
            MatrixStack matrices, OrderedRenderCommandQueue queue, CameraRenderState camera) {
        return ItemGlowRenderer.captureDroppedQueue(original, state.squaredDistanceToCamera);
    }
}
