package water.client.internal;

import com.google.gson.JsonObject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.minecraft.client.MinecraftClient;

public final class LiteApiController {
  public static final LiteApiController INSTANCE = new LiteApiController();
  private volatile boolean enabled;
  private final Map<String, Long> longValuesByString;

  private LiteApiController() {
    this.enabled = false;
    this.longValuesByString = new ConcurrentHashMap<>();
  }

  public void start() {
    if (!this.enabled) {
      this.enabled = true;
      PayloadTypeRegistry.playC2S().register(LiteApiPayload.id, LiteApiPayload.PACKET_CODEC);
      PayloadTypeRegistry.playS2C().register(LiteApiPayload.id, LiteApiPayload.PACKET_CODEC);
      ClientPlayNetworking.registerGlobalReceiver(
          LiteApiPayload.id,
          (liteApiPayload, context) -> {
            MinecraftClient minecraftClient = context.client();
            LiteApiPayload liteApiPayload2 = liteApiPayload;
            minecraftClient.execute(
                () -> {
                  String json = liteApiPayload2.json();
                  this.isPushEvent(json);
                });
          });
      ClientPlayConnectionEvents.JOIN.register(
          (clientPlayNetworkHandler, packetSender, minecraftClient2) -> {
            this.computeGetClass();
          });
      ClientPlayConnectionEvents.DISCONNECT.register(
          (clientPlayNetworkHandler2, minecraftClient3) -> {
            this.clearForLongValuesByString();
          });
    }
  }

  private void isPushEvent(String json) {
    LiteApiProtocol.Response response = LiteApiProtocol.has(json);
    if (response == null) {
      ClientLog.logger.warn("[LiteAPI] Получен невалидный пакет (не JSON-объект)");
    } else if (response.isPushEvent()) {
      ClientLog.logger.debug("[LiteAPI] push-событие: {}", response.event());
    } else {
      if (response.id() != null) {
        if (this.longValuesByString.remove(response.id()) != null) {
          if (!response.ok()) {
            String text = response.error() == null ? "UNKNOWN" : response.error();
            String text2 = response.message() == null ? "" : ": " + response.message();
            ClientLog.logger.warn("[LiteAPI] checkFeatures ошибка {}{}", text, text2);
            return;
          }
          JsonObject jsonObject = response.payload();
          var list = LiteApiProtocol.has(jsonObject);
          ServerFeatureBlocklist.isBlank(list);
          if (MinecraftClient.getInstance() != null && !list.isEmpty()) {
            ClientLog.logger.info("[LiteAPI] Сервер заблокировал фичи: {}", list);
          }
          return;
        }
      }
    }
  }

  public void clear() {
    this.clearForLongValuesByString();
    this.enabled = false;
  }

  private void clearForLongValuesByString() {
    this.longValuesByString.clear();
    ServerFeatureBlocklist.resetStrings();
  }

  private void purgeExpired() {
    long longValue = System.currentTimeMillis();
    var set = this.longValuesByString.entrySet();
    set.removeIf(entry -> longValue - (Long) ((java.util.Map.Entry) entry).getValue() > 10000L);
  }

  private void computeGetClass() {
    var getClass = ServerFeatureBlocklist.computeGetClass();
    if (!getClass.isEmpty()) {
      this.purgeExpired();
      LiteApiProtocol.Request addProperty = LiteApiProtocol.getAddProperty("waterclient", getClass);
      this.longValuesByString.put(addProperty.id(), System.currentTimeMillis());
      try {
        ClientPlayNetworking.send(new LiteApiPayload(addProperty.json()));
      } catch (RuntimeException failure) {
        this.longValuesByString.remove(addProperty.id());
        ClientLog.logger.warn(
            "[LiteAPI] Не удалось отправить checkFeatures: {}", failure.toString());
      }
    }
  }
}
