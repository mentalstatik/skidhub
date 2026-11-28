package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(HeldItemRenderer.class)
public abstract class HeldItemRendererRenderFirstPersonItemMixin {
   @ModifyVariable(method = "renderFirstPersonItem", at = @At("HEAD"), argsOnly = true, ordinal = 0)
   private ItemStack onRenderFirstPersonItem(ItemStack var1) {
      return PaperGameClient.A(var1);
   }
}
