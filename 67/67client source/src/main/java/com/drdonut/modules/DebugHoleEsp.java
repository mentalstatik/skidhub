package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class DebugHoleEsp extends Module {

    public final ModeSetting depth = this.addSetting(new ModeSetting("Depth", "Hole depth check", "2", "2", "3", "Any"));

    public final ColorSetting safeColor = this.addSetting(new ColorSetting("Safe", "Safe hole color", -12654960));

    public final ColorSetting unsafeColor = this.addSetting(new ColorSetting("Unsafe", "Unsafe hole color", -45715));

    public final NumberSetting fillAlpha = this.addSetting(new NumberSetting("Fill Alpha", "Zerio floor and wall opacity", 70.0, 0.0, 255.0, 1.0));

    public final BoolSetting tracers = this.addSetting(new BoolSetting("Tracers", "Zerio screen-space tracers to nearby holes", false));

    public DebugHoleEsp() {
        super("DebugHoleESP", "Marks safe crystal-pvp holes", Category.RENDER);
    }

    @Override
    public void onTick() {
        HoleEspScanner.scan(this);
    }

    @Override
    protected void onDisable() {
        HoleEspScanner.clear();
    }
}
