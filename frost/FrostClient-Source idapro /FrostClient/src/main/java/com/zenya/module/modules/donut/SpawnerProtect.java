package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.client.Hud;
import com.zenya.module.modules.common.ClientModuleTools;
import com.zenya.setting.*;
import com.zenya.utils.PvpInputManager;
import net.minecraft.block.Blocks;
import net.minecraft.client.network.OtherClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.*;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.*;
import net.minecraft.world.RaycastContext;
import java.util.*;
import java.util.concurrent.ArrayBlockingQueue;

/** Local, bounded emergency recovery using vanilla interactions and confirmed chest contents. */
public final class SpawnerProtect extends Module {
    private enum Phase { IDLE, ARMED, MINING, COLLECTING, OPENING, DEPOSITING, EQUIPMENT, VERIFYING, FAILED, DONE }
    private static final String INPUT = "spawner-protect";
    public static SpawnerProtect INSTANCE;
    private final Setting<Integer> setupRadius = new Setting<>("Setup Radius", 8, 2, 16);
    private final Setting<Integer> playerRange = new Setting<>("Player Detection Range", 64, 8, 128);
    private final Setting<Integer> emergencyRange = new Setting<>("Emergency Range", 5, 2, 12);
    private final DownwardMiningTracker downward = new DownwardMiningTracker();
    private final Setting<Boolean> overhead = new Setting<>("Detect Mining Above", true);
    private final Setting<Boolean> ignoreNpcs = new Setting<>("Ignore Obvious Fake Players", true);
    private final Setting<String> whitelist = new Setting<>("Whitelist Names", "");
    private final Set<BlockPos> spawners = new LinkedHashSet<>();
    private final Set<BlockPos> broken = new HashSet<>();
    // Network callbacks do not inspect or mutate the world. Drop excess evidence, bounded memory.
    private final ArrayBlockingQueue<Signal> signals = new ArrayBlockingQueue<>(256);
    private record Signal(int kind, int actor, BlockPos pos, int victim, long time) {}
    private record Snapshot(int syncId, int revision, List<ItemStack> stacks, boolean emptyCursor) {}
    private volatile boolean awaitingOpen;
    private volatile int openedSync = -1;
    private volatile Snapshot incoming;
    private Phase phase = Phase.IDLE;
    private BlockPos anchor, chest, target, routeGoal;
    private Object armedWorld;
    private final ArrayDeque<BlockPos> route = new ArrayDeque<>();
    private long tick, phaseStart, nextAction, nextPath, lastProgress, pickupQuietSince;
    private int originalSlot, lastCount, initialCount, securedCount, pickupCount, chestSync = -1, retries, routeStall;
    private Vec3d lastPosition;
    private boolean emergency, storageOnly, reopening, collectionMissing, continueLedger, resumeCollection, makePickupSpace;
    private List<ItemStack> beforeChest = List.of(), promised = List.of();
    private String status = "Not armed";

    public SpawnerProtect() {
        super("Spawner Protect", Category.DONUT);
        INSTANCE = this;
        setDescription("Packs registered nearby spawners into an ender chest when a non-whitelisted player or overhead mining is detected. Requires server spawner drops; detects only information received by your client.");
        addSetting(new ActionSetting("Arm Nearby Setup", "Register spawners + ender chest", this::arm));
        addSetting(new ActionSetting("Disarm", "Stop protection", () -> reset("Not armed")));
        addSetting(setupRadius); addSetting(playerRange); addSetting(emergencyRange);
        addSetting(overhead); addSetting(ignoreNpcs); addSetting(whitelist);
        addSetting(new InfoSetting("Staff Whitelist", "Uses the HUD staff list automatically"));
        addSetting(new InfoSetting("Detection", "Loaded players / received cracks only; tab-listed fakes may look real"));
    }

    public static boolean isOperating() {
        return INSTANCE != null && INSTANCE.isEnabled() && INSTANCE.phase != Phase.IDLE
                && INSTANCE.phase != Phase.ARMED && INSTANCE.phase != Phase.FAILED && INSTANCE.phase != Phase.DONE;
    }

    public static boolean pauses(Module module) {
        return isOperating() && module != INSTANCE && (module.getCategory() == Category.COMBAT
                || module.getCategory() == Category.MISC || module.getCategory() == Category.DONUT);
    }

    @Override public void onEnable() { if (mc.player != null && mc.world != null) arm(); }
    @Override public void onDisable() { reset("Not armed"); }
    @Override public void onWorldChange() { reset("World changed; register your setup again"); }

    private void reset(String reason) {
        release(); phase = Phase.IDLE; status = reason; armedWorld = null;
        spawners.clear(); broken.clear(); signals.clear(); downward.clear(); route.clear();
        incoming = null; awaitingOpen = false; openedSync = -1; anchor = chest = target = routeGoal = null;
        emergency = storageOnly = reopening = collectionMissing = false;
        continueLedger = false; retries = 0; nextAction = nextPath = 0; routeStall = 0;
        resumeCollection = makePickupSpace = false; securedCount = 0;
        lastPosition = null;
        beforeChest = promised = List.of(); chestSync = -1;
    }

