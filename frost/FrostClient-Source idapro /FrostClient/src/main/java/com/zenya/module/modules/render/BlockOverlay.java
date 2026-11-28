package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ModeSetting;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;

import java.awt.Color;

public final class BlockOverlay extends Module {
    private final ModeSetting mode = new ModeSetting("Mode", "Frost",
            new String[]{"Style"}, "Snow", "Frost", "Blue Light");
    private final Setting<Integer> alpha = new Setting<>("Alpha", 72, 10, 180);

    private BlockPos lastPos;
    private float visibility;
    private long lastFrame;
    private Vec3d position;

    @Override
    public void onWorldChange() { lastPos = null; position = null; visibility = 0f; lastFrame = 0L; }

    @Override
    public void onEnable() { onWorldChange(); }


    public BlockOverlay() {
        super("Block Overlay", Category.VISUAL);
        setDescription("Animates a Snow, Frost, or Blue Light highlight over the block you target.");
        addSetting(mode);
        addSetting(alpha);
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (mc.world == null || mc.player == null) return;
        long now = System.nanoTime();
        float dt = lastFrame == 0L ? 1f / 60f : Math.min(0.1f, (now - lastFrame) / 1_000_000_000f);
        lastFrame = now;
        float response = 1f - (float) Math.exp(-18f * dt);
        BlockPos target = null;
        if (mc.crosshairTarget instanceof BlockHitResult hit && hit.getType() == HitResult.Type.BLOCK)
            target = hit.getBlockPos().toImmutable();
        visibility += ((target == null ? 0f : 1f) - visibility) * response;
        if (target != null) lastPos = target;
        if (lastPos == null || visibility < 0.01f) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        Vec3d destination = Vec3d.of(lastPos);
        if (position == null || position.squaredDistanceTo(destination) > 16) position = destination;
        else position = position.lerp(destination, response);
        Color base = mode.is("Snow") ? new Color(235, 249, 255)
                : mode.is("Blue Light") ? new Color(65, 165, 255) : new Color(com.zenya.module.modules.client.Themes.animatedAccent(0), true);
        float wave = 0.88f + 0.12f * (float) Math.sin((now % 4_000_000_000L) / 4_000_000_000.0 * Math.PI * 2);
        int fillAlpha = Math.round(alpha.getValue() * visibility * wave);
        double inset = 0.018 + (1f - visibility) * 0.08;
        double x = position.x - cam.x;
        double y = position.y - cam.y;
        double z = position.z - cam.z;
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        batch.renderFilledBox(x + inset, y + inset, z + inset,
                x + 1 - inset, y + 1 - inset, z + 1 - inset,
                new Color(base.getRed(), base.getGreen(), base.getBlue(), Math.max(0, Math.min(255, fillAlpha))));
        batch.flush();
    }
}
