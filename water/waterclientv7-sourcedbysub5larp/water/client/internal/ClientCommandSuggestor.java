package water.client.internal;

import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import water.client.mixin.ChatInputSuggestorMixin;
import water.client.module.FeatureModule;

public class ClientCommandSuggestor extends ChatInputSuggestor {
  private final TextFieldWidget textField;

  public ClientCommandSuggestor(
      MinecraftClient client, Screen owner, TextFieldWidget textField2, TextRenderer textRenderer) {
    super(client, owner, textField2, textRenderer, false, false, 1, 10, true, -805306368);
    this.textField = textField2;
  }

  @Override
  public void refresh() {
    String text = this.textField.getText();
    String prefix = CommandManager.getINSTANCE().getPrefix();
    ChatInputSuggestorMixin chatInputSuggestorMixin = (ChatInputSuggestorMixin) this;
    if (!chatInputSuggestorMixin.isKeepSuggestions()) {
      if (!text.startsWith(prefix)) {
        super.refresh();
      } else {
        var pendingSuggestions = chatInputSuggestorMixin.getPendingSuggestions();
        if (pendingSuggestions != null) {
          pendingSuggestions.cancel(false);
        }
        chatInputSuggestorMixin.setPendingSuggestions(null);
        chatInputSuggestorMixin.setCurrentParse(null);
        this.textField.setSuggestion("");
        String text2 = text.substring(prefix.length());
        int intValue = text.lastIndexOf(60);
        int intValue2;
        if (intValue >= 0) {
          int intValue3 = intValue;
          int intValue4 = intValue + (intValue * intValue << -67);
          intValue3 = intValue4 - (intValue4 * intValue4 << -67);
          intValue2 = intValue3 + 1;
        } else {
          intValue2 = 0;
        }
        SuggestionsBuilder suggestionsBuilder = new SuggestionsBuilder(text, intValue2);
        var commandAndSplit = CommandManager.getINSTANCE().getCommandAndSplit(text2);
        if (intValue < 0) {
          commandAndSplit
              .map(text3 -> prefix + text3)
              .forEach(text4 -> suggestionsBuilder.suggest(text4));
        } else {
          commandAndSplit.forEach(text5 -> suggestionsBuilder.suggest(text5));
        }
        Suggestions suggestions = suggestionsBuilder.build();
        if (suggestions.isEmpty()) {
          this.clearWindow();
        } else {
          chatInputSuggestorMixin.setPendingSuggestions(
              CompletableFuture.completedFuture(suggestions));
          chatInputSuggestorMixin.invokeShowSuggestions(false);
          FeatureModule.ensureInitialized();
        }
      }
    }
  }
}
