# Visual modules and Spotify lyrics

The supplied Chara and JumpCircles sources target different module, event, and rendering APIs. These ports use Frost's Minecraft 1.21.11 hooks and world renderer. They adapt the effects rather than importing the old frameworks. All new modules are disabled by default.

| Module | Ported behavior |
| --- | --- |
| Prediction | Held and flying projectile paths, block/entity collisions, collision-only landing markers; configurable simulation and projectile caps. Ballistic previews are estimates and do not model every enchantment or crossbow payload. |
| Target ESP | Souls, Crystals, Chains, Circles, Marker, Ring, and Pigs geometry; crosshair targeting, fade and damage flash. |
| World | Bounded drifting crystals with soft layered glow. |
| Aspect Ratio | Configurable world projection ratio; HUD sizing stays independent. |
| China Hat | Extends the existing module with radius, height, offset, filled surface and theme color. |
| Custom Fog | Theme/custom color and start/end distances; preserves submerged, blindness and darkness fog. |
| Kill Effects | Local lightning and optional sound when a recently attacked target dies; optional mobs. Recent-hit tracking is not server-confirmed kill attribution. |
| Item Physics | Removes item bobbing, rests items flat and tumbles airborne items while preserving vanilla stack rendering. |
| Hit Effect | Expanding rings on attacks and totem pops. Uses geometric waves instead of the source's terrain deformation effect. |
| Saturation Bar | Saturation icons above the vanilla food bar in survival/adventure. |
| Hit Sound | Bell, Pop, Critical and Click with volume, pitch and critical-only filtering. |
| Jump Circles | Client, Glow and Blocks modes at takeoff, configurable radius. |

Custom Chara sound and effect textures were not included in the supplied files. The ports use built-in sound assets and generated geometry, including geometric pigs and crystals, rather than depending on missing resources.

Spotify HUD has an optional **Synced Lyrics** setting and **Lyrics Offset ms** adjustment. Enabling it sends the current song title, artist and duration to LRCLIB for matching. Lookups run in a background worker, are cached, and time out. Current lines follow the media timeline, including pause and seek; missing synchronized lyrics show an unavailable message. Matching coverage depends on LRCLIB and the metadata reported by Windows. A wrapped lyric is limited to two visible lines.

The module list retains the shared HUD surface, with continuous row heights, animated widths, softer theme shading and a gradual text reveal. The circular radar and compass layout is preserved.

Verification: `gradlew build --offline` includes CPU blur checks, lyric parser/timeline tests, and exact Minecraft method/invocation checks for the new hooks. These checks do not replace a live in-game visual and mixin smoke test.

Skin Protect replaces local player textures with the bundled wooden 64×64 skin. Self is the default; Everyone also masks other players locally. Disabling it restores the original skin. The duplicate Misc SkinChanger entry has been removed. It does not change account skins or conceal them from the server. Swing Animation V2 has been removed; the original SwingAnimations module remains.

## Chunk Debug and character geometry

Chunk Debug ports the supplied OGChunkFinder signatures into Frost's client-thread scanner: tall seagrass, repeaters, light sources near Y=0, glow lichen near other players, polar-bear environments, occupied beehives, elevated cobbled/rotated deepslate, vines, and low-elevation plants. Tall seagrass and powered repeaters retain their priority over weaker signatures. Scanning yields after 8,192 block reads or roughly 1.5ms, checked between 256-block groups; palette checks skip irrelevant sections. Only loaded chunks within three chunks are scanned. Heuristics can flag natural generation and are not proof of a player base.

Module settings include **Overlay** (color), **Opacity** (0–100), **Overlay Size** (16–256 blocks per side, default 104), **Animation** (Grow, Fade, Off), and **Animation Speed** (0.25–3×). Grow expands and fades markers in; Fade uses the full chosen size while fading in; Off shows full-size markers immediately and freezes color movement. Markers stay centered on the detected chunk at Y=63. Per-vertex neighboring hues animate over the surface, with a continuous fading edge glow. Each accepted detection creates a compact “Chunk Debug got found” toast and local chat message with the marker-center XYZ. Neither notification includes the detection reason. The source's 24-chunk marker separation and 50-second cooldown for weaker signatures are retained. Detection history and visible marker counts are bounded and cleared when changing worlds or disabling the module.

Visuals → Skin Protect now extends the Minecraft player model with an elongated wooden head, projecting nose, narrow limbs, broad feet and toes. Geometry uses the bundled wood skin, retains vanilla pose updates, and resets for other skins. This is a block-styled local character; it does not change hitboxes or what other players see.

Removed registrations and sources: Misc SkinChanger (displayed as Skin Protect), Chunk Activity Finder, Probable Loaded Chunks, Player Chunk Finder, and Stash Notifier.
