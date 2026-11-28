package water.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.vertex.VertexFormat.IndexType;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.render.GuiRenderer;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.render.GameRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.AngularOutlineRenderer;
import water.client.internal.ArcDividerRenderer;
import water.client.internal.BatchedBlurRenderer;
import water.client.internal.CircleRenderer;
import water.client.internal.ClickGuiInput;
import water.client.internal.ClientSplitBuffer;
import water.client.internal.ColorPickerRenderer;
import water.client.internal.GlassOutlineRenderer;
import water.client.internal.GlassRenderer;
import water.client.internal.GlowRenderer;
import water.client.internal.GuiCaptureHooks;
import water.client.internal.HalfIconRectangleRenderer;
import water.client.internal.HalftoneRectangleRenderer;
import water.client.internal.ImageRenderer;
import water.client.internal.LegacyClickGuiScreen;
import water.client.internal.LineRenderer;
import water.client.internal.OutlineRenderer;
import water.client.internal.RadialGlassRenderer;
import water.client.internal.RectangleRenderer;
import water.client.internal.RenderItem;
import water.client.internal.RippleRenderer;
import water.client.internal.SectorMaskRenderer;
import water.client.internal.ShapeRenderer;
import water.client.internal.SharedGuiCompositor;
import water.client.internal.ShimmerRenderer;
import water.client.internal.WorldGuiRenderer;
import water.client.internal.ZippyRenderer;

@org.spongepowered.asm.mixin.Mixin(GuiRenderer.class)
public abstract class GuiRendererBeginBlurFrameMixin {
  @Shadow @Final private GuiRenderState state;
  @Shadow @Final private List<?> draws;
  private RenderPass waterclient_currentRenderPass;
  private boolean waterclient_blurDrawActive;
  private boolean waterclient_glassDrawActive;
  private boolean waterclient_shapeDrawActive;
  private boolean waterclient_glowDrawActive;
  private boolean waterclient_glassOutlineDrawActive;
  private boolean waterclient_circleDrawActive;
  private boolean waterclient_arcDrawActive;
  private boolean waterclient_radialGlassDrawActive;
  private boolean waterclient_sectorMaskDrawActive;
  private boolean waterclient_pickerDrawActive;
  private boolean waterclient_rectangleDrawActive;
  private boolean waterclient_halfIconRectangleDrawActive;
  private boolean waterclient_halftoneRectangleDrawActive;
  private boolean waterclient_zippyDrawActive;
  private boolean waterclient_outlineDrawActive;
  private boolean waterclient_outline360DrawActive;
  private boolean waterclient_imageDrawActive;
  private boolean waterclient_lineDrawActive;
  private boolean waterclient_itemDrawActive;
  private boolean waterclient_rippleDrawActive;
  private boolean waterclient_shimmerDrawActive;
  @Unique private boolean waterclient_insideGlassCapture;

  @Inject(
      method = "render(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_beginBlurFrame(CallbackInfo callbackInfo) {
    BatchedBlurRenderer.getBatchedBlurRenderer().beginGuiFrame();
    GlassRenderer.getGlassRenderer().beginGuiFrame();
    ShapeRenderer.getShapeRenderer().beginGuiFrame();
    GlowRenderer.getGlowRenderer().beginGuiFrame();
    GlassOutlineRenderer.getGlassOutlineRenderer().beginGuiFrame();
    CircleRenderer.getCircleRenderer().beginGuiFrame();
    ArcDividerRenderer.getArcDividerRenderer().beginGuiFrame();
    RadialGlassRenderer.getRadialGlassRenderer().beginGuiFrame();
    SectorMaskRenderer.getSectorMaskRenderer().beginGuiFrame();
    ColorPickerRenderer.getColorPickerRenderer().beginGuiFrame();
    RectangleRenderer.getRectangleRenderer().beginGuiFrame();
    HalfIconRectangleRenderer.getHalfIconRectangleRenderer().beginGuiFrame();
    HalftoneRectangleRenderer.getHalftoneRectangleRenderer().beginGuiFrame();
    ZippyRenderer.getZippyRenderer().beginGuiFrame();
    OutlineRenderer.getOutlineRenderer().beginGuiFrame();
    AngularOutlineRenderer.getAngularOutlineRenderer().beginGuiFrame();
    ImageRenderer.getImageRenderer().beginGuiFrame();
    LineRenderer.getLineRenderer().beginGuiFrame();
    RippleRenderer.getRippleRenderer().beginGuiFrame();
    ShimmerRenderer.getShimmerRenderer().beginGuiFrame();
    RenderItem.getItemRendererAndBeginGuiFrame();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (ClickGuiInput.getScreen() != null && instance.world != null) {
      DrawContext drawContext =
          new DrawContext(
              instance,
              this.state,
              instance.getWindow().getScaledWidth() / 2,
              instance.getWindow().getScaledHeight() / 2);
      ClickGuiInput.getWindow(drawContext, instance.getRenderTickCounter().getTickProgress(false));
      drawContext.drawDeferredElements();
    }
  }

