package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.Items;
import org.joml.Vector3d;

public class Freecam extends Module {

    private static final int MIN_SCROLL_SPEED = 1;
    private static final int MAX_SCROLL_SPEED = 50;
    private static final int SCROLL_SPEED_STEP = 1;
    public static Freecam instance;
    public final Vector3d currentPosition = new Vector3d();
    public final Vector3d previousPosition = new Vector3d();
    public final com.zenya.setting.Setting<Integer> speed = new com.zenya.setting.Setting<>("Speed", 1, MIN_SCROLL_SPEED, MAX_SCROLL_SPEED);
    public final com.zenya.setting.Setting<Double> lookSpeed = new com.zenya.setting.Setting<>("Look Speed", 1.0, 0.1, 5.0);
    public final com.zenya.setting.Setting<Boolean> smoothStop = new com.zenya.setting.Setting<>("Smooth Stop", true);
    private final Vector3d velocity = new Vector3d();
    public float yaw;
    public float pitch;
    public float previousYaw;
    public float previousPitch;
    // WalkOn removed — player stays still while camera moves.
    public net.minecraft.util.PlayerInput capturedInput;
    public net.minecraft.util.math.Vec2f capturedMovement;
    private boolean smoothing = true;
    private float currentSpeed;
    private Perspective savedPerspective;
    private boolean savedChunkCullingEnabled;
    private long lastFrameNanos;
    private float savedPlayerYaw;
    private float savedPlayerPitch;

    public Freecam() {
        super("Freecam", Category.RENDER);
        setDescription("Detaches the camera from your player so you can fly around and look at the world while your body stays in place.");
        instance = this;
        addSetting(speed);
        addSetting(lookSpeed);
        addSetting(smoothStop);
    }

    private static boolean hasAnyMovement(net.minecraft.util.PlayerInput in) {
        return in.forward() || in.backward() || in.left() || in.right() || in.jump() || in.sneak();
    }

    @Override
    public void onEnable() {
        if (mc.player == null || mc.world == null) {
            this.toggle();
            return;
        }

        savedPerspective = mc.options.getPerspective();
        savedChunkCullingEnabled = mc.chunkCullingEnabled;
        mc.chunkCullingEnabled = false;

        savedPlayerYaw = mc.player.getYaw();
        savedPlayerPitch = mc.player.getPitch();

        yaw = mc.player.getYaw();
        pitch = mc.player.getPitch();

        Vec3d eyePos = mc.player.getCameraPosVec(1.0f);
        currentPosition.set(eyePos.x, eyePos.y, eyePos.z);
        previousPosition.set(eyePos.x, eyePos.y, eyePos.z);

        previousYaw = yaw;
        previousPitch = pitch;

        lastFrameNanos = System.nanoTime();
        velocity.set(0, 0, 0);
        currentSpeed = getConfiguredSpeed();
        captureLivePlayerInput();
        // Freecam is visual state only. Mutating the real player's velocity
        // here desynchronised an airborne elytra/riptide body from the server
        // and caused the rubber-band/stuck-in-air behaviour.
    }

    private void captureLivePlayerInput() {
        boolean fwd = mc.options.forwardKey.isPressed();
        boolean back = mc.options.backKey.isPressed();
        boolean left = mc.options.leftKey.isPressed();
        boolean right = mc.options.rightKey.isPressed();
        boolean jump = mc.options.jumpKey.isPressed();
        boolean sneak = mc.options.sneakKey.isPressed();
        boolean sprint = mc.options.sprintKey.isPressed();
        capturedInput = new net.minecraft.util.PlayerInput(fwd, back, left, right, jump, sneak, sprint);
        float f = fwd == back ? 0f : (fwd ? 1f : -1f);
        float g = left == right ? 0f : (left ? 1f : -1f);
        capturedMovement = new net.minecraft.util.math.Vec2f(g, f);
    }

    @Override
    public void onDisable() {
        if (mc.player != null) {
            mc.player.setYaw(savedPlayerYaw);
            mc.player.setPitch(savedPlayerPitch);
            mc.player.setHeadYaw(savedPlayerYaw);
            mc.player.setBodyYaw(savedPlayerYaw);
        }
        if (savedPerspective != null) {
            mc.options.setPerspective(savedPerspective);
        } else {
            mc.options.setPerspective(Perspective.FIRST_PERSON);
        }
        mc.chunkCullingEnabled = savedChunkCullingEnabled;
        capturedInput = null;
        capturedMovement = null;
        velocity.set(0, 0, 0);
        currentSpeed = getConfiguredSpeed();
    }

    @Override
    public void onTick() {
        if (mc.player == null) {
            return;
        }


        mc.player.setYaw(savedPlayerYaw);
        mc.player.setPitch(savedPlayerPitch);
        mc.player.setHeadYaw(savedPlayerYaw);
        mc.player.setBodyYaw(savedPlayerYaw);
    }

    /** Airborne travel must keep receiving vanilla input while only the camera
     * is detached. Grounded bodies remain parked as normal Freecam behaviour. */
    public boolean preservePlayerFlightInput() {
        if(mc.player==null)return false;
        boolean trident=mc.player.isUsingItem()&&mc.player.getActiveItem().isOf(Items.TRIDENT);
        boolean airborneMotion=!mc.player.isOnGround()
                &&mc.player.getVelocity().horizontalLengthSquared()>.01;
        return mc.player.isGliding()||trident||airborneMotion;
    }

