package com.zenya.utils;

import java.util.*;

/** Resumable, same-height route search. Costs describe the complete mining footprint. */
public final class TunnelRoutePlanner {
    public record Cell(int x, int z) {
        public Cell step(int direction) { return new Cell(x + DX[direction], z + DZ[direction]); }
    }
    public interface Terrain { int cost(Cell destination, int direction); }
    public static final int BLOCKED = -1;
    public static final int[] DX = {0, -1, 0, 1}, DZ = {1, 0, -1, 0};
    private record Key(Cell cell, int direction) {}
    private record Node(Key key, int cost, int estimate, Node parent, long order) {}
    private final PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingInt(Node::estimate)
            .thenComparingLong(Node::order));
    private final Map<Key, Integer> costs = new HashMap<>();
    private final Map<Key, Integer> terrainCosts = new HashMap<>();
    private final Cell start, goal;
    private final int forward;
    private final Terrain terrain;
    private Node best;
    private long order;
    private int expanded;
    private boolean finished;

    public TunnelRoutePlanner(Cell start, Cell goal, int forward, Terrain terrain) {
        this.start = start; this.goal = goal; this.forward = forward; this.terrain = terrain;
        best = new Node(new Key(start, forward), 0, heuristic(start), null, order++);
        open.add(best); costs.put(best.key, 0);
    }
    private int heuristic(Cell p) { return (Math.abs(p.x-goal.x)+Math.abs(p.z-goal.z))*10; }
    /** Both a work limit and a time limit; a running search never requires movement to stop. */
    public void advance(int workLimit, long nanos) {
        long end = System.nanoTime() + nanos;
        for (int work=0; !finished && work<workLimit && System.nanoTime()<end; work++) {
            Node at = open.poll();
            if (at == null || expanded >= 8000) { finished = true; break; }
            if (at.cost != costs.getOrDefault(at.key, Integer.MAX_VALUE)) continue;
            expanded++;
            if (heuristic(at.key.cell) < heuristic(best.key.cell)) best = at;
            if (at.key.cell.equals(goal)) { best = at; finished = true; break; }
            for (int d=0; d<4; d++) {
                Cell next = at.key.cell.step(d);
                int dx=next.x-start.x, dz=next.z-start.z;
                int progress=dx*DX[forward]+dz*DZ[forward];
                int lateral=Math.abs(dx*DZ[forward]-dz*DX[forward]);
                if (progress < -4 || progress > 160 || lateral > 32) continue;
                Key key=new Key(next,d);
                int terrainCost=terrainCosts.computeIfAbsent(key,k->terrain.cost(k.cell,k.direction));
                if (terrainCost < 0) continue;
                int cost=at.cost+10+terrainCost+(d==at.key.direction?0:7)
                        +(d==((forward+2)&3)?25:0);
                if (cost >= costs.getOrDefault(key,Integer.MAX_VALUE)) continue;
                costs.put(key,cost);
                open.add(new Node(key,cost,cost+heuristic(next),at,order++));
            }
        }
    }
    public boolean finished() { return finished; }
    public List<Cell> result() {
        return finished ? bestPath() : List.of();
    }
    /** An already explored prefix can extend movement while the longer search continues. */
    public List<Cell> bestPath() {
        if (best.parent == null) return List.of();
        ArrayList<Cell> path=new ArrayList<>();
        for (Node node=best;node!=null;node=node.parent) path.add(node.key.cell);
        Collections.reverse(path);
        return List.copyOf(path);
    }
    public static int direction(Cell from, Cell to) {
        for (int d=0;d<4;d++) if (from.step(d).equals(to)) return d;
        return -1;
    }
}
