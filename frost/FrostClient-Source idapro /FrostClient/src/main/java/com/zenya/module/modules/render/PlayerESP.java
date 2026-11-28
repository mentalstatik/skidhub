package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Friends;
import com.zenya.module.modules.client.ZenyaPlus;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.ProjectionUtil;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.render.Camera;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.Pair;

import java.awt.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

public final class PlayerESP extends Module {

    private static final double TRACER_START_DISTANCE = 150.0D;
    private static final double TRACER_END_DISTANCE = 24.0D;
    private static final double TRACER_BEHIND_MIN_SPREAD = 2.75D;

    private static final ArrayList<RenderData> RENDER_BUFFER = new ArrayList<>(64);
    private static final ArrayList<HudTarget> HUD_BUFFER = new ArrayList<>(64);
    private static final Map<UUID, Float> SMOOTH_HEALTH = new HashMap<>();
    private static final Map<UUID, Long> FIRST_SEEN = new HashMap<>();
    private static PlayerESP instance;

    private final ModeSetting mode = new ModeSetting("ESP Mode", "2D Box", "3D Box", "2D Box", "CS2");
    private final Setting<Integer> alpha = new Setting<>("Alpha", 100, 1, 255);
    private final Setting<Double> range = new Setting<>("Range", 256.0, 16.0, 512.0);
    private final Setting<Boolean> tracers = new Setting<>("Tracers", false);
    private final Setting<Color> espColor = new Setting<>("ESP color", new Color(0, 100, 255));
    private final Setting<Color> tracerColor = new Setting<>("Tracer color", new Color(0, 100, 255));
    private final Setting<Boolean> cornerFrame = new Setting<>("Corner Frame", true);
    private final Setting<Float> lineThickness = new Setting<>("Line Thickness", 1.15f, 0.65f, 2.5f);
    private final Setting<Boolean> healthRail = new Setting<>("Health Rail", true);
    private final Setting<Boolean> nameBadge = new Setting<>("Name Badge", true);
    private final Setting<Boolean> distanceBadge = new Setting<>("Distance Badge", true);
    private final Setting<Boolean> animations = new Setting<>("Animations", true);
    private final Setting<Boolean> threeDFill = new Setting<>("3D Fill", true);
    private final Setting<Boolean> threeDOutline = new Setting<>("3D Outline", true);
    private final Setting<Boolean> cs2HealthText = new Setting<>("CS2 Health Text", true);
    private final Setting<Boolean> cs2InfoPanel = new Setting<>("CS2 Info Panel", true);

    public PlayerESP() {
        super("Player ESP", Category.RENDER);
        setDescription("Clean player overlays in 3D Box, 2D Box, or CS2 style with separate health, labels and tracer controls.");
        addSetting(mode);
        addSetting(alpha);
        addSetting(range);
        addSetting(tracers);
        addSetting(espColor);
        addSetting(tracerColor);
        addSetting(cornerFrame);
        lineThickness.visibleWhen(() -> !mode.is("3D Box"));
        addSetting(lineThickness);
        addSetting(healthRail);
        addSetting(nameBadge);
        addSetting(distanceBadge);
        addSetting(animations);
        threeDFill.visibleWhen(() -> mode.is("3D Box"));
        threeDOutline.visibleWhen(() -> mode.is("3D Box"));
        cs2HealthText.visibleWhen(() -> mode.is("CS2"));
        cs2InfoPanel.visibleWhen(() -> mode.is("CS2"));
        addSetting(threeDFill);
        addSetting(threeDOutline);
        addSetting(cs2HealthText);
        addSetting(cs2InfoPanel);
        instance = this;
    }

    @Override
    public void onDisable() {
        HUD_BUFFER.clear();
        SMOOTH_HEALTH.clear();
        FIRST_SEEN.clear();
    }

