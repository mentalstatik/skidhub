package su.catlean.mixin.world;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import su.catlean.event.events.player.FinishUsingItemEvent;
import su.catlean.event.events.player.StackCollectEvent;

@Mixin({ItemStack.class})
public class ItemStackMixin {
   public ItemStackMixin() {
   }

   @Inject(
      method = {"finishUsingItem"},
      at = {@At("HEAD")}
   )
   private void onFinishUsing(Level var1, LivingEntity var2, CallbackInfoReturnable<ItemStack> var3) {
      if (var2 == Minecraft.getInstance().player) {
         FinishUsingItemEvent.INSTANCE.call((ItemStack)this);
      }
   }

   @Inject(
      method = {"setPopTime"},
      at = {@At("HEAD")}
   )
   private void onRenewItem(int var1, CallbackInfo var2) {
      if (var1 == 5) {
         StackCollectEvent.INSTANCE.setItemStack((ItemStack)this);
         StackCollectEvent.INSTANCE.call();
      }
   }
}
