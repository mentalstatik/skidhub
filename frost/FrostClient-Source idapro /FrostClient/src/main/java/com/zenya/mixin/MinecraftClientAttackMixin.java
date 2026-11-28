package com.zenya.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MinecraftClient.class)
public class MinecraftClientAttackMixin {

    @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
    private void frost$breachSwapBeforeManualAttack(CallbackInfoReturnable<Boolean> cir) {
        MinecraftClient mc = MinecraftClient.getInstance();
        // The queued replacement click is the one and only attack that vanilla
        // should process while the mace is selected.
        if (com.zenya.module.modules.combat.BreachSwap.consumeQueuedAttack()) return;
        if (mc == null || !(mc.crosshairTarget instanceof EntityHitResult hit)) return;
        if (com.zenya.module.modules.combat.BreachSwap.interceptManualAttack(hit.getEntity())) {
            cir.setReturnValue(true);
        }
    }

    @Inject(method = "doItemUse", at = @At("HEAD"))
    private void frost$placementAnimation(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null || !(mc.crosshairTarget instanceof net.minecraft.util.hit.BlockHitResult)) return;
        if (mc.player.getMainHandStack().getItem() instanceof net.minecraft.item.BlockItem
                || mc.player.getOffHandStack().getItem() instanceof net.minecraft.item.BlockItem) {
            com.zenya.module.modules.render.SwingAnimations.triggerPlacement();
        }
    }

    @Inject(method = "handleInputEvents", at = @At("HEAD"), cancellable = true, require = 0)
    private void zenya$preInput(CallbackInfo ci) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc == null || mc.player == null || mc.options == null) return;
        if (mc.currentScreen != null) return;
        com.zenya.module.modules.misc.TunnelBaseFinder.guardVanillaInput();
        if (mc.options.attackKey.isPressed() && !com.zenya.module.modules.misc.TunnelBaseFinder.isHoldingMiningInput()) {
            com.zenya.module.Module hitDelay = com.zenya.module.ModuleManager.INSTANCE.getModuleByName("Auto Hit Delay");
            if (hitDelay instanceof com.zenya.module.modules.combat.AutoHitDelay autoHitDelay
                    && autoHitDelay.shouldCancel(mc.crosshairTarget)) {
                ci.cancel();
                return;
            }
        }
        boolean pressed = mc.options.attackKey.isPressed();
        if (pressed && mc.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof PlayerEntity player && player != mc.player) {
            com.zenya.module.modules.render.TargetHud.recordHit(player);
        }

        // SpearSwap spear = SpearSwap.INSTANCE;
        // if (spear != null && spear.isEnabled()) {
        //     if (pressed) spear.preAttack(); else spear.noAttack();
        // }
    }

}

