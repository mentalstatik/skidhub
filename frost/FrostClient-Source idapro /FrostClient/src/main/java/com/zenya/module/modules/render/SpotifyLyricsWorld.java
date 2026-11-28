package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.misc.SpotifyHUD;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.media.SyncedLyrics;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.util.BufferAllocator;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

/** Synced lyrics rendered as depth-tested text at a real position in the world. */
public final class SpotifyLyricsWorld extends Module {
    private final Setting<Float> distance = new Setting<>("Distance", 3.0f, 1.5f, 6f);
    private final Setting<Float> scale = new Setting<>("Text Size", 1f, .5f, 2.2f);
    private final Setting<Float> height = new Setting<>("Height", 0f, -1.5f, 1.5f);
    private final Setting<Integer> syncOffset = new Setting<>("Sync Offset (ms)", 500, -3000, 3000);
    private final Setting<Float> returnDistance = new Setting<>("Return Distance", 10f, 5f, 32f);
    private final Setting<Boolean> shadow = new Setting<>("Text Shadow", true);
    private final SyncedLyrics lyrics = new SyncedLyrics();
    private String shown = "", previousShown = "", trackKey = "";
    private Vec3d anchor, moveFrom, moveTo;
    private long changedAt, farSince, moveStarted;
    private int activeLine = -1;

    public SpotifyLyricsWorld() {
        super("Spotify Lyrics World", Category.VISUAL);
        setDescription("Displays synchronized Spotify lyrics as custom-font text inside the world in front of you.");
        addSetting(distance);
        addSetting(scale);
        addSetting(height);
        addSetting(syncOffset);
        addSetting(returnDistance);
        addSetting(shadow);
    }

    @Override public void onEnable() {
        SpotifyHUD.ensureMediaFeed();
        shown = previousShown = trackKey = "";
        anchor = null;
        changedAt = System.nanoTime();
        farSince = moveStarted = 0;
        activeLine = -1;
    }

    @Override public void onDisable() {
        SpotifyHUD.releaseMediaFeed();
        shown = previousShown = trackKey = "";
        anchor = null;
        farSince = moveStarted = 0;
        activeLine = -1;
    }

    @Override public void onWorldChange() {
        shown = previousShown = "";
        anchor = null;
        farSince = moveStarted = 0;
        activeLine = -1;
    }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null) return;
        SpotifyHUD.ensureMediaFeed();
        SpotifyHUD.MediaState media = SpotifyHUD.mediaState();
        lyrics.request(media.title(), media.artist(), media.duration());
        SyncedLyrics.Track track = lyrics.current();
        String newKey = media.title() + "\n" + media.artist() + "\n" + media.duration();
        if (!newKey.equals(trackKey)) {
            trackKey = newKey;
            setShown(media.title().isBlank() ? "Connecting to Spotify…" : "Loading lyrics…");
        }
        int index = track.indexAt(Math.max(0, media.position() + syncOffset.getValue()));
        if (index >= 0 && index < track.lines().size()) {
            String line = track.lines().get(index).text().trim();
            if (!line.isEmpty()) {
                activeLine = index;
                setShown(line);
            }
        } else if (!track.status().isBlank()) setShown(track.status());
    }

    private void setShown(String value) {
        if (value == null || value.isBlank() || value.equals(shown)) return;
        previousShown = shown;
        shown = value;
        changedAt = System.nanoTime();
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.player == null || RenderUtils.getCamera() == null || shown.isBlank()) return;
        long now = System.nanoTime();
        if (anchor == null) {
            anchor = targetAnchor(tickDelta);
        }

        Vec3d player = mc.player.getLerpedPos(tickDelta);
        if (anchor.squaredDistanceTo(player) > returnDistance.getValue() * returnDistance.getValue()) {
            if (farSince == 0) farSince = now;
            if (moveStarted == 0 && now - farSince >= 5_000_000_000L) {
                moveFrom = anchor;
                moveTo = targetAnchor(tickDelta);
                moveStarted = now;
            }
        } else farSince = 0;

        // After five seconds away, bring the world object back once with a
        // smooth eased flight. It remains fixed again when the move finishes.
        if (moveStarted != 0) {
            float t = Math.clamp((now - moveStarted) / 900_000_000f, 0f, 1f);
            float eased = t * t * (3f - 2f * t);
            anchor = moveFrom.lerp(moveTo, eased);
            if (t >= 1f) {
                anchor = moveTo;
                moveFrom = moveTo = null;
                moveStarted = farSince = 0;
            }
        }

        Vec3d relative = anchor.subtract(RenderUtils.getCameraPos(RenderUtils.getCamera()));
        float textScale = .020f * scale.getValue();
        BufferAllocator allocator = new BufferAllocator(64 * 1024);
        VertexConsumerProvider.Immediate consumers = VertexConsumerProvider.immediate(allocator);
        try {
            float transition = Math.clamp((now - changedAt) / 320_000_000f, 0f, 1f);
            float eased = 1f - (1f - transition) * (1f - transition);
            if (!previousShown.isBlank() && transition < 1f)
                draw(matrices, consumers, previousShown, relative, textScale,
                        -5f * eased, Math.round(120f * (1f - transition)), 0.98f);
            // The active sung line rises into place and settles very slightly
            // in size. The transition starts only when the timestamped line
            // changes, so there is no per-frame alpha restart or flicker.
            draw(matrices, consumers, shown, relative, textScale,
                    5f * (1f - eased), Math.round(255f * eased), 1f + .035f * (1f - eased));
            consumers.draw();
        } finally {
            allocator.close();
        }
    }

    private void draw(MatrixStack matrices, VertexConsumerProvider.Immediate consumers, String line,
                      Vec3d relative, float textScale, float animatedY, int alpha, float emphasis) {
        if (alpha <= 0) return;
        Text text = ZenyaFont.hudText(line);
        float width = mc.textRenderer.getWidth(text);
        matrices.push();
        try {
            matrices.translate(relative.x, relative.y, relative.z);
            // Cancel the view rotation exactly as vanilla world labels do.
            matrices.multiply(RenderUtils.getCamera().getRotation());
            matrices.scale(textScale * emphasis, -textScale * emphasis, textScale);
            mc.textRenderer.draw(text, -width * .5f, animatedY - 4.5f,
                    Math.clamp(alpha, 0, 255) << 24 | 0xFFFFFF, shadow.getValue(),
                    matrices.peek().getPositionMatrix(), consumers, TextRenderer.TextLayerType.NORMAL,
                    0, 0x00F000F0);
        } finally {
            matrices.pop();
        }
    }

    /** Fixed-height, yaw-only destination; camera pitch never drags lyrics up/down. */
    private Vec3d targetAnchor(float tickDelta) {
        Vec3d eye = mc.player.getLerpedPos(tickDelta)
                .add(0, mc.player.getEyeHeight(mc.player.getPose()) + height.getValue(), 0);
        double yaw = Math.toRadians(mc.player.getYaw(tickDelta));
        return eye.add(new Vec3d(-Math.sin(yaw), 0, Math.cos(yaw)).multiply(distance.getValue()));
    }
}