  @Inject(method = "prepare()V", at = @At("HEAD"), require = 0)
  private void waterclient_preparePendingBlurResources(CallbackInfo callbackInfo) {
    ClientSplitBuffer.getDevice();
    BatchedBlurRenderer.getBatchedBlurRenderer().preparePending();
    GlowRenderer.getGlowRenderer().preparePending();
  }

  @Inject(method = "prepare()V", at = @At("RETURN"), require = 0)
  private void waterclient_prepareRenderUniforms(CallbackInfo callbackInfo) {
    BatchedBlurRenderer.getBatchedBlurRenderer().prepareBuffers();
    GlassRenderer.getGlassRenderer().prepareBuffers();
    ShapeRenderer.getShapeRenderer().prepareBuffers();
    GlowRenderer.getGlowRenderer().prepareBuffers();
    GlassOutlineRenderer.getGlassOutlineRenderer().prepareBuffers();
    CircleRenderer.getCircleRenderer().prepareBuffers();
    ArcDividerRenderer.getArcDividerRenderer().prepareBuffers();
    RadialGlassRenderer.getRadialGlassRenderer().prepareBuffers();
    SectorMaskRenderer.getSectorMaskRenderer().prepareBuffers();
    ColorPickerRenderer.getColorPickerRenderer().prepareBuffers();
    RectangleRenderer.getRectangleRenderer().prepareBuffers();
    HalfIconRectangleRenderer.getHalfIconRectangleRenderer().prepareBuffers();
    HalftoneRectangleRenderer.getHalftoneRectangleRenderer().prepareBuffers();
    ZippyRenderer.getZippyRenderer().prepareBuffers();
    OutlineRenderer.getOutlineRenderer().prepareBuffers();
    AngularOutlineRenderer.getAngularOutlineRenderer().prepareBuffers();
    ImageRenderer.getImageRenderer().prepareBuffers();
    LineRenderer.getLineRenderer().prepareBuffers();
    RippleRenderer.getRippleRenderer().prepareBuffers();
    ShimmerRenderer.getShimmerRenderer().prepareBuffers();
    RenderItem.getItemRendererAndPrepareBuffers();
  }

  @Inject(
      method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at = @At("HEAD"),
      require = 0)
  private void waterclient_prepareBlurCapture(CallbackInfo callbackInfo) {
    this.waterclient_insideGlassCapture = false;
    BatchedBlurRenderer.getBatchedBlurRenderer().prepareGuiDraw();
    SharedGuiCompositor.beginCapture(
        GuiCaptureHooks.canCaptureActive(), WorldGuiRenderer.isEnabled());
    if (GuiCaptureHooks.canCaptureBetweenMarkers()) {
      SharedGuiCompositor.resetPrimaryEnabled();
    }
  }

