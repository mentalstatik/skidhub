package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class Fullbright extends Module {

    public final NumberSetting gamma = this.addSetting(new NumberSetting("Gamma", "Brightness boost", 12.0, 1.0, 15.0, 1.0));

    public Fullbright() {
        super("FullBright", "Maximum brightness everywhere", Category.RENDER);
    }
}
