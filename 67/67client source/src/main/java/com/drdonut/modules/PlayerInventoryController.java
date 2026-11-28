package com.drdonut.modules;

import java.nio.charset.StandardCharsets;
import java.util.function.Predicate;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.UpdateSelectedSlotC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;

public final class PlayerInventoryController {

    private PlayerInventoryController() {
    }

    private static MinecraftClient client() {
        return MinecraftClient.getInstance();
    }

    public static int toContainerSlot(int hotbarSlot) {
        return hotbarSlot < 9 ? hotbarSlot + 36 : hotbarSlot;
    }

    public static void setSelectedHotbarSlot(int slot) {
        MinecraftClient client = client();
        if (slot >= 0 && slot <= 8 && client.player != null && client.player.getInventory().getSelectedSlot() != slot) {
            client.player.getInventory().setSelectedSlot(slot);
            if (client.getNetworkHandler() != null) {
                client.getNetworkHandler().sendPacket(new UpdateSelectedSlotC2SPacket(slot));
            }
        }
    }

    public static void swapHands() {
        MinecraftClient client = client();
        if (client.player != null && client.getNetworkHandler() != null) {
            client.getNetworkHandler().sendPacket(new PlayerActionC2SPacket(Action.field_12969, BlockPos.ORIGIN, Direction.field_11033));
        }
    }

    public static void swapWithHotbarSlot(int hotbarSlot, int button) {
        MinecraftClient client = client();
        if (client.player != null && client.interactionManager != null && hotbarSlot >= 9 && hotbarSlot <= 35 && button >= 0 && button <= 8) {
            client.interactionManager.clickSlot(client.player.currentScreenHandler.syncId, toContainerSlot(hotbarSlot), button, SlotActionType.SWAP, client.player);
        }
    }

    public static void selectHotbarSlot(int slot) {
        setSelectedHotbarSlot(slot);
    }

    public static Hand findHandWithItem(Item item) {
        ClientPlayerEntity entity = client().player;
        if (entity == null) {
            return null;
        } else if (entity.getMainHandStack().isOf(item)) {
            return Hand.field_5808;
        } else {
            return entity.getOffHandStack().isOf(item) ? Hand.field_5810 : null;
        }
    }

    public static int findHotbarSlot(Item item) {
        ClientPlayerEntity player = client().player;
        if (player == null) {
            return -1;
        }
        for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
            if (player.getInventory().getStack(hotbarSlot).isOf(item)) {
                return hotbarSlot;
            }
        }
        return -1;
    }

    public static int findInventorySlot(Item item) {
        ClientPlayerEntity player = client().player;
        if (player == null) {
            return -1;
        }
        for (int slot = 0; slot < 36; slot++) {
            if (player.getInventory().getStack(slot).isOf(item)) {
                return slot;
            }
        }
        return -1;
    }

    public static boolean selectItemFromHotbar(Item item) {
        int slot = findHotbarSlot(item);
        if (slot < 0) {
            return false;
        }
        setSelectedHotbarSlot(slot);
        return true;
    }

    public static boolean selectMatchingHotbarItem(Predicate<ItemStack> predicate) {
        ClientPlayerEntity player = client().player;
        if (player == null) {
            return false;
        }
        for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
            if (predicate.test(player.getInventory().getStack(hotbarSlot))) {
                setSelectedHotbarSlot(hotbarSlot);
                return true;
            }
        }
        return false;
    }

    public static int findEmptyHotbarSlot() {
        ClientPlayerEntity player = client().player;
        if (player == null) {
            return -1;
        }
        for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
            if (player.getInventory().getStack(hotbarSlot).isEmpty()) {
                return hotbarSlot;
            }
        }
        return -1;
    }
}
