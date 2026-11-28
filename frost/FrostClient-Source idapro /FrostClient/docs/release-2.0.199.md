# Frost 2.0.199 — Gravel layer handling

Auto Miner leaves settled gravel beneath the player untouched during the current layer. Full-top, fluid-free gravel counts as floor support rather than triggering a false bridge. Normal descent and the next layer's sweep clear it with the configured pickaxe workflow.

Emergency gravel handling only interrupts for gravel occupying the player's feet or head. It selects a normal pickaxe when available, otherwise the selected mining pickaxe; it no longer selects a shovel or looks for underfoot gravel to dig out. Overhead gravel is handled by normal layer clearance. Actual holes still trigger the existing fall/bridge protection.

The generic player-state pause message is replaced with specific reasons for death, spectator mode, low health and active Freecam. The supplied screenshot alone cannot identify which of these caused that earlier pause.

Validation: build/regression suite with checks excluding underfoot digging and shovel selection from gravel escape and excluding FallingBlock rejection from the support predicate. Live server gravel behavior has not been tested.
