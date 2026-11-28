package water.client.internal;

import java.util.List;
import water.client.legacy.LegacyModule;

public record SharedSettingState(
    String type,
    String name,
    String value,
    float fraction,
    int rgb,
    boolean open,
    List<String> options,
    int selectedMask,
    int alpha) {
  public static List<SharedSettingState> of(LegacyModule legacyModule, List<?> list) {
    return List.of();
  }

  public String type() {
    return this.type;
  }

  public String name() {
    return this.name;
  }

  public String value() {
    return this.value;
  }

  public float fraction() {
    return this.fraction;
  }

  public int rgb() {
    return this.rgb;
  }

  public boolean open() {
    return this.open;
  }

  public List<String> options() {
    return this.options;
  }

  public int selectedMask() {
    return this.selectedMask;
  }

  public int alpha() {
    return this.alpha;
  }
}
