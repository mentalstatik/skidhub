package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.ScreenHandler;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = BlackjackRig.class, remap = false)
public abstract class BlackjackRigCaptureCurrentInventoryNowMixin {
   @Shadow
   private boolean blackjackEnabled;
   @Shadow
   private int renderingDropperSlot;
   @Shadow
   @Final
   private Map<Integer, Integer> dropperVisualDeltas;
   @Shadow
   @Final
   private Map<Integer, Integer> dropperSlotValueHints;

   @Shadow
   protected abstract int dropperValueForRenderedStack(ItemStack var1);

   @Shadow
   protected abstract boolean isEmptyOrDropperGhost(ItemStack var1);

   @Shadow
   protected abstract boolean isBlackjackTemplateStack(ItemStack var1);

   @Shadow
   protected abstract ItemStack createBlackjackDropperGhost(int var1, int var2);

   @Shadow
   private void observeDropperReturns(ScreenHandler var1) {
      throw new AssertionError();
   }

   @Inject(method = "captureCurrentInventoryNow()V", at = @At("RETURN"), remap = false)
   private void onCaptureCurrentInventoryNow(CallbackInfo var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         this.observeDropperReturns(var2.player.currentScreenHandler);
      }
   }

   @Inject(method = "getDropperSlotVisualStack", at = @At("HEAD"), cancellable = true, remap = false)
   private void onGetDropperSlotVisualStack(ItemStack var1, CallbackInfoReturnable<ItemStack> var2) {
      if (this.blackjackEnabled && this.renderingDropperSlot >= 0 && !this.dropperVisualDeltas.isEmpty()) {
         int var3 = this.dropperValueForRenderedStack(var1);
         if (var3 < 1) {
            Integer var4 = this.dropperSlotValueHints.get(this.renderingDropperSlot);
            var3 = var4 == null ? -1 : var4;
         }

         Integer var9 = this.dropperVisualDeltas.get(var3);
         if (var3 >= 1 && var9 != null && var9 != 0) {
            boolean var5 = this.isEmptyOrDropperGhost(var1);
            if (var5 || this.isBlackjackTemplateStack(var1)) {
               int var6 = var5 ? 0 : Math.max(1, var1.getCount());
               int var7 = var6 + var9;
               if (var7 <= 0) {
                  var2.setReturnValue(ItemStack.EMPTY);
               } else if (var5) {
                  var2.setReturnValue(this.createBlackjackDropperGhost(var3, var7));
               } else if (var7 != var6) {
                  ItemStack var8 = var1.copy();
                  var8.setCount(var7);
                  var2.setReturnValue(var8);
               }
            }
         }
      }
   }
}
