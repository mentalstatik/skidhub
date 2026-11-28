package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Themes;
import com.zenya.utils.renderer.arrow.ArrowPipeline;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.MathHelper;
import java.awt.Color;

/** Player-only compass arrows, interpolated with the world render tick. */
public final class PlayerLocator extends Module {
    private static PlayerLocator instance;
    public final Setting<Integer> radius = new Setting<>("Crosshair Distance", 64, 12, 180) {
        @Override public boolean matchesName(String name) { return super.matchesName(name) || "Radius".equalsIgnoreCase(name); }
    };
    public final Setting<Integer> size = new Setting<>("Size", 9, 4, 20);
    public final Setting<Integer> range = new Setting<>("Range", 128, 16, 512);
    public final Setting<Boolean> themeColor = new Setting<>("Theme Color", true);
    public final Setting<Color> color = new Setting<>("Color", new Color(105, 225, 255));
    public final Setting<Boolean> glow = new Setting<>("Glow", true);
    public final Setting<Boolean> showInvisible = new Setting<>("Invisible Players", false);
    public final Setting<Boolean> fadeByDistance = new Setting<>("Fade By Distance", true);
    public final Setting<Boolean> hideCentered = new Setting<>("Hide When Centered", true);
    public final Setting<Integer> maxArrows = new Setting<>("Max Arrows", 12, 1, 32);

    private static final class Motion {
        float bearing, alpha;
        /** Smoothed 0..1 proximity weight driving size and opacity. */
        float weight = 1f;
        Motion(float bearing) { this.bearing = bearing; }
    }
    private final HashMap<UUID, Motion> motion = new HashMap<>();
    private long lastFrame;
    private Object lastWorld;
    private float animatedRadius;
    @Override public void onDisable() { resetMotion(); }
    @Override public void onWorldChange() { resetMotion(); }
    private void resetMotion() { motion.clear(); lastFrame = 0; lastWorld = null; }

    public PlayerLocator() {
        super("Player Locator", Category.VISUAL);
        setDescription("Arrows around your crosshair follow nearby players, including those behind you.");
        addSetting(radius); addSetting(size);
        addSetting(range); addSetting(themeColor); color.visibleWhen(() -> !themeColor.getValue());
        addSetting(color); addSetting(glow); addSetting(showInvisible);
        addSetting(fadeByDistance); addSetting(hideCentered); addSetting(maxArrows);
        instance = this;
    }

