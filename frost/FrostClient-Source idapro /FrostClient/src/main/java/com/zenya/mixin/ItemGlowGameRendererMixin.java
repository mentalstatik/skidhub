package com.zenya.mixin;

import com.zenya.utils.renderer.itemglow.ItemGlowRenderer;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(GameRenderer.class)
public abstract class ItemGlowGameRendererMixin {
    @Inject(method = "renderWorld", at = @At("HEAD"))
    private void frost$clearItemMasks(CallbackInfo ci) { ItemGlowRenderer.clearFrame(); }

    @Inject(method = "renderHand", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(FLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/command/OrderedRenderCommandQueue;Lnet/minecraft/client/network/ClientPlayerEntity;I)V", shift = At.Shift.AFTER))
    private void frost$compositeItemGlow(CallbackInfo ci) { ItemGlowRenderer.renderCaptured(); }
}
