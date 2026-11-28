package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;

public final class ChunkScanCache<H> {

    private final int maxChunksPerTick;

    private final int maxBlocksPerTick;

    private final int rescanCooldownTicks;

    private final int maxResults;

    private volatile List<H> publishedResults = List.of();

    private Map<Long, List<H>> stableResultsByChunk = new LinkedHashMap<>();

    private Map<Long, List<H>> buildingResultsByChunk = new LinkedHashMap<>();

    private Set<Long> visitedBuildingChunks = new HashSet<>();

    private int buildingResultCount;

    private int nextOffsetIndex;

    private int[] orderedChunkOffsets = new int[0];

    private int radiusChunks = -1;

    private int centerChunkX = Integer.MIN_VALUE;

    private int centerChunkZ = Integer.MIN_VALUE;

    private int cooldownTicks;

    private boolean dirty;

    private boolean sweeping;

    private ClientWorld world;

    public ChunkScanCache(int maxChunksPerTick, int maxBlocksPerTick, int rescanCooldownTicks, int maxResults) {
        this.maxChunksPerTick = maxChunksPerTick;
        this.maxBlocksPerTick = maxBlocksPerTick;
        this.rescanCooldownTicks = rescanCooldownTicks;
        this.maxResults = maxResults;
    }

    public List<H> get() {
        return this.publishedResults;
    }

    public void markDirty() {
        this.dirty = true;
    }

    public void clear() {
        this.publishedResults = List.of();
        this.stableResultsByChunk = new LinkedHashMap<>();
        this.buildingResultsByChunk = new LinkedHashMap<>();
        this.visitedBuildingChunks = new HashSet<>();
        this.buildingResultCount = 0;
        this.nextOffsetIndex = 0;
        this.cooldownTicks = 0;
        this.dirty = false;
        this.sweeping = false;
        this.centerChunkX = this.centerChunkZ = Integer.MIN_VALUE;
        this.world = null;
    }

    public void tick(int radiusChunks, ChunkScanner<H> scanner) {
        MinecraftClient client = MinecraftClient.getInstance();
        ClientWorld clientWorld = client.world;
        ClientPlayerEntity player = client.player;
        if (clientWorld != null && player != null) {
            if (this.world != clientWorld) {
                this.clear();
                this.world = clientWorld;
                this.dirty = true;
            }
            if (this.radiusChunks != radiusChunks) {
                this.ensureOrder(radiusChunks);
                this.dirty = true;
            }
            int playerChunkX = player.getChunkPos().x;
            int playerChunkZ = player.getChunkPos().z;
            boolean chunkChanged = playerChunkX != this.centerChunkX || playerChunkZ != this.centerChunkZ;
            if (!this.sweeping) {
                if (!this.dirty && !chunkChanged && this.cooldownTicks > 0) {
                    this.cooldownTicks--;
                    return;
                }
                this.startSweep(playerChunkX, playerChunkZ);
            } else if (this.dirty || chunkChanged) {
                this.startSweep(playerChunkX, playerChunkZ);
            }
            int scannedChunks = 0;
            for (int scannedBlocks = 0; this.nextOffsetIndex < this.orderedChunkOffsets.length && scannedChunks < this.maxChunksPerTick && scannedBlocks < this.maxBlocksPerTick; scannedChunks++) {
                int packedOffset = this.orderedChunkOffsets[this.nextOffsetIndex++];
                short offsetX = (short) (packedOffset >> 16);
                short offsetZ = (short) (packedOffset & 65535);
                int chunkX = this.centerChunkX + offsetX;
                int chunkZ = this.centerChunkZ + offsetZ;
                long chunkKey = ChunkPos.toLong(chunkX, chunkZ);
                int remaining = this.maxResults - this.buildingResultCount;
                if (remaining <= 0) {
                    this.visitedBuildingChunks.add(chunkKey);
                } else if (clientWorld.getChunkManager().isChunkLoaded(chunkX, chunkZ)) {
                    this.visitedBuildingChunks.add(chunkKey);
                    ArrayList<H> found = new ArrayList<>();
                    scannedBlocks += scanner.scan(clientWorld.getChunk(chunkX, chunkZ), found, remaining);
                    if (!found.isEmpty()) {
                        List chunkResults = List.copyOf(found);
                        this.buildingResultsByChunk.put(chunkKey, chunkResults);
                        this.buildingResultCount = this.buildingResultCount + chunkResults.size();
                    }
                }
            }
            this.publishMerged();
            if (this.nextOffsetIndex >= this.orderedChunkOffsets.length) {
                this.commitBuilding();
                this.trimStableToCurrentArea();
                this.publishStable();
                this.buildingResultsByChunk = new LinkedHashMap<>();
                this.visitedBuildingChunks = new HashSet<>();
                this.buildingResultCount = 0;
                this.sweeping = false;
                this.cooldownTicks = this.rescanCooldownTicks;
            }
        }
    }

