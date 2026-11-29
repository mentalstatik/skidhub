# Brick Client (beta) - Fabric 1.21.11

Right Shift opens the menu in a world. Left-click a module to toggle it, right-click it for its options
(first row is its keybind: click it, press a key; Esc/Backspace or right-click clears).

Tabs - Modules: Combat, Movement, Visuals, Util, Misc, Donut. General: Settings, Themes, Social (friends, host world, links), Configs.

## Build
Mojang mappings, Java 21. The Gradle wrapper is not included. Easiest path: generate a 1.21.11 template at https://fabricmc.net/develop
(pick Mojang mappings), copy this project's `src/` over it, keep your template's `build.gradle`/wrapper
(or use mine and run `gradle wrapper`). Then `./gradlew build`; the jar is in `build/libs/`.

## Honest status
Nothing here has been compiled against Minecraft or run in game. Syntax was checked with javac; every error left is
"Minecraft classes not on the classpath". Expect to fix some 1.21.11 name changes on first build.
- Versions in gradle.properties came from third-party release notes.
- Risky spots: `util/Fonts.java` (custom font), `BrickClient` (HudElementRegistry, event callbacks), `util/ImageManager.java`,
  screen input events in `gui/`, and mixins (`MinecraftAccessor.rightClickDelay`, `ClientLevelMixin` is `require = 0` and just skips if missing).
- ESP modules draw outlines (glow) for entities and particles for blocks; there is no world-render hook, so no boxes.
- DonutSMP modules (Auto Tpa, Auction Sniper, Auto Spawner Sell, Auto Sell) are written from general knowledge of server
  chat/menu text and are untested against the live server.
- Bots tab: Mace PvP Bot, Sword PvP Bot, Schematic Builder Bot (.schem/.litematic/.nbt). Untested in game; basic movement, no pathfinding.
- GUI follows the Corz v2 layout from screenshots: purple theme, sidebar card with badges and profile box, "Hello" header with clock and search, two-column glowing module cards (info tooltip, risky marker, big toggle). Pixel icons are hand-drawn approximations, and the 3D player model is not rendered.
- Not implemented: Fake Lag, Freecam, Fake Elytra, Fake Stats, Media Spoof, Animations, Container Preview, Villager Roller,
  Auto Combo, in-world skybox image.
- Quick Macro reads `macros` from config/brickclient.json (`{"key":"F6","command":"/home"}`). Friends are in the same file.

Font: Fira Sans Medium (OFL, license included) at `assets/brickclient/font/brick.ttf`.
