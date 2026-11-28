package com.nexonclient.modules.render;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class FreecamModuleWrapper extends Module {
   private static FreecamModuleWrapper instance;
   public final SliderSetting speed = this.addSetting(new SliderSetting("Speed", 0.05F, 50.0F, 1.0F, 0.05F));
   public final SliderSetting verticalMultiplier = this.addSetting(new SliderSetting("Vertical Multiplier", 0.2F, 5.0F, 1.0F));
   public final BooleanSetting smoothing = this.addSetting(new BooleanSetting("Smoothing", true));
   public final BooleanSetting showPlayerModel = this.addSetting(new BooleanSetting("Show Player Model", true));
   public final BooleanSetting showHands = this.addSetting(new BooleanSetting("Show Hands", true));
   public final SliderSetting lookSensitivity = this.addSetting(new SliderSetting("Look Sensitivity", 0.1F, 2.0F, 1.0F));

   public FreecamModuleWrapper() {
      super(
         "Freecam",
         "RENDER",
         "Fly the camera around while your character stays put. Left-click still mines and hits with your character. Scroll to change speed."
      );
      instance = this;
   }

   @Override
   public void setEnabled(boolean enabled) {
      super.setEnabled(enabled);
      this.syncSettings();
      FreecamModule.setEnabled(enabled);
   }

   public void syncSettings() {
      FreecamModule.speed = this.speed.getFloat();
      FreecamModule.verticalMultiplier = this.verticalMultiplier.getFloat();
      FreecamModule.smoothing = this.smoothing.get();
      FreecamModule.showPlayerModel = this.showPlayerModel.get();
      FreecamModule.showHands = this.showHands.get();
      FreecamModule.lookSensitivity = this.lookSensitivity.getFloat();
   }

   @Override
   protected void onEnable() {
      this.syncSettings();
   }

   public static FreecamModuleWrapper getInstance() {
      return instance;
   }
}
