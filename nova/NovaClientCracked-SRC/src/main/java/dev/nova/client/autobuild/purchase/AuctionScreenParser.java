package dev.nova.client.autobuild.purchase;

import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.price.CurrencyFormatter;
import dev.nova.client.autobuild.price.DonutAuctionPrices;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public final class AuctionScreenParser {
   private static final Pattern B = Pattern.compile("(?:\\$|Price|Cost|Buy|Bid|Worth|Value|Instant|Sell|Sale)\\D*([\\d,]+(?:\\.[\\d,]+)*)\\s*([KMB])?", 2);
   private static final Pattern A = Pattern.compile("([\\d,]+(?:\\.[\\d,]+)*)\\s*([KMB])?", 2);

   private AuctionScreenParser() {
   }

   public static void C(String var0) {
      if (var0 != null && !var0.isBlank()) {
         MinecraftClient var1 = MinecraftClient.getInstance();
         if (var1 != null && var1.player != null && var1.player.networkHandler != null) {
            String var2 = var0.startsWith("/") ? var0.substring(1) : var0;

            try {
               var1.execute(() -> {
                  try {
                     if (var1.player != null && var1.player.networkHandler != null) {
                        var1.player.networkHandler.sendChatCommand(var2);
                     }
                  } catch (Throwable var2x) {
                  }
               });
            } catch (Throwable var3) {
            }
         }
      }
   }

   public static void A() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 != null) {
         try {
            var0.execute(() -> {
               try {
                  if (var0.currentScreen != null) {
                     var0.currentScreen.close();
                  }
               } catch (Throwable var1x) {
               }
            });
         } catch (Throwable var1) {
         }
      }
   }

   public static void A(ScreenHandler var0, int var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2 != null && var2.player != null && var2.interactionManager != null && var0 != null && var1 >= 0) {
         try {
            if (var1 >= var0.slots.size()) {
               return;
            }

            var2.interactionManager.clickSlot(var0.syncId, var1, 0, SlotActionType.PICKUP, var2.player);
         } catch (Exception var4) {
            MaterialTotals.A("Could not click slot " + var1 + ": " + var4.getMessage());
         }
      }
   }

   public static int A(ScreenHandler var0) {
      if (var0 != null && var0.slots != null && !var0.slots.isEmpty()) {
         int var1 = Math.max(0, var0.slots.size() - 36);

         for (int var2 = 0; var2 < var1; var2++) {
            Slot var3 = (Slot)var0.slots.get(var2);
            if (var3 != null && var3.hasStack()) {
               return var2;
            }
         }

         return -1;
      } else {
         return -1;
      }
   }

   public static boolean A(Screen var0) {
      if (var0 instanceof HandledScreen var1 && var1.getScreenHandler() != null) {
         String var2 = var0.getTitle() == null ? "" : var0.getTitle().getString().toLowerCase(Locale.ROOT);
         boolean var3 = var2.contains("auction") || var2.equals("ah") || var2.startsWith("ah ") || var2.contains("/ah");
         return var3 || var1.getScreenHandler().slots.size() > 36;
      } else {
         return false;
      }
   }

   public static AuctionScreenParser.Snapshot A(ScreenHandler var0, Item var1) {
      if (var0 != null && var1 != null && var0.slots != null) {
         int var2 = Math.max(0, var0.slots.size() - 36);
         AuctionScreenParser.Snapshot var3 = null;
         AuctionScreenParser.Snapshot var4 = null;

         for (int var5 = 0; var5 < var2; var5++) {
            Slot var6 = (Slot)var0.slots.get(var5);
            if (var6 != null && var6.hasStack()) {
               ItemStack var7 = var6.getStack();
               if (var7 != null && !var7.isEmpty() && var7.isOf(var1)) {
                  Double var8 = A(var7);
                  AuctionScreenParser.Snapshot var9 = new AuctionScreenParser.Snapshot(var5, var7.copy(), var8);
                  if (var3 == null) {
                     var3 = var9;
                  }

                  if (var8 != null && var8 > 0.0 && (var4 == null || var4.component3() == null || var8 < var4.component3())) {
                     var4 = var9;
                  }
               }
            }
         }

         return var4 != null ? var4 : var3;
      } else {
         return null;
      }
   }

   public static AuctionScreenParser.Snapshot A(Item var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && A(var1.currentScreen)) {
         HandledScreen var2 = (HandledScreen)var1.currentScreen;
         return A(var2.getScreenHandler(), var0);
      } else {
         return null;
      }
   }

   public static boolean A(AuctionScreenParser.Snapshot var0) {
      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var0 != null && A(var1.currentScreen)) {
         HandledScreen var2 = (HandledScreen)var1.currentScreen;
         ScreenHandler var3 = var2.getScreenHandler();
         if (var3 != null && var0.component1() >= 0 && var0.component1() < var3.slots.size()) {
            Slot var4 = (Slot)var3.slots.get(var0.component1());
            if (var4 != null && var4.hasStack() && var4.getStack().isOf(var0.component2().getItem())) {
               A(var3, var0.component1());
               return true;
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   public static String A(ScreenHandler var0, Screen var1) {
      StringBuilder var2 = new StringBuilder();
      if (var1 != null && var1.getTitle() != null) {
         var2.append(var1.getTitle().getString()).append(' ');
      }

      if (var0 != null && var0.slots != null) {
         int var3 = Math.max(0, var0.slots.size() - 36);

         for (int var4 = 0; var4 < var3; var4++) {
            Slot var5 = (Slot)var0.slots.get(var4);
            if (var5 != null && var5.hasStack()) {
               var2.append(var5.getStack().getName().getString()).append(' ');
            }
         }
      }

      String var6 = var2.toString().toLowerCase(Locale.ROOT);
      if (var6.contains("not enough") || var6.contains("insufficient") || var6.contains("can't afford")) {
         return "NOT_ENOUGH_COINS";
      } else {
         return !var6.contains("no listing") && !var6.contains("no auction") && !var6.contains("nothing found") ? null : "NO_LISTINGS";
      }
   }

   public static boolean B() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      if (var0 == null) {
         return false;
      } else if (!(var0.currentScreen instanceof HandledScreen var2)) {
         MaterialTotals.A("No auction GUI opened.");
         return false;
      } else {
         ScreenHandler var3 = var2.getScreenHandler();
         if (var3 == null) {
            MaterialTotals.A("Auction GUI has no menu.");
            return false;
         } else {
            int var4 = A(var3);
            if (var4 < 0) {
               MaterialTotals.A("No item listings found in the auction GUI.");
               return false;
            } else {
               A(var3, var4);
               return true;
            }
         }
      }
   }

   public static void B(String var0) {
      if (var0 != null && !var0.isEmpty()) {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3 != null) {
            Screen var2 = var3.currentScreen;
            HandledScreen var1;
            if (var3.currentScreen instanceof HandledScreen && (var1 = (HandledScreen)var2).getScreenHandler() != null) {
               try {
                  int var4 = A(var1.getScreenHandler());
                  if (var4 < 0 || var4 >= var1.getScreenHandler().slots.size()) {
                     return;
                  }

                  Slot var5 = (Slot)var1.getScreenHandler().slots.get(var4);
                  if (var5 == null || !var5.hasStack()) {
                     return;
                  }

                  Double var6 = A(var5.getStack());
                  if (var6 != null && var6 > 0.0) {
                     int var7 = Math.max(1, var5.getStack().getCount());
                     double var8 = var6 / var7;
                     DonutAuctionPrices.A(var0, var8);
                     MaterialTotals.A("Measured " + var0 + " at " + CurrencyFormatter.formatCurrency(var8) + " each");
                  }
               } catch (Throwable var10) {
               }

               return;
            }
         }
      }
   }

   public static Double A(ItemStack var0) {
      try {
         if (var0 != null && !var0.isEmpty()) {
            MinecraftClient var1 = MinecraftClient.getInstance();
            if (var1 != null && var1.player != null && var1.world != null) {
               List var2 = var0.getTooltip(TooltipContext.create(var1.world), var1.player, TooltipType.BASIC);
               if (var2 != null && !var2.isEmpty()) {
                  for (Text var3 : (Iterable<Text>)(Iterable<?>)(var2)) {
                     Matcher var5;
                     if (var3 != null && (var5 = B.matcher(A(var3.getString()))).find()) {
                        return A(var5.group(1), var5.group(2));
                     }
                  }

                  Double var12 = null;

                  for (Text var13 : (Iterable<Text>)(Iterable<?>)(var2)) {
                     if (var13 != null) {
                        String var6 = A(var13.getString());
                        Matcher var7 = A.matcher(var6);

                        while (var7.find()) {
                           String var8 = var7.group(2);
                           if (var8 != null) {
                              double var9 = A(var7.group(1), var8);
                              if (var12 == null || var9 > var12) {
                                 var12 = var9;
                              }
                           }
                        }
                     }
                  }

                  return var12;
               } else {
                  return null;
               }
            } else {
               return null;
            }
         } else {
            return null;
         }
      } catch (Exception var11) {
         return null;
      }
   }

   private static double A(String var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         double var2 = Double.parseDouble(var0.replace(",", ""));
         if (var1 != null) {
            if (var1.equalsIgnoreCase("K")) {
               var2 *= 1000.0;
            } else if (var1.equalsIgnoreCase("M")) {
               var2 *= 1000000.0;
            } else if (var1.equalsIgnoreCase("B")) {
               var2 *= 1.0E9;
            }
         }

         return var2;
      } else {
         return 0.0;
      }
   }

   private static String A(String var0) {
      return var0 == null ? "" : var0.replaceAll("§.", "");
   }

   public static void A(int var0) {
      if (var0 > 0) {
         try {
            long var1 = System.currentTimeMillis() + var0;

            while (System.currentTimeMillis() < var1) {
               if (Thread.currentThread().isInterrupted()) {
                  return;
               }

               Thread.sleep(50L);
            }
         } catch (InterruptedException var3) {
            Thread.currentThread().interrupt();
         }
      }
   }

   public static final class Snapshot {
      private final int component1;
      private final ItemStack component2;
      private final Double component3;

      public Snapshot(int component1, ItemStack component2, Double component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public int component1() { return this.component1; }

      public ItemStack component2() { return this.component2; }

      public Double component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Integer.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

   }
}
