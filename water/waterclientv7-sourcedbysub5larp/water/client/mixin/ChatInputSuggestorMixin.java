package water.client.mixin;

import com.mojang.brigadier.ParseResults;
import com.mojang.brigadier.suggestion.Suggestions;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.text.OrderedText;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@org.spongepowered.asm.mixin.Mixin(ChatInputSuggestor.class)
public interface ChatInputSuggestorMixin {
  @Accessor("messages")
  List<OrderedText> getCommandUsage();

  @Accessor("pendingSuggestions")
  CompletableFuture<Suggestions> getPendingSuggestions();

  @Accessor("completingSuggestions")
  boolean isKeepSuggestions();

  @Accessor("parse")
  void setCurrentParse(ParseResults<?> currentParse);

  @Invoker("show")
  void invokeShowSuggestions(boolean flag);

  @Accessor("parse")
  ParseResults<?> getCurrentParse();

  @Accessor("pendingSuggestions")
  void setPendingSuggestions(CompletableFuture<Suggestions> pendingSuggestions);
}
