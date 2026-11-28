package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.schematic.AuctionSession;
import com.zenya.utils.schematic.addon.SchematicPlan;
import com.zenya.utils.schematic.addon.VanillaSchematicPlacer;

import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.Item;
import net.minecraft.network.packet.Packet;
import net.minecraft.network.packet.s2c.play.BlockUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ChunkDeltaUpdateS2CPacket;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Zenya-native Auto Schematic Builder.
 *
 * Uses the user's newer:
 * - SchematicPlan
 * - VanillaSchematicPlacer
 * - AuctionSession
 *
 * Movement, pathing, inventory preparation, smooth rotation,
 * native placement and server verification remain delegated to
 * VanillaSchematicPlacer so the original behavior is preserved.
 */
public final class AutoBuilder extends Module {
    private static final int HELPER_RESERVE=128;
    private static final org.slf4j.Logger LOGGER =
            org.slf4j.LoggerFactory.getLogger("Auto Schematic Builder");
    // Start means build now. Prices are still available as an explicit option,
    // but should never make the primary button look like it did nothing.
    private final Setting<Boolean> calculatePrice=new Setting<>("Calculate Price",false);
    private boolean startAfterEstimate;
    private String notice="Choose a schematic";
    private Map<Item,BigDecimal> quotes=Map.of();
    private boolean quotesReady;
    private boolean nativePreview;
    /** World-chunk index avoids scanning a 60k+ cell schematic every frame. */
    private final Map<Long,java.util.List<SchematicPlan.Cell>> previewCellsByChunk=new java.util.HashMap<>();
    private Item helperMaterial=net.minecraft.item.Items.DIRT;
    private boolean helperChosen;
    private int helperQuoteIndex;
    private final Map<Item,BigDecimal> helperPrices=new LinkedHashMap<>();
    private final com.zenya.utils.schematic.addon.InventoryVerificationWindow inventoryWindow=new com.zenya.utils.schematic.addon.InventoryVerificationWindow();
    private enum Phase {
        IDLE,
        LOADED,
        ESTIMATING,
        HELPER_ESTIMATING,
        READY,
        BUYING,
        VERIFYING,
        BUILDING,
        STORAGING,
        COMPLETE,
        STOPPED,
        FAILED
    }

    private final Setting<String> schematicFile =
            new Setting<>("Schematic File", "");

    private final Setting<Boolean> load =
            new Setting<>("Load", false);

    private final Setting<Boolean> estimate =
            new Setting<>("Estimate Cost", false);

    private final Setting<Boolean> start =
            new Setting<>("Start Building", false);

    private final Setting<Double> spendLimit =
            new Setting<>("Spend Limit", 100_000_000.0, 0.0, 1_000_000_000.0);

    // 40 ticks is AuctionSession's server-safe lower bound. The old default
    // added an unnecessary second to every auction transition.
    private final Setting<Integer> auctionSpacing =
            new Setting<>("Auction Spacing", 40, 40, 200);

    private final Setting<Integer> auctionPages =
            new Setting<>("Auction Pages", 30, 1, 100);

    private final Setting<Double> aimVariation =
            new Setting<>("Aim Variation", 0.02, 0.0, 0.20);

    private final Setting<Double> pauseChance =
            new Setting<>("Pause Chance", 0.0, 0.0, 0.30);

    private final Setting<Boolean> humanizedMovement =
            new Setting<>("Humanized Movement", true);

    private final Setting<Double> turnSpeed =
            new Setting<>("Turn Speed", 180.0, 60.0, 300.0);

    private final Setting<Double> turnSoftness =
            new Setting<>("Turn Softness", 8.0, 2.0, 18.0);

    private final Setting<Double> recoveryTurnSpeed =
            new Setting<>("Bridge / Pillar Turn", 190.0, 80.0, 320.0);

    private final Setting<Integer> safeDrop =
            new Setting<>("Safe Drop", 0, 0, 0);

    private final Setting<Boolean> debug =
            new Setting<>("Debug", false);

    private final Setting<Boolean> preview =
            new Setting<>("Preview", true);

    private final Setting<Double> previewRange =
            new Setting<>("Preview Range", 48.0, 8.0, 160.0);

    private final Setting<Integer> previewLimit =
            new Setting<>("Preview Limit", 2500, 100, 6000);

    private final Setting<Color> missingColor =
            new Setting<>("Missing Color", new Color(120, 200, 255, 35));

    private final Setting<Color> targetColor =
            new Setting<>("Target Color", new Color(90, 255, 120, 110));

    private final Setting<Color> boundsColor =
            new Setting<>("Bounds Color", new Color(50, 200, 255, 80));

    private final VanillaSchematicPlacer placer = new VanillaSchematicPlacer();
    // Auction messages include recoverable listing changes. Terminal failures are
    // handled by tickBuying/tickEstimate after checking the session state.
    private final AuctionSession auction = new AuctionSession(this::onAuctionStatus);

    private Phase phase = Phase.IDLE;

    private SchematicPlan plan;
    private BlockPos origin;
    private Object worldIdentity;
    private boolean selectingArea;
    private BlockPos areaCornerA,areaCornerB,areaMin,areaMax;

    private BigDecimal quoted = BigDecimal.ZERO;
    private BigDecimal spent = BigDecimal.ZERO;

    private int totalAutomatic;
    private int completedAutomatic;
    private int lastCompleted = -1;
    private int idleTicks;

    // Auto-restock retry budgets: verification timeouts and mid-build material
    // runs bridge back into BUYING instead of failing the build outright.
    private int verifRestocks, buildRestocks;
    // Session shulker storage: frees inventory space mid-build instead of stopping.
    private final com.zenya.utils.schematic.addon.ShulkerBoxStorage storage=new com.zenya.utils.schematic.addon.ShulkerBoxStorage();
    private enum StoragePhase { NONE, WORKING, BUYING_BOX }
    private StoragePhase storagePhase=StoragePhase.NONE;
    private int storageBoxes;
    private int helperShortfall;
    // The run never stands still: READY ticks count down to an automatic
    // continue (restock/resume), and items the auction cannot supply are
    // recorded so later layers never wait on them.
    private int readyTicks;
    private int buyRetryCooldown;
    private int buySpaceWatch;
    private int deadNotice;
    private int unsuppliedNotice;
    private int heartbeat;
    private int traceTicks;
    private float hudProgress;
    private long hudFrameNanos;
    private final java.util.Set<Item> unavailableSupplies=new java.util.HashSet<>();

    public AutoBuilder() {
        super("Auto Schematic Builder", Category.DONUT);

        setDescription(
                "Loads schematics, checks materials, buys missing blocks and builds " +
                "using Zenya's native movement, rotation and verified placement."
        );

        addSetting(schematicFile.visibleWhen(()->false));
        addSetting(new com.zenya.setting.SectionSetting("Schematic"));
        addSetting(new com.zenya.setting.ActionSetting("Choose Schematic","Browse files and preview the build",()->mc.setScreen(new com.zenya.gui.SchematicPreviewScreen(mc.currentScreen,this))));
        addSetting(new com.zenya.setting.ActionSetting("Set Schematic Area","Right-click two opposite corners",this::beginAreaSelection));
        addSetting(new com.zenya.setting.ActionSetting("Start Building","Plan materials and build",this::requestStart));
        addSetting(new com.zenya.setting.ActionSetting("Resume Building","Resume the loaded plan",this::requestResume));
        addSetting(new com.zenya.setting.ActionSetting("Clear Schematic","Stop and remove the loaded schematic and its outline",this::clearSchematic));
        addSetting(new com.zenya.setting.SectionSetting("Auction"));
        addSetting(calculatePrice);
        addSetting(spendLimit);
        addSetting(new com.zenya.setting.SectionSetting("Preview"));
        addSetting(preview);
        addSetting(missingColor);
        addSetting(targetColor);
        addSetting(boundsColor);
    }

    @Override
    public void onEnable() {
        if(plan!=null&&mc.world==worldIdentity){
            phase=Phase.LOADED;
            start.setValue(true);
            tell("Build retained; resuming automatically.");
            return;
        }
        resetRuntime();
        tell("Choose a schematic, then Start Building. Movement and placement are planned automatically.");
    }

    @Override
    public void onDisable() {
        // Disabling parks the run without destroying it: the plan and origin
        // survive so re-enabling (or Resume Building) picks the build back up.
        placer.suspend();
        auction.cancel();
    }

    @Override
    public void onWorldChange() {
        selectingArea=false;areaCornerA=null;areaCornerB=null;areaMin=null;areaMax=null;
        if (plan != null) {
            // World change parks the run; nothing is destroyed and Resume in the
            // new world (or back in the old one) restarts from the world's state.
            placer.suspend();
            auction.cancel();
            phase=Phase.LOADED;
            tell("World changed; build parked. Resume Building continues from the world's state.");
            return;
        }
        resetRuntime();
    }

    @Override
    public boolean disableAfterFailure() {
        return false;
    }

    private void resetRuntime() {
        if(nativePreview)com.zenya.utils.schematic.addon.LitematicaBridge.clear();
        nativePreview=false;
        auction.cancel();
        placer.reset();

        phase = Phase.IDLE;

        plan = null;
        origin = null;
        previewCellsByChunk.clear();
        worldIdentity = null;
        selectingArea=false;areaCornerA=null;areaCornerB=null;areaMin=null;areaMax=null;

        quoted = BigDecimal.ZERO;
        spent = BigDecimal.ZERO;

        totalAutomatic = 0;
        completedAutomatic = 0;
        lastCompleted = -1;
        idleTicks = 0;
        startAfterEstimate=false;quotes=Map.of();quotesReady=false;inventoryWindow.reset();helperChosen=false;helperPrices.clear();
        readyTicks=0;buyRetryCooldown=0;deadNotice=0;unsuppliedNotice=0;unavailableSupplies.clear();
        buySpaceWatch=0;

        load.setValue(false);
        estimate.setValue(false);
        start.setValue(false);
    }

