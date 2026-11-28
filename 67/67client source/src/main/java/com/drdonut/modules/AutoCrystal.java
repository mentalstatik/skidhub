package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import java.util.List;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.glfw.GLFW;

public class AutoCrystal extends Module {

    public final KeybindSetting activateKey = this.addSetting(new KeybindSetting("Activate Key", "Hold to place + break (default RMB)", 1));

    public final NumberSetting breakDelay = this.addSetting(new NumberSetting("Break Delay", "Ticks between crystal breaks", 1.0, 0.0, 20.0, 1.0, "t"));

    public final NumberSetting placeDelay = this.addSetting(new NumberSetting("Place Delay", "Ticks between crystal places", 1.0, 0.0, 20.0, 1.0, "t"));

    public final BoolSetting autoObsidian = this.addSetting(new BoolSetting("Auto Obsidian", "Lay an obsidian base when you're not aiming at one", true));

    public final NumberSetting obsidianDelay = this.addSetting(new NumberSetting("Obsidian Delay", "Ticks between obsidian placements", 2.0, 0.0, 20.0, 1.0, "t"));

    public final NumberSetting range = this.addSetting(new NumberSetting("Break Range", "Max distance to a crystal you'll break (vanilla reach ~3)", 3.0, 1.0, 6.0, 0.5, "m"));

    public final BoolSetting switchBack = this.addSetting(new BoolSetting("Switch Back", "Return to your original hotbar slot when released", true));

    private int breakCooldown;

    private int placeCooldown;

    private int obsidianCooldown;

    private int savedSlot = -1;

    private int lastBrokenId = -1;

    private boolean wasActive;

    public AutoCrystal() {
        super("Auto Crystal", "Hold RMB to auto place + break crystals, laying an obsidian base when needed", Category.COMBAT);
    }

    @Override
    protected void onEnable() {
        this.resetAll();
    }

