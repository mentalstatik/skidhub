package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@Environment(EnvType.CLIENT)
public class AlternatePvpResourcesHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();

  public static void getWindow(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null) {
      Item TOTEM_OF_UNDYING = Items.TOTEM_OF_UNDYING;
      int intValue = getInventory(TOTEM_OF_UNDYING);
      int intValue2;
      if (Items.END_CRYSTAL != null) {
        Item END_CRYSTAL = Items.END_CRYSTAL;
        intValue2 = getInventory(END_CRYSTAL);
      } else {
        intValue2 = 0;
      }
      int intValue3 = intValue2;
      if (Items.EXPERIENCE_BOTTLE != null) {
        Item EXPERIENCE_BOTTLE = Items.EXPERIENCE_BOTTLE;
        intValue2 = getInventory(EXPERIENCE_BOTTLE);
      } else {
        intValue2 = 0;
      }
      int intValue4 = intValue2;
      if (Items.GOLDEN_APPLE != null) {
        Item GOLDEN_APPLE = Items.GOLDEN_APPLE;
        intValue2 = getInventory(GOLDEN_APPLE);
      } else {
        intValue2 = 0;
      }
      int intValue5 = intValue2;
      if (Items.ENCHANTED_GOLDEN_APPLE != null) {
        Item ENCHANTED_GOLDEN_APPLE = Items.ENCHANTED_GOLDEN_APPLE;
        intValue2 = getInventory(ENCHANTED_GOLDEN_APPLE);
      } else {
        intValue2 = 0;
      }
      int intValue6 = intValue2;
      if (Items.FIREWORK_ROCKET != null) {
        Item FIREWORK_ROCKET = Items.FIREWORK_ROCKET;
        intValue2 = getInventory(FIREWORK_ROCKET);
      } else {
        intValue2 = 0;
      }
      int intValue7 = intValue2;
      if (Items.OBSIDIAN != null) {
        Item OBSIDIAN = Items.OBSIDIAN;
        intValue2 = getInventory(OBSIDIAN);
      } else {
        intValue2 = 0;
      }
      int intValue8 = intValue2;
      if (intValue + intValue3 + intValue4 + intValue5 + intValue6 + intValue7 + intValue8 != 0) {
        AlternatePvpResourcesHud.ResourceCount[] resourceCountArray =
            new AlternatePvpResourcesHud.ResourceCount[] {
              new AlternatePvpResourcesHud.ResourceCount("Totems", intValue),
              new AlternatePvpResourcesHud.ResourceCount("Crystals", intValue3),
              new AlternatePvpResourcesHud.ResourceCount("XP", intValue4),
              new AlternatePvpResourcesHud.ResourceCount("Gapples", intValue5),
              new AlternatePvpResourcesHud.ResourceCount("EGapples", intValue6),
              new AlternatePvpResourcesHud.ResourceCount("Rockets", intValue7),
              new AlternatePvpResourcesHud.ResourceCount("Obsidian", intValue8)
            };
        float floatValue = 80.0F;
        for (AlternatePvpResourcesHud.ResourceCount resourceCount : resourceCountArray) {
          if (resourceCount.count > 0) {
            float amount =
                renderer2D.computeFontObject(FontRegistry.fontObject, resourceCount.string, 22.0F)
                    .amount;
            float amount2 =
                renderer2D.computeFontObject(
                        FontRegistry.tertiaryFontObject, String.valueOf(resourceCount.count), 22.0F)
                    .amount;
            if ((5.0F + amount + 8.0F + amount2 + 5.0F) > floatValue) {
              floatValue = (5.0F + amount + 8.0F + amount2 + 5.0F);
            }
          }
        }
        int index = 0;
        for (AlternatePvpResourcesHud.ResourceCount resourceCount2 : resourceCountArray) {
          if (resourceCount2.count > 0) {
            index++;
          }
        }
        float floatValue2 = index * 18.0F + 30.0F;
        float floatValue3 = instance.getWindow().getScaledWidth() - floatValue - 20.0F;
        AlternateDragManager.DragState dragState =
            AlternateDragManager.getINSTANCE()
                .beginDrag("pvpResourcesHUD", floatValue3, 70.0F, floatValue, floatValue2);
        float amount3 = dragState.getAmount();
        float primaryAmount = dragState.getPrimaryAmount();
        water.client.internal.alternate.HudModule.applyRenderer2D(
            renderer2D, amount3, primaryAmount, floatValue, floatValue2, 10.0F, 1.0F);
        renderer2D.applyRenderer2D(
            FontRegistry.fontObject,
            amount3 + 5.0F + 2.0F,
            primaryAmount + 8.0F,
            22.0F,
            "PvP Resources",
            Renderer2D.Drawing.getRGBAndAlternateTheme());
        float floatValue5 = primaryAmount + 26.0F;
        for (AlternatePvpResourcesHud.ResourceCount resourceCount3 : resourceCountArray) {
          if (resourceCount3.count > 0) {
            float amount4 =
                renderer2D.computeFontObject(
                        FontRegistry.tertiaryFontObject,
                        String.valueOf(resourceCount3.count),
                        22.0F)
                    .amount;
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                amount3 + 5.0F + 4.0F,
                floatValue5 + 3.0F,
                22.0F,
                resourceCount3.string,
                Renderer2D.Drawing.getRGBAndAlternateTheme());
            renderer2D.applyRenderer2D(
                FontRegistry.tertiaryFontObject,
                amount3 + floatValue - 5.0F - amount4 - 2.0F,
                floatValue5 + 3.0F,
                22.0F,
                String.valueOf(resourceCount3.count),
                Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
            floatValue5 += 18.0F;
          }
        }
        AlternateDragManager.getINSTANCE().remove(dragState);
      }
    }
  }

  private static int getInventory(Item item) {
    int intValue = 0;
    AlternateRadarHud.ensureInitialized();
    for (int index = 0; index < instance.player.getInventory().size(); index++) {
      ItemStack stack = instance.player.getInventory().getStack(index);
      if (stack.getItem() == item) {
        intValue += stack.getCount();
      }
    }
    if (instance.player.getOffHandStack().getItem() == item) {
      intValue += instance.player.getOffHandStack().getCount();
    }
    return intValue;
  }

  private static class ResourceCount {
    final String string;
    final int count;

    ResourceCount(String string2, int count2) {
      this.string = string2;
      this.count = count2;
    }
  }
}
