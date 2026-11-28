package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

@Environment(EnvType.CLIENT)
public class AlternateCooldownsHud {
  public static MinecraftClient instance = MinecraftClient.getInstance();

  public static void getRenderTickCounter(Renderer2D renderer2D) {
    AlternateRadarHud.ensureInitialized();
    if (instance.player != null) {
      AlternateCooldownsHud.CooldownItem[] cooldownItemArray =
          new AlternateCooldownsHud.CooldownItem[] {
            new AlternateCooldownsHud.CooldownItem("Totem", Items.TOTEM_OF_UNDYING),
            new AlternateCooldownsHud.CooldownItem("Crystal", Items.END_CRYSTAL),
            new AlternateCooldownsHud.CooldownItem("Gap", Items.GOLDEN_APPLE),
            new AlternateCooldownsHud.CooldownItem("E-Gap", Items.ENCHANTED_GOLDEN_APPLE),
            new AlternateCooldownsHud.CooldownItem("XP Bottle", Items.EXPERIENCE_BOTTLE),
            new AlternateCooldownsHud.CooldownItem("Rocket", Items.FIREWORK_ROCKET),
            new AlternateCooldownsHud.CooldownItem("Web", Items.COBWEB),
            new AlternateCooldownsHud.CooldownItem("Bucket", Items.WATER_BUCKET)
          };
      int index = 0;
      float tickProgress = instance.getRenderTickCounter().getTickProgress(false);
      for (AlternateCooldownsHud.CooldownItem cooldownItem : cooldownItemArray) {
        cooldownItem.cooldownProgress =
            instance
                .player
                .getItemCooldownManager()
                .getCooldownProgress(new ItemStack(cooldownItem.item), tickProgress);
        if (cooldownItem.cooldownProgress > 0.0F) {
          index++;
        }
      }
      if (index != 0) {
        float floatValue = 100.0F;
        for (AlternateCooldownsHud.CooldownItem cooldownItem2 : cooldownItemArray) {
          if (!(cooldownItem2.cooldownProgress <= 0.0F)) {
            float amount =
                renderer2D.computeFontObject(FontRegistry.fontObject, cooldownItem2.string, 22.0F)
                    .amount;
            if ((4.0F + amount + 10.0F + 50.0F + 4.0F) > floatValue) {
              floatValue = (4.0F + amount + 10.0F + 50.0F + 4.0F);
            }
          }
        }
        float floatValue2 = index * 20.0F + 30.0F;
        AlternateDragManager.DragState dragState =
            AlternateDragManager.getINSTANCE()
                .beginDrag("cooldownsHUD", 20.0F, 380.0F, floatValue, floatValue2);
        float amount2 = dragState.getAmount();
        float primaryAmount = dragState.getPrimaryAmount();
        water.client.internal.alternate.HudModule.applyRenderer2D(
            renderer2D, amount2, primaryAmount, floatValue, floatValue2, 10.0F, 1.0F);
        renderer2D.applyRenderer2D(
            FontRegistry.fontObject,
            amount2 + 4.0F + 2.0F,
            primaryAmount + 8.0F,
            22.0F,
            "Cooldowns",
            Renderer2D.Drawing.getRGBAndAlternateTheme());
        float floatValue4 = primaryAmount + 26.0F;
        for (AlternateCooldownsHud.CooldownItem cooldownItem3 : cooldownItemArray) {
          if (!(cooldownItem3.cooldownProgress <= 0.0F)) {
            float amount3 =
                renderer2D.computeFontObject(FontRegistry.fontObject, cooldownItem3.string, 22.0F)
                    .amount;
            float floatValue5 = amount2 + 4.0F + amount3 + 10.0F;
            float floatValue6 = floatValue - 8.0F - amount3 - 50.0F;
            float floatValue7 = floatValue4 + 9.0F - 3.0F;
            renderer2D.applyRenderer2D(
                floatValue5,
                floatValue7,
                floatValue6,
                6.0F,
                3.0F,
                AlternateColorUtils.getColor(Renderer2D.Drawing.getRGBAndAlternateTheme(), 30));
            renderer2D.applyRenderer2D(
                floatValue5,
                floatValue7,
                floatValue6 * cooldownItem3.cooldownProgress,
                6.0F,
                3.0F,
                Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
            String text = String.format("%.0f%%", cooldownItem3.cooldownProgress * 100.0F);
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                floatValue5 + floatValue6 + 4.0F,
                floatValue7 - 1.0F,
                20.0F,
                text,
                Renderer2D.Drawing.getRGBForLEGACY_ANIMATION(1, 1));
            renderer2D.applyRenderer2D(
                FontRegistry.fontObject,
                amount2 + 4.0F + 2.0F,
                floatValue4 + 3.0F,
                22.0F,
                cooldownItem3.string,
                Renderer2D.Drawing.getRGBAndAlternateTheme());
            floatValue4 += 20.0F;
          }
        }
        AlternateDragManager.getINSTANCE().remove(dragState);
      }
    }
  }

  private static class CooldownItem {
    final String string;
    final Item item;
    float cooldownProgress;

    CooldownItem(String string2, Item item2) {
      this.string = string2;
      this.item = item2;
    }
  }
}
