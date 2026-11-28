package water.client.module.features;

import java.util.Locale;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import water.client.internal.FakeRank;
import water.client.internal.FakeRanksConfig;
import water.client.internal.FakeRanksInitializer;
import water.client.internal.ModeSetting;
import water.client.internal.SettingValue;
import water.client.internal.StaffBadge;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FakeTierModule extends FeatureModule {
  private final SettingValue<String> nameSetting;
  private final ModeSetting rankSetting;
  private final ModeSetting staffSetting;
  private final SettingValue<Boolean> mediaSetting;
  private final SettingValue<Boolean> tierModsSetting;
  private final SettingValue<Boolean> skinStealSetting;
  private final SettingValue<Boolean> chatPrefixSetting;
  private final SettingValue<Boolean> nametagSetting;
  private String msdfFont;
  private FakeRank fakeRank;
  private StaffBadge staffBadge;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;

  public FakeTierModule() {
    SpawnerProtectModule.ensureInitialized();
    super("Fake Tier", FeatureCategory.DONUT);
    this.nameSetting =
        new SettingValue<>(
            "Name", getFakeRanksConfig().customName == null ? "" : getFakeRanksConfig().customName);
    FakeRank rank = getFakeRanksConfig().rank;
    this.rankSetting = new ModeSetting("Rank", computeString(rank), "None", "+", "++", "+++");
    StaffBadge staffBadge2 = getFakeRanksConfig().staffBadge;
    this.staffSetting =
        new ModeSetting("Staff", computeString(staffBadge2), "None", "Staff", "Dev", "Owner");
    this.mediaSetting = new SettingValue<>("Media", getFakeRanksConfig().mediaEnabled);
    this.tierModsSetting = new SettingValue<>("Tier Mods", getFakeRanksConfig().tierTagsEnabled);
    this.skinStealSetting = new SettingValue<>("Skin Steal", getFakeRanksConfig().skinStealEnabled);
    this.chatPrefixSetting =
        new SettingValue<>("Chat Prefix", getFakeRanksConfig().chatPrefixEnabled);
    this.nametagSetting = new SettingValue<>("Nametag", getFakeRanksConfig().nametagEnabled);
    Object value = null;
    this.msdfFont = (String) value;
    Object value2 = null;
    this.fakeRank = (FakeRank) value2;
    Object value3 = null;
    this.staffBadge = (StaffBadge) value3;
    this.addSetting(this.nameSetting);
    this.addSetting(this.rankSetting);
    this.addSetting(this.staffSetting);
    this.addSetting(this.mediaSetting);
    this.addSetting(this.tierModsSetting);
    this.addSetting(this.skinStealSetting);
    this.addSetting(this.chatPrefixSetting);
    this.addSetting(this.nametagSetting);
    this.computeHashCode();
    FakeRanksInitializer.getFakeRanksConfig();
  }

  @Override
  public void onEnable() {
    this.getFakeRanksConfig(true);
  }

  @Override
  public void onDisable() {
    FakeRanksInitializer.getFakeRanksConfig();
  }

  @Override
  public ItemStack getModuleIcon() {
    return new ItemStack(Items.NAME_TAG);
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (this.isEnabled()) {
      this.getFakeRanksConfig(false);
    }
  }

  @Override
  public void onBindPressed() {
    this.toggle();
  }

  private void getFakeRanksConfig(boolean flag) {
    boolean flag2;
    SpawnerProtectModule.ensureInitialized();
    FakeRanksConfig fakeRanksConfig = FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig();
    String text;
    if (this.nameSetting.getValue() == null) {
      text = "";
    } else {
      text = this.nameSetting.getValue().trim();
    }
    String customName;
    FakeRank rank;
    StaffBadge staffBadge2;
    label44:
    {
      customName = text;
      Object value = this.rankSetting.getValue();
      String text2 = (String) value;
      rank = computeHashCodeForPLUS_PLUS_PLUS(text2);
      value = this.staffSetting.getValue();
      String text3 = (String) value;
      staffBadge2 = computeHashCodeForDEV(text3);
      if (!flag) {
        if (customName.equals(this.msdfFont)) {
          if (rank == this.fakeRank) {
            if (staffBadge2 == this.staffBadge) {
              boolean value2 = this.mediaSetting.getValue();
              if (value2 == this.enabled) {
                boolean value3 = this.tierModsSetting.getValue();
                if (value3 == this.primaryEnabled) {
                  boolean value4 = this.skinStealSetting.getValue();
                  if (value4 == this.secondaryEnabled) {
                    boolean value5 = this.chatPrefixSetting.getValue();
                    if (value5 == this.tertiaryEnabled) {
                      boolean value6 = this.nametagSetting.getValue();
                      if (value6 == this.quaternaryEnabled) {
                        flag2 = false;
                        break label44;
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      flag2 = true;
    }
    boolean flag3 = flag2;
    fakeRanksConfig.enabled = true;
    fakeRanksConfig.customName = customName;
    fakeRanksConfig.rank = rank;
    fakeRanksConfig.staffBadge = staffBadge2;
    fakeRanksConfig.mediaEnabled = this.mediaSetting.getValue();
    fakeRanksConfig.tierTagsEnabled = this.tierModsSetting.getValue();
    fakeRanksConfig.skinStealEnabled = this.skinStealSetting.getValue();
    fakeRanksConfig.chatPrefixEnabled = this.chatPrefixSetting.getValue();
    fakeRanksConfig.nametagEnabled = this.nametagSetting.getValue();
    if (flag3) {
      label30:
      {
        fakeRanksConfig.getParent();
        FakeRanksInitializer.FAKE_RANK_FORMATTER.resetMutableText();
        if (customName.equals(this.msdfFont)) {
          boolean value7 = this.skinStealSetting.getValue();
          if (value7 == this.secondaryEnabled && !flag) {
            break label30;
          }
        }
        FakeRanksInitializer.FAKE_RANK_FORMATTER.getSessionForPlayerSkinCache();
      }
      this.computeHashCode();
    }
  }

  private void computeHashCode() {
    SpawnerProtectModule.ensureInitialized();
    String text;
    if (this.nameSetting.getValue() == null) {
      text = "";
    } else {
      text = this.nameSetting.getValue().trim();
    }
    this.msdfFont = text;
    Object value = this.rankSetting.getValue();
    String text2 = (String) value;
    this.fakeRank = computeHashCodeForPLUS_PLUS_PLUS(text2);
    value = this.staffSetting.getValue();
    String text3 = (String) value;
    this.staffBadge = computeHashCodeForDEV(text3);
    boolean value2 = this.mediaSetting.getValue();
    this.enabled = value2;
    boolean value3 = this.tierModsSetting.getValue();
    this.primaryEnabled = value3;
    boolean value4 = this.skinStealSetting.getValue();
    this.secondaryEnabled = value4;
    boolean value5 = this.chatPrefixSetting.getValue();
    this.tertiaryEnabled = value5;
    boolean value6 = this.nametagSetting.getValue();
    this.quaternaryEnabled = value6;
  }

  private static FakeRanksConfig getFakeRanksConfig() {
    return FakeRanksInitializer.FAKE_RANK_FORMATTER.getFakeRanksConfig();
  }

  private static String computeString(FakeRank rank) {
    SpawnerProtectModule.ensureInitialized();
    String text;
    switch (rank == null ? FakeRank.NONE : rank) {
      case NONE:
        text = "None";
        break;
      case PLUS:
        text = "+";
        break;
      case PLUS_PLUS:
        text = "++";
        break;
      case PLUS_PLUS_PLUS:
        text = "+++";
        break;
      default:
        throw new MatchException(null, null);
    }
    return text;
  }

  private static FakeRank computeHashCodeForPLUS_PLUS_PLUS(String text) {
    SpawnerProtectModule.ensureInitialized();
    FakeRank fakeRank2;
    switch (text == null ? "None" : text.trim()) {
      case "+":
        fakeRank2 = FakeRank.PLUS;
        break;
      case "++":
        fakeRank2 = FakeRank.PLUS_PLUS;
        break;
      case "+++":
        fakeRank2 = FakeRank.PLUS_PLUS_PLUS;
        break;
      default:
        fakeRank2 = FakeRank.NONE;
    }
    return fakeRank2;
  }

  private static String computeString(StaffBadge staffBadge2) {
    SpawnerProtectModule.ensureInitialized();
    String text;
    switch (staffBadge2 == null ? StaffBadge.NONE : staffBadge2) {
      case NONE:
        text = "None";
        break;
      case STAFF:
        text = "Staff";
        break;
      case DEV:
        text = "Dev";
        break;
      case OWNER:
        text = "Owner";
        break;
      default:
        throw new MatchException(null, null);
    }
    return text;
  }

  private static StaffBadge computeHashCodeForDEV(String text) {
    SpawnerProtectModule.ensureInitialized();
    StaffBadge staffBadge2;
    switch (text == null ? "None" : text.trim().toLowerCase(Locale.ROOT)) {
      case "staff":
        staffBadge2 = StaffBadge.STAFF;
        break;
      case "dev":
        staffBadge2 = StaffBadge.DEV;
        break;
      case "owner":
        staffBadge2 = StaffBadge.OWNER;
        break;
      default:
        staffBadge2 = StaffBadge.NONE;
    }
    return staffBadge2;
  }
}
