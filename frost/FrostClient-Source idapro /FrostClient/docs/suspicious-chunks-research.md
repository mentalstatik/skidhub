# Suspicious chunks: model and research

Target: Java Edition 1.21.11, Yarn 1.21.11+build.4. Reviewed 2026-09-15.

## What server simulation tells us

Simulation distance and view distance describe different things. View distance limits what a client can receive; simulation distance describes a ticking footprint. Receiving a chunk does not prove another player has been there. The detector reads ClientWorld.getSimulationDistance every tick, which follows the world's reported setting, and uses the local simulation option only as a labelled fallback. Changes invalidate the displayed candidates and are logged. The information row refreshes continuously; it does not repeatedly spam chat.

Primary references:

- [Yarn ClientWorld](https://maven.fabricmc.net/docs/yarn-1.21.11+build.4/net/minecraft/client/world/ClientWorld.html): getSimulationDistance / setSimulationDistance.
- [SimulationDistanceS2CPacket](https://maven.fabricmc.net/docs/yarn-1.21.11+build.4/net/minecraft/network/packet/s2c/play/SimulationDistanceS2CPacket.html): server-to-client simulation-distance updates.
- [Paper server properties](https://docs.papermc.io/paper/reference/server-properties/): distinct view-distance and simulation-distance configuration.

The important version boundary is Java 1.21.5. Older advice about a fixed eight-chunk random-growth radius does not describe this client's target version. Modern random ticking also occurs with other chunk-loading sources. Ender Pearls and spawn chunks can therefore grow plants without a player standing next to a base. Multiple players, temporary visits and historical settings also prevent a unique inversion from growth to a base coordinate.

- [Mojang's Java 1.21.5 release notes, Simulation Distance](https://www.minecraft.net/en-us/article/minecraft-java-edition-1-21-5): the random-ticking change and examples of other loading sources; mob spawning remains a distinct mechanism.
- [Mojang snapshot 25w06a](https://www.minecraft.net/en-us/article/minecraft-snapshot-25w06a): introduction of the change.
- [Paper world configuration](https://docs.papermc.io/paper/reference/world-configuration/): configurable ticking, delayed unloads, fixed inhabited time, and Anti-Xray replacement of client-visible blocks. A client cannot assume it receives unmodified terrain or infer all hidden server settings.

## Implementation decisions and limits

1. The current simulation distance gives a conditional search footprint, not a historical maximum. Geode overlaps use chunk coordinates and a square footprint with half a chunk of position tolerance. This is an approximate location model, not a recreation of every ticket type or custom server implementation.
2. Distinct geodes are conservatively clustered. Counting several chunks of one structure as several observations would inflate confidence. Non-collinear visible sources strengthen a fit, but the highest score still requires persistent local terrain and growth evidence.
3. Sealed gravel/stone runs and isolated stone-family veins receive more weight than ordinary rock patches. Terrain scan explanations include counts and sample block coordinates for inspection. Common local patterns are downweighted by the adaptive baseline.
4. Persistent strong terrain can now create a search area even outside the old geode mask. Its inferred fringe extends only one chunk. Direct evidence outweighs neighboring evidence, and neighboring evidence cannot inherit the strong-anchor flag. An unsupported gap cannot recursively spread the score across a map.
5. Several nearby persistent terrain chunks provide a capped spatial bonus. They are still one evidence family. A strong result needs local strong terrain, a second durable family, enough visible geodes and a high total score. A connected area is an inspection hypothesis; connected cells do not establish that all clues came from one player or base.
6. Contiguous supported cells form areas without the former three-region/192-cell display cutoff in this module. The scan remains bounded to at most twelve chunks per axis and scans only available terrain. Larger connected areas fit within that budget. The module does not claim to examine unloaded terrain.
7. The overlay shades evidence strength, retains chunk grid lines, draws a thicker external boundary and puts a cross on each area's highest-ranked cell. The plane follows player height for underground inspection. Information rows and Explain Calculation report chunk-aligned bounds, evidence, simulation source and the horizontal distance range to the best area's bounding rectangle. The rectangle can contain unmarked holes; it is not a guaranteed occupied footprint.
8. Repeated observations establish persistence only. Duplicate same-tick scans do not manufacture independent votes. Rescans can remove evidence; old observations decay and expire. World changes clear all state.

Scores rank inspection priority. They are not calibrated probabilities. No percentage of base-detection accuracy is claimed without labelled real-server evaluation. Custom world generation, Anti-Xray, chunk loaders and prior visitors remain plausible alternative explanations.

## Auto Builder controls

Choose Schematic opens the existing paginated browser of the game's schematics directory (including subfolders through four levels). It accepts .litematic, .schem and .nbt files and preserves path containment checks. Calculate Price selects whether to run a preliminary material estimate. With it off, the existing automatic purchase flow still obtains listing prices and buys missing materials; it skips the separate estimate pass. Existing per-listing confirmations remain in effect. Start, Resume and Stop remain available. Motion options are no longer exposed; turning adapts to angular error while the existing path planner, inventory checks and server acknowledgement logic govern construction.

## Validation

Regression scenarios cover terrain-only anchors, bounded fringe propagation, strongest-cell selection, disconnected areas, repeated observations, geode independence, negative rescans and expiry. Compilation and the project's builder/detection checks validate integration. Real-server detection accuracy and visual presentation still need in-game evaluation.
