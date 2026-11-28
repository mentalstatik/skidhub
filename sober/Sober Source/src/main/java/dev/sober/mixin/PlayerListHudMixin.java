package dev.sober.mixin;

import dev.sober.modules.NameTags;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerListHud.class)
public abstract class PlayerListHudMixin {
   @Inject(method = "getPlayerName", at = @At("RETURN"), cancellable = true)
   private void sober$fakeRole(PlayerListEntry entry, CallbackInfoReturnable<Text> cir) {
      if (NameTags.isOwn(entry)) {
         cir.setReturnValue(NameTags.decorateText((Text)cir.getReturnValue()));
      }
   }
}
