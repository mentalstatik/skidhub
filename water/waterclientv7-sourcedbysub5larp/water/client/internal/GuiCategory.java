package water.client.internal;

public enum GuiCategory {
  COMBAT,
  RENDER,
  BASEFINDING,
  MISC,
  CLIENT,
  SETTINGS;

  public String getDisplayName() {
    return this == BASEFINDING
        ? "Base Hunting"
        : this.name().charAt(0) + this.name().substring(1).toLowerCase();
  }

  public String getIconGlyph() {
    String text;
    switch (this) {
      case COMBAT:
        text = "a";
        break;
      case RENDER:
        text = "p";
        break;
      case BASEFINDING:
        text = "d";
        break;
      case MISC:
        text = "r";
        break;
      case CLIENT:
        text = "j";
        break;
      case SETTINGS:
        text = "B";
        break;
      default:
        throw new MatchException(null, null);
    }
    return text;
  }

  public static void ensureInitialized() {}
}
