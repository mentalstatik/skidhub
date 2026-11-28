package water.client.legacy.module;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientSounds;
import water.client.internal.ColorSetting;
import water.client.internal.DragCoordinates;
import water.client.internal.EntityPoseSnapshot;
import water.client.internal.EntityPoseStack;
import water.client.internal.EntityRenderEvent;
import water.client.internal.GlStateSnapshot;
import water.client.internal.HudRenderEvent;
import water.client.internal.KillEffectGeometry;
import water.client.internal.KillEffectResources;
import water.client.internal.KillEffectTiming;
import water.client.internal.ModeValue;
import water.client.internal.ModuleLookup;
import water.client.internal.MultiSelectSetting;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Render2D;
import water.client.internal.RenderCompatibility;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.Stopwatch;
import water.client.internal.Subscribe;
import water.client.internal.WorldRenderEvent;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class KillEffectModule extends LegacyModule {
  private static final Identifier texturesEffectsFragLightarroundscreenAlphaIdentifier =
      Identifier.of("waterclient", "textures/effects/frag/lightarroundscreen_alpha.png");
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private final EntityPoseStack entityPoseStack = new EntityPoseStack();
  private final KillEffectTiming killEffectTiming = new KillEffectTiming();
  private final Stopwatch stopwatch = new Stopwatch();
  private final Map<Integer, Long> longValuesByInteger = new HashMap<>();
  private final EntityPoseSnapshot entityPoseSnapshot;
  private final SeparatorSetting colorsSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting colorSetting;
  private final ColorSetting color2Setting;
  private final SeparatorSetting targetsSetting;
  private final MultiSelectSetting effectTargetsSetting;
  private final SeparatorSetting effectsSetting;
  private final BooleanSetting spikesSetting;
  private final BooleanSetting changeSaturationSetting;
  private final BooleanSetting zoomEffectSetting;
  private final BooleanSetting cameraShakeSetting;
  private final BooleanSetting distortionSetting;
  private boolean enabled;
  private float amount;
  private final Stopwatch primaryStopwatch;
  private boolean primaryEnabled;
  private final Stopwatch secondaryStopwatch;
  private boolean secondaryEnabled;
  private Vec3d eyePos;

  public KillEffectModule() {
    super(
        "Kill Effect",
        "Эффект сканирования при убийстве с виньеткой, волной и звуками.",
        LegacyCategory.VISUALS);
    Consumer<LivingEntity> consumer = this::isEffectTargetsForLongValuesByInteger;
    this.entityPoseSnapshot = new EntityPoseSnapshot(consumer);
    this.colorsSetting = this.getRunnable(new SeparatorSetting("Цвета"));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим цвета",
                "Режим цвета эффекта убийства.",
                "Свой",
                "Радуга",
                "Клиент",
                "Свой"));
    this.secondColorSetting =
        this.getRunnable(
            new BooleanSetting("Второй цвет", "Использовать второй свой цвет.", false));
    this.colorSetting =
        this.getRunnable(
            new ColorSetting("Цвет", "Основной цвет эффекта убийства.", new Color(-50116, true)));
    this.color2Setting =
        this.getRunnable(
            new ColorSetting(
                "Цвет 2",
                "Второй цвет эффекта убийства.",
                new Color(GlStateSnapshot.computeCount(-50116, rGB, 0.7F), true)));
    this.targetsSetting = this.getRunnable(new SeparatorSetting("Цели"));
    this.effectTargetsSetting =
        this.getRunnable(
            new MultiSelectSetting(
                    "Цели эффекта", "Выберите, какие сущности запускают эффект убийства.")
                .computeMultiSelectSetting("Игроки", "Друзья", "Мобы", "Животные")
                .computeMultiSelectSettingForAliasesList("Игроки", "Друзья", "Мобы", "Животные"));
    this.effectsSetting = this.getRunnable(new SeparatorSetting("Эффекты"));
    this.spikesSetting =
        this.getRunnable(
            new BooleanSetting(
                "Шипы",
                "Показывает накладку из шипов, врывающуюся от краёв экрана во время эффекта"
                    + " убийства.",
                true));
    this.changeSaturationSetting =
        this.getRunnable(
            new BooleanSetting(
                "Менять насыщенность",
                "Временно снижает насыщенность мира во время эффекта убийства.",
                false));
    this.zoomEffectSetting =
        this.getRunnable(
            new BooleanSetting(
                "Приближение", "Плавно приближает и возвращает камеру при убийстве.", false));
    this.cameraShakeSetting =
        this.getRunnable(
            new BooleanSetting(
                "Тряска камеры", "Добавляет короткую тряску камеры при убийстве.", false));
    this.distortionSetting =
        this.getRunnable(
            new BooleanSetting(
                "Искажение",
                "Расширяющаяся стеклянная ударная волна, искажающая мир от места убийства.",
                false));
    this.amount = 1.0F;
    this.primaryStopwatch = new Stopwatch();
    this.secondaryStopwatch = new Stopwatch();
    this.eyePos = Vec3d.ZERO;
    this.secondColorSetting.withVisibility(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.colorSetting.computeColorSetting(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.color2Setting.computeColorSetting(
        () -> {
          if (this.colorModeSetting.is("Свой")) {
            if (this.secondColorSetting.getValue()) {
              return true;
            }
          }
          return false;
        });
  }

  private int computeCount() {
    int count = this.getCount();
    return computeCountWithCountAmount(count, 0.18F);
  }

  public static KillEffectModule isInstance() {
    return LegacyModuleManager.getINSTANCE().isInstance(KillEffectModule.class);
  }

  private int computeCountAndCount() {
    int count = this.getCount();
    return computeCountWithCountAmount(count, 0.45F);
  }

  private void clear() {
    this.enabled = false;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.getAmount();
    this.amount = 1.0F;
    this.entityPoseStack.clear();
    this.killEffectTiming.initialize();
    this.longValuesByInteger.clear();
    this.entityPoseSnapshot.clear();
    KillEffectResources.initialize();
  }

  private static int computeCount(int intValue) {
    return intValue >>> 16 & 0xFF;
  }

  private int computeCountForKillEffectModule() {
    int count = this.getCount();
    return computeCount(count, 0.18F);
  }

  private int primaryComputeCount() {
    int count = this.getCount();
    return computeCountWithCountAmount(count, 0.6F);
  }

  private int secondaryComputeCount() {
    int count = this.getCount();
    return computeCountWithCountAmount(count, 0.7F);
  }

  private int tertiaryComputeCount() {
    return GlStateSnapshot.computeCount(this.getCount(), -1, 0.28F);
  }

  private int quaternaryComputeCount() {
    int count = this.getCount();
    return computeCount(count, 0.08F);
  }

  private int quinaryComputeCount() {
    int count = this.getCount();
    return computeCount(count, 0.35F);
  }

  private static int computeCountWithCount(int intValue) {
    return intValue >>> 24 & 0xFF;
  }

  private static int HSBtoRGB() {
    int intValue = (int) (System.currentTimeMillis() / 8L % 360L);
    return RenderThreadChecks.HSBtoRGB(intValue, 1.0F, 1.0F);
  }

  private static int computeCount(int intValue, float floatValue) {
    float floatValue2 = 1.0F - Math.clamp(floatValue, 0.0F, 1.0F);
    int intValue2 = Math.clamp(Math.round(computeCount(intValue) * floatValue2), 0, 255);
    int intValue3 = Math.clamp(Math.round(primaryComputeCount(intValue) * floatValue2), 0, 255);
    int intValue4 =
        Math.clamp(Math.round(computeCountForKillEffectModule(intValue) * floatValue2), 0, 255);
    return GlStateSnapshot.computeCount(
        intValue2, intValue3, intValue4, computeCountWithCount(intValue));
  }

  private static int computeCount(int intValue, int rGB2) {
    int intValue2 = (int) (System.currentTimeMillis() / 8L % 360L);
    intValue2 = intValue2 >= 180 ? 360 - intValue2 : intValue2;
    return GlStateSnapshot.computeCount(intValue, rGB2, intValue2 / 180.0F);
  }

  @Override
  protected void onDisable() {
    this.clear();
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesState()) {
      if (this.instance.player != null && this.instance.world != null) {
        this.entityPoseSnapshot.remove();
        this.killEffectTiming.initializeForKillEffectTiming();
        this.entityPoseStack.remove();
      } else {
        this.clear();
      }
    }
  }

  @Subscribe
  public void onAttack(EntityRenderEvent entityRenderEvent) {
    if (this.instance.player != null && !entityRenderEvent.isEnabledForEnabled()) {
      Entity entity = entityRenderEvent.getEntity();
      LivingEntity livingEntity;
      if (entity instanceof LivingEntity
          && (livingEntity = (LivingEntity) entity) != this.instance.player) {
        this.longValuesByInteger.put(livingEntity.getId(), System.currentTimeMillis());
        this.entityPoseSnapshot.remove(livingEntity);
        this.pruneAttackMemory();
      }
    }
  }

  private static int computeCountForKillEffectModule(int intValue) {
    return intValue & 0xFF;
  }

  private static int primaryComputeCount(int intValue) {
    return intValue >>> 8 & 0xFF;
  }

  private int getCount() {
    if (this.colorModeSetting.is("Радуга")) {
      int intValue = HSBtoRGB();
      return secondaryComputeCount(intValue);
    }
    int intValue2;
    int intValue3;
    if (this.colorModeSetting.is("Клиент")) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        intValue3 = instanceForINSTANCE.computeCountForInterfaceModule();
        intValue2 =
            instanceForINSTANCE.isClientColorForSecondColorSetting()
                ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
                : intValue3;
      } else {
        intValue3 = -50116;
        intValue2 = -50116;
      }
    } else {
      intValue3 = this.colorSetting.getCount();
      int intValue4;
      if (this.secondColorSetting.getValue()) {
        intValue4 = this.color2Setting.getCount();
      } else {
        intValue4 = intValue3;
      }
      intValue2 = intValue4;
    }
    if (intValue3 == intValue2) {
      return secondaryComputeCount(intValue3);
    } else {
      int intValue7 = computeCount(intValue3, intValue2);
      return secondaryComputeCount(intValue7);
    }
  }

  private void applyEntityPoseStack() {
    long longValue = this.clamp(150L);
    this.entityPoseStack.getSoundManager(ClientSounds.fragEffectPulseSoundEvent, 1.0F, 0L);
    this.entityPoseStack.getSoundManager(
        ClientSounds.fragEffectKnockMainSoundEvent, 1.0F, longValue);
    this.entityPoseStack.getSoundManager(
        ClientSounds.fragEffectSparksCollisionSoundEvent, 0.2F, longValue * 2L);
    this.entityPoseStack.getSoundManager(
        ClientSounds.fragEffectEchoMainSoundEvent, 0.6F, longValue * 3L);
  }

  public static KillEffectModule isInstanceForKillEffectModule() {
    try {
      return isInstance();
    } catch (RuntimeException failure) {
      return null;
    }
  }

  private void getId(LivingEntity livingEntity, DamageSource damageSource) {
    if (this.instance.player != null
        && this.instance.world != null
        && livingEntity != this.instance.player) {
      KillEffectModule killEffectModule = this;
      if (killEffectModule.canId(livingEntity, damageSource)) {
        killEffectModule = this;
        if (killEffectModule.isEffectTargets(livingEntity)) {
          this.longValuesByInteger.remove(livingEntity.getId());
          this.entityPoseSnapshot.forget(livingEntity.getId());
          killEffectModule = this;
          this.matchesState(livingEntity);
        }
      }
    }
  }

  private void getWindow(HudRenderEvent hudRenderEvent) {
    if (this.spikesSetting.matchesState()) {
      long longValue = this.clamp(600L);
      float floatValue;
      if (this.enabled) {
        floatValue = Math.min((float) this.stopwatch.getTimestamp() / (float) longValue, 1.0F);
      } else {
        floatValue = 0.0F;
      }
      float floatValue2 = floatValue;
      if (!(floatValue2 <= 0.0F) && !(floatValue2 >= 1.0F)) {
        float floatValue3 = (float) Math.sin(floatValue2 * Math.PI);
        float amount2 = KillEffectGeometry.computeAmount(floatValue3);
        MinecraftClient.getInstance();
        float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
        float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
        int count = this.getCount();
        int count2 =
            GlStateSnapshot.computeCount(
                GlStateSnapshot.computeCount(
                    computeCountWithCountAmount(count, 0.22F), -1, floatValue2),
                Math.round(150.0F * floatValue3));
        Render2D.getBatchedBlurRenderer(hudRenderEvent.getDrawContext());
        Render2D.enqueue(
            texturesEffectsFragLightarroundscreenAlphaIdentifier.toString(),
            -(windowAndFramebufferWidth * 0.75F * (1.0F - amount2)),
            -(windowAndFramebufferHeight * 0.75F * (1.0F - amount2)),
            windowAndFramebufferWidth
                + (windowAndFramebufferWidth * 0.75F * (1.0F - amount2)) * 2.0F,
            windowAndFramebufferHeight
                + (windowAndFramebufferHeight * 0.75F * (1.0F - amount2)) * 2.0F,
            0.0F,
            count2);
        Render2D.flush();
      }
    }
  }

  private void getCamera(WorldRenderEvent worldRenderEvent) {
    if (this.distortionSetting.matchesState()) {
      if (this.secondaryEnabled) {
        KillEffectResources.ensureInitialized();
        float floatValue = Math.min((float) this.secondaryStopwatch.getTimestamp() / 900.0F, 1.0F);
        if (floatValue >= 1.0F) {
          this.secondaryEnabled = false;
          return;
        }
        if (this.instance.player != null && worldRenderEvent.getCamera() != null) {
          Framebuffer framebuffer = this.instance.getFramebuffer();
          if (framebuffer != null
              && framebuffer.textureWidth > 0
              && framebuffer.textureHeight > 0) {
            Matrix4f matrix4F = worldRenderEvent.getMatrix4F();
            Matrix4f primaryMatrix4F = worldRenderEvent.getPrimaryMatrix4F();
            if (matrix4F != null && primaryMatrix4F != null) {
              Vec3d cameraPos = worldRenderEvent.getCamera().getCameraPos();
              float x = (float) (this.eyePos.x - cameraPos.x);
              float y = (float) (this.eyePos.y - cameraPos.y);
              Vector4f v = new Vector4f(x, y, (float) (this.eyePos.z - cameraPos.z), 1.0F);
              matrix4F.transform(v);
              primaryMatrix4F.transform(v);
              if (v.w <= 1.0E-4F) {
                return;
              }
              float floatValue2 = v.x / v.w * 0.5F + 0.5F;
              float floatValue3 = v.y / v.w * 0.5F + 0.5F;
              float floatValue4 = v.z / v.w * 0.5F + 0.5F;
              float floatValue5 =
                  (float) framebuffer.textureWidth / Math.max(1, framebuffer.textureHeight);
              float amountWithAmount = KillEffectGeometry.computeAmountWithAmount(floatValue);
              float floatValue6 = (float) Math.sin(floatValue * Math.PI);
              KillEffectResources.initializeForKillEffectResources();
              return;
            }
            return;
          }
          return;
        }
        return;
      }
    }
  }

  private float clampForStopwatch() {
    if (!this.enabled) {
      return 0.0F;
    } else {
      long longValue = this.clamp();
      long longValue2 = Math.clamp(this.clamp(1950L), 1L, longValue);
      long longValue3 = Math.min(this.stopwatch.getTimestamp(), longValue2);
      if (longValue3 <= 0L) {
        return 0.0F;
      } else {
        long longValue4 = Math.clamp(this.clamp(260L), 1L, longValue2);
        long longValue5 = Math.clamp(this.clamp(760L), 1L, longValue2);
        long longValue6 = Math.max(longValue2 - longValue5, longValue4);
        if (longValue3 < longValue4) {
          return KillEffectGeometry.computeAmountAndSin((float) longValue3 / (float) longValue4);
        } else if (longValue3 >= longValue6) {
          float floatValue =
              Math.clamp((float) (longValue3 - longValue6) / (float) longValue5, 0.0F, 1.0F);
          return 1.0F - KillEffectGeometry.computeAmountWithAmount(floatValue);
        } else {
          return 1.0F;
        }
      }
    }
  }

  private void pruneAttackMemory() {
    long longValue = System.currentTimeMillis() - 2500L;
    var collection = this.longValuesByInteger.values();
    collection.removeIf(longValue2 -> longValue2 < longValue);
  }

  private float getAmount() {
    return 1.0F;
  }

  public static float isInstanceForZoomEffectSetting() {
    KillEffectModule killEffectModule = isInstanceForKillEffectModule();
    if (killEffectModule != null && killEffectModule.isEnabled()) {
      if (killEffectModule.zoomEffectSetting.matchesState()) {
        float timestamp = killEffectModule.getTimestamp();
        if (timestamp <= 0.0F) {
          return 1.0F;
        }
        float floatValue = 1.0F - (15.0F * timestamp) / 70.0F;
        return Math.clamp(floatValue, 0.5F, 1.0F);
      }
    }
    return 1.0F;
  }

  private boolean canId(LivingEntity livingEntity, DamageSource damageSource) {
    ClientPlayerEntity player = this.instance.player;
    if (player == null) {
      return false;
    } else {
      Long longValue = this.longValuesByInteger.get(livingEntity.getId());
      if (longValue != null && System.currentTimeMillis() - longValue <= 2500L) {
        return true;
      } else {
        return livingEntity.getPrimeAdversary() == player
            ? true
            : damageSource != null && damageSource.getAttacker() == player;
      }
    }
  }

  private long clamp(long longValue, float floatValue) {
    return longValue <= 0L
        ? 0L
        : Math.max(1L, Math.round((float) longValue / Math.clamp(floatValue, 0.25F, 2.0F)));
  }

  private long clamp(long longValue) {
    float amount2 = this.amount;
    return this.clamp(longValue, amount2);
  }

  public static float isInstanceForCameraShakeSetting() {
    KillEffectModule killEffectModule = isInstanceForKillEffectModule();
    if (killEffectModule != null && killEffectModule.isEnabled()) {
      if (killEffectModule.cameraShakeSetting.matchesState()) {
        float timestampForPrimaryStopwatch = killEffectModule.getTimestampForPrimaryStopwatch();
        if (timestampForPrimaryStopwatch <= 0.0F) {
          return 0.0F;
        }
        float floatValue = (float) killEffectModule.primaryStopwatch.getTimestamp() / 1000.0F;
        float floatValue2 =
            (float) (Math.sin(floatValue * 26.0) * 0.65 + Math.sin(floatValue * 16.5) * 0.35);
        return floatValue2
            * 0.8F
            * 2.5F
            * ((1.0F - timestampForPrimaryStopwatch) * (1.0F - timestampForPrimaryStopwatch));
      }
    }
    return 0.0F;
  }

  private float getTimestamp() {
    float timestampForPrimaryStopwatch = this.getTimestampForPrimaryStopwatch();
    return timestampForPrimaryStopwatch <= 0.0F
        ? 0.0F
        : (float) Math.sin(timestampForPrimaryStopwatch * Math.PI);
  }

  private void clampAndResetUpdatedAtMillis() {
    this.enabled = true;
    this.amount = Math.clamp(1.0F, 0.25F, 2.0F);
    this.stopwatch.resetUpdatedAtMillis();
  }

  private boolean isEffectTargets(LivingEntity livingEntity) {
    if (livingEntity == null || livingEntity == this.instance.player) {
      return false;
    } else if (livingEntity instanceof PlayerEntity playerEntity) {
      playerEntity.getName().getString();
      ModuleLookup.matchesState();
      return this.effectTargetsSetting.isSelected("Игроки");
    } else if (livingEntity instanceof AnimalEntity) {
      return this.effectTargetsSetting.isSelected("Животные");
    } else if (livingEntity instanceof MobEntity) {
      return this.effectTargetsSetting.isSelected("Мобы");
    } else {
      return false;
    }
  }

  private void isEffectTargetsForLongValuesByInteger(LivingEntity livingEntity) {
    KillEffectModule killEffectModule = this;
    if (killEffectModule.isEffectTargets(livingEntity)) {
      this.longValuesByInteger.remove(livingEntity.getId());
      killEffectModule = this;
      this.matchesState(livingEntity);
    }
  }

  private float getTimestampForPrimaryStopwatch() {
    if (!this.primaryEnabled) {
      return 0.0F;
    }
    float floatValue = Math.min((float) this.primaryStopwatch.getTimestamp() / 650.0F, 1.0F);
    if (floatValue >= 1.0F) {
      this.primaryEnabled = false;
    }
    return floatValue;
  }

  private long clamp() {
    return this.clamp(5200L);
  }

  private void matchesState(LivingEntity livingEntity) {
    if (this.isEffectTargets(livingEntity)) {
      if (this.instance.player != null && !this.instance.player.isDead()) {
        Vec3d vec3d;
        label21:
        {
          vec3d = livingEntity.getEyePos();
          this.getAmount();
          this.clampAndResetUpdatedAtMillis();
          this.killEffectTiming.clamp(vec3d);
          this.applyEntityPoseStack();
          if (!this.zoomEffectSetting.matchesState()) {
            if (!this.cameraShakeSetting.matchesState()) {
              break label21;
            }
          }
          this.primaryEnabled = true;
          this.primaryStopwatch.resetUpdatedAtMillis();
        }
        if (this.distortionSetting.matchesState()) {
          this.eyePos = vec3d;
          this.secondaryEnabled = true;
          this.secondaryStopwatch.resetUpdatedAtMillis();
        }
      }
    }
  }

  public static float clampForChangeSaturationSetting() {
    KillEffectModule killEffectModule = isInstanceForKillEffectModule();
    if (killEffectModule != null && killEffectModule.isEnabled()) {
      if (killEffectModule.changeSaturationSetting.matchesState()) {
        float floatValue = killEffectModule.clampForStopwatch();
        if (floatValue <= 0.0F) {
          return 1.0F;
        }
        return Math.clamp(1.0F - floatValue, 0.0F, 1.0F);
      }
    }
    return 1.0F;
  }

  private static int computeCountWithCountAmount(int intValue, float floatValue) {
    float floatValue2 = Math.clamp(floatValue, 0.0F, 1.0F);
    int intValue2 = computeCount(intValue);
    int intValue3 = primaryComputeCount(intValue);
    int intValue4 = computeCountForKillEffectModule(intValue);
    int intValue5 = computeCountWithCount(intValue);
    return GlStateSnapshot.computeCount(
        Math.clamp(Math.round(intValue2 + (255 - intValue2) * floatValue2), 0, 255),
        Math.clamp(Math.round(intValue3 + (255 - intValue3) * floatValue2), 0, 255),
        Math.clamp(Math.round(intValue4 + (255 - intValue4) * floatValue2), 0, 255),
        intValue5);
  }

  private static int secondaryComputeCount(int intValue) {
    return 0xFF000000 | intValue & 16777215;
  }

  @Subscribe
  public void onDraw(HudRenderEvent hudRenderEvent) {
    this.getWindow(hudRenderEvent);
  }

  @Subscribe
  public void onWorldRender(WorldRenderEvent worldRenderEvent) {
    if (this.isEnabled() && !RenderCompatibility.canProperty()) {
      this.computeCountAndCount();
      this.computeCount();
      this.computeCountForKillEffectModule();
      this.primaryComputeCount();
      this.secondaryComputeCount();
      this.tertiaryComputeCount();
      this.quaternaryComputeCount();
      this.quinaryComputeCount();
      this.getCamera(worldRenderEvent);
    }
  }

  public static void isInstance(LivingEntity livingEntity, DamageSource damageSource) {
    KillEffectModule killEffectModule = isInstanceForKillEffectModule();
    if (killEffectModule != null && killEffectModule.isEnabled()) {
      killEffectModule.getId(livingEntity, damageSource);
    }
  }
}
