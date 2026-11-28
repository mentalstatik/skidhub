package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.StringSetting;
import com.nexonclient.util.FakeNumbers;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.ScoreboardCriterion.RenderType;
import net.minecraft.scoreboard.number.BlankNumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public class FakeScoreboardModule extends Module {
   private static final String OBJECTIVE_NAME = "nexon_fake_sb";
   private static final String TEAM_PREFIX = "nexon_fake_";
   private static final Pattern BALANCE = Pattern.compile("(?i)^\\s*you have\\s*\\$\\s*[\\d,]+(?:\\.\\d+)?\\s*$");
   private static final Pattern INCOMING_PAY = Pattern.compile("(?i)^\\s*(\\S+)\\s+paid you\\s*\\$\\s*([\\d,.]+[kmbt]?)\\s*$");
   private static final String[] ICONS = new String[]{"$", "★", "\ud83d\udde1", "☠", "⌚"};
   private static final int[] ICON_COLORS = new int[]{64512, 10683385, 16515072, 16348675, 16573184};
   private static FakeScoreboardModule instance;
   public final StringSetting title = this.addSetting(new StringSetting("Title", "The heading at the top.", "Fake Client"));
   public final StringSetting money = this.addSetting(new StringSetting("Balance", "Shorthand like 1.5M or 1T.", "1T"));
   public final StringSetting shards = this.addSetting(new StringSetting("Shards", "1T"));
   public final StringSetting kills = this.addSetting(new StringSetting("Kills", "1T"));
   public final StringSetting deaths = this.addSetting(new StringSetting("Deaths", "1T"));
   public final StringSetting playtime = this.addSetting(new StringSetting("Playtime", "1T"));
   public final BooleanSetting rewriteBalance = this.addSetting(
      new BooleanSetting("Rewrite balance", "Makes the server's \"You have $...\" line agree with the sidebar.", true)
   );
   private final List<String> teamNames = new ArrayList<>();
   private final Random rng = new Random();
   private double exact = -1.0;
   private String exactFor = "";
   private ScoreboardObjective customObjective;
   private ScoreboardObjective originalObjective;
   private boolean savedOriginal;
   private boolean pendingApply;
   private String applied = "";

   public FakeScoreboardModule() {
      super("Fake Scoreboard", "MISC", "Your own sidebar scoreboard. Only you see it.");
      instance = this;
   }

   public static FakeScoreboardModule active() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public static FakeScoreboardModule getActive() {
      return active();
   }

   @Override
   protected void onEnable() {
      this.applied = "";
      this.pendingApply = true;
      this.tryApply();
   }

   @Override
   protected void onDisable() {
      this.restore();
      this.pendingApply = false;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world == null || mc.player == null) {
         this.savedOriginal = false;
         this.customObjective = null;
         this.teamNames.clear();
         this.pendingApply = true;
      } else if (this.pendingApply) {
         this.tryApply();
      } else {
         this.apply();
      }
   }

   private double exact() {
      String shown = this.money.get() == null ? "" : this.money.get();
      if (this.exact < 0.0 || !shown.equals(this.exactFor)) {
         this.exact = this.randomized(shown);
         this.exactFor = shown;
      }

      return this.exact;
   }

   public String exactMoney() {
      double v = this.exact();
      return v == Math.floor(v) ? String.format(Locale.US, "%,d", (long)v) : String.format(Locale.US, "%,.2f", v);
   }

   private double randomized(String shorthand) {
      Double base = FakeNumbers.parseAmount(shorthand);
      if (base != null && !(base < 0.0)) {
         double grit = Math.max(1.0, FakeNumbers.displayStep(base) / 1000.0);
         return base + Math.floor(this.rng.nextDouble() * grit * 0.45);
      } else {
         return 0.0;
      }
   }

   public void subtractMoney(double amount) {
      this.addMoney(-amount);
   }

   public void addMoney(double amount) {
      this.exact = Math.max(0.0, this.exact() + amount);
      this.exactFor = FakeNumbers.formatAmount(this.exact);
      this.money.setValue(this.exactFor);
      this.refreshNow();
   }

   public void refreshNow() {
      this.applied = "";
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.isEnabled() && mc.world != null && mc.player != null) {
         this.apply();
      }
   }

   public static Text rewriteBalance(Text message) {
      FakeScoreboardModule sb = active();
      return (Text)(sb != null && sb.rewriteBalance.get() && message != null && BALANCE.matcher(message.getString()).matches()
         ? Text.literal("You have ")
            .styled(s -> s.withColor(16777215))
            .append(Text.literal("$").styled(s -> s.withColor(5635925)))
            .append(Text.literal(" " + sb.exactMoney()).styled(s -> s.withColor(16777215)))
         : message);
   }

   public static void observeIncomingPayment(Text message) {
      FakeScoreboardModule sb = active();
      if (sb != null && message != null) {
         Matcher m = INCOMING_PAY.matcher(message.getString().trim());
         if (m.matches()) {
            Double amount = FakeNumbers.parseAmount(m.group(2));
            if (amount != null && amount > 0.0) {
               sb.addMoney(amount);
            }
         }
      }
   }

   private static String text(StringSetting s) {
      return s.get() == null ? "" : s.get();
   }

   private String signature() {
      return String.join("\u0001", text(this.title), text(this.money), text(this.shards), text(this.kills), text(this.deaths), text(this.playtime));
   }

   private void tryApply() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world != null && mc.player != null) {
         if (!this.savedOriginal) {
            this.originalObjective = mc.world.getScoreboard().getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            this.savedOriginal = true;
         }

         this.apply();
         this.pendingApply = false;
      }
   }

   private void apply() {
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world != null) {
         Scoreboard scoreboard = world.getScoreboard();
         String want = this.signature();
         boolean ours = this.customObjective != null && scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR) == this.customObjective;
         if (!ours || !want.equals(this.applied)) {
            this.applied = want;
            this.cleanupTeams(scoreboard);
            if (this.customObjective != null) {
               try {
                  scoreboard.removeObjective(this.customObjective);
               } catch (Exception var13) {
               }
            }

            this.customObjective = scoreboard.addObjective(
               "nexon_fake_sb", ScoreboardCriterion.DUMMY, colored(text(this.title), 16777215), RenderType.INTEGER, false, BlankNumberFormat.INSTANCE
            );
            scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.customObjective);
            List<MutableText> lines = this.lines();

            for (int i = 0; i < lines.size(); i++) {
               String teamName = "nexon_fake_" + i;
               this.teamNames.add(teamName);
               Team existing = scoreboard.getTeam(teamName);
               if (existing != null) {
                  scoreboard.removeTeam(existing);
               }

               Team team = scoreboard.addTeam(teamName);
               team.setPrefix(lines.get(i));
               String holderName = "§" + Integer.toHexString(i);
               ScoreHolder holder = ScoreHolder.fromName(holderName);
               scoreboard.removeScore(holder, this.customObjective);
               ScoreAccess score = scoreboard.getOrCreateScore(holder, this.customObjective);
               score.setScore(lines.size() - i);
               scoreboard.addScoreHolderToTeam(holderName, team);
            }
         }
      }
   }

   private void restore() {
      ClientWorld world = MinecraftClient.getInstance().world;
      if (world == null) {
         this.savedOriginal = false;
         this.customObjective = null;
         this.teamNames.clear();
      } else {
         try {
            Scoreboard scoreboard = world.getScoreboard();
            this.cleanupTeams(scoreboard);
            if (this.customObjective != null) {
               try {
                  scoreboard.removeObjective(this.customObjective);
               } catch (Exception var5) {
               }

               this.customObjective = null;
            }

            try {
               scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.originalObjective);
            } catch (Exception var4) {
               scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
            }
         } catch (Exception var6) {
         }

         this.originalObjective = null;
         this.savedOriginal = false;
      }
   }

   private void cleanupTeams(Scoreboard scoreboard) {
      for (String name : this.teamNames) {
         try {
            Team team = scoreboard.getTeam(name);
            if (team != null) {
               scoreboard.removeTeam(team);
            }
         } catch (Exception var5) {
         }
      }

      this.teamNames.clear();
   }

   private List<MutableText> lines() {
      String[] values = new String[]{text(this.money).toUpperCase(Locale.ROOT), text(this.shards), text(this.kills), text(this.deaths), text(this.playtime)};
      List<MutableText> list = new ArrayList<>();

      for (int i = 0; i < ICONS.length; i++) {
         list.add(colored(ICONS[i], ICON_COLORS[i]).append(colored(" " + values[i], 16777215)));
      }

      return list;
   }

   private static MutableText colored(String s, int rgb) {
      return Text.literal(s).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(rgb)));
   }
}