    private Path schematicFolder() {
        return mc.runDirectory.toPath().resolve("schematics");
    }

    private void loadPlan() {
        if (mc.player == null || mc.world == null) {
            fail("Join a world before loading a schematic.");
            return;
        }

        String raw = schematicFile.getValue();

        if (raw == null || raw.isBlank()) {
            fail("Enter a schematic file name first.");
            return;
        }

        try {
            Files.createDirectories(schematicFolder());

            Path root = schematicFolder().toRealPath();
            Path selected = root.resolve(raw.trim()).normalize();

            if (!Files.exists(selected)) {
                fail("Schematic not found: " + selected.getFileName());
                return;
            }

            selected = selected.toRealPath();

            if (!selected.startsWith(root) || !Files.isRegularFile(selected)) {
                fail("The schematic must be inside the schematics folder.");
                return;
            }

            String lower = selected.getFileName().toString().toLowerCase(Locale.ROOT);

            if (!lower.endsWith(".schem")
                    && !lower.endsWith(".nbt")
                    && !lower.endsWith(".litematic")) {
                fail("Supported formats: .schem, .nbt and .litematic.");
                return;
            }

            SchematicPlan loaded = SchematicPlan.load(selected);
            loaded.validateBuildable();
            int firstOccupiedY=loaded.cells.stream().mapToInt(cell->cell.offset().getY()).min().orElse(0);
            BlockPos selectedOrigin=mc.player.getBlockPos().down(firstOccupiedY);
            var end=selectedOrigin.add(loaded.width-1,loaded.height-1,loaded.length-1);
            if(selectedOrigin.getY()<mc.world.getBottomY() || end.getY()>mc.world.getTopYInclusive()
                    || !mc.world.getWorldBorder().contains(selectedOrigin) || !mc.world.getWorldBorder().contains(end))
                throw new IllegalArgumentException("The build extends beyond world limits.");

            plan = loaded;
            // Litematic regions often contain one or more empty padding layers.
            // Anchor the first actual block at the selected player level so an
            // empty metadata margin cannot make the entire build float.
            origin = selectedOrigin;
            rebuildPreviewIndex();
            selectingArea=false;areaCornerA=null;areaCornerB=null;areaMin=null;areaMax=null;
            worldIdentity = mc.world;
            if(net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("litematica")
                    &&nativePreviewSafe())
                nativePreview=com.zenya.utils.schematic.addon.LitematicaBridge.show(plan,origin);

            totalAutomatic = plan.automaticCells.size();
            quotes=Map.of();quotesReady=false;
            completedAutomatic = plan.automaticCompleted(origin);
            lastCompleted = completedAutomatic;

            quoted = BigDecimal.ZERO;
            spent = BigDecimal.ZERO;
            idleTicks = 0;

            configurePlacer();
            placer.begin(plan, origin);

            phase = Phase.LOADED;

            tell(
                    "Loaded " + selected.getFileName()
                    + " at " + origin.toShortString()
                    + " | " + totalAutomatic + " automatic"
                    + " | " + plan.manualTasks.size() + " manual"
                    + " | " + plan.optionalDataTasks.size() + " optional."
            );

            if (!plan.manualTasks.isEmpty()) {
                tell("Manual-only blocks will be skipped while automatic blocks continue.");
            }
        } catch (Exception e) {
            plan=null;origin=null;worldIdentity=null;
            fail(messageOf(e));
        }
    }

    private LinkedHashMap<Item, Integer> missingMaterials() {
        if(mc.player!=null&&mc.player.isCreative())return new LinkedHashMap<>();
        LinkedHashMap<Item, Integer> missing =
                new LinkedHashMap<>(plan.remaining(origin, -1));
        if(helperChosen)missing.merge(helperMaterial,HELPER_RESERVE,Integer::sum);

        missing.replaceAll(
                (item, wanted) -> Math.max(0, wanted - auction.count(item))
        );

        // Stock the auction already took payment for but that has not landed in
        // the inventory yet is counted as supply: it is never bought twice.
        missing.replaceAll(
                (item, wanted) -> Math.max(0, wanted - auction.owed(item))
        );

        missing.entrySet().removeIf(e -> e.getValue() <= 0);
        return missing;
    }

    /**
     * Items missing for the CURRENT layer only — the shopping list the placer
     * actually consumes next. The build never shops for the whole plan: it
     * builds each layer with what it has, buys only what that layer lacks,
     * and moves on. Small lists fit the inventory, auction trips stay short,
     * and the buy/stash/withdraw loops are structurally impossible.
     */
    private LinkedHashMap<Item, Integer> missingForLayer() {
        if(mc.player!=null&&mc.player.isCreative())return new LinkedHashMap<>();
        // The scheduler stores real world Y, while schematic cells store Y
        // relative to the selected origin. Passing world Y made every layer
        // requirement empty (for example world Y 68 never equals cell Y 0),
        // trapping WAITING_ITEM in an endless verify/rescan loop.
        int relativeLayer = origin == null ? -1 : placer.activeLayer() - origin.getY();
        LinkedHashMap<Item, Integer> missing =
                new LinkedHashMap<>(plan.remaining(origin, relativeLayer));
        if(helperChosen)missing.merge(helperMaterial,HELPER_RESERVE,Integer::sum);
        missing.replaceAll(
                (item, wanted) -> Math.max(0, wanted - auction.count(item))
        );
        missing.replaceAll(
                (item, wanted) -> Math.max(0, wanted - auction.owed(item))
        );
        missing.entrySet().removeIf(e -> e.getValue() <= 0);
        return missing;
    }

    private void beginEstimate() {
        if (plan == null || origin == null) {
            fail("Load a schematic first.");
            return;
        }

        LinkedHashMap<Item, Integer> missing = missingMaterials();

        if (missing.isEmpty()) {
            quoted = BigDecimal.ZERO;
            phase = Phase.READY;
            tell("Everything required is already in inventory.");
            return;
        }

        auction.cancel();

        auction.begin(
                missing,
                false,
                null,
                auctionSpacing.getValue(),
                auctionPages.getValue()
        );
        if(helperChosen)auction.requireFullStacks(java.util.Set.of(helperMaterial));

        phase = Phase.ESTIMATING;

        tell("Estimating " + totalUnits(missing) + " missing material units.");
    }

    private void beginBuild() {
        if (plan == null || origin == null) {
            fail("Load a schematic first.");
            return;
        }

        completedAutomatic = plan.automaticCompleted(origin);

        if (completedAutomatic >= totalAutomatic) {
            startPlacer();
            return;
        }

        LinkedHashMap<Item, Integer> missing = missingForLayer();

        if (helperShortfall > 0 && (mc.player == null || !mc.player.isCreative())) {
            if (auction.count(helperMaterial) >= HELPER_RESERVE) helperShortfall = 0;
            else missing.merge(helperMaterial, HELPER_RESERVE, Integer::sum);
        }
        // A build long enough to get hungry feeds itself: when nothing safe to
        // eat is on hand, a stack of steak joins the same shopping trip.
        if (needsFood()) missing.merge(net.minecraft.item.Items.COOKED_BEEF, 32, Integer::sum);

        // A fresh purchase round re-tests the market for previously unsupplied
        // items, so their mark clears itself as soon as a listing appears.
        unavailableSupplies.clear();unsuppliedNotice=0;

        if (missing.isEmpty()) {
            startPlacer();
            return;
        }        // Buy only what the current work needs, fitted to the free inventory
        // right now; the rest is re-bought automatically on later restock
        // rounds. Stacks that merge into partial stacks are always bought, even
        // with a full inventory. This never stops the run: if not even one
        // entry fits, space is freed first (shulker stash, sell, drop, box).
        int empty=0;
        for(int i=0;i<36;i++)if(mc.player.getInventory().getStack(i).isEmpty())empty++;
        LinkedHashMap<Item,Integer> fitting=new LinkedHashMap<>();
        int usedSlots=0;
        boolean first=true;
        for(var entry:missing.entrySet()) {
            int partial=0;
            for(int i=0;i<36;i++){var stack=mc.player.getInventory().getStack(i);if(stack.isOf(entry.getKey()))partial+=Math.max(0,stack.getMaxCount()-stack.getCount());}
            int maxCount=entry.getKey().getDefaultStack().getMaxCount();
            int slots=com.zenya.utils.schematic.BuilderApproval.slotsRequired(entry.getValue(),partial,maxCount);
            if(slots==0){fitting.put(entry.getKey(),entry.getValue());continue;}
            int freeSlots=Math.max(0,empty-usedSlots);
            if(slots>freeSlots){
                if(first){
                    // The first entry always buys at least one full stack so a
                    // restock round makes real progress, even when nearly all
                    // slots are taken; later entries shrink instead and their
                    // remainder is re-bought automatically next round.
                    int units=Math.max(0,freeSlots)*maxCount+partial;
                    if(units<=0){usedSlots=empty;first=false;continue;}
                    fitting.put(entry.getKey(),Math.min(entry.getValue(),Math.max(maxCount,units)));
                    usedSlots=empty;
                    first=false;
                    continue;
                }
                int units=freeSlots*maxCount+partial;
                if(units>0)fitting.put(entry.getKey(),Math.min(entry.getValue(),units));
                usedSlots=empty;
                first=false;
                continue;
            }
            fitting.put(entry.getKey(),entry.getValue());
            usedSlots+=slots;
            first=false;
        }
        missing=fitting;
        if(missing.isEmpty()){
            // No entry fits: the inventory is genuinely full of materials the
            // current work uses. Place them — placing frees slots and the
            // NEED_MATERIALS path buys the rest once there is room to receive
            // it. Re-entering storage here would just ping-pong forever.
            tell("Inventory full of build materials; placing them to free space, then buying the rest.");
            startPlacer();
            return;
        }
        // Materials stashed for later layers live in a carried box: withdraw
        // them instead of paying for them twice. Only with room to receive
        // them (a withdraw into a full inventory would click forever).
        if(!inventoryFull()&&storage.carriedBoxHas(missing.keySet())){
            tell("A carried shulker holds missing materials; withdrawing them before buying.");
            storage.startWithdraw(new java.util.HashSet<>(missing.keySet()));
            storagePhase=StoragePhase.WORKING;
            placer.suspend();
            phase=Phase.STORAGING;
            return;
 }
        BigDecimal budget =
                BigDecimal.valueOf(spendLimit.getValue()).subtract(spent).max(BigDecimal.ZERO);

        auction.cancel();

        auction.begin(
                missing,
                true,
                budget,
                auctionSpacing.getValue(),
                auctionPages.getValue()
        );
        // Price listings against every block still needed by the schematic,
        // not only the current layer's shopping trip. A discounted stack can
        // therefore be bought once, kept, and consumed by later layers.
        auction.valueAgainstPlan(plan.remaining(origin,-1));
        auction.requireFullStacks(java.util.Set.of(helperMaterial));

        phase = Phase.BUYING;
        readyTicks=0;

        tell(
                "Buying " + totalUnits(missing) + " units now; the rest is re-bought automatically. Budget: $"
                + budget.toPlainString()
        );
    }

