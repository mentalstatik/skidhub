package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.LongConsumer;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.ChunkSectionPos;
import net.minecraft.world.World;

public final class ServerLightCache {

    public static final int growthMinimumY;

    public static final int growthMaximumY;

    public static final int amethystMinimumY;

    public static final int amethystMaximumY;

    private static final boolean debugLogging;

    private static final int minimumTrackedY;

    private static final int maximumTrackedY;

    private static final int minimumTrackedSectionY;

    private static final int maximumTrackedSectionY;

    private static final ServerLightCache instance;

    private final ConcurrentHashMap<Long, byte[]> sectionLightData = new ConcurrentHashMap<>();

    private final Set<Long> emptyLightSections = ConcurrentHashMap.newKeySet();

    private final ConcurrentHashMap<Long, short[]> lightRungIndices = new ConcurrentHashMap<>();

    private final Set<Long> dirtyChunks = ConcurrentHashMap.newKeySet();

    private final List<LongConsumer> dirtyListeners = new CopyOnWriteArrayList<>();

    private ServerLightCache() {
    }

    public static ServerLightCache get() {
        return instance;
    }

    public void clear() {
        this.sectionLightData.clear();
        this.emptyLightSections.clear();
        this.lightRungIndices.clear();
        this.dirtyChunks.clear();
    }

    public boolean consumeDirty(int x, int y) {
        return this.dirtyChunks.remove(ChunkPos.toLong(x, y));
    }

    public void addDirtyListener(LongConsumer longConsumer) {
        this.dirtyListeners.add(longConsumer);
    }

    public void markDirty(int chunkX, int chunkZ) {
        long packedChunk = ChunkPos.toLong(chunkX, chunkZ);
        this.dirtyChunks.add(packedChunk);
        for (LongConsumer listener : this.dirtyListeners) {
            listener.accept(packedChunk);
        }
    }

    public void ingest(int chunkX, int chunkZ, LightData lightData, World world) {
        if (world != null) {
            int bottomSectionY = world.getBottomSectionCoord() - 1;
            BitSet initializedBlockMask = lightData.getInitedBlock();
            BitSet uninitedBlockMask = lightData.getUninitedBlock();
            List blockNibbles = lightData.getBlockNibbles();
            int nibbleIndex = 0;
            boolean changed = false;
            for (int blockIndex = initializedBlockMask.nextSetBit(0); blockIndex >= 0; blockIndex = initializedBlockMask.nextSetBit(blockIndex + 1)) {
                byte[] nibbles = nibbleIndex < blockNibbles.size() ? (byte[]) blockNibbles.get(nibbleIndex) : null;
                nibbleIndex++;
                int sectionY = bottomSectionY + blockIndex;
                if (nibbles != null && nibbles.length == 2048 && sectionY >= minimumTrackedSectionY && sectionY <= maximumTrackedSectionY) {
                    long sectionKey = ChunkSectionPos.asLong(chunkX, sectionY, chunkZ);
                    this.emptyLightSections.remove(sectionKey);
                    this.sectionLightData.put(sectionKey, (byte[]) nibbles.clone());
                    int rungCount = this.cacheLightRungs(sectionKey, nibbles);
                    if (debugLogging && rungCount > 0) {
                        SixSevenClient.LOGGER.info("[sus-light] section ({},{},{}): {} light-4/5 positions", new Object[] { chunkX, sectionY, chunkZ, rungCount });
                    }
                    changed = true;
                }
            }
            for (int uninitedIndex = uninitedBlockMask.nextSetBit(0); uninitedIndex >= 0; uninitedIndex = uninitedBlockMask.nextSetBit(uninitedIndex + 1)) {
                int clearedSectionY = bottomSectionY + uninitedIndex;
                if (clearedSectionY >= minimumTrackedSectionY && clearedSectionY <= maximumTrackedSectionY) {
                    long clearedSectionKey = ChunkSectionPos.asLong(chunkX, clearedSectionY, chunkZ);
                    this.lightRungIndices.remove(clearedSectionKey);
                    this.sectionLightData.remove(clearedSectionKey);
                    this.emptyLightSections.add(clearedSectionKey);
                    changed = true;
                }
            }
            if (changed) {
                this.markDirty(chunkX, chunkZ);
            }
        }
    }

    public int serverBlockLight(int x, int y, int z) {
        if (y >= minimumTrackedY && y <= maximumTrackedY) {
            long sectionKey = ChunkSectionPos.asLong(ChunkSectionPos.getSectionCoord(x), ChunkSectionPos.getSectionCoord(y), ChunkSectionPos.getSectionCoord(z));
            byte[] nibbles = this.sectionLightData.get(sectionKey);
            if (nibbles == null) {
                return this.emptyLightSections.contains(sectionKey) ? 0 : -1;
            }
            int packedIndex = (y & 15) << 8 | (z & 15) << 4 | x & 15;
            int packedByte = nibbles[packedIndex >> 1] & 255;
            return (packedIndex & 1) == 0 ? packedByte & 15 : packedByte >> 4 & 15;
        } else {
            return -1;
        }
    }

    public boolean isServerLight5(int x, int y, int z) {
        return this.serverBlockLight(x, y, z) == 5;
    }

