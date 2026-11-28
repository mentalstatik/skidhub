package water.client.internal;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.PlayerLikeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;

public final class SharedGuiManager {
  private static long timestamp;

  private static final SharedGuiTransport SHARED_GUI_TRANSPORT = new SharedGuiTransport();
  private static final Map<String, SharedGuiInput> SHARED_GUI_INPUTS_BY_STRING = new HashMap<>();

  private static long primaryTimestamp;
  private static SharedGuiState sharedGuiState;
  private static boolean enabled;
  private static float alpha;
  private static Vec3d vec3D;
  private static float yaw;
  private static float pitch;

  private SharedGuiManager() {}

  public static void clear() {
    SHARED_GUI_TRANSPORT.initialize();
    SHARED_GUI_INPUTS_BY_STRING.clear();
    Object value = null;
    sharedGuiState = (SharedGuiState) value;
    enabled = false;
    alpha = 0.0F;
    primaryTimestamp = 0L;
  }

  private static String getRegistryKey(MinecraftClient minecraftClient) {
    WorldGuiRenderer.ensureInitialized();
    try {
      if (minecraftClient.world != null) {
        return minecraftClient.world.getRegistryKey().getValue().toString();
      }
    } catch (Throwable failure) {
    }
    return "";
  }

  private static String getGameProfile(MinecraftClient minecraftClient) {
    WorldGuiRenderer.ensureInitialized();
    if (minecraftClient.player == null) {
      return "";
    }
    String text = minecraftClient.player.getGameProfile().name();
    return text == null ? "" : text.trim();
  }

  private static String computeString(String text, String text2) {
    return text + "|" + text2;
  }

  private static String getString(String text) {
    WorldGuiRenderer.ensureInitialized();
    try {
      String string = UserProfile.getString();
      if (string != null && !string.isBlank()) {
        return string.trim();
      }
    } catch (Throwable failure) {
    }
    return text;
  }

