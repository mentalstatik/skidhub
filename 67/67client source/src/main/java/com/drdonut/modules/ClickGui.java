package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;
import java.nio.charset.StandardCharsets;

public class ClickGui extends Module {

    public final BoolSetting blur = this.addSetting(new BoolSetting("Blur", "Gaussian-blur the world behind the GUI", true));

    public final NumberSetting blurStrength = this.addSetting(new NumberSetting("Blur Strength", "How strong the background blur is", 6.0, 1.0, 10.0, 1.0));

    public final ModeSetting font = this.addSetting(new ModeSetting("Font", "GUI font (Xuong TTF or vanilla-style)", "Xuong", "Xuong", "Vanilla"));

    public ClickGui() {
        super("ClickGUI", "The 67Client menu. In menus, Shift opens it too.", Category.CLIENT);
        this.getKeybind().set(344);
    }
}
