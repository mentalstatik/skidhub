package water.client.legacy.module;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.RenderLayers;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.VertexConsumerProvider.Immediate;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import water.client.internal.BooleanSetting;
import water.client.internal.ClientPaletteBuffer;
import water.client.internal.ColorSetting;
import water.client.internal.GlStateSnapshot;
import water.client.internal.ModeValue;
import water.client.internal.NumberValue;
import water.client.internal.PlayerAttackEvent;
import water.client.internal.PlayerUpdateEvent;
import water.client.internal.RenderThreadChecks;
import water.client.internal.SeparatorSetting;
import water.client.internal.Subscribe;
import water.client.internal.WorldRenderEvent;
import water.client.legacy.LegacyCategory;
import water.client.legacy.LegacyModule;
import water.client.legacy.LegacyModuleManager;

public class JumpCircleModule extends LegacyModule {
  private static final int COUNT = GlStateSnapshot.computeCount(127, 242, 255, 255);
  private static final int rGBCount = GlStateSnapshot.computeCount(255, 50, 150, 255);
  private static final int rGB = new Color(16, 16, 16, 75).getRGB();
  private static JumpCircleModule INSTANCE;
  private final List<JumpCircleModule.Circle> circles = new ArrayList<>();
  private final Matrix4f matrix4F = new Matrix4f();
  private final float[] arr = new float[412];
  private final SeparatorSetting generalSetting = this.getRunnable(new SeparatorSetting("General"));
  private final NumberValue lifetimeSetting =
      this.getRunnable(
          new NumberValue("Lifetime", "Circle lifetime.", 1500.0, 500.0, 5000.0, 50.0));
  private final NumberValue sizeSetting =
      this.getRunnable(new NumberValue("Size", "Circle size.", 3.0, 0.5, 5.0, 0.1));
  private final ModeValue animationSetting =
      this.getRunnable(
          new ModeValue(
              "Animation", "Circle expand animation.", "Normal", "Normal", "Elastic", "Back Out"));
  private final SeparatorSetting distortionSetting =
      this.getRunnable(new SeparatorSetting("Distortion"));
  private final NumberValue distortionStrengthSetting =
      this.getRunnable(
          new NumberValue(
              "Distortion Strength", "How strongly the wave bends the world.", 1.0, 0.2, 3.0, 0.1));
  private final NumberValue thicknessSetting =
      this.getRunnable(
          new NumberValue(
              "Thickness", "Wave ring thickness relative to radius.", 0.5, 0.3, 0.8, 0.05));
  private final NumberValue saturationSetting =
      this.getRunnable(
          new NumberValue(
              "Saturation",
              "Ripple color saturation: -1 gray, 0 normal, +1 bright.",
              0.0,
              -1.0,
              1.0,
              0.05));
  private final BooleanSetting turbulenceSetting =
      this.getRunnable(
          new BooleanSetting("Turbulence", "Adds wavy world distortion inside the ripple.", false));
  private final NumberValue turbulenceStrengthSetting;
  private final SeparatorSetting glowSetting;
  private final BooleanSetting glowSettingBooleanSetting;
  private final NumberValue glowHeightSetting;
  private final NumberValue glowWidthSetting;
  private final NumberValue glowTintSetting;
  private final NumberValue glowOpacitySetting;
  private final SeparatorSetting tintSetting;
  private final BooleanSetting tintWithColorSetting;
  private final NumberValue tintStrengthSetting;
  private final SeparatorSetting colorSetting;
  private final ModeValue colorModeSetting;
  private final BooleanSetting secondColorSetting;
  private final ColorSetting primaryColorSetting;
  private final ColorSetting color2Setting;
  private boolean onGround;
  private double y;
  private long updatedAtMillis;

