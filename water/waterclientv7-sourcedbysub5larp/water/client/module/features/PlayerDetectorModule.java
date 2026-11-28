package water.client.module.features;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.UUID;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.util.DefaultSkinHelper;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.player.SkinTextures;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import water.client.internal.GuiRenderer;
import water.client.internal.Render2D;
import water.client.internal.ScannerAlertSounds;
import water.client.internal.SettingValue;
import water.client.module.FeatureCategory;
import water.client.module.FeatureModule;

public final class PlayerDetectorModule extends FeatureModule {
  private static PlayerDetectorModule INSTANCE;
  private final SettingValue<Integer> rangeSetting = new SettingValue<>("Range", 128, 16, 512);
  private final SettingValue<Integer> durationSetting = new SettingValue<>("Duration", 5, 1, 15);
  private final SettingValue<Boolean> ignoreFriendsSetting =
      new SettingValue<>("Ignore Friends", true);
  private final SettingValue<Boolean> alertSoundSetting = new SettingValue<>("Alert Sound", true);
  private final SettingValue<Integer> alertVolumeSetting =
      new SettingValue<>("Alert Volume", 100, 0, 100);
  private long updatedAtNanos;
  private final HashSet<UUID> uuids = new HashSet<>();
  private final HashMap<UUID, Long> longValuesByUUID = new HashMap<>();
  private final ArrayList<PlayerDetectorModule.Detection> detections = new ArrayList<>();
  private Object object;

  public PlayerDetectorModule() {
    super("Player Detector", FeatureCategory.DONUT);
    INSTANCE = this;
    this.addSetting(this.rangeSetting);
    this.addSetting(this.durationSetting);
    this.addSetting(this.ignoreFriendsSetting);
    this.addSetting(this.alertSoundSetting);
    this.addSetting(
        this.alertVolumeSetting.visibleWhen(
            () -> {
              return this.alertSoundSetting.getValue();
            }));
  }

  private void clear() {
    this.updatedAtNanos = 0L;
    this.uuids.clear();
    this.longValuesByUUID.clear();
    this.detections.clear();
    this.object = instance.world;
  }

  @Override
  public void onEnable() {
    this.clear();
  }

  @Override
  public void onDisable() {
    this.clear();
  }

  @Override
  public void onTick() {
    SpawnerProtectModule.ensureInitialized();
    if (this.object != instance.world) {
      this.clear();
    }
    if (instance.world != null && instance.player != null) {
      long started2 = System.nanoTime();
      this.detections.removeIf(
          detection -> {
            SpawnerProtectModule.ensureInitialized();
            if (detection.expires > started2) {
              if (!detection.player.isRemoved()) {
                if (detection.player.isAlive()) {
                  return false;
                }
              }
            }
            return true;
          });
      boolean flag = false;
      HashSet hashSet = new HashSet();
      var arrayList = new ArrayList<>(instance.world.getPlayers());
      arrayList.sort(
          Comparator.comparingDouble(
              abstractClientPlayerEntity ->
                  abstractClientPlayerEntity.squaredDistanceTo(instance.player)));
      for (AbstractClientPlayerEntity player2 :
          (java.lang.Iterable<AbstractClientPlayerEntity>) (java.lang.Iterable<?>) arrayList) {
        if (player2 != instance.player
            && !player2.isSpectator()
            && player2.isAlive()
            && (!this.ignoreFriendsSetting.getValue()
                || !FriendsModule.isEnabledForINSTANCE(player2.getName().getString()))
            && !(player2.squaredDistanceTo(instance.player)
                > (double) this.rangeSetting.getValue().intValue()
                    * this.rangeSetting.getValue().intValue())) {
          UUID uuid = player2.getUuid();
          hashSet.add(uuid);
          Long longValue = this.longValuesByUUID.put(uuid, started2);
          if (!this.uuids.contains(uuid)
              && (longValue == null || started2 - longValue > 10000000000L)) {
            flag = true;
            if (this.detections.size() < 3) {
              this.detections.add(
                  new PlayerDetectorModule.Detection(
                      player2,
                      started2,
                      started2 + this.durationSetting.getValue().intValue() * 1000000000L));
            }
          }
        }
      }
      if (flag
          && this.alertSoundSetting.getValue()
          && this.alertVolumeSetting.getValue() > 0
          && (this.updatedAtNanos == 0L || started2 - this.updatedAtNanos >= 1500000000L)) {
        this.updatedAtNanos = started2;
        ScannerAlertSounds.getSoundManager(this.alertVolumeSetting.getValue().intValue() / 100.0F);
      }
      this.uuids.clear();
      this.uuids.addAll(hashSet);
      var set = this.longValuesByUUID.entrySet();
      set.removeIf(
          entry -> {
            SpawnerProtectModule.ensureInitialized();
            return started2 - entry.getValue() > 60000000000L;
          });
    }
  }

  public static void isEnabled(DrawContext drawContext) {
    SpawnerProtectModule.ensureInitialized();
    if (INSTANCE != null && INSTANCE.isEnabled()) {
      PlayerDetectorModule playerDetectorModule = INSTANCE;
      playerDetectorModule.matchesState(drawContext);
    }
  }

