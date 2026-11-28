package com.drdonut.modules;

import com.drdonut.mixin.ClientInputAccessor;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.world.ClientChunkManager;
import net.minecraft.text.Text;
import net.minecraft.util.PlayerInput;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;

public class Freecam extends Module {

    private static Freecam instance;

    public final NumberSetting speed = this.addSetting(new NumberSetting("Speed", "Camera fly speed", 1.0, 0.1, 50.0, 0.1, "x"));

    public final NumberSetting verticalMultiplier = this.addSetting(new NumberSetting("Vertical speed", "Up/down speed multiplier", 1.0, 0.2, 5.0, 0.05, "x"));

    public final BoolSetting scrollAdjustsSpeed = this.addSetting(new BoolSetting("Scroll to adjust speed", "Use the mouse wheel to change fly speed while Freecam is active", true));

    public final BoolSetting smoothing = this.addSetting(new BoolSetting("Smoothing", "Ease camera movement", true));

    public final BoolSetting showPlayerModel = this.addSetting(new BoolSetting("Show own body", "Render your body while detached", true));

    public final BoolSetting showHands = this.addSetting(new BoolSetting("Show hands", "Keep first-person hands visible", true));

    public final NumberSetting lookSensitivity = this.addSetting(new NumberSetting("Look Sensitivity", "Camera look sensitivity", 0.5, 0.1, 2.0, 0.05));

    public final NumberSetting freecamChunkDistance = this.addSetting(new NumberSetting("Chunk distance", "Chunks to load around the camera", 12.0, 2.0, 32.0, 1.0));

    private double currentX;

    private double currentY;

    private double currentZ;

    private double prevX;

    private double prevY;

    private double prevZ;

    private float currentYaw;

    private float currentPitch;

    private float prevYaw;

    private float prevPitch;

    private double savedX;

    private double savedY;

    private double savedZ;

    private float savedYaw;

    private float savedPitch;

    private boolean savedAbilitiesFlying;

    private boolean savedSmartCull;

    private Perspective perspectiveBeforeFreecam;

    private boolean switchedPerspectiveForBody;

    private ChunkPos lastSyncedCamChunk;

    private int lastSyncedLoadDistance = Integer.MIN_VALUE;

    private boolean activationPending;

    private boolean active = false;

    private boolean latchedForward;

    private boolean latchedBack;

    private boolean latchedLeft;

    private boolean latchedRight;

    private boolean latchedJump;

    private boolean latchedSneak;

    private boolean latchedSprint;

    public Freecam() {
        super("Freecam", "Detached camera. Hold a movement key while enabling to keep the body moving.", Category.MISC);
        instance = this;
    }

    public static Freecam get() {
        return instance;
    }

    @Override
    protected void onEnable() {
        this.activationPending = true;
        this.active = false;
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        this.clearMovementLatch();
        this.activationPending = false;
        this.active = false;
        if (this.switchedPerspectiveForBody) {
            client.options.setPerspective(this.perspectiveBeforeFreecam);
            this.switchedPerspectiveForBody = false;
        }
        this.restoreViewOnlyClientState(client);
        this.restoreVanillaChunkLoading(client);
        if (client.player != null) {
            client.player.getAbilities().flying = this.savedAbilitiesFlying;
        }
    }

    public void tryCompleteActivation(MinecraftClient client) {
        if (this.isEnabled() && this.activationPending && client.player != null && client.world != null) {
            this.savedX = client.player.getX();
            this.savedY = client.player.getY();
            this.savedZ = client.player.getZ();
            this.savedYaw = client.player.getYaw();
            this.savedPitch = client.player.getPitch();
            this.currentX = this.prevX = this.savedX;
            this.currentY = this.prevY = this.savedY + client.player.getStandingEyeHeight();
            this.currentZ = this.prevZ = this.savedZ;
            this.currentYaw = this.prevYaw = this.savedYaw;
            this.currentPitch = this.prevPitch = this.savedPitch;
            this.savedAbilitiesFlying = client.player.getAbilities().flying;
            this.switchedPerspectiveForBody = false;
            if (this.showPlayerModel.get()) {
                this.perspectiveBeforeFreecam = client.options.getPerspective();
                if (this.perspectiveBeforeFreecam.isFirstPerson()) {
                    client.options.setPerspective(Perspective.field_26665);
                    this.switchedPerspectiveForBody = true;
                }
            }
            this.activationPending = false;
            this.active = true;
            this.captureHeldMovementKeys(client.options);
            this.lastSyncedCamChunk = null;
            this.lastSyncedLoadDistance = Integer.MIN_VALUE;
            this.applyViewOnlyClientState(client);
            this.syncFreecamChunkLoading(client);
            reapplyBodyInput(client);
        }
    }

