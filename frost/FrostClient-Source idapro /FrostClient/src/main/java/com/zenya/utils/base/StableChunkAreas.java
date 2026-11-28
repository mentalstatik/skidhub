package com.zenya.utils.base;

import java.util.*;
import com.zenya.utils.base.BaseEvidence.*;

/** Admission and retirement are deliberately asymmetric to suppress scan flicker. */
public final class StableChunkAreas {
    private static final class Memory { Candidate candidate; int seen, missed; }
    private final Map<Cell,Memory> cells=new HashMap<>();
    public void clear(){cells.clear();}
    public List<Candidate> update(List<Candidate> input,Cell center,int radius){
        Set<Cell> present=new HashSet<>();
        for(Candidate c:input){
            if(!present.add(c.cell()))continue;
            Memory m=cells.computeIfAbsent(c.cell(),ignored->new Memory());
            m.candidate=c;m.seen=Math.min(3,m.seen+1);m.missed=0;
        }
        cells.entrySet().removeIf(e->{
            Memory m=e.getValue();
            if(!present.contains(e.getKey())){m.missed++;if(m.seen<3)m.seen=0;}
            return m.missed>=6||Math.max(Math.abs(e.getKey().x()-center.x()),Math.abs(e.getKey().z()-center.z()))>radius;
        });
        return cells.values().stream().filter(m->m.seen>=3).map(m->m.candidate)
            .sorted(Comparator.comparing(Candidate::high).reversed().thenComparing(Comparator.comparingInt(Candidate::score).reversed())
            .thenComparingInt(c->c.cell().x()).thenComparingInt(c->c.cell().z())).toList();
    }
}
