package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;

public class AutoTotem extends Module {

    public final NumberSetting delay = this.addSetting(new NumberSetting("Delay", "", 4.0, 1.0, 40.0, 1.0));

    public final BoolSetting forceTotem = this.addSetting(new BoolSetting("Force Totem", "", false));

    public final BoolSetting hotbarTotem = this.addSetting(new BoolSetting("Hotbar Totem", "", false));

    public final NumberSetting hotbarSlot = this.addSetting(new NumberSetting("Hotbar Slot", "", 1.0, 1.0, 9.0, 1.0));

    public final NumberSetting hotbarDelay = this.addSetting(new NumberSetting("Hotbar Delay", "", 4.0, 1.0, 40.0, 1.0));

    private int ticksUntilSwap;

    private int totemHotbarSlot = -1;

    public AutoTotem() {
        super("Auto Totem", "Totem to offhand/hotbar — hotbar select + F swap (+ SWAP from main inv when needed)", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        this.ticksUntilSwap = 0;
        this.totemHotbarSlot = -1;
    }

    @Override
    protected void onDisable() {
        this.ticksUntilSwap = 0;
        this.totemHotbarSlot = -1;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null && canRun(client)) {
            this.ticksUntilSwap++;
            int interval = this.hotbarTotem.get() && this.needsHotbarWork(client) && !this.needsOffhandWork(client) ? this.hotbarDelay.getInt() : this.delay.getInt();
            if (this.ticksUntilSwap >= interval) {
                this.ticksUntilSwap = 0;
                ClientPlayerEntity player = client.player;
                int hotbarIndex = this.hotbarSlot.getInt() - 1;
                if (this.hotbarTotem.get() && this.needsHotbarWork(client)) {
                    if (player.getInventory().getStack(hotbarIndex).isOf(Items.field_8288)) {
                        PlayerInventoryController.setSelectedHotbarSlot(hotbarIndex);
                    } else {
                        int mainSlot = findTotemInMainInventory(client);
                        if (mainSlot != -1 && canContainerClick(client)) {
                            PlayerInventoryController.swapWithHotbarSlot(mainSlot, hotbarIndex);
                        }
                    }
                } else if (!this.needsOffhandWork(client)) {
                    this.totemHotbarSlot = -1;
                } else if (!player.getOffHandStack().isOf(Items.field_8288) || this.forceTotem.get()) {
                    int totemSlot = findTotemInHotbar(client);
                    if (totemSlot != -1) {
                        this.totemHotbarSlot = totemSlot;
                        PlayerInventoryController.setSelectedHotbarSlot(totemSlot);
                        if (player.getMainHandStack().isOf(Items.field_8288)) {
                            PlayerInventoryController.swapHands();
                        }
                    } else if (this.totemHotbarSlot >= 0) {
                        PlayerInventoryController.setSelectedHotbarSlot(this.totemHotbarSlot);
                        if (player.getMainHandStack().isOf(Items.field_8288)) {
                            PlayerInventoryController.swapHands();
                            this.totemHotbarSlot = -1;
                        }
                    } else {
                        int mainSlot = findTotemInMainInventory(client);
                        if (mainSlot != -1 && canContainerClick(client)) {
                            int targetSlot = hotbarIndex;
                            if (!this.hotbarTotem.get()) {
                                targetSlot = player.getInventory().getSelectedSlot();
                            }
                            PlayerInventoryController.swapWithHotbarSlot(mainSlot, targetSlot);
                            this.totemHotbarSlot = targetSlot;
                        } else if (player.getMainHandStack().isOf(Items.field_8288)) {
                            PlayerInventoryController.swapHands();
                        }
                    }
                }
            }
        }
    }

    private static boolean canRun(MinecraftClient client) {
        return client.currentScreen == null || client.currentScreen instanceof InventoryScreen;
    }

    private static boolean canContainerClick(MinecraftClient client) {
        return client.currentScreen != null || !isMoving(client);
    }

    private static boolean isMoving(MinecraftClient client) {
        if (client.player == null) {
            return false;
        } else if (!client.options.forwardKey.isPressed() && !client.options.backKey.isPressed() && !client.options.leftKey.isPressed() && !client.options.rightKey.isPressed() && !client.options.jumpKey.isPressed() && !client.player.isSprinting() && !client.player.isSneaking()) {
            double velocityX = client.player.getVelocity().x;
            double velocityZ = client.player.getVelocity().z;
            return velocityX * velocityX + velocityZ * velocityZ > 0.0025;
        } else {
            return true;
        }
    }

    private boolean needsOffhandWork(MinecraftClient client) {
        boolean offhandIsTotem = client.player.getOffHandStack().isOf(Items.field_8288);
        return this.forceTotem.get() || !offhandIsTotem;
    }

    private boolean needsHotbarWork(MinecraftClient client) {
        if (!this.hotbarTotem.get()) {
            return false;
        }
        int hotbarIndex = this.hotbarSlot.getInt() - 1;
        return !client.player.getInventory().getStack(hotbarIndex).isOf(Items.field_8288);
    }

    private static int findTotemInMainInventory(MinecraftClient client) {
        for (int slot = 9; slot < 36; slot++) {
            if (client.player.getInventory().getStack(slot).isOf(Items.field_8288)) {
                return slot;
            }
        }
        return -1;
    }

    private static int findTotemInHotbar(MinecraftClient client) {
        for (int slot = 0; slot < 9; slot++) {
            if (client.player.getInventory().getStack(slot).isOf(Items.field_8288)) {
                return slot;
            }
        }
        return -1;
    }
}
