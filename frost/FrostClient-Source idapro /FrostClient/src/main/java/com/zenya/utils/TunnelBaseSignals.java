package com.zenya.utils;

import java.util.*;

/** Loaded-world leads, not proof of a player base or a calibrated raid probability. */
public final class TunnelBaseSignals {
    public static final int MACHINERY=1, WORKSTATION=2, BUILDING=4;
    private static final Set<String> MACHINES=Set.of("hopper","dispenser","dropper","crafter","piston","sticky_piston",
            "piston_head","moving_piston","observer","repeater","comparator","redstone_wire","redstone_torch",
            "redstone_wall_torch","redstone_block","redstone_lamp","target","daylight_detector","lever",
            "tripwire_hook","tripwire","rail","powered_rail","detector_rail","activator_rail","tnt");
    private static final Set<String> STATIONS=Set.of("crafting_table","furnace","blast_furnace","smoker","brewing_stand",
            "enchanting_table","anvil","chipped_anvil","damaged_anvil","smithing_table","fletching_table",
            "cartography_table","loom","stonecutter","grindstone","composter","beacon","conduit","jukebox","note_block");
    public static int family(String id) {
        String p=id.startsWith("minecraft:")?id.substring(10):id;
        if(MACHINES.contains(p)||p.endsWith("_button")||p.endsWith("_pressure_plate"))return MACHINERY;
        if(STATIONS.contains(p))return WORKSTATION;
        if(p.equals("glass")||p.equals("glass_pane")||p.equals("tinted_glass")||p.equals("iron_block")
                ||p.equals("gold_block")||p.equals("diamond_block")||p.equals("netherite_block")
                ||p.endsWith("_stained_glass")||p.endsWith("_stained_glass_pane")||p.endsWith("_concrete")
                ||p.endsWith("_concrete_powder")||p.endsWith("_glazed_terracotta")||p.endsWith("_bed")
                ||p.endsWith("_trapdoor")||p.endsWith("_door")||p.endsWith("_sign")||p.endsWith("_banner"))return BUILDING;
        // Stone, dirt, ores, plants, obsidian, planks and bricks have large natural/structure populations.
        // Including them as decisive evidence would turn caves, ruins and mineshafts into base alerts.
        return 0;
    }
    public record Cell(int x,int y,int z) {
        public static Cell at(int x,int y,int z){return new Cell(Math.floorDiv(x,8),Math.floorDiv(y,8),Math.floorDiv(z,8));}
    }
    public record Count(long x,long y,long z,int storage,int blocks,int families) {
        public Count plus(Count b){return new Count(x+b.x,y+b.y,z+b.z,storage+b.storage,blocks+b.blocks,families|b.families);}
        public int size(){return storage+blocks;}
        public int cx(){return (int)Math.floorDiv(x,size());}
        public int cy(){return (int)Math.floorDiv(y,size());}
        public int cz(){return (int)Math.floorDiv(z,size());}
    }
    public record Lead(Cell key,Count count) {}
    public static void add(Map<Cell,Count> out,int x,int y,int z,boolean storage,int family){
        out.merge(Cell.at(x,y,z),new Count(x,y,z,storage?1:0,storage?0:1,family),Count::plus);
    }
    public static List<Lead> leads(Map<Cell,Count> cells){
        List<Lead> out=new ArrayList<>();
        for(var entry:cells.entrySet()){
            Cell c=entry.getKey();Count sum=entry.getValue();
            for(int x=-1;x<=1;x++)for(int y=-1;y<=1;y++)for(int z=-1;z<=1;z++){
                if(x==0&&y==0&&z==0)continue;
                Count n=cells.get(new Cell(c.x+x,c.y+y,c.z+z));
                // Local bounded neighborhoods, never chain unrelated clusters across the map.
                if(n!=null && Math.abs(n.cx()-entry.getValue().cx())<=12
                        && Math.abs(n.cz()-entry.getValue().cz())<=12 && Math.abs(n.cy()-entry.getValue().cy())<=8)sum=sum.plus(n);
            }
            if(sum.storage()>0||sum.blocks()>=3)out.add(new Lead(c,sum));
        }
        out.sort(Comparator.comparingInt((Lead l)->l.count.storage()).reversed()
                .thenComparing(Comparator.comparingInt((Lead l)->l.count.blocks()).reversed())
                .thenComparingInt(l->l.key.x).thenComparingInt(l->l.key.y).thenComparingInt(l->l.key.z));
        return out;
    }
    public static int sourcePriority(String name){return name.equals("Legacy Chunk Finder")?0:name.equals("Highly Sus Chunks")?1:2;}
    public record RaidObservation(int x,int y,int z,int score) {}
    public static int siteRaidScore(RaidObservation target,List<RaidObservation> observations){
        if(target.score()<0)return -1;
        int score=target.score();
        for(var other:observations)if(Math.abs(other.x()-target.x())<=48
                &&Math.abs(other.z()-target.z())<=48&&Math.abs(other.y()-target.y())<=24)
            score=Math.max(score,other.score());
        return score;
    }
    public static boolean acceptsRaidScore(int score,int maximum){return score>=0&&score<=maximum;}
    public static int damageScore(double voidExcess,int flowing,int brokenSupports,int floating,int built,int samples){
        if(samples<60)return -1;
        if(built<4)return -1;
        // Air and water are normal in farms. Require structural damage as well, not multiple versions of 'air'.
        int structural=(brokenSupports>=3?1:0)+(floating>=4?1:0);
        if(structural==0 || voidExcess<.12)return Math.min(15,structural*8);
        return Math.min(85,(int)Math.round(Math.min(.45,Math.max(0,voidExcess))*60)
                +Math.min(25,brokenSupports*4)+Math.min(20,floating*3)+(flowing>=3?15:0));
    }
    private TunnelBaseSignals(){}
}
