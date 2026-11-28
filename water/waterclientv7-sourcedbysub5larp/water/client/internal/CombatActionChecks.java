package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import water.client.mixin.KeyBindingMixin;
import water.client.module.ModuleManager;
import water.client.module.features.FreecamModule;

public final class CombatActionChecks {
  private CombatActionChecks() {}

  public static boolean matchesPlayerEntity(PlayerEntity playerEntity) {
    return InputSuppression.matchesPlayerEntity(playerEntity);
  }

  public static void applyInputSuppression(MinecraftClient minecraftClient) {
    InputSuppression.applyInputSuppression(minecraftClient);
  }

  public static boolean isUsingItem(
      MinecraftClient minecraftClient, ClientPlayerEntity clientPlayerEntity) {
    return !clientPlayerEntity.isUsingItem()
        && !clientPlayerEntity.isRiding()
        && !minecraftClient.interactionManager.isBreakingBlock()
        && ((KeyBindingMixin) minecraftClient.options.swapHandsKey).water$getPressCount() == 0
        && ((KeyBindingMixin) minecraftClient.options.dropKey).water$getPressCount() == 0;
  }

  public static boolean canAct(MinecraftClient minecraftClient) {
    return minecraftClient.player != null
        && minecraftClient.world != null
        && minecraftClient.interactionManager != null
        && minecraftClient.currentScreen == null
        && !minecraftClient.player.isUsingItem()
        && !ModuleManager.INSTANCE.getFeatureModules().stream()
            .anyMatch(
                featureModule ->
                    featureModule instanceof FreecamModule && featureModule.isEnabled());
  }
}
