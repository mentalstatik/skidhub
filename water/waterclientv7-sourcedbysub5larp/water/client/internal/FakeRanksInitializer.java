package water.client.internal;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public class FakeRanksInitializer implements ClientModInitializer {
  public static final FakeRankFormatter FAKE_RANK_FORMATTER = new FakeRankFormatter();

  @Override
  public void onInitializeClient() {
    ClientPlayConnectionEvents.JOIN.register(
        (clientPlayNetworkHandler, packetSender, minecraftClient) ->
            FAKE_RANK_FORMATTER.getSessionForPlayerSkinCache());
    ClientPlayConnectionEvents.JOIN.register(
        (clientPlayNetworkHandler2, packetSender2, minecraftClient2) ->
            FAKE_RANK_FORMATTER.initialize());
    ClientPlayConnectionEvents.DISCONNECT.register(
        (clientPlayNetworkHandler3, minecraftClient3) ->
            FAKE_RANK_FORMATTER.getPlayerSkinCache().resetSkinTextures());
    ClientReceiveMessageEvents.ALLOW_CHAT.register(
        (text, signedMessage, gameProfile, parameters, instant) -> {
          MinecraftClient instance = MinecraftClient.getInstance();
          if (FAKE_RANK_FORMATTER.getFakeRanksConfig().enabled
              && FAKE_RANK_FORMATTER.getFakeRanksConfig().chatPrefixEnabled
              && instance.player != null) {
            if (!gameProfile.id().equals(instance.getGameProfile().id())) {
              return true;
            }
            instance
                .inGameHud
                .getChatHud()
                .addMessage(FAKE_RANK_FORMATTER.append(signedMessage.getContent().getString()));
            return false;
          } else {
            return true;
          }
        });
  }

  public static void initialize() {}

  public static void getFakeRanksConfig() {
    FAKE_RANK_FORMATTER.getFakeRanksConfig().enabled = false;
    FAKE_RANK_FORMATTER.getFakeRanksConfig().getParent();
    FAKE_RANK_FORMATTER.getPlayerSkinCache().resetSkinTextures();
  }

  public static Text getSession() {
    return FAKE_RANK_FORMATTER.getSessionForPrimaryString();
  }
}
