# Frost 2.0.201

- Custom FOV: optional Hands Follow FOV makes the held view recede as FOV increases; disabled by default.
- Performance Mode: hides primed TNT, redstone wiring/components, pistons and their moving render pass. Added a direct model lookup filter for plants including both kelp blocks. World simulation and collision remain unchanged.
- Glass Pieces: splits actual GUI content into six moving sections, including labels and controls, instead of drawing decorative fragments over an intact GUI. Uses the existing panel glass and blur styling.
- Trigger Bot: uses Minecraft's current crosshair hit and vanilla interaction range by default. Removed predicted-position vetoes that rejected valid edge hits. Existing cooldown and critical-hit requirements still apply; attacks use the mouse input path.
- Storage ESP: optional Clean ESP palette and one inset marker per block, including smaller hoppers and low redstone markers. Existing block selections and saved custom colors are retained when toggling the preset off.

Validation: Gradle build with visual checks, including optional hand FOV, clean storage bounds and mapped piston/model hooks. Live gameplay and server hit outcomes have not been verified.
