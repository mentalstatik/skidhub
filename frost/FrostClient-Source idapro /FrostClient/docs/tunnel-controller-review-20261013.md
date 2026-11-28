# Tunnel Base Finder controller rebuild — 2026-10-13

Compared current source, the saved pre-rollback controller, and historical versions including `337eded` and `a8debaf`. This is a rebuild of the original level center-mining behavior, not a claim that a historical version was flawless.

## Decisions from the request history

- The latest request to remove vertical mining takes precedence: lateral routes only, same Y, center hits for the server's 3×3 pickaxe.
- Starting heading is retained. Random side mining, timed pauses, wall pushes, pearl actions and competing direction selectors are removed.
- Vanilla held attack continues across an empty gap between blocks. No custom block-breaking packets or artificial mining cooldown bypass.
- Frame-based rotation eases into the selected heading without random look-up/look-down behavior.
- One resumable path search feeds movement and the rendered polyline. Search work is bounded per tick; valid existing routes remain usable during search. The 160-block horizon is limited by known terrain, search bounds and work budget, not a promise of knowledge outside loaded chunks.
- The full 3×3 break plane and its fluid exposure are checked, including the roof. Inputs are checked again before vanilla handles them. Unknown terrain is not assumed safe.
- Existing supported tunnels are traversable. Gravel is a higher-cost fallback, not an unconditional dead end. Sideways route search can skirt a long obstacle; a genuinely enclosed origin stops safely without a no-route disconnect.
- Restored inventory pickaxe selection, supply auction valuation, food, XP, totem replenishment/equipping, critical-health/last-totem protection, storage/spawner disconnects, under-zero filtering, raid-score filtering and finder-area targeting from the saved newer module.
- Raid scores remain uncalibrated visible-damage heuristics. They do not establish whether a base was raided.
- `[Tunnel]` records state, position, direction, held attack, route length and planning state every five seconds in the normal log. No credentials are logged.

## Verification

`verifyTunnelRouting` exercises straight corridors, long lateral detours, gravel preference/fallback, bounded search, unknown terrain, unsupported floors, stable/unstable gravel floors, and fluids beside/above the 3×3 plane. Existing builder/detection and visual regression checks also run.

No Minecraft launch or live DonutSMP test is performed in this change. Server pickaxe shape, break speed, anti-cheat behavior, auction availability and latency remain unverified. Normal vanilla/server timing still applies; invulnerability and zero mining delay are not promised.
