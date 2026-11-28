package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ShieldItem;
import net.minecraft.util.hit.EntityHitResult;

/** Shield breaker driven by hotbar-key and left-mouse binding events. */
public final class ShieldBreaker extends Module {
    private static final String OWNER = "shield-breaker-v2";
    private final Setting<Float> range = new Setting<>("Range", 4.5f, 1.0f, 6.0f);
    private final Setting<Boolean> autoSwitch = new Setting<>("Auto Switch", true);
    private final Setting<Boolean> switchBack = new Setting<>("Switch Back", true);
    private State state = State.IDLE;
    private Entity target;
    private int axeSlot = -1;
    private int previousSlot = -1;
    private int cooldownTicks;

    private enum State { IDLE, WAIT_AXE_SLOT, WAIT_ATTACK, ATTACK_SENT, WAIT_RESTORE }

    public ShieldBreaker() {
        super("Shield Breaker V2", Category.COMBAT);
        setDescription("Breaks the shield under your crosshair using ticked keyboard and mouse input.");
        addSetting(range);
        addSetting(autoSwitch);
        addSetting(switchBack);
    }

    @Override public void onEnable() { reset(); }
    @Override public void onDisable() { PvpInputManager.release(OWNER); reset(); }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        if (cooldownTicks > 0) { cooldownTicks--; return; }
        switch (state) {
            case IDLE -> acquireTarget();
            case WAIT_AXE_SLOT -> {
                if (!isStillBlockingTarget()) { finish(); return; }
                if (mc.player.getInventory().getSelectedSlot() != axeSlot) {
                    selectAxe();
                    return;
                }
                state = State.WAIT_ATTACK;
            }
            case WAIT_ATTACK -> {
                if (!isStillBlockingTarget()) { finish(); return; }
                PvpInputManager.tapMouse(OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                // Keep the axe selected through the tick in which vanilla
                // consumes the normal attack binding, then restore the weapon.
                cooldownTicks = 1;
                state = State.ATTACK_SENT;
            }
            case ATTACK_SENT -> {
                if (switchBack.getValue() && previousSlot >= 0 && previousSlot != axeSlot) {
                    PvpInputManager.tapHotbarSlot(OWNER + "-restore", previousSlot);
                    state = State.WAIT_RESTORE;
                } else finish();
            }
            case WAIT_RESTORE -> {
                if (previousSlot < 0 || mc.player.getInventory().getSelectedSlot() == previousSlot) finish();
                else PvpInputManager.tapHotbarSlot(OWNER + "-restore", previousSlot);
            }
        }
    }

    private void acquireTarget() {
        Entity aimed = crosshairEntity();
        if (!(aimed instanceof PlayerEntity player) || !isShieldRaised(player)
                || mc.player.distanceTo(aimed) > range.getValue()) return;
        target = aimed;
        previousSlot = mc.player.getInventory().getSelectedSlot();
        if (mc.player.getMainHandStack().getItem() instanceof AxeItem) {
            axeSlot = previousSlot;
            state = State.WAIT_ATTACK;
            return;
        }
        if (!autoSwitch.getValue()) { finish(); return; }
        axeSlot = findAxeSlot();
        if (axeSlot < 0) { finish(); return; }
        selectAxe();
        state = State.WAIT_AXE_SLOT;
    }

    private Entity crosshairEntity() {
        if (mc.crosshairTarget instanceof EntityHitResult hit) return hit.getEntity();
        return mc.targetedEntity;
    }

    private boolean isStillBlockingTarget() {
        return target != null && crosshairEntity() == target && target.isAlive()
                && target instanceof PlayerEntity player && isShieldRaised(player)
                && mc.player.distanceTo(target) <= range.getValue();
    }

    private static boolean isShieldRaised(PlayerEntity player) {
        return player.isBlocking() || player.isUsingItem()
                && player.getActiveItem().getItem() instanceof ShieldItem;
    }

    private void selectAxe() {
        if (axeSlot < 0 || axeSlot > 8) return;
        // Drive the configured number-key binding and apply the same local
        // selected-slot result immediately. Vanilla then synchronizes it in
        // its normal player tick before the attack input is consumed.
        PvpInputManager.tapHotbarSlot(OWNER, axeSlot);
        mc.player.getInventory().setSelectedSlot(axeSlot);
    }

    private int findAxeSlot() {
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).getItem() instanceof AxeItem) return i;
        return -1;
    }

    private void finish() {
        PvpInputManager.release(OWNER);
        state = State.IDLE;
        target = null;
        axeSlot = -1;
        previousSlot = -1;
    }

    private void reset() {
        state = State.IDLE;
        target = null;
        axeSlot = -1;
        previousSlot = -1;
        cooldownTicks = 0;
    }
}
