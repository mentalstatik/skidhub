package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class MobEsp extends Module {

    public final ColorSetting hostile = this.addSetting(new ColorSetting("Hostile", "Hostile color", -45715));

    public final ColorSetting passive = this.addSetting(new ColorSetting("Passive", "Passive color", -12654960));

    public final BoolSetting passiveToo = this.addSetting(new BoolSetting("Passive Too", "Include passive mobs", false));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Thin lines from the crosshair to nearby mobs", false));

    public MobEsp() {
        super("MobESP", "Highlights hostile mobs", Category.RENDER);
    }
}
