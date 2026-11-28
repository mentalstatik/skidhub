package dev.nova.client.module.auction;

import dev.nova.client.config.NovaSettings;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.dialog.DialogCommonData;
import net.minecraft.dialog.body.DialogBody;
import net.minecraft.dialog.body.ItemDialogBody;
import net.minecraft.dialog.body.PlainMessageDialogBody;
import net.minecraft.dialog.type.MultiActionDialog;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;

@Environment(EnvType.CLIENT)
public final class AuctionHistoryTracker {
   private static final Pattern F = Pattern.compile(
      "(?i)^\\s*you\\s+(?:bought|purchased)\\s+(\\d+)\\s+(.+?)\\s+for\\s+\\$\\s*([0-9][0-9,]*(?:\\.[0-9]+)?(?:[KMBTQ])?)\\s*$"
   );
   private static final Pattern C = Pattern.compile("(?i)^\\s*you\\s+delivered\\s+(\\d+)\\s+(.+?)\\s+and\\s+received\\s+(.+?)\\s*$");
   private static final long E = 15000L;
   private static String J;
   private static String B;
   private static int A;
   private static long H;
   private static boolean G;
   private static boolean I;
   private static boolean D;

   private AuctionHistoryTracker() {
   }

   public static MultiActionDialog A(MultiActionDialog var0) {
      if (var0 != null && B(var0.common().title().getString())) {
         DialogCommonData var1 = var0.common();
         ArrayList var2 = new ArrayList(var1.body().size());
         if (!var1.body().stream().anyMatch(AuctionHistoryTracker::A)) {
            return var0;
         }

         boolean var3 = false;
         Iterator var4 = var1.body().iterator();

         while (true) {
            boolean var11 = var4.hasNext();
            if (!var11) {
               if (!var3) {
                  return var0;
               }

               DialogCommonData var31 = new DialogCommonData(
                  var1.title(), var1.externalTitle(), var1.canCloseWithEscape(), var1.pause(), var1.afterAction(), List.copyOf(var2), var1.inputs()
               );
               return new MultiActionDialog(var31, var0.actions(), var0.exitAction(), var0.columns());
            }

            Object var12 = var4.next();
            if ((DialogBody)var12 instanceof ItemDialogBody) {
               ItemStack var5 = ((ItemDialogBody)((DialogBody)var12)).item();
               ItemStack var6 = NovaSettings.M(var5);
               String var7 = NovaSettings.F(var5);
               if (var6 != var5) {
                  Item var13 = var6.getItem();
                  Item var21 = Items.ELYTRA;
                  if (var13 == var21 && var7 != null) {
                     boolean var14 = var7.isBlank();
                     if (!var14) {
                        MutableText var8 = A(var7);
                        Optional var15 = ((ItemDialogBody)((DialogBody)var12)).description();
                        Function<PlainMessageDialogBody,Integer> var22 = PlainMessageDialogBody::width;
                        Optional var16 = var15.map(var22);
                        Integer var23 = 150;
                        Object var17 = var16.orElse(var23);
                        int var9 = (Integer)var17;
                        PlainMessageDialogBody var10 = new PlainMessageDialogBody(var8, var9);
                        Optional var26 = Optional.of(var10);
                        boolean var27 = ((ItemDialogBody)((DialogBody)var12)).showDecorations();
                        boolean var28 = ((ItemDialogBody)((DialogBody)var12)).showTooltip();
                        int var29 = ((ItemDialogBody)((DialogBody)var12)).width();
                        int var30 = ((ItemDialogBody)((DialogBody)var12)).height();
                        ItemDialogBody var24 = new ItemDialogBody(var6, var26, var27, var28, var29, var30);
                        boolean var18 = var2.add(var24);
                        int var25 = var5.getCount();
                        int var19 = Math.max(1, var25);
                        B(var19, "Elytra", var7);
                        var3 = true;
                        continue;
                     }
                  }
               }

               var3 = true;
            } else {
               var3 = true;
            }
         }
      } else {
         return var0;
      }
   }

