package su.catlean.event.events.client;

import net.minecraft.client.gui.screens.Screen;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class ScreenEvent extends Event {
   @NotNull
   public static final ScreenEvent INSTANCE = new ScreenEvent();
   @Nullable
   private static Screen screen;

   private ScreenEvent() {
   }

   @Nullable
   public final Screen getScreen() {
      return screen;
   }

   public final void setScreen(@Nullable Screen var1) {
      screen = var1;
   }

   public final boolean call(@Nullable Screen var1) {
      this.setCancelled(false);
      screen = var1;
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
