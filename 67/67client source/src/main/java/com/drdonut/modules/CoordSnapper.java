package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import com.drdonut.module.Category;
import com.drdonut.module.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

public class CoordSnapper extends Module {

    public final ModeSetting format = this.addSetting(new ModeSetting("Format", "Clipboard format.", "X Y Z", "X Y Z", "JSON", "Command"));

    public final ModeSetting target = this.addSetting(new ModeSetting("Target", "Which coordinates to copy.", "Looked-at Block", "Looked-at Block", "Player"));

    public final KeybindSetting copyKey = this.addSetting(new KeybindSetting("Copy Key", "Press to copy the coordinates.", -1));

    public final BoolSetting notify = this.addSetting(new BoolSetting("Notify", "Show a confirmation when copied.", true));

    private String lastCopied = "";

    public CoordSnapper() {
        super("CoordSnapper", "Copies looked-at coordinates with one key.", Category.MISC);
    }

    public String lastCopied() {
        return this.lastCopied;
    }

    @Override
    public boolean onKeyPress(int x) {
        if (!this.copyKey.matches(x)) {
            return false;
        }
        this.snap();
        return true;
    }

    private void snap() {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player != null) {
            BlockPos pos = this.resolvePos(client);
            if (pos == null) {
                if (this.notify.get()) {
                    SixSevenClient.notifications().pushInfo("CoordSnapper · no block in view");
                }
            } else {
                String text = switch((String) this.format.get()) {
                    case "JSON" ->
                        "{\"x\": " + pos.getX() + ", \"y\": " + pos.getY() + ", \"z\": " + pos.getZ() + "}";
                    case "Command" ->
                        "/tp " + pos.getX() + " " + pos.getY() + " " + pos.getZ();
                    default ->
                        pos.getX() + " " + pos.getY() + " " + pos.getZ();
                };
                client.keyboard.setClipboard(text);
                this.lastCopied = text;
                if (this.notify.get()) {
                    SixSevenClient.notifications().pushInfo("Copied · " + text);
                }
            }
        }
    }

    private BlockPos resolvePos(MinecraftClient client) {
        if (this.target.is("Player")) {
            return client.player.getBlockPos();
        }
        HitResult hitResult = client.crosshairTarget;
        return hitResult instanceof BlockHitResult blockHitResult && hitResult.getType() == Type.field_1332 ? blockHitResult.getBlockPos() : null;
    }
}
