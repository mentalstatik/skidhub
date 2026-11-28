package com.zenya.utils;

/** Shared by path search and the last-moment mining guard. Y is the player's feet level. */
public final class TunnelMiningSafety {
    public enum Block { AIR, SOLID, FALLING, FLUID, UNBREAKABLE, UNSUPPORTED, UNKNOWN }
    public interface Terrain { Block at(int x, int y, int z); }
    private static boolean fixedSolid(Block b) { return b==Block.SOLID || b==Block.UNBREAKABLE; }

    /** Single-block crawl mining: preserve the roof and floor, and leave a wall before larger openings. */
    public static int crawlCost(Terrain t,int x,int y,int z,int d) {
        if(!fixedSolid(t.at(x,y-1,z)) || !fixedSolid(t.at(x,y+1,z))) return -1;
        Block target=t.at(x,y,z);
        if(target!=Block.SOLID && target!=Block.AIR) return -1;
        int dx=TunnelRoutePlanner.DX[d],dz=TunnelRoutePlanner.DZ[d];
        // Permit the single-width mouth of a roofed bend, but not a widened side corridor.
        for(int side:new int[]{-1,1}) {
            int sx=x+dz*side,sz=z-dx*side;
            if(fixedSolid(t.at(sx,y,sz)))continue;
            if(t.at(sx,y,sz)!=Block.AIR || !fixedSolid(t.at(sx,y-1,sz))
                    || !fixedSolid(t.at(sx,y+1,sz)) || !fixedSolid(t.at(sx+dx,y,sz+dz))
                    || !fixedSolid(t.at(sx-dx,y,sz-dz)))return -1;
        }
        for(int sign:new int[]{-1,1}) {
            int nx=x+dx*sign,nz=z+dz*sign;
            Block neighbor=t.at(nx,y,nz);
            if(neighbor==Block.FLUID || neighbor==Block.UNKNOWN || neighbor==Block.UNSUPPORTED || neighbor==Block.FALLING) return -1;
            if(neighbor==Block.AIR && (!fixedSolid(t.at(nx,y-1,nz)) || !fixedSolid(t.at(nx,y+1,nz)))) return -1;
        }
        return target==Block.AIR?0:2;
    }

    /** Rechecked against the player's actual width before crawling into the next position. */
    public static boolean crawlEnvelope(Terrain t,double x,int y,double z) {
        for(double ox:new double[]{-.29,.29}) for(double oz:new double[]{-.29,.29}) {
            int bx=(int)Math.floor(x+ox),bz=(int)Math.floor(z+oz);
            if(!fixedSolid(t.at(bx,y-1,bz)) || !fixedSolid(t.at(bx,y+1,bz))) return false;
            Block feet=t.at(bx,y,bz);
            if(feet!=Block.AIR && feet!=Block.SOLID) return false;
        }
        return true;
    }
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
