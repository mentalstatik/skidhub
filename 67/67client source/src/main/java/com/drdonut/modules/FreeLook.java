package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.Perspective;
import net.minecraft.util.math.MathHelper;
import org.lwjgl.glfw.GLFW;

public class FreeLook extends Module {

    private static FreeLook instance;

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Which entity the mouse rotates.", "Player", "Player", "Camera"));

    public final BoolSetting togglePerspective = this.addSetting(new BoolSetting("Toggle Perspective", "Switch to third person on toggle.", true));

    public final BoolSetting throughWalls = this.addSetting(new BoolSetting("Through Walls", "See through walls — the third-person camera ignores wall collision.", false));

    public final NumberSetting sensitivity = this.addSetting(new NumberSetting("Camera Sensitivity", "How fast the camera moves in Camera mode.", 8.0, 0.0, 10.0, 0.1));

    public final BoolSetting arrows = this.addSetting(new BoolSetting("Arrows Control Opposite", "Control the other entity's rotation with the arrow keys.", true));

    public final NumberSetting arrowSpeed = this.addSetting(new NumberSetting("Arrow Speed", "Rotation speed with the arrow keys.", 4.0, 0.0, 10.0, 0.5));

    private float cameraYaw;

    private float cameraPitch;

    private Perspective prePers;

    public FreeLook() {
        super("FreeLook", "Allows more rotation options in third person.", Category.MISC);
        instance = this;
    }

    public static FreeLook get() {
        return instance;
    }

    @Override
    protected void onEnable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            this.cameraYaw = client.player.getYaw();
            this.cameraPitch = client.player.getPitch();
            this.prePers = client.options.getPerspective();
            if (this.prePers != Perspective.field_26665 && this.togglePerspective.get()) {
                client.options.setPerspective(Perspective.field_26665);
            }
        }
    }

    @Override
    protected void onDisable() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (this.prePers != null && client.options.getPerspective() != this.prePers && this.togglePerspective.get()) {
            client.options.setPerspective(this.prePers);
        }
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            if (this.arrows.get()) {
                long windowHandle = client.getWindow().getHandle();
                boolean leftArrow = GLFW.glfwGetKey(windowHandle, 263) == 1;
                boolean rightArrow = GLFW.glfwGetKey(windowHandle, 262) == 1;
                boolean upArrow = GLFW.glfwGetKey(windowHandle, 265) == 1;
                boolean downArrow = GLFW.glfwGetKey(windowHandle, 264) == 1;
                int steps = (int) (this.arrowSpeed.get() * 2.0);
                for (int step = 0; step < steps; step++) {
                    if (this.mode.is("Player")) {
                        if (leftArrow) {
                            this.cameraYaw -= 0.5F;
                        }
                        if (rightArrow) {
                            this.cameraYaw += 0.5F;
                        }
                        if (upArrow) {
                            this.cameraPitch -= 0.5F;
                        }
                        if (downArrow) {
                            this.cameraPitch += 0.5F;
                        }
                    } else {
                        float yaw = client.player.getYaw();
                        float pitch = client.player.getPitch();
                        if (leftArrow) {
                            yaw -= 0.5F;
                        }
                        if (rightArrow) {
                            yaw += 0.5F;
                        }
                        if (upArrow) {
                            pitch -= 0.5F;
                        }
                        if (downArrow) {
                            pitch += 0.5F;
                        }
                        client.player.setYaw(yaw);
                        client.player.setPitch(pitch);
                    }
                }
            }
            client.player.setPitch(MathHelper.clamp(client.player.getPitch(), -90.0F, 90.0F));
            this.cameraPitch = MathHelper.clamp(this.cameraPitch, -90.0F, 90.0F);
        }
    }

    public boolean isActive() {
        return this.isEnabled() && MinecraftClient.getInstance().player != null;
    }

    public boolean seeThroughWalls() {
        return this.isActive() && this.throughWalls.get();
    }

    public boolean cameraMode() {
        return this.isActive() && this.mode.is("Camera");
    }

    public boolean playerMode() {
        return this.isActive() && MinecraftClient.getInstance().options.getPerspective() == Perspective.field_26665 && this.mode.is("Player");
    }

    public void addCameraLook(double yawDelta, double pitchDelta) {
        float sensitivityValue = this.sensitivity.getFloat();
        if (sensitivityValue <= 0.0F) {
            sensitivityValue = 1.0F;
        }
        this.cameraYaw += (float) (yawDelta / sensitivityValue);
        this.cameraPitch += (float) (pitchDelta / sensitivityValue);
        if (Math.abs(this.cameraPitch) > 90.0F) {
            this.cameraPitch = this.cameraPitch > 0.0F ? 90.0F : -90.0F;
        }
    }

    public float getCameraYaw() {
        return this.cameraYaw;
    }

    public float getCameraPitch() {
        return this.cameraPitch;
    }
}
