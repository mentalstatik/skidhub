package dev.nova.client.module.rigging;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;

@Environment(EnvType.CLIENT)
public final class PaperRigValues {
   private static final Map<String, String> A;

   private PaperRigValues() {
   }

   public static String D(ItemStack var0) {
      if (var0 != null && !var0.isEmpty() && var0.isOf(Items.FILLED_MAP)) {
         ComponentType var2 = DataComponentTypes.MAP_ID;
         Object var1 = var0.getComponents().get(var2);
         return (MapIdComponent)var1 != null
            ? "map:" + ((MapIdComponent)var1).id()
            : Registries.ITEM.getId(var0.getItem()) + ":" + var0.getComponents().hashCode();
      } else {
         return "";
      }
   }

   public static void A(ItemStack var0, String var1) {
      String var2 = D(var0);
      if (!var2.isEmpty()) {
         Object var3 = A.put(var2, var1);
      }
   }

   public static String C(ItemStack var0) {
      String var1 = D(var0);
      String var2;
      if (var1.isEmpty()) {
         var2 = null;
      } else {
         var2 = A.get(var1);
      }

      return var2;
   }

   public static boolean A(ItemStack var0) {
      boolean var1;
      if (C(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static void B(ItemStack var0) {
      String var1 = D(var0);
      if (!var1.isEmpty()) {
         Object var2 = A.remove(var1);
      }
   }

   public static void A(int var0) {
      Object var1 = A.remove("map:" + var0);
   }

   public static void A() {
      A.clear();
   }

   static {
      HashMap var0 = new HashMap();
      A = var0;
   }
}
