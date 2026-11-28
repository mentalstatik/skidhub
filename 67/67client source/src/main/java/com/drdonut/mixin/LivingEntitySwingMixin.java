package com.drdonut.mixin;

import com.drdonut.SixSevenClient;
import com.drdonut.module.ModuleManager;
import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public class LivingEntitySwingMixin {

    @ModifyReturnValue(method = "method_6028", at = @At("RETURN"))
    private int sixsevenclient$swingSpeed(int original) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (MinecraftClient.getInstance().player != self) {
            return original;
        } else {
            ModuleManager modules = SixSevenClient.modules();
            if (modules != null && modules.animations != null && modules.animations.isEnabled()) {
                float multiplier = modules.animations.multiplier();
                return multiplier <= 0.01F ? original : Math.max(1, Math.round(original / multiplier));
            } else {
                return original;
            }
        }
    }

    @Inject(method = "method_23667(Lnet/minecraft/class_1268;Z)V", at = @At("HEAD"), cancellable = true)
    private void sixsevenclient$finishRotateSwing(Hand hand, boolean broadcast, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (MinecraftClient.getInstance().player == self && self.handSwinging) {
            ModuleManager modules = SixSevenClient.modules();
            if (modules != null && modules.animations != null && modules.animations.isEnabled() && modules.animations.isRotateMotion()) {
                ci.cancel();
            }
        }
    }
}
