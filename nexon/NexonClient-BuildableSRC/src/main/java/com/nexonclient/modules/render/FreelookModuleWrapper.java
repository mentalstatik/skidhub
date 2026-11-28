package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class FreelookModuleWrapper extends Module {
   private static FreelookModuleWrapper instance;
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Camera", "Player"}, "Camera"));
   public final BooleanSetting togglePerspective = this.addSetting(new BooleanSetting("Toggle Perspective", true));
   public final BooleanSetting throughWalls = this.addSetting(new BooleanSetting("Through Walls", false));
   public final SliderSetting lookSpeed = this.addSetting(new SliderSetting("Look Speed", 0.1F, 3.0F, 1.0F));
   public final BooleanSetting arrows = this.addSetting(new BooleanSetting("Arrow Keys", true));
   public final SliderSetting arrowSpeed = this.addSetting(new SliderSetting("Arrow Speed", 0.0F, 10.0F, 4.0F));

   public FreelookModuleWrapper() {
      super("Freelook", "RENDER", "Look around freely while you keep facing and moving the way you were.");
      instance = this;
   }

   @Override
   public void setEnabled(boolean enabled) {
      super.setEnabled(enabled);
      this.syncSettings();
      FreelookModule.setEnabled(enabled);
   }

   public void syncSettings() {
      FreelookModule.mode = this.mode.get();
      FreelookModule.togglePerspective = this.togglePerspective.get();
      FreelookModule.throughWalls = this.throughWalls.get();
      FreelookModule.lookSpeed = this.lookSpeed.getFloat();
      FreelookModule.arrows = this.arrows.get();
      FreelookModule.arrowSpeed = this.arrowSpeed.getFloat();
   }

   @Override
   protected void onEnable() {
      this.syncSettings();
   }

   public static FreelookModuleWrapper getInstance() {
      return instance;
   }
}
