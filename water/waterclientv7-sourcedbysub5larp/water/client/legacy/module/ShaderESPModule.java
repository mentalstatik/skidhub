package water.client.legacy.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.option.Perspective;
import net.minecraft.client.render.Frustum;
import net.minecraft.client.render.entity.EntityRenderManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.math.Vec3d;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.ColorSetting;
import water.client.internal.GlStateSnapshot;
import water.client.internal.ModeValue;
import water.client.internal.ModuleLookup;
import water.client.internal.MultiSelectSetting;
import water.client.internal.NumberSetting;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.ShaderEspResources;
import water.client.internal.Subscribe;
import water.client.internal.WorldRenderEvent;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class ShaderESPModule extends LegacyModule {
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private static ShaderESPModule INSTANCE;
  private final MultiSelectSetting targetsSetting =
      this.getRunnable(
          new MultiSelectSetting("Цели", "Кого подсвечивать через GlowEsp.")
              .computeMultiSelectSetting("Игроки", "Мобы", "Себя", "Друзья")
              .computeMultiSelectSettingForAliasesList("Игроки", "Мобы", "Друзья"));
  private final ModeValue modeSetting =
      this.getRunnable(
          new ModeValue("Режим", "Какой эффект рисовать.", "Оба", "Оба", "Свечение", "Контур"));
  private final SeparatorSetting glowSetting = this.getRunnable(new SeparatorSetting("Свечение"));
  private final NumberSetting glowRadiusSetting;
  private final NumberSetting glowStrengthSetting;
  private final BooleanSetting blendingSetting;
  private final SeparatorSetting outlineSetting;
  private final NumberSetting outlineWidthSetting;
  private final NumberSetting outlineBrightSetting;
  private final SeparatorSetting colorSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting primaryColorSetting;
  private final ColorSetting color2Setting;

  public ShaderESPModule() {
    super(
        "Shader ESP",
        "Подсвечивает сущности шейдерным контуром и свечением.",
        LegacyCategory.VISUALS);
    NumberSetting numberSetting =
        new NumberSetting("Радиус свечения", "Радиус гаусс-размытия.")
            .computeAmount(1.0F, 20.0F)
            .computeAmount(0.5F)
            .setValue(7.0F);
    this.glowRadiusSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return !this.modeSetting.is("Контур");
                }));
    numberSetting =
        new NumberSetting("Сила свечения", "Яркость внешнего свечения.")
            .computeAmount(0.1F, 3.0F)
            .computeAmount(0.05F)
            .setValue(1.15F);
    this.glowStrengthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return !this.modeSetting.is("Контур");
                }));
    BooleanSetting booleanSetting =
        new BooleanSetting(
            "Смешивание", "Аддитивно подмешивать цвет свечения к сцене (как свет/bloom).", false);
    this.blendingSetting =
        this.getRunnable(
            booleanSetting.withVisibility(
                () -> {
                  return !this.modeSetting.is("Контур");
                }));
    this.outlineSetting = this.getRunnable(new SeparatorSetting("Контур"));
    numberSetting =
        new NumberSetting("Ширина контура", "Толщина обводки вокруг модели.")
            .computeAmount(0.1F, 0.5F)
            .computeAmount(0.05F)
            .setValue(0.3F);
    this.outlineWidthSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return !this.modeSetting.is("Свечение");
                }));
    numberSetting =
        new NumberSetting("Высветление контура", "Насколько обводка смешивается с белым.")
            .computeAmount(0.0F, 1.0F)
            .computeAmount(0.01F)
            .setValue(0.35F);
    this.outlineBrightSetting =
        this.getRunnable(
            numberSetting.computeNumberSetting(
                () -> {
                  return !this.modeSetting.is("Свечение");
                }));
    this.colorSetting = this.getRunnable(new SeparatorSetting("Цвет"));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue(
                "Режим цвета", "Режим окрашивания GlowEsp.", "Радуга", "Радуга", "Клиент", "Свой"));
    this.secondColorSetting =
        this.getRunnable(
            new BooleanSetting("Второй цвет", "Использовать второй цвет в режиме «Свой».", false));
    this.primaryColorSetting =
        this.getRunnable(
            new ColorSetting("Цвет", "Основной цвет GlowEsp.", new Color(120, 170, 255, 220)));
    this.color2Setting =
        this.getRunnable(
            new ColorSetting(
                "Цвет 2",
                "Второй цвет GlowEsp.",
                new Color(
                    GlStateSnapshot.computeCount(new Color(120, 170, 255, 220).getRGB(), rGB, 0.7F),
                    true)));
    INSTANCE = this;
    this.secondColorSetting.withVisibility(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.primaryColorSetting.computeColorSetting(
        () -> {
          return this.colorModeSetting.is("Свой");
        });
    this.color2Setting.computeColorSetting(
        () -> {
          ShaderESPModule shaderESPModule6 = this;
          if (shaderESPModule6.colorModeSetting.is("Свой")) {
            ShaderESPModule shaderESPModule7 = this;
            if (shaderESPModule7.secondColorSetting.getValue()) {
              return true;
            }
          }
          return false;
        });
  }

  public static ShaderESPModule getINSTANCEForINSTANCE() {
    ShaderESPModule instance = LegacyModuleManager.getINSTANCE().isInstance(ShaderESPModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private static int computeCount(int intValue, int rGB2, int intValue2) {
    if (intValue == rGB2) {
      return intValue;
    }
    int intValue3 = (int) ((System.currentTimeMillis() / 8L + intValue2) % 360L);
    float floatValue = intValue3 > 180 ? (360 - intValue3) / 180.0F : intValue3 / 180.0F;
    return GlStateSnapshot.computeCount(intValue, rGB2, floatValue);
  }

  private static int computeCount(long longValue) {
    int intValue = (int) (longValue % 360L);
    int intValue2 = RenderThreadChecks.HSBtoRGB(intValue, 1.0F, 1.0F);
    return intValue2 | 0xFF000000;
  }

  @Override
  protected void onDisable() {
    ShaderEspResources.initialize();
  }

  private int[] computeCount() {
    if (this.colorModeSetting.is("Радуга")) {
      long longValue = System.currentTimeMillis() / 8L;
      int[] intValues = new int[4];
      intValues[0] = computeCount(longValue);
      intValues[1] = computeCount((longValue + 90L));
      intValues[2] = computeCount((longValue + 180L));
      intValues[3] = computeCount((longValue + 270L));
      return intValues;
    }
    if (this.colorModeSetting.is("Клиент")) {
      InterfaceModule instanceForINSTANCE = InterfaceModule.getINSTANCEForINSTANCE();
      int intValue = instanceForINSTANCE != null ? instanceForINSTANCE.is() : 0;
      float floatValue = ClientPaletteBuffer.getIntensity() * (intValue == 2 ? 20.0F : 1.0F);
      return new int[] {
        ClientPaletteBuffer.computeAmount(floatValue) | 0xFF000000,
        ClientPaletteBuffer.computeAmount(floatValue + 0.25F) | 0xFF000000,
        ClientPaletteBuffer.computeAmount(floatValue + 0.5F) | 0xFF000000,
        ClientPaletteBuffer.computeAmount(floatValue + 0.75F) | 0xFF000000
      };
    }
    int color = this.primaryColorSetting.getColor();
    int intValue2;
    if (this.secondColorSetting.getValue()) {
      intValue2 = this.color2Setting.getColor();
    } else {
      intValue2 = color;
    }
    int[] intValues2 = new int[4];
    intValues2[0] = computeCount(color, intValue2, 0);
    intValues2[1] = computeCount(color, intValue2, 90);
    intValues2[2] = computeCount(color, intValue2, 180);
    intValues2[3] = computeCount(color, intValue2, 270);
    return intValues2;
  }

  private boolean isSelected(AbstractClientPlayerEntity abstractClientPlayerEntity) {
    if (abstractClientPlayerEntity.isSpectator()) {
      return false;
    }
    if (abstractClientPlayerEntity != this.instance.player) {
      if (!this.targetsSetting.isSelected("Игроки")) {
        return false;
      }
      if (!this.targetsSetting.isSelected("Друзья")) {
        abstractClientPlayerEntity.getName().getString();
        ModuleLookup.matchesState();
      }
      return true;
    } else {
      return this.targetsSetting.isSelected("Себя")
          && this.instance.options.getPerspective() != Perspective.FIRST_PERSON;
    }
  }

  private boolean isSelected(LivingEntity livingEntity) {
    if (livingEntity == null || !livingEntity.isAlive() || livingEntity.isRemoved()) {
      return false;
    } else if (livingEntity instanceof AbstractClientPlayerEntity abstractClientPlayerEntity) {
      return this.isSelected(abstractClientPlayerEntity);
    } else {
      if (!(livingEntity instanceof MobEntity)) {
        return false;
      }
      return this.targetsSetting.isSelected("Мобы") && !livingEntity.isSpectator();
    }
  }

  private int[] computeCount(int[] intValues) {
    int[] intValues2 = new int[intValues.length];
    float value = this.outlineBrightSetting.getFloat();
    for (int index = 0; index < intValues.length; index++) {
      int count =
          GlStateSnapshot.computeCount(
              255, 255, 255, GlStateSnapshot.computeCountForGlStateSnapshot(intValues[index]));
      intValues2[index] = GlStateSnapshot.computeCount(intValues[index], count, value);
    }
    return intValues2;
  }

  private List getEntityRenderDispatcher(Frustum frustum, Vec3d vec3d) {
    EntityRenderManager entityRenderDispatcher = this.instance.getEntityRenderDispatcher();
    ArrayList arrayList = new ArrayList();
    for (Entity entity : this.instance.world.getEntities()) {
      if (entity instanceof LivingEntity) {
        LivingEntity entity2;
        LivingEntity livingEntity = entity2 = (LivingEntity) entity;
        if (this.isSelected(livingEntity)
            && entityRenderDispatcher.shouldRender(entity2, frustum, vec3d.x, vec3d.y, vec3d.z)) {
          arrayList.add(entity2);
        }
      }
    }
    return arrayList;
  }

  @Subscribe
  private void onWorldRender(WorldRenderEvent worldRenderEvent) {
    if (this.instance.player != null && this.instance.world != null) {
      Vec3d vec3d =
          worldRenderEvent.getCamera() != null
              ? worldRenderEvent.getCamera().getCameraPos()
              : this.instance.gameRenderer.getCamera().getCameraPos();
      Frustum frustum =
          new Frustum(worldRenderEvent.getMatrix4F(), worldRenderEvent.getPrimaryMatrix4F());
      frustum.setPosition(vec3d.x, vec3d.y, vec3d.z);
      ShaderESPModule shaderESPModule = this;
      List entityRenderDispatcher = this.getEntityRenderDispatcher(frustum, vec3d);
      if (!entityRenderDispatcher.isEmpty()) {
        int[] count = this.computeCount();
        shaderESPModule = this;
        this.computeCount(count);
        worldRenderEvent.getAmount();
        worldRenderEvent.getMatrixStack();
        if (!this.modeSetting.is("Контур")) {
        } else {
        }
        if (!this.modeSetting.is("Свечение")) {
        } else {
        }
        this.glowRadiusSetting.getFloat();
        this.glowStrengthSetting.getFloat();
        this.outlineWidthSetting.getFloat();
        this.blendingSetting.getValue();
        ShaderEspResources.initializeForShaderEspResources();
      }
    }
  }
}
