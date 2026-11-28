package su.catlean.event.events.client;

import com.mojang.brigadier.CommandDispatcher;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.multiplayer.ClientSuggestionProvider;
import net.minecraft.commands.SharedSuggestionProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.Event;

public final class InputSuggestorEvent extends Event {
   @NotNull
   public static final InputSuggestorEvent INSTANCE = new InputSuggestorEvent();
   @NotNull
   private static String prefix = "";
   @Nullable
   private static CommandDispatcher<SharedSuggestionProvider> dispatcher;
   @Nullable
   private static ClientSuggestionProvider source;

   private InputSuggestorEvent() {
   }

   @NotNull
   public final String getPrefix() {
      return prefix;
   }

   public final void setPrefix(@NotNull String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      prefix = var1;
   }

   @Nullable
   public final CommandDispatcher<SharedSuggestionProvider> getDispatcher() {
      return dispatcher;
   }

   public final void setDispatcher(@Nullable CommandDispatcher<SharedSuggestionProvider> var1) {
      dispatcher = var1;
   }

   @Nullable
   public final ClientSuggestionProvider getSource() {
      return source;
   }

   public final void setSource(@Nullable ClientSuggestionProvider var1) {
      source = var1;
   }
}
