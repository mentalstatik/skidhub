package dev.sober.modules;

import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

final class CombatItems {
   private CombatItems() {
   }

   static boolean isWeapon(ItemStack stack) {
      return stack.isIn(ItemTags.SWORDS) || stack.isIn(ItemTags.AXES) || stack.isOf(Items.MACE) || stack.isOf(Items.TRIDENT);
   }

   static int hotbarSlot(Predicate<ItemStack> wanted) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player == null) {
         return -1;
      }

      for (int i = 0; i < 9; i++) {
         if (wanted.test(mc.player.getInventory().getStack(i))) {
            return i;
         }
      }

      return -1;
   }
}
