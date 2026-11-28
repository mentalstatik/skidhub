package water.client.mixin;

import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(PlayerListHud.class)
public abstract class PlayerListHudGetPlayerNameMixin {
  @Inject(method = "getPlayerName", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getPlayerName(
      PlayerListEntry playerListEntry, CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (FakeRanksInitializer.FAKE_RANK_FORMATTER.isEnabled()) {
      if (FakeRanksInitializer.FAKE_RANK_FORMATTER.canGameProfile(
          playerListEntry.getProfile().id())) {
        callbackInfoReturnable.setReturnValue(
            FakeRanksInitializer.FAKE_RANK_FORMATTER.getSessionForPrimaryString());
      }
    }
  }
}
