package dev.nova.client.mixin.paper;

import dev.nova.client.paper.PaperGameClient;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ItemEntityOnTrackedDataSetMixin {
   @Shadow
   @Final
   private static TrackedData<ItemStack> STACK;

   @Inject(method = "onTrackedDataSet", at = @At("TAIL"))
   private void onOnTrackedDataSet(TrackedData<?> var1, CallbackInfo var2) {
      if (var1.equals(STACK)) {
         PaperGameClient.B((ItemEntity)(Object)this);
      }
   }
}
