package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

public class BurrowModule extends Module {
   public final BooleanSetting strictMode = this.addSetting(new BooleanSetting("Strict mode", false));
   public final BooleanSetting antiCrystal = this.addSetting(new BooleanSetting("Anti crystal", true));

   public BurrowModule() {
      super("Burrow", "COMBAT", "Places a block on your position.");
   }

   @Override
   public void onTick() {
   }

   public void burrow(MinecraftClient mc) {
      if (mc.player != null && mc.interactionManager != null && mc.world != null) {
         ClientPlayerEntity player = mc.player;
         int blockSlot = this.findBlockSlot(mc);
         if (blockSlot != -1) {
            int previousSlot = mc.player.getInventory().getSelectedSlot();
            mc.player.getInventory().setSelectedSlot(blockSlot);
            BlockPos pos = player.getBlockPos();
            if (!mc.world.isAir(pos)) {
               mc.player.getInventory().setSelectedSlot(previousSlot);
            } else {
               if (mc.world.isAir(pos)) {
                  Direction side = Direction.UP;
                  Vec3d hitPos = Vec3d.ofBottomCenter(pos);
                  BlockHitResult hitResult = new BlockHitResult(hitPos, side, pos, false);
                  mc.interactionManager.interactBlock(player, Hand.MAIN_HAND, hitResult);
                  if (this.antiCrystal.get()) {
                     player.setSneaking(true);
                  }

                  mc.player.getInventory().setSelectedSlot(previousSlot);
                  if (this.antiCrystal.get()) {
                     player.setSneaking(false);
                  }
               }
            }
         }
      }
   }

   private int findBlockSlot(MinecraftClient mc) {
      for (int i = 0; i < 9; i++) {
         ItemStack stack = mc.player.getInventory().getStack(i);
         if (!stack.isEmpty() && stack.getItem() instanceof BlockItem) {
            Block block = ((BlockItem)stack.getItem()).getBlock();
            if (block == Blocks.OBSIDIAN || block == Blocks.NETHERITE_BLOCK || block == Blocks.CRYING_OBSIDIAN || block == Blocks.ENDER_CHEST) {
               return i;
            }
         }
      }

      return -1;
   }
}
