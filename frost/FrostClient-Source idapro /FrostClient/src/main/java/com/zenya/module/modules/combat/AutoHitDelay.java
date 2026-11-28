package com.zenya.module.modules.combat;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.Setting;
import com.zenya.utils.WorldUtils;
import net.minecraft.util.hit.HitResult;

/** Prevents vanilla attack cooldown from being consumed by misses. */
public final class AutoHitDelay extends Module {
    private final Setting<Boolean> onlyWeapon = new Setting<>("Only Weapon", true);
    private final Setting<Boolean> air = new Setting<>("Air", true);
    private final Setting<Boolean> blocks = new Setting<>("Blocks", false);

    public AutoHitDelay() {
        super("Auto Hit Delay", Category.COMBAT);
        setDescription("Prevents missed attacks from consuming your weapon hit delay");
        addSetting(onlyWeapon); addSetting(air); addSetting(blocks);
    }

    public boolean shouldCancel(HitResult result) {
        if (!isEnabled() || mc.player == null || result == null) return false;
        if (onlyWeapon.getValue() && !WorldUtils.isWeapon(mc.player.getMainHandStack())) return false;
        return result.getType() == HitResult.Type.MISS && air.getValue()
                || result.getType() == HitResult.Type.BLOCK && blocks.getValue();
    }
}
