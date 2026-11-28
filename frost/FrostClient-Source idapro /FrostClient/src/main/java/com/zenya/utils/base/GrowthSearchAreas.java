package com.zenya.utils.base;

import java.util.*;
import com.zenya.utils.base.BaseEvidence.*;

/** Search priorities, not probabilities or proof of player activity. */
public final class GrowthSearchAreas {
    private GrowthSearchAreas() {}
    public record Source(Cell cell, String detector, int passes, long duration, int positions,double contextWeight) {
        public Source(Cell cell,String detector,int passes,long duration,int positions){this(cell,detector,passes,duration,positions,1.0);}
    }
    public record Snapshot(Cell cell,String detector,String biome,int count,int total) {
        public Snapshot(Cell cell,String detector,String biome,int count){this(cell,detector,biome,count,count);}
    }
    public static int matureHeight(String detector){return switch(detector){
        case "kelp" -> 12;case "bamboo", "cave_vines" -> 8;case "dripstone" -> 5;
        case "sugar_cane", "cactus" -> 3;case "vines" -> 6;default -> 0;
    };}
    public static int matureMinimum(String detector,int confidence){
        int base=switch(detector){case "crops" -> 36;case "cocoa" -> 12;
            case "berries" -> 16;case "saplings" -> 10;
            case "kelp", "seagrass" -> 48;
            case "dripstone" -> 25;
            case "glow_lichen", "cave_vines", "vines", "bamboo" -> 24;
            default -> 12;};
        return base+(int)Math.round(base*Math.max(0,Math.min(100,confidence))/100.0);
    }
    /** Compare existing growth only against nearby occupied chunks in the same habitat.
     * These are observed anomaly cells, not a fabricated player-radius rectangle. */
    public static List<Candidate> snapshotAreas(Collection<Snapshot> census,Set<String> selected,int confidence) {
        Map<String,Snapshot> unique=new HashMap<>();
        for(Snapshot sample:census)unique.merge(sample.cell()+"|"+sample.detector()+"|"+sample.biome(),sample,
            (a,b)->a.total()>b.total()||a.total()==b.total()&&a.count()>=b.count()?a:b);
        census=List.copyOf(unique.values());
        List<Candidate> result=new ArrayList<>();
        Map<String,List<Snapshot>> habitats=new HashMap<>();
        for(Snapshot sample:census)if(selected.contains(sample.detector()))
            habitats.computeIfAbsent(sample.detector()+"|"+sample.biome(),ignored->new ArrayList<>()).add(sample);
        for(Snapshot sample:census){
            if(!selected.contains(sample.detector())||sample.detector().equals("amethyst"))continue;
            int minimum=matureMinimum(sample.detector(),confidence);
            if(sample.count()<minimum||sample.count()/(double)Math.max(1,sample.total())<.35+confidence*.003)continue;
            int[] peers=habitats.get(sample.detector()+"|"+sample.biome()).stream().filter(p->!p.cell().equals(sample.cell())&&p.detector().equals(sample.detector())&&p.biome().equals(sample.biome())
                &&Math.max(Math.abs(p.cell().x()-sample.cell().x()),Math.abs(p.cell().z()-sample.cell().z()))<=8)
                .mapToInt(Snapshot::count).sorted().toArray();
            // Crops supply a useful cultivation lead even before a habitat baseline
            // exists. Other vegetation needs peers so a sparse census cannot invent rarity.
            boolean cultivated=Set.of("crops","cocoa","berries").contains(sample.detector())
                &&biomeWeight(sample.detector(),sample.biome())==1.0;
            if(peers.length<4&&!cultivated)continue;
            double median=peers.length==0?0:peers[peers.length/2];
            double deviation=0;
            if(peers.length>0){double[] dev=Arrays.stream(peers).mapToDouble(v->Math.abs(v-median)).sorted().toArray();deviation=dev[dev.length/2];}
            double habitat=biomeWeight(sample.detector(),sample.biome());
            double floor=Math.max(minimum,median*((habitat<1?2.45:2.05)+confidence*.014)
                    +Math.max(6,deviation*(habitat<1?2.5:2)));
            double[] fractions=habitats.get(sample.detector()+"|"+sample.biome()).stream()
                .filter(p->!p.cell().equals(sample.cell())&&Math.max(Math.abs(p.cell().x()-sample.cell().x()),Math.abs(p.cell().z()-sample.cell().z()))<=8)
                .mapToDouble(p->p.count()/(double)Math.max(1,p.total())).sorted().toArray();
            double typical=fractions.length==0?1:fractions[fractions.length/2];
            double matureShare=sample.count()/(double)Math.max(1,sample.total());
            // A high mature fraction cannot bypass the absolute same-habitat
            // outlier floor; natural kelp and dripstone often mature together.
            if(peers.length<4){
                // An isolated village-sized crop patch is weak context; require
                // substantial mature cultivation before accepting even a lead.
                if(sample.count()<Math.ceil(minimum*1.2)||matureShare<.70)continue;
            }else if(sample.count()<=floor||matureShare<typical-.08)continue;
            int score=peers.length<4?50:Math.min(79,40+(int)(Math.min(30,sample.count()/Math.max(1,median)*5)));
            result.add(new Candidate(sample.cell(),score,1,false,List.of(cultivated?"Concentrated mature cultivation; inspect to verify":"Growth exceeds nearby same-species, same-biome baseline")));
        }
        return calculatedCells(result);
    }
    /** Current census replaces previous contributions; one lead per source chunk. */
    public static List<Candidate> simulationFootprints(Collection<Candidate> leads,Cell center,int radius,int distance){
        return search(leads,center,radius,distance,false);
    }
    /** A broad simulation range is only useful while an observed lead has no
     * nearby second lead. Paired leads use their calculated overlap instead. */
    public static List<Candidate> isolatedLeads(Collection<Candidate> input,int distance){
        List<Candidate> leads=calculatedCells(input);
        int pairingReach=Math.min(8,simulationReach(distance));
        return leads.stream().filter(a->leads.stream().noneMatch(b->!a.cell().equals(b.cell())
                &&Math.max(Math.abs(a.cell().x()-b.cell().x()),Math.abs(a.cell().z()-b.cell().z()))<=pairingReach))
                .toList();
    }
    public static List<Candidate> snapshotSearchAreas(Collection<Snapshot> census,Set<String> selected,Cell center,int radius,int distance,int confidence){
        return search(snapshotAreas(census,selected,confidence),center,radius,distance,true);
    }
    private static List<Candidate> search(Collection<Candidate> input,Cell center,int radius,int distance,boolean targets){
        var leads=calculatedCells(input);Map<Cell,int[]> heat=new HashMap<>();
        // The server's simulation distance bounds possible origins, but static
        // vegetation cannot localize an entire simulation-distance square.
        int reach=targets?Math.min(4,simulationReach(distance)):simulationReach(distance);
        for(Candidate lead:leads){
            int x0=Math.max(center.x()-radius,lead.cell().x()-reach),x1=Math.min(center.x()+radius,lead.cell().x()+reach);
            int z0=Math.max(center.z()-radius,lead.cell().z()-reach),z1=Math.min(center.z()+radius,lead.cell().z()+reach);
            for(int x=x0;x<=x1;x++)for(int z=z0;z<=z1;z++){
                int dx=Math.abs(x-lead.cell().x()),dz=Math.abs(z-lead.cell().z());
                int[] h=heat.computeIfAbsent(new Cell(x,z),ignored->new int[3]);h[0]++;
                h[1]+=targets?Math.max(0,lead.score()*(reach+1-Math.max(dx,dz))/(reach+1)):lead.score();
                if(targets&&Math.max(dx,dz)<=2)h[2]++;
            }
        }
        int peak=targets?heat.values().stream().filter(h->h[2]>=2).mapToInt(h->h[1]).max().orElse(0):0;
        List<Candidate> out=new ArrayList<>();
        for(var e:heat.entrySet()){
            int[] h=e.getValue();if(targets&&(h[2]<2||h[1]<peak*.85))continue;
            int score=targets?Math.min(79,h[1]/h[0]+Math.min(15,(h[0]-1)*5)):25;
            out.add(new Candidate(e.getKey(),score,h[0],false,List.of(targets?"Overlapping independent growth leads; inspect to verify":"Simulation-distance uncertainty range, not a base finding")));
        }
        // The observed anomalous chunks remain useful even when only one
        // lead is loaded; they do not imply a radius around that chunk.
        if(targets)out.addAll(leads);
        return calculatedCells(out);
    }
    // Compatibility with the existing amethyst path: no resizing or artificial caps.
    public static List<Candidate> compactRegions(Collection<Candidate> cells){return calculatedCells(cells);}
    public record PlateLayer(int group,int size,boolean core,int priority){}
    public static boolean preferPlate(PlateLayer a,PlateLayer b){
        if(a.size()!=b.size())return a.size()<b.size();
        if(a.core()!=b.core())return a.core();
        if(a.priority()!=b.priority())return a.priority()>b.priority();
        return a.group()<b.group();
    }
    public static int simulationReach(int reported){return Math.max(2,reported);}
    /** Conservative habitat prior, not proof of planting or player presence. */
    public static double biomeWeight(String detector,String biome) {
        if(biome.isEmpty())return 1.0;
        if(biome.contains(":"))biome=biome.substring(biome.indexOf(":")+1);
        boolean common=switch(detector) {
            case "kelp", "seagrass" -> biome.contains("ocean")||biome.contains("river")||biome.contains("swamp");
            case "bamboo", "cocoa" -> biome.contains("jungle");
            case "cave_vines" -> biome.equals("lush_caves");
            case "dripstone" -> biome.equals("dripstone_caves");
            case "berries" -> biome.contains("taiga");
            case "cactus" -> biome.contains("desert")||biome.contains("badlands");
            case "vines" -> biome.contains("jungle")||biome.contains("swamp")||biome.contains("forest");
            case "fungi" -> biome.contains("mushroom")||biome.contains("forest")||biome.contains("swamp");
            default -> false;
        };
        if(common)return .65;
        // Widespread growth has little biome discrimination. Unknown and custom
        // habitats stay neutral; unusual habitats never get a certainty bonus.
        return 1.0;
    }
    public static int requiredPasses(int confidence) { return confidence >= 75 ? 4 : confidence >= 45 ? 3 : 2; }
    public static long requiredDuration(int confidence) { return confidence >= 75 ? 120 : confidence >= 45 ? 60 : 20; }
    public static int requiredChunks(int confidence) { return confidence >= 75 ? 3 : 2; }
    public static double thickness(double value) { return Double.isFinite(value) ? Math.max(.02,Math.min(1.0,value)) : .2; }
    /** Preserve calculated cells exactly; do not fill, resize or impose a cell-count limit. */
    public static List<Candidate> calculatedCells(Collection<Candidate> input) {
        Map<Cell,Candidate> cells=new HashMap<>();
        for(Candidate c:input)cells.merge(c.cell(),c,(a,b)->a.score()>=b.score()?a:b);
        return cells.values().stream().sorted(Comparator.comparingInt(Candidate::score).reversed()
            .thenComparingInt(c->c.cell().x()).thenComparingInt(c->c.cell().z())).toList();
    }

