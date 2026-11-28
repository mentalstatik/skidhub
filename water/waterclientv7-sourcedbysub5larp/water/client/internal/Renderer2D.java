package water.client.internal;

import com.mojang.blaze3d.opengl.GlStateManager;
import dev.wateroffline.OfflineReflection;
import java.awt.Color;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.BufferBuilder;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Quaternionf;
import org.joml.Vector2d;
import org.joml.Vector3f;
import org.lwjgl.opengl.GL11;
import water.client.module.FeatureModule;

@Environment(EnvType.CLIENT)
public final class Renderer2D {
  private final GlRenderBackend glRenderBackend;
  private final ArrayDeque<Renderer2D.ClipArea> clipAreas = new ArrayDeque<>();
  private final ArrayDeque<Float> floatValues = new ArrayDeque<>();
  private final MatrixStack2D matrixStack2D = new MatrixStack2D();
  private Map<String, MsdfLayout> msdfLayoutsByString = new HashMap<>();
  private final BackendShapes backendShapes;
  private boolean enabled = false;
  private int w = 0;
  private int h = 0;
  private boolean primaryEnabled = false;
  private float amount = 0.0F;
  private int count = 0;
  private int primaryCount = 0;
  private boolean secondaryEnabled = false;
  private float primaryAmount = 0.0F;
  private int secondaryCount = 0;
  private int tertiaryCount = 0;
  private int quaternaryCount = 0;
  private int quinaryCount = 0;
  private static MinecraftClient instance;

  private static MinecraftClient getMinecraftClient() {
    if (instance == null) {
      instance = MinecraftClient.getInstance();
    }
    return instance;
  }

  public Renderer2D(GlRenderBackend glRenderBackend2) {
    if (glRenderBackend2 == null) {
      throw new IllegalArgumentException("GlBackend cannot be null");
    }
    this.glRenderBackend = glRenderBackend2;
    this.backendShapes = new BackendShapes(glRenderBackend2);
    this.clearForFloatValues();
  }

  public void clear(int w2, int h2) {
    FontRegistry.getSettings();
    if (w2 > 0 && h2 > 0) {
      if (this.enabled) {
        this.clear();
      }
      try {
        this.enabled = true;
        this.w = w2;
        this.h = h2;
        this.primaryEnabled = false;
        this.amount = 0.0F;
        this.count = 0;
        this.primaryCount = 0;
        this.secondaryEnabled = false;
        this.primaryAmount = 0.0F;
        this.secondaryCount = 0;
        this.tertiaryCount = 0;
        this.quaternaryCount = 0;
        this.quinaryCount = 0;
        if (this.glRenderBackend != null) {
          RenderProfiler.getINSTANCE().updateUpdatedAtNanos(w2, h2);
          this.glRenderBackend.clear(w2, h2);
          this.glRenderBackend.updateSecondaryEnabled(false);
        }
        this.clipAreas.clear();
        this.matrixStack2D.clear();
        this.clearForFloatValues();
      } catch (Exception failure) {
        this.enabled = false;
        System.err.println("Error in Renderer2D.begin(): " + failure.getMessage());
        failure.printStackTrace();
        throw new RuntimeException("Failed to begin render frame", failure);
      }
    } else {
      throw new IllegalArgumentException(
          "Width and height must be positive, got: " + w2 + "x" + h2);
    }
  }

  private void clear() {
    try {
      if (this.backendShapes != null) {
        this.backendShapes.bindBuffer();
      }
      if (this.glRenderBackend != null) {
        this.glRenderBackend.clearAndBindBuffer();
      }
      RenderProfiler.getINSTANCE().resetUpdatedAtNanos();
    } catch (Exception failure) {
    } finally {
      this.enabled = false;
      this.w = 0;
      this.h = 0;
      this.primaryEnabled = false;
      this.amount = 0.0F;
      this.count = 0;
      this.primaryCount = 0;
      this.secondaryEnabled = false;
      this.primaryAmount = 0.0F;
      this.secondaryCount = 0;
      this.tertiaryCount = 0;
      this.quaternaryCount = 0;
      this.quinaryCount = 0;
      this.clipAreas.clear();
      this.matrixStack2D.clear();
      this.clearForFloatValues();
    }
  }

  private void primaryApplyRenderer2D() {
    if (!this.enabled) {
      throw new IllegalStateException("begin() must be called before issuing draw commands");
    }
    if (this.glRenderBackend == null) {
      throw new IllegalStateException("Renderer2D backend is null - initialization failed");
    }
    if (this.backendShapes == null) {
      throw new IllegalStateException("Renderer2D batcher is null - initialization failed");
    }
  }

