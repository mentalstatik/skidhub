package com.drdonut.modules;

import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;

public final class RespawnAnchorInteraction {

    private RespawnAnchorInteraction() {
    }

    public static boolean isBlockAt(BlockPos pos, Block block) {
        MinecraftClient client = MinecraftClient.getInstance();
        return client.world != null && client.world.getBlockState(pos).isOf(block);
    }

    public static boolean isChargedRespawnAnchor(BlockPos pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        return isBlockAt(pos, Blocks.field_23152) && (Integer) client.world.getBlockState(pos).get(RespawnAnchorBlock.CHARGES) != 0;
    }

    public static boolean isUnchargedRespawnAnchor(BlockPos pos) {
        MinecraftClient client = MinecraftClient.getInstance();
        return isBlockAt(pos, Blocks.field_23152) && (Integer) client.world.getBlockState(pos).get(RespawnAnchorBlock.CHARGES) == 0;
    }

    public static void interactMainHand(BlockHitResult blockHitResult, boolean enabled) {
        interactWithBlock(blockHitResult, Hand.field_5808, enabled);
    }

    public static void interactWithBlock(BlockHitResult hitResult, Hand hand, boolean enabled) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            ActionResult actionResult = client.interactionManager.interactBlock(client.player, hand, hitResult);
            if (actionResult.isAccepted() && enabled) {
                client.player.swingHand(hand);
            }
        }
    }
}
