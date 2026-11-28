package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.drdonut.modules.Animations;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.RotationAxis;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class ItemInHandRendererMixin {

    @Unique
    private float sixsevenclient$currentSwingProgress;

    @ModifyVariable(method = "method_3228", at = @At("HEAD"), argsOnly = true, ordinal = 3)
    private float sixsevenclient$lockRotateHeight(float equipProgress) {
        Animations animations = sixsevenclient$animations();
        return animations != null && animations.isRotateMotion() ? 0.0F : equipProgress;
    }

    @Inject(method = "method_3228", at = @At("HEAD"))
    private void sixsevenclient$captureSwing(AbstractClientPlayerEntity player, float partialTick, float pitch, Hand hand, float swingProgress, ItemStack stack, float equipProgress, MatrixStack poseStack, OrderedRenderCommandQueue submitNodeCollector, int light, CallbackInfo ci) {
        this.sixsevenclient$currentSwingProgress = swingProgress;
    }

    @ModifyReturnValue(method = "method_65910", at = @At("RETURN"))
    private boolean sixsevenclient$replaceRotateItemInPlace(boolean original, ItemStack from, ItemStack to) {
        Animations animations = sixsevenclient$animations();
        return original || animations != null && animations.isRotateMotion();
    }

    @Inject(method = "method_65816", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$fixedAnchorSwing(float swingProgress, MatrixStack poseStack, int direction, Arm arm, CallbackInfo ci) {
        Animations animations = sixsevenclient$animations();
        if (animations != null) {
            String motion = animations.swingMotion.get();
            if ("Rotate".equals(motion) || "Static".equals(motion)) {
                ci.cancel();
            } else if ("Compact".equals(motion)) {
                float progress = animations.remapSwingProgress(swingProgress);
                float envelope = MathHelper.sin(MathHelper.sqrt(progress) * (float) Math.PI);
                float arc = animations.swingArcScale();
                poseStack.translate(direction * -0.1F * envelope * arc, 0.055F * envelope * arc, 0.0F);
                poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(direction * -9.0F * envelope * arc));
                ci.cancel();
            }
        }
    }

    @ModifyExpressionValue(method = "method_3220", at = @At(value = "INVOKE", target = "Lnet/minecraft/class_746;method_75194(F)F"))
    private float sixsevenclient$keepRaisedAfterAttack(float original) {
        Animations animations = sixsevenclient$animations();
        return animations != null && animations.keepsItemRaised() ? 1.0F : original;
    }

    @Inject(method = "method_3215", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$skipEquipReset(Hand hand, CallbackInfo ci) {
        Animations animations = sixsevenclient$animations();
        if (animations != null && animations.keepsItemRaised()) {
            ci.cancel();
        }
    }

    @Inject(method = "method_3218", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$keepEatPosition(MatrixStack poseStack, float partialTick, Arm arm, ItemStack stack, PlayerEntity player, CallbackInfo ci) {
        Animations animations = sixsevenclient$animations();
        if (animations != null && animations.isRotateMotion()) {
            ci.cancel();
        }
    }

    @Inject(method = "method_3224", at = @At("TAIL"))
    private void sixsevenclient$applyStableTransform(MatrixStack poseStack, Arm arm, float equipProgress, CallbackInfo ci) {
        Animations animations = sixsevenclient$animations();
        if (animations != null) {
            int direction = arm == Arm.field_6183 ? 1 : -1;
            poseStack.translate(-direction * animations.centerPull.getFloat(), animations.liftY.getFloat(), animations.liftZ.getFloat());
            float pitch = animations.handPitch.getFloat();
            if (animations.isRotateMotion()) {
                float handDirection = arm == Arm.field_6183 ? -1.0F : 1.0F;
                pitch += handDirection * animations.pitchSwingOffset(this.sixsevenclient$currentSwingProgress);
            }
            float yaw = animations.handYaw.getFloat();
            float roll = animations.handRoll.getFloat();
            if (yaw != 0.0F) {
                poseStack.multiply(RotationAxis.POSITIVE_Y.rotationDegrees(direction * yaw));
            }
            if (pitch != 0.0F) {
                poseStack.multiply(RotationAxis.POSITIVE_X.rotationDegrees(pitch));
            }
            if (roll != 0.0F) {
                poseStack.multiply(RotationAxis.POSITIVE_Z.rotationDegrees(direction * roll));
            }
        }
    }

    @Unique
    private static Animations sixsevenclient$animations() {
        MinecraftClient minecraft = MinecraftClient.getInstance();
        if (!(minecraft.player instanceof ClientPlayerEntity)) {
            return null;
        }
        ModuleManager modules = SixSevenClient.modules();
        return modules != null && modules.animations != null && modules.animations.isEnabled() ? modules.animations : null;
    }
}
