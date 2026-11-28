package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Themes;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.WorldParticleRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import java.awt.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

/** Smooth, bright three-dimensional stars distributed through the nearby world. */
public final class World extends Module {
    private final Setting<Boolean> themeSync = new Setting<>("Theme Sync", true);
    private final Setting<Color> color = new Setting<>("Star Color", new Color(132, 104, 255)).visibleWhen(() -> !themeSync.getValue());
    private final Setting<Integer> amount = new Setting<>("Star Amount", 72, 16, 160);
    private final Setting<Double> radius = new Setting<>("World Radius", 26.0, 8.0, 48.0);
    private final Setting<Double> size = new Setting<>("Star Size", .22, .08, .55);
    private final Setting<Integer> brightness = new Setting<>("Brightness", 125, 40, 180);
    private final Setting<Double> speed = new Setting<>("Movement Speed", .75, .1, 2.0);
    private final List<Star> stars = new ArrayList<>(160);
    private final WorldParticleRenderer glowRenderer = new WorldParticleRenderer();

    public World() {
        super("World", Category.VISUAL);
        setDescription("Fills the nearby world with smooth, bright, three-dimensional stars.");
        addSetting(themeSync); addSetting(color); addSetting(amount); addSetting(radius); addSetting(size); addSetting(brightness); addSetting(speed);
    }
    @Override public void onTick() {
        if (mc.player == null || mc.world == null) { stars.clear(); return; }
        long now = System.nanoTime();
        Iterator<Star> it = stars.iterator();
        while (it.hasNext()) {
            Star star = it.next(); star.tick(speed.getValue());
            if (now >= star.expires || star.position.squaredDistanceTo(mc.player.getEntityPos()) > Math.pow(radius.getValue() + 14, 2)) it.remove();
        }
        int limit = amount.getValue();
        while (stars.size() > limit) stars.remove(0);
        ThreadLocalRandom random = ThreadLocalRandom.current();
        while (stars.size() < limit) {
            double angle = random.nextDouble(Math.PI * 2), distance = random.nextDouble(4, radius.getValue());
            Vec3d point = mc.player.getEntityPos().add(Math.cos(angle) * distance, random.nextDouble(-3, 10), Math.sin(angle) * distance);
            stars.add(Star.create(point, size.getValue(), now));
        }
    }
    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (stars.isEmpty() || mc.gameRenderer == null) return;
        Vec3d camera = mc.gameRenderer.getCamera().getCameraPos();
        RenderUtils.WorldBatch batch = RenderUtils.beginVisualBatch(matrices);
        glowRenderer.begin(matrices);
        Vec3d forward = batch.getViewForward(); Color base = activeColor(); long now = System.nanoTime();
        float power = brightness.getValue() / 100f;
        for (Star star : stars) {
            float alpha = star.alpha(now); if (alpha <= .01f) continue;
            Vec3d point = star.previous.lerp(star.position, Math.clamp(tickDelta, 0f, 1f)).subtract(camera);
            if (point.dotProduct(forward) <= -.3) continue;
            int a = Math.clamp(Math.round(225 * alpha), 1, 255);
            Color dark = shade(base, .30f, Math.round(a * .78f));
            Color bright = shade(base, Math.min(1f, .75f + power * .18f), a);
            Color core = mixWhite(base, Math.min(.78f, .30f + power * .28f), a);
            double pulse = 1 + Math.sin(now / 1_000_000_000.0 * 2.1 + star.phase) * .055;
            glowRenderer.star(point.x, point.y, point.z, star.size * .62 * pulse,
                    core, Math.min(1.45f, alpha * power), true);
            StarGeometry.render(batch, point, star.size * pulse, now / 1_000_000_000.0 * star.rotationSpeed + star.phase,
                    dark, bright, core, power * .42f);
        }
        glowRenderer.flush();
        batch.flush();
    }
    private Color activeColor() { return themeSync.getValue() ? new Color(Themes.currentTheme().accentArgb(), true) : color.getValue(); }
    private static Color shade(Color c, float f, int a) { return new Color(Math.round(c.getRed()*f),Math.round(c.getGreen()*f),Math.round(c.getBlue()*f),a); }
    private static Color mixWhite(Color c, float p, int a) { return new Color(Math.round(c.getRed()+(255-c.getRed())*p),Math.round(c.getGreen()+(255-c.getGreen())*p),Math.round(c.getBlue()+(255-c.getBlue())*p),a); }
    @Override public void onDisable() { stars.clear(); }
    @Override public void onWorldChange() { stars.clear(); }
    private static final class Star {
        Vec3d previous, position, velocity; final long born, expires; final float size, phase, rotationSpeed;
        Star(Vec3d p, Vec3d v, long born, long expires, float size, float phase, float rotationSpeed) { previous=position=p;velocity=v;this.born=born;this.expires=expires;this.size=size;this.phase=phase;this.rotationSpeed=rotationSpeed; }
        static Star create(Vec3d p,double configured,long now){ThreadLocalRandom r=ThreadLocalRandom.current();return new Star(p,new Vec3d(r.nextDouble(-.016,.016),r.nextDouble(.004,.025),r.nextDouble(-.016,.016)),now,now+r.nextLong(4_000_000_000L,8_000_000_001L),(float)(configured*r.nextDouble(.72,1.32)),r.nextFloat()*6.28318f,(float)r.nextDouble(.28,.72));}
        void tick(double speed){previous=position;position=position.add(velocity.multiply(speed));velocity=velocity.multiply(.996);}
        float alpha(long now){float p=(now-born)/(float)(expires-born);float v=Math.min(Math.min(1f,p/.1f),Math.min(1f,(1f-p)/.18f));return Math.max(0,v*v*(3-2*v));}
    }
}
