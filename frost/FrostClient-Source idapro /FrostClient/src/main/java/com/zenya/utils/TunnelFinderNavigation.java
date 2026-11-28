package com.zenya.utils;

public final class TunnelFinderNavigation {
    public record Goal(int x,int z,int direction) {}
    public static boolean reachedChunkInterior(double x,double z,int chunkX,int chunkZ){
        return Math.abs(x-(chunkX*16.0+8.5))<=2.5&&Math.abs(z-(chunkZ*16.0+8.5))<=2.5;
    }
    /** Staged goals fit the bounded search while allowing deliberate targets beside or behind us. */
    public static Goal toward(int x,int z,int targetX,int targetZ){
        int dx=targetX-x,dz=targetZ-z;
        boolean alongX=Math.abs(dx)>Math.abs(dz);
        int direction=alongX?(dx<0?1:3):(dz<0?2:0);
        return new Goal(x+clamp(dx,alongX?144:28),z+clamp(dz,alongX?28:144),direction);
    }
    private static int clamp(int n,int limit){return Math.max(-limit,Math.min(limit,n));}
    private TunnelFinderNavigation(){}
}
