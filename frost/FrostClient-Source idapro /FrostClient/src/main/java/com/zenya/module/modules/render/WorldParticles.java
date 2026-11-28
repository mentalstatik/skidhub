package com.zenya.module.modules.render;

import com.zenya.module.modules.client.Themes;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.WorldParticleRenderer;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

/** A bounded, frame-rate-independent star volume that follows the viewed chunks. */
public final class WorldParticles extends VisualModule {
    private static final int MAX_PARTICLES = 180;
    private final ModeSetting mode = new ModeSetting("Mode", "Falling Stars", "Falling Stars", "Starfield");
    private final Setting<Integer> count = new Setting<>("Count", 90, 12, MAX_PARTICLES);
    private final Setting<Double> worldRadius = new Setting<>("World Radius", 32.0, 10.0, 96.0);
    private final Setting<Double> height = new Setting<>("World Height", 18.0, 6.0, 42.0);
    private final Setting<Double> speed = new Setting<>("Speed", .72, .12, 2.2);
    private final Setting<Double> size = new Setting<>("Star Size", .060, .025, .16);
    private final Setting<Float> glow = new Setting<>("Glow", 1.08f, .25f, 1.6f);
    private final Setting<Boolean> trails = new Setting<>("Falling Trails", true)
            .visibleWhen(() -> mode.is("Falling Stars"));

    private final double[] seedX = new double[MAX_PARTICLES];
    private final double[] seedY = new double[MAX_PARTICLES];
    private final double[] seedZ = new double[MAX_PARTICLES];
    private WorldParticleRenderer renderer;
    private long previousFrame;
    private double animationTime;

    public WorldParticles() {
        super("World Particles");
        for (int i = 0; i < MAX_PARTICLES; i++) {
            seedX[i] = fract(i * .754877666 + .17);
            seedY[i] = fract(i * .569840296 + .31);
            seedZ[i] = fract(i * .438579021 + .73);
        }
        addSetting(mode); addSetting(count); addSetting(worldRadius); addSetting(height);
        addSetting(speed); addSetting(size); addSetting(glow); addSetting(trails);
        setDescription("Bright, softly glowing stars spread through nearby chunks with smooth realistic motion.");
    }

    @Override public void onWorldChange() { onDisable(); }

    @Override public void onDisable() {
        previousFrame = 0;
        animationTime = 0;
        if (renderer != null) renderer.close();
        renderer = null;
    }

    @Override public void onRender(MatrixStack matrices, float delta) {
        if (mc.player == null || RenderUtils.getCamera() == null) return;
        Vec3d camera = RenderUtils.getCameraPos(RenderUtils.getCamera());
        long now = System.nanoTime();
        if (previousFrame != 0 && !mc.isPaused()) {
            animationTime += Math.min(.08, (now - previousFrame) / 1_000_000_000.0) * speed.getValue();
        }
        previousFrame = now;
        if (renderer == null) renderer = new WorldParticleRenderer();
        renderer.begin(matrices);

        double spread = worldRadius.getValue();
        double vertical = height.getValue();
        double time = animationTime;
        boolean falling = mode.is("Falling Stars");
        Color base = brightThemeColor();
        int rendered = Math.clamp(count.getValue(), 12, MAX_PARTICLES);
        for (int i = 0; i < rendered; i++) {
            double phase = i * 2.3999632297;
            double driftX = falling ? -time * (.28 + seedZ[i] * .24) : Math.sin(time * .11 + phase) * .42;
            double driftY = falling ? -time * (.72 + seedX[i] * .76) : Math.sin(time * .16 + phase) * .24;
            double driftZ = falling ? time * (.08 + seedY[i] * .10) : Math.cos(time * .09 + phase) * .42;
            double dx = wrap((seedX[i] * 2 - 1) * spread + driftX, spread);
            double dy = wrap((seedY[i] * 2 - 1) * vertical + driftY, vertical);
            double dz = wrap((seedZ[i] * 2 - 1) * spread + driftZ, spread);
            double edge = Math.max(Math.max(Math.abs(dx) / spread, Math.abs(dy) / vertical), Math.abs(dz) / spread);
            double distance = Math.sqrt(dx * dx + dy * dy + dz * dz);
            double fade = (1 - smooth((edge - .72) / .28)) * smooth((distance - .65) / 2.2);
            if (fade < .012 || !renderer.inFront(dx, dy, dz)) continue;

            double twinkle = .76 + .24 * Math.sin(time * (.55 + seedX[i] * .55) + phase * 1.7);
            float alpha = (float)Math.clamp(fade * twinkle * glow.getValue(), 0, 1.25);
            double starSize = size.getValue() * (.72 + seedY[i] * .72);
            renderer.star(dx, dy, dz, starSize * 1.55, base, alpha * .20f, false);
            renderer.star(dx, dy, dz, starSize, base, alpha, true);
            if (falling && trails.getValue()) {
                for (int tail = 1; tail <= 4; tail++) {
                    renderer.star(dx + tail * .075, dy + tail * .19, dz - tail * .025,
                            starSize * (1 - tail * .14), base, alpha * (.20f / tail), false);
                }
            }
        }
        renderer.flush();
    }

    private static Color brightThemeColor() {
        int theme = Themes.currentTheme().accentArgb();
        int r = (theme >>> 16) & 255, g = (theme >>> 8) & 255, b = theme & 255;
        return new Color((r * 3 + 255 * 2) / 5, (g * 3 + 255 * 2) / 5,
                (b * 3 + 255 * 2) / 5, 238);
    }

    private static double fract(double value) { return value - Math.floor(value); }
    private static double wrap(double value, double half) {
        return value - Math.floor((value + half) / (half * 2)) * (half * 2);
    }
    private static double smooth(double x) {
        x = Math.clamp(x, 0, 1);
        return x * x * (3 - 2 * x);
    }
}
