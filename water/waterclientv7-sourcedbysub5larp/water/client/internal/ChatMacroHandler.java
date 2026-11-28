package water.client.internal;

import net.minecraft.client.MinecraftClient;

public final class ChatMacroHandler {
  private static final ChatMacroHandler INSTANCE = new ChatMacroHandler();

  private ChatMacroHandler() {}

  private void isBlank(MinecraftClient minecraftClient, String content) {
    if (content != null && !content.isBlank()) {
      CommandManager instance = CommandManager.getINSTANCE();
      if (instance.canStartsWith(content)) {
        instance.isBlank(content.substring(instance.getPrefix().length()));
      } else if (content.startsWith("/")) {
        minecraftClient.player.networkHandler.sendChatCommand(content.substring(1));
      } else {
        minecraftClient.player.networkHandler.sendChatMessage(content);
      }
    }
  }

  public static void getINSTANCE() {
    EventBus.getINSTANCE().subscribe(INSTANCE);
  }

  @Subscribe
  public void onKey(KeyboardEvent keyboardEvent) {
    if (keyboardEvent.action == KeyboardEvent.Action.PRESS) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.player != null && instance.currentScreen == null) {
        for (Macro macro : MacroManager.getMacroManager().getListForMacroManager()) {
          if (macro.key() == keyboardEvent.count) {
            String content = macro.message();
            this.isBlank(instance, content);
          }
        }
      }
    }
  }
}
