package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.DispenserRoles;
import dev.nova.client.module.rigging.FiftyFiftyRig;
import dev.nova.client.module.rigging.RigInventoryTracker;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(DrawContext.class)
public abstract class DrawContextDrawStackOverlayMixin {
   @Shadow
   @Final
   private MinecraftClient client;

   @Shadow
   public abstract void drawText(TextRenderer var1, String var2, int var3, int var4, int var5, boolean var6);

   @ModifyVariable(
      method = "drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private ItemStack onDrawStackOverlay(ItemStack var1) {
      return BlackjackRig.R().getDropperSlotVisualStack(var1);
   }

   @ModifyVariable(
      method = "drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V",
      at = @At("HEAD"),
      argsOnly = true
   )
   private String onDrawStackOverlay(String var1, TextRenderer var2, ItemStack var3, int var4, int var5, String var6) {
      var1 = FiftyFiftyRig.D().A(this.client, var3, var1);
      return DispenserRoles.A().A(var3, var1);
   }

   @Inject(method = "drawStackOverlay(Lnet/minecraft/client/font/TextRenderer;Lnet/minecraft/item/ItemStack;IILjava/lang/String;)V", at = @At("TAIL"))
   private void onDrawStackOverlay(TextRenderer var1, ItemStack var2, int var3, int var4, String var5, CallbackInfo var6) {
      if (var2 != null && !var2.isEmpty() && var2.isOf(Items.FILLED_MAP)) {
         int var7 = Math.max(1, var2.getCount());
         int var8 = RigInventoryTracker.D(var2);
         if (var8 > var7) {
            String var9 = Integer.toString(var8);
            this.drawText(var1, var9, var3 + 17 - var1.getWidth(var9), var4 + 9, -1, true);
         }
      }
   }
}
