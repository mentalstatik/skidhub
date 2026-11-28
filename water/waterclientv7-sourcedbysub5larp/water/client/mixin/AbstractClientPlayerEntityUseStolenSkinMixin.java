package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityUseStolenSkinMixin {
  @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$useStolenSkin(
      CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
    MinecraftClient instance = MinecraftClient.getInstance();
    SkinTextures skinTextures =
        FakeRanksInitializer.FAKE_RANK_FORMATTER.getPlayerSkinCache().getSkinTextures();
    if (FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig().enabled
        && FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig().skinStealEnabled
        && skinTextures != null) {
      if ((Object) this == instance.player) {
        callbackInfoReturnable.setReturnValue(skinTextures);
      }
    }
  }
}
