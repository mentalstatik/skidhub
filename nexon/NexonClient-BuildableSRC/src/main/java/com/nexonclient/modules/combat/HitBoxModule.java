package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class HitBoxModule extends Module {
   public final SliderSetting expand = this.addSetting(new SliderSetting("Expand", 0.0F, 2.0F, 0.5F, 0.05F));
   public final BooleanSetting enableRender = this.addSetting(new BooleanSetting("Enable Render", true));
   private static HitBoxModule instance;

   public HitBoxModule() {
      super("Hit Box", "COMBAT", "Expands hitbox size of entities.");
      instance = this;
   }

   public static HitBoxModule getInstance() {
      return instance;
   }

   public float getHitboxExpansion() {
      return this.isEnabled() ? this.expand.getFloat() : 0.0F;
   }

   public boolean shouldRender() {
      return this.isEnabled() && this.enableRender.get();
   }
}
