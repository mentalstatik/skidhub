package com.zenya.utils.schematic.addon;

import net.minecraft.block.BlockState;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.enums.ChestType;
import net.minecraft.util.math.Direction;

/** Temporary single halves are allowed only while their declared partner is still absent. */
public final class ChestJoinRules {
    private ChestJoinRules(){}
    public static Direction partnerDirection(Direction facing,ChestType type){
        if(type==ChestType.SINGLE||facing.getAxis()==Direction.Axis.Y)throw new IllegalArgumentException("Expected horizontal double chest");
        return type==ChestType.LEFT?facing.rotateYClockwise():facing.rotateYCounterclockwise();
    }
    public static boolean isDouble(BlockState state){return state!=null&&state.getBlock() instanceof ChestBlock&&state.get(ChestBlock.CHEST_TYPE)!=ChestType.SINGLE;}
    public static boolean isMatchingPair(BlockState a,BlockState b){
        return isDouble(a)&&isDouble(b)&&a.getBlock()==b.getBlock()
                &&a.get(ChestBlock.CHEST_TYPE)!=b.get(ChestBlock.CHEST_TYPE)
                &&a.with(ChestBlock.CHEST_TYPE,b.get(ChestBlock.CHEST_TYPE)).equals(b);
    }
    public static boolean pendingType(ChestType desired,ChestType actual){
        return desired!=ChestType.SINGLE&&actual==ChestType.SINGLE;
    }
    public static boolean isPendingHalf(BlockState desired,BlockState actual){
        return isDouble(desired)&&actual!=null&&actual.getBlock()==desired.getBlock()
                &&pendingType(desired.get(ChestBlock.CHEST_TYPE),actual.get(ChestBlock.CHEST_TYPE))
                &&actual.with(ChestBlock.CHEST_TYPE,desired.get(ChestBlock.CHEST_TYPE)).equals(desired);
    }
}
