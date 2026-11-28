package com.nexonclient.keybinds;

import com.nexonclient.gui.NexonClientScreen;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.util.Identifier;

public class KeybindHandler {
   public static final Category CATEGORY = Category.create(Identifier.of("nexonclient", "keybinds"));
   private static KeyBinding openGuiKey;

   public static int openGuiKeyCode() {
      return openGuiKey == null ? 344 : KeyBindingHelper.getBoundKeyOf(openGuiKey).getCode();
   }

   public static void setOpenGuiKey(int keyCode) {
      if (openGuiKey != null) {
         openGuiKey.setBoundKey(Type.KEYSYM.createFromCode(keyCode));
         KeyBinding.updateKeysByCode();
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.options != null) {
            client.options.write();
         }
      }
   }

   public static void register() {
      openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.nexonclient.opengui", Type.KEYSYM, 344, CATEGORY));
      ClientTickEvents.END_CLIENT_TICK.register(client -> {
         while (openGuiKey.wasPressed()) {
            client.setScreen(new NexonClientScreen());
         }
      });
   }
}
