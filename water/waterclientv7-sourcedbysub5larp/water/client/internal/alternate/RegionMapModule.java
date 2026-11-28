package water.client.internal.alternate;

import java.awt.Color;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.texture.GlTexture;
import net.minecraft.util.Identifier;
import water.client.internal.AlternateBooleanSetting;
import water.client.internal.AlternateColorSetting;
import water.client.internal.AlternateDragManager;
import water.client.internal.AlternateHudRenderEvent;
import water.client.internal.AlternateModeSetting;
import water.client.internal.AlternateModule;
import water.client.internal.AlternateModuleCategory;
import water.client.internal.AlternateNumberSetting;
import water.client.internal.AlternateSetting;
import water.client.internal.AlternateSubscribe;
import water.client.internal.FontObject;
import water.client.internal.FontRegistry;
import water.client.internal.ModuleInfo;
import water.client.internal.Renderer2D;
import water.client.module.FeatureModule;

@ModuleInfo(
    name = "Region Map",
    description = "Shows a clean region map HUD.",
    category = AlternateModuleCategory.Render,
    bind = -1)
@Environment(EnvType.CLIENT)
public final class RegionMapModule extends AlternateModule {
  private static final Identifier texturesArrowsArrows1Identifier =
      Identifier.of("waterclient", "textures/arrows/arrows1.png");
  private final AlternateNumberSetting titleSizeSetting =
      new AlternateNumberSetting("Title Size", 16.0F, 10.0F, 24.0F, 1.0F, false);
  private final AlternateNumberSetting legendSizeSetting =
      new AlternateNumberSetting("Legend Size", 11.0F, 8.0F, 40.0F, 1.0F, false);
  private final AlternateNumberSetting numberSizeSetting =
      new AlternateNumberSetting("Number Size", 12.0F, 8.0F, 40.0F, 1.0F, false);
  private final AlternateNumberSetting positionSizeSetting =
      new AlternateNumberSetting("Position Size", 16.0F, 10.0F, 36.0F, 1.0F, false);
  private final AlternateNumberSetting transparencySetting =
      new AlternateNumberSetting("Transparency", 82.0F, 10.0F, 100.0F, 1.0F, true);
  private final AlternateModeSetting paletteSetting =
      new AlternateModeSetting(
          "Palette", "Custom", "Custom", "Normal", "Red", "Pink", "Green", "Orange");
  private final AlternateColorSetting glowColorSetting =
      new AlternateColorSetting("Glow Color", 196.0F, 0.68F, 0.8F);
  private final AlternateColorSetting orangeColorSetting =
      new AlternateColorSetting("Orange Color", 31.0F, 0.92F, 0.84F);
  private final AlternateColorSetting blueColorSetting =
      new AlternateColorSetting("Blue Color", 215.0F, 0.58F, 0.7F);
  private final AlternateColorSetting lightBlueColorSetting =
      new AlternateColorSetting("Light Blue Color", 205.0F, 0.55F, 0.82F);
  private final AlternateColorSetting yellowColorSetting =
      new AlternateColorSetting("Yellow Color", 45.0F, 0.68F, 0.8F);
  private final AlternateColorSetting darkGreenColorSetting =
      new AlternateColorSetting("Dark Green Color", 155.0F, 0.88F, 0.56F);
  private final AlternateColorSetting lightGreenColorSetting =
      new AlternateColorSetting("Light Green Color", 82.0F, 0.53F, 0.76F);
  private final AlternateBooleanSetting showCoordsSetting =
      new AlternateBooleanSetting("Show Coords", true);
  private final AlternateBooleanSetting showLegendSetting =
      new AlternateBooleanSetting("Show Legend", true);
  private final AlternateBooleanSetting showPlayerSetting =
      new AlternateBooleanSetting("Show Player", true);
  private final AlternateBooleanSetting showFooterPanelSetting =
      new AlternateBooleanSetting("Show Footer Panel", true);
  private final RegionMapModule.RegionData regionData = new RegionMapModule.RegionData();

