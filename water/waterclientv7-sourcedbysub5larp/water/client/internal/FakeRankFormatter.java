package water.client.internal;

import java.util.Objects;
import java.util.UUID;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public class FakeRankFormatter {
  private final PlayerSkinCache playerSkinCache = new PlayerSkinCache();
  private FakeRanksConfig fakeRanksConfig;
  private MutableText mutableText;
  private MutableText primaryMutableText;
  private String primaryString;
  private String string;
  private FakeRank fakeRank;
  private StaffBadge staffBadge;
  private boolean enabled;
  private boolean primaryEnabled;
  private UUID uuid;

  public FakeRankFormatter() {
    this.fakeRanksConfig = FakeRanksConfig.getAddSuppressed();
    this.primaryString = "";
    this.string = "";
    this.fakeRank = FakeRank.NONE;
    this.staffBadge = StaffBadge.NONE;
  }

  public FakeRanksConfig getFakeRanksConfig() {
    return this.fakeRanksConfig;
  }

  public PlayerSkinCache getPlayerSkinCache() {
    return this.playerSkinCache;
  }

  public void getAddSuppressed() {
    this.fakeRanksConfig = FakeRanksConfig.getAddSuppressed();
    this.resetMutableText();
    this.getSessionForPlayerSkinCache();
  }

  public String getSession() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance.getSession() != null ? instance.getSession().getUsername() : "Player";
  }

  public String getSessionForCustomName() {
    String text2;
    if (this.fakeRanksConfig.customName == null) {
      text2 = "";
    } else {
      text2 = this.fakeRanksConfig.customName.trim();
    }
    return text2.isEmpty() ? this.getSession() : text2;
  }

  public boolean isEnabled() {
    return this.fakeRanksConfig.enabled;
  }

  public boolean canGameProfile(UUID uuid2) {
    MinecraftClient instance = MinecraftClient.getInstance();
    return uuid2 != null
        && instance.getGameProfile() != null
        && uuid2.equals(instance.getGameProfile().id());
  }

  public MutableText copy() {
    label11:
    {
      if (this.mutableText != null) {
        String sessionForCustomName = this.getSessionForCustomName();
        if (sessionForCustomName.equals(this.string)) {
          break label11;
        }
      }
      this.string = this.getSessionForCustomName();
      this.mutableText =
          Text.literal(this.string)
              .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215)).withBold(false));
    }
    return this.mutableText.copy();
  }

  public Text getSession(Text text2) {
    if (this.isEnabled() && text2 != null) {
      String string2 = text2.getString();
      String session = this.getSession();
      return !string2.equals(session) && !string2.equals(this.getSessionForCustomName())
          ? text2
          : this.copy();
    } else {
      return text2;
    }
  }

  public void getSessionWithString(String text2) {
    this.fakeRanksConfig.customName = this.getSession(text2);
  }

  public void getParent() {
    FakeRank fakeRank2;
    if (this.fakeRanksConfig.rank == null) {
      fakeRank2 = FakeRank.NONE;
    } else {
      fakeRank2 = this.fakeRanksConfig.rank;
    }
    this.fakeRanksConfig.rank = fakeRank2.next();
    this.fakeRanksConfig.getParent();
    this.resetMutableText();
  }

  public void getParentForStaffBadge() {
    StaffBadge staffBadge2;
    if (this.fakeRanksConfig.staffBadge == null) {
      staffBadge2 = StaffBadge.NONE;
    } else {
      staffBadge2 = this.fakeRanksConfig.staffBadge;
    }
    this.fakeRanksConfig.staffBadge = staffBadge2.next();
    this.fakeRanksConfig.getParent();
    this.resetMutableText();
  }

  public void getParentForFakeRanksConfig() {
    this.fakeRanksConfig.mediaEnabled = !this.fakeRanksConfig.mediaEnabled;
    this.fakeRanksConfig.getParent();
    this.resetMutableText();
  }

  public void getParentAndResetMutableText() {
    this.fakeRanksConfig.tierTagsEnabled = !this.fakeRanksConfig.tierTagsEnabled;
    this.fakeRanksConfig.getParent();
    this.resetMutableText();
    this.initialize();
  }

  public void updateCustomName(String text2) {
    this.getSessionWithString(text2);
    this.fakeRanksConfig.getParent();
    this.resetMutableText();
    this.getSessionForPlayerSkinCache();
    this.initialize();
  }

  public void getSessionForPlayerSkinCache() {
    if (this.fakeRanksConfig.enabled) {
      if (this.fakeRanksConfig.skinStealEnabled) {
        this.playerSkinCache.request(this.getSessionForCustomName());
        return;
      }
    }
  }

  public void initialize() {}

  public MutableText getSessionForPrimaryString() {
    FakeRank fakeRank2;
    if (this.fakeRanksConfig.rank == null) {
      fakeRank2 = FakeRank.NONE;
    } else {
      fakeRank2 = this.fakeRanksConfig.rank;
    }
    FakeRank fakeRank3 = fakeRank2;
    StaffBadge staffBadge2;
    if (this.fakeRanksConfig.staffBadge == null) {
      staffBadge2 = StaffBadge.NONE;
    } else {
      staffBadge2 = this.fakeRanksConfig.staffBadge;
    }
    StaffBadge staffBadge3 = staffBadge2;
    UUID uuid2 = this.playerSkinCache.getUuid();
    String session = this.getSession();
    String sessionForCustomName = this.getSessionForCustomName();
    if (this.primaryMutableText != null) {
      if (this.primaryString.equals(session)) {
        if (this.string.equals(sessionForCustomName)) {
          if (this.fakeRank == fakeRank3) {
            if (this.staffBadge == staffBadge3) {
              if (this.enabled == this.fakeRanksConfig.mediaEnabled) {
                if (this.primaryEnabled == this.fakeRanksConfig.tierTagsEnabled) {
                  if (Objects.equals(this.uuid, uuid2)) {
                    return this.primaryMutableText.copy();
                  }
                }
              }
            }
          }
        }
      }
    }
    MutableText mutableText2 =
        Text.literal(this.getSessionForCustomName())
            .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215)).withBold(false));
    if (this.fakeRanksConfig.tierTagsEnabled) {
      String sessionForCustomName2 = this.getSessionForCustomName();
      Text blank =
          TierTagCompatibility.isBlank(
              sessionForCustomName2, this.playerSkinCache.getUuid(), mutableText2);
      mutableText2 = blank.copy();
    }
    this.primaryString = session;
    this.string = sessionForCustomName;
    this.fakeRank = fakeRank3;
    this.staffBadge = staffBadge3;
    this.enabled = this.fakeRanksConfig.mediaEnabled;
    this.primaryEnabled = this.fakeRanksConfig.tierTagsEnabled;
    this.uuid = uuid2;
    MutableText mutableText3 = this.empty();
    Text text2 = mutableText2;
    this.primaryMutableText = this.copy(text2, sessionForCustomName, mutableText3);
    return this.primaryMutableText.copy();
  }

  public MutableText append(String string2) {
    return this.getSessionForPrimaryString()
        .append(Text.literal(": ").setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215))))
        .append(Text.literal(string2).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16777215))));
  }

  private String getSession(String text2) {
    String text3 = text2 == null ? "" : text2.trim();
    if (text3.isEmpty()) {
      return this.getSession();
    }
    StringBuilder builder = new StringBuilder();
    for (int index = 0; index < text3.length() && builder.length() < 16; index++) {
      char character = text3.charAt(index);
      if (Character.isLetterOrDigit(character) || character == '_') {
        builder.append(character);
      }
    }
    return builder.isEmpty() ? this.getSession() : builder.toString();
  }

  private MutableText empty() {
    MutableText mutableText2 = Text.empty();
    FakeRank fakeRank2;
    if (this.fakeRanksConfig.rank == null) {
      fakeRank2 = FakeRank.NONE;
    } else {
      fakeRank2 = this.fakeRanksConfig.rank;
    }
    FakeRank fakeRank3 = fakeRank2;
    if (fakeRank3.visible()) {
      mutableText2.append(fakeRank3.asText());
    }
    StaffBadge staffBadge2;
    if (this.fakeRanksConfig.staffBadge == null) {
      staffBadge2 = StaffBadge.NONE;
    } else {
      staffBadge2 = this.fakeRanksConfig.staffBadge;
    }
    StaffBadge staffBadge3 = staffBadge2;
    if (staffBadge3.visible()) {
      mutableText2.append(staffBadge3.asText());
    }
    if (this.fakeRanksConfig.mediaEnabled) {
      mutableText2.append(
          Text.literal("\ud83d\udcf9")
              .setStyle(Style.EMPTY.withColor(TextColor.fromRgb(16711907)).withBold(false)));
    }
    return mutableText2;
  }

  private MutableText copy(Text text2, String text3, MutableText mutableText2) {
    if (mutableText2.getString().isEmpty()) {
      return text2.copy();
    }
    FakeRankFormatter.FormattedName append2 = this.getAppend(text2, text3, mutableText2);
    return append2.replaced()
        ? append2.text()
        : Text.empty().append(mutableText2.copy()).append(text2.copy());
  }

  private FakeRankFormatter.FormattedName getAppend(
      Text text2, String text3, MutableText mutableText2) {
    String literalString = text2.getLiteralString();
    if (text3.equals(literalString)) {
      return new FakeRankFormatter.FormattedName(
          Text.empty().append(mutableText2.copy()).append(text2.copy()), true);
    }
    MutableText text4 = text2.getContent() == null ? Text.empty() : text2.copyContentOnly();
    text4.setStyle(text2.getStyle());
    boolean replaced2 = false;
    for (Text text5 : text2.getSiblings()) {
      FakeRankFormatter.FormattedName append2 = this.getAppend(text5, text3, mutableText2);
      text4.append(append2.text());
      replaced2 = replaced2 || append2.replaced();
    }
    return new FakeRankFormatter.FormattedName(text4, replaced2);
  }

  public void resetMutableText() {
    Object value = null;
    this.mutableText = (MutableText) value;
    Object value2 = null;
    this.primaryMutableText = (MutableText) value2;
  }

  private record FormattedName(MutableText text, boolean replaced) {
    public MutableText text() {
      return this.text;
    }

    public boolean replaced() {
      return this.replaced;
    }
  }
}
