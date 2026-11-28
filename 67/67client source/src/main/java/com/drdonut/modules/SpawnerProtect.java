package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.ShulkerBoxBlock;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class SpawnerProtect extends Module {

    public final NumberSetting targetStackCount = this.addSetting(new NumberSetting("Stacks To Deposit", "How many full stacks of spawners to mine before stashing.", 3.0, 1.0, 30.0, 1.0));

    public final NumberSetting scanRange = this.addSetting(new NumberSetting("Trigger Range", "Horizontal distance a stranger triggers the routine.", 64.0, 16.0, 128.0, 1.0, "m"));

    public final NumberSetting rotationSpeed = this.addSetting(new NumberSetting("Rotation Speed", "Degrees per tick the look direction is nudged toward its target.", 15.0, 1.0, 30.0, 1.0));

    public final BoolSetting detectBlockUpdates = this.addSetting(new BoolSetting("Detect Block Updates", "Detects distant players by their out-of-render block break/place packets.", true));

    public final TextSetting whitelist = this.addSetting(new TextSetting("Whitelist", "Comma-separated names to ignore.", "", 256, "Steve, Alex"));

    public final NumberSetting breakRange = this.addSetting(new NumberSetting("Break Range", "How close a spawner must be before it is broken.", 5.5, 1.0, 8.0, 0.5, "m"));

    public final BoolSetting doubleCheck = this.addSetting(new BoolSetting("Double Check", "Requires two distant breaks within the window before triggering.", true));

    public final NumberSetting doubleCheckWindow = this.addSetting(new NumberSetting("Double Check Window", "Time window for the double check.", 60.0, 1.0, 600.0, 1.0, "s"));

    public final TextSetting webhookUrl = this.addSetting(new TextSetting("Webhook URL", "Optional Discord webhook for alerts.", "", 256, "https://discord.com/api/webhooks/..."));

    private final MinecraftClient mc = MinecraftClient.getInstance();

    private SpawnerProtectPhase currentState = SpawnerProtectPhase.IDLE;

    private BlockPos targetBlock = null;

    private BlockPos targetChest = null;

    private int chestTick = 0;

    private int breakCooldown = 0;

    private int lagWaitTicks = 0;

    private boolean strangerDetected = false;

    private final Set<Integer> verifiedPlayers = new HashSet<>();

    private int blockBreakCounter = 0;

    private long lastBreakTimestamp = 0L;

    private int shopSequence = 0;

    private int shopTick = 0;

    private int miningTicks = 0;

    public SpawnerProtect() {
        super("SpawnerProtect", "Auto-salvages your spawners when a stranger approaches, then logs out.", Category.MISC);
        this.doubleCheckWindow.visibleWhen(this.doubleCheck::get);
    }

    @Override
    protected void onEnable() {
        this.resetModule();
    }

    @Override
    protected void onDisable() {
        this.stopMovement();
        this.updateSneak(false);
    }

    private void resetModule() {
        this.currentState = SpawnerProtectPhase.IDLE;
        this.strangerDetected = false;
        this.lagWaitTicks = 0;
        this.verifiedPlayers.clear();
        this.blockBreakCounter = 0;
        this.lastBreakTimestamp = 0L;
        this.resetState();
    }

    private void resetState() {
        this.targetChest = null;
        this.targetBlock = null;
        this.chestTick = 0;
        this.breakCooldown = 0;
        this.miningTicks = 0;
    }

    public boolean isTriggered() {
        return this.strangerDetected;
    }

    public String phase() {
        return this.currentState.name();
    }

    public boolean detectBlockUpdatesEnabled() {
        return this.detectBlockUpdates.get();
    }

    public void onBlockDestructionPacket(int breakerId, BlockPos pos) {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (!this.strangerDetected && player != null && world != null && !this.isNearSpawn() && breakerId != player.getId()) {
            Entity breaker = world.getEntityById(breakerId);
            if (breaker instanceof PlayerEntity breakerPlayer) {
                if (this.isWhitelisted(breakerPlayer.getName().getString())) {
                    return;
                }
            } else if (breaker == null) {
                for (PlayerEntity otherPlayer : world.getPlayers()) {
                    if (otherPlayer.getEyePos().distanceTo(Vec3d.ofCenter(pos)) < 8.0 && this.isWhitelisted(otherPlayer.getName().getString())) {
                        return;
                    }
                }
            }
            double dx = player.getX() - pos.getX();
            double dz = player.getZ() - pos.getZ();
            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
            if (horizontalDistance <= this.scanRange.get()) {
                this.strangerDetected = true;
                this.currentState = SpawnerProtectPhase.SALVAGING;
                String name = breaker != null ? breaker.getName().getString() : "Invisible/Anti-ESP";
                this.warn("\ud83d\udea8 PACKET DETECT: " + name + " started breaking! (Horizontal: " + (int) horizontalDistance + "m)");
                this.sendWebhook("\ud83d\udea8 **PACKET DETECT:** `" + name + "` started breaking! (Horizontal: " + (int) horizontalDistance + "m, Y: " + pos.getY() + ").");
            }
        }
    }

    public void onServerBlockUpdate(BlockPos pos, BlockState blockState, boolean multiBlock) {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (!this.strangerDetected && player != null && world != null && !this.isNearSpawn()) {
            for (PlayerEntity otherPlayer : world.getPlayers()) {
                if (otherPlayer.getEyePos().distanceTo(Vec3d.ofCenter(pos)) < 8.0 && this.isWhitelisted(otherPlayer.getName().getString())) {
                    return;
                }
            }
            if (pos.getY() > -64 && blockState.isAir()) {
                BlockState existingState = world.getBlockState(pos);
                if (!existingState.isAir() && !(existingState.getBlock() instanceof ShulkerBoxBlock)) {
                    double eyeDistance = player.getEyePos().distanceTo(Vec3d.ofCenter(pos));
                    if (!(eyeDistance < 6.0)) {
                        double dx = player.getX() - pos.getX();
                        double dz = player.getZ() - pos.getZ();
                        double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                        if (!(horizontalDistance > this.scanRange.get())) {
                            if (this.doubleCheck.get()) {
                                long timestamp = System.currentTimeMillis();
                                if (timestamp - this.lastBreakTimestamp > this.doubleCheckWindow.getInt() * 1000L) {
                                    this.blockBreakCounter = 0;
                                }
                                this.blockBreakCounter++;
                                this.lastBreakTimestamp = timestamp;
                                if (this.blockBreakCounter < 2) {
                                    return;
                                }
                            }
                            this.strangerDetected = true;
                            this.currentState = SpawnerProtectPhase.SALVAGING;
                            String breakKind = multiBlock ? "multi-block break" : "block break";
                            this.warn("\ud83d\udea8 REMOTE DETECT: a block broke nearby! (Horizontal: " + (int) horizontalDistance + "m, Y: " + pos.getY() + ")");
                            this.sendWebhook("\ud83d\udea8 **REMOTE DETECT (" + breakKind + "):** an invisible or far-away player broke a block! (Horizontal: " + (int) horizontalDistance + "m, Y: " + pos.getY() + ")");
                        }
                    }
                }
            }
        }
    }

    @Override
    public void onTick() {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            if (this.isNearSpawn()) {
                if (this.strangerDetected) {
                    this.resetModule();
                }
            } else {
                if (!this.strangerDetected) {
                    for (PlayerEntity otherPlayer : world.getPlayers()) {
                        if (otherPlayer != player && !this.isWhitelisted(otherPlayer.getName().getString())) {
                            double dx = player.getX() - otherPlayer.getX();
                            double dz = player.getZ() - otherPlayer.getZ();
                            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                            if (!(horizontalDistance > this.scanRange.get())) {
                                boolean verified = this.verifiedPlayers.contains(otherPlayer.getId());
                                if (!verified && otherPlayer.isUsingItem()) {
                                    verified = true;
                                    this.verifiedPlayers.add(otherPlayer.getId());
                                }
                                if (verified) {
                                    this.strangerDetected = true;
                                    this.currentState = SpawnerProtectPhase.SALVAGING;
                                    this.warn("⚠ PLAYER SPOTTED (verified): " + otherPlayer.getName().getString() + " (Horizontal: " + (int) horizontalDistance + "m)");
                                    this.sendWebhook("⚠ **PLAYER SPOTTED (verified):** `" + otherPlayer.getName().getString() + "` (Horizontal: " + (int) horizontalDistance + "m, Y: " + otherPlayer.getBlockY() + ")!");
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!this.strangerDetected) {
                    for (Entity entity : world.getEntities()) {
                        if (entity.getType() == EntityType.field_6082 && !(entity instanceof ProjectileEntity projectileEntity && projectileEntity.getOwner() instanceof PlayerEntity thrower && this.isWhitelisted(thrower.getName().getString()))) {
                            double dx = player.getX() - entity.getX();
                            double dz = player.getZ() - entity.getZ();
                            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
                            if (horizontalDistance <= this.scanRange.get()) {
                                this.strangerDetected = true;
                                this.currentState = SpawnerProtectPhase.SALVAGING;
                                this.warn("⚠ ENDER PEARL SPOTTED! (Horizontal: " + (int) horizontalDistance + "m)");
                                this.sendWebhook("⚠ **ENDER PEARL SPOTTED!** Someone threw a pearl. (Horizontal: " + (int) horizontalDistance + "m)!");
                                break;
                            }
                        }
                    }
                }
                if (this.currentState != SpawnerProtectPhase.IDLE) {
                    if (this.currentState != SpawnerProtectPhase.OPENING_CHEST && this.currentState != SpawnerProtectPhase.DEPOSITING && this.currentState != SpawnerProtectPhase.BUYING_ENDER_CHEST) {
                        this.updateSneak(true);
                    }
                    this.handleRotation();
                    switch(this.currentState) {
                        case SALVAGING:
                            this.handleWorking();
                            break;
                        case GOING_TO_CHEST:
                            this.handleGoingToChest();
                            break;
                        case OPENING_CHEST:
                            this.handleOpeningChest();
                            break;
                        case DEPOSITING:
                            this.handleDepositing();
                            break;
                        case FINAL_EXIT:
                            this.handleFinalExit();
                            break;
                        case BUYING_ENDER_CHEST:
                            this.handleBuyingEChest();
                            break;
                        case PLACING_ENDER_CHEST:
                            this.handlePlacingEChest();
                    }
                }
            }
        }
    }

    private void handleRotation() {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            Vec3d lookTarget = null;
            if (this.currentState == SpawnerProtectPhase.SALVAGING) {
                ItemEntity itemEntity = this.findDroppedSpawner();
                if (itemEntity != null) {
                    lookTarget = itemEntity.getEntityPos();
                } else {
                    if (this.targetBlock == null || world.getBlockState(this.targetBlock).getBlock() != Blocks.field_10260 || player.getBlockPos().getSquaredDistance(this.targetBlock) > 256.0) {
                        this.targetBlock = this.findRandomBlock(Blocks.field_10260, 16);
                        this.miningTicks = 0;
                    }
                    if (this.targetBlock != null) {
                        lookTarget = Vec3d.ofCenter(this.targetBlock);
                    }
                }
            } else if ((this.currentState == SpawnerProtectPhase.GOING_TO_CHEST || this.currentState == SpawnerProtectPhase.OPENING_CHEST) && this.targetChest != null) {
                lookTarget = Vec3d.ofCenter(this.targetChest);
            }
            if (lookTarget != null) {
                this.smoothLook(lookTarget);
            }
        }
    }

    private void smoothLook(Vec3d target) {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            Vec3d eyePos = player.getEyePos();
            double dx = target.x - eyePos.x;
            double dy = target.y - eyePos.y;
            double dz = target.z - eyePos.z;
            double horizontalDistance = Math.sqrt(dx * dx + dz * dz);
            float targetYaw = (float) Math.toDegrees(Math.atan2(-dx, dz));
            float targetPitch = (float) (-Math.toDegrees(Math.atan2(dy, horizontalDistance)));
            float maxStep = this.rotationSpeed.getFloat();
            player.setYaw(player.getYaw() + MathHelper.clamp(MathHelper.wrapDegrees(targetYaw - player.getYaw()), -maxStep, maxStep));
            player.setPitch(player.getPitch() + MathHelper.clamp(MathHelper.wrapDegrees(targetPitch - player.getPitch()), -maxStep, maxStep));
        }
    }

    private void handleWorking() {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            if (player.currentScreenHandler != player.playerScreenHandler) {
                player.closeHandledScreen();
            }
            ItemEntity droppedSpawner = this.findDroppedSpawner();
            if (droppedSpawner != null) {
                this.lagWaitTicks = 0;
                this.stopBreaking();
                this.mc.options.forwardKey.setPressed(true);
            } else if (this.getSpawnerCount() >= this.targetStackCount.getInt() * 64) {
                this.goToChest();
            } else {
                if (this.targetBlock == null || world.getBlockState(this.targetBlock).getBlock() != Blocks.field_10260 || player.getBlockPos().getSquaredDistance(this.targetBlock) > 256.0) {
                    this.targetBlock = this.findRandomBlock(Blocks.field_10260, 16);
                    this.miningTicks = 0;
                }
                if (this.targetBlock == null) {
                    this.stopMovement();
                    if (this.lagWaitTicks < 40) {
                        this.lagWaitTicks++;
                    } else if (this.getSpawnerCount() > 0) {
                        this.goToChest();
                    } else {
                        this.currentState = SpawnerProtectPhase.FINAL_EXIT;
                        this.lagWaitTicks = 0;
                    }
                } else {
                    this.lagWaitTicks = 0;
                    double distance = player.getEyePos().distanceTo(Vec3d.ofCenter(this.targetBlock));
                    if (distance <= this.breakRange.get()) {
                        this.mc.options.forwardKey.setPressed(false);
                        this.miningTicks++;
                        if (this.miningTicks > 60) {
                            this.mc.interactionManager.interactBlock(player, Hand.field_5808, new BlockHitResult(Vec3d.ofCenter(this.targetBlock), Direction.field_11036, this.targetBlock, false));
                            player.swingHand(Hand.field_5808);
                            this.miningTicks = 0;
                        }
                        if (this.breakCooldown <= 0) {
                            this.mc.interactionManager.updateBlockBreakingProgress(this.targetBlock, Direction.field_11036);
                            player.swingHand(Hand.field_5808);
                            this.mc.options.attackKey.setPressed(true);
                            this.breakCooldown = 6;
                        } else {
                            this.breakCooldown--;
                        }
                    } else {
                        this.stopBreaking();
                        this.mc.options.forwardKey.setPressed(true);
                    }
                }
            }
        }
    }

    private void goToChest() {
        this.stopMovement();
        this.targetChest = this.findNearestBlock(Blocks.field_10443, 4);
        if (this.targetChest != null) {
            this.currentState = SpawnerProtectPhase.GOING_TO_CHEST;
        } else if (this.getEnderChestCount() > 0) {
            this.currentState = SpawnerProtectPhase.PLACING_ENDER_CHEST;
            this.shopTick = 0;
        } else {
            this.currentState = SpawnerProtectPhase.BUYING_ENDER_CHEST;
            this.shopSequence = 0;
            this.shopTick = 0;
        }
    }

    private void handleGoingToChest() {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            if (this.targetChest == null) {
                this.targetChest = this.findNearestBlock(Blocks.field_10443, 4);
            }
            if (this.targetChest == null) {
                this.currentState = SpawnerProtectPhase.SALVAGING;
            } else {
                this.mc.options.forwardKey.setPressed(true);
                if (player.getBlockPos().isWithinDistance(this.targetChest, 4.0)) {
                    this.stopMovement();
                    this.currentState = SpawnerProtectPhase.OPENING_CHEST;
                }
            }
        }
    }

    private void handleOpeningChest() {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            this.updateSneak(false);
            if (this.chestTick % 12 == 0 && this.targetChest != null) {
                this.mc.interactionManager.interactBlock(player, Hand.field_5808, new BlockHitResult(Vec3d.ofCenter(this.targetChest), Direction.field_11036, this.targetChest, false));
            }
            this.chestTick++;
            if (player.currentScreenHandler instanceof GenericContainerScreenHandler) {
                this.chestTick = 0;
                this.currentState = SpawnerProtectPhase.DEPOSITING;
                this.lagWaitTicks = 0;
            }
        }
    }

    private void handleBuyingEChest() {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            this.shopTick++;
            if (this.shopSequence > 0 && this.mc.currentScreen == null && this.shopTick > 60) {
                this.say("Shop screen closed, retrying...");
                this.shopSequence = 0;
                this.shopTick = 0;
            } else if (this.shopTick >= 30) {
                switch(this.shopSequence) {
                    case 0:
                        this.say("Opening shop: /shop");
                        if (this.mc.getNetworkHandler() != null) {
                            this.mc.getNetworkHandler().sendChatCommand("shop");
                        }
                        this.shopSequence = 1;
                        this.shopTick = 0;
                        break;
                    case 1:
                        if (this.mc.currentScreen != null && this.screenTitle().contains("SHOP")) {
                            this.say("Shop: selecting the End category...");
                            this.clickSlot(11, SlotActionType.PICKUP);
                            this.shopSequence = 2;
                            this.shopTick = 0;
                        }
                        break;
                    case 2:
                        if (this.mc.currentScreen != null && this.screenTitle().contains("END")) {
                            this.say("Shop: selecting Ender Chest...");
                            this.clickSlot(9, SlotActionType.PICKUP);
                            this.shopSequence = 3;
                            this.shopTick = 0;
                        }
                        break;
                    case 3:
                        if (this.mc.currentScreen != null && this.screenTitle().contains("ENDER CHEST")) {
                            this.say("Shop: confirming purchase...");
                            this.clickSlot(25, SlotActionType.PICKUP);
                            this.shopSequence = 4;
                            this.shopTick = 0;
                        }
                        break;
                    case 4:
                        if (this.getEnderChestCount() > 0) {
                            this.say("Ender Chest purchased.");
                            player.closeHandledScreen();
                            this.currentState = SpawnerProtectPhase.PLACING_ENDER_CHEST;
                            this.shopTick = 0;
                        } else if (this.shopTick > 100) {
                            this.say("Purchase failed (timeout).");
                            player.closeHandledScreen();
                            this.shopSequence = 0;
                            this.shopTick = 0;
                        }
                }
            }
        }
    }

    private void handlePlacingEChest() {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            this.shopTick++;
            if (this.shopTick >= 10) {
                int selectedSlot = -1;
                for (int hotbarSlot = 0; hotbarSlot < 9; hotbarSlot++) {
                    if (player.getInventory().getStack(hotbarSlot).getItem() == Blocks.field_10443.asItem()) {
                        selectedSlot = hotbarSlot;
                        break;
                    }
                }
                if (selectedSlot == -1) {
                    for (int inventorySlot = 9; inventorySlot < 36; inventorySlot++) {
                        if (player.getInventory().getStack(inventorySlot).getItem() == Blocks.field_10443.asItem()) {
                            this.mc.interactionManager.clickSlot(player.currentScreenHandler.syncId, inventorySlot, 0, SlotActionType.QUICK_MOVE, player);
                            this.shopTick = 0;
                            return;
                        }
                    }
                    this.currentState = SpawnerProtectPhase.BUYING_ENDER_CHEST;
                    this.shopSequence = 0;
                } else {
                    player.getInventory().setSelectedSlot(selectedSlot);
                    BlockPos playerPos = player.getBlockPos();
                    BlockPos placePos = null;
                    for (Direction direction : Direction.values()) {
                        if (direction != Direction.field_11036 && direction != Direction.field_11033) {
                            BlockPos candidate = playerPos.offset(direction);
                            if (world.getBlockState(candidate).isReplaceable()) {
                                placePos = candidate;
                                break;
                            }
                        }
                    }
                    if (placePos != null) {
                        this.mc.interactionManager.interactBlock(player, Hand.field_5808, new BlockHitResult(Vec3d.ofCenter(placePos), Direction.field_11036, placePos, false));
                        player.swingHand(Hand.field_5808);
                        this.targetChest = placePos;
                        this.currentState = SpawnerProtectPhase.GOING_TO_CHEST;
                    } else {
                        this.warn("No spot to place the Ender Chest!");
                        this.currentState = SpawnerProtectPhase.FINAL_EXIT;
                        this.lagWaitTicks = 0;
                    }
                }
            }
        }
    }

    private void handleDepositing() {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            if (this.lagWaitTicks < 15) {
                this.lagWaitTicks++;
            } else if (player.currentScreenHandler instanceof GenericContainerScreenHandler genericContainerScreenHandler) {
                int containerSlots = genericContainerScreenHandler.slots.size() - 36;
                boolean hasSpace = false;
                for (int slot = 0; slot < containerSlots; slot++) {
                    ItemStack slotStack = genericContainerScreenHandler.getSlot(slot).getStack();
                    if (slotStack.isEmpty() || slotStack.getItem() == Blocks.field_10260.asItem() && slotStack.getCount() < slotStack.getMaxCount()) {
                        hasSpace = true;
                        break;
                    }
                }
                int playerSlotBase = containerSlots;
                for (int inventoryIndex = 0; inventoryIndex < 36; inventoryIndex++) {
                    int absoluteSlot = playerSlotBase + inventoryIndex;
                    if (genericContainerScreenHandler.getSlot(absoluteSlot).getStack().getItem() == Blocks.field_10260.asItem()) {
                        if (!hasSpace) {
                            this.currentState = SpawnerProtectPhase.FINAL_EXIT;
                            this.lagWaitTicks = 0;
                            return;
                        }
                        this.mc.interactionManager.clickSlot(genericContainerScreenHandler.syncId, absoluteSlot, 0, SlotActionType.QUICK_MOVE, player);
                        return;
                    }
                }
                player.closeHandledScreen();
                if (this.findNearestBlock(Blocks.field_10260, 16) != null) {
                    this.currentState = SpawnerProtectPhase.SALVAGING;
                } else {
                    this.currentState = SpawnerProtectPhase.FINAL_EXIT;
                    this.lagWaitTicks = 0;
                }
            }
        }
    }

    private void handleFinalExit() {
        if (this.lagWaitTicks == 0) {
            this.sendWebhook("\ud83c\udfc1 **DONE.** Waiting for items to save...");
            this.say("Task done — waiting 2s for the server to save, then disconnecting...");
        }
        this.lagWaitTicks++;
        if (this.lagWaitTicks > 40) {
            ClientPlayNetworkHandler clientPlayNetworkHandler = this.mc.getNetworkHandler();
            if (clientPlayNetworkHandler != null) {
                clientPlayNetworkHandler.getConnection().disconnect(Text.literal("[SpawnerProtect] Task complete, safe disconnect."));
            }
            this.resetModule();
        }
    }

    private void updateSneak(boolean enabled2) {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            player.setSneaking(enabled2);
        }
        this.mc.options.sneakKey.setPressed(enabled2);
    }

    private boolean isNearSpawn() {
        ClientPlayerEntity player = this.mc.player;
        return player != null && Math.abs(player.getX()) < 100.0 && Math.abs(player.getZ()) < 100.0;
    }

    private boolean isWhitelisted(String name) {
        if (name != null && !name.isEmpty()) {
            for (String entry : this.whitelist.get().split(",")) {
                if (entry.trim().equalsIgnoreCase(name)) {
                    return true;
                }
            }
            return false;
        } else {
            return false;
        }
    }

    private String screenTitle() {
        return this.mc.currentScreen == null ? "" : this.mc.currentScreen.getTitle().getString().toUpperCase(Locale.ROOT);
    }

    private void clickSlot(int slotIndex, SlotActionType slotActionType) {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            this.mc.interactionManager.clickSlot(player.currentScreenHandler.syncId, slotIndex, 0, slotActionType, player);
        }
    }

    private BlockPos findNearestBlock(Block block, int radius) {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            BlockPos origin = player.getBlockPos();
            BlockPos nearest = null;
            double bestDistance = Double.MAX_VALUE;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        BlockPos candidate = origin.add(dx, dy, dz);
                        if (world.getBlockState(candidate).getBlock() == block) {
                            double distance = origin.getSquaredDistance(candidate);
                            if (distance < bestDistance) {
                                bestDistance = distance;
                                nearest = candidate;
                            }
                        }
                    }
                }
            }
            return nearest;
        } else {
            return null;
        }
    }

    private BlockPos findRandomBlock(Block block, int radius) {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            BlockPos origin = player.getBlockPos();
            ArrayList<BlockPos> matches = new ArrayList<>();
            double radiusSquared = (double) radius * radius;
            for (int dx = -radius; dx <= radius; dx++) {
                for (int dy = -radius; dy <= radius; dy++) {
                    for (int dz = -radius; dz <= radius; dz++) {
                        BlockPos candidate = origin.add(dx, dy, dz);
                        if (origin.getSquaredDistance(candidate) <= radiusSquared && world.getBlockState(candidate).getBlock() == block) {
                            matches.add(candidate);
                        }
                    }
                }
            }
            return matches.isEmpty() ? null : (BlockPos) matches.get(new Random().nextInt(matches.size()));
        } else {
            return null;
        }
    }

    private int getSpawnerCount() {
        return this.countItem(Blocks.field_10260.asItem(), 36);
    }

    private int getEnderChestCount() {
        return this.countItem(Blocks.field_10443.asItem(), 45);
    }

    private int countItem(Item item, int slotCount) {
        ClientPlayerEntity player = this.mc.player;
        if (player == null) {
            return 0;
        }
        int total = 0;
        for (int slot = 0; slot < slotCount; slot++) {
            ItemStack stack = player.getInventory().getStack(slot);
            if (stack.getItem() == item) {
                total += stack.getCount();
            }
        }
        return total;
    }

    private ItemEntity findDroppedSpawner() {
        ClientPlayerEntity player = this.mc.player;
        ClientWorld world = this.mc.world;
        if (player != null && world != null) {
            ItemEntity nearest = null;
            double bestDistance = Double.MAX_VALUE;
            for (Entity entity : world.getEntities()) {
                if (entity instanceof ItemEntity itemEntity && itemEntity.getStack().getItem() == Blocks.field_10260.asItem()) {
                    double distance = player.distanceTo(itemEntity);
                    if (distance < 16.0 && distance < bestDistance) {
                        bestDistance = distance;
                        nearest = itemEntity;
                    }
                }
            }
            return nearest;
        } else {
            return null;
        }
    }

    private void stopBreaking() {
        this.mc.options.attackKey.setPressed(false);
        this.breakCooldown = 0;
    }

    private void stopMovement() {
        this.stopBreaking();
        this.mc.options.forwardKey.setPressed(false);
    }

    private void warn(String message) {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            player.sendMessage(Text.literal("§c[SpawnerProtect] §f" + message), false);
        }
        try {
            SixSevenClient.notifications().pushInfo("SpawnerProtect · " + message.replaceAll("§.", ""));
        } catch (Exception exception) {
        }
    }

    private void say(String message) {
        ClientPlayerEntity player = this.mc.player;
        if (player != null) {
            player.sendMessage(Text.literal("§7[SpawnerProtect] " + message), false);
        }
    }

    private void sendWebhook(String content) {
        String url = this.webhookUrl.get().trim();
        if (!url.isEmpty()) {
            String payload = "{\"content\": \"" + content.replace("\\", "\\\\").replace("\"", "\\\"") + "\"}";
            new Thread(() -> {
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(url).toURL().openConnection();
                    httpURLConnection.setRequestMethod("POST");
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    httpURLConnection.setDoOutput(true);
                    try (OutputStream outputStream = httpURLConnection.getOutputStream()) {
                        outputStream.write(payload.getBytes(StandardCharsets.UTF_8));
                    }
                    httpURLConnection.getInputStream().close();
                } catch (Exception ignored) {
                }
            }, "SpawnerProtect-Webhook").start();
        }
    }
}
