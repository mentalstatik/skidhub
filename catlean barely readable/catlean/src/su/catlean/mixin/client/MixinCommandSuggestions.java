package su.catlean.mixin.client;

import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.Objects;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.components.CommandSuggestions.SuggestionsList;
import net.minecraft.client.gui.components.CommandSuggestions;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.commands.SharedSuggestionProvider;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import su.catlean.event.events.client.InputSuggestorEvent;

@Mixin({CommandSuggestions.class})
public abstract class MixinCommandSuggestions {
   @Final
   @Shadow
   EditBox input;
   @Shadow
   boolean keepSuggestions;
   @Shadow
   private ParseResults<SharedSuggestionProvider> currentParse;
   @Shadow
   private CompletableFuture<Suggestions> pendingSuggestions;
   @Shadow
   private SuggestionsList suggestions;

   public MixinCommandSuggestions() {
   }

   @Shadow
   protected abstract void updateUsageInfo(ParseResults<SharedSuggestionProvider> var1, Suggestions var2);

   @Inject(
      method = {"updateCommandInfo"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/brigadier/StringReader;canRead()Z",
         remap = false
      )},
      cancellable = true
   )
   public void refreshHook(CallbackInfo var1, @Local StringReader var2) {
      if (InputSuggestorEvent.INSTANCE.call()
         && var2.canRead(InputSuggestorEvent.INSTANCE.getPrefix().length())
         && var2.getString().startsWith(InputSuggestorEvent.INSTANCE.getPrefix(), var2.getCursor())) {
         var2.setCursor(var2.getCursor() + 1);
         if (this.currentParse == null) {
            this.currentParse = Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getDispatcher())
               .parse(var2, (SharedSuggestionProvider)Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getSource()));
         }

         int i = this.input.getCursorPosition();
         if (i >= 1 && (this.suggestions == null || !this.keepSuggestions)) {
            this.pendingSuggestions = Objects.requireNonNull(InputSuggestorEvent.INSTANCE.getDispatcher()).getCompletionSuggestions(this.currentParse, i);
            this.pendingSuggestions.thenAccept(var1x -> {
               if (this.pendingSuggestions.isDone()) {
                  this.updateUsageInfo(this.currentParse, var1x);
               }
            });
         }

         var1.cancel();
      }
   }
}
