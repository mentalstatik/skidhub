package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Deque;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.random.Random;

public class HitParticles extends Module {

    public static final int STYLE_SPARKS;

    public static final int STYLE_HEARTS;

    public static final int STYLE_LIGHTNING;

    public static final int STYLE_67;

    public final ModeSetting style = this.addSetting(new ModeSetting("Style", "Burst style", "Sparks", "Sparks", "Hearts", "Lightning", "67"));

    public final NumberSetting amount = this.addSetting(new NumberSetting("Amount", "Particles spawned per hit", 14.0, 4.0, 40.0, 1.0));

    public final NumberSetting size = this.addSetting(new NumberSetting("Size", "Particle scale", 1.0, 0.3, 3.0, 0.1, "x"));

    public final NumberSetting lifetime = this.addSetting(new NumberSetting("Lifetime", "How long the burst lingers", 0.7, 0.3, 2.0, 0.1, "s"));

    public final NumberSetting spread = this.addSetting(new NumberSetting("Spread", "How far particles fly out", 1.0, 0.3, 2.5, 0.1, "x"));

    public final ColorSetting color = this.addSetting(new ColorSetting("Color", "Particle tint", -49508));

    public final BoolSetting rainbow = this.addSetting(new BoolSetting("Rainbow", "Cycle each burst through the rainbow", false));

    public final NumberSetting glow = this.addSetting(new NumberSetting("Glow", "Soft outer halo intensity", 65.0, 0.0, 100.0, 5.0, "%"));

    public final BoolSetting shockwave = this.addSetting(new BoolSetting("Shockwave", "Expanding ring on each hit", true));

    private final Deque<HitParticle> particles = new ArrayDeque<>();

    private final Deque<Shockwave> shocks = new ArrayDeque<>();

    private static final int MAX_PARTICLES;

    private static final int MAX_SHOCKS;

    public HitParticles() {
        super("HitParticles", "Themed particle bursts when you hit an entity", Category.VISUALS);
    }

    public Deque<HitParticle> particles() {
        return this.particles;
    }

    public Deque<Shockwave> shocks() {
        return this.shocks;
    }

    @Override
    protected void onDisable() {
        this.clear();
    }

    public void clear() {
        this.particles.clear();
        this.shocks.clear();
    }

    private int currentRgb() {
        if (this.rainbow.get()) {
            float hue = (float) (System.currentTimeMillis() % 3500L) / 3500.0F * 360.0F;
            return ArgbColorMath.hsvToRgb(hue, 0.85F, 1.0F) & 16777215;
        } else {
            return this.color.get() & 16777215;
        }
    }

    public void onHit(Entity entity) {
        if (this.isEnabled() && entity != null) {
            double hitX = entity.getX();
            double hitY = entity.getY() + entity.getHeight() * 0.6;
            double hitZ = entity.getZ();
            this.spawnAt(hitX, hitY, hitZ);
        }
    }

    public void spawnAt(double x, double y, double z) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.world != null) {
            Random random = client.world.random;
            int style = this.styleId();
            int color = this.currentRgb();
            int count = this.amount.getInt();
            float particleLifetime = this.lifetime.getFloat();
            float spreadScale = this.spread.getFloat();
            float particleSize = this.size.getFloat();
            long timestamp = System.nanoTime();
            for (int particleIndex = 0; particleIndex < count; particleIndex++) {
                this.spawnOne(random, style, color, x, y, z, particleLifetime, spreadScale, particleSize, timestamp);
            }
            if (this.shockwave.get()) {
                this.shocks.addLast(new Shockwave(x, y, z, color, style, timestamp));
                while (this.shocks.size() > 24) {
                    this.shocks.removeFirst();
                }
            }
            while (this.particles.size() > 600) {
                this.particles.removeFirst();
            }
        }
    }

    private void spawnOne(Random random, int style, int color, double originX, double originY, double originZ, float baseLifetime, float speed, float baseSize, long spawnTimeNanos) {
        double azimuth = random.nextDouble() * Math.PI * 2.0;
        double polarCos = 2.0 * random.nextDouble() - 1.0;
        double polarSin = Math.sqrt(Math.max(0.0, 1.0 - polarCos * polarCos));
        float dirX = (float) (polarSin * Math.cos(azimuth));
        float dirY = (float) polarCos;
        float dirZ = (float) (polarSin * Math.sin(azimuth));
        float lifetime = baseLifetime * (0.75F + random.nextFloat() * 0.25F);
        float particleSize = baseSize * (0.7F + random.nextFloat() * 0.6F);
        float speedScale;
        float gravity;
        switch(style) {
            case 1:
                dirX *= 0.5F;
                dirZ *= 0.5F;
                dirY = 0.4F + Math.abs(dirY) * 0.5F;
                speedScale = (1.6F + random.nextFloat() * 1.0F) * speed;
                gravity = 1.2F;
                lifetime = baseLifetime * (1.0F + random.nextFloat() * 0.3F);
                break;
            case 2:
                dirY *= 0.25F;
                float planarLength = MathHelper.sqrt(Math.max(1.0E-4F, dirX * dirX + dirZ * dirZ));
                dirX /= planarLength;
                dirZ /= planarLength;
                speedScale = (5.0F + random.nextFloat() * 3.0F) * speed;
                gravity = 0.6F;
                lifetime = baseLifetime * (0.45F + random.nextFloat() * 0.25F);
                break;
            case 3:
                dirY = 0.12F + dirY * 0.35F;
                speedScale = (1.9F + random.nextFloat() * 1.4F) * speed;
                gravity = 1.3F;
                lifetime = baseLifetime * (1.0F + random.nextFloat() * 0.25F);
                break;
            default:
                dirY = dirY * 0.7F + 0.3F;
                speedScale = (4.0F + random.nextFloat() * 3.5F) * speed;
                gravity = 6.5F;
        }
        float velocityX = dirX * speedScale;
        float velocityY = dirY * speedScale;
        float velocityZ = dirZ * speedScale;
        float rotation = random.nextFloat() * (float) (Math.PI * 2);
        float rotationSpeed = (random.nextFloat() - 0.5F) * 8.0F;
        this.particles.addLast(new HitParticle(originX, originY, originZ, velocityX, velocityY, velocityZ, color, style, particleSize, rotation, rotationSpeed, gravity, lifetime, spawnTimeNanos));
    }

    private int styleId() {
        if (this.style.is("Hearts")) {
            return 1;
        } else if (this.style.is("Lightning")) {
            return 2;
        } else {
            return this.style.is("67") ? 3 : 0;
        }
    }

    public float glowStrength() {
        return this.glow.getFloat() / 100.0F;
    }

    static {
        MAX_SHOCKS = 24;
        MAX_PARTICLES = 600;
        STYLE_67 = 3;
        STYLE_LIGHTNING = 2;
        STYLE_HEARTS = 1;
        STYLE_SPARKS = 0;
    }
}
