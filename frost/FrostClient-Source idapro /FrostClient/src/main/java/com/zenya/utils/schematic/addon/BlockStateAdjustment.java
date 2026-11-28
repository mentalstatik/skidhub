package com.zenya.utils.schematic.addon;

import net.minecraft.block.*;
import net.minecraft.state.property.Properties;

/** State changes achievable by ordinary use after a physical block has been placed. */
public final class BlockStateAdjustment {
    private BlockStateAdjustment() {}
    public static boolean canAdjust(BlockState desired,BlockState actual) {
        if(actual==null||actual.getBlock()!=desired.getBlock()||actual.equals(desired))return false;
        Block block=desired.getBlock();
        if(block instanceof RepeaterBlock)return SchematicPlan.placementEquivalent(desired,actual.with(Properties.DELAY,desired.get(Properties.DELAY)));
        if(block instanceof ComparatorBlock)return SchematicPlan.placementEquivalent(desired,actual.with(Properties.COMPARATOR_MODE,desired.get(Properties.COMPARATOR_MODE)));
        if(block instanceof NoteBlock)return SchematicPlan.placementEquivalent(desired,actual.with(Properties.NOTE,desired.get(Properties.NOTE)));
        if(block instanceof DaylightDetectorBlock)return SchematicPlan.placementEquivalent(desired,actual.with(Properties.INVERTED,desired.get(Properties.INVERTED)));
        if((block instanceof DoorBlock && block!=Blocks.IRON_DOOR)
                ||(block instanceof TrapdoorBlock && block!=Blocks.IRON_TRAPDOOR)||block instanceof FenceGateBlock)
            return SchematicPlan.placementEquivalent(desired,actual.with(Properties.OPEN,desired.get(Properties.OPEN)));
        return false;
    }
}
