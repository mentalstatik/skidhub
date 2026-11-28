package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.block.BlockState;
import net.minecraft.item.Item;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

/** Mutable only on the Minecraft client tick. One task owns linked secondary positions. */
public final class BuildTask {
    public enum State { READY, OUT_OF_REACH, WAITING_SUPPORT, WAITING_DEPENDENCY, WAITING_ITEM,
        NEEDS_POSITIONING, MOVING_TO_TARGET, PLACEMENT_ROTATING, PENDING_PLACE, PENDING_VERIFY,
        PLACED, WRONG_STATE, OPTIONAL_DATA_ONLY, MANUAL_ONLY, PERMANENT_FAILURE }
    public enum Failure { NONE, MISSING_ITEM, INVENTORY_SYNC, MISSING_SUPPORT, LINKED_PART,
        OCCUPIED, NO_VALID_POSITION, PATH_BLOCKED, AIM_UNAVAILABLE, SERVER_REJECTED, STATE_MISMATCH, UNLOADED }
    public final SchematicPlan.Cell cell;
    public final BlockPos pos;
    public final Item item;
    public State state=State.READY;
    public Failure failure=Failure.NONE;
    public String reason="Not yet planned";
    public int retryCount;
    public long lastAttemptTick, nextCheckTick;
    public Set<BlockPos> dependencies=new LinkedHashSet<>();
    public Set<BlockPos> prerequisites=new LinkedHashSet<>();
    public Set<BlockPos> watchedPath=new LinkedHashSet<>();
    public Map<BlockPos,BlockState> observed=Map.of();
    public Vec3d observedPlayer;
    public int observedInventory;
    public int observedSlots;
    public BlockState lastObservedState;
    public final Map<BlockPos,BlockState> conflictingUpdates=new HashMap<>();
    public BuildTask(SchematicPlan.Cell cell,BlockPos origin){
        this.cell=cell;pos=origin.add(cell.offset());item=cell.item();
        dependencies.add(pos);
        for(var direction:net.minecraft.util.math.Direction.values())dependencies.add(pos.offset(direction));
    }
    public boolean active(){return switch(state){case MOVING_TO_TARGET, NEEDS_POSITIONING, PLACEMENT_ROTATING, PENDING_PLACE, PENDING_VERIFY->true;default->false;};}
    public boolean blocked(){return switch(state){case OUT_OF_REACH,WAITING_SUPPORT,WAITING_DEPENDENCY,WAITING_ITEM,WRONG_STATE->true;default->false;};}
    public boolean observesPosition(){return state==State.OUT_OF_REACH||failure==Failure.SERVER_REJECTED||failure==Failure.STATE_MISMATCH||failure==Failure.PATH_BLOCKED||failure==Failure.NO_VALID_POSITION||failure==Failure.AIM_UNAVAILABLE;}
    public static boolean shouldWake(boolean worldChanged,boolean positionRelevant,boolean positionChanged,
        boolean inventoryRelevant,boolean inventoryChanged){return worldChanged||positionRelevant&&positionChanged||inventoryRelevant&&inventoryChanged;}
}
