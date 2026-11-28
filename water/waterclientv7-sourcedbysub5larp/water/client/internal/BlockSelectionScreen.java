package water.client.internal;

import java.awt.Color;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Consumer;
import net.minecraft.block.Block;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.StorageESPModule;
import water.client.module.features.WaterModule;

public class BlockSelectionScreen extends Screen {
  private final Screen screen;
  private final FeatureModule featureModule;
  private final BlockSelectionSetting blockSelectionSetting;
  private final Set<Block> blocks = new LinkedHashSet<>();
  private List<Block> blocksList;
  private String string;
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private int count;

  public BlockSelectionScreen(
      Screen screen2, FeatureModule featureModule2, BlockSelectionSetting blockSelectionSetting2) {
    super(Text.literal("Block Selection"));
    BlockSelectionController.getFeatureModuleArray();
    this.blocksList = List.of();
    this.string = "";
    this.primaryEnabled = true;
    this.screen = screen2;
    this.featureModule = featureModule2;
    this.blockSelectionSetting = blockSelectionSetting2;
    this.blocks.addAll(blockSelectionSetting2.unmodifiableSet());
    if (featureModule2 instanceof StorageESPModule storageESPModule) {
      this.blocks.addAll(storageESPModule.copyOfForBlocksSetting().keySet());
    }
    this.rebuild();
  }

  public BlockSelectionScreen(
      Screen screen2,
      FeatureModule featureModule2,
      BlockSelectionSetting blockSelectionSetting2,
      Map<Block, Color> map,
      Consumer<Map<Block, Color>> consumer) {
    this(screen2, featureModule2, blockSelectionSetting2);
  }

  private int max() {
    return Math.max(390, Math.min(580, (int) DragCoordinates.getWindowAndFramebufferWidth() - 48));
  }

  private int maxAndWindow() {
    return Math.max(300, Math.min(396, (int) DragCoordinates.getWindowAndFramebufferHeight() - 48));
  }

  private int getWindow() {
    int intValue = (int) DragCoordinates.getWindowAndFramebufferWidth();
    return (intValue - this.max()) / 2;
  }

  private int getWindowAndWindowAndFramebufferHeight() {
    int intValue = (int) DragCoordinates.getWindowAndFramebufferHeight();
    return (intValue - this.maxAndWindow()) / 2;
  }

  private int getFeatureModuleArray() {
    BlockSelectionController.getFeatureModuleArray();
    return this.max() >= 500 ? 2 : 1;
  }

  private int getCount() {
    int intValue = this.max() - 40;
    intValue -= (this.getFeatureModuleArray() - 1) * 2;
    return intValue / this.getFeatureModuleArray();
  }

  private int maxAndMaxAndWindow() {
    return Math.max(1, (this.maxAndWindow() - 122 - 58) / 36);
  }

  private int maxForBlocksList() {
    int size = this.blocksList.size();
    size = size + this.getFeatureModuleArray() - 1;
    size /= this.getFeatureModuleArray();
    return Math.max(0, size - this.maxAndMaxAndWindow());
  }

  private static int clamp() {
    return WaterModule.getAlpha() & 16777215 | Math.clamp(255L, 0, 255) << 24;
  }

  private void rebuild() {
    var stream = this.blockSelectionSetting.getId(this.string).stream();
    List blocksList2 =
        stream
            .filter(
                block -> {
                  BlockSelectionController.getFeatureModuleArray();
                  if (this.enabled) {
                    if (!this.blocks.contains(block)) {
                      return false;
                    }
                  }
                  return true;
                })
            .toList();
    this.blocksList = blocksList2;
    long count2 = this.count;
    this.count = Math.clamp(count2, 0, this.maxForBlocksList());
  }

