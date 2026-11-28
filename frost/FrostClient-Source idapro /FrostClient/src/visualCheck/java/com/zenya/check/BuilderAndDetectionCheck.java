package com.zenya.check;

import com.zenya.utils.base.*;
import com.zenya.utils.base.BaseEvidence.*;
import com.zenya.utils.schematic.AuctionPrice;
import java.math.BigDecimal;
import java.util.*;

public final class BuilderAndDetectionCheck {
    private static final Cell CENTER=new Cell(0,0);
    private static final List<Geode> TRIANGLE=List.of(new Geode(-4,0,true,true),new Geode(4,0,true,true),new Geode(0,4,true,true));
    private static final List<Signal> FACTS=List.of(new Signal(Family.TERRAIN,30,"Sealed veins",true),new Signal(Family.GROWTH,22,"Mature growth",false));
    public static void main(String[] args) {
        var growthSources=List.of(new GrowthSearchAreas.Source(new Cell(0,0),"kelp",2,40,3),
            new GrowthSearchAreas.Source(new Cell(2,0),"kelp",2,40,3));
        var growthResult=GrowthSearchAreas.calculate(growthSources,CENTER,12,7,35);
        require(!growthResult.isEmpty(),"Default confidence produces a compact region from repeated separated growth");
        require(GrowthSearchAreas.calculate(growthSources,CENTER,12,7,90).isEmpty(),"High confidence demands more durable sources");
        require(GrowthSearchAreas.calculate(List.of(growthSources.getFirst(),growthSources.getFirst()),CENTER,12,7,35).isEmpty(),"Duplicate sources do not count as separate chunks");
        require(GrowthSearchAreas.calculate(List.of(new GrowthSearchAreas.Source(CENTER,"kelp",10,200,1),
            new GrowthSearchAreas.Source(new Cell(2,0),"kelp",10,200,1)),CENTER,12,7,35).isEmpty(),"One changing position per chunk is insufficient");
        require(GrowthSearchAreas.calculate(List.of(new GrowthSearchAreas.Source(CENTER,"kelp",1,0,40),
            new GrowthSearchAreas.Source(new Cell(2,0),"kelp",1,0,40)),CENTER,12,7,35).isEmpty(),"One packet burst cannot create a region");
        var reverse=new ArrayList<>(growthSources);Collections.reverse(reverse);
        require(growthResult.equals(GrowthSearchAreas.calculate(reverse,CENTER,12,7,35)),"Region selection is independent of source order");
        require(GrowthSearchAreas.biomeWeight("bamboo","bamboo_jungle")<GrowthSearchAreas.biomeWeight("bamboo","plains"),"Natural bamboo habitat reduces evidence");
        require(GrowthSearchAreas.biomeWeight("kelp","deep_ocean")<1,"Natural aquatic habitat reduces evidence");
        require(GrowthSearchAreas.biomeWeight("cave_vines","lush_caves")<1,"Cave habitat reduces evidence");
        require(GrowthSearchAreas.biomeWeight("crops","")==1&&GrowthSearchAreas.biomeWeight("glow_lichen","plains")==1,"Unknown and widespread habitats stay neutral");
        require(GrowthSearchAreas.thickness(1)==1&&GrowthSearchAreas.thickness(4)==1&&GrowthSearchAreas.thickness(-1)==.02,"Thickness slider is bounded to one block");
        List<Candidate> irregular=new ArrayList<>();
        for(int x=0;x<50;x++)irregular.add(new Candidate(new Cell(x,0),65,2,false,List.of("calculated trail")));
        irregular.add(new Candidate(new Cell(0,1),65,2,false,List.of("calculated bend")));
        require(GrowthSearchAreas.calculatedCells(irregular).size()==51,"Calculated long irregular areas have no shape or cell-count cap");
        require(GrowthSearchAreas.calculatedCells(irregular).stream().noneMatch(c->c.cell().equals(new Cell(1,1))),"No bounding-box fill is invented");
        Set<Cell> origins=new HashSet<>();for(int x=-2;x<=2;x++)for(int z=-7;z<=7;z++)origins.add(new Cell(x,z));
        require(GrowthSearchAreas.amethystAreas(origins,List.of(new Cell(-5,0),new Cell(5,0)),7,35).size()==75,"Separated geodes retain their full calculated intersection even above the former 36-cell cap");
        require(GrowthSearchAreas.amethystAreas(origins,List.of(new Cell(0,0),new Cell(1,0)),7,35).isEmpty(),"Adjacent geodes do not establish localized origin evidence");
        require(GrowthSearchAreas.amethystAreas(origins,List.of(new Cell(-3,0),new Cell(3,0)),12,35).isEmpty(),
                "Nearby geodes at a larger simulation distance do not paint an almost full-screen region");
        require(GrowthSearchAreas.simulationReach(7)==7,"Simulation geometry uses server distance, not travelled packet spread");
        var census=new ArrayList<GrowthSearchAreas.Snapshot>();
        for(int x=0;x<8;x++)census.add(new GrowthSearchAreas.Snapshot(new Cell(x,0),"kelp","ocean",80));
        require(GrowthSearchAreas.snapshotAreas(census,Set.of("kelp"),35).isEmpty(),"Uniform natural growth does not paint the ocean");
        census.add(new GrowthSearchAreas.Snapshot(new Cell(3,1),"kelp","ocean",300));
        var outliers=GrowthSearchAreas.snapshotAreas(census,Set.of("kelp"),35);
        require(outliers.size()==1&&outliers.getFirst().cell().equals(new Cell(3,1)),"Existing habitat outlier detected without waiting for packets or inventing a radius");
        require(GrowthSearchAreas.snapshotAreas(census,Set.of("kelp"),100).isEmpty(),"Higher confidence rejects marginal habitat anomalies");
        require(GrowthSearchAreas.snapshotAreas(census,Set.of("bamboo"),35).isEmpty(),"Deselected growth never contributes");
        require(GrowthSearchAreas.snapshotAreas(List.of(new GrowthSearchAreas.Snapshot(CENTER,"bamboo","jungle",320)),Set.of("bamboo"),35).isEmpty(),"Sparse census cannot manufacture habitat rarity");
        require(GrowthSearchAreas.snapshotAreas(List.of(new GrowthSearchAreas.Snapshot(CENTER,"crops","plains",64)),Set.of("crops"),35).size()==1,"Substantial mature cultivation can provide a lead without live updates");
        require(GrowthSearchAreas.snapshotAreas(List.of(new GrowthSearchAreas.Snapshot(CENTER,"crops","plains",24)),Set.of("crops"),35).isEmpty(),"Small crop patches alone do not paint a search area");
        require(GrowthSearchAreas.calculate(List.of(new GrowthSearchAreas.Source(CENTER,"crops",4,120,8)),CENTER,12,7,35).size()==1,"Durable single-chunk growth flags only its observed chunk");
        require(GrowthSearchAreas.snapshotAreas(List.of(new GrowthSearchAreas.Snapshot(CENTER,"crops","plains",3,64)),Set.of("crops"),35).isEmpty(),"Mostly immature field is not counted as mature growth");
        require(GrowthSearchAreas.matureHeight("kelp")==12&&GrowthSearchAreas.matureHeight("cactus")==3,"Vertical plants use species-specific height, not kelp age");
        require(GrowthSearchAreas.matureHeight("dripstone")==5,"Pointed dripstone needs an extended vertical growth chain");
        require(GrowthSearchAreas.biomeWeight("dripstone","dripstone_caves")<1,"Natural dripstone caves lower dripstone suspicion");
        require(GrowthSearchAreas.snapshotAreas(List.of(new GrowthSearchAreas.Snapshot(CENTER,"dripstone","dripstone_caves",100)),Set.of("dripstone"),35).isEmpty(),"Natural dripstone without comparable habitat peers is not a lead");
        var narrowCensus=new ArrayList<GrowthSearchAreas.Snapshot>();
        for(int x=0;x<8;x++)narrowCensus.add(new GrowthSearchAreas.Snapshot(new Cell(x,0),"kelp","ocean",80));
        narrowCensus.add(new GrowthSearchAreas.Snapshot(new Cell(2,1),"kelp","ocean",300));
        narrowCensus.add(new GrowthSearchAreas.Snapshot(new Cell(5,1),"kelp","ocean",300));
        var narrowAreas=GrowthSearchAreas.snapshotSearchAreas(narrowCensus,Set.of("kelp"),new Cell(3,1),12,8,35);
        require(narrowAreas.size()<40&&narrowAreas.stream().anyMatch(c->c.cell().equals(new Cell(2,1))),
                "Growth targets retain observed leads without painting a full simulation-distance square");
        var leads=List.of(new Candidate(new Cell(-2,0),60,1,false,List.of("growth")),new Candidate(new Cell(2,0),60,1,false,List.of("growth")));
        var footprint=GrowthSearchAreas.simulationFootprints(leads,CENTER,12,4);
        require(GrowthSearchAreas.isolatedLeads(List.of(leads.getFirst()),4).size()==1,
                "A lone growth lead retains its simulation-range fallback");
        require(GrowthSearchAreas.isolatedLeads(leads,4).isEmpty(),
                "Nearby growth leads switch from broad range plates to calculated overlaps");
        var duplicateLeads=new ArrayList<>(leads);duplicateLeads.addAll(leads);
        require(footprint.equals(GrowthSearchAreas.simulationFootprints(duplicateLeads,CENTER,12,4)),"Rescans cannot multiply range support");
        require(footprint.stream().anyMatch(c->c.cell().equals(CENTER)&&c.geodes()==2),"Independent ranges overlap at possible origins");
        require(footprint.stream().noneMatch(Candidate::high),"Uncertainty never means confirmed base");
        require(GrowthSearchAreas.preferPlate(new GrowthSearchAreas.PlateLayer(2,4,true,1),new GrowthSearchAreas.PlateLayer(1,100,false,9)),"Small nested areas remain visible at identical height");
        var stable=new StableChunkAreas();
        var plate=List.of(new Candidate(CENTER,60,2,false,List.of("evidence")));
        require(stable.update(plate,CENTER,12).isEmpty(),"Transient plate is held back");
        require(stable.update(plate,CENTER,12).isEmpty(),"Second scan awaits stable support");
        require(stable.update(plate,CENTER,12).size()==1,"Third scan admits supported area");
        for(int i=0;i<5;i++)require(stable.update(List.of(),CENTER,12).size()==1,"Short evidence dips retain plate");
        require(stable.update(List.of(),CENTER,12).isEmpty(),"Repeated loss retires the plate");
        stable.update(plate,CENTER,12);stable.update(List.of(),CENTER,12);
        require(stable.update(plate,CENTER,12).isEmpty(),"Alternating noise cannot immediately reenter");
        stable.clear();require(stable.update(List.of(),CENTER,12).isEmpty(),"Settings reset discards old detections");
        var bridgeBase=new net.minecraft.util.math.BlockPos(4,80,4);
        require(com.zenya.utils.schematic.addon.BuilderReach.adjacentCardinal(bridgeBase,bridgeBase.east()),
                "A same-layer schematic cell can extend the bridge directly");
        require(!com.zenya.utils.schematic.addon.BuilderReach.adjacentCardinal(bridgeBase,bridgeBase.east().up()),
                "A higher schematic cell still requires climb/support planning");
        require(com.zenya.module.modules.smps.HighlySuspiciousChunks.areaVisibility(160,160)==1.0,
                "Highly Sus areas remain fully visible through the complete render distance");
        require(com.zenya.module.modules.smps.HighlySuspiciousChunks.areaVisibility(172,160)>.49,
                "Highly Sus areas fade as one shape outside render distance");
        require(com.zenya.module.modules.smps.HighlySuspiciousChunks.areaVisibility(184,160)==0.0,
                "Highly Sus areas disappear together after the fade band");
        require(com.zenya.module.modules.smps.HighlySuspiciousChunks.gridLineWidth(2f,40)==2f,
                "Nearby chunk outlines retain their requested screen-pixel width");
        require(com.zenya.module.modules.smps.HighlySuspiciousChunks.gridLineWidth(2f,2)<1f,
                "Compressed distant chunk grids use a narrower outline instead of a thick band");
        require(com.zenya.utils.schematic.addon.RegionBounds.minimum(10,-3)==8,"Negative region includes its original corner");
        require(com.zenya.utils.schematic.addon.RegionBounds.maximumExclusive(10,-3)==11,"Negative region max is origin plus one");
        require(com.zenya.utils.schematic.addon.RegionBounds.minimum(-8,3)==-8,"Positive size preserves negative origin");
        require(com.zenya.utils.schematic.addon.RegionBounds.maximumExclusive(-8,3)==-5,"Positive region extent");
        require(com.zenya.utils.schematic.addon.RegionBounds.minimum(5,-1)==5,"Single negative cell stays at origin");
        try{com.zenya.utils.schematic.addon.RegionBounds.maximumExclusive(Integer.MAX_VALUE,2);throw new AssertionError("Overflow accepted");}catch(ArithmeticException expected){}
        try{com.zenya.utils.schematic.addon.RegionBounds.minimum(0,0);throw new AssertionError("Empty region accepted");}catch(IllegalArgumentException expected){}
        BaseEvidence e=new BaseEvidence();
        e.observe("scan",CENTER,FACTS,0);
        require(rank(e,TRIANGLE,0).stream().noneMatch(Candidate::high),"Single pass cannot corroborate");
        for(int i=0;i<100;i++) e.observe("scan",CENTER,FACTS,0);
        require(rank(e,TRIANGLE,200).stream().noneMatch(Candidate::high),"Duplicate observations cannot inflate confidence");
        e.observe("scan",CENTER,FACTS,200);
        var ranked=rank(e,TRIANGLE,200);
        require(ranked.stream().anyMatch(c -> c.cell().equals(CENTER)&&c.high()),"Repeated independent evidence corroborates geometry");
        noLonely(ranked);
        require(rank(new BaseEvidence(),List.of(new Geode(0,0,true,true)),200).isEmpty(),"Single geode alone cannot create a region");
        require(rank(new BaseEvidence(),List.of(new Geode(0,0,true,true),new Geode(1,0,true,true)),200).isEmpty(),"Adjacent chunks of one geode count once");
        require(rank(new BaseEvidence(),List.of(new Geode(-20,0,true,true),new Geode(20,0,true,true)),200).isEmpty(),"Disjoint source regions alone cannot imply a base");
        var terrainArea=e.rank(List.of(),CENTER,8,7,false,200,2400,16,85,2,625,Set.of());
        require(!terrainArea.isEmpty() && terrainArea.stream().noneMatch(Candidate::high),"Durable rock evidence anchors a search without geodes, never a confirmed base");
        require(terrainArea.stream().allMatch(c->Math.abs(c.cell().x())<=1 && Math.abs(c.cell().z())<=1),"Terrain influence stays within one chunk of measured evidence");
        var invisible=List.of(new Geode(0.5,0.5,false,true));
        require(e.rank(List.of(),CENTER,8,7,false,200,2400,16,85,2,625,Set.of(),invisible).isEmpty(),
                "An invisible rock cell alone never creates a search region");
        var lone=List.of(new Geode(0.5,0.5,true,true));
        var square=e.rank(List.of(),CENTER,8,7,false,200,2400,16,85,2,625,Set.of(),lone);
        require(!square.isEmpty() && square.stream().noneMatch(Candidate::high),"A lone visible source yields a search square, never a confirmed base");
        require(square.stream().allMatch(c->Math.max(Math.abs(c.cell().x()),Math.abs(c.cell().z()))<=7),"A visible source's square stays inside its simulation distance");
        var twoSources=List.of(new Geode(-5,0,true,true),new Geode(5,0,true,true));
        var tight=e.rank(List.of(),CENTER,8,7,false,200,2400,16,85,2,625,Set.of(),twoSources);
        require(!tight.isEmpty() && tight.size()<=100,"Clique intersection tightens two sources into a small rectangle");
        require(tight.stream().allMatch(c->Math.abs(c.cell().x())<=2),"Intersected region stays between the two sources");
        require(BaseEvidence.areas(terrainArea).size()==1,"Adjacent terrain clues form one connected area");
        var detached=new ArrayList<>(terrainArea);
        detached.add(new Candidate(new Cell(50,50),60,0,false,List.of()));
        require(BaseEvidence.areas(detached).size()==2,"Distant clues cannot chain across unsupported space");
        require(BaseEvidence.areas(terrainArea).getFirst().core().cell().equals(CENTER),"Direct terrain evidence outranks its inferred fringe");
        require(rank(e,List.of(new Geode(-4,0,true,true),new Geode(0,0,true,true),new Geode(4,0,true,true)),200)
                .stream().noneMatch(Candidate::high),"Collinear sources cannot give strong triangulation");
        require(rank(e,TRIANGLE.stream().map(g -> new Geode(g.x(),g.z(),false,true)).toList(),200)
                .stream().noneMatch(Candidate::high),"Light-only fits cannot give orange confidence");
        e.observe("scan",CENTER,List.of(),400);
        require(rank(e,TRIANGLE,400).stream().noneMatch(Candidate::high),"Negative rescan removes evidence");
        e.observe("scan",CENTER,FACTS,600);e.observe("scan",CENTER,FACTS,800);
        require(rank(e,TRIANGLE,4000).stream().noneMatch(Candidate::high),"Stale evidence expires");
        e.clear();require(rank(e,List.of(),5000).isEmpty(),"World reset clears evidence");
        require(e.rank(TRIANGLE,CENTER,8,7,false,5000,2400,1,85,2,96,Set.of()).isEmpty(),
                "Original Sus region exclusions cannot be overridden by additional evidence");
        require(e.rank(TRIANGLE,CENTER,8,7,false,5000,2400,1,85,2,96,Set.of(CENTER.key())).isEmpty(),
                "One-cell original region is suppressed");
        var mask=Set.of(CENTER.key(),new Cell(1,0).key());
        var masked=e.rank(TRIANGLE,CENTER,8,7,false,5000,2400,1,85,2,96,mask);
        require(masked.size()==2 && masked.stream().allMatch(c -> mask.contains(c.cell().key())),"Outputs stay inside original Sus base calculation");
        require(!BaseEvidence.covers(new Geode(0,0,true,true),new Cell(7,7),7,true),"Circle rejects outside diagonal");
        require(BaseEvidence.covers(new Geode(0,0,true,true),new Cell(7,7),7,false),"Square model includes diagonal");
        noLonely(new BaseEvidence().rank(TRIANGLE,CENTER,8,7,true,0,2400,1,85,2,3));
        require(new BaseEvidence().rank(TRIANGLE,CENTER,8,7,true,0,2400,1,85,2,1).isEmpty(),"Output cap cannot leave one chunk");
        AdaptiveBaseline baseline=new AdaptiveBaseline();
        for(int i=0;i<100;i++) baseline.observe("scan",CENTER,FACTS,i);
        baseline.update(CENTER,16,100);require(baseline.noise()==0,"Repeated one-chunk scans do not bias baseline");
        var quiet=baseline.profile(65,true);
        var defaults=new AdaptiveBaseline().profile(50,true);
        var pair=List.of(new Geode(-3,0,false,true),new Geode(3,0,false,true));
        var visible=new BaseEvidence().rank(pair,CENTER,8,7,false,0,3600,defaults.minScore(),defaults.highScore(),defaults.passes(),192);
        require(!visible.isEmpty() && visible.stream().noneMatch(Candidate::high),"Default confidence shows two-source Sus search area without calling it confirmed");
        noLonely(visible);
        var high=new AdaptiveBaseline().profile(100,true);
        var low=new AdaptiveBaseline().profile(0,true);
        require(high.sensitivity()>low.sensitivity() && high.growthScale()>low.growthScale()
                && high.minScore()>low.minScore(),"Confidence controls required growth and region threshold together");
        var transparent=com.zenya.utils.EspOverlap.fill(new java.awt.Color(210,140,40,255));
        require(transparent.getAlpha()==255 && transparent.getRed()==210,"Stacked ESP fill preserves the module alpha");
        require(com.zenya.utils.EspOverlap.fill(new java.awt.Color(10,20,30,0)).getAlpha()==0,"Hidden ESP fill remains hidden");
        for(int x=-3;x<=3;x++) for(int z=-3;z<=3;z++) baseline.observe("scan",new Cell(x,z),FACTS,100);
        baseline.update(CENTER,16,100);var noisy=baseline.profile(65,true);
        require(noisy.sensitivity()>quiet.sensitivity() && noisy.growthScale()>quiet.growthScale()
                && noisy.rockMinimum()>quiet.rockMinimum() && noisy.passes()>quiet.passes(),"Thresholds adapt together");
        require(baseline.adjust(FACTS).getFirst().weight()<30,"Common signals lose weight");
        require(baseline.profile(65,false).equals(quiet),"Manual profile ignores learned noise");
        AdaptiveBaseline terrainOnly=new AdaptiveBaseline();
        for(int x=-3;x<=3;x++) for(int z=-3;z<=3;z++)
            terrainOnly.observe("terrain",new Cell(x,z),List.of(FACTS.getFirst()),0);
        terrainOnly.update(CENTER,16,0);
        require(terrainOnly.profile(50,true).growthScale()==defaults.growthScale(),
                "Terrain prevalence cannot tighten growth thresholds");
        require(terrainOnly.profile(50,true).minScore()==defaults.minScore(),
                "Local noise cannot suppress ordinary multi-geode search regions");
        var before=terrainOnly.profile(50,true);
        for(int x=-3;x<=3;x++) for(int z=-3;z<=3;z++)
            terrainOnly.observe("terrain",new Cell(x,z),List.of(),100);
        terrainOnly.update(CENTER,16,100);
        var smoothed=terrainOnly.profile(50,true);
        require(smoothed.rockMinimum()>defaults.rockMinimum() && smoothed.rockMinimum()<=before.rockMinimum(),
                "Baseline relaxes gradually after entering quieter terrain");
        terrainOnly.update(CENTER,16,100);
        require(smoothed.equals(terrainOnly.profile(50,true)),"Same-tick baseline updates are idempotent");
        BaseEvidence aging=new BaseEvidence();
        aging.observe("scan",CENTER,FACTS,0);aging.observe("scan",CENTER,FACTS,200);
        require(aging.rank(TRIANGLE,CENTER,8,7,false,1500,3600,1,85,2,192).stream().noneMatch(Candidate::high),
                "Old evidence loses strong confidence before hard expiry");
        require(AuctionPrice.parse("$1.2K").upperBound().compareTo(new BigDecimal("1300"))==0,"Rounded auction prices reserve conservative allowance");
        require(AuctionPrice.parse("$123").upperBound().compareTo(new BigDecimal("123"))==0,"Exact auction prices stay exact");
        var rotation=new com.zenya.utils.schematic.addon.SmoothRotation();
        double[] turn=rotation.step(179,0,-179,0,.05,110,9);
        require(turn[0]>179 && turn[0]<=181,"Addon rotation takes short wraparound path");
        require(Math.abs(turn[0]-179)<=110*.05,"Addon turn respects angular speed bound");
        try {
            var loader=BuilderAndDetectionCheck.class.getClassLoader();
            var cls=new org.objectweb.asm.tree.ClassNode();
            try(var input=loader.getResourceAsStream("com/zenya/module/modules/misc/AutoBuilder.class")) {
                new org.objectweb.asm.ClassReader(input).accept(cls,0);
            }
            require(cls.fields.stream().anyMatch(f -> f.desc.contains("schematic/addon/VanillaSchematicPlacer")),"Builder uses actual addon placer");
            require(cls.fields.stream().anyMatch(f -> f.desc.contains("schematic/addon/SchematicPlan")),"Builder uses full-state addon planner");
            require(cls.methods.stream().anyMatch(m -> m.name.equals("beginBuild")),"Replacement controller includes material planning and build startup");
            var status=cls.methods.stream().filter(m->m.name.equals("onAuctionStatus")).findFirst().orElseThrow();
            var statusCalls=java.util.Arrays.stream(status.instructions.toArray())
                    .filter(i->i instanceof org.objectweb.asm.tree.MethodInsnNode)
                    .map(i->((org.objectweb.asm.tree.MethodInsnNode)i).name).toList();
            require(statusCalls.contains("tell")&&!statusCalls.contains("fail")&&!statusCalls.contains("stopEverything"),
                    "Recoverable auction messages must report progress without failing or cancelling the build");
            var constructor=cls.methods.stream().filter(m->m.name.equals("<init>")).findFirst().orElseThrow();
            require(java.util.Arrays.stream(constructor.instructions.toArray())
                    .filter(i->i instanceof org.objectweb.asm.tree.InvokeDynamicInsnNode)
                    .map(i->(org.objectweb.asm.tree.InvokeDynamicInsnNode)i)
                    .flatMap(i->java.util.Arrays.stream(i.bsmArgs))
                    .anyMatch(a->a instanceof org.objectweb.asm.Handle h&&h.getName().equals("onAuctionStatus")),
                    "Auction progress callback is connected to the nonterminal status handler");
            var finder=new org.objectweb.asm.tree.ClassNode();
            for(String component:List.of("VanillaSchematicPlacer","HelperBlocks","WaterFinisher")){
                var inputClass=new org.objectweb.asm.tree.ClassNode();
                try(var input=loader.getResourceAsStream("com/zenya/utils/schematic/addon/"+component+".class")){
                    new org.objectweb.asm.ClassReader(input).accept(inputClass,0);
                }
                var calls=inputClass.methods.stream().flatMap(m->java.util.Arrays.stream(m.instructions.toArray()))
                    .filter(i->i instanceof org.objectweb.asm.tree.MethodInsnNode)
                    .map(i->(org.objectweb.asm.tree.MethodInsnNode)i).toList();
                require(calls.stream().noneMatch(i->List.of("interactBlock","interactItem","updateBlockBreakingProgress","attackBlock").contains(i.name)),
                    component+" must use normal mouse bindings for world interactions");
                require(calls.stream().anyMatch(i->i.owner.equals("com/zenya/utils/PvpInputManager")&&(i.name.equals("tapMouse")||i.name.equals("holdMouse"))),
                    component+" drives shared mouse input");
            }
            try(var input=loader.getResourceAsStream("com/zenya/module/modules/smps/HighlySuspiciousChunks.class")) {
                new org.objectweb.asm.ClassReader(input).accept(finder,0);
            }
            require(finder.fields.stream().noneMatch(f -> f.name.equals("growthColor") || f.name.equals("confirmedColor")),
                    "Per-group colours replace the two global colours");
            var group=new org.objectweb.asm.tree.ClassNode();
            try(var input=loader.getResourceAsStream("com/zenya/module/modules/smps/HighlySuspiciousChunks$GrowthGroup.class")) {
                new org.objectweb.asm.ClassReader(input).accept(group,0);
            }
            require(group.fields.stream().noneMatch(f->f.name.equals("thickness")),"Plate thickness uses fixed group styling, not settings");
            require(finder.fields.stream().noneMatch(f -> f.desc.equals("Lcom/zenya/module/modules/smps/SusChunkFinder;")),
                    "New detector does not own or change original Sus Chunk Finder");
        } catch(java.io.IOException ex) {throw new AssertionError(ex);}
        System.out.println("Combined detection and auction-price regressions passed.");
    }
    private static List<Candidate> rank(BaseEvidence e,List<Geode> g,long tick) {return e.rank(g,CENTER,8,7,true,tick,2400,32,85,2,96);}
    private static void noLonely(List<Candidate> list) {
        for(Candidate a:list) require(list.stream().anyMatch(b -> Math.abs(a.cell().x()-b.cell().x())+Math.abs(a.cell().z()-b.cell().z())==1),"No isolated overlay cell");
    }
    private static void require(boolean ok,String message) {if(!ok) throw new AssertionError(message);}
}
