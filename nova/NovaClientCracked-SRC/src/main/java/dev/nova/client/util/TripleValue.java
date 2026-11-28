package dev.nova.client.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Rarity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;

public final class TripleValue {
   private static final TripleValue A;

   public static TripleValue E() {
      return A;
   }

   public boolean A() {
      return false;
   }

   public void A(Runnable var1) {
      if (var1 != null) {
         var1.run();
      }
   }

   public boolean A(ItemStack var1) {
      return false;
   }

   public ItemStack B(ItemStack var1) {
      return var1;
   }

   public Text D() {
      return null;
   }

   public Rarity B() {
      return null;
   }

   public BlockState A(BlockPos var1, BlockState var2) {
      return var2;
   }

   public boolean A(BlockState var1) {
      return false;
   }

   public BlockState B(BlockState var1) {
      return var1;
   }

   public Float A(BlockState var1, PlayerEntity var2, BlockView var3, BlockPos var4) {
      return null;
   }

   public Block C() {
      return Blocks.AIR;
   }

   public Block F() {
      return Blocks.AIR;
   }

   static {
      TripleValue var0 = new TripleValue();
      A = var0;
   }
}
