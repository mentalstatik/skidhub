package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.FakeRanksInitializer;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererDecorateOwnRenderStateMixin {
  @Inject(method = "updateRenderState", at = @At("TAIL"), require = 0)
  private void fakeranks$decorateOwnRenderState(
      PlayerLikeEntity playerLikeEntity,
      PlayerEntityRenderState playerEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (playerLikeEntity instanceof AbstractClientPlayerEntity
        && playerLikeEntity == instance.player) {
      if (FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig().enabled) {
        if (FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig().nametagEnabled) {
          playerEntityRenderState.playerName = null;
          playerEntityRenderState.displayName =
              FakeRanksInitializer.FAKE_RANK_FORMATTER.getSessionForPrimaryString();
        }
        SkinTextures skinTextures =
            FakeRanksInitializer.FAKE_RANK_FORMATTER.getPlayerSkinCache().getSkinTextures();
        if (FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig().skinStealEnabled
            && skinTextures != null) {
          playerEntityRenderState.skinTextures = skinTextures;
        }
      }
    }
  }
}
