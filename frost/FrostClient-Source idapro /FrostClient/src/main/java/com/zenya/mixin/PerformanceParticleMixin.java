package com.zenya.mixin;
import com.zenya.module.modules.render.PerformanceMode;
import net.minecraft.client.particle.ParticleManager;
import net.minecraft.client.particle.Particle;
import net.minecraft.particle.ParticleEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.*;
@Mixin(ParticleManager.class)
public abstract class PerformanceParticleMixin {
    @Inject(method="addParticle(Lnet/minecraft/particle/ParticleEffect;DDDDDD)Lnet/minecraft/client/particle/Particle;",at=@At("HEAD"),cancellable=true)
    private void frost$skipParticle(ParticleEffect effect,double x,double y,double z,double vx,double vy,double vz,CallbackInfoReturnable<Particle> ci){if(PerformanceMode.active())ci.setReturnValue(null);}
    @Inject(method="addParticle(Lnet/minecraft/client/particle/Particle;)V",at=@At("HEAD"),cancellable=true)
    private void frost$skipDirectParticle(Particle particle,CallbackInfo ci){if(PerformanceMode.active())ci.cancel();}
}