    @Override
    public void onWorldChange() {
        HUD_BUFFER.clear();
        SMOOTH_HEALTH.clear();
        FIRST_SEEN.clear();
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        final net.minecraft.client.MinecraftClient mc = this.mc;
        if (mc.world == null || mc.player == null) return;

        Camera cam = RenderUtils.getCamera();
        if (cam == null) return;

        int alphaValue = clampAlpha(alpha.getValue());
        if (alphaValue < 1) return;

        Vec3d camPos = RenderUtils.getCameraPos(cam);
        final double camX = camPos.x;
        final double camY = camPos.y;
        final double camZ = camPos.z;
        final double rangeVal = range.getValue();
        final double maxRangeSq = rangeVal * rangeVal;
        final boolean renderTracers = tracers.getValue();
        final Color fill = applyOpacity(espColor.getValue(), alphaValue);
        final Color tracer = renderTracers ? applyOpacity(tracerColor.getValue(), 255) : null;
        final boolean friendsEspColor = Friends.isEspColor();

        // Determine if we should use player position for tracers (F5/freecam mode)
        boolean usePlayerPosition = isNonFirstPersonView();
        Vec3d tracerOrigin = usePlayerPosition ? getPlayerHeadPosition(tickDelta) : Vec3d.ZERO;

        Vec3d cameraForward = renderTracers ? RenderUtils.getCameraForward(cam) : null;
        Vec3d cameraRight = renderTracers ? RenderUtils.getCameraRight(cam) : null;
        Vec3d cameraUp = renderTracers ? RenderUtils.getCameraUp(cameraForward, cameraRight) : null;
        Vec3d tracerStart = renderTracers
                ? (usePlayerPosition ? tracerOrigin : cameraForward.multiply(TRACER_START_DISTANCE))
                : null;

        // Cache friend-colored variants once per frame instead of per entity.
        Color friendFill = null, friendTracer = null;
        Color cachedFriendBase = null;

        final ArrayList<RenderData> renderData = RENDER_BUFFER;
        renderData.clear();
        HUD_BUFFER.clear();
        final net.minecraft.entity.player.PlayerEntity self = mc.player;

        for (PlayerEntity player : mc.world.getPlayers()) {
            if (player == self || !player.isAlive() || player.isSpectator() || player.isInvisibleTo(self)) {
                continue;
            }
            boolean friend = friendsEspColor && Friends.isFriend(getFriendLookupName(player));

            Vec3d lerped = getLerpedPosCompat(player, tickDelta);
            double worldX = lerped.x;
            double worldY = lerped.y;
            double worldZ = lerped.z;
            double dx = worldX - camX;
            double dy = worldY - camY;
            double dz = worldZ - camZ;
            double distSq = (dx * dx) + (dy * dy) + (dz * dz);
            if (distSq > maxRangeSq) {
                continue;
            }

            Color curFill;
            Color curTracer;
            if (friend) {
                Color fc = Friends.getColor();
                // so we'd otherwise allocate 2 Colors per friend per frame for the same RGB.
                if (fc != cachedFriendBase || friendFill == null) {
                    cachedFriendBase = fc;
                    friendFill = applyOpacity(fc, alphaValue);
                    friendTracer = renderTracers ? applyOpacity(fc, 255) : null;
                }
                curFill = friendFill;
                curTracer = friendTracer;
            } else {
                curFill = fill;
                curTracer = tracer;
            }

            // Dynamic hitbox based on current pose (crouch/swim/etc).
            double halfWidth = player.getWidth() / 2.0D;
            double height = player.getHeight();

            // Visibility culling: distance check above is sufficient; avoid aggressive AABB visibility culling.
            boolean boxVisible = true;
            double tracerTargetY = dy + (player.getHeight() * 0.5D);
            renderData.add(new RenderData(dx, dy, dz, tracerTargetY, halfWidth, height, curFill, curTracer, boxVisible));
            double distance = Math.sqrt(distSq);
            UUID uuid = player.getUuid();
            HUD_BUFFER.add(new HudTarget(uuid, getFriendLookupName(player), new Vec3d(worldX, worldY, worldZ),
                    halfWidth, height, player.getHealth() + player.getAbsorptionAmount(),
                    Math.max(1.0F, player.getMaxHealth() + player.getAbsorptionAmount()), distance, curFill.getRGB()));
            FIRST_SEEN.putIfAbsent(uuid, System.nanoTime());
        }

        if (renderData.isEmpty()) {
            return;
        }

        matrices.push();
        if (mode.is("3D Box")) {
            RenderUtils.WorldBatch boxBatch = RenderUtils.beginWorldBatch(matrices);
            for (RenderData data : renderData) {
                if (!data.boxVisible) continue;
                double x1 = data.dx - data.halfWidth, x2 = data.dx + data.halfWidth;
                double z1 = data.dz - data.halfWidth, z2 = data.dz + data.halfWidth;
                if (threeDFill.getValue()) boxBatch.renderFilledBox(x1, data.dy, z1, x2, data.dy + data.height, z2, data.fill);
                if (threeDOutline.getValue()) boxBatch.renderOutlineBox(x1, data.dy, z1, x2, data.dy + data.height, z2,
                        applyOpacity(data.fill, Math.min(255, alphaValue + 80)));
            }
            boxBatch.flush();
        }

        if (renderTracers) {
            RenderUtils.WorldBatch tracerBatch = RenderUtils.beginWorldBatch(matrices);
            for (RenderData data : renderData) {
                if (data.tracer == null) {
                    continue;
                }
                Vec3d tracerEnd = RenderUtils.getSpreadTracerEnd(
                        data.dx,
                        data.tracerTargetY,
                        data.dz,
                        cameraForward,
                        cameraRight,
                        cameraUp,
                        TRACER_END_DISTANCE,
                        TRACER_BEHIND_MIN_SPREAD
                );
                // Convert tracerStart to camera-relative if using player position
                Vec3d finalTracerStart = usePlayerPosition
                        ? new Vec3d(tracerStart.x - camX, tracerStart.y - camY, tracerStart.z - camZ)
                        : tracerStart;
                tracerBatch.renderSmoothTracer(data.tracer, finalTracerStart, tracerEnd, ZenyaPlus.tracerLineWidth());
            }
            tracerBatch.flush();
        }

        matrices.pop();
    }