  @WrapOperation(
      method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/gui/render/GuiRenderer;render(Ljava/util/function/Supplier;Lnet/minecraft/client/gl/Framebuffer;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBufferSlice;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$IndexType;II)V"),
      require = 0)
  private void waterclient_routePanelRange(
      GuiRenderer guiRenderer,
      Supplier<String> supplier,
      Framebuffer framebuffer,
      GpuBufferSlice gpuBufferSlice,
      GpuBufferSlice gpuBufferSlice2,
      GpuBuffer gpuBuffer,
      IndexType indexType,
      int intValue,
      int intValue2,
      Operation<Void> operation) {
    int intValue3 = intValue;
    Framebuffer framebufferForTertiaryWorldSnapshotWithPanels =
        SharedGuiCompositor.getFramebufferForTertiaryWorldSnapshotWithPanels();
    if (framebufferForTertiaryWorldSnapshotWithPanels != null) {
      while (true) {
        if (intValue3 < intValue2) {
          if (SharedGuiCompositor.isQuaternaryEnabled()) {
            int intValue4 = this.waterclient_findRemoteMark(intValue3, intValue2, false);
            if (intValue4 < intValue3) {
              this.waterclient_drawCaptured(
                  guiRenderer,
                  supplier,
                  framebufferForTertiaryWorldSnapshotWithPanels,
                  gpuBufferSlice,
                  gpuBufferSlice2,
                  gpuBuffer,
                  indexType,
                  intValue3,
                  intValue2,
                  operation);
              return;
            }
            if (intValue3 < intValue4) {
              this.waterclient_drawCaptured(
                  guiRenderer,
                  supplier,
                  framebufferForTertiaryWorldSnapshotWithPanels,
                  gpuBufferSlice,
                  gpuBufferSlice2,
                  gpuBuffer,
                  indexType,
                  intValue3,
                  intValue4,
                  operation);
            }
            SharedGuiCompositor.setQuaternaryEnabled(false);
            intValue3 = intValue4 + 1;
            continue;
          }
          int intValue5 = this.waterclient_findRemoteMark(intValue3, intValue2, true);
          if (intValue5 >= intValue3) {
            if (intValue3 < intValue5) {
              this.waterclient_routeLocal(
                  guiRenderer,
                  supplier,
                  framebuffer,
                  gpuBufferSlice,
                  gpuBufferSlice2,
                  gpuBuffer,
                  indexType,
                  intValue3,
                  intValue5,
                  operation);
            }
            SharedGuiCompositor.setQuaternaryEnabled(true);
            intValue3 = intValue5 + 1;
            continue;
          }
        }
        if (intValue3 >= intValue2) {
          return;
        }
        break;
      }
    }
    this.waterclient_routeLocal(
        guiRenderer,
        supplier,
        framebuffer,
        gpuBufferSlice,
        gpuBufferSlice2,
        gpuBuffer,
        indexType,
        intValue3,
        intValue2,
        operation);
  }

