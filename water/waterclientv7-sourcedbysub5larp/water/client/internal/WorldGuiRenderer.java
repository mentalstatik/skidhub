package water.client.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class WorldGuiRenderer {
  private static final List<WorldGuiRenderer.WorldPanel> WORLD_PANELS = new ArrayList<>();
  private static final List<WorldGuiRenderer.PanelAnimation> PANEL_ANIMATIONS = new ArrayList<>();
  private static final Map<SharedGuiInput, Boolean> BOOLEAN_VALUES_BY_SHARED_GUI_INPUT =
      new WeakHashMap<>();
  private static boolean enabled;
  private static boolean primaryEnabled;
  private static WorldGuiRenderer.PanelTransform panelTransform;
  private static WorldGuiRenderer.PanelAnimation panelAnimation;
  private static WorldGuiRenderer.PanelAnimation primaryPanelAnimation;
  private static int commandSuggestionScroll;

  private WorldGuiRenderer() {}

  private static float[] computeAmountArray(List list, float floatValue, float floatValue2) {
    int size = list.size();
    float[] floatValues = new float[size * 2 + 1];
    if (size == 0) {
      return floatValues;
    }
    float floatValue3 = -1.0F;
    int intValue = 0;
    for (int index = 0; index < (1 << size - 1); index++) {
      float MAX_VALUE = Float.MAX_VALUE;
      float floatValue4 = 0.0F;
      int index2 = 0;
      float floatValue5 = 0.0F;
      float floatValue6 = 0.0F;
      int index3 = 0;
      for (int index4 = 0; index4 < size; index4++) {
        floatValue5 += ((float[]) list.get(index4))[2];
        floatValue6 = Math.max(floatValue6, ((float[]) list.get(index4))[3]);
        index3++;
        if (index4 == size - 1 || (index & 1 << index4) != 0) {
          float floatValue7 = floatValue - 8.0F * index3;
          MAX_VALUE =
              Math.min(
                  MAX_VALUE,
                  !(floatValue7 <= 0.0F) && !(floatValue5 <= 0.0F)
                      ? floatValue7 / floatValue5
                      : 0.0F);
          floatValue4 += floatValue6;
          index2++;
          floatValue5 = 0.0F;
          floatValue6 = 0.0F;
          index3 = 0;
        }
      }
      float floatValue8 = floatValue2 - 8.0F * index2;
      float floatValue9 =
          !(floatValue8 <= 0.0F) && !(floatValue4 <= 0.0F) ? floatValue8 / floatValue4 : 0.0F;
      float floatValue10 = Math.min(1.5F, Math.min(MAX_VALUE, floatValue9));
      if (floatValue10 > floatValue3 + 1.0E-4F) {
        floatValue3 = floatValue10;
        intValue = index;
      }
    }
    float floatValue11 = 0.0F;
    int intValue2 = 0;
    for (int index5 = 0; index5 < size; index5++) {
      if (index5 == size - 1 || (intValue & 1 << index5) != 0) {
        float floatValue12 = 0.0F;
        for (int index6 = intValue2; index6 <= index5; index6++) {
          floatValue12 = Math.max(floatValue12, ((float[]) list.get(index6))[3]);
        }
        float floatValue13 = 0.0F;
        for (int index7 = intValue2; index7 <= index5; index7++) {
          floatValues[index7 * 2] = floatValue13 + 4.0F;
          floatValues[index7 * 2 + 1] = floatValue11 + 4.0F;
          floatValue13 += ((float[]) list.get(index7))[2] * floatValue3 + 8.0F;
        }
        floatValue11 += floatValue12 * floatValue3 + 8.0F;
        intValue2 = index5 + 1;
      }
    }
    floatValues[size * 2] = floatValue3;
    return floatValues;
  }

  public static List<WorldGuiRenderer.WorldPanel> getWORLD_PANELS() {
    return WORLD_PANELS;
  }

  private static boolean matchesState(SharedGuiInput sharedGuiInput) {
    boolean flag;
    if (canString(sharedGuiInput)) {
      sharedGuiInput.primaryMatchesState();
      flag = true;
    } else {
      flag = false;
    }
    return flag;
  }

  public static void getColorAttachment(Framebuffer framebuffer) {
    WorldGuiRenderer.PanelAnimation panelAnimation2;
    if (commandSuggestionScroll < PANEL_ANIMATIONS.size()) {
      var list = PANEL_ANIMATIONS;
      int intValue = commandSuggestionScroll;
      commandSuggestionScroll = (commandSuggestionScroll + 1);
      panelAnimation2 = list.get(intValue);
    } else {
      panelAnimation2 = null;
    }
    primaryPanelAnimation = panelAnimation2;
    if (primaryPanelAnimation != null && primaryPanelAnimation.enabled) {
      GuiMotionBlur.getColorAttachment(framebuffer, primaryPanelAnimation.amount);
    }
  }

  public static void getColorAttachmentView(Framebuffer framebuffer) {
    WorldGuiRenderer.PanelAnimation panelAnimation2 = primaryPanelAnimation;
    Object value = null;
    primaryPanelAnimation = (WorldGuiRenderer.PanelAnimation) value;
    if (panelAnimation2 != null && panelAnimation2.enabled && framebuffer != null) {
      float secondaryIntensity2 = panelAnimation2.secondaryIntensity;
      float primaryIntensity2 = panelAnimation2.primaryIntensity;
      float secondaryAmount2 = panelAnimation2.secondaryAmount;
      float primaryAmount2 = panelAnimation2.primaryAmount;
      float intensityAmount2 = panelAnimation2.intensityAmount;
      float intensity2 = panelAnimation2.intensity;
      int primaryCount2 = panelAnimation2.primaryCount;
      float secondaryAmount3 = panelAnimation2.secondaryAmount;
      float primaryAmount3 = panelAnimation2.primaryAmount;
      float intensityAmount3 = panelAnimation2.intensityAmount;
      float intensity3 = panelAnimation2.intensity;
      float amount2 = panelAnimation2.amount;
      GuiMotionBlur.getColorAttachmentView(
          framebuffer,
          amount2,
          intensity3,
          intensityAmount3,
          primaryAmount3,
          secondaryAmount3,
          primaryCount2,
          intensity2,
          intensityAmount2,
          primaryAmount2,
          secondaryAmount2,
          primaryIntensity2,
          secondaryIntensity2);
    }
  }

  public static boolean isEnabled() {
    return enabled;
  }

  public static void getMatrices(DrawContext drawContext) {
    boolean flag;
    enabled = false;
    primaryEnabled = false;
    WORLD_PANELS.clear();
    PANEL_ANIMATIONS.clear();
    Object value = null;
    panelTransform = (WorldGuiRenderer.PanelTransform) value;
    Object value2 = null;
    panelAnimation = (WorldGuiRenderer.PanelAnimation) value2;
    Object value3 = null;
    primaryPanelAnimation = (WorldGuiRenderer.PanelAnimation) value3;
    commandSuggestionScroll = 0;
    MinecraftClient instance = MinecraftClient.getInstance();
    if (drawContext != null
        && instance != null
        && instance.world != null
        && instance.player != null) {
      if (WorldProjection.isEnabled() && SharedGuiCompositor.matchesState()) {
        var list = SharedGuiManager.renderablePanels();
        if (!list.isEmpty()) {
          float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
          float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
          if (!(windowAndFramebufferWidth <= 32.0F) && !(windowAndFramebufferHeight <= 32.0F)) {
            int size = list.size();
            int index = 0;
            for (SharedGuiInput sharedGuiInput :
                (java.lang.Iterable<SharedGuiInput>) (java.lang.Iterable<?>) list) {
              if (matchesState(sharedGuiInput)) {
                index++;
              }
            }
            ArrayList arrayList = new ArrayList();
            int[] intValues = new int[size];
            int[] intValues2 = new int[size];
            for (int index2 = 0; index2 < size; index2++) {
              SharedGuiInput sharedGuiInput2 = list.get(index2);
              intValues[index2] = arrayList.size();
              float[] floatValues = getAmount(sharedGuiInput2);
              arrayList.add(floatValues);
              intValues2[index2] = -1;
            }
            List list2 = arrayList;
            float[] floatValues2 =
                computeAmountArray(list2, windowAndFramebufferWidth, windowAndFramebufferHeight);
            float x2 = floatValues2[arrayList.size() * 2];
            if (!(x2 <= 0.05F)) {
              enabled = true;
              primaryEnabled = true;
              Render2D.getBatchedBlurRenderer(drawContext);
              SharedGuiCompositor.createNewRootLayerAndWaterclient_getGuiRenderState(drawContext);
              long longValue = System.currentTimeMillis();
              BatchedBlurRenderer.resetEnabledForBatchedBlurRenderer();
              try {
                for (int index3 = 0; index3 < size; index3++) {
                  SharedGuiInput panel2;
                  float[] floatValues3;
                  float x3;
                  float y2;
                  ThemePaletteState themePaletteState;
                  boolean flag2;
                  label202:
                  {
                    panel2 = list.get(index3);
                    int intValue = intValues[index3];
                    floatValues3 = (float[]) arrayList.get(intValue);
                    x3 = floatValues2[intValue * 2];
                    y2 = floatValues2[intValue * 2 + 1];
                    themePaletteState = panel2.getThemePaletteState();
                    themePaletteState.update(longValue);
                    int[] intValues3 = themePaletteState.palette6();
                    float intensity2 = themePaletteState.phase();
                    float intensity3 = themePaletteState.styleId();
                    themePaletteState.closed();
                    ClientPaletteBuffer.getAmount(
                        (intValue + 1),
                        intValues3,
                        intensity2,
                        intensity3,
                        0.0F,
                        0.0F,
                        themePaletteState.styleId());
                    flag2 = intValues2[index3] >= 0;
                    if (!flag2) {
                      SharedGuiInput sharedGuiInput3 = panel2;
                      if (matchesState(sharedGuiInput3)) {
                        SharedGuiInput sharedGuiInput4 = panel2;
                        if (matchesSharedGuiInput(sharedGuiInput4)) {
                          flag = true;
                          break label202;
                        }
                      }
                    }
                    flag = false;
                  }
                  boolean flag3 = flag;
                  float floatValue = floatValues3[2];
                  float floatValue2 = floatValues3[3];
                  drawContext.getMatrices().pushMatrix();
                  drawContext.getMatrices().translate(x3, y2);
                  drawContext.getMatrices().scale(x2, x2);
                  Render2D.getMatrices(drawContext, 0.0F, 0.0F, floatValue, floatValue2);
                  drawContext.getMatrices().translate(-floatValues3[0], -floatValues3[1]);
                  float floatValue3 = floatValues3[0];
                  float floatValue4 = floatValues3[1];
                  updatePanelTransform(x3, y2, x2, floatValue3, floatValue4);
                  try {
                    if (flag2) {
                      SharedGuiRenderer.has();
                    } else if (flag3) {
                      SharedGuiRenderer.has();
                    } else {
                      SharedGuiRenderer.has();
                    }
                  } finally {
                    resetPanelTransform();
                  }
                  Render2D.disableScissor(drawContext);
                  drawContext.getMatrices().popMatrix();
                  SharedGuiManager.getPlayers(
                      panel2.getSharedPlayerGuiState(),
                      panel2.getAmountForSharedGuiInput(),
                      panel2.getAmount());
                  panel2.initializeForSharedGuiInput();
                  canAmount(panel2);
                  float pivotX2 = 580.0F - floatValues3[0];
                  float pivotY2 = 300.0F - floatValues3[1];
                  float u2 = x3 * 2.0F;
                  float v2 = y2 * 2.0F;
                  Matrix4f matrix2 = getTranslate(panel2, pivotX2, pivotY2, 0.0F);
                  if (matrix2 != null) {
                    floatValues3[0] = -floatValues3[1];
                    WORLD_PANELS.add(
                        new WorldGuiRenderer.WorldPanel(
                            matrix2,
                            floatValue,
                            floatValue2,
                            u2,
                            v2,
                            (floatValue * x2 * 2.0F),
                            (floatValue2 * x2 * 2.0F),
                            matchesStateWithSharedGuiInput(panel2),
                            panel2,
                            pivotX2,
                            pivotY2,
                            0.0F,
                            null,
                            1.0F));
                  }
                  if (flag2) {
                    int intValue2 = intValues2[index3];
                    float[] floatValues4 = (float[]) arrayList.get(intValue2);
                    float x4 = floatValues2[intValue2 * 2];
                    float y3 = floatValues2[intValue2 * 2 + 1];
                    float floatValue9 = floatValues4[2];
                    float floatValue10 = floatValues4[3];
                    int[] intValues4 = themePaletteState.palette6();
                    themePaletteState.phase();
                    floatValue3 = themePaletteState.styleId();
                    themePaletteState.closed();
                    float intensity4 = themePaletteState.styleId();
                    ClientPaletteBuffer.getAmount(
                        (intValue2 + 1), intValues4, floatValue3, intensity4);
                    drawContext.getMatrices().pushMatrix();
                    drawContext.getMatrices().translate(x4, y3);
                    drawContext.getMatrices().scale(x2, x2);
                    Render2D.getMatrices(drawContext, 0.0F, 0.0F, floatValue9, floatValue10);
                    drawContext.getMatrices().translate(-floatValues4[0], -floatValues4[1]);
                    SharedGuiRenderer.getAmount(drawContext, panel2, intValue2 + 1, 2);
                    Render2D.disableScissor(drawContext);
                    drawContext.getMatrices().popMatrix();
                    float pivotX3 = 295.0F - floatValues4[0];
                    float pivotY3 = 236.0F - floatValues4[1];
                    Matrix4f matrix3 = getTranslate(panel2, pivotX3, pivotY3, -0.02F);
                    if (matrix3 != null) {
                      float floatValue11 = x2 * 2.0F;
                      float floatValue12 = x2 * 2.0F;
                      WorldGuiRenderer.BlitRegion blit2 =
                          new WorldGuiRenderer.BlitRegion(
                              u2 + (floatValues4[0] - floatValues3[0]) * floatValue11,
                              v2 + (floatValues4[1] - floatValues3[1]) * floatValue12,
                              floatValue9 * floatValue11,
                              floatValue10 * floatValue12,
                              u2,
                              v2,
                              (floatValue * x2 * 2.0F),
                              (floatValue2 * x2 * 2.0F));
                      WORLD_PANELS.add(
                          new WorldGuiRenderer.WorldPanel(
                              matrix3,
                              floatValue9,
                              floatValue10,
                              x4 * 2.0F,
                              y3 * 2.0F,
                              floatValue9 * floatValue11,
                              floatValue10 * floatValue12,
                              null,
                              panel2,
                              pivotX3,
                              pivotY3,
                              -0.02F,
                              blit2,
                              1.0F));
                    }
                  }
                }
              } finally {
                BatchedBlurRenderer.resetEnabled();
              }
              Render2D.flush();
              SharedGuiCompositor.createNewRootLayerAndAddSimpleElement(drawContext);
            }
          }
        }
      }
    }
  }

  private static float[] computeHashCode(SharedGuiInput sharedGuiInput) {
    float[] hashCode = SharedGuiRenderer.computeHashCode(sharedGuiInput);
    return hashCode != null
            && !(hashCode[2] <= 1.0F)
            && !(hashCode[3] <= 1.0F)
            && !(hashCode[2] > 2360.0F)
            && !(hashCode[3] > 1888.0F)
        ? hashCode
        : null;
  }

  private static float[] getAmount(SharedGuiInput sharedGuiInput) {
    float floatValue = 0.0F;
    float floatValue2 = 0.0F;
    float floatValue3 = 1160.0F;
    float floatValue4 = 600.0F;
    if (canString(sharedGuiInput)) {
      float[] floatValues = computeHashCode(sharedGuiInput);
      if (floatValues != null) {
        floatValue = Math.min(0.0F, floatValues[0]);
        floatValue2 = Math.min(0.0F, floatValues[1]);
        floatValue3 = Math.max(1160.0F, floatValues[0] + floatValues[2]);
        floatValue4 = Math.max(600.0F, floatValues[1] + floatValues[3]);
      } else {
        float floatValue5 = 80.0F + sharedGuiInput.getAmountForSharedPlayerGuiState();
        float floatValue6 = 80.0F + sharedGuiInput.getAmountAndPopupY();
        floatValue = Math.min(0.0F, floatValue5 - 100.0F - 8.0F);
        floatValue2 = Math.min(0.0F, floatValue6 - 100.0F - 8.0F);
        floatValue3 = Math.max(1160.0F, floatValue5 + 180.0F + 100.0F + 8.0F);
        floatValue4 = Math.max(600.0F, floatValue6 + 290.0F + 100.0F + 8.0F);
      }
    }
    return new float[] {
      floatValue, floatValue2, floatValue3 - floatValue, floatValue4 - floatValue2
    };
  }

  static boolean canScaleX(DrawContext drawContext, float floatValue, float floatValue2) {
    WorldGuiRenderer.PanelTransform panelTransform2 = panelTransform;
    if (drawContext != null
        && panelTransform2 != null
        && panelAnimation == null
        && true
        && !(floatValue2 <= 0.5F)) {
      WorldGuiRenderer.PanelAnimation panelAnimation2 =
          new WorldGuiRenderer.PanelAnimation(
              panelTransform2.offsetX() + 197.0F * panelTransform2.scaleX(),
              panelTransform2.offsetY() + floatValue * panelTransform2.scaleY(),
              308.0F * panelTransform2.scaleX(),
              floatValue2 * panelTransform2.scaleY(),
              panelTransform2.radiusScale());
      PANEL_ANIMATIONS.add(panelAnimation2);
      panelAnimation = panelAnimation2;
      SharedGuiCompositor.createNewRootLayerForSharedGuiCompositor(drawContext);
      return true;
    } else {
      return false;
    }
  }

  private static Vec3d computeVec3D(Vec3d vec3d, float pitch, float yaw, float value) {
    return vec3d != null && value != 0.0F
        ? vec3d.add(Vec3d.fromPolar(pitch, yaw).multiply(value))
        : vec3d;
  }

  public static boolean isPrimaryEnabled() {
    return primaryEnabled;
  }

  static boolean canScaleX() {
    WorldGuiRenderer.PanelTransform panelTransform2 = panelTransform;
    WorldGuiRenderer.PanelAnimation panelAnimation2 = panelAnimation;
    if (panelTransform2 != null && panelAnimation2 != null) {
      panelTransform2.offsetX();
      panelTransform2.scaleX();
      panelTransform2.offsetY();
      panelTransform2.scaleY();
      panelTransform2.scaleX();
      panelTransform2.scaleY();
      return panelAnimation2.matchesState();
    } else {
      return false;
    }
  }

  static void resetEnabled(DrawContext drawContext) {
    WorldGuiRenderer.PanelAnimation panelAnimation2 = panelAnimation;
    if (panelAnimation2 != null) {
      Object value = null;
      panelAnimation = (WorldGuiRenderer.PanelAnimation) value;
      panelAnimation2.resetEnabled();
      SharedGuiCompositor.primaryCreateNewRootLayer(drawContext);
    }
  }

  private static WorldGuiRenderer.ShatterState matchesStateWithSharedGuiInput(
      SharedGuiInput sharedGuiInput) {
    sharedGuiInput.primaryMatchesState();
    return null;
  }

  public static List<WorldGuiRenderer.WorldPanel> getClear() {
    var arrayList = new ArrayList<>(WORLD_PANELS);
    WORLD_PANELS.clear();
    enabled = false;
    List list = arrayList;
    sortFarthestFirst(list);
    return arrayList;
  }

  private static Vec3d getVec3D(WorldGuiRenderer.WorldPanel worldPanel) {
    SharedGuiInput sharedGuiInput = worldPanel.panel();
    return sharedGuiInput == null ? null : sharedGuiInput.getVec3D();
  }

  private static boolean canAmount(SharedGuiInput val$block) {
    boolean flag = matchesSharedGuiInput(val$block);
    MinecraftClient instance = MinecraftClient.getInstance();
    Vec3d vec = val$block == null ? null : val$block.getVec3D();
    if (instance != null && instance.player != null && vec != null) {
      Vec3d vec3d = instance.player.getEyePos().subtract(vec);
      double length = vec3d.length();
      if (length < 1.0E-4) {
        return flag;
      }
      Vec3d vec2 = Vec3d.fromPolar(val$block.getAmountAndPitch(), val$block.getAmountAndYaw());
      double doubleValue = vec3d.dotProduct(vec2) / length;
      BOOLEAN_VALUES_BY_SHARED_GUI_INPUT.put(
          val$block, (flag ? doubleValue > -0.05F : doubleValue > 0.05F));
      return (flag ? doubleValue > -0.05F : doubleValue > 0.05F);
    } else {
      return flag;
    }
  }

  private static void sortFarthestFirst(List list) {
    if (list.size() >= 2) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance != null && instance.player != null) {
        Vec3d eyePos = instance.player.getEyePos();
        list.sort(
            (value, value2) -> {
              if (((water.client.internal.WorldGuiRenderer.WorldPanel) value).panel()
                  == ((water.client.internal.WorldGuiRenderer.WorldPanel) value2).panel()) {
                SharedGuiInput sharedGuiInput =
                    ((water.client.internal.WorldGuiRenderer.WorldPanel) value).panel();
                if (!matchesSharedGuiInput(sharedGuiInput)) {
                  int intValue =
                      ((water.client.internal.WorldGuiRenderer.WorldPanel) value).blit() != null
                          ? 1
                          : 0;
                  int intValue2 =
                      ((water.client.internal.WorldGuiRenderer.WorldPanel) value2).blit() != null
                          ? 1
                          : 0;
                  if (intValue != intValue2) {
                    return Integer.compare(intValue, intValue2);
                  }
                }
                WorldGuiRenderer.WorldPanel worldPanel =
                    (water.client.internal.WorldGuiRenderer.WorldPanel) value;
                Vec3d vec3d = getVec3DWithWorldPanel(worldPanel);
                WorldGuiRenderer.WorldPanel worldPanel2 =
                    (water.client.internal.WorldGuiRenderer.WorldPanel) value2;
                Vec3d vec3d2 = getVec3DWithWorldPanel(worldPanel2);
                return vec3d != null && vec3d2 != null
                    ? Double.compare(
                        vec3d2.squaredDistanceTo(eyePos), vec3d.squaredDistanceTo(eyePos))
                    : 0;
              } else {
                WorldGuiRenderer.WorldPanel worldPanel3 =
                    (water.client.internal.WorldGuiRenderer.WorldPanel) value;
                Vec3d vec3d3 = getVec3D(worldPanel3);
                WorldGuiRenderer.WorldPanel worldPanel4 =
                    (water.client.internal.WorldGuiRenderer.WorldPanel) value2;
                Vec3d vec3d4 = getVec3D(worldPanel4);
                return vec3d3 != null && vec3d4 != null
                    ? Double.compare(
                        vec3d4.squaredDistanceTo(eyePos), vec3d3.squaredDistanceTo(eyePos))
                    : 0;
              }
            });
      }
    }
  }

  public static void resetCommandSuggestionScroll() {
    commandSuggestionScroll = 0;
    Object value = null;
    primaryPanelAnimation = (WorldGuiRenderer.PanelAnimation) value;
  }

  private static void updatePanelTransform(
      float floatValue,
      float floatValue2,
      float radiusScale2,
      float floatValue3,
      float floatValue4) {
    panelTransform =
        new WorldGuiRenderer.PanelTransform(
            (floatValue - floatValue3 * radiusScale2) * 2.0F,
            (floatValue2 - floatValue4 * radiusScale2) * 2.0F,
            radiusScale2 * 2.0F,
            radiusScale2 * 2.0F,
            radiusScale2);
  }

  private static void resetPanelTransform() {
    Object value = null;
    panelTransform = (WorldGuiRenderer.PanelTransform) value;
    Object value2 = null;
    panelAnimation = (WorldGuiRenderer.PanelAnimation) value2;
  }

  private static Vec3d getVec3DWithWorldPanel(WorldGuiRenderer.WorldPanel worldPanel) {
    SharedGuiInput sharedGuiInput = worldPanel.panel();
    if (sharedGuiInput != null && sharedGuiInput.getVec3D() != null) {
      Vec3d vec3D = sharedGuiInput.getVec3D();
      float amountAndPitch = sharedGuiInput.getAmountAndPitch();
      float amountAndYaw = sharedGuiInput.getAmountAndYaw();
      float floatValue = worldPanel.forwardOffset();
      return computeVec3D(vec3D, amountAndPitch, amountAndYaw, floatValue);
    } else {
      return null;
    }
  }

  public static Matrix4f getAmount(WorldGuiRenderer.WorldPanel worldPanel) {
    if (worldPanel != null && worldPanel.panel() != null) {
      SharedGuiInput sharedGuiInput = worldPanel.panel();
      SharedPlayerGuiState sharedPlayerGuiState = sharedGuiInput.getSharedPlayerGuiState();
      if (sharedPlayerGuiState != null && WorldProjection.isEnabled()) {
        sharedGuiInput.matchesState();
        Vec3d players =
            SharedGuiManager.getPlayers(
                sharedPlayerGuiState,
                sharedGuiInput.getAmountForSharedGuiInput(),
                sharedGuiInput.getAmount());
        if (players == null) {
          return worldPanel.matrix();
        }
        float amountAndPitch = sharedGuiInput.getAmountAndPitch();
        float amountAndYaw = sharedGuiInput.getAmountAndYaw();
        float floatValue = worldPanel.forwardOffset();
        Vec3d vec3d = players;
        vec3d = computeVec3D(players, amountAndPitch, amountAndYaw, floatValue);
        amountAndPitch = sharedGuiInput.getAmountAndYaw();
        amountAndYaw = sharedGuiInput.getAmountAndPitch();
        sharedGuiInput.primaryGetAmount();
        float floatValue2 = worldPanel.pivotY();
        float floatValue3 = worldPanel.pivotX();
        Matrix4f translate =
            WorldProjection.getTranslate(
                vec3d, amountAndPitch, amountAndYaw, 0.003139535F, floatValue3, floatValue2);
        return translate != null ? translate : worldPanel.matrix();
      } else {
        return worldPanel.matrix();
      }
    } else {
      return worldPanel == null ? null : worldPanel.matrix();
    }
  }

  private static boolean matchesSharedGuiInput(SharedGuiInput sharedGuiInput) {
    return sharedGuiInput != null
        && Boolean.TRUE.equals(BOOLEAN_VALUES_BY_SHARED_GUI_INPUT.get(sharedGuiInput));
  }

  private static Matrix4f getTranslate(
      SharedGuiInput sharedGuiInput, float floatValue, float floatValue2, float floatValue3) {
    Vec3d vec3D = sharedGuiInput.getVec3D();
    float amountAndPitch = sharedGuiInput.getAmountAndPitch();
    float amountAndYaw = sharedGuiInput.getAmountAndYaw();
    vec3D = computeVec3D(vec3D, amountAndPitch, amountAndYaw, floatValue3);
    amountAndPitch = sharedGuiInput.getAmountAndYaw();
    amountAndYaw = sharedGuiInput.getAmountAndPitch();
    sharedGuiInput.primaryGetAmount();
    return WorldProjection.getTranslate(
        vec3D, amountAndPitch, amountAndYaw, 0.0022F, floatValue, floatValue2);
  }

  static boolean canString(SharedGuiInput sharedGuiInput) {
    String string = sharedGuiInput.getString();
    return string != null && !string.isBlank() && sharedGuiInput.getAmountAndPopupModule() > 0.01F;
  }

  public static void ensureInitialized() {}

  public record BlitRegion(
      float srcX,
      float srcY,
      float srcW,
      float srcH,
      float clipX,
      float clipY,
      float clipW,
      float clipH) {
    public float u() {
      return this.srcX;
    }

    public float v() {
      return this.srcY;
    }

    public float uWidth() {
      return this.srcW;
    }

    public float vHeight() {
      return this.srcH;
    }

    public float bgU() {
      return this.clipX;
    }

    public float bgV() {
      return this.clipY;
    }

    public float bgUWidth() {
      return this.clipW;
    }

    public float bgVHeight() {
      return this.clipH;
    }

    public float srcX() {
      return this.srcX;
    }

    public float srcY() {
      return this.srcY;
    }

    public float srcW() {
      return this.srcW;
    }

    public float srcH() {
      return this.srcH;
    }

    public float clipX() {
      return this.clipX;
    }

    public float clipY() {
      return this.clipY;
    }

    public float clipW() {
      return this.clipW;
    }

    public float clipH() {
      return this.clipH;
    }
  }

  public static final class PanelAnimation {
    public boolean enabled;
    public float amount;
    public float intensity;
    public float intensityAmount;
    public float primaryAmount;
    public float secondaryAmount;
    public float primaryIntensity;
    public float secondaryIntensity;
    public int count;
    public int primaryCount;

    public PanelAnimation(
        float intensity2,
        float intensity3,
        float primaryAmount2,
        float secondaryAmount2,
        float amount2) {
      this.intensity = intensity2;
      this.intensityAmount = intensity3;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.primaryIntensity = intensity2;
      this.secondaryIntensity = intensity3;
      this.amount = amount2;
      this.enabled = true;
    }

    public boolean matchesState() {
      this.count++;
      return true;
    }

    public void resetEnabled() {
      this.enabled = true;
    }
  }

  public record PanelTransform(
      float offsetX, float offsetY, float scaleX, float scaleY, float radiusScale) {
    public float offsetX() {
      return this.offsetX;
    }

    public float offsetY() {
      return this.offsetY;
    }

    public float scaleX() {
      return this.scaleX;
    }

    public float scaleY() {
      return this.scaleY;
    }

    public float radiusScale() {
      return this.radiusScale;
    }
  }

  public record ShatterState(
      Object state, float progress, float alpha, float x, float y, float width, float height) {
    public Object state() {
      return this.state;
    }

    public float progress() {
      return this.progress;
    }

    public float alpha() {
      return this.alpha;
    }

    public float x() {
      return this.x;
    }

    public float y() {
      return this.y;
    }

    public float width() {
      return this.width;
    }

    public float height() {
      return this.height;
    }
  }

  public record WorldPanel(
      Matrix4f matrix,
      float width,
      float height,
      float u,
      float v,
      float uWidth,
      float vHeight,
      WorldGuiRenderer.ShatterState shatter,
      SharedGuiInput panel,
      float pivotX,
      float pivotY,
      float forwardOffset,
      WorldGuiRenderer.BlitRegion blit,
      float alpha) {
    public float opacity() {
      return this.alpha;
    }

    public Matrix4f matrix() {
      return this.matrix;
    }

    public float width() {
      return this.width;
    }

    public float height() {
      return this.height;
    }

    public float u() {
      return this.u;
    }

    public float v() {
      return this.v;
    }

    public float uWidth() {
      return this.uWidth;
    }

    public float vHeight() {
      return this.vHeight;
    }

    public WorldGuiRenderer.ShatterState shatter() {
      return this.shatter;
    }

    public SharedGuiInput panel() {
      return this.panel;
    }

    public float pivotX() {
      return this.pivotX;
    }

    public float pivotY() {
      return this.pivotY;
    }

    public float forwardOffset() {
      return this.forwardOffset;
    }

    public WorldGuiRenderer.BlitRegion blit() {
      return this.blit;
    }

    public float alpha() {
      return this.alpha;
    }
  }
}
