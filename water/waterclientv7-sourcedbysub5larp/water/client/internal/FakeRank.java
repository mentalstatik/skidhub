package water.client.internal;

import java.util.List;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public enum FakeRank {
  NONE("None", "", 16777215),
  PLUS("+", "+", 41727),
  PLUS_PLUS("++", "++", 41727),
  PLUS_PLUS_PLUS("+++", "+++", 41727);

  private static final List<FakeRank> FAKE_RANKS = List.of(values());
  private final String primaryString;
  private final String string;
  private final int rgb;
  private final boolean enabled;

  FakeRank(String primaryString2, String string2, int rgb2) {
    this.primaryString = primaryString2;
    this.string = string2;
    this.rgb = rgb2;
    this.enabled = false;
  }

  public FakeRank next() {
    return FAKE_RANKS.get((this.ordinal() + 1) % FAKE_RANKS.size());
  }

  public String buttonLabel() {
    return "Rank: " + this.primaryString;
  }

  public boolean visible() {
    return this != NONE;
  }

  public MutableText asText() {
    MutableText mutableText = Text.literal(this.string);
    Style style = Style.EMPTY.withColor(TextColor.fromRgb(this.rgb));
    return mutableText.setStyle(style.withBold(this.enabled));
  }

  public String asLegacy() {
    if (!this.visible()) {
      return "";
    }
    String append = HexTextColors.getAppend(this.rgb);
    String text = this.enabled ? "§l" : "";
    return append + text + this.string;
  }
  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
}
