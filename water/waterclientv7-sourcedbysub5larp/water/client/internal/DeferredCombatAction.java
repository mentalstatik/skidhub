package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import water.client.mixin.KeyBindingMixin;
import water.client.mixin.MinecraftClientUseItemMixin;

public final class DeferredCombatAction {
  private static DeferredCombatAction.PendingAction pendingAction;

  private DeferredCombatAction() {}

  public static void updatePendingAction(KeyActivatedModule keyActivatedModule) {
    StorageRenderer.ensureInitialized();
    if (pendingAction != null && pendingAction.owner() == keyActivatedModule) {
      Object value = null;
      pendingAction = (DeferredCombatAction.PendingAction) value;
    }
  }

  private static boolean matchesState(KeyActivatedModule keyActivatedModule) {
    StorageRenderer.ensureInitialized();
    return keyActivatedModule instanceof InstantAutoCrystalModule instantAutoCrystalModule
        && instantAutoCrystalModule.matchesState();
  }

  private static boolean canPlayer(MinecraftClient minecraftClient) {
    StorageRenderer.ensureInitialized();
    if (pendingAction != null
        && (pendingAction.player() != minecraftClient.player
            || minecraftClient.player == null
            || minecraftClient.player.age - pendingAction.tick() > 2)) {
      DeferredCombatAction.PendingAction pendingAction2 = pendingAction;
      updateEnabled(pendingAction2, false);
      Object value = null;
      pendingAction = (DeferredCombatAction.PendingAction) value;
    }
    return pendingAction == null
        && minecraftClient.player != null
        && minecraftClient.interactionManager != null
        && minecraftClient.currentScreen == null
        && !minecraftClient.player.isUsingItem();
  }

  private static boolean isInstant(KeyActivatedModule keyActivatedModule) {
    StorageRenderer.ensureInitialized();
    return keyActivatedModule instanceof SingleAnchorModule singleAnchorModule
            && singleAnchorModule.isInstant()
        || keyActivatedModule instanceof InstantAutoCrystalModule instantAutoCrystalModule
            && instantAutoCrystalModule.isInstant();
  }

  public static boolean matchesState(MinecraftClient minecraftClient, KeyActivatedModule owner2) {
    StorageRenderer.ensureInitialized();
    if (!matchesState(owner2)) {
      if (canPlayer(minecraftClient) && !minecraftClient.interactionManager.isBreakingBlock()) {
        if ((isInstant(owner2)
                || ((MinecraftClientUseItemMixin) minecraftClient).water$getItemUseCooldown() <= 0)
            && minecraftClient.crosshairTarget instanceof BlockHitResult target2
            && target2.getType() == Type.BLOCK) {
          pendingAction =
              new DeferredCombatAction.PendingAction(
                  owner2,
                  minecraftClient.player,
                  minecraftClient.options.useKey,
                  target2,
                  minecraftClient.player.getInventory().getSelectedSlot(),
                  minecraftClient.player.age);
          return true;
        }
      }
    }
    return false;
  }

  public static boolean matchesState(
      MinecraftClient minecraftClient, Entity entity, KeyActivatedModule owner2) {
    StorageRenderer.ensureInitialized();
    if (!matchesState(owner2)) {
      if (canPlayer(minecraftClient)
          && ((MinecraftClientUseItemMixin) minecraftClient).water$getAttackCooldown() <= 0
          && minecraftClient.crosshairTarget instanceof EntityHitResult target2
          && target2.getEntity() == entity) {
        pendingAction =
            new DeferredCombatAction.PendingAction(
                owner2,
                minecraftClient.player,
                minecraftClient.options.attackKey,
                target2,
                minecraftClient.player.getInventory().getSelectedSlot(),
                minecraftClient.player.age);
        return true;
      }
    }
    return false;
  }

  public static void updateEnabled(MinecraftClient minecraftClient) {
    DeferredCombatAction.PendingAction pendingAction2 = pendingAction;
    Object value = null;
    pendingAction = (DeferredCombatAction.PendingAction) value;
    boolean flag = false;
    try {
      flag = canEntity(minecraftClient, pendingAction2);
    } finally {
      updateEnabled(pendingAction2, flag);
    }
  }

