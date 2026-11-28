package com.nexonclient.util;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.nexonclient.NexonClient;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.KeybindSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class ModuleClipboard {
   private static final String TAG = "nexon-config:";

   private ModuleClipboard() {
   }

   public static void copy(Module m) {
      JsonObject o = new JsonObject();
      o.addProperty("$module", m.getName());

      for (Setting<?> s : m.getSettings()) {
         if (!(s instanceof ButtonSetting) && !(s instanceof KeybindSetting)) {
            try {
               o.add(s.getName(), s.toJson());
            } catch (RuntimeException var5) {
            }
         }
      }

      MinecraftClient mc = MinecraftClient.getInstance();
      mc.keyboard.setClipboard("nexon-config:" + o);
      say(mc, "Copied " + m.getName() + "'s settings.");
   }

   public static void paste(Module m) {
      MinecraftClient mc = MinecraftClient.getInstance();
      String text = mc.keyboard.getClipboard();
      if (text != null && text.trim().startsWith("nexon-config:")) {
         JsonObject o;
         try {
            o = JsonParser.parseString(text.trim().substring("nexon-config:".length())).getAsJsonObject();
         } catch (RuntimeException var10) {
            say(mc, "That config couldn't be read.");
            return;
         }

         int n = 0;

         for (Setting<?> s : m.getSettings()) {
            JsonElement e = o.get(s.getName());
            if (e != null && !(s instanceof ButtonSetting) && !(s instanceof KeybindSetting)) {
               try {
                  s.fromJson(e);
                  n++;
               } catch (RuntimeException var9) {
               }
            }
         }

         if (NexonClient.moduleManager != null) {
            NexonClient.moduleManager.save();
         }

         say(mc, "Pasted " + n + " setting" + (n == 1 ? "" : "s") + " into " + m.getName() + ".");
      } else {
         say(mc, "No " + m.getName() + " config on the clipboard.");
      }
   }

   private static void say(MinecraftClient mc, String text) {
      if (mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7" + text), false);
      }
   }
}