   private static boolean A(DialogBody var0) {
      if (!(var0 instanceof ItemDialogBody)) {
         return false;
      }

      ItemStack var1 = ((ItemDialogBody)var0).item();
      ItemStack var2 = NovaSettings.M(var1);
      boolean var3;
      if (var2 != var1 && var2.getItem() == Items.ELYTRA && NovaSettings.F(var1) != null) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static Text A(Text var0, boolean var1) {
      if (var0 == null) {
         return var0;
      }

      boolean var10;
      if (J != null && System.currentTimeMillis() <= H) {
         var10 = true;
      } else {
         var10 = false;
      }

      boolean var2 = var10;
      if (J != null && System.currentTimeMillis() > H) {
         B();
         var2 = false;
      }

      Matcher var4;
      boolean var14;
      label96: {
         String var3 = var0.getString();
         var4 = F.matcher(var3);
         if (var1 && var3 != null) {
            Locale var15 = Locale.ROOT;
            if (var3.trim().toLowerCase(var15).startsWith("you bought ")) {
               var14 = true;
               break label96;
            }
         }

         var14 = false;
      }

      if (!var4.matches() && !var14) {
         return var0;
      }

      int var17;
      label89: {
         int var11;
         label106: {
            try {
               if (var4.matches()) {
                  var11 = Integer.parseInt(var4.group(1));
                  break label106;
               }
            } catch (NumberFormatException var20) {
               var17 = A;
               break label89;
            }

            try {
               var11 = A;
            } catch (NumberFormatException var19) {
               var17 = A;
               break label89;
            }
         }

         try {
            var17 = var11;
         } catch (NumberFormatException var18) {
            var17 = A;
         }
      }

      int var16 = Math.max(1, var17);
      String var5 = J;
      String var6 = B;
      if (var4.matches()) {
         String var7 = var4.group(2).trim();
         String var8 = NovaSettings.E(var7);
         if (var8 != null) {
            String var9 = NovaSettings.B(var7, var16);
            var5 = var8;
            if (var9 != null) {
               var5 = var8;
               var6 = var9;
            }
         }
      }

      if (var5 != null && var6 != null) {
         if (var2 && !D) {
            String var12 = NovaSettings.O(var6);
            D = true;
         }

         return A(var16, var5, var6);
      } else {
         return var0;
      }
   }

   public static Text A(Text var0) {
      if (var0 == null) {
         return var0;
      }

      Matcher var1 = C.matcher(var0.getString());
      if (!var1.matches()) {
         return var0;
      }

      String var2 = NovaSettings.E(var1.group(2).trim());
      if (var2 == null) {
         return var0;
      }

      String var3 = var1.group(3).trim();
      return Text.empty()
         .append(Text.literal("You delivered ").withColor(11184810))
         .append(Text.literal(var1.group(1) + " " + var2).withColor(65408))
         .append(Text.literal(" and received ").withColor(11184810))
         .append(Text.literal(var3).withColor(65280));
   }

   private static void B(int var0, String var1, String var2) {
      A = Math.max(1, var0);
      J = var1;
      B = D(var2);
      H = System.currentTimeMillis() + 15000L;
      G = false;
      I = false;
      D = false;
   }

   private static boolean B(String var0) {
      boolean var1;
      if (var0 != null && var0.trim().equalsIgnoreCase("Are you sure you want to buy this?")) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void B() {
      if (J != null && System.currentTimeMillis() > H) {
         A();
      }
   }

   private static void A() {
      J = null;
      B = null;
      A = 0;
      H = 0L;
      G = false;
      I = false;
      D = false;
   }

   private static MutableText A(String var0) {
      String var1 = C(var0);
      return Text.empty().append(Text.literal("$").withColor(65280)).append(Text.literal(" " + var1).withColor(16777215));
   }

   private static MutableText A(int var0, String var1, String var2) {
      return Text.empty()
         .append(Text.literal("You bought " + var0 + " ").withColor(16777215))
         .append(Text.literal(var1).withColor(16733695))
         .append(Text.literal(" for ").withColor(16777215))
         .append(Text.literal("$").withColor(65280))
         .append(Text.literal(" " + C(var2)).withColor(16777215));
   }

   private static String D(String var0) {
      if (var0 != null && !var0.isBlank()) {
         String var1 = var0.trim();
         String var2;
         if (var1.startsWith("$")) {
            var2 = var1;
         } else {
            var2 = "$" + var1;
         }

         return var2;
      } else {
         return "$0";
      }
   }

   private static String C(String var0) {
      return D(var0).substring(1).trim();
   }
}
