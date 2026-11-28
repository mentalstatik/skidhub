package water.client.legacy.module;

import dev.wateroffline.OfflineSupport;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.entity.EquipmentSlot;
import water.client.internal.BooleanSetting;
import water.client.internal.CosmeticStateManager;
import water.client.internal.LegacySetting;
import water.client.internal.ModeValue;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class CustomizationModule extends LegacyModule {
  private static CustomizationModule INSTANCE;
  private final ModeValue headAccessorySetting =
      new ModeValue(
          "Головной убор", "Выбор аксессуара на голове.", "Корона", "Корона", "Шапка", "Нет");
  private final BooleanSetting goatSetting =
      new BooleanSetting("Козочка", "Козочка на плече.", true);
  private final BooleanSetting wingsSetting =
      new BooleanSetting("Крылья", "Механические крылья за спиной.", true);
  private final ModeValue bodyModelSetting;
  private final CosmeticStateManager cosmeticStateManager;
  private long timestamp;
  private long primaryTimestamp;
  private String headAccessory;
  private String msdfFont;
  private String msdfFontString;
  private boolean value;

  public CustomizationModule() {
    super(
        "Customization",
        "Кастомизация скина: головной убор, крылья и питомец.",
        LegacyCategory.VISUALS);
    ModeValue modeValue =
        new ModeValue(
            "Модель",
            "Выбор модели за спиной.",
            "Королевские крылья",
            "Королевские крылья",
            "Кагуне Канэки",
            "Крылья Серафима");
    this.bodyModelSetting = modeValue.computeModeValue(this.wingsSetting::getValue);
    this.cosmeticStateManager = new CosmeticStateManager();
    this.headAccessory = "";
    this.msdfFont = "";
    this.msdfFontString = "";
    LegacySetting[] legacySettingArray = new LegacySetting[4];
    legacySettingArray[0] = this.headAccessorySetting;
    legacySettingArray[1] = this.goatSetting;
    legacySettingArray[2] = this.wingsSetting;
    legacySettingArray[3] = this.bodyModelSetting;
    this.setRunnable(legacySettingArray);
    INSTANCE = this;
  }

  public static CustomizationModule getINSTANCEForINSTANCE() {
    CustomizationModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(CustomizationModule.class);
    return instance != null ? instance : INSTANCE;
  }

  public boolean isEnabledForHeadAccessorySetting() {
    if (this.isEnabled()) {
      if (this.headAccessorySetting.is("Шапка")) {
        return true;
      }
    }
    return false;
  }

  private boolean isEnabled(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    return this.isEnabled()
        && this.instance.player != null
        && abstractClientPlayerEntity != null
        && (abstractClientPlayerEntity != this.instance.player
            || this.instance.options.getPerspective() != Perspective.FIRST_PERSON)
        && !abstractClientPlayerEntity.isInvisible()
        && !abstractClientPlayerEntity.isSpectator()
        && !abstractClientPlayerEntity.isBaby();
  }

  public void initialize() {}

  @Override
  protected void onDisable() {
    this.cosmeticStateManager.initializeForCosmeticStateManager();
    this.headAccessory = "";
    this.msdfFontString = "";
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.instance.player != null && this.instance.world != null) {
        String headAccessory2 = this.instance.player.getGameProfile().name();
        if (headAccessory2 != null && !headAccessory2.isBlank()) {
          if (!this.headAccessory.isBlank()
              && !this.headAccessory.equalsIgnoreCase(headAccessory2)) {
            this.cosmeticStateManager.initializeForCosmeticStateManager();
            this.headAccessory = "";
            this.timestamp = 0L;
          }
          String headAccessory3 = this.is();
          boolean value2 = this.wingsSetting.getValue();
          String headAccessory4 = value2 ? this.isForBodyModelSetting() : "none";
          this.cosmeticStateManager.computeString(
              headAccessory2, headAccessory3, value2, headAccessory4);
          long longValue = System.currentTimeMillis();
          if (!this.cosmeticStateManager.matchesState()
              && !this.cosmeticStateManager.matchesStateForPrimaryAtomicBoolean()
              && longValue >= this.timestamp) {
            this.cosmeticStateManager.initialize();
            this.timestamp = longValue + 5000L;
          }
          boolean flag =
              !headAccessory2.equalsIgnoreCase(this.headAccessory)
                  || !headAccessory3.equals(this.msdfFont)
                  || !headAccessory4.equals(this.msdfFontString)
                  || value2 != this.value;
          if (this.cosmeticStateManager.matchesState()
              && (flag || longValue >= this.primaryTimestamp)) {
            this.cosmeticStateManager.applyCosmeticStateManager();
            this.headAccessory = headAccessory2;
            this.msdfFont = headAccessory3;
            this.msdfFontString = headAccessory4;
            this.value = value2;
            this.primaryTimestamp = longValue + 10000L;
          }
        }
      } else {
        if (this.cosmeticStateManager.matchesState()
            || this.cosmeticStateManager.matchesStateForPrimaryAtomicBoolean()) {
          this.cosmeticStateManager.initializeForCosmeticStateManager();
        }
        this.headAccessory = "";
      }
    }
  }

  @Override
  protected void onEnable() {
    OfflineSupport.notifyUnavailable(this.getString());
  }

  public boolean isWings(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (!this.isEnabled(abstractClientPlayerEntity)) {
      return false;
    } else if (abstractClientPlayerEntity == this.instance.player) {
      return this.wingsSetting.getValue();
    } else {
      CosmeticStateManager.Cosmetics cosmetics =
          this.cosmeticStateManager.computeCosmetics(
              abstractClientPlayerEntity.getGameProfile().name());
      return cosmetics != null && cosmetics.wings();
    }
  }

  public boolean isEnabledAndIs() {
    if (this.isEnabled()) {
      if (this.headAccessorySetting.is("Корона")) {
        return true;
      }
    }
    return false;
  }

  public void getAbilities(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    this.getAbilitiesWithAbstractClientPlayerEntity(abstractClientPlayerEntity);
  }

  private String is(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (abstractClientPlayerEntity == this.instance.player) {
      return this.isForBodyModelSetting();
    } else {
      CosmeticStateManager.Cosmetics cosmetics =
          this.cosmeticStateManager.computeCosmetics(
              abstractClientPlayerEntity.getGameProfile().name());
      return cosmetics == null ? "royal" : cosmetics.bodyModel();
    }
  }

  public boolean isHeadAccessory(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (!this.isEnabled(abstractClientPlayerEntity)) {
      return false;
    } else if (abstractClientPlayerEntity == this.instance.player) {
      return this.headAccessorySetting.is("Корона");
    } else {
      CosmeticStateManager.Cosmetics cosmetics =
          this.cosmeticStateManager.computeCosmetics(
              abstractClientPlayerEntity.getGameProfile().name());
      return cosmetics != null && cosmetics.crown();
    }
  }

  private String is() {
    if (this.headAccessorySetting.is("Корона")) {
      return "crown";
    }
    return this.headAccessorySetting.is("Шапка") ? "hat" : "none";
  }

  public boolean isHeadAccessoryForHeadAccessorySetting(
      AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (!this.isEnabled(abstractClientPlayerEntity)) {
      return false;
    } else if (abstractClientPlayerEntity == this.instance.player) {
      return this.headAccessorySetting.is("Шапка");
    } else {
      CosmeticStateManager.Cosmetics cosmetics =
          this.cosmeticStateManager.computeCosmetics(
              abstractClientPlayerEntity.getGameProfile().name());
      return cosmetics != null && cosmetics.hat();
    }
  }

  private String isForBodyModelSetting() {
    if (this.bodyModelSetting.is("Кагуне Канэки")) {
      return "kagune";
    }
    return this.bodyModelSetting.is("Крылья Серафима") ? "seraph" : "royal";
  }

  public boolean isEnabledForGoatSetting(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (this.isEnabled(abstractClientPlayerEntity)
        && abstractClientPlayerEntity == this.instance.player) {
      if (this.goatSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  public boolean isEnabledForWingsSetting() {
    if (this.isEnabled()) {
      if (this.wingsSetting.getValue()) {
        return true;
      }
    }
    return false;
  }

  private float getAbilitiesWithAbstractClientPlayerEntity(
      AbstractClientPlayerEntity abstractClientPlayerEntity) {
    boolean flying = abstractClientPlayerEntity.getAbilities().flying;
    boolean swimming = abstractClientPlayerEntity.isSwimming();
    boolean flag = !abstractClientPlayerEntity.getEquippedStack(EquipmentSlot.HEAD).isEmpty();
    if (abstractClientPlayerEntity.isInSneakingPose() && !flying && !swimming) {
      return flag ? 0.38F : 0.28F;
    } else {
      return flag ? 0.48F : 0.34F;
    }
  }

  public void getAbilities(AbstractClientPlayerEntity abstractClientPlayerEntity, boolean flag) {
    if (!flag && !abstractClientPlayerEntity.getAbilities().flying) {
    } else {
    }
    String text = this.is(abstractClientPlayerEntity);
    if (!"kagune".equals(text) && !"seraph".equals(text)) {
      ;
    }
  }
}
