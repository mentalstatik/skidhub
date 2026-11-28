package com.nexonclient.util;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.GuideScreen;
import com.nexonclient.gui.Icons;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.resource.language.I18n;

public final class Guide {
   private static Set<String> seen;

   private Guide() {
   }

   public static String key(KeyBinding bind) {
      String k = bind.getBoundKeyTranslationKey();
      if (k == null || !k.startsWith("key.keyboard.") && !k.startsWith("key.mouse.")) {
         k = bind.getId();
      }

      return keyName(k);
   }

   private static String keyName(String k) {
      if (k == null || k.equals("key.keyboard.unknown")) {
         return "not set";
      } else if (I18n.hasTranslation(k)) {
         return I18n.translate(k);
      } else {
         String s = k.replace("key.keyboard.", "").replace("key.mouse.", "mouse ").replace('.', ' ');
         if (s.isEmpty()) {
            return "?";
         } else {
            return s.length() == 1 ? s.toUpperCase() : Character.toUpperCase(s.charAt(0)) + s.substring(1);
         }
      }
   }

   public static void open(String title, Icons.Type icon, List<Guide.Step> steps) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.player != null && !steps.isEmpty()) {
         mc.execute(() -> mc.setScreen(new GuideScreen(title, icon, steps, mc.currentScreen)));
      }
   }

   public static void showOnce(String id, String title, Icons.Type icon, Supplier<List<Guide.Step>> steps) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc != null && mc.player != null) {
         Set<String> s = seen();
         if (s.add(id)) {
            try {
               Path f = file();
               Files.createDirectories(f.getParent());
               Files.writeString(f, String.join("\n", s));
            } catch (Exception var7) {
            }

            open(title, icon, steps.get());
         }
      }
   }

   private static Path file() {
      return NexonClient.configDirectory().resolve("guides-seen.txt");
   }

   private static Set<String> seen() {
      if (seen == null) {
         seen = new HashSet<>();

         try {
            if (Files.exists(file())) {
               for (String line : Files.readAllLines(file())) {
                  if (!line.isBlank()) {
                     seen.add(line.trim());
                  }
               }
            }
         } catch (Exception var2) {
         }
      }

      return seen;
   }

   public record Step(Guide.Visual visual, String title, String body, String... keys) {
   }

   public static enum Visual {
      KEY,
      AREA,
      TOOL,
      MINE,
      BUILD,
      TUNNEL,
      FLOOR,
      CHEST,
      CAMERA,
      FILE,
      DONE;
   }
}
