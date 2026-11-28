package water.client.legacy.module;

import dev.wateroffline.OfflineSupport;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.LlamaSpitEntity;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.RaycastContext.FluidHandling;
import net.minecraft.world.RaycastContext.ShapeType;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import water.client.internal.BindSetting;
import water.client.internal.BooleanSetting;
import water.client.internal.ColorSetting;
import water.client.internal.DragCoordinates;
import water.client.internal.GlStateSnapshot;
import water.client.internal.GuiRenderEvent;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.internal.PartyChat;
import water.client.internal.PartyManager;
import water.client.internal.PartyMarker;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.Render2D;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.internal.VoiceState;
import water.client.internal.WorldRenderEvent;
import water.client.internal.WorldRenderLayers;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;

public final class PartyModule extends LegacyModule {
  private static final Identifier texturesParticleGlowIdentifier =
      Identifier.of("waterclient", "textures/particle/glow.png");
  private final BindSetting spitBindSetting;
  private final BindSetting markerSetting;
  private final NumberSetting durationSetting;
  private final BooleanSetting throughWallsSetting;
  private final SeparatorSetting colorSetting;
  private final ModeValue colorModeSetting;
  private final ColorSetting primaryColorSetting;
  private final SeparatorSetting voiceSetting;
  private final BooleanSetting voiceEnabledSetting;
  private final ModeValue voiceActivationSetting;
  private final BindSetting voiceTalkSetting;
  private final NumberSetting voiceThresholdSetting;
  private final NumberSetting voiceVolumeSetting;
  private final BooleanSetting voiceAgcSetting;
  private final NumberSetting voiceMicGainSetting;
  private final BooleanSetting voiceDenoiseSetting;
  private final BooleanSetting voiceMuteSetting;

  private final List<PartyModule.Marker> markers;
  private final List<PartyModule.Marker> markersList;
  private final List<LlamaSpitEntity> llamaSpitEntitys;
  private final Vector4f vector4F;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int count;

