package com.zenya.utils.schematic.addon;

/** Bounded unchanged rescans; progress starts a fresh observation window. */
public final class BuildRetryController {
    public enum Decision { COMPLETE, RETRY, WAIT_FOR_CHANGE }
    private int completedBefore, unchangedScans;
    public void reset(int completed){completedBefore=completed;unchangedScans=0;}
    public Decision scanned(int completed,int automaticTotal){
        if(completed==automaticTotal)return Decision.COMPLETE;
        if(completed>completedBefore)unchangedScans=0;
        else unchangedScans++;
        completedBefore=completed;
        return unchangedScans>=2?Decision.WAIT_FOR_CHANGE:Decision.RETRY;
    }
}
