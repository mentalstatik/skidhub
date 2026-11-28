package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import java.util.Iterator;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.StringSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.text.Text;

public class StatsChanger extends Module {
   private static final String[] ICONS;
   private final SettingGroup sgGeneral;
   private final Setting<String> title;
   private final Setting<String> money;
   private final Setting<String> shards;
   private final Setting<String> kills;
   private final Setting<String> deaths;
   private final Setting<String> playtime;
   private final Setting<String>[] vals;
   private final String[] real;
   private Text origTitle;

   public StatsChanger() {
      super(LarpAddon.MISC, "stats-changer", "changes your stats client side on donut");
      SettingGroup var18 = this.settings.getDefaultGroup();
      this.sgGeneral = var18;
      Setting var21 = this.sgGeneral.add(new Builder().name("title").description("1").defaultValue("").build());
      this.title = var21;
      Setting var24 = this.sgGeneral.add(new Builder().name("money").description("2").defaultValue("").build());
      this.money = var24;
      Setting var27 = this.sgGeneral.add(new Builder().name("shards").description("3").defaultValue("").build());
      this.shards = var27;
      Setting var30 = this.sgGeneral.add(new Builder().name("kills").description("4").defaultValue("").build());
      this.kills = var30;
      Setting var33 = this.sgGeneral.add(new Builder().name("deaths").description("5").defaultValue("").build());
      this.deaths = var33;
      Setting var36 = this.sgGeneral.add(new Builder().name("playtime").description("6").defaultValue("").build());
      this.playtime = var36;
      Setting[] var38 = new Setting[]{this.money, this.shards, this.kills, this.deaths, this.playtime};
      this.vals = var38;
      String[] var41 = new String[ICONS.length];
      this.real = var41;
   }

   public String replace(String var1) {
      if (!this.isActive()) {
         return var1;
      } else {
         for (int var7 = 0; var7 < ICONS.length; var7++) {
            String var16 = this.vals[var7].get();
            if (!var16.isEmpty() && this.real[var7] != null && !this.real[var7].isEmpty()) {
               var1 = var1.replace(this.real[var7], var16.replace('&', '\u00a7'));
            }
         }

         return var1;
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.world != null) {
         Scoreboard var21 = this.mc.world.getScoreboard();
         ScoreboardObjective var23 = var21.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var23 == null) {
            return;
         }

         if (!this.title.get().isEmpty()) {
            if (this.origTitle == null) {
               Text var65 = var23.getDisplayName();
               this.origTitle = var65;
            }

            var23.setDisplayName(Text.literal(this.title.get().replace('&', '\u00a7')));
         }

         Iterator var36 = var21.getScoreboardEntries(var23).iterator();

         while (var36.hasNext()) {
            String var74 = ((ScoreboardEntry)var36.next()).owner();
            Team var43 = var21.getScoreHolderTeam(var74);
            if (var43 != null) {
               String var47 = var43.getPrefix().getString();
               int var49 = var47.indexOf(32);
               if (var49 >= 0) {
                  String var52 = var47.substring(0, var49);
                  String var55 = var47.substring(var49 + 1).trim();
                  if (!var55.isEmpty()) {
                     for (int var15 = 0; var15 < ICONS.length; var15++) {
                        if (var52.contains(ICONS[var15])) {
                           this.real[var15] = var55;
                           break;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onActivate() {
      for (int var4 = 0; var4 < this.real.length; var4++) {
         this.real[var4] = null;
      }

      this.origTitle = null;
   }

   @Override
   public void onDeactivate() {
      if (this.mc.world != null && this.origTitle != null) {
         ScoreboardObjective var12 = this.mc.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         if (var12 != null) {
            var12.setDisplayName(this.origTitle);
         }
      }

      this.origTitle = null;
   }

   static {
      String[] var22 = new String[]{"$", "\u2605", "\ud83d\udde1", "\u2620", "\u231a"};
      ICONS = var22;
   }
}
