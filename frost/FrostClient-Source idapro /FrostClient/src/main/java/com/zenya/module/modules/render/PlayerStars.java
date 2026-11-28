package com.zenya.module.modules.render;

import com.zenya.setting.SectionSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.WorldParticleRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;
import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/** Real five-point stars with body-centered glow spread through the world, anchored to world space like the World module. */
public final class PlayerStars extends VisualModule {
    private static final int MAX_STARS = 120;
    private static final int MAX_LINES = 14;

    private final Setting<Boolean> randomize = new Setting<>("Randomize Placement", false);
    private final Setting<Integer> count = new Setting<>("Count", 48, 8, MAX_STARS);
    private final Setting<Double> radius = new Setting<>("World Radius", 14.0, 4.0, 32.0);
    private final Setting<Double> size = new Setting<>("Star Size", .10, .04, .22);
    private final Setting<Float> lifetime = new Setting<>("Lifetime", 3.2f, .8f, 6f);
    private final Setting<Double> motion = new Setting<>("Motion Speed", 1.0, .2, 2.5);
    private final Setting<Float> glow = new Setting<>("Glow", 1.0f, .3f, 1.8f);
    private final Setting<Boolean> randomColors = new Setting<>("Random Colors", false);
    private final Setting<Boolean> showInFirstPerson = new Setting<>("Show In First Person", true);

    private final Setting<Boolean> worldLines = new Setting<>("World Lines Visual", false);
    private final Setting<Integer> lineCount = new Setting<>("Line Count", 6, 2, MAX_LINES)
            .visibleWhen(worldLines::getValue);
    private final Setting<Double> lineRadius = new Setting<>("Line Radius", 7.0, 3.0, 14.0)
            .visibleWhen(worldLines::getValue);
    private final Setting<Double> lineSpeed = new Setting<>("Line Speed", 1.0, .3, 2.5)
            .visibleWhen(worldLines::getValue);

    private final Star[] stars = new Star[MAX_STARS];
    private final Line[] lines = new Line[MAX_LINES];
    private WorldParticleRenderer renderer;
    private long previousFrame;

    public PlayerStars() {
        super("Player Stars");
        setDescription("Clean five-point stars with a soft body glow fill the world around you and drift along as you travel, with an optional ring of light lines circling at a distance.");
        addSetting(randomize); addSetting(count); addSetting(radius); addSetting(size);
        addSetting(lifetime); addSetting(motion); addSetting(glow); addSetting(randomColors); addSetting(showInFirstPerson);
        addSetting(new SectionSetting("World Lines"));
        addSetting(worldLines); addSetting(lineCount); addSetting(lineRadius); addSetting(lineSpeed);
    }

    @Override public void onDisable() {
        previousFrame = 0;
        Arrays.fill(stars, null);
        Arrays.fill(lines, null);
        if (renderer != null) renderer.close();
        renderer = null;
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.player == null || mc.world == null || RenderUtils.getCamera() == null) return;
        boolean renderStars = !mc.options.getPerspective().isFirstPerson() || showInFirstPerson.getValue();

        long now = System.nanoTime();
        float dt = previousFrame == 0 || mc.isPaused() ? 0f
                : (float) Math.min(.08, (now - previousFrame) / 1_000_000_000.0);
        previousFrame = now;

        Vec3d camera = RenderUtils.getCameraPos(RenderUtils.getCamera());
        Vec3d player = mc.player.getLerpedPos(tickDelta);
        Color fallback = tint(1f);
        double time = now / 1_000_000_000.0;
        double spread = radius.getValue();

