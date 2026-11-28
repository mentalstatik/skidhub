# NexonClient-BuildableSRC

Fabric source project for Minecraft 1.21.11, arranged like the supplied 67Client source project.

## Build on Windows

1. Extract this ZIP.
2. Install a full JDK 21. Set JAVA_HOME to its installation folder, or make JDK 21 available on PATH.
3. Open PowerShell in the folder containing build.gradle and gradlew.bat.
4. Run:

```powershell
.\gradlew.bat clean build
```

The finished mod is:

```text
build/libs/NexonClientCRACKEDBYM4.jar
```

The first build needs internet access to download Gradle and the Minecraft/Fabric dependencies. A separate Gradle installation is not required.

Linux/macOS build command: `./gradlew clean build`.

## Project layout

```text
NexonClient-BuildableSRC/
  build.gradle
  settings.gradle
  gradle.properties
  gradlew
  gradlew.bat
  gradle/wrapper/
  src/main/java/com/nexonclient/
  src/main/resources/
```

The build compiles 325 reconstructed Java files using Fabric Loom and Yarn mappings, then remaps the result into an installable Fabric mod. Resources, bundled libraries, metadata, module names and the supplied branding are retained from the Nexon JAR. Source fixes repair decompiler scoping, lambda captures and Mixin casts.

The project uses Gradle 9.2.1, Loom 1.14.10, Minecraft 1.21.11, Yarn 1.21.11+build.6, Fabric Loader 0.19.5 and Fabric API 0.141.6+1.21.11. These versions are selected for Nexon's dependencies; the directory structure and wrapper workflow match the reference project.

Compilation, class coverage, bytecode/linkage checks and all 85 mixin annotation inventories passed. See BUILD-VERIFICATION.txt. Minecraft gameplay has not been tested with this reconstructed build. Bundled NanoVG natives retain the supplied JAR's Windows platform support.
