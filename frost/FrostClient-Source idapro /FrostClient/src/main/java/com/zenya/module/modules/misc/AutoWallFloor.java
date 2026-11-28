package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ActionSetting;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.SectionSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import com.zenya.utils.ZenyaFont;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.renderer.RenderUtil;
import com.zenya.utils.schematic.SchematicPlan;
import com.zenya.utils.schematic.SchematicPlacer;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.BlockItem;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/** Builds a selected base floor first, then its perimeter walls through normal client input. */
public final class AutoWallFloor extends Module {
    private static final String OWNER = "auto-wall-floor";
    private static AutoWallFloor instance;

    private final ModeSetting buildMode = new ModeSetting("Build", "Floor + Walls", "Floor + Walls", "Floor Only", "Walls Only");
    private final ModeSetting material = new ModeSetting("Build Block", "Selected Hotbar", "Selected Hotbar", "Cobblestone", "Stone", "Deepslate", "Obsidian", "Glowstone", "Glass");
    private final Setting<Integer> wallHeight = new Setting<>("Wall Height", 3, 1, 12);
    private final Setting<Integer> floorOffset = new Setting<>("Floor Offset", 0, -3, 3);
    private final Setting<Double> reach = new Setting<>("Placement Reach", 4.25, 2.5, 4.5);
    private final Setting<Boolean> sneakPlace = new Setting<>("Sneak While Placing", true);
    private final Setting<Integer> timeout = new Setting<>("Stall Timeout", 45, 10, 120);
    private final Setting<Color> previewColor = new Setting<>("Preview Color", new Color(185, 72, 255));
    private final Setting<Boolean> filledPreview = new Setting<>("Filled Preview", true);
    private final Setting<Integer> previewAlpha = new Setting<>("Preview Alpha", 28, 0, 110);
    private final Setting<Boolean> autoBaseOutliner = new Setting<>("Auto Base Outliner", true);
    private final Setting<String> savedCorners = new Setting<>("Selected Corners", "").visibleWhen(() -> false);

    private final List<BlockPos> corners = new ArrayList<>();
    private final SchematicPlacer placer = new SchematicPlacer(OWNER);
    private AutoMinerArea area;
    private SchematicPlan plan;
    private SchematicPlan wallPlan;
    private SchematicPlan floorPlan;
    private BlockPos origin;
    private BlockPos buildStart;
    private Object worldIdentity;
    private boolean selecting, buildingFloor, returningToStart;
    private Phase phase = Phase.IDLE;
    private int floorY;
    private int layer;
    private int totalBlocks;
    private int completedBeforePlan;
    private int previousRemaining = -1;
    private int stalledTicks, returnTicks, returnLayer;
    private String status = "Choose Start Outlining, then right-click four floor corners";

    private enum Phase { IDLE, READY, BUILDING, COMPLETE, STOPPED }

    public AutoWallFloor() {
        super("Auto Wall/Floor", Category.MISC);
        instance = this;
        setDescription("Select four base corners, then build a floor and perimeter walls using regular movement and right-click placement.");

        addSetting(new SectionSetting("Area"));
        addSetting(new ActionSetting("Start Outlining", "Select 4 corners", this::beginSelection));
        addSetting(new ActionSetting("Clear Corners", "Clear", this::clearSelection));
        addSetting(new SectionSetting("Build Setup"));
        addSetting(buildMode);
        addSetting(material);
        wallHeight.visibleWhen(() -> !buildMode.is("Floor Only"));
        addSetting(wallHeight);
        addSetting(floorOffset);
        addSetting(reach);
        addSetting(sneakPlace);
        addSetting(timeout);
        addSetting(new SectionSetting("Controls"));
        addSetting(new ActionSetting("Start Building", "Start", this::startBuilding));
        addSetting(new ActionSetting("Stop Building", "Stop", () -> halt("Stopped.")));
        addSetting(new SectionSetting("Preview"));
        addSetting(previewColor);
        addSetting(autoBaseOutliner);
        addSetting(filledPreview);
        previewAlpha.visibleWhen(filledPreview::getValue);
        addSetting(previewAlpha);
        addSetting(savedCorners);
    }

    @Override public void onDisable() { halt(null); }

    @Override public void onWorldChange() {
        placer.reset();
        selecting = false;
        area = null;
        plan = null;
        wallPlan = null;
        floorPlan = null;
        origin = null;
        buildStart = null;
        worldIdentity = null;
        corners.clear();
        phase = Phase.IDLE;
        status = "World changed: select the base again";
    }

