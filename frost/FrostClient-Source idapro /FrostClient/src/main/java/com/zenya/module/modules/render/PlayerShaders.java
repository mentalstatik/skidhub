package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.WorldParticleRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

/** Player-attached popping stars using the same soft body glow as Player Stars. */
public final class PlayerShaders extends VisualModule {
    private final Setting<Integer> starCount = new Setting<>("Star Count", 24, 4, 64);
    private final Setting<Float> size = new Setting<>("Star Size", 1f, .5f, 1.8f);
    private final Setting<Float> glow = new Setting<>("Glow", 1f, .3f, 1.8f);
    private final Setting<Float> speed = new Setting<>("Animation Speed", 1f, .35f, 2.5f);
    private final List<Star> stars = new ArrayList<>();
    private WorldParticleRenderer renderer;
    private long nextStar;

    private record Star(Vec3d origin, Vec3d drift, double floorY, long born, float spin, long lifetime) {}

    public PlayerShaders() {
        super("Player Shaders", Category.VISUAL);
        setDescription("Smooth theme-colored stars that pop and fall around the player with a soft body glow.");
        addSetting(starCount);
        addSetting(size);
        addSetting(glow);
        addSetting(speed);
    }

    @Override public void onDisable() {
        stars.clear();
        nextStar = 0L;
        if (renderer != null) renderer.close();
        renderer = null;
    }

    @Override public void onWorldChange() { onDisable(); }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null) { onDisable(); return; }
        long now = System.nanoTime();
        long lifetime = (long)(1_650_000_000L / speed.getValue());
        long interval = Math.max(18_000_000L,
                (long)(330_000_000L / (Math.max(1, starCount.getValue()) * speed.getValue())));
        while (stars.size() < starCount.getValue() && now >= nextStar) {
            int seed = stars.size() + (int)(now >>> 19);
            double angle = seed * 2.399963229728653;
            double radius = .2 + fract(seed * .61803398875) * .48;
            Vec3d origin = mc.player.getEntityPos().add(Math.cos(angle) * radius,
                    .48 + fract(seed * .38196601125) * 1.32, Math.sin(angle) * radius);
            Vec3d drift = new Vec3d(Math.cos(angle) * (.2 + fract(seed * .1732) * .3), 0,
                    Math.sin(angle) * (.2 + fract(seed * .2718) * .3));
            stars.add(new Star(origin, drift, mc.player.getY() + .045, now, (float)angle, lifetime));
            nextStar = now + interval;
        }
        stars.removeIf(star -> now - star.born() > star.lifetime());
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.player == null || RenderUtils.getCamera() == null || stars.isEmpty()) return;
        if (renderer == null) renderer = new WorldParticleRenderer();
        renderer.begin(matrices);
        long now = System.nanoTime();
        Vec3d camera = RenderUtils.getCameraPos(RenderUtils.getCamera());
        Color color = tint(1f);
        for (Star star : stars) {
            float t = Math.clamp((float)(now - star.born()) / star.lifetime(), 0f, 1f);
            float fall = smoothstep(.06f, .88f, t);
            float pop = smoothstep(.76f, 1f, t);
            float fade = (1f - smoothstep(.88f, 1f, t)) * smoothstep(0f, .14f, t);
            float twinkle = .88f + .12f * (float)Math.sin(t * Math.PI * 7 + star.spin());
            float opacity = Math.clamp(fade * twinkle * glow.getValue(), 0f, 1f);
            if (opacity < .02f) continue;
            double y = star.origin().y + Math.sin(t * Math.PI) * .36
                    - (star.origin().y - star.floorY()) * fall;
            Vec3d point = new Vec3d(star.origin().x + star.drift().x * t, y,
                    star.origin().z + star.drift().z * t).subtract(camera);
            if (!renderer.inFront(point.x, point.y, point.z)) continue;
            double radius = size.getValue() * (.043 + .018 * smoothstep(0f, .2f, t) + .016 * pop);
            renderer.roundedStar(point.x, point.y, point.z, radius, color, opacity,
                    star.spin() + t * 5.1);
        }
        renderer.flush();
    }

    private static double fract(double value) { return value - Math.floor(value); }
    private static float smoothstep(float a, float b, float value) {
        value = Math.clamp((value - a) / (b - a), 0f, 1f);
        return value * value * (3f - 2f * value);
    }
}