  @Unique
  private void waterclient_routeLocal(
      GuiRenderer guiRenderer,
      Supplier<String> supplier,
      Framebuffer framebuffer,
      GpuBufferSlice gpuBufferSlice,
      GpuBufferSlice gpuBufferSlice2,
      GpuBuffer gpuBuffer,
      IndexType indexType,
      int intValue,
      int intValue2,
      Operation<Void> operation) {
    if (intValue < intValue2) {
      Framebuffer framebuffer2 = SharedGuiCompositor.getFramebuffer();
      if (framebuffer2 == null) {
        LegacyClickGuiScreen.ensureInitialized();
        if (-1 < intValue) {
          operation.call(
              guiRenderer,
              supplier,
              framebuffer,
              gpuBufferSlice,
              gpuBufferSlice2,
              gpuBuffer,
              indexType,
              intValue,
              intValue2);
        } else {
          if (intValue < -1) {
            operation.call(
                guiRenderer,
                supplier,
                framebuffer,
                gpuBufferSlice,
                gpuBufferSlice2,
                gpuBuffer,
                indexType,
                intValue,
                -1);
          }
          LegacyClickGuiScreen.ensureInitialized();
          if (0 < intValue2) {
            operation.call(
                guiRenderer,
                supplier,
                framebuffer,
                gpuBufferSlice,
                gpuBufferSlice2,
                gpuBuffer,
                indexType,
                0,
                intValue2);
          }
        }
      } else if (!GuiCaptureHooks.canCaptureBetweenMarkers()) {
        int intValue3 = this.waterclient_findBoundary(intValue, intValue2, false);
        if (intValue3 < intValue) {
          GuiCaptureHooks.matchesState();
          operation.call(
              guiRenderer,
              supplier,
              framebuffer,
              gpuBufferSlice,
              gpuBufferSlice2,
              gpuBuffer,
              indexType,
              intValue,
              intValue2);
        } else {
          if (intValue < intValue3) {
            this.waterclient_drawCaptured(
                guiRenderer,
                supplier,
                framebuffer2,
                gpuBufferSlice,
                gpuBufferSlice2,
                gpuBuffer,
                indexType,
                intValue,
                intValue3,
                operation);
          }
          if (intValue3 + 1 < intValue2) {
            operation.call(
                guiRenderer,
                supplier,
                framebuffer,
                gpuBufferSlice,
                gpuBufferSlice2,
                gpuBuffer,
                indexType,
                intValue3 + 1,
                intValue2);
          }
        }
      } else {
        int intValue4 = intValue;
        while (intValue4 < intValue2) {
          int intValue5 =
              this.waterclient_findBoundary(
                  intValue4, intValue2, !this.waterclient_insideGlassCapture);
          int intValue6 = intValue5 < intValue4 ? intValue2 : intValue5;
          if (intValue4 < intValue6) {
            if (this.waterclient_insideGlassCapture) {
              this.waterclient_drawCaptured(
                  guiRenderer,
                  supplier,
                  framebuffer2,
                  gpuBufferSlice,
                  gpuBufferSlice2,
                  gpuBuffer,
                  indexType,
                  intValue4,
                  intValue6,
                  operation);
            } else {
              operation.call(
                  guiRenderer,
                  supplier,
                  framebuffer,
                  gpuBufferSlice,
                  gpuBufferSlice2,
                  gpuBuffer,
                  indexType,
                  intValue4,
                  intValue6);
            }
          }
          if (intValue5 < intValue4) {
            break;
          }
          if (this.waterclient_insideGlassCapture && ClickGuiInput.canCaptureActive()) {
            GuiCaptureHooks.getCaptureScale();
            GuiCaptureHooks.getCaptureBlurRadius();
            SharedGuiCompositor.composite();
          }
          this.waterclient_insideGlassCapture = !this.waterclient_insideGlassCapture;
          intValue4 = intValue5 + 1;
        }
      }
    }
  }

  @Unique
  private int waterclient_findRemoteMark(int intValue, int intValue2, boolean flag) {
    int intValue3 = Math.min(intValue2, this.draws.size());
    for (int index = Math.max(0, intValue); index < intValue3; index++) {
      if (this.draws.get(index) instanceof GuiRendererDrawMixin guiRendererDrawMixin) {
        RenderPipeline renderPipeline = guiRendererDrawMixin.waterclient_getPipeline();
        if (flag
            ? SharedGuiCompositor.tertiaryMatchesRenderPipeline(renderPipeline)
            : SharedGuiCompositor.secondaryMatchesRenderPipeline(renderPipeline)) {
          return index;
        }
      }
    }
    return -1;
  }

