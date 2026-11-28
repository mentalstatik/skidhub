package com.zenya.utils.base;

import com.zenya.utils.base.BaseEvidence.Cell;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.state.property.IntProperty;
import net.minecraft.state.property.BooleanProperty;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import java.util.*;
import java.util.function.Function;

/** Bounded loaded-chunk census. Repeated scans replace counts, never add evidence. */
public final class GrowthSnapshotScanner {
    private final Map<Cell,List<GrowthSearchAreas.Snapshot>> results=new HashMap<>();
    private final Map<Cell,Long> scanned=new HashMap<>();
    private final ArrayDeque<Cell> queue=new ArrayDeque<>();
    private WorldChunk active;
    private Cell cell;
    private int section,index;
    private long tick;
    private final Map<String,Integer> counts=new HashMap<>(),totals=new HashMap<>();
    private final Map<String,int[]> columns=new HashMap<>();
    private final BlockPos.Mutable pos=new BlockPos.Mutable();
    public int scannedChunks(){return results.size();}
    public List<GrowthSearchAreas.Snapshot> snapshots(){return results.values().stream().flatMap(Collection::stream).toList();}
    public void invalidate(Cell cell){if(tick-scanned.getOrDefault(cell,-1000L)>=20)scanned.remove(cell);}
    public void clear(){results.clear();scanned.clear();queue.clear();active=null;counts.clear();totals.clear();columns.clear();tick=0;}
    public void tick(int radius,Function<Block,String> detector){
        var mc=MinecraftClient.getInstance();if(mc.world==null||mc.player==null)return;
        tick++;var cp=mc.player.getChunkPos();
        if(tick%20==1){
            results.keySet().removeIf(c->Math.max(Math.abs(c.x()-cp.x),Math.abs(c.z()-cp.z))>radius||!mc.world.getChunkManager().isChunkLoaded(c.x(),c.z()));
            scanned.keySet().retainAll(results.keySet());
            Set<Cell> queued=new HashSet<>(queue);List<Cell> next=new ArrayList<>();
            for(int x=cp.x-radius;x<=cp.x+radius;x++)for(int z=cp.z-radius;z<=cp.z+radius;z++){
                Cell c=new Cell(x,z);
                if(!c.equals(cell)&&!queued.contains(c)&&tick-scanned.getOrDefault(c,-1000L)>=400&&mc.world.getChunkManager().isChunkLoaded(x,z))next.add(c);
            }
            next.sort(Comparator.<Cell>comparingLong(c->scanned.getOrDefault(c,-1000L)).thenComparingInt(c->Math.abs(c.x()-cp.x)+Math.abs(c.z()-cp.z)));
            queue.addAll(next);
        }
        long deadline=System.nanoTime()+800_000;int reads=0;
        while(reads<8192&&System.nanoTime()<deadline){
            if(active==null){
                cell=queue.poll();if(cell==null)return;
                if(!mc.world.getChunkManager().isChunkLoaded(cell.x(),cell.z())||Math.max(Math.abs(cell.x()-cp.x),Math.abs(cell.z()-cp.z))>radius){cell=null;continue;}
                active=mc.world.getChunk(cell.x(),cell.z());section=index=0;counts.clear();totals.clear();columns.clear();
            }
            if(!mc.world.getChunkManager().isChunkLoaded(cell.x(),cell.z())||mc.world.getChunk(cell.x(),cell.z())!=active){active=null;cell=null;continue;}
            var sections=active.getSectionArray();
            if(section>=sections.length){
                List<GrowthSearchAreas.Snapshot> out=new ArrayList<>();
                for(var e:totals.entrySet()){
                    int split=e.getKey().indexOf('|');
                    out.add(new GrowthSearchAreas.Snapshot(cell,e.getKey().substring(0,split),e.getKey().substring(split+1),counts.getOrDefault(e.getKey(),0),e.getValue()));
                }
                results.put(cell,List.copyOf(out));scanned.put(cell,tick);active=null;cell=null;continue;
            }
            var part=sections[section];
            if(index==0&&(part.isEmpty()||!part.hasAny(s->detector.apply(s.getBlock())!=null))){section++;continue;}
            int stop=Math.min(4096,index+32);
            for(;index<stop;index++){
                reads++;int x=index&15,z=(index>>4)&15,y=(index>>8)&15;
                BlockState state=part.getBlockState(x,y,z);
                String type=detector.apply(state.getBlock());
                if(type==null||type.equals("amethyst"))continue;
                pos.set(cell.x()*16+x,active.getBottomY()+section*16+y,cell.z()*16+z);
                String biome=mc.world.getBiome(pos).getKey().map(k->k.getValue().toString()).orElse("unknown");
                String key=type+"|"+biome;
                totals.merge(key,1,Integer::sum);
                int height=GrowthSearchAreas.matureHeight(type);
                if(height>0){
                    String column=key+"|"+x+"|"+z;
                    int[] run=columns.computeIfAbsent(column,ignored->new int[]{Integer.MIN_VALUE,0});
                    run[1]=run[0]==pos.getY()-1?run[1]+1:1;run[0]=pos.getY();
                    if(run[1]==height)counts.merge(key,height,Integer::sum);
                    else if(run[1]>height)counts.merge(key,1,Integer::sum);
                }else if(matureState(state,type))counts.merge(key,1,Integer::sum);
            }
            if(index==4096){section++;index=0;}
        }
    }
    private static boolean matureState(BlockState state,String type){
        // Kelp AGE is growth termination, not height; vertical plants are handled above.
        for(var property:state.getProperties()){
            if(!type.equals("cave_vines")&&property instanceof IntProperty age&&(property.getName().equals("age")||property.getName().equals("stage"))){
                int max=age.getValues().stream().mapToInt(Integer::intValue).max().orElse(1);
                return state.get(age)>=max;
            }
            if(type.equals("cave_vines")&&property instanceof BooleanProperty berries&&property.getName().equals("berries"))return state.get(berries);
        }
        // No age exists for lichen, fungi or seagrass. Their contribution is only
        // a habitat-relative spread/density clue, not an invented maturity state.
        return type.equals("glow_lichen")||type.equals("fungi")||type.equals("seagrass");
    }

}
