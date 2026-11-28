package water.client.internal;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpClient.Redirect;
import java.time.Duration;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Util;
import water.client.module.FeatureCategory;

public final class CoordinateSnapperModule extends KeyActivatedModule {
  private static final Duration DURATION = Duration.ofSeconds(8L);
  private static final ItemStack icon = new ItemStack(Items.RECOVERY_COMPASS);
  private static final DateTimeFormatter DATE_TIME_FORMATTER =
      DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss z", Locale.ROOT);
  private static final HttpClient HTTP_CLIENT =
      HttpClient.newBuilder().connectTimeout(DURATION).followRedirects(Redirect.NORMAL).build();
  private final SettingValue<String> webhookSetting =
      new SettingValue<String>("Webhook", "") {
        private static final String c = "Webhook URL";

        @Override
        public boolean matchesName(String headAccessory) {
          return super.matchesName(headAccessory) || c.equalsIgnoreCase(headAccessory);
        }
      };
  private final SettingValue<Boolean> notificationSetting =
      new SettingValue<>("Notification", true);
  private volatile long updatedAtMillis;

  public CoordinateSnapperModule() {
    super("CoordSnapper", FeatureCategory.MISC);
    this.addSetting(this.webhookSetting);
    this.addSetting(this.notificationSetting);
  }

  @Override
  public void onActivationKeyPressed() {
    if (this.isEnabled() && instance.player != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      if (updatedAtMillis2 - this.updatedAtMillis >= 250L) {
        this.updatedAtMillis = updatedAtMillis2;
        Object value = this.webhookSetting.getValue();
        String text = (String) value;
        CoordinateSnapperModule coordinateSnapperModule = this;
        String stringWithString = this.computeStringWithString(text);
        coordinateSnapperModule = this;
        if (!coordinateSnapperModule.canCreate(stringWithString)) {
          coordinateSnapperModule = this;
          this.showNotification("Webhook invalid", "Set a Discord webhook URL.", -1002662);
        } else {
          coordinateSnapperModule = this;
          CoordinateSnapperModule.WebhookSnapshot blockX = this.getBlockX(stringWithString);
          var completableFuture =
              CompletableFuture.runAsync(
                  () -> {
                    this.initialize();
                  },
                  Util.getIoWorkerExecutor().named("coordsnapper-send"));
          completableFuture.whenComplete(
              (value2, throwable) -> {
                Throwable throwable2 = throwable;
                instance.execute(
                    () -> {
                      if (throwable2 != null) {
                        String cause = this.getCause(throwable2);
                        this.showNotification("Send failed", cause, -1938838);
                      } else {
                        String string = blockX.getString();
                        this.showNotification("Coords sent", string, -11152222);
                      }
                    });
              });
        }
      }
    }
  }

  private CoordinateSnapperModule.WebhookSnapshot getBlockX(String webhook2) {
    int blockX = instance.player.getBlockX();
    int blockY = instance.player.getBlockY();
    int blockZ = instance.player.getBlockZ();
    String string = instance.player.getName().getString();
    String currentServerEntry = this.getCurrentServerEntry();
    String time2 = DATE_TIME_FORMATTER.format(ZonedDateTime.now());
    String blank = this.isBlank(string);
    String skinRenderUrl2 = "https://mc-heads.net/body/" + blank;
    return new CoordinateSnapperModule.WebhookSnapshot(
        webhook2, string, blockX, blockY, blockZ, currentServerEntry, time2, skinRenderUrl2);
  }

  private void initialize() {}

  private String getCurrentServerEntry() {
    ServerInfo currentServerEntry = instance.getCurrentServerEntry();
    if (currentServerEntry != null
        && currentServerEntry.address != null
        && !currentServerEntry.address.isBlank()) {
      String address = currentServerEntry.address;
      String string = this.computeString(address);
      return string.isEmpty() ? "Singleplayer" : string;
    } else {
      return "Singleplayer";
    }
  }

  private String computeString(String text) {
    String text2 = text == null ? "" : text.trim().toLowerCase(Locale.ROOT);
    int intValue = text2.indexOf(47);
    if (intValue >= 0) {
      text2 = text2.substring(0, intValue);
    }
    int intValue2 = text2.indexOf(58);
    if (intValue2 >= 0) {
      text2 = text2.substring(0, intValue2);
    }
    return text2;
  }

  private String computeStringWithString(String text) {
    return text == null ? "" : text.trim();
  }

  private String isBlank(String text) {
    return text != null && !text.isBlank() ? text.trim() : "Steve";
  }

  private boolean canCreate(String text) {
    if (text.isEmpty()) {
      return false;
    }
    try {
      URI uri = URI.create(text);
      String scheme = uri.getScheme();
      String host = uri.getHost();
      String path = uri.getPath();
      return ("https".equalsIgnoreCase(scheme) || "http".equalsIgnoreCase(scheme))
          && host != null
          && !host.isBlank()
          && path != null
          && path.contains("/api/webhooks/");
    } catch (Exception failure) {
      return false;
    }
  }

  private void showNotification(String text, String text2, int intValue) {
    if (instance != null) {
      if (this.notificationSetting.getValue()) {
        int intValue2 = intValue;
        String text3 = text2;
        String text4 = text;
        instance.execute(() -> NotificationManager.INSTANCE.copy(text4, text3, icon, intValue2));
        return;
      }
    }
  }

  private String getCause(Throwable throwable) {
    Throwable throwable2 = throwable;
    while (throwable2.getCause() != null) {
      throwable2 = throwable2.getCause();
    }
    String message = throwable2.getMessage();
    String text;
    if (message != null && !message.isBlank()) {
      text = this.computeStringAndReplace(message);
    } else {
      text = throwable2.getClass().getSimpleName();
    }
    return text;
  }

  private String computeStringAndReplace(String text) {
    if (text == null) {
      return "";
    }
    String text2 = text.replace('\n', ' ').replace('\r', ' ').trim();
    return text2.length() <= 120 ? text2 : text2.substring(0, Math.max(0, 117)) + "...";
  }

  private record WebhookSnapshot(
      String webhook,
      String playerName,
      int x,
      int y,
      int z,
      String serverIp,
      String time,
      String skinRenderUrl) {
    private String getString() {
      return this.x + ", " + this.y + ", " + this.z;
    }

    public String webhook() {
      return this.webhook;
    }

    public String playerName() {
      return this.playerName;
    }

    public int x() {
      return this.x;
    }

    public int y() {
      return this.y;
    }

    public int z() {
      return this.z;
    }

    public String serverIp() {
      return this.serverIp;
    }

    public String time() {
      return this.time;
    }

    public String skinRenderUrl() {
      return this.skinRenderUrl;
    }
  }
}