    private void beginSelection() {
        if (mc.player == null || mc.world == null) return;
        halt(null);
        corners.clear();
        area = null;
        plan = null;
        wallPlan = null;
        floorPlan = null;
        origin = null;
        buildStart = null;
        savedCorners.setValue("");
        worldIdentity = mc.world;
        selecting = true;
        phase = Phase.IDLE;
        if (!isEnabled()) setEnabled(true);
        mc.setScreen(null);
        message("Right-click the four floor corners of the base");
    }

    private void clearSelection() {
        halt(null);
        corners.clear();
        area = null;
        plan = null;
        origin = null;
        savedCorners.setValue("");
        phase = Phase.IDLE;
        status = "Corners cleared";
    }

    /** Called from MouseMixin so the selection is a normal right-click and never places a block. */
    public static boolean selectCorner() {
        AutoWallFloor module = instance;
        if (module == null || !module.isEnabled() || !module.selecting || mc.player == null || mc.world == null || mc.currentScreen != null) return false;
        if (!(mc.crosshairTarget instanceof BlockHitResult hit) || hit.getType() != HitResult.Type.BLOCK) {
            module.message("Aim at a loaded floor-corner block");
            return true;
        }
        BlockPos pos = hit.getBlockPos().toImmutable();
        if (!module.corners.isEmpty() && Math.abs(pos.getY() - module.corners.getFirst().getY()) > 1) {
            module.message("Keep all four corners on the same floor level");
            return true;
        }
        try {
            module.area = AutoMinerArea.appendCorner(module.corners, pos);
            module.savedCorners.setValue(String.join(";", module.corners.stream()
                    .map(c -> c.getX() + "," + c.getY() + "," + c.getZ()).toList()));
            if (module.area == null) {
                module.message("Corner " + module.corners.size() + "/4 saved");
            } else {
                module.selecting = false;
                module.floorY = Math.round((float) module.corners.stream().mapToInt(BlockPos::getY).average().orElse(pos.getY()))
                        + module.floorOffset.getValue();
                module.phase = Phase.READY;
                module.message("Area ready: " + (module.area.maxX() - module.area.minX() + 1) + " x "
                        + (module.area.maxZ() - module.area.minZ() + 1) + ". Choose a block and Start Building");
            }
        } catch (IllegalArgumentException invalid) {
            module.message(invalid.getMessage() + ". Kept " + module.corners.size() + "/4 corners");
        }
        return true;
    }

    private Block selectedBlock() {
        if (material.is("Selected Hotbar")) {
            return mc.player != null && mc.player.getMainHandStack().getItem() instanceof BlockItem item ? item.getBlock() : null;
        }
        return switch (material.getValue()) {
            case "Cobblestone" -> Blocks.COBBLESTONE;
            case "Stone" -> Blocks.STONE;
            case "Deepslate" -> Blocks.DEEPSLATE;
            case "Obsidian" -> Blocks.OBSIDIAN;
            case "Glowstone" -> Blocks.GLOWSTONE;
            case "Glass" -> Blocks.GLASS;
            default -> null;
        };
    }

    private void startBuilding() {
        if (mc.player == null || mc.world == null) return;
        if (area == null || corners.size() != 4) {
            message("Choose Start Outlining and right-click all four corners first");
            return;
        }
        Block block = selectedBlock();
        if (block == null || block == Blocks.AIR) {
            message("Hold the block you want to use, or choose it in Build Block");
            return;
        }
        floorY = Math.round((float) corners.stream().mapToInt(BlockPos::getY).average().orElse(mc.player.getBlockY())) + floorOffset.getValue();
        List<SchematicPlan.Cell> wallCells = createWallCells(block);
        List<SchematicPlan.Cell> floorCells = createFloorCells(block);
        if (wallCells.isEmpty() && floorCells.isEmpty()) {
            message("There are no empty floor or wall spaces in this selected area");
            phase = Phase.COMPLETE;
            return;
        }
        int width = area.maxX() - area.minX() + 1;
        int length = area.maxZ() - area.minZ() + 1;
        try {
            wallPlan = wallCells.isEmpty() ? null : SchematicPlan.create(width, wallHeight.getValue(), length, wallCells);
            floorPlan = floorCells.isEmpty() ? null : SchematicPlan.create(width, 1, length, floorCells);
        } catch (IllegalArgumentException invalid) {
            message(invalid.getMessage());
            return;
        }
        origin = new BlockPos(area.minX(), floorY, area.minZ());
        worldIdentity = mc.world;
        buildStart = mc.player.getBlockPos().toImmutable();
        buildingFloor = wallPlan == null;
        plan = buildingFloor ? floorPlan : wallPlan;
        layer = firstUnfinishedLayer();
        totalBlocks = (wallPlan == null ? 0 : wallPlan.cells.size()) + (floorPlan == null ? 0 : floorPlan.cells.size());
        completedBeforePlan = 0;
        previousRemaining = plan == null ? 0 : plan.outstanding(mc.world, origin, -1);
        stalledTicks = returnTicks = 0;
        returningToStart = false;
        placer.reset();
        placer.setAimProfile(.16f, 4.5f, 1.15f);
        phase = Phase.BUILDING;
        if (!isEnabled()) setEnabled(true);
        mc.setScreen(null);
        message((wallPlan != null ? "Walls first, then floor" : "Floor") + ": " + totalBlocks
                + " blocks queued using " + block.getName().getString());
    }

