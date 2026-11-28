package su.catlean.event.events.render;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class StringDecomposerEvent extends Event {
   @NotNull
   public static final StringDecomposerEvent INSTANCE = new StringDecomposerEvent();
   @NotNull
   private static String string = "";

   private StringDecomposerEvent() {
   }

   @NotNull
   public final String getString() {
      return string;
   }

   public final void setString(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      string = var1;
   }

   @NotNull
   public final String call(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "string");
      string = var1;
      Gofra.INSTANCE.drain(this);
      return string;
   }
}