  private void applyRender2D(int x, int y, int width, int height) {
    Render2D.applyRender2DWithAmountAmountAmount(
        0.0F,
        0.0F,
        DragCoordinates.getWindowAndFramebufferWidth(),
        DragCoordinates.getWindowAndFramebufferHeight(),
        0.0F,
        1342177280);
    Render2D.applyRender2DWithAmountAmountAmount(x, y, width, height, 16.0F, -14935010);
    Render2D.applyRender2D(x, y, width, height, 16.0F, 0.7F, 687865855);
  }

  private static boolean canFeatureModuleArray(
      double doubleValue,
      double doubleValue2,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    BlockSelectionController.getFeatureModuleArray();
    return doubleValue >= intValue
        && doubleValue < intValue + intValue3
        && doubleValue2 >= intValue2
        && doubleValue2 < intValue2 + intValue4;
  }

  private static void applyRender2D(
      int x, int y, int width, int height, int intValue, int intValue2) {
    Render2D.applyRender2DWithAmountAmountAmount(x, y, width, height, intValue, intValue2);
  }

  private static void enqueue(
      String text, float floatValue, float floatValue2, float floatValue3, int intValue) {
    String hashCode = WaterModule.computeHashCode();
    WaterModule.ensureInitialized();
    Render2D.enqueue(hashCode, text, floatValue, floatValue2, floatValue3 * 0.88F, intValue);
  }

  private static float isBlank(String text, float floatValue) {
    String hashCode = WaterModule.computeHashCode();
    WaterModule.ensureInitialized();
    return Render2D.isBlank(hashCode, text, floatValue * 0.88F);
  }

  private String isBlank(String text, int intValue, float floatValue) {
    BlockSelectionController.getFeatureModuleArray();
    String text2 = text;
    if (isBlank(text2, floatValue) <= intValue) {
      return text;
    }
    while (!text.isEmpty()) {
      String text3 = text + "...";
      if (!(isBlank(text3, floatValue) > intValue)) {
        break;
      }
      text = text.substring(0, text.offsetByCodePoints(text.length(), -1));
    }
    return text + "...";
  }

  @Override
  public void renderBackground(
      DrawContext drawContext, int intValue, int intValue2, float floatValue) {}

