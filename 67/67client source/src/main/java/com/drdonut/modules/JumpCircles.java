package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.random.Random;

public class JumpCircles extends Module {

    public final NumberSetting size = this.addSetting(new NumberSetting("Size", "Decal scale (1.0 = one block wide)", 1.0, 0.5, 3.0, 0.1, "x"));

    public final ColorSetting color = this.addSetting(new ColorSetting("Color", "Decal color (alpha is animated)", -38476));

    public final NumberSetting lifetime = this.addSetting(new NumberSetting("Lifetime", "How long a 67 stays visible", 1.5, 0.5, 4.0, 0.1, "s"));

    public final BoolSetting rainbow = this.addSetting(new BoolSetting("Rainbow", "Cycle the color through the rainbow", false));

    public final BoolSetting shockwave = this.addSetting(new BoolSetting("Shockwave", "Expanding ring on spawn", true));

    public final BoolSetting particles = this.addSetting(new BoolSetting("Particles", "Drifting dust motes on jump", true));

    public final NumberSetting maxCircles = this.addSetting(new NumberSetting("Max", "Max simultaneous decals (oldest drops first)", 10.0, 1.0, 30.0, 1.0));

    private final Deque<JumpCircle> circles = new ArrayDeque<>();

    private int circleCounter;

    public JumpCircles() {
        super("67JumpCircles", "Stamps a glowing 67 on the ground when you jump", Category.CLIENT);
    }

    public Deque<JumpCircle> circles() {
        return this.circles;
    }

    @Override
    protected void onDisable() {
        this.clear();
    }

    public void clear() {
        this.circles.clear();
    }

    public int baseRgb() {
        return this.color.get() & 16777215;
    }

    public void onPlayerJump(ClientPlayerEntity entity) {
        if (this.isEnabled()) {
            double x = entity.getX();
            double y = entity.getY();
            double z = entity.getZ();
            float heightOffset = 0.01F + this.circleCounter % 8 * 0.001F;
            this.circleCounter++;
            this.circles.addLast(new JumpCircle(x, y, z, entity.getYaw(), heightOffset, System.nanoTime()));
            int maxActive = Math.max(1, this.maxCircles.getInt());
            while (this.circles.size() > maxActive) {
                this.circles.removeFirst();
            }
            if (this.particles.get()) {
                this.spawnParticles(entity);
            }
        }
    }

    private void spawnParticles(ClientPlayerEntity player) {
        Random random = player.getRandom();
        int rgb = this.baseRgb();
        for (int particle = 0; particle < 10; particle++) {
            double angle = random.nextDouble() * Math.PI * 2.0;
            double radius = 0.15 + random.nextDouble() * 0.45;
            player.getEntityWorld().addParticleClient(new DustParticleEffect(rgb, 0.9F), player.getX() + Math.cos(angle) * radius, player.getY() + 0.05, player.getZ() + Math.sin(angle) * radius, 0.0, 0.6 + random.nextDouble() * 0.4, 0.0);
        }
    }
}
