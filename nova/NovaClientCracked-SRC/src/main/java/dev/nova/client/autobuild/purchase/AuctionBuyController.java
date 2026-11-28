package dev.nova.client.autobuild.purchase;

import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.autobuild.AutoBuildConfig;
import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.price.DonutAuctionPrices;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public final class AuctionBuyController {
   private static volatile boolean A = false;
   private static volatile boolean B = false;
   private static volatile Thread C;

   private AuctionBuyController() {
   }

   public static boolean A() {
      return A;
   }

   public static boolean C() {
      return B;
   }

   public static void B(MaterialPalette var0) {
      if (A) {
         B();
         MaterialTotals.A("Stopped buying.");
      } else if (var0 == null) {
         MaterialTotals.A("No schematic selected to buy materials for.");
      } else {
         Map var1;
         try {
            var1 = var0.K();
         } catch (Throwable var3) {
            MaterialTotals.A("Could not read schematic materials: " + var3.getMessage());
            return;
         }

         if (var1 == null || var1.isEmpty()) {
            MaterialTotals.A("Schematic has no purchasable materials.");
         } else if (AutoBuildClient.D == null) {
            MaterialTotals.A("Config not loaded.");
         } else {
            A = true;
            B = false;
            Map var2 = var1;
            C = new Thread(() -> {
               try {
                  for (Entry var2x : (Iterable<Entry>)(Iterable<?>)(var2.entrySet())) {
                     if (!A) {
                        break;
                     }

                     if (var2x != null && var2x.getKey() != null && var2x.getValue() != null) {
                        Item var4 = (Item)var2x.getKey();
                        String var5 = var0.A(var4);
                        long var6 = Math.max(0L, (Long)var2x.getValue() - A(var4));
                        if (var6 > 0L && var5 != null && !var5.isEmpty()) {
                           int var8 = Math.max(1, var4.getDefaultStack().getMaxCount());
                           int var9 = A(var4);
                           long var10 = var9 + var6;
                           long var12 = (var6 + var8 - 1L) / var8;
                           MaterialTotals.A("Buying " + var5 + ": " + var12 + " stack(s) for x" + var6);

                           for (long var14 = 0L; var14 < var12 && A && A(var4) < var10; var14++) {
                              MaterialTotals.A("  stack " + (var14 + 1L) + "/" + var12);
                              AuctionBuyController.PurchaseResult var16 = A(var4, var5);
                              if (var16 == AuctionBuyController.PurchaseResult.OVER_LIMIT || var16 == AuctionBuyController.PurchaseResult.NO_EXACT_LISTING) {
                                 break;
                              }

                              AuctionScreenParser.A(AutoBuildClient.D.M);
                           }
                        }
                     }
                  }

                  if (A) {
                     MaterialTotals.A("Finished buying all materials.");
                  }
               } catch (Exception var20) {
                  MaterialTotals.A("Buying error: " + var20.getMessage());
               } finally {
                  A = false;
                  B = false;
               }
            }, "AutoBuild-AH");
            C.setDaemon(true);
            C.start();
         }
      }
   }

   public static void A(MaterialPalette var0) {
      if (A) {
         B();
         MaterialTotals.A("Auto-buy stopped.");
      } else if (var0 == null) {
         MaterialTotals.A("No schematic selected for auto-buy.");
      } else {
         Map var1;
         try {
            var1 = var0.K();
         } catch (Throwable var3) {
            MaterialTotals.A("Could not read schematic materials: " + var3.getMessage());
            return;
         }

         if (var1 == null || var1.isEmpty()) {
            MaterialTotals.A("Schematic has no purchasable materials.");
         } else if (AutoBuildClient.D == null) {
            MaterialTotals.A("Config not loaded.");
         } else {
            A = true;
            B = true;
            Map var2 = var1;
            C = new Thread(() -> {
               try {
                  while (A) {
                     boolean var2x = false;

                     for (Entry var3x : (Iterable<Entry>)(Iterable<?>)(var2.entrySet())) {
                        if (!A) {
                           break;
                        }

                        if (var3x != null && var3x.getKey() != null) {
                           Item var6 = (Item)var3x.getKey();
                           int var7 = Math.max(1, var6.getDefaultStack().getMaxCount());
                           int var8 = A(var6);
                           String var5;
                           if (var8 < var7 && (var5 = var0.A(var6)) != null && !var5.isEmpty()) {
                              MaterialTotals.A("Restocking " + var5 + " (" + var8 + "/" + var7 + ")");
                              AuctionBuyController.PurchaseResult var9 = A(var6, var5);
                              var2x = var9 == AuctionBuyController.PurchaseResult.PURCHASED;
                              AuctionScreenParser.A(AutoBuildClient.D.M);
                           }
                        }
                     }

                     if (A && !var2x) {
                        AuctionScreenParser.A(AutoBuildClient.D.F);
                     }
                  }
               } catch (Exception var13) {
                  MaterialTotals.A("Auto-buy error: " + var13.getMessage());
               } finally {
                  A = false;
                  B = false;
               }
            }, "AutoBuild-AutoBuy");
            C.setDaemon(true);
            C.start();
            MaterialTotals.A("Auto-buy enabled: keeping a stack of every material in your inventory.");
         }
      }
   }

   public static void B() {
      A = false;
      Thread var0 = C;
      if (var0 != null) {
         var0.interrupt();
      }
   }

   public static int A(Item var0) {
      if (var0 == null) {
         return 0;
      }

      MinecraftClient var1 = MinecraftClient.getInstance();
      if (var1 != null && var1.player != null) {
         try {
            int var2 = 0;

            for (ItemStack var3 : var1.player.getInventory().getMainStacks()) {
               if (var3 != null && !var3.isEmpty() && var3.isOf(var0)) {
                  var2 += var3.getCount();
               }
            }

            return var2;
         } catch (Throwable var5) {
            return 0;
         }
      } else {
         return 0;
      }
   }

   private static AuctionBuyController.PurchaseResult A(Item var0, String var1) {
      AutoBuildConfig var2 = AutoBuildClient.D;
      if (var2 != null && var0 != null && var1 != null) {
         int var3 = A(var0);
         String var4 = var2.J != null ? var2.J : "/ah ";
         AuctionScreenParser.C(var4 + var1);
         AuctionScreenParser.A(Math.max(0, var2.N));
         AuctionScreenParser.Snapshot var5 = AuctionScreenParser.A(var0);
         if (var5 == null) {
            MaterialTotals.A("No exact " + var1 + " listing found.");
            AuctionScreenParser.A();
            return AuctionBuyController.PurchaseResult.NO_EXACT_LISTING;
         }

         if (var5.component3() == null) {
            MaterialTotals.A("Skipped " + var1 + ": listing price could not be verified.");
            AuctionScreenParser.A();
            return AuctionBuyController.PurchaseResult.FAILED;
         }

         if (var2.B > 0L && !(var5.component3() > var2.B)) {
            int var6 = Math.max(1, var5.component2().getCount());
            DonutAuctionPrices.A(var1, var5.component3() / var6);
            if (!AuctionScreenParser.A(var5)) {
               AuctionScreenParser.A();
               return AuctionBuyController.PurchaseResult.FAILED;
            }

            AuctionScreenParser.A(Math.max(0, var2.H));
            if (var2.C && var2.L >= 0) {
               int var7 = var2.L;
               MinecraftClient var8 = MinecraftClient.getInstance();
               if (var8 != null) {
                  var8.execute(() -> {
                     try {
                        Screen var3x = var8.currentScreen;
                        HandledScreen var2x;
                        if (var3x instanceof HandledScreen && (var2x = (HandledScreen)var3x).getScreenHandler() != null) {
                           AuctionScreenParser.A(var2x.getScreenHandler(), var7);
                        }
                     } catch (Throwable var4x) {
                     }
                  });
               }

               AuctionScreenParser.A(Math.max(0, var2.H));
            }

            if (var2.A) {
               AuctionScreenParser.A();
            }

            long var9 = System.currentTimeMillis() + Math.max(1500L, var2.H * 3L);

            while (A && System.currentTimeMillis() < var9) {
               if (A(var0) > var3) {
                  return AuctionBuyController.PurchaseResult.PURCHASED;
               }

               AuctionScreenParser.A(100);
            }

            MaterialTotals.A("Purchase not confirmed for " + var1 + "; rescanning before retry.");
            return AuctionBuyController.PurchaseResult.NOT_CONFIRMED;
         } else {
            MaterialTotals.A("Skipped " + var1 + ": cheapest exact listing is over max price.");
            AuctionScreenParser.A();
            return AuctionBuyController.PurchaseResult.OVER_LIMIT;
         }
      } else {
         return AuctionBuyController.PurchaseResult.FAILED;
      }
   }

   private enum PurchaseResult {
      PURCHASED,
      NO_EXACT_LISTING,
      OVER_LIMIT,
      NOT_CONFIRMED,
      FAILED;
   }
}
