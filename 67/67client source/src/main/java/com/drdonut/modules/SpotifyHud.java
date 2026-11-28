package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.system.MemoryStack;

public class SpotifyHud extends HudComponent {

    public static final float widgetWidth;

    public static final float baseHeight;

    private static final float artworkSize;

    private static final float metadataOffset;

    private static final float controlButtonSize;

    private static final float volumeSliderX;

    private static final float volumeRightInset;

    private static final float volumeRowY;

    private final Spotify spotifyModule;

    private final SpotifyBridge spotifyBridge;

    private final ThemeManager themeManager;

    private static final long demoStartTimeNanos;

    public SpotifyHud(Spotify spotify, SpotifyBridge bridge, ThemeManager themes) {
        super("spotify", 0.5F, 0.965F, spotify::isEnabled);
        this.spotifyModule = spotify;
        this.spotifyBridge = bridge;
        this.themeManager = themes;
    }

    private boolean demo() {
        return this.spotifyModule.source.is("Demo");
    }

    private SpotifyPlaybackState state() {
        if (this.demo()) {
            long demoPositionMs = (System.nanoTime() - demoStartTimeNanos) / 1000000L % 227000L;
            return new SpotifyPlaybackState(true, "Neon Nights", "67 Sound", demoPositionMs, 227000L, true, true, 0, 70, System.nanoTime());
        } else {
            return this.spotifyBridge.state();
        }
    }

    private boolean showVolume() {
        return this.spotifyModule.volume.get() && this.state().active();
    }

    @Override
    public float measureWidth(NanoVGRenderer nanoVGRenderer) {
        return 252.0F;
    }

    @Override
    public float measureHeight(NanoVGRenderer nanoVGRenderer) {
        return this.showVolume() ? 92.0F : 74.0F;
    }

