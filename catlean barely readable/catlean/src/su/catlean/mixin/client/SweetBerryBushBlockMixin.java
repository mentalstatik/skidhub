package su.catlean.mixin.client;

import net.minecraft.world.level.block.SweetBerryBushBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.world.SweetBerryBushCollisionEvent;

@Mixin({SweetBerryBushBlock.class})
public class SweetBerryBushBlockMixin {
   public SweetBerryBushBlockMixin() {
   }

   @Inject(
      method = {"entityInside"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onEntityCollisionHook(CallbackInfo var1) {
      if (SweetBerryBushCollisionEvent.INSTANCE.call()) {
         var1.cancel();
      }
   }
}
