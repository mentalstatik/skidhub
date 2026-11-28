# Frost 2.0.192

- Aspect Ratio now changes the world/hand projection at native resolution. The fullscreen resampling pass is removed, preserving the hotbar, text and other HUD elements. Saved Full Screen selections migrate to World + Hands.
- Nebula Sky restores the original shader from the locally available 2.0.188 sources archive. Nine palettes, smooth animation and linear-filtered quality levels remain.
- Public Configs is removed from registration, UI, network services and backend source. Local configuration management remains.
- GUI Settings no longer includes Open HUD Editor. Blur Strength ranges from 0 to 3 and controls both GPU and CPU blur; zero disables panel blur.
- HUD adds independent Inventory HUD and Hotbar HUD switches, themed slot panels, stack counts, selection highlighting and draggable positions. Both default off.
- Auto Miner samples the upcoming walking path for gaps, stops mining and sprinting, sneaks to a usable ledge face, selects a safe solid hotbar block and places through the normal use binding. It waits for support to remain present before walking across. Missing blocks or an unreachable face keep it holding at the edge. Placement respects normal use timing. Breaks are deferred during bridging.
- Skin Protect adds Burbaloni Luliloli, Frigo Camelo and Bobrito Bandito, bringing the roster to fifteen. Each has original UV textures and baked 3D attachments that follow player animation.
- Item Glow excludes bare arms and empty hands, suppresses faint bloom noise and bounds blur sampling to the required radius. Existing custom color and optional dropped-item controls remain.

## Validation

`gradlew.bat build verifyGlowShaders --console=plain` passed. Checks cover bridge path gaps in all four directions and negative coordinates, normal-input placement, settings and config migration, thirteen character meshes and UVs, CPU blur, shader compilation and rendered glow behavior. The optimized classic sky's mean RGB difference from full quality was 1.45/255 in the GPU fixture. Packaged JAR inspection confirms all three new textures and the absence of public-config classes and the fullscreen stretch pipeline.

The baked roster was rendered and visually inspected. No live Minecraft session was used. Server latency, placement rejection, rendering-mod compatibility and actual in-game HUD layout still need gameplay validation; the miner cannot guarantee survival when a server rejects or removes support.

## Character references

The new meshes are stylized Minecraft interpretations: a coconut capybara, a refrigerator camel and a beaver bandit. References include the [Burbaloni character page](https://stealabrainrot.fandom.com/wiki/Burbaloni_Loliloli), [Frigo Camelo overview](https://knowyourmeme.com/memes/frigo-camelo), and the [Italian brainrot roster](https://github.com/getitalianbrainrot/awesome-italian-brainrot). Reference photographs are not bundled.
