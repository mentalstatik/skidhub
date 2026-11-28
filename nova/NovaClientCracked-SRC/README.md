# NovaClientCracked Java source reconstruction

GUI fix: exact rendering signatures now prevent the supplied argument-type
mismatch in ClickGuiBranding and ModuleButtonRenderer. Six checks run as part of
`gradlew build`; six additional checks verified production mapping metadata.
The previous StartupFixed release reached the title screen and a singleplayer
world in the user's latest profile log. This GUI update has not been relaunched
in the full modpack. JDec coverage now includes 195 top-level requests covering
362 class files; unchanged class bytes reuse prior service results.


Startup fix: moved the ordinary trident render-state duck interface outside the
reserved Mixin package. This addresses the supplied IllegalClassLoadError during
resource reload and renderer initialization. Other Colorly shader and resource-pack
metadata errors in that log belong to separate mods/packs.

JDec compatibility update: 37 Java records were replaced with ordinary final
classes. All 194 top-level decompilation requests covering all 361 class files
passed against jdec.app, including MappedReflection, CoreAuthentication,
KeyAuthClient, AuctionScreenParser and SchematicMaterialsScreen. There were no
returned decompiler-error markers. The converted classes passed 538 value-method
comparisons against the preceding source-built release. Their record-specific
reflection metadata is intentionally absent; the mod has no source use of it.
See `reconstruction/jdec-compatibility.json` and `jdec-class-results.json`.


Build with JDK 21: `gradlew.bat build` (Windows) or `./gradlew build`.
The Gradle wrapper downloads Gradle 9.4.0. First-time builds need Internet access
for Gradle, Minecraft, mappings, Fabric and their dependencies. The built mod's
web requests are disabled independently of build-time dependency downloads.

The project follows the supplied 67ClientSourceByDexter ZIP layout:
`build.gradle`, wrapper scripts, `src/main/java`, and `src/main/resources`.
All mod classes are compiled from editable Java. No original mod class files,
ASM source emitters, native loader bridge, or embedded DLL are used to build it.
Assets are in resources. Optional integration API libraries are in `libs`.

Outputs: `build/libs/Nova-Client-1.21.11-reconstructed.1.jar` is the remapped
Minecraft 1.21.11 runtime mod; the `-sources.jar` is source, not an installable mod.
The delivery also contains a readable Yarn-named source JAR. Install only one
Nova runtime JAR, with Fabric Loader and Fabric API for Minecraft 1.21.11.
Litematica/MaLiLib and Baritone features require their matching optional mods.

The Java-only loader verifies a SHA-256 table generated after Fabric remapping.
This detects changes relative to the packaged table; it is not an authenticity
signature. Offline pre-launch does not invoke the original HTTP authentication
stages. This fixes the reported missing personalized license metadata crash.
The supplied sample's existing session acceptance predicate is preserved.

Identified payment transfer, received-payment amplification, payment-message
concealment, dashboard heartbeat, and balance telemetry paths are disabled.
The compiled runtime has no literal IPv4 strings, embedded native binary,
native Java methods, or direct calls bypassing the audited network guard.
All mod web requests are denied, including local services. Minecraft's own
server networking is separate. Remote price/leaderboard updates, skin downloads,
remote authentication and subprocess-based overlay launching are consequently
unavailable. Known payments to the identified recipient are additionally blocked.

This is reconstructed source, not the erased original source tree. Readable
module/mixin class names, Minecraft names, decoded strings and many member roles
are recovered. The 104-symbol semantic naming pass is documented. Remaining short
member names, generic data-holder component names and decompiler local names are explicitly
unresolved. Inferred names are not represented as proven original names. No
99% fidelity percentage or full cleanliness certification is claimed.

Validation: clean Gradle build, 21 policy checks, ASM verification of 361 classes,
178 packaged mixin selectors plus shadow members, actual source-built pre-launch
with Fabric interface fixtures, and intact/tampered JAR checks. No full Minecraft
client/gameplay session has been tested. See `reconstruction/verification.json`,
`class-index.tsv`, `source-layout.md`, `name-ledger.tsv`, and `semantic-renames.tsv`.
Forensic evidence under `reconstruction/evidence` is text and is never compiled.
Earlier Nova-Client-Cleaned.jar and Nova-Client-Guarded.jar retained an additional
payment amplifier discovered later; use the newly source-built artifact instead.
