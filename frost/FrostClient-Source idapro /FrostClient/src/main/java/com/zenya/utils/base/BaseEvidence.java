package com.zenya.utils.base;

import java.util.*;

/** Deterministic evidence fusion. Scores are rankings, never calibrated probabilities. */
public final class BaseEvidence {
    public record Cell(int x, int z) {
        public long key() { return ((long)x << 32) | (z & 0xffffffffL); }
    }
    public enum Family { GROWTH, TERRAIN }
    public record Signal(Family family, int weight, String reason, boolean strong) {}
    /**
     * Point source at a structure center: grown amethyst, vine cluster or
     * cluster-gated rock. Reach is the source's own uncertainty radius in
     * chunks: physical evidence (vine clusters, rock stacks) sits AT the base
     * and uses a tight radius, while Sus-grown amethyst keeps the global
     * simulation square (reach 0 = use the global simulation distance).
     */
    public record Geode(double x, double z, boolean visible, boolean grown, int reach, String type) {
        public Geode(double x, double z, boolean visible, boolean grown, int reach) { this(x, z, visible, grown, reach, "sus"); }
        public Geode(double x, double z, boolean visible, boolean grown) { this(x, z, visible, grown, 0, "sus"); }
    }
    public record Candidate(Cell cell, int score, int geodes, boolean high, List<String> reasons) {}
    public record Area(Candidate core,List<Candidate> cells,int minX,int minZ,int maxX,int maxZ) {}
    /** Connected evidence only: never fill empty space between unrelated clues. */
    public static List<Area> areas(List<Candidate> candidates) {
        Map<Cell,Candidate> remaining=new HashMap<>();candidates.forEach(c->remaining.put(c.cell,c));
        List<Area> areas=new ArrayList<>();
        for(Candidate seed:candidates) {
            if(!remaining.containsKey(seed.cell))continue;
            ArrayDeque<Cell> queue=new ArrayDeque<>();queue.add(seed.cell);
            List<Candidate> cells=new ArrayList<>();
            while(!queue.isEmpty()) {
                Cell cell=queue.removeFirst();Candidate c=remaining.remove(cell);if(c==null)continue;
                cells.add(c);
                for(int[] d:new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                    Cell next=new Cell(cell.x+d[0],cell.z+d[1]);if(remaining.containsKey(next))queue.add(next);
                }
            }
            areas.add(new Area(coreOf(cells),List.copyOf(cells),cells.stream().mapToInt(c->c.cell.x).min().orElseThrow(),
                    cells.stream().mapToInt(c->c.cell.z).min().orElseThrow(),cells.stream().mapToInt(c->c.cell.x).max().orElseThrow(),
                    cells.stream().mapToInt(c->c.cell.z).max().orElseThrow()));
        }
        areas=bridge(areas);
        areas.sort(Comparator.comparing((Area a)->a.core.high).reversed().thenComparing(Comparator.comparingInt((Area a)->a.core.score).reversed()));
        return List.copyOf(areas);
    }
    /** The dig target: highest score, then the best-supported cell (most source
     * overlap and reasons — corner bias in the old tie-break put dig targets in
     * area corners), then a deterministic cell order. */
    private static Candidate coreOf(List<Candidate> cells) {
        return cells.stream().max(Comparator.comparing(Candidate::high).thenComparingInt(Candidate::score)
                .thenComparingInt(Candidate::geodes).thenComparingInt(c->c.reasons().size())
                .thenComparingInt(c->c.cell.x).thenComparingInt(c->c.cell.z)).orElseThrow();
    }
    /** Merges areas that belong together: touching, diagonal or separated by a
     * single unseen chunk. Evidence fragments around one base form one area. */
    private static List<Area> bridge(List<Area> input) {
        List<Area> areas=new ArrayList<>(input);
        boolean merged=true;
        while(merged && areas.size()>1) {
            merged=false;
            outer:
            for(int i=0;i<areas.size();i++) for(int j=i+1;j<areas.size();j++) {
                Area a=areas.get(i),b=areas.get(j);
                if(a.minX()>b.maxX()+1||b.minX()>a.maxX()+1||a.minZ()>b.maxZ()+1||b.minZ()>a.maxZ()+1) continue;
                List<Candidate> cells=new ArrayList<>(a.cells());cells.addAll(b.cells());
                areas.remove(j);areas.remove(i);
                areas.add(new Area(coreOf(cells),List.copyOf(cells),Math.min(a.minX,b.minX),Math.min(a.minZ,b.minZ),
                        Math.max(a.maxX,b.maxX),Math.max(a.maxZ,b.maxZ)));
                merged=true;break outer;
            }
        }
        return areas;
    }
    private record Key(String scanner, Cell cell, Family family) {}
    private record Seen(Signal signal, long first, long last, int passes) {}
    private final Map<Key, Seen> evidence = new HashMap<>();