    @Override
    protected void onDisable() {
        this.restoreSlot();
        this.resetAll();
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.interactionManager != null && client.world != null && client.currentScreen == null && this.isTriggerHeld(client)) {
            this.wasActive = true;
            this.tickCooldowns();
            if (this.activateKey.get() == 1) {
                client.options.useKey.setPressed(false);
            }
            HitResult hitResult = client.crosshairTarget;
            if (hitResult instanceof EntityHitResult entityHitResult && entityHitResult.getEntity() instanceof EndCrystalEntity endCrystalEntity) {
                if (this.tryBreak(client, endCrystalEntity)) {
                    this.lastBrokenId = endCrystalEntity.getId();
                }
            } else if (hitResult instanceof BlockHitResult blockHitResult && blockHitResult.getType() == Type.field_1332) {
                BlockPos pos = blockHitResult.getBlockPos();
                if (isCrystalBase(client.world, pos)) {
                    this.serviceBase(client, blockHitResult, pos);
                } else if (this.autoObsidian.get()) {
                    this.layObsidian(client, blockHitResult, pos);
                }
            }
        } else {
            this.endActiveHold();
        }
    }

    private void serviceBase(MinecraftClient client, BlockHitResult blockHit, BlockPos basePos) {
        EndCrystalEntity crystal = crystalOn(client.world, basePos);
        if (crystal != null) {
            if (this.tryBreak(client, crystal)) {
                this.lastBrokenId = crystal.getId();
            }
        } else {
            this.lastBrokenId = -1;
            if (this.placeCooldown == 0 && canFitCrystal(client.world, basePos)) {
                Hand hand = this.equip(client, Items.field_8301);
                if (hand != null) {
                    RespawnAnchorInteraction.interactWithBlock(blockHit, hand, true);
                    this.placeCooldown = this.placeDelay.getInt();
                }
            }
        }
    }

    private void layObsidian(MinecraftClient client, BlockHitResult blockHit, BlockPos blockPos) {
        if (this.obsidianCooldown == 0) {
            BlockPos targetPos = client.world.getBlockState(blockPos).isReplaceable() ? blockPos : blockPos.offset(blockHit.getSide());
            if (client.world.getBlockState(targetPos).isReplaceable() && canFitCrystal(client.world, targetPos)) {
                Hand hand = this.equip(client, Items.OBSIDIAN);
                if (hand != null) {
                    RespawnAnchorInteraction.interactWithBlock(blockHit, hand, true);
                    this.obsidianCooldown = Math.max(1, this.obsidianDelay.getInt());
                }
            }
        }
    }

    private boolean tryBreak(MinecraftClient client, EndCrystalEntity crystal) {
        if (this.breakCooldown != 0) {
            return false;
        }
        if (crystal.getId() == this.lastBrokenId) {
            return false;
        }
        if (client.player.getEyePos().distanceTo(crystal.getEntityPos()) > this.range.get()) {
            return false;
        }
        client.interactionManager.attackEntity(client.player, crystal);
        client.player.swingHand(Hand.field_5808);
        this.breakCooldown = this.breakDelay.getInt();
        return true;
    }

    @Nullable
    private Hand equip(MinecraftClient client, Item item) {
        ClientPlayerEntity player = client.player;
        if (player.getMainHandStack().isOf(item)) {
            return Hand.field_5808;
        }
        if (player.getOffHandStack().isOf(item)) {
            return Hand.field_5810;
        }
        int hotbarSlot = PlayerInventoryController.findHotbarSlot(item);
        if (hotbarSlot < 0) {
            return null;
        }
        if (this.savedSlot < 0) {
            this.savedSlot = player.getInventory().getSelectedSlot();
        }
        PlayerInventoryController.setSelectedHotbarSlot(hotbarSlot);
        return Hand.field_5808;
    }

    private static boolean isCrystalBase(World world, BlockPos basePos) {
        BlockState blockState = world.getBlockState(basePos);
        return blockState.isOf(Blocks.field_10540) || blockState.isOf(Blocks.field_9987);
    }

    @Nullable
    private static EndCrystalEntity crystalOn(World world, BlockPos basePos) {
        BlockPos crystalPos = basePos.up();
        Box searchBox = new Box(crystalPos.getX() + 0.125, crystalPos.getY() - 0.1, crystalPos.getZ() + 0.125, crystalPos.getX() + 0.875, crystalPos.getY() + 2.5, crystalPos.getZ() + 0.875);
        List crystals = world.getEntitiesByClass(EndCrystalEntity.class, searchBox, crystal -> true);
        return crystals.isEmpty() ? null : (EndCrystalEntity) crystals.get(0);
    }

    private static boolean canFitCrystal(World world, BlockPos basePos) {
        BlockPos crystalPos = basePos.up();
        if (!world.getBlockState(crystalPos).isAir()) {
            return false;
        }
        Box searchBox = new Box(crystalPos.getX(), crystalPos.getY(), crystalPos.getZ(), crystalPos.getX() + 1.0, crystalPos.getY() + 2.0, crystalPos.getZ() + 1.0);
        return world.getNonSpectatingEntities(Entity.class, searchBox).isEmpty();
    }

    private void tickCooldowns() {
        if (this.breakCooldown > 0) {
            this.breakCooldown--;
        }
        if (this.placeCooldown > 0) {
            this.placeCooldown--;
        }
        if (this.obsidianCooldown > 0) {
            this.obsidianCooldown--;
        }
    }

    private boolean isTriggerHeld(MinecraftClient client) {
        int keyCode = this.activateKey.get();
        if (keyCode == -1) {
            return false;
        } else {
            return keyCode <= 7 ? GLFW.glfwGetMouseButton(client.getWindow().getHandle(), keyCode) == 1 : InputUtil.isKeyPressed(client.getWindow(), keyCode);
        }
    }

    private void endActiveHold() {
        if (this.wasActive) {
            this.restoreSlot();
            this.breakCooldown = 0;
            this.placeCooldown = 0;
            this.obsidianCooldown = 0;
            this.lastBrokenId = -1;
            this.wasActive = false;
        }
    }

    private void restoreSlot() {
        if (this.switchBack.get() && this.savedSlot >= 0) {
            PlayerInventoryController.setSelectedHotbarSlot(this.savedSlot);
        }
        this.savedSlot = -1;
    }

    private void resetAll() {
        this.breakCooldown = 0;
        this.placeCooldown = 0;
        this.obsidianCooldown = 0;
        this.savedSlot = -1;
        this.lastBrokenId = -1;
        this.wasActive = false;
    }
}
