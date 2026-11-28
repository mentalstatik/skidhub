package su.catlean.model;

import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;

@Serializable
public sealed interface ze permits v4, vx, tw {
   @NotNull
   ea d = ea.N;

   @NotNull
   String s();

   void e(@NotNull String var1, long var2);

   @NotNull
   Keybind T();

   void s(long var1, @NotNull Keybind var3);

   boolean B();

   void v(boolean var1);
}
