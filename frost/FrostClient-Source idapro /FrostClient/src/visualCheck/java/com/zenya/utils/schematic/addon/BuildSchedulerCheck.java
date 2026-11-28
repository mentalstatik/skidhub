package com.zenya.utils.schematic.addon;

import java.util.*;

/** Exercises the production layer/dependency and confirmation policies without a live server. */
public final class BuildSchedulerCheck {
    private static final class Task {
        final int id,y;
        final String item;
        BuildTask.State state=BuildTask.State.READY;
        final List<Task> dependencies=new ArrayList<>();
        Task(int id,int y,String item){this.id=id;this.y=y;this.item=item;}
    }
    public static void main(String[] args) {
        var tasks=new ArrayList<Task>();
        for(int i=0;i<34;i++)tasks.add(new Task(i,63+i/10,i%2==0?"stone":"glass"));
        for(int i=0;i<5;i++)tasks.get(i).state=BuildTask.State.PLACED;
        tasks.get(5).state=BuildTask.State.WAITING_SUPPORT;
        tasks.get(5).dependencies.add(tasks.get(10));
        tasks.get(6).state=BuildTask.State.OUT_OF_REACH;
        String selected="stone";int lastLayer=63,switches=0;
        for(int cycle=0;cycle<80&&tasks.stream().anyMatch(t->t.state!=BuildTask.State.PLACED);cycle++) {
            int layer=LayerQueue.lowest(tasks,t->t.state!=BuildTask.State.PLACED,t->t.y,-1);
            require(layer>=lastLayer,"Bottom-up layers do not move backward after completion");lastLayer=layer;
            String current=selected;
            Comparator<Task> order=BuildScheduler.order(t->1,t->t.item.equals(current),t->t.id,t->0);
            var ready=LayerQueue.ready(tasks,t->t.state==BuildTask.State.READY,t->t.y,layer,order);
            if(ready.isEmpty()) {
                var roots=tasks.stream().filter(t->t.y==layer&&t.state!=BuildTask.State.PLACED).toList();
                var dependencies=LayerQueue.prerequisites(roots,t->t.dependencies,t->t.state==BuildTask.State.PLACED,
                        t->t.state==BuildTask.State.READY,t->Math.abs(t.y-layer)<=1);
                if(dependencies.isEmpty()) {
                    require(tasks.get(6).state==BuildTask.State.OUT_OF_REACH,"Only blocked range remains");
                    require(BuildTask.shouldWake(false,true,true,false,false),"Player entering reach wakes target");
                    tasks.get(6).state=BuildTask.State.READY;
                    continue;
                }
                ready=dependencies.stream().sorted(order).toList();
                require(ready.size()==1&&ready.getFirst()==tasks.get(10),"Only minimum declared upper support is borrowed");
            }
            Task chosen=ready.getFirst();
            if(!chosen.item.equals(selected)){switches++;selected=chosen.item;}
            chosen.state=BuildTask.State.PLACED;
            if(tasks.get(10).state==BuildTask.State.PLACED&&tasks.get(5).state==BuildTask.State.WAITING_SUPPORT)
                tasks.get(5).state=BuildTask.State.READY;
        }
        require(tasks.stream().allMatch(t->t.state==BuildTask.State.PLACED),"5/34 reaches 34/34 beyond four iterations");
        require(switches<=10,"Ready items are grouped instead of alternating every placement");
        var a=new Task(0,63,"stone");var b=new Task(1,64,"stone");
        a.dependencies.add(b);b.dependencies.add(a);a.state=b.state=BuildTask.State.WAITING_SUPPORT;
        require(LayerQueue.prerequisites(List.of(a),t->t.dependencies,t->false,t->t.state==BuildTask.State.READY,t->true).isEmpty(),"Cyclic dependencies terminate without blind retries");
        var ceiling=new Task(40,64,"stone");ceiling.state=BuildTask.State.WAITING_DEPENDENCY;
        var upperWall=new Task(41,68,"stone");ceiling.dependencies.add(upperWall);
        require(LayerQueue.prerequisites(List.of(ceiling),t->t.dependencies,t->t.state==BuildTask.State.PLACED,t->t.state==BuildTask.State.READY,t->true).equals(Set.of(upperWall)),
                "A tall water container can finish its declared upper wall before sealing a lower access hole");
        require(!BuildTask.shouldWake(false,false,true,false,true),"Unrelated movement/inventory does not wake support failures");
        require(!BuildTask.shouldWake(false,true,false,true,false),"Unchanged blocked task stays asleep");
        require(BuildTask.shouldWake(true,false,false,false,false),"Changed support wakes its dependent");
        require(!BuildScheduler.positionalRetryDue(99,40,true)&&BuildScheduler.positionalRetryDue(100,40,true),"Unchanged out-of-reach tasks retry after their bounded cooldown");
        require(!BuildScheduler.positionalRetryDue(100,40,false),"Dependency failures do not busy-loop as positional retries");
        var verify=new PendingVerification<String,String>(List.of("lower","upper"));
        verify.update("unrelated","door");
        for(int i=0;i<10;i++)require(verify.tick(true,true,false,false,false)==PendingVerification.Result.WAIT,"Client prediction alone cannot confirm early");
        verify.update("lower","door");
        require(verify.tick(true,true,false,false,false)==PendingVerification.Result.WAIT,"Both linked states must be acknowledged");
        verify.update("upper","door");
        require(verify.tick(true,true,false,true,false)==PendingVerification.Result.VERIFIED,"Linked update and world agree");
        var reject=new PendingVerification<String,String>(List.of("target"));reject.update("target","air");
        for(int i=0;i<79;i++)require(reject.tick(true,true,false,false,false)==PendingVerification.Result.WAIT,"Wait through server response window");
        require(reject.tick(true,true,false,false,false)==PendingVerification.Result.FAILED,"Contradictory server update defeats client ghost block");
        var partial=new PendingVerification<String,String>(List.of("slab"));partial.update("slab","bottom");
        partial.tick(false,true,true,false,true);partial.tick(false,true,true,false,true);
        require(partial.tick(false,true,true,false,true)==PendingVerification.Result.PARTIAL,"First slab acknowledges partial quantity without completing double slab");
        var ghostPartial=new PendingVerification<String,String>(List.of("slab"));ghostPartial.update("slab","bottom");
        for(int i=0;i<79;i++)require(ghostPartial.tick(true,true,true,false,true)==PendingVerification.Result.WAIT,"Partial acknowledgement cannot promote a client-only full state");
        require(ghostPartial.tick(true,true,true,false,true)==PendingVerification.Result.FAILED,"Contradictory partial acknowledgement cannot complete a ghost double slab");
        var fallback=new PendingVerification<String,String>(List.of("target"));
        for(int i=0;i<79;i++)require(fallback.tick(true,true,false,false,false)==PendingVerification.Result.WAIT,"Snapshot fallback cannot bypass response deadline");
        require(fallback.tick(true,true,false,false,false)==PendingVerification.Result.VERIFIED,"Stable world snapshot fallback verifies after deadline");
        System.out.println("Builder scheduler: 5/34 to 34/34, layers, item grouping, dependency cycles, targeted wakes and server verification passed.");
    }
    private static void require(boolean value,String message){if(!value)throw new AssertionError(message);}
}
