# Removed module source

These files are archived outside `src`; they are not compiled or registered:

- `IdenticalWorldChunks.java`: complete Terrain Anomaly Debug module requested by the user.
- `AreaDetectedToast.java`: its toast helper. Other imports are Frost's shared module/settings/rendering utilities and Minecraft APIs.
- `ChunkDebug.java`, `ChunkDebugSignals.java`, `AndesiteAnalyzer.java`: original Chunk Finder V1 implementation and detection reference.
- `PlayerFinder.java` and `ChunkAnomalyPulse.java`: removed modules.

The archive preserves the original code, including the original light-block list. The new Highly Suspicious Chunks detector omits that list and the other excluded heuristics.

## What Chunk Finder V1 detected

Loaded chunks within 3 chunks of the player, with incremental scans and roughly 2-second scan cycles:

- Kelp at least 24 blocks tall; sugar cane at least 16 tall; at least 40 fully mature berry bushes.
- At least 75 tall-seagrass blocks; at least 70 seagrass/tall-seagrass blocks at Y31 or below; at least 18,000 vine blocks.
- At least 3 powered repeaters, or at least 3 repeaters.
- At least 18 dripstone blocks or 32 moss blocks with artificial lighting in the chunk.
- At least 3 artificial-light blocks with one near a player; any listed light block at Y-1 through Y1.
- Glow lichen within 112 horizontal blocks of another player; an occupied hive.
- At least 3 cobbled-deepslate blocks at Y0–50, or 3 horizontally oriented deepslate blocks at Y0–63.
- At least two nearby polar bears, with the checked bear in a qualifying biome or near at least five ice/snow blocks.
- Andesite geometry: default minimum 12 blocks, straight run 3, neighbor radius 5, score 5/10, Y-64 to Y96. Scored lines, pillars, planar counts, corners and nearby activity.

These were heuristics, not proof of a base. The new module only carries forward the growth and rock-related subset specified in the user's final instructions.
