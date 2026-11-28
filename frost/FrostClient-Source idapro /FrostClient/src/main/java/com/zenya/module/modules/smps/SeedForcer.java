package com.zenya.module.modules.smps;

import com.zenya.ZenyaClient;
import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.utils.water.VanillaWaterPredictor;
import com.zenya.utils.water.WaterChunkSnapshot;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.*;

/**
 * Passive fixed-seed calibration survey. It records the parts of generation
 * the native terrain column reproduces and builds a geometry atlas for the
 * later granite/diorite/andesite/gravel feature pass.
 */
public final class SeedForcer extends Module {
    private static final long DONUT_SEED=6608149111735331168L;
    private static final int MIN_Y=-31,MAX_Y=59,MAX_WORKERS=2;
    private static final Set<Block> FEATURE_BLOCKS=Set.of(
            Blocks.GRANITE,Blocks.DIORITE,Blocks.ANDESITE,Blocks.GRAVEL);
    private final ExecutorService workers=Executors.newFixedThreadPool(MAX_WORKERS,r->{
        Thread thread=new Thread(r,"frost-seed-forcer");thread.setDaemon(true);return thread;
    });
    private final ExecutorService writer=Executors.newSingleThreadExecutor(r->{
        Thread thread=new Thread(r,"frost-seed-forcer-log");thread.setDaemon(true);return thread;
    });
    private final CompletionService<Result> completed=new ExecutorCompletionService<>(workers);
    private final Map<Future<Result>,Long> pending=new HashMap<>();
    private final Set<Long> scanned=new HashSet<>();
    private final ThreadLocal<VanillaWaterPredictor> predictors=ThreadLocal.withInitial(()->
            new VanillaWaterPredictor(DONUT_SEED,"1.21.11","minecraft:overworld"));
    private Path session;
    private Object world;
    private long generation;
    private int ticks;

    private record Result(ChunkPos chunk,int compared,int exact,int expectedStone,int observedStone,
                          Map<String,Integer> featureCounts,List<String> components,long fingerprint,
                          long generation,String error) {}

    public SeedForcer() {
        super("Seed Forcer",Category.DONUT);
        setDescription("Builds a terrain and underground rock calibration log while you explore.");
    }

    @Override public void onEnable(){reset();}
    @Override public void onDisable(){generation++;pending.keySet().forEach(future->future.cancel(true));pending.clear();}
    @Override public void onWorldChange(){reset();}

    private void reset(){
        generation++;pending.keySet().forEach(future->future.cancel(true));pending.clear();scanned.clear();ticks=0;world=mc.world;
        session=mc.runDirectory.toPath().resolve("frost-reports/seed-forcer")
                .resolve(Instant.now().toString().replace(':','-'));
    }

    @Override public void onTick(){
        if(mc.world==null||mc.player==null){if(world!=null)reset();return;}
        if(world!=mc.world)reset();
        ticks++;
        drain();
        if(pending.size()>=MAX_WORKERS||ticks%2!=0)return;
        ChunkPos center=mc.player.getChunkPos();
        int radius=Math.max(2,mc.options.getClampedViewDistance());
        ChunkPos selected=null;
        outer: for(int ring=0;ring<=radius;ring++)for(int dx=-ring;dx<=ring;dx++)for(int dz=-ring;dz<=ring;dz++){
            if(Math.max(Math.abs(dx),Math.abs(dz))!=ring)continue;
            ChunkPos candidate=new ChunkPos(center.x+dx,center.z+dz);long key=candidate.toLong();
            if(scanned.contains(key)||pending.containsValue(key))continue;
            if(mc.world.getChunkManager().getWorldChunk(candidate.x,candidate.z,false)==null)continue;
            selected=candidate;break outer;
        }
        if(selected==null)return;
        WaterChunkSnapshot snapshot=WaterChunkSnapshot.capture(mc.world,selected.x,selected.z);
        if(snapshot==null)return;
        ChunkPos taskChunk=selected;long epoch=generation;
        Future<Result> future=completed.submit(()->analyse(taskChunk,snapshot,epoch));
        pending.put(future,selected.toLong());
    }

