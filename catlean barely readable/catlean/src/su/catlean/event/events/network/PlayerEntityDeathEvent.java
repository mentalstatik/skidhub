package su.catlean.event.events.network;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;

public final class PlayerEntityDeathEvent extends Event {
   @NotNull
   public static final PlayerEntityDeathEvent INSTANCE = new PlayerEntityDeathEvent();
   @Nullable
   private static Player player;
   private static int totemsPopped;

   private PlayerEntityDeathEvent() {
   }

   @Nullable
   public final Player getPlayer() {
      return player;
   }

   public final void setPlayer(@Nullable Player var1) {
      player = var1;
   }

   public final int getTotemsPopped() {
      return totemsPopped;
   }

   public final void setTotemsPopped(int var1) {
      totemsPopped = var1;
   }
}
