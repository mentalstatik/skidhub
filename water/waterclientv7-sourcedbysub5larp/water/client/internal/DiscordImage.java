package water.client.internal;

import java.io.Serializable;

public class DiscordImage implements Serializable {
  private final String url;
  private final String label;

  protected DiscordImage(String label2, String url2) {
    this.label = label2;
    this.url = url2;
  }

  public static DiscordImage computeDiscordImage(String label2, String url2) {
    label2 = label2.substring(0, Math.min(label2.length(), 31));
    return new DiscordImage(label2, url2);
  }

  public String getLabel() {
    return this.label;
  }

  public String getUrl() {
    return this.url;
  }

  public static void ensureInitialized() {}
}
