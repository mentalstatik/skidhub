package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.module.modules.client.Hud;
import com.zenya.setting.Setting;
import com.zenya.setting.ModeSetting;
import com.zenya.utils.renderer.RenderUtil;
import com.zenya.utils.ZenyaFont;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.util.Identifier;

import java.awt.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public final class SpotifyHUD extends Module {

    private static final Identifier ART_ID = Identifier.of("zenya", "spotify_art");
    private static final int BASE_W = 252;
    private static final int BASE_H = 92;
    private static final int BASE_ART = 64;
    private static final int BASE_PAD_X = 10;
    private static final float SCROLL_PX_S = 28f;
    private static final int SCROLL_GAP = 18;
    private static final int ROW_H = 8;
    private static final int GAP_TITLE = 3;
    private static final int GAP_ART = 5;
    private static final int GAP_BAR = 4;
    private static final int GAP_TIME = 5;
    private static final int BAR_H_B = 3;
    private static final int MARGIN_R = 8;
    private static final int MARGIN_B = 8;
    private static final String POLL_SCRIPT =
            "[void][System.Reflection.Assembly]::LoadFile('C:\\Windows\\Microsoft.NET\\Framework64\\v4.0.30319\\System.Runtime.WindowsRuntime.dll')\r\n" +
                    "$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]\r\n" +
                    "$g = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -like 'IAsyncOperation*' })[0]\r\n" +
                    "function Aw($op,$t){$m=$g.MakeGenericMethod($t);$task=$m.Invoke($null,@($op));$task.GetAwaiter().GetResult()}\r\n" +
                    "$asStreamForRead = [System.IO.WindowsRuntimeStreamExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsStreamForRead' -and $_.GetParameters().Count -eq 1 } | Select-Object -First 1\r\n" +
                    "try {\r\n" +
                    "  $mgr = Aw([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\r\n" +
                    "  $s = $mgr.GetSessions() | Where-Object { $_.SourceAppUserModelId -match 'Spotify' } | Select-Object -First 1\r\n" +
                    "  if (!$s) { $s = $mgr.GetCurrentSession() }\r\n" +
                    "  if ($s) {\r\n" +
                    "    $p = Aw($s.TryGetMediaPropertiesAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionMediaProperties])\r\n" +
                    "    $tl = $s.GetTimelineProperties()\r\n" +
                    "    $pb = $s.GetPlaybackInfo()\r\n" +
                    "    if ($p.Title) {\r\n" +
                    "      if ($p.Thumbnail -and $asStreamForRead) {\r\n" +
                    "        try {\r\n" +
                    "          $stream = Aw($p.Thumbnail.OpenReadAsync()) ([Windows.Storage.Streams.IRandomAccessStreamWithContentType])\r\n" +
                    "          $netStream = $asStreamForRead.Invoke($null, @($stream))\r\n" +
                    "          $outPath = Join-Path $env:TEMP 'zenya_spotify_art.png'\r\n" +
                    "          $fs = [System.IO.File]::Create($outPath)\r\n" +
                    "          $netStream.CopyTo($fs)\r\n" +
                    "          $fs.Close()\r\n" +
                    "          $netStream.Close()\r\n" +
                    "        } catch {}\r\n" +
                    "      }\r\n" +
                    "      Write-Output ($p.Artist + '|||' + $p.Title + '|||' + [long]$tl.Position.TotalMilliseconds + '|||' + [long]$tl.EndTime.TotalMilliseconds + '|||' + ($pb.PlaybackStatus.ToString() -eq 'Playing') + '|||' + $pb.Controls.IsPreviousEnabled + '|||' + $pb.Controls.IsPlayPauseToggleEnabled + '|||' + $pb.Controls.IsNextEnabled + '|||' + $s.SourceAppUserModelId)\r\n" +
                    "    }\r\n" +
                    "  }\r\n" +
                    "} catch {}\r\n";
    private static final String CTRL_SCRIPT =
            "param([string]$action,[string]$sessionId)\r\n" +
                    "[void][System.Reflection.Assembly]::LoadFile('C:\\Windows\\Microsoft.NET\\Framework64\\v4.0.30319\\System.Runtime.WindowsRuntime.dll')\r\n" +
                    "$null = [Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager,Windows.Media.Control,ContentType=WindowsRuntime]\r\n" +
                    "$g = ([System.WindowsRuntimeSystemExtensions].GetMethods() | Where-Object { $_.Name -eq 'AsTask' -and $_.GetParameters().Count -eq 1 -and $_.GetParameters()[0].ParameterType.Name -like 'IAsyncOperation*' })[0]\r\n" +
                    "function Aw($op,$t){$m=$g.MakeGenericMethod($t);$task=$m.Invoke($null,@($op));$task.GetAwaiter().GetResult()}\r\n" +
                    "try {\r\n" +
                    "  $mgr = Aw([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager]::RequestAsync()) ([Windows.Media.Control.GlobalSystemMediaTransportControlsSessionManager])\r\n" +
                    "  $s = $mgr.GetSessions() | Where-Object { $_.SourceAppUserModelId -eq $sessionId } | Select-Object -First 1\r\n" +
                    "  if ($s) {\r\n" +
                    "    switch ($action) {\r\n" +
                    "      'next'   { Aw($s.TrySkipNextAsync()) ([bool]) | Out-Null }\r\n" +
                    "      'prev'   { Aw($s.TrySkipPreviousAsync()) ([bool]) | Out-Null }\r\n" +
                    "      'toggle' { Aw($s.TryTogglePlayPauseAsync()) ([bool]) | Out-Null }\r\n" +
                    "    }\r\n" +
                    "  }\r\n" +
                    "} catch {}\r\n";
    private static SpotifyHUD INSTANCE;
    private final Setting<Double> scale = new Setting<>("Scale", 1.0, 0.60, 2.00);
    private final Setting<Integer> positionX = new Setting<>("X", -1, -2000, 4000);
    private final Setting<Integer> positionY = new Setting<>("Y", -1, -2000, 4000);
    private final Setting<Boolean> animations = new Setting<>("Animations", true);
    private final Setting<Integer> visualizerIntensity = new Setting<>("Visualizer Intensity", 70, 0, 100);
    private final ModeSetting preset = new ModeSetting("Preset", "Normal", "Compact", "Normal", "Wide");
    private final ModeSetting waveStyle = new ModeSetting("Wave", "Flow", "Flow", "Bars", "Clean");
    private final Setting<Boolean> showProgress = new Setting<>("Progress", true);
    private final Setting<Boolean> showAlbumArt = new Setting<>("Album Art", true);
    private final Setting<Boolean> smoothAnimations = new Setting<>("Smooth", true);
    private final AtomicBoolean polling = new AtomicBoolean(false);
    private final AtomicInteger fastPollCount = new AtomicInteger(0);
    private volatile String title = "";
    private volatile String artist = "";
    private volatile boolean isPlaying = false;
    private volatile long anchorPosMs = 0;
    private volatile long anchorTimeMs = 0;
    private volatile long durMs = 0;
    private ScheduledExecutorService scheduler;
    private ExecutorService actionExec;
    private File pollScriptFile;
    private File ctrlScriptFile;
    private File artFile;
    private NativeImageBackedTexture artTex = null;
    private volatile long artLastModified = 0L;
    private volatile boolean hasArt = false;
    private float fade = 0f;
    private long lastNanos = 0L;
    private float scrollX = 0f;
    private long scrollNanos = 0L;
    private boolean dragging = false;
    private int dragOffX = 0;
    private int dragOffY = 0;
    private int liveX = Integer.MIN_VALUE;
    private int liveY = Integer.MIN_VALUE;
    private volatile boolean hasPolledOnce = false;
    private volatile long trackChangedNanos = 0L;
    private volatile long playbackChangedNanos = 0L;
    private float smoothProgress = 0f;
    private static boolean albumFeed;
    private volatile boolean canPrevious, canToggle, canNext;
    private volatile String sessionId = "";
    private volatile int feedGeneration;
    private final AtomicBoolean actionBusy = new AtomicBoolean();
    private int controlsX, controlsY, controlsW, controlsH;
    private long controlsDrawnAt;

    public SpotifyHUD() {
        super("SpotifyHUD", Category.MISC);
        setDescription("Shows currently playing media with real-time controls.");
        addSetting(scale);
        addSetting(positionX);
        addSetting(positionY);
        addSetting(animations);
        addSetting(visualizerIntensity);
        addSetting(preset);
        addSetting(waveStyle);
        addSetting(showProgress);
        addSetting(showAlbumArt);
        addSetting(smoothAnimations);
        INSTANCE = this;
    }

    public record MediaState(String title, String artist, long position, long duration, boolean playing, boolean previous, boolean toggle, boolean next, boolean busy) {}

    public static SpotifyHUD getInstance() {
        return INSTANCE;
    }

    public static boolean controlsAvailable() {
        return INSTANCE != null && INSTANCE.scheduler != null && !INSTANCE.scheduler.isShutdown()
                && !INSTANCE.sessionId.isEmpty();
    }

    public static MediaState mediaState() {
        SpotifyHUD hud = INSTANCE;
        if (hud == null) return new MediaState("", "", 0, 0, false, false, false, false, false);
        return new MediaState(hud.title, hud.artist, hud.currentPositionMs(), hud.durMs, hud.isPlaying,
                hud.canPrevious, hud.canToggle, hud.canNext, hud.actionBusy.get());
    }

    public static void ensureMediaFeed() {
        albumFeed = true;
        if (INSTANCE != null) INSTANCE.startBackground();
    }
    public static void releaseMediaFeed() {
        albumFeed = false;
        if (INSTANCE != null && !INSTANCE.isEnabled()) INSTANCE.stopBackground();
    }

    public static boolean overControls(double mx, double my) {
        SpotifyHUD hud = INSTANCE;
        return hud != null && hud.isEnabled() && controlsAvailable()
                && System.nanoTime() - hud.controlsDrawnAt < 250_000_000L
                && mx >= hud.controlsX && mx < hud.controlsX + hud.controlsW
                && my >= hud.controlsY && my < hud.controlsY + hud.controlsH;
    }

    public static boolean drawAlbumArt(DrawContext context, int x, int y, int size, int radius) {
        SpotifyHUD hud = INSTANCE;
        if (hud == null) return false;
        hud.tryLoadArt();
        if (!hud.hasArt || hud.title.isEmpty()) return false;
        RenderUtil.drawTexture(context, x, y, size, ART_ID, 0xFFFFFFFF, radius, false);
        return true;
    }

    private static long parseLong(String s) {
        try {
            return Long.parseLong(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public static void runAction(String action) {
        SpotifyHUD hud = INSTANCE;
        if (hud == null || !controlsAvailable() || hud.actionExec == null || hud.actionExec.isShutdown()) return;
        boolean supported = switch (action) {
            case "prev" -> hud.canPrevious;
            case "toggle" -> hud.canToggle;
            case "next" -> hud.canNext;
            default -> false;
        };
        if (!supported || !hud.actionBusy.compareAndSet(false, true)) return;
        String session = hud.sessionId;
        try {
            hud.actionExec.submit(() -> {
                Process process = null;
                try {
                    process = new ProcessBuilder("powershell.exe", "-NoProfile", "-NonInteractive",
                            "-WindowStyle", "Hidden", "-ExecutionPolicy", "Bypass", "-File",
                            hud.ctrlScriptFile.getAbsolutePath(), "-action", action, "-sessionId", session)
                            .redirectOutput(ProcessBuilder.Redirect.DISCARD).redirectError(ProcessBuilder.Redirect.DISCARD).start();
                    if (!process.waitFor(5, TimeUnit.SECONDS)) process.destroyForcibly();
                    if (hud.scheduler != null && !hud.scheduler.isShutdown()) hud.scheduler.submit(hud::poll);
                } catch (Exception ignored) {
                    if (process != null && process.isAlive()) process.destroyForcibly();
                } finally { hud.actionBusy.set(false); }
            });
        } catch (RejectedExecutionException ignored) { hud.actionBusy.set(false); }
    }

    public static boolean handleClick(double mx, double my) {
        if (!overControls(mx, my)) return false;
        return com.zenya.utils.media.MediaControls.click(mx, my, INSTANCE.controlsX, INSTANCE.controlsY,
                INSTANCE.controlsW, INSTANCE.controlsH, mediaState());
    }

    public static void render(DrawContext ctx, float tickDelta) {
        if (INSTANCE == null || !INSTANCE.isEnabled()) return;
        INSTANCE.renderCardV2(ctx);
    }

    private static boolean isEditingScreen() {
        if (mc == null) return false;
        return mc.currentScreen instanceof net.minecraft.client.gui.screen.ChatScreen
                || mc.currentScreen instanceof net.minecraft.client.gui.screen.ingame.InventoryScreen
                || mc.currentScreen instanceof com.zenya.gui.ClickGUI;
    }

    private static String fmt(long sec) {
        return String.format("%d:%02d", sec / 60, sec % 60);
    }

    private static int clampA(int a) {
        return Math.max(0, Math.min(255, a));
    }

    private float sc() {
        return Hud.getElementScale(Hud.HudElement.SPOTIFY_HUD);
    }

    private int s(int base) {
        return Math.round(base * sc());
    }

    private int cardW() {
        int width = preset.is("Compact") ? 218 : preset.is("Wide") ? 292 : BASE_W;
        return Math.round(width * sc());
    }

    private int cardH() {
        int height = preset.is("Compact") ? 102 : 110;
        return Math.round(height * sc());
    }

    private int artSize() {
        return s(preset.is("Compact") ? 50 : BASE_ART);
    }

    private int posX() {
        return Hud.getElementPos(Hud.HudElement.SPOTIFY_HUD)[0];
    }

    private int posY() {
        return Hud.getElementPos(Hud.HudElement.SPOTIFY_HUD)[1];
    }

    @Override
    public void onEnable() {
        startBackground();
    }

    @Override
    public void onTick() {
        if (scheduler == null || scheduler.isShutdown()) startBackground();
    }

    private synchronized void startBackground() {
        if (scheduler != null && !scheduler.isShutdown()) return;
        feedGeneration++;
        fade = 0f;
        scrollX = 0f;
        lastNanos = 0L;
        scrollNanos = 0L;
        smoothProgress = 0f;
        hasPolledOnce = false;
        fastPollCount.set(0);
        writeScripts();
        artFile = new File(System.getenv("TEMP"), "zenya_spotify_art.png");

        Thread init = new Thread(this::poll, "zenya-spotify-init");
        init.setDaemon(true);
        init.start();

        scheduler = Executors.newSingleThreadScheduledExecutor(r -> {
            Thread t = new Thread(r, "zenya-spotify");
            t.setDaemon(true);
            return t;
        });
        actionExec = Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r, "zenya-spotify-ctrl");
            t.setDaemon(true);
            return t;
        });

        scheduler.scheduleAtFixedRate(() -> {
            int c = fastPollCount.getAndIncrement();
            if (c >= 10) return;
            poll();
            if (!title.isEmpty()) fastPollCount.set(Integer.MAX_VALUE);
        }, 800, 800, TimeUnit.MILLISECONDS);

        // Keep track/seek state close to Spotify. Lyric timing between polls is
        // extrapolated locally, so this mainly removes title-change latency.
        scheduler.scheduleAtFixedRate(this::poll, 750, 750, TimeUnit.MILLISECONDS);
    }

    @Override
    public void onDisable() {
        if (!albumFeed) stopBackground();
    }

    private void stopBackground() {
        feedGeneration++;
        if (scheduler != null) scheduler.shutdownNow();
        if (actionExec != null) actionExec.shutdownNow();
        title = "";
        artist = "";
        isPlaying = false;
        anchorPosMs = 0;
        anchorTimeMs = 0;
        durMs = 0;
        sessionId = ""; canPrevious = canToggle = canNext = false;
        fade = 0f;
        scrollX = 0f;
        hasArt = false;
        if (artTex != null) {
            try {
                mc.getTextureManager().destroyTexture(ART_ID);
            } catch (Exception ignored) {
            }
            artTex = null;
        }
    }

    private void writeScripts() {
        try {
            pollScriptFile = File.createTempFile("zenya_smtc_poll_", ".ps1");
            pollScriptFile.deleteOnExit();
            try (Writer w = new FileWriter(pollScriptFile, StandardCharsets.UTF_8)) {
                w.write(POLL_SCRIPT);
            }
            ctrlScriptFile = File.createTempFile("zenya_smtc_ctrl_", ".ps1");
            ctrlScriptFile.deleteOnExit();
            try (Writer w = new FileWriter(ctrlScriptFile, StandardCharsets.UTF_8)) {
                w.write(CTRL_SCRIPT);
            }
        } catch (Exception e) {
            pollScriptFile = null;
            ctrlScriptFile = null;
        }
    }

    private void poll() {
        if (pollScriptFile == null || !pollScriptFile.exists()) writeScripts();
        if (pollScriptFile == null) {
            hasPolledOnce = true;
            return;
        }
        if (!polling.compareAndSet(false, true)) return;
        int generation = feedGeneration;
        Process proc = null;
        try {
            long beforeMs = System.currentTimeMillis();
            proc = new ProcessBuilder(
                    "powershell.exe", "-NoProfile", "-NonInteractive", "-WindowStyle", "Hidden",
                    "-ExecutionPolicy", "Bypass",
                    "-File", pollScriptFile.getAbsolutePath()
            ).redirectErrorStream(true).start();

            if (!proc.waitFor(8, TimeUnit.SECONDS)) { proc.destroyForcibly(); return; }
            if (generation != feedGeneration) return;
            String line = null;
            try (BufferedReader br = new BufferedReader(
                    new InputStreamReader(proc.getInputStream(), StandardCharsets.UTF_8))) {
                String l;
                while ((l = br.readLine()) != null) {
                    l = l.trim();
                    if (l.contains("|||")) {
                        line = l;
                        break;
                    }
                }
            }

            long afterMs = System.currentTimeMillis();
            long effectiveMs = (beforeMs + afterMs) / 2;

            if (line == null) {
                title = ""; artist = ""; sessionId = ""; isPlaying = false;
                canPrevious = canToggle = canNext = false;
                anchorPosMs = durMs = 0; hasArt = false;
            }
            if (line != null) {
                String[] p = line.split("\\|\\|\\|", -1);
                if (p.length >= 2 && !p[1].trim().isEmpty()) {
                    String newTitle = p[1].trim();
                    String newArtist = p[0].trim();
                    long newPosMs = p.length > 2 ? parseLong(p[2]) : 0;
                    long newDurMs = p.length > 3 ? parseLong(p[3]) : 0;
                    boolean playing = p.length > 4 && p[4].trim().equalsIgnoreCase("True");

                    canPrevious = p.length > 5 && Boolean.parseBoolean(p[5]);
                    canToggle = p.length > 6 && Boolean.parseBoolean(p[6]);
                    canNext = p.length > 7 && Boolean.parseBoolean(p[7]);
                    sessionId = p.length > 8 ? p[8].trim() : "";
                    boolean trackChanged = !newTitle.equals(title) || !newArtist.equals(artist);
                    boolean stateChanged = playing != isPlaying;
                    long predicted = isPlaying
                            ? anchorPosMs + Math.max(0, effectiveMs - anchorTimeMs)
                            : anchorPosMs;
                    boolean bigJump = Math.abs(newPosMs - predicted) > 4000;

                    if (trackChanged) {
                        scrollX = 0f;
                        trackChangedNanos = System.nanoTime();
                    }
                    if (stateChanged) playbackChangedNanos = System.nanoTime();
                    title = newTitle;
                    artist = newArtist;
                    durMs = newDurMs;
                    isPlaying = playing;

                    if (trackChanged || stateChanged || bigJump || anchorTimeMs == 0) {
                        anchorPosMs = newPosMs;
                        anchorTimeMs = effectiveMs;
                    }
                }
            }
        } catch (Exception ignored) {
        } finally {
            if (proc != null && proc.isAlive()) proc.destroyForcibly();
            hasPolledOnce = true;
            polling.set(false);
        }
    }

    private void tryLoadArt() {
        if (artFile == null || !artFile.exists()) { hasArt = false; return; }
        long mod = artFile.lastModified();
        long size = artFile.length();
        if (size < 200) return;
        if (mod == artLastModified && artTex != null) return;
        try {
            byte[] bytes = java.nio.file.Files.readAllBytes(artFile.toPath());
            try (InputStream in = new ByteArrayInputStream(bytes)) {
                NativeImage img = NativeImage.read(in);
                if (artTex != null) {
                    try {
                        mc.getTextureManager().destroyTexture(ART_ID);
                    } catch (Exception ignored) {
                    }
                }
                artTex = new NativeImageBackedTexture(() -> "spotify_art", img);
                mc.getTextureManager().registerTexture(ART_ID, artTex);
                artLastModified = mod;
                hasArt = true;
            }
        } catch (Exception ignored) {
        }
    }

    private int[] computeLayout(int by, int cardH) {
        int barH = Math.max(2, s(BAR_H_B));
        int contentH = ROW_H + s(GAP_TITLE) + ROW_H + s(GAP_ART) + barH + s(GAP_BAR) + ROW_H + s(GAP_TIME) + ROW_H;
        int top = by + (cardH - contentH) / 2;
        return new int[]{top, top + ROW_H + s(GAP_TITLE), top + ROW_H + s(GAP_TITLE) + ROW_H + s(GAP_ART),
                top + ROW_H + s(GAP_TITLE) + ROW_H + s(GAP_ART) + barH + s(GAP_BAR),
                top + ROW_H + s(GAP_TITLE) + ROW_H + s(GAP_ART) + barH + s(GAP_BAR) + ROW_H + s(GAP_TIME)};
    }

    /** Frost's second-generation media card: compact hierarchy and fluid motion. */
    private void renderCardV2(DrawContext ctx) {
        if (mc == null || mc.player == null) return;
        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0.016f : Math.min(0.1f, (now - lastNanos) / 1_000_000_000f);
        lastNanos = now;
        float response = smoothAnimations.getValue() ? 1f - (float) Math.exp(-10.5f * dt) : 1f;
        fade += (1f - fade) * response;
        float appear = fade * fade * (3f - 2f * fade);
        if (appear < 0.01f) return;
        tryLoadArt();

        int cw = cardW(), ch = cardH();
        int bx = posX() + Math.round((1f - appear) * s(34));
        int by = posY() + Math.round((1f - appear) * s(8));
        int radius = s(12);
        boolean editing = isEditingScreen();
        var tr = mc.textRenderer;
        Color theme = ZenyaPlus.getAccentColor();
        int accent = Hud.animatedThemeColor(theme.getRGB(), bx + cw * .5f, by + ch * .5f) & 0xFFFFFF;
        float motion = animations.getValue() ? visualizerIntensity.getValue() / 100f : 0f;
        float trackPulse = pulseSince(now, trackChangedNanos, 0.85f);
        float statePulse = pulseSince(now, playbackChangedNanos, 0.50f);
        float beat = isPlaying ? 0.5f + 0.5f * (float) Math.sin(now / 1_000_000_000.0 * 3.4) : 0f;

        int bg = (clampA(Math.round(226 * appear)) << 24) | 0x09111B;
        int inner = (clampA(Math.round(105 * appear)) << 24) | 0x172334;
        int border = (clampA(Math.round((105 + 35 * beat * motion) * appear)) << 24) | accent;
        int white = (clampA(Math.round(255 * appear)) << 24) | 0xFFFFFF;
        int muted = (clampA(Math.round(185 * appear)) << 24) | 0x92A1B3;

        int haloA = clampA(Math.round((12 + 24 * beat + 35 * trackPulse) * appear * motion));
        if (haloA > 0) RenderUtil.drawOutline(ctx, bx - s(3), by - s(3), cw + s(6), ch + s(6),
                radius + s(3), Math.max(1f, s(2)), (haloA << 24) | accent, false);
        RenderUtil.drawRoundedRect(ctx, bx, by, cw, ch, radius, bg, false);
        if (animations.getValue() && isPlaying) {
            float sweep = 0.5f + 0.5f * (float) Math.sin(now / 1_000_000_000.0 * 1.7);
            int sweepW = Math.max(s(28), Math.round(cw * 0.24f));
            int sweepX = bx + Math.round((cw - sweepW) * sweep);
            RenderUtil.drawRoundedRect(ctx, sweepX, by + s(2), sweepW, s(2), s(1),
                    (clampA(Math.round(75 * appear)) << 24) | accent, false);
        }
        // One uninterrupted rounded surface; the old bright edge/separator is removed.

        if (editing) {
            Hud.handleExternalElement(Hud.HudElement.SPOTIFY_HUD, bx, by, cw, ch);
            RenderUtil.drawOutline(ctx, bx - 2, by - 2, cw + 4, ch + 4, radius + 2, 1f,
                    (clampA(Math.round(180 * appear)) << 24) | accent, false);
        }

        int artBase = artSize();
        int artX = bx + s(BASE_PAD_X), artY = by + (ch - artBase) / 2;
        float artScale = 1f + motion * (0.018f * beat + 0.055f * trackPulse);
        int artDraw = Math.round(artBase * artScale), artOff = (artDraw - artBase) / 2;
        if (showAlbumArt.getValue()) {
            RenderUtil.drawRoundedRect(ctx, artX - s(2), artY - s(2), artBase + s(4), artBase + s(4),
                    s(10), inner, false);
            if (hasArt) {
                RenderUtil.drawTexture(ctx, artX - artOff, artY - artOff, artDraw, ART_ID, white, s(9), false);
            } else {
                RenderUtil.drawRoundedRect(ctx, artX, artY, artBase, artBase, s(8), inner, false);
                ZenyaFont.drawCentered(ctx, tr, "♫", artX + artBase / 2,
                        artY + (artBase - 9) / 2, (clampA(Math.round(220 * appear)) << 24) | accent, false);
            }
            RenderUtil.drawOutline(ctx, artX - s(1), artY - s(1), artBase + s(2), artBase + s(2),
                    s(9), 0.8f, border, false);
        }

        int contentX = showAlbumArt.getValue() ? artX + artBase + s(11) : bx + s(12);
        int contentRight = bx + cw - s(10);
        int contentW = Math.max(30, contentRight - contentX);
        int textLift = Math.round(trackPulse * s(4));
        String song = !hasPolledOnce ? "Connecting…" : title.isEmpty() ? "Nothing playing" : title;
        String subtitle = artist.isEmpty() ? (title.isEmpty() ? "Start Spotify to connect" : "Unknown artist") : artist;
        drawScrollingTitle(ctx, tr, song, contentX, by + s(13) - textLift, contentW, white, dt);
        ZenyaFont.drawDetail(ctx, tr, trimHudText(tr, subtitle, contentW), contentX,
                by + s(27) - textLift, muted);

        long position = currentPositionMs();
        float targetProgress = durMs <= 0 ? 0f : Math.min(1f, position / (float) durMs);
        float progressResponse = smoothAnimations.getValue() ? 1f - (float) Math.exp(-13f * dt) : 1f;
        smoothProgress += (targetProgress - smoothProgress) * progressResponse;
        if (showProgress.getValue()) {
            int barY = by + s(preset.is("Compact") ? 45 : 49);
            drawReferenceWave(ctx, contentX, barY, contentW, accent, appear, motion, now, smoothProgress);
            String elapsed = fmt(position / 1000L), total = durMs > 0 ? fmt(durMs / 1000L) : "--:--";
            int timeY = barY + s(7);
            ZenyaFont.drawDetail(ctx, tr, elapsed, contentX, timeY, muted);
            ZenyaFont.drawDetail(ctx, tr, total,
                    contentRight - ZenyaFont.detailWidth(tr, total), timeY, muted);
        } else if (isPlaying && motion > 0f) {
            drawVisualizer(ctx, contentRight - s(27), by + s(42), accent, appear, motion, now);
        }

        controlsX = contentX; controlsY = by + ch - s(29);
        controlsW = contentW; controlsH = Math.max(15, s(21));
        double mx = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
        double my = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
        com.zenya.utils.media.MediaControls.draw(ctx, controlsX, controlsY, controlsW, controlsH,
                mediaState(), accent, appear, editing ? mx : -1, editing ? my : -1);
        controlsDrawnAt = System.nanoTime();
    }

    private long currentPositionMs() {
        if (!isPlaying || anchorTimeMs <= 0) return Math.max(0, anchorPosMs);
        long value = anchorPosMs + Math.max(0, System.currentTimeMillis() - anchorTimeMs);
        return durMs > 0 ? Math.min(durMs, value) : value;
    }

    private void drawScrollingTitle(DrawContext ctx, net.minecraft.client.font.TextRenderer tr, String text,
                                    int x, int y, int width, int color, float dt) {
        int textWidth = ZenyaFont.emphasisWidth(tr, text);
        if (textWidth <= width) {
            scrollX = 0f;
            ZenyaFont.drawEmphasis(ctx, tr, text, x, y, color, false);
            return;
        }
        scrollX += SCROLL_PX_S * dt;
        if (scrollX > textWidth + SCROLL_GAP) scrollX = 0f;
        int offset = Math.round(scrollX);
        ctx.enableScissor(x, y - 1, x + width, y + 10);
        ZenyaFont.drawEmphasis(ctx, tr, text, x - offset, y, color, false);
        ZenyaFont.drawEmphasis(ctx, tr, text, x - offset + textWidth + SCROLL_GAP, y, color, false);
        ctx.disableScissor();
    }

    private static String trimHudText(net.minecraft.client.font.TextRenderer tr, String text, int maxWidth) {
        if (text == null) return "";
        if (ZenyaFont.detailWidth(tr, text) <= maxWidth) return text;
        String value = text;
        while (!value.isEmpty() && ZenyaFont.detailWidth(tr, value + "…") > maxWidth)
            value = value.substring(0, value.offsetByCodePoints(value.length(), -1));
        return value + "…";
    }

    private void renderCard(DrawContext ctx) {
        if (mc == null || mc.player == null) return;

        long now = System.nanoTime();
        float dt = lastNanos == 0L ? 0.016f : Math.min(0.1f, (now - lastNanos) / 1_000_000_000f);
        lastNanos = now;
        fade += (1f - fade) * (1f - (float) Math.exp(-12f * dt));
        float a = fade;
        if (a < 0.01f) return;

        tryLoadArt();

        int cw = cardW();
        int ch = cardH();
        int artSize = s(BASE_ART);
        int padX = s(BASE_PAD_X);
        int bx = posX() + Math.round((1f - a) * (cw + s(20)));
        int by = posY();
        var tr = mc.textRenderer;
        boolean editing = isEditingScreen();

        Color accentC = ZenyaPlus.getAccentColor();
        int accent = Hud.animatedThemeColor(accentC.getRGB(), bx + cw * .5f, by + ch * .5f) & 0xFFFFFF;

        int ia = clampA((int) (230 * a));
        int cBg = (ia << 24) | 0x0A111B;
        int cBorder = (clampA((int) (145 * a)) << 24) | 0x2A3A4E;
        int cArtBg = (clampA((int) (220 * a)) << 24) | 0x162231;
        int cTitle = (clampA((int) (255 * a)) << 24) | 0xFFFFFF;
        int cArtist = (clampA((int) (200 * a)) << 24) | 0x8090A0;
        int cBarBg = (clampA((int) (200 * a)) << 24) | 0x1A2030;
        int cTime = (clampA((int) (170 * a)) << 24) | 0x506070;
        int cBtn = (clampA((int) (210 * a)) << 24) | 0xCCCCCC;
        int cNote = (clampA((int) (150 * a)) << 24) | accent;
        int cFill = (clampA((int) (205 * a)) << 24) | accent;
        int radius = s(9);

        float motion = animations.getValue() ? visualizerIntensity.getValue() / 100f : 0f;
        float trackPulse = pulseSince(now, trackChangedNanos, 0.72f);
        float playbackPulse = pulseSince(now, playbackChangedNanos, 0.42f);
        float breathe = isPlaying && motion > 0f
                ? 0.5f + 0.5f * (float) Math.sin(now / 1_000_000_000.0 * 3.2) : 0f;
        int glowAlpha = clampA(Math.round(a * motion * (12 + 30 * trackPulse + 12 * breathe)));
        if (glowAlpha > 0) {
            int glow = (glowAlpha << 24) | accent;
            RenderUtil.drawOutline(ctx, bx - s(2), by - s(2), cw + s(4), ch + s(4),
                    radius + s(2), Math.max(1f, s(2)), glow, false);
        }

        RenderUtil.drawRoundedRect(ctx, bx, by, cw, ch, radius, cBg, false);
        RenderUtil.drawOutline(ctx, bx - 1, by - 1, cw + 2, ch + 2, radius + 1, 1f, cBorder, false);
        if (editing) {
            handleDrag(bx, by, cw, ch);
            RenderUtil.drawOutline(ctx, bx - 2, by - 2, cw + 4, ch + 4, radius + 2, 1f, 0x884A9CFF, false);
        }
        int ax = bx + padX;
        int ay = by + (ch - artSize) / 2;

        if (hasArt) {
            float artPulse = 1f + motion * (0.018f * breathe + 0.045f * trackPulse);
            int animatedArt = Math.round(artSize * artPulse);
            int artOffset = (animatedArt - artSize) / 2;
            RenderUtil.drawRoundedRect(ctx, ax, ay, artSize, artSize, s(4), cArtBg, false);
            ctx.drawTexture(net.minecraft.client.gl.RenderPipelines.GUI_TEXTURED,
                    ART_ID, ax - artOffset, ay - artOffset, 0, 0,
                    animatedArt, animatedArt, animatedArt, animatedArt);
            RenderUtil.drawOutline(ctx, ax, ay, artSize, artSize, s(5), 1f, cBorder, false);
        } else {
            RenderUtil.drawRoundedRect(ctx, ax, ay, artSize, artSize, s(4), cArtBg, false);
            String noteChar = "\u266B";
            int nw = tr.getWidth(noteChar);
            ctx.drawText(tr, noteChar, ax + (artSize - nw) / 2, ay + (artSize - 9) / 2, cNote, false);
        }

        int tx = ax + artSize + padX;
        int maxTw = Math.max(20, bx + cw - s(BASE_PAD_X) - tx);
        int[] layout = computeLayout(by, ch);
        int titleY = layout[0], artistY = layout[1], barY = layout[2], timeY = layout[3], btnY = layout[4];
        int barH = Math.max(2, s(BAR_H_B));

        String song = !hasPolledOnce ? "Connecting to Spotify..." : (title.isEmpty() ? "Nothing playing" : title);
        if (!song.isEmpty()) {
            int songW = tr.getWidth(song);
            if (songW > maxTw) {
                long sNow = System.nanoTime();
                float sdt = scrollNanos == 0L ? 0f : Math.min(0.1f, (sNow - scrollNanos) / 1_000_000_000f);
                scrollNanos = sNow;
                scrollX += SCROLL_PX_S * sdt;
                if (scrollX > songW + SCROLL_GAP) scrollX = 0f;
                int off = (int) scrollX;
                ctx.enableScissor(tx, titleY - 1, tx + maxTw, titleY + 10);
                ctx.drawText(tr, song, tx - off, titleY, cTitle, false);
                ctx.drawText(tr, song, tx - off + songW + SCROLL_GAP, titleY, cTitle, false);
                ctx.disableScissor();
            } else {
                scrollX = 0f;
                ctx.drawText(tr, song, tx, titleY, cTitle, false);
            }
        }

        String sub = !artist.isEmpty() ? artist : (title.isEmpty() ? "Open Spotify or play a track" : "");
        if (!sub.isEmpty()) {
            ctx.drawText(tr, tr.trimToWidth(sub, maxTw), tx, artistY, cArtist, false);
        }

        RenderUtil.drawRoundedRect(ctx, tx, barY, maxTw, barH, barH / 2f, cBarBg, false);

        long nowMs = System.currentTimeMillis();
        long posMsNow;
        if (isPlaying && anchorTimeMs > 0) {
            long elapsed = Math.max(0, nowMs - anchorTimeMs);
            posMsNow = anchorPosMs + elapsed;
            if (durMs > 0) posMsNow = Math.min(durMs, posMsNow);
        } else {
            posMsNow = anchorPosMs;
        }

        if (durMs > 0 && posMsNow > 0) {
            float pct = Math.min(1f, (float) posMsNow / durMs);
            float response = 1f - (float) Math.exp(-14f * dt);
            smoothProgress += (pct - smoothProgress) * response;
            int fill = Math.max(barH, Math.round(maxTw * smoothProgress));
            RenderUtil.drawRoundedRect(ctx, tx, barY, fill, barH, barH / 2f, cFill, false);
            int dotR = Math.max(2, s(3) + Math.round(playbackPulse * motion * s(2)));
            fillCircle(ctx, tx + fill, barY + barH / 2, dotR, cFill);
        }

        if (isPlaying && motion > 0f) {
            drawVisualizer(ctx, bx + cw - s(31), by + s(8), accent, a, motion, now);
        }

        long pos = posMsNow / 1000;
        long dur = durMs / 1000;
        String tPos = fmt(pos);
        String tDur = dur > 0 ? fmt(dur) : "--:--";
        ctx.drawText(tr, tPos, tx, timeY, cTime, false);
        ctx.drawText(tr, tDur, tx + maxTw - tr.getWidth(tDur), timeY, cTime, false);

        String prev = "\u25C0\u25C0";
        String togg = isPlaying ? "\u2759\u2759" : "\u25B6";
        String next = "\u25B6\u25B6";
        int cx = bx + cw / 2;
        int gap = s(14);
        int togX = cx - tr.getWidth(togg) / 2;
        int prvX = togX - gap - tr.getWidth(prev);
        int nxtX = togX + tr.getWidth(togg) + gap;
        int controlY = btnY - s(3);
        RenderUtil.drawRoundedRect(ctx, prvX - s(5), controlY, tr.getWidth(prev) + s(10), ROW_H + s(6), s(6), cArtBg, false);
        RenderUtil.drawRoundedRect(ctx, togX - s(6), controlY, tr.getWidth(togg) + s(12), ROW_H + s(6), s(6),
                isPlaying ? (clampA((int) (62 * a)) << 24) | accent : cArtBg, false);
        RenderUtil.drawRoundedRect(ctx, nxtX - s(5), controlY, tr.getWidth(next) + s(10), ROW_H + s(6), s(6), cArtBg, false);
        ctx.drawText(tr, prev, prvX, btnY, cBtn, false);
        ctx.drawText(tr, togg, togX, btnY, cBtn, false);
        ctx.drawText(tr, next, nxtX, btnY, cBtn, false);
    }

    private void handleDrag(int x, int y, int w, int h) {
        if (mc == null || mc.mouse == null || mc.getWindow() == null) return;
        double mx = mc.mouse.getX() * (double) mc.getWindow().getScaledWidth() / (double) mc.getWindow().getWidth();
        double my = mc.mouse.getY() * (double) mc.getWindow().getScaledHeight() / (double) mc.getWindow().getHeight();
        boolean hovered = mx >= x && mx <= x + w && my >= y && my <= y + h;
        boolean down = org.lwjgl.glfw.GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), org.lwjgl.glfw.GLFW.GLFW_MOUSE_BUTTON_LEFT)
                == org.lwjgl.glfw.GLFW.GLFW_PRESS;

        if (down) {
            if (hovered && !dragging) {
                dragging = true;
                dragOffX = (int) mx - x;
                dragOffY = (int) my - y;
            }
            if (dragging) {
                liveX = (int) mx - dragOffX;
                liveY = (int) my - dragOffY;
            }
        } else if (dragging) {
            dragging = false;
            positionX.setValue(liveX);
            positionY.setValue(liveY);
            com.zenya.module.ModuleManager.INSTANCE.saveConfig();
        }
    }

    private static float pulseSince(long now, long eventNanos, float durationSeconds) {
        if (eventNanos <= 0L) return 0f;
        float progress = (now - eventNanos) / (durationSeconds * 1_000_000_000f);
        if (progress < 0f || progress >= 1f) return 0f;
        float fade = 1f - progress;
        return fade * fade * (3f - 2f * fade);
    }

    private void drawReferenceWave(DrawContext ctx, int x, int y, int width, int accent,
                                   float alpha, float motion, long now, float progress) {
        int trackAlpha = clampA(Math.round(75f * alpha));
        RenderUtil.drawRoundedRect(ctx, x, y, width, s(2), s(1),
                (trackAlpha << 24) | 0x8190A3, false);
        int filled = Math.max(0, Math.round(width * Math.max(0f, Math.min(1f, progress))));
        if (filled > 0) RenderUtil.drawRoundedRect(ctx, x, y, filled, s(2), s(1),
                (clampA(Math.round(235f * alpha)) << 24) | accent, false);
        if (waveStyle.is("Clean")) return;

        int bars = waveStyle.is("Bars") ? 18 : 28;
        double phase = now / 1_000_000_000.0 * 3.6;
        float step = width / (float) Math.max(1, bars - 1);
        for (int i = 0; i < bars; i++) {
            float normalized = i / (float) Math.max(1, bars - 1);
            float edge = 0.55f + 0.45f * (1f - Math.abs(normalized - .5f) * 2f);
            float wave = isPlaying ? (float) ((Math.sin(phase + i * .72) + 1.0) * .5) : .12f;
            float h = s(2) + wave * s(waveStyle.is("Bars") ? 7 : 10) * motion * edge;
            float bx = x + i * step;
            int barAlpha = clampA(Math.round((105f + wave * 120f) * alpha * edge));
            RenderUtil.drawRoundedRect(ctx, bx - s(1), y + s(1) - h * .5f,
                    Math.max(1, s(2)), h, Math.max(.5f, s(1)), (barAlpha << 24) | accent, false);
        }
    }

    /** Lightweight playback-reactive bars; no audio capture or FFT is needed. */
    private void drawVisualizer(DrawContext ctx, int x, int y, int accent, float alpha,
                                float intensity, long now) {
        double time = now / 1_000_000_000.0;
        int barWidth = Math.max(1, s(2));
        int gap = Math.max(1, s(2));
        int maxHeight = Math.max(3, s(11));
        for (int i = 0; i < 5; i++) {
            float wave = 0.5f + 0.5f * (float) Math.sin(time * (4.1 + i * 0.34) + i * 1.37);
            float secondary = 0.5f + 0.5f * (float) Math.sin(time * 2.3 + i * 2.11);
            int height = Math.max(s(2), Math.round(maxHeight * intensity * (0.28f + wave * 0.52f + secondary * 0.20f)));
            int color = (clampA(Math.round(185 * alpha * intensity)) << 24) | accent;
            RenderUtil.drawRoundedRect(ctx, x + i * (barWidth + gap), y + maxHeight - height,
                    barWidth, height, barWidth / 2f, color, false);
        }
    }

    private void fillCircle(DrawContext ctx, int cx, int cy, int r, int color) {
        for (int row = 0; row < r * 2; row++) {
            float dy = r - row - 0.5f;
            float xw = (float) Math.sqrt(Math.max(0.0, (double) r * r - (double) dy * dy));
            int xi = (int) xw;
            if (xi > 0) ctx.fill(cx - xi, cy - r + row, cx + xi, cy - r + row + 1, color);
        }
    }
}
