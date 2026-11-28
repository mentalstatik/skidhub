package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class HudRenderer extends Module {

    public final BoolSetting showHiddenInEditor = this.addSetting(new BoolSetting("Show Hidden In Editor", "Preview disabled HUD elements while editing in chat", true));

    public final BoolSetting watermark = this.addSetting(new BoolSetting("Watermark", "The 67 badge", true));

    public final BoolSetting arrayList = this.addSetting(new BoolSetting("ArrayList", "Enabled modules list", true));

    public final BoolSetting fps = this.addSetting(new BoolSetting("FPS", "Framerate readout", true));

    public final BoolSetting ping = this.addSetting(new BoolSetting("Ping", "Latency readout", false));

    public final BoolSetting coordinates = this.addSetting(new BoolSetting("Coordinates", "Block position readout", true));

    public final BoolSetting direction = this.addSetting(new BoolSetting("Direction", "Facing readout", true));

    public final BoolSetting tps = this.addSetting(new BoolSetting("TPS", "Server tick rate estimate", false));

    public final BoolSetting cps = this.addSetting(new BoolSetting("CPS", "Clicks per second", false));

    public final BoolSetting armor = this.addSetting(new BoolSetting("Armor", "Equipped armor + durability", false));

    public final BoolSetting potions = this.addSetting(new BoolSetting("Potions", "Active effects with timers", false));

    public final BoolSetting keystrokes = this.addSetting(new BoolSetting("Keystrokes", "WASD + mouse + space display", false));

    public final BoolSetting radar = this.addSetting(new BoolSetting("Radar", "Circular player radar", true));

    public final BoolSetting themeSync = this.addSetting(new BoolSetting("List Theme Sync", "ArrayList follows the theme color", true));

    public final ColorSetting listColor = this.addSetting(new ColorSetting("List Color", "ArrayList color when Theme Sync is off", -49508));

    public final NumberSetting radarRange = this.addSetting(new NumberSetting("Radar Range", "Scan radius in blocks", 48.0, 16.0, 128.0, 4.0, "m"));

    public final BoolSetting radarHeads = this.addSetting(new BoolSetting("Radar Heads", "Skin faces instead of dots", true));

    public final BoolSetting notifications = this.addSetting(new BoolSetting("Notifications", "Themed toasts when modules toggle & the weather changes", true));

    public final NumberSetting notifyDuration = this.addSetting(new NumberSetting("Notify Duration", "How long a toast lingers before fading out", 2.5, 1.0, 6.0, 0.5, "s"));

    public HudRenderer() {
        super("HUD", "All HUD elements — move & resize via chat (T)", Category.CLIENT);
        this.setEnabled(true);
        this.notifyDuration.visibleWhen(this.notifications::get);
    }
}
