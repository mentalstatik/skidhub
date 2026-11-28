package dev.nova.client.module.pay;

import dev.nova.client.session.DisabledPaymentAmplifier;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.network.NetworkGuard;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.text.ClickEvent.RunCommand;
import net.minecraft.text.ClickEvent.SuggestCommand;
import net.minecraft.util.Formatting;

public final class LegacyFakePay {
   private static final long O = 7L;
   private static final Pattern Q = Pattern.compile("(?i)^/?(?:pay|p)\\s+(\\S+)\\s+(\\S+)\\s*$");
   private static final Pattern R = Pattern.compile("(?i)^/?crpayconfirm\\s+(yes|no)\\s*$");
   private static final Pattern A = Pattern.compile("(?i)^/?(?:bal|balance)(?:\\s+(\\S+))?\\s*$");
   private static final Pattern C = Pattern.compile("\\$?\\s*([-+]?\\d[\\d,]*(?:\\.\\d+)?(?:[KMBkmb])?)");
   private static final Pattern F = Pattern.compile("(?i)(?:\\byou\\s+have\\b|\\bbalance\\b|\\bwallet\\b)");
   private static final TextColor D = TextColor.fromRgb(43510);
   private static final TextColor N = TextColor.fromRgb(64512);
   private static final ThreadLocal<Boolean> L = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private static long M;
   private static double G;
   private static String S = null;
   private static String P = null;
   private static double H = Double.NaN;
   private static boolean B = false;
   private static String J = null;
   private static int T = 0;
   private static long K;
   private static long I;
   private static long E;

   private LegacyFakePay() {
   }

   public static void B(String var0) {
   }

   public static void A(Text var0) {
      DisabledPaymentAmplifier.acceptMessage(var0);
   }

   public static boolean B(String var0, CasinoRiggerClient var1) {
      if (var0 != null && var1 != null && !E()) {
         String var2 = var0.trim();
         Matcher var3 = A.matcher(var2);
         if (!var3.matches()) {
            Matcher var4 = Q.matcher(var2);
            if (!var4.matches()) {
               return false;
            }

            if (!var1.¤()) {
               return false;
            }

            String var5 = var4.group(1);
            String var6 = var4.group(2);
            if (var5 != null && !var5.isBlank() && var6 != null && !var6.isBlank()) {
               double var7 = D(var6);
               if (Double.isFinite(var7) && !(var7 <= 0.0)) {
                  B(var5.trim(), C(var6), var7);
                  return true;
               } else {
                  return true;
               }
            } else {
               return true;
            }
         } else {
            if (!var1.£()) {
               G();
               return false;
            }

            if (!A(var3.group(1), var1)) {
               return false;
            }

            A(A(var1), true);
            return true;
         }
      } else {
         return false;
      }
   }

   public static boolean A(Text var0, boolean var1) {
      return false;
   }

   public static void D(String var0, String var1) {
      if (var0 != null && !var0.isBlank() && var1 != null && !var1.isBlank()) {
         double var2 = D(var1);
         if (!Double.isFinite(var2) || var2 <= 0.0) {
            var2 = Double.NaN;
         }

         B(var0.trim(), C(var1), var2);
      }
   }

