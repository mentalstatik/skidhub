package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.*;
import net.minecraft.block.Blocks;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;

public final class CrystalOptimizer extends Module {
    private final Setting<Float> range = new Setting<>("Range", 5.0f, 1.0f, 6.0f);
    private final Setting<Boolean> autoSwitch = new Setting<>("Auto Switch", true);
    private final Setting<Boolean> swingHand = new Setting<>("Swing Hand", true);
    private final Setting<Boolean> clickSimulation = new Setting<>("Click Simulation", true);

    public CrystalOptimizer() {
        super("Crystal Optimizer", Category.COMBAT);
        addSetting(range);
        addSetting(autoSwitch);
        addSetting(swingHand);
        addSetting(clickSimulation);
    }

    @Override
    public void onTick() {
        if (mc.player == null || mc.world == null) return;
        if (mc.currentScreen != null) return;

        PlayerEntity target = WorldUtils.findNearestPlayer((PlayerEntity) mc.player, range.getValue(), true, true);
        if (target == null) return;

        if (mc.player.getMainHandStack().getItem() != Items.END_CRYSTAL) {
            if (autoSwitch.getValue()) {
                int slot = -1;
                for (int i=0;i<9;i++) if (mc.player.getInventory().getStack(i).isOf(Items.END_CRYSTAL)) { slot=i; break; }
                if (slot == -1) return;
                PvpInputManager.tapHotbarSlot("crystal-optimizer", slot);
            } else {
                return;
            }
        }

        HitResult hitResult = mc.crosshairTarget;
        if (hitResult instanceof BlockHitResult && hitResult.getType() == HitResult.Type.BLOCK) {
            BlockHitResult hit = (BlockHitResult) hitResult;
            if ((BlockUtils.isBlockAt(hit.getBlockPos(), Blocks.OBSIDIAN) || BlockUtils.isBlockAt(hit.getBlockPos(), Blocks.BEDROCK)) && CrystalUtils.isPlaceable(hit.getBlockPos())) {
                PvpInputManager.tapMouse("crystal-optimizer", PvpInputManager.MouseButton.USE);
            }
        }
    }
}
