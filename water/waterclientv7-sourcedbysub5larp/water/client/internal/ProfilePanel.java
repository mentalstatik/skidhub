package water.client.internal;

import net.minecraft.client.MinecraftClient;

public final class ProfilePanel {
  private static final ProfilePanel INSTANCE = new ProfilePanel();
  private String string;
  private String msdfFont;
  private boolean enabled;
  private boolean primaryEnabled;
  private long timestamp;
  private String msdfFontString;

  private ProfilePanel() {
    this.string = "";
    this.msdfFont = "";
  }

  public static ProfilePanel getINSTANCE() {
    return INSTANCE;
  }

  private void getWindow() {
    GuiShatterEffect.ensureInitialized();
    String stringForProfilePanel = this.getStringForProfilePanel();
    if (!stringForProfilePanel.equals(this.msdfFontString)) {
      this.msdfFontString = stringForProfilePanel;
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.getWindow() != null) {
        instance.getWindow().setTitle(stringForProfilePanel);
      }
    }
  }

  public String getStringForProfilePanel() {
    return "WaterClient v1.0  ❘  " + this.string;
  }

  public void getWindowForMsdfFont() {
    GuiShatterEffect.ensureInitialized();
    long longValue = System.currentTimeMillis();
    if (this.msdfFont.isEmpty()) {
      boolean primaryEnabled2 = this.primaryEnabled;
      this.msdfFont = getString(primaryEnabled2);
    }
    if (longValue >= this.timestamp) {
      if (this.enabled) {
        if (this.string.isEmpty()) {
          this.enabled = false;
          this.primaryEnabled = (!this.primaryEnabled);
          boolean primaryEnabled4 = this.primaryEnabled;
          this.msdfFont = getString(primaryEnabled4);
          this.timestamp = (longValue + 45L);
        } else {
          int intValue = Math.max(0, this.string.length() - 2);
          this.string = this.string.substring(0, intValue);
          this.timestamp = (longValue + 45L);
        }
      } else {
        if (this.string.equals(this.msdfFont)) {
          this.enabled = true;
          this.timestamp = (longValue + 4000L);
        } else {
          int length = this.string.length();
          if (length < this.msdfFont.length()) {
            this.string = this.msdfFont.substring(0, this.string.length() + 1);
          }
          this.timestamp = (longValue + 45L);
        }
      }
      this.getWindow();
    }
  }

  private static String getString() {
    try {
      return AccountProfile.getString("Guest");
    } catch (Throwable failure) {
      return "Guest";
    }
  }

  private static String getString(boolean flag) {
    GuiShatterEffect.ensureInitialized();
    if (flag) {
      int intValue = getCount();
      return intValue > 0 ? "UID " + intValue : getString() + "'s Profile";
    } else {
      return getString() + "'s Profile";
    }
  }

  private static int getCount() {
    try {
      return AccountProfile.max();
    } catch (Throwable failure) {
      return 0;
    }
  }
}
