package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(InGameHud.class)
public abstract class InGameHudRenderHotbarMixin {
   @Redirect(
      method = "renderHotbar",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/player/PlayerInventory;getStack(I)Lnet/minecraft/item/ItemStack;")
   )
   private ItemStack onRenderHotbar(PlayerInventory var1, int var2) {
      return PaperGameClient.B(var2, var1.getStack(var2));
   }

   @Redirect(method = "renderHeldItemTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;getName()Lnet/minecraft/text/Text;"))
   private Text onRenderHeldItemTooltip(ItemStack var1) {
      return PaperGameClient.A(var1, var1.getName());
   }

   @Redirect(method = "renderHeldItemTooltip", at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;getRarity()Lnet/minecraft/util/Rarity;"))
   private Rarity onRenderHeldItemTooltip2(ItemStack var1) {
      return PaperGameClient.B(var1);
   }
}