    public static void renderHud(DrawContext context) {
        PlayerESP module = instance;
        if (module == null || !module.isEnabled() || mc.world == null || HUD_BUFFER.isEmpty()) return;
        long now = System.nanoTime();

        for (HudTarget target : HUD_BUFFER) {
            ScreenBox projected = projectBox(target);
            if (projected == null || projected.width() < 3.0F || projected.height() < 6.0F) continue;

            float enter = module.animations.getValue()
                    ? Math.min(1.0F, (now - FIRST_SEEN.getOrDefault(target.uuid(), now)) / 260_000_000.0F)
                    : 1.0F;
            enter = enter * enter * (3.0F - 2.0F * enter);
            float cx = (projected.left() + projected.right()) * 0.5F;
            float cy = (projected.top() + projected.bottom()) * 0.5F;
            float halfW = projected.width() * 0.5F * enter;
            float halfH = projected.height() * 0.5F * enter;
            float left = cx - halfW, right = cx + halfW, top = cy - halfH, bottom = cy + halfH;
            int accent = multiplyAlpha(target.accentArgb(), enter);

            if (module.mode.is("3D Box")) continue;
            if (module.mode.is("2D Box")) {
                drawTwoDBox(context, left, top, right, bottom, accent, module.lineThickness.getValue(), module.cornerFrame.getValue());
                if (module.healthRail.getValue()) drawHealthRail(context, module, target, left, top, bottom, enter);
                if (module.nameBadge.getValue()) drawNameBadge(context,
                        com.zenya.presence.FrostBadgeRenderer.decorate(target.name(), target.uuid()), cx, top, accent, enter);
                if (module.distanceBadge.getValue()) drawDistanceBadge(context, target.distance(), cx, bottom, accent, enter);
                continue;
            }
            drawCs2Box(context, left, top, right, bottom, accent, enter, module.lineThickness.getValue());
            if (module.healthRail.getValue()) drawHealthRail(context, module, target, left, top, bottom, enter);
            if (module.cs2InfoPanel.getValue() && module.nameBadge.getValue()) drawNameBadge(context,
                    com.zenya.presence.FrostBadgeRenderer.decorate(target.name(), target.uuid()), cx, top, accent, enter);
            if (module.cs2InfoPanel.getValue() && module.distanceBadge.getValue()) drawDistanceBadge(context, target.distance(), cx, bottom, accent, enter);
            if (module.cs2HealthText.getValue()) drawCs2HealthText(context, target, right, bottom, enter);
        }
    }

