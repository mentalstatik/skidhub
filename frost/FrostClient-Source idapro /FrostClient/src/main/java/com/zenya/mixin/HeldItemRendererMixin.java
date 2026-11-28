package com.zenya.mixin;

import com.zenya.module.modules.render.SwingAnimations;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/** Hooks the mapped 1.21.11 hand-transform helpers before item geometry is submitted. */
@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @ModifyArg(method = "renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/util/math/RotationAxis;rotationDegrees(F)Lorg/joml/Quaternionf;"), index = 0)
    private float frost$removeTurnSway(float degrees) {
        return SwingAnimations.suppressTurnSway() ? 0.0f : degrees;
    }
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"))
    private void frost$beginGlowHand(AbstractClientPlayerEntity player, float tickDelta, float pitch,
            Hand hand, float swing, ItemStack stack, float equip, MatrixStack matrices, OrderedRenderCommandQueue queue, int light, CallbackInfo ci) {
        com.zenya.utils.renderer.itemglow.ItemGlowRenderer.beginHand(hand, stack);
    }
    @Inject(method = "renderFirstPersonItem", at = @At("RETURN"))
    private void frost$endGlowHand(CallbackInfo ci) { com.zenya.utils.renderer.itemglow.ItemGlowRenderer.endHand(); }

    // Only substitute the queue: vanilla and resource-pack models run once, and
    // their final submissions copy the same position AND normal matrix to both destinations.
    @ModifyVariable(method = "renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V",
            at = @At("HEAD"), argsOnly = true)
    private OrderedRenderCommandQueue frost$shareItemPose(OrderedRenderCommandQueue queue) {
        return com.zenya.utils.renderer.itemglow.ItemGlowRenderer.captureQueue(queue, false);
    }
    @ModifyVariable(method = "renderFirstPersonMap", at = @At("HEAD"), argsOnly = true)
    private OrderedRenderCommandQueue frost$shareMapPose(OrderedRenderCommandQueue queue) {
        return com.zenya.utils.renderer.itemglow.ItemGlowRenderer.captureQueue(queue, false);
    }
    @ModifyVariable(method = {"renderArm", "renderArmHoldingItem"}, at = @At("HEAD"), argsOnly = true)
    private OrderedRenderCommandQueue frost$shareArmPose(OrderedRenderCommandQueue queue) {
        return com.zenya.utils.renderer.itemglow.ItemGlowRenderer.captureQueue(queue, true);
    }
    private static final String FROST_RENDER_ITEM_TARGET = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V";

    /** Equip progress is zero at the normal held position; retaining swing progress preserves attacks/mining. */
    @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float frost$suppressEquipProgress(float equipProgress) {
        return SwingAnimations.suppressEquipAnimation() ? 0.0f : equipProgress;
    }

    @Inject(method = "swingArm", at = @At("HEAD"), cancellable = true)
    private void frost$applySwing(float swingProgress, MatrixStack matrices, int direction, Arm arm, CallbackInfo ci) {
        SwingAnimations animations = SwingAnimations.activeSwing();
        if (animations == null || !animations.shouldReplaceVanillaSwing(arm)) return;
        animations.applySwing(matrices, arm, swingProgress);
        ci.cancel();
    }

    @Inject(method = "applyEatOrDrinkTransformation", at = @At("TAIL"))
    private void frost$applyEat(MatrixStack matrices, float tickProgress, Arm arm,
                                ItemStack stack, PlayerEntity player, CallbackInfo ci) {
        SwingAnimations animations = SwingAnimations.activeEat();
        if (animations == null) return;
        int useTicks = Math.max(0, stack.getMaxUseTime(player) - player.getItemUseTimeLeft());
        float progress = Math.min(1.0f, (useTicks + tickProgress) / Math.max(1.0f, stack.getMaxUseTime(player)));
        animations.applyEat(matrices, arm, progress);
    }

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = FROST_RENDER_ITEM_TARGET,
            shift = At.Shift.BEFORE), require = 0)
    private void frost$applyPlacement(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                      Hand hand, float swingProgress, ItemStack stack, float equipProgress,
                                      MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                      CallbackInfo ci) {
        SwingAnimations animations = SwingAnimations.activePlacement();
        if (animations == null || !(stack.getItem() instanceof net.minecraft.item.BlockItem)) return;
        float amount = SwingAnimations.placementAmount();
        if (amount <= 0.0f) return;
        animations.applyPlacement(matrices, hand == Hand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite(), amount);
    }

    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE",
            target = FROST_RENDER_ITEM_TARGET, shift = At.Shift.BEFORE), require = 0)
    private void frost$threeDimensionalHands(AbstractClientPlayerEntity player, float tickDelta, float pitch,
                                             Hand hand, float swingProgress, ItemStack stack, float equipProgress,
                                             MatrixStack matrices, OrderedRenderCommandQueue queue, int light,
                                             CallbackInfo ci) {
        Arm arm = hand == Hand.MAIN_HAND ? player.getMainArm() : player.getMainArm().getOpposite();
        com.zenya.module.modules.render.ViewModel.apply(matrices, arm);
        com.zenya.module.modules.render.HandMyItems.apply(matrices, arm, swingProgress, equipProgress);
    }
}
