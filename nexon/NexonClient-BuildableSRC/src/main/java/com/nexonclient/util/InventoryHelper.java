package com.nexonclient.util;

import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;

public final class InventoryHelper {
   private InventoryHelper() {
   }

   public static int toScreenSlot(int hotbarSlot) {
      return 36 + hotbarSlot;
   }

   public static void selectHotbarSlot(int slot) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && slot >= 0 && slot <= 8) {
         mc.player.getInventory().setSelectedSlot(slot);
      }
   }

   public static void swapOffhand() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         int syncId = mc.player.playerScreenHandler.syncId;
         mc.interactionManager.clickSlot(syncId, 45, 0, SlotActionType.PICKUP, mc.player);
      }
   }

   public static void swapInventoryToHotbar(int inventorySlot, int hotbarSlot) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         int syncId = mc.player.playerScreenHandler.syncId;
         mc.interactionManager.clickSlot(syncId, toScreenSlot(hotbarSlot), 0, SlotActionType.PICKUP, mc.player);
         mc.interactionManager.clickSlot(syncId, inventorySlot, 0, SlotActionType.PICKUP, mc.player);
         mc.interactionManager.clickSlot(syncId, toScreenSlot(hotbarSlot), 0, SlotActionType.PICKUP, mc.player);
      }
   }

   public static void swap(int slot) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         int syncId = mc.player.playerScreenHandler.syncId;
         mc.interactionManager.clickSlot(syncId, slot, 0, SlotActionType.PICKUP, mc.player);
      }
   }

   public static Hand handHolding(Item item) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return null;
      } else if (mc.player.getMainHandStack().isOf(item)) {
         return Hand.MAIN_HAND;
      } else {
         return mc.player.getOffHandStack().isOf(item) ? Hand.OFF_HAND : null;
      }
   }

   public static int getHotbarSlot(Item item) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return -1;
      } else {
         PlayerInventory inv = mc.player.getInventory();

         for (int i = 0; i < 9; i++) {
            if (inv.getStack(i).isOf(item)) {
               return i;
            }
         }

         return -1;
      }
   }

   public static int findItemSlot(Item item) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return -1;
      } else {
         PlayerInventory inv = mc.player.getInventory();

         for (int i = 0; i < inv.size(); i++) {
            if (inv.getStack(i).isOf(item)) {
               return i;
            }
         }

         return -1;
      }
   }

   public static boolean swapToItem(Item item) {
      int slot = getHotbarSlot(item);
      if (slot < 0) {
         return false;
      } else {
         selectHotbarSlot(slot);
         return true;
      }
   }

   public static boolean swapToStack(Predicate<ItemStack> predicate) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return false;
      } else {
         PlayerInventory inv = mc.player.getInventory();

         for (int i = 0; i < 9; i++) {
            if (predicate.test(inv.getStack(i))) {
               inv.setSelectedSlot(i);
               return true;
            }
         }

         return false;
      }
   }

   public static int findEmptyHotbarSlot() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return -1;
      } else {
         PlayerInventory inv = mc.player.getInventory();

         for (int i = 0; i < 9; i++) {
            if (inv.getStack(i).isEmpty()) {
               return i;
            }
         }

         return -1;
      }
   }
}
