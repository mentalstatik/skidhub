package water.client.module.features;

import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import water.client.internal.ModeSetting;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class FakeRolesModule extends FeatureModule {
  public static FakeRolesModule INSTANCE;
  private final ModeSetting roleSetting =
      new ModeSetting("Role", "None", "None", "SRMOD", "MEDIA", "SRADMIN");

  public FakeRolesModule() {
    super("FakeRoles", FeatureCategory.DONUT);
    INSTANCE = this;
    this.addSetting(this.roleSetting);
  }

  public static boolean isActive() {
    SpawnerProtectModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      FakeRolesModule fakeRolesModule = INSTANCE;
      if (!fakeRolesModule.roleSetting.equalsIgnoreCase("None")
          && instance != null
          && instance.player != null) {
        return true;
      }
    }
    return false;
  }

  public static String isActiveForRoleSetting() {
    String text;
    if (!isActive()) {
      text = null;
    } else {
      FakeRolesModule fakeRolesModule = INSTANCE;
      text = fakeRolesModule.roleSetting.getValue();
    }
    return text;
  }

  public static String getSession() {
    SpawnerProtectModule.ensureInitialized();
    return instance != null && instance.getSession() != null
        ? instance.getSession().getUsername()
        : null;
  }

  public static Text getAppend(Text text) {
    SpawnerProtectModule.ensureInitialized();
    if (isActive() && text != null) {
      String string = getSession();
      if (string != null && !string.isBlank()) {
        String string2 = text.getString();
        if (!string2.contains(string)) {
          return text;
        }
        Text text2 = computeHashCodeForRoleSetting(string);
        int intValue = string2.indexOf(string);
        MutableText mutableText = Text.empty();
        if (intValue > 0) {
          mutableText.append(Text.literal(string2.substring(0, intValue)));
        }
        mutableText.append(text2);
        int intValue2 = intValue + string.length();
        if (intValue2 < string2.length()) {
          mutableText.append(Text.literal(string2.substring(intValue2)));
        }
        return mutableText;
      } else {
        return text;
      }
    } else {
      return text;
    }
  }

  public static Text isActive(String string) {
    SpawnerProtectModule.ensureInitialized();
    Text text;
    if (isActive() && string != null) {
      text = computeHashCodeForRoleSetting(string);
    } else {
      text = null;
    }
    return text;
  }

  public static String getPrefixedNameString() {
    SpawnerProtectModule.ensureInitialized();
    if (!isActive()) {
      return null;
    }
    String string = getSession();
    if (string == null) {
      return null;
    }
    Text text = computeHashCodeForRoleSetting(string);
    return text.getString();
  }

  public static Style isActiveForRoleNameStyle() {
    SpawnerProtectModule.ensureInitialized();
    if (!isActive()) {
      return Style.EMPTY;
    }
    FakeRolesModule fakeRolesModule = INSTANCE;
    String value = fakeRolesModule.roleSetting.getValue();
    Style style;
    switch (value) {
      case "SRMOD":
        style = withBold(5635925);
        break;
      case "MEDIA":
        style = withBold(16733695);
        break;
      case "SRADMIN":
        style = withBold(16733525);
        break;
      default:
        style = Style.EMPTY;
    }
    return style;
  }

  public static Style isActiveAndFromRgb() {
    return isActive()
        ? Style.EMPTY.withColor(TextColor.fromRgb(8355711)).withBold(false)
        : Style.EMPTY;
  }

  public static Style getRolePrefixStyleForChar(int intValue) {
    SpawnerProtectModule.ensureInitialized();
    return intValue != 91 && intValue != 93 && !Character.isWhitespace(intValue)
        ? isActiveForRoleNameStyle()
        : isActiveAndFromRgb();
  }

  public static Style getRoleNameStyle() {
    SpawnerProtectModule.ensureInitialized();
    if (!isActive()) {
      return Style.EMPTY;
    }
    FakeRolesModule fakeRolesModule = INSTANCE;
    String value = fakeRolesModule.roleSetting.getValue();
    Style style;
    switch (value) {
      case "SRMOD":
        style = withBold(5635925);
        break;
      case "MEDIA":
        style = Style.EMPTY.withColor(TextColor.fromRgb(16777215)).withBold(false);
        break;
      case "SRADMIN":
        style = withBold(16733525);
        break;
      default:
        style = Style.EMPTY;
    }
    return style;
  }

  public static String getRolePrefixString() {
    SpawnerProtectModule.ensureInitialized();
    if (!isActive()) {
      return null;
    }
    FakeRolesModule fakeRolesModule = INSTANCE;
    String value = fakeRolesModule.roleSetting.getValue();
    String text;
    switch (value) {
      case "SRMOD":
        text = "[SR.MOD] ";
        break;
      case "MEDIA":
        text = "[MEDIA] ";
        break;
      case "SRADMIN":
        text = "[SR.ADMIN] ";
        break;
      default:
        text = null;
    }
    return text;
  }

  private static Text computeHashCodeForRoleSetting(String string) {
    FakeRolesModule fakeRolesModule = INSTANCE;
    String value = fakeRolesModule.roleSetting.getValue();
    SpawnerProtectModule.ensureInitialized();
    Text text;
    switch (value) {
      case "SRMOD":
        String string2 = string;
        text = empty(string2);
        break;
      case "MEDIA":
        String string3 = string;
        text = emptyWithString(string3);
        break;
      case "SRADMIN":
        String string4 = string;
        text = emptyAndBold(string4);
        break;
      default:
        text = Text.literal(string);
    }
    return text;
  }

  private static Text empty(String string) {
    MutableText mutableText = Text.empty();
    Style style = withBold(5635925);
    setStyle(mutableText, "SR.MOD", style);
    mutableText.append(Text.literal(string).setStyle(getRoleNameStyle()));
    return mutableText;
  }

  private static Text emptyWithString(String string) {
    MutableText mutableText = Text.empty();
    Style style = withBold(16733695);
    setStyle(mutableText, "MEDIA", style);
    mutableText.append(Text.literal(string).setStyle(getRoleNameStyle()));
    return mutableText;
  }

  private static Text emptyAndBold(String string) {
    MutableText mutableText = Text.empty();
    Style style = withBold(16733525);
    setStyle(mutableText, "SR.ADMIN", style);
    mutableText.append(Text.literal(string).setStyle(getRoleNameStyle()));
    return mutableText;
  }

  private static void setStyle(MutableText mutableText, String string, Style style) {
    Style style2 = Style.EMPTY.withColor(TextColor.fromRgb(8355711)).withBold(false);
    mutableText.append(Text.literal("[").setStyle(style2));
    mutableText.append(Text.literal(string).setStyle(style));
    mutableText.append(Text.literal("] ").setStyle(style2));
  }

  private static Style withBold(int rgb) {
    return Style.EMPTY.withColor(TextColor.fromRgb(rgb)).withBold(true);
  }
}
