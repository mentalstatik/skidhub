package water.client.internal;

import com.google.gson.Gson;
import dev.wateroffline.OfflinePolicy;
import java.net.http.HttpClient;
import java.net.http.WebSocket;
import java.net.http.WebSocket.Listener;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.minecraft.util.math.Vec3d;
import water.client.module.FeatureModule;

public final class SharedGuiTransport {
  private final Gson gson = new Gson();
  private final HttpClient httpClient =
      HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(6L)).build();
  private final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
  private final AtomicBoolean primaryAtomicBoolean = new AtomicBoolean(false);
  private final StringBuilder stringBuilder = new StringBuilder();
  private final ConcurrentMap<String, SharedPlayerGuiState> specialElementRenderers =
      new ConcurrentHashMap<>();
  private volatile WebSocket webSocket;
  private volatile boolean enabled;
  private volatile String string;
  private volatile String primaryString;
  private volatile String secondaryString;
  private volatile String tertiaryString;
  private volatile double distance;
  private volatile double primaryDistance;
  private volatile double secondaryDistance;
  private volatile boolean primaryEnabled;
  private volatile Vec3d vec3D;
  private volatile float yaw;
  private volatile float pitch;
  private volatile String quaternaryString;
  private volatile int count;
  private volatile float amount;
  private volatile float primaryAmount;
  private volatile float secondaryAmount;
  private volatile float tertiaryAmount;
  private volatile String quinaryString;
  private volatile float quaternaryAmount;
  private volatile float quinaryAmount;
  private volatile float senaryAmount;
  private volatile List<SharedSettingState> sharedSettingStates;
  private volatile String senaryString;
  private volatile List<String> strings;
  private volatile String septenaryString;
  private volatile String octonaryString;
  private volatile GuiShatterState guiShatterState;
  private volatile SharedThemeState sharedThemeState;
  private volatile String nonaryString;
  private volatile float septenaryAmount;

  public SharedGuiTransport() {
    this.string = "";
    this.primaryString = "";
    this.secondaryString = "";
    this.tertiaryString = "";
    this.vec3D = Vec3d.ZERO;
    this.quaternaryString = "";
    this.quinaryString = "";
    this.sharedSettingStates = List.of();
    this.senaryString = "";
    this.strings = List.of();
    this.septenaryString = "";
    this.octonaryString = "";
    this.guiShatterState = GuiShatterState.INSTANCE;
    this.sharedThemeState = SharedThemeState.INSTANCE;
    this.nonaryString = "";
  }

  private String computeString(String text, int intValue) {
    WorldGuiRenderer.ensureInitialized();
    if (text == null) {
      return "";
    }
    String text2 = text.trim();
    return text2.length() > intValue ? text2.substring(0, intValue) : text2;
  }

  public void applySharedGuiTransport() {
    this.initializeForSharedGuiTransport();
  }

  public synchronized void acceptString(String text, int intValue) {}

  public boolean matchesState() {
    return this.atomicBoolean.get();
  }

  public synchronized void initialize() {}

  private void initializeForSharedGuiTransport() {}

  public boolean matchesStateForPrimaryAtomicBoolean() {
    return this.primaryAtomicBoolean.get();
  }

  public Map<String, SharedPlayerGuiState> getMap() {
    return new HashMap<>(this.specialElementRenderers);
  }

  public void computeString(
      String text,
      String text2,
      String text3,
      double distance2,
      double primaryDistance2,
      double secondaryDistance2,
      Vec3d vec3d,
      float yaw2,
      float pitch2,
      String text4,
      int count2,
      float amount2,
      float primaryAmount2,
      float secondaryAmount2,
      float tertiaryAmount2,
      String text5,
      float quaternaryAmount2,
      float quinaryAmount2,
      float senaryAmount2,
      List<SharedSettingState> list,
      String text6,
      List<String> list2,
      String text7,
      String text8,
      GuiShatterState guiShatterState2,
      SharedThemeState sharedThemeState2,
      String text9,
      float septenaryAmount2) {
    SharedGuiTransport sharedGuiTransport2 = this;
    this.primaryString = this.computeString(text, 48);
    sharedGuiTransport2 = this;
    this.secondaryString = this.computeString(text2, 32);
    String secondaryString2 = this.secondaryString;
    String primaryString2 = this.primaryString;
    sharedGuiTransport2 = this;
    this.string = this.isBlank(primaryString2, secondaryString2);
    sharedGuiTransport2 = this;
    this.tertiaryString = this.computeString(text3, 64);
    this.distance = distance2;
    WorldGuiRenderer.ensureInitialized();
    this.primaryDistance = primaryDistance2;
    this.secondaryDistance = secondaryDistance2;
    this.primaryEnabled = false;
    this.vec3D = (vec3d == null ? Vec3d.ZERO : vec3d);
    this.yaw = yaw2;
    this.pitch = pitch2;
    sharedGuiTransport2 = this;
    this.quaternaryString = this.computeString(text4, 32);
    this.count = count2;
    this.amount = amount2;
    this.primaryAmount = primaryAmount2;
    this.secondaryAmount = secondaryAmount2;
    this.tertiaryAmount = tertiaryAmount2;
    sharedGuiTransport2 = this;
    this.quinaryString = this.computeString(text5, 32);
    this.quaternaryAmount = quaternaryAmount2;
    this.quinaryAmount = quinaryAmount2;
    this.senaryAmount = senaryAmount2;
    this.sharedSettingStates = (list == null ? List.of() : list);
    sharedGuiTransport2 = this;
    this.senaryString = this.computeString(text6, 32);
    this.strings = (list2 == null ? List.of() : list2);
    sharedGuiTransport2 = this;
    this.septenaryString = this.computeString(text7, 24);
    sharedGuiTransport2 = this;
    this.octonaryString = this.computeString(text8, 160);
    this.guiShatterState = (guiShatterState2 == null ? GuiShatterState.INSTANCE : guiShatterState2);
    this.sharedThemeState =
        (sharedThemeState2 == null ? SharedThemeState.INSTANCE : sharedThemeState2);
    sharedGuiTransport2 = this;
    this.nonaryString = this.computeString(text9, 32);
    this.septenaryAmount = septenaryAmount2;
    FeatureModule.ensureInitialized();
  }

  private String isBlank(String text, String text2) {
    WorldGuiRenderer.ensureInitialized();
    return !text.isBlank() && !text2.isBlank() ? text + "|" + text2 : "";
  }

  public static final class SocketListener implements Listener {
    final SharedGuiTransport sharedGuiTransport;

    private SocketListener(SharedGuiTransport sharedGuiTransport2) {
      this.sharedGuiTransport = sharedGuiTransport2;
    }

    @Override
    public void onOpen(WebSocket webSocket2) {}

    @Override
    public CompletionStage<?> onText(WebSocket webSocket2, CharSequence text, boolean flag) {
      return CompletableFuture.failedFuture(OfflinePolicy.denied());
    }

    @Override
    public void onError(WebSocket webSocket2, Throwable throwable) {
      SharedGuiTransport sharedGuiTransport2 = this.sharedGuiTransport;
      sharedGuiTransport2.primaryAtomicBoolean.set(false);
      WorldGuiRenderer.ensureInitialized();
      SharedGuiTransport sharedGuiTransport3 = this.sharedGuiTransport;
      sharedGuiTransport3.atomicBoolean.set(false);
      Object value = null;
      SharedGuiTransport sharedGuiTransport4 = this.sharedGuiTransport;
      sharedGuiTransport4.webSocket = (WebSocket) value;
      SharedGuiTransport sharedGuiTransport5 = this.sharedGuiTransport;
      if (!sharedGuiTransport5.enabled) {
        SharedGuiTransport sharedGuiTransport6 = this.sharedGuiTransport;
        sharedGuiTransport6.specialElementRenderers.clear();
      }
    }

    @Override
    public CompletionStage<?> onClose(WebSocket webSocket2, int intValue, String text) {
      SharedGuiTransport sharedGuiTransport2 = this.sharedGuiTransport;
      sharedGuiTransport2.primaryAtomicBoolean.set(false);
      WorldGuiRenderer.ensureInitialized();
      SharedGuiTransport sharedGuiTransport3 = this.sharedGuiTransport;
      sharedGuiTransport3.atomicBoolean.set(false);
      Object value = null;
      SharedGuiTransport sharedGuiTransport4 = this.sharedGuiTransport;
      sharedGuiTransport4.webSocket = (WebSocket) value;
      SharedGuiTransport sharedGuiTransport5 = this.sharedGuiTransport;
      if (!sharedGuiTransport5.enabled) {
        SharedGuiTransport sharedGuiTransport6 = this.sharedGuiTransport;
        sharedGuiTransport6.specialElementRenderers.clear();
      }
      return null;
    }
  }
}