    private void captureHeldMovementKeys(GameOptions gameOptions) {
        this.latchedForward = gameOptions.forwardKey.isPressed();
        this.latchedBack = gameOptions.backKey.isPressed();
        this.latchedLeft = gameOptions.leftKey.isPressed();
        this.latchedRight = gameOptions.rightKey.isPressed();
        this.latchedJump = gameOptions.jumpKey.isPressed();
        this.latchedSneak = gameOptions.sneakKey.isPressed();
        this.latchedSprint = gameOptions.sprintKey.isPressed();
    }

    private void clearMovementLatch() {
        this.latchedForward = false;
        this.latchedBack = false;
        this.latchedLeft = false;
        this.latchedRight = false;
        this.latchedJump = false;
        this.latchedSneak = false;
        this.latchedSprint = false;
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (this.isEnabled()) {
            this.tryCompleteActivation(client);
            if (this.active && client.player != null) {
                this.prevX = this.currentX;
                this.prevY = this.currentY;
                this.prevZ = this.currentZ;
                this.prevYaw = this.currentYaw;
                this.prevPitch = this.currentPitch;
                float flySpeed = this.speed.getFloat();
                float verticalSpeed = this.verticalMultiplier.getFloat();
                float smoothFactor = this.smoothing.get() ? 0.5F : 1.0F;
                GameOptions options = client.options;
                double forwardInput = 0.0;
                double strafeInput = 0.0;
                double verticalInput = 0.0;
                if (options.forwardKey.isPressed()) {
                    forwardInput++;
                }
                if (options.backKey.isPressed()) {
                    forwardInput--;
                }
                if (options.leftKey.isPressed()) {
                    strafeInput++;
                }
                if (options.rightKey.isPressed()) {
                    strafeInput--;
                }
                if (options.jumpKey.isPressed()) {
                    verticalInput++;
                }
                if (options.sneakKey.isPressed()) {
                    verticalInput--;
                }
                ClientPlayerEntity player = client.player;
                if (player.getAbilities().creativeMode) {
                    player.getAbilities().flying = false;
                }
                double yawRad = Math.toRadians(this.currentYaw);
                double moveX = -Math.sin(yawRad) * forwardInput * flySpeed + Math.cos(yawRad) * strafeInput * flySpeed;
                double moveZ = Math.cos(yawRad) * forwardInput * flySpeed + Math.sin(yawRad) * strafeInput * flySpeed;
                double moveY = verticalInput * flySpeed * verticalSpeed;
                this.currentX += moveX * smoothFactor;
                this.currentY += moveY * smoothFactor;
                this.currentZ += moveZ * smoothFactor;
                this.syncFreecamChunkLoading(client);
            }
        }
    }

    public static void reapplyBodyInput(MinecraftClient client) {
        Freecam freecamInstance = instance;
        if (freecamInstance != null && freecamInstance.isActive() && client.player != null) {
            ClientPlayerEntity player = client.player;
            boolean forward = freecamInstance.latchedForward;
            boolean back = freecamInstance.latchedBack;
            boolean left = freecamInstance.latchedLeft;
            boolean right = freecamInstance.latchedRight;
            boolean jump = freecamInstance.latchedJump;
            boolean sneak = freecamInstance.latchedSneak;
            boolean sprint = freecamInstance.latchedSprint;
            player.input.playerInput = new PlayerInput(forward, back, left, right, jump, sneak, sprint);
            float strafe = (left ? 1.0F : 0.0F) - (right ? 1.0F : 0.0F);
            float forwardAxis = (forward ? 1.0F : 0.0F) - (back ? 1.0F : 0.0F);
            Vec2f moveVector = new Vec2f(strafe, forwardAxis).normalize();
            ((ClientInputAccessor) player.input).sixsevenclient$setMoveVector(moveVector);
            player.setSneaking(sneak);
        }
    }

