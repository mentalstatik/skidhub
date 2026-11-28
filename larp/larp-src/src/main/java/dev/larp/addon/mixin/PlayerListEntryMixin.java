package dev.larp.addon.mixin;

import dev.larp.addon.hook.MixinHooks;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerListEntry.class})
public class PlayerListEntryMixin {
   public PlayerListEntryMixin() {
   }

   @Inject(
      method = {"getSkinTextures"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void o(CallbackInfoReturnable<SkinTextures> var1) {
      MixinHooks.o((PlayerListEntry)(Object)this, var1);
   }

   @Inject(
      method = {"getDisplayName"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void p(CallbackInfoReturnable<Text> var1) {
      MixinHooks.p((PlayerListEntry)(Object)this, var1);
   }
}
