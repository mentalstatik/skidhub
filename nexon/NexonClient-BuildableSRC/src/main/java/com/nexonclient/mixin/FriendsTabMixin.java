package com.nexonclient.mixin;

import com.nexonclient.modules.misc.FriendsModule;
import com.nexonclient.social.Friends;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerListHud.class})
public class FriendsTabMixin {
   @Inject(
      method = {"collectPlayerEntries()Ljava/util/List;"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void nexon$friendsFirst(CallbackInfoReturnable<List<PlayerListEntry>> cir) {
      if (FriendsModule.tabFirstActive()) {
         List<PlayerListEntry> in = cir.getReturnValue();
         if (in != null && !in.isEmpty()) {
            List<PlayerListEntry> friends = new ArrayList<>();
            List<PlayerListEntry> rest = new ArrayList<>(in.size());

            for (PlayerListEntry e : in) {
               (Friends.isFriend(e.getProfile().name()) ? friends : rest).add(e);
            }

            if (!friends.isEmpty()) {
               friends.addAll(rest);
               cir.setReturnValue(friends);
            }
         }
      }
   }
}