    /** Broad regions from neighboring geodes are weak localization. Require
     * spatially separated sources; retain the exact Sus intersection/subtraction. */
    public static List<Candidate> amethystAreas(Set<Cell> calculated,List<Cell> grown,int distance,int confidence) {
        List<Cell> sources=grown.stream().distinct().toList();
        int reach=Math.max(2,distance);
        // Closely spaced geodes leave nearly the entire simulation square
        // feasible, so their overlap is not a useful localized search area.
        double requiredSpan=reach*(1.0+Math.max(0,Math.min(100,confidence))*.002);
        List<Candidate> out=new ArrayList<>();
        for(Cell cell:calculated) {
            List<Cell> support=sources.stream().filter(c->Math.max(Math.abs(c.x()-cell.x()),Math.abs(c.z()-cell.z()))<=reach).toList();
            if(support.size()<2)continue;
            int minX=Integer.MAX_VALUE,maxX=Integer.MIN_VALUE,minZ=Integer.MAX_VALUE,maxZ=Integer.MIN_VALUE;
            for(Cell c:support){minX=Math.min(minX,c.x());maxX=Math.max(maxX,c.x());minZ=Math.min(minZ,c.z());maxZ=Math.max(maxZ,c.z());}
            if(Math.max(maxX-minX,maxZ-minZ)<requiredSpan)continue;
            out.add(new Candidate(cell,Math.min(79,53+support.size()*6),support.size(),false,List.of("Separated grown geodes support this possible origin")));
        }
        return calculatedCells(out);
    }

