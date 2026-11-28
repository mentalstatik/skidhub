package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.ItemTags;

/** Manual sword attack replacement: sword -> enchanted mace -> attack -> sword. */
public final class BreachSwap extends Module {
    private static final String OWNER = "breach-swap";
    private static BreachSwap instance;

    private final Setting<Boolean> onlyPlayers = new Setting<>("Only Players", true);
    private final Setting<Boolean> requireCooldown = new Setting<>("Require Cooldown", true);
    private final Setting<Float> cooldownThreshold = new Setting<>("Cooldown Threshold", 0.90f, 0.10f, 1.00f);
    private final Setting<Boolean> returnOriginal = new Setting<>("Return To Original Slot", true);
    private final Setting<Boolean> smartMace = new Setting<>("Smart Mace", true);
    private final Setting<Boolean> preferDensity = new Setting<>("Prefer Density While Falling", true);
    private final Setting<Boolean> breachFallback = new Setting<>("Breach Fallback", true);
    private final Setting<Boolean> swingHand = new Setting<>("Swing Hand", true);
    private final Setting<Integer> swapDelay = new Setting<>("Swap Delay", 0, 0, 5);
    private final Setting<Integer> restoreDelay = new Setting<>("Restore Delay", 1, 1, 5);

    private State state = State.IDLE;
    private Entity target;
    private int originalSlot = -1;
    private int maceSlot = -1;
    private int waitTicks;
    private boolean queuedAttack;

    private enum State { IDLE, WAIT_MACE, WAIT_ATTACK, WAIT_RESTORE }

    public BreachSwap() {
        super("Breach Swap", Category.COMBAT);
        setDescription("Temporarily uses the correct enchanted mace for a normal manual sword attack");
        addSetting(onlyPlayers); addSetting(requireCooldown); addSetting(cooldownThreshold);
        addSetting(returnOriginal); addSetting(smartMace); addSetting(preferDensity);
        addSetting(breachFallback); addSetting(swingHand); addSetting(swapDelay); addSetting(restoreDelay);
        instance = this;
    }

    public static boolean interceptManualAttack(Entity attacked) {
        return instance != null && instance.isEnabled() && instance.beginSwap(attacked);
    }

    /** Called by the attack hook for the one mouse press queued by this module. */
    public static boolean consumeQueuedAttack() {
        if (instance == null || !instance.queuedAttack) return false;
        instance.queuedAttack = false;
        instance.state = State.WAIT_RESTORE;
        instance.waitTicks = instance.restoreDelay.getValue();
        return true;
    }

    private boolean beginSwap(Entity attacked) {
        if (state != State.IDLE || queuedAttack || mc.player == null || mc.world == null
                || mc.currentScreen != null || mc.interactionManager == null) return false;
        if (!mc.player.getMainHandStack().isIn(ItemTags.SWORDS) || mc.player.isUsingItem()) return false;
        if (!isValidTarget(attacked)) return false;
        if (requireCooldown.getValue()
                && mc.player.getAttackCooldownProgress(0.0f) < cooldownThreshold.getValue()) return false;

        boolean densityAttack = smartMace.getValue() && preferDensity.getValue() && shouldUseDensity();
        int selected = densityAttack ? findDensityMace() : findBreachMace();
        if (selected < 0 && densityAttack && breachFallback.getValue()) selected = findBreachMace();
        if (selected < 0) return false;

        originalSlot = mc.player.getInventory().getSelectedSlot();
        maceSlot = selected;
        target = attacked;
        waitTicks = swapDelay.getValue();
        state = State.WAIT_MACE;
        PvpInputManager.tapHotbarSlot(OWNER, maceSlot);
        return true;
    }

    @Override
    public void onTick() {
        if (state == State.IDLE || mc.player == null || mc.world == null || mc.currentScreen != null) return;
        if (waitTicks > 0) { waitTicks--; return; }
        switch (state) {
            case WAIT_MACE -> {
                if (!isValidTarget(target)) { restoreNow(); return; }
                if (mc.player.getInventory().getSelectedSlot() != maceSlot) {
                    PvpInputManager.tapHotbarSlot(OWNER, maceSlot);
                    return;
                }
                if (swingHand.getValue()) {
                    queuedAttack = true;
                    state = State.WAIT_ATTACK;
                    PvpInputManager.tapMouse(OWNER, PvpInputManager.MouseButton.ATTACK, 1);
                } else {
                    mc.interactionManager.attackEntity(mc.player, target);
                    state = State.WAIT_RESTORE;
                    waitTicks = restoreDelay.getValue();
                }
            }
            case WAIT_ATTACK -> {
                // If another screen/state consumed the queued click, fail safe back to the sword.
                if (!queuedAttack) return;
                if (!isValidTarget(target)) restoreNow();
            }
            case WAIT_RESTORE -> restoreNow();
            default -> { }
        }
    }

    private boolean isValidTarget(Entity entity) {
        if (entity == null || entity == mc.player || !entity.isAlive()) return false;
        if (onlyPlayers.getValue()) return entity instanceof PlayerEntity player && !player.isSpectator();
        return entity instanceof LivingEntity;
    }

    private boolean shouldUseDensity() {
        return !mc.player.isOnGround() && mc.player.getVelocity().y < -0.08D
                && mc.player.fallDistance >= 1.5f;
    }

    private int findBreachMace() { return findBestMace(Enchantments.BREACH); }
    private int findDensityMace() { return findBestMace(Enchantments.DENSITY); }

    private int findBestMace(RegistryKey<Enchantment> enchantment) {
        int bestSlot = -1;
        int bestLevel = 0;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (!stack.isOf(Items.MACE)) continue;
            int level = getEnchantmentLevel(stack, enchantment);
            if (level > bestLevel) { bestLevel = level; bestSlot = slot; }
        }
        return bestSlot;
    }

    private int getEnchantmentLevel(ItemStack stack, RegistryKey<Enchantment> key) {
        for (RegistryEntry<Enchantment> entry : stack.getEnchantments().getEnchantments()) {
            if (entry.matchesKey(key)) return stack.getEnchantments().getLevel(entry);
        }
        return 0;
    }

    private void restoreNow() {
        queuedAttack = false;
        if (returnOriginal.getValue() && originalSlot >= 0 && mc.player != null
                && mc.player.getInventory().getSelectedSlot() != originalSlot) {
            PvpInputManager.tapHotbarSlot(OWNER + "-restore", originalSlot);
        }
        PvpInputManager.release(OWNER);
        state = State.IDLE;
        target = null;
        originalSlot = -1;
        maceSlot = -1;
        waitTicks = 0;
    }

    @Override public void onEnable() { restoreNow(); }
    @Override public void onDisable() { restoreNow(); super.onDisable(); }
    @Override public void onWorldChange() { state = State.IDLE; target = null; queuedAttack = false; }
}
