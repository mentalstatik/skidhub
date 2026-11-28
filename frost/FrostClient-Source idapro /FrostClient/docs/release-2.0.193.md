# Frost 2.0.193 — Auto Miner movement and bridge clearance

Auto Miner keeps its current pitch while walking across empty layer cells and no longer adds artificial sine-based camera drift. Straight drill mining continues to walk and sprint when aligned and supported. Actual overhead, foot-level and placement targets still require the player to look at the block.

The bridge state now clears solid body/head/overhead obstructions before approaching the edge or placing support. It keeps sneaking and preserves attack input while mining the obstruction. Previously bridge ownership preempted normal mining and released attack every tick, leaving the player stuck behind an uncleared block. Once clearance and support are present, the existing crossing stage returns to the mining route.

Drill columns clear overhead leftovers immediately with a normal pickaxe. A block hiding a requested upper block in the same column is mined first, preventing an unreachable-target loop. The miner retains selected-area, fluid, reach and unbreakable-block checks. Keep a normal pickaxe alongside the drill for precise clearance near the bridge, plus stable building blocks in the hotbar.

Validation: build checks cover bridge clearance before attack release and removal of artificial aim oscillation, alongside the existing gap planner, normal input, route, configuration and rendering checks. Live Minecraft movement and server placement behavior have not been exercised here.
