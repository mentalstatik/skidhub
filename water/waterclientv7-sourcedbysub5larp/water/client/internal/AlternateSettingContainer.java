package water.client.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
public class AlternateSettingContainer {
  private final ArrayList<AlternateSetting> alternateSettings = new ArrayList<>();

  public final void addAll(AlternateSetting... alternateSettingArray) {
    this.alternateSettings.addAll(Arrays.asList(alternateSettingArray));
  }

  public final List<AlternateSetting> getSettingsForGUI() {
    return this.alternateSettings.stream()
        .filter(alternateSetting -> !alternateSetting.booleanValues.get())
        .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
  }

  public final List<AlternateSetting> getAlternateSettings() {
    return this.alternateSettings;
  }
}
