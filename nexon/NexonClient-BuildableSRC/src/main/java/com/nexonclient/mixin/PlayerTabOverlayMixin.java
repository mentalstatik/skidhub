package com.nexonclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.nexonclient.NexonClient;
import com.nexonclient.modules.misc.FakeRolesModule;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({PlayerListHud.class})
public class PlayerTabOverlayMixin {
   @ModifyReturnValue(
      method = {"getPlayerName(Lnet/minecraft/client/network/PlayerListEntry;)Lnet/minecraft/text/Text;"},
      at = {@At("RETURN")}
   )
   private Text nexon$modifyTab(Text original, PlayerListEntry entry) {
      if (NexonClient.moduleManager != null && original != null) {
         String name = original.getString();
         FakeRolesModule fakeRoles = (FakeRolesModule)NexonClient.moduleManager.find("Fake Roles").orElse(null);
         if (fakeRoles != null && fakeRoles.isActive() && fakeRoles.tabList.get()) {
            name = fakeRoles.decorate(name);
         }

         return (Text)(name.equals(original.getString()) ? original : Text.literal(name));
      } else {
         return original;
      }
   }
}