    /** Creates floor cells separately so the floor can be saved for the final pass. */
    private List<SchematicPlan.Cell> createFloorCells(Block block) {
        List<SchematicPlan.Cell> cells = new ArrayList<>();
        Set<BlockPos> added = new LinkedHashSet<>();
        int minX = area.minX(), maxX = area.maxX(), minZ = area.minZ(), maxZ = area.maxZ();
        if (!buildMode.is("Walls Only")) {
            for (int z = minZ; z <= maxZ; z++) for (int x = minX; x <= maxX; x++) {
                addIfEmpty(cells, added, new BlockPos(x, floorY, z), block);
            }
        }
        return cells;
    }

    /** Builds each perimeter layer from its floor level upward before the floor pass begins. */
    private List<SchematicPlan.Cell> createWallCells(Block block) {
        List<SchematicPlan.Cell> cells = new ArrayList<>();
        Set<BlockPos> added = new LinkedHashSet<>();
        int minX = area.minX(), maxX = area.maxX(), minZ = area.minZ(), maxZ = area.maxZ();
        if (!buildMode.is("Floor Only")) {
            // The first wall row sits on the selected floor level. It can use
            // the terrain beneath it as support, then each higher row is
            // supported by the row that was just confirmed.
            for (int y = floorY; y < floorY + wallHeight.getValue(); y++) {
                for (int x = minX; x <= maxX; x++) {
                    addIfEmpty(cells, added, new BlockPos(x, y, minZ), block);
                    addIfEmpty(cells, added, new BlockPos(x, y, maxZ), block);
                }
                for (int z = minZ + 1; z < maxZ; z++) {
                    addIfEmpty(cells, added, new BlockPos(minX, y, z), block);
                    addIfEmpty(cells, added, new BlockPos(maxX, y, z), block);
                }
            }
        }
        return cells;
    }

    private void addIfEmpty(List<SchematicPlan.Cell> cells, Set<BlockPos> added, BlockPos worldPos, Block block) {
        if (!mc.world.getBlockState(worldPos).isReplaceable() || !added.add(worldPos)) return;
        cells.add(new SchematicPlan.Cell(new BlockPos(worldPos.getX() - area.minX(), worldPos.getY() - floorY,
                worldPos.getZ() - area.minZ()), block));
    }

