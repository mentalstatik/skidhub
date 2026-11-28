package com.zenya.utils;

/** Geometry shared by navigation and its headless regression scenarios. */
public final class TunnelLocomotion {
    public static boolean reached(double playerX,double playerZ,int targetX,int targetZ,int direction) {
        double dx=playerX-(targetX+.5), dz=playerZ-(targetZ+.5);
        double along=dx*TunnelRoutePlanner.DX[direction]+dz*TunnelRoutePlanner.DZ[direction];
        double sideways=dx*TunnelRoutePlanner.DZ[direction]-dz*TunnelRoutePlanner.DX[direction];
        // Crossing the waypoint plane counts even if a sprint tick overshoots the center.
        return along>=-.12 && along<=.8 && Math.abs(sideways)<=.23;
    }
    private TunnelLocomotion() {}
}
