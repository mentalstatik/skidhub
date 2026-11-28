package water.client.internal;

import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.textures.GpuTextureView;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.util.Window;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL11;

public class Immediate2D {
  private static final List<Runnable> RUNNABLES = new ArrayList<>();
  private static boolean enabled = false;
  private static int count;
  private static int primaryCount;
  private static int secondaryCount;
  private static int tertiaryCount;
  private static int x;
  private static int y;
  private static int width;
  private static int height;
  private static String[] stringArray;

  public static int getWindow() {
    Window window = MinecraftClient.getInstance().getWindow();
    return (int) Math.ceil(window.getWidth() / 1.0);
  }

  public static int getWindowAndHeight() {
    Window window = MinecraftClient.getInstance().getWindow();
    return (int) Math.ceil(window.getHeight() / 1.0);
  }

  public static float getWindowAndScaleFactor() {
    Window window = MinecraftClient.getInstance().getWindow();
    int scaleFactor = window.getScaleFactor();
    return scaleFactor / 1.0F;
  }

  public static float getWindow(float floatValue) {
    return floatValue * getWindowAndScaleFactor();
  }

  public static float getWindowWithAmount(float floatValue) {
    return floatValue * getWindowAndScaleFactor();
  }

  public static float getWindowAndWindowAndScaleFactor(float floatValue) {
    return floatValue * getWindowAndScaleFactor();
  }

  public static Matrix4f ortho() {
    return new Matrix4f().ortho(0.0F, getWindow(), getWindowAndHeight(), 0.0F, -1000.0F, 1000.0F);
  }

  public static Matrix4f mul(DrawContext drawContext) {
    Window window = MinecraftClient.getInstance().getWindow();
    Matrix3x2fStack matrices = drawContext.getMatrices();
    return new Matrix4f()
        .ortho(0.0F, window.getScaledWidth(), window.getScaledHeight(), 0.0F, -1000.0F, 1000.0F)
        .mul(
            new Matrix4f(
                matrices.m00,
                matrices.m01,
                0.0F,
                0.0F,
                matrices.m10,
                matrices.m11,
                0.0F,
                0.0F,
                0.0F,
                0.0F,
                1.0F,
                0.0F,
                matrices.m20,
                matrices.m21,
                0.0F,
                1.0F));
  }

