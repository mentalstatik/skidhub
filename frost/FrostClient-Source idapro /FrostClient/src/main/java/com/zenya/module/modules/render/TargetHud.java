package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Themes;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import com.zenya.module.modules.client.Hud;

import java.awt.Color;
import java.util.Locale;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.UUID;

/**
 * Card for the player you are fighting.
 *
 * <p>Health uses two bars: a fast accent bar for the current value and a slow
 * red trail behind it, so a burst of damage is legible as a gap rather than a
 * number that changed. Totem pops raise a ring and a rising totem out of the
 * portrait and bump a persistent counter.
 */
public final class TargetHud extends Module {
    public static TargetHud instance;

    private static final int BASE_W = 210;
    private static final int BASE_H = 92;
    private static final int COMPACT_H = 56;

    private final ModeSetting style = new ModeSetting("Style", "Quick", "Quick", "Detailed", "Compact");
    private final Setting<Double> duration = new Setting<>("Display Seconds", 4.0, 1.0, 10.0);
    private final Setting<Boolean> showArmor = new Setting<>("Show Equipment", true);
    private final Setting<Boolean> showTrail = new Setting<>("Damage Trail", true);
    private final Setting<Boolean> themeAccent = new Setting<>("Theme Color", true);
    private final Setting<Color> accent = new Setting<>("Accent", new Color(92, 192, 255, 255));

    private UUID targetId;
    private long lastSeen;
    private long lastImpact;
    private float displayedHealth;
    private float trailHealth;
    private float lastHealth = -1f;
    private float lastDamage;
    private long lastDamageAt;
    private long lastTotemPop;
    private int totemPops;
    private final List<Particle> particles = new ArrayList<>();
    private record Particle(float vx, float vy, long born, long life) {}

    public TargetHud() {
        super("Target HUD", Category.VISUAL);
        setDescription("Animated health, distance and skin card for the player you hit.");
        addSetting(style);
        addSetting(duration);
        showArmor.visibleWhen(() -> style.is("Detailed"));
        addSetting(showArmor);
        addSetting(showTrail);
        addSetting(themeAccent);
        accent.visibleWhen(() -> !themeAccent.getValue());
        addSetting(accent);
        instance = this;
    }

    public static void recordHit(PlayerEntity player) {
        TargetHud hud = instance;
        if (hud == null || player == null) return;
        long now = System.currentTimeMillis();
        boolean newTarget = !player.getUuid().equals(hud.targetId);
        hud.targetId = player.getUuid();
        hud.lastSeen = now;
        if (newTarget) {
            hud.displayedHealth = player.getHealth() + player.getAbsorptionAmount();
            hud.trailHealth = hud.displayedHealth;
            hud.lastHealth = hud.displayedHealth;
            hud.lastDamage = 0f;
            hud.lastTotemPop = 0L;
            hud.totemPops = 0;
        }
        if (newTarget || now - hud.lastImpact > 110L) hud.lastImpact = now;
    }

    /** Shared combat target populated by the client's existing attack hook. */
    public static PlayerEntity getCombatTarget() {
        TargetHud hud = instance;
        if (hud == null || hud.targetId == null || hud.mc.world == null) return null;
        PlayerEntity player = hud.mc.world.getPlayerByUuid(hud.targetId);
        if (player == null || !player.isAlive() || System.currentTimeMillis() - hud.lastSeen > 5000L) return null;
        return player;
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (!(packet instanceof EntityStatusS2CPacket status) || status.getStatus() != 35 || mc.world == null) return;
        Entity entity = status.getEntity(mc.world);
        if (!(entity instanceof PlayerEntity player) || targetId == null || !player.getUuid().equals(targetId)) return;
        lastTotemPop = System.currentTimeMillis();
        lastSeen = lastTotemPop;
        totemPops++;
    }

    @Override public void onDisable() { resetTarget(); }
    @Override public void onWorldChange() { resetTarget(); }

    private void resetTarget() {
        targetId = null;
        lastHealth = -1f;
        lastTotemPop = 0L;
        totemPops = 0;
        particles.clear();
    }

    private int accentRgb(float x, float y) {
        if (themeAccent.getValue()) return Hud.animatedThemeColor(Themes.currentTheme().accentArgb(), x, y) & 0xFFFFFF;
        Color chosen = accent.getValue();
        return chosen == null ? Themes.getAccent().getRGB() & 0xFFFFFF : chosen.getRGB() & 0xFFFFFF;
    }