        if (renderStars) {
            if (renderer == null) renderer = new WorldParticleRenderer();
            renderer.begin(matrices);
            int wanted = Math.clamp(count.getValue(), 8, MAX_STARS);
            for (int i = 0; i < stars.length; i++) {
                Star star = stars[i];
                if (i >= wanted) { stars[i] = null; continue; }
                if (star == null) {
                    star = new Star();
                    stars[i] = star;
                    spawn(star, player, ThreadLocalRandom.current().nextFloat() * .9f, spread);
                }
                // Stars live in world space: they never snap to the player. When
                // you wander beyond the volume, they are simply reborn ahead of
                // you, the same way the World module refills its star volume.
                if (star.anchor.squaredDistanceTo(player) > Math.pow(spread + 10, 2)) {
                    spawn(star, player, 0f, spread);
                }
                star.progress += dt / Math.max(.4f, lifetime.getValue());
                if (star.progress >= 1f) spawn(star, player, 0f, spread);

                float progress = Math.clamp(star.progress, 0f, 1f);
                float popIn = Math.min(1f, progress / .18f);
                float popOut = progress <= .78f ? 0f : (progress - .78f) / .22f;
                float fadeIn = popIn * popIn * (3f - 2f * popIn);
                float fadeOut = 1f - popOut * popOut * (3f - 2f * popOut);
                float twinkle = .88f + .12f * (float) Math.sin(time * (1.8 + star.phase * .3) + star.phase * 2.0);
                float alpha = Math.clamp(fadeIn * fadeOut * twinkle * glow.getValue(), 0f, 1.3f);
                if (alpha < .02f) continue;

                star.angle += star.orbitDir * star.orbitSpeed * dt * motion.getValue();
                double orbit = spread * star.radiusFrac;
                double x = star.anchor.x + Math.cos(star.angle) * orbit - camera.x;
                double z = star.anchor.z + Math.sin(star.angle) * orbit - camera.z;
                double y = star.anchor.y + star.height
                        + .06 * Math.sin(time * star.bobSpeed + star.phase) - camera.y;
                if (!renderer.inFront(x, y, z)) continue;

                float scale = popScale(popIn) * (1f + .04f * (float) Math.sin(time * 2.2 + star.phase));
                double spin = star.phase + time * .5 * star.orbitDir;
                Color base = star.color != null ? star.color : fallback;
                renderer.roundedStar(x, y, z, size.getValue() * star.sizeFrac * scale, base, alpha, spin);
            }
            renderer.flush();
        }

