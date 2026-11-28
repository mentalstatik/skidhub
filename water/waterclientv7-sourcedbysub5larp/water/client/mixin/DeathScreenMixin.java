package water.client.mixin;

import net.minecraft.client.gui.screen.DeathScreen;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.ClientTickEvent;
import water.client.internal.EventBus;

@org.spongepowered.asm.mixin.Mixin(DeathScreen.class)
public abstract class DeathScreenMixin {
  @Inject(method = "init", at = @At("HEAD"), require = 0)
  private void waterclient_onDeathScreenInit(CallbackInfo callbackInfo) {
    EventBus.getINSTANCE().isEnabled(new ClientTickEvent());
  }
}
