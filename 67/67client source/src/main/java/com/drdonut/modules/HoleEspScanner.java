package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;

public final class HoleEspScanner {

    private static final int scanIntervalTicks;

    private static final int horizontalScanRadius;

    private static final int verticalScanRadius;

    private static final Set<Block> unbreakableBlocks;

    private static volatile List<HoleLocation> holes;

    private static int tickCounter;

    private HoleEspScanner() {
    }

    public static void clear() {
        holes = List.of();
        tickCounter = 0;
    }

    public static void scan(DebugHoleEsp debugHoleEsp) {
        if (tickCounter++ % 10 == 0) {
            MinecraftClient client = MinecraftClient.getInstance();
            ClientWorld world = client.world;
            ClientPlayerEntity entity = client.player;
            if (world != null && entity != null) {
                int holeDepth = debugHoleEsp.depth.is("Any") ? 1 : Integer.parseInt(debugHoleEsp.depth.get());
                BlockPos pos = entity.getBlockPos();
                Mutable mutable = new Mutable();
                ArrayList<HoleLocation> foundHoles = new ArrayList<>();
                for (int offsetX = -16; offsetX <= 16; offsetX++) {
                    for (int offsetZ = -16; offsetZ <= 16; offsetZ++) {
                        for (int offsetY = -6; offsetY <= 6; offsetY++) {
                            int blockX = pos.getX() + offsetX;
                            int blockY = pos.getY() + offsetY;
                            int blockZ = pos.getZ() + offsetZ;
                            if (isHole(world, mutable, blockX, blockY, blockZ, holeDepth)) {
                                foundHoles.add(new HoleLocation(blockX, blockY, blockZ, wallsSafe(world, mutable, blockX, blockY, blockZ)));
                            }
                        }
                    }
                }
                holes = foundHoles;
            }
        }
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, DebugHoleEsp debugHoleEsp) {
        List<HoleLocation> holeList = holes;
        if (!holeList.isEmpty()) {
            int safeColor = debugHoleEsp.safeColor.get();
            int unsafeColor = debugHoleEsp.unsafeColor.get();
            boolean showTracers = debugHoleEsp.tracers.get();
            int fillAlpha = Math.clamp(debugHoleEsp.fillAlpha.getInt(), 0, 255);
            for (HoleLocation holeLocation : holeList) {
                int holeColor = holeLocation.safe() ? safeColor : unsafeColor;
                WorldGeometryRenderer.gradientHole(immediate, context, pos, holeLocation.x(), holeLocation.y(), holeLocation.z(), holeLocation.x() + 1, holeLocation.y() + 1, holeLocation.z() + 1, holeColor & 16777215, fillAlpha);
                if (showTracers) {
                    TracerRenderer.add(holeLocation.x() + 0.5, holeLocation.y() + 1.0, holeLocation.z() + 0.5, -1275068416 | holeColor & 16777215, 1.0F, 16.0F);
                }
            }
            WorldGeometryRenderer.flush(immediate);
        }
    }

    private static boolean isHole(ClientWorld world, Mutable mutable, int x, int y, int z, int depth) {
        if (!world.getBlockState(mutable.set(x, y - 1, z)).blocksMovement()) {
            return false;
        }
        for (int index = 0; index < depth; index++) {
            if (!world.getBlockState(mutable.set(x, y + index, z)).isAir()) {
                return false;
            }
        }
        return world.getBlockState(mutable.set(x + 1, y, z)).blocksMovement() && world.getBlockState(mutable.set(x - 1, y, z)).blocksMovement() && world.getBlockState(mutable.set(x, y, z + 1)).blocksMovement() && world.getBlockState(mutable.set(x, y, z - 1)).blocksMovement();
    }

    private static boolean wallsSafe(ClientWorld world, Mutable mutable, int x, int y, int z) {
        return isUnbreakable(world.getBlockState(mutable.set(x, y - 1, z))) && isUnbreakable(world.getBlockState(mutable.set(x + 1, y, z))) && isUnbreakable(world.getBlockState(mutable.set(x - 1, y, z))) && isUnbreakable(world.getBlockState(mutable.set(x, y, z + 1))) && isUnbreakable(world.getBlockState(mutable.set(x, y, z - 1)));
    }

    private static boolean isUnbreakable(BlockState blockState) {
        return unbreakableBlocks.contains(blockState.getBlock());
    }

    static {
        verticalScanRadius = 6;
        horizontalScanRadius = 16;
        scanIntervalTicks = 10;
        unbreakableBlocks = Set.of(Blocks.field_10540, Blocks.field_22423, Blocks.field_9987, Blocks.field_23152, Blocks.field_38420);
        holes = List.of();
    }
}
