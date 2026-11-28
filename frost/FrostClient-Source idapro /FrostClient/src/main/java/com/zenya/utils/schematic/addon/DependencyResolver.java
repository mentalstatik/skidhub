package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.block.*;
import net.minecraft.block.enums.BlockFace;
import net.minecraft.state.property.Properties;
import net.minecraft.util.math.*;

/** Separates actual attachment prerequisites from positions watched for environmental changes. */
public final class DependencyResolver {
    private DependencyResolver() {}
    public static Set<BlockPos> supports(BlockState state,BlockPos pos) {
        var block=state.getBlock();
        Set<BlockPos> result=new LinkedHashSet<>();
        if(block instanceof WallMountedBlock) {
            BlockFace face=state.get(Properties.BLOCK_FACE);
            result.add(face==BlockFace.FLOOR?pos.down():face==BlockFace.CEILING?pos.up():pos.offset(state.get(Properties.HORIZONTAL_FACING).getOpposite()));
        } else if(block instanceof WallTorchBlock || block instanceof WallSignBlock || block instanceof WallBannerBlock) {
            result.add(pos.offset(state.get(Properties.HORIZONTAL_FACING).getOpposite()));
        } else if(block instanceof HangingSignBlock) {
            result.add(pos.up());
        } else if(block instanceof WallHangingSignBlock) {
            // Wall hanging signs may hang from either end of their horizontal bar.
            var facing=state.get(Properties.HORIZONTAL_FACING);
            result.add(pos.offset(facing.rotateYClockwise()));
            result.add(pos.offset(facing.rotateYCounterclockwise()));
        } else if(block instanceof AbstractRailBlock || block instanceof AbstractRedstoneGateBlock
                || block instanceof RedstoneWireBlock || block instanceof AbstractPressurePlateBlock
                || block instanceof TripwireBlock || block instanceof PlantBlock || block instanceof DoorBlock
                || block instanceof BedBlock || block instanceof CandleBlock || block instanceof SignBlock
                || block instanceof TorchBlock || block instanceof FallingBlock) {
            result.add(pos.down());
            if(block instanceof BedBlock)result.add(pos.offset(BedBlock.getOppositePartDirection(state)).down());
        }
        return result;
    }
}
