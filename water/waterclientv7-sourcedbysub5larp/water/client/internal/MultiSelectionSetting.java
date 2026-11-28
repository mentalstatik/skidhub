package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import net.minecraft.item.ItemStack;

public final class MultiSelectionSetting extends SettingValue<Set<String>> {
  private final List<ModeOption> modeOptions;

  public MultiSelectionSetting(String name, ModeOption... modeOptionArray) {
    super(name, new LinkedHashSet<>());
    this.modeOptions = List.of(modeOptionArray);
  }

  public void setValue(Set<String> value) {
    LinkedHashSet value2 = new LinkedHashSet();
    if (value != null) {
      for (String text : value) {
        if (text != null) {
          for (ModeOption modeOption : this.modeOptions) {
            if (modeOption.value().equalsIgnoreCase(text)) {
              value2.add(modeOption.value());
              break;
            }
          }
        }
      }
    }
    super.setValue(value2);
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

  public void remove(String headAccessory) {
    if (headAccessory != null) {
      var value = new LinkedHashSet<>(this.getValue());
      String text = null;
      for (ModeOption modeOption : this.modeOptions) {
        if (modeOption.value().equalsIgnoreCase(headAccessory)) {
          text = modeOption.value();
          break;
        }
      }
      if (text != null) {
        if (!value.add(text)) {
          value.remove(text);
        }
        this.setValue(value);
      }
    }
  }

  public void setValue() {
    if (!this.getValue().isEmpty()) {
      this.setValue(Collections.emptySet());
    }
  }

  public boolean matchesString(String headAccessory) {
    if (headAccessory == null) {
      return false;
    }
    for (String text : this.getValue()) {
      if (text.equalsIgnoreCase(headAccessory)) {
        return true;
      }
    }
    return false;
  }

  public boolean matchesString(ModeOption modeOption) {
    return modeOption != null && this.matchesString(modeOption.value());
  }

  public int getCount() {
    return this.getValue().size();
  }

  public List<ModeOption> matchesString() {
    ArrayList arrayList = new ArrayList();
    for (ModeOption modeOption : this.modeOptions) {
      if (this.matchesString(modeOption.value())) {
        arrayList.add(modeOption);
      }
    }
    return arrayList;
  }

  public String matchesStringAndFirst() {
    var list = this.matchesString();
    if (list.isEmpty()) {
      return "Choose";
    }
    ModeOption modeOption = list.getFirst();
    int intValue = list.size() - 1;
    return intValue > 0 ? modeOption.label() + " +" + intValue : modeOption.label();
  }

  public ItemStack matchesStringForIcon() {
    var list = this.matchesString();
    return list.isEmpty() ? ItemStack.EMPTY : list.getFirst().getPreviewStack();
  }
}
