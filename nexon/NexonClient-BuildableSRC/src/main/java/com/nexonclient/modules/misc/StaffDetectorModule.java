package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class StaffDetectorModule extends Module {
   private final BooleanSetting leaves;
   private final BooleanSetting onJoinServer;
   public final ModeSetting detectBy = this.addSetting(new ModeSetting("Detect By", new String[]{"Names + Rank", "Names", "Rank", "Symbol"}, "Names + Rank"));
   public final StringSetting staffNames = this.addSetting(new StringSetting("Staff Names", "Comma separated usernames", ""));
   public final StringSetting rankKeywords = this.addSetting(
      new StringSetting("Rank Keywords", "Words in a tab name that mean staff", "mod,admin,owner,helper,staff,dev")
   );
   public final StringSetting starSymbols = this.addSetting(new StringSetting("Symbols", "Symbols in a tab name that mean staff", ""));
   public final BooleanSetting showRank = this.addSetting(new BooleanSetting("Show Rank", true));
   public final BooleanSetting usePreset = this.addSetting(new BooleanSetting("Built-in staff list", true));
   public static final Map<String, String> PRESET = new LinkedHashMap<>();
   private static StaffDetectorModule instance;

   private static void preset(String rank, String... names) {
      for (String n : names) {
         PRESET.put(n.toLowerCase(Locale.ROOT), rank);
      }
   }

   public StaffDetectorModule() {
      super("Staff Detector", "DONUT", "Notifies you when staff join. Also decides who the Staff HUD lists.");
      this.leaves = this.addSetting(new BooleanSetting("Notify when they leave", true));
      this.onJoinServer = this.addSetting(new BooleanSetting("Show staff already online", true));
      instance = this;
   }

   public static StaffDetectorModule get() {
      return instance;
   }

   public static void init() {
   }

   static void onChange(List<String> joined, List<String> left, boolean firstScan) {
      if (instance != null && instance.isEnabled()) {
         if (!firstScan) {
            for (String name : joined) {
               String rank = StaffTracker.online().getOrDefault(name, "");
               Notifications.push(name + " joined", rank.isEmpty() ? "Staff" : rank, Icons.Type.SHIELD, -38037, 6000L);
            }

            if (instance.leaves.get()) {
               for (String name : left) {
                  Notifications.push(name + " left", "Staff", Icons.Type.SHIELD, -10300533, 4000L);
               }
            }
         } else if (instance.onJoinServer.get() && !joined.isEmpty()) {
            String names = String.join(", ", joined.subList(0, Math.min(3, joined.size()))) + (joined.size() > 3 ? " +" + (joined.size() - 3) : "");
            Notifications.push(joined.size() + " staff online", names, Icons.Type.SHIELD, -19641, 6000L);
         }
      }
   }

   static {
      preset("", "Dough4", "FallerFly");
      preset("Sr Helper", "Evxn", "Ryuui_", "Shyalyy", "OGsummer", "ItsDefRealMe", "LzouZMp5");
      preset("Mod", "Munkerlich", "Chaon");
      preset("Sr Mod", "Showered", "PastaGamer08", "Bautiegar", "BloodSplulse");
      preset("Admin", "GsMusie", "Frwost", "FluffyMaster07");
      preset("Sr Admin", "W1zox_", "ItsZDeath");
      preset("Team", "ArchivePedro", "Evify", "Noah", "Zababi", "Nathan", "Owen1212055");
   }
}
