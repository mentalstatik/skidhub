package water.client.mixin;

import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.module.features.SkinChangerModule;

@org.spongepowered.asm.mixin.Mixin(AbstractClientPlayerEntity.class)
public abstract class AbstractClientPlayerEntityOverrideOwnSkinMixin {
  @Inject(method = "getSkin", at = @At("HEAD"), cancellable = true)
  private void water$overrideOwnSkin(CallbackInfoReturnable<SkinTextures> callbackInfoReturnable) {
    AbstractClientPlayerEntity abstractClientPlayerEntity =
        ((net.minecraft.client.network.AbstractClientPlayerEntity)
            (net.minecraft.client.network.AbstractClientPlayerEntity)
                (net.minecraft.client.network.AbstractClientPlayerEntity)
                    (net.minecraft.client.network.AbstractClientPlayerEntity) (Object) this);
    SkinTextures session = SkinChangerModule.getSession(abstractClientPlayerEntity.getUuid());
    if (session != null) {
      callbackInfoReturnable.setReturnValue(session);
    }
  }
}