  public void applyRenderer2D(
      float floatValue, float floatValue2, float floatValue3, float floatValue4, int intValue) {
    this.primaryApplyRenderer2D();
    this.backendShapes.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        this.getAmount(intValue),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        intValue);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue) {
    this.primaryApplyRenderer2D();
    float[] floatValues2 = computeAmountArray(floatValue5, floatValue6, floatValue7, floatValue8);
    isFinite(floatValue3, floatValue4, floatValues2);
    float floatValue9 = floatValues2[0];
    float floatValue10 = floatValues2[1];
    float floatValue11 = floatValues2[2];
    float floatValue12 = floatValues2[3];
    this.backendShapes.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        this.getAmount(intValue),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      int intValue, float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.applyRenderer2D(
        intValue, floatValue, floatValue2, floatValue3, floatValue4, -1, true, false);
  }

  public void applyRenderer2D(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2) {
    this.applyRenderer2D(
        intValue, floatValue, floatValue2, floatValue3, floatValue4, intValue2, true, false);
  }

  public void applyRenderer2DWithCountAmountAmount(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2) {
    this.applyRenderer2D(
        intValue, floatValue, floatValue2, floatValue3, floatValue4, intValue2, false, false);
  }

  public void applyRenderer2D(int intValue, float floatValue, float floatValue2) {
    this.applyRenderer2D(intValue, 0.0F, 0.0F, floatValue, floatValue2, -1, true, true);
  }

  public void applyRenderer2D(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2,
      boolean flag) {
    this.applyRenderer2D(
        intValue, floatValue, floatValue2, floatValue3, floatValue4, intValue2, flag, true);
  }

  public void applyRenderer2D(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8) {
    this.primaryApplyRenderer2D();
    if (intValue > 0) {
      this.glRenderBackend.applyGlRenderBackend(
          intValue,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          this.getAmount(-1),
          this.matrixStack2D.peek(),
          false);
    }
  }

  public void applyRenderer2D(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9) {
    this.primaryApplyRenderer2D();
    if (intValue > 0) {
      GlRenderBackend glRenderBackend2 = this.glRenderBackend;
      int amount2 = this.getAmount(-1);
      float[] floatValues2 = this.matrixStack2D.peek();
      glRenderBackend2.applyGlRenderBackendAndClear(
          intValue,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          floatValue5,
          floatValue6,
          floatValue7,
          floatValue8,
          floatValue9,
          amount2,
          floatValues2);
    }
  }

  private void applyRenderer2D(
      int intValue,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue2,
      boolean flag,
      boolean flag2) {
    this.primaryApplyRenderer2D();
    if (intValue > 0) {
      this.glRenderBackend.applyGlRenderBackend(
          intValue,
          floatValue,
          floatValue2,
          floatValue3,
          floatValue4,
          0.0F,
          (flag ? 1.0F : 0.0F),
          1.0F,
          (flag ? 0.0F : 1.0F),
          this.getAmount(intValue2),
          this.matrixStack2D.peek(),
          flag2);
    }
  }

  public void clearForBackendShapes() {
    if (this.enabled) {
      try {
        if (this.backendShapes != null) {
          this.backendShapes.bindBuffer();
        }
        if (this.glRenderBackend != null) {
          this.glRenderBackend.clearAndBindBuffer();
        }
        RenderProfiler.getINSTANCE().resetUpdatedAtNanos();
      } catch (Exception failure) {
        System.err.println("Error in Renderer2D.end(): " + failure.getMessage());
        failure.printStackTrace();
      } finally {
        this.enabled = false;
        this.w = 0;
        this.h = 0;
        this.primaryEnabled = false;
        this.amount = 0.0F;
        this.count = 0;
        this.primaryCount = 0;
        this.secondaryEnabled = false;
        this.primaryAmount = 0.0F;
        this.secondaryCount = 0;
        this.tertiaryCount = 0;
        this.quaternaryCount = 0;
        this.quinaryCount = 0;
        this.clipAreas.clear();
        this.matrixStack2D.clear();
        this.clearForFloatValues();
      }
    }
  }

  public void applyRenderer2D() {
    this.primaryApplyRenderer2D();
    this.backendShapes.bindBuffer();
  }

  public void applyRenderer2D(int rainGradient, int rainGradient2, int intValue, int intValue2) {
    this.applyRenderer2D(rainGradient, rainGradient2, intValue, intValue2, 0.0F, 0.0F, 0.0F, 0.0F);
  }

  public void applyRenderer2D(
      float rainGradient,
      float rainGradient2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    this.primaryApplyRenderer2D();
    Renderer2D.ClipArea finite =
        Renderer2D.ClipArea.isFinite(
            rainGradient,
            rainGradient2,
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue5,
            floatValue6,
            this.matrixStack2D.peek());
    Renderer2D.ClipArea clipArea;
    if (this.clipAreas.isEmpty()) {
      clipArea = finite;
    } else {
      Renderer2D.ClipArea clipArea2 = this.clipAreas.peek();
      clipArea = Renderer2D.ClipArea.matchesCount(clipArea2, finite);
    }
    this.clipAreas.push(clipArea);
    this.updateSecondaryEnabled(clipArea);
  }

  public void applyRenderer2DForClipAreas() {
    this.primaryApplyRenderer2D();
    if (!this.clipAreas.isEmpty()) {
      this.clipAreas.pop();
      if (this.clipAreas.isEmpty()) {
        this.glRenderBackend.updateSecondaryEnabled(false);
      } else {
        Object value2 = this.clipAreas.peek();
        Renderer2D.ClipArea clipArea = (Renderer2D.ClipArea) value2;
        this.updateSecondaryEnabled(clipArea);
      }
    }
  }

  private void updateSecondaryEnabled(Renderer2D.ClipArea clipArea) {
    if (clipArea == null) {
      this.glRenderBackend.updateSecondaryEnabled(false);
    } else {
      this.glRenderBackend.updateSecondaryEnabled(true);
      this.glRenderBackend.updateCount(
          clipArea.x(),
          clipArea.y(),
          clipArea.w(),
          clipArea.h(),
          clipArea.roundTopLeft(),
          clipArea.roundTopRight(),
          clipArea.roundBottomRight(),
          clipArea.roundBottomLeft());
    }
  }

  public void applyRenderer2D(
      float index,
      float index2,
      float floatValue,
      float floatValue2,
      int intValue,
      float floatValue3) {
    this.primaryApplyRenderer2D();
    index--;
    index2--;
    floatValue += 2.0F;
    floatValue2 += 2.0F;
    this.backendShapes.applyGlRenderBackend(
        index,
        index2,
        floatValue,
        floatValue2,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        this.getAmount(intValue),
        Math.max(1.0F, floatValue3),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      float floatValue6) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        intValue,
        floatValue6);
  }

  public void applyRenderer2D(
      float index,
      float index2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      int intValue,
      float floatValue7) {
    this.primaryApplyRenderer2D();
    float[] floatValues2 = computeAmountArray(floatValue3, floatValue4, floatValue5, floatValue6);
    index--;
    index2--;
    floatValue += 2.0F;
    floatValue2 += 2.0F;
    isFinite(floatValue, floatValue2, floatValues2);
    float floatValue10 = floatValues2[0];
    float floatValue11 = floatValues2[1];
    float floatValue12 = floatValues2[2];
    float floatValue13 = floatValues2[3];
    this.backendShapes.applyGlRenderBackend(
        index,
        index2,
        floatValue,
        floatValue2,
        floatValue10,
        floatValue11,
        floatValue12,
        floatValue13,
        this.getAmount(intValue),
        Math.max(1.0F, floatValue7),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this.primaryApplyRenderer2D();
    BackendShapes backendShapes2 = this.backendShapes;
    int amount2 = this.getAmount(intValue);
    int amount3 = this.getAmount(intValue2);
    int amount4 = this.getAmount(intValue3);
    backendShapes2.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        0.0F,
        0.0F,
        0.0F,
        0.0F,
        amount2,
        amount3,
        amount4,
        this.getAmount(intValue4),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        intValue,
        intValue2,
        intValue3,
        intValue4);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2,
      int intValue3,
      int intValue4) {
    this.primaryApplyRenderer2D();
    float[] floatValues2 = computeAmountArray(floatValue5, floatValue6, floatValue7, floatValue8);
    isFinite(floatValue3, floatValue4, floatValues2);
    BackendShapes backendShapes2 = this.backendShapes;
    float floatValue9 = floatValues2[0];
    float floatValue10 = floatValues2[1];
    float floatValue11 = floatValues2[2];
    float floatValue12 = floatValues2[3];
    int amount2 = this.getAmount(intValue);
    int amount3 = this.getAmount(intValue2);
    int amount4 = this.getAmount(intValue3);
    backendShapes2.applyGlRenderBackend(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue9,
        floatValue10,
        floatValue11,
        floatValue12,
        amount2,
        amount3,
        amount4,
        this.getAmount(intValue4),
        this.matrixStack2D.peek());
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue2,
        intValue2,
        intValue);
  }

  public void applyRenderer2D(
      float floatValue, float floatValue2, float floatValue3, int intValue, int intValue2) {
    this.applyRenderer2D(
        floatValue, floatValue2, floatValue3, 7.0F, 3.5F, intValue, intValue2, intValue2, intValue);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue,
      int intValue2) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        40.64F,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        intValue,
        intValue2,
        intValue2,
        intValue);
  }

  public void applyRenderer2DWithAmountAmountAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      int intValue,
      int intValue2) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        intValue,
        intValue,
        intValue2,
        intValue2);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      int intValue,
      int intValue2) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        intValue,
        intValue,
        intValue2,
        intValue2);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      int intValue,
      int intValue2) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue6,
        floatValue7,
        floatValue8,
        intValue,
        intValue,
        intValue2,
        intValue2);
  }

  public void applyRenderer2D(
      float floatValue, float floatValue2, float floatValue3, int intValue) {
    this.primaryApplyRenderer2D();
    BackendShapes backendShapes2 = this.backendShapes;
    int amount2 = this.getAmount(intValue);
    float[] floatValues2 = this.matrixStack2D.peek();
    backendShapes2.applyGlRenderBackend(
        floatValue, floatValue2, floatValue3, amount2, floatValues2);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      int intValue) {
    this.applyRenderer2D(
        floatValue,
        floatValue2,
        floatValue3,
        floatValue4,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue5,
        floatValue6,
        floatValue7,
        intValue);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9,
      float floatValue10,
      int intValue) {
    this.primaryApplyRenderer2D();
    if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      float rainGradient = Math.max(0.0F, floatValue9);
      float floatValue11 = Math.max(0.0F, floatValue10);
      if (!(rainGradient <= 0.0F) || !(floatValue11 <= 0.0F)) {
        float[] floatValues2 =
            computeAmountArray(floatValue5, floatValue6, floatValue7, floatValue8);
        isFinite(floatValue3, floatValue4, floatValues2);
        float floatValue12 = floatValues2[0];
        float floatValue13 = floatValues2[1];
        float floatValue14 = floatValues2[2];
        float floatValue15 = floatValues2[3];
        this.glRenderBackend.applyGlRenderBackend(
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            floatValue12,
            floatValue13,
            floatValue14,
            floatValue15,
            rainGradient,
            floatValue11,
            this.getAmount(intValue),
            this.matrixStack2D.peek());
      }
    }
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    this.applyRenderer2D(floatValue, floatValue2, floatValue3, floatValue4, floatValue5, 1.0F);
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6) {
    this.primaryApplyRenderer2D();
    if (this.primaryEnabled) {
      float floatValue7 = computeAmount(floatValue6) * this.getAmount();
      if (!(floatValue7 <= 1.0E-4F)) {
        this.glRenderBackend.applyGlRenderBackend(
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            Math.max(0.0F, floatValue5),
            floatValue7,
            this.matrixStack2D.peek());
      }
    }
  }

  public void applyRenderer2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5,
      float floatValue6,
      float floatValue7,
      float floatValue8,
      float floatValue9) {
    this.primaryApplyRenderer2D();
    if (this.primaryEnabled) {
      float floatValue10 = computeAmount(floatValue9) * this.getAmount();
      if (!(floatValue10 <= 1.0E-4F)) {
        this.glRenderBackend.applyGlRenderBackend(
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            Math.max(0.0F, floatValue5),
            Math.max(0.0F, floatValue6),
            Math.max(0.0F, floatValue7),
            Math.max(0.0F, floatValue8),
            floatValue10,
            this.matrixStack2D.peek());
      }
    }
  }

  public void applyRenderer2DWithAmountAmountAmount(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    this.applyRenderer2DForMatrixStack2D(
        floatValue, floatValue2, floatValue3, floatValue4, floatValue5);
  }

  public void applyRenderer2DForMatrixStack2D(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    this.primaryApplyRenderer2D();
    if (this.secondaryEnabled) {
      float floatValue6 = computeAmount(1.0F) * this.getAmount();
      if (!(floatValue6 <= 1.0E-4F)) {
        this.glRenderBackend.applyGlRenderBackend(
            floatValue,
            floatValue2,
            floatValue3,
            floatValue4,
            Math.max(0.0F, floatValue5),
            floatValue6,
            this.matrixStack2D.peek(),
            this.secondaryCount,
            this.tertiaryCount,
            this.quaternaryCount,
            this.quinaryCount);
      }
    }
  }

  public void applyRenderer2DForGlRenderBackend() {
    this.primaryApplyRenderer2D();
    int w2 = this.w;
    int h2 = this.h;
    if (w2 > 0 && h2 > 0) {
      float rainGradient = Math.max(0.5F, 23.0F);
      boolean flag =
          this.primaryEnabled
              && this.count == w2
              && this.primaryCount == h2
              && Math.abs(this.amount - rainGradient) <= 0.05F;
      if (!flag) {
        this.glRenderBackend.getAmount(w2, h2, rainGradient);
        this.primaryEnabled = true;
        this.amount = rainGradient;
        this.count = w2;
        this.primaryCount = h2;
      }
    } else {
      this.primaryEnabled = false;
      this.count = 0;
      this.primaryCount = 0;
    }
  }

  public static void applyRenderer2D(boolean flag) {
    if (flag) {
      GlStateManager._enableBlend();
      GL11.glBlendFunc(770, 771);
      GlStateManager._disableCull();
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
      GlStateManager._colorMask(true, true, true, true);
    } else {
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._enableBlend();
    }
  }

  public static void applyRenderer2DWithEnabled(boolean flag) {
    if (flag) {
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._blendFuncSeparate(770, 771, 1, 0);
      GlStateManager._enableCull();
      GlStateManager._disableBlend();
    } else {
      GlStateManager._colorMask(true, true, true, true);
      GlStateManager._enableBlend();
    }
  }

  public static void acceptBufferBuilder(BufferBuilder bufferBuilder) {}

  public void applyRenderer2DForGlRenderBackend(
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4,
      float floatValue5) {
    this.primaryApplyRenderer2D();
    if (this.w <= 0 || this.h <= 0) {
      this.secondaryEnabled = false;
      this.quaternaryCount = 0;
      this.quinaryCount = 0;
    } else if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      float[] floatValues2 = this.matrixStack2D.peek();
      Renderer2D.Bounds bounds =
          computeAmount(floatValues2, floatValue, floatValue2, floatValue3, floatValue4);
      int w2 = this.w;
      float minX2 = bounds.minX;
      int secondaryCount2 = computeCount(minX2, w2);
      int h2 = this.h;
      float minY2 = bounds.minY;
      int tertiaryCount2 = computeCount(minY2, h2);
      int w3 = this.w;
      float maxX2 = bounds.maxX;
      int intValue = computeCountWithAmountCount(maxX2, w3);
      int h3 = this.h;
      float maxY2 = bounds.maxY;
      int intValue2 = computeCountWithAmountCount(maxY2, h3);
      int quaternaryCount2 = Math.max(0, intValue - secondaryCount2);
      int quinaryCount2 = Math.max(0, intValue2 - tertiaryCount2);
      if (quaternaryCount2 > 0 && quinaryCount2 > 0) {
        float rainGradient = Math.max(0.5F, floatValue5);
        boolean flag =
            this.secondaryEnabled
                && this.secondaryCount == secondaryCount2
                && this.tertiaryCount == tertiaryCount2
                && this.quaternaryCount == quaternaryCount2
                && this.quinaryCount == quinaryCount2
                && Math.abs(this.primaryAmount - rainGradient) <= 0.05F;
        if (!flag) {
          boolean enabled2 =
              this.glRenderBackend.isEnabled(
                  secondaryCount2, tertiaryCount2, quaternaryCount2, quinaryCount2, rainGradient);
          this.secondaryEnabled = enabled2;
          if (enabled2) {
            this.primaryAmount = rainGradient;
            this.secondaryCount = secondaryCount2;
            this.tertiaryCount = tertiaryCount2;
            this.quaternaryCount = quaternaryCount2;
            this.quinaryCount = quinaryCount2;
          } else {
            this.primaryAmount = 0.0F;
            this.quaternaryCount = 0;
            this.quinaryCount = 0;
          }
        }
      } else {
        this.secondaryEnabled = false;
        this.quaternaryCount = 0;
        this.quinaryCount = 0;
      }
    } else {
      this.secondaryEnabled = false;
      this.quaternaryCount = 0;
      this.quinaryCount = 0;
    }
  }

  private static int computeCount(float floatValue, int intValue) {
    int intValue2 = (int) Math.floor(floatValue);
    if (intValue2 < 0) {
      return 0;
    } else {
      return intValue2 > intValue ? intValue : intValue2;
    }
  }

  private static int computeCountWithAmountCount(float floatValue, int intValue) {
    int intValue2 = (int) Math.ceil(floatValue);
    if (intValue2 < 0) {
      return 0;
    } else {
      return intValue2 > intValue ? intValue : intValue2;
    }
  }

  private static Renderer2D.Bounds computeAmount(
      float[] floatValues2,
      float floatValue,
      float floatValue2,
      float floatValue3,
      float floatValue4) {
    float floatValue5 = floatValue + floatValue3;
    float floatValue6 = floatValue2 + floatValue4;
    float floatValue7 = computeAmount(floatValues2, floatValue, floatValue2);
    float floatValue8 =
        computeAmountWithAmountArrayAmountAmount(floatValues2, floatValue, floatValue2);
    float floatValue9 = computeAmount(floatValues2, floatValue5, floatValue2);
    float floatValue10 =
        computeAmountWithAmountArrayAmountAmount(floatValues2, floatValue5, floatValue2);
    float floatValue11 = computeAmount(floatValues2, floatValue5, floatValue6);
    float floatValue12 =
        computeAmountWithAmountArrayAmountAmount(floatValues2, floatValue5, floatValue6);
    float floatValue13 = computeAmount(floatValues2, floatValue, floatValue6);
    float floatValue14 =
        computeAmountWithAmountArrayAmountAmount(floatValues2, floatValue, floatValue6);
    float minX2 =
        Math.min(Math.min(floatValue7, floatValue9), Math.min(floatValue11, floatValue13));
    float maxX2 =
        Math.max(Math.max(floatValue7, floatValue9), Math.max(floatValue11, floatValue13));
    float minY2 =
        Math.min(Math.min(floatValue8, floatValue10), Math.min(floatValue12, floatValue14));
    float maxY2 =
        Math.max(Math.max(floatValue8, floatValue10), Math.max(floatValue12, floatValue14));
    return new Renderer2D.Bounds(minX2, minY2, maxX2, maxY2);
  }

  private static float computeAmount(float[] floatValues2, float floatValue, float floatValue2) {
    return floatValues2 != null && floatValues2.length >= 6
        ? floatValues2[0] * floatValue + floatValues2[1] * floatValue2 + floatValues2[2]
        : floatValue;
  }

  private static float computeAmountWithAmountArrayAmountAmount(
      float[] floatValues2, float floatValue, float floatValue2) {
    return floatValues2 != null && floatValues2.length >= 6
        ? floatValues2[3] * floatValue + floatValues2[4] * floatValue2 + floatValues2[5]
        : floatValue2;
  }

  public void applyRenderer2D(float[] floatValues2) {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.clear();
    this.matrixStack2D.isFinite(floatValues2);
  }

  public void applyRenderer2D(float floatValue) {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.computeAmountArray(floatValue);
  }

  public void applyRenderer2DForMatrixStack2D() {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.applyMatrixStack2DForArrayDeque();
  }

  public void applyRenderer2D(float floatValue, float floatValue2) {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.computeAmountArray(floatValue, floatValue2);
  }

  public void applyRenderer2DAndApplyMatrixStack2D() {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.applyMatrixStack2DForArrayDeque();
  }

  public void applyRenderer2DWithAmount(float floatValue) {
    this.applyRenderer2DForMatrixStack2D(floatValue, floatValue);
  }

  public void applyRenderer2DForMatrixStack2D(float floatValue, float floatValue2) {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.computeAmountArray(floatValue, floatValue2, 0.0F, 0.0F);
  }

  public void applyRenderer2DForRenderer2D(float floatValue) {
    this.applyRenderer2DWithAmountAmount(floatValue, floatValue);
  }

  public void applyRenderer2DWithAmountAmount(float floatValue, float floatValue2) {
    this.primaryApplyRenderer2D();
    if (this.w > 0 && this.h > 0) {
      this.matrixStack2D.computeAmountArray(floatValue, floatValue2, this.w * 0.5F, this.h * 0.5F);
    } else {
      throw new IllegalStateException(
          "Cannot compute frame center before begin(width, height) is called with positive"
              + " dimensions");
    }
  }

  public void applyRenderer2DForRenderer2D(float floatValue, float floatValue2) {
    this.applyRenderer2D(floatValue, floatValue, floatValue2, 0.0F);
  }

  public void applyRenderer2D(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.computeAmountArray(floatValue, floatValue2, floatValue3, floatValue4);
  }

  public void applyRenderer2DForRenderer2D() {
    this.primaryApplyRenderer2D();
    this.matrixStack2D.applyMatrixStack2DForArrayDeque();
  }

  public void applyRenderer2DForFloatValues(float floatValue) {
    this.primaryApplyRenderer2D();
    float amount2 = this.getAmount();
    float floatValue2 = computeAmount(floatValue);
    this.floatValues.push(amount2 * floatValue2);
  }

  public void applyRenderer2DForFloatValues() {
    this.primaryApplyRenderer2D();
    if (this.floatValues.size() > 1) {
      this.floatValues.pop();
    }
  }

  public void applyRenderer2D(String val$block, MsdfLayout msdfLayout) {
    if (msdfLayout != null) {
      this.msdfLayoutsByString.put(val$block, msdfLayout);
    }
  }

  public void applyRenderer2D(FontObject fontObject, MsdfLayout msdfLayout) {
    this.msdfLayoutsByString.put(fontObject.msdfFont, msdfLayout);
  }

  public MatrixStack2D getMatrixStack2D() {
    return this.matrixStack2D;
  }

  public void applyRenderer2D(
      FontObject fontObject,
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue) {
    this.primaryApplyRenderer2D();
    fontObject = FontRegistry.getSettings(fontObject);
    if (fontObject == null) {
      throw new IllegalArgumentException("FontObject must not be null");
    }
    if (!(floatValue3 <= 0.0F)) {
      MsdfLayout msdfLayout = this.msdfLayoutsByString.get(fontObject.msdfFont);
      if (msdfLayout != null) {
        float floatValue4 = floatValue3 / 2.0F;
        msdfLayout.getPrimaryAmount(
            floatValue,
            floatValue2,
            floatValue4,
            text,
            this.getAmount(intValue),
            this.matrixStack2D.peek());
      }
    }
  }

  public void applyRenderer2D(
      FontObject fontObject,
      float floatValue,
      float floatValue2,
      float floatValue3,
      String text,
      int intValue,
      String text2) {
    this.primaryApplyRenderer2D();
    fontObject = FontRegistry.getSettings(fontObject);
    if (fontObject == null) {
      throw new IllegalArgumentException("FontObject must not be null");
    }
    if (!(floatValue3 <= 0.0F)) {
      MsdfLayout msdfLayout = this.msdfLayoutsByString.get(fontObject.msdfFont);
      if (msdfLayout != null) {
        float floatValue4 = floatValue3 / 2.0F;
        msdfLayout.getPrimaryAmount(
            floatValue,
            floatValue2,
            floatValue4,
            text,
            this.getAmount(intValue),
            text2,
            this.matrixStack2D.peek());
      }
    }
  }

  public MsdfLayout.Bounds computeFontObject(FontObject fontObject, String text, float floatValue) {
    fontObject = FontRegistry.getSettings(fontObject);
    if (fontObject == null) {
      throw new IllegalArgumentException("FontObject must not be null");
    }
    if (floatValue <= 0.0F) {
      return new MsdfLayout.Bounds();
    }
    MsdfLayout msdfLayout = this.msdfLayoutsByString.get(fontObject.msdfFont);
    if (msdfLayout == null) {
      return new MsdfLayout.Bounds();
    }
    return msdfLayout.getPrimaryAmount((text == null ? "" : text), floatValue / 2.0F);
  }

  private void clearForFloatValues() {
    this.floatValues.clear();
    this.floatValues.push(1.0F);
  }

  private float getAmount() {
    return this.floatValues.isEmpty() ? 1.0F : this.floatValues.peek();
  }

  private int getAmount(int intValue) {
    float amount2 = this.getAmount();
    if (amount2 >= 0.999F) {
      return intValue;
    }
    int intValue2 = computeCount((intValue >>> 24 & 0xFF), amount2);
    int intValue3 = computeCount((intValue >>> 16 & 0xFF), amount2);
    int intValue4 = computeCount((intValue >>> 8 & 0xFF), amount2);
    int intValue5 = computeCount((intValue & 0xFF), amount2);
    return intValue2 << 24 | intValue3 << 16 | intValue4 << 8 | intValue5;
  }

  private static int computeCount(int intValue, float floatValue) {
    float floatValue2 = intValue * floatValue;
    if (floatValue2 <= 0.0F) {
      return 0;
    } else {
      return floatValue2 >= 255.0F ? 255 : Math.round(floatValue2);
    }
  }

  private static float computeAmount(float floatValue) {
    if (floatValue < 0.0F) {
      return 0.0F;
    } else {
      return floatValue > 1.0F ? 1.0F : floatValue;
    }
  }

  private static float[] computeAmountArray(
      float floatValue, float floatValue2, float floatValue3, float floatValue4) {
    return new float[] {floatValue, floatValue2, floatValue3, floatValue4};
  }

  private static void isFinite(float floatValue, float floatValue2, float[] floatValues2) {
    if (floatValues2.length < 4) {
      throw new IllegalArgumentException("radii");
    }
    float floatValue3 = Math.abs(floatValue);
    float floatValue4 = Math.abs(floatValue2);
    for (int index = 0; index < 4; index++) {
      float floatValue5 = floatValues2[index];
      if (!Float.isFinite(floatValue5)) {
        floatValue5 = 0.0F;
      }
      floatValues2[index] = Math.max(0.0F, floatValue5);
    }
    if (!(floatValue3 <= 0.0F) && !(floatValue4 <= 0.0F)) {
      float floatValue6 = Math.min(floatValue3, floatValue4) * 0.5F;
      for (int index2 = 0; index2 < 4; index2++) {
        floatValues2[index2] = Math.min(floatValues2[index2], floatValue6);
      }
    } else {
      Arrays.fill(floatValues2, 0.0F);
    }
  }

  private static boolean matchesAmount(float floatValue) {
    return Math.abs(floatValue - 1.0F) <= 1.0E-4F;
  }

  private static boolean matchesAmountWithAmount(float floatValue) {
    return Math.abs(floatValue) <= 1.0E-4F;
  }

  private static boolean matchesAmount(float[] floatValues2) {
    boolean flag;
    if (floatValues2 != null && floatValues2.length >= 9) {
      float floatValue = floatValues2[0];
      if (matchesAmount(floatValue)) {
        float floatValue2 = floatValues2[1];
        if (matchesAmountWithAmount(floatValue2)) {
          float floatValue3 = floatValues2[2];
          if (matchesAmountWithAmount(floatValue3)) {
            float floatValue4 = floatValues2[3];
            if (matchesAmountWithAmount(floatValue4)) {
              float floatValue5 = floatValues2[4];
              if (matchesAmount(floatValue5)) {
                float floatValue6 = floatValues2[5];
                if (matchesAmountWithAmount(floatValue6)) {
                  float floatValue7 = floatValues2[6];
                  if (matchesAmountWithAmount(floatValue7)) {
                    float floatValue8 = floatValues2[7];
                    if (matchesAmountWithAmount(floatValue8)) {
                      float floatValue9 = floatValues2[8];
                      if (matchesAmount(floatValue9)) {
                        return true;
                      }
                    }
                  }
                }
              }
            }
          }
        }
      }
      flag = false;
    } else {
      flag = true;
    }
    return flag;
  }

  private static boolean matchesAmountWithAmountArray(float[] floatValues2) {
    boolean flag;
    if (floatValues2 != null && floatValues2.length >= 9) {
      float floatValue = floatValues2[1];
      if (matchesAmountWithAmount(floatValue)) {
        float floatValue2 = floatValues2[3];
        if (matchesAmountWithAmount(floatValue2)) {
          float floatValue3 = floatValues2[6];
          if (matchesAmountWithAmount(floatValue3)) {
            float floatValue4 = floatValues2[7];
            if (matchesAmountWithAmount(floatValue4)) {
              float floatValue5 = floatValues2[8];
              if (matchesAmount(floatValue5)) {
                return true;
              }
            }
          }
        }
      }
      flag = false;
    } else {
      flag = true;
    }
    return flag;
  }

  private static float computeAmountForRenderer2D(
      float[] floatValues2, float floatValue, float floatValue2) {
    return floatValues2 != null && floatValues2.length >= 9
        ? floatValues2[0] * floatValue + floatValues2[1] * floatValue2 + floatValues2[2]
        : floatValue;
  }

  private static float primaryComputeAmount(
      float[] floatValues2, float floatValue, float floatValue2) {
    return floatValues2 != null && floatValues2.length >= 9
        ? floatValues2[3] * floatValue + floatValues2[4] * floatValue2 + floatValues2[5]
        : floatValue2;
  }

  private static float computeAmount(float[] floatValues2) {
    if (floatValues2 != null && floatValues2.length >= 9) {
      float floatValue = Math.abs(floatValues2[0]);
      float floatValue2 = Math.abs(floatValues2[4]);
      float floatValue3 = Math.min(floatValue, floatValue2);
      return floatValue3 <= 1.0E-4F ? 0.0F : floatValue3;
    } else {
      return 1.0F;
    }
  }

  public static void getMinecraftClient(
      MatrixStack matrixStack, float floatValue, float floatValue2, float floatValue3) {
    getMinecraftClient(
        matrixStack, (double) floatValue, (double) floatValue2, (double) floatValue3);
  }

  public static void getMinecraftClient(
      MatrixStack matrixStack, double doubleValue, double doubleValue2, double doubleValue3) {
    Camera camera = getMinecraftClient().getEntityRenderDispatcher().camera;
    Vec3d cameraPos = camera.getCameraPos();
    matrixStack.translate(
        doubleValue - cameraPos.x, doubleValue2 - cameraPos.y, doubleValue3 - cameraPos.z);
  }

  public static Vector2d getRotate(double doubleValue, double doubleValue2, double doubleValue3) {
    Camera camera = getMinecraftClient().getEntityRenderDispatcher().camera;
    if (camera == null) {
      return new Vector2d(0.0, 0.0);
    }
    Vec3d cameraPos = camera.getCameraPos();
    Quaternionf quat = new Quaternionf(camera.getRotation());
    quat.conjugate();
    Vector3f vector3f =
        new Vector3f(
            (float) (cameraPos.x - doubleValue),
            (float) (cameraPos.y - doubleValue2),
            (float) (cameraPos.z - doubleValue3));
    vector3f.rotate(quat);
    float dynamicDeltaTicks = instance.getRenderTickCounter().getDynamicDeltaTicks();
    if (instance.options.getBobView().getValue()) {
      Entity cameraEntity = instance.getCameraEntity();
      if (cameraEntity instanceof PlayerEntity) {
        float floatValue = -(0.0F + 0.0F * dynamicDeltaTicks);
        float yaw = camera.getYaw();
        float floatValue2 = Math.abs((float) Math.cos(floatValue * 3.1415927F - 0.2F) * yaw) * 5.0F;
        Quaternionf quat2 =
            new Quaternionf()
                .rotateAxis((float) Math.toRadians(floatValue2), new Vector3f(1.0F, 0.0F, 0.0F));
        quat2.conjugate();
        vector3f.rotate(quat2);
        float floatValue3 = (float) Math.sin(floatValue * 3.1415927F) * yaw * 3.0F;
        Quaternionf quat3 =
            new Quaternionf()
                .rotateAxis((float) Math.toRadians(floatValue3), new Vector3f(0.0F, 0.0F, 1.0F));
        quat3.conjugate();
        vector3f.rotate(quat3);
        Vector3f v =
            new Vector3f(
                (float) Math.sin(floatValue * 3.1415927F) * yaw * 0.5F,
                -Math.abs((float) Math.cos(floatValue * 3.1415927F) * yaw),
                0.0F);
        v.y = -v.y;
        vector3f.add(v);
      }
    }
    double doubleValue4;
    try {
      Method declaredMethod =
          GameRenderer.class.getDeclaredMethod("getFov", Camera.class, float.class, boolean.class);
      declaredMethod.setAccessible(true);
      doubleValue4 =
          (Double)
              OfflineReflection.invoke(
                  declaredMethod,
                  instance.gameRenderer,
                  new Object[] {camera, dynamicDeltaTicks, true});
    } catch (Exception failure) {
      double doubleValue5 = instance.options.getFov().getValue().intValue();
      doubleValue4 = doubleValue5;
    }
    float floatValue4 = instance.getWindow().getScaledHeight() / 2.0F;
    float floatValue5 =
        floatValue4 / (vector3f.z() * (float) Math.tan(Math.toRadians(doubleValue4 / 2.0)));
    return vector3f.z() < 0.0F
        ? new Vector2d(
            -vector3f.x() * floatValue5 + instance.getWindow().getScaledWidth() / 2,
            instance.getWindow().getScaledHeight() / 2 - vector3f.y() * floatValue5)
        : null;
  }

  @Environment(EnvType.CLIENT)
  private record Bounds(float minX, float minY, float maxX, float maxY) {}

  @Environment(EnvType.CLIENT)
  private record ClipArea(
      int x,
      int y,
      int w,
      int h,
      float roundTopLeft,
      float roundTopRight,
      float roundBottomRight,
      float roundBottomLeft) {
    private static Renderer2D.ClipArea isFinite(
        float rainGradient,
        float rainGradient2,
        float floatValue,
        float floatValue2,
        float floatValue3,
        float floatValue4,
        float floatValue5,
        float floatValue6,
        float[] floatValues2) {
      if (Float.isFinite(rainGradient)
          && Float.isFinite(rainGradient2)
          && Float.isFinite(floatValue)
          && Float.isFinite(floatValue2)) {
        boolean flag;
        label87:
        {
          if (floatValues2 != null && floatValues2.length >= 9) {
            if (!Renderer2D.matchesAmount(floatValues2)) {
              flag = true;
              break label87;
            }
          }
          flag = false;
        }
        boolean flag2 = flag;
        float[] amountArray =
            Renderer2D.computeAmountArray(floatValue3, floatValue4, floatValue5, floatValue6);
        float floatValue7 = Math.abs(floatValue);
        float floatValue8 = Math.abs(floatValue2);
        Renderer2D.isFinite(floatValue7, floatValue8, amountArray);
        if (!flag2) {
          float floatValue10 =
              (float) Math.floor(Math.min(rainGradient, rainGradient + floatValue));
          float floatValue11 =
              (float) Math.floor(Math.min(rainGradient2, rainGradient2 + floatValue2));
          float floatValue12 = (float) Math.ceil(Math.max(rainGradient, rainGradient + floatValue));
          float floatValue13 =
              (float) Math.ceil(Math.max(rainGradient2, rainGradient2 + floatValue2));
          int x2 = (int) floatValue10;
          int y2 = (int) floatValue11;
          int w2 = Math.max(0, (int) (floatValue12 - floatValue10));
          int h2 = Math.max(0, (int) (floatValue13 - floatValue11));
          return w2 > 0 && h2 > 0
              ? new Renderer2D.ClipArea(
                  x2, y2, w2, h2, amountArray[0], amountArray[1], amountArray[2], amountArray[3])
              : new Renderer2D.ClipArea(x2, y2, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
        }
        float[] floatValues3 =
            new float[] {
              rainGradient, (rainGradient + floatValue), rainGradient, (rainGradient + floatValue)
            };
        float[] floatValues4 =
            new float[] {
              rainGradient2,
              rainGradient2,
              (rainGradient2 + floatValue2),
              (rainGradient2 + floatValue2)
            };
        float POSITIVE_INFINITY = Float.POSITIVE_INFINITY;
        float POSITIVE_INFINITY2 = Float.POSITIVE_INFINITY;
        float NEGATIVE_INFINITY = Float.NEGATIVE_INFINITY;
        float NEGATIVE_INFINITY2 = Float.NEGATIVE_INFINITY;
        for (int index = 0; index < 4; index++) {
          float floatValue14 = floatValues3[index];
          float floatValue15 = floatValues4[index];
          float amountForRenderer2D =
              Renderer2D.computeAmountForRenderer2D(floatValues2, floatValue14, floatValue15);
          floatValue8 = floatValues3[index];
          float floatValue16 = floatValues4[index];
          float floatValue18 =
              Renderer2D.primaryComputeAmount(floatValues2, floatValue8, floatValue16);
          if (!Float.isFinite(amountForRenderer2D) || !Float.isFinite(floatValue18)) {
            return new Renderer2D.ClipArea(0, 0, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
          }
          if (amountForRenderer2D < POSITIVE_INFINITY) {
            POSITIVE_INFINITY = amountForRenderer2D;
          }
          if (amountForRenderer2D > NEGATIVE_INFINITY) {
            NEGATIVE_INFINITY = amountForRenderer2D;
          }
          if (floatValue18 < POSITIVE_INFINITY2) {
            POSITIVE_INFINITY2 = floatValue18;
          }
          if (floatValue18 > NEGATIVE_INFINITY2) {
            NEGATIVE_INFINITY2 = floatValue18;
          }
        }
        float floatValue19 = (float) Math.floor(Math.min(POSITIVE_INFINITY, NEGATIVE_INFINITY));
        float floatValue20 = (float) Math.floor(Math.min(POSITIVE_INFINITY2, NEGATIVE_INFINITY2));
        float floatValue21 = (float) Math.ceil(Math.max(POSITIVE_INFINITY, NEGATIVE_INFINITY));
        float floatValue22 = (float) Math.ceil(Math.max(POSITIVE_INFINITY2, NEGATIVE_INFINITY2));
        int x3 = (int) floatValue19;
        int y3 = (int) floatValue20;
        int w3 = Math.max(0, (int) (floatValue21 - floatValue19));
        int h3 = Math.max(0, (int) (floatValue22 - floatValue20));
        if (w3 > 0 && h3 > 0) {
          if (Renderer2D.matchesAmountWithAmountArray(floatValues2)) {
            float amount2 = Renderer2D.computeAmount(floatValues2);
            if (amount2 > 0.0F) {
              for (int index2 = 0; index2 < amountArray.length; index2++) {
                amountArray[index2] *= amount2;
              }
            } else {
              Arrays.fill(amountArray, 0.0F);
            }
          } else {
            Arrays.fill(amountArray, 0.0F);
          }
          float floatValue23 = Math.abs(floatValue21 - floatValue19);
          floatValue8 = Math.abs(floatValue22 - floatValue20);
          Renderer2D.isFinite(floatValue23, floatValue8, amountArray);
          return new Renderer2D.ClipArea(
              x3, y3, w3, h3, amountArray[0], amountArray[1], amountArray[2], amountArray[3]);
        } else {
          return new Renderer2D.ClipArea(x3, y3, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
        }
      } else {
        return new Renderer2D.ClipArea(0, 0, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
      }
    }

    private static Renderer2D.ClipArea matchesCount(
        Renderer2D.ClipArea clipArea, Renderer2D.ClipArea clipArea2) {
      if (clipArea == null) {
        return clipArea2;
      } else {
        int x2 = Math.max(clipArea.x, clipArea2.x);
        int y2 = Math.max(clipArea.y, clipArea2.y);
        int intValue = Math.min(clipArea.x + clipArea.w, clipArea2.x + clipArea2.w);
        int intValue2 = Math.min(clipArea.y + clipArea.h, clipArea2.y + clipArea2.h);
        int w2 = Math.max(0, intValue - x2);
        int h2 = Math.max(0, intValue2 - y2);
        if (w2 <= 0 || h2 <= 0) {
          return new Renderer2D.ClipArea(x2, y2, 0, 0, 0.0F, 0.0F, 0.0F, 0.0F);
        } else if (matchesCount(x2, y2, w2, h2, clipArea2)) {
          return new Renderer2D.ClipArea(
              x2,
              y2,
              w2,
              h2,
              clipArea2.roundTopLeft,
              clipArea2.roundTopRight,
              clipArea2.roundBottomRight,
              clipArea2.roundBottomLeft);
        } else {
          return matchesCount(x2, y2, w2, h2, clipArea)
              ? new Renderer2D.ClipArea(
                  x2,
                  y2,
                  w2,
                  h2,
                  clipArea.roundTopLeft,
                  clipArea.roundTopRight,
                  clipArea.roundBottomRight,
                  clipArea.roundBottomLeft)
              : new Renderer2D.ClipArea(x2, y2, w2, h2, 0.0F, 0.0F, 0.0F, 0.0F);
        }
      }
    }

    private static boolean matchesCount(
        int intValue, int intValue2, int intValue3, int intValue4, Renderer2D.ClipArea clipArea) {
      return clipArea != null
          && clipArea.x == intValue
          && clipArea.y == intValue2
          && clipArea.w == intValue3
          && clipArea.h == intValue4;
    }
  }

  @Environment(EnvType.CLIENT)
  public static class Drawing {
    public static float redNormalized(int intValue) {
      return (intValue >> 16 & 0xFF) / 255.0F;
    }

    public static float greenNormalized(int intValue) {
      return (intValue >> 8 & 0xFF) / 255.0F;
    }

    public static float blueNormalized(int intValue) {
      return (intValue & 0xFF) / 255.0F;
    }

    public static float alphaNormalized(int intValue) {
      return (intValue >> 24 & 0xFF) / 255.0F;
    }

    public static Color getRed(Color color, int intValue) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), intValue);
    }

    public static Color computeAmount(Color color, Color color2, double doubleValue) {
      float floatValue =
          MathUtils.octonaryComputeAmount(
              (float) Math.sin(18.84955592153876 * (doubleValue / 4.0 % 1.0)) / 2.0F + 0.5F,
              0.0F,
              1.0F);
      return new Color(
          MathUtils.senaryComputeAmount(
              color.getRed() / 255.0F, color2.getRed() / 255.0F, floatValue),
          MathUtils.senaryComputeAmount(
              color.getGreen() / 255.0F, color2.getGreen() / 255.0F, floatValue),
          MathUtils.senaryComputeAmount(
              color.getBlue() / 255.0F, color2.getBlue() / 255.0F, floatValue),
          MathUtils.senaryComputeAmount(
              color.getAlpha() / 255.0F, color2.getAlpha() / 255.0F, floatValue));
    }

    public static Color getRedWithColorCount(Color color, int intValue) {
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), intValue);
    }

    public static int computeCountForDrawing(int intValue, int intValue2) {
      return intValue & 16777215 | intValue2 << 24;
    }

    public static int getMain() {
      return getRGBForLEGACY_ANIMATION(10, 255);
    }

    private static AlternateTheme getAlternateTheme() {
      return ThemeTransition.alternateTheme != null
          ? ThemeTransition.alternateTheme
          : AlternateTheme.THEME1;
    }

    private static AlternateTheme getAlternateThemeForTHEME1() {
      return ThemeTransition.primaryAlternateTheme != null
          ? ThemeTransition.primaryAlternateTheme
          : AlternateTheme.THEME1;
    }

    public static int[] getMain(int intValue, int intValue2) {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return new int[] {
        computeCount(
            computeCount(
                intValue,
                0,
                computeCount(
                    alternateTheme.getMain().getRGB(),
                    alternateTheme2.getMain().getRGB(),
                    1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState())),
            (float) intValue2),
        computeCount(
            computeCount(
                intValue,
                90,
                computeCount(
                    alternateTheme.getMain().getRGB(),
                    alternateTheme2.getMain().getRGB(),
                    1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState())),
            (float) intValue2),
        computeCount(
            computeCount(
                intValue,
                180,
                computeCount(
                    alternateTheme.getMain().getRGB(),
                    alternateTheme2.getMain().getRGB(),
                    1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState())),
            (float) intValue2),
        computeCount(
            computeCount(
                intValue,
                270,
                computeCount(
                    alternateTheme.getMain().getRGB(),
                    alternateTheme2.getMain().getRGB(),
                    1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState())),
            (float) intValue2)
      };
    }

    public static int getRGB() {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getBg().getRGB(),
              alternateTheme2.getBg().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getBg().getRGB(),
              alternateTheme2.getBg().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          1,
          1);
    }

    public static int getRGB(int intValue, int intValue2) {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getBg2().getRGB(),
              alternateTheme2.getBg2().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getBg2().getRGB(),
              alternateTheme2.getBg2().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          intValue,
          intValue2);
    }

    public static int getRGBForLEGACY_ANIMATION() {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getOutline().getRGB(),
              alternateTheme2.getOutline().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getOutline().getRGB(),
              alternateTheme2.getOutline().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          1,
          1);
    }

    public static int getRGBForLEGACY_ANIMATION(int intValue, int intValue2) {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getMain().getRGB(),
              alternateTheme2.getMain().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getMain().getRGB(),
              alternateTheme2.getMain().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          intValue,
          intValue2);
    }

    public static int getRGBAndAlternateTheme() {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getText().getRGB(),
              alternateTheme2.getText().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getText().getRGB(),
              alternateTheme2.getText().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          1,
          1);
    }

    public static int getRGBAndText2() {
      AlternateTheme alternateTheme = getAlternateTheme();
      AlternateTheme alternateTheme2 = getAlternateThemeForTHEME1();
      return getRGB(
          computeCount(
              alternateTheme.getText2().getRGB(),
              alternateTheme2.getText2().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              alternateTheme.getText2().getRGB(),
              alternateTheme2.getText2().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          1,
          1);
    }

    public Color computeGetClass(Color color, Color color2, double fly) {
      fly = 1.0 - fly;
      fly = (float) MathUtils.max(fly, 0.0, 1.0);
      return new Color(
          PrimitiveBufferWriter.computeGetClass(color.getRed(), color2.getRed(), fly),
          PrimitiveBufferWriter.computeGetClass(color.getGreen(), color2.getGreen(), fly),
          PrimitiveBufferWriter.computeGetClass(color.getBlue(), color2.getBlue(), fly),
          PrimitiveBufferWriter.computeGetClass(color.getAlpha(), color2.getAlpha(), fly));
    }

    public static Color computeAmount(
        int intValue, int intValue2, Color color, Color color2, boolean flag) {
      int intValue3;
      if (intValue == 0) {
        intValue3 = intValue2 % 360;
      } else {
        intValue3 = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
      }
      intValue3 = (intValue3 >= 180 ? 360 - intValue3 : intValue3) * 2;
      return flag
          ? computeAmount(color, color2, intValue3 / 360.0F)
          : computeAmountWithColorColorAmount(color, color2, intValue3 / 360.0F);
    }

    public static Color computeAmount(Color color, Color color2, float floatValue) {
      floatValue = Math.min(1.0F, Math.max(0.0F, floatValue));
      float[] floatValues2 =
          Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);
      float[] floatValues3 =
          Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);
      Color hsbColor =
          Color.getHSBColor(
              MathUtils.senaryComputeAmount(floatValues2[0], floatValues3[0], floatValue),
              MathUtils.senaryComputeAmount(floatValues2[1], floatValues3[1], floatValue),
              MathUtils.senaryComputeAmount(floatValues2[2], floatValues3[2], floatValue));
      return new Color(
          hsbColor.getRed(),
          hsbColor.getGreen(),
          hsbColor.getBlue(),
          (int) MathUtils.senaryComputeAmount(color.getAlpha(), color2.getAlpha(), floatValue));
    }

    public static Color computeAmountWithColorColorAmount(
        Color color, Color color2, float floatValue) {
      return new Color(
          MathUtils.senaryComputeAmount(color.getRed(), color2.getRed(), floatValue),
          MathUtils.senaryComputeAmount(color.getGreen(), color2.getGreen(), floatValue),
          MathUtils.senaryComputeAmount(color.getBlue(), color2.getBlue(), floatValue),
          MathUtils.senaryComputeAmount(color.getAlpha(), color2.getAlpha(), floatValue));
    }

    public static int getRGB(int intValue, int intValue2, int intValue3, int intValue4) {
      Color color = new Color(intValue);
      Color color2 = new Color(intValue2);
      double doubleValue = (System.currentTimeMillis() / intValue3 + intValue4) % 360L;
      float floatValue = (float) (doubleValue % 360.0 / 360.0);
      int intValue5 = (int) (color.getRed() * (1.0F - floatValue) + color2.getRed() * floatValue);
      int intValue6 =
          (int) (color.getGreen() * (1.0F - floatValue) + color2.getGreen() * floatValue);
      int intValue7 = (int) (color.getBlue() * (1.0F - floatValue) + color2.getBlue() * floatValue);
      Color color3 = new Color(intValue5, intValue6, intValue7);
      return color3.getRGB();
    }

    public static int computeCount(int intValue, int intValue2, double fly) {
      fly = (float) MathUtils.max(fly, 0.0, 1.0);
      return computeCountWithCountCountCount(
          PrimitiveBufferWriter.computeGetClass(
              redWithCount(intValue), redWithCount(intValue2), fly),
          PrimitiveBufferWriter.computeGetClass(
              greenWithCount(intValue), greenWithCount(intValue2), fly),
          PrimitiveBufferWriter.computeGetClass(
              blueWithCount(intValue), blueWithCount(intValue2), fly),
          PrimitiveBufferWriter.computeGetClass(
              alphaForDrawing(intValue), alphaForDrawing(intValue2), fly));
    }

    public static int[] computeCount(int intValue) {
      int[] intValues = new int[4];
      if (intValue == 0) {
        intValue = 1;
      }
      intValues[0] = computeCount(intValue, 1);
      intValues[1] = computeCount(intValue, 90);
      intValues[2] = computeCount(intValue, 180);
      intValues[3] = computeCount(intValue, 270);
      return intValues;
    }

    public static int computeCount(int intValue, int intValue2) {
      int intValue3 = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
      float floatValue = intValue3 / 360.0F;
      int intValue4 = Color.HSBtoRGB(floatValue, 1.0F, 1.0F);
      return computeCountWithCountCountCount(
          redWithCount(intValue4),
          greenWithCount(intValue4),
          blueWithCount(intValue4),
          Math.max(0, Math.min(255, 255)));
    }

    public static int computeCount(int intValue, int intValue2, int... intValues) {
      int intValue3 = (int) ((System.currentTimeMillis() / intValue + intValue2) % 360L);
      intValue3 = (intValue3 > 180 ? 360 - intValue3 : intValue3) + 180;
      int index = (int) (intValue3 / 360.0F * intValues.length);
      if (index == intValues.length) {
        index--;
      }
      int intValue4 = intValues[index];
      int intValue5 = intValues[index == intValues.length - 1 ? 0 : index + 1];
      return computeCountWithCountCountDistance(
          intValue4, intValue5, intValue3 / 360.0F * intValues.length - index);
    }

    public static int computeCountWithCountCountDistance(
        int intValue, int intValue2, double doubleValue) {
      float[] floatValues2 = computeCountWithCount(intValue);
      float[] floatValues3 = computeCountWithCount(intValue2);
      double doubleValue2 = floatValues2[0] + (floatValues3[0] - floatValues2[0]) * doubleValue;
      double doubleValue3 = floatValues2[1] + (floatValues3[1] - floatValues2[1]) * doubleValue;
      double doubleValue4 = floatValues2[2] + (floatValues3[2] - floatValues2[2]) * doubleValue;
      double doubleValue5 = floatValues2[3] + (floatValues3[3] - floatValues2[3]) * doubleValue;
      int intValue3 =
          computeCountForDrawing(
              (int) (doubleValue2 * 255.0),
              (int) (doubleValue3 * 255.0),
              (int) (doubleValue4 * 255.0),
              (int) (doubleValue5 * 255.0));
      FeatureModule.ensureInitialized();
      return intValue3;
    }

    public static float[] computeCountWithCount(int intValue) {
      return new float[] {
        redWithCount(intValue) / 255.0F,
        greenWithCount(intValue) / 255.0F,
        blueWithCount(intValue) / 255.0F,
        alphaForDrawing(intValue) / 255.0F
      };
    }

    public static int computeHashCode(int intValue) {
      double doubleValue = (int) ((System.currentTimeMillis() / 25L + intValue) % 360L);
      double doubleValue2;
      return Color.getHSBColor(
              (doubleValue2 = doubleValue % 360.0) / 360.0 < 0.5
                  ? -((float) (doubleValue2 / 360.0))
                  : (float) (doubleValue2 / 360.0),
              0.5F,
              1.0F)
          .hashCode();
    }

    public static int[] computeHashCodeWithCount(int intValue) {
      int[] intValues = new int[4];
      if (intValue == 0) {}
      intValues[0] = computeHashCode(1);
      intValues[1] = computeHashCode(90);
      intValues[2] = computeHashCode(180);
      intValues[3] = computeHashCode(270);
      return intValues;
    }

    public static int computeCount(int intValue, float floatValue) {
      return computeCount(
          red(intValue),
          green(intValue),
          blue(intValue),
          (int) (alphaWithCount(intValue) * floatValue / 255.0F));
    }

    public static int computeCount(int intValue, int intValue2, int intValue3, int intValue4) {
      return intValue4 << 24 | intValue << 16 | intValue2 << 8 | intValue3;
    }

    public static int red(int intValue) {
      return intValue >> 16 & 0xFF;
    }

    public static int green(int intValue) {
      return intValue >> 8 & 0xFF;
    }

    public static int blue(int intValue) {
      return intValue & 0xFF;
    }

    public static int alphaWithCount(int intValue) {
      return intValue >> 24 & 0xFF;
    }

    public static float[] getRed(Color color) {
      return new float[] {
        color.getRed() / 255.0F,
        color.getGreen() / 255.0F,
        color.getBlue() / 255.0F,
        color.getAlpha() / 255.0F
      };
    }

    public static int computeCountForAlternateTheme(int intValue, int intValue2) {
      return computeCount(
          computeCount(
              ThemeTransition.alternateTheme.getMain().getRGB(),
              ThemeTransition.primaryAlternateTheme.getMain().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          computeCount(
              ThemeTransition.alternateTheme.getMain().getRGB(),
              ThemeTransition.primaryAlternateTheme.getMain().getRGB(),
              1.0F - ThemeTransition.LEGACY_ANIMATION.matchesState()),
          intValue,
          intValue2);
    }

    public static int computeCountWithCountAmount(int intValue, float floatValue) {
      return computeCountWithCountCountCount(
          (intValue >> 16 & 0xFF), (intValue >> 8 & 0xFF), (intValue & 0xFF), (int) floatValue);
    }

    public static Color computeColor(int intValue) {
      return new Color(
          (intValue >> 16 & 0xFF),
          (intValue >> 8 & 0xFF),
          (intValue & 0xFF),
          (intValue >> 24 & 0xFF));
    }

    public static int computeCountWithCountCount(int intValue, int intValue2) {
      return computeCountWithCountCountCount(
          redWithCount(intValue), greenWithCount(intValue), blueWithCount(intValue), intValue2);
    }

    public static int getRGB(int intValue, float floatValue) {
      return getRGB(
          redWithCount(intValue) * floatValue,
          greenWithCount(intValue) * floatValue,
          blueWithCount(intValue) * floatValue,
          alphaForDrawing(intValue));
    }

    public static int redWithCount(int intValue) {
      return intValue >> 16 & 0xFF;
    }

    public static int greenWithCount(int intValue) {
      return intValue >> 8 & 0xFF;
    }

    public static int blueWithCount(int intValue) {
      return intValue & 0xFF;
    }

    public static int alphaForDrawing(int intValue) {
      return intValue >> 24 & 0xFF;
    }

    public static int getRGB(
        float floatValue, float floatValue2, float floatValue3, float floatValue4) {
      return new Color((int) floatValue, (int) floatValue2, (int) floatValue3, (int) floatValue4)
          .getRGB();
    }

    public static int computeCount(int intValue, int intValue2, int intValue3) {
      return computeCountWithCountCountCount(intValue, intValue2, intValue3, 255);
    }

    public static int computeCountWithCountCountCount(
        int intValue, int intValue2, int intValue3, int intValue4) {
      int intValue5 = 0 | intValue4 << 24;
      intValue5 |= intValue << 16;
      intValue5 |= intValue2 << 8;
      return intValue5 | intValue3;
    }

    public static int redForDrawing(int intValue) {
      return intValue >> 16 & 0xFF;
    }

    public static int greenForDrawing(int intValue) {
      return intValue >> 8 & 0xFF;
    }

    public static int blueForDrawing(int intValue) {
      return intValue & 0xFF;
    }

    public static int alpha(int intValue) {
      return intValue >> 24 & 0xFF;
    }

    public static float[] computeAmountArray(int intValue) {
      return new float[] {
        (intValue >> 16 & 0xFF) / 255.0F,
        (intValue >> 8 & 0xFF) / 255.0F,
        (intValue & 0xFF) / 255.0F,
        (intValue >> 24 & 0xFF) / 255.0F
      };
    }

    public static int computeCountForDrawing(
        int intValue, int intValue2, int intValue3, int intValue4) {
      return intValue4 << 24 | intValue << 16 | intValue2 << 8 | intValue3;
    }

    public static int getAlpha(Color color) {
      int alpha2 = color.getAlpha();
      int red2 = color.getRed();
      int green2 = color.getGreen();
      int blue2 = color.getBlue();
      return alpha2 << 24 | red2 << 16 | green2 << 8 | blue2;
    }

    public static float[] computeAmountArrayWithCount(int intValue) {
      return new float[] {
        (intValue >> 16 & 0xFF) / 255.0F,
        (intValue >> 8 & 0xFF) / 255.0F,
        (intValue & 0xFF) / 255.0F,
        (intValue >> 24 & 0xFF) / 255.0F
      };
    }
  }
}
