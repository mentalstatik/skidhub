package water.client.legacy.module;

import com.google.gson.JsonObject;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.util.Window;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.joml.Matrix4f;
import org.joml.Vector4f;
import water.client.internal.DragCoordinates;
import water.client.internal.EasingFunction;
import water.client.internal.Easings;
import water.client.internal.GlassHandRenderer;
import water.client.internal.GuiRenderEvent;
import water.client.internal.MouseButtonEvent;
import water.client.internal.MouseScrollEvent;
import water.client.internal.RepositoryStorage;
import water.client.internal.Subscribe;
import water.client.internal.Timer;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public final class ViewModelModule extends LegacyModule {
  private static ViewModelModule INSTANCE;
  private float x;
  private float y;
  private float xAmount;
  private float yAmount;
  private float mainX;
  private float mainY;
  private float offX;
  private float offY;
  private float mainScale;
  private float offScale;
  private final Timer timer;
  private final Timer primaryTimer;
  private boolean enabled;
  private Hand hand;
  private long updatedAtMillis;
  private boolean primaryEnabled;
  private float amount;
  private float primaryAmount;
  private float secondaryAmount;
  private float tertiaryAmount;
  private float quaternaryAmount;
  private float quinaryAmount;
  private float senaryAmount;
  private boolean secondaryEnabled;
  private Matrix4f matrix4F;
  private Matrix4f primaryMatrix4F;
  private float septenaryAmount;
  private float octonaryAmount;
  private float nonaryAmount;
  private float denaryAmount;
  private float additionalAmountAmount;
  private boolean tertiaryEnabled;
  private boolean quaternaryEnabled;
  private Arm mainArm;
  private final Timer secondaryTimer;
  private Hand primaryHand;

  public ViewModelModule() {
    super(
        "ViewModel",
        "Дважды кликните по руке в чате, чтобы перетащить её, и колёсиком измените размер.",
        LegacyCategory.VISUALS);
    this.mainScale = 1.0F;
    this.offScale = 1.0F;
    this.timer = new Timer();
    this.primaryTimer = new Timer();
    this.quaternaryAmount = 1.0F;
    this.septenaryAmount = 0.72F;
    this.secondaryTimer = new Timer();
    INSTANCE = this;
    this.secondaryTimer.computeTimerWithDistance(0.0);
    this.timer.computeTimerWithDistance(1.0);
    this.primaryTimer.computeTimerWithDistance(1.0);
  }

  private void computeTimer() {
    if (!this.enabled) {
      this.enabled = true;
      JsonObject asJsonObject = RepositoryStorage.getAsJsonObject("viewmodel");
      if (asJsonObject != null) {
        JsonObject jsonObject = asJsonObject;
        JsonObject jsonObject2 = asJsonObject;
        float mainX2;
        float floatValue = mainX2 = has(jsonObject2, "mainX", 0.0F);
        this.mainX = mainX2;
        this.x = floatValue;
        jsonObject = asJsonObject;
        JsonObject jsonObject3 = asJsonObject;
        float mainY2;
        floatValue = mainY2 = has(jsonObject3, "mainY", 0.0F);
        this.mainY = mainY2;
        this.y = floatValue;
        jsonObject = asJsonObject;
        JsonObject jsonObject4 = asJsonObject;
        float offX2;
        floatValue = offX2 = has(jsonObject4, "offX", 0.0F);
        this.offX = offX2;
        this.xAmount = floatValue;
        jsonObject = asJsonObject;
        JsonObject jsonObject5 = asJsonObject;
        float offY2;
        floatValue = offY2 = has(jsonObject5, "offY", 0.0F);
        this.offY = offY2;
        this.yAmount = floatValue;
        float floatValue2 = has(asJsonObject, "mainScale", 1.0F);
        this.mainScale = max(floatValue2);
        float floatValue3 = has(asJsonObject, "offScale", 1.0F);
        this.offScale = max(floatValue3);
        this.timer.computeTimerWithDistance(this.mainScale);
        this.primaryTimer.computeTimerWithDistance(this.offScale);
      }
    }
  }

  private static float max(float floatValue) {
    return Math.max(0.2F, Math.min(5.0F, floatValue));
  }

  public static boolean canComputeTimer(MatrixStack matrixStack, Hand hand2) {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    if (viewModelModule == null) {
      return false;
    }
    viewModelModule.computeTimer();
    viewModelModule.getMainArm();
    if (viewModelModule.isEnabled() && matrixStack != null && hand2 != null) {
      viewModelModule.getWindow(matrixStack, hand2);
      boolean flag = hand2 == Hand.MAIN_HAND;
      float floatValue;
      if (flag) {
        floatValue = viewModelModule.x;
      } else {
        floatValue = viewModelModule.xAmount;
      }
      float x2 = floatValue;
      float floatValue2;
      if (flag) {
        floatValue2 = viewModelModule.y;
      } else {
        floatValue2 = viewModelModule.yAmount;
      }
      float y2 = floatValue2;
      if (x2 == 0.0F && y2 == 0.0F) {
        return false;
      }
      matrixStack.translate(x2, y2, 0.0F);
      return true;
    } else {
      return false;
    }
  }

  public static ViewModelModule getINSTANCEForINSTANCE() {
    ViewModelModule instance = LegacyModuleManager.getINSTANCE().isInstance(ViewModelModule.class);
    return instance != null ? instance : INSTANCE;
  }

  private void addProperty() {
    JsonObject jsonElement = new JsonObject();
    jsonElement.addProperty("mainX", this.mainX);
    jsonElement.addProperty("mainY", this.mainY);
    jsonElement.addProperty("offX", this.offX);
    jsonElement.addProperty("offY", this.offY);
    jsonElement.addProperty("mainScale", this.mainScale);
    jsonElement.addProperty("offScale", this.offScale);
    RepositoryStorage.createDirectories("viewmodel", jsonElement);
  }

  private static float has(JsonObject jsonObject, String memberName, float floatValue) {
    try {
      return jsonObject.has(memberName) ? jsonObject.get(memberName).getAsFloat() : floatValue;
    } catch (RuntimeException failure) {
      return floatValue;
    }
  }

  public static float getAmount(Hand hand2) {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    if (viewModelModule == null) {
      return 1.0F;
    }
    viewModelModule.computeTimer();
    float floatValue;
    if (hand2 == Hand.MAIN_HAND) {
      floatValue = viewModelModule.timer.getAmount();
    } else {
      floatValue = viewModelModule.primaryTimer.getAmount();
    }
    return floatValue;
  }

  private static float[] computeAmountArray(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    if (!(floatValue4 < 1.0F) && !(floatValue5 < 1.0F) && !(floatValue < 1.0E-4F)) {
      float floatValue6 = matrix4f.m00();
      float floatValue7 = matrix4f.m01();
      float floatValue8 = matrix4f.m03();
      float floatValue9 = matrix4f.m10();
      float floatValue10 = matrix4f.m11();
      float floatValue11 = matrix4f.m13();
      float floatValue12 =
          (floatValue6 - floatValue2 * floatValue8) / floatValue * (floatValue4 * 0.5F);
      float floatValue13 =
          -(floatValue7 - floatValue3 * floatValue8) / floatValue * (floatValue5 * 0.5F);
      float floatValue14 =
          (floatValue9 - floatValue2 * floatValue11) / floatValue * (floatValue4 * 0.5F);
      float floatValue15 =
          -(floatValue10 - floatValue3 * floatValue11) / floatValue * (floatValue5 * 0.5F);
      return new float[] {floatValue12, floatValue13, floatValue14, floatValue15};
    } else {
      return null;
    }
  }

  private static boolean matchesState() {
    return MinecraftClient.getInstance().currentScreen instanceof ChatScreen;
  }

  public static boolean canAmount(MatrixStack matrixStack, Hand hand2) {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    if (viewModelModule != null
        && viewModelModule.isEnabled()
        && matrixStack != null
        && hand2 != null) {
      viewModelModule.computeTimer();
      viewModelModule.getWindowWithMatrixStackHand(matrixStack, hand2);
      boolean flag = hand2 == Hand.MAIN_HAND;
      float floatValue;
      if (flag) {
        floatValue = viewModelModule.timer.getAmount();
      } else {
        floatValue = viewModelModule.primaryTimer.getAmount();
      }
      float x2 = floatValue;
      if (x2 == 1.0F) {
        return false;
      }
      matrixStack.translate(0.0F, 0.0F, 0.0F);
      matrixStack.scale(x2, x2, x2);
      matrixStack.translate(-0.0F, -0.0F, -0.0F);
      return true;
    } else {
      return false;
    }
  }

  private static float computeAmount(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return (floatValue - floatValue3) * (floatValue - floatValue3)
        + (floatValue2 - floatValue4) * (floatValue2 - floatValue4);
  }

  @Subscribe
  private void onHud(GuiRenderEvent guiRenderEvent) {
    this.computeTimer();
    this.getMainArm();
    boolean flag = this.isEnabled() && matchesState();
    if (!flag) {
      Object value = null;
      this.hand = (Hand) value;
      this.primaryEnabled = false;
    }
    boolean flag2;
    label153:
    {
      if (flag) {
        if (this.primaryEnabled) {
          if (this.hand != null) {
            flag2 = true;
            break label153;
          }
        }
      }
      flag2 = false;
    }
    boolean flag3 = flag2;
    if (flag3) {
      this.primaryHand = this.hand;
    }
    this.secondaryTimer.matchesState(
        flag3 ? 1.0 : 0.0, flag3 ? 0.22 : 0.3, Easings.primaryEASING_FUNCTION, true);
    this.secondaryTimer.matchesState();
    if (!flag3) {
      if (this.secondaryTimer.getAmount() <= 0.001F) {
        Object value2 = null;
        this.primaryHand = (Hand) value2;
      }
    }
    this.timer.matchesState();
    this.primaryTimer.matchesState();
    if (flag) {
      if (this.primaryEnabled) {
        if (this.hand != null) {
          boolean flag4 = this.hand == Hand.MAIN_HAND;
          Matrix4f matrix4f;
          if (flag4) {
            matrix4f = this.matrix4F;
          } else {
            matrix4f = this.primaryMatrix4F;
          }
          Matrix4f matrix4f2 = matrix4f;
          float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
          float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
          float floatValue;
          if (windowAndFramebufferWidth > 1.0F) {
            floatValue = this.amount / windowAndFramebufferWidth * 2.0F - 1.0F;
          } else {
            floatValue = 0.0F;
          }
          float floatValue2 = floatValue;
          float floatValue3;
          if (windowAndFramebufferHeight > 1.0F) {
            floatValue3 = 1.0F - this.primaryAmount / windowAndFramebufferHeight * 2.0F;
          } else {
            floatValue3 = 0.0F;
          }
          float floatValue4 = floatValue3;
          float[] floatValues;
          if (matrix4f2 != null) {
            float septenaryAmount2 = this.septenaryAmount;
            floatValues =
                computeAmountArray(
                    matrix4f2,
                    septenaryAmount2,
                    floatValue2,
                    floatValue4,
                    windowAndFramebufferWidth,
                    windowAndFramebufferHeight);
          } else {
            floatValues = null;
          }
          float[] floatValues2 = floatValues;
          float floatValue5;
          if (flag4) {
            floatValue5 = this.timer.getAmount();
          } else {
            floatValue5 = this.primaryTimer.getAmount();
          }
          float floatValue6 = floatValue5;
          float window = DragCoordinates.getWindow();
          float windowForMouse = DragCoordinates.getWindowForMouse();
          float floatValue7 =
              floatValues2 != null
                  ? floatValues2[0] * floatValues2[3] - floatValues2[2] * floatValues2[1]
                  : 0.0F;
          float floatValue8;
          float floatValue9;
          if (floatValues2 != null && Math.abs(floatValue7) > 1.0E-4F) {
            float floatValue10;
            if (this.quaternaryAmount > 1.0E-4F) {
              floatValue10 = floatValue6 / this.quaternaryAmount;
            } else {
              floatValue10 = 1.0F;
            }
            float floatValue11 = floatValue10;
            float floatValue12;
            if (this.secondaryEnabled) {
              floatValue12 = this.quinaryAmount;
            } else {
              floatValue12 = this.amount;
            }
            float floatValue13 = floatValue12;
            float floatValue14;
            if (this.secondaryEnabled) {
              floatValue14 = this.senaryAmount;
            } else {
              floatValue14 = this.primaryAmount;
            }
            float floatValue16 =
                (window - floatValue13) - floatValue11 * (this.amount - floatValue13);
            float floatValue17 =
                (windowForMouse - floatValue14)
                    - floatValue11 * (this.primaryAmount - floatValue14);
            floatValue9 =
                this.secondaryAmount
                    + (floatValues2[3] * floatValue16 - floatValues2[2] * floatValue17)
                        / floatValue7;
            floatValue8 =
                this.tertiaryAmount
                    + (-floatValues2[1] * floatValue16 + floatValues2[0] * floatValue17)
                        / floatValue7;
          } else {
            float floatValue18 = Math.max(1.0F, DragCoordinates.getWindowAndFramebufferHeight());
            float floatValue19 = 3.2F / floatValue18;
            floatValue9 = this.secondaryAmount + (window - this.amount) * floatValue19;
            floatValue8 =
                this.tertiaryAmount - (windowForMouse - this.primaryAmount) * floatValue19;
          }
          if (flag4) {
            this.mainX = floatValue9;
            this.mainY = floatValue8;
          } else {
            this.offX = floatValue9;
            this.offY = floatValue8;
          }
        }
      }
    }
    label134:
    {
      if (flag) {
        if (this.primaryEnabled) {
          if (this.hand == Hand.MAIN_HAND) {
            flag2 = true;
            break label134;
          }
        }
      }
      flag2 = false;
    }
    boolean flag5;
    label128:
    {
      flag5 = flag2;
      if (flag) {
        if (this.primaryEnabled) {
          if (this.hand == Hand.OFF_HAND) {
            flag2 = true;
            break label128;
          }
        }
      }
      flag2 = false;
    }
    boolean flag6 = flag2;
    float floatValue20;
    if (flag5) {
      floatValue20 = this.mainX - this.x;
    } else {
      floatValue20 = (this.mainX - this.x) * 0.45F;
    }
    this.x = (this.x + floatValue20);
    if (flag5) {
      floatValue20 = this.mainY - this.y;
    } else {
      floatValue20 = (this.mainY - this.y) * 0.45F;
    }
    this.y = (this.y + floatValue20);
    if (flag6) {
      floatValue20 = this.offX - this.xAmount;
    } else {
      floatValue20 = (this.offX - this.xAmount) * 0.45F;
    }
    this.xAmount = (this.xAmount + floatValue20);
    if (flag6) {
      floatValue20 = this.offY - this.yAmount;
    } else {
      floatValue20 = (this.offY - this.yAmount) * 0.45F;
    }
    this.yAmount = (this.yAmount + floatValue20);
  }

  @Override
  protected void onDisable() {
    Object value = null;
    this.hand = (Hand) value;
    this.primaryEnabled = false;
  }

  @Subscribe
  private void onMouse(MouseButtonEvent mouseButtonEvent) {
    if (this.isEnabled() && matchesState() && mouseButtonEvent.count == 0) {
      if (mouseButtonEvent.action == MouseButtonEvent.Action.PRESS) {
        long updatedAtMillis2 = System.currentTimeMillis();
        boolean flag = updatedAtMillis2 - this.updatedAtMillis <= 300L;
        this.updatedAtMillis = updatedAtMillis2;
        if (!flag) {
          return;
        }
        if (!GlassHandRenderer.matchesAmount(
            DragCoordinates.getWindow(),
            DragCoordinates.getWindowForMouse(),
            DragCoordinates.getWindowAndFramebufferWidth(),
            DragCoordinates.getWindowAndFramebufferHeight())) {
          return;
        }
        float window = DragCoordinates.getWindow();
        float windowForMouse = DragCoordinates.getWindowForMouse();
        this.hand = this.computeAmount(window, windowForMouse);
        this.primaryEnabled = true;
        boolean flag2 = this.hand == Hand.MAIN_HAND;
        this.amount = DragCoordinates.getWindow();
        this.primaryAmount = DragCoordinates.getWindowForMouse();
        float floatValue;
        if (flag2) {
          floatValue = this.mainX;
        } else {
          floatValue = this.offX;
        }
        this.secondaryAmount = floatValue;
        float floatValue2;
        if (flag2) {
          floatValue2 = this.mainY;
        } else {
          floatValue2 = this.offY;
        }
        this.tertiaryAmount = floatValue2;
        float amount3 =
            GlassHandRenderer.computeAmount(
                this.amount,
                this.primaryAmount,
                DragCoordinates.getWindowAndFramebufferWidth(),
                DragCoordinates.getWindowAndFramebufferHeight());
        this.septenaryAmount = (amount3 > 0.0F ? amount3 : 0.72F);
        float floatValue3;
        if (flag2) {
          floatValue3 = this.mainScale;
        } else {
          floatValue3 = this.offScale;
        }
        this.quaternaryAmount = floatValue3;
        boolean flag3;
        if (flag2) {
          flag3 = this.tertiaryEnabled;
        } else {
          flag3 = this.quaternaryEnabled;
        }
        this.secondaryEnabled = flag3;
        float floatValue4;
        if (flag2) {
          floatValue4 = this.octonaryAmount;
        } else {
          floatValue4 = this.denaryAmount;
        }
        this.quinaryAmount = floatValue4;
        float floatValue5;
        if (flag2) {
          floatValue5 = this.nonaryAmount;
        } else {
          floatValue5 = this.additionalAmountAmount;
        }
        this.senaryAmount = floatValue5;
        mouseButtonEvent.resetEnabled();
      } else if (mouseButtonEvent.action == MouseButtonEvent.Action.RELEASE) {
        this.primaryEnabled = false;
        this.addProperty();
      }
    }
  }

  @Subscribe
  private void onScroll(MouseScrollEvent mouseScrollEvent) {
    if (this.isEnabled() && matchesState()) {
      if (this.hand != null && mouseScrollEvent.getDistance() != 0.0) {
        float floatValue = mouseScrollEvent.getDistance() > 0.0 ? 0.22F : -0.22F;
        if (this.hand == Hand.MAIN_HAND) {
          float floatValue2 = this.mainScale + floatValue;
          this.mainScale = max(floatValue2);
          double mainScale3 = this.mainScale;
          EasingFunction primaryEASING_FUNCTION = Easings.primaryEASING_FUNCTION;
          this.timer.computeTimer(mainScale3, primaryEASING_FUNCTION);
        } else {
          float floatValue3 = this.offScale + floatValue;
          this.offScale = max(floatValue3);
          double offScale3 = this.offScale;
          EasingFunction primaryEASING_FUNCTION2 = Easings.primaryEASING_FUNCTION;
          this.primaryTimer.computeTimer(offScale3, primaryEASING_FUNCTION2);
        }
        this.addProperty();
        mouseScrollEvent.resetEnabled();
        return;
      }
    }
  }

  private static boolean canTransform(
      Matrix4f matrix4f, float floatValue, float floatValue2, float[] floatValues) {
    Vector4f vector4f = matrix4f.transform(new Vector4f(0.0F, 0.0F, 0.0F, 1.0F));
    if (Math.abs(vector4f.w) < 1.0E-6F) {
      return false;
    }
    float floatValue3 = vector4f.x / vector4f.w;
    float floatValue4 = vector4f.y / vector4f.w;
    floatValues[0] = (floatValue3 * 0.5F + 0.5F) * floatValue;
    floatValues[1] = (1.0F - (floatValue4 * 0.5F + 0.5F)) * floatValue2;
    return true;
  }

  private void getWindow(MatrixStack matrixStack, Hand hand2) {
    float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
    float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
    if (!(windowAndFramebufferWidth < 1.0F) && !(windowAndFramebufferHeight < 1.0F)) {
      Matrix4f matrix4F2 =
          perspective()
              .mul(RenderSystem.getModelViewMatrix())
              .mul(matrixStack.peek().getPositionMatrix());
      if (hand2 == Hand.MAIN_HAND) {
        this.matrix4F = matrix4F2;
      } else {
        this.primaryMatrix4F = matrix4F2;
      }
    }
  }

  private static Matrix4f perspective() {
    Window window = MinecraftClient.getInstance().getWindow();
    float aspect =
        (float) window.getFramebufferWidth() / Math.max(1, window.getFramebufferHeight());
    return new Matrix4f().perspective(1.2217305F, aspect, 0.05F, 100.0F);
  }

  public static void getINSTANCEAndINSTANCEForINSTANCE() {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    if (viewModelModule != null) {
      viewModelModule.tertiaryEnabled = false;
      viewModelModule.quaternaryEnabled = false;
      viewModelModule.computeTimer();
      viewModelModule.getMainArm();
    }
  }

  private void getMainArm() {
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    if (player != null) {
      Arm mainArm2 = player.getMainArm();
      if (this.mainArm == null) {
        this.mainArm = mainArm2;
      } else {
        if (mainArm2 != this.mainArm) {
          this.mainArm = mainArm2;
          float mainX2;
          float floatValue = mainX2 = -this.mainX;
          this.mainX = mainX2;
          this.x = floatValue;
          float offX2;
          floatValue = offX2 = -this.offX;
          this.offX = offX2;
          this.xAmount = floatValue;
          this.addProperty();
        }
      }
    }
  }

  public static boolean canINSTANCE() {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    return viewModelModule != null && viewModelModule.isEnabled() && matchesState();
  }

  private void getWindowWithMatrixStackHand(MatrixStack matrixStack, Hand hand2) {
    float windowAndFramebufferWidth = DragCoordinates.getWindowAndFramebufferWidth();
    float windowAndFramebufferHeight = DragCoordinates.getWindowAndFramebufferHeight();
    if (!(windowAndFramebufferWidth < 1.0F) && !(windowAndFramebufferHeight < 1.0F)) {
      Matrix4f matrix4f =
          perspective()
              .mul(RenderSystem.getModelViewMatrix())
              .mul(matrixStack.peek().getPositionMatrix());
      float[] floatValues;
      float[] floatValues2 = floatValues = new float[2];
      if (canTransform(
          matrix4f, windowAndFramebufferWidth, windowAndFramebufferHeight, floatValues2)) {
        if (hand2 == Hand.MAIN_HAND) {
          this.octonaryAmount = floatValues[0];
          this.nonaryAmount = floatValues[1];
          this.tertiaryEnabled = true;
        } else {
          this.denaryAmount = floatValues[0];
          this.additionalAmountAmount = floatValues[1];
          this.quaternaryEnabled = true;
        }
      }
    }
  }

  private Hand computeAmount(float floatValue, float floatValue2) {
    boolean tertiaryEnabled2 = this.tertiaryEnabled;
    boolean quaternaryEnabled2 = this.quaternaryEnabled;
    if (tertiaryEnabled2 && quaternaryEnabled2) {
      float nonaryAmount2 = this.nonaryAmount;
      float octonaryAmount2 = this.octonaryAmount;
      float floatValue3 = computeAmount(floatValue, floatValue2, octonaryAmount2, nonaryAmount2);
      float additionalAmountAmount2 = this.additionalAmountAmount;
      float denaryAmount2 = this.denaryAmount;
      return floatValue3
              <= computeAmount(floatValue, floatValue2, denaryAmount2, additionalAmountAmount2)
          ? Hand.MAIN_HAND
          : Hand.OFF_HAND;
    }
    if (tertiaryEnabled2) {
      return Hand.MAIN_HAND;
    }
    if (quaternaryEnabled2) {
      return Hand.OFF_HAND;
    }
    boolean flag = floatValue >= DragCoordinates.getWindowAndFramebufferWidth() * 0.5F;
    ClientPlayerEntity player = MinecraftClient.getInstance().player;
    Arm arm =
        player != null
            ? player.getMainArm()
            : MinecraftClient.getInstance().options.getMainArm().getValue();
    boolean flag2 = arm == Arm.RIGHT;
    return flag == flag2 ? Hand.MAIN_HAND : Hand.OFF_HAND;
  }

  public void computeTimerForTimer() {
    this.enabled = true;
    this.primaryEnabled = false;
    Object value = null;
    this.hand = (Hand) value;
    this.y = 0.0F;
    this.x = 0.0F;
    this.mainY = 0.0F;
    this.mainX = 0.0F;
    this.yAmount = 0.0F;
    this.xAmount = 0.0F;
    this.offY = 0.0F;
    this.offX = 0.0F;
    this.offScale = 1.0F;
    this.mainScale = 1.0F;
    EasingFunction primaryEASING_FUNCTION = Easings.primaryEASING_FUNCTION;
    this.timer.computeTimer(1.0, primaryEASING_FUNCTION);
    EasingFunction primaryEASING_FUNCTION2 = Easings.primaryEASING_FUNCTION;
    this.primaryTimer.computeTimer(1.0, primaryEASING_FUNCTION2);
    this.addProperty();
  }

  public static boolean canINSTANCEAndINSTANCEForINSTANCE() {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    return viewModelModule != null && viewModelModule.isEnabled();
  }

  public static float getINSTANCE(Hand waterclient_outlineHand) {
    ViewModelModule viewModelModule = getINSTANCEForINSTANCE();
    if (viewModelModule != null) {
      if (viewModelModule.primaryHand == waterclient_outlineHand) {
        return Math.max(0.0F, Math.min(1.0F, viewModelModule.secondaryTimer.getAmount()));
      }
    }
    return 0.0F;
  }
}