  private static void updateEnabled(
      DeferredCombatAction.PendingAction pendingAction2, boolean flag) {
    StorageRenderer.ensureInitialized();
    if (pendingAction2 != null) {
      if (pendingAction2.owner() instanceof SingleAnchorModule singleAnchorModule) {
        singleAnchorModule.updateEnabledWithEnabled(flag);
      }
      if (pendingAction2.owner() instanceof InstantAutoCrystalModule instantAutoCrystalModule) {
        instantAutoCrystalModule.updateTertiaryCount(flag);
      }
    }
  }

  private static boolean canEntity(
      MinecraftClient minecraftClient, DeferredCombatAction.PendingAction pendingAction2) {
    StorageRenderer.ensureInitialized();
    if (pendingAction2 != null
        && minecraftClient.player == pendingAction2.player()
        && minecraftClient.currentScreen == null
        && minecraftClient.world != null
        && minecraftClient.player.age - pendingAction2.tick() <= 2
        && pendingAction2.owner().isEnabled()) {
      KeyActivatedModule keyActivatedModule = pendingAction2.owner();
      KeyActivatedModule keyActivatedModule2 = keyActivatedModule;
      if (!matchesState(keyActivatedModule2)
          && pendingAction2.owner().canCount(minecraftClient.getWindow().getHandle())
          && minecraftClient.player.getInventory().getSelectedSlot() == pendingAction2.slot()
          && !minecraftClient.player.isUsingItem()) {
        HitResult crosshairTarget = minecraftClient.crosshairTarget;
        if (pendingAction2.target() instanceof EntityHitResult entityHitResult) {
          if (!(crosshairTarget instanceof EntityHitResult entityHitResult2)
              || entityHitResult2.getEntity() != entityHitResult.getEntity()) {
            return false;
          }
        } else {
          if (!(pendingAction2.target() instanceof BlockHitResult blockHitResult)) {
            return false;
          }
          if (!(crosshairTarget instanceof BlockHitResult blockHitResult2)
              || blockHitResult2.getType() != Type.BLOCK
              || !blockHitResult2.getBlockPos().equals(blockHitResult.getBlockPos())
              || blockHitResult2.getSide() != blockHitResult.getSide()) {
            return false;
          }
        }
        if (pendingAction2.key() == minecraftClient.options.useKey) {
          keyActivatedModule = pendingAction2.owner();
          KeyActivatedModule keyActivatedModule3 = keyActivatedModule;
          if (!isInstant(keyActivatedModule3)
              && ((MinecraftClientUseItemMixin) minecraftClient).water$getItemUseCooldown() > 0) {
            return false;
          }
        }
        if (pendingAction2.key() == minecraftClient.options.attackKey
            && ((MinecraftClientUseItemMixin) minecraftClient).water$getAttackCooldown() > 0) {
          return false;
        }
        KeyBindingMixin keyBindingMixin = (KeyBindingMixin) pendingAction2.key();
        if (keyBindingMixin.water$getPressCount() == 0) {
          keyBindingMixin.water$setPressCount(1);
        }
        if (pendingAction2.key() == minecraftClient.options.attackKey
            && pendingAction2.owner() instanceof InstantAutoCrystalModule instantAutoCrystalModule
            && crosshairTarget instanceof EntityHitResult entityHitResult3
            && entityHitResult3.getEntity() instanceof EndCrystalEntity endCrystalEntity) {
          instantAutoCrystalModule.clear(endCrystalEntity);
        }
        return true;
      }
    }
    return false;
  }

  private record PendingAction(
      KeyActivatedModule owner,
      ClientPlayerEntity player,
      KeyBinding key,
      HitResult target,
      int slot,
      int tick) {
    public KeyActivatedModule owner() {
      return this.owner;
    }

    public ClientPlayerEntity player() {
      return this.player;
    }

    public KeyBinding key() {
      return this.key;
    }

    public HitResult target() {
      return this.target;
    }

    public int slot() {
      return this.slot;
    }

    public int tick() {
      return this.tick;
    }
  }
}