    @Override public void onTick() {
        if (phase != Phase.BUILDING) return;
        if (mc.player == null || mc.world == null || mc.interactionManager == null || mc.world != worldIdentity) {
            halt("World changed; stopped.");
            return;
        }
        if (mc.currentScreen != null) { placer.reset(); status = "Paused while a screen is open"; return; }
        if (!mc.player.isAlive() || mc.player.isSpectator()) { halt("Player state changed; stopped."); return; }

        if (returningToStart) {
            tickReturnToStart();
            return;
        }
        int remaining = plan.outstanding(mc.world, origin, -1);
        if (remaining <= 0) {
            if (!buildingFloor && floorPlan != null) {
                completedBeforePlan += wallPlan.cells.size();
                plan = floorPlan;
                buildingFloor = true;
                layer = firstUnfinishedLayer();
                previousRemaining = plan.outstanding(mc.world, origin, -1);
                stalledTicks = 0;
                placer.reset();
                status = "Walls complete; starting the floor pass";
                return;
            }
            phase = Phase.COMPLETE;
            placer.reset();
            message("Walls and floor complete: " + totalBlocks + " blocks placed");
            return;
        }
        int nextLayer = firstUnfinishedLayer();
        if (nextLayer != layer) {
            if (!buildingFloor && nextLayer > layer && buildStart != null) {
                beginLayerReturn(nextLayer);
                return;
            }
            beginLayer(nextLayer);
        }
        if (remaining < previousRemaining) {
            previousRemaining = remaining;
            stalledTicks = 0;
        } else if (++stalledTicks > timeout.getValue() * 20) {
            halt("No placement confirmed for " + timeout.getValue() + " seconds. Move within reach and Start Building again.");
            return;
        }
        // The placer releases its movement lease before every confirmed
        // placement. It only walks when a target is out of reach, so it never
        // holds forward while looking at or clicking a wall block.
        SchematicPlacer.Result result = placer.tick(plan, origin, layer, reach.getValue(), 0.012, sneakPlace.getValue());
        status = placer.status();
        if (result == SchematicPlacer.Result.NEED_MATERIALS) {
            halt("Missing build blocks in the hotbar: " + placer.status());
        } else if (result == SchematicPlacer.Result.OUT_OF_REACH) {
            status = "Walking to the next safe placement";
        }
    }

    private void beginLayer(int nextLayer) {
        layer = nextLayer;
        placer.reset();
        placer.setAimProfile(.16f, 4.5f, 1.15f);
        status = buildingFloor ? "Building floor" : "Building wall layer " + (layer + 1);
    }

    /** Returns only between wall layers, then gives the next row a small normal jump start. */
    private void beginLayerReturn(int nextLayer) {
        placer.reset();
        returnLayer = nextLayer;
        returnTicks = 0;
        returningToStart = true;
        status = "Returning to the starting point for wall layer " + (nextLayer + 1);
    }

    private void tickReturnToStart() {
        if (buildStart == null || mc.player == null) { returningToStart = false; beginLayer(returnLayer); return; }
        PvpInputManager.release(OWNER);
        Vec3d target = Vec3d.ofBottomCenter(buildStart);
        Vec3d delta = target.subtract(mc.player.getEntityPos());
        double distance = delta.horizontalLength();
        if (distance > .72 && returnTicks++ < 500) {
            float wantedYaw = (float) Math.toDegrees(Math.atan2(-delta.x, delta.z));
            float yawDelta = MathHelper.wrapDegrees(wantedYaw - mc.player.getYaw());
            float step = MathHelper.clamp(yawDelta * .18f, -3.2f, 3.2f);
            mc.player.setYaw(mc.player.getYaw() + step);
            // Keep the return look level and restrained; the precise placement
            // aim is handled later by the placer.
            mc.player.setPitch(mc.player.getPitch() + MathHelper.clamp((2.0f - mc.player.getPitch()) * .12f, -.65f, .65f));
            if (Math.abs(MathHelper.wrapDegrees(wantedYaw - mc.player.getYaw())) < 8.0f) {
                PvpInputManager.holdKey(OWNER, mc.options.forwardKey);
            }
            return;
        }
        PvpInputManager.release(OWNER);
        returningToStart = false;
        beginLayer(returnLayer);
        // beginLayer resets the previous input lease, so queue the normal jump
        // after that reset. It will survive through the next gameplay tick.
        if (mc.player.isOnGround()) PvpInputManager.tapKey(OWNER, mc.options.jumpKey, 1);
    }

    private int firstUnfinishedLayer() {
        if (plan == null || mc.world == null || origin == null) return -1;
        for (int y = 0; y < plan.height; y++) if (plan.outstanding(mc.world, origin, y) > 0) return y;
        return -1;
    }

    private int queuedRemaining() {
        if (plan == null || mc.world == null || origin == null) return 0;
        return completedBeforePlan + plan.outstanding(mc.world, origin, -1);
    }

    private void halt(String reason) {
        placer.reset();
        if (phase == Phase.BUILDING) phase = Phase.STOPPED;
        if (reason != null) message(reason);
    }

