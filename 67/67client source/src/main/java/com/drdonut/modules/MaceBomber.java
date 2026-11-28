package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;

public class MaceBomber extends Module {

    public final NumberSetting height = this.addSetting(new NumberSetting("Height", "Minimum fall distance before it smashes", 8.0, 3.0, 30.0, 1.0, "m"));

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Dive style", "Direct", "Direct", "Spiral", "Delayed"));

    public final BoolSetting autoMace = this.addSetting(new BoolSetting("Auto Mace", "Swap to a mace in your hotbar before smashing", true));

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "Return to the previous slot after the smash", false));

    private int strafeDirection = 1;

    private int ticksUntilDirectionFlip;

    private int attackCooldown;

    private int previousSlot = -1;

    private boolean strafing;

    public MaceBomber() {
        super("Mace Bomber", "Times a fully-charged mace smash on the way down", Category.COMBAT);
    }

    @Override
    protected void onDisable() {
        this.releaseStrafe();
        this.attackCooldown = 0;
        this.previousSlot = -1;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null && client.currentScreen == null) {
            if (this.attackCooldown > 0) {
                this.attackCooldown--;
            }
            if (client.player.isOnGround()) {
                this.releaseStrafe();
                this.attackCooldown = 0;
                this.previousSlot = -1;
            } else {
                LivingEntity entity = this.crosshairTarget(client);
                if (entity == null) {
                    this.releaseStrafe();
                } else {
                    if (this.mode.is("Spiral")) {
                        this.spiral(client);
                    } else {
                        this.releaseStrafe();
                    }
                    if (this.attackCooldown <= 0 && !(client.player.fallDistance < this.height.getFloat()) && (!this.mode.is("Delayed") || !(client.player.getVelocity().y > -0.5))) {
                        if (!client.player.getMainHandStack().isOf(Items.field_49814)) {
                            if (!this.autoMace.get()) {
                                return;
                            }
                            if (this.previousSlot < 0) {
                                this.previousSlot = client.player.getInventory().getSelectedSlot();
                            }
                            if (!PlayerInventoryController.selectItemFromHotbar(Items.field_49814)) {
                                return;
                            }
                        }
                        if (!(client.player.getAttackCooldownProgress(0.5F) < 1.0F)) {
                            client.interactionManager.attackEntity(client.player, entity);
                            client.player.swingHand(Hand.field_5808);
                            this.attackCooldown = 6;
                            if (this.switchBack.get() && this.previousSlot >= 0) {
                                PlayerInventoryController.selectHotbarSlot(this.previousSlot);
                            }
                            this.previousSlot = -1;
                        }
                    }
                }
            }
        } else {
            this.releaseStrafe();
        }
    }

    private LivingEntity crosshairTarget(MinecraftClient client) {
        if (client.crosshairTarget != null && client.crosshairTarget.getType() == Type.field_1331) {
            if (!(((EntityHitResult) client.crosshairTarget).getEntity() instanceof LivingEntity entity)) {
                return null;
            } else {
                return entity != client.player && entity.isAlive() ? entity : null;
            }
        } else {
            return null;
        }
    }

    private void spiral(MinecraftClient client) {
        if (--this.ticksUntilDirectionFlip <= 0) {
            this.strafeDirection = -this.strafeDirection;
            this.ticksUntilDirectionFlip = 6 + client.player.age % 7;
        }
        client.options.leftKey.setPressed(this.strafeDirection < 0);
        client.options.rightKey.setPressed(this.strafeDirection > 0);
        this.strafing = true;
    }

    private void releaseStrafe() {
        if (this.strafing) {
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.options != null) {
                client.options.leftKey.setPressed(false);
                client.options.rightKey.setPressed(false);
            }
            this.strafing = false;
        }
    }
}
