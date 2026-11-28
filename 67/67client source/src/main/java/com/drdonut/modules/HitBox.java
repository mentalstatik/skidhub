package com.drdonut.modules;

import com.drdonut.module.Category;
import com.drdonut.module.Module;

public class HitBox extends Module {

    public final NumberSetting expand = this.addSetting(new NumberSetting("Expand", "Disabled vs prediction anticheats — kept for config compatibility", 0.5, 0.0, 2.0, 0.05));

    public final BoolSetting enableRender = this.addSetting(new BoolSetting("Enable Render", "", true));

    public HitBox() {
        super("HitBox", "Hitbox expander (neutered: undetectable = does not widen server hitboxes)", Category.COMBAT);
    }

    public float getHitboxExpansion() {
        return this.isEnabled() ? this.expand.getFloat() : 0.0F;
    }

    public boolean shouldRender() {
        return this.isEnabled() && this.enableRender.get();
    }
}
