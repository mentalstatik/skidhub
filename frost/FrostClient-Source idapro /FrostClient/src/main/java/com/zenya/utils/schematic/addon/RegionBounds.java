package com.zenya.utils.schematic.addon;

/** Signed Litematica region dimensions extend inclusively from their origin. */
public final class RegionBounds {
    private RegionBounds() {}
    public static int minimum(int origin,int signedSize) {
        if(signedSize==0||signedSize==Integer.MIN_VALUE)throw new IllegalArgumentException("Invalid region size");
        return Math.toIntExact((long)origin+Math.min(0L,(long)signedSize+1));
    }
    public static int maximumExclusive(int origin,int signedSize) {
        return Math.toIntExact((long)minimum(origin,signedSize)+Math.abs(signedSize));
    }
}
