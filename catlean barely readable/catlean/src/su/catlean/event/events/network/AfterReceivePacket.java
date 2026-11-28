package su.catlean.event.events.network;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.protocol.Packet;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;

public final class AfterReceivePacket extends Event {
   @NotNull
   private final Packet<?> packet;

   public AfterReceivePacket(@NotNull Packet<?> var1) {
      Intrinsics.checkNotNullParameter(var1, "packet");
      super();
      this.packet = var1;
   }

   @NotNull
   public final Packet<?> getPacket() {
      return this.packet;
   }
}
