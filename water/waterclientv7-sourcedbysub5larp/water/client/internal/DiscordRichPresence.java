package water.client.internal;

import com.sun.jna.Structure;
import java.time.OffsetDateTime;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DiscordRichPresence extends Structure {
  public String largeImageKey;
  public String largeImageText;
  public String smallImageText;
  public String partyPrivacy;
  public long startTimestamp;
  public int instance;
  public String partyId;
  public int partySize;
  public long endTimestamp;
  public String details;
  public String joinSecret;
  public String spectateSecret;
  public String smallImageKey;
  public String matchSecret;
  public String state;
  public int partyMax;
  public String button_url_1;
  public String button_label_1;
  public String button_url_2;
  public String button_label_2;

  public DiscordRichPresence() {
    this.setStringEncoding("UTF-8");
  }

  @Override
  protected List<String> getFieldOrder() {
    DiscordImage.ensureInitialized();
    return Arrays.asList(
        "state",
        "details",
        "startTimestamp",
        "endTimestamp",
        "largeImageKey",
        "largeImageText",
        "smallImageKey",
        "smallImageText",
        "partyId",
        "partySize",
        "partyMax",
        "partyPrivacy",
        "matchSecret",
        "joinSecret",
        "spectateSecret",
        "button_label_1",
        "button_url_1",
        "button_label_2",
        "button_url_2",
        "instance");
  }

  public static class Builder {
    private final DiscordRichPresence discordRichPresence = new DiscordRichPresence();

    public DiscordRichPresence.Builder computeBuilderAndLength(String text) {
      DiscordImage.ensureInitialized();
      if (text != null && !text.isEmpty()) {
        this.discordRichPresence.state = text.substring(0, Math.min(text.length(), 18539));
      }
      return this;
    }

    public DiscordRichPresence getDiscordRichPresence() {
      return this.discordRichPresence;
    }

    public DiscordRichPresence.Builder getLabel(
        DiscordImage discordImage, DiscordImage discordImage2) {
      this.getLabel(Arrays.asList(discordImage, discordImage2));
      return this;
    }

    public DiscordRichPresence.Builder getLabel(DiscordImage discordImage) {
      return this.getLabel(Collections.singletonList(discordImage));
    }

    public DiscordRichPresence.Builder getLabel(List<DiscordImage> list) {
      DiscordImage.ensureInitialized();
      if (list != null && !list.isEmpty()) {
        int intValue = Math.min(list.size(), 2);
        this.discordRichPresence.button_label_1 = list.get(0).getLabel();
        this.discordRichPresence.button_url_1 = list.get(0).getUrl();
        if (intValue == 2) {
          this.discordRichPresence.button_label_2 = list.get(1).getLabel();
          this.discordRichPresence.button_url_2 = list.get(1).getUrl();
        }
      }
      return this;
    }

    public DiscordRichPresence.Builder computeBuilderAndMin(String text) {
      DiscordImage.ensureInitialized();
      if (text != null && !text.isEmpty()) {
        this.discordRichPresence.details = text.substring(0, Math.min(text.length(), 18539));
      }
      return this;
    }

    public DiscordRichPresence.Builder setEndTimestamp(long endTimestamp2) {
      this.discordRichPresence.endTimestamp = endTimestamp2;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilder(OffsetDateTime offsetDateTime) {
      this.discordRichPresence.endTimestamp = offsetDateTime.toEpochSecond();
      return this;
    }

    public DiscordRichPresence.Builder computeBuilder(boolean flag) {
      DiscordImage.ensureInitialized();
      if (this.discordRichPresence.button_label_1 != null) {
        if (this.discordRichPresence.button_label_1.isEmpty()) {
          return this;
        }
      }
      if (this.discordRichPresence.button_label_2 != null) {
        if (this.discordRichPresence.button_label_2.isEmpty()) {
          return this;
        }
      }
      this.discordRichPresence.instance = flag ? 1 : 0;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilder(
        String largeImageKey2, String largeImageText2) {
      this.discordRichPresence.largeImageKey = largeImageKey2;
      this.discordRichPresence.largeImageText = largeImageText2;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilder(String largeImageKey2) {
      return this.computeBuilder(largeImageKey2, "");
    }

    public DiscordRichPresence.Builder setStartTimestamp(long startTimestamp2) {
      this.discordRichPresence.startTimestamp = startTimestamp2;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilderWithOffsetDateTime(
        OffsetDateTime offsetDateTime) {
      this.discordRichPresence.startTimestamp = offsetDateTime.toEpochSecond();
      return this;
    }

    public DiscordRichPresence.Builder computeBuilderWithStringString(
        String smallImageKey2, String smallImageText2) {
      this.discordRichPresence.smallImageKey = smallImageKey2;
      this.discordRichPresence.smallImageText = smallImageText2;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilderWithString(String smallImageKey2) {
      return this.computeBuilderWithStringString(smallImageKey2, "");
    }

    public DiscordRichPresence.Builder computeBuilder(
        String matchSecret2, String joinSecret2, String spectateSecret2) {
      DiscordImage.ensureInitialized();
      if (this.discordRichPresence.button_label_1 != null) {
        if (this.discordRichPresence.button_label_1.isEmpty()) {
          return this;
        }
      }
      if (this.discordRichPresence.button_label_2 != null) {
        if (this.discordRichPresence.button_label_2.isEmpty()) {
          return this;
        }
      }
      this.discordRichPresence.matchSecret = matchSecret2;
      this.discordRichPresence.joinSecret = joinSecret2;
      this.discordRichPresence.spectateSecret = spectateSecret2;
      return this;
    }

    public DiscordRichPresence.Builder computeBuilderForButton_label_1(
        String joinSecret2, String spectateSecret2) {
      DiscordImage.ensureInitialized();
      if (this.discordRichPresence.button_label_1 != null) {
        if (this.discordRichPresence.button_label_1.isEmpty()) {
          return this;
        }
      }
      if (this.discordRichPresence.button_label_2 != null) {
        if (this.discordRichPresence.button_label_2.isEmpty()) {
          return this;
        }
      }
      this.discordRichPresence.joinSecret = joinSecret2;
      this.discordRichPresence.spectateSecret = spectateSecret2;
      return this;
    }
  }
}
