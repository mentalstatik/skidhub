package water.client.mixin;

import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.legacy.module.OptimizationModule;

@org.spongepowered.asm.mixin.Mixin(ParticleManager.class)
public abstract class ParticleManagerMixin {
  @Inject(
      method = "addParticle(Lnet/minecraft/client/particle/Particle;)V",
      at = @At("HEAD"),
      cancellable = true,
      require = 0)
  private void waterclient_cullDistantParticles(Particle particle, CallbackInfo callbackInfo) {
    Box boundingBox = particle.getBoundingBox();
    double doubleValue = (boundingBox.minX + boundingBox.maxX) * 0.5;
    double doubleValue2 = (boundingBox.minY + boundingBox.maxY) * 0.5;
    double doubleValue3 = (boundingBox.minZ + boundingBox.maxZ) * 0.5;
    if (!OptimizationModule.isEnabled(doubleValue, doubleValue2, doubleValue3)) {
      callbackInfo.cancel();
    }
  }
}
