package com.zenya.module.modules.render;

import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import java.awt.Color;
import java.util.ArrayDeque;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

/** Lightweight sampled movement trail for the local player. */
public final class Trails extends VisualModule {
    private final Setting<Double> duration = new Setting<>("Duration", 1.25, .25, 5.0);
    private final Setting<Double> width = new Setting<>("Width", 2.1, .5, 5.0);
    private final Setting<Boolean> glow = new Setting<>("Glow", true);
    private final ArrayDeque<Point> points = new ArrayDeque<>();
    private record Point(Vec3d position, long time) {}
    public Trails() { super("Trails"); addSetting(duration); addSetting(width); addSetting(glow); setDescription("A smooth, fading trail behind your movement."); }
    @Override public void onTick() { if (mc.player == null || mc.world == null) { points.clear(); return; } long now = System.currentTimeMillis(); Vec3d next = mc.player.getEntityPos().add(0, .08, 0); Point tail = points.peekLast(); if (tail == null || tail.position().squaredDistanceTo(next) > .012) points.addLast(new Point(next, now)); long lifetime = Math.round(duration.getValue() * 1000.0); while (!points.isEmpty() && now - points.peekFirst().time() > lifetime) points.removeFirst(); while (points.size() > 100) points.removeFirst(); }
    @Override public void onDisable() { points.clear(); }
    @Override public void onRender(MatrixStack matrices, float delta) { if (points.size() < 2 || RenderUtils.getCamera() == null) return; long now = System.currentTimeMillis(), lifetime = Math.round(duration.getValue() * 1000.0); Vec3d cam = RenderUtils.getCameraPos(RenderUtils.getCamera()); RenderUtils.WorldBatch b = RenderUtils.beginVisualBatch(matrices); Point previous = null; for (Point point : points) { if (previous != null) { float age = Math.min(1f, (now - point.time()) / (float) lifetime), alpha = (1f - age) * (1f - age) * .88f; Color c = tint(alpha); b.renderLine(c, previous.position().subtract(cam), point.position().subtract(cam), (float) (width.getValue() * (1.0 - age * .42))); if (glow.getValue() && ((now / 70 + point.time()) & 3) == 0) VisualGeometry.glow(b, point.position().subtract(cam), .035, new Color(c.getRed(), c.getGreen(), c.getBlue(), Math.round(c.getAlpha() * .4f))); } previous = point; } b.flush(); }
}
