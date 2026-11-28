package com.zenya.utils;

import com.zenya.utils.water.VanillaWaterPredictor;
import net.minecraft.util.math.ChunkPos;
import java.util.*;
import java.util.concurrent.*;

/** Advisory pre-feature Donut terrain only. This never authorizes a mining or movement input. */
public final class TunnelSeedPreview {
    private final ExecutorService worker=Executors.newSingleThreadExecutor(r->{
        Thread t=new Thread(r,"frost-tunnel-seed-preview");t.setDaemon(true);t.setPriority(Thread.MIN_PRIORITY);return t;
    });
    private VanillaWaterPredictor predictor; // accessed only by worker
    private Future<Map<TunnelRoutePlanner.Cell,Integer>> pending;
    private ChunkPos pendingChunk;
    private final Map<ChunkPos,Map<TunnelRoutePlanner.Cell,Integer>> chunks=new HashMap<>();
    private final Map<TunnelRoutePlanner.Cell,Integer> terrain=new HashMap<>();
    private List<TunnelRoutePlanner.Cell> route=List.of();
    private TunnelRoutePlanner search;
    private int y=Integer.MIN_VALUE, ticks;
    private boolean failed;
    public void clear(){if(pending!=null)pending.cancel(true);pending=null;chunks.clear();terrain.clear();route=List.of();search=null;y=Integer.MIN_VALUE;failed=false;ticks=0;}
    public Map<TunnelRoutePlanner.Cell,Integer> hazards(){return Collections.unmodifiableMap(terrain);}
    public List<TunnelRoutePlanner.Cell> route(){return route;}
    public void tick(int x,int height,int z,int direction){
        if(y!=height){clear();y=height;}
        if(failed)return;
        ++ticks;
        if(pending!=null&&pending.isDone()){
            try{chunks.put(pendingChunk,pending.get());}
            catch(Exception ex){failed=true;com.zenya.ZenyaClient.LOGGER.warn("[Tunnel] Seed preview unavailable; loaded-terrain navigation unchanged",ex);}
            pending=null;rebuildTerrain();search=null;
        }
        if(ticks%20==1){
            ChunkPos here=new ChunkPos(x>>4,z>>4);
            chunks.keySet().removeIf(c->Math.max(Math.abs(c.x-here.x),Math.abs(c.z-here.z))>12);
            rebuildTerrain();search=null;
            if(pending==null&&!failed){
                outer:for(int ahead=0;ahead<=10;ahead++)for(int side:new int[]{0,-1,1}){
                    ChunkPos c=new ChunkPos(here.x+TunnelRoutePlanner.DX[direction]*ahead+TunnelRoutePlanner.DZ[direction]*side,
                            here.z+TunnelRoutePlanner.DZ[direction]*ahead-TunnelRoutePlanner.DX[direction]*side);
                    if(chunks.containsKey(c))continue;
                    pendingChunk=c;final int band=height;
                    pending=worker.submit(()->simulate(c,band));break outer;
                }
            }
        }
        if(search==null)search=new TunnelRoutePlanner(new TunnelRoutePlanner.Cell(x,z),
                new TunnelRoutePlanner.Cell(x+TunnelRoutePlanner.DX[direction]*160,z+TunnelRoutePlanner.DZ[direction]*160),direction,
                (p,d)->{
                    for(int a=-1;a<=1;a++)for(int b=-1;b<=1;b++){
                        Integer risk=terrain.get(new TunnelRoutePlanner.Cell(p.x()+a,p.z()+b));
                        if(risk==null||risk>0)return -1;
                    }
                    return 2;
                });
        if(!search.finished()){search.advance(32,300_000);route=search.bestPath();}
    }
    private void rebuildTerrain(){terrain.clear();for(var part:chunks.values())terrain.putAll(part);}
    private Map<TunnelRoutePlanner.Cell,Integer> simulate(ChunkPos chunk,int band)throws InterruptedException{
        if(predictor==null)predictor=new VanillaWaterPredictor(6608149111735331168L,"1.21.11","minecraft:overworld");
        Map<TunnelRoutePlanner.Cell,Integer> out=new HashMap<>();
        for(var block:predictor.simulateChunkStates(chunk.x,chunk.z,band-1,band+3)){
            int risk=!block.state().getFluidState().isEmpty()?3:block.pos().getY()==band-1&&block.state().isAir()?2:0;
            out.merge(new TunnelRoutePlanner.Cell(block.pos().getX(),block.pos().getZ()),risk,Math::max);
        }
        return Map.copyOf(out);
    }
}