    private int cacheLightRungs(long sectionKey, byte[] nibbles) {
        short[] rungs = null;
        int count = 0;
        for (int blockIndex = 0; blockIndex < 4096; blockIndex++) {
            int packedByte = nibbles[blockIndex >> 1] & 255;
            int lightLevel = (blockIndex & 1) == 0 ? packedByte & 15 : packedByte >> 4 & 15;
            if (lightLevel == 4 || lightLevel == 5) {
                if (rungs == null) {
                    rungs = new short[16];
                } else if (count == rungs.length) {
                    rungs = Arrays.copyOf(rungs, rungs.length * 2);
                }
                rungs[count++] = (short) blockIndex;
            }
        }
        if (count == 0) {
            this.lightRungIndices.remove(sectionKey);
        } else {
            this.lightRungIndices.put(sectionKey, Arrays.copyOf(rungs, count));
        }
        return count;
    }

    public List<BlockPos> light5Positions(int chunkX, int chunkZ) {
        ArrayList positions = null;
        int originX = chunkX << 4;
        int originZ = chunkZ << 4;
        for (int sectionY = minimumTrackedSectionY; sectionY <= maximumTrackedSectionY; sectionY++) {
            short[] rungs = this.lightRungIndices.get(ChunkSectionPos.asLong(chunkX, sectionY, chunkZ));
            if (rungs != null) {
                int sectionBaseY = sectionY << 4;
                for (short packedRung : rungs) {
                    int rung = packedRung & '\uffff';
                    int y = sectionBaseY + (rung >> 8);
                    if (y >= -12 && y <= 80) {
                        int x = originX + (rung & 15);
                        int z = originZ + (rung >> 4 & 15);
                        if (this.serverBlockLight(x, y, z) == 5) {
                            if (positions == null) {
                                positions = new ArrayList();
                            }
                            positions.add(new BlockPos(x, y, z));
                        }
                    }
                }
            }
        }
        return positions == null ? List.of() : positions;
    }

    public List<LightRungEntry> lightRungPositions(int chunkX, int chunkZ, int minY, int maxY) {
        ArrayList found = null;
        int originX = chunkX << 4;
        int originZ = chunkZ << 4;
        int minSectionY = Math.max(minimumTrackedSectionY, ChunkSectionPos.getSectionCoord(minY));
        int maxSectionY = Math.min(maximumTrackedSectionY, ChunkSectionPos.getSectionCoord(maxY));
        for (int sectionY = minSectionY; sectionY <= maxSectionY; sectionY++) {
            short[] rungs = this.lightRungIndices.get(ChunkSectionPos.asLong(chunkX, sectionY, chunkZ));
            if (rungs != null) {
                int sectionBaseY = sectionY << 4;
                for (short packedRung : rungs) {
                    int rung = packedRung & '\uffff';
                    int y = sectionBaseY + (rung >> 8);
                    if (y >= minY && y <= maxY) {
                        int x = originX + (rung & 15);
                        int z = originZ + (rung >> 4 & 15);
                        int lightLevel = this.serverBlockLight(x, y, z);
                        if (lightLevel == 4 || lightLevel == 5) {
                            if (found == null) {
                                found = new ArrayList();
                            }
                            found.add(new LightRungEntry(new BlockPos(x, y, z), lightLevel));
                        }
                    }
                }
            }
        }
        return found == null ? List.of() : found;
    }

    public void injectForTest(int x, int y, int z, int lightLevel) {
        int sectionX = ChunkSectionPos.getSectionCoord(x);
        int sectionZ = ChunkSectionPos.getSectionCoord(z);
        long sectionKey = ChunkSectionPos.asLong(sectionX, ChunkSectionPos.getSectionCoord(y), sectionZ);
        this.emptyLightSections.remove(sectionKey);
        byte[] nibbles = this.sectionLightData.computeIfAbsent(sectionKey, ignored -> new byte[2048]);
        int packedIndex = (y & 15) << 8 | (z & 15) << 4 | x & 15;
        int byteIndex = packedIndex >> 1;
        int bitShift = (packedIndex & 1) * 4;
        nibbles[byteIndex] = (byte) (nibbles[byteIndex] & ~(15 << bitShift) | (lightLevel & 15) << bitShift);
        this.cacheLightRungs(sectionKey, nibbles);
        this.markDirty(sectionX, sectionZ);
    }

    public boolean hasChunk(int chunkX, int chunkZ) {
        for (int sectionY = minimumTrackedSectionY; sectionY <= maximumTrackedSectionY; sectionY++) {
            long sectionKey = ChunkSectionPos.asLong(chunkX, sectionY, chunkZ);
            if (this.sectionLightData.containsKey(sectionKey) || this.emptyLightSections.contains(sectionKey)) {
                return true;
            }
        }
        return false;
    }

    static {
        amethystMaximumY = 31;
        amethystMinimumY = -60;
        growthMaximumY = 80;
        growthMinimumY = -12;
        debugLogging = Boolean.getBoolean("sixseven.sus.debug");
        minimumTrackedY = Math.min(-12, -60);
        maximumTrackedY = Math.max(80, 31);
        minimumTrackedSectionY = ChunkSectionPos.getSectionCoord(minimumTrackedY);
        maximumTrackedSectionY = ChunkSectionPos.getSectionCoord(maximumTrackedY);
        instance = new ServerLightCache();
    }
}
