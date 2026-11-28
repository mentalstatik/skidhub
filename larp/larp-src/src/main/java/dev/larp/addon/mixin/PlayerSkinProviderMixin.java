package dev.larp.addon.mixin;

import com.mojang.authlib.GameProfile;
import dev.larp.addon.hook.MixinHooks;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;
import net.minecraft.client.texture.PlayerSkinProvider;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerSkinProvider.class})
public class PlayerSkinProviderMixin {
   public PlayerSkinProviderMixin() {
   }

   @Inject(
      method = {"supplySkinTextures"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void r(GameProfile var1, boolean var2, CallbackInfoReturnable<Supplier<SkinTextures>> var3) {
      MixinHooks.r(var1, var2, var3);
   }

   @Inject(
      method = {"fetchSkinTextures(Lcom/mojang/authlib/GameProfile;)Ljava/util/concurrent/CompletableFuture;"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void s(GameProfile var1, CallbackInfoReturnable<CompletableFuture<Optional<SkinTextures>>> var2) {
      MixinHooks.s(var1, var2);
   }
}
