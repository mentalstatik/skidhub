package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;

public class ChatMacro extends Module {

    private static final int SLOT_COUNT;

    public final ModeSetting slot = this.addSetting(new ModeSetting("Slot", "Macro slot to edit.", "1", "1", "2", "3"));

    public final BoolSetting sendInstantly = this.addSetting(new BoolSetting("Send Instantly", "Skip the chat preview and send immediately.", true));

    private final TextSetting[] messages = new TextSetting[3];

    private final KeybindSetting[] keys = new KeybindSetting[3];

    public ChatMacro() {
        super("ChatMacro", "Bindable chat command macros.", Category.CLIENT);
        for (int slotIndex = 0; slotIndex < 3; slotIndex++) {
            String slotLabel = Integer.toString(slotIndex + 1);
            this.messages[slotIndex] = this.addSetting(new TextSetting("Message " + slotLabel, "Message or /command for slot " + slotLabel, "", 256, "/say hi"));
            this.keys[slotIndex] = this.addSetting(new KeybindSetting("Key " + slotLabel, "Key that runs slot " + slotLabel, -1));
            this.messages[slotIndex].visibleWhen(() -> this.slot.is(slotLabel));
            this.keys[slotIndex].visibleWhen(() -> this.slot.is(slotLabel));
        }
    }

    @Override
    public boolean onKeyPress(int keyCode) {
        boolean handled = false;
        for (int slotIndex = 0; slotIndex < 3; slotIndex++) {
            if (this.keys[slotIndex].matches(keyCode)) {
                this.run(this.messages[slotIndex].get());
                handled = true;
            }
        }
        return handled;
    }

    private void run(String message) {
        if (message != null && !message.isBlank()) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null && client.player.networkHandler != null) {
                if (!this.sendInstantly.get()) {
                    client.setScreen(new ChatScreen(message, false));
                } else if (message.startsWith("/")) {
                    client.player.networkHandler.sendChatCommand(message.substring(1));
                } else {
                    client.player.networkHandler.sendChatMessage(message);
                }
            }
        }
    }

    static {
        SLOT_COUNT = 3;
    }
}
