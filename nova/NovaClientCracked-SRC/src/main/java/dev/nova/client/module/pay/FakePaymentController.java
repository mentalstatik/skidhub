package dev.nova.client.module.pay;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.render.NovaHud;
import dev.nova.client.session.DisabledPaymentConcealment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class FakePaymentController {
   private static final Pattern S = Pattern.compile("(?i)^\\$?\\s*\\d[\\d,]*(?:\\.\\d+)?\\s*[kmbtq]?$");
   private static final Pattern D = Pattern.compile("(?i)\\$?\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?");
   private static final Pattern F = Pattern.compile("(?i)\\$\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?|\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]");
   private static final Pattern P = Pattern.compile(
      "(?i)\\b(?:paid|sent|gave)(?:\\s+you)?\\s+(\\$\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?|\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq])\\b"
   );
   private static final Pattern B = Pattern.compile(
      "(?i)\\byou\\s+(?:received|were paid)\\s+(\\$\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?|\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq])\\b"
   );
   private static final Pattern Q = Pattern.compile("(?i)\\byou\\s+(?:have\\s+)?paid\\s+([A-Za-z0-9_]{2,16})\\b");
   private static final Pattern C = Pattern.compile(
      "(?i)\\byou\\s+(?:have\\s+)?paid\\s+\\$?\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?\\s+(?:to\\s+)?([A-Za-z0-9_]{2,16})\\b"
   );
   private static final Pattern M = Pattern.compile(
      "(?i)\\byou\\s+(?:have\\s+)?sent\\s+\\$?\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?\\s+(?:to\\s+)?([A-Za-z0-9_]{2,16})\\b"
   );
   private static final Pattern K = Pattern.compile("(?i)\\byou\\s+(?:have\\s+)?sent\\s+([A-Za-z0-9_]{2,16})\\s+\\$?\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?\\b");
   private static final long R = 210L;
   private static final List<FakePaymentController.PendingPayment> O;
   private static String N;
   private static String E;
   private static long T;
   private static String A;
   private static long L;
   private static String I;
   private static long J;
   private static String H = "";
   private static long G;

   static {
      ArrayList var0 = new ArrayList();
      O = var0;
   }

   private FakePaymentController() {
   }

   public static boolean F(String var0) {
      if (DisabledPaymentConcealment.C()) {
         return true;
      } else {
         String var1 = var0.trim();
         if (!var1.toLowerCase(Locale.ROOT).startsWith("pay ")) {
            return true;
         } else {
            String[] var2 = Q(var1);
            if (var2 == null) {
               return true;
            } else if (D(var1)) {
               String var5 = var2[0];
               String var8 = var2[1];
               B(var5, var8);
               return true;
            } else if (!NovaSettings.u()) {
               String var4 = var2[0];
               String var7 = var2[1];
               B(var4, var7);
               return true;
            } else if (!B(var2[1])) {
               NovaHud.B("That number is invalid.");
               return false;
            } else {
               String var3 = var2[0];
               String var6 = var2[1];
               C(var3, var6);
               return false;
            }
         }
      }
   }

   public static void A() {
      if (!NovaSettings.u()) {
         B();
      } else if (!O.isEmpty()) {
         long var0 = System.currentTimeMillis();
         Iterator var2 = O.iterator();

         while (true) {
            boolean var3 = var2.hasNext();
            if (!var3) {
               return;
            }

            Object var4 = var2.next();
            long var7 = ((FakePaymentController.PendingPayment)var4).component4();
            if (var0 >= var7) {
               var2.remove();
               String var5 = ((FakePaymentController.PendingPayment)var4).component1();
               String var6 = ((FakePaymentController.PendingPayment)var4).component2();
               MutableText var9 = ((FakePaymentController.PendingPayment)var4).component3();
               A(var5, var6, var9);
            }
         }
      }
   }

   public static Text A(Text var0, boolean var1) {
      String var3 = var0.getString();
      if (A(var3)) {
         return var0;
      }

      String var4 = var3.toLowerCase(Locale.ROOT);
      if (I(var4)) {
         String var14 = A(var3, var4);
         if (var14 != null && NovaSettings.ê()) {
            String var12 = NovaSettings.D(L(var14));
         }
      } else if (E(var4)) {
         String var5 = C(var3);
         if (var5 != null) {
            String var6 = L(var5);
            String var7 = K(var3);
            boolean var8 = D(var7, var6);
            if (!var8) {
               String var9 = NovaSettings.O(var6);
            }

            if (var7 != null && !var8) {
               NovaSettings.I(var7, var6);
            }
         }
      } else if (G(var4)) {
         String var13 = C(var3);
         if (var13 != null) {
            String var10 = NovaSettings.O(L(var13));
         }
      } else if (N(var4)) {
         String var2 = C(var3);
         if (var2 != null) {
            String var11 = NovaSettings.D(L(var2));
         }
      }

      return var0;
   }

   public static void A(Text var0) {
   }

   public static void A(Screen var0, Slot var1, int var2, SlotActionType var3) {
      if (var0 != null && var1 != null && var2 == 0 && var3 == SlotActionType.PICKUP) {
         ItemStack var5 = var1.getStack();
         if (!var5.isEmpty()) {
            String var6 = var0.getTitle().getString();
            String var4 = A(var5);
            Locale var9 = Locale.ROOT;
            if (P((var6 + "\n" + var4).toLowerCase(var9))) {
               String var7 = J(var4);
               if (var7 == null) {
                  var7 = J(var6);
               }

               if (var7 != null) {
                  String var8 = NovaSettings.O(L(var7));
               }
            }
         }
      }
   }

   private static String[] Q(String var0) {
      String[] var1 = var0.split("\\s+", 3);
      if (var1.length >= 3 && !var1[1].isBlank() && !var1[2].isBlank()) {
         String[] var2 = new String[2];
         String var3 = var1[1];
         var2[0] = var3;
         String var4 = var1[2];
         var2[1] = var4;
         return var2;
      } else {
         return null;
      }
   }

   private static boolean B(String var0) {
      if (var0 == null) {
         return false;
      }

      String var1 = var0.trim();
      return var1.isBlank() ? false : S.matcher(var1).matches();
   }

   private static void B(String var0, String var1) {
      String var2 = L(var1);
      String var3 = NovaSettings.O(var2);
      N = var0.toLowerCase(Locale.ROOT);
      E = var2;
      T = System.currentTimeMillis() + 5000L;
   }

   private static void O(String var0) {
      A = H(var0);
      L = System.currentTimeMillis() + 5000L;
   }

   private static void B() {
      O.clear();
      A = null;
      L = 0L;
   }

   private static boolean D(String var0) {
      String var1 = H(var0);
      if (A == null || System.currentTimeMillis() > L) {
         A = null;
         L = 0L;
         return false;
      }

      if (!A.equalsIgnoreCase(var1)) {
         return false;
      }

      A = null;
      L = 0L;
      return true;
   }

   private static String H(String var0) {
      String var1;
      if (var0 == null) {
         var1 = "";
      } else {
         var1 = var0.trim();
      }

      if (var1.startsWith("/")) {
         var1 = var1.substring(1).trim();
      }

      return var1;
   }

   private static String C(String var0) {
      Matcher var1 = D.matcher(var0);
      String var2 = null;

      while (true) {
         boolean var5 = var1.find();
         if (!var5) {
            return var2;
         }

         String var6 = var1.group();
         String var3 = var6.trim();
         boolean var7 = var3.isBlank();
         if (!var7) {
            if (var2 == null) {
               var2 = var3;
            }

            int var9 = var3.length();
            int var10 = var9 - 1;
            char var4 = var3.charAt(var10);
            boolean var8 = var3.contains("$");
            if (var8
               || var4 == 'k'
               || var4 == 'K'
               || var4 == 'm'
               || var4 == 'M'
               || var4 == 'b'
               || var4 == 'B'
               || var4 == 't'
               || var4 == 'T'
               || var4 == 'q'
               || var4 == 'Q') {
               return var3;
            }
         }
      }
   }

   private static boolean I(String var0) {
      if (var0 == null || !var0.contains("you")) {
         return false;
      } else if (var0.contains("tpa") || var0.contains("tpahere") || var0.contains("teleport") || var0.contains("warp request")) {
         return false;
      } else {
         return var0.startsWith("you paid")
               || var0.contains(" you paid ")
               || var0.startsWith("you have paid")
               || var0.contains(" you have paid ")
               || var0.startsWith("you sent")
               || var0.contains(" you sent ")
               || var0.startsWith("you have sent")
               || var0.contains(" you have sent ")
            ? false
            : var0.contains("paid you")
               || var0.contains("has paid you")
               || var0.contains("sent you")
               || var0.contains("has sent you")
               || var0.contains("gave you")
               || var0.contains("has given you")
               || var0.contains("received")
               || var0.contains("you were paid");
      }
   }

   private static String A(String var0, String var1) {
      if (!var1.contains("tpa") && !var1.contains("tpahere") && !var1.contains("teleport")) {
         Matcher var2 = P.matcher(var0);
         if (var2.find()) {
            return var2.group(1);
         }

         Matcher var4 = B.matcher(var0);
         if (var4.find()) {
            return var4.group(1);
         }

         Matcher var5 = F.matcher(var0);
         String var3;
         if (var5.find()) {
            var3 = var5.group();
         } else {
            var3 = null;
         }

         return var3;
      } else {
         return null;
      }
   }

   private static boolean E(String var0) {
      if (!var0.contains("you")) {
         return false;
      } else {
         return I(var0)
            ? false
            : var0.startsWith("you paid")
               || var0.contains(" you paid ")
               || var0.startsWith("you have paid")
               || var0.contains(" you have paid ")
               || var0.startsWith("you sent")
               || var0.contains(" you sent ")
               || var0.startsWith("you have sent")
               || var0.contains(" you have sent ");
      }
   }

   private static boolean G(String var0) {
      boolean var1;
      if (!var0.contains("/ah") && !var0.contains(" ah ") && !var0.contains("auction")) {
         var1 = false;
      } else {
         var1 = true;
      }

      boolean var2;
      if (!var0.contains("you purchased")
         && !var0.contains("you bought")
         && !var0.contains("you have purchased")
         && !var0.contains("you have bought")
         && !var0.contains("purchase successful")
         && !var0.contains("confirm purchase")
         && !var0.contains("click to buy")) {
         var2 = false;
      } else {
         var2 = true;
      }

      boolean var3;
      if (!var1 || !var0.contains("claimed") && !var0.contains("won")) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (!var2 && !var3) {
         return false;
      } else {
         return var0.contains("sold") || var0.contains("listed") || var0.contains("expired") || var0.contains("refunded")
            ? false
            : var1 || var0.contains("you");
      }
   }

   private static boolean N(String var0) {
      boolean var2;
      if (!var0.contains("/ah") && !var0.contains(" ah ") && !var0.contains("auction")) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (!var2) {
         return false;
      }

      boolean var1;
      if (!var0.contains("sold")
         && !var0.contains("purchased your")
         && !var0.contains("bought your")
         && !var0.contains("your item sold")
         && !var0.contains("you sold")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return !var1 ? false : !var0.contains("you bought") && !var0.contains("you purchased") && !var0.contains("purchase successful");
   }

   private static boolean P(String var0) {
      boolean var1;
      if (!var0.contains("/ah") && !var0.contains("auction") && !var0.contains("market") && !var0.contains("listing")) {
         var1 = false;
      } else {
         var1 = true;
      }

      boolean var2;
      if (!var0.contains("buy") && !var0.contains("purchase") && !var0.contains("confirm") && !var0.contains("price") && !var0.contains("cost")) {
         var2 = false;
      } else {
         var2 = true;
      }

      return !var1 || !var2
         ? false
         : !var0.contains("sell item")
            && !var0.contains("create listing")
            && !var0.contains("listed item")
            && !var0.contains("your auctions")
            && !var0.contains("collect");
   }

   private static String J(String var0) {
      String[] var3 = var0.split("\\R");

      for (int var2 = 0; var2 < var3.length; var2++) {
         String var6 = var3[var2];
         String var1 = var6;
         String var7 = var1;
         Locale var13 = Locale.ROOT;
         String var5 = var7.toLowerCase(var13);
         boolean var8 = var5.contains("price");
         if (!var8) {
            boolean var9 = var5.contains("cost");
            if (!var9) {
               boolean var10 = var5.contains("buy");
               if (!var10) {
                  boolean var11 = var5.contains("purchase");
                  if (!var11) {
                     continue;
                  }
               }
            }
         }

         String var12 = var1;
         String var4 = C(var12);
         if (var4 != null) {
            return var4;
         }
      }

      return C(var0);
   }

   private static String A(ItemStack var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      StringBuilder var2 = new StringBuilder(var0.getName().getString());
      Iterator var4 = Screen.getTooltipFromItem(var1, var0).iterator();

      while (true) {
         boolean var5 = var4.hasNext();
         if (!var5) {
            return var2.toString();
         }

         Object var3 = var4.next();
         StringBuilder var6 = var2.append((char)10);
         String var8 = ((Text)var3).getString();
         StringBuilder var7 = var6.append(var8);
      }
   }

   private static String K(String var0) {
      Matcher var1 = Q.matcher(var0);
      if (var1.find()) {
         return var1.group(1);
      }

      Matcher var2 = C.matcher(var0);
      if (var2.find()) {
         return var2.group(1);
      }

      Matcher var3 = M.matcher(var0);
      if (var3.find()) {
         return var3.group(1);
      }

      Matcher var4 = K.matcher(var0);
      return var4.find() ? var4.group(1) : null;
   }

   private static boolean D(String var0, String var1) {
      if (!E(var0, var1)) {
         return false;
      }

      N = null;
      E = null;
      T = 0L;
      return true;
   }

   private static boolean E(String var0, String var1) {
      if (E == null || System.currentTimeMillis() > T) {
         N = null;
         E = null;
         T = 0L;
         return false;
      } else {
         return !E.equalsIgnoreCase(var1) ? false : var0 == null || N == null || N.equalsIgnoreCase(var0);
      }
   }

   private static void C(String var0, String var1) {
      if (MinecraftClient.getInstance().inGameHud != null) {
         String var2 = L(var1);
         String var5;
         if (var2.startsWith("$")) {
            var5 = var2.substring(1).trim();
         } else {
            var5 = var2;
         }

         List var3 = O;
         FakePaymentController.PendingPayment var6 = new FakePaymentController.PendingPayment(
            var0,
            var2,
            Text.empty()
               .append(Text.literal("You paid ").withColor(16777215))
               .append(Text.literal(var0).withColor(16777215))
               .append(Text.literal(" ").withColor(16777215))
               .append(Text.literal("$").withColor(65280))
               .append(Text.literal(" " + var5).withColor(16777215)),
            System.currentTimeMillis() + 210L
         );
         boolean var4 = var3.add(var6);
      }
   }

   private static void A(String var0, String var1, MutableText var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.inGameHud != null) {
         NovaSettings.I(var0, var1);
         String var4 = NovaSettings.O(var1);
         I = M(var2.getString());
         J = System.currentTimeMillis() + 1500L;
         var3.inGameHud.getChatHud().addMessage(var2);
         if (var3.player != null) {
            var3.player.sendMessage(var2, true);
         }

         if (var3.player != null) {
            var3.player.playSound(SoundEvents.ENTITY_EXPERIENCE_ORB_PICKUP, 1.0F, 1.0F);
         }
      }
   }

   private static boolean A(String var0) {
      if (I != null && System.currentTimeMillis() <= J) {
         return I.equals(M(var0));
      }

      I = null;
      J = 0L;
      return false;
   }

   private static String M(String var0) {
      String var1;
      if (var0 == null) {
         var1 = "";
      } else {
         var1 = var0.trim().replaceAll("\\s+", " ").toLowerCase(Locale.ROOT);
      }

      return var1;
   }

   private static String L(String var0) {
      String var2 = var0.trim();
      String var4;
      if (var2.startsWith("$")) {
         var4 = var2.substring(1);
      } else {
         var4 = var2;
      }

      String var3 = var4;
      if (!var4.isEmpty()) {
         char var1 = var4.charAt(var4.length() - 1);
         if (var1 == 'k' || var1 == 'm' || var1 == 'b' || var1 == 't' || var1 == 'q') {
            var3 = var4.substring(0, var4.length() - 1) + Character.toUpperCase(var1);
         }
      }

      return "$" + var3;
   }

   private static final class PendingPayment {
      private final String component1;
      private final String component2;
      private final MutableText component3;
      private final long component4;

      private PendingPayment(String component1, String component2, MutableText component3, long component4) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      public MutableText component3() { return this.component3; }

      public long component4() { return this.component4; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != PendingPayment.class) return false;
         PendingPayment other = (PendingPayment) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3)
            && this.component4 == other.component4;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + Long.hashCode(this.component4);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("PendingPayment[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         return text.append(']').toString();
      }

   }
}
