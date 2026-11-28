package com.nexonclient.util;

import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.state.property.IntProperty;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public final class BlockHelper {
   private BlockHelper() {
   }

   public static boolean isBlockAt(BlockPos pos, Block block) {
      MinecraftClient mc = MinecraftClient.getInstance();
      return mc.world != null && mc.world.getBlockState(pos).isOf(block);
   }

   private static IntProperty charges() {
      return RespawnAnchorBlock.CHARGES;
   }

   public static boolean isAnchorCharged(BlockPos pos) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world == null) {
         return false;
      } else {
         BlockState state = mc.world.getBlockState(pos);
         return !state.isOf(Blocks.RESPAWN_ANCHOR) ? false : state.get(charges()) > 0;
      }
   }

   public static boolean isAnchorUncharged(BlockPos pos) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.world == null) {
         return false;
      } else {
         BlockState state = mc.world.getBlockState(pos);
         return !state.isOf(Blocks.RESPAWN_ANCHOR) ? false : state.get(charges()) == 0;
      }
   }

   public static void interactBlock(BlockHitResult hit, boolean swing) {
      interactBlock(hit, Hand.MAIN_HAND, swing);
   }

   public static void interactBlock(BlockHitResult hit, Hand hand, boolean swing) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null && mc.interactionManager != null) {
         mc.interactionManager.interactBlock(mc.player, hand, hit);
         if (swing) {
            mc.player.swingHand(hand);
         }
      }
   }
}