    @Override
    public void render(NanoVGRenderer nanoVGRenderer, float mouseX, float mouseY, float hudWidth, float hudHeight) {
        SpotifyPlaybackState playback = this.state();
        ClientTheme clientTheme = this.themeManager.current();
        if (playback.active() || !this.spotifyModule.hideWhenIdle.get()) {
            nanoVGRenderer.glow(mouseX, mouseY, hudWidth, hudHeight, 13.0F, 8.0F, ArgbColorMath.withAlpha(-16777216, 0.3F));
            nanoVGRenderer.rectGradient(mouseX, mouseY, hudWidth, hudHeight, 13.0F, ArgbColorMath.withAlpha(-15264995, 0.92F), ArgbColorMath.withAlpha(-15856878, 0.92F), true);
            float artX = mouseX + 10.0F;
            float artY = mouseY + 10.0F;
            int artImage = this.demo() ? -1 : NanoVGImageManager.fromFile(this.spotifyBridge.artPath(), playback.artVersion());
            if (!this.demo() && artImage > 0) {
                this.drawRoundedImage(nanoVGRenderer, artImage, artX, artY, 54.0F, 8.0F);
            } else {
                this.drawVinyl(nanoVGRenderer, clientTheme, artX, artY, 54.0F);
            }
            if (!playback.active()) {
                nanoVGRenderer.text("Nothing playing", mouseX + 76.0F, mouseY + hudHeight / 2.0F, 13.5F, clientTheme.textMuted());
            } else {
                float textRight = this.spotifyModule.controls.get() ? mouseX + hudWidth - 84.0F : mouseX + hudWidth - 12.0F;
                nanoVGRenderer.textTruncated(playback.title(), mouseX + 76.0F, mouseY + 20.0F, 14.0F, clientTheme.textPrimary(), textRight - (mouseX + 76.0F) - 6.0F);
                nanoVGRenderer.textTruncated(playback.artist(), mouseX + 76.0F, mouseY + 38.0F, 11.5F, clientTheme.textMuted(), textRight - (mouseX + 76.0F) - 6.0F);
                if (this.spotifyModule.controls.get()) {
                    float controlY = mouseY + 22.0F;
                    int mutedControlColor = clientTheme.textMuted();
                    this.drawPrev(nanoVGRenderer, mouseX + hudWidth - 76.0F, controlY, mutedControlColor);
                    this.drawPlayPause(nanoVGRenderer, mouseX + hudWidth - 52.0F, controlY, clientTheme.accentBright(), playback.playing());
                    this.drawNext(nanoVGRenderer, mouseX + hudWidth - 28.0F, controlY, mutedControlColor);
                }
                float progressX = mouseX + 76.0F;
                float progressWidth = hudWidth - 76.0F - 12.0F;
                float progressY = mouseY + 58.0F;
                float progress = playback.durMs() > 0L ? Math.clamp((float) playback.livePosMs() / (float) playback.durMs(), 0.0F, 1.0F) : 0.0F;
                nanoVGRenderer.text(time(playback.livePosMs()), progressX, mouseY + 49.0F, 9.5F, clientTheme.textDisabled());
                String durationText = time(playback.durMs());
                nanoVGRenderer.text(durationText, progressX + progressWidth - nanoVGRenderer.textWidth(durationText, 9.5F), mouseY + 49.0F, 9.5F, clientTheme.textDisabled());
                nanoVGRenderer.rect(progressX, progressY, progressWidth, 4.0F, 2.0F, ArgbColorMath.withAlpha(-16777216, 0.5F));
                nanoVGRenderer.rectGradient(progressX, progressY, Math.max(4.0F, progressWidth * progress), 4.0F, 2.0F, clientTheme.accent(), clientTheme.accentBright(), false);
                nanoVGRenderer.circle(progressX + progressWidth * progress, progressY + 2.0F, 4.0F, -1);
                if (this.spotifyModule.volume.get()) {
                    int volumePercent = playback.volume();
                    float volumeFraction = Math.clamp((volumePercent < 0 ? 0 : volumePercent) / 100.0F, 0.0F, 1.0F);
                    float volumeX = mouseX + 36.0F;
                    float volumeWidth = hudWidth - 36.0F - 46.0F;
                    float volumeY = mouseY + 80.0F - 2.0F;
                    this.drawSpeaker(nanoVGRenderer, mouseX + 18.0F, mouseY + 80.0F, clientTheme.textMuted(), volumePercent == 0);
                    nanoVGRenderer.rect(volumeX, volumeY, volumeWidth, 4.0F, 2.0F, ArgbColorMath.withAlpha(-16777216, 0.5F));
                    nanoVGRenderer.rectGradient(volumeX, volumeY, Math.max(4.0F, volumeWidth * volumeFraction), 4.0F, 2.0F, clientTheme.accent(), clientTheme.accentBright(), false);
                    nanoVGRenderer.circle(volumeX + volumeWidth * volumeFraction, mouseY + 80.0F, 4.0F, -1);
                    String volumeText = volumePercent < 0 ? "--" : volumePercent + "%";
                    nanoVGRenderer.text(volumeText, mouseX + hudWidth - nanoVGRenderer.textWidth(volumeText, 9.5F) - 12.0F, mouseY + 80.0F, 9.5F, clientTheme.textDisabled());
                }
            }
        }
    }