  @Override
  public void render(DrawContext drawContext, int intValue, int intValue2, float floatValue) {
    int window = this.getWindow();
    int windowAndWindowAndFramebufferHeight = this.getWindowAndWindowAndFramebufferHeight();
    BlockSelectionController.getFeatureModuleArray();
    int intValue3 = this.max();
    int intValue4 = this.maxAndWindow();
    int intValue5 = windowAndWindowAndFramebufferHeight + 122;
    int count2 = this.getCount();
    int featureModuleArray = this.getFeatureModuleArray();
    long count3 = this.count;
    this.count = Math.clamp(count3, 0, this.maxForBlocksList());
    Render2D.getBatchedBlurRenderer(drawContext);
    BatchedBlurRenderer.resetEnabledForBatchedBlurRenderer();
    try {
      BlockSelectionScreen blockSelectionScreen = this;
      this.applyRender2D(window, windowAndWindowAndFramebufferHeight, intValue3, intValue4);
      String text = this.featureModule instanceof StorageESPModule ? "Storage blocks" : "Blocks";
      float floatValue2 = window + 24;
      float floatValue3 = windowAndWindowAndFramebufferHeight + 20;
      enqueue(text, floatValue2, floatValue3, 15.0F, -657929);
      floatValue2 = window + 24;
      float floatValue5 = windowAndWindowAndFramebufferHeight + 42;
      enqueue("Choose blocks", floatValue2, floatValue5, 8.5F, -7434605);
      String text2 = Integer.toString(this.blocks.size());
      floatValue2 = window + intValue3 - 102;
      float floatValue7 = windowAndWindowAndFramebufferHeight + 27;
      int intValue6 = clamp();
      enqueue(text2, floatValue2, floatValue7, 8.5F, intValue6);
      floatValue2 = window + intValue3 - 96;
      floatValue2 += isBlank(text2, 8.5F);
      float floatValue9 = windowAndWindowAndFramebufferHeight + 27;
      enqueue("selected", floatValue2, floatValue9, 8.5F, -5329230);
      applyRender2D(
          (window + intValue3 - 37),
          (windowAndWindowAndFramebufferHeight + 14),
          23,
          23,
          12,
          -13619148);
      Render2D.enqueue(
          window + intValue3 - 28,
          windowAndWindowAndFramebufferHeight + 23,
          window + intValue3 - 23,
          windowAndWindowAndFramebufferHeight + 28,
          1.0F,
          -6645089);
      Render2D.enqueue(
          window + intValue3 - 23,
          windowAndWindowAndFramebufferHeight + 23,
          window + intValue3 - 28,
          windowAndWindowAndFramebufferHeight + 28,
          1.0F,
          -6645089);
      int intValue7 = Math.max(150, intValue3 - 232);
      applyRender2D(
          (window + 20), (windowAndWindowAndFramebufferHeight + 69), intValue7, 36, 7, -13355978);
      applyRender2D((window + 33), (windowAndWindowAndFramebufferHeight + 82), 9, 9, 5, 0);
      Render2D.applyRender2D(
          window + 33, windowAndWindowAndFramebufferHeight + 82, 9.0F, 9.0F, 5.0F, 1.0F, -7434605);
      Render2D.applyRender2DWithAmountAmountAmount(
          window + 41, windowAndWindowAndFramebufferHeight + 90, 5.0F, 1.0F, 1.0F, -7434605);
      String text3;
      if (this.string.isEmpty()) {
        text3 = "Search blocks";
      } else {
        text3 = this.string;
      }
      blockSelectionScreen = this;
      String blank = this.isBlank(text3, (intValue7 - 52), 8.5F);
      floatValue2 = window + 52;
      float floatValue11 = windowAndWindowAndFramebufferHeight + 81;
      int intValue8 = this.string.isEmpty() ? -7434605 : -657929;
      enqueue(blank, floatValue2, floatValue11, 8.5F, intValue8);
      int intValue9 = window + intValue3 - 198;
      applyRender2D(intValue9, (windowAndWindowAndFramebufferHeight + 69), 178, 36, 7, -14211287);
      int intValue10 = intValue9 + (this.enabled ? 88 : 3);
      int intValue11 = this.enabled ? 87 : 85;
      applyRender2D(
          intValue10, (windowAndWindowAndFramebufferHeight + 72), intValue11, 30, 5, -12961220);
      floatValue2 = intValue9 + 36;
      float floatValue13 = windowAndWindowAndFramebufferHeight + 81;
      int intValue12 = this.enabled ? -7434605 : -657929;
      enqueue("All", floatValue2, floatValue13, 8.5F, intValue12);
      floatValue2 = intValue9 + 107;
      float floatValue15 = windowAndWindowAndFramebufferHeight + 81;
      int intValue13 = this.enabled ? -657929 : -7434605;
      enqueue("Selected", floatValue2, floatValue15, 8.5F, intValue13);
      int intValue14 = this.count * featureModuleArray;
      int intValue15 = this.blocksList.size() - intValue14;
      int intValue16 =
          Math.max(0, Math.min(intValue15, this.maxAndMaxAndWindow() * featureModuleArray));
      double window2 = DragCoordinates.getWindow();
      double windowForMouse = DragCoordinates.getWindowForMouse();
      for (int index = 0; index < intValue16; index++) {
        Block block = this.blocksList.get(intValue14 + index);
        int intValue17 = window + 20 + index % featureModuleArray * (count2 + 2);
        int intValue18 = intValue5 + index / featureModuleArray * 36;
        boolean flag = this.blocks.contains(block);
        boolean flag2 =
            canFeatureModuleArray(window2, windowForMouse, intValue17, intValue18, count2, 34);
        if (flag || flag2) {
          applyRender2D(intValue17, intValue18, count2, 34, 6, (flag ? -13355978 : -14079700));
        }
        Render2D.applyRender2DWithAmountAmountAmount(
            intValue17 + 40, intValue18 + 34, count2 - 52, 0.5F, 0.0F, 385875967);
        String string2 = this.blockSelectionSetting.getString(block);
        blockSelectionScreen = this;
        String blank2 = this.isBlank(string2, (count2 - 78), 9.0F);
        floatValue2 = intValue17 + 40;
        float floatValue17 = intValue18 + 12;
        enqueue(blank2, floatValue2, floatValue17, 9.0F, (flag ? -657929 : -3026474));
        int x = intValue17 + count2 - 27;
        int y = intValue18 + 10;
        applyRender2D(x, y, 14, 14, 4, (flag ? -16087809 : -13882322));
        if (flag) {
          Render2D.enqueue(x + 3, y + 7, x + 6, y + 10, 1.3F, -1);
          Render2D.enqueue(x + 6, y + 10, x + 11, y + 4, 1.3F, -1);
        } else {
          Render2D.applyRender2D(x, y, 14.0F, 14.0F, 4.0F, 0.7F, -10263706);
        }
      }
      Render2D.flush();
      drawContext.getMatrices().pushMatrix();
      try {
        float windowForGuiTransforms = GuiTransforms.getWindowForGuiTransforms();
        drawContext.getMatrices().scale(windowForGuiTransforms, windowForGuiTransforms);
        for (int index2 = 0; index2 < intValue16; index2++) {
          int intValue19 = window + 20 + index2 % featureModuleArray * (count2 + 2);
          int intValue20 = intValue5 + index2 / featureModuleArray * 36;
          drawContext.getMatrices().pushMatrix();
          drawContext.getMatrices().translate(intValue19 + 12, intValue20 + 9);
          drawContext.drawItem(
              new ItemStack(this.blocksList.get(intValue14 + index2).asItem()), 0, 0);
          drawContext.getMatrices().popMatrix();
        }
      } finally {
        drawContext.getMatrices().popMatrix();
      }
      Render2D.getBatchedBlurRenderer(drawContext);
      if (this.blocksList.isEmpty()) {
        String text5 = this.enabled ? "No selected blocks found" : "No blocks found";
        floatValue2 = window + 24;
        float floatValue19 = intValue5 + 24;
        enqueue(text5, floatValue2, floatValue19, 10.0F, -657929);
        floatValue2 = window + 24;
        float floatValue21 = intValue5 + 44;
        enqueue("Try a different search.", floatValue2, floatValue21, 8.5F, -7434605);
      }
      if (this.maxForBlocksList() > 0) {
        int intValue21 = this.maxAndMaxAndWindow() * 36 - 2;
        floatValue2 = intValue21 * this.maxAndMaxAndWindow();
        int intValue22 = this.maxForBlocksList();
        float floatValue23 =
            Math.max(24.0F, floatValue2 / (intValue22 + this.maxAndMaxAndWindow()));
        applyRender2D((window + intValue3 - 7), intValue5, 2, intValue21, 1, 419430399);
        float floatValue24 = (intValue21 - floatValue23) * this.count;
        int intValue23 = intValue5 + (int) (floatValue24 / this.maxForBlocksList());
        int intValue24 = (int) floatValue23;
        applyRender2D((window + intValue3 - 7), intValue23, 2, intValue24, 1, 1895825407);
      }
      int y2 = windowAndWindowAndFramebufferHeight + intValue4 - 58;
      Render2D.applyRender2DWithAmountAmountAmount(
          window + 20, y2, intValue3 - 40, 1.0F, 0.0F, 419430399);
      floatValue2 = window + 24;
      float floatValue25 = y2 + 24;
      int intValue25 = this.blocks.isEmpty() ? -10263706 : -47814;
      enqueue("Clear", floatValue2, floatValue25, 8.5F, intValue25);
      floatValue2 = window + 77;
      float floatValue27 = y2 + 24;
      enqueue("Select results", floatValue2, floatValue27, 8.5F, -16087809);
      applyRender2D((window + intValue3 - 188), (y2 + 13), 74, 31, 9, 452984831);
      floatValue2 = window + intValue3 - 169;
      float floatValue29 = y2 + 24;
      enqueue("Cancel", floatValue2, floatValue29, 8.5F, -3026474);
      applyRender2D((window + intValue3 - 104), (y2 + 13), 84, 31, 16, -16087809);
      floatValue2 = window + intValue3 - 76;
      float floatValue31 = y2 + 24;
      enqueue("Done", floatValue2, floatValue31, 8.5F, -1);
    } finally {
      BatchedBlurRenderer.resetEnabled();
      Render2D.flush();
    }
  }

