package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class AnchorMacro extends Module {

    public final NumberSetting switchDelay = this.addSetting(new NumberSetting("Switch Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final NumberSetting glowstoneDelay = this.addSetting(new NumberSetting("Glowstone Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final NumberSetting explodeDelay = this.addSetting(new NumberSetting("Explode Delay", "", 0.0, 0.0, 20.0, 1.0));

    public final NumberSetting totemSlot = this.addSetting(new NumberSetting("Totem Slot", "", 1.0, 1.0, 9.0, 1.0));

    public final BoolSetting autoSwitchBack = this.addSetting(new BoolSetting("Auto Switch Back", "", true));

    public final NumberSetting switchBackDelay = this.addSetting(new NumberSetting("Switch Back Delay", "", 2.0, 0.0, 20.0, 1.0));

    private int step;

    private int stepTicks;

    private BlockPos anchorPos;

    private int previousSlot = -1;

    public AnchorMacro() {
        super("Anchor Macro", "Automatically blows up respawn anchors", Category.COMBAT);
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
        if (client.player != null && client.interactionManager != null && client.world != null) {
            if (this.step > 0) {
                this.processStep(client);
            } else {
                long value = client.getWindow().getHandle();
                boolean flag = GLFW.glfwGetMouseButton(value, 1) == 1;
                if (flag && client.crosshairTarget != null && client.crosshairTarget.getType() == Type.field_1332) {
                    BlockHitResult blockHitResult = (BlockHitResult) client.crosshairTarget;
                    BlockPos pos = blockHitResult.getBlockPos();
                    if (RespawnAnchorInteraction.isBlockAt(pos, Blocks.field_23152)) {
                        this.anchorPos = pos;
                        this.previousSlot = client.player.getInventory().getSelectedSlot();
                        if (RespawnAnchorInteraction.isUnchargedRespawnAnchor(pos)) {
                            this.step = 1;
                            this.stepTicks = 0;
                        } else if (RespawnAnchorInteraction.isChargedRespawnAnchor(pos)) {
                            this.step = 3;
                            this.stepTicks = 0;
                        }
                    }
                }
            }
        }
    }

    private void processStep(MinecraftClient client) {
        this.stepTicks++;
        BlockHitResult hitResult = client.crosshairTarget instanceof BlockHitResult blockHitResult3 ? blockHitResult3 : null;
        switch(this.step) {
            case 1:
                if (this.stepTicks >= this.switchDelay.getInt()) {
                    PlayerInventoryController.selectItemFromHotbar(Items.GLOWSTONE);
                    this.step = 2;
                    this.stepTicks = 0;
                }
                break;
            case 2:
                if (this.stepTicks >= this.glowstoneDelay.getInt()) {
                    if (hitResult != null && this.anchorPos.equals(hitResult.getBlockPos())) {
                        RespawnAnchorInteraction.interactMainHand(hitResult, true);
                    }
                    this.step = 3;
                    this.stepTicks = 0;
                }
                break;
            case 3:
                if (this.stepTicks >= this.explodeDelay.getInt()) {
                    PlayerInventoryController.selectHotbarSlot(this.totemSlot.getInt() - 1);
                    this.step = 4;
                    this.stepTicks = 0;
                }
                break;
            case 4:
                if (this.stepTicks >= 1) {
                    if (hitResult != null && this.anchorPos.equals(hitResult.getBlockPos())) {
                        RespawnAnchorInteraction.interactMainHand(hitResult, true);
                    }
                    if (this.autoSwitchBack.get() && this.previousSlot >= 0) {
                        this.step = 5;
                        this.stepTicks = 0;
                    } else {
                        this.resetState();
                    }
                }
                break;
            case 5:
                if (this.stepTicks >= this.switchBackDelay.getInt()) {
                    PlayerInventoryController.selectHotbarSlot(this.previousSlot);
                    this.resetState();
                }
                break;
            default:
                this.resetState();
        }
    }

    private void resetState() {
        this.step = 0;
        this.stepTicks = 0;
        this.anchorPos = null;
        this.previousSlot = -1;
    }
}
