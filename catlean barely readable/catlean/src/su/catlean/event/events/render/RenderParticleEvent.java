package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.particle.Particle;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class RenderParticleEvent extends Event {
   @NotNull
   public static final RenderParticleEvent INSTANCE = new RenderParticleEvent();
   private static Particle particle;

   private RenderParticleEvent() {
   }

   @NotNull
   public final Particle getParticle() {
      if (particle != null) {
         return particle;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("particle");
         return null;
      }
   }

   public final boolean call(@NotNull Particle var1) {
      Intrinsics.checkNotNullParameter(var1, "particle");
      this.setCancelled(false);
      particle = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