  public JumpCircleModule() {
    super("Jump Circle", "Draws a circle effect when you jump.", LegacyCategory.VISUALS);
    NumberValue numberValue =
        new NumberValue(
            "Turbulence Strength", "Strength of the internal wavy distortion.", 0.5, 0.1, 2.0, 0.1);
    this.turbulenceStrengthSetting =
        this.getRunnable(numberValue.computeNumberValue(this.turbulenceSetting::getValue));
    this.glowSetting = this.getRunnable(new SeparatorSetting("Glow"));
    this.glowSettingBooleanSetting =
        this.getRunnable(new BooleanSetting("Glow", "Glowing smoke rising from the ring.", false));
    numberValue =
        new NumberValue("Glow Height", "Height of the rising smoke column.", 22.0, 15.0, 45.0, 1.0);
    this.glowHeightSetting =
        this.getRunnable(numberValue.computeNumberValue(this.glowSettingBooleanSetting::getValue));
    numberValue = new NumberValue("Glow Width", "Smoke wall thickness.", 18.0, 10.0, 30.0, 1.0);
    this.glowWidthSetting =
        this.getRunnable(numberValue.computeNumberValue(this.glowSettingBooleanSetting::getValue));
    numberValue =
        new NumberValue(
            "Glow Tint",
            "How strongly the glow is tinted: 30% weak, 100% full color.",
            70.0,
            30.0,
            100.0,
            1.0);
    this.glowTintSetting =
        this.getRunnable(numberValue.computeNumberValue(this.glowSettingBooleanSetting::getValue));
    numberValue =
        new NumberValue(
            "Glow Opacity", "Glow opacity: 20% weak, 80% strong.", 60.0, 20.0, 80.0, 1.0);
    this.glowOpacitySetting =
        this.getRunnable(numberValue.computeNumberValue(this.glowSettingBooleanSetting::getValue));
    this.tintSetting = this.getRunnable(new SeparatorSetting("Tint"));
    this.tintWithColorSetting =
        this.getRunnable(
            new BooleanSetting(
                "Tint With Color",
                "Tints the distortion wave with the gradient colors below.",
                false));
    numberValue =
        new NumberValue(
            "Tint Strength",
            "How strongly the wave is tinted: 0% none, 100% full color.",
            55.0,
            0.0,
            100.0,
            1.0);
    this.tintStrengthSetting =
        this.getRunnable(numberValue.computeNumberValue(this.tintWithColorSetting::getValue));
    this.colorSetting =
        this.getRunnable(new SeparatorSetting("Color").computeSeparatorSetting(this::matchesState));
    this.colorModeSetting =
        this.getRunnable(
            new ModeValue(
                "Color Mode", "Circle color mode.", "Rainbow", "Rainbow", "Client", "Custom"));
    this.secondColorSetting =
        this.getRunnable(new BooleanSetting("Second Color", "Use a second custom color.", false));
    this.primaryColorSetting =
        this.getRunnable(
            new ColorSetting("Color", "Main circle color.", new Color(255, 255, 255, 255)));
    this.color2Setting =
        this.getRunnable(
            new ColorSetting(
                "Color 2",
                "Second circle color.",
                new Color(GlStateSnapshot.computeCount(-1, rGB, 0.7F), true)));
    this.onGround = true;
    this.y = 0.0;
    this.updatedAtMillis = 0L;
    INSTANCE = this;
    this.colorModeSetting.computeModeValue(this::matchesState);
    this.secondColorSetting.withVisibility(
        () -> {
          this.matchesState();
          return this.colorModeSetting.is("Custom");
        });
    this.primaryColorSetting.computeColorSetting(
        () -> {
          this.matchesState();
          return this.colorModeSetting.is("Custom");
        });
    this.color2Setting.computeColorSetting(
        () -> {
          this.matchesState();
          JumpCircleModule jumpCircleModule6 = this;
          if (jumpCircleModule6.colorModeSetting.is("Custom")) {
            if (this.secondColorSetting.getValue()) {
              return true;
            }
          }
          return false;
        });
  }

  private static float max(float floatValue, float rainGradient, float floatValue2) {
    return Math.max(rainGradient, Math.min(floatValue2, floatValue));
  }

  public static JumpCircleModule getINSTANCEForINSTANCE() {
    JumpCircleModule instance =
        LegacyModuleManager.getINSTANCE().isInstance(JumpCircleModule.class);
    return instance != null ? instance : INSTANCE;
  }

