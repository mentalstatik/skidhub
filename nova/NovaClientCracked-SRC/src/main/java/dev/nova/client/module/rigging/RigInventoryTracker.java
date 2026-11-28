package dev.nova.client.module.rigging;

import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;

public final class RigInventoryTracker {
   private static final ThreadLocal<Boolean> A = ThreadLocal.withInitial(() -> Boolean.FALSE);

   private RigInventoryTracker() {
   }

   public static boolean A() {
      if (A.get()) {
         return false;
      }

      A.set(Boolean.TRUE);
      return true;
   }

   public static void C() {
      A.remove();
   }

   public static void B() {
      A.remove();
   }

   public static MapIdComponent A(ItemStack var0, Hand var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      ItemStack var5 = var0;
      if (var2 != null) {
         var5 = var0;
         if (var2.player != null) {
            var5 = var0;
            if (var1 != null) {
               ItemStack var3;
               if (var1 == Hand.OFF_HAND) {
                  var3 = var2.player.getOffHandStack();
               } else {
                  var3 = var2.player.getMainHandStack();
               }

               var5 = var0;
               if (var3 != null) {
                  var5 = var0;
                  if (!var3.isEmpty()) {
                     var5 = var3;
                  }
               }
            }
         }
      }

      MapIdComponent var6 = A(F(var5));
      MapIdComponent var4;
      if (var6 != null) {
         var4 = var6;
      } else {
         var4 = A(var0);
      }

      return var4;
   }

   public static ItemStack C(ItemStack var0) {
      return F(var0);
   }

   public static ItemStack A(ItemStack var0, int var1) {
      return F(var0);
   }

   public static int D(ItemStack var0) {
      int var1;
      if (var0 != null && !var0.isEmpty()) {
         var1 = Math.max(1, var0.getCount());
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static void D() {
   }

   public static void B(ItemStack var0) {
   }

   public static MapIdComponent E(ItemStack var0) {
      return null;
   }

   public static void A(MinecraftClient var0) {
   }

   public static void A(PlayerEntity var0) {
   }

   public static void A(String var0, MapIdComponent var1, ItemStack var2) {
   }

   private static ItemStack F(ItemStack var0) {
      if (var0 != null && !var0.isEmpty()) {
         ItemStack var1 = BlackjackRig.R().E(var0);
         if (var1 != null && !var1.isEmpty()) {
            if (var1.getCount() == var0.getCount()) {
               return var1;
            }

            ItemStack var2 = var1.copy();
            var2.setCount(var0.getCount());
            return var2;
         } else {
            return var0;
         }
      } else {
         return var0;
      }
   }

   private static MapIdComponent A(ItemStack var0) {
      return var0 != null && !var0.isEmpty() ? (MapIdComponent)var0.getComponents().get(DataComponentTypes.MAP_ID) : null;
   }
}
