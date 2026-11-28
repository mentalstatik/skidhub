package water.client.internal;

import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.item.Items;
import net.minecraft.screen.slot.Slot;
import water.client.mixin.HandledScreenTotemAccessMixin;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;
import water.client.module.features.AutoInvTotemModule;
import water.client.module.features.AutoTotemModule;

public final class HoverTotemModule extends FeatureModule {
  private int count;
  private static final String elementCodec = "Hover Totem";

  public HoverTotemModule() {
    super(elementCodec, FeatureCategory.COMBAT);
    this.count = -1;
  }

  @Override
  public void onDisable() {
    this.count = -1;
    super.onDisable();
  }

  @Override
  public void onTick() {
    if (!AutoTotemModule.isEnabledAndMatchesClientPlayerEntity()
        && !InventoryTotemPrediction.matchesState()) {
      if (AutoInvTotemModule.isEnabledForINSTANCE()) {
        this.count = -1;
      } else if (instance.player != null && instance.interactionManager != null) {
        if (instance.currentScreen instanceof HandledScreen handledScreen) {
          Slot slot = ((HandledScreenTotemAccessMixin) handledScreen).water$getFocusedSlot();
          if (slot != null && !slot.getStack().isEmpty()) {
            if (!slot.getStack().isOf(Items.TOTEM_OF_UNDYING)) {
              this.count = -1;
            } else if (!instance.player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
              if (slot.id != this.count) {
                if (InventoryTotemPrediction.canInventory(slot.id, 40)) {
                  this.count = slot.id;
                }
              }
            }
          } else {
            this.count = -1;
          }
        } else {
          this.count = -1;
        }
      }
    }
  }
}