  @Subscribe
  private void onJump(PlayerAttackEvent playerAttackEvent) {
    if (this.instance.player != null
        && playerAttackEvent.getPlayerEntity() == this.instance.player) {
      ClientPlayerEntity player = this.instance.player;
      Entity entity = player;
      this.getEntityPos(entity);
    }
  }

  @Subscribe
  private void onTick(PlayerUpdateEvent playerUpdateEvent) {
    if (playerUpdateEvent.matchesStateForPlayerUpdateEvent() && this.instance.player != null) {
      boolean onGround2 = this.instance.player.isOnGround();
      double y2 = this.instance.player.getY();
      boolean pressed = this.instance.options.jumpKey.isPressed();
      boolean flag =
          !onGround2
              && this.onGround
              && (this.instance.player.getVelocity().y > 0.02 || y2 > this.y + 0.02);
      if (pressed && onGround2 || flag) {
        ClientPlayerEntity player = this.instance.player;
        this.getEntityPos(player);
      }
      this.onGround = onGround2;
      this.y = y2;
    }
  }

  private static float computeAmountWithAmount(float floatValue) {
    return (float)
        (1.0
            + 2.70158 * Math.pow(floatValue - 1.0, 3.0)
            + 1.70158 * Math.pow(floatValue - 1.0, 2.0));
  }

  private static float computeAmountAndPow(float floatValue) {
    return floatValue != 0.0F && floatValue != 1.0F
        ? (float)
            (Math.pow(2.0, -10.0 * floatValue)
                    * Math.sin((floatValue * 10.0 - 0.75) * 2.0943951023931953)
                + 1.0)
        : floatValue;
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
    this.circles.clear();
  }

  private float computeAmount(float value) {
    float floatValue = MathHelper.clamp(value, 0.0F, 1.0F);
    float floatValue2;
    switch (this.animationSetting.getSelected()) {
      case "Elastic":
        floatValue2 = computeAmountAndPow(floatValue);
        break;
      case "Back Out":
        floatValue2 = computeAmountWithAmount(floatValue);
        break;
      default:
        floatValue2 = floatValue;
    }
    return floatValue2;
  }

