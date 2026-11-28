package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import com.zenya.utils.rotation.Rotation;
import com.zenya.utils.rotation.RotationUtils;

/** Performs a mace attack only during a real falling/elytra impact window. */
public final class AutoLegitMace extends Module {
    private final Setting<Float> range = new Setting<>("Range", 4.5f, 1.0f, 6.0f);
    private final Setting<Float> minimumFall = new Setting<>("Minimum Fall", 3.0f, 1.0f, 10.0f);
    private final Setting<Boolean> elytraOnly = new Setting<>("Elytra Only", false);
    private final Setting<Boolean> switchBack = new Setting<>("Switch Back", true);
    private final Setting<Boolean> stickyAim = new Setting<>("Sticky Aim", true);
    private int previousSlot = -1;
    private int cooldown;
    private int restoreDelay;
    private PlayerEntity stickyTarget;

    public AutoLegitMace() {
        super("Auto Legit Mace", Category.COMBAT);
        setDescription("Tracks a player and attacks with a Wind Burst mace during a falling impact");
        addSetting(range); addSetting(minimumFall); addSetting(elytraOnly); addSetting(switchBack); addSetting(stickyAim);
    }

    @Override public void onEnable() { previousSlot = -1; cooldown = 0; restoreDelay = 0; stickyTarget = null; }
    @Override public void onDisable() { stickyTarget = null; restoreSlot(); }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null || mc.interactionManager == null) return;
        updateStickyAim();
        if (restoreDelay > 0 && --restoreDelay == 0) restoreSlot();
        if (cooldown > 0) { cooldown--; return; }
        if (elytraOnly.getValue() && !mc.player.isGliding()) return;
        if (mc.player.isOnGround() || mc.player.getVelocity().y >= 0 || mc.player.fallDistance < minimumFall.getValue()) return;
        if (!(mc.crosshairTarget instanceof EntityHitResult hit) || !(hit.getEntity() instanceof PlayerEntity target) || target == mc.player || target.isDead()) return;
        if (mc.player.distanceTo(target) > range.getValue()) return;
        int maceSlot = findWindBurstMace();
        if (maceSlot < 0) return;
        if (!hasEnchantment(mc.player.getMainHandStack(), Enchantments.WIND_BURST)) {
            previousSlot = mc.player.getInventory().getSelectedSlot();
            PvpInputManager.tapHotbarSlot("auto-legit-mace-select", maceSlot);
        }
        PvpInputManager.tapMouse("auto-legit-mace", PvpInputManager.MouseButton.ATTACK, 1);
        cooldown = 8;
        // Keep the mace selected until vanilla consumes the queued mouse event.
        if (switchBack.getValue()) restoreDelay = 2;
    }

    private void updateStickyAim() {
        if (!stickyAim.getValue()) { stickyTarget = null; return; }
        boolean aerialApproach = mc.player.isGliding() || !mc.player.isOnGround()
                && (Math.abs(mc.player.getVelocity().y) > 0.16 || mc.player.fallDistance > 0.5f);
        if (!aerialApproach) { stickyTarget = null; return; }
        if (!validStickyTarget(stickyTarget)) stickyTarget = findStickyTarget();
        if (stickyTarget == null) return;
        Vec3d predicted = stickyTarget.getVelocity().multiply(1.35);
        Vec3d point = new Vec3d(stickyTarget.getX(),
                stickyTarget.getBoundingBox().minY + stickyTarget.getHeight() * 0.66, stickyTarget.getZ()).add(predicted);
        Rotation wanted = RotationUtils.getDirection(mc.player, point);
        float yawDelta = MathHelper.wrapDegrees((float)wanted.yaw() - mc.player.getYaw());
        float pitchDelta = (float)wanted.pitch() - mc.player.getPitch();
        float closingBoost = MathHelper.clamp((float) (1.0 - mc.player.distanceTo(stickyTarget) / (range.getValue() + 2.0)), 0f, 1f);
        mc.player.setYaw(mc.player.getYaw() + yawDelta * (0.38f + closingBoost * 0.30f));
        mc.player.setPitch(MathHelper.clamp(mc.player.getPitch() + pitchDelta * (0.34f + closingBoost * 0.28f), -90f, 90f));
    }

    private PlayerEntity findStickyTarget() {
        PlayerEntity best = null;
        double bestScore = Double.MAX_VALUE;
        for (PlayerEntity player : mc.world.getPlayers()) {
            if (!validStickyTarget(player)) continue;
            double score = mc.player.squaredDistanceTo(player) + Math.max(0.0, player.getY() - mc.player.getY()) * 8.0;
            if (score < bestScore) { bestScore = score; best = player; }
        }
        return best;
    }

    private boolean validStickyTarget(PlayerEntity player) {
        return player != null && player != mc.player && player.isAlive() && !player.isSpectator()
                && mc.player.distanceTo(player) <= range.getValue() + 2.0f && mc.player.canSee(player)
                && player.getY() <= mc.player.getY() + 1.5;
    }

    private int findWindBurstMace() {
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (stack.isOf(Items.MACE) && hasEnchantment(stack, Enchantments.WIND_BURST)) return slot;
        }
        return -1;
    }

    private static boolean hasEnchantment(ItemStack stack, RegistryKey<Enchantment> key) {
        if (stack == null || stack.isEmpty()) return false;
        for (RegistryEntry<Enchantment> entry : stack.getEnchantments().getEnchantments()) {
            if (entry.matchesKey(key) && stack.getEnchantments().getLevel(entry) > 0) return true;
        }
        return false;
    }

    private void restoreSlot() {
        if (previousSlot >= 0 && mc.player != null) {
            PvpInputManager.tapHotbarSlot("auto-legit-mace-restore", previousSlot);
            previousSlot = -1;
        }
        restoreDelay = 0;
    }
}
