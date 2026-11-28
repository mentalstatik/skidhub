package su.catlean.mixin.client;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.render.RenderParticleEvent;

@Mixin({ParticleEngine.class})
public class ParticleEngineMixin {
   public ParticleEngineMixin() {
   }

   @Inject(
      at = {@At("HEAD")},
      method = {"add(Lnet/minecraft/client/particle/Particle;)V"},
      cancellable = true
   )
   public void addParticleHook(Particle var1, CallbackInfo var2) {
      if (RenderParticleEvent.INSTANCE.call(var1)) {
         var2.cancel();
      }
   }
}
