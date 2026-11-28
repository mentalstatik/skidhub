package water.client.mixin;

import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import net.minecraft.entity.PlayerLikeEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.GuiHoldPoseAccess;
import water.client.internal.GuiPlayerPose;
import water.client.legacy.module.NameTagsModule;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererHidePlayerPlatesMixin {
  @Inject(method = "updateRenderState", at = @At("TAIL"), require = 0)
  private void waterclient_hidePlayerPlates(
      PlayerLikeEntity playerLikeEntity,
      PlayerEntityRenderState playerEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (NameTagsModule.canX(playerLikeEntity)) {
      playerEntityRenderState.displayName = null;
      playerEntityRenderState.playerName = null;
    }
  }

  @Inject(method = "updateRenderState", at = @At("TAIL"), require = 0)
  private void waterclient_captureGuiHoldPose(
      PlayerLikeEntity playerLikeEntity,
      PlayerEntityRenderState playerEntityRenderState,
      float floatValue,
      CallbackInfo callbackInfo) {
    if (playerEntityRenderState instanceof GuiHoldPoseAccess guiHoldPoseAccess) {
      guiHoldPoseAccess.waterclient_setGuiHoldPose(GuiPlayerPose.getName(playerLikeEntity));
    }
  }
}
