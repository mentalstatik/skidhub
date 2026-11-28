package water.client.mixin;

import net.minecraft.client.model.ModelPart;
import net.minecraft.client.render.entity.model.BipedEntityModel;
import net.minecraft.client.render.entity.state.BipedEntityRenderState;
import net.minecraft.util.math.MathHelper;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.GuiHoldPoseAccess;

@org.spongepowered.asm.mixin.Mixin(BipedEntityModel.class)
public abstract class BipedEntityModelApplyGuiHoldPoseMixin {
  @Shadow @Final public ModelPart rightArm;
  @Shadow @Final public ModelPart leftArm;

  @Inject(method = "setAngles", at = @At("TAIL"), require = 0)
  private void waterclient_applyGuiHoldPose(
      BipedEntityRenderState bipedEntityRenderState, CallbackInfo callbackInfo) {
    if (bipedEntityRenderState instanceof GuiHoldPoseAccess guiHoldPoseAccess) {
      float[] floatValues = guiHoldPoseAccess.waterclient_getGuiHoldPose();
      if (floatValues != null && floatValues.length >= 5) {
        float delta = floatValues[0];
        if (!(delta <= 0.0F)) {
          this.rightArm.pitch = MathHelper.lerp(delta, this.rightArm.pitch, floatValues[1]);
          this.rightArm.yaw = MathHelper.lerp(delta, this.rightArm.yaw, floatValues[2]);
          this.rightArm.roll = MathHelper.lerp(delta, this.rightArm.roll, 0.06F);
          this.leftArm.pitch = MathHelper.lerp(delta, this.leftArm.pitch, floatValues[3]);
          this.leftArm.yaw = MathHelper.lerp(delta, this.leftArm.yaw, floatValues[4]);
          this.leftArm.roll = MathHelper.lerp(delta, this.leftArm.roll, -0.06F);
        }
      }
    }
  }
}
