package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AlternateAttackEntityEvent;
import water.client.internal.AlternateEventManager;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerOnAttackEntityMixin {
  @Inject(method = "attackEntity", at = @At("HEAD"))
  private void onAttackEntity(PlayerEntity playerEntity, Entity target, CallbackInfo callbackInfo) {
    AlternateEventManager.computeGetClass(new AlternateAttackEntityEvent(target));
  }
}
