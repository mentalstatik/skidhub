package com.zenya.utils.schematic.addon;

import net.minecraft.block.BlockState;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.HopperBlock;
import net.minecraft.block.ChestBlock;
import net.minecraft.block.CrafterBlock;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

/** Ordinary survival placement of empty machinery, without copying stored payloads. */
public final class MachineryPlacement {
    private MachineryPlacement() {}
    public static boolean supportsBlockEntity(BlockState state){
        // Droppers subclass DispenserBlock; both use ordinary directional BlockItems.
        return supportsBlockEntity(state.getBlock().getClass());
    }
    public static boolean supportsBlockEntity(Class<? extends net.minecraft.block.Block> type){
        return DispenserBlock.class.isAssignableFrom(type)||HopperBlock.class.isAssignableFrom(type)
                ||ChestBlock.class.isAssignableFrom(type)||CrafterBlock.class.isAssignableFrom(type);
    }
    public static boolean canUseFace(BlockState desired,Direction clickedFace){
        if(!(desired.getBlock() instanceof HopperBlock))return true;
        return desired.get(HopperBlock.FACING)==hopperFacing(clickedFace);
    }
    public static Direction hopperFacing(Direction clickedFace){
        var output=clickedFace.getOpposite();
        return output.getAxis()==Direction.Axis.Y?Direction.DOWN:output;
    }
    public static boolean canAim(BlockState desired,Vec3d eye,Vec3d hit){
        if(desired.getBlock() instanceof net.minecraft.block.ObserverBlock)return observerFacing(eye,hit)==desired.get(net.minecraft.block.ObserverBlock.FACING);
        if(desired.getBlock() instanceof ChestBlock)return horizontalFacing(eye,hit)==desired.get(ChestBlock.FACING);
        if(desired.getBlock() instanceof CrafterBlock){
            var front=dispenserFacing(eye,hit);var horizontal=horizontalFacing(eye,hit);
            return front!=null&&horizontal!=null&&desired.get(net.minecraft.state.property.Properties.ORIENTATION)==crafterOrientation(front,horizontal.getOpposite());
        }
        if(!(desired.getBlock() instanceof DispenserBlock))return true;
        return dispenserFacing(eye,hit)==desired.get(DispenserBlock.FACING);
    }
    public static Direction horizontalFacing(Vec3d eye,Vec3d hit){
        var delta=hit.subtract(eye);
        if(delta.horizontalLengthSquared()<1.0e-8)return null;
        return Direction.fromHorizontalDegrees(Math.toDegrees(Math.atan2(-delta.x,delta.z))).getOpposite();
    }
    public static net.minecraft.block.enums.Orientation crafterOrientation(Direction front,Direction playerHorizontal){
        var top=front==Direction.DOWN?playerHorizontal.getOpposite():front==Direction.UP?playerHorizontal:Direction.UP;
        return net.minecraft.block.enums.Orientation.byDirections(front,top);
    }
    public static Direction dispenserFacing(Vec3d eye,Vec3d hit){
        var look=hit.subtract(eye);
        return look.lengthSquared()<1.0e-8?null:Direction.getFacing(look).getOpposite();
    }
    public static Direction observerFacing(Vec3d eye,Vec3d hit){
        var look=PlacementLook.at(eye,hit);return look==null?null:look.directions()[0];
    }
}
