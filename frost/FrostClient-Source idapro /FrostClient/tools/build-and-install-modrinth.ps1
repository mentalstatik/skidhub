param(
    [string]$ProfileId = '12211',
    [switch]$SkipBuild,
    [switch]$LaunchModrinth
)

$ErrorActionPreference = 'Stop'
$projectDir = Split-Path -Parent (Split-Path -Parent $MyInvocation.MyCommand.Path)
$jdkDir = Join-Path $projectDir '.jdk21\jdk-21.0.12+8'
$gradleHome = Join-Path $projectDir '.gradle-user'
$sourceJar = Join-Path $projectDir 'build\libs\frost-2.0.14.jar'
$profileDir = Join-Path $env:APPDATA "ModrinthApp\profiles\$ProfileId"
$modsDir = Join-Path $profileDir 'mods'
$destinationJar = Join-Path $modsDir 'frost-2.0.14.jar'
$backupDir = Join-Path $profileDir '.frost-backup'
$modrinthExe = Join-Path $env:LOCALAPPDATA 'Modrinth App\Modrinth App.exe'

if (-not $SkipBuild) {
    if (-not (Test-Path -LiteralPath (Join-Path $jdkDir 'bin\java.exe'))) {
        throw "Bundled JDK was not found at $jdkDir"
    }
    $env:JAVA_HOME = $jdkDir
    $env:GRADLE_USER_HOME = $gradleHome
    $env:Path = "$jdkDir\bin;$env:Path"
    Push-Location $projectDir
    try {
        & (Join-Path $projectDir 'gradlew.bat') --no-daemon build --console=plain
        if ($LASTEXITCODE -ne 0) { throw "Frost build failed with exit code $LASTEXITCODE" }
    } finally {
        Pop-Location
    }
}

if (-not (Test-Path -LiteralPath $sourceJar)) { throw "Built Frost jar was not found at $sourceJar" }
if (-not (Test-Path -LiteralPath $modsDir)) { throw "Modrinth profile $ProfileId has no mods folder at $modsDir" }

$sourceHash = (Get-FileHash -LiteralPath $sourceJar -Algorithm SHA256).Hash
$destinationHash = if (Test-Path -LiteralPath $destinationJar) {
    (Get-FileHash -LiteralPath $destinationJar -Algorithm SHA256).Hash
} else { $null }

if ($sourceHash -ne $destinationHash) {
    New-Item -ItemType Directory -Path $backupDir -Force | Out-Null
    if (Test-Path -LiteralPath $destinationJar) {
        $backupName = "frost-2.0.14-$(Get-Date -Format 'yyyyMMdd-HHmmss').jar.previous"
        Copy-Item -LiteralPath $destinationJar -Destination (Join-Path $backupDir $backupName)
    }

    $temporaryJar = Join-Path $modsDir 'frost-2.0.14.jar.installing'
    Copy-Item -LiteralPath $sourceJar -Destination $temporaryJar -Force
    # Move-Item does not replace an existing file reliably on Windows, even
    # with -Force. The previous jar is already copied to .frost-backup above.
    if (Test-Path -LiteralPath $destinationJar) {
        Remove-Item -LiteralPath $destinationJar -Force
    }
    Move-Item -LiteralPath $temporaryJar -Destination $destinationJar -Force
}

$installedHash = (Get-FileHash -LiteralPath $destinationJar -Algorithm SHA256).Hash
if ($installedHash -ne $sourceHash) { throw 'Installed Frost jar hash does not match the build.' }

Write-Host "Frost installed in Modrinth profile $ProfileId"
Write-Host "Jar: $destinationJar"
Write-Host "SHA256: $installedHash"

if ($LaunchModrinth) {
    if (-not (Test-Path -LiteralPath $modrinthExe)) { throw "Modrinth App was not found at $modrinthExe" }
    Start-Process -FilePath $modrinthExe
}