    private void drain(){
        Future<Result> future;
        while((future=completed.poll())!=null){
            Long key=pending.remove(future);
            try{
                Result result=future.get();
                if(result==null||result.generation()!=generation)continue;
                if(result.error()!=null){ZenyaClient.LOGGER.warn("Seed Forcer {},{} failed: {}",
                        result.chunk().x,result.chunk().z,result.error());continue;}
                scanned.add(result.chunk().toLong());
                writer.execute(()->write(result));
            }catch(Exception exception){
                if(key!=null)scanned.remove(key);
            }
        }
    }

    private Result analyse(ChunkPos chunk,WaterChunkSnapshot snapshot,long epoch){
        try{
            List<VanillaWaterPredictor.SimulatedState> simulated=predictors.get()
                    .simulateChunkStates(chunk.x,chunk.z,MIN_Y,MAX_Y);
            Map<Long,Block> predicted=new HashMap<>(simulated.size()*2);
            int compared=0,exact=0,expectedStone=0,observedStone=0;
            for(var state:simulated){
                predicted.put(state.pos().asLong(),state.state().getBlock());compared++;
                Block observed=snapshot.getBlockState(state.pos()).getBlock();
                if(observed==state.state().getBlock())exact++;
                if(state.state().isOf(Blocks.STONE))expectedStone++;
                if(observed==Blocks.STONE)observedStone++;
            }
            Map<Block,Set<Long>> positions=new LinkedHashMap<>();
            FEATURE_BLOCKS.forEach(block->positions.put(block,new HashSet<>()));
            long fingerprint=0xcbf29ce484222325L;
            int startX=chunk.getStartX(),startZ=chunk.getStartZ();
            for(int y=MIN_Y;y<=MAX_Y;y++)for(int z=0;z<16;z++)for(int x=0;x<16;x++){
                BlockPos pos=new BlockPos(startX+x,y,startZ+z);Block block=snapshot.getBlockState(pos).getBlock();
                if(!FEATURE_BLOCKS.contains(block))continue;
                positions.get(block).add(pos.asLong());
                fingerprint^=pos.asLong()*31L+Registries.BLOCK.getRawId(block);
                fingerprint*=0x100000001b3L;
            }
            Map<String,Integer> counts=new TreeMap<>();List<String> componentLines=new ArrayList<>();
            for(var entry:positions.entrySet()){
                String id=Registries.BLOCK.getId(entry.getKey()).toString();counts.put(id,entry.getValue().size());
                Set<Long> remaining=new HashSet<>(entry.getValue());
                while(!remaining.isEmpty()){
                    long seed=remaining.iterator().next();remaining.remove(seed);
                    ArrayDeque<Long> open=new ArrayDeque<>();open.add(seed);
                    int size=0,minX=Integer.MAX_VALUE,minY=Integer.MAX_VALUE,minZ=Integer.MAX_VALUE;
                    int maxX=Integer.MIN_VALUE,maxY=Integer.MIN_VALUE,maxZ=Integer.MIN_VALUE;boolean edge=false;
                    BlockPos singleton=null;
                    while(!open.isEmpty()){
                        BlockPos pos=BlockPos.fromLong(open.removeFirst());singleton=pos;size++;
                        minX=Math.min(minX,pos.getX());maxX=Math.max(maxX,pos.getX());
                        minY=Math.min(minY,pos.getY());maxY=Math.max(maxY,pos.getY());
                        minZ=Math.min(minZ,pos.getZ());maxZ=Math.max(maxZ,pos.getZ());
                        int lx=Math.floorMod(pos.getX(),16),lz=Math.floorMod(pos.getZ(),16);
                        edge|=lx==0||lx==15||lz==0||lz==15;
                        for(var direction:net.minecraft.util.math.Direction.values()){
                            long neighbor=pos.offset(direction).asLong();
                            if(remaining.remove(neighbor))open.addLast(neighbor);
                        }
                    }
                    int faces=0,shell=0;
                    if(size==1&&singleton!=null){
                        for(var direction:net.minecraft.util.math.Direction.values())
                            if(snapshot.getBlockState(singleton.offset(direction)).isOf(Blocks.STONE))faces++;
                        for(int dx=-2;dx<=2;dx++)for(int dy=-2;dy<=2;dy++)for(int dz=-2;dz<=2;dz++){
                            int distance=Math.abs(dx)+Math.abs(dy)+Math.abs(dz);if(distance==0||distance>2)continue;
                            if(snapshot.getBlockState(singleton.add(dx,dy,dz)).isOf(Blocks.STONE))shell++;
                        }
                    }
                    componentLines.add(chunk.x+"\t"+chunk.z+"\t"+id+"\t"+size+"\t"+minX+"\t"+minY+"\t"+minZ
                            +"\t"+maxX+"\t"+maxY+"\t"+maxZ+"\t"+edge+"\t"+faces+"\t"+shell);
                }
            }
            return new Result(chunk,compared,exact,expectedStone,observedStone,Map.copyOf(counts),
                    List.copyOf(componentLines),fingerprint,epoch,null);
        }catch(InterruptedException exception){Thread.currentThread().interrupt();return null;}
        catch(Exception exception){return new Result(chunk,0,0,0,0,Map.of(),List.of(),0,epoch,exception.toString());}
    }

