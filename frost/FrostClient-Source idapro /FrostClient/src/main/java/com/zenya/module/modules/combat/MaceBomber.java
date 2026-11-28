package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.enchantment.Enchantment;

/** Tick-driven axe-then-mace combo using only normal keyboard/mouse bindings. */
public final class MaceBomber extends Module {
    private static final String INPUT_OWNER = "mace-bomber";
    private final Setting<Float> minFallDistance = new Setting<>("Min Fall Distance", 1.5f, 0f, 10f);
    private final Setting<Integer> cooldown = new Setting<>("Cooldown", 0, 0, 20);
    private int cooldownTicks;
    private int stateTicks;
    private int requestedSlot = -1;
    private State state = State.IDLE;
    private PlayerEntity target;

    private enum State { IDLE, WAIT_AXE_SLOT, WAIT_AXE_ATTACK, WAIT_MACE_SLOT, WAIT_MACE_ATTACK }

    public MaceBomber() {
        super("Mace Bomber", Category.COMBAT);
        setDescription("Strikes a blocking player with an axe, then follows with a mace while falling");
        addSetting(minFallDistance);
        addSetting(cooldown);
    }

    @Override public void onEnable() { resetState(); }
    @Override public void onDisable() { PvpInputManager.release(INPUT_OWNER); resetState(); }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null || mc.currentScreen != null) return;
        if (cooldownTicks > 0) { cooldownTicks--; return; }
        if (stateTicks > 0) { stateTicks--; return; }

        switch (state) {
            case IDLE -> beginCombo();
            case WAIT_AXE_SLOT -> {
                if (!validCrosshairTarget()) { startCooldown(); return; }
                if (!selectedSlotReady()) { requestSlot(requestedSlot); return; }
                PvpInputManager.tapMouse(INPUT_OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                state = State.WAIT_AXE_ATTACK;
                stateTicks = 0;
            }
            case WAIT_AXE_ATTACK -> {
                if (!validCrosshairTarget()) { startCooldown(); return; }
                int mace = findMaceSlot();
                if (mace < 0) { startCooldown(); return; }
                requestSlot(mace);
                state = State.WAIT_MACE_SLOT;
                stateTicks = 0;
            }
            case WAIT_MACE_SLOT -> {
                if (!validCrosshairTarget()) { startCooldown(); return; }
                if (!selectedSlotReady()) { requestSlot(requestedSlot); return; }
                // Attack is a normal left-mouse binding press. Vanilla owns
                // hit detection, cooldown handling, swing, and networking.
                PvpInputManager.tapMouse(INPUT_OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                state = State.WAIT_MACE_ATTACK;
                stateTicks = 0;
            }
            case WAIT_MACE_ATTACK -> startCooldown();
        }
    }

    private void beginCombo() {
        if (mc.player.fallDistance < minFallDistance.getValue()) return;
        PlayerEntity player = crosshairPlayer();
        if (player == null) return;
        target = player;
        if (player.isBlocking()) {
            int axe = findAxeSlot();
            if (axe >= 0) {
                requestSlot(axe);
                state = State.WAIT_AXE_SLOT;
                stateTicks = 0;
                return;
            }
        }
        int mace = findMaceSlot();
        if (mace < 0) { startCooldown(); return; }
        requestSlot(mace);
        state = State.WAIT_MACE_SLOT;
        stateTicks = 0;
    }

    private PlayerEntity crosshairPlayer() {
        if (!(mc.crosshairTarget instanceof EntityHitResult hit)
                || !(hit.getEntity() instanceof PlayerEntity player)
                || player == mc.player || !player.isAlive()
                || mc.player.squaredDistanceTo(player) >= 20.25D) return null;
        return player;
    }

    private boolean validCrosshairTarget() {
        PlayerEntity aimed = crosshairPlayer();
        return target != null && aimed == target;
    }

    private void requestSlot(int slot) {
        requestedSlot = slot;
        PvpInputManager.tapHotbarSlot(INPUT_OWNER, slot);
    }

    private boolean selectedSlotReady() {
        return requestedSlot >= 0 && mc.player.getInventory().getSelectedSlot() == requestedSlot;
    }

    private int findAxeSlot() {
        for (int i = 0; i < 9; i++) if (mc.player.getInventory().getStack(i).getItem() instanceof AxeItem) return i;
        return -1;
    }

    private int findMaceSlot() {
        int bestSlot = -1;
        int bestLevel = 0;
        for (int i = 0; i < 9; i++) {
            ItemStack stack = mc.player.getInventory().getStack(i);
            if (!stack.isOf(Items.MACE)) continue;
            int level = enchantmentLevel(stack, Enchantments.BREACH);
            if (level > bestLevel) { bestLevel = level; bestSlot = i; }
        }
        return bestSlot;
    }

    private int enchantmentLevel(ItemStack stack, net.minecraft.registry.RegistryKey<Enchantment> key) {
        for (RegistryEntry<Enchantment> enchantment : stack.getEnchantments().getEnchantments()) {
            if (enchantment.matchesKey(key)) return stack.getEnchantments().getLevel(enchantment);
        }
        return 0;
    }

    private void startCooldown() {
        PvpInputManager.release(INPUT_OWNER);
        state = State.IDLE;
        target = null;
        requestedSlot = -1;
        stateTicks = 0;
        cooldownTicks = cooldown.getValue();
    }

    private void resetState() {
        state = State.IDLE;
        target = null;
        requestedSlot = -1;
        stateTicks = 0;
        cooldownTicks = 0;
    }
}
