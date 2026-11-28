package su.catlean.mixin.player;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.InsertStackEvent;
import su.catlean.event.events.player.UpdateSelectedSlotEvent;

@Mixin({Inventory.class})
public class InventoryMixin {
   public InventoryMixin() {
   }

   @Inject(
      method = {"add(Lnet/minecraft/world/item/ItemStack;)Z"},
      at = {@At("HEAD")}
   )
   private void insertStackHook(ItemStack var1, CallbackInfoReturnable<Boolean> var2) {
      InsertStackEvent.INSTANCE.setStack(var1);
      InsertStackEvent.INSTANCE.call();
   }

   @Inject(
      method = {"setSelectedSlot"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void setSelectedSlotHook(int var1, CallbackInfo var2) {
      UpdateSelectedSlotEvent.INSTANCE.setSlot(var1);
      if (UpdateSelectedSlotEvent.INSTANCE.call()) {
         var2.cancel();
      }
   }
}
