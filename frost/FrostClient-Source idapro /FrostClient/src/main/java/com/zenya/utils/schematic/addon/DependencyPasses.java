package com.zenya.utils.schematic.addon;

import java.util.HashSet;
import java.util.Set;

/** Defers individual tasks for one scan; scans have no global completion limit. */
public final class DependencyPasses<T> {
    private final Set<T> deferred = new HashSet<>();
    private int pass;
    public int pass(){return pass;}
    public boolean eligible(T task){return !deferred.contains(task);}
    public void defer(T task){deferred.add(task);}
    public void advance(){pass++;deferred.clear();}
    public void reset(){pass=0;deferred.clear();}
}
