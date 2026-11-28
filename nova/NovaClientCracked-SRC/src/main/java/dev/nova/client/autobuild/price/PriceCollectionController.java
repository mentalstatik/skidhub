package dev.nova.client.autobuild.price;

import dev.nova.client.autobuild.AutoBuildClient;
import dev.nova.client.autobuild.MaterialTotals;
import dev.nova.client.autobuild.purchase.AuctionScreenParser;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.util.ArrayList;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.item.Item;

public final class PriceCollectionController {
   private static volatile boolean A = false;
   private static volatile Thread B;

   private PriceCollectionController() {
   }

   public static boolean B() {
      return A;
   }

   public static void B(MaterialPalette var0) {
      if (A) {
         A();
         MaterialTotals.A("Price collection stopped.");
      } else if (var0 == null) {
         MaterialTotals.A("No schematic selected to collect prices for.");
      } else {
         C(var0);
      }
   }

   public static void C() {
      if (!A && AutoBuildClient.F != null && AutoBuildClient.F.D != null) {
         C(AutoBuildClient.F.D);
      }
   }

   private static void C(MaterialPalette var0) {
      A = true;
      B = new Thread(() -> {
         try {
            Map var2 = var0.K();
            ArrayList var3 = new ArrayList();

            for (Entry var4 : (Iterable<Entry>)(Iterable<?>)(var2.entrySet())) {
               String var1 = var0.A((Item)var4.getKey());
               if (DonutAuctionPrices.C(var1) == null) {
                  var3.add((Item)var4.getKey());
               }
            }

            if (!var3.isEmpty()) {
               MaterialTotals.A("Collecting prices for " + var3.size() + " items from the auction house. Don't use the auction GUI while this runs.");

               for (Item var12 : (Iterable<Item>)(Iterable<?>)(var3)) {
                  if (!A) {
                     break;
                  }

                  String var11 = var0.A(var12);
                  AuctionScreenParser.C(AutoBuildClient.D.J + var11);
                  AuctionScreenParser.A(AutoBuildClient.D.N);
                  AuctionScreenParser.B(var11);
                  AuctionScreenParser.A(AutoBuildClient.D.H);
                  AuctionScreenParser.A();
                  AuctionScreenParser.A(AutoBuildClient.D.M);
               }

               if (A) {
                  MaterialTotals.A("Price collection finished.");
               }

               return;
            }

            MaterialTotals.A("All materials already have a known price.");
         } catch (Exception var9) {
            MaterialTotals.A("Price collection error: " + var9.getMessage());
            return;
         } finally {
            A = false;
         }
      }, "AutoBuild-Prices");
      B.setDaemon(true);
      B.start();
   }

   public static void A() {
      A = false;
   }
}
