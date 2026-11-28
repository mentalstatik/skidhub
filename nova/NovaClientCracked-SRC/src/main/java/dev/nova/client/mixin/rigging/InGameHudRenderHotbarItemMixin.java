package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.OffhandStackOverride;
import dev.nova.client.module.rigging.RigInventoryTracker;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudRenderHotbarItemMixin {
   private ItemStack B;
   private static final String A = "renderHotbarItem(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V";

   @ModifyVariable(
      method = "renderHotbarItem(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V",
      at = @At("HEAD"),
      argsOnly = true,
      ordinal = 0
   )
   private ItemStack onRenderHotbarItem(ItemStack var1) {
      this.B = var1;
      ItemStack var2 = RigInventoryTracker.C(var1);
      BlackjackRig.R().P(var1);
      OffhandStackOverride.A(var1);
      return var2;
   }

   @Inject(
      method = "renderHotbarItem(Lnet/minecraft/client/gui/DrawContext;IILnet/minecraft/client/render/RenderTickCounter;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/item/ItemStack;I)V",
      at = @At("RETURN")
   )
   private void onRenderHotbarItem(DrawContext var1, int var2, int var3, RenderTickCounter var4, PlayerEntity var5, ItemStack var6, int var7, CallbackInfo var8) {
      BlackjackRig.R().I();
      OffhandStackOverride.D();
      RigInventoryTracker.D();
      this.B = null;
   }
}
