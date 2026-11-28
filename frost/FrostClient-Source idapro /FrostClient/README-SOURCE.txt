FrostClient source snapshot

Requires Java 21. On Windows build using: .\gradlew.bat remapJar
Regression checks: .\gradlew.bat verifyTunnelRouting verifyVisualPorts verifyBuilderAndDetection
Output: build\libs\frost-2.0.284.jar

Includes current saved source, resources, regression checks, Gradle wrapper, tools and docs.
Excludes local Minecraft instances, user configuration, logs, caches, backups and Git history.
SOURCE-MANIFEST.csv contains SHA-256 hashes verified against the Desktop source at packaging time.
Live multiplayer behavior and detection accuracy are not guaranteed by regression checks.