  @Unique
  private void waterclient_drawCaptured(
      GuiRenderer guiRenderer,
      Supplier<String> supplier,
      Framebuffer framebuffer,
      GpuBufferSlice gpuBufferSlice,
      GpuBufferSlice gpuBufferSlice2,
      GpuBuffer gpuBuffer,
      IndexType indexType,
      int intValue,
      int intValue2,
      Operation<Void> operation) {
    int intValue3 = intValue;
    boolean flag =
        framebuffer == SharedGuiCompositor.getFramebufferForTertiaryWorldSnapshotWithPanels();
    int intValue4;
    int intValue5;
    int intValue6;
    while (intValue3 < intValue2
        && (intValue6 =
                waterclient_firstBoundary(
                    this.waterclient_findBoundary(intValue3, intValue2, true),
                    intValue4 =
                        flag ? this.waterclient_findRemoteCardMark(intValue3, intValue2, true) : -1,
                    intValue5 =
                        flag
                            ? this.waterclient_findRemoteCardMark(intValue3, intValue2, false)
                            : -1))
            >= intValue3) {
      if (intValue3 < intValue6) {
        operation.call(
            guiRenderer,
            supplier,
            framebuffer,
            gpuBufferSlice,
            gpuBufferSlice2,
            gpuBuffer,
            indexType,
            intValue3,
            intValue6);
      }
      if (intValue6 == intValue4) {
        WorldGuiRenderer.getColorAttachment(framebuffer);
      } else if (intValue6 == intValue5) {
        WorldGuiRenderer.getColorAttachmentView(framebuffer);
      } else {
        BatchedBlurRenderer.getBatchedBlurRenderer().recaptureWorldBackdrop();
      }
      intValue3 = intValue6 + 1;
    }
    if (intValue3 < intValue2) {
      operation.call(
          guiRenderer,
          supplier,
          framebuffer,
          gpuBufferSlice,
          gpuBufferSlice2,
          gpuBuffer,
          indexType,
          intValue3,
          intValue2);
    }
  }

  @Unique
  private int waterclient_findRemoteCardMark(int intValue, int intValue2, boolean flag) {
    int intValue3 = Math.min(intValue2, this.draws.size());
    for (int index = Math.max(0, intValue); index < intValue3; index++) {
      if (this.draws.get(index) instanceof GuiRendererDrawMixin guiRendererDrawMixin) {
        RenderPipeline renderPipeline = guiRendererDrawMixin.waterclient_getPipeline();
        if (flag
            ? SharedGuiCompositor.matchesRenderPipelineWithRenderPipeline(renderPipeline)
            : SharedGuiCompositor.matchesRenderPipeline(renderPipeline)) {
          return index;
        }
      }
    }
    return -1;
  }

  @Unique
  private static int waterclient_firstBoundary(int intValue, int intValue2, int intValue3) {
    int intValue4 = -1;
    if (intValue >= 0) {
      intValue4 = intValue;
    }
    if (intValue2 >= 0 && (intValue4 < 0 || intValue2 < intValue4)) {
      intValue4 = intValue2;
    }
    if (intValue3 >= 0 && (intValue4 < 0 || intValue3 < intValue4)) {
      intValue4 = intValue3;
    }
    return intValue4;
  }

  @Unique
  private int waterclient_findBoundary(int intValue, int intValue2, boolean flag) {
    int intValue3 = Math.min(intValue2, this.draws.size());
    for (int index = Math.max(0, intValue); index < intValue3; index++) {
      if (this.draws.get(index) instanceof GuiRendererDrawMixin guiRendererDrawMixin) {
        RenderPipeline renderPipeline = guiRendererDrawMixin.waterclient_getPipeline();
        if (flag
            ? SharedGuiCompositor.matchesRenderPipelineForSharedGuiCompositor(renderPipeline)
            : SharedGuiCompositor.primaryMatchesRenderPipeline(renderPipeline)) {
          return index;
        }
      }
    }
    return -1;
  }

  @Redirect(
      method = "renderPreparedDraws(Lcom/mojang/blaze3d/buffers/GpuBufferSlice;)V",
      at =
          @At(value = "INVOKE", target = "Lnet/minecraft/client/render/GameRenderer;renderBlur()V"),
      require = 0)
  private void waterclient_cardLayerMidCapture(GameRenderer gameRenderer) {
    if (GuiCaptureHooks.canCaptureActive()) {
      SharedGuiCompositor.resetPrimaryEnabled();
      LegacyClickGuiScreen.ensureInitialized();
      LegacyClickGuiScreen.ensureInitialized();
      LegacyClickGuiScreen.ensureInitialized();
      LegacyClickGuiScreen.ensureInitialized();
    } else {
      LegacyClickGuiScreen.ensureInitialized();
      LegacyClickGuiScreen.ensureInitialized();
      LegacyClickGuiScreen.ensureInitialized();
      if (!LegacyClickGuiScreen.matchesState()) {
        gameRenderer.renderBlur();
      }
    }
  }