  @Override
  public boolean mouseClicked(Click click, boolean flag) {
    double doubleValue = click.x() / GuiTransforms.getWindowForGuiTransforms();
    BlockSelectionController.getFeatureModuleArray();
    double doubleValue2 = click.y() / GuiTransforms.getWindowForGuiTransforms();
    int window = this.getWindow();
    int windowAndWindowAndFramebufferHeight = this.getWindowAndWindowAndFramebufferHeight();
    int intValue = this.max();
    int intValue2 = this.maxAndWindow();
    if (click.button() != 0) {
      return true;
    }
    int intValue3 = Math.max(150, intValue - 232);
    this.primaryEnabled =
        canFeatureModuleArray(
            doubleValue,
            doubleValue2,
            (window + 20),
            (windowAndWindowAndFramebufferHeight + 69),
            intValue3,
            36);
    this.secondaryEnabled = false;
    if (this.primaryEnabled) {
      return true;
    }
    int intValue4 = window + intValue - 34;
    int intValue5 = intValue4;
    if (canFeatureModuleArray(
        doubleValue, doubleValue2, intValue5, (windowAndWindowAndFramebufferHeight + 10), 30, 38)) {
      this.close();
      return true;
    }
    if (canFeatureModuleArray(
        doubleValue,
        doubleValue2,
        (window + intValue - 198),
        (windowAndWindowAndFramebufferHeight + 69),
        178,
        36)) {
      this.enabled = (doubleValue >= (window + intValue - 198) + 89);
      this.count = 0;
      this.rebuild();
      return true;
    }
    int intValue6 = windowAndWindowAndFramebufferHeight + intValue2 - 58;
    intValue4 = window + 18;
    int intValue7 = intValue4;
    if (canFeatureModuleArray(doubleValue, doubleValue2, intValue7, (intValue6 + 8), 52, 41)) {
      this.blocks.clear();
      this.rebuild();
      return true;
    }
    intValue4 = window + 70;
    int intValue8 = intValue4;
    if (canFeatureModuleArray(doubleValue, doubleValue2, intValue8, (intValue6 + 8), 96, 41)) {
      this.blocks.addAll(this.blocksList);
      this.rebuild();
      return true;
    }
    intValue4 = window + intValue - 188;
    int intValue9 = intValue4;
    if (canFeatureModuleArray(doubleValue, doubleValue2, intValue9, (intValue6 + 13), 74, 31)) {
      this.close();
      return true;
    }
    intValue4 = window + intValue - 104;
    int intValue10 = intValue4;
    if (canFeatureModuleArray(doubleValue, doubleValue2, intValue10, (intValue6 + 13), 84, 31)) {
      this.setValue();
      return true;
    }
    int featureModuleArray = this.getFeatureModuleArray();
    int count2 = this.getCount();
    int index = 0;
    while (true) {
      if (index >= this.maxAndMaxAndWindow() * featureModuleArray) {
        break;
      }
      int intValue11 = this.count * featureModuleArray + index;
      if (intValue11 >= this.blocksList.size()) {
        break;
      }
      int intValue12 = window + 20 + index % featureModuleArray * (count2 + 2);
      int intValue13 = windowAndWindowAndFramebufferHeight + 122 + index / featureModuleArray * 36;
      if (canFeatureModuleArray(doubleValue, doubleValue2, intValue12, intValue13, count2, 34)) {
        Block block = this.blocksList.get(intValue11);
        if (!this.blocks.remove(block)) {
          this.blocks.add(block);
        }
        this.rebuild();
        return true;
      }
      index++;
    }
    return true;
  }

