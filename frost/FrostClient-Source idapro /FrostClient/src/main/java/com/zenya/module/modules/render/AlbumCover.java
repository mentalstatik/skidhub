package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Hud;
import com.zenya.module.modules.client.Themes;
import com.zenya.module.modules.misc.SpotifyHUD;
import com.zenya.setting.Setting;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.media.MediaControls;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;

public final class AlbumCover extends Module {
    private static AlbumCover instance;
    private final Setting<Integer> size = new Setting<>("Size", 112, 56, 256);
    private final Setting<Integer> cornerRadius = new Setting<>("Corner Radius", 12, 0, 40);
    private final Setting<Boolean> outline = new Setting<>("Outline", true);
    private final Setting<Boolean> controls = new Setting<>("Playback Controls", true);
    private final Setting<Boolean> trackInfo = new Setting<>("Track Info", true);
    private long drawnAt;
    private int controlX, controlY, controlWidth;

    public AlbumCover() {
        super("Album Cover", Category.VISUAL);
        setDescription("Album artwork with previous, play/pause and next controls. Open Chat to use them.");
        addSetting(size); addSetting(cornerRadius); addSetting(outline); addSetting(controls); addSetting(trackInfo);
        instance = this;
    }
    @Override public void onEnable() { SpotifyHUD.ensureMediaFeed(); }
    @Override public void onTick() { SpotifyHUD.ensureMediaFeed(); }
    @Override public void onDisable() { SpotifyHUD.releaseMediaFeed(); }

    public static boolean overControls(double mx, double my) {
        if (instance == null || !instance.isEnabled() || !instance.controls.getValue() || !SpotifyHUD.controlsAvailable()
                || System.nanoTime() - instance.drawnAt > 250_000_000L) return false;
        int[] pos = Hud.getElementPos(Hud.HudElement.ALBUM_COVER);
        float scale = Hud.getElementScale(Hud.HudElement.ALBUM_COVER);
        mx = pos[0] + (mx - pos[0]) / scale; my = pos[1] + (my - pos[1]) / scale;
        return mx >= instance.controlX && mx < instance.controlX + instance.controlWidth
                && my >= instance.controlY && my < instance.controlY + 22;
    }

    public static boolean handleClick(double mx, double my) {
        if (!overControls(mx, my)) return false;
        int[] pos = Hud.getElementPos(Hud.HudElement.ALBUM_COVER);
        float scale = Hud.getElementScale(Hud.HudElement.ALBUM_COVER);
        return MediaControls.click(pos[0] + (mx - pos[0]) / scale, pos[1] + (my - pos[1]) / scale,
                instance.controlX, instance.controlY, instance.controlWidth, 22, SpotifyHUD.mediaState());
    }

    public static void renderHud(DrawContext context) {
        if (instance == null || !instance.isEnabled() || mc.player == null) return;
        int[] pos = Hud.getElementPos(Hud.HudElement.ALBUM_COVER);
        int side = Math.max(56, instance.size.getValue());
        int extra = (instance.controls.getValue() ? 32 : 0) + (instance.trackInfo.getValue() ? 32 : 0);
        float scale = Hud.getElementScale(Hud.HudElement.ALBUM_COVER);
        pos[0] = Math.max(3, Math.min(pos[0], mc.getWindow().getScaledWidth() - Math.round((side + 3) * scale)));
        pos[1] = Math.max(3, Math.min(pos[1], mc.getWindow().getScaledHeight() - Math.round((side + extra + 3) * scale)));
        var media = SpotifyHUD.mediaState();
        context.drawDeferredElements();
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(pos[0], pos[1]);
        context.getMatrices().scale(scale, scale);
        context.getMatrices().translate(-pos[0], -pos[1]);
        Hud.handleExternalElement(Hud.HudElement.ALBUM_COVER, pos[0], pos[1], side, side + extra);
        Hud.drawThemedPanel(context, pos[0] - 3, pos[1] - 3, side + 6, side + extra + 6,
                instance.cornerRadius.getValue() + 3);
        if (!SpotifyHUD.drawAlbumArt(context, pos[0], pos[1], side, instance.cornerRadius.getValue())) {
            RenderUtil.drawRoundedRect(context, pos[0], pos[1], side, side,
                    instance.cornerRadius.getValue(), 0xD91A2635, false);
            ZenyaFont.drawCentered(context, mc.textRenderer, "Music", pos[0] + side / 2,
                    pos[1] + (side - 9) / 2, 0xFFB1C4DE, false);
        }
        if (instance.outline.getValue()) RenderUtil.drawOutline(context, pos[0], pos[1],
                side, side, instance.cornerRadius.getValue(), .7f, 0x40FFFFFF, false);
        if (media.duration() > 0) {
            float progress = Math.min(1f, media.position() / (float) media.duration());
            RenderUtil.drawRoundedRect(context, pos[0] + 8, pos[1] + side - 6, side - 16, 2, 1, 0x68000000, false);
            if (progress > .001f) RenderUtil.drawRoundedRect(context, pos[0] + 8, pos[1] + side - 6,
                    (side - 16) * progress, 2, 1, 0xFFE3F0FF, false);
        }
        int rowY = pos[1] + side + 8;
        if (instance.trackInfo.getValue()) {
            context.enableScissor(pos[0] + 5, rowY - 2, pos[0] + side - 5, rowY + 26);
            ZenyaFont.drawEmphasis(context, mc.textRenderer, fit(media.title().isBlank() ? "Nothing playing" : media.title(), side - 12, true),
                    pos[0] + 6, rowY, 0xFFF3F6FD, false);
            ZenyaFont.drawDetail(context, mc.textRenderer, fit(media.artist().isBlank() ? "Open Chat for controls" : media.artist(), side - 12, false),
                    pos[0] + 6, rowY + 13, 0xFF94A4BB);
            context.drawDeferredElements(); context.disableScissor();
            rowY += 32;
        }
        if (instance.controls.getValue()) {
            instance.controlX = pos[0] + 6; instance.controlY = rowY - 2; instance.controlWidth = side - 12;
            double mx = mc.mouse.getX() * mc.getWindow().getScaledWidth() / mc.getWindow().getWidth();
            double my = mc.mouse.getY() * mc.getWindow().getScaledHeight() / mc.getWindow().getHeight();
            MediaControls.draw(context, instance.controlX, instance.controlY, instance.controlWidth, 22, media,
                    Hud.animatedThemeColor(Themes.currentTheme().accentArgb(), pos[0] + side * .5f, pos[1] + side * .5f),
                    1f, pos[0] + (mx - pos[0]) / scale, pos[1] + (my - pos[1]) / scale);
            instance.drawnAt = System.nanoTime();
        }
        context.drawDeferredElements();
        context.getMatrices().popMatrix();
    }

    private static String fit(String value, int width, boolean emphasis) {
        var tr = mc.textRenderer;
        if ((emphasis ? ZenyaFont.emphasisWidth(tr, value) : ZenyaFont.detailWidth(tr, value)) <= width) return value;
        while (!value.isEmpty() && (emphasis ? ZenyaFont.emphasisWidth(tr, value + "…") : ZenyaFont.detailWidth(tr, value + "…")) > width)
            value = value.substring(0, value.offsetByCodePoints(value.length(), -1));
        return value + "…";
    }
}