    public static void renderHud(DrawContext ctx) {
        TargetHud hud = instance;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (hud == null || !hud.isEnabled() || mc.player == null || mc.world == null) return;
        boolean editing = mc.currentScreen instanceof com.zenya.gui.HudEditorScreen;
        if (hud.targetId == null && !editing) return;
        PlayerEntity target = editing ? mc.player : mc.world.getPlayerByUuid(hud.targetId);
        long now = System.currentTimeMillis();
        long lifetime = Math.round(hud.duration.getValue() * 1000.0);
        if (!editing && (target == null || now - hud.lastSeen > lifetime)) { hud.targetId = null; return; }

        boolean quick = hud.style.is("Quick");
        boolean compact = hud.style.is("Compact");
        int baseW = quick ? 150 : BASE_W;
        int baseH = quick ? 58 : (compact ? COMPACT_H : BASE_H);

        float age = (now - hud.lastSeen) / (float) lifetime;
        float enter = clamp((now - hud.lastSeen) / 220f);
        enter = 1f - (1f - enter) * (1f - enter) * (1f - enter);
        float exit = clamp((1f - age) * 8f);
        float visible = editing ? 1f : Math.min(enter, exit);
        if (visible <= 0.01f) return;
        float impact = clamp(1f - (now - hud.lastImpact) / 380f);

        float health = target.getHealth() + target.getAbsorptionAmount();
        if (hud.lastHealth >= 0f && health < hud.lastHealth - 0.05f) {
            hud.lastDamage = hud.lastHealth - health;
            hud.lastDamageAt = now;
            for (int i = 0; i < 7; i++) {
                var random = ThreadLocalRandom.current();
                hud.particles.add(new Particle(random.nextFloat(-18f, 18f), random.nextFloat(-18f, 18f),
                        now, random.nextLong(650L, 1050L)));
            }
        }
        hud.lastHealth = health;
        hud.displayedHealth += (health - hud.displayedHealth) * .22f;
        // The trail lags the real bar, and snaps up instantly when healing.
        hud.trailHealth = hud.trailHealth < hud.displayedHealth
                ? hud.displayedHealth
                : hud.trailHealth + (hud.displayedHealth - hud.trailHealth) * .06f;
        float max = Math.max(1f, target.getMaxHealth() + target.getAbsorptionAmount());
        float ratio = clamp(hud.displayedHealth / max);
        float trailRatio = clamp(hud.trailHealth / max);

        int[] saved = Hud.getElementPos(Hud.HudElement.TARGET_HUD);
        float hudScale = Hud.getElementScale(Hud.HudElement.TARGET_HUD);
        int left = saved[0];
        int top = saved[1];

        if (quick) {
            renderQuick(ctx, hud, target, now, visible, health, max, ratio, left, top, hudScale, baseW, baseH);
            return;
        }

        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(left, top);
        ctx.getMatrices().scale(hudScale, hudScale);
        // The card slides up a few pixels and settles rather than popping in.
        ctx.getMatrices().translate(0f, (1f - visible) * 10f);
        ctx.getMatrices().translate(-left, -top);

        int alpha255 = Math.round(255 * visible);
        int accentRgb = hud.accentRgb(left + baseW * .5f, top + baseH * .5f);

        Hud.drawThemedPanel(ctx, left, top, baseW, baseH, 12f);
        RenderUtil.drawOutline(ctx, left, top, baseW, baseH, 12f, 0.9f,
                (Math.round(190 * visible) << 24) | accentRgb, false);
        if (impact > 0.01f) {
            // A brief red wash on every landed hit, drawn behind the content.
            RenderUtil.drawRoundedRect(ctx, left, top, baseW, baseH, 12f,
                    (Math.round(impact * 34 * visible) << 24) | 0xFF3045, false);
        }

        int portrait = compact ? 30 : 40;
        int portraitX = left + 8;
        int portraitY = top + 8;
        RenderUtil.drawRoundedRect(ctx, portraitX, portraitY, portrait, portrait, 9f,
                (Math.round(62 * visible) << 24) | accentRgb, false);
        PlayerListEntry entry = mc.getNetworkHandler() == null ? null
                : mc.getNetworkHandler().getPlayerListEntry(target.getUuid());
        SkinTextures skin = entry == null ? null : entry.getSkinTextures();
        if (skin != null) {
            int red = Math.round(impact * 185f);
            int tint = 0xFF000000 | (0xFF << 16) | ((255 - red) << 8) | (255 - red);
            int inset = compact ? 4 : 5;
            PlayerSkinDrawer.draw(ctx, skin, portraitX + inset, portraitY + inset, portrait - inset * 2, tint);
        }

        int textX = portraitX + portrait + 9;
        int textA = alpha255 << 24;
        ZenyaFont.drawHeading(ctx, mc.textRenderer, target.getName().getString(), textX, top + 8,
                textA | 0xFFFFFF);

        String stats = String.format(Locale.ROOT, "%.1f HP   %.1fm", health, mc.player.distanceTo(target));
        ZenyaFont.drawDetail(ctx, mc.textRenderer, stats, textX, top + (compact ? 24 : 25),
                textA | 0xB9C7D8);

        if (!compact) {
            boolean damageFresh = now - hud.lastDamageAt < 1400L && hud.lastDamage > 0.01f;
            String detail = damageFresh
                    ? String.format(Locale.ROOT, "Hit -%.1f   Pops %d", hud.lastDamage, hud.totemPops)
                    : String.format(Locale.ROOT, "Pops %d   Tracking", hud.totemPops);
            ZenyaFont.drawDetail(ctx, mc.textRenderer, detail, textX, top + 38,
                    textA | (damageFresh ? 0xFF6677 : 0x7F91A3));
        }

        int barX = left + 8;
        int barY = top + baseH - (compact ? 12 : 39);
        int barW = baseW - 16;
        RenderUtil.drawRoundedRect(ctx, barX, barY, barW, 6, 3f,
                (Math.round(75 * visible) << 24) | 0xFFFFFF, false);
        if (hud.showTrail.getValue() && trailRatio > ratio + 0.001f) {
            RenderUtil.drawRoundedRect(ctx, barX, barY, Math.max(3, barW * trailRatio), 6, 3f,
                    (Math.round(150 * visible) << 24) | 0xFF6070, false);
        }
        int hpRgb = ratio > .55f ? 0x53E68A : ratio > .25f ? 0xFFC857 : 0xFF4E5F;
        RenderUtil.drawRoundedRect(ctx, barX, barY, Math.max(3, barW * ratio), 6, 3f,
                (Math.round(245 * visible) << 24) | hpRgb, false);

        if (!compact && hud.showArmor.getValue()) {
            int itemY = top + baseH - 25;
            int itemX = left + 9;
            ItemStack offhand = target.getOffHandStack();
            if (!offhand.isEmpty()) {
                RenderUtil.drawRoundedRect(ctx, itemX - 2, itemY - 2, 20, 20, 5f, 0x651C2835, false);
                ctx.drawItem(offhand, itemX, itemY);
                itemX += 24;
            }
            for (EquipmentSlot armorSlot : new EquipmentSlot[]{EquipmentSlot.FEET, EquipmentSlot.LEGS,
                    EquipmentSlot.CHEST, EquipmentSlot.HEAD}) {
                ItemStack armor = target.getEquippedStack(armorSlot);
                if (armor.isEmpty()) continue;
                RenderUtil.drawRoundedRect(ctx, itemX - 2, itemY - 2, 20, 20, 5f, 0x651C2835, false);
                ctx.drawItem(armor, itemX, itemY);
                itemX += 24;
            }
        }

        drawTotemPop(ctx, hud, now, visible, portraitX + portrait / 2, portraitY + portrait / 2);

        ctx.drawDeferredElements();
        ctx.getMatrices().popMatrix();
        Hud.handleExternalElement(Hud.HudElement.TARGET_HUD, saved[0], saved[1], baseW, baseH);
    }

