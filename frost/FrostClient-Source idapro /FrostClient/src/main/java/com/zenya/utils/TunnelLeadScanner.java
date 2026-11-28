package com.zenya.utils;

import net.minecraft.client.MinecraftClient;
import net.minecraft.block.Block;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import java.util.*;

/** Budgeted block census; complete chunk snapshots replace old results. No world reads on workers. */
public final class TunnelLeadScanner {
    private final Map<ChunkPos,Map<TunnelBaseSignals.Cell,TunnelBaseSignals.Count>> results=new HashMap<>();
    private final Map<ChunkPos,Long> scanned=new HashMap<>();
    private final Map<Block,Integer> kinds=new HashMap<>();
    private final ArrayDeque<ChunkPos> queue=new ArrayDeque<>();
    private final Map<TunnelBaseSignals.Cell,TunnelBaseSignals.Count> working=new HashMap<>();
    private WorldChunk active;
    private ChunkPos cell;
    private int section,index;
    private long tick;
    private boolean underZero;
    public int family(Block block){return kinds.computeIfAbsent(block,b->TunnelBaseSignals.family(Registries.BLOCK.getId(b).getPath()));}
    public void clear(){results.clear();scanned.clear();queue.clear();working.clear();active=null;cell=null;tick=0;}
    public void mergeInto(Map<TunnelBaseSignals.Cell,TunnelBaseSignals.Count> out){
        for(var map:results.values())map.forEach((c,v)->out.merge(c,v,TunnelBaseSignals.Count::plus));
    }
    public void tick(int radius,boolean onlyUnderZero){
        var mc=MinecraftClient.getInstance();if(mc.world==null||mc.player==null)return;
        if(underZero!=onlyUnderZero){clear();underZero=onlyUnderZero;}
        ++tick;ChunkPos here=mc.player.getChunkPos();
        if(tick%20==1){
            results.keySet().removeIf(c->Math.max(Math.abs(c.x-here.x),Math.abs(c.z-here.z))>radius
                    ||!mc.world.getChunkManager().isChunkLoaded(c.x,c.z));
            scanned.keySet().retainAll(results.keySet());
            Set<ChunkPos> queued=new HashSet<>(queue);List<ChunkPos> next=new ArrayList<>();
            for(int x=here.x-radius;x<=here.x+radius;x++)for(int z=here.z-radius;z<=here.z+radius;z++){
                ChunkPos c=new ChunkPos(x,z);
                if(!c.equals(cell)&&!queued.contains(c)&&tick-scanned.getOrDefault(c,-1000L)>=200
                        &&mc.world.getChunkManager().isChunkLoaded(x,z))next.add(c);
            }
            next.sort(Comparator.<ChunkPos>comparingLong(c->scanned.getOrDefault(c,-1000L))
                    .thenComparingInt(c->Math.abs(c.x-here.x)+Math.abs(c.z-here.z)));
            queue.addAll(next);
        }
        long end=System.nanoTime()+700_000;int reads=0;
        while(reads<4096&&System.nanoTime()<end){
            if(active==null){
                cell=queue.poll();if(cell==null)return;
                if(Math.max(Math.abs(cell.x-here.x),Math.abs(cell.z-here.z))>radius)continue;
                active=mc.world.getChunkManager().getWorldChunk(cell.x,cell.z,false);
                section=index=0;working.clear();if(active==null)continue;
            }
            if(mc.world.getChunkManager().getWorldChunk(cell.x,cell.z,false)!=active){active=null;cell=null;continue;}
            var parts=active.getSectionArray();
            if(section>=parts.length){results.put(cell,Map.copyOf(working));scanned.put(cell,tick);active=null;cell=null;continue;}
            var part=parts[section];int bottom=active.getBottomY()+section*16;
            if(index==0&&(underZero&&bottom>=0||part.isEmpty()||!part.hasAny(s->family(s.getBlock())!=0))){section++;continue;}
            int stop=Math.min(4096,index+32);
            for(;index<stop;index++){
                reads++;int x=index&15,z=(index>>4)&15,y=(index>>8)&15;
                var state=part.getBlockState(x,y,z);int kind=family(state.getBlock());
                if(kind==0)continue;
                var p=new net.minecraft.util.math.BlockPos(cell.x*16+x,bottom+y,cell.z*16+z);
                var be=active.getBlockEntities().get(p);
                // Storage is counted once by the live block-entity census, not in both thresholds.
                if(be!=null&&com.zenya.module.modules.common.ClientModuleTools.isStorage(be))continue;
                TunnelBaseSignals.add(working,p.getX(),p.getY(),p.getZ(),false,kind);
            }
            if(index==4096){section++;index=0;}
        }
    }
}
