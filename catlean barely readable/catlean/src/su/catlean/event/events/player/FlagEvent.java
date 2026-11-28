package su.catlean.event.events.player;

import kotlin.jvm.internal.Intrinsics;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FlagEvent extends Event {
   @Nullable
   private ClientboundPlayerPositionPacket pos;

   public FlagEvent() {
   }

   @Nullable
   public final ClientboundPlayerPositionPacket getPos() {
      return this.pos;
   }

   public final void setPos(@Nullable ClientboundPlayerPositionPacket var1) {
      this.pos = var1;
   }

   public final boolean call(@NotNull ClientboundPlayerPositionPacket var1) {
      Intrinsics.checkNotNullParameter(var1, "pos");
      this.setCancelled(false);
      this.pos = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
