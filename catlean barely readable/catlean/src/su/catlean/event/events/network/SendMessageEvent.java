package su.catlean.event.events.network;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class SendMessageEvent extends Event {
   @NotNull
   public static final SendMessageEvent INSTANCE = new SendMessageEvent();
   @NotNull
   private static String message = "";

   private SendMessageEvent() {
   }

   @NotNull
   public final String getMessage() {
      return message;
   }

   public final void setMessage(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      message = var1;
   }

   public final boolean call(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      message = var1;
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
