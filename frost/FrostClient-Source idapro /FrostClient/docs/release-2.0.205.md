# Frost 2.0.205

Added synchronized animated shading for the Frost HUD.

- The selected theme color now flows through deep, rich, bright and pale tinted-highlight stops without reaching pure white.
- A single render-frame timestamp drives every HUD element, with horizontal, vertical, diagonal and reverse flow directions.
- HUD settings control animation speed, gradient spread, dark and highlight strength, highlight width, and subtle breathing.
- Text, panel tint, borders, module rows, notifications, Spotify, album art controls, Target HUD and Region Map use position-aware colors while preserving their original alpha.
- The animator caches its palette and frame calculations, uses allocation-free packed colors, and performs no extra rendering passes.

The visual check verifies the settings, flow modes, fixed-frame stability, position variation, tinted highlight, alpha preservation and exact disabled-state fallback.
