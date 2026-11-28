package com.zenya.utils.schematic.addon;

import net.minecraft.block.*;
import net.minecraft.item.BlockItem;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;

/** Physical placement and optional payload restoration are independent capabilities. */
public final class SchematicSupport {
    private SchematicSupport() {}
    public enum TaskType { AUTO_PLACEABLE, RETRY_REQUIRED, PLACEABLE_WITH_MISSING_OPTIONAL_DATA, MANUAL_ONLY, SKIPPED }
    public record Assessment(TaskType type, String reason, String optionalData) {
        public boolean automatic() { return type != TaskType.MANUAL_ONLY && type != TaskType.SKIPPED; }
    }
    public static Assessment assess(BlockState state) {
        if(WaterPlacement.needsFluid(state))return new Assessment(TaskType.RETRY_REQUIRED,"Build the dry structure, then fill with the required bucket and verify",state.hasBlockEntity()?"Stored contents and text remain manual":"");
        String id = Registries.BLOCK.getId(state.getBlock()).toString();
        boolean dependency = state.getBlock() instanceof AbstractSignBlock || state.getBlock() instanceof DoorBlock
            || state.getBlock() instanceof BedBlock || state.contains(Properties.DOUBLE_BLOCK_HALF)
            || state.contains(Properties.CANDLES) || state.contains(Properties.EGGS) || state.contains(Properties.LAYERS)
            || state.contains(Properties.SLAB_TYPE) || id.contains("wall_") || id.contains("hanging_")
            || state.getBlock() instanceof WallMountedBlock || state.getBlock() instanceof PlantBlock;
        return assess(id, state.isAir(), state.getBlock().asItem() instanceof BlockItem,
            !state.getFluidState().isEmpty(), state.hasBlockEntity(), dependency);
    }
    public static Assessment assess(String id, boolean air, boolean item, boolean fluid, boolean data, boolean dependency) {
        if (air) return new Assessment(TaskType.SKIPPED, "Air is ignored", "");
        String manual = classify(id, item, fluid, data, false, false);
        if (!manual.isEmpty()) return new Assessment(TaskType.MANUAL_ONLY, manual, "");
        String optional = data ? "Physical block is placed empty. Text, contents or block-entity configuration must be restored manually if needed." : "";
        return new Assessment(dependency ? TaskType.RETRY_REQUIRED : data ? TaskType.PLACEABLE_WITH_MISSING_OPTIONAL_DATA : TaskType.AUTO_PLACEABLE,
            dependency ? "Retry after supporting blocks; use native placement and verify resulting state" : "Native survival block placement", optional);
    }
    public static String reason(BlockState state) { var a=assess(state); return a.automatic() ? "" : a.reason(); }
    /** Kept as a pure policy entry point for regression tests. Stored data never blocks physical placement. */
    public static String classify(String id, boolean blockItem, boolean fluid, boolean storedData, boolean multiblock, boolean multipleUses) {
        if (id.equals("minecraft:bubble_column")) return "Fill with source water over soul sand (up) or magma (down); bubble columns form automatically";
        if (id.equals("minecraft:water")) return "Add source water after building the surrounding blocks";
        if (id.equals("minecraft:lava")) return "Add lava after building the surrounding blocks";
        if (fluid) return "Place and waterlog this block manually after the dry structure is built";
        if (!blockItem) return "Generated/non-block-item state; requires manual setup instead of an auction block purchase";
        return "";
    }
}