  @Override
  public boolean charTyped(CharInput charInput) {
    BlockSelectionController.getFeatureModuleArray();
    if (this.primaryEnabled) {
      if (this.secondaryEnabled) {
        this.string = "";
        this.secondaryEnabled = false;
      }
      if (this.string.length() < 100) {
        this.string = (this.string + charInput.asString());
      }
      this.count = 0;
      this.rebuild();
    }
    return true;
  }

  @Override
  public boolean keyPressed(KeyInput input) {
    BlockSelectionController.getFeatureModuleArray();
    boolean flag =
        GLFW.glfwGetKey(this.client.getWindow().getHandle(), 341) == 1
            || GLFW.glfwGetKey(this.client.getWindow().getHandle(), 345) == 1;
    if (flag && input.getKeycode() == 65) {
      if (this.primaryEnabled) {
        this.secondaryEnabled = true;
        return true;
      }
    }
    if (flag && input.getKeycode() == 86) {
      if (this.primaryEnabled) {
        String text = this.client.keyboard.getClipboard().replaceAll("[\\r\\n]", "");
        String text2;
        if (this.secondaryEnabled) {
          text2 = "";
        } else {
          text2 = this.string;
        }
        this.string = (text2 + text);
        if (this.string.length() > 100) {
          this.string = this.string.substring(0, 100);
        }
        this.secondaryEnabled = false;
        this.count = 0;
        this.rebuild();
        return true;
      }
    }
    if (input.isEscape()) {
      this.close();
      return true;
    }
    if (this.primaryEnabled && input.getKeycode() == 259) {
      if (!this.string.isEmpty()) {
        String text3;
        if (this.secondaryEnabled) {
          text3 = "";
        } else {
          text3 =
              this.string.substring(0, this.string.offsetByCodePoints(this.string.length(), -1));
        }
        this.string = text3;
        this.secondaryEnabled = false;
        this.count = 0;
        this.rebuild();
        return true;
      }
    }
    if (input.getKeycode() == 257) {
      this.primaryEnabled = false;
      return true;
    } else {
      return super.keyPressed(input);
    }
  }

