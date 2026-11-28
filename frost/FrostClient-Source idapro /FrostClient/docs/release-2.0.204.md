# Frost 2.0.204

Removed 15 unused source/temp files after checking module registration and source/resource references:

- Old misc CustomFOV (the active render CustomFov remains).
- Old SpotifyHud and FriendsPickerScreen stubs (the active SpotifyHUD remains).
- Unregistered ThemeChanger, ColoredBackground, GrassMuster, FakePay, ChunkDetector, BaseMarker, BaseChunk and BaseBlocksDetection.
- Three extracted Minecraft reference sources under the repository-root net directory and a temporary Codex config file.

Current services, configuration storage, active HUD dependencies, assets and release history are retained. A clean Gradle build removes obsolete generated JARs/classes and verifies the client without stale compiled dependencies.
