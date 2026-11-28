package com.zenya.module.modules.donut;

import net.minecraft.util.math.BlockPos;
import java.util.*;

/** Geometry-based andesite classifier. It runs once after the existing incremental chunk scan. */
final class AndesiteAnalyzer {
    private final ArrayList<BlockPos> blocks = new ArrayList<>();
    private final ArrayList<BlockPos> activity = new ArrayList<>();

    void addAndesite(BlockPos pos) { blocks.add(pos.toImmutable()); }
    void addActivity(BlockPos pos) { activity.add(pos.toImmutable()); }

    Result analyze(int minimumCount, int lineMinimum, int neighborRadius, int minimumScore) {
        if (blocks.size() < minimumCount) return null;
        HashSet<Long> set = new HashSet<>(blocks.size() * 2);
        for (BlockPos p : blocks) set.add(p.asLong());
        int longestX=0,longestY=0,longestZ=0,corners=0,exposed=0;
        HashMap<Integer,Integer> floors=new HashMap<>(),wallsX=new HashMap<>(),wallsZ=new HashMap<>();
        for (BlockPos p : blocks) {
            floors.merge(p.getY(),1,Integer::sum); wallsX.merge(p.getX(),1,Integer::sum); wallsZ.merge(p.getZ(),1,Integer::sum);
            if (!set.contains(p.west().asLong())) longestX=Math.max(longestX,run(set,p,1,0,0));
            if (!set.contains(p.down().asLong())) longestY=Math.max(longestY,run(set,p,0,1,0));
            if (!set.contains(p.north().asLong())) longestZ=Math.max(longestZ,run(set,p,0,0,1));
            boolean xp=set.contains(p.east().asLong()), xm=set.contains(p.west().asLong());
            boolean zp=set.contains(p.south().asLong()), zm=set.contains(p.north().asLong());
            if ((xp||xm)&&(zp||zm)) corners++;
            exposed += (!xp?1:0)+(!xm?1:0)+(!zp?1:0)+(!zm?1:0)
                    +(!set.contains(p.up().asLong())?1:0)+(!set.contains(p.down().asLong())?1:0);
        }
        int longest=Math.max(longestX,Math.max(longestY,longestZ));
        int floor=floors.values().stream().max(Integer::compareTo).orElse(0);
        int wall=Math.max(wallsX.values().stream().max(Integer::compareTo).orElse(0),wallsZ.values().stream().max(Integer::compareTo).orElse(0));
        int nearby=0,r2=neighborRadius*neighborRadius;
        for(BlockPos p:activity){for(BlockPos a:blocks){if(p.getSquaredDistance(a)<=r2){nearby++;break;}}}
        int score=0;ArrayList<String> reasons=new ArrayList<>();
        if(longest>=lineMinimum){score+=Math.min(3,1+longest/Math.max(1,lineMinimum));reasons.add("straight line "+longest);}
        if(longestY>=lineMinimum){score+=2;reasons.add("vertical pillar");}
        if(floor>=Math.max(9,minimumCount/2)){score+=2;reasons.add("flat floor");}
        if(wall>=Math.max(9,minimumCount/2)){score+=2;reasons.add("flat wall");}
        if(corners>=2){score+=Math.min(2,corners/2);reasons.add("90-degree corners");}
        if(nearby>0){score+=Math.min(3,1+nearby/2);reasons.add("activity blocks nearby");}
        // Dense irregular blobs with many exposed faces are typical generation; reduce confidence.
        float exposure=exposed/(float)Math.max(1,blocks.size()*6);
        if(exposure>.58f&&longest<lineMinimum+2&&corners<2)score=Math.max(0,score-2);
        score=Math.min(10,score);
        if(score<minimumScore||reasons.isEmpty())return null;
        String confidence=score>=9?"EXTREME":score>=7?"HIGH":score>=4?"MEDIUM":"LOW";
        return new Result(score,confidence,"Andesite "+confidence+" ("+score+"/10): "+String.join(", ",reasons));
    }
    private static int run(Set<Long> set,BlockPos start,int dx,int dy,int dz){int n=0;BlockPos.Mutable p=start.mutableCopy();while(set.contains(p.asLong())&&n<64){n++;p.move(dx,dy,dz);}return n;}
    record Result(int score,String confidence,String reason){}
}
