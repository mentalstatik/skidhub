package dev.nova.client.module.rigging;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.Generic3x3ContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;

@Environment(EnvType.CLIENT)
public final class DispenserMacroController {
   private static final int E = 0;
   private static final int C = 7;
   private static final int F = 5;
   private static final int B = 9;
   private static final int D = 44;
   private static final DispenserMacroController.State A;
   private static final DispenserMacroController.State G;

   private DispenserMacroController() {
   }

   public static String C() {
      return A(7, A);
   }

   public static String D() {
      return A(5, G);
   }

   private static String A(int var0, DispenserMacroController.State var1) {
      MinecraftClient var2 = MinecraftClient.getInstance();
      if (var2.player == null || var2.interactionManager == null) {
         return "Join a world first.";
      } else if (!(var2.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler var3)) {
         return "Open a dispenser first.";
      } else {
         return var1.B ? A(var2, var3, var0, var1) : B(var2, var3, var0, var1);
      }
   }

   private static String B(MinecraftClient var0, Generic3x3ContainerScreenHandler var1, int var2, DispenserMacroController.State var3) {
      int var5 = 0;

      for (int var6 = 0; var6 <= var2; var6++) {
         Slot var8 = var1.getSlot(var6);
         ItemStack var7 = var8.getStack();
         ItemStack[] var9 = var3.A;
         boolean var15 = var7.isEmpty();
         ItemStack var16;
         if (var15) {
            var16 = ItemStack.EMPTY;
         } else {
            var16 = var7.copy();
         }

         var9[var6] = var16;
         boolean var10 = var7.isEmpty();
         if (!var10) {
            ClientPlayerInteractionManager var11 = var0.interactionManager;
            int var13 = var1.syncId;
            SlotActionType var4 = SlotActionType.QUICK_MOVE;
            ClientPlayerEntity var17 = var0.player;
            var11.clickSlot(var13, var6, 0, var4, var17);
            var5++;
         }
      }

      boolean var14;
      if (var5 > 0) {
         var14 = true;
      } else {
         var14 = false;
      }

      var3.B = var14;
      String var12;
      if (var5 == 0) {
         var12 = "No items in dispenser slots 1-" + (var2 + 1) + ".";
      } else {
         var12 = "Rig macro pulled " + var5 + " slots. Press again to put them back.";
      }

      return var12;
   }

   private static String A(MinecraftClient var0, Generic3x3ContainerScreenHandler var1, int var2, DispenserMacroController.State var3) {
      for (int var5 = 0; var5 <= var2; var5++) {
         Slot var28 = var1.getSlot(var5);
         ItemStack var29 = var28.getStack();
         boolean var30 = var29.isEmpty();
         if (!var30) {
            return "Clear dispenser slots 1-" + (var2 + 1) + " first.";
         }
      }

      int var41 = 0;
      int var6 = 0;

      for (int var7 = 0; var7 <= var2; var7++) {
         ItemStack[] var14 = var3.A;
         ItemStack var15 = var14[var7];
         ItemStack var11 = var15;
         ItemStack var16 = var11;
         if (var16 != null) {
            ItemStack var17 = var11;
            boolean var18 = var17.isEmpty();
            if (!var18) {
               ItemStack var19 = var11;
               int var20 = var19.getCount();
               int var9 = var20;

               while (var9 > 0) {
                  ItemStack var31 = var11;
                  int var8 = A(var1, var31);
                  if (var8 == -1) {
                     break;
                  }

                  Slot var21 = var1.getSlot(var8);
                  ItemStack var22 = var21.getStack();
                  int var12 = var22.getCount();
                  int var10 = Math.min(var9, var12);
                  ClientPlayerInteractionManager var23 = var0.interactionManager;
                  int var32 = var1.syncId;
                  SlotActionType var4 = SlotActionType.PICKUP;
                  ClientPlayerEntity var38 = var0.player;
                  var23.clickSlot(var32, var8, 0, var4, var38);

                  for (int var13 = 0; var13 < var10; var13++) {
                     ClientPlayerInteractionManager var26 = var0.interactionManager;
                     int var34 = var1.syncId;
                     SlotActionType var37 = SlotActionType.PICKUP;
                     ClientPlayerEntity var40 = var0.player;
                     var26.clickSlot(var34, var7, 1, var37, var40);
                  }

                  ClientPlayerInteractionManager var24 = var0.interactionManager;
                  int var33 = var1.syncId;
                  SlotActionType var36 = SlotActionType.PICKUP;
                  ClientPlayerEntity var39 = var0.player;
                  var24.clickSlot(var33, var8, 0, var36, var39);
                  int var25 = var9 - var10;
                  var9 = var25;
               }

               if (var9 == 0) {
                  var41++;
                  ItemStack[] var27 = var3.A;
                  ItemStack var35 = ItemStack.EMPTY;
                  var27[var7] = var35;
               } else {
                  var6++;
               }
            }
         }
      }

      if (var6 == 0) {
         var3.B = false;
         return "Rig macro restored " + var41 + " slots.";
      } else {
         return "Restored " + var41 + " slots. Missing items for " + var6 + ".";
      }
   }

   private static int A(Generic3x3ContainerScreenHandler var0, ItemStack var1) {
      for (int var2 = 9; var2 <= 44; var2++) {
         Slot var4 = var0.getSlot(var2);
         ItemStack var3 = var4.getStack();
         boolean var5 = var3.isEmpty();
         if (!var5) {
            boolean var6 = ItemStack.areItemsAndComponentsEqual(var3, var1);
            if (var6) {
               return var2;
            }
         }
      }

      return -1;
   }

   public static boolean A() {
      MinecraftClient var0 = MinecraftClient.getInstance();
      boolean var1;
      if (var0.player != null && var0.player.currentScreenHandler instanceof Generic3x3ContainerScreenHandler) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static String B() {
      String var0;
      if (A()) {
         var0 = "Ready: dispenser open";
      } else {
         var0 = "Open a dispenser first";
      }

      return var0;
   }

   static {
      DispenserMacroController.State var0 = new DispenserMacroController.State();
      A = var0;
      DispenserMacroController.State var1 = new DispenserMacroController.State();
      G = var1;
   }

   @Environment(EnvType.CLIENT)
   private static final class State {
      private final ItemStack[] A = new ItemStack[8];
      private boolean B;
   }
}