    public static void render(DrawContext ctx, float delta) {
        PlayerLocator m = instance;
        if (m == null || !m.isEnabled() || mc.player == null || mc.world == null
                || mc.options.hudHidden || mc.currentScreen != null) return;
        long now = System.nanoTime();
        if (m.lastWorld != mc.world || now - m.lastFrame > 250_000_000L) m.resetMotion();
        float dt = m.lastFrame == 0 ? 1f / 60f : Math.min(.05f, (now - m.lastFrame) / 1e9f);
        boolean firstFrame = m.lastFrame == 0;
        m.lastFrame = now;
        m.lastWorld = mc.world;
        var camera = mc.gameRenderer.getCamera();
        var origin = camera.getCameraPos();
        float cx = ctx.getScaledWindowWidth() * .5f;
        float cy = ctx.getScaledWindowHeight() * .5f;
        int tint = m.themeColor.getValue() ? Themes.currentTheme().accentArgb() : m.color.getValue().getRGB();
        float r = orbitRadius(m.radius.getValue(), m.size.getValue(), ctx.getScaledWindowWidth(), ctx.getScaledWindowHeight());
        m.animatedRadius = firstFrame ? r : m.animatedRadius + (r - m.animatedRadius) * (1f - (float)Math.exp(-18f * dt));
        r = m.animatedRadius;
        HashSet<UUID> visible = new HashSet<>();
        for (var player : mc.world.getPlayers()) {
            if (player == mc.player || player == mc.getCameraEntity() || !player.isAlive() || player.isSpectator()
                    || (!m.showInvisible.getValue() && player.isInvisible())) continue;
            var offset = player.getLerpedPos(delta).subtract(origin);
            if (offset.lengthSquared() > m.range.getValue() * m.range.getValue()
                    || offset.horizontalLengthSquared() < .001) continue;
            float relative = relativeBearing(offset.x, offset.z, camera.getYaw());
            visible.add(player.getUuid());
            Motion state = m.motion.computeIfAbsent(player.getUuid(), unused -> new Motion(relative));
            state.bearing = smoothBearing(state.bearing, relative, dt);
            // Arrows for players already under the crosshair are redundant, so
            // they fade out instead of sitting on top of the reticle.
            float centred = m.hideCentered.getValue()
                    ? MathHelper.clamp(Math.abs(MathHelper.wrapDegrees(relative)) / 14f, 0f, 1f) : 1f;
            float proximity = m.fadeByDistance.getValue()
                    ? proximityWeight((float)offset.length(), m.range.getValue()) : 1f;
            state.weight += (proximity * centred - state.weight) * (1f - (float)Math.exp(-10f * dt));
            state.alpha += (1f - state.alpha) * (1f - (float)Math.exp(-12f * dt));
        }
        var iterator = m.motion.entrySet().iterator();
        java.util.ArrayList<Motion> drawable = new java.util.ArrayList<>();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            Motion state = entry.getValue();
            if (!visible.contains(entry.getKey())) {
                state.alpha *= (float)Math.exp(-18f * dt);
                state.weight *= (float)Math.exp(-10f * dt);
            }
            if (state.alpha < .01f) { iterator.remove(); continue; }
            drawable.add(state);
        }
        // Only the strongest arrows are drawn, so a crowded lobby stays readable.
        drawable.sort((a, b) -> Float.compare(b.weight * b.alpha, a.weight * a.alpha));
        int limit = Math.min(drawable.size(), m.maxArrows.getValue());
        for (int i = 0; i < limit; i++) {
            Motion state = drawable.get(i);
            float presence = state.alpha * (0.25f + 0.75f * state.weight);
            if (presence < .02f) continue;
            float angle = (float)Math.toRadians(state.bearing);
            float x = cx - (float)Math.sin(angle) * r;
            float y = cy - (float)Math.cos(angle) * r;
            ctx.getMatrices().pushMatrix();
            ctx.getMatrices().identity();
            ctx.getMatrices().translate(x, y);
            ctx.getMatrices().rotate(-angle);
            int animatedTint = Math.round((tint >>> 24) * presence) << 24 | tint & 0xFFFFFF;
            float arrowSize = m.size.getValue() * (0.72f + 0.28f * state.weight);
            ArrowPipeline.draw(RenderUtil.createProjection(ctx), arrowSize, animatedTint, m.glow.getValue());
            ctx.getMatrices().popMatrix();
        }
    }

    /** 1 for a player right next to you, easing to 0 at the configured range. */
    public static float proximityWeight(float distance, float range) {
        float t = MathHelper.clamp(1f - distance / Math.max(1f, range), 0f, 1f);
        return t * t * (3f - 2f * t);
    }

    public static float orbitRadius(float requested, float size, int width, int height) {
        float clearance = size + 8f;
        float screenLimit = Math.max(clearance, Math.min(width, height) * .5f - size - 5f);
        return MathHelper.clamp(requested, clearance, screenLimit);
    }

    public static float smoothBearing(float current, float target, float dt) {
        return MathHelper.wrapDegrees(current + MathHelper.wrapDegrees(target - current)
                * (1f - (float)Math.exp(-24f * Math.max(0f, dt))));
    }

    public static float relativeBearing(double dx, double dz, float cameraYaw) {
        return MathHelper.wrapDegrees((float)Math.toDegrees(Math.atan2(-dx, dz)) - cameraYaw);
    }

}
