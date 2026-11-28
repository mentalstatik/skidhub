package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.net.http.HttpClient;
import java.time.Duration;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import water.client.module.FeatureModule;

public final class IrcManager {
  public static final IrcManager INSTANCE = new IrcManager();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(1L)).build();
  private final AtomicLong atomicLong = new AtomicLong(0L);
  private ScheduledExecutorService scheduledExecutorService;
  private volatile boolean enabled;
  private volatile boolean primaryEnabled;
  private volatile int count;
  private volatile IrcPrefixStyle ircPrefixStyle;
  private final Set<String> strings = ConcurrentHashMap.newKeySet();
  private volatile boolean secondaryEnabled;

  private IrcManager() {}

  public IrcPrefixStyle has() {
    IrcPrefixStyle.ensureInitialized();
    if (this.ircPrefixStyle == null) {
      this.hasAndAsJsonObject();
    }
    return this.ircPrefixStyle;
  }

  public synchronized void start() {
    IrcPrefixStyle.ensureInitialized();
    if (this.scheduledExecutorService == null) {
      this.hasAndAsJsonObject();
      this.atomicLong.set(0L);
      this.primaryEnabled = false;
      this.scheduledExecutorService =
          Executors.newSingleThreadScheduledExecutor(
              runnable -> {
                Thread thread = new Thread(runnable, "waterclient-irc");
                thread.setDaemon(true);
                return thread;
              });
      this.scheduledExecutorService.scheduleWithFixedDelay(
          this::initialize, 0L, 50L, TimeUnit.MILLISECONDS);
    }
  }

  public boolean isBlank(String text) {
    IrcPrefixStyle.ensureInitialized();
    if (text != null && !text.isBlank()) {
      this.hasForStrings();
      boolean flag = this.strings.remove(text.trim().toLowerCase());
      if (flag) {
        this.addProperty();
      }
      return flag;
    } else {
      return false;
    }
  }

  public boolean isBlankForStrings(String text) {
    IrcPrefixStyle.ensureInitialized();
    if (text != null && !text.isBlank()) {
      this.hasForStrings();
      boolean flag = this.strings.add(text.trim().toLowerCase());
      if (flag) {
        this.addProperty();
      }
      return flag;
    } else {
      return false;
    }
  }

  private void initialize() {}

  public synchronized void resetScheduledExecutorService() {
    IrcPrefixStyle.ensureInitialized();
    if (this.scheduledExecutorService != null) {
      this.scheduledExecutorService.shutdownNow();
      Object value = null;
      this.scheduledExecutorService = (ScheduledExecutorService) value;
      this.enabled = false;
      this.primaryEnabled = false;
      this.count = 0;
    }
  }

  public boolean isBlankWithString(String text) {
    IrcPrefixStyle.ensureInitialized();
    if (text != null && !text.isBlank()) {
      this.hasForStrings();
      return this.strings.contains(text.trim().toLowerCase());
    } else {
      return false;
    }
  }

  private void hasAndAsJsonObject() {
    IrcPrefixStyle.ensureInitialized();
    try {
      JsonObject asJsonObject = RepositoryStorage.getAsJsonObject("irc");
      this.ircPrefixStyle =
          (asJsonObject.has("prefix")
              ? IrcPrefixStyle.isBlank(asJsonObject.get("prefix").getAsString())
              : IrcPrefixStyle.NONE);
    } catch (Exception failure) {
      this.ircPrefixStyle = IrcPrefixStyle.NONE;
    }
  }

  private void addProperty() {
    this.hasForStrings();
    IrcPrefixStyle.ensureInitialized();
    JsonObject jsonElement = new JsonObject();
    String value;
    if (this.ircPrefixStyle == null) {
      value = IrcPrefixStyle.NONE.id();
    } else {
      value = this.ircPrefixStyle.id();
    }
    jsonElement.addProperty("prefix", value);
    JsonArray value2 = new JsonArray();
    for (String string : this.strings) {
      value2.add(string);
    }
    jsonElement.add("blocked", value2);
    RepositoryStorage.createDirectories("irc", jsonElement);
  }

  public boolean isEnabled() {
    return this.enabled;
  }

  public boolean matchesState() {
    return this.scheduledExecutorService != null;
  }

  public static MutableText applyPredefinedGradient() {
    return (MutableText) PaletteColors.applyPredefinedGradient("[IRC] ", "orange_white", false);
  }

  public void addProperty(IrcPrefixStyle ircPrefixStyle2) {
    IrcPrefixStyle.ensureInitialized();
    this.ircPrefixStyle = (ircPrefixStyle2 == null ? IrcPrefixStyle.NONE : ircPrefixStyle2);
    this.addProperty();
  }

  private void hasForStrings() {
    IrcPrefixStyle.ensureInitialized();
    if (!this.secondaryEnabled) {
      synchronized (this.strings) {
        if (!this.secondaryEnabled) {
          try {
            JsonObject asJsonObject = RepositoryStorage.getAsJsonObject("irc");
            if (asJsonObject.has("blocked") && asJsonObject.get("blocked").isJsonArray()) {
              for (JsonElement jsonElement : asJsonObject.getAsJsonArray("blocked")) {
                String text;
                if (jsonElement.isJsonPrimitive()
                    && !(text = jsonElement.getAsString().trim().toLowerCase()).isEmpty()) {
                  this.strings.add(text);
                }
              }
            }
          } catch (Exception failure) {
          }
          this.secondaryEnabled = true;
        }
      }
    }
  }

  public List<String> hasAndForStrings() {
    this.hasForStrings();
    IrcPrefixStyle.ensureInitialized();
    var arrayList = new ArrayList<>(new LinkedHashSet<>(this.strings));
    arrayList.sort(String.CASE_INSENSITIVE_ORDER);
    FeatureModule.ensureInitialized();
    return arrayList;
  }

  public String getSession() {
    IrcPrefixStyle.ensureInitialized();
    String string = AccountProfile.getString(null);
    if (string != null) {
      return string;
    }
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance.getSession() != null
            && instance.getSession().getUsername() != null
            && !instance.getSession().getUsername().isBlank()
        ? instance.getSession().getUsername()
        : "Player";
  }

  public void send(String text) {
    this.send(text, null);
  }

  public void send(String text, String text2) {
    IrcPrefixStyle.ensureInitialized();
    if (text != null && !text.isBlank()) {
      this.getSession();
      this.has().id();
      if (text2 == null) {
      } else {
        text2.trim();
      }
      Thread thread = new Thread(() -> {}, "waterclient-irc-send");
      thread.setDaemon(true);
      thread.start();
    }
  }

  public int getCount() {
    return this.count;
  }
}
