package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;

public class FakeRolesModule extends Module {
   public final ModeSetting role = this.addSetting(new ModeSetting("Role", new String[]{"None", "SR.MOD", "MEDIA", "SR.ADMIN"}, "None"));
   public final BooleanSetting nametag = this.addSetting(new BooleanSetting("Nametag", true));
   public final BooleanSetting tabList = this.addSetting(new BooleanSetting("Tab List", true));
   public final BooleanSetting chat = this.addSetting(new BooleanSetting("Chat", true));

   public FakeRolesModule() {
      super("Fake Roles", "MISC", "Adds a fake role tag to your name.");
   }

   public boolean isActive() {
      return this.isEnabled() && !this.role.is("None");
   }

   public int roleColor() {
      String var1 = this.role.get();

      return switch (var1) {
         case "SR.MOD" -> 16733525;
         case "MEDIA" -> 5636095;
         case "SR.ADMIN" -> 16733525;
         default -> 16777215;
      };
   }

   public String decorate(String name) {
      return this.isActive() && name != null ? "[" + this.role.get() + "] " + name : name;
   }
}
