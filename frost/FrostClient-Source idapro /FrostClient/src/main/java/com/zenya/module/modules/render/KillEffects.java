package com.zenya.module.modules.render;

import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import java.awt.Color;
import java.util.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

/** Local animations for deaths following server-attributed damage by this player. */
public final class KillEffects extends VisualModule {
    public static KillEffects INSTANCE;
    private final ModeSetting mode = new ModeSetting("Effect", "Supernova", "Supernova", "Lightning", "Soul Rise", "Shatter");
    private final Setting<Color> effectColor = new Setting<>("Color", new Color(135, 100, 255));
    private final Setting<Boolean> mobs = new Setting<>("Mobs", false), sound = new Setting<>("Play Sound", true);
    private final Setting<Float> volume = new Setting<>("Volume", .45f, 0f, 1f);
    private final Setting<Float> duration = new Setting<>("Duration", 1.4f, .5f, 3f);
    private final Setting<Float> size = new Setting<>("Size", 1.0f, .4f, 2.5f);
    private final Map<LivingEntity, Long> watched = new IdentityHashMap<>();
    private final List<Effect> effects = new ArrayList<>();
    private Object world;
    private record Effect(Vec3d position, long born, Vec3d[] directions, Vec3d[] bolt) {}

    public KillEffects() {
        super("Kill Effects"); INSTANCE = this;
        addSetting(mode); addSetting(effectColor); addSetting(mobs); addSetting(size); addSetting(duration); addSetting(sound); addSetting(volume);
        volume.visibleWhen(sound::getValue);
        setDescription("Animated bursts, lightning and rising souls after a confirmed kill");
    }

    /** Called only from a damage packet whose attacker is the local player. */
    public static void record(LivingEntity entity) {
        KillEffects s = INSTANCE;
        if (s == null || !s.isEnabled() || (!s.mobs.getValue() && !(entity instanceof PlayerEntity))) return;
        s.ensureWorld();
        if (s.watched.size() >= 64 && !s.watched.containsKey(entity)) s.watched.clear();
        s.watched.put(entity, System.nanoTime());
    }

    /** Another attacker or environmental hit must not count as our finishing blow. */
    public static void forget(LivingEntity entity) {
        if (INSTANCE != null) INSTANCE.watched.remove(entity);
    }

    public static void confirmDeath(LivingEntity entity) {
        KillEffects s = INSTANCE;
        if (s == null || !s.isEnabled()) return;
        s.ensureWorld();
        Long damageAt = s.watched.remove(entity);
        if (damageAt != null && System.nanoTime() - damageAt <= 2_000_000_000L) s.spawn(entity);
    }

    private void ensureWorld() {
        if (world != mc.world) { onDisable(); world = mc.world; }
    }

    @Override public Color tint(float alpha) {
        Color base = effectColor.getValue();
        return new Color(base.getRed(), base.getGreen(), base.getBlue(), Math.round(Math.max(0, Math.min(1, alpha)) * 255));
    }

    @Override public void onEnable() { ensureWorld(); }
    @Override public void onDisable() { watched.clear(); effects.clear(); world = null; }

    @Override public void onTick() {
        ensureWorld();
        if (mc.world == null || mc.player == null) return;
        long now = System.nanoTime();
        Iterator<Map.Entry<LivingEntity, Long>> iterator = watched.entrySet().iterator();
        while (iterator.hasNext()) {
            var entry = iterator.next();
            LivingEntity entity = entry.getKey();
            if (now - entry.getValue() > 2_000_000_000L || entity.isRemoved()) iterator.remove();
            else if (entity.getHealth() <= 0 || entity.deathTime > 0) { iterator.remove(); spawn(entity); }
        }
        effects.removeIf(e -> now - e.born > duration.getValue() * 1e9);
    }

