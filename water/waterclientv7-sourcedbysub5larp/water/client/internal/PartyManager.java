package water.client.internal;

import com.google.gson.JsonObject;
import dev.wateroffline.OfflinePolicy;
import java.io.ByteArrayOutputStream;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;
import water.client.module.FeatureModule;

public final class PartyManager {
  private volatile String string;

  public static final PartyManager INSTANCE = new PartyManager();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(5L)).build();
  private final AtomicReference<PartyState> partyStates =
      new AtomicReference<>(PartyState.INSTANCE);
  private final Map<String, PartyInvitation> partyInvitationsByString = new ConcurrentHashMap<>();
  private final CopyOnWriteArrayList<PartyMarker> partyMarkers = new CopyOnWriteArrayList<>();
  private final StringBuilder stringBuilder = new StringBuilder();
  private final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
  private final AtomicInteger atomicInteger = new AtomicInteger();
  private ScheduledExecutorService scheduledExecutorService;
  private volatile ExecutorService executorService;
  private volatile WebSocket webSocket;
  private volatile boolean enabled;
  private volatile boolean primaryEnabled;
  private volatile PartyVoiceListener partyVoiceListener;
  private volatile PartyMarkerListener partyMarkerListener;
  private volatile int count;
  private volatile boolean secondaryEnabled;
  private volatile boolean tertiaryEnabled;

  private volatile String primaryString;

  private PartyManager() {
    this.primaryString = "";
  }

  public synchronized void start() {
    if (this.scheduledExecutorService == null) {
      this.scheduledExecutorService =
          Executors.newSingleThreadScheduledExecutor(
              runnable -> {
                Thread thread = new Thread(runnable, "waterclient-party");
                thread.setDaemon(true);
                return thread;
              });
      this.executorService =
          Executors.newSingleThreadExecutor(
              runnable2 -> {
                Thread thread2 = new Thread(runnable2, "waterclient-party-tx");
                thread2.setDaemon(true);
                return thread2;
              });
      this.scheduledExecutorService.scheduleWithFixedDelay(
          this::initializeForPartyManager, 0L, 5L, TimeUnit.SECONDS);
    }
  }

  public PartyState getPartyState() {
    return this.partyStates.get();
  }

  public boolean create(String text) {
    String value = text;
    Consumer consumer = value2 -> ((com.google.gson.JsonObject) value2).addProperty("name", value);
    return this.canAddProperty("create", consumer);
  }

  public synchronized void initialize() {}

  public boolean isEnabled() {
    return this.enabled;
  }

  public void setLocalColor(int count2, boolean secondaryEnabled2) {
    this.count = count2;
    this.secondaryEnabled = secondaryEnabled2;
    this.tertiaryEnabled = true;
    boolean value = secondaryEnabled2;
    int value2 = count2;
    Consumer consumer =
        value3 -> {
          ((com.google.gson.JsonObject) value3).addProperty("color", value2);
          ((com.google.gson.JsonObject) value3).addProperty("rainbow", value);
        };
    this.canAddProperty("color", consumer);
    FeatureModule.ensureInitialized();
  }

  public void setPartyMarkerListener(PartyMarkerListener partyMarkerListener2) {
    this.partyMarkerListener = partyMarkerListener2;
  }

  public boolean respondInvite(String text, boolean flag) {
    this.partyInvitationsByString.remove(text);
    boolean value = flag;
    String value2 = text;
    Consumer consumer =
        value3 -> {
          ((com.google.gson.JsonObject) value3).addProperty("invite", value2);
          ((com.google.gson.JsonObject) value3).addProperty("accept", value);
        };
    return this.canAddProperty("invite_response", consumer);
  }

  private void initializeForPartyManager() {}

  public PartyInvitation computePartyInvitation(String text) {
    return this.partyInvitationsByString.get(text);
  }

  public boolean canAddProperty() {
    Object value = null;
    Consumer consumer = (Consumer) value;
    return this.canAddProperty("info", consumer);
  }

  private boolean submitReliable() {
    ExecutorService executorService2 = this.executorService;
    if (executorService2 == null) {
      return false;
    }
    try {
      executorService2.execute(() -> {});
      return true;
    } catch (Throwable failure) {
      return false;
    }
  }

  public void setPartyVoiceListener(PartyVoiceListener partyVoiceListener2) {
    this.partyVoiceListener = partyVoiceListener2;
  }

  public boolean kick(String text) {
    String value = text;
    Consumer consumer =
        value2 -> ((com.google.gson.JsonObject) value2).addProperty("target", value);
    return this.canAddProperty("kick", consumer);
  }

  public CopyOnWriteArrayList<PartyMarker> getPartyMarkers() {
    return this.partyMarkers;
  }

  private boolean canAddProperty(String value, Consumer consumer) {
    if (this.webSocket != null) {
      if (this.enabled) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("type", value);
        if (consumer != null) {
          consumer.accept(jsonObject);
        }
        jsonObject.toString();
        return this.submitReliable();
      }
    }
    return false;
  }

  public boolean sendPing(
      double doubleValue, double doubleValue2, double doubleValue3, String text, long longValue) {
    long value = longValue;
    String value2 = text;
    double value3 = doubleValue3;
    double value4 = doubleValue2;
    double value5 = doubleValue;
    Consumer consumer =
        value6 -> {
          ((com.google.gson.JsonObject) value6).addProperty("x", value5);
          ((com.google.gson.JsonObject) value6).addProperty("y", value4);
          ((com.google.gson.JsonObject) value6).addProperty("z", value3);
          ((com.google.gson.JsonObject) value6).addProperty("dim", value2);
          ((com.google.gson.JsonObject) value6).addProperty("ttl", value);
        };
    return this.canAddProperty("marker", consumer);
  }

  public boolean sendSpit(
      double doubleValue,
      double doubleValue2,
      double doubleValue3,
      double doubleValue4,
      double doubleValue5,
      double doubleValue6,
      String text) {
    String value = text;
    double value2 = doubleValue6;
    double value3 = doubleValue5;
    double value4 = doubleValue4;
    double value5 = doubleValue3;
    double value6 = doubleValue2;
    double value7 = doubleValue;
    Consumer consumer =
        value8 -> {
          ((com.google.gson.JsonObject) value8).addProperty("x", value7);
          ((com.google.gson.JsonObject) value8).addProperty("y", value6);
          ((com.google.gson.JsonObject) value8).addProperty("z", value5);
          ((com.google.gson.JsonObject) value8).addProperty("dx", value4);
          ((com.google.gson.JsonObject) value8).addProperty("dy", value3);
          ((com.google.gson.JsonObject) value8).addProperty("dz", value2);
          ((com.google.gson.JsonObject) value8).addProperty("dim", value);
        };
    return this.canAddProperty("spit", consumer);
  }

  public boolean sendChat(String text) {
    String value = text;
    Consumer consumer = value2 -> ((com.google.gson.JsonObject) value2).addProperty("text", value);
    return this.canAddProperty("chat", consumer);
  }

  public boolean inviteUser(String text) {
    String value = text;
    Consumer consumer =
        value2 -> ((com.google.gson.JsonObject) value2).addProperty("target", value);
    return this.canAddProperty("invite", consumer);
  }

  public boolean canAddPropertyForPartyManager() {
    Object value = null;
    Consumer consumer = (Consumer) value;
    return this.canAddProperty("leave", consumer);
  }

  public boolean primaryCanAddProperty() {
    Object value = null;
    Consumer consumer = (Consumer) value;
    return this.canAddProperty("disband", consumer);
  }

  public void sendVoice(byte[] bytes) {
    ExecutorService executorService2 = this.executorService;
    if (executorService2 != null) {
      if (this.webSocket != null) {
        if (this.enabled && bytes != null) {
          if (this.atomicInteger.get() >= 8) {
            return;
          }
          this.atomicInteger.incrementAndGet();
          ByteBuffer.wrap(bytes);
          try {
            executorService2.execute(() -> {});
          } catch (Throwable failure) {
            this.atomicInteger.decrementAndGet();
          }
          return;
        }
      }
    }
  }

  public static void ensureInitialized() {}

  private class SocketListener implements Listener {
    private final StringBuilder stringBuilder = new StringBuilder();

    SocketListener(PartyManager partyManager) {}

    @Override
    public void onOpen(WebSocket webSocket2) {}

    @Override
    public CompletionStage<?> onText(WebSocket webSocket2, CharSequence text, boolean flag) {
      return CompletableFuture.failedFuture(OfflinePolicy.denied());
    }

    @Override
    public CompletionStage<?> onBinary(WebSocket webSocket2, ByteBuffer byteBuffer, boolean flag) {
      return CompletableFuture.failedFuture(OfflinePolicy.denied());
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket2, int intValue, String text) {
      PartyManager value = PartyManager.this;
      value.enabled = false;
      PartyManager value2 = PartyManager.this;
      value2.primaryEnabled = false;
      Object value3 = null;
      PartyManager value4 = PartyManager.this;
      value4.webSocket = (WebSocket) value3;
      return null;
    }

    @Override
    public void onError(WebSocket webSocket2, Throwable throwable) {
      PartyManager value = PartyManager.this;
      value.enabled = false;
      PartyManager value2 = PartyManager.this;
      value2.primaryEnabled = false;
      Object value3 = null;
      PartyManager value4 = PartyManager.this;
      value4.webSocket = (WebSocket) value3;
    }
  }
}