    private static ScreenBox projectBox(HudTarget target) {
        double x0 = target.position().x - target.halfWidth(), x1 = target.position().x + target.halfWidth();
        double y0 = target.position().y, y1 = target.position().y + target.height();
        double z0 = target.position().z - target.halfWidth(), z1 = target.position().z + target.halfWidth();
        float minX = Float.MAX_VALUE, minY = Float.MAX_VALUE, maxX = -Float.MAX_VALUE, maxY = -Float.MAX_VALUE;
        for (double x : new double[]{x0, x1}) for (double y : new double[]{y0, y1}) for (double z : new double[]{z0, z1}) {
            Pair<Vec3d, Boolean> result = ProjectionUtil.project(ProjectionUtil.modelViewMatrix,
                    ProjectionUtil.projectionMatrix, new Vec3d(x, y, z));
            if (result == null || !result.getRight()) return null;
            Vec3d p = result.getLeft();
            minX = Math.min(minX, (float)p.x); maxX = Math.max(maxX, (float)p.x);
            minY = Math.min(minY, (float)p.y); maxY = Math.max(maxY, (float)p.y);
        }
        return new ScreenBox(minX, minY, maxX, maxY);
    }

    private static void drawFrostCorners(DrawContext c, float l, float t, float r, float b, int accent) {
        float length = Math.max(5.0F, Math.min(12.0F, Math.min(r - l, b - t) * 0.25F));
        int glow = multiplyAlpha(accent, 0.22F);
        // Soft outer glint plus a crisp inner rail gives this frame its own Frost silhouette.
        cornerSegments(c, l - 1, t - 1, r + 1, b + 1, length + 2, 3.0F, glow);
        cornerSegments(c, l, t, r, b, length, 1.35F, accent);
        RenderUtil.drawRoundedRect(c, l + 2, t + 2, 1.0F, Math.max(2, length - 4), 0.5F,
                multiplyAlpha(0xFFFFFFFF, (accent >>> 24) / 255.0F * 0.55F), false);
    }

    private static void drawTwoDBox(DrawContext c, float l, float t, float r, float b, int accent,
                                    float thickness, boolean corners) {
        // Keep the player fully visible: a dark outer keyline gives contrast
        // without placing a translucent rectangle over the model.
        RenderUtil.drawOutline(c, l - 1.1f, t - 1.1f, r - l + 2.2f, b - t + 2.2f, 1.8f,
                Math.max(1.5f, thickness + .8f), multiplyAlpha(0xE0060912, 0.82f), false);
        RenderUtil.drawOutline(c, l, t, r - l, b - t, 1.1f, thickness, accent, false);
        if (corners) {
            float length = Math.max(4.0F, Math.min(9.0F, Math.min(r - l, b - t) * 0.20F));
            cornerSegments(c, l, t, r, b, length, Math.max(1f, thickness), multiplyAlpha(accent, .86f));
        }
    }

    /** Thin, complete rectangular frame and restrained telemetry inspired by competitive HUD layouts. */
    private static void drawCs2Box(DrawContext c, float l, float t, float r, float b, int accent, float enter,
                                   float thickness) {
        // A narrow double keyline keeps the competitive layout readable at
        // distance, without the old dark card covering the player model.
        RenderUtil.drawOutline(c, l - 1.2f, t - 1.2f, r - l + 2.4f, b - t + 2.4f, 0.8f,
                Math.max(1.45f, thickness + .7f), multiplyAlpha(0xF0040710, enter * .84f), false);
        RenderUtil.drawOutline(c, l, t, r - l, b - t, .6f, thickness, accent, false);
        RenderUtil.drawRoundedRect(c, l, t - 2.0f, Math.max(8, Math.min(20, (r - l) * .30f)), 1.35f, .4f,
                multiplyAlpha(accent, enter * .9f), false);
    }

