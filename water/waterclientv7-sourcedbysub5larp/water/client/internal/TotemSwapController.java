package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;

@Environment(EnvType.CLIENT)
public final class TotemSwapController {
  private boolean enabled;
  private boolean primaryEnabled;
  private int selectedSlot;
  private int selectedSlotCount;
  private int count;

  public TotemSwapController() {
    this.primaryEnabled = true;
    this.selectedSlot = -1;
    this.selectedSlotCount = -1;
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public void isOf(MinecraftClient minecraftClient, ClientPlayerEntity entity, boolean flag) {
    PlayerInventory playerInventory;
    int intValue;
    boolean flag2;
    boolean flag3;
    label83:
    {
      playerInventory = entity.getInventory();
      InputSuppression.ensureInitialized();
      intValue = playerInventory.getSelectedSlot();
      flag2 = entity.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING);
      if (flag) {
        ClientWorld world = minecraftClient.world;
        if (canHealth(world, entity)) {
          flag3 = true;
          break label83;
        }
      }
      flag3 = false;
    }
    boolean flag4 = flag3;
    int intValue2;
    if (flag4) {
      intValue2 = 0;
    } else {
      intValue2 = Math.min(this.count + 1, 10);
    }
    this.count = intValue2;
    if (this.count == 10) {
      this.enabled = false;
      this.primaryEnabled = true;
    }
    if (this.enabled) {
      if (intValue != this.selectedSlot && !flag2) {
        this.enabled = false;
        this.primaryEnabled = false;
        this.selectedSlotCount = -1;
      }
    }
    boolean flag5 =
        minecraftClient.currentScreen == null
            && !entity.isUsingItem()
            && !InputSuppression.matchesPlayerEntity(entity);
    if (this.enabled) {
      if (flag2 || !flag5) {
        return;
      }
      int selectedSlot2 = getStack(playerInventory);
      if (selectedSlot2 != -1) {
        this.selectedSlot = selectedSlot2;
        playerInventory.setSelectedSlot(selectedSlot2);
        return;
      }
      this.enabled = false;
    } else if (flag4) {
      if (this.primaryEnabled) {
        if (flag2) {
          this.enabled = true;
          if (intValue != this.selectedSlot) {
            this.selectedSlotCount = -1;
          }
          this.selectedSlot = intValue;
          return;
        }
        int selectedSlot4 = getStack(playerInventory);
        if (selectedSlot4 != -1 && flag5 && entity.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
          this.enabled = true;
          this.selectedSlot = selectedSlot4;
          this.selectedSlotCount = intValue;
          playerInventory.setSelectedSlot(selectedSlot4);
          return;
        }
      }
    }
    if (this.selectedSlotCount != -1 && flag5) {
      this.getSelectedSlot(playerInventory);
    }
  }

  public void getSelectedSlot(PlayerInventory playerInventory) {
    InputSuppression.ensureInitialized();
    if (this.selectedSlotCount != -1) {
      int selectedSlot2 = playerInventory.getSelectedSlot();
      if (selectedSlot2 == this.selectedSlot) {
        playerInventory.setSelectedSlot(this.selectedSlotCount);
      }
      this.selectedSlotCount = -1;
    }
  }

  public void resetEnabled() {
    this.enabled = false;
    this.primaryEnabled = true;
    this.selectedSlot = -1;
    this.selectedSlotCount = -1;
    this.count = 0;
  }

  private static boolean canHealth(ClientWorld clientWorld, ClientPlayerEntity entity) {
    InputSuppression.ensureInitialized();
    float health = ExplosionDamage.getHealth(entity);
    if (health <= 6.0F) {
      return true;
    }
    for (EndCrystalEntity entity2 :
        clientWorld.getNonSpectatingEntities(
            EndCrystalEntity.class, entity.getBoundingBox().expand(6.0))) {
      if (entity.distanceTo(entity2) <= 6.0
          && ExplosionDamage.computeAmount(entity2.getEntityPos(), entity) >= health) {
        return true;
      }
    }
    return false;
  }

  private static int getStack(PlayerInventory playerInventory) {
    int selectedSlot2 = playerInventory.getSelectedSlot();
    InputSuppression.ensureInitialized();
    for (int index = 0; index < 9; index++) {
      if (index != selectedSlot2 && playerInventory.getStack(index).isOf(Items.TOTEM_OF_UNDYING)) {
        return index;
      }
    }
    return playerInventory.getStack(selectedSlot2).isOf(Items.TOTEM_OF_UNDYING)
        ? selectedSlot2
        : -1;
  }
}
