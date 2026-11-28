package water.client.internal;

import java.util.List;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public enum StaffBadge {
  NONE("None", "", 16777215),
  STAFF("Staff", "★", 4980794),
  DEV("Dev", "★", 9699583),
  OWNER("Owner", "★", 41727);

  private static final List<StaffBadge> STAFF_BADGES = List.of(values());
  private final String primaryString;
  private final String string;
  private final int rgb;

  StaffBadge(String primaryString2, String string2, int rgb2) {
    this.primaryString = primaryString2;
    this.string = string2;
    this.rgb = rgb2;
  }

  public StaffBadge next() {
    return STAFF_BADGES.get((this.ordinal() + 1) % STAFF_BADGES.size());
  }

  public String buttonLabel() {
    return "Staff: " + this.primaryString;
  }

  public boolean visible() {
    return this != NONE;
  }

  public MutableText asText() {
    MutableText mutableText = Text.literal(this.string);
    return mutableText.setStyle(Style.EMPTY.withColor(TextColor.fromRgb(this.rgb)).withBold(false));
  }
}
