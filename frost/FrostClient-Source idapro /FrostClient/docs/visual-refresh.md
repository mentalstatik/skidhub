# Visual and interaction refresh

## What changed

- **Nebula Sky:** restored the original 2.0.188 animated nebula shader, with nine palettes, custom colors and smoothly filtered quality tiers.
- **Item Glow:** softer bloom, custom glow color, optional separate offhand color, item-color matching and optional dropped-item glow with a distance limit. Dropped items are off by default.
- **World Particles:** a world-distributed Starfield and Fireflies, terrain depth testing, fading near the camera and at the field boundary, speed/color/size controls and a bounded particle count.
- **Public Configs:** removed the module, screen, network service and backend source. Local configs remain available.
- **Trigger Bot:** resolves the nearest unobstructed target immediately before vanilla's attack call, caps configured reach to vanilla reach and checks charge and invulnerability timing.
- **Aim Assist V2:** eases camera movement each frame with speed limits, stable targets and visible interior hitbox points. Best Hit favors reliable contact. Vanilla melee does not gain a headshot multiplier from aiming higher.
- **Media:** refreshed Spotify HUD and Album Cover cards with previous/play-pause/next buttons. Open Chat or inventory to use them. Buttons use capabilities from the selected Windows media session and update from actual playback state. Spotify playlists are not exposed by that Windows API.
- **Fonts:** Outfit, DM Sans, Sora and Space Grotesk have regular/medium/semibold files. Urbanist and Nunito Sans add two original font families with regular/detail/emphasis/heading size providers. All font licenses are included.
- **Skin Protect:** ten meme characters: Tung Tung Sahur, Brr Brr Patapim, Tralalero Tralala, Ballerina Cappuccina, Bombardiro Crocodilo, Lirili Larila, Chimpanzini Bananini, Bombombini Gusini, Cappuccino Assassino and Trippi Troppi. Canes Eater and an IShowSpeed-inspired red-jersey character bring the roster to twelve. These are stylized Minecraft adaptations with baked geometry and original 64×64 UV textures. Normal player poses, armor visibility and Self/Everyone scope remain local.
- **Target ESP:** Glow Ring, Glow Pulse, Orbit Stars, Double Halo, Helix and Crown.
- **Other visuals:** more crosshair and Target ESP modes, refined Firework ESP and item Nametags, softened fog transitions, native-resolution world/held-item aspect choices that preserve the HUD, a Disable Turn Sway option for both hands, server-attributed hit and kill effects, and a flat green chunk marker exactly 16×16 blocks.
- **HUD:** improved notifications, optional Inventory HUD and Hotbar HUD panels, and adjustable Blur Strength in GUI Settings. Removed the HUD Editor action from GUI Settings.

## Skin and font references

Patapim's leafy crown, long proboscis, root limbs and large feet were inspected from the [Wikimedia reference image](https://commons.wikimedia.org/wiki/File:Brr_brr_patapim.jpg). The Minecraft geometry and UV textures are newly authored; the reference photograph is not bundled.

The shark with sneakers and cappuccino ballerina silhouettes follow the [Italian brainrot character overview](https://en.wikipedia.org/wiki/Italian_brainrot).

Fonts come from the Google Fonts repositories for [Outfit](https://github.com/google/fonts/tree/main/ofl/outfit), [DM Sans](https://github.com/google/fonts/tree/main/ofl/dmsans), [Sora](https://github.com/google/fonts/tree/main/ofl/sora) and [Space Grotesk](https://github.com/google/fonts/tree/main/ofl/spacegrotesk), with their SIL Open Font Licenses.

The additional fonts are the original [Urbanist](https://github.com/google/fonts/tree/main/ofl/urbanist) and [Nunito Sans](https://github.com/google/fonts/tree/main/ofl/nunitosans) files from Google Fonts, also bundled with their licenses.

The expanded silhouettes follow the [character roster](https://github.com/getitalianbrainrot/awesome-italian-brainrot). The IShowSpeed-inspired character uses the red jersey and short twists visible in this [Wikimedia portrait](https://commons.wikimedia.org/wiki/File:IShowSpeed_at_Chinatown_(Portrait)_01.jpg). Reference photographs are not bundled.

## Latest repair pass

The 2.0.192 follow-up restores the classic sky, removes public configs, preserves native-resolution HUD rendering during stretch, adds inventory/hotbar panels and blur strength, and improves proactive bridging. Burbaloni Luliloli, Frigo Camelo and Bobrito Bandito bring Skin Protect to fifteen options. See `release-2.0.192.md` for validation and remaining runtime checks.

The previous workspace had empty dropped-glow and media-feed methods despite earlier documentation. This pass implements those methods, wires Spotify HUD hit regions and controls, and keeps Album Cover polling independently from the Spotify HUD toggle. Controls now follow the selected session's capabilities and actual playback response rather than changing the displayed play state optimistically. Polling prefers Spotify, and controls target the same session. Subprocesses have time limits.

Dropped-item bloom is off by default, limited to 24 blocks by default and at most 48 items in performance mode (96 otherwise). It copies world depth before rendering the item mask. World particles, hit effects, target highlights and custom fog reset their state when changing worlds. Aim Assist clears angular velocity when switching targets. Trigger Bot releases sprint suppression when paused or changing worlds.

## Verification

The build includes geometry/UV checks for thirteen modeled characters, font coverage, visual/config regression checks, bridge path sampling and CPU blur checks. The separate GPU shader check renders the restored classic sky, checks animation and reduced-resolution composition, and checks glow transparency and item-silhouette exclusion. Baked model previews are in `build/verification/character-roster.png`.

The Windows scripts pass PowerShell parsing. The read-only media probe found no active titled session, so real playback interaction has not been verified here. In-game layout, bridging under server latency, dropped-item depth under other rendering mods and multiplayer hit acceptance still need runtime testing. No live game, server or account was used for those checks.

## Practical limits

The server decides whether a combat hit is accepted. The targeting checks reduce avoidable swings; they cannot guarantee hit acceptance across latency or server rules. Kill effects require recent damage attributed to this player and a death confirmation; another damage source clears that attribution.

Playback requires a media player that publishes a Windows media session and supports the requested action. Album artwork and timeline availability also depend on that session.