    private static void drawCs2HealthText(DrawContext c, HudTarget target, float right, float bottom, float enter) {
        int health = Math.max(0, Math.round(target.health()));
        String value = health + " HP";
        int width = mc.textRenderer.getWidth(value) + 8;
        float x = right - width, y = bottom + 4;
        c.drawTextWithShadow(mc.textRenderer, value, Math.round(x + 2), Math.round(y + 2), healthColor(target.health() / target.maxHealth(), enter));
    }

    private static void cornerSegments(DrawContext c, float l, float t, float r, float b, float len, float thick, int color) {
        float rad = thick * 0.5F;
        RenderUtil.drawRoundedRect(c, l, t, len, thick, rad, color, false);
        RenderUtil.drawRoundedRect(c, l, t, thick, len, rad, color, false);
        RenderUtil.drawRoundedRect(c, r - len, t, len, thick, rad, color, false);
        RenderUtil.drawRoundedRect(c, r - thick, t, thick, len, rad, color, false);
        RenderUtil.drawRoundedRect(c, l, b - thick, len, thick, rad, color, false);
        RenderUtil.drawRoundedRect(c, l, b - len, thick, len, rad, color, false);
        RenderUtil.drawRoundedRect(c, r - len, b - thick, len, thick, rad, color, false);
        RenderUtil.drawRoundedRect(c, r - thick, b - len, thick, len, rad, color, false);
    }

    private static void drawHealthRail(DrawContext c, PlayerESP module, HudTarget target,
                                       float left, float top, float bottom, float enter) {
        float shown = SMOOTH_HEALTH.getOrDefault(target.uuid(), target.health());
        shown += (target.health() - shown) * 0.2F;
        SMOOTH_HEALTH.put(target.uuid(), shown);
        float ratio = MathHelper.clamp(shown / target.maxHealth(), 0.0F, 1.0F);
        float x = left - 7.0F, h = Math.max(7.0F, bottom - top);
        RenderUtil.drawRoundedRect(c, x, top, 4.0F, h, 2.0F, multiplyAlpha(0xB0101822, enter), false);
        float fillH = Math.max(1.5F, (h - 2.0F) * ratio);
        int color = healthColor(ratio, enter);
        RenderUtil.drawRoundedRect(c, x + 1, bottom - 1 - fillH, 2.0F, fillH, 1.0F, color, false);
        RenderUtil.drawRoundedRect(c, x + 1, bottom - 1 - fillH, 2.0F, Math.min(3.0F, fillH), 1.0F,
                multiplyAlpha(0xFFFFFFFF, enter * 0.7F), false);
    }

    private static void drawNameBadge(DrawContext c, String name, float cx, float top, int accent, float enter) {
        int tw = mc.textRenderer.getWidth(name);
        float w = tw + 8.0F, x = cx - w * 0.5F, y = top - 12.0F;
        RenderUtil.drawRoundedRect(c, x, y + 4, 3, 3, 1.5F, accent, false);
        c.drawTextWithShadow(mc.textRenderer, name, Math.round(x + 7), Math.round(y), multiplyAlpha(0xFFFFFFFF, enter));
    }

    private static void drawDistanceBadge(DrawContext c, double meters, float cx, float bottom, int accent, float enter) {
        String text = String.format(Locale.ROOT, "%.1fm", meters);
        int tw = mc.textRenderer.getWidth(text);
        float w = tw + 4.0F, x = cx - w * 0.5F, y = bottom + 4.0F;
        c.drawTextWithShadow(mc.textRenderer, text, Math.round(x + 2), Math.round(y), multiplyAlpha(0xFFEAF4FF, enter));
    }

