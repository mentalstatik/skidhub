package water.client.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import water.client.internal.FpsFixModule;

@org.spongepowered.asm.mixin.Mixin(ParticleManager.class)
public abstract class ParticleManagerSkipParticleCreationMixin {
  @Inject(
      method =
          "addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",
      at = @At("HEAD"),
      cancellable = true)
  private void water$skipParticleCreation(CallbackInfoReturnable<Particle> callbackInfoReturnable) {
    if (FpsFixModule.isEnabledForINSTANCE()) {
      callbackInfoReturnable.setReturnValue(null);
    }
  }

  @Inject(
      method = {
        "addParticle(Lnet/minecraft/client/particle/Particle;)V",
        "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;)V",
        "addEmitter(Lnet/minecraft/entity/Entity;Lnet/minecraft/particle/ParticleEffect;I)V",
        "tick()V",
        "addToBatch(Lnet/minecraft/client/render/SubmittableBatch;Lnet/minecraft/client/render/Frustum;Lnet/minecraft/client/render/Camera;F)V"
      },
      at = @At("HEAD"),
      cancellable = true)
  private void water$skipParticleWork(CallbackInfo callbackInfo) {
    if (FpsFixModule.isEnabledForINSTANCE()) {
      callbackInfo.cancel();
    }
  }
}
