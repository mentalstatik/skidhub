param(
    [int]$TimeoutSeconds = 120
)

Add-Type @'
using System;
using System.Runtime.InteropServices;
public static class FrostDevWindow {
    [DllImport("user32.dll")] public static extern IntPtr GetForegroundWindow();
    [DllImport("user32.dll")] public static extern bool SetForegroundWindow(IntPtr hWnd);
    [DllImport("user32.dll")] public static extern bool ShowWindowAsync(IntPtr hWnd, int nCmdShow);
    [DllImport("user32.dll")] public static extern bool SetWindowPos(IntPtr hWnd, IntPtr after, int x, int y, int cx, int cy, uint flags);
}
'@

$previous = [FrostDevWindow]::GetForegroundWindow()
$deadline = (Get-Date).AddSeconds($TimeoutSeconds)
$handled = @{}
while ((Get-Date) -lt $deadline) {
    $clients = Get-CimInstance Win32_Process -Filter "Name='java.exe'" -ErrorAction SilentlyContinue |
        Where-Object { $_.CommandLine -like '*C:\Users\mooke\Desktop\FrostClient*devlaunchinjector*' }
    foreach ($client in $clients) {
        $process = Get-Process -Id $client.ProcessId -ErrorAction SilentlyContinue
        if ($null -eq $process) { continue }
        $handle = $process.MainWindowHandle
        if ($handle -eq [IntPtr]::Zero) { continue }
        # SW_SHOWNOACTIVATE + SWP_NOACTIVATE keeps OpenGL rendering while the
        # real window lives outside the desktop and cannot capture user input.
        [FrostDevWindow]::ShowWindowAsync($handle, 4) | Out-Null
        [FrostDevWindow]::SetWindowPos($handle, [IntPtr](-2), -32000, -32000, 640, 360, 0x0010) | Out-Null
        if (-not $handled.ContainsKey($client.ProcessId)) {
            $handled[$client.ProcessId] = $true
            if ($previous -ne [IntPtr]::Zero) { [FrostDevWindow]::SetForegroundWindow($previous) | Out-Null }
        }
    }
    Start-Sleep -Milliseconds 200
}