    public void clear() { evidence.clear(); }

    /** A completed scan replaces old evidence, including removing signals that disappeared. */
    public void observe(String scanner, Cell cell, Collection<Signal> signals, long tick) {
        EnumMap<Family, Signal> strongest = new EnumMap<>(Family.class);
        for (Signal signal : signals) strongest.merge(signal.family(), signal,
                (a, b) -> a.weight() >= b.weight() ? a : b);
        evidence.keySet().removeIf(k -> k.scanner.equals(scanner) && k.cell.equals(cell)
                && !strongest.containsKey(k.family));
        strongest.forEach((family, signal) -> {
            Key key = new Key(scanner, cell, family);
            Seen old = evidence.get(key);
            boolean same = old != null && old.signal.reason().equals(signal.reason()) && tick - old.last <= 1200;
            // Calling the merger multiple times in one pass cannot manufacture corroboration.
            int passes = same ? old.passes + (tick - old.last >= 40 ? 1 : 0) : 1;
            evidence.put(key, new Seen(signal, same ? old.first : tick, tick, Math.min(100, passes)));
        });
    }

    public List<Candidate> rank(List<Geode> geodes, Cell player, int radius, int simDistance,
                                boolean circles, long tick, int expiryTicks, int minScore,
                                int highScore, int minPasses, int maxResults) {
        return rank(geodes,player,radius,simDistance,circles,tick,expiryTicks,minScore,highScore,minPasses,maxResults,null);
    }

    public List<Candidate> rank(List<Geode> geodes, Cell player, int radius, int simDistance,
                                boolean circles, long tick, int expiryTicks, int minScore,
                                int highScore, int minPasses, int maxResults, Set<Long> originalSusRegions) {
        return legacyRank(geodes,player,radius,simDistance,circles,tick,expiryTicks,minScore,highScore,minPasses,maxResults,originalSusRegions);
    }