    private void startSweep(int centerX, int centerZ) {
        if (this.sweeping) {
            this.commitBuilding();
        }
        this.centerChunkX = centerX;
        this.centerChunkZ = centerZ;
        this.trimStableToCurrentArea();
        this.nextOffsetIndex = 0;
        this.buildingResultsByChunk = new LinkedHashMap<>();
        this.visitedBuildingChunks = new HashSet<>();
        this.buildingResultCount = 0;
        this.cooldownTicks = 0;
        this.dirty = false;
        this.sweeping = true;
    }

    private void commitBuilding() {
        for (long chunkKey : this.visitedBuildingChunks) {
            this.stableResultsByChunk.remove(chunkKey);
        }
        this.stableResultsByChunk.putAll(this.buildingResultsByChunk);
    }

    private void trimStableToCurrentArea() {
        if (!this.stableResultsByChunk.isEmpty()) {
            LinkedHashMap trimmed = new LinkedHashMap();
            int keptCount = 0;
            for (int packedOffset : this.orderedChunkOffsets) {
                short offsetX = (short) (packedOffset >> 16);
                short offsetZ = (short) (packedOffset & 65535);
                long chunkKey = ChunkPos.toLong(this.centerChunkX + offsetX, this.centerChunkZ + offsetZ);
                List results = this.stableResultsByChunk.get(chunkKey);
                if (results != null && !results.isEmpty()) {
                    int remaining = this.maxResults - keptCount;
                    if (remaining <= 0) {
                        break;
                    }
                    List kept = results.size() <= remaining ? results : List.copyOf(results.subList(0, remaining));
                    trimmed.put(chunkKey, kept);
                    keptCount += kept.size();
                }
            }
            this.stableResultsByChunk = trimmed;
        }
    }

    private void publishMerged() {
        ArrayList<H> merged = new ArrayList<>(Math.min(this.maxResults, this.buildingResultCount + this.publishedResults.size()));
        this.append(merged, this.buildingResultsByChunk.values());
        if (merged.size() < this.maxResults) {
            for (Entry stableEntry : this.stableResultsByChunk.entrySet()) {
                long chunkKey = (Long) stableEntry.getKey();
                if (!this.visitedBuildingChunks.contains(chunkKey) && this.insideCurrentRadius(chunkKey)) {
                    this.append(merged, (List<H>) stableEntry.getValue());
                    if (merged.size() >= this.maxResults) {
                        break;
                    }
                }
            }
        }
        this.publishedResults = merged.isEmpty() ? List.of() : List.copyOf(merged);
    }

    private void publishStable() {
        ArrayList<H> stable = new ArrayList<>(Math.min(this.maxResults, this.publishedResults.size()));
        this.append(stable, this.stableResultsByChunk.values());
        this.publishedResults = stable.isEmpty() ? List.of() : List.copyOf(stable);
    }

    private void append(List<H> target, Iterable<? extends List<H>> sources) {
        for (List<H> source : sources) {
            this.append(target, source);
            if (target.size() >= this.maxResults) {
                return;
            }
        }
    }

    private void append(List<H> target, List<H> source) {
        int remaining = this.maxResults - target.size();
        if (remaining > 0) {
            if (source.size() <= remaining) {
                target.addAll(source);
            } else {
                target.addAll(source.subList(0, remaining));
            }
        }
    }

    private boolean insideCurrentRadius(long chunkKey) {
        int chunkX = (int) chunkKey;
        int chunkZ = (int) (chunkKey >>> 32);
        return Math.abs(chunkX - this.centerChunkX) <= this.radiusChunks && Math.abs(chunkZ - this.centerChunkZ) <= this.radiusChunks;
    }

    private void ensureOrder(int radius) {
        if (this.radiusChunks != radius) {
            int side = 2 * radius + 1;
            Integer[] offsets = new Integer[side * side];
            int offsetIndex = 0;
            for (int offsetX = -radius; offsetX <= radius; offsetX++) {
                for (int offsetZ = -radius; offsetZ <= radius; offsetZ++) {
                    offsets[offsetIndex++] = (offsetX & 65535) << 16 | offsetZ & 65535;
                }
            }
            Arrays.sort(offsets, (left, right) -> {
                short leftX = (short) (left >> 16);
                short leftZ = (short) (left & 65535);
                short rightX = (short) (right >> 16);
                short rightZ = (short) (right & 65535);
                return Integer.compare(leftX * leftX + leftZ * leftZ, rightX * rightX + rightZ * rightZ);
            });
            int[] ordered = new int[offsets.length];
            for (int copyIndex = 0; copyIndex < offsets.length; copyIndex++) {
                ordered[copyIndex] = offsets[copyIndex];
            }
            this.orderedChunkOffsets = ordered;
            this.radiusChunks = radius;
        }
    }
}
