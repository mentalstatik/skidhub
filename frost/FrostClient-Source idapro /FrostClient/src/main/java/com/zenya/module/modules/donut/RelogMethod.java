package com.zenya.module.modules.donut;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.module.modules.common.ClientModuleTools;
import com.zenya.setting.Setting;

/** Disconnects once when the player digs down to the configured Donut relog level. */
public final class RelogMethod extends Module {
    private final Setting<Integer> disconnectAt = new Setting<>("Disconnect At Y", -8, -16, 0);
    private boolean armed;

    public RelogMethod() {
        super("Relog Method", Category.DONUT);
        setDescription("Disconnects when you reach the selected Y level while digging down");
        addSetting(disconnectAt);
    }

    @Override public void onEnable() { armed = true; }
    @Override public void onWorldChange() { armed = true; }

    @Override
    public void onTick() {
        if (!armed || mc.player == null || mc.world == null) return;
        if (mc.player.getY() > disconnectAt.getValue()) return;
        armed = false;
        ClientModuleTools.disconnect("Relog Method reached Y " + disconnectAt.getValue());
        setEnabled(false);
    }
}