  private void matchesState(DrawContext context) {
    SpawnerProtectModule.ensureInitialized();
    if (instance.world == this.object && instance.player != null && !instance.options.hudHidden) {
      if (!this.detections.isEmpty()) {
        long longValue = System.nanoTime();
        Render2D.flush();
        context.createNewRootLayer();
        Render2D.getBatchedBlurRenderer(context);
        GuiRenderer guiRenderer = new GuiRenderer(context);
        guiRenderer.getMatrices();
        try {
          float nativeScale =
              Math.min(
                  HudModule.getAmount() * 0.9F,
                  Math.min(
                      (instance.getWindow().getScaledWidth() - 16) / 240.0F,
                      (instance.getWindow().getScaledHeight() - 16) / 160.0F));
          guiRenderer.getMatrices(nativeScale);
          float floatValue = 8.0F / nativeScale;
          int index = 0;
          for (PlayerDetectorModule.Detection detection : this.detections) {
            if (detection.expires > longValue) {
              PlayerEntity player2 = detection.player;
              float y = floatValue + index++ * 52;
              var list = player2.getStatusEffects().stream().limit(3L).toList();
              String string = player2.getName().getString();
              String c =
                  String.format(
                      Locale.ROOT,
                      "XYZ %.1f, %.1f, %.1f",
                      player2.getX(),
                      player2.getY(),
                      player2.getZ());
              float floatValue2 =
                  Math.max(
                      guiRenderer.matchesState(string, 10.0F), guiRenderer.matchesState(c, 8.0F));
              float floatValue3 =
                  guiRenderer.matchesState("PLAYER DETECTED", 8.0F)
                      + (list.isEmpty() ? 0 : 6 + list.size() * 17);
              float floatValue4 =
                  Math.clamp(50.0F + Math.max(floatValue2, floatValue3), 180.0F, 240.0F);
              float x = (instance.getWindow().getScaledWidth() - 8) / nativeScale - floatValue4;
              float floatValue5 = x + floatValue4 - 8.0F - list.size() * 17;
              HudModule.clamp(context, guiRenderer, x, y, floatValue4, 46.0F, 8.0F);
              guiRenderer.rectOutline(x, y, floatValue4, 46.0F, 8.0F, 0.6F, 1347348670);
              guiRenderer.text("PLAYER DETECTED", x + 42.0F, y + 10.0F, 8.0F, -12396112);
              guiRenderer.matchesState(
                  string, x + 42.0F, y + 23.0F, 10.0F, -985345, floatValue4 - 50.0F);
              guiRenderer.matchesState(
                  c, x + 42.0F, y + 35.0F, 8.0F, -5850936, floatValue4 - 50.0F);
              for (int index2 = 0; index2 < list.size(); index2++) {
                float x2 = floatValue5 + index2 * 17;
                guiRenderer.applyGuiRenderer(x2, y + 3.0F, 15.0F, 15.0F, 3.0F, -15719636);
                guiRenderer.rectOutline(x2, y + 3.0F, 15.0F, 15.0F, 3.0F, 0.5F, -13012371);
              }
              float floatValue6 = (float) (detection.expires - longValue);
              float floatValue7 =
                  Math.clamp(
                      floatValue6 / (float) (detection.expires - detection.started), 0.0F, 1.0F);
              guiRenderer.applyGuiRenderer(
                  x + 8.0F, y + 42.0F, floatValue4 - 16.0F, 2.0F, 1.0F, 687865855);
              guiRenderer.applyGuiRenderer(
                  x + 8.0F, y + 42.0F, (floatValue4 - 16.0F) * floatValue7, 2.0F, 1.0F, -11468944);
              Render2D.flush();
              PlayerListEntry playerListEntry =
                  instance.getNetworkHandler() == null
                      ? null
                      : instance.getNetworkHandler().getPlayerListEntry(player2.getUuid());
              SkinTextures textures =
                  playerListEntry == null
                      ? DefaultSkinHelper.getSkinTextures(player2.getUuid())
                      : playerListEntry.getSkinTextures();
              PlayerSkinDrawer.draw(context, textures, (int) x + 8, (int) y + 9, 26);
              for (int index3 = 0; index3 < list.size(); index3++) {
                Identifier id =
                    Registries.STATUS_EFFECT.getId(list.get(index3).getEffectType().value());
                if (id != null) {
                  context.drawGuiTexture(
                      RenderPipelines.GUI_TEXTURED,
                      Identifier.of(id.getNamespace(), "mob_effect/" + id.getPath()),
                      (int) floatValue5 + 2 + index3 * 17,
                      (int) y + 5,
                      11,
                      11);
                }
              }
              Render2D.getBatchedBlurRenderer(context);
            }
          }
        } finally {
          guiRenderer.getMatricesForBooleanValues();
          Render2D.flush();
        }
        return;
      }
    }
  }

  private record Detection(PlayerEntity player, long started, long expires) {
    public PlayerEntity player() {
      return this.player;
    }

    public long started() {
      return this.started;
    }

    public long expires() {
      return this.expires;
    }
  }
}
