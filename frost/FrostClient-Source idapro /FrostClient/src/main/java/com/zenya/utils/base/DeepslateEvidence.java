package com.zenya.utils.base;

import net.minecraft.block.*;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;
import java.util.*;

/** Passive cross-check of chunk snapshots against subsequent server updates below Y8. */
public final class DeepslateEvidence {
    private record Update(BlockState state,long tick) {}
    private final Map<BlockPos,Update> updates=new HashMap<>();
    private final Map<ChunkPos,Long> loaded=new HashMap<>();
    public void clear() {updates.clear();loaded.clear();}
    public void loaded(ChunkPos chunk,long tick) {unload(chunk);loaded.put(chunk,tick);}
    public void ensureLoaded(ChunkPos chunk,long tick) {loaded.putIfAbsent(chunk,tick);}
    public void unload(ChunkPos chunk) {
        loaded.remove(chunk);updates.keySet().removeIf(p -> (p.getX()>>4)==chunk.x && (p.getZ()>>4)==chunk.z);
    }
    public void update(BlockPos pos,BlockState state,long tick) {
        if(pos.getY()>=8) return;
        if(updates.size()>=4096) updates.entrySet().removeIf(e -> tick-e.getValue().tick>600);
        if(updates.size()>=4096) return;
        updates.put(pos.toImmutable(),new Update(state,tick));
    }
    public static boolean rotated(BlockState state,int y) {
        return y<8 && state.isOf(Blocks.DEEPSLATE) && state.get(Properties.AXIS)!=Direction.Axis.Y;
    }
    public int corroborated(Collection<BlockPos> positions,long tick) {
        int matched=0;
        for(BlockPos p:positions) {
            Update update=updates.get(p);
            Long first=loaded.get(new ChunkPos(p));
            if(update!=null && first!=null && update.tick-first>=100 && tick-update.tick<=600
                    && rotated(update.state,p.getY())) matched++;
        }
        return matched;
    }
    public void prune(ChunkPos center,int radius,long tick) {
        loaded.keySet().removeIf(p -> Math.abs(p.x-center.x)>radius || Math.abs(p.z-center.z)>radius);
        updates.entrySet().removeIf(e -> tick-e.getValue().tick>600 || !loaded.containsKey(new ChunkPos(e.getKey())));
    }
}
