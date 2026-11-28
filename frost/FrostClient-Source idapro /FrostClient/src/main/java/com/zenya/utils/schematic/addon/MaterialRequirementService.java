package com.zenya.utils.schematic.addon;

import java.util.*;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;

/** Client-thread material source of truth. Only hotbar and main inventory are usable. */
public final class MaterialRequirementService {
    private MaterialRequirementService() {}
    public record InventorySnapshot(Map<Item,Integer> counts, long capturedAt) {
        public InventorySnapshot { counts=Map.copyOf(counts); }
        public int count(Item item){return counts.getOrDefault(item,0);}
    }
    public record Requirements(Map<Item,Integer> counts, Map<Item,Integer> sourceTasks) {
        public Requirements { counts=Collections.unmodifiableMap(new LinkedHashMap<>(counts)); sourceTasks=Map.copyOf(sourceTasks); }
        public LinkedHashMap<Item,Integer> missing(InventorySnapshot inventory){
            return missingCounts(counts,inventory.counts());
        }
        public String describeMissing(InventorySnapshot inventory){
            var lines=new ArrayList<String>();
            missing(inventory).forEach((item,missing)->lines.add(Registries.ITEM.getId(item)+" required="+counts.get(item)+" available="+inventory.count(item)+" missing="+missing+" sourceTasks="+sourceTasks.getOrDefault(item,0)));
            return String.join("; ",lines);
        }
    }
    public static <T> LinkedHashMap<T,Integer> missingCounts(Map<T,Integer> required,Map<T,Integer> available){
        var missing=new LinkedHashMap<T,Integer>();
        required.forEach((item,count)->{int amount=Math.max(0,count-available.getOrDefault(item,0));if(amount>0)missing.put(item,amount);});
        return missing;
    }
    public static InventorySnapshot snapshot(){
        var counts=new LinkedHashMap<Item,Integer>();
        var player=MinecraftClient.getInstance().player;
        if(player!=null)for(int slot=0;slot<36;slot++){
            var stack=player.getInventory().getStack(slot);
            if(!stack.isEmpty())counts.merge(stack.getItem(),stack.getCount(),Integer::sum);
        }
        return new InventorySnapshot(counts,System.nanoTime());
    }
    public static Requirements total(SchematicPlan plan){return calculate(plan,null,-1,true);}
    public static Requirements remaining(SchematicPlan plan,BlockPos origin){return calculate(plan,origin,-1,true);}
    public static Requirements calculate(SchematicPlan plan,BlockPos origin,int layer,boolean pendingChest){
        var counts=new LinkedHashMap<Item,Integer>();var tasks=new LinkedHashMap<Item,Integer>();
        var world=origin==null?null:MinecraftClient.getInstance().world;
        for(var cell:plan.automaticCells){
            if(plan.linkedSecondary(cell)||layer>=0&&cell.offset().getY()!=layer)continue;
            if(WaterPlacement.needsFluid(cell.state())){
                net.minecraft.block.BlockState actual=null;
                if(origin!=null){var pos=origin.add(cell.offset());if(world==null||!world.isChunkLoaded(pos))throw new IllegalStateException("Build area must be loaded: "+pos.toShortString());actual=world.getBlockState(pos);}
                if(actual!=null&&actual.equals(cell.state()))continue;
                if(!WaterPlacement.source(cell.state())&&(actual==null||!WaterPlacement.dryMatches(cell.state(),actual))){
                    int blocks=SchematicPlan.units(WaterPlacement.dryState(cell.state()));
                    if(actual!=null){var dry=new SchematicPlan.Cell(cell.offset(),WaterPlacement.dryState(cell.state()));blocks=plan.materialUnits(dry,WaterPlacement.dryState(actual));}
                    if(blocks>0){counts.merge(cell.item(),blocks,Integer::sum);tasks.merge(cell.item(),1,Integer::sum);}
                }
                var bucket=WaterPlacement.bucket(cell.state());
                counts.merge(bucket,1,Integer::sum);tasks.merge(bucket,1,Integer::sum);
                continue;
            }
            int units=SchematicPlan.units(cell.state());
            if(origin!=null){
                var pos=origin.add(cell.offset());
                if(world==null||!world.isChunkLoaded(pos))throw new IllegalStateException("Build area must be loaded: "+pos.toShortString());
                var actual=world.getBlockState(pos);
                if(actual.equals(cell.state())||pendingChest&&plan.matchesDuringBuild(cell,origin,actual))continue;
                units=plan.materialUnits(cell,actual);
            }
            if(units>0){counts.merge(cell.item(),units,Integer::sum);tasks.merge(cell.item(),1,Integer::sum);}
        }
        return new Requirements(counts,tasks);
    }
}
