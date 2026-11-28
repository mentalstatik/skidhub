package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.FireworkRocketEntity;
import net.minecraft.util.math.Vec3d;
import java.awt.Color;
import java.util.*;

/** Bounded, smoothly fading trails without changing the rocket's server glow state. */
public final class FireworkESP extends Module {
    private final ModeSetting style = new ModeSetting("Style", "Comet", "Comet", "Trail", "Diamond");
    private final Setting<Float> interval = new Setting<>("Interval", 50f, 10f, 1000f);
    private final Setting<Float> lifetime = new Setting<>("Lifetime", 900f, 100f, 5000f);
    private final Setting<Color> trailColor = new Setting<>("Trail Color", new Color(110, 210, 255, 220));
    private final Setting<Color> markerColor = new Setting<>("Marker Color", new Color(190, 240, 255, 230));
    private final Setting<Float> lineWidth = new Setting<>("Line Width", 1.5f, .5f, 5f);
    private final Setting<Boolean> glow = new Setting<>("Soft Glow", true), direction = new Setting<>("Direction Guide", false);
    private final Setting<Double> range = new Setting<>("Range", 128.0, 16.0, 256.0);
    private final Set<FireworkRocketEntity> tracked = new LinkedHashSet<>();
    private final Map<Integer, ArrayDeque<TrailPoint>> trails = new LinkedHashMap<>();
    private long lastSample;
    private Object world;
    private static final int MAX_ROCKETS = 64, MAX_POINTS = 96;
    private record TrailPoint(Vec3d position, long time) {}

    public FireworkESP() {
        super("Firework ESP", Category.VISUAL);
        setDescription("Smooth luminous firework trails with compact markers and fading tails");
        addSetting(style); addSetting(interval); addSetting(lifetime); addSetting(range); addSetting(trailColor);
        addSetting(markerColor); addSetting(lineWidth); addSetting(glow); addSetting(direction);
    }
    @Override public void onTick() {
        if (world != mc.world) { onDisable(); world = mc.world; }
        if (mc.world == null || mc.player == null) return;
        double rangeSq = range.getValue() * range.getValue();
        tracked.removeIf(entity -> !entity.isAlive() || entity.isRemoved() || entity.squaredDistanceTo(mc.player) > rangeSq);
        for (Entity entity : mc.world.getEntities()) {
            if (tracked.size() >= MAX_ROCKETS) break;
            if (entity instanceof FireworkRocketEntity rocket && rocket.isAlive() && rocket.squaredDistanceTo(mc.player) <= rangeSq) tracked.add(rocket);
        }
        long cutoff = System.nanoTime() - (long) (lifetime.getValue() * 1e6);
        trails.values().forEach(points -> { while (!points.isEmpty() && points.peekFirst().time < cutoff) points.removeFirst(); });
        trails.entrySet().removeIf(entry -> entry.getValue().isEmpty());
    }
    @Override public void onDisable() { tracked.clear(); trails.clear(); lastSample = 0; world = null; }
    @Override public void onWorldChange() { onDisable(); }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null || RenderUtils.getCamera() == null) return;
        Vec3d camera = RenderUtils.getCameraPos(RenderUtils.getCamera());
        var batch = RenderUtils.beginVisualBatch(matrices);
        long now = System.nanoTime();
        if (now - lastSample >= interval.getValue() * 1e6) {
            for (FireworkRocketEntity rocket : tracked) {
                if (!rocket.isAlive()) continue;
                if (!trails.containsKey(rocket.getId()) && trails.size() >= MAX_ROCKETS) trails.remove(trails.keySet().iterator().next());
                ArrayDeque<TrailPoint> points = trails.computeIfAbsent(rocket.getId(), ignored -> new ArrayDeque<>());
                Vec3d position = rocket.getLerpedPos(tickDelta);
                if (!points.isEmpty() && points.peekLast().position.squaredDistanceTo(position) < .0004) continue;
                if (points.size() >= MAX_POINTS) points.removeFirst();
                points.addLast(new TrailPoint(position, now));
            }
            lastSample = now;
        }
        for (ArrayDeque<TrailPoint> points : trails.values()) {
            TrailPoint previous = null;
            for (TrailPoint point : points) {
                if (previous != null) {
                    float fade = (float) Math.max(0, 1 - (now - point.time) / (lifetime.getValue() * 1e6));
                    fade *= fade;
                    drawTrail(batch, previous.position.subtract(camera), point.position.subtract(camera), fade);
                }
                previous = point;
            }
        }
        for (FireworkRocketEntity rocket : tracked) {
            if (!rocket.isAlive()) continue;
            Vec3d p = rocket.getLerpedPos(tickDelta).subtract(camera);
            ArrayDeque<TrailPoint> points = trails.get(rocket.getId());
            if (points != null && !points.isEmpty()) drawTrail(batch, points.peekLast().position.subtract(camera), p, 1f);
            Color marker = markerColor.getValue();
            if (style.is("Diamond")) VisualGeometry.diamond(batch, p, .15, marker);
            else if (style.is("Comet")) {
                VisualGeometry.glow(batch, p, glow.getValue() ? .06 : .025, marker);
                Vec3d right = batch.getViewRight().multiply(.065), up = batch.getViewUp().multiply(.065);
                batch.renderLine(marker, p.subtract(right), p.add(right), 1.6f);
                batch.renderLine(marker, p.subtract(up), p.add(up), 1.6f);
            }
            Vec3d velocity = rocket.getVelocity();
            if (direction.getValue() && velocity.lengthSquared() > .0001) {
                Vec3d heading = velocity.normalize();
                for (int i = 0; i < 6; i++) batch.renderLine(tint(trailColor.getValue(), (1 - i / 6f) * .65f),
                        p.add(heading.multiply(i * .42)), p.add(heading.multiply(i * .42 + .24)), 1f);
            }
        }
        batch.flush();
    }
    private void drawTrail(RenderUtils.WorldBatch batch, Vec3d from, Vec3d to, float fade) {
        if (fade <= .005f || from.squaredDistanceTo(to) < 1e-8 || from.squaredDistanceTo(to) > 256) return;
        if (glow.getValue()) batch.renderLine(tint(trailColor.getValue(), fade * .13f), from, to, lineWidth.getValue() + 3f);
        batch.renderLine(tint(trailColor.getValue(), fade), from, to, Math.max(.5f, lineWidth.getValue() * (.4f + .6f * fade)));
    }
    private Color tint(Color color, float alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), Math.max(0, Math.min(255, Math.round(color.getAlpha() * alpha))));
    }
}