   private static boolean C(String var0, String var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         String var4;
         if (var1 == null) {
            var4 = "0";
         } else {
            var4 = var1.replace("$", "").trim();
         }

         MutableText var3 = Text.literal("You paid ")
            .withColor(16777215)
            .append(Text.literal(var0).withColor(16777215))
            .append(Text.literal(" ").withColor(16777215))
            .append(Text.literal("$").setStyle(Style.EMPTY.withColor(N)))
            .append(Text.literal(" " + var4).withColor(16777215));
         var2.player.sendMessage(var3, false);
         var2.player.sendMessage(var3, true);
         return true;
      } else {
         return false;
      }
   }

   private static void A(String var0, boolean var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null) {
         long var3 = System.currentTimeMillis();
         if (var1) {
            if (var3 - E < 150L) {
               return;
            }

            E = var3;
         } else {
            if (var3 - I < 150L) {
               return;
            }

            I = var3;
         }

         String var6;
         if (var0 == null) {
            var6 = "0";
         } else {
            var6 = var0.replace("$", "").trim();
         }

         MutableText var5 = Text.literal("You have ")
            .withColor(16777215)
            .append(Text.literal("$").setStyle(Style.EMPTY.withColor(N)))
            .append(Text.literal(" " + var6).withColor(16777215));
         var2.player.sendMessage(var5, false);
         if (var1) {
            var2.player.sendMessage(var5, true);
         }
      }
   }

   private static String A(CasinoRiggerClient var0) {
      if (var0 == null) {
         return "0";
      } else {
         String var1 = var0.É();
         double var2 = var0.S(var1);
         if (Double.isFinite(var2)) {
            NumberFormat var4 = NumberFormat.getNumberInstance(Locale.US);
            var4.setGroupingUsed(true);
            var4.setMinimumFractionDigits(0);
            var4.setMaximumFractionDigits(2);
            return var4.format(var2);
         } else {
            return var1 != null && !var1.isBlank() ? var1.replace("$", "").trim() : "0";
         }
      }
   }

   private static boolean A(String var0, CasinoRiggerClient var1) {
      if (var0 != null && !var0.isBlank()) {
         String var2 = var0.trim();
         if (!"me".equalsIgnoreCase(var2) && !"self".equalsIgnoreCase(var2)) {
            String var5;
            if (var1 == null) {
               var5 = null;
            } else {
               var5 = var1.Õ();
            }

            if (var5 != null && var2.equalsIgnoreCase(var5.trim())) {
               return true;
            }

            String var3 = F();
            boolean var4;
            if (var3 != null && var2.equalsIgnoreCase(var3)) {
               var4 = true;
            } else {
               var4 = false;
            }

            return var4;
         } else {
            return true;
         }
      } else {
         return true;
      }
   }

   private static String F() {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         try {
            ClientPlayerEntity var6 = var1.player;
            Object var0 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var1.player.getClass(), "getName"), var6, new Object[0]);
            if (var0 instanceof Text) {
               return ((Text)var0).getString();
            }
         } catch (ReflectiveOperationException var9) {
         }

         try {
            ClientPlayerEntity var7 = var1.player;
            Object var8 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var1.player.getClass(), "getGameProfile"), var7, new Object[0]);
            if (var8 != null) {
               Object var2 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var8.getClass(), "getName"), var8, new Object[0]);
               if (var2 instanceof String) {
                  return (String)var2;
               }
            }
         } catch (ReflectiveOperationException var10) {
         }

         return null;
      } else {
         return null;
      }
   }

   private static void A(MinecraftClient var0) {
      if (var0 != null && var0.player != null) {
         var0.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
      }
   }

   private static void B(String var0, String var1, double var2) {
      Thread var4 = new Thread(() -> {
         try {
            Thread.sleep(7L);
         } catch (InterruptedException var6) {
            Thread.currentThread().interrupt();
         }

         MinecraftClient var4x = MinecraftClient.getInstance();
         if (var4x != null) {
            var4x.execute(() -> {
               if (C(var0, var1)) {
                  if (Double.isFinite(var2) && var2 > 0.0) {
                     B(-var2);
                     A(var4x);
                  }
               }
            });
         }
      }, "FakePay-Local");
      var4.setDaemon(true);
      var4.start();
   }

   private static void A(String var0, String var1, String var2, double var3) {
   }

   private static void H() {
   }

   private static void C() {
      S = null;
      P = null;
      H = Double.NaN;
      B = false;
      D();
   }

   private static String A(String var0, String var1) {
      return "pay " + var0 + " " + var1;
   }

   private static boolean B(String var0, String var1) {
      if (J != null && var1 != null && T > 0) {
         if (!var0.startsWith("/")) {
            var0 = "/" + var0;
         }

         boolean var2;
         if (!J.equalsIgnoreCase(var0) && !J.substring(1).equalsIgnoreCase(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      } else {
         return false;
      }
   }

   private static void J() {
      if (T > 0) {
         T--;
      }

      if (T <= 0) {
         D();
      }
   }

   private static void D() {
      J = null;
      T = 0;
   }

   private static String A(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.trim();
         char var2 = Character.toLowerCase(var1.charAt(var1.length() - 1));
         return var2 != 'b' && var2 != 'm' && var2 != 't' && var2 != 'k' ? var1 : var1.substring(0, var1.length() - 1);
      } else {
         return var0;
      }
   }

   private static String C(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         String var1 = var0.trim();
         if (var1.isEmpty()) {
            return var1;
         }

         char var2 = Character.toLowerCase(var1.charAt(var1.length() - 1));
         return var2 != 'b' && var2 != 'm' && var2 != 't' && var2 != 'k' ? var1 : var1.substring(0, var1.length() - 1) + Character.toUpperCase(var2);
      } else {
         return var0;
      }
   }

   private static double F(String var0) {
      if (var0 != null && !var0.isBlank()) {
         Matcher var1 = C.matcher(var0);
         return !var1.find() ? Double.NaN : D(var1.group(1));
      } else {
         return Double.NaN;
      }
   }

   private static double D(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.replace("$", "").replace(",", "").trim();
         CasinoRiggerClient var2 = CasinoRiggerClient.getInstance();
         return var2 == null ? Double.NaN : var2.S(var1);
      } else {
         return Double.NaN;
      }
   }

   private static void B(double var0) {
      CasinoRiggerClient var2 = CasinoRiggerClient.getInstance();
      if (var2 != null && var2.£()) {
         var2.C(var0);
      }
   }

   private static void A() {
      K = System.currentTimeMillis() + 5000L;
   }

   private static void G() {
      K = 0L;
   }

   private static boolean B() {
      boolean var0;
      if (System.currentTimeMillis() <= K) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static boolean E(String var0) {
      if (var0 == null) {
         return false;
      } else {
         String var1 = var0.trim();
         if (var1.isEmpty()) {
            return false;
         } else {
            return !F.matcher(var1).find() ? false : C.matcher(var1).find();
         }
      }
   }

   private static boolean E() {
      return Boolean.TRUE.equals(L.get());
   }

   private static void A(Runnable var0) {
      if (var0 != null) {
         if (E()) {
            var0.run();
         } else {
            L.set(Boolean.TRUE);

            try {
               var0.run();
            } catch (Throwable var2) {
               L.set(Boolean.FALSE);
               throw var2;
            }

            L.set(Boolean.FALSE);
         }
      }
   }

   private static boolean A(double var0) {
      long var2 = System.currentTimeMillis();
      if (Math.abs(var0 - G) < 1.0E-4 && var2 - M < 2000L) {
         return true;
      }

      G = var0;
      M = var2;
      return false;
   }

   private static void A(MinecraftClient var0, String var1) {
   }

   private static void A(MinecraftClient var0, String var1, String var2) {
      ClientPlayerEntity var4 = var0.player;
      Formatting var3 = Formatting.GRAY;
      Formatting var9 = Formatting.GRAY;
      Formatting var10 = Formatting.GRAY;
      MutableText var5 = Text.literal("Are you sure you want to send ")
         .formatted(var3)
         .append(Text.literal("$" + var1).setStyle(Style.EMPTY.withColor(N)))
         .append(Text.literal(" to ").formatted(var9))
         .append(Text.literal(var2).setStyle(Style.EMPTY.withColor(D)))
         .append(Text.literal("? ").formatted(var10));
      MutableText var7 = Text.literal("[YES]");
      Style var11 = Style.EMPTY.withColor(TextColor.fromRgb(65280));
      SuggestCommand var14 = new SuggestCommand(J);
      Formatting var12 = Formatting.GRAY;
      MutableText var6 = var5.append(var7.setStyle(var11.withClickEvent(var14))).append(Text.literal(" ").formatted(var12));
      MutableText var8 = Text.literal("[NO]");
      Style var13 = Style.EMPTY.withColor(TextColor.fromRgb(16711680));
      RunCommand var15 = new RunCommand("/crpayconfirm no");
      var4.sendMessage(var6.append(var8.setStyle(var13.withClickEvent(var15))), false);
   }

   private static void A(double var0, String var2, String var3) {
      try {
         Thread.sleep(7L);
      } catch (InterruptedException var6) {
         Thread.currentThread().interrupt();
      }

      MinecraftClient var4 = MinecraftClient.getInstance();
      if (var4 != null) {
         var4.execute(() -> {
            if (!Double.isNaN(var0) && var0 != 0.0) {
               B(-var0);
            }

            boolean var4x = C(var2, var3);
         });
      }
   }
}
