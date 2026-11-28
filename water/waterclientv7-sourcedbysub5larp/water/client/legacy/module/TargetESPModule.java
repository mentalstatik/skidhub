package water.client.legacy.module;

import java.awt.Color;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector4f;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.ColorSetting;
import water.client.internal.DragCoordinates;
import water.client.internal.EntityRenderEvent;
import water.client.internal.GlStateSnapshot;
import water.client.internal.GuiRenderEvent;
import water.client.internal.ImageRenderer;
import water.client.internal.ModeValue;
import water.client.internal.NumberSetting;
import water.client.internal.ParticleFxRenderer;
import water.client.internal.Render2D;
import water.client.internal.RenderThreadChecks;
import water.client.internal.ScissorIdAllocator;
import water.client.internal.ScissorIdProvider;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.internal.TargetRenderLayers;
import water.client.internal.TargetRenderState;
import water.client.internal.TargetScissorId;
import water.client.internal.ThemeSettings;
import water.client.internal.WorldRenderEvent;
import water.client.internal.WorldToScreen;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class TargetESPModule extends LegacyModule {
  private static final int COUNT = GlStateSnapshot.computeCount(127, 242, 255, 255);
  private static final int rGBCount = GlStateSnapshot.computeCount(255, 50, 150, 255);
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private static TargetESPModule INSTANCE;
  private final SeparatorSetting styleSetting = this.getRunnable(new SeparatorSetting("Стиль"));
  private final ModeValue styleSettingModeValue =
      this.getRunnable(
          new ModeValue(
              "Стиль",
              "Внешний вид подсветки цели.",
              "Hit Bubble",
              "Аура",
              "Окружность",
              "2D Картинка",
              "Hit Bubble",
              "Liquid Ring"));
  private final BooleanSetting markerAdditiveSetting;
  private final NumberSetting radiusSetting;
  private final NumberSetting circleTiltSetting;
  private final NumberSetting speedSetting;
  private final NumberSetting thicknessSetting;
  private final NumberSetting glowStrengthSetting;
  private final SeparatorSetting colorsSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting colorSetting;
  private final ColorSetting color2Setting;
  private final SeparatorSetting displaySetting;
  private final BooleanSetting onlyOnHitSetting;
  private final BooleanSetting throughWallsSetting;
  private final NumberSetting circleHeightSetting;
  private final NumberSetting brightnessSetting;
  private final NumberSetting bubbleSizeSetting;
  private final NumberSetting hitDurationSetting;
  private final NumberSetting liquidRadiusSetting;
  private final NumberSetting liquidSpeedSetting;
  private final NumberSetting liquidWidthSetting;
  private double distance;
  private ParticleFxRenderer particleFxRenderer;
  private Vec3d vec3D;
  private long updatedAtMillis;
  private ClientWorld clientWorld;
  private float offsetX;
  private float waterclient_chatAnimDisplacement;
  private boolean enabled;
  private boolean primaryEnabled;
  private float amount;
  private LivingEntity target;
  private Vec3d lerpedPos;
  private Vec3d lerpedPosVec3D;
  private long updatedAtMillisTimestamp;
  private boolean secondaryEnabled;
  private int id;
  private int idCount;
  private long timestamp;
  private float alpha;
  private float hurtProgress;
  private float chainImpactProgress;
  private long primaryUpdatedAtMillis;
  private long secondaryUpdatedAtMillis;
  private float rad;
  private float floatValue;

  public TargetESPModule() {
    super("Target ESP", "Подсвечивает последнюю атакованную цель.", LegacyCategory.VISUALS);
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Свечение картинки",
            "Складывает картинку с фоном: чёрный не рисуется, яркие места светятся.",
            true);
    this.markerAdditiveSetting =
        this.getRunnable(
            booleanSetting.visibleWhen(
                () -> {
                  return this.styleSettingModeValue.is("2D Картинка");
                }));
    NumberSetting numberSetting =
        new NumberSetting("Радиус", "Радиус круга.")
            .computeAmount(1.3F, 1.5F)
            .computeAmount(0.01F)
            .setValue(1.4F);
    this.radiusSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Окружность");
                }));
    NumberSetting numberSetting2 =
        new NumberSetting("Наклон", "Наклон плоскости круга, градусы.")
            .computeAmount(20.0F, 60.0F)
            .computeAmount(1.0F)
            .setValue(40.0F);
    this.circleTiltSetting =
        this.getRunnable(
            numberSetting2.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Окружность");
                }));
    NumberSetting numberSetting3 =
        new NumberSetting("Скорость", "Скорость вращения круга.")
            .computeAmount(1.0F, 3.0F)
            .computeAmount(0.1F)
            .setValue(2.0F);
    this.speedSetting =
        this.getRunnable(
            numberSetting3.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Окружность");
                }));
    NumberSetting numberSetting4 =
        new NumberSetting("Толщина", "Толщина полумесяцев.")
            .computeAmount(1.5F, 2.5F)
            .computeAmount(0.05F)
            .setValue(1.75F);
    this.thicknessSetting =
        this.getRunnable(
            numberSetting4.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Окружность");
                }));
    NumberSetting numberSetting5 =
        new NumberSetting("Сила свечения", "Сила блум-свечения.")
            .computeAmount(1.0F, 3.0F)
            .computeAmount(0.1F)
            .setValue(2.0F);
    this.glowStrengthSetting =
        this.getRunnable(
            numberSetting5.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Окружность");
                }));
    this.colorsSetting = this.getRunnable(new SeparatorSetting("Цвета"));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим цвета",
                "Режим цвета подсветки цели.",
                "Радуга",
                "Радуга",
                "Клиент",
                "Свой"));
    this.secondColorSetting =
        this.getRunnable(
            new BooleanSetting("Второй цвет", "Использовать второй свой цвет.", false));
    this.colorSetting =
        this.getRunnable(new ColorSetting("Цвет", "Основной цвет.", new Color(255, 255, 255, 255)));
    this.color2Setting =
        this.getRunnable(
            new ColorSetting(
                "Цвет 2",
                "Второй цвет.",
                new Color(GlStateSnapshot.computeCount(-1, rGB, 0.7F), true)));
    this.displaySetting = this.getRunnable(new SeparatorSetting("Отображение"));
    this.onlyOnHitSetting =
        this.getRunnable(
            new BooleanSetting(
                "Только при ударе",
                "Показывать подсветку цели только после нанесённого удара.",
                false));
    this.throughWallsSetting =
        this.getRunnable(
            new BooleanSetting("Сквозь стены", "Видеть подсветку цели сквозь стены.", false));
    NumberSetting numberSetting6 =
        new NumberSetting("Высота круга", "Высота светящегося кольца.")
            .computeAmount(1.0F, 1.75F)
            .computeAmount(0.05F)
            .setValue(1.0F);
    this.circleHeightSetting =
        this.getRunnable(
            numberSetting6.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Аура");
                }));
    NumberSetting numberSetting7 =
        new NumberSetting("Яркость", "Яркость свечения.")
            .computeAmount(0.1F, 0.25F)
            .computeAmount(0.01F)
            .setValue(0.15F);
    this.brightnessSetting =
        this.getRunnable(
            numberSetting7.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Аура");
                }));
    NumberSetting numberSetting8 =
        new NumberSetting("Bubble Size", "Radius of the expanding hit bubble")
            .computeAmount(0.25F, 0.85F)
            .computeAmount(0.01F)
            .setValue(0.48F);
    this.bubbleSizeSetting =
        this.getRunnable(
            numberSetting8.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Hit Bubble");
                }));
    NumberSetting numberSetting9 =
        new NumberSetting("Hit Duration", "Seconds the effect remains after your last attack")
            .computeAmount(0.3F, 4.0F)
            .computeAmount(0.1F)
            .setValue(1.2F);
    this.hitDurationSetting =
        this.getRunnable(
            numberSetting9.computeNumberSetting(
                () -> {
                  return this.onlyOnHitSetting.getValue();
                }));
    NumberSetting numberSetting10 =
        new NumberSetting("Liquid Radius", "Distance of the liquid ring from the target")
            .computeAmount(0.8F, 1.8F)
            .computeAmount(0.05F)
            .setValue(1.0F);
    this.liquidRadiusSetting =
        this.getRunnable(
            numberSetting10.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Liquid Ring");
                }));
    NumberSetting numberSetting11 =
        new NumberSetting("Liquid Speed", "Speed of the flowing ring around the target")
            .computeAmount(0.2F, 3.0F)
            .computeAmount(0.1F)
            .setValue(1.0F);
    this.liquidSpeedSetting =
        this.getRunnable(
            numberSetting11.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Liquid Ring");
                }));
    NumberSetting numberSetting12 =
        new NumberSetting("Liquid Width", "Thickness of the liquid surface")
            .computeAmount(0.06F, 0.24F)
            .computeAmount(0.01F)
            .setValue(0.13F);
    this.liquidWidthSetting =
        this.getRunnable(
            numberSetting12.computeNumberSetting(
                () -> {
                  return this.styleSettingModeValue.is("Liquid Ring");
                }));
    this.id = Integer.MIN_VALUE;
    this.idCount = Integer.MIN_VALUE;
    this.secondaryUpdatedAtMillis = System.currentTimeMillis();
    this.floatValue = Float.NaN;
    INSTANCE = this;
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

  public static TargetESPModule getINSTANCEForINSTANCE() {
    TargetESPModule instance = LegacyModuleManager.getINSTANCE().isInstance(TargetESPModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private static int computeCount(int intValue, float value) {
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    int intValue3 = RenderThreadChecks.HSBtoRGB(intValue2, 1.0F, 1.0F);
    return GlStateSnapshot.computeCount(
        intValue3 >>> 16 & 0xFF,
        intValue3 >>> 8 & 0xFF,
        intValue3 & 0xFF,
        Math.round(MathHelper.clamp(value, 0.0F, 1.0F) * 255.0F));
  }

  private static int computeCount(int intValue, int intValue2, int rGB2) {
    int intValue3 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    intValue3 = intValue3 >= 180 ? 360 - intValue3 : intValue3;
    return GlStateSnapshot.computeCount(intValue2, rGB2, intValue3 / 180.0F);
  }

  @Override
  protected void onDisable() {
    this.distance = 0.0;
    this.resetTarget();
    Object value = null;
    this.vec3D = (Vec3d) value;
    Object value2 = null;
    this.clientWorld = (ClientWorld) value2;
    if (this.particleFxRenderer != null) {
      this.particleFxRenderer.close();
      Object value3 = null;
      this.particleFxRenderer = (ParticleFxRenderer) value3;
    }
  }

  private static int computeCountWithCountAmount(int intValue, float floatValue2) {
    int intValue2 = intValue >> 16 & 0xFF;
    int intValue3 = intValue >> 8 & 0xFF;
    int intValue4 = intValue & 0xFF;
    intValue2 += Math.round((255 - intValue2) * floatValue2);
    intValue3 += Math.round((255 - intValue3) * floatValue2);
    intValue4 += Math.round((255 - intValue4) * floatValue2);
    return (intValue >>> 24 & 0xFF) << 24 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  private void resetTarget() {
    Object value = null;
    this.target = (LivingEntity) value;
    this.idCount = Integer.MIN_VALUE;
    this.timestamp = 0L;
    Object value2 = null;
    this.lerpedPos = (Vec3d) value2;
    Object value3 = null;
    this.lerpedPosVec3D = (Vec3d) value3;
    this.secondaryEnabled = false;
    this.id = Integer.MIN_VALUE;
    this.alpha = 0.0F;
    this.hurtProgress = 0.0F;
    this.chainImpactProgress = 0.0F;
    this.floatValue = Float.NaN;
    this.enabled = false;
    this.primaryEnabled = false;
    this.amount = 0.0F;
  }

  private LivingEntity getEntity() {
    if (this.instance.crosshairTarget instanceof EntityHitResult entityHitResult) {
      if (!(entityHitResult.getEntity() instanceof LivingEntity livingEntity
          && livingEntity != this.instance.player)) {
        return null;
      } else {
        return livingEntity.isAlive()
                && !livingEntity.isRemoved()
                && !(livingEntity.getHealth() <= 0.0F)
            ? livingEntity
            : null;
      }
    } else {
      return null;
    }
  }

  private int computeCountForColorModeSetting(int intValue, float floatValue2) {
    if (this.colorModeSetting.is("Радуга")) {
      return computeCount(intValue, floatValue2);
    }
    int intValue2;
    int color;
    if (this.colorModeSetting.is("Клиент")) {
      int[] counT_ARRAY = ClientPaletteBuffer.getCOUNT_ARRAY();
      if (counT_ARRAY != null && counT_ARRAY.length >= 2) {
        return GlStateSnapshot.computeCount(computeCount(intValue, counT_ARRAY), floatValue2);
      }
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      if (instanceForINSTANCE != null) {
        color = instanceForINSTANCE.computeCountForInterfaceModule();
        intValue2 =
            instanceForINSTANCE.isClientColorForSecondColorSetting()
                ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
                : color;
      } else {
        color = computeCount();
        intValue2 = GlStateSnapshot.computeCount(color, rGB, 0.7F);
      }
    } else {
      color = this.colorSetting.getColor();
      int intValue3;
      if (this.secondColorSetting.getValue()) {
        intValue3 = this.color2Setting.getColor();
      } else {
        intValue3 = this.colorSetting.getColor();
      }
      intValue2 = intValue3;
    }
    if (color == intValue2) {
      return GlStateSnapshot.computeCount(color, floatValue2);
    }
    return GlStateSnapshot.computeCount(computeCount(intValue, color, intValue2), floatValue2);
  }

  private void getWindow(
      MatrixStack matrixStack, Matrix4f mat, Vec3d vec3d, LivingEntity livingEntity) {
    float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
    float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
    if (windowAndFramebufferWidth < 1.0F || windowAndFramebufferHeight < 1.0F) {
      this.enabled = false;
    } else if (mat != null) {
      double doubleValue = this.lerpedPos.y + (livingEntity.getStandingEyeHeight() + 0.4F) * 0.5F;
      Matrix4f matrix4f = new Matrix4f(mat).mul(matrixStack.peek().getPositionMatrix());
      float x = (float) (this.lerpedPos.x - vec3d.x);
      float y = (float) (doubleValue - vec3d.y);
      Vector4f vector4f =
          matrix4f.transform(new Vector4f(x, y, (float) (this.lerpedPos.z - vec3d.z), 1.0F));
      if (vector4f.w <= 1.0E-4F) {
        this.enabled = false;
        this.primaryEnabled = false;
      } else {
        float offsetX2 = (vector4f.x / vector4f.w * 0.5F + 0.5F) * windowAndFramebufferWidth;
        float waterclient_chatAnimDisplacement2 =
            (1.0F - (vector4f.y / vector4f.w * 0.5F + 0.5F)) * windowAndFramebufferHeight;
        if (this.primaryEnabled) {
          this.offsetX = (this.offsetX + (offsetX2 - this.offsetX) * 0.5F);
          this.waterclient_chatAnimDisplacement =
              (this.waterclient_chatAnimDisplacement
                  + (waterclient_chatAnimDisplacement2 - this.waterclient_chatAnimDisplacement)
                      * 0.5F);
        } else {
          this.offsetX = offsetX2;
          this.waterclient_chatAnimDisplacement = waterclient_chatAnimDisplacement2;
          this.primaryEnabled = true;
        }
        this.amount =
            (livingEntity.hurtTime > 0
                ? (float) Math.abs(Math.sin(livingEntity.hurtTime * 0.3141592653589793))
                : 0.0F);
        this.enabled = true;
      }
    }
  }

  @Subscribe
  private void onHudMarker(GuiRenderEvent guiRenderEvent) {
    if (this.isEnabled()) {
      if (this.styleSettingModeValue.is("2D Картинка")) {
        if (this.enabled) {
          if (!(this.alpha <= 0.01F)) {
            DrawContext drawContext = guiRenderEvent.getDrawContext();
            if (drawContext == null) {
              return;
            }
            long longValue = System.currentTimeMillis();
            double doubleValue = (Math.sin(longValue / 500.0) + 1.0) / 2.0;
            float floatValue2 = (float) MathHelper.clamp(doubleValue * 90.0, 0.0, 90.0);
            float floatValue3 = (float) MathHelper.clamp(doubleValue * 1.1, 0.9, 1.1);
            float floatValue4 =
                (float)
                    MathHelper.clamp(
                        (Math.sin(longValue / 1000.0) + 1.0) / 2.0 * 360.0, 0.0, 360.0);
            float floatValue5 = 100.0F * floatValue3;
            int count = this.computeCount(0);
            int count2 = this.computeCount(90);
            int count3 = this.computeCount(180);
            int count4 = this.computeCount(270);
            drawContext.getMatrices().pushMatrix();
            try {
              Matrix3x2fStack matrices = drawContext.getMatrices();
              matrices.translate(this.offsetX, this.waterclient_chatAnimDisplacement);
              drawContext
                  .getMatrices()
                  .rotate((float) Math.toRadians((45.0F - (floatValue2 - 45.0F) + floatValue4)));
              matrices = drawContext.getMatrices();
              float x = -this.offsetX;
              matrices.translate(x, -this.waterclient_chatAnimDisplacement);
              Render2D.getBatchedBlurRenderer(drawContext);
              ImageRenderer.setAdditive(this.markerAdditiveSetting.getValue());
              x = this.offsetX - floatValue5 * 0.5F;
              float y = this.waterclient_chatAnimDisplacement - floatValue5 * 0.5F;
              float radiusTR = count;
              float radiusBR = count2;
              float radiusBL = count3;
              Render2D.enqueue(
                  "waterclient:textures/targetesp/marker.png",
                  x,
                  y,
                  floatValue5,
                  radiusTR,
                  radiusBR,
                  radiusBL,
                  count4);
              Render2D.flush();
              ImageRenderer.setAdditive(false);
            } finally {
              ImageRenderer.setAdditive(false);
              drawContext.getMatrices().popMatrix();
              Render2D.getBatchedBlurRenderer(drawContext);
            }
            return;
          }
        }
      }
    }
  }

  private int computeCount(int intValue) {
    int intValue2;
    if (this.colorModeSetting.is("Радуга")) {
      float alpha2 = this.alpha;
      intValue2 = computeCount(intValue, alpha2);
    } else {
      if (this.colorModeSetting.is("Клиент")) {
        int[] countForCOUNT_ARRAYCountArray = ThemeSettings.computeCountForCOUNT_ARRAYCountArray();
        int intValue3 =
            countForCOUNT_ARRAYCountArray[
                Math.floorMod(intValue / 90, countForCOUNT_ARRAYCountArray.length)];
        intValue2 = GlStateSnapshot.computeCount((intValue3 | 0xFF000000), this.alpha);
      } else {
        boolean flag = this.secondColorSetting.getValue() && (intValue / 90 & 1) != 0;
        int color;
        if (flag) {
          color = this.color2Setting.getColor();
        } else {
          color = this.colorSetting.getColor();
        }
        intValue2 = GlStateSnapshot.computeCount(color, this.alpha);
      }
    }
    if (this.amount <= 0.001F) {
      return intValue2;
    }
    int count = GlStateSnapshot.computeCount(255, 0, 0, (int) (255.0F * this.alpha));
    return GlStateSnapshot.computeCount(
        intValue2, count, MathHelper.clamp(this.amount, 0.0F, 1.0F));
  }

  private float computeAmount(long updatedAtMillis2) {
    float floatValue2 = (float) (updatedAtMillis2 - this.secondaryUpdatedAtMillis);
    this.secondaryUpdatedAtMillis = updatedAtMillis2;
    floatValue2 = Math.max(1.0F, Math.min(floatValue2, 100.0F));
    return floatValue2 / 16.666666F;
  }

  @Subscribe
  private void onAttack(EntityRenderEvent entityRenderEvent) {
    if (!entityRenderEvent.isEnabledForEnabled()) {
      if (entityRenderEvent.getEntity() instanceof LivingEntity target2
          && target2 != this.instance.player
          && target2.isAlive()) {
        this.target = target2;
        this.primaryUpdatedAtMillis = System.currentTimeMillis();
        this.timestamp = this.primaryUpdatedAtMillis;
        this.idCount = target2.getId();
        if (target2 instanceof PlayerEntity && !entityRenderEvent.isEnabledForEnabled()) {
          if (this.styleSettingModeValue.is("Hit Bubble")) {
            this.vec3D = target2.getEntityPos().add(0.0, target2.getHeight() * 0.52, 0.0);
            this.updatedAtMillis = System.currentTimeMillis();
            this.clientWorld = this.instance.world;
          }
        }
      }
    }
  }

  @Subscribe
  private void onWorldRender(WorldRenderEvent worldRenderEvent) {
    boolean flag;
    boolean flag2;
    if (this.styleSettingModeValue.is("Hit Bubble")) {
      long longValue = System.currentTimeMillis();
      this.getCamera(worldRenderEvent, longValue);
    } else {
      long updatedAtMillis2 = System.currentTimeMillis();
      TargetESPModule targetESPModule = this;
      float amount2 = this.computeAmount(updatedAtMillis2);
      float amount3 = worldRenderEvent.getAmount();
      LivingEntity entity = this.getEntity();
      if (entity != null) {
        if (!this.onlyOnHitSetting.getValue()) {
          this.target = entity;
          this.primaryUpdatedAtMillis = updatedAtMillis2;
        }
      }
      LivingEntity target2;
      boolean flag3;
      label137:
      {
        target2 = this.target;
        flag3 =
            this.target != null
                && target2.isAlive()
                && !target2.isRemoved()
                && target2.getHealth() > 0.0F;
        if (flag3) {
          int id2 = target2.getId();
          if (id2 == this.idCount) {
            if (this.timestamp > 0L) {
              if (updatedAtMillis2 >= this.timestamp) {
                long longValue2 = updatedAtMillis2 - this.timestamp;
                if (longValue2 < (long) (this.hitDurationSetting.getFloat() * 1000.0F)) {
                  flag = true;
                  break label137;
                }
              }
            }
          }
        }
        flag = false;
      }
      label129:
      {
        label128:
        {
          boolean flag4 = flag;
          if (flag3) {
            if (this.onlyOnHitSetting.getValue()) {
              if (flag4) {
                break label128;
              }
            } else {
              if (entity != null) {
                break label128;
              }
              if (updatedAtMillis2 - this.primaryUpdatedAtMillis <= 500L) {
                break label128;
              }
            }
          }
          flag2 = false;
          break label129;
        }
        flag2 = true;
      }
      boolean flag5 = flag2;
      float alpha2 = flag2 ? 1.0F : 0.0F;
      float floatValue2 = Math.min(1.0F, (flag2 ? 0.16F : 0.12F) * amount2);
      this.alpha = (this.alpha + (alpha2 - this.alpha) * floatValue2);
      if (Math.abs(alpha2 - this.alpha) < 0.002F) {
        this.alpha = alpha2;
      }
      if (this.alpha <= 0.01F && !flag5) {
        this.resetTarget();
      } else {
        label114:
        if (flag3) {
          Vec3d lerpedPos2 = target2.getLerpedPos(amount3);
          int id3 = target2.getId();
          if (id3 != this.id) {
            label110:
            {
              if (this.lerpedPos != null) {
                if (this.id != Integer.MIN_VALUE) {
                  this.lerpedPosVec3D = this.lerpedPos;
                  this.updatedAtMillisTimestamp = updatedAtMillis2;
                  this.secondaryEnabled = true;
                  break label110;
                }
              }
              this.lerpedPosVec3D = lerpedPos2;
              this.secondaryEnabled = false;
            }
            this.id = target2.getId();
          }
          if (this.secondaryEnabled) {
            if (this.lerpedPosVec3D != null) {
              float floatValue3 =
                  MathHelper.clamp(
                      (float) (updatedAtMillis2 - this.updatedAtMillisTimestamp) / 250.0F,
                      0.0F,
                      1.0F);
              float amount4 = TargetRenderLayers.computeAmount(floatValue3);
              this.lerpedPos = this.lerpedPosVec3D.lerp(lerpedPos2, amount4);
              if (floatValue3 >= 1.0F) {
                this.secondaryEnabled = false;
                Object value = null;
                this.lerpedPosVec3D = (Vec3d) value;
              }
              break label114;
            }
          }
          this.lerpedPos = lerpedPos2;
        }
        if (target2 != null) {
          if (this.lerpedPos != null) {
            float floatValue4;
            if (target2.hurtTime > 0) {
              floatValue4 = target2.hurtTime / 10.0F;
            } else {
              floatValue4 = Math.max(0.0F, this.hurtProgress - 0.1F * amount2);
            }
            this.hurtProgress = floatValue4;
            float floatValue5 = target2.hurtTime > 0 ? 1.0F : 0.0F;
            float floatValue6 = (floatValue5 > this.chainImpactProgress ? 0.3F : 0.1F) * amount2;
            this.chainImpactProgress =
                TargetRenderLayers.computeAmount(
                    this.chainImpactProgress, floatValue5, floatValue6);
            Vec3d vec =
                worldRenderEvent.getCamera() == null
                    ? this.instance.gameRenderer.getCamera().getCameraPos()
                    : worldRenderEvent.getCamera().getCameraPos();
            MatrixStack matrixStack = worldRenderEvent.getMatrixStack();
            if (this.styleSettingModeValue.is("Liquid Ring")) {
              targetESPModule = this;
              this.getFloat(worldRenderEvent, vec, target2, amount2);
              return;
            }
            if (this.styleSettingModeValue.is("Окружность")) {
              targetESPModule = this;
              this.renderCircle(matrixStack, vec, target2, amount2);
              return;
            }
            if (this.styleSettingModeValue.is("2D Картинка")) {
              Matrix4f primaryMatrix4F = worldRenderEvent.getPrimaryMatrix4F();
              targetESPModule = this;
              this.getWindow(matrixStack, primaryMatrix4F, vec, target2);
              return;
            }
            Immediate entityVertexConsumers =
                this.instance.getBufferBuilders().getEntityVertexConsumers();
            matrixStack.push();
            double x = this.lerpedPos.x - vec.x;
            double y = this.lerpedPos.y - vec.y;
            matrixStack.translate(x, y, this.lerpedPos.z - vec.z);
            float alpha4 = this.alpha;
            float hurtProgress3 = this.hurtProgress;
            float chainImpactProgress2 = this.chainImpactProgress;
            float value2 = this.circleHeightSetting.getFloat();
            float value3 = this.brightnessSetting.getFloat();
            TargetRenderState targetRenderState =
                new TargetRenderState(
                    target2,
                    alpha4,
                    amount3,
                    updatedAtMillis2,
                    -1,
                    -1,
                    hurtProgress3,
                    chainImpactProgress2,
                    value2,
                    value3,
                    this.throughWallsSetting.getValue());
            ScissorIdAllocator.computeCount(
                matrixStack,
                entityVertexConsumers,
                targetRenderState,
                this::computeCountForColorModeSetting);
            this.throughWallsSetting.getValue();
            ScissorIdAllocator.draw(entityVertexConsumers);
            matrixStack.pop();
            return;
          }
        }
      }
    }
  }

  private void getFloat(
      WorldRenderEvent worldRenderEvent, Vec3d vec, LivingEntity livingEntity, float floatValue2) {
    if (this.particleFxRenderer == null) {
      this.particleFxRenderer = new ParticleFxRenderer();
    }
    double doubleValue = floatValue2 / 60.0;
    this.distance = (this.distance + doubleValue * this.liquidSpeedSetting.getFloat());
    double distance3 = this.distance;
    double y = livingEntity.getHeight() * 0.52;
    Vec3d vec3d = this.lerpedPos.add(0.0, y, 0.0).subtract(vec);
    float floatValue3 = livingEntity.getWidth() * 0.5F + 0.38F;
    float floatValue4 = floatValue3 * this.liquidRadiusSetting.getFloat() / 0.81F;
    Quaternionf quat =
        new Quaternionf()
            .rotateY((float) (distance3 * 0.9))
            .rotateX(1.0053097F)
            .rotateZ((float) (distance3 * 0.65));
    Matrix4f mat =
        worldRenderEvent.getPrimaryMatrix4F() == null
            ? WorldToScreen.mat
            : worldRenderEvent.getPrimaryMatrix4F();
    this.particleFxRenderer.begin(worldRenderEvent.getMatrixStack(), mat, (float) distance3);
    this.particleFxRenderer.liquidOrbitAppearance(this.liquidWidthSetting.getFloat());
    ParticleFxRenderer particleFxRenderer3 = this.particleFxRenderer;
    double x = vec3d.x;
    doubleValue = vec3d.y;
    double z = vec3d.z;
    float value = this.liquidWidthSetting.getFloat();
    float alpha2 = this.alpha;
    particleFxRenderer3.liquidOrbit(
        x,
        doubleValue,
        z,
        floatValue4,
        value,
        quat,
        this.computeCountForColorModeSetting(0, alpha2));
    this.particleFxRenderer.flushLiquidOrbit(this.throughWallsSetting.getValue());
  }

  private void getCamera(WorldRenderEvent worldRenderEvent, long longValue) {
    if (this.vec3D != null) {
      double doubleValue = (longValue - this.updatedAtMillis) / 1000.0;
      if (this.instance.world == this.clientWorld
          && !(doubleValue < 0.0)
          && !(doubleValue >= 0.9)) {
        if (this.particleFxRenderer == null) {
          this.particleFxRenderer = new ParticleFxRenderer();
        }
        Camera camera =
            worldRenderEvent.getCamera() == null
                ? this.instance.gameRenderer.getCamera()
                : worldRenderEvent.getCamera();
        Matrix4f mat =
            worldRenderEvent.getPrimaryMatrix4F() == null
                ? WorldToScreen.mat
                : worldRenderEvent.getPrimaryMatrix4F();
        Vec3d vec3d = this.vec3D.subtract(camera.getCameraPos());
        this.particleFxRenderer.begin(worldRenderEvent.getMatrixStack(), mat, (float) doubleValue);
        float value = this.bubbleSizeSetting.getFloat();
        if (doubleValue < 0.36) {
          float floatValue2 = (float) Math.min(doubleValue / 0.24, 1.0);
          ParticleFxRenderer particleFxRenderer3 = this.particleFxRenderer;
          double x = vec3d.x;
          double y = vec3d.y;
          double z = vec3d.z;
          Quaternionf rotation = camera.getRotation();
          float floatValue3 = Math.min(1.0F, floatValue2 * 8.0F);
          particleFxRenderer3.orb(
              x,
              y,
              z,
              (value
                  * (0.12F
                      + 0.88F
                          * (1.0F
                              - (1.0F - floatValue2)
                                  * (1.0F - floatValue2)
                                  * (1.0F - floatValue2)))),
              rotation,
              this.computeCountForColorModeSetting(0, floatValue3));
        } else {
          float floatValue4 = (float) ((doubleValue - 0.36) / 0.54);
          for (int index = 0; index < 24; index++) {
            double doubleValue2 = 1.0 - 2.0 * (index + 0.5) / 24.0;
            double doubleValue3 = index * 2.399963229728653;
            double doubleValue4 = Math.sqrt(1.0 - doubleValue2 * doubleValue2);
            double doubleValue5 = value * (0.65 + 2.6 * (1.0 - Math.pow(1.0F - floatValue4, 2.0)));
            Vec3d vec3d2 =
                vec3d.add(
                    Math.cos(doubleValue3) * doubleValue4 * doubleValue5,
                    doubleValue2 * doubleValue5 - 0.65 * floatValue4 * floatValue4,
                    Math.sin(doubleValue3) * doubleValue4 * doubleValue5);
            float floatValue5 =
                value * (0.075F + 0.027F * (index % 4)) * (1.0F - 0.65F * floatValue4);
            ParticleFxRenderer particleFxRenderer4 = this.particleFxRenderer;
            double x2 = vec3d2.x;
            double y2 = vec3d2.y;
            double z2 = vec3d2.z;
            Quaternionf rotation2 = camera.getRotation();
            int intValue = index * 3;
            particleFxRenderer4.orb(
                x2,
                y2,
                z2,
                floatValue5,
                rotation2,
                this.computeCountForColorModeSetting(
                    intValue, ((1.0F - floatValue4) * (1.0F - floatValue4))));
          }
        }
        this.particleFxRenderer.flush(true, this.throughWallsSetting.getValue());
        if (doubleValue >= 0.36) {
          float floatValue6 = (float) ((doubleValue - 0.36) / 0.54);
          this.particleFxRenderer.begin(
              worldRenderEvent.getMatrixStack(), mat, (float) doubleValue);
          ParticleFxRenderer particleFxRenderer5 = this.particleFxRenderer;
          double x3 = vec3d.x;
          double y3 = vec3d.y;
          double z3 = vec3d.z;
          Quaternionf rotation3 = camera.getRotation();
          particleFxRenderer5.orb(
              x3,
              y3,
              z3,
              (value * (1.0F + 2.2F * floatValue6)),
              rotation3,
              this.computeCountForColorModeSetting(
                  0, ((1.0F - floatValue6) * (1.0F - floatValue6) * 0.45F)));
          this.particleFxRenderer.flushRing(this.throughWallsSetting.getValue());
        }
      } else {
        Object value2 = null;
        this.vec3D = (Vec3d) value2;
        Object value3 = null;
        this.clientWorld = (ClientWorld) value3;
      }
    }
  }

  private static int computeCount(int intValue, int[] intValues) {
    int length = intValues.length;
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    float floatValue2 = intValue2 / 360.0F * length;
    int index = (int) floatValue2 % length;
    int index2 = (index + 1) % length;
    int intValue3 = intValues[index] | 0xFF000000;
    int rGB2 = intValues[index2] | 0xFF000000;
    return GlStateSnapshot.computeCount(
            intValue3, rGB2, floatValue2 - (float) Math.floor(floatValue2))
        | 0xFF000000;
  }

  private static int computeCount() {
    float floatValue2 = (MathHelper.sin((float) System.currentTimeMillis() / 520.0F) + 1.0F) / 2.0F;
    return GlStateSnapshot.computeCount(COUNT, rGBCount, floatValue2);
  }

  private void renderCircle(
      MatrixStack matrixStack, Vec3d vec3d, LivingEntity livingEntity, float floatValue2) {
    float floatValue3 = Math.max(0.1F, livingEntity.getWidth());
    float floatValue4 = Math.max(0.1F, livingEntity.getHeight());
    float floatValue5 =
        Math.max(0.35F, (floatValue3 * 0.5F + 0.3F) * this.radiusSetting.getFloat());
    float rad2 = (float) Math.toRadians(this.circleTiltSetting.getFloat());
    float value = this.speedSetting.getFloat();
    if (Float.isNaN(this.floatValue)) {
      this.floatValue = value;
    } else {
      float floatValue6 = Math.min(1.0F, 0.08F * floatValue2);
      this.floatValue = (this.floatValue + (value - this.floatValue) * floatValue6);
      if (Math.abs(value - this.floatValue) < 0.001F) {
        this.floatValue = value;
      }
    }
    this.rad = (this.rad + this.floatValue * (floatValue2 / 60.0F));
    float rad4 = this.rad;
    float floatValue8 = floatValue5 * ((this.thicknessSetting.getFloat() - 1.0F) / 4.0F * 0.15F);
    double y = this.lerpedPos.y + (floatValue4 * 0.5F);
    Vec3d vec = new Vec3d(this.lerpedPos.x, y, this.lerpedPos.z);
    double doubleValue = vec3d.distanceTo(vec);
    float floatValue9 =
        this.alpha
            * (float)
                MathHelper.clamp(
                    (doubleValue - floatValue5) / Math.max(floatValue5, 0.01F), 0.0, 1.0);
    if (!(floatValue9 <= 0.02F)) {
      this.throughWallsSetting.getValue();
      Immediate entityVertexConsumers =
          this.instance.getBufferBuilders().getEntityVertexConsumers();
      matrixStack.push();
      double x = this.lerpedPos.x - vec3d.x;
      double y2 = this.lerpedPos.y - vec3d.y;
      matrixStack.translate(x, y2, this.lerpedPos.z - vec3d.z);
      ScissorIdProvider scissorIdProvider =
          (intValue, floatValue10) -> {
            int countForColorModeSetting =
                this.computeCountForColorModeSetting(intValue, floatValue10);
            return computeCountWithCountAmount(countForColorModeSetting, 0.2F);
          };
      TargetScissorId.computeCount(
          entityVertexConsumers,
          matrixStack,
          floatValue5,
          (floatValue4 * 0.5F),
          rad2,
          rad4,
          floatValue8,
          floatValue9,
          scissorIdProvider);
      float value2 = this.glowStrengthSetting.getFloat();
      if (value2 > 0.001F) {
        Framebuffer framebuffer = this.instance.getFramebuffer();
      }
      matrixStack.pop();
    }
  }
}