  public PartyModule() {
    super(
        "Party",
        "Метки для участников Party. Нажмите бинд, чтобы поставить ping.",
        LegacyCategory.UTILS);
    OptimizationModule.ensureInitialized();
    this.spitBindSetting =
        this.getRunnable(new BindSetting("Плевок", "Плевок ламы туда, куда смотрите.").setKey(-1));
    this.markerSetting =
        this.getRunnable(
            new BindSetting("Метка", "Поставить метку туда, куда смотрите.").setKey(-1));
    this.durationSetting =
        this.getRunnable(
            new NumberSetting("Время метки", "Сколько секунд видна метка (для всех).")
                .setValue(8.0F)
                .computeAmount(1, 60)
                .computeAmount(1));
    this.throughWallsSetting =
        this.getRunnable(new BooleanSetting("Сквозь стены", "Видеть метку сквозь блоки.", true));
    this.colorSetting = this.getRunnable(new SeparatorSetting("Цвет в команде"));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue("Режим цвета", "Цвет метки.", "Радуга", "Радуга", "Клиент", "Свой"));
    ColorSetting colorSetting2 =
        new ColorSetting("Цвет", "Свой цвет метки.", new Color(0, 200, 255, 255));
    this.primaryColorSetting =
        this.getRunnable(
            colorSetting2.computeColorSetting(
                () -> {
                  return this.colorModeSetting.is("Свой");
                }));
    this.voiceSetting = this.getRunnable(new SeparatorSetting("Голосовой чат"));
    this.voiceEnabledSetting =
        this.getRunnable(
            new BooleanSetting("Голос в Party", "Общаться голосом с участниками Party.", false));
    ModeValue modeValue =
        new ModeValue("Активация", "Как включается микрофон.", "Кнопка", "Кнопка", "По голосу");
    this.voiceActivationSetting =
        this.getRunnable(modeValue.computeModeValue(this.voiceEnabledSetting::getValue));
    BindSetting bindSetting =
        new BindSetting("Говорить", "Зажмите, чтобы говорить (push-to-talk).").setKey(86);
    this.voiceTalkSetting =
        this.getRunnable(
            bindSetting.computeBindSetting(
                () -> {
                  OptimizationModule.ensureInitialized();
                  PartyModule partyModule = this;
                  if (partyModule.voiceEnabledSetting.getValue()) {
                    PartyModule partyModule2 = this;
                    if (partyModule2.voiceActivationSetting.is("Кнопка")) {
                      return true;
                    }
                  }
                  return false;
                }));
    NumberSetting amount2 =
        new NumberSetting(
                "Порог голоса",
                "Чувствительность авто-активации (%): выше — нужен более чёткий голос.")
            .setValue(50.0F)
            .computeAmount(0, 100)
            .computeAmount(1);
    this.voiceThresholdSetting =
        this.getRunnable(
            amount2.computeNumberSetting(
                () -> {
                  OptimizationModule.ensureInitialized();
                  PartyModule partyModule3 = this;
                  if (partyModule3.voiceEnabledSetting.getValue()) {
                    PartyModule partyModule4 = this;
                    if (partyModule4.voiceActivationSetting.is("По голосу")) {
                      return true;
                    }
                  }
                  return false;
                }));
    NumberSetting amount3 =
        new NumberSetting("Громкость голоса", "Громкость голоса тиммейтов (%).")
            .setValue(100.0F)
            .computeAmount(0, 200)
            .computeAmount(5);
    this.voiceVolumeSetting =
        this.getRunnable(amount3.computeNumberSetting(this.voiceEnabledSetting::getValue));
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Авто-громкость (AGC)", "Автоматически выравнивать громкость микрофона.", true);
    this.voiceAgcSetting =
        this.getRunnable(booleanSetting.withVisibility(this.voiceEnabledSetting::getValue));
    NumberSetting amount4 =
        new NumberSetting(
                "Чувствительность микрофона",
                "Усиление микрофона (%). Работает, когда AGC выключен.")
            .setValue(100.0F)
            .computeAmount(0, 200)
            .computeAmount(5);
    this.voiceMicGainSetting =
        this.getRunnable(
            amount4.computeNumberSetting(
                () -> {
                  OptimizationModule.ensureInitialized();
                  PartyModule partyModule5 = this;
                  if (partyModule5.voiceEnabledSetting.getValue()) {
                    PartyModule partyModule6 = this;
                    if (!partyModule6.voiceAgcSetting.getValue()) {
                      return true;
                    }
                  }
                  return false;
                }));
    BooleanSetting booleanSetting2 =
        new BooleanSetting("Шумоподавление", "Убирать фоновый шум микрофона (RNNoise).", true);
    this.voiceDenoiseSetting =
        this.getRunnable(booleanSetting2.withVisibility(this.voiceEnabledSetting::getValue));
    BooleanSetting booleanSetting3 =
        new BooleanSetting("Заглушить всех", "Не слышать голос тиммейтов.", false);
    this.voiceMuteSetting =
        this.getRunnable(booleanSetting3.withVisibility(this.voiceEnabledSetting::getValue));
    this.markers = new ArrayList<>();
    this.markersList = new ArrayList<>();
    this.llamaSpitEntitys = new ArrayList<>();
    this.vector4F = new Vector4f();
    this.count = -2100000;
    this.colorModeSetting.setRunnable(this::isForINSTANCE);
    this.primaryColorSetting.setRunnable(this::isForINSTANCE);
    this.isForINSTANCE();
    this.voiceEnabledSetting.setRunnable(this::isEnabledForVoiceEnabledSetting);
    this.voiceActivationSetting.setRunnable(this::getFloat);
    this.voiceThresholdSetting.setRunnable(this::getFloat);
    this.voiceVolumeSetting.setRunnable(this::getFloat);
    this.voiceAgcSetting.setRunnable(this::getFloat);
    this.voiceMicGainSetting.setRunnable(this::getFloat);
    this.voiceDenoiseSetting.setRunnable(this::getFloat);
    this.voiceMuteSetting.setRunnable(this::getFloat);
  }

  private static float clamp(float value) {
    value = MathHelper.clamp(value, 0.0F, 1.0F);
    return value * value * value * (value * (value * 6.0F - 15.0F) + 10.0F);
  }

  @Subscribe
  public void onHud(GuiRenderEvent guiRenderEvent) {
    OptimizationModule.ensureInitialized();
    if (!this.markersList.isEmpty()) {
      DrawContext drawContext = guiRenderEvent.getDrawContext();
      for (PartyModule.Marker marker : this.markersList) {
        this.getMatrices(drawContext, marker);
      }
    }
  }

  @Override
  protected void onDisable() {
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.markersList.clear();
    this.llamaSpitEntitys.forEach(Entity::discard);
    this.llamaSpitEntitys.clear();
    VoiceState.INSTANCE.primaryInitialize();
    VoiceState.INSTANCE.initializeForVoiceState();
    PartyManager.INSTANCE.setPartyMarkerListener(null);
    PartyManager.INSTANCE.initialize();
  }

  @Subscribe
  public void onTick(PlayerUpdateEvent playerUpdateEvent) {
    OptimizationModule.ensureInitialized();
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent()) {
      if (this.voiceEnabledSetting.getValue()) {
        VoiceState.INSTANCE.getString();
        if (this.voiceActivationSetting.is("Кнопка")) {
          boolean flag =
              this.voiceTalkSetting.isBound()
                  && this.instance.getWindow() != null
                  && this.instance.currentScreen == null
                  && this.instance.player != null;
          if (flag
              && this.voiceTalkSetting
                  .getValue()
                  .canBindDevice(this.instance.getWindow().getHandle())) {
          } else {
          }
          VoiceState.INSTANCE.primaryInitialize();
        }
      }
      if (this.instance.getWindow() != null
          && this.instance.currentScreen == null
          && this.instance.player != null
          && this.instance.world != null) {
        this.llamaSpitEntitys.removeIf(
            llamaSpitEntity -> {
              OptimizationModule.ensureInitialized();
              if (!llamaSpitEntity.isRemoved() && llamaSpitEntity.age <= 100) {
                return false;
              }
              llamaSpitEntity.discard();
              return true;
            });
        if (!this.markerSetting.isBound()) {
          this.primaryEnabled = false;
        } else {
          boolean primaryEnabled2 =
              this.markerSetting.getValue().canBindDevice(this.instance.getWindow().getHandle());
          if (primaryEnabled2 && !this.primaryEnabled) {
            this.getRegistryKey();
          }
          this.primaryEnabled = primaryEnabled2;
        }
        if (!this.spitBindSetting.isBound()) {
          this.secondaryEnabled = false;
        } else {
          boolean secondaryEnabled2 =
              this.spitBindSetting.getValue().canBindDevice(this.instance.getWindow().getHandle());
          if (secondaryEnabled2 && !this.secondaryEnabled) {
            this.getCameraPosVec();
          }
          this.secondaryEnabled = secondaryEnabled2;
        }
      } else {
        this.primaryEnabled = false;
        this.secondaryEnabled = false;
      }
    }
  }

  @Override
  protected void onEnable() {
    OfflineSupport.notifyUnavailable(this.getString());
  }

  private static int computeCount(PartyMarker partyMarker, int intValue, float floatValue) {
    OptimizationModule.ensureInitialized();
    if (partyMarker.rainbow()) {
      return computeCount(intValue, floatValue);
    } else {
      int color2 = partyMarker.color() != 0 ? partyMarker.color() | 0xFF000000 : -14628609;
      return GlStateSnapshot.computeCount(color2, floatValue);
    }
  }

  private void computeCount(
      VertexConsumer vertexConsumer,
      Entry matrix,
      PartyMarker partyMarker,
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float y2) {
    float floatValue5 = Math.max(0.01F, floatValue - floatValue2);
    OptimizationModule.ensureInitialized();
    for (int index = 0; index < intValue; index++) {
      double doubleValue = Math.toRadians(index * (360.0 / intValue));
      double doubleValue2 = Math.toRadians((index + 1) * (360.0 / intValue));
      float floatValue6 = (float) Math.cos(doubleValue);
      float floatValue7 = (float) Math.sin(doubleValue);
      float floatValue8 = (float) Math.cos(doubleValue2);
      float floatValue9 = (float) Math.sin(doubleValue2);
      int intValue2 = (int) (index * (360.0 / intValue));
      int color2 = computeCount(partyMarker, intValue2, (floatValue4 * floatValue3));
      if (GlStateSnapshot.computeCountForGlStateSnapshot(color2) > 1) {
        int count2 = GlStateSnapshot.computeCount(color2, 0.0F);
        applyPartyModule(
            vertexConsumer,
            matrix,
            floatValue6,
            floatValue7,
            floatValue8,
            floatValue9,
            floatValue5,
            floatValue,
            y2,
            count2,
            color2);
        applyPartyModule(
            vertexConsumer,
            matrix,
            floatValue6,
            floatValue7,
            floatValue8,
            floatValue9,
            floatValue,
            (floatValue + floatValue2),
            y2,
            color2,
            count2);
      }
    }
  }

  private Vec3d raycastTarget() {
    Vec3d cameraPosVec = this.instance.player.getCameraPosVec(1.0F);
    Vec3d rotationVec = this.instance.player.getRotationVec(1.0F);
    OptimizationModule.ensureInitialized();
    Vec3d end =
        cameraPosVec.add(rotationVec.x * 200.0, rotationVec.y * 200.0, rotationVec.z * 200.0);
    BlockHitResult blockHitResult =
        this.instance.world.raycast(
            new RaycastContext(
                cameraPosVec, end, ShapeType.OUTLINE, FluidHandling.NONE, this.instance.player));
    Vec3d vec = blockHitResult.getType() != Type.MISS ? blockHitResult.getPos() : end;
    double doubleValue = cameraPosVec.distanceTo(vec);
    Box box =
        this.instance
            .player
            .getBoundingBox()
            .stretch(rotationVec.x * 200.0, rotationVec.y * 200.0, rotationVec.z * 200.0)
            .expand(1.0);
    for (Entity entity :
        this.instance.world.getOtherEntities(
            this.instance.player,
            box,
            entity2 -> {
              OptimizationModule.ensureInitialized();
              return entity2 != null && entity2.canHit() && !entity2.isSpectator();
            })) {
      var optional = entity.getBoundingBox().expand(0.25).raycast(cameraPosVec, end);
      double doubleValue2;
      if (optional.isPresent()
          && (doubleValue2 = cameraPosVec.distanceTo(optional.get())) < doubleValue) {
        doubleValue = doubleValue2;
        vec = entity.getEntityPos();
      }
    }
    return vec;
  }

  private float clamp(
      MatrixStack matrixStack,
      VertexConsumer vertexConsumer,
      Quaternionf quaternionf,
      Vec3d vec3d,
      PartyMarker partyMarker,
      long longValue) {
    float floatValue = MathHelper.clamp((float) partyMarker.ageMs(longValue) / 350.0F, 0.0F, 1.0F);
    OptimizationModule.ensureInitialized();
    float floatValue2;
    float floatValue3 =
        floatValue
            * (floatValue2 =
                MathHelper.clamp((float) partyMarker.remainingMs(longValue) / 300.0F, 0.0F, 1.0F));
    if (floatValue3 <= 0.01F) {
      return floatValue3;
    }
    float floatValue4 = clamp(floatValue);
    float floatValue6 = Math.min(floatValue4, clamp(floatValue2));
    float floatValue7 = 0.97F + 0.03F * (float) Math.sin(longValue / 360.0);
    Vec3d vec3d2 = partyMarker.pos();
    matrixStack.push();
    matrixStack.translate(vec3d2.x - vec3d.x, vec3d2.y - vec3d.y, vec3d2.z - vec3d.z);
    Entry matrix = matrixStack.peek();
    float floatValue8 = 0.78F * floatValue6 * floatValue7;
    VertexConsumer vertexConsumer2 = vertexConsumer;
    Entry entry = matrix;
    PartyMarker partyMarker2 = partyMarker;
    this.computeCount(
        vertexConsumer, matrix, partyMarker, 56, floatValue8, 0.4F, 0.16F, floatValue3, 0.1F);
    float floatValue9 = 0.104F;
    vertexConsumer2 = vertexConsumer;
    entry = matrix;
    partyMarker2 = partyMarker;
    this.computeCount(
        vertexConsumer, matrix, partyMarker, 64, floatValue8, 0.085F, 0.82F, floatValue3, 0.104F);
    computeCount(
        vertexConsumer, matrix, partyMarker, floatValue8, (0.3F * floatValue6), floatValue3);
    Vector3f vector3f = quaternionf.transform(new Vector3f(1.0F, 0.0F, 0.0F));
    float floatValue10 = vector3f.x();
    float floatValue11 = vector3f.z();
    float floatValue12 =
        (float) Math.sqrt(floatValue10 * floatValue10 + floatValue11 * floatValue11);
    if (floatValue12 < 1.0E-4F) {
      floatValue10 = 1.0F;
      floatValue11 = 0.0F;
    } else {
      floatValue10 /= floatValue12;
      floatValue11 /= floatValue12;
    }
    computeCount(
        vertexConsumer,
        matrix,
        partyMarker,
        floatValue10,
        floatValue11,
        (0.17F * floatValue6),
        (1.55F * floatValue6),
        (floatValue3 * 0.38F));
    floatValue9 = (1.55F * floatValue6) * 1.03F;
    computeCount(
        vertexConsumer,
        matrix,
        partyMarker,
        floatValue10,
        floatValue11,
        (0.07F * floatValue6),
        floatValue9,
        (floatValue3 * 0.95F));
    matrixStack.pop();
    return floatValue3;
  }

  private void getRegistryKey() {
    OptimizationModule.ensureInitialized();
    if (this.instance.world != null && this.instance.player != null) {
      Vec3d vec3d = this.raycastTarget();
      if (vec3d != null) {
        String text = this.instance.world.getRegistryKey().getValue().toString();
        if (!PartyManager.INSTANCE.sendPing(
            vec3d.x, vec3d.y, vec3d.z, text, this.durationSetting.getInt() * 1000L)) {
          PartyChat.applyChatUtils("error", "Нет связи с Party-сервером.");
        }
      }
    }
  }

  private void resolveLabelOverlap() {
    OptimizationModule.ensureInitialized();
    if (this.markers.size() <= 1) {
      this.markersList.addAll(this.markers);
    } else {
      this.markers.sort((marker, marker2) -> Double.compare(marker.distance, marker2.distance));
      for (PartyModule.Marker marker3 : this.markers) {
        boolean flag = false;
        for (PartyModule.Marker marker4 : this.markersList) {
          if (matchesMarker(marker3, marker4)) {
            flag = true;
            break;
          }
        }
        if (!flag) {
          this.markersList.add(marker3);
        }
      }
    }
  }

  private void clamp(
      Matrix4f matrix4f,
      Matrix4f matrix4f2,
      Vec3d vec3d,
      float floatValue,
      float floatValue2,
      PartyMarker partyMarker,
      Vec3d vec3d2,
      long longValue) {
    float floatValue3 = (float) (vec3d2.y + 2.1);
    Vector4f v =
        this.vector4F.set(
            (float) (vec3d2.x - vec3d.x),
            (float) (floatValue3 - vec3d.y),
            (float) (vec3d2.z - vec3d.z),
            1.0F);
    OptimizationModule.ensureInitialized();
    matrix4f.transform(v);
    matrix4f2.transform(v);
    if (!(v.w <= 1.0E-4F)) {
      float offsetX2 = (v.x / v.w * 0.5F + 0.5F) * floatValue;
      float floatValue4 = (1.0F - (v.y / v.w * 0.5F + 0.5F)) * floatValue2;
      if (!Float.isNaN(offsetX2) && !Float.isNaN(floatValue4)) {
        double doubleValue = this.instance.player.squaredDistanceTo(vec3d2.x, vec3d2.y, vec3d2.z);
        double doubleValue2 = Math.sqrt(doubleValue);
        float floatValue5 = MathHelper.clamp((float) ((doubleValue2 - 16.0) / 6.0), 0.0F, 1.0F);
        float floatValue6 = clamp(floatValue5);
        float floatValue7 =
            MathHelper.clamp((float) partyMarker.ageMs(longValue) / 350.0F, 0.0F, 1.0F);
        float floatValue8;
        float floatValue9 =
            floatValue7
                * (floatValue8 =
                    MathHelper.clamp(
                        (float) partyMarker.remainingMs(longValue) / 300.0F, 0.0F, 1.0F))
                * floatValue6;
        if (!(floatValue9 <= 0.02F)) {
          float floatValue10 = clamp(floatValue7);
          float nativeScale2 = 0.62F + 0.38F * Math.min(floatValue10, clamp(floatValue8));
          int intValue = (int) Math.round(doubleValue2);
          String icon2 = partyMarker.from();
          float floatValue12 = Render2D.width("montserrat-semibold", icon2, 6.0F);
          float floatValue13 = Render2D.width("montserrat-medium", intValue + " м", 6.5F);
          float height2 = Math.max(6.0F, 6.5F) + 6.0F;
          boolean flag = partyMarker.rainbow();
          int color2 = partyMarker.color() != 0 ? partyMarker.color() | 0xFF000000 : -14628609;
          this.markers.add(
              new PartyModule.Marker(
                  offsetX2,
                  (offsetX2 - (16.4F + floatValue12 + 4.0F + floatValue13) * 0.5F),
                  (floatValue4 - 4.5F - height2),
                  (16.4F + floatValue12 + 4.0F + floatValue13),
                  height2,
                  icon2,
                  intValue,
                  floatValue9,
                  nativeScale2,
                  doubleValue,
                  flag,
                  color2));
        }
      }
    }
  }

  private static int computeCount(int intValue, float value) {
    int intValue2 = (int) ((System.currentTimeMillis() / 8L + intValue) % 360L);
    int intValue3 = RenderThreadChecks.HSBtoRGB(intValue2, 1.0F, 1.0F);
    return GlStateSnapshot.computeCount(
        intValue3 >>> 16 & 0xFF,
        intValue3 >>> 8 & 0xFF,
        intValue3 & 0xFF,
        Math.round(MathHelper.clamp(value, 0.0F, 1.0F) * 255.0F));
  }

  private int is() {
    OptimizationModule.ensureInitialized();
    if (this.colorModeSetting.is("Клиент")) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      return instanceForINSTANCE != null
          ? instanceForINSTANCE.computeCountForInterfaceModule()
          : -14628609;
    } else {
      return this.primaryColorSetting.getColor() | 0xFF000000;
    }
  }

  private static void applyRender2D(float floatValue, float floatValue2, int intValue) {
    int intValue2 = Math.max(4, Math.round(9.0F));
    OptimizationModule.ensureInitialized();
    for (int index = 0; index < intValue2; index++) {
      float floatValue3 = (float) index / intValue2;
      Render2D.applyRender2DWithAmountAmountAmount(
          floatValue - (8.0F * (1.0F - floatValue3)) * 0.5F,
          floatValue2 + 4.5F * floatValue3,
          (8.0F * (1.0F - floatValue3)),
          4.5F / intValue2 + 0.7F,
          intValue);
    }
  }

  private void isEnabledForVoiceEnabledSetting() {
    OptimizationModule.ensureInitialized();
    if (this.voiceEnabledSetting.getValue() && this.isEnabled()) {
      VoiceState.INSTANCE.initialize();
      this.getFloat();
    } else {
      VoiceState.INSTANCE.primaryInitialize();
      VoiceState.INSTANCE.initializeForVoiceState();
    }
  }

  private void getCameraPosVec() {
    OptimizationModule.ensureInitialized();
    if (this.instance.world != null && this.instance.player != null) {
      Vec3d cameraPosVec = this.instance.player.getCameraPosVec(1.0F);
      Vec3d rotationVec = this.instance.player.getRotationVec(1.0F);
      String text = this.instance.world.getRegistryKey().getValue().toString();
      if (!PartyManager.INSTANCE.sendSpit(
          cameraPosVec.x,
          cameraPosVec.y,
          cameraPosVec.z,
          rotationVec.x,
          rotationVec.y,
          rotationVec.z,
          text)) {
        PartyChat.applyChatUtils("error", "Нет связи с Party-сервером.");
      }
    }
  }

  private boolean isColorMode() {
    return this.colorModeSetting.is("Радуга");
  }

  private static boolean matchesMarker(PartyModule.Marker marker, PartyModule.Marker marker2) {
    OptimizationModule.ensureInitialized();
    return marker.x - 2.0F < marker2.x + marker2.width + 2.0F
        && marker.x + marker.width + 2.0F > marker2.x - 2.0F
        && marker.y - 2.0F < marker2.y + marker2.height + 2.0F
        && marker.y + marker.height + 2.0F > marker2.y - 2.0F;
  }

  private static void computeCount(
      VertexConsumer vertexConsumer,
      Entry matrix,
      PartyMarker partyMarker,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    OptimizationModule.ensureInitialized();
    int color2 = computeCount(partyMarker, 0, floatValue5);
    if (GlStateSnapshot.computeCountForGlStateSnapshot(color2) > 1) {
      int count2 = GlStateSnapshot.computeCount(color2, 0.0F);
      float x2 = floatValue * floatValue3;
      float z = floatValue2 * floatValue3;
      vertexConsumer.vertex(matrix, -x2, 0.1F, -z).texture(0.0F, 0.5F).color(color2);
      vertexConsumer.vertex(matrix, x2, 0.1F, z).texture(1.0F, 0.5F).color(color2);
      vertexConsumer.vertex(matrix, x2, (0.1F + floatValue4), z).texture(1.0F, 0.5F).color(count2);
      vertexConsumer
          .vertex(matrix, -x2, (0.1F + floatValue4), -z)
          .texture(0.0F, 0.5F)
          .color(count2);
    }
  }

  private void getFloat() {
    VoiceState INSTANCE = VoiceState.INSTANCE;
    if (!this.voiceActivationSetting.is("По голосу")) {
      ;
    }
    INSTANCE.secondaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceThresholdSetting.getFloat();
    INSTANCE.tertiaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceVolumeSetting.getFloat();
    INSTANCE.quaternaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceAgcSetting.getValue();
    INSTANCE.quinaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceMicGainSetting.getFloat();
    INSTANCE.senaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceDenoiseSetting.getValue();
    INSTANCE.septenaryInitialize();
    INSTANCE = VoiceState.INSTANCE;
    this.voiceMuteSetting.getValue();
    INSTANCE.octonaryInitialize();
  }

  private static void computeCount(
      VertexConsumer vertexConsumer,
      Entry matrix,
      PartyMarker partyMarker,
      float floatValue,
      float floatValue2,
      float floatValue3) {
    OptimizationModule.ensureInitialized();
    PartyMarker partyMarker2 = partyMarker;
    int color2 = computeCount(partyMarker, 0, (floatValue3 * 0.4F));
    if (GlStateSnapshot.computeCountForGlStateSnapshot(color2) > 1) {
      GlStateSnapshot.computeCount(color2, 0.0F);
      for (int index = 0; index < 48; index++) {
        double doubleValue = Math.toRadians(index * 7.5);
        double doubleValue2 = Math.toRadians((index + 1) * 7.5);
        float x2 = (float) Math.cos(doubleValue) * floatValue;
        float z = (float) Math.sin(doubleValue) * floatValue;
        float x3 = (float) Math.cos(doubleValue2) * floatValue;
        float z2 = (float) Math.sin(doubleValue2) * floatValue;
        int intValue = (int) (index * 7.5);
        partyMarker2 = partyMarker;
        int color3 = computeCount(partyMarker, intValue, (floatValue3 * 0.4F));
        int count2 = GlStateSnapshot.computeCount(color3, 0.0F);
        vertexConsumer.vertex(matrix, x2, 0.1F, z).texture(0.5F, 0.5F).color(color3);
        vertexConsumer.vertex(matrix, x3, 0.1F, z2).texture(0.5F, 0.5F).color(color3);
        vertexConsumer
            .vertex(matrix, x3, (0.1F + floatValue2), z2)
            .texture(0.5F, 0.5F)
            .color(count2);
        vertexConsumer
            .vertex(matrix, x2, (0.1F + floatValue2), z)
            .texture(0.5F, 0.5F)
            .color(count2);
      }
    }
  }

  private void isForINSTANCE() {
    PartyManager INSTANCE = PartyManager.INSTANCE;
    int intValue = this.is();
    INSTANCE.setLocalColor(intValue, this.isColorMode());
  }

  private static void applyPartyModule(
      VertexConsumer vertexConsumer,
      Entry matrix,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float y2,
      int argb,
      int argb2) {
    vertexConsumer
        .vertex(matrix, floatValue * floatValue5, y2, floatValue2 * floatValue5)
        .texture(0.5F, 0.5F)
        .color(argb);
    vertexConsumer
        .vertex(matrix, floatValue3 * floatValue5, y2, floatValue4 * floatValue5)
        .texture(0.5F, 0.5F)
        .color(argb);
    vertexConsumer
        .vertex(matrix, floatValue3 * floatValue6, y2, floatValue4 * floatValue6)
        .texture(0.5F, 0.5F)
        .color(argb2);
    vertexConsumer
        .vertex(matrix, floatValue * floatValue6, y2, floatValue2 * floatValue6)
        .texture(0.5F, 0.5F)
        .color(argb2);
  }

  private void getMatrices(DrawContext drawContext, PartyModule.Marker marker) {
    OptimizationModule.ensureInitialized();
    boolean flag = marker.nativeScale < 0.999F;
    if (flag) {
      float y2 = marker.y + marker.height * 0.5F;
      drawContext.getMatrices().pushMatrix();
      drawContext.getMatrices().translate(marker.offsetX, y2);
      drawContext.getMatrices().scale(marker.nativeScale, marker.nativeScale);
      drawContext.getMatrices().translate(-marker.offsetX, -y2);
    }
    int count2 = GlStateSnapshot.computeCount(-435023336, marker.primaryAmount);
    int intValue;
    if (marker.enabled) {
      float primaryAmount2 = marker.primaryAmount;
      intValue = computeCount(0, primaryAmount2);
    } else {
      intValue = GlStateSnapshot.computeCount(marker.color, marker.primaryAmount);
    }
    int count3 = GlStateSnapshot.computeCount(-1, marker.primaryAmount);
    int count4 = GlStateSnapshot.computeCount(-4011820, marker.primaryAmount);
    Render2D.getBatchedBlurRenderer(drawContext);
    Render2D.applyRender2DWithAmountAmountAmount(
        marker.x, marker.y, marker.width, marker.height, marker.height * 0.5F, count2);
    float floatValue = marker.y + marker.height - 0.5F;
    float offsetX2 = marker.offsetX;
    applyRender2D(offsetX2, floatValue, count2);
    Render2D.flush();
    Render2D.getBatchedBlurRenderer(drawContext);
    float y3 = marker.y + marker.height * 0.5F;
    float floatValue2 = marker.x + 5.0F;
    Render2D.applyRender2D(floatValue2 + 1.7F, y3, 1.7F, intValue);
    float floatValue3;
    Render2D.applyRender2D(
        "montserrat-semibold",
        marker.icon,
        floatValue3 = floatValue2 + 6.4F,
        y3 - 3.0F - 0.5F,
        6.0F,
        count3);
    Render2D.applyRender2D(
        "montserrat-medium",
        marker.count + " м",
        floatValue3 + (Render2D.width("montserrat-semibold", marker.icon, 6.0F) + 4.0F),
        y3 - 3.25F - 0.5F,
        6.5F,
        count4);
    Render2D.flush();
    if (flag) {
      drawContext.getMatrices().popMatrix();
    }
  }

  @Subscribe
  public void onWorldRender(WorldRenderEvent worldRenderEvent) {
    this.markersList.clear();
    this.markers.clear();
    OptimizationModule.ensureInitialized();
    var partyMarkers = PartyManager.INSTANCE.getPartyMarkers();
    if (!partyMarkers.isEmpty() && this.instance.world != null && this.instance.player != null) {
      long longValue = System.currentTimeMillis();
      partyMarkers.removeIf(partyMarker -> partyMarker.expired(longValue));
      if (!partyMarkers.isEmpty()) {
        String text = this.instance.world.getRegistryKey().getValue().toString();
        Camera camera =
            worldRenderEvent.getCamera() != null
                ? worldRenderEvent.getCamera()
                : this.instance.gameRenderer.getCamera();
        Vec3d cameraPos = camera.getCameraPos();
        Quaternionf rotation = camera.getRotation();
        Matrix4f matrix4F = worldRenderEvent.getMatrix4F();
        Matrix4f primaryMatrix4F = worldRenderEvent.getPrimaryMatrix4F();
        float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
        float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
        MatrixStack matrixStack = worldRenderEvent.getMatrixStack();
        Immediate entityVertexConsumers =
            this.instance.getBufferBuilders().getEntityVertexConsumers();
        RenderLayer layer =
            this.throughWallsSetting.getValue()
                ? WorldRenderLayers.primaryLayer
                : WorldRenderLayers.layerRenderLayer;
        VertexConsumer buffer = entityVertexConsumers.getBuffer(layer);
        for (PartyMarker partyMarker2 :
            (java.lang.Iterable<PartyMarker>) (java.lang.Iterable<?>) partyMarkers) {
          if (partyMarker2.finiteAndSafe() && text.equals(partyMarker2.dim())) {
            PartyModule partyModule = this;
            if (!(partyModule.clamp(
                    matrixStack, buffer, rotation, cameraPos, partyMarker2, longValue)
                <= 0.02F)) {
              Vec3d vec3d = partyMarker2.pos();
              partyModule = this;
              this.clamp(
                  matrix4F,
                  primaryMatrix4F,
                  cameraPos,
                  windowAndFramebufferWidth,
                  windowAndFramebufferHeight,
                  partyMarker2,
                  vec3d,
                  longValue);
            }
          }
        }
        entityVertexConsumers.draw(layer);
        this.resolveLabelOverlap();
      }
    }
  }

  public static final class Marker {
    String icon;
    int count;
    float offsetX;
    float amount;
    float x;
    float y;
    float width;
    float height;
    float nativeScale;
    float primaryAmount;
    boolean enabled;
    int color;
    int primaryCount;
    double distance;

    public Marker(
        float offsetX2,
        float x2,
        float y2,
        float width2,
        float height2,
        String icon2,
        int count2,
        float primaryAmount2,
        float nativeScale2,
        double distance2,
        boolean enabled2,
        int color2) {
      this.offsetX = offsetX2;
      this.x = x2;
      this.y = y2;
      this.width = width2;
      this.height = height2;
      this.icon = icon2;
      this.count = count2;
      this.primaryAmount = primaryAmount2;
      this.nativeScale = nativeScale2;
      this.distance = distance2;
      this.enabled = enabled2;
      this.color = color2;
    }
  }
}