  public static void clearForPlayer() {
    WorldGuiRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.player != null && instance.world != null) {
      String text = getGameProfile(instance);
      String text2 = getString(text);
      if (!text2.isBlank() && !text.isBlank()) {
        boolean enabled2 = LegacyClickGuiScreen.matchesState() || ClickGuiInput.getScreen() != null;
        if (enabled2 != enabled) {
          if (enabled2) {
            getEyePos(instance);
          }
          primaryTimestamp = 0L;
        }
        enabled = enabled2;
        alpha = (alpha + ((enabled2 ? 1.0F : 0.0F) - alpha) * 0.28F);
        Object value;
        if (enabled2) {
          LegacyClickGuiScreen.ensureInitialized();
          value = null;
        } else {
          value = null;
        }
        SharedGuiState sharedGuiState2 = (water.client.internal.SharedGuiState) value;
        if (enabled2) {}
        GuiShatterState instance2 = LegacyClickGuiScreen.getINSTANCE();
        if (instance2.active()) {
          sharedGuiState2 = sharedGuiState;
        } else {
          Object value2 = null;
          sharedGuiState = (SharedGuiState) value2;
        }
        value = SHARED_GUI_TRANSPORT;
        String text3 = getRegistryKey(instance);
        double x = instance.player.getX();
        double y = instance.player.getY();
        double z = instance.player.getZ();
        Vec3d vec3d = vec3D;
        float yaw2 = yaw;
        float pitch2 = pitch;
        String text4 = sharedGuiState2 == null ? "" : sharedGuiState2.category();
        int intValue = sharedGuiState2 == null ? 0 : sharedGuiState2.eventsSub();
        float floatValue = sharedGuiState2 == null ? 0.0F : sharedGuiState2.eventsScroll();
        float floatValue2 = sharedGuiState2 == null ? 0.0F : sharedGuiState2.listScroll();
        float floatValue3 = sharedGuiState2 == null ? 0.0F : sharedGuiState2.mouseX() * 430.0F;
        float floatValue4 =
            sharedGuiState2 == null ? 0.0F : 22.0F + sharedGuiState2.mouseY() * 290.0F;
        String text5 = sharedGuiState2 == null ? "" : sharedGuiState2.popupModule();
        float floatValue5 = sharedGuiState2 == null ? 0.0F : sharedGuiState2.popupScroll();
        float floatValue6 = sharedGuiState2 == null ? 0.0F : sharedGuiState2.popupX() * 430.0F;
        float floatValue7 =
            sharedGuiState2 == null ? 0.0F : 22.0F + sharedGuiState2.popupY() * 290.0F;
        List list = sharedGuiState2 == null ? List.of() : sharedGuiState2.popupRows();
        String text6 = sharedGuiState2 == null ? "" : sharedGuiState2.search();
        List list2 = sharedGuiState2 == null ? List.of() : sharedGuiState2.enabledModules();
        String text7 = sharedGuiState2 == null ? "" : sharedGuiState2.role();
        String text8 = sharedGuiState2 == null ? "" : sharedGuiState2.avatarUrl();
        SharedThemeState sharedThemeState =
            sharedGuiState2 == null ? SharedThemeState.getINSTANCE() : sharedGuiState2.theme();
        String text9 = sharedGuiState2 == null ? "" : sharedGuiState2.selectedTheme();
        float floatValue8 = sharedGuiState2 == null ? 0.0F : sharedGuiState2.themesScroll();
        ((water.client.internal.SharedGuiTransport) value)
            .computeString(
                text2,
                text,
                text3,
                x,
                y,
                z,
                vec3d,
                yaw2,
                pitch2,
                text4,
                intValue,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                text5,
                floatValue5,
                floatValue6,
                floatValue7,
                list,
                text6,
                list2,
                text7,
                text8,
                instance2,
                sharedThemeState,
                text9,
                floatValue8);
        System.currentTimeMillis();
        if (SHARED_GUI_TRANSPORT.matchesState()
            || SHARED_GUI_TRANSPORT.matchesStateForPrimaryAtomicBoolean()) {
          SHARED_GUI_TRANSPORT.initialize();
        }
        String headAccessory = computeString(text2, text);
        tickPanels(instance, headAccessory);
      } else {
        clear();
      }
    } else {
      clear();
    }
  }

  public static Vec3d getPlayers(
      SharedPlayerGuiState sharedPlayerGuiState, float yaw2, float pitch2) {
    WorldGuiRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.world != null && sharedPlayerGuiState != null) {
      for (PlayerEntity playerEntity : instance.world.getPlayers()) {
        String text;
        if (playerEntity != null
            && !playerEntity.isRemoved()
            && (text = playerEntity.getGameProfile().name()) != null
            && text.equalsIgnoreCase(sharedPlayerGuiState.minecraftUsername())) {
          Vec3d vec3d = sharedPlayerGuiState.anchor();
          return getRenderTickCounter(instance, playerEntity, yaw2, pitch2, vec3d);
        }
      }
      return sharedPlayerGuiState.anchor();
    } else {
      return sharedPlayerGuiState == null ? Vec3d.ZERO : sharedPlayerGuiState.anchor();
    }
  }

  public static Vec3d getPlayers(SharedPlayerGuiState sharedPlayerGuiState) {
    WorldGuiRenderer.ensureInitialized();
    return getPlayers(
        sharedPlayerGuiState,
        sharedPlayerGuiState == null ? 0.0F : sharedPlayerGuiState.yaw(),
        sharedPlayerGuiState == null ? 0.0F : sharedPlayerGuiState.pitch());
  }

  public static List<SharedGuiInput> renderablePanels() {
    WorldGuiRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.player != null && !SHARED_GUI_INPUTS_BY_STRING.isEmpty()) {
      Vec3d eyePos = instance.player.getEyePos();
      ArrayList arrayList = new ArrayList();
      for (SharedGuiInput sharedGuiInput : SHARED_GUI_INPUTS_BY_STRING.values()) {
        if (sharedGuiInput.matchesStateForSharedGuiInput()) {
          if (getPlayers(sharedGuiInput).squaredDistanceTo(eyePos) <= 2304.0) {
            arrayList.add(sharedGuiInput);
          }
        }
      }
      arrayList.sort(
          Comparator.comparingDouble(
              value -> {
                SharedGuiInput sharedGuiInput2 = (water.client.internal.SharedGuiInput) value;
                return getPlayers(sharedGuiInput2).squaredDistanceTo(eyePos);
              }));
      if (arrayList.size() > 4) {
        arrayList = new ArrayList(arrayList.subList(0, 4));
      }
      arrayList.sort(
          Comparator.<SharedGuiInput>comparingDouble(
                  sharedGuiInput3 -> {
                    return getPlayers(sharedGuiInput3).squaredDistanceTo(eyePos);
                  })
              .reversed());
      return arrayList;
    } else {
      return List.of();
    }
  }

  private static void getEyePos(MinecraftClient minecraftClient) {
    Vec3d eyePos = minecraftClient.player.getEyePos();
    Vec3d rotationVector = minecraftClient.player.getRotationVector();
    vec3D = eyePos.add(rotationVector.multiply(1.55));
    yaw = minecraftClient.player.getYaw();
    pitch = minecraftClient.player.getPitch();
  }

  public static GuiPlayerPose.Pose getName(PlayerLikeEntity playerLikeEntity) {
    WorldGuiRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null || playerLikeEntity == null) {
      return null;
    }
    if (playerLikeEntity != instance.player) {
      String string = playerLikeEntity.getName().getString();
      if (string != null && !string.isBlank()) {
        for (SharedGuiInput sharedGuiInput : SHARED_GUI_INPUTS_BY_STRING.values()) {
          if (sharedGuiInput.matchesStateForSharedGuiInput()
              && sharedGuiInput
                  .getSharedPlayerGuiState()
                  .minecraftUsername()
                  .equalsIgnoreCase(string)) {
            return new GuiPlayerPose.Pose(
                sharedGuiInput.getVec3D(),
                sharedGuiInput.getAmountAndYaw(),
                sharedGuiInput.getAmountAndPitch(),
                Math.min(1.0F, sharedGuiInput.primaryGetAmount()),
                sharedGuiInput.tertiaryGetAmount());
          }
        }
        return null;
      } else {
        return null;
      }
    } else {
      if (alpha < 0.02F) {
        return null;
      }
      Vec3d vec3d = vec3D;
      float pitch2 = pitch;
      float yaw2 = yaw;
      ClientPlayerEntity player = instance.player;
      PlayerEntity playerEntity = player;
      Vec3d pos = getRenderTickCounter(instance, playerEntity, yaw2, pitch2, vec3d);
      return new GuiPlayerPose.Pose(pos, yaw, pitch, 1.0F, alpha);
    }
  }

  private static Vec3d getPlayers(SharedGuiInput sharedGuiInput) {
    SharedPlayerGuiState sharedPlayerGuiState = sharedGuiInput.getSharedPlayerGuiState();
    WorldGuiRenderer.ensureInitialized();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null && instance.world != null) {
      for (PlayerEntity playerEntity : instance.world.getPlayers()) {
        String text;
        if (playerEntity != null
            && !playerEntity.isRemoved()
            && (text = playerEntity.getGameProfile().name()) != null
            && text.equalsIgnoreCase(sharedPlayerGuiState.minecraftUsername())) {
          return playerEntity.getEyePos();
        }
      }
    }
    return new Vec3d(sharedPlayerGuiState.x(), sharedPlayerGuiState.y(), sharedPlayerGuiState.z());
  }

  private static void tickPanels(MinecraftClient minecraftClient, String headAccessory) {
    var map = Map.of();
    String text = getRegistryKey(minecraftClient);
    WorldGuiRenderer.ensureInitialized();
    for (SharedPlayerGuiState sharedPlayerGuiState :
        (java.lang.Iterable<SharedPlayerGuiState>) (java.lang.Iterable<?>) map.values()) {
      if (!sharedPlayerGuiState.identityKey().equalsIgnoreCase(headAccessory)) {
        if (!text.isBlank()
            && !sharedPlayerGuiState.world().isBlank()
            && !text.equals(sharedPlayerGuiState.world())) {
          SharedGuiInput sharedGuiInput =
              SHARED_GUI_INPUTS_BY_STRING.get(sharedPlayerGuiState.identityKey());
          if (sharedGuiInput != null) {
            sharedGuiInput.resetEnabled();
          }
        } else {
          SharedGuiInput sharedGuiInput2 =
              SHARED_GUI_INPUTS_BY_STRING.get(sharedPlayerGuiState.identityKey());
          if (sharedGuiInput2 == null) {
            if (!sharedPlayerGuiState.open()) {
              continue;
            }
            sharedGuiInput2 = new SharedGuiInput(sharedPlayerGuiState);
            SHARED_GUI_INPUTS_BY_STRING.put(sharedPlayerGuiState.identityKey(), sharedGuiInput2);
          }
          sharedGuiInput2.enabledModules(sharedPlayerGuiState);
        }
      }
    }
    var set = SHARED_GUI_INPUTS_BY_STRING.entrySet();
    set.removeIf(
        entry -> {
          WorldGuiRenderer.ensureInitialized();
          if (!map.containsKey(((java.util.Map.Entry) entry).getKey())) {
            ((SharedGuiInput) ((java.util.Map.Entry) entry).getValue()).resetEnabled();
          }
          return ((SharedGuiInput) ((java.util.Map.Entry) entry).getValue()).isEnabled();
        });
    SharedGuiRenderer.pruneIdentities(SHARED_GUI_INPUTS_BY_STRING.keySet());
  }

  private static Vec3d getRenderTickCounter(
      MinecraftClient minecraftClient,
      PlayerEntity playerEntity,
      float yaw2,
      float pitch2,
      Vec3d vec3d) {
    WorldGuiRenderer.ensureInitialized();
    if (playerEntity == null) {
      return vec3d;
    }
    float tickProgress =
        minecraftClient.getRenderTickCounter() == null
            ? 1.0F
            : minecraftClient.getRenderTickCounter().getTickProgress(true);
    Vec3d vec3d2 = Vec3d.fromPolar(pitch2, yaw2);
    return playerEntity
        .getCameraPosVec(tickProgress)
        .add(vec3d2.multiply(1.05))
        .subtract(0.0, 0.2, 0.0);
  }

  static {
    vec3D = Vec3d.ZERO;
  }
}
