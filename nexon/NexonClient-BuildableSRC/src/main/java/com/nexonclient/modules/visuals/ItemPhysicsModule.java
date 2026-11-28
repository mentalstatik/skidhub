package com.nexonclient.modules.visuals;

import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;

public class ItemPhysicsModule extends Module {
   private static ItemPhysicsModule instance;
   public final SliderSetting spin = this.addSetting(new SliderSetting("Tumble speed", 0.0F, 3.0F, 1.0F, 0.1F));

   public ItemPhysicsModule() {
      super("Item Physics", "VISUALS", "Dropped items lie flat on the ground, tumble as they fall and rock in water.");
      instance = this;
   }

   public static boolean active() {
      ItemPhysicsModule m = instance;
      return m != null && m.isEnabled();
   }

   public static float spinSpeed() {
      ItemPhysicsModule m = instance;
      return m == null ? 0.25F : 0.25F * m.spin.getFloat();
   }
}
