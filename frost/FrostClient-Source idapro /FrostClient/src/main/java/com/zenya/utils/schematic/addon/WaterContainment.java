package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.util.math.*;

/** The lower and side boundaries of planned water volumes; their tops remain accessible. */
public final class WaterContainment {
    private WaterContainment() {}
    public record Face(BlockPos position,Direction inward) {}
    public record Region(Set<BlockPos> cells,Set<Face> boundary) {}
    public static List<Region> regions(Collection<BlockPos> positions){
        Set<BlockPos> remaining=new HashSet<>(positions);List<Region> result=new ArrayList<>();
        while(!remaining.isEmpty()){
            Set<BlockPos> cells=new HashSet<>();ArrayDeque<BlockPos> queue=new ArrayDeque<>();queue.add(remaining.iterator().next());
            while(!queue.isEmpty()){
                var pos=queue.removeFirst();if(!remaining.remove(pos))continue;cells.add(pos);
                for(var d:Direction.values()){var next=pos.offset(d);if(remaining.contains(next))queue.add(next);}
            }
            Set<Face> boundary=new HashSet<>();
            for(var pos:cells)for(var d:Direction.values())if(d!=Direction.UP&&!cells.contains(pos.offset(d)))boundary.add(new Face(pos.offset(d),d.getOpposite()));
            result.add(new Region(Set.copyOf(cells),Set.copyOf(boundary)));
        }
        return List.copyOf(result);
    }
}
