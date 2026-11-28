package dev.nova.client.mixin.visual;

import dev.nova.client.session.DisabledBalanceMonitor;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.PlayerListHeaderS2CPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerOnPlayerListHeaderMixin {
   @Inject(method = "onPlayerListHeader", at = @At("HEAD"))
   private void onOnPlayerListHeader(PlayerListHeaderS2CPacket var1, CallbackInfo var2) {
      DisabledBalanceMonitor.A(var1.footer());
   }
}
