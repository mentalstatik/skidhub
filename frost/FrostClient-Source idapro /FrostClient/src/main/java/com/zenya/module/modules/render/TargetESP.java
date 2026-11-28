package com.zenya.module.modules.render;

import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.renderer.target.TargetHaloPipeline;
import java.awt.Color;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;

/** The two original shader halo modes, with no extra geometry modes. */
public final class TargetESP extends VisualModule {
    public static TargetESP INSTANCE;
    private final ModeSetting mode = new ModeSetting("Mode", "Glow Ring", "Glow Ring", "Glow Pulse");
    private final Setting<Float> glow = new Setting<>("Glow Strength", 1.2f, .2f, 3f);
    private final Setting<Float> duration = new Setting<>("Hit Duration", 3f, .5f, 10f);
    private final Setting<Boolean> hurt = new Setting<>("Damage Flash", true);
    private final Setting<Double> speed = new Setting<>("Speed", .5, .1, 5.0);
    private final Setting<Double> size = new Setting<>("Size", 1.5, .5, 3.0);
    private long lastFrame, hitAt, seen;
    private LivingEntity target;
    private float fade;

    public TargetESP() {
        super("Target ESP");
        INSTANCE = this;
        addSetting(mode);
        addSetting(hurt);
        addSetting(speed);
        addSetting(size);
        addSetting(glow);
        addSetting(duration);
        setDescription("Smooth shader-based Glow Ring and Glow Pulse target highlights.");
    }

    @Override public void onDisable() {
        target = null;
        fade = 0;
        lastFrame = hitAt = seen = 0;
    }

    @Override public void onWorldChange() { onDisable(); }

    public static void onAttack(LivingEntity living) {
        TargetESP module = INSTANCE;
        if (module == null || !module.isEnabled() || !living.isAlive() || living == mc.player
                || !(living instanceof net.minecraft.entity.player.PlayerEntity)) return;
        module.target = living;
        module.seen = module.hitAt = System.nanoTime();
    }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null) { onDisable(); return; }
        if (target != null && (target.isRemoved() || !target.isAlive())) { target = null; fade = 0; }
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        long now = System.nanoTime();
        double dt = lastFrame == 0 ? 1.0 / 60 : Math.min(.1, (now - lastFrame) / 1e9);
        lastFrame = now;
        boolean visible = target != null && target.isAlive() && !target.isRemoved()
                && (now - seen) / 1e9 < duration.getValue();
        fade += ((visible ? 1 : 0) - fade) * (float)(1 - Math.exp(-dt * (visible ? 12 : 5)));
        if (target == null || fade < .01 || RenderUtils.getCamera() == null) return;

        Vec3d position = target.getLerpedPos(tickDelta)
                .subtract(RenderUtils.getCameraPos(RenderUtils.getCamera()))
                .add(0, target.getHeight() * .53, 0);
        float hitPulse = (float)Math.exp(-(now - hitAt) / 1e9 * 5);
        double time = now / 1e9 * speed.getValue() * 2;
        float rotation = (float)(time % (Math.PI * 2));
        float radius = (float)(.21 * size.getValue() * (1 + .12 * hitPulse));
        if (mode.is("Glow Pulse")) radius *= 1 + (float)Math.sin(time * 2) * .16f;
        Color color = hurt.getValue() && target.hurtTime > 0
                ? new Color(255, 132, 145, Math.round(220 * fade)) : tint(fade);
        TargetHaloPipeline.draw(matrices, position, radius, rotation, color,
                glow.getValue() + (mode.is("Glow Pulse") ? hitPulse * .34f : 0f));
    }
}