    /**
     * Legacy per-cell ranking, kept for the established evidence-fusion API.
     */
    private List<Candidate> legacyRank(List<Geode> geodes, Cell player, int radius, int simDistance,
                                       boolean circles, long tick, int expiryTicks, int minScore,
                                       int highScore, int minPasses, int maxResults, Set<Long> originalSusRegions) {
        evidence.entrySet().removeIf(e -> tick - e.getValue().last > expiryTicks
                || Math.abs(e.getKey().cell.x - player.x) > radius + 2
                || Math.abs(e.getKey().cell.z - player.z) > radius + 2);
        List<Geode> independent = independentGeodes(geodes);
        Map<Cell, EnumMap<Family, Seen>> local = new HashMap<>();
        evidence.forEach((key, value) -> local.computeIfAbsent(key.cell, ignored -> new EnumMap<>(Family.class))
                .merge(key.family, value, (a, b) -> a.signal.weight >= b.signal.weight ? a : b));
        ArrayList<Candidate> results = new ArrayList<>();
        for (int x = player.x - radius; x <= player.x + radius; x++) {
            for (int z = player.z - radius; z <= player.z + radius; z++) {
                Cell cell = new Cell(x, z);
                int terrainNeighbors=0;
                for(int dx=-1;dx<=1;dx++) for(int dz=-1;dz<=1;dz++) {
                    var nearby=local.get(new Cell(x+dx,z+dz));
                    Seen rock=nearby==null?null:nearby.get(Family.TERRAIN);
                    if(rock!=null && rock.signal.strong && rock.passes>=minPasses
                            && rock.last-rock.first>=200 && tick-rock.last<=Math.min(1200,expiryTicks/2)) terrainNeighbors++;
                }
                if(originalSusRegions!=null && !originalSusRegions.contains(cell.key()) && terrainNeighbors==0) continue;
                List<Geode> support = independent.stream().filter(g -> g.grown && covers(g, cell, simDistance, circles)).toList();
                // Search cells need a multi-geode footprint or nearby persistent terrain.
                if (support.size() < 2 && terrainNeighbors==0) continue;
                int visible = (int)support.stream().filter(Geode::visible).count();
                // Repeated adjacent chunks from the same geode are already merged above.
                int geoScore = Math.min(32, visible * 10 + Math.min(4, support.size() - visible) * 8);
                boolean geometry = wellSpread(support.stream().filter(Geode::visible).toList());
                if (geometry) geoScore += 8;
                EnumMap<Family, Seen> facts = new EnumMap<>(Family.class);
                // Adjacent growth corroborates a region; strong rock evidence must be in this cell.
                for (int dx=-1;dx<=1;dx++) for(int dz=-1;dz<=1;dz++) {
                    var nearby=local.get(new Cell(x+dx,z+dz));
                    if(nearby==null) continue;
                    boolean own=dx==0 && dz==0;
                    nearby.forEach((family, seen) -> {
                        Seen fact=own?seen:new Seen(new Signal(family,seen.signal.weight*(family==Family.TERRAIN?2:3)/4,seen.signal.reason,false),seen.first,seen.last,seen.passes);
                        facts.merge(family,fact,(a,b) -> a.signal.weight>=b.signal.weight?a:b);
                    });
                }
                // Favor the interior of intersecting simulation footprints, without treating
                // geometric fit as another independent detector or a base probability.
                double margin=support.stream().mapToDouble(g -> Math.max(0,1-
                        Math.max(Math.abs(cell.x-g.x),Math.abs(cell.z-g.z))/(simDistance+.5))).average().orElse(0);
                int score = geoScore + (int)Math.round(6*margin) + Math.min(12,Math.max(0,terrainNeighbors-1)*4);
                ArrayList<String> reasons = new ArrayList<>();
                if (!support.isEmpty()) reasons.add(support.size() + " independent geode regions overlap; " + visible + " visible");
                if(terrainNeighbors>0) reasons.add(terrainNeighbors+" persistent terrain chunks nearby; connected clues, not independent detector families");
                int durableFamilies = 0;
                boolean anchor = false;
                for (Seen fact : facts.values()) {
                    long age=Math.max(0,tick-fact.last);
                    boolean durable = fact.passes >= minPasses && fact.last - fact.first >= 200
                            && age<=Math.min(1200,expiryTicks/2);
                    double freshness=Math.max(0,1-Math.max(0,age-400)/(double)Math.max(1,expiryTicks-400));
                    if (durable) durableFamilies++;
                    score += (int)Math.round(fact.signal.weight*freshness) + (durable ? 2 : 0);
                    anchor |= fact.signal.family == Family.TERRAIN && fact.signal.strong && durable;
                    reasons.add(fact.signal.reason + " (" + fact.passes + " scans)");
                }
                // Growth, rock geometry, and multiple independent geodes must agree.
                boolean corroborated = anchor && durableFamilies >= 2
                        && ((visible >= 3 && geometry) || (terrainNeighbors>=3 && visible>=2));
                boolean high = corroborated && score >= highScore;
                score = Math.min(high ? 99 : 79, score);
                if (score < minScore) continue;
                reasons.add(high ? "Strongly corroborated natural signals; inspect to verify a base"
                        : "Search hypothesis; base presence unconfirmed");
                results.add(new Candidate(cell, score, support.size(), high, List.copyOf(reasons)));
            }
        }
        results.sort(Comparator.comparing(Candidate::high).reversed()
                .thenComparing(Comparator.comparingInt(Candidate::score).reversed())
                .thenComparingLong(c -> distanceSquared(c.cell, player)).thenComparingInt(c -> c.cell.x)
                .thenComparingInt(c -> c.cell.z));
        return cleanRegions(results,maxResults);
    }

