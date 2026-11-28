package com.zenya.utils;

/** Shared by path search and the last-moment mining guard. Y is the player's feet level. */
public final class TunnelMiningSafety {
    public enum Block { AIR, SOLID, FALLING, FLUID, UNBREAKABLE, UNSUPPORTED, UNKNOWN }
    public interface Terrain { Block at(int x, int y, int z); }
    /** One-block hop only: clear takeoff, obstacle headroom and a supported same-level landing. */
    public static boolean canHop(Terrain t,int x,int y,int z,int d) {
        int dx=TunnelRoutePlanner.DX[d],dz=TunnelRoutePlanner.DZ[d];
        if(t.at(x+dx,y,z+dz)!=Block.SOLID) return false;
        for(int n=0;n<=2;n++) for(int side=-1;side<=1;side++) for(int up=1;up<=3;up++) {
            if(t.at(x+dx*n+dz*side,y+up,z+dz*n-dx*side)!=Block.AIR) return false;
        }
        for(int side=-1;side<=1;side++) {
            int lx=x+dx*2+dz*side,lz=z+dz*2-dx*side;
            Block floor=t.at(lx,y-1,lz);
            if((floor!=Block.SOLID&&floor!=Block.UNBREAKABLE) || t.at(lx,y,lz)!=Block.AIR) return false;
        }
        return true;
    }
    public static int cost(Terrain terrain, int x, int y, int z, int direction, boolean mining) {
        Block floor=terrain.at(x,y-1,z);
        if (floor==Block.FALLING) {
            // A supported gravel floor is usable; an unstable column over a cave is not.
            int depth=2;
            while(depth<=8 && terrain.at(x,y-depth,z)==Block.FALLING) depth++;
            Block support=terrain.at(x,y-depth,z);
            if(depth>8 || (support!=Block.SOLID && support!=Block.UNBREAKABLE)) return -1;
        } else if (floor!=Block.SOLID && floor!=Block.UNBREAKABLE) return -1;
        Block feet=terrain.at(x,y,z), head=terrain.at(x,y+1,z);
        if (feet==Block.FLUID || head==Block.FLUID || feet==Block.UNKNOWN || head==Block.UNKNOWN) return -1;
        if (!mining && feet==Block.AIR && head==Block.AIR) return 0;
        if (!mining && feet!=Block.AIR && head==Block.AIR) {
            // A level center ray cannot hit this foot-only obstruction. Plan a supported hop or a detour.
            return canHop(terrain,x-TunnelRoutePlanner.DX[direction],y,z-TunnelRoutePlanner.DZ[direction],direction)?16:-1;
        }
        int cost=2, sx=TunnelRoutePlanner.DZ[direction], sz=-TunnelRoutePlanner.DX[direction];
        // The server clears the nine blocks around the level center hit, including the roof.
        for(int side=-1;side<=1;side++) for(int up=0;up<=2;up++) {
            int bx=x+sx*side, by=y+up, bz=z+sz*side;
            Block block=terrain.at(bx,by,bz);
            if(block==Block.UNKNOWN || block==Block.FLUID || block==Block.UNBREAKABLE) return -1;
            if(block==Block.FALLING) cost+=8;
            // Opening any face must not expose a fluid pocket, including ABOVE the 3x3 roof.
            for(int[] delta:FACES) {
                Block neighbor=terrain.at(bx+delta[0],by+delta[1],bz+delta[2]);
                if(neighbor==Block.FLUID || neighbor==Block.UNKNOWN) return -1;
            }
        }
        return cost;
    }
    private static final int[][] FACES={{1,0,0},{-1,0,0},{0,1,0},{0,-1,0},{0,0,1},{0,0,-1}};
    private TunnelMiningSafety() {}
}
