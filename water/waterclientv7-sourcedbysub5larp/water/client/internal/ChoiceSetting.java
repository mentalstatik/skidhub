package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.item.ItemStack;

public final class ChoiceSetting extends SettingValue<String> {
  private final String value;
  private final List<ModeOption> modeOptions;
  private static final String c = "Choose";

  public ChoiceSetting(String name, String value2, ModeOption... modeOptionArray) {
    super(name, value2);
    this.value = value2;
    this.modeOptions = List.of(modeOptionArray);
  }

  public List<ModeOption> getModeOptions() {
    return this.modeOptions;
  }

  public List<ModeOption> computeList(String text) {
    String text2 = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    if (text2.isEmpty()) {
      return this.modeOptions;
    }
    ArrayList arrayList = new ArrayList();
    for (ModeOption modeOption : this.modeOptions) {
      String text3 = modeOption.value() == null ? "" : modeOption.value().toLowerCase(Locale.ROOT);
      String text4 = modeOption.label() == null ? "" : modeOption.label().toLowerCase(Locale.ROOT);
      if (text3.contains(text2) || text4.contains(text2)) {
        arrayList.add(modeOption);
      }
    }
    return arrayList;
  }

  public void setValue(String headAccessory) {
    if (headAccessory == null) {
      this.setValue();
    } else {
      for (ModeOption modeOption : this.modeOptions) {
        if (modeOption.value().equalsIgnoreCase(headAccessory)) {
          this.setValue(modeOption.value());
          return;
        }
      }
    }
  }

  public void setValue() {
    this.setValue(this.value);
  }

  public boolean matchesModeOption(ModeOption modeOption) {
    return modeOption != null
        && this.getValue() != null
        && modeOption.value().equalsIgnoreCase(this.getValue());
  }

  public ModeOption matchesModeOption() {
    for (ModeOption modeOption : this.modeOptions) {
      if (this.matchesModeOption(modeOption)) {
        return modeOption;
      }
    }
    ModeOption modeOption2;
    if (this.modeOptions.isEmpty()) {
      modeOption2 = null;
    } else {
      modeOption2 = this.modeOptions.getFirst();
    }
    return modeOption2;
  }

  public String matchesModeOptionForC() {
    ModeOption modeOption = this.matchesModeOption();
    return modeOption == null ? c : modeOption.label();
  }

  public ItemStack matchesModeOptionForIcon() {
    ModeOption modeOption = this.matchesModeOption();
    return modeOption == null ? ItemStack.EMPTY : modeOption.getPreviewStack();
  }
}
