package water.client.legacy;

public enum LegacyCategory {
  COMBAT("Combat"),
  VISUALS("Render"),
  DISPLAY("Client"),
  UTILS("Misc"),
  DONUT("Donut"),
  EVENTS("Events"),
  THEMES("Themes");

  private final String displayName;

  LegacyCategory(String displayName2) {
    this.displayName = displayName2;
  }

  @Override
  public String toString() {
    return this.displayName;
  }

  public String getDisplayName() {
    return this.displayName;
  }
}
