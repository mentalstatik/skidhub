package water.client.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.GuiHoldPoseAccess;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderState.class)
public abstract class PlayerEntityRenderStateSetGuiHoldPoseMixin implements GuiHoldPoseAccess {
  @Unique private float[] waterclient_guiHoldPose;

  @Override
  public void waterclient_setGuiHoldPose(float[] waterclient_guiHoldPose2) {
    this.waterclient_guiHoldPose = waterclient_guiHoldPose2;
  }

  @Override
  public float[] waterclient_getGuiHoldPose() {
    return this.waterclient_guiHoldPose;
  }
}
