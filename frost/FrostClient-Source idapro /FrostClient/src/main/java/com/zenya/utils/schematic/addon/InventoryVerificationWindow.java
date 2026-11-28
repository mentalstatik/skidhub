package com.zenya.utils.schematic.addon;

import java.util.Map;

/** Client ticks, not sleeps: settle complete inventory counts, bounded by a timeout. */
public final class InventoryVerificationWindow {
    public enum Result { WAIT, VERIFIED, TIMED_OUT }
    private Map<?,Integer> previous;
    private int ticks,stable;
    public void reset(){previous=null;ticks=stable=0;}
    public Result observe(Map<?,Integer> current,boolean complete){
        ticks++;
        stable=previous!=null&&previous.equals(current)?stable+1:0;
        previous=Map.copyOf(current);
        if(complete&&stable>=4)return Result.VERIFIED;
        return ticks>=100?Result.TIMED_OUT:Result.WAIT;
    }
}