    private void drawSpeaker(NanoVGRenderer nanoVGRenderer, float x, float y, int color, boolean muted) {
        long vg = nanoVGRenderer.ctx();
        MemoryStack memoryStack = MemoryStack.stackPush();
        try {
            NVGColor fillColor = NanoVG.nvgRGBA((byte) ArgbColorMath.red(color), (byte) ArgbColorMath.green(color), (byte) ArgbColorMath.blue(color), (byte) ArgbColorMath.alpha(color), NVGColor.malloc(memoryStack));
            nanoVGRenderer.rect(x - 7.0F, y - 3.0F, 5.0F, 6.0F, 1.0F, color);
            NanoVG.nvgFillColor(vg, fillColor);
            NanoVG.nvgBeginPath(vg);
            NanoVG.nvgMoveTo(vg, x - 6.0F, y);
            NanoVG.nvgLineTo(vg, x + 2.0F, y - 7.0F);
            NanoVG.nvgLineTo(vg, x + 2.0F, y + 7.0F);
            NanoVG.nvgClosePath(vg);
            NanoVG.nvgFill(vg);
            NanoVG.nvgStrokeColor(vg, fillColor);
            NanoVG.nvgStrokeWidth(vg, 1.7F);
            NanoVG.nvgLineCap(vg, 1);
            if (muted) {
                NanoVG.nvgBeginPath(vg);
                NanoVG.nvgMoveTo(vg, x + 5.0F, y - 3.5F);
                NanoVG.nvgLineTo(vg, x + 10.0F, y + 3.5F);
                NanoVG.nvgMoveTo(vg, x + 10.0F, y - 3.5F);
                NanoVG.nvgLineTo(vg, x + 5.0F, y + 3.5F);
                NanoVG.nvgStroke(vg);
            } else {
                for (float arcRadius : new float[] { 4.5F, 8.0F }) {
                    NanoVG.nvgBeginPath(vg);
                    NanoVG.nvgArc(vg, x + 2.0F, y, arcRadius, -0.6F, 0.6F, 2);
                    NanoVG.nvgStroke(vg);
                }
            }
        } catch (Throwable exception) {
            if (memoryStack != null) {
                try {
                    memoryStack.close();
                } catch (Throwable closeFailure) {
                    exception.addSuppressed(closeFailure);
                }
            }
            throw exception;
        }
        if (memoryStack != null) {
            memoryStack.close();
        }
    }

    private static String time(long milliseconds) {
        long totalSeconds = milliseconds / 1000L;
        return String.format("%d:%02d", totalSeconds / 60L, totalSeconds % 60L);
    }

    private void drawRoundedImage(NanoVGRenderer nanoVGRenderer, int imageHandle, float x, float y, float size, float cornerRadius) {
        MemoryStack memoryStack2 = MemoryStack.stackPush();
        try {
            long vg = nanoVGRenderer.ctx();
            NVGPaint paint = NVGPaint.malloc(memoryStack2);
            NanoVG.nvgImagePattern(vg, x, y, size, size, 0.0F, imageHandle, 1.0F, paint);
            NanoVG.nvgBeginPath(vg);
            NanoVG.nvgRoundedRect(vg, x, y, size, size, cornerRadius);
            NanoVG.nvgFillPaint(vg, paint);
            NanoVG.nvgFill(vg);
        } catch (Throwable exception) {
            if (memoryStack2 != null) {
                try {
                    memoryStack2.close();
                } catch (Throwable closeFailure) {
                    exception.addSuppressed(closeFailure);
                }
            }
            throw exception;
        }
        if (memoryStack2 != null) {
            memoryStack2.close();
        }
    }

