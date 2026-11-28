package com.zenya.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.network.packet.s2c.play.EntityDamageS2CPacket;
import net.minecraft.entity.LivingEntity;
import com.zenya.module.modules.render.HitSound;
import com.zenya.module.modules.render.KillEffects;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class VisualTotemMixin {
  @Inject(method = "onEntityStatus", at = @At("TAIL"))
  private void frost$totem(EntityStatusS2CPacket packet, CallbackInfo ci) {
    var mc = MinecraftClient.getInstance();
    if (mc.world == null) return;
    var entity = packet.getEntity(mc.world);
    if (entity == null) return;
    if (packet.getStatus() == 3 && entity instanceof LivingEntity living) KillEffects.confirmDeath(living);
  }

  @Inject(method = "onEntityDamage", at = @At("TAIL"))
  private void frost$confirmedDamage(EntityDamageS2CPacket packet, CallbackInfo ci) {
    var mc = MinecraftClient.getInstance();
    if (mc.world == null || mc.player == null) return;
    var entity = mc.world.getEntityById(packet.entityId());
    if (!(entity instanceof LivingEntity living)) return;
    boolean ours = packet.createDamageSource(mc.world).getAttacker() == mc.player;
    if (!ours) {
      KillEffects.forget(living);
      return;
    }
    HitSound.play();
    KillEffects.record(living);
  }
}
