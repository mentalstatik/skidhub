package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;

public class NameProtectModule extends Module {
   public final StringSetting ownName = this.addSetting(new StringSetting("Your name", "Name shown instead of yours", "You"));
   public final BooleanSetting others = this.addSetting(new BooleanSetting("Hide other players", true));
   public final ModeSetting othersStyle = this.addSetting(new ModeSetting("Others shown as", new String[]{"Numbered", "Custom name", "Hidden"}, "Numbered"));
   public final StringSetting othersName = this.addSetting(new StringSetting("Others' name", "Name shown for other players", "Player"));
   private static NameProtectModule instance;
   private static volatile List<String[]> targets = List.of();
   private static long lastRefresh;
   private static final Map<String, Integer> NUMBERS = new HashMap<>();

   public NameProtectModule() {
      super("Name Protect", "MISC", "Hides your name and other players' names everywhere on your screen.");
      this.othersStyle.visibleWhen(this.others::get);
      this.othersName.visibleWhen(() -> this.others.get() && !this.othersStyle.is("Hidden"));
      instance = this;
   }

   public static String filter(String text) {
      NameProtectModule m = instance;
      if (m != null && text != null && text.length() >= 3 && m.isEnabled()) {
         long now = System.currentTimeMillis();
         if (now - lastRefresh > 1000L) {
            lastRefresh = now;
            m.refresh();
         }

         String out = text;

         for (String[] t : targets) {
            if (out.contains(t[0])) {
               out = replaceWord(out, t[0], t[1]);
            }
         }

         return out;
      } else {
         return text;
      }
   }

   private void refresh() {
      MinecraftClient mc = MinecraftClient.getInstance();
      List<String[]> list = new ArrayList<>();
      String self = mc.getSession() != null ? mc.getSession().getUsername() : null;
      if (self != null && !self.isEmpty()) {
         list.add(new String[]{self, this.ownName.get().isBlank() ? "You" : this.ownName.get()});
      }

      if (this.others.get() && mc.getNetworkHandler() != null) {
         for (PlayerListEntry entry : mc.getNetworkHandler().getPlayerList()) {
            if (entry.getProfile() != null) {
               String name = entry.getProfile().name();
               if (name != null && name.length() >= 3 && !name.equals(self)) {
                  list.add(new String[]{name, this.otherName(name)});
               }
            }
         }
      }

      list.sort((a, b) -> b[0].length() - a[0].length());
      targets = list;
   }

   private String otherName(String real) {
      String base = this.othersName.get().isBlank() ? "Player" : this.othersName.get();
      String var3 = this.othersStyle.get();

      return switch (var3) {
         case "Hidden" -> "???";
         case "Custom name" -> base;
         default -> base + " " + NUMBERS.computeIfAbsent(real, k -> NUMBERS.size() + 1);
      };
   }

   private static String replaceWord(String text, String name, String with) {
      StringBuilder sb = null;
      int from = 0;

      int i;
      while ((i = text.indexOf(name, from)) >= 0) {
         int end = i + name.length();
         boolean startOk = i == 0 || !isNameChar(text.charAt(i - 1));
         boolean endOk = end >= text.length() || !isNameChar(text.charAt(end));
         if (startOk && endOk) {
            if (sb == null) {
               sb = new StringBuilder(text.length());
            }

            sb.append(text, from, i).append(with);
         } else {
            if (sb == null) {
               sb = new StringBuilder(text.length());
            }

            sb.append(text, from, end);
         }

         from = end;
      }

      if (sb == null) {
         return text;
      } else {
         sb.append(text, from, text.length());
         return sb.toString();
      }
   }

   private static boolean isNameChar(char c) {
      return Character.isLetterOrDigit(c) || c == '_';
   }

   @Override
   protected void onDisable() {
      targets = List.of();
      NUMBERS.clear();
   }
}
