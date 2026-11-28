package dev.sober.mixin.feature;

import dev.sober.modules.Velocity;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.ExplosionS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class VelocityMixin {
   @Unique
   private Vec3d sober$velocityBefore;

   @Inject(method = "onEntityVelocityUpdate", at = @At("TAIL"))
   private void sober$scaleKnockback(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
      Velocity.onKnockback(packet.getEntityId(), packet.getVelocity());
   }

   @Inject(method = "onExplosion", at = @At("HEAD"))
   private void sober$beforeExplosion(ExplosionS2CPacket packet, CallbackInfo ci) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      this.sober$velocityBefore = player == null ? null : player.getVelocity();
   }

   @Inject(method = "onExplosion", at = @At("TAIL"))
   private void sober$afterExplosion(ExplosionS2CPacket packet, CallbackInfo ci) {
      ClientPlayerEntity player = MinecraftClient.getInstance().player;
      if (player != null && this.sober$velocityBefore != null && !packet.playerKnockback().isEmpty()) {
         player.setVelocity(Velocity.onExplosion(this.sober$velocityBefore, player.getVelocity()));
         this.sober$velocityBefore = null;
      }
   }
}
