package com.zenya.module.modules.misc;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.ModuleManager;
import com.zenya.module.modules.smps.ChunkFinderPrime;
import com.zenya.module.modules.smps.HighlySuspiciousChunks;
import com.zenya.module.modules.smps.SusChunkFinder;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.PvpInputManager;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.world.RaycastContext;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.ChunkPos;
import com.zenya.utils.RenderUtils;
import java.awt.Color;

/** Smooth altitude-band elytra cruise using normal movement and use-key input. */
public final class AutoElytraFly extends Module {
    private static final String OWNER = "auto-elytra-fly";
    private static AutoElytraFly instance;
    private final Setting<Integer> heightShouldBeAt = new Setting<>("Height Should Be At", 100, -64, 320);
    private final Setting<Integer> heightShouldLandAt = new Setting<>("Height Should Land At", 80, -64, 320);
    private final ModeSetting fireworkType = new ModeSetting("Firework", "Firework 1",
            "Firework 1", "Firework 2", "Firework 3");
    private final Setting<Boolean> routeLine = new Setting<>("Route Line", true);
    private final Setting<Float> smoothness = new Setting<>("Smoothness", 0.18f, 0.05f, 0.50f);
    private final ModeSetting digDownAt = new ModeSetting("Dig Down At", "Disabled",
            "Disabled", "Legacy Chunk Finder", "Highly Sus Chunks", "Sus Chunk Finder");
    private float lockedYaw;
    private boolean climbing;
    private int rocketCooldown;
    private int returnSlot = -1;
    private int returnDelay;
    private int slowTicks;
    private boolean eating;
    private boolean landing;
    private boolean digRequested;

    public AutoElytraFly() {
        super("Auto Elytra Fly", Category.MISC);
        setDescription("Cruises smoothly between two configured Y levels without steering sideways");
        addSetting(heightShouldBeAt); addSetting(heightShouldLandAt); addSetting(fireworkType);
        addSetting(routeLine); addSetting(smoothness); addSetting(digDownAt);
        instance = this;
    }

    @Override public void onEnable() {
        if (mc.player != null) lockedYaw = mc.player.getYaw();
        climbing = mc.player != null && mc.player.getY() < heightShouldBeAt.getValue() - 2.0;
        rocketCooldown = 0;
        slowTicks = 0;
        eating = false;
        returnSlot = -1;
        landing = false;
        digRequested = false;
    }

    @Override public void onTick() {
        if (mc.player == null || mc.world == null) return;
        if (returnDelay > 0 && --returnDelay == 0 && returnSlot >= 0) {
            PvpInputManager.tapHotbarSlot(OWNER + "-return", returnSlot);
            returnSlot = -1;
        }
        if (rocketCooldown > 0) rocketCooldown--;
        if (!digRequested && shouldDigHere()) {
            digRequested = true;
            landing = true;
        }

        ItemStack chest = mc.player.getEquippedStack(EquipmentSlot.CHEST);
        if (!chest.isOf(Items.ELYTRA) || !mc.player.isGliding()) {
            handleGroundTravel();
            return;
        }

        if (handleLowHunger()) return;

        int upper = Math.max(heightShouldBeAt.getValue(), heightShouldLandAt.getValue());
        int lower = Math.min(heightShouldBeAt.getValue(), heightShouldLandAt.getValue());
        double y = mc.player.getY();
        double groundDistance = groundDistance(96.0D);
        if (!landing && y <= heightShouldLandAt.getValue() + 5.0D && groundDistance <= 22.0D) landing = true;

        if (landing) {
            // Descend decisively, then flare just above the floor. This sheds
            // speed quickly without driving the player into the landing block.
            float targetPitch = groundDistance > 5.0D ? 38.0F : -11.0F;
            float blend = groundDistance > 5.0D ? 0.34F : 0.48F;
            mc.player.setYaw(lockedYaw);
            mc.player.setPitch(MathHelper.lerp(blend, mc.player.getPitch(), targetPitch));
            PvpInputManager.holdKey(OWNER, mc.options.forwardKey);
            if (groundDistance <= 1.35D || mc.player.isOnGround()) {
                landing = false;
                handleGroundTravel();
            }
            return;
        }
        if (y < upper - 2.0 && !climbing && y < lower + 1.5) climbing = true;
        if (y < lower - 1.0) climbing = true;
        else if (y >= upper - 1.5) climbing = false;

        mc.player.setYaw(lockedYaw);
        boolean obstacleAhead = hasObstacleAhead();
        if (obstacleAhead) climbing = true;
        float targetPitch = obstacleAhead ? -30.0f : climbing ? -20.0f : 8.0f;
        float blend = MathHelper.clamp(smoothness.getValue(), 0.05f, 0.50f);
        mc.player.setPitch(MathHelper.lerp(blend, mc.player.getPitch(), targetPitch));
        PvpInputManager.holdKey(OWNER, mc.options.forwardKey);

        double verticalSpeed = mc.player.getVelocity().y;
        double horizontalSpeed = Math.hypot(mc.player.getVelocity().x, mc.player.getVelocity().z);
        slowTicks = horizontalSpeed < 0.35 ? slowTicks + 1 : 0;
        boolean recovery = y < lower - 3.0 || (climbing && verticalSpeed < -0.18)
                || obstacleAhead && verticalSpeed < 0.05 || slowTicks >= 80;
        if (recovery && rocketCooldown <= 0) useRocketConservatively();
        if (slowTicks >= 80) slowTicks = 0;
    }

