package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.CombatAssistModule;
import water.client.internal.TotemPopEvent;
import water.client.internal.TpaHereBotModule;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerWaterLiquidTotemMixin {
  @Inject(method = "onEntityStatus", at = @At("TAIL"))
  private void waterLiquidTotem(
      EntityStatusS2CPacket entityStatusS2CPacket, CallbackInfo callbackInfo) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (entityStatusS2CPacket.getStatus() == 35
        && instance.world != null
        && entityStatusS2CPacket.getEntity(instance.world) == instance.player) {
      CombatAssistModule.applyCombatAssistModule(new TotemPopEvent());
    }
    TpaHereBotModule enabledForCombatModule = CombatAssistModule.isEnabledForCombatModule();
    if (enabledForCombatModule != null
        && entityStatusS2CPacket.getStatus() == 3
        && instance.world != null) {
      enabledForCombatModule.updateSecondaryEnabled(
          entityStatusS2CPacket.getEntity(instance.world));
    }
  }
}
