package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.screen.ChatInputSuggestor;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ClientCommandSuggestor;
import water.client.internal.CommandHistory;
import water.client.internal.CommandManager;

@org.spongepowered.asm.mixin.Mixin(ChatScreen.class)
public abstract class ChatScreenReplaceSuggestionsMixin extends Screen {
  @Shadow protected TextFieldWidget chatField;
  @Shadow ChatInputSuggestor chatInputSuggestor;
  @Unique private static boolean waterclient_historySeeded;

  @Shadow
  public abstract String normalize(String text);

  protected ChatScreenReplaceSuggestionsMixin(Text title) {
    super(title);
  }

  @Inject(method = "init", at = @At("TAIL"), require = 0)
  private void waterclient_replaceSuggestions(CallbackInfo callbackInfo) {
    CommandManager.getINSTANCE().applyCommandManagerForRunnable();
    TextRenderer textRenderer = this.client.textRenderer;
    TextFieldWidget chatField2 = this.chatField;
    MinecraftClient client = this.client;
    this.chatInputSuggestor = new ClientCommandSuggestor(client, this, chatField2, textRenderer);
    this.chatInputSuggestor.setCanLeave(false);
    this.chatInputSuggestor.refresh();
    this.waterclient_seedHistory();
  }

  @Unique
  private void waterclient_seedHistory() {
    if (!waterclient_historySeeded) {
      waterclient_historySeeded = true;
      if (this.client != null && this.client.inGameHud != null) {
        CommandHistory.primaryEnabled = true;
        try {
          ChatHud chatHud = this.client.inGameHud.getChatHud();
          for (String message : CommandHistory.readAllLinesForCommandHistory()) {
            chatHud.addToMessageHistory(message);
          }
        } finally {
          CommandHistory.primaryEnabled = false;
        }
      }
    }
  }

  @Inject(method = "sendMessage", at = @At("HEAD"), cancellable = true, require = 0)
  private void waterclient_handleClientCommand(
      String text, boolean flag, CallbackInfo callbackInfo) {
    CommandManager.getINSTANCE().applyCommandManagerForRunnable();
    String message = this.normalize(text);
    if (CommandManager.getINSTANCE().canStartsWith(message)) {
      if (flag) {
        this.client.inGameHud.getChatHud().addToMessageHistory(message);
      }
      String prefix = CommandManager.getINSTANCE().getPrefix();
      CommandManager.getINSTANCE().isBlank(message.substring(prefix.length()));
      callbackInfo.cancel();
    }
  }
}
