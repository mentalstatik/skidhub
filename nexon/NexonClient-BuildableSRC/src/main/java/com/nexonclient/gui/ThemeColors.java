package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.Setting;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;

public final class ThemeColors {
   private static final Path FILE = NexonClient.configDirectory().resolve("theme-colors.properties");
   private static final String[][] FOLLOW = new String[][]{
      {"sus chunk finder", "Chunk colour", "A"},
      {"block outline", "Color", "A"},
      {"ambient particles", "Color", "A"},
      {"trajectories", "Color", "A"},
      {"*", "Color 1", "A"},
      {"*", "Color 2", "B"}
   };

   private ThemeColors() {
   }

   public static int steelLight() {
      UiSettings.ensureLoaded();
      return UiSettings.theme.steelLight;
   }

   public static int steelDark() {
      UiSettings.ensureLoaded();
      return UiSettings.theme.steelDark;
   }

   public static void apply(UiSettings.Theme theme, boolean recolor) {
      if (NexonClient.moduleManager != null) {
         try {
            if (recolor && theme != UiSettings.Theme.OBSIDIAN) {
               recolor(theme);
            } else {
               restore();
            }

            NexonClient.moduleManager.save();
         } catch (RuntimeException var3) {
            System.out.println("[Nexon Client] couldn't recolor modules for the theme: " + var3);
         }
      }
   }

   private static String idOf(Module m, ColorSetting s) {
      return m.getName().toLowerCase(Locale.ROOT) + "|" + s.getName();
   }

   private static String roleFor(Module m, ColorSetting s) {
      String mod = m.getName().toLowerCase(Locale.ROOT);

      for (String[] f : FOLLOW) {
         if (f[1].equals(s.getName()) && (f[0].equals("*") || f[0].equals(mod))) {
            return f[2];
         }
      }

      return null;
   }

   private static void recolor(UiSettings.Theme theme) {
      Properties saved = load();
      boolean changed = false;

      for (Module m : NexonClient.moduleManager.getModules()) {
         for (Setting<?> s : m.getSettings()) {
            if (s instanceof ColorSetting cs) {
               String role = roleFor(m, cs);
               if (role != null) {
                  String id = idOf(m, cs);
                  if (!saved.containsKey(id)) {
                     saved.setProperty(id, Integer.toString(cs.get()));
                     changed = true;
                  }

                  int original = Integer.parseInt(saved.getProperty(id));
                  int rgb = role.equals("B") ? theme.steelDark : theme.accent;
                  cs.set(original & 0xFF000000 | rgb & 16777215);
               }
            }
         }
      }

      if (changed) {
         store(saved);
      }
   }

   private static void restore() {
      Properties saved = load();
      if (!saved.isEmpty()) {
         Map<String, Integer> originals = new LinkedHashMap<>();

         for (String id : saved.stringPropertyNames()) {
            try {
               originals.put(id, Integer.parseInt(saved.getProperty(id)));
            } catch (NumberFormatException var9) {
            }
         }

         for (Module m : NexonClient.moduleManager.getModules()) {
            for (Setting<?> s : m.getSettings()) {
               if (s instanceof ColorSetting cs) {
                  Integer original = originals.get(idOf(m, cs));
                  if (original != null) {
                     cs.set(original);
                  }
               }
            }
         }

         try {
            Files.deleteIfExists(FILE);
         } catch (Exception var8) {
         }
      }
   }

   private static Properties load() {
      Properties p = new Properties();

      try {
         if (Files.exists(FILE)) {
            try (InputStream in = Files.newInputStream(FILE)) {
               p.load(in);
            }
         }
      } catch (Exception var6) {
      }

      return p;
   }

   private static void store(Properties p) {
      try {
         Files.createDirectories(FILE.getParent());

         try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, "Module colours as they were before a theme recolored them");
         }
      } catch (Exception var6) {
         System.out.println("[Nexon Client] couldn't save theme-colors.properties: " + var6.getMessage());
      }
   }
}
