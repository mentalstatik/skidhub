package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class PlayerEsp extends Module {

    public final ModeSetting style = this.addSetting(new ModeSetting("Style", "Highlight style", "Outline", "Box", "Outline", "Glow"));

    public final ColorSetting color = this.addSetting(new ColorSetting("Color", "Highlight color", -49508));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby players", false));

    public PlayerEsp() {
        super("PlayerESP", "Highlights players through walls", Category.RENDER);
    }
}
