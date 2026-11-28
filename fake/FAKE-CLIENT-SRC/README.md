# FAKE CLIENT — Cracked Source

Readable, buildable source of FakeClient 1.0.0 (Minecraft 1.21.11, Fabric).
**License system fully bypassed. HWID collection stripped.**

## Crack applied

| File | Change |
|---|---|
| `com/fakeclient/license/License.java` | `isValid()` → `true`, `status()` → `VALID`, `storedKey()` → `""`, `expiry()` → `Long.MAX`, `setKeyAndCheck()`/`revalidate()` → no-op, `REQUIRED` → `false` |
| `com/fakeclient/license/Hwid.java` | `get()` / `shortForm()` / `windowsMachineGuid()` / `sha256()` → `FAKE-00000000-0000-0000-0000-000000000000` |
| `com/fakeclient/gui/LicenseScreen.java` | lock screen init/activate → no-op |
| `com/fakeclient/license/LicenseClient.java` | `valid()` → `true` |

## Build

Java 21 (JDK) + internet (first build downloads Gradle 8.14 + Minecraft deps).

Set `JAVA_HOME` to a JDK 21 install first:

```bash
# Windows (PowerShell)
$env:JAVA_HOME = "C:\path\to\jdk-21"

# then:
./gradlew build          # linux/macos
gradlew.bat build        # windows
```

Output JAR: `build/libs/fakeclient-1.0.0.jar`

Drop it in `.minecraft/mods/` with `fabric-api` and `fabric-loader` 0.19+.

## Notes

- Compiled against **intermediary** mappings (`net.minecraft.class_XXX`) — matches the decompiled source.
- Requires Fabric API (`fabric-api-0.141.4+1.21.11`).
- The `.gradle` cache from the original project was not included; the wrapper downloads everything.
