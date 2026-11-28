package su.catlean.mixin.client;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.network.ClearClickMapEvent;

@Mixin({AbstractContainerMenu.class})
public class ItemStackHashMixin {
   public ItemStackHashMixin() {
   }

   @Inject(
      method = {"clicked"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void onSlotClickHook(int var0, int var1, ContainerInput var2, Player var3, CallbackInfo var4) {
      if (ClearClickMapEvent.INSTANCE.call() && var4 != null) {
         var4.cancel();
      }
   }
}
