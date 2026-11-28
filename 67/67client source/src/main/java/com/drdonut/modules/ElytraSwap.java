package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.SlotActionType;
import org.lwjgl.glfw.GLFW;

public class ElytraSwap extends Module {

    public final KeybindSetting activateKey = this.addSetting(new KeybindSetting("Activate Key", "", 71));

    public final NumberSetting swapDelay = this.addSetting(new NumberSetting("Swap Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "", true));

    public final NumberSetting switchBackDelay = this.addSetting(new NumberSetting("Switch Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final BoolSetting moveToSlot = this.addSetting(new BoolSetting("Move To Slot", "", true));

    public final NumberSetting elytraSlot = this.addSetting(new NumberSetting("Elytra Slot", "", 9.0, 1.0, 9.0, 1.0));

    private boolean keyHeldLastTick;

    private boolean wearingElytraAfterSwap;

    private int delayTicks;

    private boolean swapPending;

    private boolean switchBackPending;

    public ElytraSwap() {
        super("Elytra Swap", "Swap between Elytra and Chestplate with a keybind", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        this.resetState();
    }

    @Override
    protected void onDisable() {
        this.resetState();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null) {
            if (this.swapPending) {
                this.delayTicks++;
                if (this.delayTicks >= this.swapDelay.getInt()) {
                    this.performSwap(client);
                    this.swapPending = false;
                    if (this.switchBack.get()) {
                        this.switchBackPending = true;
                        this.delayTicks = 0;
                    }
                }
            } else if (this.switchBackPending) {
                this.delayTicks++;
                if (this.delayTicks >= this.switchBackDelay.getInt()) {
                    this.performSwap(client);
                    this.switchBackPending = false;
                }
            } else {
                int keyCode = this.activateKey.get();
                if (keyCode != -1) {
                    long windowHandle = client.getWindow().getHandle();
                    boolean pressed = keyCode <= 7 ? GLFW.glfwGetMouseButton(windowHandle, keyCode) == 1 : GLFW.glfwGetKey(windowHandle, keyCode) == 1;
                    if (pressed && !this.keyHeldLastTick) {
                        this.swapPending = true;
                        this.delayTicks = 0;
                    }
                    this.keyHeldLastTick = pressed;
                }
            }
        }
    }

    private void performSwap(MinecraftClient client) {
        ItemStack stack = client.player.getEquippedStack(EquipmentSlot.field_6174);
        boolean wearingElytra = stack.isOf(Items.field_8833);
        int targetSlot = -1;
        if (wearingElytra) {
            for (int slot = 0; slot < 36; slot++) {
                ItemStack candidate = client.player.getInventory().getStack(slot);
                EquippableComponent equippable = (EquippableComponent) candidate.get(DataComponentTypes.field_54196);
                if (equippable != null && equippable.comp_3174() == EquipmentSlot.field_6174 && !candidate.isOf(Items.field_8833)) {
                    targetSlot = slot;
                    break;
                }
            }
        } else {
            if (this.moveToSlot.get()) {
                int preferredSlot = this.elytraSlot.getInt() - 1;
                ItemStack preferredStack = client.player.getInventory().getStack(preferredSlot);
                if (preferredStack.isOf(Items.field_8833)) {
                    targetSlot = preferredSlot;
                }
            }
            if (targetSlot == -1) {
                for (int slot = 0; slot < 36; slot++) {
                    if (client.player.getInventory().getStack(slot).isOf(Items.field_8833)) {
                        targetSlot = slot;
                        break;
                    }
                }
            }
        }
        if (targetSlot != -1) {
            int containerSlot = targetSlot < 9 ? targetSlot + 36 : targetSlot;
            int chestSlot = 6;
            client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, containerSlot, 0, SlotActionType.PICKUP, client.player);
            client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, chestSlot, 0, SlotActionType.PICKUP, client.player);
            client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, containerSlot, 0, SlotActionType.PICKUP, client.player);
            this.wearingElytraAfterSwap = !wearingElytra;
        }
    }

    private void resetState() {
        this.keyHeldLastTick = false;
        this.wearingElytraAfterSwap = false;
        this.delayTicks = 0;
        this.swapPending = false;
        this.switchBackPending = false;
    }
}