    private void drawVinyl(NanoVGRenderer nanoVGRenderer, ClientTheme clientTheme, float x, float y, float size) {
        float centerX = x + size / 2.0F;
        float centerY = y + size / 2.0F;
        nanoVGRenderer.rect(x, y, size, size, 8.0F, ArgbColorMath.withAlpha(-16119795, 0.9F));
        nanoVGRenderer.circle(centerX, centerY, size * 0.4F, -15330789);
        nanoVGRenderer.circleOutline(centerX, centerY, size * 0.3F, 1.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.35F));
        nanoVGRenderer.circleOutline(centerX, centerY, size * 0.22F, 1.0F, ArgbColorMath.withAlpha(clientTheme.accent(), 0.25F));
        nanoVGRenderer.circle(centerX, centerY, size * 0.12F, clientTheme.accent());
        nanoVGRenderer.textGradient("67", centerX - nanoVGRenderer.textWidth("67", 9.0F) / 2.0F, centerY, 9.0F, -1, -1122834);
    }

    private void drawPrev(NanoVGRenderer nanoVGRenderer, float x, float y, int color) {
        this.triangle(nanoVGRenderer, x + 4.0F, y, -7.0F, color);
        nanoVGRenderer.rect(x - 7.0F, y - 5.5F, 2.0F, 11.0F, 1.0F, color);
    }

    private void drawNext(NanoVGRenderer nanoVGRenderer, float x, float y, int color) {
        this.triangle(nanoVGRenderer, x - 4.0F, y, 7.0F, color);
        nanoVGRenderer.rect(x + 5.0F, y - 5.5F, 2.0F, 11.0F, 1.0F, color);
    }

    private void drawPlayPause(NanoVGRenderer nanoVGRenderer, float x, float y, int color, boolean playing) {
        nanoVGRenderer.circleOutline(x, y, 10.0F, 1.4F, color);
        if (playing) {
            nanoVGRenderer.rect(x - 3.5F, y - 4.5F, 2.4F, 9.0F, 1.2F, color);
            nanoVGRenderer.rect(x + 1.1F, y - 4.5F, 2.4F, 9.0F, 1.2F, color);
        } else {
            this.triangle(nanoVGRenderer, x - 2.5F, y, 7.0F, color);
        }
    }

    private void triangle(NanoVGRenderer nanoVGRenderer, float x, float y, float width, int color) {
        MemoryStack memoryStack3 = MemoryStack.stackPush();
        try {
            long vg = nanoVGRenderer.ctx();
            NanoVG.nvgBeginPath(vg);
            NanoVG.nvgMoveTo(vg, x, y - 5.5F);
            NanoVG.nvgLineTo(vg, x, y + 5.5F);
            NanoVG.nvgLineTo(vg, x + width, y);
            NanoVG.nvgClosePath(vg);
            NanoVG.nvgFillColor(vg, NanoVG.nvgRGBA((byte) ArgbColorMath.red(color), (byte) ArgbColorMath.green(color), (byte) ArgbColorMath.blue(color), (byte) ArgbColorMath.alpha(color), NVGColor.malloc(memoryStack3)));
            NanoVG.nvgFill(vg);
        } catch (Throwable exception) {
            if (memoryStack3 != null) {
                try {
                    memoryStack3.close();
                } catch (Throwable closeFailure) {
                    exception.addSuppressed(closeFailure);
                }
            }
            throw exception;
        }
        if (memoryStack3 != null) {
            memoryStack3.close();
        }
    }

    @Override
    public boolean onEditClick(float mouseX, float mouseY) {
        SpotifyPlaybackState playback = this.state();
        if (!playback.active()) {
            return false;
        }
        if (this.spotifyModule.controls.get() && mouseY >= 10.0F && mouseY <= 34.0F) {
            if (hit(mouseX, 176.0F)) {
                if (this.demo()) {
                    return true;
                }
                this.spotifyBridge.previous();
                return true;
            }
            if (hit(mouseX, 200.0F)) {
                if (this.demo()) {
                    return true;
                }
                this.spotifyBridge.togglePlay();
                return true;
            }
            if (hit(mouseX, 224.0F)) {
                if (this.demo()) {
                    return true;
                }
                this.spotifyBridge.next();
                return true;
            }
        }
        float progressX = 76.0F;
        float progressWidth = 164.0F;
        if (mouseY >= 52.0F && mouseY <= 66.0F && mouseX >= progressX && mouseX <= progressX + progressWidth && playback.canSeek()) {
            long seekPositionMs = (long) ((mouseX - progressX) / progressWidth * (float) playback.durMs());
            if (!this.demo()) {
                this.spotifyBridge.seekTo(seekPositionMs);
            }
            return true;
        } else {
            float volumeX = 36.0F;
            float volumeWidth = 170.0F;
            if (this.spotifyModule.volume.get() && mouseY >= 73.0F && mouseY <= 87.0F && mouseX >= volumeX && mouseX <= volumeX + volumeWidth) {
                int volumePercent = Math.round((mouseX - volumeX) / volumeWidth * 100.0F);
                if (!this.demo()) {
                    this.spotifyBridge.setVolume(volumePercent);
                }
                return true;
            } else {
                return false;
            }
        }
    }

    private static boolean hit(float mouseX, float controlCenterX) {
        return Math.abs(mouseX - controlCenterX) <= 11.0F;
    }

    static {
        volumeRowY = 80.0F;
        volumeRightInset = 46.0F;
        volumeSliderX = 36.0F;
        controlButtonSize = 18.0F;
        metadataOffset = 76.0F;
        artworkSize = 54.0F;
        baseHeight = 74.0F;
        widgetWidth = 252.0F;
        demoStartTimeNanos = System.nanoTime();
    }
}
