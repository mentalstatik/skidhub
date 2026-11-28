package com.zenya.utils.schematic.addon;

import java.util.*;

/** Server observations are scoped to a single placement, never borrowed from an older attempt. */
public final class PendingVerification<P,S> {
    public enum Result { WAIT, VERIFIED, PARTIAL, FAILED }
    private final Set<P> positions;
    private final Map<P,S> updates=new HashMap<>();
    private int ticks;
    public PendingVerification(Collection<P> positions) { this.positions=Set.copyOf(positions); }
    public void update(P position,S state) { if(positions.contains(position)) updates.put(position,state); }
    public boolean observes(P position) { return positions.contains(position); }
    public Map<P,S> updates() { return Map.copyOf(updates); }
    public Result tick(boolean worldMatches,boolean changed,boolean partial,boolean serverMatches,boolean serverPartial) {
        return tick(worldMatches,changed,partial,serverMatches,serverPartial,serverMatches);
    }
    public Result tick(boolean worldMatches,boolean changed,boolean partial,boolean serverMatches,boolean serverPartial,boolean serverCompatible) {
        ticks++;
        // Never confirm from the client's same-tick placement prediction.
        if(ticks>=3 && !updates.isEmpty()) {
            if(worldMatches && serverMatches) return Result.VERIFIED;
            if(!worldMatches && changed && partial && serverPartial) return Result.PARTIAL;
        }
        // Chunk snapshots/server implementations may omit individual updates. Allow a settled
        // world-state fallback only after the full response window, and no contradictory update.
        if(ticks<80) return Result.WAIT;
        if(worldMatches && (updates.isEmpty()||serverCompatible)) return Result.VERIFIED;
        if(!worldMatches && changed && partial && (updates.isEmpty()||serverPartial)) return Result.PARTIAL;
        return Result.FAILED;
    }
}
