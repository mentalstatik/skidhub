package com.zenya.utils.base;

import java.util.*;
import com.zenya.utils.base.BaseEvidence.*;

/** Uses unique scanned chunks, not repeated detections, to estimate local background noise. */
public final class AdaptiveBaseline {
    private record Key(String scanner,Cell cell) {}
    private record Sample(Set<Family> families,long tick) {}
    private final Map<Key,Sample> samples=new HashMap<>();
    private final EnumMap<Family,Double> prevalence=new EnumMap<>(Family.class);
    public record Profile(int sensitivity,int rockMinimum,int rockScore,int minScore,int highScore,int passes,
                          double growthScale,int sealedRun,int crossRun) {}
    private long lastUpdate=-1;
    public void clear() {samples.clear();prevalence.clear();lastUpdate=-1;}
    public void observe(String scanner,Cell cell,Collection<Signal> signals,long tick) {
        EnumSet<Family> families=EnumSet.noneOf(Family.class);
        signals.forEach(s -> families.add(s.family()));
        samples.put(new Key(scanner,cell),new Sample(families,tick));
    }
    public void update(Cell center,int radius,long tick) {
        samples.entrySet().removeIf(e -> tick-e.getValue().tick>2400 || Math.abs(e.getKey().cell.x()-center.x())>radius
                || Math.abs(e.getKey().cell.z()-center.z())>radius);
        // A terrain-only scan is not a negative growth observation.
        for(Family family:Family.values()) {
            Map<Cell,Boolean> chunks=new HashMap<>();
            samples.forEach((key,value) -> {
                if(family==Family.GROWTH && key.scanner.equals("terrain")) return;
                chunks.merge(key.cell,value.families.contains(family),(a,b) -> a||b);
            });
            double target=0;
            if(chunks.size()>=24) {
                long count=chunks.values().stream().filter(Boolean::booleanValue).count();
                target=count/(double)chunks.size();
            }
            double old=prevalence.getOrDefault(family,0.0);
            // Time-based smoothing: repeated updates in one tick cannot accelerate adaptation.
            double blend=lastUpdate<0?1:1-Math.exp(-Math.max(0,tick-lastUpdate)/400.0);
            prevalence.put(family,old+(target-old)*blend);
        }
        if(samples.keySet().stream().map(Key::cell).distinct().count()>=24) lastUpdate=tick;
    }
    private double noise(Family family) {
        return Math.min(1.0,prevalence.getOrDefault(family,0.0)*2);
    }
    public double noise() { return Math.max(noise(Family.TERRAIN),noise(Family.GROWTH)); }
    public List<Signal> adjust(Collection<Signal> signals) {
        return signals.stream().map(s -> {
            double common=prevalence.getOrDefault(s.family(),0.0);
            // Common natural signals lose weight; adaptation never promotes a weak source to strong.
            double factor=Math.max(.4,1-common);
            return new Signal(s.family(),Math.max(1,(int)Math.round(s.weight()*factor)),s.reason(),s.strong());
        }).toList();
    }
    public Profile profile(int strictness,boolean adaptive) {
        double strict=Math.max(0,Math.min(100,strictness))/100.0;
        double terrain=adaptive?noise(Family.TERRAIN):0;
        double growth=adaptive?noise(Family.GROWTH):0;
        double noise=Math.max(terrain,growth);
        return new Profile((int)Math.round(6+strict*12+growth*4),(int)Math.round(12+strict*12+terrain*8),
                (int)Math.round(5+strict*2+terrain), (int)Math.round(8+strict*16),
                (int)Math.round(80+strict*10+noise*4), 2+(strict>=.7?1:0)+(noise>=.5?1:0),
                1+strict*.15+growth*.25,5+(int)Math.round(terrain*2),7+(int)Math.round(terrain*3));
    }
}
