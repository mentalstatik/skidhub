package com.zenya.utils.schematic.addon;

import java.util.*;
import java.util.function.*;

/** Shared layer selection used by the scheduler and deterministic regression scenarios. */
public final class LayerQueue {
    private LayerQueue() {}
    public static <T> int lowest(Collection<T> tasks, Predicate<T> unfinished, ToIntFunction<T> y, int fallback) {
        return tasks.stream().filter(unfinished).mapToInt(y).min().orElse(fallback);
    }
    public static <T> List<T> ready(Collection<T> tasks, Predicate<T> ready, ToIntFunction<T> y,
                                   int layer, Comparator<T> ordering) {
        return tasks.stream().filter(ready).filter(t -> y.applyAsInt(t)==layer).sorted(ordering).toList();
    }
    /** Follow only declared support edges; unrelated adjacent blocks are never prerequisites. */
    public static <T> Set<T> prerequisites(Collection<T> roots, Function<T,Collection<T>> dependencies,
                                         Predicate<T> finished, Predicate<T> ready, Predicate<T> allowed) {
        Set<T> visited=new LinkedHashSet<>(), result=new LinkedHashSet<>();
        ArrayDeque<T> pending=new ArrayDeque<>(roots);
        while(!pending.isEmpty()) {
            T task=pending.removeFirst();
            if(!visited.add(task)) continue;
            for(T dependency:dependencies.apply(task)) {
                if(finished.test(dependency)||!allowed.test(dependency)) continue;
                if(ready.test(dependency)) result.add(dependency);
                else pending.addLast(dependency);
            }
        }
        return result;
    }
}
