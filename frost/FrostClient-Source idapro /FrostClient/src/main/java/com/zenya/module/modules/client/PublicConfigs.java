package com.zenya.module.modules.client;

import com.zenya.module.Category;
import com.zenya.module.Module;
import com.zenya.setting.ActionSetting;

public final class PublicConfigs extends Module {
    public PublicConfigs() {
        super("Public Configs", Category.CLIENT);
        setDescription("Browse, share, like and import community configs stored online.");
        addSetting(new ActionSetting("Browse", "Open Public Configs", this::open));
    }
    private void open() { mc.setScreen(new com.zenya.gui.PublicConfigsScreen()); }
    @Override public void onBindPressed() { open(); }
    @Override public void onEnable() {
        mc.execute(() -> { setEnabled(false); open(); });
    }
}