    private void syncFreecamChunkLoading(MinecraftClient client) {
        if (this.active && client.world != null && client.player != null) {
            ClientChunkManager clientChunkManager = client.world.getChunkManager();
            ChunkPos cameraChunk = new ChunkPos((int) Math.floor(this.currentX) >> 4, (int) Math.floor(this.currentZ) >> 4);
            ChunkPos playerChunk = client.player.getChunkPos();
            ChunkPos centerChunk = cameraChunk;
            int chunkDistance = Math.max(Math.abs(cameraChunk.x - playerChunk.x), Math.abs(cameraChunk.z - playerChunk.z));
            if (chunkDistance + 4 > 32) {
                int midX = (cameraChunk.x + playerChunk.x) / 2;
                int midZ = (cameraChunk.z + playerChunk.z) / 2;
                centerChunk = new ChunkPos(midX, midZ);
            }
            int farthestDistance = Math.max(Math.max(Math.abs(centerChunk.x - cameraChunk.x), Math.abs(centerChunk.z - cameraChunk.z)), Math.max(Math.abs(centerChunk.x - playerChunk.x), Math.abs(centerChunk.z - playerChunk.z)));
            int targetDistance = Math.min(32, Math.max(2, Math.round(this.freecamChunkDistance.getFloat())));
            int loadDistance = Math.min(32, Math.max(targetDistance, farthestDistance + 4));
            if (loadDistance != this.lastSyncedLoadDistance) {
                clientChunkManager.updateLoadDistance(loadDistance);
                this.lastSyncedLoadDistance = loadDistance;
            }
            if (this.lastSyncedCamChunk == null || centerChunk.x != this.lastSyncedCamChunk.x || centerChunk.z != this.lastSyncedCamChunk.z) {
                clientChunkManager.setChunkMapCenter(centerChunk.x, centerChunk.z);
                this.lastSyncedCamChunk = centerChunk;
                if (client.worldRenderer != null) {
                    client.worldRenderer.scheduleTerrainUpdate();
                }
            }
        }
    }

    private void restoreVanillaChunkLoading(MinecraftClient client) {
        this.lastSyncedCamChunk = null;
        this.lastSyncedLoadDistance = Integer.MIN_VALUE;
        if (client.world != null) {
            ClientChunkManager chunkManager = client.world.getChunkManager();
            if (client.player != null) {
                ChunkPos playerChunk = client.player.getChunkPos();
                chunkManager.setChunkMapCenter(playerChunk.x, playerChunk.z);
            }
            chunkManager.updateLoadDistance(client.options.getClampedViewDistance());
            if (client.worldRenderer != null) {
                client.worldRenderer.scheduleTerrainUpdate();
            }
        }
    }

    private void applyViewOnlyClientState(MinecraftClient client) {
        this.savedSmartCull = client.chunkCullingEnabled;
        client.chunkCullingEnabled = false;
    }

    private void restoreViewOnlyClientState(MinecraftClient client) {
        client.chunkCullingEnabled = this.savedSmartCull;
        if (client.interactionManager != null) {
            client.interactionManager.cancelBlockBreaking();
        }
    }

    public boolean isActive() {
        return this.isEnabled() && this.active;
    }

    public boolean onMouseScroll(double scrollAmount) {
        if (this.isActive() && this.scrollAdjustsSpeed.get() && scrollAmount != 0.0) {
            double currentSpeed = this.speed.get();
            double newSpeed = currentSpeed * Math.pow(1.15, scrollAmount);
            if (Math.abs(newSpeed - currentSpeed) < 0.1) {
                newSpeed = currentSpeed + Math.signum(scrollAmount) * 0.1;
            }
            this.speed.set(newSpeed);
            MinecraftClient client = MinecraftClient.getInstance();
            if (client.player != null) {
                client.player.sendMessage(Text.literal("Freecam speed " + this.speed.formatValue()), true);
            }
            return true;
        } else {
            return false;
        }
    }

    public boolean isShowPlayerModel() {
        return this.showPlayerModel.get();
    }

    public boolean isShowHands() {
        return this.showHands.get();
    }

    public boolean renderHands() {
        return !this.isActive() || this.isShowHands();
    }

    public double getInterpolatedX(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.prevX, this.currentX);
    }

    public double getInterpolatedY(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.prevY, this.currentY);
    }

    public double getInterpolatedZ(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.prevZ, this.currentZ);
    }

    public float getInterpolatedYaw(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.prevYaw, this.currentYaw);
    }

    public float getInterpolatedPitch(float tickDelta) {
        return MathHelper.lerp(tickDelta, this.prevPitch, this.currentPitch);
    }

    public Vec3d getInterpolatedPos(float tickDelta) {
        return new Vec3d(this.getInterpolatedX(tickDelta), this.getInterpolatedY(tickDelta), this.getInterpolatedZ(tickDelta));
    }

    public void setRotation(float yaw, float pitch) {
        this.currentYaw = yaw;
        this.currentPitch = MathHelper.clamp(pitch, -90.0F, 90.0F);
    }

    public float getCurrentYaw() {
        return this.currentYaw;
    }

    public float getCurrentPitch() {
        return this.currentPitch;
    }

    public float getLookSensitivity() {
        return this.lookSensitivity.getFloat();
    }
}