    /**
     * Sus-paradigm triangulation. Sources are structure centers (grown amethyst
     * structures, vine clusters, cluster-gated rock cells). Their simulation-
     * distance squares are intersected with maximal cliques, so flagged regions
     * are the tight probable base locations - never per-chunk footprint paint.
     */
    public List<Candidate> rank(List<Geode> geodes, Cell player, int radius, int simDistance,
                                boolean circles, long tick, int expiryTicks, int minScore,
                                int highScore, int minPasses, int maxResults, Set<Long> originalSusRegions,
                                List<Geode> extraSources) {
        evidence.entrySet().removeIf(e -> tick - e.getValue().last > expiryTicks
                || Math.abs(e.getKey().cell.x - player.x) > radius + 2
                || Math.abs(e.getKey().cell.z - player.z) > radius + 2);
        ArrayList<Geode> merged = new ArrayList<>();
        if (extraSources != null) for (Geode g : extraSources) if (g.grown()) merged.add(g);
        for (Geode g : geodes) if (g.grown()) merged.add(g);
        List<Geode> sources = independentGeodes(merged);
        // Per-source uncertainty: tight physical evidence never paints sim squares.
        int[] reach = new int[sources.size()];
        for (int i = 0; i < reach.length; i++)
            reach[i] = sources.get(i).reach() > 0 ? Math.min(sources.get(i).reach(), simDistance) : simDistance;
        List<Geode> ungrown = geodes.stream().filter(g -> !g.grown()).toList();
        Map<Cell, EnumMap<Family, Seen>> local = new HashMap<>();
        evidence.forEach((key, value) -> local.computeIfAbsent(key.cell, ignored -> new EnumMap<>(Family.class))
                .merge(key.family, value, (a, b) -> a.signal.weight >= b.signal.weight ? a : b));
        ArrayList<Candidate> results = new ArrayList<>();
        if (sources.isEmpty()) {
            // No structure detections: durable terrain evidence may anchor a
            // small connected neighborhood, nothing more.
            for (int x = player.x - radius; x <= player.x + radius; x++) {
                for (int z = player.z - radius; z <= player.z + radius; z++) {
                    Cell cell = new Cell(x, z);
                    int terrainNeighbors = 0;
                    for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
                        var nearby = local.get(new Cell(x + dx, z + dz));
                        Seen rock = nearby == null ? null : nearby.get(Family.TERRAIN);
                        if (rock != null && rock.signal.strong && rock.passes >= minPasses
                                && rock.last - rock.first >= 200 && tick - rock.last <= Math.min(1200, expiryTicks / 2)) terrainNeighbors++;
                    }
                    if (terrainNeighbors == 0) continue;
                    if (originalSusRegions != null && !originalSusRegions.contains(cell.key())) continue;
                    Candidate candidate = score(cell, List.of(), local, tick, expiryTicks, minScore, highScore,
                            minPasses, terrainNeighbors, circles, simDistance);
                    if (candidate != null) results.add(candidate);
                }
            }
            results.sort(Comparator.comparing(Candidate::high).reversed()
                    .thenComparing(Comparator.comparingInt(Candidate::score).reversed())
                    .thenComparingLong(c -> distanceSquared(c.cell, player)).thenComparingInt(c -> c.cell.x)
                    .thenComparingInt(c -> c.cell.z));
            return cleanRegions(results, maxResults);
        }
        for (Rect rect : susRegions(sources, reach, ungrown, simDistance)) {
            for (int x = rect.x1(); x <= rect.x2(); x++) for (int z = rect.z1(); z <= rect.z2(); z++) {
                Cell cell = new Cell(x, z);
                int terrainNeighbors = 0;
                for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
                    var nearby = local.get(new Cell(x + dx, z + dz));
                    Seen rock = nearby == null ? null : nearby.get(Family.TERRAIN);
                    if (rock != null && rock.signal.strong && rock.passes >= minPasses
                            && rock.last - rock.first >= 200 && tick - rock.last <= Math.min(1200, expiryTicks / 2)) terrainNeighbors++;
                }
                List<Geode> support = new ArrayList<>();
                for (int i = 0; i < sources.size(); i++)
                    if (covers(sources.get(i), cell, reach[i], circles)) support.add(sources.get(i));
                Candidate candidate = score(cell, support, local, tick, expiryTicks, minScore, highScore,
                        minPasses, terrainNeighbors, circles, simDistance);
                if (candidate != null) results.add(candidate);
            }
        }
        // A cell can sit in two overlapping rectangles; keep its best ranking.
        Map<Cell, Candidate> unique = new LinkedHashMap<>();
        results.forEach(c -> unique.merge(c.cell(), c, (a, b) -> a.score() >= b.score() ? a : b));
        results.clear();results.addAll(unique.values());
        results.sort(Comparator.comparing(Candidate::high).reversed()
                .thenComparing(Comparator.comparingInt(Candidate::score).reversed())
                .thenComparingLong(c -> distanceSquared(c.cell, player)).thenComparingInt(c -> c.cell.x)
                .thenComparingInt(c -> c.cell.z));
        return cleanRegions(results, maxResults);
    }

    /** Shared scoring for a cell: geometry overlap, margins and durable local facts. */
    private Candidate score(Cell cell, List<Geode> support, Map<Cell, EnumMap<Family, Seen>> local,
                            long tick, int expiryTicks, int minScore, int highScore, int minPasses,
                            int terrainNeighbors, boolean circles, int simDistance) {
        int visible = (int) support.stream().filter(Geode::visible).count();
        // Visible sources (amethyst, vine clusters) weigh more than invisible
        // rock, but the sim-bounded fringe must stay below threshold — so the
        // calibration fix (lone visible flags sitting exactly at minScore) is
        // center-weighting, not a blanket bump: interior cells gain, edge stays.
        int geoScore = Math.min(32, visible * 14 + Math.min(4, support.size() - visible) * 8);
        boolean geometry = wellSpread(support.stream().filter(Geode::visible).toList());
        if (geometry) geoScore += 8;
        EnumMap<Family, Seen> facts = new EnumMap<>(Family.class);
        // Adjacent growth corroborates a region; strong rock evidence must be in this cell.
        for (int dx = -1; dx <= 1; dx++) for (int dz = -1; dz <= 1; dz++) {
            var nearby = local.get(new Cell(cell.x + dx, cell.z + dz));
            if (nearby == null) continue;
            boolean own = dx == 0 && dz == 0;
            nearby.forEach((family, seen) -> {
                Seen fact = own ? seen : new Seen(new Signal(family, seen.signal.weight * (family == Family.TERRAIN ? 2 : 3) / 4, seen.signal.reason, false), seen.first, seen.last, seen.passes);
                facts.merge(family, fact, (a, b) -> a.signal.weight >= b.signal.weight ? a : b);
            });
        }
        // Favor the interior of intersecting simulation footprints, without treating
        // geometric fit as another independent detector or a base probability.
        // Weight 10: lone visible sources (the proven base signature) clear
        // minScore with real margin at the center while the sim-distance fringe
        // still falls below threshold.
        double margin = support.stream().mapToDouble(g -> Math.max(0, 1 -
                Math.max(Math.abs(cell.x - g.x), Math.abs(cell.z - g.z)) / (simDistance + .5))).average().orElse(0);
        int score = geoScore + (int) Math.round(10 * margin) + Math.min(12, Math.max(0, terrainNeighbors - 1) * 4);
        ArrayList<String> reasons = new ArrayList<>();
        if (!support.isEmpty()) {
            reasons.add(support.size() + " independent source regions overlap; " + visible + " visible");
            // Which detector family fired: vine clusters, amethyst or rock cells.
            // Logged per dive so outcomes can be attributed per source type.
            int vines = 0, amethysts = 0, rocks = 0, other = 0;
            for (Geode g : support) switch (g.type()) {
                case "vine" -> vines++;
                case "amethyst" -> amethysts++;
                case "rock" -> rocks++;
                default -> other++;
            }
            StringBuilder mix = new StringBuilder("source mix:");
            if (vines > 0) mix.append(' ').append(vines).append(" vine");
            if (amethysts > 0) mix.append(' ').append(amethysts).append(" amethyst");
            if (rocks > 0) mix.append(' ').append(rocks).append(" rock");
            if (other > 0) mix.append(' ').append(other).append(" sus");
            reasons.add(mix.toString());
        }
        if (terrainNeighbors > 0) reasons.add(terrainNeighbors + " persistent terrain chunks nearby; connected clues, not independent detector families");
        int durableFamilies = 0;
        boolean anchor = false;
        for (Seen fact : facts.values()) {
            long age = Math.max(0, tick - fact.last);
            boolean durable = fact.passes >= minPasses && fact.last - fact.first >= 200
                    && age <= Math.min(1200, expiryTicks / 2);
            double freshness = Math.max(0, 1 - Math.max(0, age - 400) / (double) Math.max(1, expiryTicks - 400));
            if (durable) durableFamilies++;
            score += (int) Math.round(fact.signal.weight * freshness) + (durable ? 2 : 0);
            anchor |= fact.signal.family == Family.TERRAIN && fact.signal.strong && durable;
            reasons.add(fact.signal.reason + " (" + fact.passes + " scans)");
        }
        // Growth, rock geometry, and multiple independent sources must agree.
        boolean corroborated = anchor && durableFamilies >= 2
                && ((visible >= 3 && geometry) || (terrainNeighbors >= 3 && visible >= 2));
        boolean high = corroborated && score >= highScore;
        score = Math.min(high ? 99 : 79, score);
        if (score < minScore) return null;
        reasons.add(high ? "Strongly corroborated natural signals; inspect to verify a base"
                : "Search hypothesis; base presence unconfirmed");
        return new Candidate(cell, score, support.size(), high, List.copyOf(reasons));
    }

    private record Rect(int x1, int z1, int x2, int z2) {}

    /**
     * The Sus calculation, verbatim in structure: adjacency within 2*sim,
     * maximal cliques, square intersections, ungrown subtraction and a greedy
     * rectangle split. Sources that intersect nothing stay unflagged.
     */
    private static List<Rect> susRegions(List<Geode> sources, int[] reach, List<Geode> ungrown, int r) {
        List<Rect> candidateRects = new ArrayList<>();
        int n = sources.size();
        boolean[][] graph = new boolean[n][n];
        for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) {
            Geode a = sources.get(i), b = sources.get(j);
            if (Math.abs(a.x() - b.x()) <= reach[i] + reach[j] && Math.abs(a.z() - b.z()) <= reach[i] + reach[j]) {
                graph[i][j] = true;graph[j][i] = true;
            }
        }
        List<Set<Integer>> cliques = new ArrayList<>();
        bronKerbosch(new HashSet<>(), fullSet(n), new HashSet<>(), graph, cliques);
        Set<Integer> usedByMultiClique = new HashSet<>();
        for (Set<Integer> clique : cliques) {
            if (clique.size() <= 1) continue;
            int minX = Integer.MIN_VALUE, maxX = Integer.MAX_VALUE, minZ = Integer.MIN_VALUE, maxZ = Integer.MAX_VALUE;
            for (int index : clique) {
                Geode g = sources.get(index);
                minX = Math.max(minX, (int) Math.floor(g.x() - reach[index]));
                maxX = Math.min(maxX, (int) Math.ceil(g.x() + reach[index]));
                minZ = Math.max(minZ, (int) Math.floor(g.z() - reach[index]));
                maxZ = Math.min(maxZ, (int) Math.ceil(g.z() + reach[index]));
            }
            if (minX <= maxX && minZ <= maxZ) {
                candidateRects.add(new Rect(minX, minZ, maxX, maxZ));
                usedByMultiClique.addAll(clique);
            }
        }
        // Sources unused by any clique keep their own simulation square, like Sus.
        // Invisible sources (rock cells) only count through clique intersections.
        for (int i = 0; i < n; i++) {
            if (usedByMultiClique.contains(i) || !sources.get(i).visible()) continue;
            Geode g = sources.get(i);
            candidateRects.add(new Rect((int) Math.floor(g.x() - reach[i]), (int) Math.floor(g.z() - reach[i]),
                    (int) Math.ceil(g.x() + reach[i]), (int) Math.ceil(g.z() + reach[i])));
        }
        if (candidateRects.isEmpty()) return List.of();
        // Ungrown structures subtract impossible origin cells, exactly like Sus.
        List<Geode> structures = groupStructures(ungrown);
        List<Rect> out = new ArrayList<>();
        Set<String> dedupe = new HashSet<>();
        for (Rect seed : candidateRects) {
            int width = seed.x2() - seed.x1() + 1, height = seed.z2() - seed.z1() + 1;
            List<Geode> overlapping = new ArrayList<>();
            for (Geode u : structures) {
                int ux1 = (int) Math.floor(u.x() - r), ux2 = (int) Math.ceil(u.x() + r);
                int uz1 = (int) Math.floor(u.z() - r), uz2 = (int) Math.ceil(u.z() + r);
                if (ux1 > seed.x2() || ux2 < seed.x1() || uz1 > seed.z2() || uz2 < seed.z1()) continue;
                overlapping.add(u);
            }
            if (overlapping.isEmpty()) { addRect(out, dedupe, seed); continue; }
            boolean[][] valid = new boolean[width][height];
            for (int dx = 0; dx < width; dx++) for (int dz = 0; dz < height; dz++) {
                Cell cell = new Cell(seed.x1() + dx, seed.z1() + dz);
                boolean excluded = false;
                for (Geode u : overlapping) if (covers(u, cell, r, false)) { excluded = true; break; }
                valid[dx][dz] = !excluded;
            }
            for (int dz = 0; dz < height; dz++) for (int dx = 0; dx < width; dx++) {
                if (!valid[dx][dz]) continue;
                int rectWidth = 0;
                while (dx + rectWidth < width && valid[dx + rectWidth][dz]) rectWidth++;
                int rectHeight = 1;
                while (dz + rectHeight < height) {
                    boolean wholeRow = true;
                    for (int xx = 0; xx < rectWidth; xx++) if (!valid[dx + xx][dz + rectHeight]) { wholeRow = false; break; }
                    if (!wholeRow) break;
                    rectHeight++;
                }
                for (int zz = 0; zz < rectHeight; zz++) for (int xx = 0; xx < rectWidth; xx++) valid[dx + xx][dz + zz] = false;
                addRect(out, dedupe, new Rect(seed.x1() + dx, seed.z1() + dz,
                        seed.x1() + dx + rectWidth - 1, seed.z1() + dz + rectHeight - 1));
            }
        }
        return out;
    }

    /** Ungrown geode evidence grouped into structure centers like Sus chunks. */
    private static List<Geode> groupStructures(List<Geode> input) {
        ArrayList<Geode> out = new ArrayList<>();
        for (Geode g : input) {
            boolean merged = false;
            for (int i = 0; i < out.size(); i++) {
                Geode o = out.get(i);
                if (Math.max(Math.abs(o.x() - g.x()), Math.abs(o.z() - g.z())) <= 2) {
                    out.set(i, new Geode((o.x() + g.x()) / 2, (o.z() + g.z()) / 2, o.visible() || g.visible(), false));
                    merged = true;break;
                }
            }
            if (!merged) out.add(g);
        }
        return out;
    }

    private static Set<Integer> fullSet(int n) { Set<Integer> p = new HashSet<>(); for (int i = 0; i < n; i++) p.add(i); return p; }

    private static void addRect(List<Rect> out, Set<String> dedupe, Rect rect) {
        String key = rect.x1() + ":" + rect.z1() + ":" + rect.x2() + ":" + rect.z2();
        if (dedupe.add(key)) out.add(rect);
    }

    private static void bronKerbosch(
            Set<Integer> r,
            Set<Integer> p,
            Set<Integer> x,
            boolean[][] graph,
            List<Set<Integer>> out
    ) {
        if (p.isEmpty() && x.isEmpty()) {
            if (!r.isEmpty()) out.add(new HashSet<>(r));
            return;
        }
        List<Integer> candidates = new ArrayList<>(p);
        // Pivoting avoids exploring every subset of a dense overlap graph.
        int pivot = -1, mostNeighbors = -1;
        Set<Integer> pivots = new HashSet<>(p); pivots.addAll(x);
        for (int u : pivots) {
            int neighbors = 0;
            for (int v : p) if (graph[u][v]) neighbors++;
            if (neighbors > mostNeighbors) { mostNeighbors = neighbors; pivot = u; }
        }
        if (pivot >= 0) {
            int chosen = pivot;
            candidates.removeIf(v -> graph[chosen][v]);
        }
        for (int v : candidates) {
            Set<Integer> nextR = new HashSet<>(r);
            nextR.add(v);
            Set<Integer> nextP = new HashSet<>();
            for (int u : p) if (graph[v][u]) nextP.add(u);
            Set<Integer> nextX = new HashSet<>();
            for (int u : x) if (graph[v][u]) nextX.add(u);
            bronKerbosch(nextR, nextP, nextX, graph, out);
            p.remove(v);
            x.add(v);
        }
    }

    private static List<Candidate> cleanRegions(List<Candidate> ranked,int maxResults) {
        Map<Cell,Candidate> cells=new HashMap<>();
        ranked.forEach(c -> cells.put(c.cell,c));
        Set<Cell> used=new HashSet<>();
        ArrayList<Candidate> output=new ArrayList<>();
        for(Candidate seed:ranked) {
            if(used.contains(seed.cell)) continue;
            ArrayDeque<Cell> queue=new ArrayDeque<>();queue.add(seed.cell);
            ArrayList<Candidate> region=new ArrayList<>();
            used.add(seed.cell);
            while(!queue.isEmpty()) {
                Cell cell=queue.removeFirst();Candidate candidate=cells.get(cell);
                if(candidate==null) continue;
                region.add(candidate);
                for(int[] d:new int[][]{{1,0},{-1,0},{0,1},{0,-1}}) {
                    Cell next=new Cell(cell.x+d[0],cell.z+d[1]);
                    if(cells.containsKey(next) && used.add(next)) queue.add(next);
                }
            }
            if(region.size()<2) continue;
            if(maxResults-output.size()<2) break;
            for(Candidate c:region) {if(output.size()>=maxResults) return List.copyOf(output);output.add(c);}
        }
        return List.copyOf(output);
    }

    public static boolean covers(Geode geode, Cell cell, int distance, boolean circles) {
        double dx = Math.abs(cell.x - geode.x), dz = Math.abs(cell.z - geode.z);
        // Half a chunk accounts for the unknown player position inside the candidate chunk.
        double r = Math.max(1, distance) + 0.5;
        return circles ? dx * dx + dz * dz <= r * r : Math.max(dx, dz) <= r;
    }

    public static List<Geode> independentGeodes(List<Geode> input) {
        ArrayList<Geode> result = new ArrayList<>();
        input.stream().sorted(Comparator.comparing(Geode::visible).reversed()
                .thenComparingDouble(Geode::x).thenComparingDouble(Geode::z)).forEach(g -> {
            // Conservative clustering: two nearby structures contribute just one vote.
            if (result.stream().noneMatch(p -> Math.hypot(p.x - g.x, p.z - g.z) < 3)) result.add(g);
        });
        return List.copyOf(result);
    }

    public static boolean wellSpread(List<Geode> points) {
        // Three non-collinear sources with at least two chunks of perpendicular baseline.
        for (int i = 0; i < points.size(); i++) for (int j = i + 1; j < points.size(); j++) {
            Geode a = points.get(i), b = points.get(j);
            double dx = b.x - a.x, dz = b.z - a.z, baseline = Math.hypot(dx, dz);
            if (baseline < 4) continue;
            for (int k = j + 1; k < points.size(); k++) {
                Geode c = points.get(k);
                if (Math.abs(dx * (c.z - a.z) - dz * (c.x - a.x)) / baseline >= 2) return true;
            }
        }
        return false;
    }

    private static long distanceSquared(Cell a, Cell b) {
        long dx = (long)a.x - b.x, dz = (long)a.z - b.z;
        return dx * dx + dz * dz;
    }
}
