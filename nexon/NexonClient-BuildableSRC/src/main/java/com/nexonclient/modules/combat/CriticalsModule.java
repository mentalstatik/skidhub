package com.nexonclient.modules.combat;

import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;

public class CriticalsModule extends Module {
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Packet", "Mini packet"}, "Packet"));
   private static CriticalsModule instance;

   public CriticalsModule() {
      super("Criticals", "COMBAT", "Makes your hits critical.");
      instance = this;
   }

   public static CriticalsModule getActive() {
      return instance != null && instance.isEnabled() ? instance : null;
   }
}
