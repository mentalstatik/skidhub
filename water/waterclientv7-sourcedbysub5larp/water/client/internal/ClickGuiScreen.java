package water.client.internal;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.InventoryScreen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.input.MouseInput;
import net.minecraft.client.option.GameOptions;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.InputUtil.Key;
import net.minecraft.client.util.InputUtil.Type;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket;
import net.minecraft.network.packet.c2s.play.PlayerActionC2SPacket.Action;
import net.minecraft.text.Text;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.glfw.GLFW;
import water.client.mixin.MinecraftClientMixin;
import water.client.module.FeatureModule;
import water.client.module.ModuleManager;
import water.client.module.features.FreeLookModule;
import water.client.module.features.WaterModule;

public class ClickGuiScreen extends Screen
    implements GuiStateAccess, GuiCaptureHooks.CaptureListener {
  private static final ClickGuiLayout selected = new ClickGuiLayout();
  private final List<GuiPanel> guiPanels = new ArrayList<>();
  private final Screen screen;
  private final long updatedAtNanos = System.nanoTime();
  private final GuiAnimation guiAnimation = new GuiAnimation(180.0F, 0.0F);
  private final ConfigPanel configPanel = new ConfigPanel();
  private final CosmeticsPanel cosmeticsPanel = new CosmeticsPanel();
  private final FriendsPanel friendsPanel = new FriendsPanel();
  private String clipboard = "";
  private boolean enabled;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private boolean overlayClosing;
  private boolean quaternaryEnabled;
  private long updatedAtNanosTimestamp;
  private WorldPanelProjection.ProjectedPanel projectedPanel;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;
  private boolean septenaryEnabled;
  private double distance;
  private double primaryDistance;
  private GuiPanel guiPanel;
  private GuiPanel primaryGuiPanel;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float x;
  private float y;
  private float xAmount;
  private float yAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount = -1.0F;
  private float septenaryAmount = -1.0F;
  private float octonaryAmount = Float.NaN;
  private boolean octonaryEnabled;
  private boolean worldOverlay;
  private final Set<Integer> integers = new HashSet<>();
  private float nonaryAmount = 1.0F;
  private float denaryAmount = 1.0F;

  public void openCosmetics() {
    this.resetCount();
    TextComponent.resetINSTANCE();
    this.enabled = false;
    this.configPanel.clampForGuiAnimation();
    this.cosmeticsPanel.resetEnabled();
  }

  public void openFriends() {
    this.resetCount();
    TextComponent.resetINSTANCE();
    this.enabled = false;
    this.configPanel.clampForGuiAnimation();
    this.cosmeticsPanel.resetSettingComponent();
    this.friendsPanel.isEnabledAndInitialize();
  }

  public void setWorldOverlay(boolean worldOverlay2) {
    this.worldOverlay = worldOverlay2;
    if (worldOverlay2) {
      this.senaryEnabled = false;
      this.septenaryEnabled = false;
      this.projectedPanel = null;
    }
  }

  public boolean capturesOverlayInput() {
    return this.overlayClosing
        || this.secondaryEnabled
        || this.isTyping()
        || this.configPanel.isEnabled()
        || this.cosmeticsPanel.isEnabled()
        || this.friendsPanel.isEnabled()
        || ColorComponent.matchesStateForColorComponent()
        || MultiSelectComponent.matchesStateForMultiSelectComponent();
  }

  public boolean containsPointer(double doubleValue, double doubleValue2) {
    return this.matchesState(doubleValue, doubleValue2);
  }

  public void cancelOverlayInteraction() {
    this.resetCount();
  }

  public void dismissOverlayFocus() {
    this.resetCount();
    this.enabled = false;
    TextComponent.resetINSTANCE();
    this.configPanel.clampForGuiAnimation();
    this.cosmeticsPanel.resetSettingComponent();
    this.friendsPanel.getParent();
    MultiSelectComponent.resetListening();
  }

  public boolean overlayClosing() {
    return this.overlayClosing;
  }

  public boolean overlayCloseFinished() {
    return this.overlayClosing && this.clampAndAnimations() >= 1.0F;
  }

  public void renderWorldOverlay(DrawContext drawContext, float floatValue) {
    GuiCaptureHooks.setCaptureListener(this);
    if (this.captureActive()) {
      SharedGuiCompositor.createNewRootLayerWithDrawContext(drawContext);
    }
    GuiScissor.getMatrices(drawContext, this, this.width / 2, this.height / 2);
    if (this.captureActive()) {
      SharedGuiCompositor.createNewRootLayer(drawContext);
    }
  }

  public float stableUiScale(float octonaryAmount2) {
    if (!Float.isFinite(this.octonaryAmount)
        || this.primaryGuiPanel == null && this.guiPanel == null) {
      this.octonaryAmount = octonaryAmount2;
    }
    return this.octonaryAmount;
  }

  public float stableStretch(boolean flag, float nonaryAmount2) {
    if (this.primaryGuiPanel == null && this.guiPanel == null) {
      if (flag) {
        this.nonaryAmount = nonaryAmount2;
      } else {
        this.denaryAmount = nonaryAmount2;
      }
    }
    return flag ? this.nonaryAmount : this.denaryAmount;
  }

  public static void resetCustom() {
    selected.resetCustomForClickGuiLayout();
  }

  private boolean matchesState() {
    return WaterModule.matchesStateForSearchToolbarSetting() || this.enabled;
  }

  public ClickGuiScreen() {
    this(null);
  }

  public ClickGuiScreen(Screen screen2) {
    super(Text.literal("WaterClient"));
    this.screen = screen2;
    TextComponent.resetINSTANCE();
    MultiSelectComponent.resetListening();
    WaterModule.setValue();
    selected.updateX(GuiScissor.getWindow(), GuiScissor.getWindowAndScaledHeight());
    for (GuiCategory SETTINGS : GuiCategory.values()) {
      if (SETTINGS != GuiCategory.SETTINGS) {
        this.guiPanels.add(
            new ModuleListPanel(
                SETTINGS,
                GuiStateStore.getGuiLayoutState(),
                GuiStateStore.getGUI_THEME_STATE(),
                selected));
      }
    }
    this.guiAnimation.clamp(1.0F);
    FeatureModule.ensureInitialized();
  }

  public static ClickGuiLayout getSelected() {
    return selected;
  }

  public static JsonObject liveSnapshot() {
    MinecraftClient instance = MinecraftClient.getInstance();
    JsonObject addProperty = selected.getAddProperty();
    JsonObject value = new JsonObject();
    for (GuiCategory guiCategory : GuiCategory.values()) {
      if (guiCategory != GuiCategory.SETTINGS) {
        JsonArray value2 = new JsonArray();
        var arrayList = new ArrayList<>(GuiStateStore.getGuiLayoutState().inCategory(guiCategory));
        var list =
            arrayList.stream()
                .filter(settingViewFactory -> "Byte Chunk Beta".equals(settingViewFactory.text()))
                .toList();
        arrayList.removeAll(list);
        arrayList.sort(Comparator.comparing(SettingViewFactory::text));
        Collections.shuffle(arrayList, new Random(374758196562L + guiCategory.ordinal()));
        arrayList.addAll(list);
        for (SettingViewFactory settingViewFactory2 :
            (java.lang.Iterable<SettingViewFactory>) (java.lang.Iterable<?>) arrayList) {
          JsonObject element = new JsonObject();
          element.addProperty("name", settingViewFactory2.text());
          element.addProperty("enabled", settingViewFactory2.isEnabled());
          value2.add(element);
        }
        value.add(guiCategory.name(), value2);
      }
    }
    addProperty.add("modules", value);
    addProperty.addProperty("headingHeight", WaterModule.roundForWaterModule());
    addProperty.addProperty("rowHeight", WaterModule.roundAndMax());
    WaterModule.ensureInitialized();
    addProperty.addProperty("columnHeight", 720);
    addProperty.addProperty("categoryIcons", WaterModule.matchesStateForCategoryIconsSetting());
    boolean value3 =
        instance.currentScreen instanceof ClickGuiScreen || ClickGuiInput.getScreen() != null;
    addProperty.addProperty("open", value3);
    if (instance.getWindow() != null) {
      addProperty.addProperty("width", instance.getWindow().getScaledWidth());
      addProperty.addProperty("height", instance.getWindow().getScaledHeight());
      double value4 =
          instance.mouse.getX()
              * instance.getWindow().getScaledWidth()
              / instance.getWindow().getWidth();
      double value5 =
          instance.mouse.getY()
              * instance.getWindow().getScaledHeight()
              / instance.getWindow().getHeight();
      addProperty.addProperty("cursorX", value4);
      addProperty.addProperty("cursorY", value5);
    }
    if (instance.player != null) {
      addProperty.addProperty("name", instance.player.getGameProfile().name());
      addProperty.addProperty("x", instance.player.getX());
      addProperty.addProperty("y", instance.player.getY());
      addProperty.addProperty("z", instance.player.getZ());
      addProperty.addProperty("yaw", instance.player.getYaw());
      addProperty.addProperty("pitch", instance.player.getPitch());
      Vec3d vec3d =
          instance
              .player
              .getEyePos()
              .add(instance.player.getRotationVector().multiply(1.05))
              .subtract(0.0, 0.2, 0.0);
      addProperty.addProperty("anchorX", vec3d.x);
      addProperty.addProperty("anchorY", vec3d.y);
      addProperty.addProperty("anchorZ", vec3d.z);
    }
    if (instance.world != null) {
      addProperty.addProperty("world", instance.world.getRegistryKey().getValue().toString());
    }
    SettingViewFactory settingViewFactory3 = selected.getSettingViewFactory();
    if (settingViewFactory3 != null) {
      addProperty.addProperty("selected", settingViewFactory3.text());
    }
    return addProperty;
  }

  public void openConfigs() {
    this.resetCount();
    TextComponent.resetINSTANCE();
    this.enabled = false;
    this.friendsPanel.getParent();
    this.configPanel.clamp();
  }

  public boolean isTyping() {
    return this.enabled
        || this.configPanel.matchesState()
        || this.guiPanels.stream().anyMatch(GuiPanel::isListening);
  }

  public boolean allowsGameInput() {
    return !this.overlayClosing
        && !this.secondaryEnabled
        && !this.isTyping()
        && !this.configPanel.isEnabled()
        && !this.cosmeticsPanel.isEnabled()
        && !this.friendsPanel.isEnabled()
        && !ColorComponent.matchesStateForColorComponent()
        && !MultiSelectComponent.matchesStateForMultiSelectComponent()
        && this.client != null
        && this.client.player != null
        && this.client.world != null
        && this.client.isWindowFocused();
  }

  private boolean matchesState(double doubleValue, double doubleValue2) {
    float[] captureActive2 = this.getCaptureActive(doubleValue, doubleValue2);
    if (!this.secondaryEnabled) {
      if (this.matchesState()) {
        float floatValue = captureActive2[0];
        float floatValue2 = captureActive2[1];
        float y2 = this.y;
        float x2 = this.x;
        if (this.matchesAmount(floatValue, floatValue2, x2, y2, 320.0F, 28.0F)) {
          return true;
        }
      }
      for (GuiPanel guiPanel2 : this.guiPanels) {
        this.matchesGuiPanel(guiPanel2);
        if (guiPanel2.canAmount(captureActive2[0], captureActive2[1])
            || guiPanel2.canAmount(
                GuiRenderer.getGuiRenderer(),
                captureActive2[0],
                captureActive2[1],
                GuiScissor.getWindowAndScaledHeight())) {
          return true;
        }
      }
      return false;
    } else {
      return true;
    }
  }

  private boolean matchesGuiPanel(GuiPanel guiPanel2) {
    return true;
  }

  private void setPressed() {
    for (int intValue : this.integers) {
      this.matchesMouse(intValue, false);
    }
    this.integers.clear();
    if (this.client != null && this.client.options != null) {
      this.client.options.attackKey.setPressed(false);
      this.client.options.useKey.setPressed(false);
      while (this.client.options.attackKey.wasPressed()) {}
      while (this.client.options.useKey.wasPressed()) {}
    }
  }

  private void matchesMouse(int code, boolean pressed) {
    Key fromCode = Type.MOUSE.createFromCode(code);
    Click click = new Click(0.0, 0.0, new MouseInput(code, 0));
    if (this.client.options.attackKey.matchesMouse(click)
        || this.client.options.useKey.matchesMouse(click)) {
      KeyBinding.setKeyPressed(fromCode, pressed);
      if (pressed) {
        KeyBinding.onKeyPressed(fromCode);
      }
    }
  }

  @Override
  public void onDisplayed() {
    super.onDisplayed();
    GuiTransitions.isUiSounds();
  }

  @Override
  public boolean shouldPause() {
    return false;
  }

  @Override
  public void close() {
    if (!this.overlayClosing) {
      this.overlayClosing = true;
      TextComponent.resetINSTANCE();
      this.resetCount();
      this.updatedAtNanosTimestamp = System.nanoTime();
      GuiShatterEffect.clear();
      GuiTransitions.isUiSoundsAndSoundManager();
    }
  }

  @Override
  public void removed() {
    if (!this.worldOverlay) {
      this.resetCount();
      this.setPressed();
      this.quinaryEnabled = false;
      if (this.senaryEnabled && this.client != null) {
        GLFW.glfwSetInputMode(this.client.getWindow().getHandle(), 208897, 212993);
        this.senaryEnabled = false;
      }
      MultiSelectComponent.resetListening();
      GuiStateStore.getParent();
      if (GuiCaptureHooks.matchesCaptureListener(this)) {
        GuiCaptureHooks.setCaptureListener(null);
        GuiShatterEffect.clear();
      }
    }
  }

  @Override
  public float shatterProgress() {
    return 0.0F;
  }

  @Override
  public float captureScale() {
    return 1.0F;
  }

  @Override
  public boolean captureActive() {
    return WaterModule.matchesStateForValue3DSetting()
        && this.client != null
        && this.client.world != null;
  }

  @Override
  public Matrix4f captureWorldMatrix(int intValue, int intValue2) {
    if (!this.captureActive()) {
      return null;
    }
    if (this.projectedPanel == null) {
      this.projectedPanel = WorldProjection.isFinite(intValue2);
    }
    return WorldProjection.getScale(this.projectedPanel, intValue, intValue2);
  }

  private float[] getCaptureActive(double doubleValue, double doubleValue2) {
    if (this.captureActive()) {
      doubleValue = this.width / 2.0;
      doubleValue2 = this.height / 2.0;
    }
    if (this.captureActive()) {
      int framebufferWidth = this.client.getWindow().getFramebufferWidth();
      int framebufferHeight = this.client.getWindow().getFramebufferHeight();
      Matrix4f mat = this.captureWorldMatrix(framebufferWidth, framebufferHeight);
      if (mat != null) {
        float x2 = (float) (2.0 * doubleValue / this.width - 1.0);
        float y2 = (float) (1.0 - 2.0 * doubleValue2 / this.height);
        Matrix4f matrix4f = new Matrix4f(mat).invert();
        Vector4f vector4f = matrix4f.transform(new Vector4f(x2, y2, -1.0F, 1.0F));
        vector4f.div(vector4f.w);
        Vector4f vector4f2 = matrix4f.transform(new Vector4f(x2, y2, 1.0F, 1.0F));
        vector4f2.div(vector4f2.w);
        float floatValue = vector4f2.z - vector4f.z;
        if (Math.abs(floatValue) > 1.0E-5F) {
          float floatValue2 = -vector4f.z / floatValue;
          if (!(floatValue2 < 0.0F) && !(floatValue2 > 1.0F)) {
            return new float[] {
              GuiScissor.getScreen(
                  (vector4f.x + (vector4f2.x - vector4f.x) * floatValue2)
                      * this.width
                      / framebufferWidth),
              GuiScissor.getScreenWithDistance(
                  (vector4f.y + (vector4f2.y - vector4f.y) * floatValue2)
                      * this.height
                      / framebufferHeight)
            };
          }
          return new float[] {Float.NaN, Float.NaN};
        }
      }
    }
    return new float[] {
      GuiScissor.getScreen(doubleValue), GuiScissor.getScreenWithDistance(doubleValue2)
    };
  }

  @Override
  public float captureBlurRadius() {
    return 0.0F;
  }

  @Override
  public boolean captureBetweenMarkers() {
    return true;
  }

  @Override
  public void render(DrawContext drawContext, int intValue, int intValue2, float floatValue) {
    boolean senaryEnabled2 = this.captureActive() && !this.overlayClosing;
    if (senaryEnabled2 != this.senaryEnabled) {
      GLFW.glfwSetInputMode(
          this.client.getWindow().getHandle(), 208897, senaryEnabled2 ? 212995 : 212993);
      this.senaryEnabled = senaryEnabled2;
      this.septenaryEnabled = false;
    }
    int intValue3 = (int) (48.0F * this.clamp());
    drawContext.fill(0, 0, this.width, this.height, intValue3 << 24 | 394506);
    GuiCaptureHooks.setCaptureListener(this);
    if (this.captureActive()) {
      SharedGuiCompositor.createNewRootLayerWithDrawContext(drawContext);
    }
    GuiScissor.getMatrices(drawContext, this, intValue, intValue2);
    if (this.captureActive()) {
      SharedGuiCompositor.createNewRootLayer(drawContext);
    }
    this.setScreen();
  }

  @Override
  public void tick() {
    if (this.captureActive() && !this.worldOverlay && !this.overlayClosing) {
      this.resetCount();
      this.setPressed();
      ClickGuiInput.setWorldOverlay(this);
      this.client.setScreen(null);
    } else {
      label79:
      {
        if (this.allowsGameInput()) {
          double doubleValue = this.client.mouse.getX() / this.client.getWindow().getScaleFactor();
          double doubleValue2 = this.client.mouse.getY() / this.client.getWindow().getScaleFactor();
          if (!this.matchesState(doubleValue, doubleValue2)
              && this.primaryGuiPanel == null
              && this.guiPanel == null) {
            MinecraftClientMixin minecraftClientMixin = (MinecraftClientMixin) this.client;
            minecraftClientMixin.waterclient_setAttackCooldown(0);
            boolean pressed = this.client.options.attackKey.isPressed();
            boolean pressed2 = this.client.options.useKey.isPressed();
            if (this.client.player.isUsingItem()) {
              if (!pressed2) {
                this.client.interactionManager.stopUsingItem(this.client.player);
              }
              while (this.client.options.attackKey.wasPressed()) {}
              while (this.client.options.useKey.wasPressed()) {}
            } else {
              while (this.client.options.attackKey.wasPressed()) {
                minecraftClientMixin.waterclient_startAttack();
              }
              boolean flag = false;
              while (this.client.options.useKey.wasPressed()) {
                flag = true;
              }
              if ((flag || pressed2)
                  && minecraftClientMixin.waterclient_getRightClickDelay() == 0) {
                minecraftClientMixin.waterclient_startUseItem();
              }
            }
            minecraftClientMixin.waterclient_breakBlock(
                pressed && !this.client.player.isUsingItem());
            break label79;
          }
        }
        this.setPressed();
        if (this.client != null && this.client.interactionManager != null) {
          this.client.interactionManager.cancelBlockBreaking();
        }
      }
      this.setScreen();
    }
  }

  private void setScreen() {
    if (this.overlayClosing && this.clampAndAnimations() >= 1.0F) {
      this.client.setScreen(this.screen);
    }
  }

  @Override
  public void renderBackground(DrawContext context, int intValue, int intValue2, float deltaTicks) {
    if (this.client.world == null) {
      this.renderPanoramaBackground(context, deltaTicks);
    }
  }

  private float clampAndAnimations() {
    return !WaterModule.isAnimationsForAnimSpeedSetting()
        ? 1.0F
        : Math.clamp(
            (float) (System.nanoTime() - this.updatedAtNanosTimestamp)
                / 1000000.0F
                * WaterModule.computeHashCodeForAnimSpeedSetting()
                / 180.0F,
            0.0F,
            1.0F);
  }

  private float clamp() {
    float floatValue = this.overlayClosing ? this.clampAndAnimations() : 0.0F;
    floatValue = floatValue * floatValue * (3.0F - 2.0F * floatValue);
    return Math.clamp(this.guiAnimation.clamp() * (1.0F - floatValue), 0.0F, 1.0F);
  }

  private boolean matchesAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    return floatValue >= floatValue3
        && floatValue <= floatValue3 + floatValue5
        && floatValue2 >= floatValue4
        && floatValue2 <= floatValue4 + floatValue6;
  }

  private void resetCount() {
    if (this.primaryGuiPanel != null) {
      this.primaryGuiPanel.mouseReleased();
    }
    this.primaryGuiPanel = null;
    this.guiPanel = null;
    if (this.octonaryEnabled) {
      this.octonaryEnabled = false;
      ModuleManager.INSTANCE.writeForModuleManager();
    }
  }

  private void getX(GuiPanel guiPanel2) {
    if (guiPanel2 != null) {
      WaterModule.ensureInitialized();
      float floatValue = Math.max(6, 8);
      for (int index = 0; index < this.guiPanels.size(); index++) {
        for (GuiPanel guiPanel3 : this.guiPanels) {
          if (guiPanel3 != guiPanel2) {
            float amountWithGuiRendererAmount =
                guiPanel2.getAmountWithGuiRendererAmount(
                    GuiRenderer.getGuiRenderer(), GuiScissor.getWindowAndScaledHeight());
            float amountWithGuiRendererAmount2 =
                guiPanel3.getAmountWithGuiRendererAmount(
                    GuiRenderer.getGuiRenderer(), GuiScissor.getWindowAndScaledHeight());
            boolean flag =
                guiPanel2.getX() < guiPanel3.getX() + guiPanel3.minForGuiPanel() + 2.0F
                    && guiPanel2.getX() + guiPanel2.minForGuiPanel() + 2.0F > guiPanel3.getX()
                    && guiPanel2.getY() < guiPanel3.getY() + amountWithGuiRendererAmount2
                    && guiPanel2.getY() + amountWithGuiRendererAmount > guiPanel3.getY();
            if (flag) {
              float floatValue2 = guiPanel3.getX() + guiPanel3.minForGuiPanel() + floatValue;
              float floatValue3 = guiPanel3.getX() - guiPanel2.minForGuiPanel() - floatValue;
              guiPanel2.updateXWithAmountAmount(
                  floatValue2 + guiPanel2.minForGuiPanel() <= GuiScissor.getWindow()
                      ? floatValue2
                      : Math.max(0.0F, floatValue3),
                  guiPanel2.getY());
            }
          }
        }
      }
    }
  }

  private void resetPrimaryGuiPanel() {
    if (!this.secondaryEnabled) {
      this.resetCount();
      TextComponent.resetINSTANCE();
      for (GuiPanel guiPanel2 : this.guiPanels) {
        if (guiPanel2 instanceof ModuleListPanel moduleListPanel) {
          moduleListPanel.updateString(this.clipboard);
          moduleListPanel.setEnabled(this.tertiaryEnabled);
          moduleListPanel.updateSecondaryAmount();
        }
      }
    }
  }

  @Override
  public void renderNvg(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    double doubleValue = floatValue * GuiScissor.getScreenAndStableUiScale();
    double doubleValue2 = floatValue2 * GuiScissor.getScreenForGuiScissor();
    float[] captureActive2 = this.getCaptureActive(doubleValue, doubleValue2);
    floatValue = captureActive2[0];
    floatValue2 = captureActive2[1];
    GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
    this.x = (floatValue3 - 320.0F) / 2.0F;
    this.y = floatValue4 - 50.0F;
    float floatValue5 = this.clamp();
    float nativeScale = 0.955F + 0.045F * floatValue5;
    float floatValue6 = floatValue3 / 2.0F;
    float waterclient_chatAnimDisplacement = floatValue4 / 2.0F;
    floatValue = (floatValue - floatValue6) / nativeScale + floatValue6;
    floatValue2 =
        (floatValue2 - waterclient_chatAnimDisplacement) / nativeScale
            + waterclient_chatAnimDisplacement;
    guiRenderer.getMatrices();
    guiRenderer.getMatrices(floatValue6, waterclient_chatAnimDisplacement);
    guiRenderer.getMatrices(nativeScale);
    guiRenderer.getMatrices(-floatValue6, -waterclient_chatAnimDisplacement);
    guiRenderer.updateSmoothness(floatValue5);
    if (ColorComponent.matchesStateForColorComponent()) {
      ColorComponent.applyGuiRenderer(guiRenderer, floatValue3, floatValue4);
      guiRenderer.getMatricesForBooleanValues();
    } else {
      float senaryAmount2 = GuiPanel.min();
      WaterModule.ensureInitialized();
      boolean flag =
          this.senaryAmount >= 0.0F
              && (this.senaryAmount != senaryAmount2 || this.septenaryAmount != 8.0F);
      if (this.primaryGuiPanel == null) {
        this.senaryAmount = senaryAmount2;
        this.septenaryAmount = 8.0F;
      }
      if (this.primaryGuiPanel == null && this.guiPanel == null) {
        if (flag) {
          selected.resetCustomForClickGuiLayout();
        }
        selected.updateX(floatValue3, floatValue4);
      }
      for (int index = this.guiPanels.size() - 1; index >= 0; index--) {
        this.matchesGuiPanel(this.guiPanels.get(index));
        this.guiPanels
            .get(index)
            .render(guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
      }
      if (this.matchesState()) {
        float x2 = this.x;
        this.clamp(guiRenderer, guiTheme, x2, "Configs", false);
        float floatValue7 = this.x + 110.0F;
        boolean secondaryEnabled2 = this.secondaryEnabled;
        this.clamp(guiRenderer, guiTheme, floatValue7, "Search", secondaryEnabled2);
        floatValue7 = this.x + 220.0F;
        boolean enabled2 = this.friendsPanel.isEnabled();
        this.clamp(guiRenderer, guiTheme, floatValue7, "Friends", enabled2);
      }
      double doubleValue3 = (System.nanoTime() - this.updatedAtNanos) / 1.0E9 % 10.0;
      if (doubleValue3 < 1.4 && WaterModule.isAnimationsForAnimSpeedSetting()) {
        float x5 = (float) (doubleValue3 / 1.4) * (floatValue3 + 240.0F) - 120.0F;
        for (GuiPanel guiPanel2 : this.guiPanels) {
          this.matchesGuiPanel(guiPanel2);
          float x6 = guiPanel2.getX();
          float y2 = guiPanel2.getY();
          float floatValue8 = guiPanel2.minForGuiPanel();
          float amountWithGuiRendererAmount =
              guiPanel2.getAmountWithGuiRendererAmount(guiRenderer, floatValue4);
          this.getMatrices(guiRenderer, x5, x6, y2, floatValue8, amountWithGuiRendererAmount);
        }
        if (this.matchesState()) {
          float y3 = this.y;
          float x7 = this.x;
          this.getMatrices(guiRenderer, x5, x7, y3, 100.0F, 28.0F);
        }
      }
      if (this.secondaryEnabled) {
        this.getGUI_THEME_STATE(guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
      }
      if (this.configPanel.isEnabled()) {
        this.configPanel.getAsJsonObject(
            guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
      }
      if (this.cosmeticsPanel.isEnabled()) {
        this.cosmeticsPanel.getINSTANCE(
            guiRenderer, floatValue, floatValue2, floatValue3, floatValue4);
      }
      if (this.friendsPanel.isEnabled()) {
        this.friendsPanel.getGUI_THEME_STATE(guiRenderer, floatValue3, floatValue4);
      }
      guiRenderer.getMatricesForBooleanValues();
    }
  }

  private List searchResults() {
    if (this.clipboard.isBlank()) {
      return List.of();
    }
    String text = this.clipboard.toLowerCase(Locale.ROOT);
    return GuiStateStore.getGuiLayoutState().getSettingViewFactorys().stream()
        .filter(
            settingViewFactory -> settingViewFactory.text().toLowerCase(Locale.ROOT).contains(text))
        .sorted(Comparator.comparing(SettingViewFactory::text))
        .limit(8L)
        .toList();
  }

  private void resetPrimaryGuiPanelForConfigPanel() {
    this.resetCount();
    TextComponent.resetINSTANCE();
    this.configPanel.clampForGuiAnimation();
    this.clipboard = "";
    this.secondaryEnabled = false;
    this.resetPrimaryGuiPanel();
    this.secondaryEnabled = true;
    this.enabled = true;
    this.primaryEnabled = false;
  }

  private void resetPrimaryGuiPanelForClickGuiScreen() {
    this.secondaryEnabled = false;
    this.enabled = false;
    this.primaryEnabled = false;
    this.clipboard = "";
    this.resetPrimaryGuiPanel();
  }

  private void getGUI_THEME_STATE(
      GuiRenderer guiRenderer,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    GuiTheme guiTheme = GuiStateStore.getGUI_THEME_STATE().getGuiTheme();
    List list = this.searchResults();
    this.quaternaryAmount = Math.min(410.0F, floatValue3 - 28.0F);
    this.quinaryAmount = 94 + list.size() * 31;
    this.xAmount = (floatValue3 - this.quaternaryAmount) / 2.0F;
    this.yAmount = (floatValue4 - this.quinaryAmount) / 2.0F;
    guiRenderer.applyGuiRenderer(0.0F, 0.0F, floatValue3, floatValue4, 0.0F, 1744830464);
    guiRenderer.applyGuiRenderer(
        this.xAmount + 5.0F,
        this.yAmount + 7.0F,
        this.quaternaryAmount - 10.0F,
        this.quinaryAmount - 10.0F,
        24.0F,
        18.0F,
        -2013265920);
    guiRenderer.panelGlass(
        this.xAmount,
        this.yAmount,
        this.quaternaryAmount,
        this.quinaryAmount,
        24.0F,
        0.86F,
        24.0F,
        -182707170);
    guiRenderer.rectOutline(
        this.xAmount,
        this.yAmount,
        this.quaternaryAmount,
        this.quinaryAmount,
        24.0F,
        0.8F,
        721420287);
    guiRenderer.text("Search modules", this.xAmount + 20.0F, this.yAmount + 27.0F, 16.0F, -657929);
    float x2 = this.xAmount + 16.0F;
    float y2 = this.yAmount + 44.0F;
    float floatValue5 = this.quaternaryAmount - 32.0F;
    guiRenderer.applyGuiRenderer(x2, y2, floatValue5, 34.0F, 10.0F, -15658474);
    guiRenderer.rectOutline(x2, y2, floatValue5, 34.0F, 10.0F, 1.0F, guiTheme.getAlpha());
    if (this.primaryEnabled) {
      guiRenderer.applyGuiRenderer(
          x2 + 11.0F,
          y2 + 6.0F,
          Math.min(floatValue5 - 22.0F, guiRenderer.matchesState(this.clipboard, 13.0F)),
          22.0F,
          3.0F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.22F));
    }
    guiRenderer.matchesState(
        this.clipboard.isEmpty() ? "Type a module name..." : this.clipboard + "|",
        x2 + 12.0F,
        y2 + 17.0F,
        12.5F,
        this.clipboard.isEmpty() ? guiTheme.clampAndRGB() : guiTheme.getRGBForGuiTheme(),
        floatValue5 - 24.0F);
    float floatValue6 = this.yAmount + 86.0F;
    for (SettingViewFactory settingViewFactory :
        (java.lang.Iterable<SettingViewFactory>) (java.lang.Iterable<?>) list) {
      float floatValue7 = this.xAmount + 12.0F;
      float floatValue8 = floatValue6 - 2.0F;
      float floatValue9 = this.quaternaryAmount - 24.0F;
      boolean flag =
          this.matchesAmount(floatValue, floatValue2, floatValue7, floatValue8, floatValue9, 28.0F);
      if (flag) {
        guiRenderer.applyGuiRenderer(
            this.xAmount + 12.0F,
            floatValue6 - 2.0F,
            this.quaternaryAmount - 24.0F,
            28.0F,
            8.0F,
            GuiColorMath.clamp(guiTheme.getAlpha(), 0.16F));
      }
      guiRenderer.text(
          settingViewFactory.text(),
          this.xAmount + 24.0F,
          floatValue6 + 12.0F,
          12.5F,
          settingViewFactory.isEnabled() ? guiTheme.computeCount() : guiTheme.getRGBForGuiTheme());
      String displayName = settingViewFactory.getLegacyCategory().getDisplayName();
      guiRenderer.text(
          displayName,
          this.xAmount
              + this.quaternaryAmount
              - 24.0F
              - guiRenderer.matchesState(displayName, 10.5F),
          floatValue6 + 12.0F,
          10.5F,
          guiTheme.clampAndRGB());
      floatValue6 += 31.0F;
    }
  }

  private void matchesAmount(float floatValue, float floatValue2, int intValue) {
    float quinaryAmount2 = this.quinaryAmount;
    float quaternaryAmount2 = this.quaternaryAmount;
    float yAmount2 = this.yAmount;
    float xAmount2 = this.xAmount;
    if (!this.matchesAmount(
        floatValue, floatValue2, xAmount2, yAmount2, quaternaryAmount2, quinaryAmount2)) {
      if (intValue == 0) {
        this.resetPrimaryGuiPanelForClickGuiScreen();
      }
    } else {
      float floatValue3 = this.xAmount + 16.0F;
      float floatValue4 = this.yAmount + 44.0F;
      if (intValue == 0) {
        float floatValue5 = this.quaternaryAmount - 32.0F;
        if (this.matchesAmount(
            floatValue, floatValue2, floatValue3, floatValue4, floatValue5, 34.0F)) {
          this.enabled = true;
          this.primaryEnabled = false;
          return;
        }
      }
      if (intValue == 0) {
        float floatValue6 = this.yAmount + 86.0F;
        for (SettingViewFactory settingViewFactory :
            (java.lang.Iterable<SettingViewFactory>) (java.lang.Iterable<?>) this.searchResults()) {
          float floatValue7 = this.xAmount + 12.0F;
          float floatValue8 = floatValue6 - 2.0F;
          float floatValue9 = this.quaternaryAmount - 24.0F;
          if (this.matchesAmount(
              floatValue, floatValue2, floatValue7, floatValue8, floatValue9, 28.0F)) {
            this.clipboard = settingViewFactory.text();
            this.secondaryEnabled = false;
            this.enabled = false;
            this.primaryEnabled = false;
            this.resetPrimaryGuiPanel();
            return;
          }
          floatValue6 += 31.0F;
        }
      }
    }
  }

  private void getMatrices(
      GuiRenderer guiRenderer,
      float x2,
      float floatValue,
      float y2,
      float floatValue2,
      float floatValue3) {
    guiRenderer.getMatrices();
    guiRenderer.scissor(floatValue + 2.0F, y2 + 2.0F, floatValue2 - 4.0F, floatValue3 - 4.0F);
    guiRenderer.rectGradient(x2 - 90.0F, y2, 90.0F, floatValue3, 0.0F, 16777215, 385875967, false);
    guiRenderer.rectGradient(x2, y2, 90.0F, floatValue3, 0.0F, 385875967, 16777215, false);
    guiRenderer.getMatricesForBooleanValues();
  }

  private void clamp(GuiRenderer guiRenderer, GuiTheme guiTheme, float x2, String c, boolean flag) {
    guiRenderer.applyGuiRenderer(
        x2 + 3.0F, this.y + 4.0F, 94.0F, 20.0F, 14.0F, 8.0F, GuiColorMath.clamp(-16777216, 0.3F));
    guiRenderer.panelGlass(x2, this.y, 100.0F, 28.0F, 14.0F, 0.72F, 18.0F, -652469218);
    if (flag) {
      guiRenderer.applyGuiRenderer(
          x2 + 2.0F,
          this.y + 2.0F,
          96.0F,
          24.0F,
          12.0F,
          GuiColorMath.clamp(guiTheme.getAlpha(), 0.22F));
    }
    guiRenderer.rectOutline(x2, this.y, 100.0F, 28.0F, 14.0F, 0.8F, GuiColorMath.clamp(-1, 0.14F));
    guiRenderer.text(
        c,
        x2 + (100.0F - guiRenderer.matchesState(c, 11.5F)) / 2.0F,
        this.y + 14.0F,
        11.5F,
        flag ? guiTheme.computeCount() : guiTheme.getRGBForGuiTheme());
  }

  @Override
  public void mouseMoved(double distance2, double primaryDistance2) {
    boolean flag =
        FreeLookModule.INSTANCE != null && FreeLookModule.INSTANCE.isEnabledForFreeLookModule();
    label22:
    if (this.septenaryEnabled && this.allowsGameInput()) {
      if (!this.captureActive()) {
        if (!flag) {
          break label22;
        }
        if (this.matchesState(distance2, primaryDistance2)) {
          break label22;
        }
      }
      double doubleValue = this.client.options.getMouseSensitivity().getValue() * 0.6 + 0.2;
      this.client.player.changeLookDirection(
          (distance2 - this.distance) * (doubleValue * doubleValue * doubleValue * 8.0),
          (primaryDistance2 - this.primaryDistance)
              * (doubleValue * doubleValue * doubleValue * 8.0));
    }
    this.distance = distance2;
    this.primaryDistance = primaryDistance2;
    this.septenaryEnabled = true;
    super.mouseMoved(distance2, primaryDistance2);
  }

  @Override
  public boolean mouseClicked(Click click, boolean flag) {
    if (this.overlayClosing) {
      return true;
    }
    if (this.allowsGameInput()) {
      double doubleValue = click.x();
      double doubleValue2 = click.y();
      if (!this.matchesState(doubleValue, doubleValue2)) {
        this.integers.add(click.button());
        int intValue = click.button();
        this.matchesMouse(intValue, true);
        if (this.client.options.pickItemKey.matchesMouse(click)) {
          ((MinecraftClientMixin) this.client).waterclient_pickItem();
        }
        return true;
      }
    }
    this.setPressed();
    if (this.captureActive()) {
      Key key =
          InputUtil.fromTranslationKey(this.client.options.useKey.getBoundKeyTranslationKey());
      Key key2 =
          InputUtil.fromTranslationKey(this.client.options.attackKey.getBoundKeyTranslationKey());
      int button =
          click.button() == 1
              ? 1
              : (click.button() == 0
                  ? 0
                  : (key.getCategory() == Type.MOUSE && click.button() == key.getCode()
                      ? 1
                      : (key2.getCategory() == Type.MOUSE && click.button() == key2.getCode()
                          ? 0
                          : -1)));
      if (button < 0) {
        return true;
      }
      click = new Click(click.x(), click.y(), new MouseInput(button, 0));
    }
    double doubleValue3 = click.x();
    double doubleValue4 = click.y();
    float[] captureActive2 = this.getCaptureActive(doubleValue3, doubleValue4);
    float secondaryAmount2 = captureActive2[0];
    float tertiaryAmount2 = captureActive2[1];
    if (ColorComponent.matchesStateForColorComponent()) {
      ColorComponent.canParent(secondaryAmount2, tertiaryAmount2, click.button());
      return true;
    }
    if (this.cosmeticsPanel.isEnabled()) {
      this.cosmeticsPanel.getINSTANCE(secondaryAmount2, tertiaryAmount2, click.button());
      return true;
    }
    if (this.friendsPanel.isEnabled()) {
      this.friendsPanel.getParent(secondaryAmount2, tertiaryAmount2, click.button());
      return true;
    }
    if (this.configPanel.isEnabled()) {
      ConfigPanel configPanel2 = this.configPanel;
      click.button();
      configPanel2.canLoadBrowse(secondaryAmount2, tertiaryAmount2);
      return true;
    }
    if (MultiSelectComponent.canResetListening(click.button())) {
      return true;
    }
    this.resetCount();
    TextComponent.resetINSTANCE();
    this.enabled = false;
    this.primaryEnabled = false;
    if (this.secondaryEnabled) {
      int intValue2 = click.button();
      this.matchesAmount(secondaryAmount2, tertiaryAmount2, intValue2);
      return true;
    }
    if (this.matchesState()) {
      float y2 = this.y;
      float x2 = this.x;
      if (this.matchesAmount(secondaryAmount2, tertiaryAmount2, x2, y2, 100.0F, 28.0F)) {
        this.openConfigs();
        return true;
      }
    }
    if (this.matchesState()) {
      float floatValue = this.x + 110.0F;
      float y3 = this.y;
      if (this.matchesAmount(secondaryAmount2, tertiaryAmount2, floatValue, y3, 100.0F, 28.0F)) {
        this.resetPrimaryGuiPanelForConfigPanel();
        return true;
      }
    }
    if (this.matchesState()) {
      float floatValue2 = this.x + 220.0F;
      float y4 = this.y;
      if (this.matchesAmount(secondaryAmount2, tertiaryAmount2, floatValue2, y4, 100.0F, 28.0F)) {
        this.openFriends();
        return true;
      }
    }
    for (GuiPanel guiPanel2 : List.copyOf(this.guiPanels)) {
      this.matchesGuiPanel(guiPanel2);
      if (guiPanel2.canAmount(secondaryAmount2, tertiaryAmount2)) {
        this.guiPanels.remove(guiPanel2);
        this.guiPanels.addFirst(guiPanel2);
        if (click.button() == 1) {
          guiPanel2.clamp();
          selected.resetCustom();
        } else if (click.button() == 0) {
          this.guiPanel = guiPanel2;
          this.amount = secondaryAmount2 - guiPanel2.getX();
          this.primaryAmount = tertiaryAmount2 - guiPanel2.getY();
          this.secondaryAmount = secondaryAmount2;
          this.tertiaryAmount = tertiaryAmount2;
          this.quaternaryEnabled = false;
        }
        return true;
      }
      if (guiPanel2.canAmount(
          GuiRenderer.getGuiRenderer(),
          secondaryAmount2,
          tertiaryAmount2,
          GuiScissor.getWindowAndScaledHeight())) {
        this.guiPanels.remove(guiPanel2);
        this.guiPanels.addFirst(guiPanel2);
        this.primaryGuiPanel = guiPanel2;
        if (!this.octonaryEnabled) {
          this.octonaryEnabled = true;
          ModuleManager.INSTANCE.resetCount();
        }
        guiPanel2.mouseClicked(secondaryAmount2, tertiaryAmount2, click.button());
        return true;
      }
    }
    return true;
  }

  @Override
  public boolean mouseDragged(Click click, double doubleValue, double doubleValue2) {
    if (ColorComponent.matchesStateForColorComponent()) {
      double doubleValue3 = click.x();
      double doubleValue4 = click.y();
      float[] captureActive2 = this.getCaptureActive(doubleValue3, doubleValue4);
      ColorComponent.applyColorComponent(captureActive2[0], captureActive2[1]);
      return true;
    }
    if (this.cosmeticsPanel.isEnabled()) {
      double doubleValue5 = click.x();
      double doubleValue6 = click.y();
      float[] captureActive3 = this.getCaptureActive(doubleValue5, doubleValue6);
      this.cosmeticsPanel.applyCosmeticsPanel(captureActive3[0], captureActive3[1]);
      return true;
    }
    if (this.friendsPanel.isEnabled()) {
      return true;
    }
    if (this.captureActive()) {
      double doubleValue7 = click.x();
      double doubleValue8 = click.y();
      float[] captureActive4 = this.getCaptureActive(doubleValue7, doubleValue8);
      if (this.primaryGuiPanel != null) {
        this.primaryGuiPanel.mouseDragged(captureActive4[0], captureActive4[1]);
      }
      return true;
    } else {
      if (this.quinaryEnabled) {
        this.mouseMoved(click.x(), click.y());
        return true;
      }
      if (!this.overlayClosing
          && !this.configPanel.isEnabled()
          && !this.cosmeticsPanel.isEnabled()) {
        double doubleValue9 = click.x();
        double doubleValue10 = click.y();
        float[] captureActive5 = this.getCaptureActive(doubleValue9, doubleValue10);
        float floatValue = captureActive5[0];
        float floatValue2 = captureActive5[1];
        if (this.guiPanel != null) {
          if (Math.abs(floatValue - this.secondaryAmount)
                  + Math.abs(floatValue2 - this.tertiaryAmount)
              > 3.0F) {
            this.quaternaryEnabled = true;
          }
          if (this.quaternaryEnabled) {
            this.guiPanel.updateXWithAmountAmount(
                floatValue - this.amount, floatValue2 - this.primaryAmount);
            selected.resetCustom();
          }
        } else if (this.primaryGuiPanel != null) {
          this.primaryGuiPanel.mouseDragged(floatValue, floatValue2);
        }
        return true;
      } else {
        return true;
      }
    }
  }

  @Override
  public boolean mouseReleased(Click click) {
    if (ColorComponent.matchesStateForColorComponent()) {
      ColorComponent.applyColorComponent();
      return true;
    }
    if (this.integers.remove(click.button())) {
      int intValue = click.button();
      this.matchesMouse(intValue, false);
      return true;
    }
    if (this.cosmeticsPanel.isEnabled()) {
      this.cosmeticsPanel.resetSettingComponentForSettingComponents();
      return true;
    }
    if (this.quinaryEnabled) {
      this.quinaryEnabled = false;
      return true;
    }
    if (this.guiPanel != null && !this.quaternaryEnabled && !this.overlayClosing) {
      this.guiPanel.clamp();
      selected.resetCustom();
    } else if (this.guiPanel != null && this.quaternaryEnabled) {
      GuiPanel guiPanel2 = this.guiPanel;
      this.getX(guiPanel2);
      selected.resetCustom();
    }
    this.resetCount();
    return true;
  }

  @Override
  public boolean mouseScrolled(
      double doubleValue, double doubleValue2, double doubleValue3, double doubleValue4) {
    float floatValue;
    float floatValue2;
    boolean flag;
    label95:
    {
      float[] captureActive2 = this.getCaptureActive(doubleValue, doubleValue2);
      floatValue = captureActive2[0];
      floatValue2 = captureActive2[1];
      flag = false;
      if (!this.secondaryEnabled) {
        if (!this.matchesState()) {
          break label95;
        }
        float y2 = this.y;
        float x2 = this.x;
        float floatValue3 = floatValue2;
        float floatValue4 = floatValue;
        if (!this.matchesAmount(floatValue4, floatValue3, x2, y2, 320.0F, 28.0F)) {
          break label95;
        }
      }
      flag = true;
    }
    if (!flag) {
      for (GuiPanel guiPanel2 : this.guiPanels) {
        this.matchesGuiPanel(guiPanel2);
        if (guiPanel2.canAmount(floatValue, floatValue2)
            || guiPanel2.canAmount(
                GuiRenderer.getGuiRenderer(),
                floatValue,
                floatValue2,
                GuiScissor.getWindowAndScaledHeight())) {
          break;
        }
      }
    }
    if (this.cosmeticsPanel.isEnabled()) {
      this.cosmeticsPanel.resetSettingComponent(floatValue, floatValue2, doubleValue4);
      return true;
    }
    if (this.friendsPanel.isEnabled()) {
      return true;
    }
    if (!this.overlayClosing
        && !this.secondaryEnabled
        && !this.configPanel.isEnabled()
        && !this.cosmeticsPanel.isEnabled()) {
      GuiPanel guiPanel3 = null;
      for (GuiPanel guiPanel4 : this.guiPanels) {
        this.matchesGuiPanel(guiPanel4);
        if (guiPanel4.canAmount(
                GuiRenderer.getGuiRenderer(),
                floatValue,
                floatValue2,
                GuiScissor.getWindowAndScaledHeight())
            || guiPanel4.canAmount(floatValue, floatValue2)) {
          guiPanel3 = guiPanel4;
          break;
        }
      }
      if (guiPanel3 == null) {
        for (GuiPanel guiPanel5 : this.guiPanels) {
          this.matchesGuiPanel(guiPanel5);
          if (floatValue >= guiPanel5.getX()
              && floatValue <= guiPanel5.getX() + guiPanel5.minForGuiPanel()) {
            guiPanel3 = guiPanel5;
            break;
          }
        }
      }
      if (guiPanel3 == null && Float.isFinite(floatValue)) {
        guiPanel3 =
            this.guiPanels.stream()
                .filter(this::matchesGuiPanel)
                .min(
                    Comparator.comparingDouble(
                        guiPanel6 ->
                            Math.abs(
                                floatValue
                                    - (guiPanel6.getX() + guiPanel6.minForGuiPanel() / 2.0F))))
                .orElse(null);
      }
      if (guiPanel3 != null) {
        this.resetCount();
        guiPanel3.clamp(Math.clamp(doubleValue4 != 0.0 ? doubleValue4 : doubleValue3, -1.0, 1.0));
      }
      return true;
    } else {
      return true;
    }
  }

  @Override
  public boolean keyPressed(KeyInput key) {
    if (this.overlayClosing) {
      return true;
    }
    if (ColorComponent.matchesStateForColorComponent()) {
      ColorComponent.canParent(key.key());
      return true;
    }
    if (this.friendsPanel.isEnabled()) {
      this.friendsPanel.getParent(key.key());
      return true;
    }
    if (this.cosmeticsPanel.isEnabled()) {
      if (this.cosmeticsPanel.matchesState(key.key())) {
        return true;
      }
      if (key.isEscape()) {
        this.cosmeticsPanel.resetSettingComponent();
      } else if (key.key() == WaterModule.getCode()) {
        this.close();
      }
      return true;
    } else {
      if (this.captureActive() && key.key() == WaterModule.getCode()) {
        this.close();
        return true;
      }
      if (this.captureActive() && key.isEscape()) {
        return true;
      }
      if (this.configPanel.isEnabled()) {
        this.configPanel.canString(key.key());
        return true;
      }
      int intValue = key.key();
      if (MultiSelectComponent.matchesCount(intValue)) {
        return true;
      }
      long handle = this.client.getWindow().getHandle();
      boolean entireStack = GLFW.glfwGetKey(handle, 341) == 1 || GLFW.glfwGetKey(handle, 345) == 1;
      if (this.enabled) {
        if (intValue == 256) {
          if (this.secondaryEnabled) {
            this.resetPrimaryGuiPanelForClickGuiScreen();
          } else {
            this.enabled = false;
          }
          return true;
        } else if (intValue == 257) {
          if (this.secondaryEnabled) {
            this.secondaryEnabled = false;
            this.enabled = false;
            this.primaryEnabled = false;
            this.resetPrimaryGuiPanel();
          }
          return true;
        } else {
          if (entireStack && intValue == 65) {
            this.primaryEnabled = true;
            return true;
          }
          if (entireStack && intValue == 86) {
            this.clipboard = this.client.keyboard.getClipboard().replaceAll("[\\p{Cntrl}]", "");
            if (this.clipboard.length() > 64) {
              this.clipboard = this.clipboard.substring(0, 64);
            }
            this.primaryEnabled = false;
            this.resetPrimaryGuiPanel();
            return true;
          } else if (!entireStack || intValue != 67 && intValue != 88) {
            if (intValue == 259 || intValue == 261) {
              this.clipboard =
                  this.primaryEnabled
                      ? ""
                      : (this.clipboard.isEmpty()
                          ? ""
                          : this.clipboard.substring(
                              0, this.clipboard.offsetByCodePoints(this.clipboard.length(), -1)));
              this.primaryEnabled = false;
              this.resetPrimaryGuiPanel();
            }
            return true;
          } else {
            this.client.keyboard.setClipboard(this.clipboard);
            if (intValue == 88) {
              this.clipboard = "";
              this.resetPrimaryGuiPanel();
            }
            return true;
          }
        }
      } else {
        for (GuiPanel guiPanel2 : this.guiPanels) {
          if (guiPanel2.isListening()) {
            guiPanel2.keyPressed(intValue);
            return true;
          }
        }
        if (entireStack && intValue == 70) {
          this.resetPrimaryGuiPanelForConfigPanel();
          return true;
        }
        if (!key.isEscape() && intValue != WaterModule.getCode()) {
          if (this.allowsGameInput()) {
            GameOptions options = this.client.options;
            if (options.inventoryKey.matchesKey(key)) {
              this.setPressed();
              this.resetCount();
              ClickGuiInput.setWorldOverlay(this);
              if (this.client.interactionManager.hasRidingInventory()) {
                this.client.player.openRidingInventory();
              } else {
                this.client.getTutorialManager().onInventoryOpened();
                this.client.setScreen(new InventoryScreen(this.client.player));
              }
              return true;
            }
            for (int index = 0; index < options.hotbarKeys.length; index++) {
              if (options.hotbarKeys[index].matchesKey(key)) {
                this.client.player.getInventory().setSelectedSlot(index);
                return true;
              }
            }
            if (options.togglePerspectiveKey.matchesKey(key)) {
              options.setPerspective(options.getPerspective().next());
              return true;
            }
            if (options.dropKey.matchesKey(key)) {
              this.client.player.dropSelectedItem(entireStack);
              return true;
            }
            if (options.swapHandsKey.matchesKey(key)) {
              this.client
                  .getNetworkHandler()
                  .sendPacket(
                      new PlayerActionC2SPacket(
                          Action.SWAP_ITEM_WITH_OFFHAND, BlockPos.ORIGIN, Direction.DOWN));
              return true;
            }
            if (options.attackKey.matchesKey(key) || options.useKey.matchesKey(key)) {
              Key key2 = InputUtil.fromKeyCode(key);
              KeyBinding.setKeyPressed(key2, true);
              KeyBinding.onKeyPressed(key2);
              return true;
            }
          }
          return super.keyPressed(key);
        } else {
          this.close();
          return true;
        }
      }
    }
  }

  @Override
  public boolean keyReleased(KeyInput key) {
    if (this.client != null
        && (this.client.options.attackKey.matchesKey(key)
            || this.client.options.useKey.matchesKey(key))) {
      KeyBinding.setKeyPressed(InputUtil.fromKeyCode(key), false);
    }
    return super.keyReleased(key);
  }

  @Override
  public boolean charTyped(CharInput input) {
    if (ColorComponent.matchesStateForColorComponent()) {
      ColorComponent.matchesCount(input.codepoint());
      return true;
    }
    if (this.friendsPanel.isEnabled()) {
      this.friendsPanel.isISOControl(input.codepoint());
      return true;
    }
    if (this.cosmeticsPanel.isEnabled()) {
      this.cosmeticsPanel.applyCosmeticsPanel(input.codepoint());
      return true;
    }
    if (!this.overlayClosing && !this.cosmeticsPanel.isEnabled()) {
      if (this.configPanel.isEnabled()) {
        this.configPanel.canUpdatePrimaryString(input.codepoint());
        return true;
      }
      if (this.enabled) {
        if (!Character.isISOControl(input.codepoint()) && this.clipboard.length() < 64) {
          if (this.primaryEnabled) {
            this.clipboard = "";
          }
          this.clipboard = this.clipboard + Character.toString(input.codepoint());
          this.primaryEnabled = false;
          this.resetPrimaryGuiPanel();
        }
        return true;
      } else {
        for (GuiPanel guiPanel2 : this.guiPanels) {
          if (guiPanel2.isListening()) {
            guiPanel2.charTyped(input.codepoint());
            return true;
          }
        }
        return super.charTyped(input);
      }
    } else {
      return true;
    }
  }

  public static void ensureInitialized() {}
}