    /**
     * Ring burst plus a totem that rises out of the portrait. Both are driven by
     * one normalised age so the burst always leads and the totem always trails.
     */
    private static void drawTotemPop(DrawContext ctx, TargetHud hud, long now, float visible,
                                     int centerX, int centerY) {
        if (hud.lastTotemPop <= 0L) return;
        float totemAge = (now - hud.lastTotemPop) / 1050f;
        if (totemAge < 0f || totemAge >= 1f) return;

        // Expanding ring: fast out, quick fade. Reads as the pop itself.
        float burst = clamp(totemAge * 3.2f);
        if (burst < 1f) {
            float eased = 1f - (1f - burst) * (1f - burst);
            float ringR = 14f + eased * 20f;
            int ringAlpha = Math.round((1f - burst) * 170f * visible);
            if (ringAlpha > 1) {
                RenderUtil.drawOutline(ctx, centerX - ringR, centerY - ringR, ringR * 2, ringR * 2,
                        ringR, 1.6f, (ringAlpha << 24) | 0xFFD26A, false);
            }
        }

        float rise = 1f - (1f - totemAge) * (1f - totemAge);
        float pulse = (float) Math.sin(Math.min(1f, totemAge * 2.4f) * Math.PI);
        float totemScale = .72f + pulse * .48f;
        int popAlpha = Math.max(0, Math.min(255, Math.round((1f - totemAge) * 185f * visible)));
        int y = centerY - Math.round(rise * 20f);
        RenderUtil.drawRoundedRect(ctx, centerX - 14, y - 14, 28, 28, 14f,
                (popAlpha << 24) | 0xFFD26A, false);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(centerX, y);
        ctx.getMatrices().scale(totemScale, totemScale);
        ctx.getMatrices().translate(-8f, -8f);
        ctx.drawItem(new ItemStack(Items.TOTEM_OF_UNDYING), 0, 0);
        ctx.drawDeferredElements();
        ctx.getMatrices().popMatrix();
    }

