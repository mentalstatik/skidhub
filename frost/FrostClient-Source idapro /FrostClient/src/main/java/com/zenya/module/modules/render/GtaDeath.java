package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.renderer.gtadeath.GtaDeathPipeline;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;

/** GTA-inspired death treatment: delayed monochrome post effect, sting, and WASTED title. */
public final class GtaDeath extends Module {
    private static GtaDeath INSTANCE;
    private final Setting<Float> duration = new Setting<>("Duration", 7.8f, 3f, 9f);
    private final Setting<Float> blur = new Setting<>("Blur", 1f, .25f, 1.5f);
    private final Setting<Float> volume = new Setting<>("Sound Volume", .8f, 0f, 1f);
    private final Setting<Boolean> filmGrain = new Setting<>("Film Grain", true);
    private long deathStarted;
    private boolean dead;
    private boolean cinematicFinished;

    public GtaDeath() {
        super("GTA Death", Category.VISUAL);
        setDescription("A cinematic GTA-style WASTED sequence with grayscale, blur, vignette and the supplied sound.");
        addSetting(duration); addSetting(blur); addSetting(volume); addSetting(filmGrain);
        INSTANCE = this;
    }

    @Override public void onEnable() { dead = false; deathStarted = 0; cinematicFinished = false; }
    @Override public void onDisable() { deathStarted = 0; dead = false; cinematicFinished = false; GtaDeathPipeline.shutdown(); }
    @Override public void onWorldChange() { deathStarted = 0; dead = false; cinematicFinished = false; GtaDeathPipeline.shutdown(); }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null) {
            dead = false;
            deathStarted = 0;
            cinematicFinished = false;
            GtaDeathPipeline.shutdown();
            return;
        }
        boolean nowDead = mc.player.isDead() || mc.player.getHealth() <= 0f;
        if (nowDead && !dead) {
            deathStarted = System.nanoTime();
            cinematicFinished = false;
            com.zenya.sound.SoundManager.playGtaDeath(volume.getValue());
        }
        if (!nowDead && dead) { deathStarted = 0; cinematicFinished = false; }
        dead = nowDead;
        // Defensive cleanup for a DeathScreen installed by another mod or an
        // earlier frame. Calling setScreen(null) here is intentionally avoided:
        // vanilla 1.21.11 turns that null straight back into a DeathScreen.
        if (nowDead && !cinematicFinished
                && mc.currentScreen instanceof net.minecraft.client.gui.screen.DeathScreen) {
            mc.currentScreen.removed();
            mc.currentScreen = null;
        }
        if (nowDead && deathStarted != 0 && progress() >= 1f && !cinematicFinished) {
            cinematicFinished = true;
            net.minecraft.text.Text message = mc.player.getDamageTracker().getDeathMessage();
            boolean hardcore = mc.world.getLevelProperties().isHardcore();
            mc.setScreen(new net.minecraft.client.gui.screen.DeathScreen(message, hardcore, mc.player));
        }
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        float p = progress();
        if (p <= 0 || p >= 1) return;
        float delayed = smoothstep(.06f, .34f, p);
        GtaDeathPipeline.draw(delayed, blur.getValue(), filmGrain.getValue(), p);
    }

    public static void renderHud(DrawContext context) {
        GtaDeath effect = INSTANCE;
        if (effect == null || !effect.isEnabled()) return;
        float p = effect.progress();
        if (p <= .12f || p >= 1f) return;
        float enter = smoothstep(.14f, .31f, p);
        float leave = 1f - smoothstep(.88f, 1f, p);
        float alpha = enter * leave;
        float overshoot = (float)Math.sin(enter * Math.PI) * (1f - enter) * .18f;
        float scale = 2.5f + .30f * (1f - enter) + overshoot;
        String title = "WASTED";
        float cx = effect.mc.getWindow().getScaledWidth() * .5f;
        float cy = effect.mc.getWindow().getScaledHeight() * .5f;
        int width = effect.mc.textRenderer.getWidth(com.zenya.utils.ZenyaFont.brand(title));
        context.getMatrices().pushMatrix();
        context.getMatrices().translate(cx, cy);
        context.getMatrices().scale(scale, scale);
        int shadow = (Math.round(alpha * 150) << 24);
        int red = (Math.round(alpha * 255) << 24) | 0xC61E2C;
        int line = (Math.round(alpha * 115) << 24) | 0xE8E8E8;
        float lineWidth = Math.min(220f, effect.mc.getWindow().getScaledWidth() * .28f) * enter;
        context.fill(Math.round(cx-lineWidth), Math.round(cy+17), Math.round(cx+lineWidth), Math.round(cy+18), line);
        com.zenya.utils.ZenyaFont.drawBrand(context, effect.mc.textRenderer, title, -width / 2 + 1, -4 + 1, shadow);
        com.zenya.utils.ZenyaFont.drawBrand(context, effect.mc.textRenderer, title, -width / 2, -4, red);
        context.getMatrices().popMatrix();
    }

    private float progress() {
        if (deathStarted == 0) return 0;
        return Math.clamp((System.nanoTime() - deathStarted) / (duration.getValue() * 1_000_000_000f), 0f, 1f);
    }
    public static boolean cinematicActive() {
        return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.deathStarted != 0 && INSTANCE.progress() < 1f;
    }
    public static boolean suppressDeathScreen() {
        // A DeathScreen is itself authoritative proof of death. Do not depend
        // on player health here because Minecraft may install the screen before
        // the module receives the tick that updates its death state.
        return INSTANCE != null && INSTANCE.isEnabled() && !INSTANCE.cinematicFinished;
    }
    public static float cameraProgress() { return INSTANCE == null ? 0 : INSTANCE.progress(); }
    public static float cameraEase() {
        float p = cameraProgress();
        p = smoothstep(.015f, .82f, p);
        return .5f - .5f * (float)Math.cos(p * Math.PI);
    }
    private static float smoothstep(float a, float b, float x) { x=Math.clamp((x-a)/(b-a),0f,1f); return x*x*(3-2*x); }
}
