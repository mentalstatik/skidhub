package com.nexonclient.modules.misc;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.render.StaffHudModule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class StaffTracker {
   private static final Map<String, String> ONLINE = new LinkedHashMap<>();
   private static final String[] BUILT_IN = new String[]{
      "owner", "coowner", "admin", "administrator", "manager", "mod", "moderator", "helper", "dev", "developer", "staff", "founder"
   };
   private static final Set<Integer> learned = new HashSet<>();
   private static boolean primed;
   private static int ticks;

   public static void init() {
      ClientTickEvents.END_CLIENT_TICK.register(StaffTracker::tick);
   }

   public static Map<String, String> online() {
      return ONLINE;
   }

   public static boolean showRanks() {
      return false;
   }

   private static boolean anyUser() {
      return StaffDetectorModule.get() != null && StaffDetectorModule.get().isEnabled() || StaffHudModule.get() != null && StaffHudModule.get().isEnabled();
   }

   private static void tick(MinecraftClient mc) {
      StaffDetectorModule settings = StaffDetectorModule.get();
      if (settings != null && mc.player != null && mc.getNetworkHandler() != null && anyUser()) {
         if (++ticks % 10 == 0 || !primed) {
            List<String> names = new ArrayList<>();
            List<String> decor = new ArrayList<>();

            for (PlayerListEntry entry : mc.getNetworkHandler().getPlayerList()) {
               if (entry.getProfile() != null) {
                  String name = entry.getProfile().name();
                  names.add(name);
                  decor.add(decoration(entry, name));
               }
            }

            learnIcons(settings, names, decor);
            Set<Integer> icons = new HashSet<>(learned);

            for (String sym : settings.starSymbols.get().split("[,\\s]+")) {
               if (!sym.isBlank()) {
                  icons.add(sym.codePointAt(0));
               }
            }

            Map<String, String> now = new LinkedHashMap<>();

            for (int i = 0; i < names.size(); i++) {
               if (isStaff(settings, names.get(i), decor.get(i), icons)) {
                  now.put(names.get(i), "");
               }
            }

            List<String> joined = new ArrayList<>();
            List<String> left = new ArrayList<>();

            for (String n : now.keySet()) {
               if (!ONLINE.containsKey(n)) {
                  joined.add(n);
               }
            }

            for (String nx : ONLINE.keySet()) {
               if (!now.containsKey(nx)) {
                  left.add(nx);
               }
            }

            ONLINE.clear();
            ONLINE.putAll(now);
            if (!joined.isEmpty() || !left.isEmpty()) {
               StaffDetectorModule.onChange(joined, left, !primed);
            }

            primed = true;
         }
      } else {
         if (!ONLINE.isEmpty()) {
            ONLINE.clear();
         }

         primed = false;
      }
   }

   private static String decoration(PlayerListEntry entry, String name) {
      StringBuilder all = new StringBuilder();
      if (entry.getDisplayName() != null) {
         all.append(entry.getDisplayName().getString()).append(' ');
      }

      Team team = entry.getScoreboardTeam();
      if (team != null) {
         all.append(Team.decorateName(team, Text.literal(name)).getString());
      }

      String plain = Formatting.strip(all.toString());
      if (plain == null) {
         plain = all.toString();
      }

      return plain.replaceAll("(?i)" + Pattern.quote(name), " ");
   }

   private static boolean isStaff(StaffDetectorModule d, String name, String decoration, Set<Integer> icons) {
      if (knownStaff(d, name)) {
         return true;
      } else {
         String mode = d.detectBy.get();
         if (!mode.equals("Names") && hasRankWord(d, decoration)) {
            return true;
         } else {
            if (!mode.equals("Names")) {
               for (int cp : decoration.codePoints().toArray()) {
                  if (icons.contains(cp)) {
                     return true;
                  }
               }
            }

            return false;
         }
      }
   }

   private static boolean knownStaff(StaffDetectorModule d, String name) {
      if (d.usePreset.get() && StaffDetectorModule.PRESET.containsKey(name.toLowerCase(Locale.ROOT))) {
         return true;
      } else {
         for (String n : d.staffNames.get().split("[,\\n]")) {
            if (!n.isBlank() && name.equalsIgnoreCase(n.trim())) {
               return true;
            }
         }

         return false;
      }
   }

   private static boolean hasRankWord(StaffDetectorModule d, String decoration) {
      Set<String> keys = new HashSet<>();

      for (String k : BUILT_IN) {
         keys.add(k);
      }

      for (String k : d.rankKeywords.get().split(",")) {
         String key = k.trim().toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9]", "");
         if (!key.isEmpty()) {
            keys.add(key);
         }
      }

      String flat = decoration.toLowerCase(Locale.ROOT).replace("-", "").replace(".", "");

      for (String word : flat.split("[^a-z0-9]+")) {
         if (!word.isEmpty()) {
            for (String key : keys) {
               if (word.equals(key) || word.endsWith(key) && word.length() - key.length() <= 4) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   private static void learnIcons(StaffDetectorModule d, List<String> names, List<String> decor) {
      Map<Integer, Integer> count = new HashMap<>();

      for (String s : decor) {
         for (int cp : s.codePoints().distinct().toArray()) {
            if (isIcon(cp)) {
               count.merge(cp, 1, Integer::sum);
            }
         }
      }

      int limit = Math.max(3, names.size() * 15 / 100);
      boolean added = false;

      for (int i = 0; i < names.size(); i++) {
         if (knownStaff(d, names.get(i))) {
            for (int cpx : decor.get(i).codePoints().distinct().toArray()) {
               if (isIcon(cpx) && count.getOrDefault(cpx, 0) <= limit && learned.add(cpx)) {
                  added = true;
               }
            }
         }
      }

      if (added) {
         StringBuilder s = new StringBuilder(d.starSymbols.get().trim());

         for (int cpxx : learned) {
            String sym = new String(Character.toChars(cpxx));
            if (!s.toString().contains(sym)) {
               s.append(s.length() == 0 ? "" : " ").append(sym);
            }
         }

         d.starSymbols.setValue(s.toString());
         if (NexonClient.moduleManager != null) {
            NexonClient.moduleManager.save();
         }
      }
   }

   private static boolean isIcon(int cp) {
      if ((cp < 57344 || cp > 63743) && cp < 983040) {
         int type = Character.getType(cp);
         return type == 28 || type == 25 && cp > 8192;
      } else {
         return true;
      }
   }
}
