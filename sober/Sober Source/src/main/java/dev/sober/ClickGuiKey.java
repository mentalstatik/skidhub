package dev.sober;

import dev.sober.modules.ClickGui;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.KeyBinding.Category;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.util.Identifier;

public final class ClickGuiKey {
   private static KeyBinding binding;
   private static Key lastBound;
   private static int lastModuleKey;

   private ClickGuiKey() {
   }

   public static void register() {
      binding = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.sober.clickgui", Type.KEYSYM, 344, Category.create(Identifier.of("sober", "main"))));
   }

   public static void sync(MinecraftClient mc) {
      ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
      if (binding != null && gui != null) {
         push(mc, gui.getKey());
      }
   }

   public static void tick(MinecraftClient mc) {
      ClickGui gui = SoberClient.MODULES.get(ClickGui.class);
      if (binding != null && gui != null) {
         if (lastBound == null) {
            push(mc, gui.getKey());
         } else {
            Key bound = KeyBindingHelper.getBoundKeyOf(binding);
            if (!bound.equals(lastBound)) {
               lastBound = bound;
               lastModuleKey = bound.getCategory() == Type.KEYSYM ? bound.getCode() : -1;
               if (gui.getKey() != lastModuleKey) {
                  gui.setKey(lastModuleKey);
                  SoberClient.CONFIG.save();
               }
            } else if (gui.getKey() != lastModuleKey) {
               push(mc, gui.getKey());
            }

            boolean mouse = lastBound.getCategory() == Type.MOUSE;

            while (binding.wasPressed()) {
               if (mouse && mc.currentScreen == null) {
                  gui.toggle();
               }
            }
         }
      }
   }

   private static void push(MinecraftClient mc, int code) {
      Key key = code < 0 ? InputUtil.UNKNOWN_KEY : Type.KEYSYM.createFromCode(code);
      lastModuleKey = code;
      lastBound = key;
      if (!KeyBindingHelper.getBoundKeyOf(binding).equals(key)) {
         binding.setBoundKey(key);
         KeyBinding.updateKeysByCode();
         if (mc.options != null) {
            mc.options.write();
         }
      }
   }
}