    private void arm() {
        if (!isEnabled()) { setEnabled(true); return; }
        reset("Scanning setup");
        if (mc.player == null || mc.world == null) return;
        anchor = mc.player.getBlockPos();
        int r = setupRadius.getValue();
        double nearest = Double.MAX_VALUE;
        for (BlockPos pos : BlockPos.iterate(anchor.add(-r, -4, -r), anchor.add(r, 4, r))) {
            if (!mc.world.isChunkLoaded(pos.getX() >> 4, pos.getZ() >> 4)) continue;
            var state = mc.world.getBlockState(pos);
            if (state.isOf(Blocks.SPAWNER)) spawners.add(pos.toImmutable());
            if (state.isOf(Blocks.ENDER_CHEST) && pos.getSquaredDistance(anchor) < nearest) {
                chest = pos.toImmutable(); nearest = pos.getSquaredDistance(anchor);
            }
        }
        if (chest == null || (spawners.isEmpty() && countSpawners() == 0)) {
            fail("Place spawners and an accessible ender chest nearby, then Arm Nearby Setup"); return;
        }
        if (mc.world.getBlockState(chest.up()).isSolidBlock(mc.world, chest.up())) {
            fail("Clear the block above the ender chest before arming"); return;
        }
        if (!reachable(chest)) { fail("Ender chest has no safe walking route; clear access and arm again"); return; }
        for (BlockPos pos : spawners) if (!reachable(pos)) {
            fail("A registered spawner has no safe walking route; clear access and arm again"); return;
        }
        armedWorld = mc.world; originalSlot = mc.player.getInventory().getSelectedSlot();
        initialCount = lastCount = countSpawners(); tick = 0;
        change(Phase.ARMED, "Armed: " + spawners.size() + " spawner positions + ender chest");
    }

    @Override public void onPacketReceive(Packet<?> packet) {
        if (packet instanceof BlockBreakingProgressS2CPacket p && p.getProgress() >= 0 && p.getProgress() <= 9)
            signals.offer(new Signal(0, p.getEntityId(), p.getPos().toImmutable(), 0, System.nanoTime() / 1_000_000));
        else if (packet instanceof EntityDamageS2CPacket p)
            signals.offer(new Signal(1, p.sourceCauseId(), null, p.entityId(), System.nanoTime() / 1_000_000));
    }

    /** Container state arrives here only after vanilla applies it, never from the Netty callback. */
    public static void containerApplied(Packet<?> packet) {
        SpawnerProtect protector = INSTANCE;
        if (protector != null && protector.isEnabled() && protector.awaitingOpen) protector.applied(packet);
    }

    private void applied(Packet<?> packet) {
        if (packet instanceof OpenScreenS2CPacket p && awaitingOpen) openedSync = p.getSyncId();
        else if (packet instanceof InventoryS2CPacket p && awaitingOpen)
            incoming = new Snapshot(p.syncId(), p.revision(), p.contents().stream().map(ItemStack::copy).toList(), p.cursorStack().isEmpty());
        else if (packet instanceof ScreenHandlerSlotUpdateS2CPacket p && awaitingOpen) {
            Snapshot previous = incoming;
            if (previous != null && previous.syncId == p.getSyncId() && p.getSlot() >= 0 && p.getSlot() < previous.stacks.size()) {
                List<ItemStack> updated = new ArrayList<>(previous.stacks);
                updated.set(p.getSlot(), p.getStack().copy());
                incoming = new Snapshot(previous.syncId, p.getRevision(), List.copyOf(updated), previous.emptyCursor);
            }
        }
    }

