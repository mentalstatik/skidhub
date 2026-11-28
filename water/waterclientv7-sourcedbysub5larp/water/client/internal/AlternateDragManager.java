package water.client.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.util.Window;
import org.lwjgl.glfw.GLFW;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class AlternateDragManager {
  private static final AlternateDragManager INSTANCE = new AlternateDragManager();
  private static final SpringConfig SPRING_CONFIG = SpringConfig.computeSpringConfig(2.5F, 0.9F);
  private static final SpringConfig SPRING_CONFIGSpringConfig =
      SpringConfig.computeSpringConfig(2.6F, 0.85F);
  private final Map<String, AlternateDragManager.SnapAnimation> snapAnimationsByString =
      new HashMap<>();
  private final Map<String, AlternateDragManager.Position> positionsByString =
      new ConcurrentHashMap<>();
  private final Map<String, Float> floatValuesByString = new ConcurrentHashMap<>();
  private final Map<String, AlternateDragManager.Bounds> boundssByString =
      new ConcurrentHashMap<>();
  private Renderer2D renderer2D;
  private boolean enabled;
  private float amount;
  private float primaryAmount;
  private boolean primaryEnabled;
  private boolean secondaryEnabled;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private boolean quinaryEnabled;
  private boolean senaryEnabled;
  private int count;
  private int primaryCount;
  private String msdfFont;

  private AlternateDragManager() {}

  public static AlternateDragManager getINSTANCE() {
    return INSTANCE;
  }

  public boolean isQuinaryEnabled() {
    return this.quinaryEnabled;
  }

  public boolean isSenaryEnabled() {
    return this.senaryEnabled;
  }

  public void isFinite(
      MinecraftClient minecraftClient, Renderer2D renderer2D2, int intValue, int intValue2) {
    this.renderer2D = Objects.requireNonNull(renderer2D2, "renderer");
    this.count = Math.max(0, intValue);
    this.primaryCount = Math.max(0, intValue2);
    this.enabled = true;
    this.primaryEnabled = false;
    boolean quaternaryEnabled2 = this.quaternaryEnabled;
    this.secondaryEnabled = false;
    this.tertiaryEnabled = false;
    this.quinaryEnabled = false;
    this.senaryEnabled = false;
    this.amount = 0.0F;
    this.primaryAmount = 0.0F;
    if (minecraftClient != null) {
      this.quinaryEnabled = (minecraftClient.currentScreen != null);
      Window window = minecraftClient.getWindow();
      if (window != null) {
        long handle = window.getHandle();
        if (handle != 0L) {
          double[] xpos = new double[1];
          double[] ypos = new double[1];
          GLFW.glfwGetCursorPos(handle, xpos, ypos);
          double doubleValue = xpos[0];
          double doubleValue2 = ypos[0];
          if (Double.isFinite(doubleValue) && Double.isFinite(doubleValue2)) {
            float floatValue = (float) doubleValue;
            float floatValue2 = (float) doubleValue2;
            if (Float.isFinite(floatValue) && Float.isFinite(floatValue2)) {
              float floatValue3 = Math.max(1.0F, window.getWidth());
              float floatValue4 = Math.max(1.0F, window.getHeight());
              this.amount = (floatValue * this.count / floatValue3);
              this.primaryAmount = (floatValue2 * this.primaryCount / floatValue4);
              this.primaryEnabled = true;
            }
          }
          if (this.primaryEnabled) {
            if (this.quinaryEnabled) {
              this.secondaryEnabled = (GLFW.glfwGetMouseButton(handle, 0) == 1);
              this.senaryEnabled =
                  (GLFW.glfwGetKey(handle, 341) == 1 || GLFW.glfwGetKey(handle, 345) == 1);
            }
          }
        }
      }
    }
    this.tertiaryEnabled = (this.secondaryEnabled && !quaternaryEnabled2);
    this.quaternaryEnabled = this.secondaryEnabled;
    if (this.secondaryEnabled) {
      if (this.quinaryEnabled) {
        return;
      }
    }
    Object value2 = null;
    this.msdfFont = (String) value2;
  }

  public void resetEnabled() {
    this.enabled = false;
    Object value2 = null;
    this.renderer2D = (Renderer2D) value2;
    this.primaryEnabled = false;
    this.secondaryEnabled = false;
    this.quinaryEnabled = false;
    this.senaryEnabled = false;
    this.count = 0;
    this.primaryCount = 0;
  }

  public AlternateDragManager.DragState beginDrag(
      String elementCodec2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    boolean flag;
    boolean flag2;
    boolean flag3;
    boolean flag4;
    this.applyAlternateDragManagerForAlternateDragManager();
    Objects.requireNonNull(elementCodec2, "id");
    if (Float.isFinite(floatValue)
        && Float.isFinite(floatValue2)
        && Float.isFinite(floatValue3)
        && Float.isFinite(floatValue4)
        && !(floatValue3 <= 0.0F)
        && !(floatValue4 <= 0.0F)) {
      if (this.count > 0) {
        if (this.primaryCount > 0) {
          String val$block = computeString(elementCodec2);
          AlternateDragManager.SnapAnimation ifAbsent =
              this.snapAnimationsByString.computeIfAbsent(
                  elementCodec2, text -> new AlternateDragManager.SnapAnimation());
          float floatValue5;
          if (val$block == null) {
            floatValue5 = 1.0F;
          } else {
            floatValue5 = this.floatValuesByString.getOrDefault(val$block, 1.0F);
          }
          float floatValue6 = floatValue5;
          floatValue6 = computeAmount(floatValue5, 0.35F, 3.0F);
          ifAbsent.primarySpringAnimation.removeForAnimationSystem(floatValue6);
          float amount2 = ifAbsent.primarySpringAnimation.computeAmount();
          float floatValue8 = computeAmount(amount2, 0.35F, 3.0F);
          float floatValue9 = floatValue3 * floatValue8;
          float floatValue10 = floatValue4 * floatValue8;
          AlternateDragManager.Position position;
          if (val$block == null) {
            position = null;
          } else {
            position = this.positionsByString.get(val$block);
          }
          AlternateDragManager.Position position2;
          boolean flag5;
          label114:
          {
            position2 = position;
            flag5 = ifAbsent.enabled;
            if (this.primaryEnabled) {
              if (this.quinaryEnabled) {
                flag = true;
                break label114;
              }
            }
            flag = false;
          }
          boolean flag6 = flag;
          AlternateDragManager.Position position4 = position2;
          float amount3 = this.getAmount(position2, floatValue, floatValue9);
          position4 = position2;
          float primaryAmount2 = this.getPrimaryAmount(position2, floatValue2, floatValue10);
          if (!ifAbsent.enabled) {
            ifAbsent.secondaryAmount = amount3;
            ifAbsent.tertiaryAmount = primaryAmount2;
          }
          label108:
          {
            if (this.secondaryEnabled && flag6) {
              if (!this.senaryEnabled) {
                if (!ifAbsent.enabled) {
                  label101:
                  {
                    if (this.tertiaryEnabled) {
                      if (this.msdfFont == null) {
                        flag2 = true;
                        break label101;
                      }
                    }
                    flag2 = false;
                  }
                  boolean flag7 = flag2;
                  if (flag7) {
                    float primaryAmount3 = this.primaryAmount;
                    float amount4 = this.amount;
                    boolean flag8 =
                        matchesAmount(
                            amount4,
                            primaryAmount3,
                            amount3,
                            primaryAmount2,
                            floatValue9,
                            floatValue10);
                    if (flag8) {
                      ifAbsent.enabled = true;
                      float amount5 = this.amount - amount3;
                      ifAbsent.amount = amount5;
                      float primaryAmount4 = this.primaryAmount - primaryAmount2;
                      ifAbsent.primaryAmount = primaryAmount4;
                      this.msdfFont = elementCodec2;
                    }
                  }
                }
                break label108;
              }
            }
            ifAbsent.enabled = false;
            if (elementCodec2.equals(this.msdfFont)) {
              Object value2 = null;
              this.msdfFont = (String) value2;
            }
          }
          float floatValue11;
          float floatValue12;
          label96:
          {
            floatValue11 = Math.max(0.0F, this.count - floatValue9);
            floatValue12 = Math.max(0.0F, this.primaryCount - floatValue10);
            if (ifAbsent.enabled) {
              if (this.secondaryEnabled && flag6) {
                if (!this.senaryEnabled) {
                  if (elementCodec2.equals(this.msdfFont)) {
                    flag3 = true;
                    break label96;
                  }
                }
              }
            }
            flag3 = false;
          }
          boolean flag9 = flag3;
          float floatValue13;
          float floatValue14;
          if (flag9) {
            float floatValue15 = this.amount - ifAbsent.amount;
            float floatValue16 = this.primaryAmount - ifAbsent.primaryAmount;
            floatValue13 = computeAmount(floatValue15, 0.0F, floatValue11);
            floatValue14 = computeAmount(floatValue16, 0.0F, floatValue12);
            ifAbsent.secondaryAmount = floatValue13;
            ifAbsent.tertiaryAmount = floatValue14;
          } else {
            float secondaryAmount3 = ifAbsent.secondaryAmount;
            float tertiaryAmount3 = ifAbsent.tertiaryAmount;
            floatValue13 = computeAmount(secondaryAmount3, 0.0F, floatValue11);
            floatValue14 = computeAmount(tertiaryAmount3, 0.0F, floatValue12);
            ifAbsent.secondaryAmount = floatValue13;
            ifAbsent.tertiaryAmount = floatValue14;
            ifAbsent.enabled = false;
          }
          if (flag5 && !flag9) {
            this.isFinite(val$block, floatValue13, floatValue14);
          }
          if (val$block != null) {
            this.boundssByString.put(
                val$block,
                new AlternateDragManager.Bounds(
                    floatValue13, floatValue14, floatValue9, floatValue10));
          }
          label84:
          {
            if (flag6) {
              float floatValue23 = floatValue14;
              float floatValue24 = floatValue13;
              float primaryAmount5 = this.primaryAmount;
              float amount6 = this.amount;
              if (matchesAmount(
                  amount6, primaryAmount5, floatValue24, floatValue23, floatValue9, floatValue10)) {
                flag4 = true;
                break label84;
              }
            }
            flag4 = false;
          }
          boolean flag10 = flag4;
          ifAbsent.springAnimation.removeForAnimationSystem((flag9 ? 0.65F : 1.0F));
          float amount7 = ifAbsent.springAnimation.computeAmount();
          float floatValue25 = computeAmount(amount7);
          boolean flag11 = false;
          if (matchesState(ifAbsent, floatValue25, (flag9 ? 0.65F : 1.0F), flag9)) {
            this.renderer2D.applyRenderer2DForFloatValues(floatValue25);
            flag11 = true;
          }
          boolean flag12 = false;
          if (Math.abs(floatValue8 - 1.0F) > 1.0E-4F) {
            this.renderer2D.applyRenderer2D(floatValue8, floatValue8, floatValue13, floatValue14);
            flag12 = true;
          }
          return new AlternateDragManager.DragState(
              elementCodec2,
              floatValue13,
              floatValue14,
              floatValue3,
              floatValue4,
              floatValue8,
              flag9,
              flag10,
              flag11,
              flag12);
        }
      }
    }
    Object value3 = this.snapAnimationsByString.remove(elementCodec2);
    AlternateDragManager.SnapAnimation snapAnimation = (AlternateDragManager.SnapAnimation) value3;
    this.remove(snapAnimation);
    AlternateDragManager.DragState dragState =
        new AlternateDragManager.DragState(
            elementCodec2,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            1.0F,
            false,
            false,
            false,
            false);
    FeatureModule.ensureInitialized();
    return dragState;
  }

  public void remove(AlternateDragManager.DragState dragState) {
    if (dragState.isTertiaryEnabled()) {
      if (this.renderer2D != null) {
        this.renderer2D.applyRenderer2DForRenderer2D();
      }
    }
    if (dragState.isSecondaryEnabled()) {
      if (this.renderer2D != null) {
        this.renderer2D.applyRenderer2DForFloatValues();
      }
    }
    if (!dragState.isEnabled()) {
      AlternateDragManager.SnapAnimation snapAnimation =
          this.snapAnimationsByString.get(dragState.getString());
      if (snapAnimation == null) {
        this.snapAnimationsByString.remove(dragState.getString());
        return;
      }
      AlternateDragManager alternateDragManager = this;
      if (alternateDragManager.matchesAmount(snapAnimation)) {
        AlternateDragManager.SnapAnimation snapAnimation2 =
            this.snapAnimationsByString.remove(dragState.getString());
        alternateDragManager = this;
        this.remove(snapAnimation2);
      }
    }
  }

  public boolean isFinite(double doubleValue, double doubleValue2, double doubleValue3) {
    if (doubleValue3 != 0.0) {
      if (!this.boundssByString.isEmpty()) {
        if (Double.isFinite(doubleValue) && Double.isFinite(doubleValue2)) {
          String text = null;
          float MAX_VALUE = Float.MAX_VALUE;
          for (Entry entry : this.boundssByString.entrySet()) {
            AlternateDragManager.Bounds bounds = (AlternateDragManager.Bounds) entry.getValue();
            if (bounds != null
                && doubleValue >= bounds.amount
                && doubleValue <= bounds.amount + bounds.secondaryAmount
                && doubleValue2 >= bounds.primaryAmount
                && doubleValue2 <= bounds.primaryAmount + bounds.tertiaryAmount) {
              float floatValue = bounds.secondaryAmount * bounds.tertiaryAmount;
              if (floatValue < MAX_VALUE) {
                MAX_VALUE = floatValue;
                text = (String) entry.getKey();
              }
            }
          }
          if (text == null) {
            return false;
          }
          float orDefault = this.floatValuesByString.getOrDefault(text, 1.0F);
          float floatValue2 = (float) doubleValue3 * 0.1F;
          float floatValue3 = computeAmount((orDefault + floatValue2), 0.35F, 3.0F);
          if (Math.abs(floatValue3 - orDefault) < 1.0E-4F) {
            return true;
          }
          this.floatValuesByString.put(text, floatValue3);
          AlternateDragManager.SnapAnimation snapAnimation = this.snapAnimationsByString.get(text);
          if (snapAnimation != null) {
            snapAnimation.primarySpringAnimation.removeForAnimationSystem(floatValue3);
          }
          try {
            if (ClientBootstrap.INSTANCE != null
                && ClientBootstrap.INSTANCE.configManager != null) {
              ClientBootstrap.INSTANCE.configManager.canPrettyPrinting();
            }
          } catch (Exception failure) {
          }
          return true;
        }
        return false;
      }
    }
    return false;
  }

  public void clear(Map<String, AlternateDragManager.Position> map) {
    this.applyAlternateDragManager();
    this.snapAnimationsByString.clear();
    this.positionsByString.clear();
    if (!map.isEmpty()) {
      for (Entry entry : map.entrySet()) {
        Object key = entry.getKey();
        String text = (String) key;
        String text2 = computeString(text);
        AlternateDragManager.Position position = (AlternateDragManager.Position) entry.getValue();
        if (text2 != null && position != null) {
          try {
            this.positionsByString.put(
                text2,
                new AlternateDragManager.Position(
                    position.getAmount(), position.getPrimaryAmount()));
          } catch (IllegalArgumentException failure) {
          }
        }
      }
    }
  }

  public Map<String, AlternateDragManager.Position> getMap() {
    if (this.positionsByString.isEmpty()) {
      return Map.of();
    }
    var arrayList = new ArrayList<>(this.positionsByString.keySet());
    arrayList.sort(String.CASE_INSENSITIVE_ORDER);
    LinkedHashMap linkedHashMap = new LinkedHashMap();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList) {
      AlternateDragManager.Position position = this.positionsByString.get(text);
      if (position != null) {
        linkedHashMap.put(text, position);
      }
    }
    return Collections.unmodifiableMap(linkedHashMap);
  }

  public void clearForFloatValuesByString(Map<String, Float> map) {
    this.floatValuesByString.clear();
    for (Entry entry : map.entrySet()) {
      Object key = entry.getKey();
      String text = (String) key;
      String text2 = computeString(text);
      Float floatValue = (Float) entry.getValue();
      if (text2 != null && floatValue != null && Float.isFinite(floatValue)) {
        var floatValuesByString2 = this.floatValuesByString;
        float floatValue2 = floatValue;
        floatValuesByString2.put(text2, computeAmount(floatValue2, 0.35F, 3.0F));
      }
    }
  }

  public Map<String, Float> getMapForFloatValuesByString() {
    if (this.floatValuesByString.isEmpty()) {
      return Map.of();
    }
    var arrayList = new ArrayList<>(this.floatValuesByString.keySet());
    arrayList.sort(String.CASE_INSENSITIVE_ORDER);
    LinkedHashMap linkedHashMap = new LinkedHashMap();
    for (String text : (java.lang.Iterable<String>) (java.lang.Iterable<?>) arrayList) {
      Float floatValue = this.floatValuesByString.get(text);
      if (floatValue != null) {
        linkedHashMap.put(text, floatValue);
      }
    }
    return Collections.unmodifiableMap(linkedHashMap);
  }

  private void applyAlternateDragManagerForAlternateDragManager() {
    if (this.enabled) {
      if (this.renderer2D != null) {
        return;
      }
    }
    throw new IllegalStateException("beginFrame must be called before beginDrag");
  }

  private float getAmount(
      AlternateDragManager.Position position, float floatValue, float floatValue2) {
    if (position != null) {
      if (this.count > 0) {
        float floatValue3 = Math.max(0.0F, this.count - floatValue2);
        float amount2 = position.getAmount();
        amount2 *= this.count;
        return computeAmount(amount2, 0.0F, floatValue3);
      }
    }
    return floatValue;
  }

  private float getPrimaryAmount(
      AlternateDragManager.Position position, float floatValue, float floatValue2) {
    if (position != null) {
      if (this.primaryCount > 0) {
        float floatValue3 = Math.max(0.0F, this.primaryCount - floatValue2);
        float primaryAmount2 = position.getPrimaryAmount();
        primaryAmount2 *= this.primaryCount;
        return computeAmount(primaryAmount2, 0.0F, floatValue3);
      }
    }
    return floatValue;
  }

  private void isFinite(String val$block, float floatValue, float floatValue2) {
    if (this.count > 0) {
      if (this.primaryCount > 0 && val$block != null) {
        float floatValue3 = floatValue / this.count;
        float floatValue4 = floatValue2 / this.primaryCount;
        if (Float.isFinite(floatValue3) && Float.isFinite(floatValue4)) {
          AlternateDragManager.Position position;
          try {
            position = new AlternateDragManager.Position(floatValue3, floatValue4);
          } catch (IllegalArgumentException failure) {
            return;
          }
          AlternateDragManager.Position position2 = this.positionsByString.get(val$block);
          AlternateDragManager.Position position3 = position;
          if (!canAmount(position2, position3)) {
            this.positionsByString.put(val$block, position);
            try {
              if (ClientBootstrap.INSTANCE != null
                  && ClientBootstrap.INSTANCE.configManager != null) {
                ClientBootstrap.INSTANCE.configManager.canPrettyPrinting();
              }
            } catch (Exception failure2) {
            }
          }
        }
      }
    }
  }

  private static boolean canAmount(
      AlternateDragManager.Position position, AlternateDragManager.Position position2) {
    return position == position2
        ? true
        : position != null
            && Math.abs(position.getAmount() - position2.getAmount()) <= 5.0E-4F
            && Math.abs(position.getPrimaryAmount() - position2.getPrimaryAmount()) <= 5.0E-4F;
  }

  private static boolean matchesAmount(float floatValue, float floatValue2) {
    return Math.abs(floatValue - 1.0F) <= floatValue2;
  }

  private static SpringAnimation getINSTANCEAndUpdateAnimationCurves() {
    AnimationSystem instance = AnimationSystem.getINSTANCE();
    SpringConfig springConfig = SPRING_CONFIG;
    SpringAnimation springAnimation2 =
        new SpringAnimation(instance, springConfig, 0.0F, 1.0F, 5.0E-4F, 5.0E-4F);
    springAnimation2.updateAnimationCurves(SpringPresets.SMOOTHSTEP);
    return springAnimation2;
  }

  private static SpringAnimation getINSTANCEForAlternateDragManager() {
    AnimationSystem instance = AnimationSystem.getINSTANCE();
    SpringConfig springConfig = SPRING_CONFIGSpringConfig;
    return new SpringAnimation(instance, springConfig, 0.35F, 3.0F, 1.0E-4F, 1.0E-4F);
  }

  private static boolean matchesState(
      AlternateDragManager.SnapAnimation snapAnimation,
      float floatValue,
      float floatValue2,
      boolean flag) {
    if (snapAnimation == null) {
      return false;
    }
    if (flag) {
      return true;
    }
    if (floatValue < 0.999F) {
      return true;
    }
    if (!(floatValue2 < 0.999F)) {
      if (snapAnimation.springAnimation.matchesState()) {
        return false;
      }
    }
    return true;
  }

  private boolean matchesAmount(AlternateDragManager.SnapAnimation snapAnimation) {
    if (snapAnimation == null) {
      return true;
    }
    boolean flag;
    label37:
    {
      float quinaryAmount = snapAnimation.springAnimation.getQuinaryAmount();
      float quaternaryAmount2 = snapAnimation.springAnimation.getQuaternaryAmount();
      if (matchesAmount(quinaryAmount, 5.0E-4F)) {
        if (matchesAmount(quaternaryAmount2, 5.0E-4F)) {
          if (snapAnimation.springAnimation.matchesState()) {
            flag = true;
            break label37;
          }
        }
      }
      flag = false;
    }
    boolean flag2;
    label31:
    {
      flag2 = flag;
      float quinaryAmount2 = snapAnimation.primarySpringAnimation.getQuinaryAmount();
      float floatValue = quinaryAmount2;
      if (matchesAmount(floatValue, 1.0E-4F)) {
        quinaryAmount2 = snapAnimation.primarySpringAnimation.getQuaternaryAmount();
        float floatValue2 = quinaryAmount2;
        if (matchesAmount(floatValue2, 1.0E-4F)) {
          if (snapAnimation.primarySpringAnimation.matchesState()) {
            flag = true;
            break label31;
          }
        }
      }
      flag = false;
    }
    return flag2 && flag;
  }

  private void applyAlternateDragManager() {
    if (!this.snapAnimationsByString.isEmpty()) {
      for (AlternateDragManager.SnapAnimation snapAnimation :
          this.snapAnimationsByString.values()) {
        this.remove(snapAnimation);
      }
    }
  }

  private void remove(AlternateDragManager.SnapAnimation snapAnimation) {
    if (snapAnimation != null) {
      snapAnimation.springAnimation.remove(1.0F);
      snapAnimation.primarySpringAnimation.remove(1.0F);
    }
  }

  private static boolean matchesAmount(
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

  private static float computeAmount(float floatValue, float floatValue2, float floatValue3) {
    if (floatValue < floatValue2) {
      return floatValue2;
    } else {
      return floatValue > floatValue3 ? floatValue3 : floatValue;
    }
  }

  private static float computeAmount(float floatValue) {
    if (floatValue < 0.0F) {
      return 0.0F;
    } else {
      return floatValue > 1.0F ? 1.0F : floatValue;
    }
  }

  private static String computeString(String text) {
    if (text == null) {
      return null;
    }
    String text2 = text.trim();
    return text2.isEmpty() ? null : text2;
  }

  public static void ensureInitialized() {}

  @Environment(EnvType.CLIENT)
  private static final class Bounds {
    final float amount;
    final float primaryAmount;
    final float secondaryAmount;
    final float tertiaryAmount;

    Bounds(float amount2, float primaryAmount2, float secondaryAmount2, float tertiaryAmount2) {
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
    }
  }

  @Environment(EnvType.CLIENT)
  public static final class DragState {
    private final String string;
    private final float amount;
    private final float primaryAmount;
    private final float secondaryAmount;
    private final float tertiaryAmount;
    private final float quaternaryAmount;
    private final boolean enabled;
    private final boolean primaryEnabled;
    private final boolean secondaryEnabled;
    private final boolean tertiaryEnabled;

    private DragState(
        String string2,
        float amount2,
        float primaryAmount2,
        float secondaryAmount2,
        float tertiaryAmount2,
        float quaternaryAmount2,
        boolean enabled2,
        boolean primaryEnabled2,
        boolean secondaryEnabled2,
        boolean tertiaryEnabled2) {
      this.string = string2;
      this.amount = amount2;
      this.primaryAmount = primaryAmount2;
      this.secondaryAmount = secondaryAmount2;
      this.tertiaryAmount = tertiaryAmount2;
      this.quaternaryAmount = quaternaryAmount2;
      this.enabled = enabled2;
      this.primaryEnabled = primaryEnabled2;
      this.secondaryEnabled = secondaryEnabled2;
      this.tertiaryEnabled = tertiaryEnabled2;
    }

    public String getString() {
      return this.string;
    }

    public float getAmount() {
      return this.amount;
    }

    public float getPrimaryAmount() {
      return this.primaryAmount;
    }

    public float getSecondaryAmount() {
      return this.secondaryAmount;
    }

    public float getTertiaryAmount() {
      return this.tertiaryAmount;
    }

    public float getQuaternaryAmount() {
      return this.quaternaryAmount;
    }

    public float getAmountForDragState() {
      return this.secondaryAmount * this.quaternaryAmount;
    }

    public float primaryGetAmount() {
      return this.tertiaryAmount * this.quaternaryAmount;
    }

    public boolean isEnabled() {
      return this.enabled;
    }

    public boolean isPrimaryEnabled() {
      return this.primaryEnabled;
    }

    public boolean isSecondaryEnabled() {
      return this.secondaryEnabled;
    }

    public boolean isTertiaryEnabled() {
      return this.tertiaryEnabled;
    }
  }

  @Environment(EnvType.CLIENT)
  public static final class Position {
    private final float amount;
    private final float primaryAmount;
    private static final String elementCodec = "Normalized coordinates must be finite";

    public Position(float floatValue, float floatValue2) {
      AlternateDragManager.ensureInitialized();
      super();
      if (Float.isFinite(floatValue) && Float.isFinite(floatValue2)) {
        this.amount = AlternateDragManager.computeAmount(floatValue);
        this.primaryAmount = AlternateDragManager.computeAmount(floatValue2);
      } else {
        throw new IllegalArgumentException(elementCodec);
      }
    }

    public float getAmount() {
      return this.amount;
    }

    public float getPrimaryAmount() {
      return this.primaryAmount;
    }
  }

  @Environment(EnvType.CLIENT)
  private static final class SnapAnimation {
    private boolean enabled;
    private float amount;
    private float primaryAmount;
    private float secondaryAmount;
    private float tertiaryAmount;
    private final SpringAnimation springAnimation =
        AlternateDragManager.getINSTANCEAndUpdateAnimationCurves();
    private final SpringAnimation primarySpringAnimation =
        AlternateDragManager.getINSTANCEForAlternateDragManager();
  }
}
