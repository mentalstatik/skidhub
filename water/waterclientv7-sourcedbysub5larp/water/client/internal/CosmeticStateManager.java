package water.client.internal;

import com.google.gson.Gson;
import dev.wateroffline.OfflinePolicy;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.time.Duration;
import java.util.Locale;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import water.client.module.FeatureModule;

public final class CosmeticStateManager {
  private volatile boolean enabled;

  private volatile WebSocket webSocket;

  private final Gson gson = new Gson();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
  private final AtomicBoolean atomicBoolean = new AtomicBoolean();
  private final AtomicBoolean primaryAtomicBoolean = new AtomicBoolean();
  private final StringBuilder stringBuilder = new StringBuilder();
  private final ConcurrentMap<String, CosmeticStateManager.Cosmetics> cosmeticssByString =
      new ConcurrentHashMap<>();

  private volatile String string;
  private volatile String primaryString;
  private volatile String secondaryString;
  private volatile boolean primaryEnabled;

  public CosmeticStateManager() {
    this.string = "";
    this.primaryString = "crown";
    this.secondaryString = "royal";
  }

  private String computeStringWithString(String text) {
    if (text == null) {
      return "";
    } else {
      return text.length() > 32 ? text.substring(0, 32) : text;
    }
  }

  public void applyCosmeticStateManager() {
    this.primaryInitialize();
  }

  public synchronized void initialize() {}

  public boolean matchesState() {
    return this.atomicBoolean.get();
  }

  public synchronized void initializeForCosmeticStateManager() {}

  private void primaryInitialize() {}

  public boolean matchesStateForPrimaryAtomicBoolean() {
    return this.primaryAtomicBoolean.get();
  }

  public void computeString(
      String text, String headAccessory2, boolean primaryEnabled2, String headAccessory3) {
    CosmeticStateManager cosmeticStateManager = this;
    this.string = this.computeString(text);
    cosmeticStateManager = this;
    this.primaryString = this.computeStringAndEqualsIgnoreCase(headAccessory2);
    this.primaryEnabled = primaryEnabled2;
    String text2;
    if (primaryEnabled2) {
      cosmeticStateManager = this;
      text2 = this.computeStringForCosmeticStateManager(headAccessory3);
    } else {
      text2 = "none";
    }
    this.secondaryString = text2;
    FeatureModule.ensureInitialized();
  }

  private String toLowerCase(String text) {
    return this.computeString(text).toLowerCase(Locale.ROOT);
  }

  private String computeStringAndEqualsIgnoreCase(String headAccessory2) {
    if ("crown".equalsIgnoreCase(headAccessory2)) {
      return "crown";
    } else {
      return "hat".equalsIgnoreCase(headAccessory2) ? "hat" : "none";
    }
  }

  private String computeStringForCosmeticStateManager(String headAccessory2) {
    if ("kagune".equalsIgnoreCase(headAccessory2)) {
      return "kagune";
    } else {
      return "seraph".equalsIgnoreCase(headAccessory2) ? "seraph" : "royal";
    }
  }

  public CosmeticStateManager.Cosmetics computeCosmetics(String text) {
    return this.cosmeticssByString.get(this.toLowerCase(text));
  }

  private String computeString(String text) {
    String text2 = text == null ? "" : text.trim();
    return this.computeStringWithString(text2);
  }

  public record Cosmetics(String name, String headAccessory, boolean wings, String bodyModel) {
    public boolean crown() {
      return "crown".equalsIgnoreCase(this.headAccessory);
    }

    public boolean hat() {
      return "hat".equalsIgnoreCase(this.headAccessory);
    }

    public String name() {
      return this.name;
    }

    public String headAccessory() {
      return this.headAccessory;
    }

    public boolean wings() {
      return this.wings;
    }

    public String bodyModel() {
      return this.bodyModel;
    }
  }

  private class SocketListener implements Listener {
    private final StringBuilder stringBuilder = new StringBuilder();

    SocketListener(CosmeticStateManager cosmeticStateManager) {}

    @Override
    public void onOpen(WebSocket webSocket2) {}

    @Override
    public CompletionStage<?> onText(WebSocket webSocket2, CharSequence text, boolean flag) {
      return CompletableFuture.failedFuture(OfflinePolicy.denied());
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket2, int intValue, String text) {
      CosmeticStateManager value = CosmeticStateManager.this;
      value.atomicBoolean.set(false);
      CosmeticStateManager value2 = CosmeticStateManager.this;
      value2.primaryAtomicBoolean.set(false);
      CosmeticStateManager value3 = CosmeticStateManager.this;
      value3.cosmeticssByString.clear();
      return null;
    }

    @Override
    public void onError(WebSocket webSocket2, Throwable throwable) {
      CosmeticStateManager value = CosmeticStateManager.this;
      value.atomicBoolean.set(false);
      CosmeticStateManager value2 = CosmeticStateManager.this;
      value2.primaryAtomicBoolean.set(false);
      CosmeticStateManager value3 = CosmeticStateManager.this;
      value3.cosmeticssByString.clear();
    }
  }
}