    private void handleGroundTravel() {
        PvpInputManager.release(OWNER);
        if (!mc.player.isOnGround()) {
            PvpInputManager.holdKey(OWNER, mc.options.forwardKey);
            return;
        }
        if (digRequested) {
            mc.player.setPitch(90.0F);
            PvpInputManager.holdMouse(OWNER, PvpInputManager.MouseButton.ATTACK);
            return;
        }
        // Continue the route on foot instead of idling or repeatedly trying
        // to restart flight in a bad landing position.
        mc.player.setYaw(lockedYaw);
        mc.player.setPitch(0.0F);
        PvpInputManager.holdKey(OWNER, mc.options.forwardKey);
        PvpInputManager.holdKey(OWNER, mc.options.sprintKey);
        if (hasObstacleAhead()) PvpInputManager.tapKey(OWNER, mc.options.jumpKey, 2);
    }

    private double groundDistance(double range) {
        Vec3d start = mc.player.getEntityPos().add(0.0D, 0.1D, 0.0D);
        HitResult hit = mc.world.raycast(new RaycastContext(start, start.add(0.0D, -range, 0.0D),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, mc.player));
        return hit.getType() == HitResult.Type.MISS ? range : Math.max(0.0D, start.y - hit.getPos().y);
    }

    private boolean shouldDigHere() {
        if (digDownAt.is("Disabled")) return false;
        ChunkPos pos = mc.player.getChunkPos();
        Module module = ModuleManager.INSTANCE.getModuleByName(digDownAt.getValue());
        if (module == null || !module.isEnabled()) return false;
        if (module instanceof ChunkFinderPrime finder) return finder.isChunkFlagged(pos);
        if (module instanceof HighlySuspiciousChunks finder) return finder.isChunkFlagged(pos);
        if (module instanceof SusChunkFinder finder) return finder.isChunkFlagged(pos);
        return false;
    }

    private boolean hasObstacleAhead() {
        Vec3d start = mc.player.getEyePos();
        double radians = Math.toRadians(lockedYaw);
        Vec3d forward = new Vec3d(-Math.sin(radians), 0.08, Math.cos(radians));
        HitResult hit = mc.world.raycast(new RaycastContext(start, start.add(forward.multiply(24.0)),
                RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.ANY, mc.player));
        return hit.getType() != HitResult.Type.MISS;
    }

    private boolean handleLowHunger() {
        if (mc.player.getHungerManager().getFoodLevel() > 7) {
            if (eating) {
                PvpInputManager.release(OWNER + "-eat");
                eating = false;
                if (returnSlot >= 0) returnDelay = 2;
            }
            return false;
        }
        int foodSlot = findFoodSlot();
        if (foodSlot < 0) return false;
        if (!eating) {
            if (returnSlot < 0) returnSlot = mc.player.getInventory().getSelectedSlot();
            PvpInputManager.tapHotbarSlot(OWNER + "-food", foodSlot);
            eating = true;
        }
        PvpInputManager.holdMouse(OWNER + "-eat", PvpInputManager.MouseButton.USE);
        PvpInputManager.holdKey(OWNER, mc.options.forwardKey);
        return true;
    }

    private int findFoodSlot() {
        int fallback = -1;
        for (int slot = 0; slot < 9; slot++) {
            ItemStack stack = mc.player.getInventory().getStack(slot);
            if (!stack.getComponents().contains(DataComponentTypes.FOOD)) continue;
            if (stack.isOf(Items.GOLDEN_APPLE) || stack.isOf(Items.ENCHANTED_GOLDEN_APPLE)
                    || stack.isOf(Items.APPLE)) return slot;
            if (fallback < 0) fallback = slot;
        }
        return fallback;
    }

    private void useRocketConservatively() {
        int rocketSlot = -1;
        for (int slot = 0; slot < 9; slot++) {
            if (mc.player.getInventory().getStack(slot).isOf(Items.FIREWORK_ROCKET)) {
                rocketSlot = slot;
                break;
            }
        }
        if (rocketSlot < 0) return;
        int previous = mc.player.getInventory().getSelectedSlot();
        PvpInputManager.tapHotbarSlot(OWNER, rocketSlot);
        PvpInputManager.tapMouse(OWNER, PvpInputManager.MouseButton.USE, 1);
        if (previous != rocketSlot) { returnSlot = previous; returnDelay = 2; }
        rocketCooldown = fireworkType.is("Firework 3") ? 70 : fireworkType.is("Firework 2") ? 55 : 42;
    }

    @Override public void onDisable() {
        PvpInputManager.release(OWNER);
        PvpInputManager.release(OWNER + "-return");
        PvpInputManager.release(OWNER + "-eat");
        PvpInputManager.release(OWNER + "-food");
        super.onDisable();
    }

    public static void renderHud(DrawContext context) {
        // Route guide is rendered in world space by onRender, matching Tunnel Base Finder.
    }

    @Override public void onRender(MatrixStack matrices, float tickDelta) {
        if (!routeLine.getValue() || mc.player == null || !mc.player.isGliding()) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        Vec3d player = mc.player.getLerpedPos(tickDelta);
        Vec3d start = player.add(0.0, 0.15, 0.0).subtract(cam);
        double radians = Math.toRadians(lockedYaw);
        double forwardX = -Math.sin(radians);
        double forwardZ = Math.cos(radians);
        int upper = Math.max(heightShouldBeAt.getValue(), heightShouldLandAt.getValue());
        int lower = Math.min(heightShouldBeAt.getValue(), heightShouldLandAt.getValue());
        double targetY = climbing ? upper : lower;
        double verticalGuide = MathHelper.clamp(targetY - player.y, -12.0, 12.0);
        Vec3d end = start.add(forwardX * 42.0, verticalGuide, forwardZ * 42.0);
        RenderUtils.renderLine(matrices, new Color(70, 220, 255, 210), start, end, 2.25f);
    }
}
