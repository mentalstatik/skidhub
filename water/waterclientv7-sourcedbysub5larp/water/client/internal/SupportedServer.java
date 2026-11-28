package water.client.internal;

public enum SupportedServer {
  FT("FunTime", new String[] {"funtime"}),
  RW("ReallyWorld", new String[] {"reallyworld"}),
  HW("HolyWorld", new String[] {"holyworld", "hollyworld", "playhw"}),
  SATURN("Saturn-X", new String[] {"saturn-x", "saturnx"}),
  ST("Space Times", new String[] {"space-times", "spacetimes"});

  private final String display;
  private final String[] stringArray;

  SupportedServer(String display2, String[] stringArray2) {
    this.display = display2;
    this.stringArray = stringArray2;
  }

  boolean matches(String text, String text2, String text3) {
    String[] stringArray2 = this.stringArray;
    ServerModulePolicy.ensureInitialized();
    for (String text4 : stringArray2) {
      if (!text.isEmpty() && text.contains(text4)) {
        return true;
      }
      if (!text2.isEmpty() && text2.contains(text4)) {
        return true;
      }
      if (!text3.isEmpty() && text3.contains(text4)) {
        return true;
      }
    }
    return false;
  }

  public String display() {
    return this.display;
  }
}
