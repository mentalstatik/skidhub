# Item Glow and Spawner Protect

Updated for 2.0.183: the standalone Downward Mining Detector was removed.

Item Glow has four controls: Glow Level (1-4), Bloom Boost, Glow Brightness, and Match Item Color. Level 1 uses radius 6.5, strength 1.0, falloff 0.7, brightness 1.7, purple main hand and orange offhand. Outlines are disabled. All levels use eight samples, one blur pair, and half-resolution blur. Match Item Color uses a cached average of each rendered item's visible color.

## Spawner Protect setup

1. Place your spawners and an ender chest with free storage space. Leave a clear, flat walking route around them and clear the block above the chest.
2. Stand near the setup with a usable pickaxe in your inventory. Enable **Spawner Protect** in **Donut**, or choose **Arm Nearby Setup**. Check the local message showing the number of registered spawner positions.
3. Add trusted names to **Whitelist Names**, separated by spaces or commas. The HUD's built-in staff names are always whitelisted.
4. Stay near the setup. Re-arm after changing the layout, changing worlds, or reconnecting. **Disarm** stops the recovery controls.

The default setup scan covers eight blocks horizontally and four vertically. Only registered spawners are mined. Routes stay on a safe flat floor; the module does not dig access tunnels or bridge holes.

## Recovery behavior

- A loaded, non-whitelisted player within the detection range starts recovery: aim at each spawner, hold sneak and the normal attack input, collect drops, open the registered ender chest, and transfer spawners.
- Within Emergency Range and with line of sight, carried spawners take priority over remaining placed spawners. Within three blocks, or on a received attack from a detected player, the module prioritizes the entire inventory, then the offhand and equipped items.
- The first received active crack packet above the setup triggers full recovery. This includes the ceiling two blocks above your feet, within the setup radius plus three blocks horizontally and up to 64 blocks above. Self, staff, and known fake-actor filtering remains active. A miner behind the ceiling does not force the close-player shortcut.
- Spawner Protect also independently tracks three-block downward sequences near the setup at any Y-level when mining detection is enabled. It shows a DOWNWARD MINING notification with coordinates and the resolved player or entity ID.
- Turns between mining targets take the shortest angle in one tick and retain sneak. Reachable spawners in every direction are prioritized, including behind the player. Target selection does not use the camera field of view and probes exposed faces when a block center is obscured. Vanilla attack input is held while breaking; server mining speed still applies.
- Pickup counts settle for two ticks before storage, replacing the fixed 30-tick delay. Up to four stacks transfer per tick, spawners first. Full inventories can be unloaded before collecting remaining drops.
- Renamed ender-chest menus with one to six rows are accepted when they are the server response to the registered chest interaction. Container callbacks now run on the client thread after vanilla applies the screen and inventory packets. Normal pickup/place clicks directly move stacks into available chest slots and return any remainder to the source slot. It never clicks outside the inventory to drop items.
- Before logout, the chest is reopened and its fresh server contents are checked against the transfer ledger. Client-side predicted removal alone does not count as storage. Successful verification always disconnects immediately; the old logout toggle is removed, including from imported configs.
- Full chests, blocked paths, rejected transfers, missing tools, and missing drops produce local failure messages. In normal recovery, missing drops or restored spawners prevent logout. Emergency recovery intentionally skips remaining placed spawners to secure carried items first.
- Other gameplay automation pauses during recovery without changing its saved enabled settings.

## Internal mining threat detection

Spawner Protect retains its own received-packet mining threat tracking. The separate Downward Mining Detector module and its standalone notifications are removed in 2.0.183.

## Limits and validation

The server must allow spawners to be recovered as spawner items. Vanilla survival spawners do not drop themselves. Detection only uses packets actually received; it does not request, fabricate, or infer hidden blocks outside that data. A fake player with a convincing server player-list profile can be indistinguishable from a real player. The staff whitelist is the client's existing HUD list, not a live staff roster.

Automated checks cover positive and negative Y levels, separate actors, two/three-block thresholds, five-second windows, duplicate/invalid packets, reset behavior, staff matching, and transfer accounting including custom item data. End-to-end DonutSMP gameplay remains untested. Server-specific pickup restrictions, custom container layouts, and transfer limits require live verification.

The 2.0.182 regression checks include actual Minecraft container callback signatures and injection timing, all one-to-six-row chest layouts, player inventory boundaries, and turns to targets behind the player. The 2.0.181 game log confirmed an unexpected-container rejection immediately after opening; the new build removes the three-row assumption and captures container state after vanilla processing.