    /** Bridges back into BUYING instead of failing: retries are effectively unlimited mid-build. */
    private void restock(LinkedHashMap<Item, Integer> missing, String cause, int round, int budget) {
        placer.suspend();
        if (round > budget) {
            // Long builds can exhaust the retry budget legitimately; report once
            // and keep trying rather than abandoning the build.
            if (round % 5 == 0) tell("Still restocking (" + cause + "): " + describe(missing));
        } else if (round == 1) {
            tell("Restock: " + cause + " — buying missing items automatically.");
        }
        beginBuild();
    }

    /** At least one new stack needs a slot the inventory does not have. */
    private boolean inventoryFull() {
        int empty = 0;
        for (int i = 0; i < 36; i++) if (mc.player.getInventory().getStack(i).isEmpty()) empty++;
        if (empty > 1) return false;
        var missing = missingForLayer();
        for (var entry : missing.entrySet()) {
            int partial = 0;
            for (int i = 0; i < 36; i++) {
                var stack = mc.player.getInventory().getStack(i);
                if (stack.isOf(entry.getKey())) partial += Math.max(0, stack.getMaxCount() - stack.getCount());
            }
            int slots = com.zenya.utils.schematic.BuilderApproval.slotsRequired(
                    entry.getValue(), partial, entry.getKey().getDefaultStack().getMaxCount());
            if (slots > empty) return true;
        }
        return false;
    }

    /** Needs anything edible the placer would accept (safe foods only). */
    private boolean needsFood() {
        if (mc.player == null) return false;
        if (mc.player.getHungerManager().getFoodLevel() > 17) return false;
        for (int i = 0; i < 36; i++) {
            var stack = mc.player.getInventory().getStack(i);
            if (!stack.getComponents().contains(net.minecraft.component.DataComponentTypes.FOOD)) continue;
            Item item = stack.getItem();
            if (item != net.minecraft.item.Items.ROTTEN_FLESH && item != net.minecraft.item.Items.SPIDER_EYE
                    && item != net.minecraft.item.Items.POISONOUS_POTATO && item != net.minecraft.item.Items.PUFFERFISH
                    && item != net.minecraft.item.Items.CHICKEN) return false;
        }
        return true;
    }

    /**
     * Frees inventory space through shulker storage instead of stopping: a
     * carried box first (its contents may already cover the deficit), otherwise
     * deposit surplus plain blocks — buying a box when none is carried.
     */
    private void enterStorage() {
        var needed = missingForLayer().keySet();
        // 1) A carried box holding still-needed materials supplies them AND
        //    empties the box for stashing in one flow. Only with room to
        //    receive — a full inventory cannot take the items.
        if (!needed.isEmpty() && !inventoryFull() && storage.carriedBoxHas(needed)) {
            storage.startWithdraw(new java.util.HashSet<>(needed));
            storagePhase = StoragePhase.WORKING;
            placer.suspend();
            phase = Phase.STORAGING;
            tell("Withdrawing needed materials from the carried shulker.");
            return;
        }
        // 2) Stash what the CURRENT layer does not consume (helpers and food
        //    stay too). Future-layer materials may go into the box: when their
        //    layer starts they show up as missing and the withdraw path pulls
        //    them back out before anything is bought — freeing space without
        //    ever re-buying stored materials.
        var keep = new java.util.HashSet<>(plan.remaining(origin, activeRelativeLayer()).keySet());
        keep.add(helperMaterial);
        keep.add(net.minecraft.item.Items.COOKED_BEEF);
        if (hasStashable(keep) && storage.hasBox()) {
            // A carried box is required: startDeposit places it immediately,
            // and without one the flow fails within a tick ("box left the
            // inventory"). Without a box the sell/drop fallback below frees
            // the space instead of buying one first.
            storage.startDeposit(keep);
            storagePhase = StoragePhase.WORKING;
            placer.suspend();
            phase = Phase.STORAGING;
            tell("Stashing blocks the current layer does not need in a shulker.");
            return;
        }
        // 3) Nothing stashable and no useful box: with room, buy what fits
        //    (the fit always buys at least one stack); with a full inventory
        //    of materials, place them — placing frees slots and the restock
        //    path buys the missing items as soon as they fit.
        if (!inventoryFull() && !missingMaterials().isEmpty()) {
            tell("Nothing to stash; buying what fits and continuing.");
            beginBuild();
        } else {
            startPlacer();
        }
    }

    /** True when the inventory holds a plain, non-food, non-shulker stack the build does not need. */
    private boolean hasStashable(java.util.Set<Item> needed) {
        for (int i = 0; i < 36; i++) {
            var stack = mc.player.getInventory().getStack(i);
            if (stack.isEmpty() || needed.contains(stack.getItem())) continue;
            if (stack.getComponents().contains(net.minecraft.component.DataComponentTypes.FOOD)) continue;
            if (stack.getItem() instanceof net.minecraft.item.BlockItem b
                    && b.getBlock() instanceof net.minecraft.block.ShulkerBoxBlock) continue;
            return true;
        }
        return false;
    }

