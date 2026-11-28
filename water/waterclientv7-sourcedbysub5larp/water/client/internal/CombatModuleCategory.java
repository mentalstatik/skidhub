package water.client.internal;

public enum CombatModuleCategory {
  COMBAT(CombatText.computeString("Combat")),
  MISC(CombatText.computeString("Misc")),
  MACROS(CombatText.computeString("Macros")),
  DONUT(CombatText.computeString("Donut")),
  RENDER(CombatText.computeString("Render")),
  CLIENT(CombatText.computeString("Client"));

  public final CharSequence name;

  CombatModuleCategory(CharSequence name2) {
    this.name = name2;
  }
}
