package com.nexonclient.modules.combat;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;

public class AntiKnockbackModule extends Module {
   public final BooleanSetting horizontal = this.addSetting(new BooleanSetting("Horizontal", true));
   public final BooleanSetting vertical = this.addSetting(new BooleanSetting("Vertical", true));
   private static AntiKnockbackModule instance;

   public AntiKnockbackModule() {
      super("Anti Knockback", "COMBAT", "Prevents knockback.");
      instance = this;
   }

   public static AntiKnockbackModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
