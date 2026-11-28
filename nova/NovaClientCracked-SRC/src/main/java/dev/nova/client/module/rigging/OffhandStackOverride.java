package dev.nova.client.module.rigging;

import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.ItemStack;

public final class OffhandStackOverride {
   private static final ThreadLocal<Boolean> B = ThreadLocal.withInitial(() -> Boolean.FALSE);
   private static final ThreadLocal<MapIdComponent> A;

   private OffhandStackOverride() {
   }

   public static void A(ItemStack var0) {
      A.remove();
      boolean var1 = RigInventoryTracker.A();

      try {
         ItemStack var2 = BlackjackRig.R().E(var0);
         if (var2 != null && var2 != var0 && !var2.isEmpty()) {
            ComponentType var5 = DataComponentTypes.MAP_ID;
            Object var4 = var2.getComponents().get(var5);
            if ((MapIdComponent)var4 != null) {
               A.set((MapIdComponent)var4);
            }
         }
      } catch (Throwable var6) {
         if (var1) {
            RigInventoryTracker.C();
         }

         throw var6;
      }

      if (var1) {
         RigInventoryTracker.C();
      }

      B.set(Boolean.TRUE);
   }

   public static void D() {
      B.remove();
      A.remove();
   }

   public static boolean C() {
      return B.get();
   }

   public static MapIdComponent B() {
      return A.get();
   }

   static {
      ThreadLocal var0 = new ThreadLocal();
      A = var0;
   }
}
