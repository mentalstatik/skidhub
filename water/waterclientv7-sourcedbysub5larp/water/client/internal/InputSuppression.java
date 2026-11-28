package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.PlayerInput;
import water.client.mixin.ClientPlayerEntityWasSprintingMixin;
import water.client.mixin.MinecraftClientUseItemMixin;
import water.client.module.FeatureModule;

public final class InputSuppression {
  private static boolean enabled;
  private static PlayerEntity playerEntity;
  private static int count = -1;

  private InputSuppression() {}

  public static void resetPlayerEntity() {
    playerEntity = MinecraftClient.getInstance().player;
    count = (playerEntity == null ? -1 : playerEntity.age);
  }

  public static boolean matchesPlayerEntity(PlayerEntity playerEntity2) {
    return playerEntity == playerEntity2 && count == playerEntity2.age;
  }

  public static boolean matchesClientPlayerEntity(ClientPlayerEntity clientPlayerEntity) {
    ClientPlayerEntityWasSprintingMixin clientPlayerEntityWasSprintingMixin =
        (ClientPlayerEntityWasSprintingMixin) clientPlayerEntity;
    PlayerInput playerInput = clientPlayerEntityWasSprintingMixin.water$lastSentInput();
    return !clientPlayerEntityWasSprintingMixin.water$wasSprinting()
        && !playerInput.forward()
        && !playerInput.backward()
        && !playerInput.left()
        && !playerInput.right()
        && !playerInput.jump()
        && !playerInput.sneak();
  }

  public static void applyInputSuppression(MinecraftClient minecraftClient) {
    while (minecraftClient.options.attackKey.wasPressed()) {}
    while (minecraftClient.options.useKey.wasPressed()) {}
    MinecraftClientUseItemMixin minecraftClientUseItemMixin =
        (MinecraftClientUseItemMixin) minecraftClient;
    minecraftClientUseItemMixin.water$setAttackCooldown(
        Math.max(minecraftClientUseItemMixin.water$getAttackCooldown(), 1));
    minecraftClientUseItemMixin.water$setItemUseCooldown(
        Math.max(minecraftClientUseItemMixin.water$getItemUseCooldown(), 2));
    FeatureModule.ensureInitialized();
  }

  public static void resetEnabled() {
    enabled = true;
  }

  public static PlayerInput getSprinting(PlayerInput playerInput) {
    if (!enabled) {
      return playerInput;
    }
    enabled = false;
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if (player != null) {
      player.setSprinting(false);
    }
    return new PlayerInput(false, false, false, false, false, playerInput.sneak(), false);
  }

  public static void ensureInitialized() {}
}
