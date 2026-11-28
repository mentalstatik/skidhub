package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;

public class ArmorTrimHiderModule extends Module {
   public final BooleanSetting worn = this.addSetting(new BooleanSetting("On worn armor", true));
   public final BooleanSetting items = this.addSetting(new BooleanSetting("On items", true));
   private static ArmorTrimHiderModule instance;

   public ArmorTrimHiderModule() {
      super("Armor Trim Hider", "MISC", "Hides armor trims so armor looks plain.");
      instance = this;
   }

   public static ArmorTrimHiderModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }

   public boolean hideTrim() {
      return this.isEnabled() && this.worn.get();
   }

   public static boolean hideOnItems() {
      return instance != null && instance.isEnabled() && instance.items.get();
   }
}