  @Override
  public boolean mouseScrolled(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    double doubleValue5 = doubleValue / GuiTransforms.getWindowForGuiTransforms();
    BlockSelectionController.getFeatureModuleArray();
    double doubleValue6 = doubleValue2 / GuiTransforms.getWindowForGuiTransforms();
    int window = this.getWindow();
    int intValue = this.getWindowAndWindowAndFramebufferHeight() + 122;
    int intValue2 = this.max();
    int intValue3 = this.maxAndWindow() - 122 - 58;
    if (canFeatureModuleArray(doubleValue5, doubleValue6, window, intValue, intValue2, intValue3)) {
      long longValue = this.count + (doubleValue4 > 0.0 ? -1 : (doubleValue4 < 0.0 ? 1 : 0));
      this.count = Math.clamp(longValue, 0, this.maxForBlocksList());
      return true;
    } else {
      return false;
    }
  }

  private void setValue() {
    BlockSelectionController.getFeatureModuleArray();
    if (this.featureModule instanceof StorageESPModule storageESPModule) {
      storageESPModule.setBlocks(this.blocks);
    } else {
      this.blockSelectionSetting.setValue(new LinkedHashSet<>(this.blocks));
    }
    ModuleManager.INSTANCE.write();
    this.close();
  }

  @Override
  public void close() {
    this.client.setScreen(this.screen);
  }

  @Override
  public boolean shouldPause() {
    return false;
  }
}