  @Redirect(
      method =
          "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lcom/mojang/blaze3d/systems/RenderPass;setPipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;)V"),
      require = 0)
  private void waterclient_trackPipeline(
      RenderPass waterclient_currentRenderPass2, RenderPipeline pipeline) {
    this.waterclient_currentRenderPass = waterclient_currentRenderPass2;
    this.waterclient_blurDrawActive =
        BatchedBlurRenderer.getBatchedBlurRenderer().isBlurPipeline(pipeline);
    this.waterclient_glassDrawActive = GlassRenderer.getGlassRenderer().isGlassPipeline(pipeline);
    this.waterclient_shapeDrawActive = ShapeRenderer.getShapeRenderer().isShapePipeline(pipeline);
    this.waterclient_glowDrawActive = GlowRenderer.getGlowRenderer().isGlowPipeline(pipeline);
    this.waterclient_glassOutlineDrawActive =
        GlassOutlineRenderer.getGlassOutlineRenderer().isGlassOutlinePipeline(pipeline);
    this.waterclient_circleDrawActive =
        CircleRenderer.getCircleRenderer().isCirclePipeline(pipeline);
    this.waterclient_arcDrawActive =
        ArcDividerRenderer.getArcDividerRenderer().isArcPipeline(pipeline);
    this.waterclient_radialGlassDrawActive =
        RadialGlassRenderer.getRadialGlassRenderer().isRadialGlassPipeline(pipeline);
    this.waterclient_sectorMaskDrawActive =
        SectorMaskRenderer.getSectorMaskRenderer().isSectorMaskPipeline(pipeline);
    this.waterclient_pickerDrawActive =
        ColorPickerRenderer.getColorPickerRenderer().isPickerPipeline(pipeline);
    this.waterclient_rectangleDrawActive =
        RectangleRenderer.getRectangleRenderer().isRectanglePipeline(pipeline);
    this.waterclient_halfIconRectangleDrawActive =
        HalfIconRectangleRenderer.getHalfIconRectangleRenderer()
            .isHalfIconRectanglePipeline(pipeline);
    this.waterclient_halftoneRectangleDrawActive =
        HalftoneRectangleRenderer.getHalftoneRectangleRenderer()
            .isHalftoneRectanglePipeline(pipeline);
    this.waterclient_zippyDrawActive = ZippyRenderer.getZippyRenderer().isZippyPipeline(pipeline);
    this.waterclient_outlineDrawActive =
        OutlineRenderer.getOutlineRenderer().isOutlinePipeline(pipeline);
    this.waterclient_outline360DrawActive =
        AngularOutlineRenderer.getAngularOutlineRenderer().isOutline360Pipeline(pipeline);
    this.waterclient_imageDrawActive = ImageRenderer.getImageRenderer().isImagePipeline(pipeline);
    this.waterclient_lineDrawActive = LineRenderer.getLineRenderer().isLinePipeline(pipeline);
    this.waterclient_rippleDrawActive =
        RippleRenderer.getRippleRenderer().isRipplePipeline(pipeline);
    this.waterclient_shimmerDrawActive =
        ShimmerRenderer.getShimmerRenderer().isShimmerPipeline(pipeline);
    this.waterclient_itemDrawActive = RenderItem.isItemPipeline(pipeline);
    waterclient_currentRenderPass2.setPipeline(pipeline);
  }

  @Inject(
      method =
          "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V",
      at =
          @At(
              value = "INVOKE",
              target = "Lcom/mojang/blaze3d/systems/RenderPass;drawIndexed(IIII)V",
              shift = Shift.BEFORE),
      require = 0)
  private void waterclient_bindBlurParams(CallbackInfo callbackInfo) {
    if (this.waterclient_blurDrawActive && this.waterclient_currentRenderPass != null) {
      BatchedBlurRenderer.getBatchedBlurRenderer()
          .bindBlurParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_glassDrawActive && this.waterclient_currentRenderPass != null) {
      GlassRenderer.getGlassRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_shapeDrawActive && this.waterclient_currentRenderPass != null) {
      ShapeRenderer.getShapeRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_glowDrawActive && this.waterclient_currentRenderPass != null) {
      GlowRenderer.getGlowRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_glassOutlineDrawActive && this.waterclient_currentRenderPass != null) {
      GlassOutlineRenderer.getGlassOutlineRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_circleDrawActive && this.waterclient_currentRenderPass != null) {
      CircleRenderer.getCircleRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_arcDrawActive && this.waterclient_currentRenderPass != null) {
      ArcDividerRenderer.getArcDividerRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_radialGlassDrawActive && this.waterclient_currentRenderPass != null) {
      RadialGlassRenderer.getRadialGlassRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_sectorMaskDrawActive && this.waterclient_currentRenderPass != null) {
      SectorMaskRenderer.getSectorMaskRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_pickerDrawActive && this.waterclient_currentRenderPass != null) {
      ColorPickerRenderer.getColorPickerRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_rectangleDrawActive && this.waterclient_currentRenderPass != null) {
      RectangleRenderer.getRectangleRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_halfIconRectangleDrawActive
        && this.waterclient_currentRenderPass != null) {
      HalfIconRectangleRenderer.getHalfIconRectangleRenderer()
          .bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_halftoneRectangleDrawActive
        && this.waterclient_currentRenderPass != null) {
      HalftoneRectangleRenderer.getHalftoneRectangleRenderer()
          .bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_zippyDrawActive && this.waterclient_currentRenderPass != null) {
      ZippyRenderer.getZippyRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_outlineDrawActive && this.waterclient_currentRenderPass != null) {
      OutlineRenderer.getOutlineRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_outline360DrawActive && this.waterclient_currentRenderPass != null) {
      AngularOutlineRenderer.getAngularOutlineRenderer()
          .bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_imageDrawActive && this.waterclient_currentRenderPass != null) {
      ImageRenderer.getImageRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_lineDrawActive && this.waterclient_currentRenderPass != null) {
      LineRenderer.getLineRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_rippleDrawActive && this.waterclient_currentRenderPass != null) {
      RippleRenderer.getRippleRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_shimmerDrawActive && this.waterclient_currentRenderPass != null) {
      ShimmerRenderer.getShimmerRenderer().bindParams(this.waterclient_currentRenderPass);
    }
    if (this.waterclient_itemDrawActive && this.waterclient_currentRenderPass != null) {
      RenderItem.getItemRenderer(this.waterclient_currentRenderPass);
    }
  }

  @Inject(
      method =
          "render(Lnet/minecraft/client/gui/render/GuiRenderer$Draw;Lcom/mojang/blaze3d/systems/RenderPass;Lcom/mojang/blaze3d/buffers/GpuBuffer;Lcom/mojang/blaze3d/vertex/VertexFormat$class_5595;)V",
      at = @At("RETURN"),
      require = 0)
  private void waterclient_clearTrackedPipeline(CallbackInfo callbackInfo) {
    this.waterclient_currentRenderPass = null;
    this.waterclient_blurDrawActive = false;
    this.waterclient_glassDrawActive = false;
    this.waterclient_shapeDrawActive = false;
    this.waterclient_glowDrawActive = false;
    this.waterclient_glassOutlineDrawActive = false;
    this.waterclient_circleDrawActive = false;
    this.waterclient_arcDrawActive = false;
    this.waterclient_radialGlassDrawActive = false;
    this.waterclient_sectorMaskDrawActive = false;
    this.waterclient_pickerDrawActive = false;
    this.waterclient_rectangleDrawActive = false;
    this.waterclient_halfIconRectangleDrawActive = false;
    this.waterclient_halftoneRectangleDrawActive = false;
    this.waterclient_zippyDrawActive = false;
    this.waterclient_outlineDrawActive = false;
    this.waterclient_outline360DrawActive = false;
    this.waterclient_imageDrawActive = false;
    this.waterclient_lineDrawActive = false;
    this.waterclient_itemDrawActive = false;
    this.waterclient_rippleDrawActive = false;
    this.waterclient_shimmerDrawActive = false;
  }
}
