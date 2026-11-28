package com.zenya.utils.water;

import net.minecraft.block.*;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.FluidTags;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;
import net.minecraft.world.chunk.*;
import java.util.*;

/** Capture on the client thread; only detached section copies are read by workers. */
public final class WaterChunkSnapshot implements net.minecraft.world.BlockView {
    private final int x,z,bottom,height;
    private final Map<Long,ChunkSection[]> chunks;
    private WaterChunkSnapshot(int x,int z,int bottom,int height,Map<Long,ChunkSection[]> chunks) {
        this.x=x;this.z=z;this.bottom=bottom;this.height=height;this.chunks=chunks;
    }
    public static WaterChunkSnapshot capture(ClientWorld world,int x,int z) {
        return capture(world,x,z,world.getBottomY(),world.getBottomY()+world.getHeight()-1);
    }
    /** Copies only sections intersecting the requested band, keeping worker reads detached without cloning a full world column. */
    public static WaterChunkSnapshot capture(ClientWorld world,int x,int z,int minimumY,int maximumY) {
        Map<Long,ChunkSection[]> chunks=new HashMap<>();
        int bottom=world.getBottomY();
        int firstSection=Math.max(0,(Math.max(bottom,minimumY)-bottom)>>4);
        int lastSection=Math.min(world.countVerticalSections()-1,(Math.min(bottom+world.getHeight()-1,maximumY)-bottom)>>4);
        for(int[] offset:new int[][]{{0,0},{-1,0},{1,0},{0,-1},{0,1}}) {
            int cx=x+offset[0],cz=z+offset[1];
            WorldChunk chunk=world.getChunkManager().getWorldChunk(cx,cz,false);
            if(chunk==null) {if(offset[0]==0&&offset[1]==0)return null;continue;}
            ChunkSection[] original=chunk.getSectionArray(),copy=new ChunkSection[original.length];
            for(int i=firstSection;i<=lastSection;i++)copy[i]=original[i].copy();
            chunks.put(ChunkPos.toLong(cx,cz),copy);
        }
        return new WaterChunkSnapshot(x,z,bottom,world.getHeight(),chunks);
    }
    private BlockState state(int wx,int y,int wz) {
        if(y<bottom||y>=bottom+height)return Blocks.AIR.getDefaultState();
        var sections=chunks.get(ChunkPos.toLong(Math.floorDiv(wx,16),Math.floorDiv(wz,16)));
        if(sections==null)return null;
        ChunkSection section=sections[(y-bottom)>>4];
        if(section==null)return null;
        return section.getBlockState(Math.floorMod(wx,16),Math.floorMod(y,16),Math.floorMod(wz,16));
    }
    @Override public int getBottomY(){return bottom;}
    @Override public int getHeight(){return height;}
    @Override public net.minecraft.block.entity.BlockEntity getBlockEntity(BlockPos pos){return null;}
    @Override public BlockState getBlockState(BlockPos pos){var value=state(pos.getX(),pos.getY(),pos.getZ());return value==null?Blocks.AIR.getDefaultState():value;}
    @Override public net.minecraft.fluid.FluidState getFluidState(BlockPos pos){return getBlockState(pos).getFluidState();}
    public static boolean water(BlockState state) {
        return state!=null&&(state.getFluidState().isIn(FluidTags.WATER)||state.isOf(Blocks.WATER)
                ||state.isOf(Blocks.BUBBLE_COLUMN)||(state.contains(Properties.WATERLOGGED)&&state.get(Properties.WATERLOGGED)));
    }
    public WaterAnalysis.Snapshot scan() throws InterruptedException {
        return scan(bottom,bottom+height-1);
    }
    /** Scans an inclusive vertical band while retaining full neighbor context. */
    public WaterAnalysis.Snapshot scan(int minimumY,int maximumY) throws InterruptedException {
        List<WaterAnalysis.Water> observed=new ArrayList<>();
        int from=Math.max(bottom,minimumY),to=Math.min(bottom+height-1,maximumY);
        for(int y=from;y<=to;y++) {
            if(Thread.currentThread().isInterrupted())throw new InterruptedException();
            for(int lz=0;lz<16;lz++) for(int lx=0;lx<16;lx++) {
                int wx=x*16+lx,wz=z*16+lz;BlockState state=state(wx,y,wz);
                if(!water(state))continue;
                int wet=0,solid=0;boolean known=true;
                for(Direction direction:Direction.values()) {
                    var neighbour=state(wx+direction.getOffsetX(),y+direction.getOffsetY(),wz+direction.getOffsetZ());
                    if(neighbour==null){known=false;continue;}
                    if(water(neighbour))wet++;
                    if(neighbour.isSolidBlock(this,new BlockPos(wx+direction.getOffsetX(),y+direction.getOffsetY(),wz+direction.getOffsetZ())))solid++;
                }
                boolean logged=state.contains(Properties.WATERLOGGED)&&state.get(Properties.WATERLOGGED);
                boolean source=state.getFluidState().isStill()||state.isOf(Blocks.BUBBLE_COLUMN);
                observed.add(new WaterAnalysis.Water(wx,y,wz,Registries.BLOCK.getId(state.getBlock()).toString(),source,!source,logged,wet,solid,known));
            }
        }
        return new WaterAnalysis.Snapshot(x,z,bottom,height,observed);
    }
}

