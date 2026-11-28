package com.zenya.utils.water;

import java.util.*;

/** Pure, testable scoring. Missing generator stages are uncertainty, not evidence. */
public final class WaterAnalysis {
    public static final String ANOMALY_MESSAGE = "Water anomaly inconsistent with the DonutSMP seed-based terrain prediction";
    public enum Classification {
        NORMAL_NO_WATER, NORMAL_NATURAL_WATER, POSSIBLE_AQUIFER,
        POSSIBLE_COASTAL_OR_RIVER_WATER, UNEXPLAINED_WATER,
        HIGH_CONFIDENCE_WATER_ANOMALY, INCONCLUSIVE
    }
    public record Thresholds(double normal, double unexplained, double high) {
        public Thresholds {
            if (!(0 <= normal && normal < unexplained && unexplained < high && high <= 1))
                throw new IllegalArgumentException("Thresholds must satisfy 0 <= normal < unexplained < high <= 1");
        }
    }
    public record Water(int x, int y, int z, String blockId, boolean source, boolean flowing,
                        boolean waterlogged, int waterNeighbours, int solidNeighbours, boolean neighboursKnown) {}
    public record Snapshot(int chunkX, int chunkZ, int bottom, int height, List<Water> water) {
        public Snapshot { water = List.copyOf(water); }
    }
    public record Sample(int x, int z, String biome, int terrainHeight, int heightmap,
                         boolean waterAssociated, boolean belowSeaLevel, boolean aquifer) {}
    public record Prediction(boolean available, boolean complete, String provider, String reason,
                             int bottom, int height, int seaLevel, BitSet water, BitSet structures,
                             int[] terrain, String[] biomes, List<Sample> samples) {
        public boolean wet(int x,int y,int z) {
            return y >= bottom && y < bottom+height && water.get(index(x,y-bottom,z));
        }
        public boolean structure(int x,int y,int z) {
            return y >= bottom && y < bottom+height && structures.get(index(x,y-bottom,z));
        }
        public static Prediction unavailable(String reason) {
            return new Prediction(false,false,"unavailable",reason,0,0,0,new BitSet(),new BitSet(),
                    new int[256],new String[256],List.of());
        }
    }
    public record Area(int waterBlocks, int matchedBlocks, boolean isolatedSource, boolean enclosedSource,
                       boolean repeatedPattern, boolean aboveSurface, boolean aquiferCompatible,
                       boolean naturalSurface, boolean naturalStructure, double score) {}
    public record Result(Classification classification, double score, double confidence,
                         Double biomeProbability, Double surfaceProbability, Double aquiferLikelihood,
                         String expectedWater, List<Area> areas, List<String> reasons) {
        public boolean anomaly() {return classification==Classification.UNEXPLAINED_WATER
                || classification==Classification.HIGH_CONFIDENCE_WATER_ANOMALY;}
    }
    public static int index(int x,int y,int z) {return (y*16+z)*16+x;}
    public static boolean waterBiome(String id) {
        return id!=null && (id.contains("ocean")||id.endsWith(":river")||id.endsWith(":frozen_river")
                ||id.endsWith(":swamp")||id.endsWith(":mangrove_swamp")||id.endsWith(":beach")||id.endsWith(":snowy_beach"));
    }
    /** Activity Finder's below-zero rule. Missing surface water is a filter, not proof of a base. */
    public static Result analyseUnderground(Snapshot observed,Prediction prediction) {
        if(observed.water().stream().anyMatch(w->w.y()>0))
            return result(Classification.INCONCLUSIVE,0,0,prediction,List.of(),"Skipped: this chunk also contains water above Y0.");
        List<Water> below=observed.water().stream().filter(w->w.y()<0).toList();
        if(below.isEmpty())return result(Classification.NORMAL_NO_WATER,0,1,prediction,List.of(),"No water below Y0. The Y0 layer is excluded.");
        var analysis=analyse(new Snapshot(observed.chunkX(),observed.chunkZ(),observed.bottom(),observed.height(),below),prediction,new Thresholds(.2,.5,.75));
        if(!prediction.available()||prediction.bottom()!=observed.bottom()||prediction.height()!=observed.height())return analysis;
        long unmatched=below.stream().filter(w->!prediction.wet(Math.floorMod(w.x(),16),w.y(),Math.floorMod(w.z(),16))).count();
        if(unmatched==0)return analysis;
        List<String> reasons=new ArrayList<>(analysis.reasons());
        reasons.add("Unexpected water below Y0, with no water above Y0 in this chunk. This is a location to inspect, not proof of player-placed water or a base.");
        return new Result(analysis.classification()==Classification.HIGH_CONFIDENCE_WATER_ANOMALY?analysis.classification():Classification.UNEXPLAINED_WATER,
                Math.max(.5,analysis.score()),Math.min(analysis.confidence(),prediction.complete()?.9:.45),
                analysis.biomeProbability(),analysis.surfaceProbability(),analysis.aquiferLikelihood(),analysis.expectedWater(),analysis.areas(),List.copyOf(reasons));
    }
    public static Result analyse(Snapshot s,Prediction p,Thresholds thresholds) {
        if(s.water().isEmpty()) return result(Classification.NORMAL_NO_WATER,0,1,p,List.of(),
                "The complete observed chunk contains no water; absence of water is not an anomaly.");
        if(!p.available() || p.bottom()!=s.bottom() || p.height()!=s.height())
            return result(Classification.INCONCLUSIVE,0,0,p,List.of(),p.available()?"Generator height range differs from the observed world.":p.reason());
        Map<Integer,Water> remaining=new HashMap<>();
        for(Water w:s.water()) remaining.put(index(Math.floorMod(w.x(),16),w.y()-s.bottom(),Math.floorMod(w.z(),16)),w);
        List<Area> areas=new ArrayList<>();
        boolean unknownEdges=false;int totalMatched=0,totalAquifer=0;
        while(!remaining.isEmpty()) {
            ArrayDeque<Integer> queue=new ArrayDeque<>();queue.add(remaining.keySet().iterator().next());
            List<Water> component=new ArrayList<>();
            while(!queue.isEmpty()) {
                int key=queue.removeFirst();Water w=remaining.remove(key);if(w==null) continue;
                component.add(w);int x=Math.floorMod(w.x(),16),z=Math.floorMod(w.z(),16),y=w.y()-s.bottom();
                if(x>0) queue.add(key-1);if(x<15) queue.add(key+1);
                if(z>0) queue.add(key-16);if(z<15) queue.add(key+16);
                if(y>0) queue.add(key-256);if(y<s.height()-1) queue.add(key+256);
            }
            int matched=0,above=0,aquifer=0,natural=0,structures=0;
            boolean isolated=false,enclosed=false;
            Set<String> sourcePositions=new HashSet<>();
            for(Water w:component) {
                int x=Math.floorMod(w.x(),16),z=Math.floorMod(w.z(),16),column=z*16+x;
                boolean wet=p.wet(x,w.y(),z);
                if(wet) matched++;
                if(w.y()>p.terrain()[column]+1 && !wet) above++;
                if(wet&&w.y()<p.terrain()[column]-3) aquifer++;
                if(wet&&waterBiome(p.biomes()[column])&&w.y()<=p.seaLevel()) natural++;
                if(p.structure(x,w.y(),z)) structures++;
                unknownEdges|=!w.neighboursKnown();
                isolated|=w.source()&&w.neighboursKnown()&&w.waterNeighbours()==0;
                enclosed|=w.source()&&w.neighboursKnown()&&w.solidNeighbours()==6;
                if(w.source())sourcePositions.add(w.x()+":"+w.y()+":"+w.z());
            }
            // Four equally spaced source positions support a channel pattern. Natural
            // water can have the same pattern, so seed agreement overrides it below.
            boolean repeated=false;
            for(Water w:component) if(w.source()) {
                for(int spacing=2;spacing<=4&&!repeated;spacing++) for(int axis=0;axis<2;axis++) {
                    boolean line=true;
                    for(int i=1;i<=3;i++) if(!sourcePositions.contains((w.x()+(axis==0?i*spacing:0))+":"+w.y()+":"+(w.z()+(axis==1?i*spacing:0)))) {line=false;break;}
                    repeated|=line;
                }
                if(repeated) break;
            }
            int n=component.size();double agreement=matched/(double)n;
            double points=(agreement<.1?2:0)+(above>0?5:0)+(isolated?3:0)+(enclosed?2:0)+(repeated?2:0)
                    -(aquifer>0?4:0)-(natural>0?5:0)-(structures>0?4:0);
            // Direct expected-water agreement beats incidental geometry in an ocean.
            double score=agreement>=.95?0:Math.clamp(points/14.0,0,1)*(1-agreement);
            totalMatched+=matched;totalAquifer+=aquifer;
            areas.add(new Area(n,matched,isolated,enclosed,repeated,above>0,aquifer>0,natural>0,structures>0,score));
        }
        // Components have equal weight. A huge ocean cannot accumulate a high score.
        double score=areas.stream().mapToDouble(Area::score).max().orElse(0);
        boolean exact=totalMatched==s.water().size();
        Classification cls;
        if(exact) cls=totalAquifer>0?Classification.POSSIBLE_AQUIFER:Classification.NORMAL_NATURAL_WATER;
        else if(score>=thresholds.high()&&p.complete()&&!unknownEdges) cls=Classification.HIGH_CONFIDENCE_WATER_ANOMALY;
        else if(score>=thresholds.unexplained()) cls=Classification.UNEXPLAINED_WATER;
        else if(score>=thresholds.normal()&&surfaceProbability(p)>=.1) cls=Classification.POSSIBLE_COASTAL_OR_RIVER_WATER;
        else if(totalAquifer==s.water().size()) cls=Classification.POSSIBLE_AQUIFER;
        else cls=Classification.INCONCLUSIVE;
        if(!p.complete()||unknownEdges) score=Math.min(score,Math.nextDown(thresholds.high()));
        List<String> reasons=new ArrayList<>();
        reasons.add(totalMatched+" of "+s.water().size()+" observed water blocks match predicted water.");
        if(areas.stream().anyMatch(Area::aboveSurface))reasons.add("Some unmatched water is above the predicted terrain surface.");
        if(areas.stream().anyMatch(Area::isolatedSource))reasons.add("Isolated source water was observed with all neighboring blocks available.");
        if(areas.stream().anyMatch(Area::enclosedSource))reasons.add("Source water is enclosed by six solid neighbors.");
        if(areas.stream().anyMatch(Area::repeatedPattern))reasons.add("Regular source-water spacing was observed; this is not proof of player activity.");
        if(totalAquifer>0)reasons.add("Seed-predicted underground water is compatible with natural aquifers.");
        if(!p.complete())reasons.add(p.reason());
        if(unknownEdges)reasons.add("Some neighbor chunks are unavailable; boundary evidence is incomplete.");
        reasons.add("Confidence describes model coverage, not a calibrated probability of player activity.");
        return result(cls,score,p.complete()&&!unknownEdges?.9:exact?.7:.45,p,areas,reasons.toArray(String[]::new));
    }
    private static double surfaceProbability(Prediction p) {
        return p.samples().stream().filter(s->s.waterAssociated()&&s.belowSeaLevel()).count()/(double)Math.max(1,p.samples().size());
    }
    private static Result result(Classification cls,double score,double confidence,Prediction p,List<Area> areas,String... reasons) {
        Double biome=p.available()?p.samples().stream().filter(Sample::waterAssociated).count()/(double)Math.max(1,p.samples().size()):null;
        Double surface=p.available()?surfaceProbability(p):null;
        Double aquifer=p.available()?p.samples().stream().filter(Sample::aquifer).count()/(double)Math.max(1,p.samples().size()):null;
        String expected=surface==null?"UNKNOWN":surface>=.75?"WATER_DOMINATED":surface>=.10?"MIXED_OR_COASTAL":"DRY_OR_UNLIKELY";
        return new Result(cls,score,confidence,biome,surface,aquifer,expected,List.copyOf(areas),List.of(reasons));
    }
}


