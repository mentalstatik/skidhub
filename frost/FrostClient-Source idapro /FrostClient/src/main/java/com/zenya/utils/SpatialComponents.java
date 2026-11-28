package com.zenya.utils;

import net.minecraft.util.math.BlockPos;
import java.util.*;

/** Exact distance-connected components with visited points removed from spatial bins. */
public final class SpatialComponents {
    public static List<List<BlockPos>> find(List<BlockPos> points, double squaredRadius, int minimum) {
        int cellSize = Math.max(1, (int)Math.ceil(Math.sqrt(squaredRadius)));
        Map<BlockPos, Set<Integer>> cells = new HashMap<>();
        for(int i=0;i<points.size();i++) cells.computeIfAbsent(cell(points.get(i),cellSize), k -> new HashSet<>()).add(i);
        boolean[] visited = new boolean[points.size()];
        List<List<BlockPos>> result = new ArrayList<>();
        ArrayDeque<Integer> queue = new ArrayDeque<>();
        for(int i=0;i<points.size();i++) {
            if(visited[i]) continue;
            visited[i]=true; cells.get(cell(points.get(i),cellSize)).remove(i); queue.add(i);
            List<BlockPos> component = new ArrayList<>();
            while(!queue.isEmpty()) {
                BlockPos point=points.get(queue.removeFirst()), bin=cell(point,cellSize);
                component.add(point);
                for(int x=-1;x<=1;x++)for(int y=-1;y<=1;y++)for(int z=-1;z<=1;z++) {
                    Set<Integer> candidates=cells.get(bin.add(x,y,z));
                    if(candidates==null || candidates.isEmpty()) continue;
                    for(var it=candidates.iterator();it.hasNext();) {
                        int j=it.next();
                        if(point.getSquaredDistance(points.get(j))<=squaredRadius) {
                            it.remove(); visited[j]=true; queue.add(j);
                        }
                    }
                }
            }
            if(component.size()>=minimum)result.add(component);
        }
        return result;
    }
    private static BlockPos cell(BlockPos p,int size) {
        return new BlockPos(Math.floorDiv(p.getX(),size),Math.floorDiv(p.getY(),size),Math.floorDiv(p.getZ(),size));
    }
}
