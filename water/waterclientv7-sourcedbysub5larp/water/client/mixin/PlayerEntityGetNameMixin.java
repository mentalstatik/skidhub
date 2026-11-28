package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(PlayerEntity.class)
public abstract class PlayerEntityGetNameMixin {
  @Inject(method = "getName", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getName(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (this.isLocalPlayer()) {
      callbackInfoReturnable.setReturnValue(FakeRanksInitializer.FAKE_RANK_FORMATTER.copy());
    }
  }

  @Inject(method = "getDisplayName", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getDisplayName(CallbackInfoReturnable<Text> callbackInfoReturnable) {
    if (this.isLocalPlayer()) {
      callbackInfoReturnable.setReturnValue(FakeRanksInitializer.FAKE_RANK_FORMATTER.copy());
    }
  }

  @Inject(method = "getStringifiedName", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getStringifiedName(CallbackInfoReturnable<String> callbackInfoReturnable) {
    if (this.isLocalPlayer()) {
      callbackInfoReturnable.setReturnValue(
          FakeRanksInitializer.FAKE_RANK_FORMATTER.getSessionForCustomName());
    }
  }

  @Inject(method = "getNameForScoreboard", at = @At("HEAD"), cancellable = true, require = 0)
  private void fakeranks$getNameForScoreboard(
      CallbackInfoReturnable<String> callbackInfoReturnable) {
    if (this.isLocalPlayer()) {
      callbackInfoReturnable.setReturnValue(
          FakeRanksInitializer.FAKE_RANK_FORMATTER.getSessionForCustomName());
    }
  }

  private boolean isLocalPlayer() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return (FakeRanksInitializer.FAKE_RANK_FORMATTER.isEnabled() && instance.player != null)
        && (Object) this == instance.player;
  }
}
