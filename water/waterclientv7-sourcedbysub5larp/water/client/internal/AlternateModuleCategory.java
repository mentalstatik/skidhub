package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public enum AlternateModuleCategory {
  Combat("Combat", "a"),
  Render("Render", "c"),
  Misc("Misc", "h"),
  Donut("Donut", "d"),
  Client("Client", "g"),
  Favorite("Favorite", "n");

  private final String name;
  private final String icon;
  public TweenAnimation anim33 = new TweenAnimation();
  public TweenAnimation anim44 = new TweenAnimation();

  AlternateModuleCategory(String name2, String icon2) {
    this.name = name2;
    this.icon = icon2;
  }

  public String getIcon() {
    return this.icon;
  }

  public String getName() {
    return this.name;
  }
}
