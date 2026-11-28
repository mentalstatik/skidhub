package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.Map.Entry;

public final class MenuStyle {
   private static final Path FILE = NexonClient.configDirectory().resolve("menu.properties");
   private static final int LAYOUT = 2;
   private static boolean loaded;
   private static boolean classic;
   private static boolean chosen;
   private static final Map<String, float[]> POS = new HashMap<>();
   private static final Set<String> FOLDED = new HashSet<>();
   public static final Set<String> OPEN = new HashSet<>();
   public static final List<String> ORDER = new ArrayList<>();
   public static final Map<String, Float> SCROLL = new HashMap<>();

   private MenuStyle() {
   }

   public static boolean classic() {
      return true;
   }

   public static boolean chosen() {
      return true;
   }

   public static void choose(boolean useClassic) {
      ensure();
      classic = useClassic;
      chosen = true;
      save();
   }

   public static float[] pos(String panel) {
      ensure();
      return POS.get(panel);
   }

   public static void setPos(String panel, float x, float y) {
      POS.put(panel, new float[]{x, y});
   }

   public static boolean folded(String panel) {
      ensure();
      return FOLDED.contains(panel);
   }

   public static void toggleFold(String panel) {
      if (!FOLDED.remove(panel)) {
         FOLDED.add(panel);
      }

      save();
   }

   public static void toFront(String panel) {
      ORDER.remove(panel);
      ORDER.add(panel);
   }

   public static void resetLayout() {
      POS.clear();
      FOLDED.clear();
      SCROLL.clear();
      save();
   }

   private static void ensure() {
      if (!loaded) {
         load();
      }
   }

   private static void load() {
      loaded = true;

      try {
         if (!Files.exists(FILE)) {
            return;
         }

         Properties p = new Properties();

         try (InputStream in = Files.newInputStream(FILE)) {
            p.load(in);
         }

         classic = Boolean.parseBoolean(p.getProperty("classic", "false"));
         chosen = Boolean.parseBoolean(p.getProperty("chosen", "false"));
         boolean current = String.valueOf(2).equals(p.getProperty("layout"));

         for (String key : p.stringPropertyNames()) {
            if (current && key.startsWith("pos.")) {
               String[] xy = p.getProperty(key).split(",");

               try {
                  POS.put(key.substring(4), new float[]{Float.parseFloat(xy[0]), Float.parseFloat(xy[1])});
               } catch (RuntimeException var7) {
               }
            }
         }

         for (String f : p.getProperty("folded", "").split(";")) {
            if (!f.isBlank()) {
               FOLDED.add(f);
            }
         }
      } catch (Exception var9) {
         System.out.println("[Nexon Client] Could not load menu.properties: " + var9.getMessage());
      }
   }

   public static void save() {
      try {
         Properties p = new Properties();
         p.setProperty("classic", String.valueOf(classic));
         p.setProperty("chosen", String.valueOf(chosen));
         p.setProperty("layout", String.valueOf(2));

         for (Entry<String, float[]> e : POS.entrySet()) {
            p.setProperty("pos." + e.getKey(), Math.round(e.getValue()[0]) + "," + Math.round(e.getValue()[1]));
         }

         p.setProperty("folded", String.join(";", FOLDED));
         Files.createDirectories(FILE.getParent());

         try (OutputStream out = Files.newOutputStream(FILE)) {
            p.store(out, "Nexon Client menu style");
         }
      } catch (Exception var6) {
         System.out.println("[Nexon Client] Could not save menu.properties: " + var6.getMessage());
      }
   }
}
