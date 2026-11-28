package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.DeferredCombatAction;
import water.client.module.features.AutoTotemModule;
import water.client.module.features.SpearSwapModule;
import water.client.module.features.SwordBotModule;

@org.spongepowered.asm.mixin.Mixin(MinecraftClient.class)
public class MinecraftClientPreInputMixin {
  @Inject(method = "handleInputEvents", at = @At("HEAD"), require = 0)
  private void water$preInput(CallbackInfo callbackInfo) {
    SwordBotModule INSTANCE = SwordBotModule.INSTANCE;
    if (INSTANCE != null) {
      INSTANCE.getEntity();
    }
    DeferredCombatAction.updateEnabled(
        ((net.minecraft.client.MinecraftClient)
            (net.minecraft.client.MinecraftClient)
                (net.minecraft.client.MinecraftClient)
                    (net.minecraft.client.MinecraftClient) (Object) this));
    AutoTotemModule.initialize();
    SpearSwapModule INSTANCE2 = SpearSwapModule.INSTANCE;
    if (INSTANCE2 != null && INSTANCE2.isEnabled()) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.player != null && instance.options != null) {
        if (instance.currentScreen == null) {
          if (instance.options.attackKey.isPressed()) {
            INSTANCE2.getSelectedSlot();
          } else {
            INSTANCE2.resetEnabled();
          }
        }
      }
    }
  }
}
