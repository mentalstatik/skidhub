package dev.sober.mixin;

import dev.sober.gui.MenuAudio;
import net.minecraft.client.sound.MusicTracker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MusicTracker.class)
public class MusicTrackerMixin {
   @Inject(method = "tick", at = @At("HEAD"), cancellable = true, require = 0)
   private void sober$menuAudio(CallbackInfo ci) {
      if (MenuAudio.playing()) {
         ci.cancel();
      }
   }
}