    /** Compact target card adapted to Frost's native HUD renderer. */
    private static void renderQuick(DrawContext ctx, TargetHud hud, PlayerEntity target, long now, float visible,
                                    float health, float max, float ratio, int left, int top, float scale,
                                    int width, int height) {
        MinecraftClient mc = MinecraftClient.getInstance();
        int accent = hud.accentRgb(left + width * .5f, top + height * .5f);
        int alpha = Math.round(255f * visible);
        ctx.getMatrices().pushMatrix();
        ctx.getMatrices().translate(left, top + (1f - visible) * 8f);
        ctx.getMatrices().scale(scale, scale);
        ctx.getMatrices().translate(-left, -top);

        Hud.drawThemedPanel(ctx, left, top, width, height, 9f);
        RenderUtil.drawOutline(ctx, left, top, width, height, 9f, .8f,
                (Math.round(150 * visible) << 24) | accent, false);

        int headX = left + 5, headY = top + 5, headSize = 48;
        RenderUtil.drawRoundedRect(ctx, headX, headY, headSize, headSize, 7f,
                (Math.round(48 * visible) << 24) | accent, false);
        PlayerListEntry entry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(target.getUuid());
        SkinTextures skin = entry == null ? null : entry.getSkinTextures();
        if (skin != null) PlayerSkinDrawer.draw(ctx, skin, headX + 2, headY + 2, headSize - 4, alpha << 24 | 0xFFFFFF);

        int textX = left + 60;
        String name = target.getName().getString();
        if (name.length() > 16) name = name.substring(0, 15) + "…";
        ZenyaFont.drawHeading(ctx, mc.textRenderer, name, textX, top + 7, (alpha << 24) | 0xFFFFFF);
        String detail = String.format(Locale.ROOT, "%.1f HP  •  %.1fm", health, mc.player.distanceTo(target));
        ZenyaFont.drawDetail(ctx, mc.textRenderer, detail, textX, top + 22, (alpha << 24) | 0xC7D0DD);

        int barX = textX, barY = top + 42, barW = width - (barX - left) - 7;
        RenderUtil.drawRoundedRect(ctx, barX, barY, barW, 6, 3f,
                (Math.round(54 * visible) << 24) | 0xFFFFFF, false);
        float smoothRatio = clamp(hud.displayedHealth / max);
        RenderUtil.drawRoundedRect(ctx, barX, barY, Math.max(4, barW * smoothRatio), 6, 3f,
                (Math.round(245 * visible) << 24) | accent, false);
        int markerX = Math.round(barX + Math.max(3, barW * ratio));
        RenderUtil.drawRoundedRect(ctx, markerX - 2, barY - 3, 4, 4, 2f,
                (alpha << 24) | paleTint(accent), false);

        Iterator<Particle> iterator = hud.particles.iterator();
        while (iterator.hasNext()) {
            Particle particle = iterator.next();
            float age = (now - particle.born()) / (float) particle.life();
            if (age >= 1f) { iterator.remove(); continue; }
            float eased = 1f - (1f - age) * (1f - age);
            float fade = (1f - age) * visible;
            float x = headX + headSize * .5f + particle.vx() * eased;
            float y = headY + headSize * .5f + particle.vy() * eased - age * 7f;
            RenderUtil.drawRoundedRect(ctx, x - 1.5f, y - 1.5f, 3f, 3f, 1.5f,
                    (Math.round(210 * fade) << 24) | accent, false);
        }
        drawTotemPop(ctx, hud, now, visible, headX + headSize / 2, headY + headSize / 2);
        ctx.drawDeferredElements();
        ctx.getMatrices().popMatrix();
        Hud.handleExternalElement(Hud.HudElement.TARGET_HUD, left, top, width, height);
    }

    private static int paleTint(int rgb) {
        int r = (rgb >> 16) & 255, g = (rgb >> 8) & 255, b = rgb & 255;
        return ((r + (255 - r) * 3 / 4) << 16) | ((g + (255 - g) * 3 / 4) << 8) | (b + (255 - b) * 3 / 4);
    }

    private static float clamp(float value) { return Math.max(0f, Math.min(1f, value)); }
}
