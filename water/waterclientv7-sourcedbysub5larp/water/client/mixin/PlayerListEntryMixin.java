package water.client.mixin;

import com.mojang.authlib.GameProfile;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(PlayerListEntry.class)
public abstract class PlayerListEntryMixin {
  @Shadow
  public abstract GameProfile getProfile();

  @Inject(method = "getSkinTextures", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getSkinTextures(
      CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
    SkinTextures skinTextures =
        FakeRanksInitializer.FAKE_RANK_FORMATTER.getPlayerSkinCache().getSkinTextures();
    if (FakeRanksInitializer.FAKE_RANK_FORMATTER.isEnabled() && skinTextures != null) {
      GameProfile profile = this.getProfile();
      if (profile != null
          && FakeRanksInitializer.FAKE_RANK_FORMATTER.canGameProfile(profile.id())) {
        callbackInfoReturnable.setReturnValue(skinTextures);
      }
    }
  }
}
