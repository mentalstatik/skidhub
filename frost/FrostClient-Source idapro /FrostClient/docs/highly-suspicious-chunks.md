# Highly Suspicious Chunks

Detection setting: Confidence (default 50). Search Color is the single configurable colour for every highlighted chunk, including opacity. Confidence is a sensitivity control, not a calibrated probability.

All detection happens strictly in the Y16–63 block band. Only the overlay plates are drawn at Y63; no detector reads above Y63 or below Y16. Evidence comes from three independent sources, fused by BaseEvidence into one ranked chunk overlay.

## Rock isolation (TERRAIN family)

Scans every loaded chunk for the tracked natural blocks: stone, gravel, diorite, andesite, granite and deepslate. Two geometry checks, both requiring the four horizontally adjacent chunks to be loaded so boundary runs are decided on real blocks:

- Sealed vertical stack: at least 7 consecutive blocks of one tracked material stacked through a different tracked material (stone through diorite, stone through gravel, any pair), sealed on every horizontal side along the whole stack. Horizontal runs occur naturally as vein seams, so only vertical sealed stacks count.
- Isolated singlet: exactly one block of one tracked material whose six direct neighbors all belong to a single different tracked material, with no other tracked block within 5 blocks in every direction (11×11×11 cube, vertical arms included). A single foreign block cannot generate naturally inside a large vein.

Vine clusters and grown amethyst are detected the same way Sus Chunk Finder detects geodes: berried cave-vine blocks are pooled across the chunk and its 8 neighbors and split into connected components; only components of at least the adaptive sensitivity size count as clusters. A cluster gates the rock family (a vertical stack or singlet only contributes a TERRAIN signal when its chunk group shows one) and is a triangulation source on its own. Sparse berry counts below the cluster minimum are ignored — scattered natural vines cannot paint flags.

## Sus calculation (GROWTH + triangulation)

Cave vines with fully grown glow berries and maximally grown amethyst clusters are detected exactly like the original Sus Chunk Finder: amethyst material center, cluster/light-4 point clustering, light-only sphere-fit fallback, 2×2 structure grouping, maximal-clique overlap and ungrown-geode subtraction. That machinery lives in HighlySuspiciousGeodeScanner and is unchanged; the original SusChunkFinder module is not modified.

Origin regions are triangulated with the widest simulation distance the server could have run, taken as the maximum of: SimulationDistanceS2C packet announcements, ClientWorld.getSimulationDistance, the client option fallback and the measured growth-spread floor (the largest chunk distance at which vine/berry/cluster block updates arrived from any loaded player — growth only spreads to reachable blocks, so that radius is the minimum possible origin distance). No probe packets are ever sent; all packet use is passive reading. Changing the effective distance clears candidates and is logged once.

All detections fuse as Sus sources: grown amethyst structures, vine-cluster centers (visible sources) and cluster-gated vertical rock stacks (invisible sources) are grouped into structures, connected within 2×sim into an adjacency graph, and maximal cliques (Bron–Kerbosch) produce tight intersection rectangles of their simulation-distance squares. Ungrown structures subtract impossible origin cells. Invisible sources only enter through clique intersections — a rock stack alone never paints anything. A lone visible source keeps its own simulation square like Sus. The result is a handful of small probable-base rectangles, never per-chunk footprint painting.

## Packets (TERRAIN family, corroborating only)

- Obfuscated chunk data: when a ChunkDataS2CPacket re-sends a chunk the client already holds, the fresh section states are compared with the stored snapshot. At least 24 differing block states mean the chunk was rewritten to hide something; those chunks feed one weighted terrain signal. They never flag alone.
- Rotated deepslate: below-Y8 horizontal deepslate from the chunk snapshot must be confirmed by later server block updates (DeepslateEvidence) before it contributes a weak terrain signal.

## Self-calibration log

When the player mines down (Y45 and below) near a flagged area, the module verifies the surroundings every 2 seconds for an actual base: a 3+ storage cluster, 4+ storage blocks, or storage plus redstone and light within 12 blocks — at any Y, including below Y0. Mineshaft and dungeon loot cannot satisfy the rules. A verified hit is logged once per dive with the real base coordinates (cluster centroid), the block error and compass direction to the flagged area center, storage/redstone/light/spawner counts, the growth-calc inputs (effective simulation distance, growth-spread floor) and the thresholds in effect. Surfacing without a verified base logs a MISS. A "Log Base Here" button logs any position on demand.

Outcomes append to Desktop/frost-hsc-hits.jsonl. Aggregate hit rate and average/worst error are printed after every entry, so flag geometry, growth thresholds and the sim-distance maximum can be retuned from real results instead of guesses.

## Rendering and reset

Overlay plates render in a single colour (Search Color), edge to edge with no gap, with a same-colour rim along each area's outer boundary; no lines sit between neighbouring plates. Toggle the module off/on to reset all evidence. Automated checks pin the new fusion rules: an invisible rock cell alone never creates a region, a lone visible source yields one simulation-bounded search square, two sources tighten into a small intersection rectangle, and the legacy fusion API keeps its established semantics. Live DonutSMP accuracy remains unmeasured.