    private static int healthColor(float ratio, float alpha) {
        int rgb = Color.HSBtoRGB(MathHelper.clamp(ratio, 0, 1) * 0.33F, 0.88F, 1.0F);
        return multiplyAlpha(0xFF000000 | rgb & 0xFFFFFF, alpha);
    }

    private static int multiplyAlpha(int argb, float factor) {
        int a = Math.round(((argb >>> 24) & 255) * MathHelper.clamp(factor, 0.0F, 1.0F));
        return (a << 24) | (argb & 0xFFFFFF);
    }

    private int clampAlpha(int value) {
        if (value < 1) return 1;
        if (value > 255) return 255;
        return value;
    }

    private Color applyOpacity(Color base, int alphaValue) {
        int combinedAlpha = Math.max(0, Math.min(255, Math.round((base.getAlpha() / 255.0f) * alphaValue)));
        return new Color(base.getRed(), base.getGreen(), base.getBlue(), combinedAlpha);
    }

    private Vec3d getLerpedPosCompat(PlayerEntity player, float tickDelta) {
        try {
            // Prefer native interpolation if present in this MC version.
            return player.getLerpedPos(tickDelta);
        } catch (Throwable ignored) {
            double worldX = MathHelper.lerp(tickDelta, player.lastRenderX, player.getX());
            double worldY = MathHelper.lerp(tickDelta, player.lastRenderY, player.getY());
            double worldZ = MathHelper.lerp(tickDelta, player.lastRenderZ, player.getZ());
            return new Vec3d(worldX, worldY, worldZ);
        }
    }

    private String getFriendLookupName(PlayerEntity player) {
        if (player == null) {
            return "";
        }
        try {
            Object profile = player.getGameProfile();
            if (profile != null) {
                // Different mappings/MC versions can expose the profile name differently.
                try {
                    Object v = profile.getClass().getMethod("getName").invoke(profile);
                    if (v instanceof String s && !s.isBlank()) return s;
                } catch (Throwable ignored) {
                }
                try {
                    Object v = profile.getClass().getMethod("name").invoke(profile);
                    if (v instanceof String s && !s.isBlank()) return s;
                } catch (Throwable ignored) {
                }
            }
        } catch (Throwable ignored) {
        }
        return player.getName().getString();
    }

    private boolean isNonFirstPersonView() {
        // Check if freecam is enabled
        if (Freecam.instance != null && Freecam.instance.isEnabled()) {
            return true;
        }
        // Check if perspective is not first person (F5 modes)
        if (mc.options != null) {
            try {
                return !mc.options.getPerspective().isFirstPerson();
            } catch (Throwable ignored) {
            }
        }
        return false;
    }

    private Vec3d getPlayerHeadPosition(float tickDelta) {
        if (mc.player == null) {
            return Vec3d.ZERO;
        }
        Vec3d playerPos = getLerpedPosCompat(mc.player, tickDelta);
        // Add player eye height to get head position
        double eyeHeight = mc.player.getStandingEyeHeight();
        return new Vec3d(playerPos.x, playerPos.y + eyeHeight, playerPos.z);
    }

    private static final class RenderData {
        final double dx;
        final double dy;
        final double dz;
        final double tracerTargetY;
        final double halfWidth;
        final double height;
        final Color fill;
        final Color tracer;
        final boolean boxVisible;

        private RenderData(double dx, double dy, double dz, double tracerTargetY, double halfWidth, double height, Color fill, Color tracer, boolean boxVisible) {
            this.dx = dx;
            this.dy = dy;
            this.dz = dz;
            this.tracerTargetY = tracerTargetY;
            this.halfWidth = halfWidth;
            this.height = height;
            this.fill = fill;
            this.tracer = tracer;
            this.boxVisible = boxVisible;
        }
    }

    private record HudTarget(UUID uuid, String name, Vec3d position, double halfWidth, double height,
                             float health, float maxHealth, double distance, int accentArgb) {}

    private record ScreenBox(float left, float top, float right, float bottom) {
        float width() { return right - left; }
        float height() { return bottom - top; }
    }
}