    private void message(String text) {
        status = text;
        if (mc.player != null) mc.player.sendMessage(Text.literal("[Auto Wall/Floor] " + text), false);
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || area == null) return;
        var camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        Color accent = previewColor.getValue();
        // A wall of height three occupies Y, Y+1 and Y+2, so its upper
        // outline belongs exactly at Y+3. The prior preview added one extra
        // block and made the selected area look too tall at its corners.
        int maxY = floorY + (buildMode.is("Floor Only") ? 1 : wallHeight.getValue());
        double x1 = area.minX() - cam.x, x2 = area.maxX() + 1 - cam.x;
        double z1 = area.minZ() - cam.z, z2 = area.maxZ() + 1 - cam.z;
        RenderUtils.WorldBatch batch = RenderUtils.beginVisualBatch(matrices);
        if (autoBaseOutliner.getValue()) {
            if (filledPreview.getValue()) {
                batch.renderFilledBox(x1, floorY - cam.y, z1, x2, floorY + .045 - cam.y, z2,
                        new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), previewAlpha.getValue()));
            }
            Color outline = new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 235);
            batch.renderOutlineBox(x1, floorY - cam.y, z1, x2, maxY - cam.y, z2, outline);
            // Bright vertical guides make each selected corner and the exact
            // finished wall height obvious before building begins.
            for (double px : new double[]{x1, x2}) for (double pz : new double[]{z1, z2}) {
                batch.renderLine(outline, new Vec3d(px, floorY - cam.y, pz),
                        new Vec3d(px, maxY - cam.y, pz), 2.0f);
            }
            for (BlockPos corner : corners) {
                double cx = corner.getX() - cam.x, cy = corner.getY() - cam.y, cz = corner.getZ() - cam.z;
                batch.renderFilledBox(cx, cy, cz, cx + 1, cy + 1, cz + 1,
                        new Color(accent.getRed(), accent.getGreen(), accent.getBlue(), 95));
            }
        }
        BlockPos target = placer.target();
        if (target != null) {
            double tx = target.getX() - cam.x, ty = target.getY() - cam.y, tz = target.getZ() - cam.z;
            Color next = new Color(100, 245, 210, 220);
            batch.renderFilledBox(tx, ty, tz, tx + 1, ty + 1, tz + 1, new Color(100, 245, 210, 55));
            batch.renderOutlineBox(tx, ty, tz, tx + 1, ty + 1, tz + 1, next);
        }
        batch.flush();
    }

    public static void renderHud(DrawContext context) {
        AutoWallFloor module = instance;
        if (module == null || !module.isEnabled() || mc.player == null || mc.world == null || mc.options.hudHidden
                || (!module.selecting && module.phase != Phase.BUILDING && module.phase != Phase.READY && module.phase != Phase.COMPLETE)) return;
        int width = Math.min(330, context.getScaledWindowWidth() - 16);
        int x = (context.getScaledWindowWidth() - width) / 2;
        int y = 101;
        RenderUtil.drawRoundedRect(context, x, y, width, 67, 8, 0xD0141023, false);
        int remaining = module.queuedRemaining();
        float progress = module.totalBlocks <= 0 ? 0 : MathHelper.clamp((module.totalBlocks - remaining) / (float) module.totalBlocks, 0, 1);
        String title = module.selecting ? "Auto Wall/Floor  •  Corners " + module.corners.size() + "/4"
                : module.phase == Phase.COMPLETE ? "Auto Wall/Floor  •  Complete"
                : module.returningToStart ? "Auto Wall/Floor  •  Returning for next wall layer"
                : "Auto Wall/Floor  •  " + (module.buildingFloor ? "Floor pass" : "Wall pass");
        ZenyaFont.draw(context, mc.textRenderer, mc.textRenderer.trimToWidth(title, width - 20), x + 10, y + 9, 0xFFFFFFFF, false);
        RenderUtil.drawRoundedRect(context, x + 10, y + 28, width - 20, 4, 2, 0xFF352642, false);
        RenderUtil.drawRoundedRect(context, x + 10, y + 28, (width - 20) * progress, 4, 2, module.previewColor.getValue().getRGB(), false);
        String details = module.selecting ? "Right-click each floor corner" : Math.round(progress * 100) + "%  |  "
                + Math.max(0, module.totalBlocks - remaining) + "/" + module.totalBlocks + " blocks  |  layer " + Math.max(0, module.layer);
        ZenyaFont.draw(context, mc.textRenderer, mc.textRenderer.trimToWidth(details, width - 20), x + 10, y + 42, 0xFFD6BDEC, false);
        ZenyaFont.draw(context, mc.textRenderer, mc.textRenderer.trimToWidth("Now: " + module.status, width - 20), x + 10, y + 55, 0xFF8FE8FF, false);
    }

    public String getStatus() {
        return phase == Phase.BUILDING ? "Layer " + (layer + 1) + " • " + status : status;
    }
}