  public RegionMapModule() {
    this.glowColorSetting.getRed(new Color(5023444));
    this.orangeColorSetting.getRed(new Color(12155434));
    this.blueColorSetting.getRed(new Color(4221607));
    this.lightBlueColorSetting.getRed(new Color(6002378));
    this.yellowColorSetting.getRed(new Color(13214528));
    this.darkGreenColorSetting.getRed(new Color(1286251));
    this.lightGreenColorSetting.getRed(new Color(10269533));
    this.paletteSetting.settings = "Custom";
    AlternateSetting[] alternateSettingArray = new AlternateSetting[17];
    alternateSettingArray[0] = this.titleSizeSetting;
    alternateSettingArray[1] = this.legendSizeSetting;
    alternateSettingArray[2] = this.numberSizeSetting;
    alternateSettingArray[3] = this.positionSizeSetting;
    alternateSettingArray[4] = this.transparencySetting;
    alternateSettingArray[5] = this.paletteSetting;
    alternateSettingArray[6] = this.glowColorSetting;
    alternateSettingArray[7] = this.orangeColorSetting;
    alternateSettingArray[8] = this.blueColorSetting;
    alternateSettingArray[9] = this.lightBlueColorSetting;
    alternateSettingArray[10] = this.yellowColorSetting;
    alternateSettingArray[11] = this.darkGreenColorSetting;
    alternateSettingArray[12] = this.lightGreenColorSetting;
    alternateSettingArray[13] = this.showCoordsSetting;
    alternateSettingArray[14] = this.showLegendSetting;
    alternateSettingArray[15] = this.showPlayerSetting;
    alternateSettingArray[16] = this.showFooterPanelSetting;
    this.addAll(alternateSettingArray);
    FeatureModule.ensureInitialized();
  }