    @Override public void onTick() {
        if (phase == Phase.IDLE || phase == Phase.FAILED || phase == Phase.DONE) return;
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.player.isDead()) {
            reset("Player unavailable; re-arm when ready"); return;
        }
        if (mc.world != armedWorld) { reset("World changed; arm again"); return; }
        if (!mc.world.isChunkLoaded(chest.getX() >> 4, chest.getZ() >> 4)
                || mc.player.squaredDistanceTo(Vec3d.ofCenter(anchor)) > Math.pow(setupRadius.getValue() + 10, 2)) {
            fail("Left the registered setup; return and arm again"); return;
        }
        tick++;
        detect();
        if (tick % 20 == 0) mc.player.sendMessage(Text.literal("Spawner Protect: " + status), true);
        if (phase == Phase.ARMED) return;
        PvpInputManager.releaseOthers(INPUT);
        if (tick - phaseStart > 1200) { fail("Recovery timed out: " + status + ". Items not confirmed stored; staying connected"); return; }
        if (phase != Phase.DEPOSITING && phase != Phase.VERIFYING && mc.currentScreen != null) {
            if (phase != Phase.OPENING || !(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler)) {
                release(); return;
            }
        }
        switch (phase) {
            case MINING -> mine();
            case COLLECTING -> collect();
            case OPENING, VERIFYING -> openChest();
            case DEPOSITING -> deposit();
            case EQUIPMENT -> equipment();
            default -> { }
        }
    }

    private boolean whitelisted(String name) {
        if (Hud.isKnownStaff(name)) return true;
        for (String entry : whitelist.getValue().split("[,;\\s]+")) if (entry.equalsIgnoreCase(name)) return true;
        return false;
    }

    private boolean threat(Entity entity) {
        if (!(entity instanceof OtherClientPlayerEntity player) || player.isSpectator() || !player.isAlive()
                || whitelisted(player.getGameProfile().name())) return false;
        if (!ignoreNpcs.getValue()) return true;
        var entry = mc.getNetworkHandler() == null ? null : mc.getNetworkHandler().getPlayerListEntry(player.getUuid());
        return entry != null && entry.getProfile().name().equalsIgnoreCase(player.getGameProfile().name());
    }

    private void detect() {
        for (var player : mc.world.getPlayers()) {
            if (!threat(player)) continue;
            boolean nearBase = player.squaredDistanceTo(Vec3d.ofCenter(anchor)) <= playerRange.getValue() * playerRange.getValue();
            if (nearBase && phase == Phase.ARMED) trigger("Player detected: " + player.getName().getString(), false, false);
            double distance = player.squaredDistanceTo(mc.player);
            // A miner behind the ceiling should trigger full recovery, not skip placed spawners.
            // Direct hits are handled separately even when line of sight is obstructed.
            if (distance <= emergencyRange.getValue() * emergencyRange.getValue() && mc.player.canSee(player)) {
                boolean all = distance <= 9;
                if (!storageOnly || (all && !emergency)) trigger("Player close: secure carried items first", true, all);
            }
        }
        Signal signal;
        while ((signal = signals.poll()) != null) {
            if (System.nanoTime() / 1_000_000 - signal.time > 5000) continue;
            Entity actor = mc.world.getEntityById(signal.actor);
            if (signal.actor == mc.player.getId()) continue;
            if (actor != null && !threat(actor)) continue;
            if (signal.kind == 1) {
                if (signal.victim == mc.player.getId() && threat(actor) && !emergency)
                    trigger("Player attack: emergency inventory storage", true, true);
            } else if (overhead.getValue() && phase == Phase.ARMED) {
                BlockPos p = signal.pos;
                boolean descent = downward.observe(signal.actor, p.getX(), p.getY(), p.getZ(), 0, signal.time, 3);
                if (descent && Math.abs((long)p.getX() - anchor.getX()) <= setupRadius.getValue() + 3
                        && Math.abs((long)p.getZ() - anchor.getZ()) <= setupRadius.getValue() + 3) {
                    String who = actor == null ? "Entity #" + signal.actor : actor.getName().getString();
                    mc.player.sendMessage(Text.literal("[DOWNWARD MINING] " + who + " at " + p.toShortString()), false);
                    mc.getToastManager().add(new com.zenya.utils.AreaDetectedToast("DOWNWARD MINING", p.toShortString(), who));
                    trigger("Downward mining near setup at " + p.toShortString(), false, false);
                } else if (SpawnerThreatTracker.isOverhead(p.getX(), p.getY(), p.getZ(),
                        anchor.getX(), anchor.getY(), anchor.getZ(), setupRadius.getValue()))
                    trigger("Block breaking detected above setup", false, false);
            }
        }
    }

    private void trigger(String reason, boolean carriedOnly, boolean all) {
        if (phase == Phase.FAILED || phase == Phase.DONE) return;
        storageOnly |= carriedOnly; emergency |= all;
        if (phase == Phase.ARMED) {
            PvpInputManager.releaseOthers(INPUT);
            mc.player.closeHandledScreen(); mc.setScreen(null);
        }
        if (phase == Phase.DEPOSITING || phase == Phase.OPENING || phase == Phase.VERIFYING || phase == Phase.EQUIPMENT) return;
        release(); target = null; route.clear();
        change(carriedOnly ? Phase.OPENING : Phase.MINING, reason);
    }

    private void mine() {
        if (target != null && !mc.world.getBlockState(target).isOf(Blocks.SPAWNER)) {
            broken.add(target); spawners.remove(target); target = null; lastProgress = tick;
            // Stop the old attack without dropping sneak between adjacent targets.
            PvpInputManager.suppressKey(INPUT, mc.options.attackKey, 2);
            mc.interactionManager.cancelBlockBreaking();
        }
        if (target == null) {
            target = spawners.stream().min(Comparator.<BlockPos>comparingInt(p -> visibleHit(p) == null ? 1 : 0)
                    .thenComparingDouble(p -> mc.player.squaredDistanceTo(Vec3d.ofCenter(p)))).orElse(null);
            lastProgress = tick;
            if (target == null) { change(Phase.COLLECTING, "Collecting dropped spawners"); collect(); return; }
        }
        int count = countSpawners();
        if (count != lastCount) { lastCount = count; lastProgress = tick; }
        if (tick - lastProgress > 240) { fail("Cannot break/reach spawner " + target.toShortString() + "; check permissions and tool"); return; }
        BlockHitResult hit = visibleHit(target);
        if (hit == null) { walkToward(target, true); return; }
        stopWalking();
        if (!pickaxe()) { fail("No usable pickaxe in inventory"); return; }
        PvpInputManager.holdKey(INPUT, mc.options.sneakKey);
        aim(hit.getPos(), 180);
        // Vanilla block progress respects server speed/permissions. Sneaking must reach
        // vanilla movement processing before the first interaction of a new target.
        if (!mc.player.isSneaking()
                || !(mc.crosshairTarget instanceof BlockHitResult crosshair) || !crosshair.getBlockPos().equals(target)) {
            PvpInputManager.suppressKey(INPUT, mc.options.attackKey, 2); return;
        }
        // Keep the actual attack binding held. Calling break-progress alone would be
        // cancelled by vanilla each tick while the attack binding was released.
        PvpInputManager.holdMouse(INPUT, PvpInputManager.MouseButton.ATTACK);
    }

    private boolean pickaxe() {
        var inventory = mc.player.getInventory();
        if (usablePick(inventory.getSelectedStack())) return true;
        for (int i = 0; i < 36; i++) if (usablePick(inventory.getStack(i))) {
            int slot = i < 9 ? i : inventory.getSelectedSlot();
            if (i >= 9) mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, i, slot, SlotActionType.SWAP, mc.player);
            PvpInputManager.tapHotbarSlot(INPUT, slot); return true;
        }
        return false;
    }

    private static boolean usablePick(ItemStack stack) {
        return stack.isIn(ItemTags.PICKAXES) && (!stack.isDamageable() || stack.getMaxDamage() - stack.getDamage() > 2);
    }

    private void collect() {
        release();
        int carried = countSpawners();
        if (carried != pickupCount) { pickupCount = carried; pickupQuietSince = tick; }
        ItemEntity nearest = null;
        for (Entity entity : mc.world.getEntities()) if (entity instanceof ItemEntity item && isSpawner(item.getStack())
                && item.squaredDistanceTo(Vec3d.ofCenter(anchor)) <= Math.pow(setupRadius.getValue() + 5, 2)
                && (nearest == null || mc.player.squaredDistanceTo(item) < mc.player.squaredDistanceTo(nearest))) nearest = item;
        if (nearest != null) {
            pickupQuietSince = tick;
            if (!inventoryHasSpace(nearest.getStack())) {
                // If the inventory was already full before the first drop, put
                // one carried stack into the ender chest to create a pickup slot.
                makePickupSpace = countSpawners() == 0;
                resumeCollection = true;
                change(Phase.OPENING, makePickupSpace
                        ? "Inventory full; opening ender chest to create pickup space"
                        : "Storing carried spawners to make room for remaining drops"); return;
            }
            if (tick - phaseStart > 240) {
                collectionMissing = true; change(Phase.OPENING, "Pickup incomplete; storing collected spawners"); return;
            }
            walkToward(nearest.getBlockPos(), false); return;
        }
        boolean accountedFor = carried + securedCount >= initialCount + broken.size();
        // Leave as soon as collected counts settle; retain a bounded grace period for delayed drops.
        if (!SpawnerThreatTracker.pickupReady(accountedFor, tick - pickupQuietSince, tick - phaseStart)) return;
        collectionMissing = !accountedFor;
        change(Phase.OPENING, "Opening ender chest");
        openChest();
    }

    private void openChest() {
        boolean verify = phase == Phase.VERIFYING;
        if (!mc.world.getBlockState(chest).isOf(Blocks.ENDER_CHEST)) { fail("Registered ender chest is missing"); return; }
        if (mc.world.getBlockState(chest.up()).isSolidBlock(mc.world, chest.up())) {
            fail("Ender chest is blocked above; clear access to store the remaining items"); return;
        }
        if (mc.player.currentScreenHandler instanceof GenericContainerScreenHandler handler) {
            // Server plugins may rename the menu. Identify the response to our own
            // registered ender-chest interaction, never by localized display text.
            int storageSlots = handler.getRows() * 9;
            if (!reopening || !awaitingOpen || handler.syncId != openedSync
                    || !SpawnerStorageCheck.validLayout(storageSlots, handler.slots.size())) {
                fail("Unexpected container response (rows=" + handler.getRows() + ", slots=" + handler.slots.size()
                        + ", server=" + handler.syncId + ", expected=" + openedSync + "); no items moved"); return;
            }
            if (verify && storageSlots != beforeChest.size()) {
                fail("Ender chest layout changed during verification; staying connected"); return;
            }
            Snapshot snapshot = incoming;
            if (snapshot == null || snapshot.syncId != handler.syncId || snapshot.stacks.size() != handler.slots.size()) {
                if (tick - phaseStart > 100) fail("Server did not send chest contents; close the menu and re-arm");
                return;
            }
            // The applied hook supplies authoritative contents. Reject mismatched/stale
            // state before issuing clicks into the actual server-provided slot layout.
            if (!contentsApplied(handler, snapshot)) {
                if (tick - phaseStart > 100) fail("Chest inventory did not synchronize; no unconfirmed items were moved");
                return;
            }
            if (!snapshot.emptyCursor || !handler.getCursorStack().isEmpty()) {
                fail("An item is held by the cursor; put it away before re-arming"); return;
            }
            incoming = null; awaitingOpen = false; chestSync = handler.syncId; reopening = false; nextAction = tick;
            if (verify) {
                if (!verified(snapshot.stacks)) {
                    if (++retries > 2) { fail("Storage not confirmed or ender chest full; remaining items are still carried"); return; }
                   
                    change(Phase.DEPOSITING, "Retrying storage with direct item placement"); deposit(); return;
                }
                finish(); return;
            }
            if (!continueLedger) {
                beforeChest = copy(snapshot.stacks.subList(0, storageSlots));
                promised = new ArrayList<>();
            }
            continueLedger = false;
            change(Phase.DEPOSITING, "Storing " + (emergency ? "inventory" : "spawners") + " in " + storageSlots + "-slot ender chest"); deposit(); return;
        }
        if (reopening && tick < nextAction) return;
        if (reopening && tick >= nextAction) { reopening = false; awaitingOpen = false; }
        if (tick < nextAction) return;
        BlockHitResult hit = visibleHit(chest);
        if (hit == null) { walkToward(chest, true); return; }
        release();
        if (mc.player.isSneaking()) return;
        aim(hit.getPos(), 180); incoming = null; openedSync = -1; awaitingOpen = true;
        mc.interactionManager.interactBlock(mc.player, Hand.MAIN_HAND, hit);
        reopening = true; nextAction = tick + 40;
    }

    private void deposit() {
        release();
        if (!(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler handler) || handler.syncId != chestSync) {
            fail("Ender chest closed before storage finished"); return;
        }
        if (tick < nextAction) return;
        if (!handler.getCursorStack().isEmpty()) { fail("Put the cursor item away before resuming storage"); return; }
        // Bounded batches preserve vanilla click ordering while removing per-stack idle waits.
        for (int moved = 0; moved < 4; moved++) {
            int slot = -1;
            for (int pass = 0; pass < 2 && slot < 0; pass++) for (int i = handler.getRows() * 9; i < handler.slots.size(); i++) {
                ItemStack stack = handler.getSlot(i).getStack();
                boolean eligible = isSpawner(stack) || emergency || makePickupSpace;
                if (!stack.isEmpty() && (pass == 0 ? isSpawner(stack) : eligible)) { slot = i; break; }
            }
            if (slot < 0) break;
            ItemStack stack = handler.getSlot(slot).getStack().copy();
            if (!hasSpace(handler, stack)) {
                disconnectCarrying("Ender chest is full; logging out with the remaining spawners"); return;
            }
            remember(stack);
            if (!placeStack(handler, slot, stack)) return;
            if (makePickupSpace && !isSpawner(stack)) {
                makePickupSpace = false;
                nextAction = tick + 1;
                return;
            }
            ItemStack after = handler.getSlot(slot).getStack();
            if (ItemStack.areItemsAndComponentsEqual(stack, after) && after.getCount() >= stack.getCount()) {
               
                nextAction = tick + 2; return; // Wait for the next tick instead of repeating an unchanged transfer in this batch.
            }
        }
        for (int i = handler.getRows() * 9; i < handler.slots.size(); i++) {
            ItemStack remaining = handler.getSlot(i).getStack();
            if (!remaining.isEmpty() && (emergency || isSpawner(remaining))) { nextAction = tick + 1; return; }
        }
        if (hasEquipment()) {
            mc.player.closeHandledScreen(); incoming = null; reopening = false;
            nextAction = tick + 1; change(Phase.EQUIPMENT, "Moving offhand / equipped items into storage"); return;
        }
        // Close/reopen forces a fresh server inventory snapshot. Prediction alone is
        // never enough to claim a successful deposit or disconnect.
        mc.player.closeHandledScreen(); incoming = null; reopening = false;
        nextAction = tick + 1;
        change(Phase.VERIFYING, "Verifying server chest contents");
    }

    private boolean contentsApplied(GenericContainerScreenHandler handler, Snapshot snapshot) {
        return SpawnerStorageCheck.applied(snapshot.stacks, handler.slots.size(), i -> handler.getSlot(i).getStack(),
                snapshot.revision, handler.getRevision(), ItemStack::getCount, ItemStack::areItemsAndComponentsEqual);
    }

    private boolean placeStack(GenericContainerScreenHandler handler, int source, ItemStack stack) {
        if (!handler.getSlot(source).canTakeItems(mc.player)) {
            fail("Server inventory slot does not allow moving this spawner"); return false;
        }
        int destination = -1;
        for (int pass = 0; pass < 2 && destination < 0; pass++) for (int i = 0; i < handler.getRows() * 9; i++) {
            var slot = handler.getSlot(i);
            ItemStack present = slot.getStack();
            if (!slot.canInsert(stack)) continue;
            if (pass == 0 ? !present.isEmpty() && ItemStack.areItemsAndComponentsEqual(present, stack)
                    && present.getCount() < slot.getMaxItemCount(stack) : present.isEmpty()) { destination = i; break; }
        }
        if (destination < 0) {
            disconnectCarrying("Ender chest has no space for the remaining spawners; logging out");
            return false;
        }
        // Same cursor actions as dragging: pick up, place, return any remainder.
        // Never use an outside-slot click, so this path cannot deliberately drop items.
        mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.PICKUP, mc.player);
        ItemStack held = handler.getCursorStack();
        if (held.isEmpty()) { nextAction = tick + 2; return false; }
        if (!ItemStack.areItemsAndComponentsEqual(held, stack)) {
            fail("Cursor changed during transfer; no chest slot was clicked"); return false;
        }
        mc.interactionManager.clickSlot(handler.syncId, destination, 0, SlotActionType.PICKUP, mc.player);
        if (!handler.getCursorStack().isEmpty())
            mc.interactionManager.clickSlot(handler.syncId, source, 0, SlotActionType.PICKUP, mc.player);
        if (!handler.getCursorStack().isEmpty()) { fail("Transfer interrupted; an item is still on the cursor"); return false; }
        return true;
    }

    private boolean hasEquipment() {
        var h = mc.player.playerScreenHandler;
        if (!h.getSlot(45).getStack().isEmpty() && (emergency || isSpawner(h.getSlot(45).getStack()))) return true;
        if (emergency) for (int i = 5; i <= 8; i++) if (!h.getSlot(i).getStack().isEmpty()) return true;
        return false;
    }

    private void equipment() {
        release();
        if (tick < nextAction) return;
        if (tick - phaseStart > 80) { fail("An equipped item cannot be removed; stored items are safe, staying connected"); return; }
        var handler = mc.player.playerScreenHandler;
        if (mc.player.currentScreenHandler != handler) { fail("Close the unexpected container and re-arm"); return; }
        for (int i : new int[]{45, 5, 6, 7, 8}) {
            ItemStack stack = handler.getSlot(i).getStack();
            if (!stack.isEmpty() && (emergency || isSpawner(stack))) {
                mc.interactionManager.clickSlot(handler.syncId, i, 0, SlotActionType.QUICK_MOVE, mc.player);
                nextAction = tick + 1; return;
            }
        }
        continueLedger = true; nextAction = tick + 1;
        change(Phase.OPENING, "Storing offhand / equipped items");
    }

    private void remember(ItemStack stack) {
        // The ledger tracks original quantities by item + components, including custom spawner data.
        int previous = count(promised, stack);
        int carried = 0;
        for (int i = 0; i < 36; i++) {
            ItemStack s = mc.player.getInventory().getStack(i);
            if (ItemStack.areItemsAndComponentsEqual(s, stack)) carried += s.getCount();
        }
        int deposited = countCurrentChest(stack) - count(beforeChest, stack);
        int required = carried + Math.max(0, deposited);
        if (required > previous) { ItemStack extra = stack.copy(); extra.setCount(required - previous); promised.add(extra); }
    }

    private int countCurrentChest(ItemStack sample) {
        if (!(mc.player.currentScreenHandler instanceof GenericContainerScreenHandler h)) return 0;
        int sum = 0;
        for (int i = 0; i < h.getRows() * 9; i++) if (ItemStack.areItemsAndComponentsEqual(h.getSlot(i).getStack(), sample)) sum += h.getSlot(i).getStack().getCount();
        return sum;
    }

    private boolean verified(List<ItemStack> server) {
        return mc.player.currentScreenHandler.getCursorStack().isEmpty() && SpawnerStorageCheck.confirmed(beforeChest, promised, server, emergency, ItemStack::getCount,
                ItemStack::areItemsAndComponentsEqual, SpawnerProtect::isSpawner) && !hasEquipment();
    }

    private static boolean hasSpace(GenericContainerScreenHandler h, ItemStack stack) {
        for (int i = 0; i < h.getRows() * 9; i++) {
            ItemStack in = h.getSlot(i).getStack();
            if (in.isEmpty() || (ItemStack.areItemsAndComponentsEqual(in, stack) && in.getCount() < in.getMaxCount())) return true;
        }
        return false;
    }

    private boolean inventoryHasSpace(ItemStack stack) {
        for (int i = 0; i < 36; i++) {
            ItemStack current = mc.player.getInventory().getStack(i);
            if (current.isEmpty() || (ItemStack.areItemsAndComponentsEqual(current, stack) && current.getCount() < current.getMaxCount())) return true;
        }
        return false;
    }

    private void finish() {
        mc.player.closeHandledScreen(); release();
        for (ItemStack stack : promised) if (isSpawner(stack)) securedCount += stack.getCount();
        if (resumeCollection && !storageOnly) {
            resumeCollection = false; collectionMissing = false; retries = 0;
            promised = beforeChest = List.of();
            change(Phase.COLLECTING, "Stored first batch; collecting remaining spawners"); return;
        }
        if (!storageOnly && broken.stream().anyMatch(p -> mc.world.getBlockState(p).isOf(Blocks.SPAWNER))) {
            fail("Server restored a spawner; storage is incomplete. Staying connected"); return;
        }
        if (collectionMissing) { fail("Carried spawners stored, but some drops were not collected. Staying connected"); return; }
        change(Phase.DONE, storageOnly ? "Carried items secured; remaining placed spawners were skipped for emergency" : "Spawners secured in ender chest");
        ClientModuleTools.disconnect("Spawner Protect: " + status);
    }

    private static List<ItemStack> copy(List<ItemStack> stacks) { return stacks.stream().map(ItemStack::copy).toList(); }
    private static int count(List<ItemStack> stacks, ItemStack sample) {
        int total = 0;
        for (ItemStack stack : stacks) if (ItemStack.areItemsAndComponentsEqual(stack, sample)) total += stack.getCount();
        return total;
    }
    private static boolean isSpawner(ItemStack stack) { return stack.isOf(Items.SPAWNER); }
    private int countSpawners() {
        int count = 0;
        for (int i = 0; i < 36; i++) if (isSpawner(mc.player.getInventory().getStack(i))) count += mc.player.getInventory().getStack(i).getCount();
        return count;
    }

    private BlockHitResult visibleHit(BlockPos pos) { return hitFrom(mc.player.getEyePos(), pos); }
    private BlockHitResult hitFrom(Vec3d eye, BlockPos pos) {
        // World-space rays deliberately have no camera/FOV test: targets behind the
        // player are eligible before turning. Probe faces when the center is obscured.
        double reach = mc.player.getBlockInteractionRange() - .1;
        Vec3d center = Vec3d.ofCenter(pos);
        if (eye.squaredDistanceTo(center) > (reach + 1) * (reach + 1)) return null;
        BlockHitResult centerHit = rayTo(eye, center, pos, reach);
        if (centerHit != null) return centerHit;
        for (Direction face : Direction.values()) {
            Vec3d point = center.add(face.getOffsetX() * .49, face.getOffsetY() * .49, face.getOffsetZ() * .49);
            BlockHitResult hit = rayTo(eye, point, pos, reach);
            if (hit != null) return hit;
        }
        return null;
    }

    private BlockHitResult rayTo(Vec3d eye, Vec3d point, BlockPos pos, double reach) {
        var hit = mc.world.raycast(new RaycastContext(eye, point, RaycastContext.ShapeType.OUTLINE, RaycastContext.FluidHandling.NONE, mc.player));
        return hit.getType() == HitResult.Type.BLOCK && hit.getBlockPos().equals(pos)
                && eye.squaredDistanceTo(hit.getPos()) <= reach * reach ? hit : null;
    }

    public static float targetYaw(float current, double dx, double dz) {
        float desired = (float)Math.toDegrees(Math.atan2(-dx, dz));
        return current + MathHelper.wrapDegrees(desired - current);
    }

    private boolean safeFeet(BlockPos p) {
        if (Math.abs(p.getX() - anchor.getX()) > setupRadius.getValue() + 4
                || Math.abs(p.getZ() - anchor.getZ()) > setupRadius.getValue() + 4
                || Math.abs(p.getY() - anchor.getY()) > 4 || !mc.world.isChunkLoaded(p.getX() >> 4, p.getZ() >> 4)) return false;
        for (int y = 0; y < 2; y++) {
            var s = mc.world.getBlockState(p.up(y));
            if (!s.getCollisionShape(mc.world, p.up(y)).isEmpty() || !s.getFluidState().isEmpty()) return false;
        }
        var floor = mc.world.getBlockState(p.down());
        return floor.isFullCube(mc.world, p.down()) && floor.getFluidState().isEmpty()
                && !floor.isOf(Blocks.MAGMA_BLOCK) && !floor.isOf(Blocks.CACTUS);
    }

    private ArrayDeque<BlockPos> findRoute(BlockPos goal, boolean interact) {
        BlockPos start = mc.player.getBlockPos();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>(); queue.add(start);
        Map<BlockPos, BlockPos> previous = new HashMap<>(); previous.put(start, null);
        BlockPos end = null;
        while (!queue.isEmpty() && previous.size() < 4096) {
            BlockPos p = queue.removeFirst();
            if (interact ? hitFrom(Vec3d.ofBottomCenter(p).add(0, 1.54, 0), goal) != null : p.equals(goal)) { end = p; break; }
            // Flat floor routes avoid jumping onto spawners or dropping into holes during recovery.
            for (Direction direction : Direction.Type.HORIZONTAL) {
                BlockPos next = p.offset(direction);
                if (!previous.containsKey(next) && safeFeet(next)) { previous.put(next, p); queue.addLast(next); }
            }
        }
        if (end == null) return null;
        ArrayDeque<BlockPos> result = new ArrayDeque<>();
        while (!end.equals(start)) { result.addFirst(end); end = previous.get(end); }
        return result;
    }

    private boolean reachable(BlockPos pos) { return visibleHit(pos) != null || findRoute(pos, true) != null; }

    private void walkToward(BlockPos goal, boolean interact) {
        PvpInputManager.release(INPUT); mc.interactionManager.cancelBlockBreaking();
        if (!goal.equals(routeGoal) || route.isEmpty() || tick >= nextPath) {
            var found = findRoute(goal, interact);
            route.clear(); routeGoal = goal; nextPath = tick + 20;
            if (found == null) {
                if (++routeStall > 60) fail("No safe route to " + goal.toShortString() + "; clear the path");
                return;
            }
            route.addAll(found);
        }
        if (route.isEmpty()) return;
        BlockPos step = route.peekFirst();
        if (!safeFeet(step)) { route.clear(); return; }
        Vec3d point = Vec3d.ofBottomCenter(step);
        double dx = point.x - mc.player.getX(), dz = point.z - mc.player.getZ();
        if (dx * dx + dz * dz < .035) { route.removeFirst(); return; }
        float yaw = (float)Math.toDegrees(Math.atan2(-dx, dz));
        float difference = MathHelper.wrapDegrees(yaw - mc.player.getYaw());
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(difference, -45, 45));
        if (Math.abs(difference) < 22) PvpInputManager.holdKey(INPUT, mc.options.forwardKey);
        if (lastPosition != null && mc.player.getEntityPos().squaredDistanceTo(lastPosition) < .0001) routeStall++;
        else routeStall = 0;
        lastPosition = mc.player.getEntityPos();
        if (routeStall > 100) fail("Walking blocked; staying connected with remaining items");
    }

    private void aim(Vec3d point, float speed) {
        Vec3d delta = point.subtract(mc.player.getEyePos());
        float yaw = targetYaw(mc.player.getYaw(), delta.x, delta.z);
        float pitch = (float)-Math.toDegrees(Math.atan2(delta.y, Math.hypot(delta.x, delta.z)));
        mc.player.setYaw(mc.player.getYaw() + MathHelper.clamp(MathHelper.wrapDegrees(yaw - mc.player.getYaw()), -speed, speed));
        mc.player.setPitch(mc.player.getPitch() + MathHelper.clamp(pitch - mc.player.getPitch(), -speed, speed));
    }

    private void stopWalking() {
        PvpInputManager.suppressKey(INPUT, mc.options.forwardKey, 2);
        PvpInputManager.suppressKey(INPUT, mc.options.backKey, 2);
        PvpInputManager.suppressKey(INPUT, mc.options.sprintKey, 2);
        PvpInputManager.suppressKey(INPUT, mc.options.jumpKey, 2);
        route.clear();
    }
    private void release() {
        PvpInputManager.release(INPUT);
        if (mc.interactionManager != null) mc.interactionManager.cancelBlockBreaking();
    }
    private void change(Phase next, String message) {
        phase = next; phaseStart = tick; status = message;
        if (next == Phase.COLLECTING) { pickupQuietSince = tick; pickupCount = countSpawners(); }
        if (mc.player != null) mc.player.sendMessage(Text.literal("[Spawner Protect] " + message), false);
    }
    private void fail(String message) {
        release(); awaitingOpen = false; incoming = null; change(Phase.FAILED, message);
        if (mc.player != null) mc.player.getInventory().setSelectedSlot(originalSlot);
    }

    private void disconnectCarrying(String message) {
        if (mc.player != null) mc.player.closeHandledScreen();
        release(); awaitingOpen = false; incoming = null;
        change(Phase.DONE, message);
        ClientModuleTools.disconnect("Spawner Protect: " + message);
    }
}
