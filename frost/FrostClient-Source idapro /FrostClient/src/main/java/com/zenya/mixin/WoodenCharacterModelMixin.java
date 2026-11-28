package com.zenya.mixin;

import com.zenya.module.modules.misc.SkinProtect;
import com.zenya.utils.WoodenCharacterModel;
import net.minecraft.client.model.*;
import net.minecraft.client.render.entity.model.PlayerEntityModel;
import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;

@Mixin(PlayerEntityModel.class)
public abstract class WoodenCharacterModelMixin {
  @Inject(method = "getTexturedModelData", at = @At("RETURN"))
  private static void frost$woodenParts(
      Dilation dilation, boolean slim, CallbackInfoReturnable<ModelData> ci) {
    WoodenCharacterModel.addParts(ci.getReturnValue());
  }

  @Inject(method = "<init>", at = @At("TAIL"))
  private void frost$hideExtraParts(ModelPart root, boolean slim, CallbackInfo ci) {
    WoodenCharacterModel.apply((PlayerEntityModel) (Object) this, false);
  }

  @Inject(
      method = "setAngles(Lnet/minecraft/client/render/entity/state/PlayerEntityRenderState;)V",
      at = @At("TAIL"))
  private void frost$woodenPose(PlayerEntityRenderState state, CallbackInfo ci) {
    WoodenCharacterModel.apply(
        (PlayerEntityModel) (Object) this, SkinProtect.characterType(state.skinTextures));
  }
}
