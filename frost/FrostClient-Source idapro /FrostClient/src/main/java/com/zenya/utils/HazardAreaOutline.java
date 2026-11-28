package com.zenya.utils;

import java.util.*;

/** Outline the union of marked cells, leaving no grid or doubled internal edges. */
public final class HazardAreaOutline {
    public record Cell(int x,int z) {}
    public record Edge(int x1,int z1,int x2,int z2,int severity) {}
    public static List<Edge> build(Map<Cell,Integer> cells) {
        ArrayList<Edge> edges=new ArrayList<>();
        cells.forEach((p,severity)->{
            int x=p.x,z=p.z;
            if(!cells.containsKey(new Cell(x,z-1))) edges.add(new Edge(x,z,x+1,z,severity));
            if(!cells.containsKey(new Cell(x,z+1))) edges.add(new Edge(x,z+1,x+1,z+1,severity));
            if(!cells.containsKey(new Cell(x-1,z))) edges.add(new Edge(x,z,x,z+1,severity));
            if(!cells.containsKey(new Cell(x+1,z))) edges.add(new Edge(x+1,z,x+1,z+1,severity));
        });
        // Long boundaries are single strokes, rather than a row of capped one-block lines.
        record Line(boolean horizontal,int fixed,int severity) {}
        Map<Line,List<Edge>> lines=new HashMap<>();
        for(Edge e:edges) {
            boolean horizontal=e.z1==e.z2;
            lines.computeIfAbsent(new Line(horizontal,horizontal?e.z1:e.x1,e.severity),k->new ArrayList<>()).add(e);
        }
        ArrayList<Edge> merged=new ArrayList<>();
        lines.forEach((line,parts)->{
            parts.sort(Comparator.comparingInt(e->line.horizontal?e.x1:e.z1));
            Edge run=null;
            for(Edge e:parts) {
                if(run!=null && run.x2==e.x1 && run.z2==e.z1) run=new Edge(run.x1,run.z1,e.x2,e.z2,run.severity);
                else { if(run!=null) merged.add(run); run=e; }
            }
            if(run!=null) merged.add(run);
        });
        return List.copyOf(merged);
    }
    private HazardAreaOutline() {}
}
