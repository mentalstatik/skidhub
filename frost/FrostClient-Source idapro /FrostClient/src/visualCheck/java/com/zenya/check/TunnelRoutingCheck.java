package com.zenya.check;

import com.zenya.utils.TunnelRoutePlanner;
import com.zenya.utils.TunnelMiningSafety;
import java.util.*;
import static com.zenya.utils.TunnelMiningSafety.Block.*;

public final class TunnelRoutingCheck {
    private static void check(boolean condition,String text) { if(!condition) throw new AssertionError(text); }
    private static List<TunnelRoutePlanner.Cell> route(TunnelRoutePlanner.Terrain terrain) {
        var search=new TunnelRoutePlanner(new TunnelRoutePlanner.Cell(0,0),new TunnelRoutePlanner.Cell(0,30),0,terrain);
        for(int i=0;i<1000&&!search.finished();i++) search.advance(64,5_000_000);
        check(search.finished(),"search must terminate within its work budget");
        return search.result();
    }
    public static void main(String[] args) {
        var cleanEdge=new com.zenya.utils.TunnelBaseSignals.RaidObservation(10426,-51,-61332,0);
        var wreckage=new com.zenya.utils.TunnelBaseSignals.RaidObservation(10401,-56,-61334,53);
        int siteScore=com.zenya.utils.TunnelBaseSignals.siteRaidScore(cleanEdge,List.of(cleanEdge,wreckage));
        check(siteScore==53,"nearby wreckage must apply to a clean-looking part of the same site");
        check(!com.zenya.utils.TunnelBaseSignals.acceptsRaidScore(siteScore,17),"raid limit 17 rejects site score 53");
        check(!com.zenya.utils.TunnelBaseSignals.acceptsRaidScore(-1,100),"unknown cannot authorize disconnect");
        check(com.zenya.utils.TunnelBaseSignals.acceptsRaidScore(17,17),"inclusive configured raid threshold");
        check(com.zenya.utils.TunnelBaseSignals.siteRaidScore(cleanEdge,List.of(
                new com.zenya.utils.TunnelBaseSignals.RaidObservation(10526,-51,-61332,85)))==0,"distant site does not contaminate local evidence");
        check(com.zenya.utils.TunnelBaseSignals.sourcePriority("Highly Sus Chunks")==1,"renamed finder retains priority");
        check(com.zenya.utils.TunnelBaseSignals.damageScore(.3,8,0,0,0,100)<0,"missing structural evidence is unknown, not clean");
        check(com.zenya.utils.TunnelBaseSignals.damageScore(.3,8,0,8,12,100)>30,"exposed storage wreckage can exceed the default raid threshold");
        check(com.zenya.module.modules.smps.ChunkSearchProvider.class.isAssignableFrom(
                com.zenya.module.modules.smps.HighlySuspiciousChunks.class),"Highly Suspicious exposes its calculated areas to navigation");
        check(!com.zenya.utils.TunnelFinderNavigation.reachedChunkInterior(.5,.5,0,0),"chunk edge does not count as inspected");
        check(com.zenya.utils.TunnelFinderNavigation.reachedChunkInterior(8.5,8.5,0,0),"chunk interior counts as inspected");
        check(com.zenya.utils.TunnelFinderNavigation.reachedChunkInterior(-7.5,-7.5,-1,-1),"negative chunk core coordinates");
        var behind=com.zenya.utils.TunnelFinderNavigation.toward(0,0,0,-160);
        check(behind.direction()==2&&behind.z()==-144,"explicit finder target can be behind initial heading");
        var diagonal=com.zenya.utils.TunnelFinderNavigation.toward(0,0,300,200);
        check(diagonal.direction()==3&&diagonal.x()==144&&diagonal.z()==28,"far diagonal goal fits staged search bounds");
        var sideways=com.zenya.utils.TunnelFinderNavigation.toward(0,0,-40,8);
        var finderSearch=new TunnelRoutePlanner(new TunnelRoutePlanner.Cell(0,0),
                new TunnelRoutePlanner.Cell(sideways.x(),sideways.z()),sideways.direction(),(p,d)->0);
        for(int n=0;n<1000&&!finderSearch.finished();n++)finderSearch.advance(96,5_000_000);
        check(finderSearch.finished()&&finderSearch.result().getLast().equals(new TunnelRoutePlanner.Cell(-40,8)),
                "planner reaches finder area outside old 28-block lateral corridor");
        var head=new com.zenya.utils.TunnelHeadMotion(new Random(82));
        int moving=0;
        for(int tick=0;tick<10000;tick++){
            var offset=head.sample(tick,true,true);
            check(Math.abs(offset.yaw())<=.161&&Math.abs(offset.pitch())<=.081,"crawl correction stays inside aim envelope");
            if(offset.yaw()!=0||offset.pitch()!=0)moving++;
        }
        check(moving>0&&moving<2000,"head corrections are occasional, not constant shaking");
        var cancelled=head.sample(10001,false,false);
        check(cancelled.yaw()==0&&cancelled.pitch()==0,"unsafe aim suppresses correction immediately");
        var profile=new com.zenya.utils.TunnelTurnProfile(new Random(679));
        var profiles=new HashSet<com.zenya.utils.TunnelTurnProfile.Motion>();
        for(boolean crawlMode:new boolean[]{false,true})for(int turn=0;turn<100;turn++){
            profile.begin(90,crawlMode);
            var first=profile.sample(90);profiles.add(first);
            check(first.pitch()==0&&Math.abs(profile.sample(0).pitch())<1e-6,"turn pitch starts and settles level");
            var previous=first;
            for(int step=1;step<=1000;step++){
                var m=profile.sample(90-step*.09);
                check(m.equals(profile.sample(90-step*.09)),"same turn progress never resamples noise");
                check(m.limit()>=4&&m.limit()<24&&m.response()>=6.5&&m.response()<=12.5,"bounded turn speed and response");
                check(Math.abs(m.pitch())<=(crawlMode?.281:.651),"crawl head movement stays inside narrow aiming envelope");
                check(Math.abs(m.limit()-previous.limit())<.2&&Math.abs(m.response()-previous.response())<.2,
                        "smooth progression across random phase knots, without speed jumps");
                previous=m;
            }
        }
        check(profiles.size()==200,"each turn receives its own response/acceleration profile");
        check(com.zenya.utils.TunnelBaseSignals.family("minecraft:observer")!=0,"farm machinery is a lead");
        check(com.zenya.utils.TunnelBaseSignals.family("minecraft:stone")==0,"natural stone is not a base lead");
        check(com.zenya.utils.TunnelBaseSignals.family("minecraft:obsidian")==0,"natural obsidian is not proof of a base");
        check(com.zenya.utils.TunnelBaseSignals.sourcePriority("Legacy Chunk Finder")<com.zenya.utils.TunnelBaseSignals.sourcePriority("Highly Suspicious Chunks"),"Legacy has strict source priority");
        var leads=new HashMap<com.zenya.utils.TunnelBaseSignals.Cell,com.zenya.utils.TunnelBaseSignals.Count>();
        com.zenya.utils.TunnelBaseSignals.add(leads,7,-20,0,true,0);
        com.zenya.utils.TunnelBaseSignals.add(leads,8,-20,0,true,0);
        com.zenya.utils.TunnelBaseSignals.add(leads,80,-20,0,true,0);
        var grouped=com.zenya.utils.TunnelBaseSignals.leads(leads);
        check(grouped.getFirst().count().storage()==2,"adjacent bin boundary storages combine");
        check(grouped.stream().noneMatch(l->l.count().storage()>2),"remote storages do not chain into the cluster");
        check(com.zenya.utils.TunnelBaseSignals.leads(leads).equals(grouped),"rescanning same evidence does not multiply counts");
        check(com.zenya.utils.TunnelBaseSignals.damageScore(.6,100,0,0,100,100)==0,"water and cave air alone do not imply a raid");
        check(com.zenya.utils.TunnelBaseSignals.damageScore(.3,8,5,6,50,100)>30,"independent structural damage raises raid score");
        check(com.zenya.utils.TunnelBaseSignals.damageScore(.3,8,5,6,50,10)<0,"insufficient loaded evidence remains unknown");
        check(TunnelMiningSafety.crawlCost((x,y,z)->SOLID,0,0,1,0)==2,"crawl mines exactly one block in solid rock");
        TunnelMiningSafety.Terrain crawl=(x,y,z)->y==0&&x==0?AIR:SOLID;
        check(TunnelMiningSafety.crawlCost(crawl,0,0,1,0)==0,"existing 1x1 tunnel remains traversable");
        TunnelMiningSafety.Terrain bend=(x,y,z)->y==0&&((x==0&&z<=0)||(z==0&&x>=0))?AIR:SOLID;
        check(TunnelMiningSafety.crawlCost(bend,0,0,0,3)==0,"roofed 1x1 bend remains valid after mining");
        check(TunnelMiningSafety.crawlEnvelope(bend,.55,0,.55),"crawl movement remains safe while turning at bend");
        check(TunnelMiningSafety.crawlCost((x,y,z)->y>=0&&y<=1&&x==0?AIR:SOLID,0,0,1,0)<0,"reject two-high walking tunnel");
        check(TunnelMiningSafety.crawlCost((x,y,z)->y==0&&Math.abs(x)<=1?AIR:SOLID,0,0,1,0)<0,"reject wider tunnel");
        check(TunnelMiningSafety.crawlCost((x,y,z)->z==2&&y>=0&&y<=2?AIR:SOLID,0,0,1,0)<0,"leave a block before tall opening");
        check(TunnelMiningSafety.crawlCost((x,y,z)->y==1?FALLING:SOLID,0,0,1,0)<0,"reject falling crawl roof");
        check(TunnelMiningSafety.crawlCost((x,y,z)->y==1?UNSUPPORTED:SOLID,0,0,1,0)<0,"reject partial ceiling that could allow standing");
        check(TunnelMiningSafety.crawlCost((x,y,z)->y==-1?AIR:SOLID,0,0,1,0)<0,"reject crawl floor drop");
        check(TunnelMiningSafety.crawlCost((x,y,z)->x==1&&y==0?FLUID:SOLID,0,0,1,0)<0,"reject crawl fluid exposure");
        check(TunnelMiningSafety.crawlCost((x,y,z)->x==1?UNKNOWN:SOLID,0,0,1,0)<0,"reject unknown crawl side wall");
        check(TunnelMiningSafety.crawlEnvelope(crawl,.5,0,1.5),"centered crawl body stays under roof");
        check(!TunnelMiningSafety.crawlEnvelope((x,y,z)->x==1&&y==1?AIR:crawl.at(x,y,z),.85,0,1.5),"full-width check stops strafe into a roof opening");
        TunnelMiningSafety.Terrain tallCrossing=(x,y,z)->Math.abs(x)<=2&&z>=5&&z<=10&&y>=0&&y<=2?AIR:SOLID;
        var crawlDetour=route((p,d)->TunnelMiningSafety.crawlCost(tallCrossing,p.x(),0,p.z(),d));
        check(!crawlDetour.isEmpty()&&crawlDetour.getLast().equals(new TunnelRoutePlanner.Cell(0,30)),"crawl planner detours around a tall tunnel");
        check(crawlDetour.stream().noneMatch(p->Math.abs(p.x())<=2&&p.z()>=5&&p.z()<=10),"crawl route never enters taller tunnel");
        check(com.zenya.utils.TunnelLocomotion.reached(.5,1.82,0,1,0),"sprint overshoot consumes waypoint");
        check(com.zenya.utils.TunnelLocomotion.reached(-.82,.5,-1,0,1),"negative-X overshoot consumes waypoint");
        check(!com.zenya.utils.TunnelLocomotion.reached(.5,1.1,0,1,0),"do not turn before reaching waypoint");
        check(!com.zenya.utils.TunnelLocomotion.reached(1.1,1.82,0,1,0),"wrong lateral corridor must not consume waypoint");
        var areas=new HashMap<com.zenya.utils.HazardAreaOutline.Cell,Integer>();
        for(int x=0;x<4;x++)for(int z=0;z<3;z++)areas.put(new com.zenya.utils.HazardAreaOutline.Cell(x,z),3);
        var perimeter=com.zenya.utils.HazardAreaOutline.build(areas);
        check(perimeter.size()==4,"solid hazard area needs four merged outer strokes, no grid");
        check(perimeter.stream().mapToInt(e->Math.abs(e.x2()-e.x1())+Math.abs(e.z2()-e.z1())).sum()==14,"exact rectangular perimeter");
        areas.remove(new com.zenya.utils.HazardAreaOutline.Cell(1,1));
        check(com.zenya.utils.HazardAreaOutline.build(areas).size()==8,"preserve real safe holes inside a hazard area");
        var open=route((p,d)->0);
        check(open.size()==31,"straight supported tunnel should not zigzag");
        check(open.stream().allMatch(p->p.x()==0),"preserve initial heading");
        var obstacle=route((p,d)->p.z()>=5&&p.z()<=20&&Math.abs(p.x())<=3?-1:0);
        check(obstacle.getLast().equals(new TunnelRoutePlanner.Cell(0,30)),"route around long obstacle and resume heading");
        check(obstacle.stream().noneMatch(p->p.z()>=5&&p.z()<=20&&Math.abs(p.x())<=3),"never cross hazard");
        for(int i=1;i<obstacle.size();i++) check(TunnelRoutePlanner.direction(obstacle.get(i-1),obstacle.get(i))>=0,"adjacent steps only");
        var gravel=route((p,d)->p.x()==0&&p.z()>=5&&p.z()<15?75:0);
        check(gravel.stream().anyMatch(p->p.x()!=0),"prefer a short detour to sustained gravel");
        var fallback=route((p,d)->p.x()!=0?-1:30);
        check(fallback.size()==31,"gravel is traversable when it is the only route");
        check(route((p,d)->-1).isEmpty(),"enclosed origin has no fabricated route");
        check(TunnelMiningSafety.cost((x,y,z)->SOLID,0,0,1,0,false)>=0,"solid center mining");
        check(TunnelMiningSafety.cost((x,y,z)->y==3?FLUID:SOLID,0,0,1,0,true)<0,"3x3 roof must not expose lava above headroom");
        check(TunnelMiningSafety.cost((x,y,z)->x==2?FLUID:SOLID,0,0,1,0,true)<0,"outer 3x3 side must not expose fluid");
        check(TunnelMiningSafety.cost((x,y,z)->y==-1?AIR:SOLID,0,0,1,0,false)<0,"no unsupported floor");
        check(TunnelMiningSafety.cost((x,y,z)->x==0&&y>=0&&y<2?AIR:SOLID,0,0,1,0,false)==0,"cross existing level tunnels without treating air as danger");
        check(TunnelMiningSafety.cost((x,y,z)->x==2?UNKNOWN:SOLID,0,0,1,0,true)<0,"unknown exposure is unsafe");
        check(TunnelMiningSafety.cost((x,y,z)->y>=0?FALLING:SOLID,0,0,1,0,true)>2,"gravel costs more but is not an absolute dead end");
        check(TunnelMiningSafety.cost((x,y,z)->y==-1?FALLING:SOLID,0,0,1,0,false)>=0,"stable gravel floor is usable");
        check(TunnelMiningSafety.cost((x,y,z)->y==-1?FALLING:y==-2?AIR:SOLID,0,0,1,0,false)<0,"unsupported gravel floor is unsafe");
        check(TunnelMiningSafety.cost((x,y,z)->y==2?UNBREAKABLE:SOLID,0,0,1,0,true)<0,"unbreakable roof cannot be planned as cleared");
        TunnelMiningSafety.Terrain hop=(x,y,z)->y<0||y==0&&z==1?SOLID:AIR;
        check(TunnelMiningSafety.canHop(hop,0,0,0,0),"single foot obstruction with clear headroom and landing permits hop");
        check(!TunnelMiningSafety.canHop((x,y,z)->y==2?SOLID:hop.at(x,y,z),0,0,0,0),"low ceiling prohibits hop");
        check(!TunnelMiningSafety.canHop((x,y,z)->z==2&&y<0?AIR:hop.at(x,y,z),0,0,0,0),"landing drop prohibits hop");
        check(!TunnelMiningSafety.canHop((x,y,z)->z==2&&y==0?FLUID:hop.at(x,y,z),0,0,0,0),"fluid landing prohibits hop");
        check(TunnelMiningSafety.cost(hop,0,0,1,0,false)>=0,"planner allows supported foot-block hop");
        check(TunnelMiningSafety.cost((x,y,z)->y==2?SOLID:hop.at(x,y,z),0,0,1,0,false)<0,
                "planner must detour around foot-only block when center ray cannot mine it and ceiling prevents hop");
        int[] calls={0}; var incremental=new TunnelRoutePlanner(new TunnelRoutePlanner.Cell(0,0),new TunnelRoutePlanner.Cell(0,160),0,(p,d)->{calls[0]++;return 0;});
        incremental.advance(1,100_000_000);
        check(calls[0]<=4&&!incremental.finished(),"bounded work per tick");
        incremental.advance(4,100_000_000);
        check(!incremental.finished()&&incremental.bestPath().size()>1,"publish explored prefix before long search finishes");
        System.out.println("Tunnel routing: straight tunnels, detours, gravel fallback, 3x3 exposure, floors and work budgets passed.");
    }
}
