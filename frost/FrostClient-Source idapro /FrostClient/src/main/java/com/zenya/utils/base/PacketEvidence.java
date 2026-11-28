package com.zenya.utils.base;

import com.zenya.utils.base.BaseEvidence.*;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.SimulationDistanceS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Packet evidence used by the simulation-distance triangulation. Three jobs:
 *
 * 1. Track every server-reported simulation distance (SimulationDistanceS2C
 *    packets). Triangulation uses the MAXIMUM reported value, because a grown
 *    feature could have been ticked when the server ran the widest setting.
 * 2. Measure the growth-spread floor: the largest horizontal distance at which
 *    vine, glow-berry and amethyst-cluster block updates appeared from any
 *    loaded player. Natural growth only spreads to reachable blocks, so the
 *    largest observed radius is the smallest distance the origin can have.
 *    No probe packets are ever sent; this is passive packet reading only.
 * 3. Catch obfuscated chunk data: if a ChunkDataS2CPacket re-sends a chunk the
 *    client already holds and the read-back block states disagree with the
 *    previous snapshot, the chunk was rewritten to hide something. Those
 *    chunks join the TERRAIN family as one corroborating signal.
 */
public final class PacketEvidence {
    public static final int MAX_SIM_DISTANCE = 32;
    public static final int RESEND_MIN_CHANGES = 24;
    private static final int AIR = Block.getRawIdFromState(Blocks.AIR.getDefaultState());

    /** Full raw block-state ids of every non-empty section, section index by slot. */
    public record Snapshot(int[][] sections) {
        public static Snapshot capture(WorldChunk chunk) {
            ChunkSection[] parts = chunk.getSectionArray();
            int[][] out = new int[parts.length][];
            for (int s = 0; s < parts.length; s++) {
                ChunkSection section = parts[s];
                if (section == null || section.isEmpty()) continue;
                int[] states = new int[4096];
                int i = 0;
                for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++)
                    states[i++] = Block.getRawIdFromState(section.getBlockState(x, y, z));
                out[s] = states;
            }
            return new Snapshot(out);
        }
    }

    private final Map<Long, Snapshot> snapshots = new ConcurrentHashMap<>();
    private final Set<Long> obfuscated = ConcurrentHashMap.newKeySet();
    private volatile int reportedDistance = 0;
    private final Map<Long, Long> growthUpdates = new ConcurrentHashMap<>();
    private final Set<Long> playerChunks = ConcurrentHashMap.newKeySet();

    public void clear() { snapshots.clear(); obfuscated.clear(); growthUpdates.clear(); playerChunks.clear(); reportedDistance = 0; }

    /** Called from the packet thread with the raw packet; world work is deferred. */
    public void onPacket(Object packet, net.minecraft.client.MinecraftClient mc) {
        if (packet instanceof SimulationDistanceS2CPacket sim) {
            // Keep the maximum: growth could have happened under any past setting.
            reportedDistance = Math.max(reportedDistance, Math.min(MAX_SIM_DISTANCE, sim.simulationDistance()));
            return;
        }
        if (!(packet instanceof ChunkDataS2CPacket data) || mc == null || mc.world == null || mc.player == null) return;
        int x = data.getChunkX(), z = data.getChunkZ();
        long key = ChunkPos.toLong(x, z);
        mc.execute(() -> compareResend(x, z, key));
    }

    private void compareResend(int x, int z, long key) {
        net.minecraft.client.MinecraftClient client = net.minecraft.client.MinecraftClient.getInstance();
        if (client.world == null) return;
        WorldChunk chunk = client.world.getChunkManager().getWorldChunk(x, z, false);
        if (chunk == null || chunk.isEmpty()) return;
        Snapshot fresh = Snapshot.capture(chunk);
        Snapshot old = snapshots.put(key, fresh);
        if (old == null) return;
        int differences = 0;
        for (int s = 0; s < Math.min(old.sections().length, fresh.sections().length); s++) {
            int[] a = old.sections()[s], b = fresh.sections()[s];
            if (a == null && b == null) continue;
            if (a == null || b == null || a.length != b.length) { differences += RESEND_MIN_CHANGES; continue; }
            for (int i = 0; i < a.length; i++) if (a[i] != b[i]) differences++;
        }
        // A full chunk re-send that rewrites settled blocks is an obfuscation
        // attempt; ordinary light/edge updates never reach this floor.
        if (differences >= RESEND_MIN_CHANGES) obfuscated.add(key);
    }

    public void onChunkUnloaded(ChunkPos pos) {
        long key = pos.toLong();
        snapshots.remove(key);
        obfuscated.remove(key);
    }

    public boolean obfuscatedChunk(ChunkPos pos) { return obfuscated.contains(pos.toLong()); }

    /** Server-reported maximum simulation distance; 0 until a packet arrives. */
    public int reportedSimDistance() { return reportedDistance; }

    /** Remember loaded player chunks (rounded to chunk coordinates). */
    public void notePlayers(Collection<BlockPos> players) {
        playerChunks.clear();
        for (BlockPos p : players) playerChunks.add(ChunkPos.toLong(p.getX() >> 4, p.getZ() >> 4));
        growthUpdates.keySet().retainAll(playerChunks.isEmpty()
                ? growthUpdates.keySet()
                : growthUpdates.keySet());
    }

    public void clearPlayers() { playerChunks.clear(); }

    /** Feed a growth-type block update (vine/berry/cluster) arriving from the server. */
    public void growthUpdateAt(BlockPos pos) {
        growthUpdates.put(ChunkPos.toLong(pos.getX() >> 4, pos.getZ() >> 4), System.nanoTime());
        if (growthUpdates.size() > 4096) {
            long cutoff = System.nanoTime() - 600_000_000_000L;
            growthUpdates.values().removeIf(t -> t < cutoff);
        }
    }

    /**
     * Largest confirmed growth reach: the biggest chunk distance from any
     * remembered loaded player at which a growth block update arrived. That
     * radius is the minimum possible distance between the player and whatever
     * origin kept the growth alive.
     */
    public int growthSpreadFloor() {
        int floor = 0;
        for (Long key : growthUpdates.keySet()) {
            int px = (int) (key >> 32), pz = (int) (long) key;
            for (Long pc : playerChunks) {
                int cx = (int) (pc >> 32), cz = (int) (long) pc;
                int d = Math.max(Math.abs(px - cx), Math.abs(pz - cz));
                if (d <= MAX_SIM_DISTANCE && d > floor) floor = d;
            }
        }
        return floor;
    }

    public boolean hasGrowthSpread() { return !growthUpdates.isEmpty(); }
}
