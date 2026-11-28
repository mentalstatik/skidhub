package com.nexonclient.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.nexonclient.combat.Knockback;
import java.util.Optional;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientPlayNetworkHandler.class})
public class KnockbackMixin {
   @Inject(
      method = {"onEntityVelocityUpdate(Lnet/minecraft/network/packet/s2c/play/EntityVelocityUpdateS2CPacket;)V"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void nexon$velocity(EntityVelocityUpdateS2CPacket packet, CallbackInfo ci) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.isOnThread() && mc.player != null && packet.getEntityId() == mc.player.getId()) {
         double[] m = Knockback.multipliers(false);
         if (m != null) {
            mc.player.setVelocityClient(Knockback.scale(packet.getVelocity(), m));
            ci.cancel();
         }
      }
   }

   @ModifyExpressionValue(
      method = {"onExplosion(Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/packet/s2c/play/ExplosionS2CPacket;comp_2884()Ljava/util/Optional;"
      )},
      require = 0
   )
   private Optional<Vec3d> nexon$explosion(Optional<Vec3d> original) {
      double[] m = Knockback.multipliers(true);
      return m == null ? original : original.map(v -> Knockback.scale(v, m));
   }
}
