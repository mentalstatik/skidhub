package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.Tameable;
import net.minecraft.entity.passive.PassiveEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;

/** Fast falling mace strike driven exclusively by normal input bindings. */
public final class QuickMaceAttack extends Module {
    private static final String OWNER = "quick-mace-attack";

    private final Setting<Float> minFallDistance = new Setting<>("Min Fall Distance", 3.0f, 1.0f, 10.0f);
    private final Setting<Integer> attackDelay = new Setting<>("Attack Delay", 100, 0, 500);
    private final Setting<Float> densityFallDistance = new Setting<>("Density Fall Distance", 7.0f, 1.0f, 20.0f);
    private final Setting<Boolean> targetPlayers = new Setting<>("Target Players", true);
    private final Setting<Boolean> targetMobs = new Setting<>("Target Mobs", false);
    private final Setting<Boolean> shieldSwap = new Setting<>("Shield Swap", false);
    private final Setting<Boolean> autoSwap = new Setting<>("Auto Swap", true);
    private final Setting<Boolean> switchBack = new Setting<>("Switch Back", true);

    private State state = State.IDLE;
    private Entity target;
    private int requestedSlot = -1;
    private int previousSlot = -1;
    private int cooldownTicks;
    private boolean airborne;
    private boolean attackedThisFall;

    private enum State { IDLE, WAIT_AXE_SLOT, AFTER_AXE, WAIT_MACE_SLOT, AFTER_MACE, WAIT_RESTORE }

    public QuickMaceAttack() {
        super("Quick Mace Attack", Category.COMBAT);
        setDescription("Quickly selects the right mace and attacks while falling using keyboard and mouse input.");
        addSetting(minFallDistance);
        addSetting(attackDelay);
        addSetting(densityFallDistance);
        addSetting(targetPlayers);
        addSetting(targetMobs);
        addSetting(shieldSwap);
        addSetting(autoSwap);
        addSetting(switchBack);
    }

    @Override public void onEnable() { reset(); }

    @Override public void onDisable() {
        PvpInputManager.release(OWNER);
        if (previousSlot >= 0 && mc.player != null) PvpInputManager.tapHotbarSlot(OWNER + "-restore", previousSlot);
        reset();
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        updateAirState();
        if (cooldownTicks > 0) cooldownTicks--;

        switch (state) {
            case IDLE -> beginStrike();
            case WAIT_AXE_SLOT -> {
                if (!validTargetUnderCrosshair() || !ensureRequestedSlot()) return;
                PvpInputManager.tapMouse(OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                state = State.AFTER_AXE;
            }
            case AFTER_AXE -> {
                if (!validTargetUnderCrosshair()) { finishStrike(); return; }
                int mace = chooseMaceSlot(mc.player.fallDistance);
                if (mace < 0) { finishStrike(); return; }
                requestSlot(mace);
                state = State.WAIT_MACE_SLOT;
            }
            case WAIT_MACE_SLOT -> {
                if (!validTargetUnderCrosshair() || !ensureRequestedSlot()) return;
                if (cooldownTicks > 0) return;
                PvpInputManager.tapMouse(OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                attackedThisFall = true;
                cooldownTicks = Math.max(1, (int) Math.ceil(attackDelay.getValue() / 50.0));
                state = State.AFTER_MACE;
            }
            case AFTER_MACE -> finishStrike();
            case WAIT_RESTORE -> {
                if (previousSlot < 0 || mc.player.getInventory().getSelectedSlot() == previousSlot) resetCombo();
                else PvpInputManager.tapHotbarSlot(OWNER + "-restore", previousSlot);
            }
        }
    }

    private void beginStrike() {
        if (!airborne || attackedThisFall || cooldownTicks > 0
                || mc.player.getVelocity().y >= -0.1D
                || mc.player.fallDistance < minFallDistance.getValue()) return;
        Entity aimed = crosshairTarget();
        if (!isValidTarget(aimed)) return;
        target = aimed;
        previousSlot = mc.player.getInventory().getSelectedSlot();

        if (shieldSwap.getValue() && aimed instanceof PlayerEntity player && player.isBlocking()) {
            int axe = findAxeSlot();
            if (axe >= 0) {
                requestSlot(axe);
                state = State.WAIT_AXE_SLOT;
                return;
            }
        }
        int mace = autoSwap.getValue() ? chooseMaceSlot(mc.player.fallDistance)
                : (mc.player.getMainHandStack().isOf(Items.MACE) ? previousSlot : -1);
        if (mace < 0) { resetCombo(); return; }
        requestSlot(mace);
        state = State.WAIT_MACE_SLOT;
    }

    private void updateAirState() {
        if (mc.player.isOnGround()) {
            if (airborne) {
                airborne = false;
                attackedThisFall = false;
                if (state != State.IDLE) finishStrike();
            }
        } else {
            if (!airborne) {
                airborne = true;
                attackedThisFall = false;
            }
            // A wind-charge bounce or a fresh elytra climb starts a new valid
            // approach even if the player never touched the ground between hits.
            if (attackedThisFall && mc.player.getVelocity().y > 0.16D) {
                attackedThisFall = false;
                if (state != State.IDLE) finishStrike();
            }
        }
    }

    private void finishStrike() {
        PvpInputManager.release(OWNER);
        target = null;
        requestedSlot = -1;
        if (switchBack.getValue() && previousSlot >= 0
                && mc.player.getInventory().getSelectedSlot() != previousSlot) {
            PvpInputManager.tapHotbarSlot(OWNER + "-restore", previousSlot);
            state = State.WAIT_RESTORE;
        } else resetCombo();
    }

    private void requestSlot(int slot) {
        requestedSlot = slot;
        PvpInputManager.tapHotbarSlot(OWNER, slot);
    }

    private boolean ensureRequestedSlot() {
        if (requestedSlot < 0) return false;
        if (mc.player.getInventory().getSelectedSlot() == requestedSlot) return true;
        PvpInputManager.tapHotbarSlot(OWNER, requestedSlot);
        return false;
    }

    private Entity crosshairTarget() {
        return mc.crosshairTarget instanceof EntityHitResult hit ? hit.getEntity() : null;
    }

    private boolean validTargetUnderCrosshair() {
        return target != null && crosshairTarget() == target && isValidTarget(target);
    }

    private boolean isValidTarget(Entity entity) {
        if (entity == null || entity == mc.player || !(entity instanceof LivingEntity living)
                || !living.isAlive() || mc.player.squaredDistanceTo(entity) >= 20.25D) return false;
        if (entity instanceof PlayerEntity) return targetPlayers.getValue();
        return targetMobs.getValue() && !(entity instanceof PassiveEntity) && !(entity instanceof Tameable);
    }

    private int findAxeSlot() {
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).getItem() instanceof AxeItem) return i;
        return -1;
    }

    private int chooseMaceSlot(double fallDistance) {
        String desired = fallDistance >= densityFallDistance.getValue() ? "density" : "breach";
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (stack.isOf(Items.MACE) && stack.getEnchantments().toString()
                    .toLowerCase(java.util.Locale.ROOT).contains(desired)) return i;
        }
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).isOf(Items.MACE)) return i;
        return -1;
    }

    private void resetCombo() {
        state = State.IDLE;
        target = null;
        requestedSlot = -1;
        previousSlot = -1;
    }

    private void reset() {
        resetCombo();
        cooldownTicks = 0;
        airborne = false;
        attackedThisFall = false;
    }
}
