package com.drdonut.modules;

import com.drdonut.mixin.KeyMappingAccessor;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;

public class AutoWalk extends Module {

    public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", "Walking mode.", "Simple", "Simple", "Smart"));

    public final ModeSetting direction = this.addSetting(new ModeSetting("Direction", "The direction to walk in Simple mode.", "Forwards", "Forwards", "Backwards", "Left", "Right"));

    public final BoolSetting disableOnInput = this.addSetting(new BoolSetting("Disable On Input", "Disable the module on manual movement input.", false));

    public final BoolSetting disableOnY = this.addSetting(new BoolSetting("Disable On Y Change", "Disable the module if you move vertically.", false));

    public final BoolSetting waitForChunks = this.addSetting(new BoolSetting("No Unloaded Chunks", "Do not walk into unloaded chunks.", true));

    public AutoWalk() {
        super("AutoWalk", "Automatically walks forward.", Category.MISC);
        this.direction.visibleWhen(() -> this.mode.is("Simple"));
        this.disableOnY.visibleWhen(() -> this.mode.is("Simple"));
        this.waitForChunks.visibleWhen(() -> this.mode.is("Simple"));
    }

    @Override
    protected void onDisable() {
        this.release(MinecraftClient.getInstance());
    }

    @Override
    public void onTick() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null && client.world != null) {
            this.release(client);
            if (this.mode.is("Smart")) {
                client.options.forwardKey.setPressed(true);
                client.options.sprintKey.setPressed(true);
                if (client.player.horizontalCollision && client.player.isOnGround()) {
                    client.options.jumpKey.setPressed(true);
                }
            } else if (this.disableOnY.get() && client.player.lastY != client.player.getY()) {
                this.toggle();
            } else if (!this.waitForChunks.get() || this.chunkAheadLoaded(client)) {
                switch((String) this.direction.get()) {
                    case "Forward":
                        client.options.forwardKey.setPressed(true);
                        break;
                    case "Backwards":
                        client.options.backKey.setPressed(true);
                        break;
                    case "Left":
                        client.options.leftKey.setPressed(true);
                        break;
                    case "Right":
                        client.options.rightKey.setPressed(true);
                }
            }
        } else {
            this.release(client);
        }
    }

    @Override
    public boolean onKeyPress(int keyCode) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (this.disableOnInput.get() && client.currentScreen == null && this.isMovementKey(client, keyCode)) {
            this.toggle();
        }
        return false;
    }

    private boolean chunkAheadLoaded(MinecraftClient client) {
        double yawRadians = Math.toRadians(client.player.getYaw());
        double headingX = -Math.sin(yawRadians);
        double headingZ = Math.cos(yawRadians);
        double offsetX;
        double offsetZ;
        switch((String) this.direction.get()) {
            case "Sprinting":
                offsetX = -headingX;
                offsetZ = -headingZ;
                break;
            case "Left":
                offsetX = -headingZ;
                offsetZ = headingX;
                break;
            case "Right":
                offsetX = headingZ;
                offsetZ = -headingX;
                break;
            default:
                offsetX = headingX;
                offsetZ = headingZ;
        }
        int targetX = (int) Math.floor(client.player.getX() + offsetX * 2.0);
        int targetZ = (int) Math.floor(client.player.getZ() + offsetZ * 2.0);
        return client.world.getChunkManager().isChunkLoaded(targetX >> 4, targetZ >> 4);
    }

    private void release(MinecraftClient client) {
        if (client.options != null) {
            client.options.forwardKey.setPressed(false);
            client.options.backKey.setPressed(false);
            client.options.leftKey.setPressed(false);
            client.options.rightKey.setPressed(false);
            client.options.jumpKey.setPressed(false);
            client.options.sprintKey.setPressed(false);
        }
    }

    private boolean isMovementKey(MinecraftClient client, int keyCode) {
        GameOptions gameOptions = client.options;
        return matches(gameOptions.forwardKey, keyCode) || matches(gameOptions.backKey, keyCode) || matches(gameOptions.leftKey, keyCode) || matches(gameOptions.rightKey, keyCode) || matches(gameOptions.jumpKey, keyCode) || matches(gameOptions.sneakKey, keyCode);
    }

    private static boolean matches(KeyBinding keyBinding, int keyCode) {
        Key key = ((KeyMappingAccessor) keyBinding).sixsevenclient$getKey();
        return key.getCategory() == Type.field_1668 && key.getCode() == keyCode;
    }
}
