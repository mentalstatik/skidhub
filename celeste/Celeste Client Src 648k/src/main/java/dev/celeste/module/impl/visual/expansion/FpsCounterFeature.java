package dev.celeste.module.impl.visual.expansion;

import dev.celeste.hud.HudElementType;
import dev.celeste.hud.HudManager;
import dev.celeste.module.ModuleContext;
import dev.celeste.module.ModuleFeature;

/** Module switch for Celeste's real draggable FPS HUD widget. */
public final class FpsCounterFeature implements ModuleFeature {
    @Override
    public String name() {
        return "FPS Counter";
    }

    @Override
    public void onEnable(ModuleContext context) {
        set(true);
    }

    @Override
    public void onStartTick(ModuleContext context) {
        set(true);
    }

    @Override
    public void onDisable(ModuleContext context) {
        set(false);
    }

    static void set(boolean enabled) {
        HudManager.getInstance().state(HudElementType.FPS).setEnabled(enabled);
    }
}
