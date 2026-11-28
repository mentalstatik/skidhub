# Frost 2.0.186

- Public Configs: category subtitles were removed. Create, import and remove dialogs now cover the catalog with an opaque background, so no card, search or menu text appears through them.
- Item Glow: a temporary hand-render failure now keeps vanilla item rendering for that frame and retries glow automatically after a short cooldown. Pearl and other use-item animations cannot permanently disable Item Glow.
- Nebula Sky: replaced the old low-end toggle with **Quality**: High (full resolution), Medium (half resolution), and Optimized (one-third resolution). Added Midnight Bloom, Ember Veil, Ocean Mist and Void Prism skies.
- Removed the standalone **Chunk Diagnostics** module. Chunk Debug remains available.
- Player ESP: added **3D Box**, **2D Box**, and **CS2** modes. 3D has fill/outline settings; 2D has a clean full frame; CS2 has a compact competitive frame, health rail, optional health text, labels, distance, tracer and animation controls.

Validation covers the new mode settings, removed Diagnostics registration, Item Glow retry state, plus the normal build and visual checks. In-game pearl-use, Player ESP modes, and Public Config dialogs still need live play testing.