    public void updateCameraMovement() {
        if (mc.player == null)
            return;

        previousPosition.set(currentPosition);
        previousYaw = yaw;
        previousPitch = pitch;

        long currentTime = System.nanoTime();
        double deltaTime = (currentTime - lastFrameNanos) * 1.0E-9D;
        lastFrameNanos = currentTime;

        // Camera.update can run more than once in a rendered frame. The old
        // millisecond clock turned those sub-millisecond calls into a fake
        // 16 ms step, causing intermittent jumps followed by visible pauses.
        if (deltaTime <= 0.0D) return;
        deltaTime = Math.min(deltaTime, 0.05D);

        // Always sync currentSpeed from the setting so slider changes take effect live.
        currentSpeed = getConfiguredSpeed();

        float yawRad = (float) Math.toRadians(yaw);
        double forwardX = -Math.sin(yawRad);
        double forwardZ = Math.cos(yawRad);
        double rightX = -Math.cos(yawRad);
        double rightZ = -Math.sin(yawRad);

        double moveX = 0.0, moveY = 0.0, moveZ = 0.0;
        // Slightly quicker than the old movement without changing the speed
        // setting's familiar 1-20 range.
        double moveSpeed = currentSpeed * 0.65;

        if (mc.options != null && mc.options.sprintKey.isPressed()) {
            moveSpeed *= 2.0;
        }

        if (mc.options.forwardKey.isPressed()) {
            moveX += forwardX * moveSpeed;
            moveZ += forwardZ * moveSpeed;
        }
        if (mc.options.backKey.isPressed()) {
            moveX -= forwardX * moveSpeed;
            moveZ -= forwardZ * moveSpeed;
        }
        if (mc.options.rightKey.isPressed()) {
            moveX += rightX * moveSpeed;
            moveZ += rightZ * moveSpeed;
        }
        if (mc.options.leftKey.isPressed()) {
            moveX -= rightX * moveSpeed;
            moveZ -= rightZ * moveSpeed;
        }
        if (mc.options.jumpKey.isPressed()) {
            moveY += moveSpeed;
        }
        if (mc.options.sneakKey.isPressed()) {
            moveY -= moveSpeed;
        }

        // Keep diagonal and vertical combinations at the configured speed.
        double inputLength = Math.sqrt(moveX * moveX + moveY * moveY + moveZ * moveZ);
        if (inputLength > moveSpeed && inputLength > 1.0E-8D) {
            double scale = moveSpeed / inputLength;
            moveX *= scale;
            moveY *= scale;
            moveZ *= scale;
        }

        double multiplier = 2.0;

        if (smoothing && (smoothStop.getValue() || inputLength > 1.0E-5D)) {
            double lerpFactor = 1.0 - Math.exp(-12.0D * deltaTime);
            velocity.x = MathHelper.lerp(lerpFactor, velocity.x, moveX * multiplier);
            velocity.y = MathHelper.lerp(lerpFactor, velocity.y, moveY * multiplier);
            velocity.z = MathHelper.lerp(lerpFactor, velocity.z, moveZ * multiplier);
        } else {
            velocity.set(moveX * multiplier, moveY * multiplier, moveZ * multiplier);
        }

        currentPosition.x += velocity.x * (double) deltaTime;
        currentPosition.y += velocity.y * (double) deltaTime;
        currentPosition.z += velocity.z * (double) deltaTime;
    }


    public void onScrollWheel(double scrollDelta) {
        int newVal = speed.getValue() + (int) Math.signum(scrollDelta);
        speed.setValue(MathHelper.clamp(newVal, MIN_SCROLL_SPEED, MAX_SCROLL_SPEED));
    }

    public void updateRotation(double deltaYaw, double deltaPitch) {
        yaw += (float) deltaYaw;
        pitch += (float) deltaPitch;
        yaw = MathHelper.wrapDegrees(yaw);
        pitch = MathHelper.clamp(pitch, -90.0f, 90.0f);
    }

    public double getInterpolatedX(float partialTicks) {
        return currentPosition.x;
    }

    public double getInterpolatedY(float partialTicks) {
        return currentPosition.y;
    }

    public double getInterpolatedZ(float partialTicks) {
        return currentPosition.z;
    }

    public float getInterpolatedYaw(float partialTicks) {
        return yaw;
    }

    public float getInterpolatedPitch(float partialTicks) {
        return pitch;
    }

    public float getLookSensitivity() {
        return (float) (0.5f * lookSpeed.getValue());
    }

    public void adjustSpeed(double scrollAmount) {
        if (scrollAmount == 0.0) return;
        int newVal = speed.getValue() + (int) Math.signum(scrollAmount) * SCROLL_SPEED_STEP;
        speed.setValue(MathHelper.clamp(newVal, MIN_SCROLL_SPEED, MAX_SCROLL_SPEED));
    }

    private float getConfiguredSpeed() {
        return MathHelper.clamp(speed.getValue().floatValue(), (float) MIN_SCROLL_SPEED, (float) MAX_SCROLL_SPEED);
    }
}
