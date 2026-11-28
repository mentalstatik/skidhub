package com.nexonclient.modules.combat;

import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.tag.ItemTags;

final class CombatItems {
   private CombatItems() {
   }

   static boolean isSword(ItemStack s) {
      return s.isIn(ItemTags.SWORDS);
   }

   static boolean isAxe(ItemStack s) {
      return s.isIn(ItemTags.AXES);
   }

   static boolean isWeapon(ItemStack s) {
      return isSword(s) || isAxe(s) || s.isOf(Items.MACE) || s.isOf(Items.TRIDENT);
   }
}
