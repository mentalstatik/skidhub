package su.catlean.mixin.client;

import net.minecraft.client.sounds.SoundManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.CloseSoundManagerEvent;

@Mixin({SoundManager.class})
public class SoundManagerMixin {
   public SoundManagerMixin() {
   }

   @Inject(
      method = {"destroy"},
      at = {@At("HEAD")}
   )
   public void close(CallbackInfo var1) {
      CloseSoundManagerEvent.INSTANCE.call();
   }
}
