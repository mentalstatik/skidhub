package com.zenya.module.modules.combat;

import com.zenya.mixin.MinecraftClientAccessor;
import com.zenya.module.ActivatableModule;
import com.zenya.module.Category;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.BowItem;
import net.minecraft.item.CrossbowItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.item.ShieldItem;
import net.minecraft.item.TridentItem;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.HealthUpdateS2CPacket;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public final class AnchorMacro extends ActivatableModule {
    public static AnchorMacro instance;
    private final Setting<Float> switchDelay = new Setting<>("Switch Delay", 0.0F, 0.0F, 20.0F);
    private final Setting<Float> glowstoneDelay = new Setting<>("Glowstone Delay", 0.0F, 0.0F, 20.0F);
    private final Setting<Float> explodeDelay = new Setting<>("Explode Delay", 0.0F, 0.0F, 20.0F);
    private final Setting<Float> totemSlot = new Setting<>("Totem Slot", 1.0F, 1.0F, 9.0F);
    private final Setting<Boolean> totemSwitch = new Setting<>("Totem Switch", true);
    private final Setting<Boolean> instaPop = new Setting<>("Insta Pop", false);
    private final Setting<Boolean> switchBack = new Setting<>("Switch Back", false);
    private int switchCounter;
    private int glowstoneDelayCounter;
    private int explodeDelayCounter;
    private boolean waitingForPop;

    public AnchorMacro() {
        super("Auto Anchor", Category.COMBAT);
        instance = this;
        addSetting(switchDelay);
        addSetting(glowstoneDelay);
        addSetting(explodeDelay);
        addSetting(totemSlot);
        addSetting(totemSwitch);
        addSetting(instaPop);
        addSetting(switchBack);
    }

    @Override
    public void onEnable() {
        resetCounters();
        waitingForPop = false;
        super.onEnable();
    }

    @Override
    public void onDisable() {
        PvpInputManager.release("anchor-macro");
        resetCounters();
        waitingForPop = false;
        super.onDisable();
    }

    public static boolean capturesUseInput() {
        if (instance == null || !instance.isEnabled() || mc.currentScreen != null
                || mc.player == null || mc.world == null || instance.hasProtectedUseItem()) return false;
        return mc.crosshairTarget instanceof BlockHitResult hit
                && mc.world.getBlockState(hit.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR);
    }

    public static void prepareFastInputTick() {
        if (instance == null || !instance.isEnabled() || !instance.instaPop.getValue()
                || mc.player == null || mc.world == null || mc.currentScreen != null
                || !instance.isRightClickHeld() || instance.hasProtectedUseItem()
                || !(mc.crosshairTarget instanceof BlockHitResult hit)
                || !mc.world.getBlockState(hit.getBlockPos()).isOf(Blocks.RESPAWN_ANCHOR)) return;

        BlockState state = mc.world.getBlockState(hit.getBlockPos());
        PvpInputManager.suppressKey("anchor-macro", mc.options.useKey, 2);
        ((MinecraftClientAccessor) mc).zenya$setItemUseCooldown(0);
        if (state.get(RespawnAnchorBlock.CHARGES) == 0) {
            int glowstoneSlot = instance.findItemSlot(Items.GLOWSTONE);
            if (glowstoneSlot == -1) return;
            if (mc.player.getInventory().getSelectedSlot() != glowstoneSlot)
                PvpInputManager.tapHotbarSlot("anchor-macro", glowstoneSlot);
            PvpInputManager.tapMouseClicks("anchor-macro", PvpInputManager.MouseButton.USE, 1);
            return;
        }

        int popSlot = instance.totemSwitch.getValue()
                ? Math.max(0, Math.min(8, instance.totemSlot.getValue().intValue() - 1))
                : instance.findNonGlowstoneSlot();
        if (popSlot == -1) return;
        if (mc.player.getInventory().getSelectedSlot() != popSlot)
            PvpInputManager.tapHotbarSlot("anchor-macro", popSlot);
        PvpInputManager.tapMouseClicks("anchor-macro", PvpInputManager.MouseButton.USE, 1);
        if (instance.switchBack.getValue()) instance.waitingForPop = true;
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (switchBack.getValue() && waitingForPop && packet instanceof HealthUpdateS2CPacket) {
            waitingForPop = false;
            if (mc.player != null) {
                int anchorSlot = findItemSlot(Items.RESPAWN_ANCHOR);
                if (anchorSlot != -1) PvpInputManager.tapHotbarSlot("anchor-macro", anchorSlot);
            }
        }
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.currentScreen != null) return;
        if (instaPop.getValue() || isShieldOrFoodActive() || hasProtectedUseItem()) return;
        if (!isRightClickHeld()) {
            resetCounters();
            return;
        }
        PvpInputManager.suppressKey("anchor-macro", mc.options.useKey, 2);
        handleAnchorInteraction();
    }

    private boolean isShieldOrFoodActive() {
        boolean food = mc.player.getMainHandStack().getItem().getComponents().contains(DataComponentTypes.FOOD)
                || mc.player.getOffHandStack().getItem().getComponents().contains(DataComponentTypes.FOOD);
        boolean shield = mc.player.getMainHandStack().getItem() instanceof ShieldItem
                || mc.player.getOffHandStack().getItem() instanceof ShieldItem;
        return (food || shield) && isRightClickHeld();
    }

    private boolean isRightClickHeld() {
        return mc.getWindow() != null
                && GLFW.glfwGetMouseButton(mc.getWindow().getHandle(), GLFW.GLFW_MOUSE_BUTTON_RIGHT) == GLFW.GLFW_PRESS;
    }

    private void handleAnchorInteraction() {
        if (!(mc.crosshairTarget instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) return;
        BlockState state = mc.world.getBlockState(hit.getBlockPos());
        if (!state.isOf(Blocks.RESPAWN_ANCHOR)) return;
        if (state.get(RespawnAnchorBlock.CHARGES) == 0) placeGlowstone(hit);
        else explodeAnchor(hit);
    }

    private void placeGlowstone(BlockHitResult hit) {
        if (!mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
            if (switchCounter < switchDelay.getValue().intValue()) { switchCounter++; return; }
            switchCounter = 0;
            if (!swapToItem(Items.GLOWSTONE)) return;
        }
        if (mc.player.getMainHandStack().isOf(Items.GLOWSTONE)) {
            if (glowstoneDelayCounter < glowstoneDelay.getValue().intValue()) { glowstoneDelayCounter++; return; }
            glowstoneDelayCounter = 0;
            interactWith(hit);
            com.zenya.module.modules.client.Hud.pushDetectionNotification(
                    "Anchor Charged", "Glowstone placed", Items.GLOWSTONE);
        }
    }

    private void explodeAnchor(BlockHitResult hit) {
        int selectedSlot = totemSwitch.getValue()
                ? Math.max(0, Math.min(8, totemSlot.getValue().intValue() - 1))
                : findNonGlowstoneSlot();
        if (selectedSlot == -1) return;
        if (mc.player.getInventory().getSelectedSlot() != selectedSlot) {
            if (switchCounter < switchDelay.getValue().intValue()) { switchCounter++; return; }
            switchCounter = 0;
            PvpInputManager.tapHotbarSlot("anchor-macro", selectedSlot);
            return;
        }
        if (explodeDelayCounter < explodeDelay.getValue().intValue()) { explodeDelayCounter++; return; }
        explodeDelayCounter = 0;
        interactWith(hit);
        com.zenya.module.modules.client.Hud.pushDetectionNotification(
                "Anchor Popped", "Respawn anchor exploded", Items.RESPAWN_ANCHOR);
        if (switchBack.getValue()) waitingForPop = true;
    }

    private int findItemSlot(Item item) {
        for (int slot = 0; slot < 9; slot++)
            if (mc.player.getInventory().getStack(slot).isOf(item)) return slot;
        return -1;
    }

    private boolean swapToItem(Item item) {
        int slot = findItemSlot(item);
        if (slot == -1) return false;
        PvpInputManager.tapHotbarSlot("anchor-macro", slot);
        return true;
    }

    private void interactWith(BlockHitResult hit) {
        PvpInputManager.tapMouse("anchor-macro", PvpInputManager.MouseButton.USE);
    }

    private boolean hasProtectedUseItem() {
        if (mc.player == null) return false;
        Item main = mc.player.getMainHandStack().getItem();
        Item off = mc.player.getOffHandStack().getItem();
        return main instanceof TridentItem || off instanceof TridentItem
                || main instanceof BowItem || off instanceof BowItem
                || main instanceof CrossbowItem || off instanceof CrossbowItem;
    }

    private int findNonGlowstoneSlot() {
        int current = mc.player.getInventory().getSelectedSlot();
        if (!mc.player.getInventory().getStack(current).isOf(Items.GLOWSTONE)) return current;
        for (int slot = 0; slot < 9; slot++)
            if (!mc.player.getInventory().getStack(slot).isOf(Items.GLOWSTONE)
                    && !mc.player.getInventory().getStack(slot).isEmpty()) return slot;
        return -1;
    }

    private void resetCounters() {
        switchCounter = 0;
        glowstoneDelayCounter = 0;
        explodeDelayCounter = 0;
    }
}
