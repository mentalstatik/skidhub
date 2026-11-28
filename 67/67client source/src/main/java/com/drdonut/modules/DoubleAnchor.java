package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import org.lwjgl.glfw.GLFW;

public class DoubleAnchor extends Module {

    public final KeybindSetting activateKey = this.addSetting(new KeybindSetting("Activate Key", "Hold to run the combo", 72));

    public final NumberSetting timing = this.addSetting(new NumberSetting("Timing", "Delay between the two blows", 120.0, 40.0, 400.0, 10.0, "ms"));

    public final NumberSetting detonateSlot = this.addSetting(new NumberSetting("Detonate Slot", "Hotbar slot to hold while detonating (anything but glowstone)", 1.0, 1.0, 9.0, 1.0));

    public final BoolSetting rePlace = this.addSetting(new BoolSetting("Re-Place", "Place a fresh anchor for the second blow if the first is consumed", true));

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "Return to the previous hotbar slot when done", true));

    private int step;

    private int stepTicks;

    private BlockPos anchorPos;

    private int previousSlot = -1;

    public DoubleAnchor() {
        super("Double Anchor", "Two rapid anchor charge→detonate cycles", Category.COMBAT);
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
        if (client.player != null && client.interactionManager != null && client.world != null && client.currentScreen == null) {
            if (this.step > 0) {
                this.processStep(client);
            } else if (this.keyDown(client) && client.crosshairTarget instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.field_1332) {
                BlockPos pos = blockHitResult.getBlockPos();
                if (RespawnAnchorInteraction.isBlockAt(pos, Blocks.field_23152)) {
                    this.anchorPos = pos.toImmutable();
                    this.previousSlot = client.player.getInventory().getSelectedSlot();
                    this.step = 1;
                    this.stepTicks = 0;
                }
            }
        } else if (this.step != 0) {
            this.resetState();
        }
    }

    private void processStep(MinecraftClient client) {
        this.stepTicks++;
        BlockHitResult anchorHit = client.crosshairTarget instanceof BlockHitResult hit ? hit : null;
        switch(this.step) {
            case 1:
                if (!this.lookingAtTarget(anchorHit)) {
                    this.resetState();
                    return;
                }
                if (RespawnAnchorInteraction.isUnchargedRespawnAnchor(this.anchorPos)) {
                    PlayerInventoryController.selectItemFromHotbar(Items.GLOWSTONE);
                    RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                }
                this.advance(2);
                break;
            case 2:
                if (!this.lookingAtTarget(anchorHit)) {
                    this.resetState();
                    return;
                }
                PlayerInventoryController.selectHotbarSlot(this.detonateSlot.getInt() - 1);
                RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                this.advance(3);
                break;
            case 3:
                if (this.stepTicks >= this.gapTicks()) {
                    this.advance(4);
                }
                break;
            case 4:
                if (RespawnAnchorInteraction.isBlockAt(this.anchorPos, Blocks.field_23152)) {
                    if (this.lookingAtTarget(anchorHit) && RespawnAnchorInteraction.isUnchargedRespawnAnchor(this.anchorPos)) {
                        PlayerInventoryController.selectItemFromHotbar(Items.GLOWSTONE);
                        RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                    }
                    this.advance(5);
                } else if (this.rePlace.get() && anchorHit != null && PlayerInventoryController.findHotbarSlot(Items.RESPAWN_ANCHOR) >= 0) {
                    PlayerInventoryController.selectItemFromHotbar(Items.RESPAWN_ANCHOR);
                    RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                    this.anchorPos = anchorHit.getBlockPos().offset(anchorHit.getSide()).toImmutable();
                    this.advance(6);
                } else {
                    this.finish(client);
                }
                break;
            case 5:
                if (this.lookingAtTarget(anchorHit) && RespawnAnchorInteraction.isBlockAt(this.anchorPos, Blocks.field_23152)) {
                    PlayerInventoryController.selectHotbarSlot(this.detonateSlot.getInt() - 1);
                    RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                }
                this.finish(client);
                break;
            case 6:
                if (RespawnAnchorInteraction.isBlockAt(this.anchorPos, Blocks.field_23152)) {
                    PlayerInventoryController.selectItemFromHotbar(Items.GLOWSTONE);
                    if (anchorHit != null) {
                        RespawnAnchorInteraction.interactMainHand(anchorHit, true);
                    }
                    this.advance(5);
                } else {
                    this.finish(client);
                }
                break;
            default:
                this.finish(client);
        }
    }

    private boolean lookingAtTarget(BlockHitResult hit) {
        return hit != null && hit.getType() == Type.field_1332 && hit.getBlockPos().equals(this.anchorPos);
    }

    private void advance(int nextStep) {
        this.step = nextStep;
        this.stepTicks = 0;
    }

    private int gapTicks() {
        return Math.max(1, this.timing.getInt() / 50);
    }

    private void finish(MinecraftClient client) {
        if (this.switchBack.get() && this.previousSlot >= 0) {
            PlayerInventoryController.selectHotbarSlot(this.previousSlot);
        }
        this.resetState();
    }

    private boolean keyDown(MinecraftClient client) {
        int keyCode = this.activateKey.get();
        if (keyCode == -1) {
            return false;
        }
        long windowHandle = client.getWindow().getHandle();
        return keyCode <= 7 ? GLFW.glfwGetMouseButton(windowHandle, keyCode) == 1 : GLFW.glfwGetKey(windowHandle, keyCode) == 1;
    }

    private void resetState() {
        this.step = 0;
        this.stepTicks = 0;
        this.anchorPos = null;
        this.previousSlot = -1;
    }
}
