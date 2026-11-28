package com.nexonclient.modules.combat;

import com.nexonclient.modules.Module;

public class AntiTrapModuleWrapper extends Module {
   private static AntiTrapModuleWrapper instance;

   public AntiTrapModuleWrapper() {
      super("Anti trap", "COMBAT", "Prevents trap damage from certain sources.");
      instance = this;
   }

   @Override
   public void setEnabled(boolean enabled) {
      super.setEnabled(enabled);
      AntiTrapModule.setEnabled(enabled);
   }

   public static AntiTrapModuleWrapper getInstance() {
      return instance;
   }
}
