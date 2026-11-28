package su.catlean.mixin.client;

import net.minecraft.world.level.block.WebBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.player.CobWebEvent;

@Mixin({WebBlock.class})
public class WebBlockMixin {
   public WebBlockMixin() {
   }

   @Inject(
      method = {"entityInside"},
      at = {@At("HEAD")},
      cancellable = true
   )
   public void onEntityCollisionHook(CallbackInfo var1) {
      if (CobWebEvent.INSTANCE.call()) {
         var1.cancel();
      }
   }
}
