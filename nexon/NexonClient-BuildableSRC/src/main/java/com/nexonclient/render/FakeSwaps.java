package com.nexonclient.render;

import com.nexonclient.modules.render.AntiBaseLeakModule;
import com.nexonclient.modules.visuals.FakeSpawnerModule;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

public final class FakeSwaps {
   private FakeSwaps() {
   }

   public static Block blockFor(BlockState state) {
      Block hidden = AntiBaseLeakModule.hide(state.getBlock());
      if (hidden != null) {
         return hidden;
      } else {
         return FakeSpawnerModule.active() != null && state.isOf(Blocks.YELLOW_STAINED_GLASS) ? Blocks.SPAWNER : null;
      }
   }

   public static ItemStack itemFor(ItemStack stack) {
      if (stack != null && !stack.isEmpty()) {
         FakeSpawnerModule spawner = FakeSpawnerModule.active();
         return spawner != null && stack.isOf(Items.YELLOW_STAINED_GLASS) ? spawner.spawnerStack() : null;
      } else {
         return null;
      }
   }

   public static void reloadChunks() {
      try {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc != null && mc.worldRenderer != null) {
            mc.worldRenderer.reload();
         }
      } catch (Throwable var1) {
      }
   }
}
