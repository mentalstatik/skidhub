package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class BlockOutline extends Module {

    public final ColorSetting color = this.addSetting(new ColorSetting("Color", "Outline color", -49508));

    public final BoolSetting rainbow = this.addSetting(new BoolSetting("Rainbow", "Cycle the outline through the rainbow", false));

    public final NumberSetting glow = this.addSetting(new NumberSetting("Glow", "Outer glow intensity", 60.0, 0.0, 100.0, 5.0, "%"));

    public final NumberSetting thickness = this.addSetting(new NumberSetting("Thickness", "Core line width", 2.5, 1.0, 6.0, 0.5, "px"));

    public final NumberSetting fill = this.addSetting(new NumberSetting("Fill", "Transparent fill inside the block", 12.0, 0.0, 60.0, 2.0, "%"));

    public final ModeSetting animation = this.addSetting(new ModeSetting("Animation", "Outline animation style", "Pulse", "Pulse", "Gradient Flow", "Static"));

    public BlockOutline() {
        super("CustomBlockOutline", "Glowing animated outline on the targeted block", Category.VISUALS);
        this.setEnabled(true);
    }
}
