package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Gofra;

public final class PreElytraEvent extends ElytraEvent {
   @NotNull
   public static final PreElytraEvent INSTANCE = new PreElytraEvent();

   private PreElytraEvent() {
   }

   public final boolean call(@NotNull Vec3 var1) {
      Intrinsics.checkNotNullParameter(var1, "vec");
      this.setCancelled(false);
      this.setVec(var1);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
