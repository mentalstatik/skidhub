package su.catlean.event.events;

import java.nio.file.Path;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.Event;
import su.catlean.event.bus.Gofra;

public final class FilesDraggedEvent extends Event {
   @NotNull
   public static final FilesDraggedEvent INSTANCE = new FilesDraggedEvent();
   public static List<? extends Path> paths;

   private FilesDraggedEvent() {
   }

   @NotNull
   public final List<Path> getPaths() {
      if (paths != null) {
         return paths;
      } else {
         Intrinsics.throwUninitializedPropertyAccessException("paths");
         return null;
      }
   }

   public final void setPaths(@NotNull List<? extends Path> var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      paths = var1;
   }

   public final boolean call(@NotNull List<? extends Path> var1) {
      Intrinsics.checkNotNullParameter(var1, "paths");
      this.setPaths(var1);
      this.setCancelled(false);
      Gofra.INSTANCE.drain(this);
      return this.getCancelled();
   }
}
