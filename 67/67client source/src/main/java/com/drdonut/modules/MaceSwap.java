package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;
import org.lwjgl.glfw.GLFW;

public class MaceSwap extends Module {

    public final BoolSetting windBurst = this.addSetting(new BoolSetting("Wind Burst", "", true));

    public final BoolSetting breach = this.addSetting(new BoolSetting("Breach", "", true));

    public final BoolSetting onlySword = this.addSetting(new BoolSetting("Only Sword", "", false));

    public final BoolSetting onlyAxe = this.addSetting(new BoolSetting("Only Axe", "", false));

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "", true));

    public final NumberSetting switchDelay = this.addSetting(new NumberSetting("Switch Delay", "", 0.0, 0.0, 20.0, 1.0));

    private int previousSlot = -1;

    private int switchBackTicks;

    private boolean switchBackPending;

    private boolean attackedWithMace;

    public MaceSwap() {
        super("Mace Swap", "Switches to mace when attacking", Category.COMBAT);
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
            if (this.switchBackPending) {
                this.switchBackTicks++;
                if (this.switchBackTicks >= this.switchDelay.getInt()) {
                    PlayerInventoryController.selectHotbarSlot(this.previousSlot);
                    this.resetState();
                }
            } else {
                long value = client.getWindow().getHandle();
                boolean flag = GLFW.glfwGetMouseButton(value, 0) == 1;
                if (flag && client.currentScreen == null && client.crosshairTarget != null && client.crosshairTarget.getType() == Type.field_1331 && !(client.player.getAttackCooldownProgress(0.5F) < 1.0F) && (!this.onlySword.get() || this.isSword(client.player.getMainHandStack().getItem())) && (!this.onlyAxe.get() || client.player.getMainHandStack().getItem() instanceof AxeItem) && !client.player.getMainHandStack().isOf(Items.field_49814) && PlayerInventoryController.findHotbarSlot(Items.field_49814) != -1) {
                    this.previousSlot = client.player.getInventory().getSelectedSlot();
                    PlayerInventoryController.selectItemFromHotbar(Items.field_49814);
                    EntityHitResult entityHitResult = (EntityHitResult) client.crosshairTarget;
                    client.interactionManager.attackEntity(client.player, entityHitResult.getEntity());
                    client.player.swingHand(Hand.field_5808);
                    if (this.switchBack.get()) {
                        this.switchBackPending = true;
                        this.switchBackTicks = 0;
                    } else {
                        this.previousSlot = -1;
                    }
                }
            }
        }
    }

    private boolean isSword(Item item) {
        return item == Items.field_8091 || item == Items.field_8528 || item == Items.field_8371 || item == Items.field_8845 || item == Items.field_8802 || item == Items.field_22022;
    }

    private void resetState() {
        this.previousSlot = -1;
        this.switchBackTicks = 0;
        this.switchBackPending = false;
        this.attackedWithMace = false;
    }
}
