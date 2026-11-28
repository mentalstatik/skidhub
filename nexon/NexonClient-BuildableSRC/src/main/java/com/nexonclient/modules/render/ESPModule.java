package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class ESPModule extends Module {
   public final SliderSetting range = this.addSetting(new SliderSetting("Range", 1.0F, 100.0F, 50.0F));
   public final BooleanSetting throughWalls = this.addSetting(new BooleanSetting("Through walls", true));
   public final BooleanSetting healthBar = this.addSetting(new BooleanSetting("Health bar", false));
   public final BooleanSetting name = this.addSetting(new BooleanSetting("Name", true));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -10300533));
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   public final ModeSetting style = this.addSetting(new ModeSetting("Style", new String[]{"Wrap", "Box", "Wrap + Box"}, "Wrap"));
   public final BooleanSetting boxWhenFar = this.addSetting(new BooleanSetting("Box when far away", true));
   public static final double FAR = 24.0;
   private static ESPModule instance;

   public ESPModule() {
      super("ESP", "RENDER", "Highlights entities.");
      this.boxWhenFar.visibleWhen(() -> this.style.is("Wrap"));
      instance = this;
   }

   public static ESPModule getInstance() {
      return instance;
   }

   public static ESPModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public float getRange() {
      return this.range.getFloat();
   }

   public boolean getThroughWalls() {
      return this.throughWalls.get();
   }

   public boolean getHealthBar() {
      return this.healthBar.get();
   }

   public boolean getNameEnabled() {
      return this.name.get();
   }

   public int getColor() {
      return this.color.get();
   }
}
