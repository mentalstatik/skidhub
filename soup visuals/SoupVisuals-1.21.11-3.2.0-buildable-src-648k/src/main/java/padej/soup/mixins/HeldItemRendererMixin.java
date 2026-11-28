package padej.soup.mixins;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemDisplayContext;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import padej.protect.ProtIgnore;
import padej.soup.api.event.EventManager;
import padej.soup.api.event.events.item.HandAnimationEvent;
import padej.soup.api.event.events.item.HandOffsetEvent;
import padej.soup.api.event.events.item.HandScaleEvent;

@ProtIgnore
@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/util/math/MatrixStack;push()V", shift = Shift.AFTER))
    private void onRenderFirstPersonItem(
        AbstractClientPlayerEntity player,
        float tickDelta,
        float pitch,
        Hand hand,
        float swingProgress,
        ItemStack stack,
        float equipProgress,
        MatrixStack matrices,
        OrderedRenderCommandQueue orderedRenderCommandQueue,
        int light,
        CallbackInfo ci
    ) {
        HandOffsetEvent offsetEvent = new HandOffsetEvent(matrices, stack, hand);
        EventManager.callEvent(offsetEvent);
    }

    @WrapOperation(
        method = "renderFirstPersonItem",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/item/ItemDisplayContext;Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;I)V"
        )
    )
    private void onRenderItem(
        HeldItemRenderer instance,
        LivingEntity entity,
        ItemStack stack,
        ItemDisplayContext mode,
        MatrixStack matrices,
        OrderedRenderCommandQueue orderedRenderCommandQueue,
        int light,
        Operation<Void> original,
        @Local(ordinal = 0, argsOnly = true) Hand hand
    ) {
        HandScaleEvent scaleEvent = new HandScaleEvent(matrices, stack, hand);
        EventManager.callEvent(scaleEvent);
        if (scaleEvent.getScale() != 1.0F) {
            matrices.push();
            float scale = scaleEvent.getScale();
            matrices.scale(scale, scale, scale);
            original.call(new Object[]{instance, entity, stack, mode, matrices, orderedRenderCommandQueue, light});
            matrices.pop();
        } else {
            original.call(new Object[]{instance, entity, stack, mode, matrices, orderedRenderCommandQueue, light});
        }
    }

    @WrapOperation(
        method = "renderFirstPersonItem",
        at = @At(value = "INVOKE", target = "Lnet/minecraft/client/render/item/HeldItemRenderer;swingArm(FLnet/minecraft/client/util/math/MatrixStack;ILnet/minecraft/util/Arm;)V", ordinal = 2)
    )
    private void onSwingArmMainHand(
        HeldItemRenderer instance,
        float swingProgress,
        MatrixStack matrices,
        int armX,
        Arm arm,
        Operation<Void> original,
        @Local(ordinal = 0, argsOnly = true) AbstractClientPlayerEntity player,
        @Local(ordinal = 0, argsOnly = true) Hand hand,
        @Local(ordinal = 3, argsOnly = true) float equipProgress
    ) {
        int i = arm == Arm.RIGHT ? 1 : -1;
        float baseY = -0.52F + equipProgress * -0.6F;
        matrices.translate(-i * 0.56F, -baseY, 0.72F);
        HandAnimationEvent event = new HandAnimationEvent(matrices, hand, swingProgress);
        EventManager.callEvent(event);
        if (!event.isCancelled()) {
            matrices.translate(i * 0.56F, baseY, -0.72F);
            original.call(new Object[]{instance, swingProgress, matrices, armX, arm});
        }
    }
// Sourced by 648k.exe
}

