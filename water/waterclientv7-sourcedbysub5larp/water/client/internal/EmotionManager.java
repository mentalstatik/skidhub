package water.client.internal;

import com.google.gson.Gson;
import dev.wateroffline.OfflinePolicy;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;

public final class EmotionManager {
  private final Gson gson = new Gson();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
  private final Map<String, EmotionState> specialElementRenderers = new ConcurrentHashMap<>();
  private final StringBuilder stringBuilder = new StringBuilder();
  private volatile WebSocket webSocket;
  private volatile boolean enabled;
  private volatile String string;
  private volatile String primaryString;
  private volatile String secondaryString;
  private volatile Emotion emotion;
  private volatile long timestamp;
  private volatile float amount;
  private volatile boolean primaryEnabled;

  public EmotionManager() {
    this.string = "";
    this.primaryString = "";
    this.secondaryString = "";
    this.amount = 1.0F;
  }

  public Map<String, EmotionState> getMap() {
    return new HashMap<>(this.specialElementRenderers);
  }

  private static String computeString(String text, int intValue) {
    return text == null
        ? ""
        : text.replace("§", "").trim().substring(0, Math.min(intValue, text.trim().length()));
  }

  public void initialize() {}

  public void initializeForEmotionManager() {}

  public boolean matchesState() {
    return this.webSocket != null;
  }

  public void primaryInitialize() {}

  public boolean isEnabled() {
    return this.enabled;
  }

  public void computeString(
      String text,
      String text2,
      String text3,
      Emotion emotion2,
      long timestamp2,
      float floatValue,
      boolean primaryEnabled2) {
    this.primaryString = computeString(text2, 32);
    this.string = computeString(text, 96);
    this.secondaryString = computeString(text3, 64);
    this.emotion = emotion2;
    this.timestamp = timestamp2;
    this.amount = Math.max(0.05F, floatValue);
    this.primaryEnabled = primaryEnabled2;
  }

  private class SocketListener implements Listener {
    private final StringBuilder stringBuilder = new StringBuilder();

    SocketListener(EmotionManager emotionManager) {}

    @Override
    public void onOpen(WebSocket webSocket2) {}

    @Override
    public CompletionStage<?> onText(WebSocket webSocket2, CharSequence text, boolean flag) {
      return CompletableFuture.failedFuture(OfflinePolicy.denied());
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket2, int intValue, String text) {
      Object value = null;
      EmotionManager value2 = EmotionManager.this;
      value2.webSocket = (WebSocket) value;
      EmotionManager value3 = EmotionManager.this;
      value3.enabled = false;
      EmotionManager value4 = EmotionManager.this;
      value4.specialElementRenderers.clear();
      return null;
    }

    @Override
    public void onError(WebSocket webSocket2, Throwable throwable) {
      Object value = null;
      EmotionManager value2 = EmotionManager.this;
      value2.webSocket = (WebSocket) value;
      EmotionManager value3 = EmotionManager.this;
      value3.enabled = false;
      EmotionManager value4 = EmotionManager.this;
      value4.specialElementRenderers.clear();
    }
  }
}
