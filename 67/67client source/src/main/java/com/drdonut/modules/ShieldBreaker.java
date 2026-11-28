package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;

public class ShieldBreaker extends Module {

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "", true));

    public final ModeSetting axePriority = this.addSetting(new ModeSetting("Axe Priority", "", "Best", "Best", "Nearest"));

    public final NumberSetting switchDelay = this.addSetting(new NumberSetting("Switch Delay", "", 150.0, 0.0, 500.0, 10.0));

    private int previousSlot = -1;

    private int switchTimer;

    private boolean pendingSwitchBack;

    public ShieldBreaker() {
        super("Shield Breaker", "Auto-switch to axe when target is blocking", Category.COMBAT);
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
            if (this.pendingSwitchBack) {
                this.switchTimer++;
                int delayTicks = Math.max(1, this.switchDelay.getInt() / 50);
                if (this.switchTimer >= delayTicks) {
                    PlayerInventoryController.selectHotbarSlot(this.previousSlot);
                    this.resetState();
                }
            } else if (client.crosshairTarget != null && client.crosshairTarget.getType() == Type.field_1331 && ((EntityHitResult) client.crosshairTarget).getEntity() instanceof PlayerEntity entity && entity.isBlocking() && !(client.player.getMainHandStack().getItem() instanceof AxeItem)) {
                int axeSlot = this.findAxeSlot(client);
                if (axeSlot != -1) {
                    this.previousSlot = client.player.getInventory().getSelectedSlot();
                    PlayerInventoryController.selectHotbarSlot(axeSlot);
                    client.interactionManager.attackEntity(client.player, entity);
                    client.player.swingHand(Hand.field_5808);
                    if (this.switchBack.get()) {
                        this.pendingSwitchBack = true;
                        this.switchTimer = 0;
                    } else {
                        this.previousSlot = -1;
                    }
                }
            }
        }
    }

    private int findAxeSlot(MinecraftClient client) {
        if (this.axePriority.is("Nearest")) {
            for (int slot = 0; slot < 9; slot++) {
                if (client.player.getInventory().getStack(slot).getItem() instanceof AxeItem) {
                    return slot;
                }
            }
            return -1;
        } else {
            int bestSlot = -1;
            float bestTier = -1.0F;
            for (int slot = 0; slot < 9; slot++) {
                ItemStack stack = client.player.getInventory().getStack(slot);
                if (stack.getItem() instanceof AxeItem) {
                    float tier = this.getAxeTier(stack);
                    if (tier > bestTier) {
                        bestTier = tier;
                        bestSlot = slot;
                    }
                }
            }
            return bestSlot;
        }
    }

    private float getAxeTier(ItemStack stack) {
        if (stack.isOf(Items.field_22025)) {
            return 5.0F;
        } else if (stack.isOf(Items.field_8556)) {
            return 4.0F;
        } else if (stack.isOf(Items.field_8475)) {
            return 3.0F;
        } else if (stack.isOf(Items.field_8825)) {
            return 2.0F;
        } else if (stack.isOf(Items.field_8062)) {
            return 1.0F;
        } else {
            return stack.isOf(Items.field_8406) ? 0.0F : -1.0F;
        }
    }

    private void resetState() {
        this.previousSlot = -1;
        this.switchTimer = 0;
        this.pendingSwitchBack = false;
    }
}