  private int computeCountForColorModeSetting(int intValue, float floatValue) {
    if (this.colorModeSetting.is("Rainbow")) {
      return computeCount(intValue, floatValue);
    }
    int intValue2;
    int color;
    if (this.colorModeSetting.is("Client")) {
      int[] counT_ARRAY = ClientPaletteBuffer.getCOUNT_ARRAY();
      if (counT_ARRAY != null && counT_ARRAY.length >= 2) {
        return GlStateSnapshot.computeCount(computeCount(intValue, counT_ARRAY), floatValue);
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
      return GlStateSnapshot.computeCount(color, floatValue);
    }
    return GlStateSnapshot.computeCount(computeCount(intValue, color, intValue2), floatValue);
  }

  @Subscribe
  private void onWorldRender(WorldRenderEvent worldRenderEvent) {
    if (!this.circles.isEmpty() && this.instance.player != null && this.instance.world != null) {
      float floatValue = Math.max(1.0F, this.lifetimeSetting.getFloat());
      float value = this.sizeSetting.getFloat();
      Vec3d vec3d =
          worldRenderEvent.getCamera() != null
              ? worldRenderEvent.getCamera().getCameraPos()
              : this.instance.gameRenderer.getCamera().getCameraPos();
      Immediate entityVertexConsumers =
          this.instance.getBufferBuilders().getEntityVertexConsumers();
      VertexConsumer buffer = entityVertexConsumers.getBuffer(RenderLayers.lightning());
      MatrixStack matrixStack = worldRenderEvent.getMatrixStack();
      Entry matrix = matrixStack.peek();
      for (int index = this.circles.size() - 1; index >= 0; index--) {
        JumpCircleModule.Circle circle = this.circles.get(index);
        float amount = circle.computeAmount(floatValue);
        if (!(amount > 1.0F)) {
          double z = circle.vec3D.z;
          double y2 = circle.vec3D.y;
          double x = circle.vec3D.x;
          if (isFinite(x, y2, z)) {
            JumpCircleModule jumpCircleModule = this;
            float amount2 = this.computeAmount(amount);
            float floatValue2 = Math.max(0.05F, amount2 * value);
            float floatValue3 = Math.max(0.0F, floatValue2 - 0.35F * (1.0F - amount * 0.5F));
            float floatValue4 = (1.0F - amount) * (amount < 0.1F ? amount / 0.1F : 1.0F);
            double doubleValue = circle.vec3D.x - vec3d.x;
            double doubleValue2 = circle.vec3D.y - vec3d.y + 0.05;
            double doubleValue3 = circle.vec3D.z - vec3d.z;
            for (int index2 = 0; index2 < 64; index2++) {
              float floatValue5 = index2 / 64.0F;
              float floatValue6 = (index2 + 1) / 64.0F;
              double doubleValue4 = floatValue5 * 6.283185307179586;
              double doubleValue5 = floatValue6 * 6.283185307179586;
              float floatValue7 = (float) Math.cos(doubleValue4);
              float floatValue8 = (float) Math.sin(doubleValue4);
              float floatValue9 = (float) Math.cos(doubleValue5);
              float floatValue10 = (float) Math.sin(doubleValue5);
              int intValue = (int) (floatValue5 * 360.0F);
              jumpCircleModule = this;
              int countForColorModeSetting =
                  this.computeCountForColorModeSetting(intValue, floatValue4);
              int intValue2 = (int) (floatValue6 * 360.0F);
              jumpCircleModule = this;
              int countForColorModeSetting2 =
                  this.computeCountForColorModeSetting(intValue2, floatValue4);
              int count = GlStateSnapshot.computeCount(countForColorModeSetting, 0.15F);
              int count2 = GlStateSnapshot.computeCount(countForColorModeSetting2, 0.15F);
              float x2 = (float) (doubleValue + floatValue7 * floatValue3);
              float z2 = (float) (doubleValue3 + floatValue8 * floatValue3);
              float x3 = (float) (doubleValue + floatValue7 * floatValue2);
              float z3 = (float) (doubleValue3 + floatValue8 * floatValue2);
              float x4 = (float) (doubleValue + floatValue9 * floatValue2);
              float z4 = (float) (doubleValue3 + floatValue10 * floatValue2);
              float x5 = (float) (doubleValue + floatValue9 * floatValue3);
              float z5 = (float) (doubleValue3 + floatValue10 * floatValue3);
              buffer.vertex(matrix, x2, (float) doubleValue2, z2).color(count);
              buffer.vertex(matrix, x3, (float) doubleValue2, z3).color(countForColorModeSetting);
              buffer.vertex(matrix, x4, (float) doubleValue2, z4).color(countForColorModeSetting2);
              buffer.vertex(matrix, x5, (float) doubleValue2, z5).color(count2);
              buffer.vertex(matrix, x5, (float) doubleValue2, z5).color(count2);
              buffer.vertex(matrix, x4, (float) doubleValue2, z4).color(countForColorModeSetting2);
              buffer.vertex(matrix, x3, (float) doubleValue2, z3).color(countForColorModeSetting);
              buffer.vertex(matrix, x2, (float) doubleValue2, z2).color(count);
            }
            continue;
          }
        }
        this.circles.remove(index);
      }
      entityVertexConsumers.draw(RenderLayers.lightning());
    }
  }

  public void getFloat(Framebuffer framebuffer, Matrix4f right, Matrix4f matrix4f, Camera camera) {
    if (this.isEnabled() && framebuffer != null && camera != null) {
      if (!this.circles.isEmpty()) {
        if (framebuffer.textureWidth > 0 && framebuffer.textureHeight > 0) {
          long longValue;
          float floatValue;
          float floatValue2;
          float floatValue3;
          float floatValue4;
          float floatValue5;
          boolean flag;
          boolean flag2;
          boolean flag3;
          Vec3d vec3d;
          float[] arr2;
          int index;
          float floatValue6;
          boolean flag4;
          label75:
          {
            longValue = System.currentTimeMillis();
            floatValue = Math.max(1.0F, this.lifetimeSetting.getFloat());
            floatValue2 = (float) (this.sizeSetting.getFloat() * 0.75);
            floatValue3 = Math.max(0.15F, floatValue2 * this.thicknessSetting.getFloat() / 2.0F);
            floatValue4 = 0.018F * this.distortionStrengthSetting.getFloat();
            floatValue5 = (float) framebuffer.textureWidth / Math.max(1, framebuffer.textureHeight);
            flag = this.tintWithColorSetting.getValue();
            flag2 = this.glowSettingBooleanSetting.getValue();
            flag3 = flag || flag2;
            vec3d = camera.getCameraPos();
            this.matrix4F.set(matrix4f).mul(right).invert();
            arr2 = this.arr;
            index = 0;
            floatValue6 = 0.0F;
            if (flag3) {
              if (this.canColor()) {
                flag4 = true;
                break label75;
              }
            }
            flag4 = false;
          }
          boolean flag5 = flag4;
          if (flag5) {
            flag4 = (this.computeCountForColorModeSetting(0, 1.0F) != 0);
          } else {
            flag4 = false;
          }
          int intValue = (flag4 ? 1 : 0);
          for (JumpCircleModule.Circle circle : this.circles) {
            if (index >= 16) {
              break;
            }
            float amount = circle.computeAmount(floatValue);
            if (!(amount < 0.0F) && !(amount >= 1.0F)) {
              double z = circle.vec3D.z;
              double y2 = circle.vec3D.y;
              double x = circle.vec3D.x;
              if (isFinite(x, y2, z)) {
                float amount2 = this.computeAmount(amount);
                float floatValue7 = amount / 0.1F;
                float floatValue8 = max(floatValue7, 0.0F, 1.0F);
                float floatValue9 = (1.0F - amount) / 0.3F;
                float floatValue10 = max(floatValue9, 0.0F, 1.0F);
                float floatValue11 = floatValue4 * (floatValue8 * floatValue10);
                int index2 = 28 + index * 8;
                arr2[index2] = (float) (circle.vec3D.x - vec3d.x);
                arr2[index2 + 1] = (float) (circle.vec3D.y - vec3d.y);
                arr2[index2 + 2] = (float) (circle.vec3D.z - vec3d.z);
                arr2[index2 + 3] = amount2 * floatValue2;
                arr2[index2 + 4] = floatValue3;
                arr2[index2 + 5] = floatValue11;
                arr2[index2 + 6] = floatValue2;
                arr2[index2 + 7] = (floatValue8 * floatValue10);
                if (flag3) {
                  int intValue2 = 156 + index * 4 * 4;
                  if (flag5) {
                    acceptAmountArray(arr2, intValue2, intValue);
                    int intValue3 = intValue2 + 4;
                    acceptAmountArray(arr2, intValue3, intValue);
                    intValue3 = intValue2 + 8;
                    acceptAmountArray(arr2, intValue3, intValue);
                    intValue3 = intValue2 + 12;
                    acceptAmountArray(arr2, intValue3, intValue);
                  } else {
                    int intValue7 = (int) floatValue6;
                    int countForColorModeSetting =
                        this.computeCountForColorModeSetting(intValue7, 1.0F);
                    acceptAmountArray(arr2, intValue2, countForColorModeSetting);
                    JumpCircleModule jumpCircleModule = this;
                    int countForColorModeSetting2 =
                        this.computeCountForColorModeSetting((90 + intValue7), 1.0F);
                    acceptAmountArray(arr2, (intValue2 + 4), countForColorModeSetting2);
                    jumpCircleModule = this;
                    int countForColorModeSetting3 =
                        this.computeCountForColorModeSetting((180 + intValue7), 1.0F);
                    acceptAmountArray(arr2, (intValue2 + 8), countForColorModeSetting3);
                    jumpCircleModule = this;
                    int countForColorModeSetting4 =
                        this.computeCountForColorModeSetting((270 + intValue7), 1.0F);
                    acceptAmountArray(arr2, (intValue2 + 12), countForColorModeSetting4);
                  }
                }
                floatValue6 += 45.0F * (1.0F - amount);
                index++;
              }
            }
          }
          if (index == 0) {
            return;
          }
          arr2[0] = index;
          arr2[1] = floatValue5;
          arr2[2] = (float) (longValue % 100000L) / 1000.0F;
          float floatValue12;
          if (this.turbulenceSetting.getValue()) {
            floatValue12 = 0.01F * this.turbulenceStrengthSetting.getFloat();
          } else {
            floatValue12 = 0.0F;
          }
          arr2[3] = floatValue12;
          if (flag) {
            float floatValue13 = this.tintStrengthSetting.getFloat() / 100.0F;
            floatValue12 = max(floatValue13, 0.0F, 1.0F);
          } else {
            floatValue12 = 0.0F;
          }
          arr2[4] = floatValue12;
          float floatValue14 = 1.0F + this.saturationSetting.getFloat();
          arr2[5] = max(floatValue14, 0.0F, 2.0F);
          arr2[6] = flag2 ? 1.0F : 0.0F;
          arr2[7] = 0.6F;
          float floatValue15 = this.glowHeightSetting.getFloat() / 100.0F;
          arr2[8] = max(floatValue15, 0.05F, 5.0F);
          float floatValue16 = this.glowWidthSetting.getFloat() / 100.0F;
          arr2[9] = max(floatValue16, 0.05F, 5.0F);
          float floatValue17 = this.glowTintSetting.getFloat() / 100.0F;
          arr2[10] = max(floatValue17, 0.0F, 1.0F);
          float floatValue18 = this.glowOpacitySetting.getFloat() / 100.0F;
          arr2[11] = max(floatValue18, 0.0F, 1.0F);
          this.matrix4F.get(arr2, 12);
          return;
        }
        return;
      }
    }
  }

  private boolean matchesState() {
    return true;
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

  private static int computeCount() {
    float floatValue = (MathHelper.sin((float) System.currentTimeMillis() / 520.0F) + 1.0F) / 2.0F;
    return GlStateSnapshot.computeCount(COUNT, rGBCount, floatValue);
  }

  private boolean canColor() {
    if (!this.colorModeSetting.is("Custom")) {
      return false;
    }
    if (!this.secondColorSetting.getValue()) {
      return true;
    }
    int color = this.primaryColorSetting.getColor();
    return color == this.color2Setting.getColor();
  }

  private void getEntityPos(Entity entity) {
    if (entity != null) {
      long updatedAtMillis2 = System.currentTimeMillis();
      if (updatedAtMillis2 - this.updatedAtMillis >= 150L) {
        this.updatedAtMillis = updatedAtMillis2;
        Vec3d vec3d = entity.getEntityPos().add(0.0, 0.05, 0.0);
        double z = vec3d.z;
        double y2 = vec3d.y;
        double x = vec3d.x;
        if (isFinite(x, y2, z)) {
          this.circles.add(new JumpCircleModule.Circle(vec3d));
        }
      }
    }
  }

  private static boolean isFinite(double doubleValue, double doubleValue2, double doubleValue3) {
    if (isFinite(doubleValue)) {
      if (isFinite(doubleValue2)) {
        if (isFinite(doubleValue3)) {
          return true;
        }
      }
    }
    return false;
  }

  private static boolean isFinite(double doubleValue) {
    return Double.isFinite(doubleValue) && Math.abs(doubleValue) <= 3.0E7;
  }

  public static class Circle {
    public final Vec3d vec3D;
    public final long updatedAtMillis;

    public Circle(Vec3d vec3D2) {
      this.vec3D = vec3D2;
      this.updatedAtMillis = System.currentTimeMillis();
    }

    public float computeAmount(float floatValue) {
      long longValue = System.currentTimeMillis() - this.updatedAtMillis;
      return (float) longValue / floatValue;
    }
  }
}
