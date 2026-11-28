package dev.nova.client.module.stats;

import dev.nova.client.config.NovaSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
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
import net.minecraft.text.Text;

public final class FakeScoreboard {
   private static final String B = "larp_fake_stats";
   private static final String J = "larp_fake_stats_";
   private static final long A = 250L;
   private static final String I = " ";
   private static final MinecraftClient O = MinecraftClient.getInstance();
   private static final List<String> H;
   private static Scoreboard L;
   private static ScoreboardObjective F;
   private static ScoreboardObjective D;
   private static long N;
   private static long G;
   private static long M;
   private static int C = 67;
   private static int K = 1;
   private static String E = "";

   private FakeScoreboard() {
   }

   public static void D() {
      if (NovaSettings.ê() && O.world != null && O.player != null) {
         Scoreboard var0 = O.world.getScoreboard();
         if (L != var0) {
            C();
            L = var0;
            F = var0.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            long var4 = System.currentTimeMillis();
            N = var4;
            M = var4;
            G = 0L;
            C = 50 + (int)(Math.random() * 50.0);
            byte var7;
            if (Math.random() < 0.5) {
               var7 = 1;
            } else {
               var7 = -1;
            }

            K = var7;
         }

         long var1 = System.currentTimeMillis();
         ScoreboardObjective var3 = var0.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
         boolean var6;
         if (D != null && var0.getNullableObjective("larp_fake_stats") != null) {
            var6 = false;
         } else {
            var6 = true;
         }

         if (!var6 && var3 == D && var1 - G < 250L) {
            var0.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, D);
         } else {
            A(var0);
            G = var1;
         }
      } else {
         C();
      }
   }

   private static void C() {
      if (L != null) {
         B(L);
         if (D != null) {
            try {
               L.removeObjective(D);
            } catch (RuntimeException var3) {
            }

            D = null;
         }

         try {
            L.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, F);
         } catch (RuntimeException var2) {
            L.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
         }

         L = null;
         F = null;
         G = 0L;
      }
   }

   private static void A(Scoreboard var0) {
      B(var0);
      if (D != null) {
         try {
            var0.removeObjective(D);
         } catch (RuntimeException var25) {
         }
      }

      ScoreboardObjective var2 = var0.getNullableObjective("larp_fake_stats");
      if (var2 != null) {
         try {
            var0.removeObjective(var2);
         } catch (RuntimeException var24) {
         }
      }

      RenderType var21 = RenderType.INTEGER;
      BlankNumberFormat var1 = BlankNumberFormat.INSTANCE;
      D = var0.addObjective("larp_fake_stats", ScoreboardCriterion.DUMMY, Text.literal(E() + " ").withColor(16777215), var21, false, var1);
      var0.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, D);
      List var22 = A();
      int var3 = 0;

      while (true) {
         int var15 = var22.size();
         if (var3 >= var15) {
            var0.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, D);
            return;
         }

         String var4 = "larp_fake_stats_" + var3;
         String var10 = Integer.toHexString(var3);
         String var5 = "§" + var10;
         List var11 = H;
         boolean var12 = var11.add(var4);
         Team var6 = var0.getTeam(var4);
         if (var6 != null) {
            var0.removeTeam(var6);
         }

         Team var23 = var0.addTeam(var4);
         Object var16 = var22.get(var3);
         var23.setPrefix((Text)var16);
         ScoreHolder var7 = ScoreHolder.fromName(var5);
         ScoreboardObjective var19 = D;
         var0.removeScore(var7, var19);
         ScoreboardObjective var20 = D;
         ScoreAccess var8 = var0.getOrCreateScore(var7, var20);
         int var17 = var22.size();
         int var18 = var17 - var3;
         var8.setScore(var18);
         boolean var13 = var0.addScoreHolderToTeam(var5, var23);
         var3++;
      }
   }

   private static List<MutableText> A() {
      ArrayList var0 = new ArrayList();
      if (NovaSettings.Ê()) {
         boolean var1 = var0.add(A("\ue100", 16777215, B(), 16777215));
      }

      if (NovaSettings.s()) {
         boolean var2 = var0.add(A("\ue101", 16777215, NovaSettings.getFakeStatsShards(), 16777215));
      }

      if (NovaSettings.I()) {
         boolean var3 = var0.add(A("\ue102", 16777215, NovaSettings.getFakeStatsKills(), 16777215));
      }

      if (NovaSettings.ó()) {
         boolean var4 = var0.add(A("\ue103", 16777215, NovaSettings.getFakeStatsDeaths(), 16777215));
      }

      if (NovaSettings.Ć()) {
         boolean var5 = var0.add(A("\ue104", 16777215, NovaSettings.getFakeStatsPlaytime(), 16777215));
      }

      return var0;
   }

   private static String B() {
      String var0 = NovaSettings.ģ();
      if (var0 != null) {
         var0 = var0.trim();
      }

      if (var0 != null && !var0.isBlank() && !A(var0)) {
         E = var0;
         return var0;
      }

      String var1 = NovaSettings.l();
      if (var1 != null) {
         var1 = var1.trim();
      }

      if (var1 != null && !var1.isBlank() && !A(var1)) {
         E = var1;
         return var1;
      }

      if (E.isBlank()) {
         if (var0 == null || var0.isBlank()) {
            var0 = "0";
         }
      } else {
         var0 = E;
      }

      return var0;
   }

   private static boolean A(String var0) {
      String var1 = var0.replace("$", "").replace(",", "").trim();
      boolean var2;
      if (!var1.equals("0") && !var1.equals("0.0") && !var1.equals("0.00")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static String E() {
      String var0 = F();
      if (var0 == null || var0.isBlank()) {
         return "vstab";
      } else {
         return "DonutSMP".equalsIgnoreCase(var0.replace(" ", "")) ? "Donut SMP" : var0;
      }
   }

   private static String F() {
      String var0 = NovaSettings.getFakeMediaCustomName();
      return NovaSettings.ø() && NovaSettings.isFakeMediaMasterEnabled() && NovaSettings.isFakeMediaUseCustomName() && var0 != null && !var0.isBlank()
         ? var0.trim()
         : NovaSettings.getFakeStatsName();
   }

   private static MutableText A(String var0, int var1, String var2, int var3) {
      return Text.empty().append(Text.literal(var0).withColor(var1)).append(Text.literal(" " + var2 + " ").withColor(var3));
   }

   private static void B(Scoreboard var0) {
      Iterator var1 = H.iterator();

      while (true) {
         boolean var3 = var1.hasNext();
         if (!var3) {
            H.clear();
            return;
         }

         Object var4 = var1.next();

         try {
            Team var2 = var0.getTeam((String)var4);
            if (var2 != null) {
               var0.removeTeam(var2);
            }
         } catch (RuntimeException var6) {
         }
      }
   }

   static {
      ArrayList var0 = new ArrayList();
      H = var0;
   }
}