    private void write(Result result){
        try{
            Files.createDirectories(session);
            Path scores=session.resolve("seed-scores.tsv");boolean scoreHeader=!Files.exists(scores);
            if(scoreHeader)Files.writeString(scores,"time\tseed\tchunk_x\tchunk_z\tcompared\texact\texact_percent\texpected_stone\tobserved_stone\tfeature_counts\tfeature_fingerprint\n",
                    StandardCharsets.UTF_8,StandardOpenOption.CREATE);
            Files.writeString(scores,Instant.now()+"\t"+DONUT_SEED+"\t"+result.chunk().x+"\t"+result.chunk().z+"\t"
                            +result.compared()+"\t"+result.exact()+"\t"+percent(result.exact(),result.compared())+"\t"
                            +result.expectedStone()+"\t"+result.observedStone()+"\t"+result.featureCounts()+"\t"
                            +Long.toUnsignedString(result.fingerprint())+"\n",StandardCharsets.UTF_8,StandardOpenOption.APPEND);
            Path components=session.resolve("feature-components.tsv");boolean componentHeader=!Files.exists(components);
            if(componentHeader)Files.writeString(components,"chunk_x\tchunk_z\tblock\tsize\tmin_x\tmin_y\tmin_z\tmax_x\tmax_y\tmax_z\ttouches_chunk_edge\tstone_faces\tstone_shell_24\n",
                    StandardCharsets.UTF_8,StandardOpenOption.CREATE);
            if(!result.components().isEmpty())Files.writeString(components,String.join("\n",result.components())+"\n",
                    StandardCharsets.UTF_8,StandardOpenOption.APPEND);
            Path readme=session.resolve("README.txt");
            if(!Files.exists(readme))Files.writeString(readme,
                    "Seed Forcer\nFixed candidate seed: "+DONUT_SEED+"\nThe client cannot compel a remote server to disclose a hidden seed. This survey validates the known candidate and learns the post-terrain rock-feature geometry needed to reject natural veins.\n",
                    StandardCharsets.UTF_8,StandardOpenOption.CREATE);
        }catch(IOException exception){ZenyaClient.LOGGER.warn("Seed Forcer log failed",exception);}
    }

    private static String percent(long value,long total){
        return total==0?"0.000000":String.format(Locale.ROOT,"%.6f",value*100.0/total);
    }
}
