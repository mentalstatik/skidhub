package dev.sober.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;

public final class InvUtil {
   private static final MinecraftClient mc = MinecraftClient.getInstance();

   private InvUtil() {
   }

   public static int count(Item item) {
      if (mc.player == null) {
         return 0;
      }

      int count = 0;

      for (int i = 0; i < 36; i++) {
         ItemStack stack = mc.player.getInventory().getStack(i);
         if (stack.isOf(item)) {
            count += stack.getCount();
         }
      }

      return count;
   }

   public static boolean has(Item item) {
      return find(item, 0, 35) != -1;
   }

   public static int findHotbar(Item item) {
      return find(item, 0, 8);
   }

   public static int findMain(Item item) {
      return find(item, 9, 35);
   }

   private static int find(Item item, int from, int to) {
      if (mc.player == null) {
         return -1;
      }

      for (int i = from; i <= to; i++) {
         if (mc.player.getInventory().getStack(i).isOf(item)) {
            return i;
         }
      }

      return -1;
   }

   public static void select(int hotbarSlot) {
      if (mc.player != null) {
         mc.player.getInventory().setSelectedSlot(hotbarSlot);
      }
   }

   public static void moveToHotbar(int inventorySlot, int hotbarSlot) {
      if (mc.player != null && mc.interactionManager != null) {
         int screenSlot = inventorySlot < 9 ? inventorySlot + 36 : inventorySlot;
         mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, screenSlot, hotbarSlot, SlotActionType.SWAP, mc.player);
      }
   }
}