  public static boolean matchesState() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance.currentScreen != null && !(instance.currentScreen instanceof ChatScreen);
  }

  public static void drawRoundedRect(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    Matrix4f matrix4f = mul(drawContext);
    drawRoundedRect(
        matrix4f, floatValue, floatValue2, floatValue3, floatValue4, floatValue5, intValue);
  }

  public static void drawRoundedRect(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      boolean flag,
      int... intValues) {
    drawRoundedRect(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        flag,
        intValues);
  }

  public static void drawRoundedRect(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int... intValues) {
    drawRoundedRect(
        mul(drawContext),
        floatValue,
        floatValue2,
        420.0F,
        44.0F,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        false,
        intValues);
  }

  public static void drawRoundedRect(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    drawRoundedRect(
        matrix4f,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        false,
        intValue);
  }

  public static void drawRoundedRect(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      boolean flag,
      int... intValues) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            Rectangle2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                floatValue7,
                floatValue8,
                intValues);
          });
    } else {
      Rectangle2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          intValues);
    }
  }

  public static void drawRoundedRect(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      boolean flag,
      int... intValues) {
    drawRoundedRect(
        matrix4f,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        flag,
        intValues);
  }

  public static void drawOutline(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue) {
    drawOutline(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue6,
        intValue,
        false);
  }

  public static void drawOutline(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue,
      boolean flag) {
    drawOutline(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        intValue,
        flag);
  }

  public static void drawOutline(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      boolean flag,
      int... intValues) {
    drawOutline(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue6,
        flag,
        intValues);
  }

  public static void drawOutline(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      boolean flag,
      int... intValues) {
    drawOutline(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        floatValue9,
        flag,
        intValues);
  }

  public static void drawOutline(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue,
      boolean flag) {
    drawOutline(
        matrix4f,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue6,
        intValue,
        flag);
  }

  public static void drawOutline(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      int intValue,
      boolean flag) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            int[] intValues = new int[] {intValue};
            Outline2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                floatValue7,
                floatValue8,
                floatValue9,
                intValues);
          });
    } else {
      int[] intValues2 = new int[] {intValue};
      Outline2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          floatValue9,
          intValues2);
    }
  }

  public static void drawOutline(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      boolean flag,
      int... intValues) {
    drawOutline(
        matrix4f,
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue6,
        flag,
        intValues);
  }

  public static void drawOutline(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      boolean flag,
      int... intValues) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            Outline2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                floatValue7,
                floatValue8,
                floatValue9,
                intValues);
          });
    } else {
      Outline2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          floatValue9,
          intValues);
    }
  }

  public static void drawBlur(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      boolean flag) {
    Matrix4f matrix4f = mul(drawContext);
    if (flag) {
      RUNNABLES.add(
          () -> {
            KawaseBlur.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6);
          });
    } else {
      KawaseBlur.draw(
          matrix4f, floatValue, floatValue2, floatValue3, floatValue4, floatValue5, floatValue6);
    }
  }

  public static void drawArc(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue,
      boolean flag) {
    drawArc(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        intValue,
        flag);
  }

  public static void drawArc(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      boolean flag,
      int... intValues) {
    drawArc(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        flag,
        intValues);
  }

  public static void drawArc(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue,
      boolean flag) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            int[] intValues = new int[] {intValue};
            Arc2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                intValues);
          });
    } else {
      int[] intValues2 = new int[] {intValue};
      Arc2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          intValues2);
    }
  }

  public static void drawArc(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      boolean flag,
      int... intValues) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            Arc2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                intValues);
          });
    } else {
      Arc2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          intValues);
    }
  }

  public static void applyImmediate2D(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue,
      int intValue2,
      boolean flag) {
    arcOutline(
        mul(drawContext),
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        intValue,
        intValue2,
        flag);
  }

  public static void arcOutline(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue,
      int intValue2,
      boolean flag) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            ArcOutline2D.draw(
                matrix4f,
                floatValue,
                floatValue2,
                floatValue3,
                floatValue4,
                floatValue5,
                floatValue6,
                floatValue7,
                intValue,
                intValue2);
          });
    } else {
      ArcOutline2D.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          intValue,
          intValue2);
    }
  }

  public static void drawTexture(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      Identifier id,
      int intValue,
      float floatValue4,
      boolean flag) {
    drawTexture(
        mul(drawContext), floatValue, floatValue2, floatValue3, id, intValue, floatValue4, flag);
  }

  public static void drawTexture(
      Matrix4f matrix4f,
      float floatValue,
      float floatValue2,
      float floatValue3,
      Identifier id,
      int intValue,
      float floatValue4,
      boolean flag) {
    MinecraftClient instance = MinecraftClient.getInstance();
    AbstractTexture texture = instance.getTextureManager().getTexture(id);
    if (texture != null) {
      if (flag) {
        RUNNABLES.add(
            () -> {
              GpuTextureView glTextureView = texture.getGlTextureView();
              Texture2D.draw(
                  matrix4f,
                  floatValue,
                  floatValue2,
                  floatValue3,
                  glTextureView,
                  intValue,
                  floatValue4);
            });
        return;
      }
      GpuTextureView glTextureView2 = texture.getGlTextureView();
      Texture2D.draw(
          matrix4f, floatValue, floatValue2, floatValue3, glTextureView2, intValue, floatValue4);
    }
  }

  public static void drawLiquidGlass(
      DrawContext drawContext,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue,
      boolean flag) {
    Matrix4f matrix4f = mul(drawContext);
    float[] floatValues =
        new float[] {
          floatValue7 * floatValue5 / 2.0F,
          floatValue7 * floatValue5 / 2.0F,
          floatValue7 * floatValue5 / 2.0F,
          floatValue7 * floatValue5 / 2.0F
        };
    float floatValue8 = (intValue >> 24 & 0xFF) / 255.0F;
    float floatValue9 = floatValue4 == 240.0F ? 100.0F : 50.0F;
    int intValue2 = intValue | 0xFF000000;
    float floatValue10 = floatValue6;
    if (flag) {
      float floatValue11 = floatValue5;
      float floatValue12 = floatValue4;
      float floatValue13 = floatValue3;
      float floatValue14 = floatValue2;
      float floatValue15 = floatValue;
      RUNNABLES.add(
          () -> {
            LiquidGlass.draw(
                matrix4f,
                floatValue15,
                floatValue14,
                floatValue13,
                floatValue12,
                floatValues,
                floatValue8,
                floatValue9,
                intValue2,
                floatValue10,
                floatValue11);
          });
    } else {
      LiquidGlass.draw(
          matrix4f,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValues,
          floatValue8,
          floatValue9,
          intValue2,
          floatValue10,
          floatValue5);
    }
  }

  public static void applyImmediate2D(Runnable runnable) {
    RUNNABLES.add(runnable);
  }

  public static void disable(DrawContext drawContext) {
    if (!RUNNABLES.isEmpty()) {
      GL11.glDisable(2929);
      RUNNABLES.forEach(Runnable::run);
      RUNNABLES.clear();
      GL11.glEnable(2929);
      enabled = false;
      GlStateManager._disableScissorTest();
    }
  }

  public static void clear() {
    RUNNABLES.clear();
  }

  public static boolean matchesStateForRUNNABLES() {
    return !RUNNABLES.isEmpty();
  }

  public static void setScissor(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, boolean flag) {
    if (flag) {
      float floatValue5 = floatValue4;
      float floatValue6 = floatValue3;
      float floatValue7 = floatValue2;
      float floatValue8 = floatValue;
      RUNNABLES.add(
          () -> {
            getWindow(floatValue8, floatValue7, floatValue6, floatValue5);
          });
    } else {
      getWindow(floatValue, floatValue2, floatValue3, floatValue4);
    }
  }

  private static void getWindow(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    Window window = MinecraftClient.getInstance().getWindow();
    double scaleFactor = window.getScaleFactor();
    int framebufferWidth = window.getFramebufferWidth();
    int framebufferHeight = window.getFramebufferHeight();
    enabled = true;
    count = (int) floatValue;
    primaryCount = (int) floatValue2;
    secondaryCount = (int) floatValue3;
    tertiaryCount = (int) floatValue4;
    int intValue = (int) Math.round(count * scaleFactor);
    int intValue2 = (int) Math.round(primaryCount * scaleFactor);
    int intValue3 = (int) Math.round(secondaryCount * scaleFactor);
    int intValue4 = (int) Math.round(tertiaryCount * scaleFactor);
    int x2 = Math.max(0, intValue);
    int y2 = Math.max(0, (framebufferHeight - (intValue2 + intValue4)));
    int intValue5 = Math.min(framebufferWidth, intValue + intValue3);
    int intValue6 =
        Math.min(framebufferHeight, (framebufferHeight - (intValue2 + intValue4)) + intValue4);
    int width2 = Math.max(0, intValue5 - x2);
    int height2 = Math.max(0, intValue6 - y2);
    if (width2 != 0 && height2 != 0) {
      x = x2;
      y = y2;
      width = width2;
      height = height2;
      GlStateManager._enableScissorTest();
      GlStateManager._scissorBox(x2, y2, width2, height2);
    } else {
      enabled = false;
      GlStateManager._disableScissorTest();
    }
  }

  public static void enableScissor(RenderPass renderPass) {
    if (enabled) {
      renderPass.enableScissor(x, y, width, height);
    }
  }

  public static void clearScissor(boolean flag) {
    if (flag) {
      RUNNABLES.add(
          () -> {
            enabled = false;
            GlStateManager._disableScissorTest();
          });
    } else {
      enabled = false;
      GlStateManager._disableScissorTest();
    }
  }

  public static boolean matchesStateForImmediate2D() {
    MinecraftClient instance = MinecraftClient.getInstance();
    return instance.currentScreen == null || instance.currentScreen instanceof ChatScreen;
  }

  public static void getWindow(DrawContext drawContext) {
    Window window = MinecraftClient.getInstance().getWindow();
    double scaleFactor = window.getScaleFactor();
    drawContext.getMatrices().scale((float) (1.0 / scaleFactor), (float) (1.0 / scaleFactor));
  }

  public static void getWindowWithDrawContext(DrawContext drawContext) {
    Window window = MinecraftClient.getInstance().getWindow();
    double scaleFactor = window.getScaleFactor();
    drawContext.getMatrices().scale((float) scaleFactor, (float) scaleFactor);
  }

  public static int computeCount(int intValue, float floatValue) {
    float floatValue2 = (intValue >> 16 & 0xFF) / 255.0F;
    float floatValue3 = (intValue >> 8 & 0xFF) / 255.0F;
    float floatValue4 = (intValue & 0xFF) / 255.0F;
    floatValue2 = Math.min(floatValue2 * floatValue, 1.0F);
    floatValue3 = Math.min(floatValue3 * floatValue, 1.0F);
    floatValue4 = Math.min(floatValue4 * floatValue, 1.0F);
    int intValue2 = (int) (floatValue2 * 255.0F);
    int intValue3 = (int) (floatValue3 * 255.0F);
    int intValue4 = (int) (floatValue4 * 255.0F);
    return (intValue & 0xFF000000) | intValue2 << 16 | intValue3 << 8 | intValue4;
  }

  public static int computeCount(int intValue, int intValue2, float floatValue) {
    int intValue3 =
        (int)
            ((intValue >> 24 & 0xFF)
                + ((intValue2 >> 24 & 0xFF) - (intValue >> 24 & 0xFF)) * floatValue);
    int intValue4 =
        (int)
            ((intValue >> 16 & 0xFF)
                + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * floatValue);
    int intValue5 =
        (int)
            ((intValue >> 8 & 0xFF)
                + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * floatValue);
    int intValue6 =
        (int) ((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * floatValue);
    return intValue3 << 24 | intValue4 << 16 | intValue5 << 8 | intValue6;
  }

  public static String[] getStringArray() {
    return stringArray;
  }

  public static void ensureInitialized() {}
}
