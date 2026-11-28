package com.nexonclient.modules.client;

import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class ChatMacroModule extends Module {
   public final StringSetting[] messages = new StringSetting[3];
   public final KeybindSetting[] keys = new KeybindSetting[3];
   private final boolean[] wasDown = new boolean[3];

   public ChatMacroModule() {
      super("Chat Macro", "MISC", "Sends a chat message or command with a key.");

      for (int i = 0; i < 3; i++) {
         this.messages[i] = this.addSetting(new StringSetting("Message " + (i + 1), "Text or /command to send", ""));
         this.keys[i] = this.addSetting(new KeybindSetting("Key " + (i + 1), -1));
      }
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.currentScreen == null) {
         for (int i = 0; i < 3; i++) {
            int key = this.keys[i].getValue();
            if (key == -1) {
               this.wasDown[i] = false;
            } else {
               boolean down = key <= 7 ? GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), key) == 1 : GLFW.glfwGetKey(mc.getWindow().getHandle(), key) == 1;
               if (down && !this.wasDown[i]) {
                  this.run(this.messages[i].get());
               }

               this.wasDown[i] = down;
            }
         }
      }
   }

   private void run(String message) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && message != null && !message.isBlank()) {
         message = message.trim();
         if (message.startsWith("/")) {
            mc.player.networkHandler.sendChatCommand(message.substring(1));
         } else {
            mc.player.networkHandler.sendChatMessage(message);
         }

         mc.inGameHud.getChatHud().addToMessageHistory(message);
      }
   }
}
