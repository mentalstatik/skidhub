package com.zenya.utils;

import java.util.Random;

/** Occasional small corrections, sampled per tick and smoothed by FrameTurn. */
public final class TunnelHeadMotion {
    public record Offset(float yaw,float pitch) {}
    private static final Offset ZERO=new Offset(0,0);
    private final Random random;
    private int next,start=-1,duration;
    private double yaw,pitch,cycles;
    public TunnelHeadMotion(Random random){this.random=random;reset(0);}
    public void reset(int tick){start=-1;next=tick+100+random.nextInt(221);}
    public Offset sample(int tick,boolean crawl,boolean allowed){
        if(!allowed){start=-1;next=Math.max(next,tick+40);return ZERO;}
        if(start<0){
            if(tick<next)return ZERO;
            start=tick;duration=10+random.nextInt(11);
            yaw=(random.nextDouble()*2-1);pitch=(random.nextDouble()*2-1);cycles=.7+random.nextDouble()*.6;
        }
        double t=(tick-start)/(double)duration;
        if(t>=1){reset(tick);return ZERO;}
        double envelope=Math.pow(Math.sin(Math.PI*t),2);
        return new Offset((float)(yaw*(crawl?.16:.55)*envelope*Math.sin(2*Math.PI*cycles*t)),
                (float)(pitch*(crawl?.08:.28)*envelope*Math.sin(Math.PI*1.4*t)));
    }
}
