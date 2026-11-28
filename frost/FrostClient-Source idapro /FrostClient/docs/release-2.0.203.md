# Frost 2.0.203

- Removed Auto Wall/Floor, Auto Builder and their schematic implementation and input/HUD hooks.
- Auto Miner Still mode stops rotation once its actual crosshair reaches the mining target. It still turns when needed to acquire another block; normal mouse mining cannot break off-crosshair blocks.
- Gravel directly ahead or occupying the player is cleared with a pickaxe. Raised-position recovery suppresses jumping and removes the supporting obstruction only with a solid landing at the current layer, a short drop and a healthy normal pickaxe.
- Glass Pieces remains a closing effect; opening the GUI no longer plays it.
- Sus Chunk Finder renders regions immediately without animations. Removed Sus Chunks, animation controls, grown-geode and cluster marker settings; sus-region detection always runs while enabled.

Validation: Gradle build and visual regression checks, including builder removal, stable mining rotation and removed settings. Live mining and server behavior have not been tested.