        if (!worldLines.getValue()) return;
        RenderUtils.WorldBatch batch = RenderUtils.beginVisualBatch(matrices);
        Vec3d forward = batch.getViewForward();
        int lineWanted = Math.clamp(lineCount.getValue(), 2, MAX_LINES);
        for (int i = 0; i < lines.length; i++) {
            Line line = lines[i];
            if (i >= lineWanted) { lines[i] = null; continue; }
            if (line == null) { line = new Line(); lines[i] = line; respawn(line, true); }
            // Lines circle the player's current position, so they stay with you
            // wherever you go without ever being attached to your body.
            if (line.center.squaredDistanceTo(player) > 24 * 24) line.center = player;
            line.center = lerp(line.center, player, Math.min(1.0, dt * 1.6));

            line.angle += line.direction * .85 * dt * lineSpeed.getValue();
            line.roll += line.rollSpeed * dt * motion.getValue();
            line.life -= dt;
            if (line.life <= 0) { respawn(line, true); continue; }

            float birth = Math.min(1f, (float) ((line.maxLife - line.life) / .6));
            float death = Math.min(1f, (float) (line.life / .6));
            float shimmer = .86f + .14f * (float) Math.sin(time * 3.4 + line.phase);
            float alpha = Math.clamp(birth * death * shimmer * glow.getValue(), 0f, 1f);
            if (alpha < .02f) continue;

            Color base = line.color != null ? line.color : fallback;
            drawOrbitArc(batch, base, line, line.center, camera, forward, alpha);
        }
        batch.flush();
    }

    /** Bright head with a smoothly fading tail, drawn as short arc segments that circle a center point. */
    private void drawOrbitArc(RenderUtils.WorldBatch batch, Color color, Line line,
                              Vec3d center, Vec3d camera, Vec3d forward, float alpha) {
        int segments = 9;
        double segAngle = .15;
        double roll = line.roll;
        double baseHeight = line.height;
        double px = 0, py = 0, pz = 0;
        boolean hasPrevious = false;
        for (int k = 0; k < segments; k++) {
            double headAngle = line.angle - line.direction * k * segAngle;
            double tailAngle = headAngle - line.direction * segAngle;
            double hx = Math.cos(headAngle) * line.radiusFrac, hy = Math.sin(headAngle) * line.radiusFrac;
            double tx = Math.cos(tailAngle) * line.radiusFrac, ty = Math.sin(tailAngle) * line.radiusFrac;
            // Randomized ring rotations tilt each orbit out of the flat plane so
            // lines wrap around the player in every direction.
            double hyTilted = hy * Math.cos(roll);
            double hzTilted = hy * Math.sin(roll);
            double tyTilted = ty * Math.cos(roll);
            double tzTilted = ty * Math.sin(roll);
            double hxA = center.x + hx * lineRadius.getValue() - camera.x;
            double hyA = center.y + baseHeight + hyTilted * lineRadius.getValue() - camera.y;
            double hzA = center.z + hzTilted * lineRadius.getValue() - camera.z;
            double txA = center.x + tx * lineRadius.getValue() - camera.x;
            double tyA = center.y + baseHeight + tyTilted * lineRadius.getValue() - camera.y;
            double tzA = center.z + tzTilted * lineRadius.getValue() - camera.z;
            double midX = (hxA + txA) / 2, midY = (hyA + tyA) / 2, midZ = (hzA + tzA) / 2;
            if (midX * forward.x + midY * forward.y + midZ * forward.z <= -.3) {
                hasPrevious = false;
                continue;
            }
            float falloff = 1f - k / (float) segments;
            float segmentAlpha = alpha * falloff * falloff;
            if (hasPrevious) {
                Vec3d previous = new Vec3d(px, py, pz);
                Vec3d head = new Vec3d(hxA, hyA, hzA);
                batch.renderLine(scale(color, segmentAlpha * .18f), previous, head, 2.4f);
                batch.renderLine(scale(color, segmentAlpha), previous, head, 1.1f);
            }
            px = hxA; py = hyA; pz = hzA;
            hasPrevious = true;
        }
    }

    /** Fills a star with fresh parameters anchored to the world near the player. */
    private void spawn(Star star, Vec3d player, float progress, double spread) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        star.progress = progress;
        star.phase = random.nextDouble(0, Math.PI * 2);
        star.sizeFrac = .78f + random.nextFloat() * .44f;
        star.bobSpeed = random.nextDouble(.6, 1.2);
        star.orbitDir = random.nextBoolean() ? 1 : -1;
        star.color = randomColors.getValue() ? randomColor() : null;
        if (randomize.getValue()) {
            // Fully random world/chunk scatter: uniform in a disc so density stays even.
            double discRadius = spread * Math.sqrt(random.nextDouble());
            double scatter = random.nextDouble(0, Math.PI * 2);
            star.anchor = player.add(Math.cos(scatter) * discRadius, 0, Math.sin(scatter) * discRadius);
            star.height = random.nextDouble(-2.0, Math.max(3.0, spread * .6));
            star.radiusFrac = Math.max(.12, random.nextDouble() * .5);
            star.orbitSpeed = random.nextDouble(.08, .28);
        } else {
            star.anchor = player;
            star.radiusFrac = random.nextDouble(.55, 1.0);
            star.height = random.nextDouble(-.4, mc.player.getHeight() + 1.1);
            star.orbitSpeed = random.nextDouble(.22, .45);
        }
    }

    /** Places a line on its orbit ring with a randomized tilt; initial spawn spreads angles so the ring starts full. */
    private void respawn(Line line, boolean randomizeAngle) {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        line.angle = randomizeAngle ? random.nextDouble(0, Math.PI * 2) : line.angle;
        line.direction = random.nextBoolean() ? 1 : -1;
        line.roll = random.nextDouble(0, Math.PI * 2);
        line.rollSpeed = random.nextDouble(-.4, .4);
        line.radiusFrac = random.nextDouble(.92, 1.0);
        line.height = random.nextDouble(-2.0, 4.0);
        line.phase = random.nextFloat() * 6.28318f;
        line.maxLife = random.nextDouble(4.5, 9.0);
        line.life = line.maxLife;
        line.center = mc.player == null ? Vec3d.ZERO : mc.player.getEntityPos();
        line.color = randomColors.getValue() ? randomColor() : null;
    }

    private static Vec3d lerp(Vec3d from, Vec3d to, double amount) {
        return new Vec3d(from.x + (to.x - from.x) * amount,
                from.y + (to.y - from.y) * amount,
                from.z + (to.z - from.z) * amount);
    }

    private static Color scale(Color color, float amount) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(),
                Math.clamp(Math.round(color.getAlpha() * amount), 0, 255));
    }

    /** Gentle overshoot so each star pops in softly without looking cartoonish. */
    private static float popScale(float x) {
        if (x >= 1f) return 1f;
        double t = x - 1.0;
        return (float) (1 + 1.9 * t * t * t + 1.9 * t * t);
    }

    private static Color randomColor() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int rgb = Color.HSBtoRGB(random.nextFloat(), .40f + random.nextFloat() * .28f, 1f);
        return new Color(rgb >> 16 & 255, rgb >> 8 & 255, rgb & 255, 255);
    }

    private static final class Star {
        Vec3d anchor = Vec3d.ZERO;
        double angle, radiusFrac, height, bobSpeed, orbitSpeed, phase;
        int orbitDir;
        float sizeFrac, progress;
        Color color;
    }

    private static final class Line {
        Vec3d center = Vec3d.ZERO;
        double angle, roll, rollSpeed, radiusFrac, height, maxLife = 1, life = 1;
        int direction = 1;
        float phase;
        Color color;
    }
}