    private void tickStoraging() {
        placer.tickRender();
        if (storage.tick()) return;
        String failure = storage.failure();
        storagePhase = StoragePhase.NONE;
        if (failure != null) {
            // Report ONCE, then clear: storage.failure() stays set until
            // cleared, so without this every tick re-reports the stale
            // failure and resets its own cooldown — an infinite spam loop
            // that also trapped the run in STORAGING forever.
            tell("Storage skipped: " + failure);
            storage.stop();
            storageRetry=30;
        }
        if(storageRetry>0){storageRetry--;return;}
        if (inventoryFull()) {
            // Still no room: sell or drop what this build does not need, one
            // action per tick (sellUsedMaterials), then re-enter the storage
            // flow or buy a box — the phase stays STORAGING until space exists.
            sellUsedMaterials();
            if(storagePhase==StoragePhase.NONE)storagePhase=StoragePhase.WORKING;
        } else {
            // Space is free: go straight back into buying whatever is still
            // missing (the trip continues where it left off; if nothing is
            // missing the placer starts inside beginBuild immediately).
            beginBuild();
        }
    }        /*
         * Sells what this build will not use again, then drops the leftovers.
         * Blocks already placed for every layer are safe to part with; anything
         * still required stays. Up to six /sell hand commands per second run
         * through the normal chat pipeline; whatever plain blocks survive a
         * full sell round are dropped the next tick, so the inventory always
         * frees up and the run never stalls on space.
         */
        private int sellCooldown;
    private int storageRetry;
        private void sellUsedMaterials() {
        if(sellCooldown>0){sellCooldown--;return;}
        // The keep-set is everything the build still consumes: the FULL
        // remaining requirement, never the currently missing map. Materials
        // that were just bought sit in the inventory, so they are "not
        // missing" at that moment — guarding by the missing map sold them
        // straight back out and re-bought them forever (the soul sand
        // buy/sell loop). Nothing the plan needs is ever sold here.
        var stillNeeded=new java.util.HashSet<>(plan.remaining(origin,-1).keySet());
        stillNeeded.add(helperMaterial);
        stillNeeded.add(net.minecraft.item.Items.COOKED_BEEF);
        int sold=0;
        for(int i=0;i<36&&sold<6;i++){
            var stack=mc.player.getInventory().getStack(i);
            if(stack.isEmpty()||stillNeeded.contains(stack.getItem()))continue;
            if(stack.getComponents().contains(net.minecraft.component.DataComponentTypes.FOOD))continue;
            if(stack.getItem() instanceof net.minecraft.item.BlockItem block&&block.getBlock() instanceof net.minecraft.block.ShulkerBoxBlock)continue;
            // /sell hand reads only a hotbar slot. A main-inventory stack must
            // be moved there first; selecting slot 9–35 did not do that.
            if(!moveToSellHand(i))continue;
            mc.player.networkHandler.sendChatCommand("sell hand");
            sold++;sellCooldown=2;
            break; // one hand stack per round; the drop pass re-checks inventory each tick
        }
        if(sold==0){
            // Sell round finished (or the server ignored it): drop the same
            // surplus blocks so the space is freed regardless of the server's
            // answer, then buy a fresh shulker for future overflow.
            // A new box only helps when something can actually be stashed in
            // it; a full inventory of build materials frees itself by being
            // placed, so building resumes instead of looping box purchases.
            var layerKeep=new java.util.HashSet<>(plan.remaining(origin,activeRelativeLayer()).keySet());
            layerKeep.add(helperMaterial);layerKeep.add(net.minecraft.item.Items.COOKED_BEEF);
            if(!hasStashable(layerKeep)){
                tell("Only materials the build still needs are carried; continuing to place them.");
                startPlacer();return;
            }
            int dropped=0;
            for(int i=0;i<36&&dropped<6;i++){
                var stack=mc.player.getInventory().getStack(i);
                if(stack.isEmpty()||stillNeeded.contains(stack.getItem()))continue;
                if(stack.getComponents().contains(net.minecraft.component.DataComponentTypes.FOOD))continue;
                if(stack.getItem() instanceof net.minecraft.item.BlockItem block&&block.getBlock() instanceof net.minecraft.block.ShulkerBoxBlock)continue;
                // A THROW click on the player screen handler tosses the whole
                // stack onto the ground (the Ctrl+Q path), genuinely freeing
                // the slot in one action. Handler slots offset the hotbar by 36.
                if(mc.player.currentScreenHandler==mc.player.playerScreenHandler
                    &&mc.player.playerScreenHandler.getCursorStack().isEmpty()){
                    int handlerSlot=i<9?i+36:i;
                    mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId,handlerSlot,1,
                        net.minecraft.screen.slot.SlotActionType.THROW,mc.player);
                    dropped++;sellCooldown=2;
                }
            }
            if(dropped>0){tell("Inventory full: dropped surplus blocks this build no longer needs.");return;}
            BigDecimal budget=BigDecimal.valueOf(spendLimit.getValue()).subtract(spent).max(BigDecimal.ZERO);
            auction.cancel();
            auction.begin(java.util.Map.of(net.minecraft.item.Items.SHULKER_BOX,1),true,budget,
                    auctionSpacing.getValue(),auctionPages.getValue());
            storagePhase=StoragePhase.BUYING_BOX;
            storageBoxes++;
            phase=Phase.BUYING;
            tell("Inventory still full; buying another shulker box for the overflow.");
            return;
        }
        tell("Inventory full: selling unused material blocks to free space.");
    }

    /** Makes a verified surplus stack the held stack for the normal /sell hand command. */
    private boolean moveToSellHand(int inventorySlot) {
        if(inventorySlot < 0 || inventorySlot >= 36
                || mc.player.currentScreenHandler != mc.player.playerScreenHandler
                || !mc.player.playerScreenHandler.getCursorStack().isEmpty()) return false;
        if(inventorySlot < 9) {
            mc.player.getInventory().setSelectedSlot(inventorySlot);
            return true;
        }
        int selected=mc.player.getInventory().getSelectedSlot();
        mc.interactionManager.clickSlot(mc.player.playerScreenHandler.syncId, inventorySlot, selected,
                net.minecraft.screen.slot.SlotActionType.SWAP, mc.player);
        return true;
    }

    private void startPlacer() {
        placer.helperMaterial(helperMaterial);
        configurePlacer();
        storage.configure(plan, origin);
        placer.begin(plan, origin);
        com.zenya.utils.schematic.addon.BuilderTrace.event("PLACER_START","layer="+placer.activeLayer()+" completed="+completedAutomatic);

        phase = Phase.VERIFYING;
        inventoryWindow.reset();
        idleTicks = 0;
        lastCompleted = plan.automaticCompleted(origin);

        tell("Checking stable inventory, then building supports, directional blocks and water tasks.");
    }

    @Override
    public void onTick() {
        try {
            tickController();
        } catch(Exception ex) {
            // A transient client/screen/world race must never discard a loaded
            // build. Park briefly, then run the same material/build pass again.
            if(plan != null && origin != null) {
                placer.suspend();
                auction.cancel();
                buyRetryCooldown=20;
                phase=Phase.READY;
                tell("Builder recovered from a temporary issue ("+messageOf(ex)+"); retrying automatically.");
            } else fail(messageOf(ex));
        }
    }
    private void tickController() {
        if (mc.player == null || mc.world == null) {
            if (plan != null) {
                // Disconnects do not kill the build: the plan is retained so
                // re-enabling the module in the same world resumes on its own.
                stopEverything(false, "Disconnected; the build is retained and resumes when you re-enable the builder.");
            }
            return;
        }

        if (plan != null && worldIdentity != mc.world) {
            onWorldChange();
            return;
        }
        // Death is a respawn-and-continue event, never an end: the plan and
        // origin stay loaded and the builder walks back to work on its own.
        if((busy()||start.getValue()||load.getValue())&&!mc.player.isAlive()) {
            placer.suspend();
            if(deadNotice++==0)tell("Died; respawning and resuming the build automatically.");
            return;
        }
        deadNotice=0;
        // Local creative-world integration hook.  A one-line request file in
        // the instance root contains a schematic filename.  It is consumed
        // once after the world loads, then the normal public builder pipeline
        // performs the complete build.  Production worlds never create this
        // file, and survival behavior is unchanged.
        Path testRequest=mc.runDirectory.toPath().resolve("frost-builder-test.txt");
        Path testOrigin=mc.runDirectory.toPath().resolve("frost-builder-test-origin.txt");
        if(mc.player.isCreative()&&plan==null&&phase==Phase.IDLE&&Files.isRegularFile(testRequest)){
            try{
                // The autonomous integration client runs offscreen. Mute it at
                // runtime as well as in options.txt so resource reloads cannot
                // leak placement or breaking sounds into the user's desktop.
                mc.options.getSoundVolumeOption(net.minecraft.sound.SoundCategory.MASTER).setValue(0.0);
                String requested=Files.readString(testRequest).trim();
                Files.deleteIfExists(testRequest);
                if(!requested.isBlank()){
                    // Exercise the exact walking/jumping/falling code used on
                    // survival servers. A creative player may persist flying
                    // between test runs, which would otherwise hover over an
                    // escape opening and make a valid descent look stuck.
                    mc.player.getAbilities().flying=false;
                    mc.player.sendAbilitiesUpdate();
                    // The compact trace already records the active target and
                    // state. Per-task scheduler logging can emit thousands of
                    // lines per second on a large redstone build and distort
                    // the movement cadence being tested.
                    // Keep the acceptance client light: BuilderTrace records
                    // one compact state snapshot per second. Per-task logging
                    // can emit thousands of lines on a large redstone build.
                    debug.setValue(false);
                    schematicFile.setValue(requested);
                    loadPlan();
                    if(plan!=null){
                        if(Files.isRegularFile(testOrigin)){
                            String[] xyz=Files.readString(testOrigin).trim().split(",");
                            if(xyz.length==3)origin=new BlockPos(Integer.parseInt(xyz[0]),Integer.parseInt(xyz[1]),Integer.parseInt(xyz[2]));
                        }else Files.writeString(testOrigin,origin.getX()+","+origin.getY()+","+origin.getZ());
                        com.zenya.utils.schematic.addon.BuilderTrace.start(selectedFile(),origin.toShortString());
                        if(!helperChosen)chooseDirectHelpers();
                        tell("Creative builder test started automatically.");
                        continueStart();
                    }
                }
            }catch(Exception testError){tell("Creative builder test could not start: "+messageOf(testError));}
        }
        // Eating is handled inside the placer between blocks; a starving
        // builder pauses PLACEMENT only — every other phase (buying steak,
        // storage, recovery) keeps running, so low hunger can never freeze
        // the whole controller.
        var miner=com.zenya.module.ModuleManager.INSTANCE.getModuleByName("Auto Miner");
        if(miner!=null&&miner.isEnabled()){placer.suspend();return;}
        // Keep building with the GUI open or the window unfocused: placement
        // runs through the normal input pipeline and continues without pause.
        placer.setUnfocused(!mc.isWindowFocused() || mc.currentScreen!=null);

        if (load.getValue()) {
            load.setValue(false);
            loadPlan();
        }

        if (estimate.getValue()) {
            estimate.setValue(false);
            beginEstimate();
        }

        if (start.getValue()) {
            start.setValue(false);
            if(plan==null)loadPlan();
            if(plan==null)return;
            readyTicks=0;buyRetryCooldown=0;
            if(!helperChosen&&!calculatePrice.getValue()){
                chooseDirectHelpers();
                continueStart();
            }
            else if(!helperChosen){helperPrices.clear();helperQuoteIndex=0;beginHelperQuote();}
            else continueStart();
        }

        configurePlacer();

        switch (phase) {
            case ESTIMATING -> tickEstimate();
            case HELPER_ESTIMATING -> tickHelperQuote();
            case BUYING -> tickBuying();            case VERIFYING -> {
                var missing=missingForLayer();
                // Materials for this layer are on hand: BUILD NOW. No settle
                // window, no waiting — the builder starts moving the moment
                // Start is pressed. The window only guards a purchase that is
                // still delivering.
                if(missing.isEmpty()){phase=Phase.BUILDING;buildRestocks=0;inventoryWindow.reset();break;}
                var result=inventoryWindow.observe(com.zenya.utils.schematic.addon.MaterialRequirementService.snapshot().counts(),false);
                if(result==com.zenya.utils.schematic.addon.InventoryVerificationWindow.Result.TIMED_OUT)
                    restock(missing,"inventory did not settle",++verifRestocks,3);
            }
            case BUILDING -> tickBuilding();
            case STORAGING -> tickStoraging();
            case READY -> tickReady();
            default -> {
            }
        }
    }

    /** Resume the next build/material pass on the very next game tick. */
    private void tickReady() {
        placer.tickRender();
        if(buyRetryCooldown>0)buyRetryCooldown--;
        readyTicks=0;
        if(plan==null||origin==null)return;
        if(startAfterEstimate){startAfterEstimate=false;beginBuild();return;}
        if(buyRetryCooldown>0)return;
        if(completedAutomatic>=totalAutomatic){finish();return;}
        tell("Continuing automatically: buying what fits, then building.");
        beginBuild();
    }

    private void tickEstimate() {
        auction.tick();

        if (auction.state() == AuctionSession.State.FAILED) {
            // A broken estimate never stops the run: report it and go straight
            // to buying, which re-prices everything it purchases anyway.
            tell("Estimate interrupted (" + auction.failure() + "); buying missing items directly.");
            auction.cancel();
            beginBuild();
            return;
        }

        if (auction.state() == AuctionSession.State.DONE) {
            quoted = auction.estimate();
            quotes=auction.itemEstimates();quotesReady=true;
            auction.cancel();

            phase = Phase.READY;

            tell(
                    "Estimated missing-material cost: $"
                    + quoted.toPlainString()
            );
            if(startAfterEstimate){startAfterEstimate=false;beginBuild();}
        }
    }

    private void tickBuying() {
        auction.tick();

        // Safety net: if the inventory filled up mid-purchase, free space
        // (shulker stash, sell, drop, buy a box) and restart the shopping trip
        // instead of letting the session wait forever.
        if(++buySpaceWatch>=100){
            buySpaceWatch=0;
            if(storagePhase==StoragePhase.NONE&&inventoryFull()){
                auction.cancel();
                enterStorage();
                return;
            }
        }

        if (auction.state() == AuctionSession.State.FAILED) {
            // Buying never gives up: report, release the session and restart
            // the same shopping trip after a short cooldown.
            tell("Buying hiccup (" + auction.failure() + "); restarting the purchase round.");
            auction.cancel();
            buyRetryCooldown=100;
            phase=Phase.READY;
            return;
        }

        if (auction.state() != AuctionSession.State.DONE) {
            return;
        }

        spent = spent.add(auction.spent());
        auction.cancel();

        tell(
                "Purchasing finished. Checking delivery. Spent $"
                + spent.toPlainString()
                + "."
        );

        if (storagePhase == StoragePhase.BUYING_BOX) {
            storagePhase = StoragePhase.NONE;
            enterStorage();
            return;
        }

        // Remember what the market could not supply this round so later
        // layers never wait on it. A later successful buy clears the mark.
        unavailableSupplies.clear();
        unavailableSupplies.addAll(auction.unsupplied());
        if(!unavailableSupplies.isEmpty()){
            var names=unavailableSupplies.stream().map(Item::getName).map(net.minecraft.text.Text::getString)
                .reduce((a,b)->a+", "+b).orElse("");
            tell("The auction has no listing for: "+names+". Keeping the build parked and retrying the material search.");
            buyRetryCooldown=100;
            phase=Phase.READY;
            return;
        }

        startPlacer();
    }

    private void tickBuilding() {
        // Keep aiming alive on the 20 TPS game clock as well as render frames.
        // This prevents a low-FPS/unfocused client from parking after one block.
        configurePlacer();
        placer.tickRender();
        chooseRuntimeHelper();
        if(++traceTicks>=20){traceTicks=0;com.zenya.utils.schematic.addon.BuilderTrace.snapshot("phase="+phase+" progress="+completedAutomatic+"/"+totalAutomatic+" "+placer.traceDetail());}
        // Starving with nothing safe to eat: pause placement, and after a
        // short wait buy a stack of steak (beginBuild adds it to the trip).
        // The rest of the state machine keeps running meanwhile.
        if (mc.player.getHungerManager().getFoodLevel() <= 6 && !placer.canEat()) {
            placer.suspend();
            placer.tickRender();
            completedAutomatic = plan.automaticCompleted(origin);
            if (++idleTicks >= 200) {
                tell("Starving with no food on hand; buying steak, then resuming.");
                beginBuild();
                idleTicks = 0;
            }
            return;
        }
        // Heartbeat: every 10 seconds the log shows exactly what the builder
        // is doing, so a silent stall is visible in the log immediately.
        if(++heartbeat>=200){
            heartbeat=0;
            tell("Building: "+completedAutomatic+"/"+totalAutomatic+" placed — "+placer.diagnostic());
        }

        int verifiedNow=placer.verifiedPositions();
        if(verifiedNow>=0)completedAutomatic=verifiedNow;


        if (completedAutomatic != lastCompleted) {
            lastCompleted = completedAutomatic;
            idleTicks = 0;
        } else {
            idleTicks++;
        }

        VanillaSchematicPlacer.Result result =
                placer.tick(
                        plan,
                        origin,
                        placer.activeLayer(),
                        aimVariation.getValue(),
                        pauseChance.getValue()
                );

        // Bridging, climbing, walking, inventory synchronization and a locked
        // placement target are real forward work even before a schematic block
        // is confirmed.  Do not carry the old idle counter across that work:
        // the first quiet scheduler tick after a long bridge used to trigger an
        // immediate rescan and discard the placement that bridge had unlocked.
        if (placer.activelyRecovering()) idleTicks = 0;

        // A target can remain technically WORKING forever when its route, support,
        // or server-side placement state changed without producing a block update.
        // Rebuild the scheduler from the real world after 30 seconds with no
        // verified progress. Already-correct blocks are discovered and skipped.
        if (result == VanillaSchematicPlacer.Result.WORKING && idleTicks >= 160
                && !placer.verifyingPlacement() && !placer.activelyRecovering()) {
            tell("No verified progress for 8 seconds; rescanning schematic positions and replanning.");
            startPlacer();
            return;
        }

        switch (result) {
            case LAYER_DONE -> {
                completedAutomatic =
                        plan.automaticCompleted(origin);

                if (completedAutomatic >= totalAutomatic) {
                    finish();
                }
            }

            case NEED_MATERIALS -> {
                LinkedHashMap<Item, Integer> missing =
                        missingForLayer();

                placer.suspend();

                if (missing.isEmpty()) {
                    tell("Material state changed; retrying placement.");
                    startPlacer();
                } else if (inventoryFull()) {
                    enterStorage();
                } else {
                    restock(missing, "out of materials", ++buildRestocks, 12);
                }
            }

            case WAITING -> {
                // A scheduler can report WAITING when every ready task lacks
                // an item. Do not leave the player staring at 0% until the
                // heartbeat expires: begin the next purchase pass immediately.
                var immediateMissing=missingForLayer();
                if(!immediateMissing.isEmpty()){
                    placer.suspend();
                    if(inventoryFull())enterStorage();
                    else beginBuild();
                    idleTicks=0;
                    break;
                }
                // A starved layer (all remaining tasks lack their item) shows
                // up as WAITING, so the watchdog must react in seconds, not
                // minutes: 3s of no progress triggers the layer restock.
                if (idleTicks >= 30) {
                    var snapshot=com.zenya.utils.schematic.addon.MaterialRequirementService.snapshot();
                    boolean shortage=!missingForLayer().isEmpty();
                    boolean helpersEmpty=snapshot.count(helperMaterial)<=plan.remaining(origin,activeRelativeLayer()).getOrDefault(helperMaterial,0)&&completedAutomatic<totalAutomatic;
                    if(shortage||helpersEmpty){
                        placer.suspend();
                        if(inventoryFull()){enterStorage();break;}
                        beginBuild();idleTicks=0;break;
                    }
                    // Waiting with materials means the placement graph itself is
                    // stale or blocked. A full world rescan is safer than leaving
                    // the build parked and still preserves exact state/facing checks.
                    if (idleTicks >= 60) {
                        tell("Builder was blocked; rescanning supports, routes and every remaining block.");
                        startPlacer();
                        return;
                    }
                }
            }

            case WORKING -> {
            }
        }
    }

    @Override
    public void onPacketReceive(Packet<?> packet) {
        if (plan == null) {
            return;
        }

        Object captured=worldIdentity;SchematicPlan capturedPlan=plan;
        mc.execute(()->{
        if(!isEnabled() || plan!=capturedPlan || worldIdentity!=captured || mc.world!=captured)return;
        if (packet instanceof BlockUpdateS2CPacket update) {
            placer.serverUpdate(
                    update.getPos(),
                    update.getState()
            );
            return;
        }

        if (packet instanceof ChunkDeltaUpdateS2CPacket delta) {
            delta.visitUpdates(placer::serverUpdate);
        }
        });
    }

    /**
     * Forward server/chat messages to this method from your normal
     * Zenya chat receive hook.
     */
    public void onServerMessage(String text) {
        if (text == null) {
            return;
        }

        if (phase == Phase.BUYING
                || phase == Phase.ESTIMATING) {
            auction.serverMessage(text);
        }
    }

    @Override
    public void onRender(
            MatrixStack matrices,
            float tickDelta
    ) {
        if (mc.world == null
                || mc.player == null
                || plan == null
                || origin == null) {
            return;
        }

        /*
         * Keep the original newer smooth-rotation controller.
         * This is what physically turns the player toward the
         * validated placement face.
         */
        if (phase == Phase.BUILDING) {
            placer.tickRender();
        }

        if (!preview.getValue()) {
            return;
        }

        Camera camera = RenderUtils.getCamera();

        if (camera == null) {
            return;
        }

        Vec3d cam = RenderUtils.getCameraPos(camera);
        Vec3d eye = mc.player.getEyePos();

        double range =
                previewRange.getValue();

        double rangeSq =
                range * range;

        RenderUtils.WorldBatch batch =
                RenderUtils.beginVisualBatch(matrices);

        Color missing =
                missingColor.getValue();

        Color target =
                targetColor.getValue();

        Color bounds =
                boundsColor.getValue();

        drawBuildBounds(
                batch,
                cam,
                bounds
        );
        if(selectingArea&&areaCornerA!=null)
            drawOutlinedBlock(batch,cam,areaCornerA,new Color(255,210,70,190));

        BlockPos activeTarget =
                placer.target(origin);

        int drawn = 0;
        int limit = previewLimit.getValue();

        int minChunkX=Math.floorDiv((int)Math.floor(eye.x-range),16);
        int maxChunkX=Math.floorDiv((int)Math.floor(eye.x+range),16);
        int minChunkZ=Math.floorDiv((int)Math.floor(eye.z-range),16);
        int maxChunkZ=Math.floorDiv((int)Math.floor(eye.z+range),16);
        previewLoop:
        for(int chunkX=minChunkX;chunkX<=maxChunkX;chunkX++)
        for(int chunkZ=minChunkZ;chunkZ<=maxChunkZ;chunkZ++)
        for (SchematicPlan.Cell cell : previewCellsByChunk.getOrDefault(
                net.minecraft.util.math.ChunkPos.toLong(chunkX,chunkZ),java.util.List.of())) {

            if (drawn >= limit) {
                break previewLoop;
            }

            BlockPos at =
                    origin.add(cell.offset());

            double dx =
                    at.getX() + 0.5 - eye.x;

            double dy =
                    at.getY() + 0.5 - eye.y;

            double dz =
                    at.getZ() + 0.5 - eye.z;

            if (dx * dx + dy * dy + dz * dz
                    > rangeSq) {
                continue;
            }

            if (!mc.world.isChunkLoaded(at)) {
                continue;
            }

            if (plan.verified(cell, origin)) {
                continue;
            }
            // Litematica supplies the full block models. Keep our highlight focused
            // on the current action instead of drawing a second lattice over it.
            if(nativePreview&&!at.equals(activeTarget))continue;

            Color color =
                    at.equals(activeTarget)
                            ? target
                            : missing;

            drawOutlinedBlock(
                    batch,
                    cam,
                    at,
                    color
            );

            drawn++;
        }

        batch.flush();
    }

    private void rebuildPreviewIndex(){
        previewCellsByChunk.clear();
        if(plan==null||origin==null)return;
        for(var cell:plan.automaticCells){
            BlockPos at=origin.add(cell.offset());
            long key=net.minecraft.util.math.ChunkPos.toLong(Math.floorDiv(at.getX(),16),Math.floorDiv(at.getZ(),16));
            previewCellsByChunk.computeIfAbsent(key,ignored->new java.util.ArrayList<>()).add(cell);
        }
    }

    /** Litematica rebuilds every covered preview chunk in background workers.
     * Use it for compact plans; large/sparse plans use Frost's range-capped
     * chunk index so loading the builder cannot freeze or tank client FPS. */
    private boolean nativePreviewSafe(){
        return plan!=null&&plan.automaticCells.size()<=20_000&&previewCellsByChunk.size()<=128;
    }

    private void drawBuildBounds(
            RenderUtils.WorldBatch batch,
            Vec3d cam,
            Color color
    ) {
        double x1 =
                origin.getX() - cam.x;

        double y1 =
                origin.getY() - cam.y;

        double z1 =
                origin.getZ() - cam.z;

        double x2 =
                x1 + plan.width;

        double y2 =
                y1 + plan.height;

        double z2 =
                z1 + plan.length;

        double w = 0.025;

        edgeX(batch, x1, x2, y1, z1, w, color);
        edgeX(batch, x1, x2, y1, z2, w, color);
        edgeZ(batch, z1, z2, x1, y1, w, color);
        edgeZ(batch, z1, z2, x2, y1, w, color);

        edgeX(batch, x1, x2, y2, z1, w, color);
        edgeX(batch, x1, x2, y2, z2, w, color);
        edgeZ(batch, z1, z2, x1, y2, w, color);
        edgeZ(batch, z1, z2, x2, y2, w, color);

        edgeY(batch, y1, y2, x1, z1, w, color);
        edgeY(batch, y1, y2, x2, z1, w, color);
        edgeY(batch, y1, y2, x1, z2, w, color);
        edgeY(batch, y1, y2, x2, z2, w, color);
    }

    private static void drawOutlinedBlock(
            RenderUtils.WorldBatch batch,
            Vec3d cam,
            BlockPos pos,
            Color base
    ) {
        double inset = 0.002;

        double x1 =
                pos.getX() - cam.x + inset;

        double y1 =
                pos.getY() - cam.y + inset;

        double z1 =
                pos.getZ() - cam.z + inset;

        double x2 =
                pos.getX() + 1 - cam.x - inset;

        double y2 =
                pos.getY() + 1 - cam.y - inset;

        double z2 =
                pos.getZ() + 1 - cam.z - inset;

        int alpha =
                Math.max(
                        8,
                        Math.min(
                                255,
                                base.getAlpha()
                        )
                );

        Color fill =
                new Color(
                        base.getRed(),
                        base.getGreen(),
                        base.getBlue(),
                        Math.max(5, alpha / 4)
                );

        Color edge =
                new Color(
                        base.getRed(),
                        base.getGreen(),
                        base.getBlue(),
                        Math.min(255, alpha * 2)
                );

        batch.renderFilledBox(
                x1,
                y1,
                z1,
                x2,
                y2,
                z2,
                fill
        );

        double w = 0.006;

        edgeX(batch, x1, x2, y1, z1, w, edge);
        edgeX(batch, x1, x2, y1, z2, w, edge);
        edgeX(batch, x1, x2, y2, z1, w, edge);
        edgeX(batch, x1, x2, y2, z2, w, edge);

        edgeZ(batch, z1, z2, x1, y1, w, edge);
        edgeZ(batch, z1, z2, x1, y2, w, edge);
        edgeZ(batch, z1, z2, x2, y1, w, edge);
        edgeZ(batch, z1, z2, x2, y2, w, edge);

        edgeY(batch, y1, y2, x1, z1, w, edge);
        edgeY(batch, y1, y2, x1, z2, w, edge);
        edgeY(batch, y1, y2, x2, z1, w, edge);
        edgeY(batch, y1, y2, x2, z2, w, edge);
    }

    private static void edgeX(
            RenderUtils.WorldBatch batch,
            double x1,
            double x2,
            double y,
            double z,
            double w,
            Color color
    ) {
        batch.renderFilledBox(
                Math.min(x1, x2),
                y - w / 2.0,
                z - w / 2.0,
                Math.max(x1, x2),
                y + w / 2.0,
                z + w / 2.0,
                color
        );
    }

    private static void edgeY(
            RenderUtils.WorldBatch batch,
            double y1,
            double y2,
            double x,
            double z,
            double w,
            Color color
    ) {
        batch.renderFilledBox(
                x - w / 2.0,
                Math.min(y1, y2),
                z - w / 2.0,
                x + w / 2.0,
                Math.max(y1, y2),
                z + w / 2.0,
                color
        );
    }

    private static void edgeZ(
            RenderUtils.WorldBatch batch,
            double z1,
            double z2,
            double x,
            double y,
            double w,
            Color color
    ) {
        batch.renderFilledBox(
                x - w / 2.0,
                y - w / 2.0,
                Math.min(z1, z2),
                x + w / 2.0,
                y + w / 2.0,
                Math.max(z1, z2),
                color
        );
    }

    private void finish() {
        completedAutomatic =
                plan == null
                        ? 0
                        : plan.automaticCompleted(origin);

        placer.reset();
        auction.cancel();

        phase = Phase.COMPLETE;
        if(plan!=null&&plan.manualTasks.isEmpty()&&mc.player!=null)
            mc.player.sendMessage(Text.literal("Base is finished"),true);

        tell(
                (plan.manualTasks.isEmpty()?"Base is finished: ":"Automatic build finished; manual setup remains: ")
                + completedAutomatic
                + "/"
                + totalAutomatic
                + " automatic blocks verified."
        );

        if (plan != null
                && !plan.manualTasks.isEmpty()) {
            tell(
                    plan.manualTasks.size()
                    + " manual setup position(s) still remain."
            );
        }
    }

    private void stopEverything(
            boolean message,
            String reason
    ) {
        startAfterEstimate=false;
        placer.suspend();
        auction.cancel();

        // Park, never destroy: the plan and origin survive every stop so the
        // builder can always find its way back into the build on its own.
        phase = Phase.STOPPED;

        load.setValue(false);
        estimate.setValue(false);
        start.setValue(false);

        if (message && reason != null) {
            tell(reason);
        }
    }

    /**
     * Reports a problem without ending anything: the phase parks as STOPPED so
     * Start/Resume (or the next automatic continue) always finds the run again.
     * Only pre-start input problems (bad file, no world) land here.
     */
    private void fail(String reason) {
        placer.suspend();
        auction.cancel();

        phase = Phase.STOPPED;

        tell(
                "Problem: "
                + (reason == null
                        ? "Unknown issue."
                        : reason)
                + " — press Start Building to try again."
        );
    }

    private void tell(String message) {
        com.zenya.utils.schematic.addon.BuilderTrace.event("STATUS",message);
        notice=message;
        LOGGER.info("phase={} {}", phase, message);
        // The compact Frost progress card is the user-facing status. Detailed
        // diagnostics stay in the builder log instead of flooding chat with
        // Minecraft-font progress lines every few seconds.
    }

    private static String describe(
            Map<Item, Integer> items
    ) {
        StringBuilder out =
                new StringBuilder();

        for (Map.Entry<Item, Integer> entry
                : items.entrySet()) {

            if (!out.isEmpty()) {
                out.append(", ");
            }

            out.append(entry.getValue())
                    .append(" x ")
                    .append(
                            net.minecraft.registry.Registries.ITEM
                                    .getId(entry.getKey())
                    );
        }

        return out.toString();
    }

    private static int totalUnits(
            Map<Item, Integer> items
    ) {
        return items.values()
                .stream()
                .mapToInt(Integer::intValue)
                .sum();
    }

    private static String messageOf(
            Throwable throwable
    ) {
        if (throwable == null) {
            return "Unknown error.";
        }

        String message =
                throwable.getMessage();

        return message == null
                || message.isBlank()
                ? throwable.getClass()
                        .getSimpleName()
                : message;
    }

    public String getInfoString() {
        if (plan == null) {
            return phase.name();
        }

        int percent =
                totalAutomatic <= 0
                        ? 0
                        : (int) Math.round(
                                completedAutomatic
                                        * 100.0
                                        / totalAutomatic
                        );

        return phase.name()
                + " "
                + percent
                + "%";
    }

    private boolean busy(){return phase==Phase.HELPER_ESTIMATING||phase==Phase.ESTIMATING||phase==Phase.BUYING||phase==Phase.BUILDING||phase==Phase.VERIFYING||phase==Phase.STORAGING;}
    private int activeRelativeLayer(){return origin==null?-1:placer.activeLayer()-origin.getY();}

    private void configurePlacer(){
        // Movement is an implementation detail, not a user tuning exercise.
        // Vary a narrow, safe profile per verified progress/layer so motion is
        // human without introducing random decisions or unstable aim.
        int signature=completedAutomatic*31+Math.max(0,placer.activeLayer())*17;
        double wave=Math.sin(signature*.61803398875);
        // Fast enough to keep a continuous build cadence while retaining a
        // curved, frame-by-frame vanilla camera path. The old 180 degree cap
        // spent multiple seconds turning between adjacent cells.
        double automaticSpeed=286.0+wave*12.0;
        double automaticSoftness=4.3+Math.abs(wave)*.8;
        double recoverySpeed=282.0-wave*10.0;
        placer.configure(debug.getValue(),safeDrop.getValue(),true,
                automaticSpeed,automaticSoftness,recoverySpeed);
    }

    /** Starts a two-click, in-world placement-volume selection. */
    public void beginAreaSelection(){
        if(mc.player==null||mc.world==null){tell("Join a world first.");return;}
        if(plan==null){tell("Choose a schematic before setting its area.");return;}
        if(busy()){tell("Stop the active build before moving its area.");return;}
        selectingArea=true;areaCornerA=null;areaCornerB=null;areaMin=null;areaMax=null;
        mc.setScreen(null);
        tell("Area selection: right-click the first corner, then the opposite corner.");
    }

    /** MouseMixin calls this before Minecraft handles the use click. */
    public static boolean selectAreaCorner(){
        var module=com.zenya.module.ModuleManager.INSTANCE.getModuleByName("Auto Schematic Builder");
        if(!(module instanceof AutoBuilder builder)||!builder.selectingArea||mc.player==null||mc.world==null||mc.currentScreen!=null)
            return false;
        if(builder.plan==null||builder.worldIdentity!=mc.world){
            builder.selectingArea=false;builder.tell("Area selection cancelled because the world or schematic changed.");return true;
        }
        if(!(mc.crosshairTarget instanceof BlockHitResult hit)||hit.getType()!=HitResult.Type.BLOCK){
            builder.tell("Aim at a loaded corner block.");return true;
        }
        BlockPos clicked=hit.getBlockPos().toImmutable();
        if(builder.areaCornerA==null){
            builder.areaCornerA=clicked;
            builder.tell("Corner 1 saved at "+clicked.toShortString()+". Right-click the opposite corner.");
            return true;
        }
        builder.areaCornerB=clicked;
        BlockPos min=new BlockPos(Math.min(builder.areaCornerA.getX(),clicked.getX()),Math.min(builder.areaCornerA.getY(),clicked.getY()),Math.min(builder.areaCornerA.getZ(),clicked.getZ()));
        BlockPos max=new BlockPos(Math.max(builder.areaCornerA.getX(),clicked.getX()),Math.max(builder.areaCornerA.getY(),clicked.getY()),Math.max(builder.areaCornerA.getZ(),clicked.getZ()));
        int width=max.getX()-min.getX()+1,height=max.getY()-min.getY()+1,length=max.getZ()-min.getZ()+1;
        if(width<builder.plan.width||height<builder.plan.height||length<builder.plan.length){
            builder.areaCornerB=null;
            builder.tell("Selected "+width+" x "+height+" x "+length+" is too small. Need at least "
                    +builder.plan.width+" x "+builder.plan.height+" x "+builder.plan.length+"; corner 1 was kept.");
            return true;
        }
        BlockPos end=min.add(builder.plan.width-1,builder.plan.height-1,builder.plan.length-1);
        if(end.getY()>mc.world.getTopYInclusive()||min.getY()<mc.world.getBottomY()
                ||!mc.world.getWorldBorder().contains(min)||!mc.world.getWorldBorder().contains(end)){
            builder.areaCornerB=null;builder.tell("That area would put the schematic outside the world limits; corner 1 was kept.");return true;
        }
        builder.areaMin=min.toImmutable();builder.areaMax=max.toImmutable();builder.origin=builder.areaMin;
        builder.rebuildPreviewIndex();
        builder.selectingArea=false;builder.phase=Phase.LOADED;
        builder.configurePlacer();builder.placer.begin(builder.plan,builder.origin);
        builder.completedAutomatic=builder.plan.automaticCompleted(builder.origin);builder.lastCompleted=builder.completedAutomatic;
        if(builder.nativePreview)com.zenya.utils.schematic.addon.LitematicaBridge.clear();
        builder.nativePreview=net.fabricmc.loader.api.FabricLoader.getInstance().isModLoaded("litematica")
                &&builder.nativePreviewSafe()
                &&com.zenya.utils.schematic.addon.LitematicaBridge.show(builder.plan,builder.origin);
        builder.tell("Schematic area set at "+builder.origin.toShortString()+" inside the selected "
                +width+" x "+height+" x "+length+" volume.");
        return true;
    }

    /** Explicitly forgets this run and removes every preview; placed world blocks are untouched. */
    private void clearSchematic(){
        placer.reset();
        auction.cancel();
        storage.stop();
        com.zenya.utils.schematic.addon.LitematicaBridge.clear();
        nativePreview=false;
        plan=null;origin=null;previewCellsByChunk.clear();worldIdentity=null;selectingArea=false;areaCornerA=null;areaCornerB=null;areaMin=null;areaMax=null;
        schematicFile.setValue("");
        notice="Choose a schematic";
        quotes=Map.of();quotesReady=false;helperChosen=false;helperPrices.clear();unavailableSupplies.clear();
        phase=Phase.IDLE;totalAutomatic=completedAutomatic=0;lastCompleted=-1;idleTicks=readyTicks=0;
        load.setValue(false);estimate.setValue(false);start.setValue(false);
        tell("Loaded schematic and preview outline cleared.");
    }
    private void onAuctionStatus(String message){tell(message);}
    private void chooseDirectHelpers(){
        // Navigation uses a predictable expendable block. Keeping this fixed
        // avoids switching a schematic material into scaffolding mid-layer.
        helperMaterial=net.minecraft.item.Items.DIRT;
        helperChosen=true;
        helperShortfall=mc.player!=null&&mc.player.isCreative()
                ?0:Math.max(0,HELPER_RESERVE-auction.count(helperMaterial));
    }

    /**
     * Prefer the safe full block with the largest real surplus over everything
     * the unfinished schematic still needs. This lets spare dirt/cobble/etc.
     * become scaffolding, then automatically moves to another surplus material
     * before the build needs that item itself.
     */
    private void chooseRuntimeHelper(){
        if(mc.player==null||plan==null||origin==null)return;
        helperMaterial=net.minecraft.item.Items.DIRT;
        placer.helperMaterial(helperMaterial);
    }
    private void continueStart(){
        startAfterEstimate=false;
        verifRestocks=0;buildRestocks=0;storageBoxes=0;storagePhase=StoragePhase.NONE;readyTicks=0;buyRetryCooldown=0;unsuppliedNotice=0;storageRetry=0;sellCooldown=0;heartbeat=0;
        buySpaceWatch=0;
        if(mc.player!=null&&mc.player.isCreative()){
            quotes=Map.of();quotesReady=true;quoted=BigDecimal.ZERO;
            tell("Creative inventory ready; building the first layer now.");
            beginBuild();
        }else if(calculatePrice.getValue()){
            startAfterEstimate=true;
            beginEstimate();
            if(phase==Phase.READY){startAfterEstimate=false;beginBuild();}
        }else{
            quotes=Map.of();quotesReady=false;quoted=BigDecimal.ZERO;
            tell("Price estimate off: buying missing items, then building automatically.");
            beginBuild();
        }
    }
    private void beginHelperQuote(){
        if(helperQuoteIndex>=1){
            if(helperPrices.isEmpty()){
                helperMaterial=net.minecraft.item.Items.DIRT;helperChosen=true;helperShortfall=HELPER_RESERVE;
                tell("No helper reserve found; 128 dirt will be bought for bridging and pillars.");
                continueStart();return;
            }
            helperMaterial=net.minecraft.item.Items.DIRT;helperChosen=true;helperShortfall=Math.max(0,HELPER_RESERVE-auction.count(helperMaterial));
            tell("Helper reserve: 128 dirt for air bridging and pillars.");continueStart();return;
        }
        var item=net.minecraft.item.Items.DIRT;
        int required=plan.remaining(origin,-1).getOrDefault(item,0);
        if(auction.count(item)>=required+HELPER_RESERVE){helperMaterial=item;helperChosen=true;tell("Using 128 dirt for bridging and pillars.");continueStart();return;}
        auction.begin(Map.of(item,HELPER_RESERVE),false,BigDecimal.ZERO,auctionSpacing.getValue(),auctionPages.getValue());
        auction.requireFullStacks(java.util.Set.of(item));phase=Phase.HELPER_ESTIMATING;
        tell("Checking a 128-dirt helper reserve.");
    }
    private void tickHelperQuote(){
        auction.tick();
        if(auction.state()!=AuctionSession.State.DONE&&auction.state()!=AuctionSession.State.FAILED)return;
        if(auction.state()==AuctionSession.State.DONE)helperPrices.put(net.minecraft.item.Items.DIRT,auction.estimate());
        auction.cancel();helperQuoteIndex++;beginHelperQuote();
    }
    public void requestStart(){
        if(mc.player==null||mc.world==null){tell("Join a world first.");return;}
        if(!isEnabled())setEnabled(true);
        if(busy()){tell("Stop the active build first.");return;}
        // Validate/load on the click itself. The preview stays open on an
        // error, so a missing Litematica dependency or bad file is visible
        // instead of looking like Start was ignored.
        if(plan==null)loadPlan();
        if(plan==null)return;
        com.zenya.utils.schematic.addon.BuilderTrace.start(selectedFile(),origin==null?"unset":origin.toShortString());
        phase=plan==null?Phase.IDLE:Phase.LOADED;
        start.setValue(true);tell("Starting build: preparing the first layer now.");
    }
    public void requestResume(){
        if(plan==null||worldIdentity!=mc.world){tell("Load a schematic in this world first.");return;}
        if(busy()){tell("Stop the active operation first.");return;}
        if(!isEnabled())setEnabled(true);
        com.zenya.utils.schematic.addon.BuilderTrace.start(selectedFile(),origin.toShortString());
        if(!helperChosen){start.setValue(true);return;}
        startPlacer();
    }
    public SchematicPlan previewPlan(){return plan;}
    public String selectedFile(){return schematicFile.getValue();}
    public String previewStatus(){return phase==Phase.BUILDING?placer.summary():notice;}
    public String stageLabel(){return getInfoString();}
    public String getStatus(){return getInfoString();}
    public Map<Item,BigDecimal> materialQuotes(){return quotes;}
    public boolean quoteReady(){return quotesReady;}
    public int inventoryCount(Item item){return mc.player==null?0:auction.count(item);}
    public Map<Item,Integer> placedMaterials(){
        var out=new java.util.HashMap<Item,Integer>();if(plan==null||mc.world==null)return out;
        try{var total=com.zenya.utils.schematic.addon.MaterialRequirementService.total(plan).counts();var left=plan.remaining(origin,-1);
            total.forEach((item,n)->out.put(item,Math.max(0,n-left.getOrDefault(item,0))));}catch(IllegalStateException ignored){}
        return out;
    }
    public java.util.List<String> schematicFiles() throws Exception {
        Files.createDirectories(schematicFolder());
        try(var paths=Files.walk(schematicFolder(),4)){
            return paths.filter(Files::isRegularFile).filter(p->{String n=p.toString().toLowerCase(Locale.ROOT);return n.endsWith(".schem")||n.endsWith(".litematic")||n.endsWith(".nbt");})
                .map(p->schematicFolder().relativize(p).toString()).sorted(String.CASE_INSENSITIVE_ORDER).toList();
        }
    }
    public void selectFile(String name){if(busy()||placer.helpersRemaining()>0){tell("Finish the active build and helper cleanup before changing files.");return;}schematicFile.setValue(name);helperChosen=false;loadPlan();}
    public String importSchematic(Path source) {
        if (busy() || placer.helpersRemaining() > 0) return "Finish the active build before importing another schematic.";
        try {
            if (source == null || !Files.isRegularFile(source)) return "Drop one schematic file.";
            String name=source.getFileName().toString(),lower=name.toLowerCase(Locale.ROOT);
            if (!(lower.endsWith(".schem")||lower.endsWith(".litematic")||lower.endsWith(".nbt")))
                return "Supported files: .schem, .litematic, and .nbt";
            Files.createDirectories(schematicFolder());
            Path target=schematicFolder().resolve(name).normalize();
            int suffix=2,dot=name.lastIndexOf('.');String stem=dot<0?name:name.substring(0,dot),ext=dot<0?"":name.substring(dot);
            while(Files.exists(target)&&!Files.isSameFile(source,target)) target=schematicFolder().resolve(stem+" "+suffix+++ext).normalize();
            if(!Files.exists(target)) Files.copy(source,target);
            selectFile(schematicFolder().relativize(target).toString());
            return plan==null?notice:"Imported "+target.getFileName();
        } catch(Exception ex) { return "Import failed: "+ex.getMessage(); }
    }
    public void moveOrigin(int dx,int dy,int dz) {
        if(plan==null||origin==null||busy()) return;
        origin=origin.add(dx,dy,dz);areaMin=null;areaMax=null;areaCornerA=null;areaCornerB=null;selectingArea=false;
        rebuildPreviewIndex();
        configurePlacer();placer.begin(plan,origin);completedAutomatic=plan.automaticCompleted(origin);
        if(nativePreview){com.zenya.utils.schematic.addon.LitematicaBridge.clear();nativePreview=nativePreviewSafe()&&com.zenya.utils.schematic.addon.LitematicaBridge.show(plan,origin);}
        notice="Build area moved to "+origin.toShortString();
    }
    public String originText(){
        if(origin==null)return "Choose a schematic first";
        if(selectingArea)return areaCornerA==null?"Right-click corner 1":"Corner 1 "+areaCornerA.toShortString()+" · choose corner 2";
        return areaMin==null?"Origin "+origin.toShortString():"Area "+areaMin.toShortString()+" → "+areaMax.toShortString();
    }
    public void openManualTasks(){mc.setScreen(new com.zenya.gui.SchematicManualTasksScreen(mc.currentScreen,this));}
    public java.util.List<String> manualTaskLines(){
        var lines=new java.util.ArrayList<String>();if(plan==null)return java.util.List.of("Load a schematic first.");
        lines.addAll(placer.details());plan.manualTasks.forEach((c,r)->lines.add(origin.add(c.offset()).toShortString()+": "+r));
        plan.optionalDataTasks.forEach((c,r)->lines.add(origin.add(c.offset()).toShortString()+": "+r));return lines;
    }
    private static AutoBuilder activeBuilder(){var b=com.zenya.module.ModuleManager.INSTANCE.getModuleByName("Auto Schematic Builder");return b instanceof AutoBuilder a&&a.isEnabled()&&a.worldIdentity==mc.world?a:null;}
    public static boolean allowChat(String text){var b=activeBuilder();if(b==null||!b.auction.awaitingPriceApproval())return true;
        String reply=text.strip().toLowerCase(Locale.ROOT);if(!reply.equals("yes")&&!reply.equals("no"))return true;b.auction.answerPrice(reply.equals("yes"));return false;}
    public static boolean allowPriceCommand(String command){
        String[] parts=command.strip().split("\\s+");if(parts.length==0||!parts[0].equals("frostbuilderprice"))return true;
        var b=activeBuilder();if(b!=null&&parts.length==3&&(parts[2].equals("yes")||parts[2].equals("no")))b.auction.answerPrice(parts[1],parts[2].equals("yes"));return false;
    }
    public static void onAuctionMessage(Text text,boolean overlay){var b=activeBuilder();if(b!=null&&!overlay)b.onServerMessage(text.getString());}
    public static void renderHud(net.minecraft.client.gui.DrawContext ctx){
        var b=activeBuilder();if(b==null||b.plan==null)return;
        float target=b.totalAutomatic<=0?0f:Math.max(0f,Math.min(1f,b.completedAutomatic/(float)b.totalAutomatic));
        long now=System.nanoTime();
        float elapsed=b.hudFrameNanos==0?1f/60f:Math.min(.1f,(now-b.hudFrameNanos)/1_000_000_000f);
        b.hudFrameNanos=now;
        b.hudProgress+=(target-b.hudProgress)*(1f-(float)Math.exp(-elapsed*12f));

        int width=246,height=55;
        int x=(ctx.getScaledWindowWidth()-width)/2,y=12;
        int accent=com.zenya.gui.BuilderUi.accent();
        com.zenya.gui.BuilderUi.panel(ctx,x,y,width,height,10f,
                com.zenya.gui.BuilderUi.surface(false),com.zenya.gui.BuilderUi.border(false));
        com.zenya.utils.renderer.RenderUtil.drawRoundedRect(ctx,x+8,y+9,3,height-18,1.5f,accent,false);
        com.zenya.gui.BuilderUi.label(ctx,mc.textRenderer,"Schematic Builder",x+18,y+9,130,
                com.zenya.gui.BuilderUi.TEXT,true);
        String percent=Math.round(target*100f)+"%";
        int percentW=mc.textRenderer.getWidth(com.zenya.gui.BuilderUi.text(percent,true));
        com.zenya.gui.BuilderUi.label(ctx,mc.textRenderer,percent,x+width-12-percentW,y+9,percentW,
                accent,true);
        String activity=switch(b.phase){
            case LOADED -> "Ready to build";
            case ESTIMATING,HELPER_ESTIMATING -> "Checking materials";
            case READY -> "Preparing build";
            case BUYING -> "Buying materials";
            case VERIFYING -> "Checking inventory";
            case BUILDING -> "Layer "+Math.max(1,b.activeRelativeLayer()+1)+" · "+b.completedAutomatic+" / "+b.totalAutomatic;
            case STORAGING -> "Organising inventory";
            case COMPLETE -> "Build complete";
            case STOPPED -> "Build paused";
            case FAILED -> "Needs attention";
            default -> "Choose a schematic";
        };
        com.zenya.gui.BuilderUi.label(ctx,mc.textRenderer,activity,x+18,y+25,width-30,
                com.zenya.gui.BuilderUi.MUTED,false);
        com.zenya.gui.BuilderUi.progress(ctx,x+18,y+43,width-30,b.hudProgress,accent);
    }
}
