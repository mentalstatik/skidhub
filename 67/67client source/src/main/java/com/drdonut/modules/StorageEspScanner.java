package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.List;
import net.minecraft.block.AbstractFurnaceBlock;
import net.minecraft.block.BarrelBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.BrewingStandBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.EnderChestBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.block.SpawnerBlock;
import net.minecraft.block.TrappedChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos.Mutable;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class StorageEspScanner {

    private static final int maxRadiusChunks;

    private static final int maxCachedContainers;

    private static final float boxExpansion;

    private static final int openedContainerColor;

    private static final ChunkScanCache<StorageBlockLocation> containerCache;

    private static int lastRadiusChunks;

    private static double lastRange;

    private StorageEspScanner() {
    }

    public static void clear() {
        containerCache.clear();
        lastRadiusChunks = -1;
        lastRange = Double.NaN;
    }

    public static int cachedCount() {
        return containerCache.get().size();
    }

    public static long cachedShulkerCount() {
        return containerCache.get().stream().filter(location -> location.type() == StorageType.SHULKER_BOX).count();
    }

    public static void scan(StorageEsp storageEsp) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld world = client.world;
        double range = storageEsp.range.get();
        double rangeSq = range * range;
        int rawRadiusChunks = (int) Math.ceil(range / 16.0) + 1;
        int radiusChunks = Math.min(Math.min(16, rawRadiusChunks), (Integer) client.options.getViewDistance().getValue());
        if (world != null && client.player != null) {
            if (lastRadiusChunks != radiusChunks || Double.compare(lastRange, range) != 0) {
                lastRadiusChunks = radiusChunks;
                lastRange = range;
                containerCache.markDirty();
            }
            containerCache.tick(radiusChunks, (chunk, out, budget) -> scanChunk(chunk, rangeSq, out, budget));
        }
    }

    private static int scanChunk(WorldChunk worldChunk, double rangeSq, List<StorageBlockLocation> out, int maxCount) {
        ClientPlayerEntity player = MinecraftClient.getInstance().player;
        if (player != null && out.size() < maxCount) {
            ChunkSection[] sections = worldChunk.getSectionArray();
            int bottomSectionY = worldChunk.getBottomSectionCoord();
            int startX = worldChunk.getPos().getStartX();
            int startZ = worldChunk.getPos().getStartZ();
            short visitedBlocks = 0;
            for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
                ChunkSection section = sections[sectionIndex];
                if (!section.isEmpty() && section.hasAny(StorageEspScanner::isStorage)) {
                    int sectionY = bottomSectionY + sectionIndex << 4;
                    visitedBlocks = (short) (visitedBlocks + 4096);
                    for (int y = 0; y < 16; y++) {
                        for (int z = 0; z < 16; z++) {
                            for (int x = 0; x < 16; x++) {
                                StorageType storageType = classify(section.getBlockState(x, y, z).getBlock());
                                if (storageType != null) {
                                    int blockX = startX + x;
                                    int blockY = sectionY + y;
                                    int blockZ = startZ + z;
                                    if (!(player.squaredDistanceTo(blockX + 0.5, blockY + 0.5, blockZ + 0.5) > rangeSq)) {
                                        out.add(new StorageBlockLocation(blockX, blockY, blockZ, storageType));
                                        if (out.size() >= maxCount) {
                                            return visitedBlocks;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return visitedBlocks;
        } else {
            return 0;
        }
    }

    public static void render(Immediate immediate, MatrixStack context, Vec3d pos, StorageEsp storageEsp) {
        List<StorageBlockLocation> containers = containerCache.get();
        if (!containers.isEmpty()) {
            MinecraftClient client = MinecraftClient.getInstance();
            ClientWorld world = client.world;
            ClientPlayerEntity entity = client.player;
            if (world != null && entity != null) {
                boolean fullMode = storageEsp.mode.is("Full");
                int highlightAlpha = Math.max(0, Math.min(255, storageEsp.highlightAlpha.getInt()));
                boolean hideOpened = storageEsp.hideOpened();
                double range = storageEsp.range.get();
                double rangeSq = range * range;
                boolean showTracers = storageEsp.tracers.get();
                Mutable mutable = new Mutable();
                long lastChunkKey = Long.MIN_VALUE;
                boolean chunkLoaded = false;
                for (StorageBlockLocation storageBlockLocation : containers) {
                    if (!(entity.squaredDistanceTo(storageBlockLocation.x() + 0.5, storageBlockLocation.y() + 0.5, storageBlockLocation.z() + 0.5) > rangeSq)) {
                        long chunkKey = ChunkPos.toLong(storageBlockLocation.x() >> 4, storageBlockLocation.z() >> 4);
                        if (chunkKey != lastChunkKey) {
                            lastChunkKey = chunkKey;
                            chunkLoaded = world.getChunkManager().isChunkLoaded(storageBlockLocation.x() >> 4, storageBlockLocation.z() >> 4);
                        }
                        BlockState blockState = null;
                        StorageType storageType = storageBlockLocation.type();
                        if (chunkLoaded) {
                            blockState = world.getBlockState(mutable.set(storageBlockLocation.x(), storageBlockLocation.y(), storageBlockLocation.z()));
                            storageType = classify(blockState.getBlock());
                            if (storageType == null) {
                                continue;
                            }
                        }
                        if (storageEsp.isTypeEnabled(storageType)) {
                            boolean opened = storageEsp.isInteracted(storageBlockLocation.x(), storageBlockLocation.y(), storageBlockLocation.z());
                            if (!opened || !hideOpened) {
                                int rgb = opened ? 6579300 : storageEsp.colorFor(storageType) & 16777215;
                                int argb = highlightAlpha << 24 | rgb;
                                double minX = storageBlockLocation.x();
                                double minY = storageBlockLocation.y();
                                double minZ = storageBlockLocation.z();
                                double maxX = minX + 1.0;
                                double maxY = minY + 1.0;
                                double maxZ = minZ + 1.0;
                                if (storageType == StorageType.CHEST || storageType == StorageType.TRAPPED_CHEST || storageType == StorageType.ENDER_CHEST) {
                                    double inset = 0.0625;
                                    minX += inset;
                                    minZ += inset;
                                    maxX -= inset;
                                    maxY -= inset * 2.0;
                                    maxZ -= inset;
                                    if (blockState != null && (storageType == StorageType.CHEST || storageType == StorageType.TRAPPED_CHEST) && blockState.getBlock() instanceof ChestBlock && blockState.get(ChestBlock.CHEST_TYPE) != ChestType.field_12569) {
                                        Direction direction = (Direction) blockState.get(ChestBlock.FACING);
                                        ChestType chestType = (ChestType) blockState.get(ChestBlock.CHEST_TYPE);
                                        Direction facing = chestType == ChestType.field_12574 ? direction.rotateYClockwise() : direction.rotateYCounterclockwise();
                                        switch(facing) {
                                            case field_11039:
                                                minX = storageBlockLocation.x();
                                                break;
                                            case field_11034:
                                                maxX = storageBlockLocation.x() + 1;
                                                break;
                                            case field_11043:
                                                minZ = storageBlockLocation.z();
                                                break;
                                            case field_11035:
                                                maxZ = storageBlockLocation.z() + 1;
                                        }
                                    }
                                }
                                if (fullMode) {
                                    WorldGeometryRenderer.fill(immediate, context, pos, minX - 0.002F, minY - 0.002F, minZ - 0.002F, maxX + 0.002F, maxY + 0.002F, maxZ + 0.002F, argb);
                                } else {
                                    WorldGeometryRenderer.outline(immediate, context, pos, minX, minY, minZ, maxX, maxY, maxZ, argb, 1.0F);
                                }
                                if (showTracers) {
                                    TracerRenderer.add((minX + maxX) * 0.5, (minY + maxY) * 0.5, (minZ + maxZ) * 0.5, -1275068416 | rgb, 1.0F, (float) range);
                                }
                            }
                        }
                    }
                }
                WorldGeometryRenderer.flush(immediate);
            }
        }
    }

    private static boolean isStorage(BlockState blockState) {
        return classify(blockState.getBlock()) != null;
    }

    private static StorageType classify(Block block) {
        if (block instanceof TrappedChestBlock) {
            return StorageType.TRAPPED_CHEST;
        } else if (block instanceof ChestBlock) {
            return StorageType.CHEST;
        } else if (block instanceof EnderChestBlock) {
            return StorageType.ENDER_CHEST;
        } else if (block instanceof ShulkerBoxBlock) {
            return StorageType.SHULKER_BOX;
        } else if (block instanceof BarrelBlock) {
            return StorageType.BARREL;
        } else if (block instanceof SpawnerBlock) {
            return StorageType.SPAWNER;
        } else if (block instanceof HopperBlock) {
            return StorageType.HOPPER;
        } else if (block instanceof AbstractFurnaceBlock) {
            return StorageType.FURNACE;
        } else if (block instanceof BrewingStandBlock) {
            return StorageType.FURNACE;
        } else {
            return block instanceof DispenserBlock ? StorageType.HOPPER : null;
        }
    }

    static {
        openedContainerColor = 6579300;
        boxExpansion = 0.002F;
        maxCachedContainers = 6000;
        maxRadiusChunks = 16;
        containerCache = new ChunkScanCache<>(48, 80000, 20, 6000);
        lastRadiusChunks = -1;
        lastRange = Double.NaN;
    }
}
