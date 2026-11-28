package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult.Type;

public class Triggerbot extends Module {

    public final NumberSetting minDelay = this.addSetting(new NumberSetting("Min Delay", "", 9.0, 0.0, 20.0, 1.0));

    public final NumberSetting maxDelay = this.addSetting(new NumberSetting("Max Delay", "", 11.0, 0.0, 20.0, 1.0));

    public final BoolSetting onlyItem = this.addSetting(new BoolSetting("Only Item", "", false));

    public final ModeSetting itemFilter = this.addSetting(new ModeSetting("Item Filter", "", "Sword", "Sword", "Axe", "Hand"));

    public final BoolSetting onlyCrit = this.addSetting(new BoolSetting("Only Crit", "", false));

    public final BoolSetting checkShield = this.addSetting(new BoolSetting("Check Shield", "", false));

    private final Random random = new Random();

    private int ticksWaited;

    private int targetDelay = 10;

    public Triggerbot() {
        super("Triggerbot", "Auto-attacks entities on crosshair", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        this.ticksWaited = 0;
        this.randomizeDelay();
    }

    @Override
    protected void onDisable() {
        this.ticksWaited = 0;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null && client.currentScreen == null) {
            if (client.crosshairTarget != null && client.crosshairTarget.getType() == Type.field_1331) {
                Entity entity = ((EntityHitResult) client.crosshairTarget).getEntity();
                if (entity instanceof LivingEntity && entity != client.player) {
                    if (this.onlyItem.get()) {
                        if (this.itemFilter.is("Sword") && !this.isSword(client.player.getMainHandStack().getItem())) {
                            return;
                        }
                        if (this.itemFilter.is("Axe") && !(client.player.getMainHandStack().getItem() instanceof AxeItem)) {
                            return;
                        }
                        if (this.itemFilter.is("Hand") && !client.player.getMainHandStack().isEmpty()) {
                            return;
                        }
                    }
                    if ((!this.onlyCrit.get() || !client.player.isOnGround() && !(client.player.fallDistance <= 0.0)) && (!(this.checkShield.get() && entity instanceof PlayerEntity targetPlayer) || !targetPlayer.isBlocking()) && !(client.player.getAttackCooldownProgress(0.5F) < 1.0F)) {
                        this.ticksWaited++;
                        if (this.ticksWaited >= this.targetDelay) {
                            client.interactionManager.attackEntity(client.player, entity);
                            client.player.swingHand(Hand.field_5808);
                            this.ticksWaited = 0;
                            this.randomizeDelay();
                        }
                    }
                }
            } else {
                this.ticksWaited = 0;
            }
        }
    }

    private boolean isSword(Item item) {
        return item == Items.field_8091 || item == Items.field_8528 || item == Items.field_8371 || item == Items.field_8845 || item == Items.field_8802 || item == Items.field_22022;
    }

    private void randomizeDelay() {
        int minTicks = this.minDelay.getInt();
        int maxTicks = this.maxDelay.getInt();
        if (maxTicks < minTicks) {
            maxTicks = minTicks;
        }
        this.targetDelay = minTicks + (maxTicks > minTicks ? this.random.nextInt(maxTicks - minTicks + 1) : 0);
    }
}
