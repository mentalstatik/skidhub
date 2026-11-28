package com.zenya.utils.schematic.addon;

import net.minecraft.block.*;
import net.minecraft.item.*;
import net.minecraft.state.property.Properties;

/** Explicit dry-block then water-source tasks. Flowing water is derived by the server. */
public final class WaterPlacement {
    private WaterPlacement() {}
    public static boolean waterlogged(BlockState state){return state.contains(Properties.WATERLOGGED)&&state.get(Properties.WATERLOGGED)&&state.getBlock() instanceof FluidFillable;}
    public static boolean source(BlockState state){
        return state.isOf(Blocks.BUBBLE_COLUMN)
                ||state.isOf(Blocks.WATER)&&state.getFluidState().isStill();
    }
    public static boolean cauldron(BlockState state){return state.isOf(Blocks.LAVA_CAULDRON)||state.isOf(Blocks.WATER_CAULDRON)&&state.get(Properties.LEVEL_3)==3;}
    public static Item bucket(BlockState state){return state.isOf(Blocks.LAVA_CAULDRON)?Items.LAVA_BUCKET:Items.WATER_BUCKET;}
    public static boolean needsFluid(BlockState state){return waterlogged(state)||source(state)||cauldron(state);}
    public static BlockState dryState(BlockState state){
        if(waterlogged(state))return state.with(Properties.WATERLOGGED,false);
        if(source(state))return Blocks.AIR.getDefaultState();
        if(state.isOf(Blocks.WATER_CAULDRON)||state.isOf(Blocks.LAVA_CAULDRON))return Blocks.CAULDRON.getDefaultState();
        return state;
    }
    public static Item structuralItem(BlockState state){return cauldron(state)?Items.CAULDRON:state.getBlock().asItem();}
    public static boolean dryMatches(BlockState desired,BlockState actual){
        return !source(desired)&&dryState(desired).equals(dryState(actual));
    }
}
