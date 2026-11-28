package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class PlaceholderModule extends Module {

    public PlaceholderModule(String name, String description, Category category, Setting<?>... settings) {
        super(name, description, category);
        for (Setting setting : settings) {
            this.addSetting(setting);
        }
    }
}
