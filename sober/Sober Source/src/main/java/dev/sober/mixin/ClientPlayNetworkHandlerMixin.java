package dev.sober.mixin;

import dev.sober.SoberClient;
import dev.sober.fx.CombatFx;
import dev.sober.gui.HudMetrics;
import dev.sober.modules.ActivityInspector;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.network.packet.s2c.play.EntitySpawnS2CPacket;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.PlaySoundS2CPacket;
import net.minecraft.network.packet.s2c.play.WorldTimeUpdateS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerMixin {
   @Inject(method = "onEntitySpawn", at = @At("HEAD"), cancellable = true)
   private void sober$onEntitySpawn(EntitySpawnS2CPacket packet, CallbackInfo ci) {
      if (SoberClient.MODULES.onEntitySpawn(packet)) {
         ci.cancel();
      }
   }

   @Inject(method = "onWorldTimeUpdate", at = @At("HEAD"), require = 0)
   private void sober$onTime(WorldTimeUpdateS2CPacket packet, CallbackInfo ci) {
      HudMetrics.onWorldTimeUpdate(packet);
   }

   @Inject(method = "onLightUpdate", at = @At("HEAD"), require = 0)
   private void sober$onLight(LightUpdateS2CPacket packet, CallbackInfo ci) {
      if (MinecraftClient.getInstance().isOnThread()) {
         ActivityInspector activity = SoberClient.MODULES.get(ActivityInspector.class);
         if (activity != null) {
            activity.onLightUpdate(packet.getChunkX(), packet.getChunkZ(), packet.getData());
         }
      }
   }

   @Inject(method = "onEntityDamage", at = @At("TAIL"), require = 0)
   private void sober$onDamage(EntityDamageS2CPacket packet, CallbackInfo ci) {
      if (MinecraftClient.getInstance().isOnThread()) {
         try {
            CombatFx.onDamage(packet);
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Hit effect failed", e);
         }
      }
   }

   @Inject(method = "onPlaySound", at = @At("TAIL"), require = 0)
   private void sober$onSound(PlaySoundS2CPacket packet, CallbackInfo ci) {
      if (MinecraftClient.getInstance().isOnThread()) {
         try {
            CombatFx.onSound(packet);
         } catch (RuntimeException e) {
            SoberClient.LOG.error("Shield effect failed", e);
         }
      }
   }
}
