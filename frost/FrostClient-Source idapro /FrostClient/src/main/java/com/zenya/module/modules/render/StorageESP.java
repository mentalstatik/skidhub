package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.setting.Setting;
import com.zenya.setting.StorageBlocksSetting;
import com.zenya.utils.RenderUtils;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.block.entity.*;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.registry.Registries;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.chunk.ChunkManager;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

import java.awt.Color;
import java.util.*;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public final class StorageESP extends Module {
    /** Innermost layer when Storage, Block and Block Entity ESP overlap. */
    // Storage markers deliberately sit inside Block ESP when both select the
    // same position, avoiding overlap while keeping both colors readable.
    private static final double STORAGE_LAYER_INSET = 0.12D;
    private static final float TRACER_THICKNESS_SCALE = 1.2f;
    private static final int MAX_TRACERS = 512;
    private static final String CHEST = "chest";
    private static final String TRAPPED_CHEST = "trapped_chest";
    private static final String ENDER_CHEST = "ender_chest";
    private static final String SPAWNER = "spawner";
    private static final String SHULKER_BOX = "shulker_box";
    private static final String FURNACE = "furnace";
    private static final String BARREL = "barrel";
    private static final String DISPENSER = "dispenser";
    private static final String HOPPER = "hopper";
    private static final String PISTON = "piston";
    private static final String STICKY_PISTON = "sticky_piston";
    private static final String CRAFTER = "crafter";
    private static final String SMOKER = "smoker";
    private static final String BLAST_FURNACE = "blast_furnace";

    private static final Color CHEST_COLOR = rgb(150,85,3);
    private static final Color TRAPPED_COLOR = rgb(200, 91, 0);
    private static final Color ENDER_COLOR = rgb(117, 0, 255);
    private static final Color SPAWNER_COLOR = rgb(255, 52, 52);
    private static final Color SHULKER_COLOR = rgb(134, 0, 158);
    private static final Color FURNACE_COLOR = rgb(125, 125, 125);
    private static final Color BARREL_COLOR = rgb(255, 140, 140);
    private static final Color DISPENSER_COLOR = rgb(100, 100, 100);
    private static final Color HOPPER_COLOR = rgb(144, 238, 144);
    private static final Color PISTON_COLOR = rgb(50, 205, 50);
    private static final Color PISTON_STATIONARY_COLOR = rgb(173, 255, 47);
    private static final Color CRAFTER_COLOR = rgb(255, 165, 0);
    private static final Color SMOKER_COLOR = rgb(100, 100, 100);
    private static final Color BLAST_FURNACE_COLOR = rgb(80, 80, 80);
    private static final int SCAN_INTERVAL_TICKS = 10;
    private final Setting<Integer> espRendering = new Setting<>("ESP Rendering", 64, 16, 512);
    private final Setting<Integer> alpha = new Setting<>("Fill Alpha", 100, 0, 255);
    private final Setting<Integer> tracerAlpha = new Setting<>("Tracer Alpha", 255, 0, 255);
    private final Setting<Boolean> tracers = new Setting<>("Tracers", true);
    private final Setting<Boolean> coordinateTracers = new Setting<>("Coordinate Based Tracers", false);
    private final Setting<Double> tracerWidth = new Setting<>("Tracer Weight", 1.25, 0.1, 5.0);
    private final Setting<Boolean> fill = new Setting<>("Fill ESP", true);
    private final Setting<Boolean> onlyUnderY0 = new Setting<>("Only Under Y=0", false);
    // ESP Blocks setting to open Storage Menu
    private final StorageBlocksSetting storageBlocks = StorageBlocksSetting.createDefault("Storage Blocks");
    private final ArrayList<RenderBox> renderBoxes = new ArrayList<>(256);
    private final ArrayList<Tracer> renderTracers = new ArrayList<>(256);
    private final HashSet<Long> seenScratch = new HashSet<>(512);
    private final Map<ChunkPos, List<BlockPos>> cachedSpecialBlocks = new ConcurrentHashMap<>();
    private final Set<ChunkPos> scannedChunks = ConcurrentHashMap.newKeySet();
    private final ArrayDeque<ChunkPos> scanQueue = new ArrayDeque<>();
    private long nextGeometryRefresh;
    private Vec3d geometryOrigin = Vec3d.ZERO;
    private BlockESP blockEsp;
    private int scanSelectionHash;
    private int scanTick;
    private int currentScanX = 0;
    private int currentScanZ = 0;

    public StorageESP() {
        super("Storage ESP", Category.RENDER);
        setDescription("Renders storage blocks through walls using their real shapes.");

        // Initialize storageBlocks with default selections
        LinkedHashSet<String> defaultSelected = new LinkedHashSet<>();
        defaultSelected.add("minecraft:chest");
        defaultSelected.add("minecraft:trapped_chest");
        defaultSelected.add("minecraft:ender_chest");
        defaultSelected.add("minecraft:spawner");
        defaultSelected.add("minecraft:trial_spawner");
        defaultSelected.add("minecraft:shulker_box");
        defaultSelected.add("minecraft:furnace");
        defaultSelected.add("minecraft:barrel");
        defaultSelected.add("minecraft:hopper");
        defaultSelected.add("minecraft:piston");
        defaultSelected.add("minecraft:sticky_piston");
        defaultSelected.add("minecraft:crafter");
        defaultSelected.add("minecraft:smoker");
        defaultSelected.add("minecraft:blast_furnace");
        storageBlocks.setValue(defaultSelected);

        addSetting(espRendering);
        addSetting(alpha);
        addSetting(tracerAlpha);
        addSetting(tracers);
        addSetting(coordinateTracers);
        addSetting(tracerWidth);
        addSetting(fill);
        addSetting(onlyUnderY0);
        addSetting(storageBlocks);
    }

    private static Color rgb(int red, int green, int blue) {
        return new Color(red, green, blue, 255);
    }

    private static Color withAlpha(Color base, int alpha) {
        int clamped = Math.max(0, Math.min(255, alpha));
        return new Color(base.getRed(), base.getGreen(), base.getBlue(), clamped);
    }

    /** True when this enabled module already renders the supplied block type. */
    public boolean isRendering(Block block) {
        if (!isEnabled() || block == null) return false;
        return shouldHighlight(Registries.BLOCK.getId(block).toString());
    }

    @Override
    public void onWorldChange() {
        nextGeometryRefresh = 0;
        renderBoxes.clear();
        renderTracers.clear();
        cachedSpecialBlocks.clear();
        scannedChunks.clear();
        scanQueue.clear();
        scanSelectionHash = 0;
        scanTick = 0;
    }

    @Override
    public void onTick() {
        if (mc.world == null || mc.player == null) return;
        if (++scanTick < SCAN_INTERVAL_TICKS) return;
        scanTick = 0;

        int currentSelectionHash = storageBlocks.getSelected().hashCode();
        if (currentSelectionHash != scanSelectionHash) {
            scanSelectionHash = currentSelectionHash;
            scannedChunks.clear();
            cachedSpecialBlocks.clear();
        }

        int viewDistance = espRendering.getValue() / 16;
        ChunkPos center = mc.player.getChunkPos();

        int startX = center.x - viewDistance;
        int endX = center.x + viewDistance;
        int startZ = center.z - viewDistance;
        int endZ = center.z + viewDistance;

        for (int i = 0; i < 2; i++) {
            if (currentScanX < startX || currentScanX > endX) currentScanX = startX;
            if (currentScanZ < startZ || currentScanZ > endZ) currentScanZ = startZ;

            ChunkPos cp = new ChunkPos(currentScanX, currentScanZ);
            WorldChunk chunk = mc.world.getChunkManager().getWorldChunk(cp.x, cp.z, false);
            if (chunk != null && scannedChunks.add(cp)) {
                scanChunkForNormalBlocks(chunk, cp);
            }

            currentScanX++;
            if (currentScanX > endX) {
                currentScanX = startX;
                currentScanZ++;
                if (currentScanZ > endZ) {
                    currentScanZ = startZ;
                }
            }
        }

        // Clean up out of range chunks
        int maxDist = viewDistance + 2;
        cachedSpecialBlocks.keySet().removeIf(cp -> Math.abs(cp.x - center.x) > maxDist || Math.abs(cp.z - center.z) > maxDist);
        scannedChunks.removeIf(cp -> Math.abs(cp.x - center.x) > maxDist || Math.abs(cp.z - center.z) > maxDist);
    }

    private void scanChunkForNormalBlocks(WorldChunk chunk, ChunkPos cp) {
        Set<Block> selectedTargets = new HashSet<>(12);
        if (storageBlocks.isSelected("minecraft:note_block")) selectedTargets.add(Blocks.NOTE_BLOCK);
        if (storageBlocks.isSelected("minecraft:diamond_block")) selectedTargets.add(Blocks.DIAMOND_BLOCK);
        if (storageBlocks.isSelected("minecraft:beacon")) selectedTargets.add(Blocks.BEACON);
        if (storageBlocks.isSelected("minecraft:observer")) selectedTargets.add(Blocks.OBSERVER);
        if (storageBlocks.isSelected("minecraft:repeater")) selectedTargets.add(Blocks.REPEATER);
        if (storageBlocks.isSelected("minecraft:redstone_wire")) selectedTargets.add(Blocks.REDSTONE_WIRE);
        if (storageBlocks.isSelected("minecraft:redstone_block")) selectedTargets.add(Blocks.REDSTONE_BLOCK);
        if (storageBlocks.isSelected("minecraft:piston")) selectedTargets.add(Blocks.PISTON);
        if (storageBlocks.isSelected("minecraft:sticky_piston")) selectedTargets.add(Blocks.STICKY_PISTON);
        if (selectedTargets.isEmpty()) {
            cachedSpecialBlocks.remove(cp);
            return;
        }

        List<BlockPos> found = new ArrayList<>();
        int startX = cp.getStartX();
        int startZ = cp.getStartZ();
        ChunkSection[] sections = chunk.getSectionArray();
        int bottom = chunk.getBottomY();
        for (int sectionIndex = 0; sectionIndex < sections.length; sectionIndex++) {
            ChunkSection section = sections[sectionIndex];
            // Palette rejection avoids reading all 98,304 block positions in
            // an ordinary chunk when none of the selected special blocks are
            // present.
            if (section == null || section.isEmpty()
                    || !section.hasAny(state -> selectedTargets.contains(state.getBlock()))) continue;
            int sectionY = bottom + sectionIndex * 16;
            for (int y = 0; y < 16; y++) for (int z = 0; z < 16; z++) for (int x = 0; x < 16; x++) {
                if (selectedTargets.contains(section.getBlockState(x, y, z).getBlock())) {
                    found.add(new BlockPos(startX + x, sectionY + y, startZ + z));
                }
            }
        }
        if (found.isEmpty()) cachedSpecialBlocks.remove(cp);
        else cachedSpecialBlocks.put(cp, found);
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null) return;
        if (!fill.getValue() && !tracers.getValue()) return;

        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;

        Vec3d cameraPos = RenderUtils.getCameraPos(camera);
        long now = System.nanoTime();
        if (now >= nextGeometryRefresh || geometryOrigin.squaredDistanceTo(cameraPos) > 4) {
            nextGeometryRefresh = now + 100_000_000L;
            geometryOrigin = cameraPos;
        renderBoxes.clear();
        renderTracers.clear();

        int viewDistance = espRendering.getValue() / 16;
        double maxDistance = viewDistance * 16.0D;
        double maxDistanceSq = maxDistance * maxDistance;
        ChunkPos center = mc.player.getChunkPos();
        seenScratch.clear();
        HashSet<Long> seen = seenScratch;
        ChunkManager chunkManager = mc.world.getChunkManager();

        for (int cx = center.x - viewDistance; cx <= center.x + viewDistance; cx++) {
            for (int cz = center.z - viewDistance; cz <= center.z + viewDistance; cz++) {
                ChunkPos cp = new ChunkPos(cx, cz);
                WorldChunk chunk = chunkManager.getWorldChunk(cx, cz, false);
                if (chunk != null) {
                    collectChunk(chunk, cameraPos, maxDistanceSq, seen);
                }

                // Add normal blocks from cache
                List<BlockPos> specials = cachedSpecialBlocks.get(cp);
                if (specials != null) {
                    for (BlockPos pos : specials) {
                        long key = pos.asLong();
                        if (!seen.add(key)) continue;

                        double centerX = pos.getX() + 0.5D - cameraPos.x;
                        double centerY = pos.getY() + 0.5D - cameraPos.y;
                        double centerZ = pos.getZ() + 0.5D - cameraPos.z;
                        if (centerX * centerX + centerY * centerY + centerZ * centerZ > maxDistanceSq) continue;

                        BlockState state = mc.world.getBlockState(pos);
                        Block block = state.getBlock();
                        boolean blockEspOwnsFill = isClaimedByBlockEsp(block);
                        String type = Registries.BLOCK.getId(block).toString();
                        if (!shouldHighlight(type)) continue;

                        // Check Y=0 filter
                        if (onlyUnderY0.getValue() && pos.getY() >= 0) continue;

                        Color base = baseColor(type);

                        // Piston stationary check
                        if (type.equals("minecraft:piston") || type.equals("minecraft:sticky_piston")) {
                            if (state.contains(net.minecraft.state.property.Properties.EXTENDED) &&
                                    !state.get(net.minecraft.state.property.Properties.EXTENDED)) {
                                base = PISTON_STATIONARY_COLOR;
                            }
                        }

                        Color fillColor = withAlpha(base, alpha.getValue());
                        Color outlineColor = withAlpha(base, 0);

                        VoxelShape shape = state.getOutlineShape(mc.world, pos);
                        List<Box> boxes = shape == null ? List.of() : shape.getBoundingBoxes();

                        if (!blockEspOwnsFill) {
                            if (boxes.isEmpty()) {
                                addBox(new Box(pos).contract(STORAGE_LAYER_INSET), cameraPos, fillColor, outlineColor);
                            } else {
                                for (Box part : boxes) {
                                    Box b = part.offset(pos).contract(STORAGE_LAYER_INSET);
                                    if (b.maxX > b.minX && b.maxY > b.minY && b.maxZ > b.minZ) {
                                        addBox(b, cameraPos, fillColor, outlineColor);
                                    }
                                }
                            }
                        } else {
                            // A clearly separated inner fill keeps Storage ESP visible while
                            // Block ESP owns the full cube. Non-coplanar surfaces do not flicker.
                            addSharedFillMarker(pos, cameraPos, fillColor, outlineColor);
                        }
                        renderTracers.add(new Tracer(new Vec3d(centerX, centerY, centerZ), withAlpha(base, tracerAlpha.getValue())));
                    }
                }
            }
        }

        }
        Vec3d offset = geometryOrigin.subtract(cameraPos);
        if (renderBoxes.isEmpty() && renderTracers.isEmpty()) return;

        if (!renderBoxes.isEmpty()) {
            RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
            for (RenderBox box : renderBoxes) {
                if (fill.getValue() && box.fillColor.getAlpha() > 0) {
                    double cx = (box.minX + box.maxX) / 2.0;
                    double cy = (box.minY + box.maxY) / 2.0;
                    double cz = (box.minZ + box.maxZ) / 2.0;
                    double dx = Math.max(0.001, (box.maxX - box.minX) / 2.0 - 0.03);
                    double dy = Math.max(0.001, (box.maxY - box.minY) / 2.0 - 0.03);
                    double dz = Math.max(0.001, (box.maxZ - box.minZ) / 2.0 - 0.03);
                    // Storage ESP owns its configured alpha. The shared
                    // overlap helper intentionally dims outer Block ESP
                    // layers, but applying that 18/255 multiplier here made
                    // Storage ESP become faint whenever Block ESP was on.
                    // Storage boxes are already inset, so depth separation
                    // prevents coplanar flicker without changing this alpha.
                    batch.renderCameraFacingBox(cx - dx + offset.x, cy - dy + offset.y, cz - dz + offset.z,
                            cx + dx + offset.x, cy + dy + offset.y, cz + dz + offset.z, box.fillColor);
                }


            }
            batch.flush();
        }

        if (tracers.getValue() && !renderTracers.isEmpty()) {
            renderTracers.sort(Comparator.comparingDouble(tracer -> tracer.target.lengthSquared()));
            // The coordinate origin is a real world position two blocks in
            // front of the player's head. Freecam only moves the camera, so
            // the line remains attached to that coordinate instead of the view.
            RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
            // Coordinate tracers start four blocks ahead: two more than the
            // shared two-block default, so they clear the player model.
            Vec3d tracerStart = RenderUtils.getTracerStart(batch, cameraPos, tickDelta,
                    coordinateTracers.getValue(), 4.0D);
            for (int tracerIndex=0;tracerIndex<Math.min(MAX_TRACERS,renderTracers.size());tracerIndex++) {
                Tracer tracer=renderTracers.get(tracerIndex);
                RenderUtils.renderTracer(batch, tracer.color, tracerStart, tracer.target.add(offset),
                        tracerWidth.getValue().floatValue() * TRACER_THICKNESS_SCALE);
            }
            batch.flush();
        }
    }

    private void collectChunk(WorldChunk chunk, Vec3d cameraPos, double maxDistanceSq, HashSet<Long> seen) {
        for (BlockEntity blockEntity : chunk.getBlockEntities().values()) {
            BlockPos pos = blockEntity.getPos();
            
            // Check Y=0 filter
            if (onlyUnderY0.getValue() && pos.getY() >= 0) continue;
            
            long key = pos.asLong();
            if (!seen.add(key)) continue;

            double centerX = pos.getX() + 0.5D - cameraPos.x;
            double centerY = pos.getY() + 0.5D - cameraPos.y;
            double centerZ = pos.getZ() + 0.5D - cameraPos.z;
            if (centerX * centerX + centerY * centerY + centerZ * centerZ > maxDistanceSq) continue;

            BlockState state = blockEntity.getCachedState();
            boolean blockEspOwnsFill = isClaimedByBlockEsp(state.getBlock());

            String type = classify(blockEntity);
            if (type == null || !shouldHighlight(type)) continue;

            Color base = baseColor(type);

            // Check if piston is stationary and use light lime green
            if (type.equals(PISTON) || type.equals(STICKY_PISTON)) {
                BlockState liveState = mc.world.getBlockState(pos);
                if (liveState != null && !liveState.get(net.minecraft.state.property.Properties.EXTENDED)) {
                    base = PISTON_STATIONARY_COLOR;
                }
            }

            Color fillColor = withAlpha(base, alpha.getValue());
            Color outlineColor = withAlpha(base, 0);
            VoxelShape shape = state.getOutlineShape(mc.world, pos);
            List<Box> boxes = shape == null ? List.of() : shape.getBoundingBoxes();

            if (!blockEspOwnsFill) {
                // Hopper is deliberately a regular full-cube ESP marker, the
                // same visual footprint Block ESP gives every selected block.
                if (boxes.isEmpty() || state.getBlock() == Blocks.HOPPER) {
                    addBox(new Box(pos).contract(STORAGE_LAYER_INSET), cameraPos, fillColor, outlineColor);
                } else {
                    for (Box part : boxes) {
                        Box b = part.offset(pos).contract(STORAGE_LAYER_INSET);
                        if (b.maxX > b.minX && b.maxY > b.minY && b.maxZ > b.minZ) {
                            addBox(b, cameraPos, fillColor, outlineColor);
                        }
                    }
                }
            } else {
                addSharedFillMarker(pos, cameraPos, fillColor, outlineColor);
            }

            renderTracers.add(new Tracer(new Vec3d(centerX, centerY, centerZ), withAlpha(base, tracerAlpha.getValue())));
        }
    }

    /** Block ESP owns the outer fill; Storage ESP uses a separated inner fill and tracer. */
    private boolean isClaimedByBlockEsp(Block block) {
        if (blockEsp == null) {
            Module module = ModuleManager.INSTANCE.getModuleByName("Block ESP");
            if (module instanceof BlockESP found) blockEsp = found;
        }
        return blockEsp != null && blockEsp.isEnabled() && blockEsp.isSelected(block);
    }

    private void addSharedFillMarker(BlockPos pos, Vec3d cameraPos, Color fillColor, Color outlineColor) {
        addBox(new Box(pos).contract(STORAGE_LAYER_INSET), cameraPos, fillColor, outlineColor);
    }

    private void addBox(Box box, Vec3d cameraPos, Color fillColor, Color outlineColor) {
        renderBoxes.add(new RenderBox(
                box.minX - cameraPos.x,
                box.minY - cameraPos.y,
                box.minZ - cameraPos.z,
                box.maxX - cameraPos.x,
                box.maxY - cameraPos.y,
                box.maxZ - cameraPos.z,
                fillColor,
                outlineColor
        ));
    }

    private String classify(BlockEntity blockEntity) {
        String directBlockId = Registries.BLOCK.getId(blockEntity.getCachedState().getBlock()).toString();
        // Every block listed by the selector is handled directly. This makes
        // newly listed storage blocks work without a separate hard-coded path.
        if (storageBlocks.findEntry(directBlockId) != null) return directBlockId;
        if (blockEntity instanceof TrappedChestBlockEntity) return TRAPPED_CHEST;
        if (blockEntity instanceof ChestBlockEntity) return CHEST;
        if (blockEntity instanceof EnderChestBlockEntity) return ENDER_CHEST;
        if (blockEntity instanceof MobSpawnerBlockEntity) return SPAWNER;
        if (blockEntity instanceof ShulkerBoxBlockEntity) {
            // Return specific shulker box type based on block state
            BlockPos pos = blockEntity.getPos();
            BlockState state = mc.world.getBlockState(pos);
            return Registries.BLOCK.getId(state.getBlock()).toString();
        }
        if (blockEntity instanceof FurnaceBlockEntity) return FURNACE;
        if (blockEntity instanceof BlastFurnaceBlockEntity) return BLAST_FURNACE;
        if (blockEntity instanceof SmokerBlockEntity) return SMOKER;
        if (blockEntity instanceof BarrelBlockEntity) return BARREL;
        if (blockEntity instanceof DispenserBlockEntity) {
            // Check if it's a dropper
            BlockPos pos = blockEntity.getPos();
            BlockState state = mc.world.getBlockState(pos);
            if (state.getBlock() == Blocks.DROPPER) return "minecraft:dropper";
            return DISPENSER;
        }
        if (blockEntity instanceof DropperBlockEntity) return "minecraft:dropper";
        if (blockEntity instanceof HopperBlockEntity) return HOPPER;
        if (blockEntity instanceof PistonBlockEntity) {
            BlockPos pos = blockEntity.getPos();
            BlockState state = mc.world.getBlockState(pos);
            if (state.getBlock() == Blocks.PISTON) return PISTON;
            if (state.getBlock() == Blocks.STICKY_PISTON) return STICKY_PISTON;
        }
        // Check for crafter block entity
        BlockPos pos = blockEntity.getPos();
        BlockState state = mc.world.getBlockState(pos);
        if (state.getBlock() == Blocks.CRAFTER) return CRAFTER;

        return null;
    }

    private boolean shouldHighlight(String type) {
        // For named block IDs (like shulker boxes or droppers), check directly
        if (type.startsWith("minecraft:")) {
            return storageBlocks.isSelected(type);
        }

        // For internal type constants, convert to block ID first
        String blockId = typeToBlockId(type);
        if (blockId != null) {
            return storageBlocks.isSelected(blockId);
        }

        return false;
    }

    private Color baseColor(String type) {
        // For full block IDs (like shulker boxes), check directly
        if (type.startsWith("minecraft:")) {
            Color customColor = storageBlocks.getColor(type);
            if (customColor != null) {
                return customColor;
            }
            // Find entry to get default color if not customized
            StorageBlocksSetting.Entry entry = storageBlocks.findEntry(type);
            if (entry != null) {
                return entry.defaultColor();
            }
        }

        // For internal type constants, convert to block ID first
        String blockId = typeToBlockId(type);
        if (blockId != null) {
            Color customColor = storageBlocks.getColor(blockId);
            if (customColor != null) {
                return customColor;
            }
        }

        // Fallback to hardcoded colors if not found
        return switch (type) {
            case TRAPPED_CHEST -> TRAPPED_COLOR;
            case ENDER_CHEST -> ENDER_COLOR;
            case SPAWNER -> SPAWNER_COLOR;
            case SHULKER_BOX -> SHULKER_COLOR;
            case FURNACE -> FURNACE_COLOR;
            case BLAST_FURNACE -> BLAST_FURNACE_COLOR;
            case SMOKER -> SMOKER_COLOR;
            case BARREL -> BARREL_COLOR;
            case DISPENSER -> DISPENSER_COLOR;
            case HOPPER -> HOPPER_COLOR;
            case PISTON -> PISTON_COLOR;
            case STICKY_PISTON -> PISTON_COLOR;
            case CRAFTER -> CRAFTER_COLOR;
            default -> CHEST_COLOR;
        };
    }

    /**
     * Maps internal type strings to Minecraft block IDs for color lookup
     */
    private String typeToBlockId(String type) {
        return switch (type) {
            case CHEST -> "minecraft:chest";
            case TRAPPED_CHEST -> "minecraft:trapped_chest";
            case ENDER_CHEST -> "minecraft:ender_chest";
            case SPAWNER -> "minecraft:spawner";
            case SHULKER_BOX -> "minecraft:shulker_box";
            case FURNACE -> "minecraft:furnace";
            case BLAST_FURNACE -> "minecraft:blast_furnace";
            case SMOKER -> "minecraft:smoker";
            case BARREL -> "minecraft:barrel";
            case DISPENSER -> "minecraft:dispenser";
            case HOPPER -> "minecraft:hopper";
            case PISTON -> "minecraft:piston";
            case STICKY_PISTON -> "minecraft:sticky_piston";
            case CRAFTER -> "minecraft:crafter";
            default -> null;
        };
    }

    private boolean isThirdPersonView() {
        if (mc.options != null) {
            try {
                return !mc.options.getPerspective().isFirstPerson();
            } catch (Throwable ignored) {
            }
        }
        return false;
    }

    private Vec3d getPlayerHeadPosition(float tickDelta) {
        if (mc.player == null) {
            return Vec3d.ZERO;
        }
        try {
            return mc.player.getCameraPosVec(tickDelta);
        } catch (Throwable ignored) {
            double worldX = net.minecraft.util.math.MathHelper.lerp(tickDelta, mc.player.lastRenderX, mc.player.getX());
            double worldY = net.minecraft.util.math.MathHelper.lerp(tickDelta, mc.player.lastRenderY, mc.player.getY());
            double worldZ = net.minecraft.util.math.MathHelper.lerp(tickDelta, mc.player.lastRenderZ, mc.player.getZ());
            double eyeHeight = mc.player.getEyeHeight(mc.player.getPose());
            return new Vec3d(worldX, worldY + eyeHeight, worldZ);
        }
    }

    /**
     * Returns the StorageBlocksSetting for external access (e.g., color customization).
     */
    public StorageBlocksSetting getStorageBlocksSetting() {
        return storageBlocks;
    }

    public float getTracerPixelWidth() {
        return tracerWidth.getValue().floatValue() * TRACER_THICKNESS_SCALE;
    }
    // outlineColor already in record

    private record RenderBox(
            double minX,
            double minY,
            double minZ,
            double maxX,
            double maxY,
            double maxZ,
            Color fillColor,
            Color outlineColor
    ) {
    }

    private record Tracer(Vec3d target, Color color) {
    }
}