    private void spawn(LivingEntity entity) {
        if (effects.size() >= 10) effects.remove(0);
        Random random = new Random(entity.getId() * 31L + entity.age);
        Vec3d[] directions = new Vec3d[24], bolt = new Vec3d[12];
        for (int i = 0; i < directions.length; i++) {
            double y = 1 - 2 * (i + .5) / directions.length;
            double radial = Math.sqrt(1 - y * y), angle = i * 2.3999632297;
            directions[i] = new Vec3d(Math.cos(angle) * radial, y, Math.sin(angle) * radial);
        }
        for (int i = 0; i < bolt.length; i++) bolt[i] = new Vec3d(i == 0 ? 0 : (random.nextDouble() - .5) * .8,
                i * .6, i == 0 ? 0 : (random.nextDouble() - .5) * .8);
        effects.add(new Effect(entity.getEntityPos().add(0, entity.getHeight() * .48, 0), System.nanoTime(), directions, bolt));
        if (sound.getValue() && mc.player != null) mc.player.playSound(
                mode.is("Lightning") ? net.minecraft.sound.SoundEvents.ENTITY_LIGHTNING_BOLT_IMPACT
                        : net.minecraft.sound.SoundEvents.BLOCK_AMETHYST_BLOCK_CHIME, volume.getValue(), 1.25f);
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (effects.isEmpty() || RenderUtils.getCamera() == null) return;
        Vec3d camera = RenderUtils.getCameraPos(RenderUtils.getCamera());
        var batch = RenderUtils.beginVisualBatch(matrices);
        long now = System.nanoTime();
        for (Effect effect : effects) {
            float progress = (float) Math.max(0, Math.min(1, (now - effect.born) / (duration.getValue() * 1e9)));
            float alpha = (1 - progress) * (1 - progress);
            double expansion = 1 - Math.pow(1 - progress, 3), scale = size.getValue();
            Vec3d p = effect.position.subtract(camera);
            Color main = tint(alpha), soft = tint(alpha * .18f);
            if (mode.is("Lightning")) {
                float flicker = .72f + .28f * (float) Math.sin(progress * 65);
                for (int i = 1; i < effect.bolt.length; i++) {
                    Vec3d start = p.add(effect.bolt[i - 1].multiply(scale)), end = p.add(effect.bolt[i].multiply(scale));
                    batch.renderLine(tint(alpha * .18f), start, end, 6f);
                    batch.renderLine(tint(alpha * flicker), start, end, 1.6f);
                }
            } else {
                for (int i = 0; i < effect.directions.length; i++) {
                    Vec3d direction = effect.directions[i], q;
                    if (mode.is("Soul Rise")) {
                        double angle = i * 2.3999 + progress * 5;
                        q = p.add(Math.cos(angle) * (.2 + expansion * .5) * scale,
                                progress * (2.2 + (i % 4) * .2) * scale,
                                Math.sin(angle) * (.2 + expansion * .5) * scale);
                    } else q = p.add(direction.multiply(expansion * 2.1 * scale)).add(0, -.55 * progress * progress, 0);
                    if (mode.is("Shatter")) VisualGeometry.diamond(batch, q, .11 * (1 - progress) * scale, main);
                    else {
                        VisualGeometry.glow(batch, q, .035 * (1 - progress) * scale, main);
                        Vec3d tail = q.subtract(direction.multiply(.16 * (1 - progress) * scale));
                        batch.renderLine(main, tail, q, 1.3f);
                    }
                }
                if (mode.is("Supernova")) {
                    VisualGeometry.glow(batch, p, .2 * (1 - progress) * scale, main);
                    billboardRing(batch, p, expansion * 1.6 * scale, main);
                }
            }
            Vec3d ground = p.add(0, -.7, 0);
            VisualGeometry.ring(batch, ground, (.15 + expansion * 1.8) * scale, main, 1.6f);
            VisualGeometry.band(batch, ground, (.15 + expansion * 1.8) * scale, .09 * scale, soft);
        }
        batch.flush();
    }

    private void billboardRing(RenderUtils.WorldBatch batch, Vec3d p, double radius, Color color) {
        Vec3d right = batch.getViewRight(), up = batch.getViewUp();
        for (int i = 0; i < 48; i++) {
            double a = i * Math.PI / 24, b = (i + 1) * Math.PI / 24;
            batch.renderLine(color, p.add(right.multiply(Math.cos(a) * radius)).add(up.multiply(Math.sin(a) * radius)),
                    p.add(right.multiply(Math.cos(b) * radius)).add(up.multiply(Math.sin(b) * radius)), 1.5f);
        }
    }
}
