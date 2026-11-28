package com.zenya.utils;

import java.util.Random;

/** Smooth per-turn motor profile. Random samples are chosen once, not every camera frame. */
public final class TunnelTurnProfile {
    public record Motion(float limit,float response,float acceleration,float pitch) {}
    private final Random random;
    private final double[] pace=new double[5],response=new double[5],acceleration=new double[5];
    private double initialAngle=1,peak=10,pitchArc;
    public TunnelTurnProfile(Random random){this.random=random;begin(0,false);}
    public void begin(double angle,boolean crawl){
        initialAngle=Math.max(1,Math.abs(angle));
        peak=8+Math.min(5,initialAngle/24)+random.nextDouble()*5;
        pitchArc=(random.nextDouble()*2-1)*(crawl?.28:.65);
        for(int i=0;i<pace.length;i++){
            pace[i]=.72+random.nextDouble()*.56;
            response[i]=6.5+random.nextDouble()*6;
            acceleration[i]=7+random.nextDouble()*8;
        }
    }
    public Motion sample(double remaining){
        double progress=Math.max(0,Math.min(1,1-Math.abs(remaining)/initialAngle));
        double arc=Math.sin(Math.PI*progress);
        // Different acceleration, cruise and settling characteristics, all continuously interpolated.
        float cap=(float)Math.max(4,peak*interpolate(pace,progress)*(.72+.28*arc));
        return new Motion(cap,(float)interpolate(response,progress),(float)interpolate(acceleration,progress),
                (float)(pitchArc*arc*arc));
    }
    private static double interpolate(double[] points,double progress){
        double t=progress*(points.length-1);int i=Math.min(points.length-2,(int)t);double u=t-i;
        double eased=u*u*u*(u*(u*6-15)+10); // zero first/second derivative at each random knot
        return points[i]+(points[i+1]-points[i])*eased;
    }
}
