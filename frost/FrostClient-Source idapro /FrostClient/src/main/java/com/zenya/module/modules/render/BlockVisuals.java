package com.zenya.module.modules.render;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.RenderUtils;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.item.Items;

import java.awt.Color;

public final class BlockVisuals extends Module {
    private final Setting<Integer> alpha = new Setting<>("Alpha", 105, 20, 220);
    private BlockPos breakingPos;
    private long startedAt;
    private float visualProgress;

    public BlockVisuals() {
        super("Break Animations", Category.VISUAL);
        setDescription("Fills a breaking block upward from red to orange to green.");
        addSetting(alpha);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null || !mc.options.attackKey.isPressed()
                || mc.player.getMainHandStack().isOf(Items.END_CRYSTAL)
                || mc.player.getOffHandStack().isOf(Items.END_CRYSTAL)
                || !(mc.crosshairTarget instanceof BlockHitResult hit)
                || hit.getType() != HitResult.Type.BLOCK) {
            visualProgress *= 0.72f;
            if (visualProgress < 0.01f) breakingPos = null;
            return;
        }
        BlockPos current = hit.getBlockPos().toImmutable();
        if (!current.equals(breakingPos)) {
            breakingPos = current;
            startedAt = System.nanoTime();
        }
        float target = Math.min(1f, (System.nanoTime() - startedAt) / 1_100_000_000f);
        visualProgress += (target - visualProgress) * 0.28f;
    }

    @Override
    public void onRender(MatrixStack matrices, float tickDelta) {
        if (breakingPos == null || visualProgress <= 0.01f) return;
        Camera camera = RenderUtils.getCamera();
        if (camera == null) return;
        Vec3d cam = RenderUtils.getCameraPos(camera);
        float raw = Math.max(0f, Math.min(1f, visualProgress));
        float p = raw * raw * (3f - 2f * raw);
        int red = p < 0.5f ? 255 : Math.round(255f * (1f - (p - 0.5f) * 2f));
        int green = p < 0.5f ? Math.round(165f * p * 2f) : Math.round(165f + 90f * (p - 0.5f) * 2f);
        Color color = new Color(red, green, 45, Math.round(alpha.getValue() * (.78f + .22f * p)));
        double inset = 0.035;
        double x = breakingPos.getX() - cam.x;
        double y = breakingPos.getY() - cam.y;
        double z = breakingPos.getZ() - cam.z;
        RenderUtils.WorldBatch batch = RenderUtils.beginWorldBatch(matrices);
        double fillHeight = Math.max(0.05, p * (1.0 - inset * 2.0));
        batch.renderFilledBox(x + inset, y + inset, z + inset,
                x + 1 - inset, y + inset + fillHeight, z + 1 - inset, color);
        Color cap = new Color(Math.min(255, red + 38), Math.min(255, green + 38), 95,
                Math.min(255, alpha.getValue() + 55));
        double capY = y + inset + fillHeight;
        batch.renderFilledBox(x + inset, capY - .018, z + inset,
                x + 1 - inset, capY + .012, z + 1 - inset, cap);
        batch.flush();
    }
}
