package water.client.legacy.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.ColorSetting;
import water.client.internal.EntityRenderEvent;
import water.client.internal.GlStateSnapshot;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class HitBubblesModule extends LegacyModule {
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private static HitBubblesModule INSTANCE;
  private final SeparatorSetting rippleSetting = this.getRunnable(new SeparatorSetting("Волна"));
  private final NumberValue strengthSetting =
      this.getRunnable(
          new NumberValue("Сила", "Насколько сильно волна искривляет мир.", 1.0, 0.2, 3.0, 0.1));
  private final NumberValue sizeSetting =
      this.getRunnable(
          new NumberValue("Размер", "Радиус волны как доля экрана.", 0.35, 0.1, 0.6, 0.05));
  private final NumberValue durationSetting =
      this.getRunnable(
          new NumberValue(
              "Длительность", "Время жизни волны в миллисекундах.", 800.0, 300.0, 2000.0, 50.0));
  private final SeparatorSetting dupDistortSetting =
      this.getRunnable(new SeparatorSetting("Искривление"));
  private final BooleanSetting dupDistortSettingBooleanSetting =
      this.getRunnable(
          new BooleanSetting(
              "Искривление",
              "Добавляет волнистую турбулентность, искривляющую мир внутри пузыря.",
              false));
  private final NumberValue warpStrengthSetting;
  private final SeparatorSetting colorSetting;
  private final NumberValue saturationSetting;
  private final SeparatorSetting tintSetting;
  private final BooleanSetting tintSettingBooleanSetting;
  private final NumberValue tintStrengthSetting;
  private final SeparatorSetting colorSettingSeparatorSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting primaryColorSetting;
  private final ColorSetting color2Setting;
  private final List<HitBubblesModule.Bubble> bubbles;

  public HitBubblesModule() {
    super("Hit Bubbles", "Искажает пространство волной в месте удара.", LegacyCategory.VISUALS);
    NumberValue numberValue =
        new NumberValue(
            "Сила искривления", "Сила внутреннего волнистого искривления.", 0.5, 0.1, 2.0, 0.1);
    this.warpStrengthSetting =
        this.getRunnable(
            numberValue.computeNumberValue(this.dupDistortSettingBooleanSetting::getValue));
    this.colorSetting = this.getRunnable(new SeparatorSetting("Цвет"));
    this.saturationSetting =
        this.getRunnable(
            new NumberValue(
                "Насыщенность",
                "Насыщенность цвета внутри пузыря: -1 серый, 0 обычный, +1 яркий.",
                0.0,
                -1.0,
                1.0,
                0.05));
    this.tintSetting = this.getRunnable(new SeparatorSetting("Подкраска"));
    this.tintSettingBooleanSetting =
        this.getRunnable(
            new BooleanSetting(
                "Подкрашивать цветом", "Подкрашивает область волны хитбабла цветом ниже.", false));
    numberValue =
        new NumberValue(
            "Сила цвета",
            "Насколько сильно окрашивается волна: 0% нет, 100% полный цвет.",
            55.0,
            0.0,
            100.0,
            1.0);
    this.tintStrengthSetting =
        this.getRunnable(numberValue.computeNumberValue(this.tintSettingBooleanSetting::getValue));
    SeparatorSetting separatorSetting = new SeparatorSetting("Цвет волны");
    this.colorSettingSeparatorSetting =
        this.getRunnable(separatorSetting.computeSeparatorSetting(this::isTintSettingBoolean));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим цвета", "Режим цвета подкраски.", "Радуга", "Радуга", "Клиент", "Свой"));
    this.secondColorSetting =
        this.getRunnable(
            new BooleanSetting("Второй цвет", "Использовать второй свой цвет.", false));
    this.primaryColorSetting =
        this.getRunnable(
            new ColorSetting("Цвет", "Основной цвет подкраски.", new Color(255, 255, 255, 255)));
    this.color2Setting =
        this.getRunnable(
            new ColorSetting(
                "Цвет 2",
                "Второй цвет подкраски.",
                new Color(GlStateSnapshot.computeCount(-1, rGB, 0.7F), true)));
    this.bubbles = new ArrayList<>();
    INSTANCE = this;
    this.colorModeSetting.computeModeValue(this::isTintSettingBoolean);
    this.secondColorSetting.withVisibility(
        () -> {
          HitBubblesModule hitBubblesModule = this;
          if (hitBubblesModule.isTintSettingBoolean()) {
            HitBubblesModule hitBubblesModule2 = this;
            if (hitBubblesModule2.colorModeSetting.is("Свой")) {
              return true;
            }
          }
          return false;
        });
    this.primaryColorSetting.computeColorSetting(
        () -> {
          HitBubblesModule hitBubblesModule3 = this;
          if (hitBubblesModule3.isTintSettingBoolean()) {
            HitBubblesModule hitBubblesModule4 = this;
            if (hitBubblesModule4.colorModeSetting.is("Свой")) {
              return true;
            }
          }
          return false;
        });
    this.color2Setting.computeColorSetting(
        () -> {
          HitBubblesModule hitBubblesModule5 = this;
          if (hitBubblesModule5.isTintSettingBoolean()) {
            HitBubblesModule hitBubblesModule6 = this;
            if (hitBubblesModule6.colorModeSetting.is("Свой")) {
              if (this.secondColorSetting.getValue()) {
                return true;
              }
            }
          }
          return false;
        });
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static HitBubblesModule getINSTANCEForINSTANCE() {
    HitBubblesModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(HitBubblesModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private static int computeCount(int intValue) {
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    int intValue3 = RenderThreadChecks.HSBtoRGB(intValue2, 1.0F, 1.0F);
    return GlStateSnapshot.computeCount(
        intValue3 >>> 16 & 0xFF,
        intValue3 >>> 8 & 0xFF,
        intValue3 & 0xFF,
        Math.round(MathHelper.clamp(1.0F, 0.0F, 1.0F) * 255.0F));
  }

  private static void acceptAmountArray(float[] floatValues, int index, int intValue) {
    floatValues[index] = (intValue >> 16 & 0xFF) / 255.0F;
    floatValues[index + 1] = (intValue >> 8 & 0xFF) / 255.0F;
    floatValues[index + 2] = (intValue & 0xFF) / 255.0F;
  }

  private static int computeCount(int intValue, int intValue2, int rGB2) {
    int intValue3 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    intValue3 = intValue3 >= 180 ? 360 - intValue3 : intValue3;
    return GlStateSnapshot.computeCount(intValue2, rGB2, intValue3 / 180.0F);
  }

  @Override
  protected void onDisable() {
    this.bubbles.clear();
  }

  @Subscribe
  private void onAttack(EntityRenderEvent entityRenderEvent) {
    Entity entity = entityRenderEvent.getEntity();
    if (entity != null) {
      Vec3d pos2 = entity.getEntityPos().add(0.0, entity.getHeight() * 0.5, 0.0);
      this.bubbles.add(new HitBubblesModule.Bubble(pos2, System.currentTimeMillis()));
      while (true) {
        if (this.bubbles.size() <= 16) {
          return;
        }
        this.bubbles.remove(0);
      }
    }
  }

  private int computeCountForColorModeSetting(int intValue) {
    if (this.colorModeSetting.is("Радуга")) {
      return computeCount(intValue);
    }
    int intValue2;
    int color;
    if (this.colorModeSetting.is("Клиент")) {
      int[] counT_ARRAY = ClientPaletteBuffer.getCOUNT_ARRAY();
      if (counT_ARRAY != null && counT_ARRAY.length >= 2) {
        return GlStateSnapshot.computeCount(computeCount(intValue, counT_ARRAY), 1.0F);
      }
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      color =
          instanceForINSTANCE != null ? instanceForINSTANCE.computeCountForInterfaceModule() : -1;
      intValue2 =
          instanceForINSTANCE != null && instanceForINSTANCE.isClientColorForSecondColorSetting()
              ? instanceForINSTANCE.computeCountAndComputeCountAndComputeCountAndComputeAmount()
              : color;
    } else {
      color = this.primaryColorSetting.getColor();
      int intValue3;
      if (this.secondColorSetting.getValue()) {
        intValue3 = this.color2Setting.getColor();
      } else {
        intValue3 = this.primaryColorSetting.getColor();
      }
      intValue2 = intValue3;
    }
    if (color == intValue2) {
      return GlStateSnapshot.computeCount(color, 1.0F);
    }
    return GlStateSnapshot.computeCount(computeCount(intValue, color, intValue2), 1.0F);
  }

  public void getFloat(
      Framebuffer framebuffer, Matrix4f matrix4f, Matrix4f matrix4f2, Camera camera) {
    if (framebuffer != null && camera != null) {
      if (!this.bubbles.isEmpty()) {
        long longValue = System.currentTimeMillis();
        float floatValue = Math.max(1.0F, this.durationSetting.getFloat());
        float value = this.sizeSetting.getFloat();
        float floatValue2 = max((value * 0.4F), 0.06F, 0.22F);
        float floatValue3 = 0.018F * this.strengthSetting.getFloat();
        float floatValue4 =
            (float) framebuffer.textureWidth / Math.max(1, framebuffer.textureHeight);
        Vec3d cameraPos = camera.getCameraPos();
        float[] floatValues = new float[152];
        int index = 0;
        var iterator = this.bubbles.iterator();
        while (iterator.hasNext()) {
          HitBubblesModule.Bubble bubble = iterator.next();
          float floatValue5 = (float) (longValue - bubble.spawnMs) / floatValue;
          if (floatValue5 >= 1.0F) {
            iterator.remove();
          } else if (index < 16) {
            float x = (float) (bubble.pos.x - cameraPos.x);
            float y = (float) (bubble.pos.y - cameraPos.y);
            Vector4f v = new Vector4f(x, y, (float) (bubble.pos.z - cameraPos.z), 1.0F);
            matrix4f.transform(v);
            matrix4f2.transform(v);
            if (!(v.w <= 1.0E-4F)) {
              float floatValue6 = v.x / v.w * 0.5F + 0.5F;
              float floatValue7 = v.y / v.w * 0.5F + 0.5F;
              if (!(floatValue6 < -0.5F)
                  && !(floatValue6 > 1.5F)
                  && !(floatValue7 < -0.5F)
                  && !(floatValue7 > 1.5F)) {
                float floatValue8 = floatValue5 / 0.1F;
                float floatValue9 = max(floatValue8, 0.0F, 1.0F);
                float floatValue10 = (1.0F - floatValue5) / 0.3F;
                float floatValue11 = max(floatValue10, 0.0F, 1.0F);
                int index2 = 24 + index * 8;
                floatValues[index2] = floatValue6;
                floatValues[index2 + 1] = floatValue7;
                floatValues[index2 + 2] = floatValue5 * value;
                floatValues[index2 + 3] = floatValue2;
                floatValues[index2 + 4] = (floatValue3 * (floatValue9 * floatValue11));
                floatValues[index2 + 5] = (floatValue9 * floatValue11);
                floatValues[index2 + 6] = value;
                index++;
              }
            }
          }
        }
        if (index == 0) {
          return;
        }
        floatValues[0] = index;
        floatValues[1] = floatValue4;
        floatValues[2] = (float) (longValue % 100000L) / 1000.0F;
        float floatValue12;
        if (this.dupDistortSettingBooleanSetting.getValue()) {
          floatValue12 = 0.01F * this.warpStrengthSetting.getFloat();
        } else {
          floatValue12 = 0.0F;
        }
        floatValues[3] = floatValue12;
        float floatValue13 = 1.0F + this.saturationSetting.getFloat();
        floatValues[4] = max(floatValue13, 0.0F, 2.0F);
        if (this.tintSettingBooleanSetting.getValue()) {
          float floatValue14 = this.tintStrengthSetting.getFloat() / 100.0F;
          floatValues[5] = max(floatValue14, 0.0F, 1.0F);
          int countForColorModeSetting = this.computeCountForColorModeSetting(0);
          float[] floatValues2 = floatValues;
          acceptAmountArray(floatValues, 8, countForColorModeSetting);
          int countForColorModeSetting2 = this.computeCountForColorModeSetting(90);
          floatValues2 = floatValues;
          acceptAmountArray(floatValues, 12, countForColorModeSetting2);
          int countForColorModeSetting3 = this.computeCountForColorModeSetting(180);
          floatValues2 = floatValues;
          acceptAmountArray(floatValues, 16, countForColorModeSetting3);
          int countForColorModeSetting4 = this.computeCountForColorModeSetting(270);
          floatValues2 = floatValues;
          acceptAmountArray(floatValues, 20, countForColorModeSetting4);
        }
        return;
      }
    }
  }

  private boolean isTintSettingBoolean() {
    return this.tintSettingBooleanSetting.getValue();
  }

  private static int computeCount(int intValue, int[] intValues) {
    int length = intValues.length;
    int intValue2 = (int) ((System.currentTimeMillis() / Math.max(1, 8) + intValue) % 360L);
    float floatValue = intValue2 / 360.0F * length;
    int index = (int) floatValue % length;
    int index2 = (index + 1) % length;
    int intValue3 = intValues[index] | 0xFF000000;
    int rGB2 = intValues[index2] | 0xFF000000;
    return GlStateSnapshot.computeCount(
            intValue3, rGB2, floatValue - (float) Math.floor(floatValue))
        | 0xFF000000;
  }

  public record Bubble(Vec3d pos, long spawnMs) {
    public Vec3d pos() {
      return this.pos;
    }

    public long spawnMs() {
      return this.spawnMs;
    }
  }
}