    public static List<Candidate> calculate(Collection<Source> input, Cell center, int radius, int distance, int confidence) {
        List<Source> sources=input.stream().filter(s->s.passes()>=requiredPasses(confidence)
            &&s.duration()>=requiredDuration(confidence)&&s.positions()>=2).toList();
        List<Candidate> local=new ArrayList<>();
        for(Source source:sources)if(source.passes()>=requiredPasses(confidence)+1&&source.positions()>=4+confidence/20)
            local.add(new Candidate(source.cell(),55,1,false,List.of("Repeated growth across multiple positions in this chunk")));
        if(sources.stream().map(Source::cell).distinct().count()<requiredChunks(confidence))return calculatedCells(local);
        Map<Cell,Candidate> possible=new HashMap<>();
        int reach=Math.max(2,Math.min(12,distance));
        for(int x=center.x()-radius;x<=center.x()+radius;x++)for(int z=center.z()-radius;z<=center.z()+radius;z++){
            Map<Cell,Double> distances=new HashMap<>();Map<Cell,Double> weights=new HashMap<>();Set<String> types=new HashSet<>();
            for(Source source:sources){
                int dx=Math.abs(x-source.cell().x()),dz=Math.abs(z-source.cell().z());
                if(Math.max(dx,dz)>reach)continue;
                distances.put(source.cell(),Math.hypot(dx,dz));
                weights.merge(source.cell(),source.contextWeight(),Math::max);types.add(source.detector());
            }
            int support=distances.size();if(support<requiredChunks(confidence))continue;
            double mean=distances.values().stream().mapToDouble(Double::doubleValue).average().orElse(reach);
            // Favor the interior near agreeing sources without claiming the entire simulation square.
            int score=(int)Math.round(36+Math.min(24,weights.values().stream().mapToDouble(Double::doubleValue).sum()*6)+Math.min(6,Math.max(0,types.size()-1)*2)-mean*3.5);
            if(score<30+confidence/8)continue;
            Cell cell=new Cell(x,z);
            possible.put(cell,new Candidate(cell,Math.min(79,score),support,false,List.of("Repeated growth overlap; inspect to verify")));
        }
        List<Candidate> result=new ArrayList<>();Set<Cell> remaining=new HashSet<>(possible.keySet());
        while(!remaining.isEmpty()){
            Cell first=remaining.iterator().next();List<Candidate> component=new ArrayList<>();ArrayDeque<Cell> queue=new ArrayDeque<>();queue.add(first);
            while(!queue.isEmpty()){
                Cell cell=queue.removeFirst();if(!remaining.remove(cell))continue;
                component.add(possible.get(cell));
                for(int[] d:new int[][]{{1,0},{-1,0},{0,1},{0,-1}}){Cell next=new Cell(cell.x()+d[0],cell.z()+d[1]);if(remaining.contains(next))queue.add(next);}
            }
            int peak=component.stream().mapToInt(Candidate::score).max().orElse(0);
            int band=confidence>=75?3:confidence>=45?5:7;
            // Confidence chooses an evidence-score contour, never its dimensions.
            final int floor=peak-band;
            result.addAll(component.stream().filter(c->c.score()>=floor).toList());
        }
        result.sort(Comparator.comparingInt(Candidate::score).reversed().thenComparingInt(c->c.cell().x()).thenComparingInt(c->c.cell().z()));
        result.addAll(local);
        return calculatedCells(result);
    }
}
