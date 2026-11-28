package com.zenya.utils.water;

import net.minecraft.SharedConstants;
import net.minecraft.registry.*;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.util.Identifier;
import net.minecraft.world.HeightLimitView;
import net.minecraft.world.biome.source.*;
import net.minecraft.world.gen.chunk.*;
import net.minecraft.world.gen.noise.NoiseConfig;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import java.util.*;

/** Worker-confined native Java generator. No observed heights are used as predictions. */
public final class VanillaWaterPredictor {
    /** A block emitted by vanilla's terrain/noise pass, before features or structures. */
    public record SimulatedBlock(BlockPos pos,Block block) {}
    /** Complete terrain-pass state used by the calibration logger. */
    public record SimulatedState(BlockPos pos,BlockState state) {}
    private final NoiseChunkGenerator generator;
    private final NoiseConfig noise;
    private final MultiNoiseBiomeSource biomes;
    private final HeightLimitView height;
    public VanillaWaterPredictor(long seed,String version,String settings) {
        if(!version.equals(SharedConstants.getGameVersion().name()))
            throw new IllegalArgumentException("No native generator is installed for Minecraft "+version+" (running "+SharedConstants.getGameVersion().name()+")");
        var registries=BuiltinRegistries.createWrapperLookup();
        var key=RegistryKey.of(RegistryKeys.CHUNK_GENERATOR_SETTINGS,Identifier.of(settings));
        if(!Set.of("minecraft:overworld","minecraft:large_biomes","minecraft:amplified").contains(settings))
            throw new IllegalArgumentException("Unsupported generator settings: "+settings);
        var settingsEntry=registries.getOrThrow(RegistryKeys.CHUNK_GENERATOR_SETTINGS).getOrThrow(key);
        biomes=MultiNoiseBiomeSource.create(registries.getOrThrow(RegistryKeys.MULTI_NOISE_BIOME_SOURCE_PARAMETER_LIST)
                .getOrThrow(MultiNoiseBiomeSourceParameterLists.OVERWORLD));
        generator=new NoiseChunkGenerator(biomes,settingsEntry);
        noise=NoiseConfig.create(settingsEntry.value(),registries.getOrThrow(RegistryKeys.NOISE_PARAMETERS),seed);
        height=HeightLimitView.create(generator.getMinimumY(),generator.getWorldHeight());
    }
    public WaterAnalysis.Prediction predict(int chunkX,int chunkZ) throws InterruptedException {
        return predict(chunkX,chunkZ,false);
    }
    public WaterAnalysis.Prediction predictBelowZero(int chunkX,int chunkZ) throws InterruptedException {
        return predict(chunkX,chunkZ,true);
    }
    /**
     * Generates the terrain-pass block states for one chunk using the same
     * seed/noise path as the water baseline. This intentionally does not claim
     * to predict trees, structures, carvers, player blocks or server datapacks.
     */
    public List<SimulatedBlock> simulateTerrainBlocks(int chunkX,int chunkZ,Set<Block> selected,int limit,int focusY) throws InterruptedException {
        if(selected==null||selected.isEmpty()||limit<=0)return List.of();
        List<SimulatedBlock> result=new ArrayList<>();
        // Avoid spending the render limit on deep stone: show a native terrain
        // window around the player instead of the entire world column.
        int bottom=Math.max(height.getBottomY(),focusY-56),top=Math.min(height.getBottomY()+height.getHeight(),focusY+57);
        for(int z=0;z<16;z++)for(int x=0;x<16;x++) {
            if(Thread.currentThread().isInterrupted())throw new InterruptedException();
            int wx=chunkX*16+x,wz=chunkZ*16+z;
            var column=generator.getColumnSample(wx,wz,height,noise);
            for(int y=bottom;y<top;y++) {
                var block=column.getState(y).getBlock();
                if(selected.contains(block)) {
                    result.add(new SimulatedBlock(new BlockPos(wx,y,wz),block));
                    if(result.size()>=limit)return List.copyOf(result);
                }
            }
        }
        return List.copyOf(result);
    }
    /**
     * Produces every state in a full 16x16 native terrain/noise chunk. This is
     * intentionally the pre-feature generator result: the calibration log is
     * meant to measure exactly which blocks that baseline can and cannot trust.
     */
    public List<SimulatedState> simulateChunkStates(int chunkX,int chunkZ) throws InterruptedException {
        return simulateChunkStates(chunkX,chunkZ,height.getBottomY(),height.getBottomY()+height.getHeight()-1);
    }
    /** Generates an inclusive vertical slice without allocating discarded states. */
    public List<SimulatedState> simulateChunkStates(int chunkX,int chunkZ,int minY,int maxY) throws InterruptedException {
        int bottom=Math.max(height.getBottomY(),minY);
        int top=Math.min(height.getBottomY()+height.getHeight()-1,maxY);
        if(top<bottom)return List.of();
        List<SimulatedState> result=new ArrayList<>((top-bottom+1)*256);
        for(int z=0;z<16;z++)for(int x=0;x<16;x++){
            if(Thread.currentThread().isInterrupted())throw new InterruptedException();
            int wx=chunkX*16+x,wz=chunkZ*16+z;
            var column=generator.getColumnSample(wx,wz,height,noise);
            for(int y=bottom;y<=top;y++)result.add(new SimulatedState(new BlockPos(wx,y,wz),column.getState(y)));
        }
        return result;
    }
    private WaterAnalysis.Prediction predict(int chunkX,int chunkZ,boolean belowZero) throws InterruptedException {
        int bottom=height.getBottomY(),count=height.getHeight(),sea=generator.getSeaLevel();
        int upper=belowZero?Math.min(0,bottom+count):bottom+count;
        HeightLimitView sampledHeight=belowZero?HeightLimitView.create(bottom,upper-bottom):height;
        BitSet water=new BitSet(count*256);int[] terrain=new int[256];String[] biomeIds=new String[256];
        List<WaterAnalysis.Sample> samples=new ArrayList<>();
        // All 256 columns, not just the required 8x8 sample grid. Native column
        // sampling includes density/noise caves and aquifer fluid decisions.
        for(int z=0;z<16;z++) for(int x=0;x<16;x++) {
            if(Thread.currentThread().isInterrupted())throw new InterruptedException();
            int wx=chunkX*16+x,wz=chunkZ*16+z,index=z*16+x;
            var column=generator.getColumnSample(wx,wz,sampledHeight,noise);
            int surface=bottom-1,top=bottom-1;boolean aquifer=false;
            for(int y=upper-1;y>=bottom;y--) {
                var state=column.getState(y);
                if(top<bottom&&!state.isAir())top=y;
                if(surface<bottom&&state.getFluidState().isEmpty()&&!state.isAir())surface=y;
                if(state.getFluidState().isIn(FluidTags.WATER)) {
                    water.set(WaterAnalysis.index(x,y-bottom,z));
                    if(surface>=bottom&&y<surface-3)aquifer=true;
                }
            }
            if(belowZero) {
                // Full terrain height is metadata; water occupancy is sampled only below Y0.
                surface=generator.getHeight(wx,wz,net.minecraft.world.Heightmap.Type.OCEAN_FLOOR_WG,height,noise)-1;
                aquifer=false;
                for(int y=bottom;y<upper;y++)if(y<surface-3&&water.get(WaterAnalysis.index(x,y-bottom,z))){aquifer=true;break;}
            }
            terrain[index]=surface;
            String biome=biomes.getBiome(Math.floorDiv(wx,4),Math.floorDiv(Math.max(surface,sea),4),Math.floorDiv(wz,4),noise.getMultiNoiseSampler())
                    .getKey().map(k->k.getValue().toString()).orElse("unknown");
            biomeIds[index]=biome;
            samples.add(new WaterAnalysis.Sample(wx,wz,biome,surface,top,WaterAnalysis.waterBiome(biome),surface<sea,aquifer));
        }
        return new WaterAnalysis.Prediction(true,false,"minecraft-native-noise-columns",
                "Native noise/aquifer baseline excludes carvers, surface features, lakes, structures, terrain blending and server datapacks. Unmatched water is not proof of modification; high-confidence classification is withheld without a complete reference.",
                bottom,count,sea,water,new BitSet(),terrain,biomeIds,List.copyOf(samples));
    }
}

