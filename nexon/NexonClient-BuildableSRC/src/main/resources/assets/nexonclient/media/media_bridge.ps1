# Nexon Client media bridge (Windows only).
# Prints one JSON line per update with the current Spotify (or other) media session, with the
# album cover as base64, and reads commands from its input: toggle, next, prev, volup, voldown.
# The game passes this script in over the input too, so nothing is written to disk.
# $r is the input reader opened by the loader.

$ErrorActionPreference = 'SilentlyContinue'
[Console]::OutputEncoding = [System.Text.Encoding]::UTF8
Add-Type -AssemblyName System.Runtime.WindowsRuntime
Add-Type -TypeDefinition @"
using System;
using System.Runtime.InteropServices;
public static class NexonKeys {
    [DllImport("user32.dll")] public static extern void keybd_event(byte vk, byte scan, uint flags, UIntPtr extra);
    public static void Tap(byte vk) { keybd_event(vk, 0, 0, UIntPtr.Zero); keybd_event(vk, 0, 2, UIntPtr.Zero); }
}
"@

$asTaskGeneric = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object {
    $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -eq 'IAsyncOperation`1'
})[0]
function Await($op, [Type]$type) {
    $task = $asTaskGeneric.MakeGenericMethod($type).Invoke($null, @($op))
    $null = $task.Wait(3000)
    return $task.Result
}

[Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager, Windows.Media.Control, ContentType = WindowsRuntime] | Out-Null
[Windows.Storage.Streams.IRandomAccessStreamWithContentType, Windows.Storage.Streams, ContentType = WindowsRuntime] | Out-Null
[Windows.Storage.Streams.DataReader, Windows.Storage.Streams, ContentType = WindowsRuntime] | Out-Null
$manager = Await ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])

# Read commands in the background so the update loop never waits on them.
$pending = $r.ReadLineAsync()

$lastKey = ''
$coverKey = ''
$coverTries = 0
$coverIndex = 0
$coverError = ''
while ($true) {
    $session = $null
    foreach ($s in $manager.GetSessions()) {
        if ($s.SourceAppUserModelId -like '*Spotify*') { $session = $s; break }
    }
    if ($session -eq $null) { $session = $manager.GetCurrentSession() }

    # Commands from the game. When the game closes its side, stop.
    while ($pending.IsCompleted) {
        $c = $pending.Result
        if ($c -eq $null) { exit }
        switch ($c.Trim()) {
            'toggle' { if ($session) { $null = Await ($session.TryTogglePlayPauseAsync()) ([bool]) } }
            'next'   { if ($session) { $null = Await ($session.TrySkipNextAsync()) ([bool]) } }
            'prev'   { if ($session) { $null = Await ($session.TrySkipPreviousAsync()) ([bool]) } }
            'volup'  { [NexonKeys]::Tap(0xAF) }
            'voldown'{ [NexonKeys]::Tap(0xAE) }
        }
        $pending = $r.ReadLineAsync()
    }

    if ($session -eq $null) {
        Write-Output '{"available":false}'
        [Console]::Out.Flush()
        Start-Sleep -Milliseconds 700
        continue
    }

    $props = Await ($session.TryGetMediaPropertiesAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties])
    $timeline = $session.GetTimelineProperties()
    $playing = $session.GetPlaybackInfo().PlaybackStatus -eq 'Playing'
    $pos = $timeline.Position.TotalMilliseconds
    if ($playing) {
        $elapsed = ([DateTimeOffset]::Now - $timeline.LastUpdatedTime).TotalMilliseconds
        if ($elapsed -gt 0 -and $elapsed -lt 600000) { $pos += $elapsed }
    }
    $duration = ($timeline.EndTime - $timeline.StartTime).TotalMilliseconds

    $key = "$($props.Title)|$($props.Artist)"
    if ($key -ne $lastKey) { $lastKey = $key; $coverKey = ''; $coverTries = 0; $coverIndex++ }
    $cover = ''
    # The cover is often not ready the moment a song starts, so keep trying for a few seconds.
    if ($coverKey -ne $key -and $coverTries -lt 15) {
        $coverTries++
        if ($props.Thumbnail -eq $null) { $coverError = 'No cover from the media app yet' }
        if ($props.Thumbnail -ne $null) {
            try {
                $stream = Await ($props.Thumbnail.OpenReadAsync()) ([Windows.Storage.Streams.IRandomAccessStreamWithContentType])
                $bytes = $null
                try {
                    # DataReader works on Windows PowerShell 5.1, where stream conversion often fails.
                    $size = [uint32]$stream.Size
                    $reader = [Windows.Storage.Streams.DataReader]::new($stream.GetInputStreamAt(0))
                    $null = Await ($reader.LoadAsync($size)) ([uint32])
                    $bytes = New-Object byte[] $size
                    $reader.ReadBytes($bytes)
                    $reader.Dispose()
                } catch {
                    $coverError = "DataReader: $($_.Exception.Message)"
                    $net = [System.IO.WindowsRuntimeStreamExtensions]::AsStreamForRead($stream)
                    $ms = New-Object System.IO.MemoryStream
                    $net.CopyTo($ms)
                    $bytes = $ms.ToArray()
                    $net.Close()
                }
                if ($bytes -ne $null -and $bytes.Length -gt 0) {
                    $cover = [Convert]::ToBase64String($bytes)
                    $coverKey = $key
                    $coverError = ''
                } else {
                    $coverError = 'Cover image was empty'
                }
            } catch {
                $coverError = "Cover: $($_.Exception.Message)"
            }
        }
    }

    $obj = [ordered]@{
        available = $true
        app = $session.SourceAppUserModelId
        title = $props.Title
        artist = $props.Artist
        album = $props.AlbumTitle
        playing = $playing
        position = [long]$pos
        duration = [long]$duration
        coverData = $cover
        coverError = $coverError
    }
    Write-Output ($obj | ConvertTo-Json -Compress)
    [Console]::Out.Flush()
    Start-Sleep -Milliseconds 400
}
