package com.zenya.utils.schematic.addon;

import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;

/** Predicts a real look at the hit point without changing the player's camera. */
public record PlacementLook(float yaw,float pitch,Direction horizontal,Direction[] directions) {
    public static PlacementLook at(Vec3d eye,Vec3d point){
        var delta=point.subtract(eye);
        if(delta.lengthSquared()<1.0e-8)return null;
        float yaw=(float)Math.toDegrees(Math.atan2(-delta.x,delta.z));
        float pitch=(float)-Math.toDegrees(Math.atan2(delta.y,Math.sqrt(delta.horizontalLengthSquared())));
        Direction[] positive={delta.x>=0?Direction.EAST:Direction.WEST,delta.y>=0?Direction.UP:Direction.DOWN,delta.z>=0?Direction.SOUTH:Direction.NORTH};
        java.util.Arrays.sort(positive,java.util.Comparator.comparingDouble((Direction d)->-(d.getOffsetX()*delta.x+d.getOffsetY()*delta.y+d.getOffsetZ()*delta.z)));
        return new PlacementLook(yaw,pitch,Direction.fromHorizontalDegrees(yaw),new Direction[]{positive[0],positive[1],positive[2],positive[2].getOpposite(),positive[1].getOpposite(),positive[0].getOpposite()});
    }
}