  @AlternateSubscribe
  public void onRender(AlternateHudRenderEvent alternateHudRenderEvent) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance != null
        && instance.player != null
        && instance.world != null
        && instance.getWindow() != null
        && instance.textRenderer != null) {
      Renderer2D renderer2D = alternateHudRenderEvent.getRenderer2D();
      if (renderer2D != null) {
        float floatValue =
            Math.max(0.15F, Math.min(1.0F, this.transparencySetting.getSettings() / 100.0F));
        AlternateDragManager.DragState dragState =
            AlternateDragManager.getINSTANCE().beginDrag("regionMap", 18.0F, 18.0F, 432.0F, 432.0F);
        float amount = dragState.getAmount();
        float primaryAmount = dragState.getPrimaryAmount();
        this.computeCount(renderer2D, amount, primaryAmount, floatValue);
        this.computeCountForRegionData(renderer2D, amount, primaryAmount, floatValue);
        this.applyRenderer2D(renderer2D, amount, primaryAmount, floatValue);
        double x = instance.player.getX();
        float yaw = instance.player.getYaw();
        double z = instance.player.getZ();
        this.getTextureManager(renderer2D, amount, primaryAmount, floatValue, x, z, yaw);
        double z2 = instance.player.getZ();
        double x2 = instance.player.getX();
        this.computeCount(renderer2D, amount, primaryAmount, floatValue, x2, z2);
        AlternateDragManager.getINSTANCE().remove(dragState);
      }
    }
  }

  private void computeCount(
      Renderer2D renderer2D, float floatValue, float floatValue2, float floatValue3) {
    int countWithCountCount =
        Renderer2D.Drawing.computeCountWithCountCount(
            this.glowColorSetting.getRGB(), (int) (90.0F * floatValue3));
    renderer2D.applyRenderer2D(
        floatValue, floatValue2, 432.0F, 432.0F, 13.0F, 8.0F, 0.25F, countWithCountCount);
    renderer2D.applyRenderer2D(
        floatValue - 1.0F,
        floatValue2 - 1.0F,
        434.0F,
        434.0F,
        13.0F,
        Renderer2D.Drawing.computeCountWithCountCount(-15920352, (int) (180.0F * floatValue3)),
        1.0F);
    renderer2D.applyRenderer2D(
        floatValue,
        floatValue2,
        432.0F,
        432.0F,
        13.0F,
        Renderer2D.Drawing.computeCountWithCountCount(-753262544, (int) (255.0F * floatValue3)));
    renderer2D.applyRenderer2D(
        floatValue + 1.5F,
        floatValue2 + 1.5F,
        429.0F,
        429.0F,
        Math.max(6.0F, 11.0F),
        Renderer2D.Drawing.computeCountWithCountCount(-1441324751, (int) (255.0F * floatValue3)));
  }

  private void computeCountForRegionData(
      Renderer2D renderer2D, float floatValue, float floatValue2, float floatValue3) {
    RegionMapModule.ColorPalette rgb = this.getRGB();
    for (int index = 0; index < 9; index++) {
      for (int index2 = 0; index2 < 9; index2++) {
        RegionMapModule.BlockColor blockColor =
            this.regionData.computeBlockColor(index * 9 + index2);
        if (blockColor != null) {
          float floatValue4 = floatValue + index2 * 48.0F + 1.0F;
          float floatValue5 = floatValue2 + index * 48.0F + 1.0F;
          int count2 = this.regionData.computeCount(blockColor.count, rgb);
          int countWithCountCount =
              Renderer2D.Drawing.computeCountWithCountCount(
                  this.computeCount(count2), (int) (235.0F * floatValue3));
          renderer2D.applyRenderer2D(
              floatValue4, floatValue5, 46.0F, 46.0F, 3.5F, countWithCountCount);
        }
      }
    }
  }

  private void applyRenderer2D(
      Renderer2D renderer2D, float floatValue, float floatValue2, float floatValue3) {
    float floatValue4 = this.numberSizeSetting.getSettings() + 4.0F;
    for (int index = 0; index < 9; index++) {
      for (int index2 = 0; index2 < 9; index2++) {
        RegionMapModule.BlockColor blockColor =
            this.regionData.computeBlockColor(index * 9 + index2);
        if (blockColor != null) {
          String text = String.valueOf(blockColor.count);
          float floatValue5 = floatValue + index2 * 48.0F + 24.0F;
          float floatValue6 = floatValue2 + index * 48.0F + 24.0F;
          FontObject fontObject = FontRegistry.fontObject;
          float floatValue7 =
              floatValue6 + FontRegistry.computeGlyph(fontObject, floatValue4) - 1.0F;
          int countWithCountCount =
              Renderer2D.Drawing.computeCountWithCountCount(
                  -16777216, (int) (165.0F * floatValue3));
          int countWithCountCount2 =
              Renderer2D.Drawing.computeCountWithCountCount(-1, (int) (255.0F * floatValue3));
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue5 - 0.9F,
              floatValue7,
              floatValue4,
              text,
              countWithCountCount,
              "c");
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue5 + 0.9F,
              floatValue7,
              floatValue4,
              text,
              countWithCountCount,
              "c");
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue5,
              floatValue7 - 0.9F,
              floatValue4,
              text,
              countWithCountCount,
              "c");
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue5,
              floatValue7 + 0.9F,
              floatValue4,
              text,
              countWithCountCount,
              "c");
          renderer2D.applyRenderer2D(
              FontRegistry.fontObject,
              floatValue5,
              floatValue7,
              floatValue4,
              text,
              countWithCountCount2,
              "c");
        }
      }
    }
  }

  private void getTextureManager(
      Renderer2D renderer2D,
      float floatValue,
      float floatValue2,
      float floatValue3,
      double doubleValue,
      double doubleValue2,
      float floatValue4) {
    if (this.showPlayerSetting.isEnabled()) {
      double doubleValue3 = (doubleValue + 225000.0) / 50000.0;
      double doubleValue4 = (doubleValue2 + 225000.0) / 50000.0;
      if (!(doubleValue3 < -0.5)
          && !(doubleValue4 < -0.5)
          && !(doubleValue3 > 8.5)
          && !(doubleValue4 > 8.5)) {
        float floatValue5 = floatValue + (float) (doubleValue3 * 48.0);
        float floatValue6 = floatValue2 + (float) (doubleValue4 * 48.0);
        MinecraftClient instance = MinecraftClient.getInstance();
        if (instance != null
            && instance.getTextureManager().getTexture(texturesArrowsArrows1Identifier) != null
            && instance
                    .getTextureManager()
                    .getTexture(texturesArrowsArrows1Identifier)
                    .getGlTexture()
                instanceof GlTexture glTexture) {
          int glId = glTexture.getGlId();
          if (glId > 0) {
            float floatValue7 = Math.max(13.0F, 26.880001F);
            renderer2D.applyRenderer2D(floatValue5, floatValue6);
            renderer2D.applyRenderer2D(floatValue4);
            int countWithCountCount =
                Renderer2D.Drawing.computeCountWithCountCount(-1, (int) (255.0F * floatValue3));
            renderer2D.applyRenderer2DWithCountAmountAmount(
                glId,
                (-floatValue7 * 0.5F),
                (-floatValue7 * 0.5F),
                floatValue7,
                floatValue7,
                countWithCountCount);
            renderer2D.applyRenderer2DForMatrixStack2D();
            renderer2D.applyRenderer2DAndApplyMatrixStack2D();
            return;
          }
        }
        float floatValue8 = Math.max(4.5F, 10.559999F);
        renderer2D.applyRenderer2D(
            floatValue5 - floatValue8 * 0.5F,
            floatValue6 - floatValue8 * 0.5F,
            floatValue8,
            floatValue8,
            3.0F,
            Renderer2D.Drawing.computeCountWithCountCount(-42406, (int) (255.0F * floatValue3)));
        renderer2D.applyRenderer2D(
            floatValue5 - 0.8F,
            floatValue6 - 0.8F,
            1.6F,
            1.6F,
            1.0F,
            Renderer2D.Drawing.computeCountWithCountCount(-1, (int) (255.0F * floatValue3)));
      }
    }
  }

  private void computeCount(
      Renderer2D renderer2D,
      float floatValue,
      float floatValue2,
      float floatValue3,
      double doubleValue,
      double doubleValue2) {
    float floatValue4 = (floatValue2 + 16.0F + 432.0F) - 5.0F;
    if (this.showFooterPanelSetting.isEnabled()) {
      int countWithCountCount =
          Renderer2D.Drawing.computeCountWithCountCount(-871229402, (int) (255.0F * floatValue3));
      int countWithCountCount2 =
          Renderer2D.Drawing.computeCountWithCountCount(1427052323, (int) (255.0F * floatValue3));
      renderer2D.applyRenderer2D(
          floatValue + 10.0F, floatValue4, 412.0F, 36.0F, 7.0F, countWithCountCount);
      renderer2D.applyRenderer2D(
          floatValue + 10.0F, floatValue4, 412.0F, 36.0F, 7.0F, countWithCountCount2, 1.0F);
    }
    if (this.showCoordsSetting.isEnabled()) {
      String text = String.format("Position: X: %d, Z: %d", (int) doubleValue, (int) doubleValue2);
      float settings = this.positionSizeSetting.getSettings();
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          (floatValue + 216.0F) + 0.8F,
          (floatValue4 + 8.0F) + 0.8F,
          settings,
          text,
          Renderer2D.Drawing.computeCountWithCountCount(-16777216, (int) (100.0F * floatValue3)),
          "c");
      renderer2D.applyRenderer2D(
          FontRegistry.fontObject,
          (floatValue + 216.0F),
          (floatValue4 + 8.0F),
          settings,
          text,
          Renderer2D.Drawing.computeCountWithCountCount(-657413, (int) (255.0F * floatValue3)),
          "c");
    }
    if (this.showLegendSetting.isEnabled()) {
      String[] stringArray2 = this.regionData.getStringArray();
      int[] primaryCountArray2 = this.getRGB().primaryCountArray;
      float settings2 = this.legendSizeSetting.getSettings();
      float floatValue5 = Math.max(7.0F, settings2 * 0.75F);
      float floatValue6 = 0.0F;
      float[] floatValues = new float[stringArray2.length];
      for (int index = 0; index < stringArray2.length; index++) {
        floatValues[index] =
            renderer2D.computeFontObject(FontRegistry.fontObject, stringArray2[index], settings2)
                .amount;
        floatValue6 += floatValue5 + 7.0F + floatValues[index];
        if (index + 1 < stringArray2.length) {
          floatValue6 += 14.0F;
        }
      }
      float floatValue7 = floatValue + Math.max(0.0F, (432.0F - floatValue6) * 0.5F);
      for (int index2 = 0; index2 < stringArray2.length; index2++) {
        renderer2D.applyRenderer2D(
            floatValue7,
            (floatValue4 + 20.0F) + 3.0F,
            floatValue5,
            floatValue5,
            2.0F,
            Renderer2D.Drawing.computeCountWithCountCount(
                primaryCountArray2[index2], (int) (235.0F * floatValue3)));
        renderer2D.applyRenderer2D(
            FontRegistry.fontObject,
            floatValue7 + floatValue5 + 7.0F,
            (floatValue4 + 20.0F),
            settings2,
            stringArray2[index2],
            Renderer2D.Drawing.computeCountWithCountCount(-6445374, (int) (255.0F * floatValue3)));
        floatValue7 += floatValue5 + 7.0F + floatValues[index2] + 14.0F;
      }
    }
  }

  private int computeCount(int intValue) {
    int intValue2 = intValue >>> 16 & 0xFF;
    int intValue3 = intValue >>> 8 & 0xFF;
    int intValue4 = intValue & 0xFF;
    intValue2 = Math.min(255, (int) (intValue2 + (255 - intValue2) * 0.04F));
    intValue3 = Math.min(255, (int) (intValue3 + (255 - intValue3) * 0.04F));
    intValue4 = Math.min(255, (int) (intValue4 + (255 - intValue4) * 0.04F));
    return (intValue >>> 24 & 0xFF) << 24 | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  private RegionMapModule.ColorPalette getRGB() {
    if (this.paletteSetting.equalsIgnoreCase("Custom")) {
      int[] intValues = new int[6];
      intValues[0] = this.orangeColorSetting.getRGB();
      intValues[1] = this.blueColorSetting.getRGB();
      intValues[2] = this.lightBlueColorSetting.getRGB();
      intValues[3] = this.yellowColorSetting.getRGB();
      intValues[4] = this.darkGreenColorSetting.getRGB();
      intValues[5] = this.lightGreenColorSetting.getRGB();
      int[] intValues2 = new int[6];
      intValues2[0] = this.lightGreenColorSetting.getRGB();
      intValues2[1] = this.darkGreenColorSetting.getRGB();
      intValues2[2] = this.blueColorSetting.getRGB();
      intValues2[3] = this.blueColorSetting.getRGB();
      intValues2[4] = this.yellowColorSetting.getRGB();
      intValues2[5] = this.orangeColorSetting.getRGB();
      return new RegionMapModule.ColorPalette(intValues, intValues2);
    }
    if (this.paletteSetting.equalsIgnoreCase("Normal")) {
      return new RegionMapModule.ColorPalette(
          new int[] {-4621782, -12555609, -10774838, -3562688, -15490965, -6507683},
          new int[] {-4597382, -16734101, -9586192, -13734460, -2637478, -812014});
    }
    if (this.paletteSetting.equalsIgnoreCase("Red")) {
      return new RegionMapModule.ColorPalette(
          new int[] {-3701150, -4957616, -4890801, -2849188, -4167081, -6337974},
          new int[] {-1202779, -1540739, -2531746, -3585462, -4770764, -6610398});
    }
    if (this.paletteSetting.equalsIgnoreCase("Pink")) {
      return new RegionMapModule.ColorPalette(
          new int[] {-1002010, -2524217, -3974481, -4766819, -6410619, -8445591},
          new int[] {-670240, -1012540, -2527825, -3847014, -5883004, -7395475});
    }
    if (this.paletteSetting.equalsIgnoreCase("Green")) {
      return new RegionMapModule.ColorPalette(
          new int[] {-3413582, -5843830, -8075665, -10176427, -12083649, -13730774},
          new int[] {-4856922, -8400260, -10699419, -12605617, -13726406, -14454994});
    }
    if (this.paletteSetting.equalsIgnoreCase("Orange")) {
      return new RegionMapModule.ColorPalette(
          new int[] {-798051, -1005494, -1405406, -2393574, -3578608, -6008566},
          new int[] {-537218, -1005238, -1865438, -2526186, -4301553, -6665718});
    }
    int[] intValues3 = new int[6];
    intValues3[0] = this.orangeColorSetting.getRGB();
    intValues3[1] = this.blueColorSetting.getRGB();
    intValues3[2] = this.lightBlueColorSetting.getRGB();
    intValues3[3] = this.yellowColorSetting.getRGB();
    intValues3[4] = this.darkGreenColorSetting.getRGB();
    intValues3[5] = this.lightGreenColorSetting.getRGB();
    int[] intValues4 = new int[6];
    intValues4[0] = this.lightGreenColorSetting.getRGB();
    intValues4[1] = this.darkGreenColorSetting.getRGB();
    intValues4[2] = this.blueColorSetting.getRGB();
    intValues4[3] = this.blueColorSetting.getRGB();
    intValues4[4] = this.yellowColorSetting.getRGB();
    intValues4[5] = this.orangeColorSetting.getRGB();
    return new RegionMapModule.ColorPalette(intValues3, intValues4);
  }

  public static void ensureInitialized() {}

  private static final class BlockColor {
    final int count;
    final int primaryCount;
    final int secondaryCount;

    BlockColor(int count2, int primaryCount2, int secondaryCount2) {
      this.count = count2;
      this.primaryCount = primaryCount2;
      this.secondaryCount = secondaryCount2;
    }
  }

  private static final class ColorPalette {
    final int[] countArray;
    final int[] primaryCountArray;

    ColorPalette(int[] countArray2, int[] primaryCountArray2) {
      this.countArray = countArray2;
      this.primaryCountArray = primaryCountArray2;
    }
  }

  private static final class RegionData {
    private final Map<Integer, RegionMapModule.BlockColor> blockColorsByInteger = new HashMap<>();
    private final String[] stringArray;
    private final Map<Integer, Integer> integersByInteger;

    RegionData() {
      RegionMapModule.ensureInitialized();
      this.stringArray =
          new String[] {"EU Central", "EU West", "NA East", "NA West", "Asia", "Oceania"};
      this.integersByInteger = new HashMap<>();
      int[][] intValuesArray =
          new int[][] {
            {82, 100, 101, 102, 103, 104, 105, 106, 91},
            {83, 44, 75, 42, 41, 40, 39, 38, 92},
            {84, 45, 14, 13, 12, 11, 10, 37, 93},
            {85, 46, 74, 3, 2, 1, 25, 36, 94},
            {86, 47, 72, 71, 5, 4, 24, 35, 95},
            {87, 51, 17, 9, 8, 7, 23, 34, 96},
            {88, 54, 18, 61, 62, 21, 22, 33, 97},
            {89, 26, 27, 28, 29, 30, 59, 32, 98},
            {90, 107, 108, 109, 110, 111, 112, 113, 99}
          };
      for (int index = 0; index < 9; index++) {
        for (int index2 = 0; index2 < intValuesArray[index].length; index2++) {
          int intValue = intValuesArray[index][index2];
          this.blockColorsByInteger.put(
              index * 9 + index2, new RegionMapModule.BlockColor(intValue, index, index2));
        }
      }
      int[] intValues = new int[] {82, 83, 84, 85, 46, 74};
      RegionMapModule.RegionData regionData2 = this;
      this.applyRegionData(0, intValues);
      intValues = new int[] {100, 101, 102, 103, 104, 105, 106, 91, 44, 75, 42, 45, 14, 13, 3};
      regionData2 = this;
      this.applyRegionData(1, intValues);
      intValues =
          new int[] {
            41, 40, 39, 38, 92, 12, 11, 10, 37, 93, 2, 1, 25, 36, 94, 5, 4, 24, 35, 95, 96
          };
      regionData2 = this;
      this.applyRegionData(2, intValues);
      intValues = new int[] {86, 47, 72, 71, 87, 88};
      regionData2 = this;
      this.applyRegionData(3, intValues);
      intValues = new int[] {51, 57, 54, 18, 26, 107, 108, 109, 110, 111, 112, 113, 17};
      regionData2 = this;
      this.applyRegionData(4, intValues);
      intValues =
          new int[] {
            9, 8, 7, 23, 34, 61, 62, 21, 22, 33, 97, 89, 27, 28, 29, 30, 59, 32, 98, 90, 99
          };
      regionData2 = this;
      this.applyRegionData(5, intValues);
    }

    private void applyRegionData(int intValue, int... intValues) {
      RegionMapModule.ensureInitialized();
      for (int intValue2 : intValues) {
        this.integersByInteger.put(intValue2, intValue);
      }
    }

    RegionMapModule.BlockColor computeBlockColor(int intValue) {
      return this.blockColorsByInteger.get(intValue);
    }

    int computeCount(int intValue, RegionMapModule.ColorPalette colorPalette) {
      RegionMapModule.ensureInitialized();
      Integer index = this.integersByInteger.get(intValue);
      return index != null && index >= 0 && index < colorPalette.countArray.length
          ? colorPalette.countArray[index]
          : colorPalette.countArray[0];
    }

    String[] getStringArray() {
      return this.stringArray;
    }
  }
}
