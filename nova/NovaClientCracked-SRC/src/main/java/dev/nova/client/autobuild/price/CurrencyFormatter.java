package dev.nova.client.autobuild.price;

import dev.nova.client.autobuild.schematic.MaterialPalette;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

public final class CurrencyFormatter {
   private CurrencyFormatter() {
   }

   public static CurrencyFormatter.MaterialCostSummary estimateMaterialCosts(MaterialPalette var0) {
      Map var1 = var0.K();
      ArrayList var2 = new ArrayList();
      Iterator var3 = var1.entrySet().iterator();

      while (true) {
         boolean var6 = var3.hasNext();
         if (!var6) {
            return new CurrencyFormatter.MaterialCostSummary(var2, DonutAuctionPrices.E());
         }

         Object var8 = var3.next();
         Object var9 = ((Entry)var8).getKey();
         DefaultedRegistry var10 = Registries.ITEM;
         Identifier var11 = var10.getId((Item)var9);
         String var4 = var11.getPath();
         Double var5 = DonutAuctionPrices.C(var4);
         Object var14 = ((Entry)var8).getValue();
         long var15 = (Long)var14;
         CurrencyFormatter.MaterialCost var13 = new CurrencyFormatter.MaterialCost((Item)var9, var4, var15, var5);
         boolean var12 = var2.add(var13);
      }
   }

   public static String formatCurrency(double var0) {
      if (var0 >= 1.0E12) {
         Object[] var2 = new Object[]{var0 / 1.0E12};
         return String.format("$%.2fT", var2);
      } else if (var0 >= 1.0E9) {
         Object[] var3 = new Object[]{var0 / 1.0E9};
         return String.format("$%.2fB", var3);
      } else if (var0 >= 1000000.0) {
         Object[] var7 = new Object[]{var0 / 1000000.0};
         return String.format("$%.2fM", var7);
      } else if (var0 >= 1000.0) {
         Object[] var4 = new Object[]{var0 / 1000.0};
         return String.format("$%.2fK", var4);
      } else if (Math.abs(var0 - Math.rint(var0)) < 0.005) {
         Object[] var6 = new Object[]{(long)Math.rint(var0)};
         return String.format("$%d", var6);
      } else {
         Object[] var5 = new Object[]{var0};
         return String.format("$%.2f", var5);
      }
   }

   public static final class MaterialCostSummary {
      public final List<CurrencyFormatter.MaterialCost> materials;
      public final double totalCost;
      public final int pricedMaterialCount;
      public final int unpricedMaterialCount;
      public final boolean pricesLoaded;

      public MaterialCostSummary(List<CurrencyFormatter.MaterialCost> var1, boolean var2) {
         this.materials = var1;
         this.pricesLoaded = var2;
         double var3 = 0.0;
         int var5 = 0;
         int var6 = 0;
         Iterator var7 = var1.iterator();

         while (true) {
            boolean var8 = var7.hasNext();
            if (!var8) {
               this.totalCost = var3;
               this.pricedMaterialCount = var5;
               this.unpricedMaterialCount = var6;
               return;
            }

            Object var9 = var7.next();
            double var13 = ((CurrencyFormatter.MaterialCost)var9).totalCost;
            double var10 = var3 + var13;
            var3 = var10;
            Double var12 = ((CurrencyFormatter.MaterialCost)var9).unitPrice;
            if (var12 != null) {
               var5++;
            } else {
               var6++;
            }
         }
      }
   }

   public static final class MaterialCost {
      public final Item item;
      public final String itemPath;
      public final long quantity;
      public final Double unitPrice;
      public final double totalCost;

      public MaterialCost(Item var1, String var2, long var3, Double var5) {
         this.item = var1;
         this.itemPath = var2;
         this.quantity = var3;
         this.unitPrice = var5;
         double var6;
         if (var5 == null) {
            var6 = 0.0;
         } else {
            var6 = var5 * var3;
         }

         this.totalCost = var6;
      }
   }
}
