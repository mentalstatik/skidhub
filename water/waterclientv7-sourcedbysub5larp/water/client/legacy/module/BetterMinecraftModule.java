package water.client.legacy.module;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import water.client.internal.AnimationFactory;
import water.client.internal.BooleanSetting;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class BetterMinecraftModule extends LegacyModule {
  private static final Identifier hudFoodFullIdentifier = Identifier.ofVanilla("hud/food_full");
  private static final Identifier hudFoodHalfIdentifier = Identifier.ofVanilla("hud/food_half");
  private final BooleanSetting chatAnimationsSetting =
      this.getRunnable(
          new BooleanSetting(
              "Анимации чата", "Анимирует новые сообщения и открытие поля ввода чата.", true));
  private final BooleanSetting tabAnimationSetting =
      this.getRunnable(
          new BooleanSetting(
              "Анимация таба", "Плавное появление и закрытие списка игроков.", true));
  private final BooleanSetting inventoryAnimationSetting =
      this.getRunnable(
          new BooleanSetting(
              "Анимация инвентаря", "Плавный выезд инвентаря и контейнеров при открытии.", true));
  private final BooleanSetting itemMoveAnimationSetting =
      this.getRunnable(
          new BooleanSetting(
              "Перетаскивание предметов",
              "Предметы плавно перелетают в новый слот при перекладывании во всех экранах.",
              true));
  private final BooleanSetting hotbarAnimationSetting =
      this.getRunnable(
          new BooleanSetting(
              "Анимация хотбара",
              "Плавно перемещает рамку выбранной ячейки влево и вправо.",
              true));
  private final BooleanSetting hotbarChatLiftSetting =
      this.getRunnable(
          new BooleanSetting(
              "Хотбар при чате",
              "Плавно поднимает хотбар при открытии чата и опускает при закрытии.",
              true));
  private final BooleanSetting saturationDisplaySetting =
      this.getRunnable(
          new BooleanSetting(
              "Отображение насыщенности",
              "Показывает текущее насыщение над ванильной строкой еды.",
              true));
  private static final AnimationFactory ANIMATION_FACTORY = new AnimationFactory(260);
  private static final AnimationFactory ANIMATION_FACTORYAnimationFactory =
      new AnimationFactory(180);
  private static long updatedAtNanos;
  private static long updatedAtMillis;

  public BetterMinecraftModule() {
    super(
        "Better Minecraft",
        "Small visual improvements for vanilla rendering.",
        LegacyCategory.VISUALS);
  }

  public static boolean canINSTANCE() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForChatAnimationsSetting();
  }

  public static float canINSTANCEAndCurrentTimeMillis() {
    if (!canINSTANCEAndInstance()) {
      return 0.0F;
    }
    if (updatedAtMillis == 0L) {
      updatedAtMillis = System.currentTimeMillis();
    }
    float floatValue =
        Math.min(1.0F, (float) (System.currentTimeMillis() - updatedAtMillis) / 350.0F);
    float floatValue2 = floatValue - 1.0F;
    return -50.0F
        * (1.0F
            - (1.0F
                + 2.70158F * floatValue2 * floatValue2 * floatValue2
                + 1.70158F * floatValue2 * floatValue2));
  }

  public static void resetUpdatedAtMillis() {
    updatedAtMillis = System.currentTimeMillis();
  }

  public static boolean canINSTANCEAndINSTANCE() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForItemMoveAnimationSetting();
  }

  public static boolean canINSTANCEAndInstance() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForInventoryAnimationSetting();
  }

  public boolean isEnabledForBetterMinecraftModule() {
    return this.isEnabled();
  }

  public static boolean canINSTANCEAndEnabled() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForTabAnimationSetting();
  }

  public boolean isEnabledForHotbarAnimationSetting() {
    if (this.isEnabled()) {
      if (this.hotbarAnimationSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public boolean isEnabledForHotbarChatLiftSetting() {
    if (this.isEnabled()) {
      if (this.hotbarChatLiftSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public boolean isEnabledForTabAnimationSetting() {
    if (this.isEnabled()) {
      if (this.tabAnimationSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean canINSTANCEAndEnabledForHotbarAnimationSetting() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForHotbarAnimationSetting();
  }

  public boolean isEnabledForSaturationDisplaySetting() {
    if (this.isEnabled()) {
      if (this.saturationDisplaySetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static boolean canINSTANCEAndEnabledForHotbarChatLiftSetting() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForHotbarChatLiftSetting();
  }

  public static boolean canINSTANCEAndEnabledForBetterMinecraftModule() {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    return instance != null && instance.isEnabledForBetterMinecraftModule();
  }

  public boolean isEnabledForInventoryAnimationSetting() {
    if (this.isEnabled()) {
      if (this.inventoryAnimationSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static int canINSTANCE(int intValue) {
    long updatedAtNanos2 = System.nanoTime();
    long longValue = updatedAtNanos2 - updatedAtNanos;
    updatedAtNanos = updatedAtNanos2;
    if (canINSTANCEAndEnabledForHotbarAnimationSetting()
        && longValue > 0L
        && longValue <= 250000000L) {
      return Math.round(ANIMATION_FACTORYAnimationFactory.getUpdateEnabled(intValue));
    }
    ANIMATION_FACTORYAnimationFactory.setUpdatedAtMillis(intValue);
    return intValue;
  }

  public boolean isEnabledForChatAnimationsSetting() {
    if (this.isEnabled()) {
      if (this.chatAnimationsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public boolean isEnabledForItemMoveAnimationSetting() {
    if (this.isEnabled()) {
      if (this.itemMoveAnimationSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public static void getINSTANCE(
      DrawContext drawContext, PlayerEntity playerEntity, int intValue, int intValue2) {
    BetterMinecraftModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(BetterMinecraftModule.class);
    if (instance != null && instance.isEnabledForSaturationDisplaySetting()) {
      float saturationLevel = playerEntity.getHungerManager().getSaturationLevel();
      float floatValue;
      for (int index = 0;
          index < 10 && !((floatValue = saturationLevel - index * 2.0F) <= 0.0F);
          index++) {
        Identifier sprite = floatValue > 1.0F ? hudFoodFullIdentifier : hudFoodHalfIdentifier;
        int x = intValue2 - index * 8 - 10 + 0;
        drawContext.drawGuiTexture(RenderPipelines.GUI_TEXTURED, sprite, x, intValue - 9 - 1, 9, 9);
      }
    }
  }

  public static float computeAmount() {
    boolean flag =
        canINSTANCEAndEnabledForHotbarChatLiftSetting()
            && MinecraftClient.getInstance().currentScreen instanceof ChatScreen;
    return ANIMATION_FACTORY.getUpdateEnabled(flag ? 14.0F : 0.0F);
  }
}
