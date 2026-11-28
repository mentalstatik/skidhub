package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class Spotify extends Module {

    public final ModeSetting source = this.addSetting(new ModeSetting("Source", "Auto uses the real Spotify session (Windows); Demo shows sample data", "Auto", "Auto", "Demo"));

    public final BoolSetting controls = this.addSetting(new BoolSetting("Controls", "Show prev / play / next buttons", true));

    public final BoolSetting volume = this.addSetting(new BoolSetting("Volume", "Show a slider for Spotify's app volume (Windows)", true));

    public final BoolSetting hideWhenIdle = this.addSetting(new BoolSetting("Hide When Idle", "Hide the card when nothing plays", true));

    public Spotify() {
        super("SpotifyHUD", "Now playing — skip and seek from the HUD", Category.CLIENT);
        this.setEnabled(true);
    }
}
