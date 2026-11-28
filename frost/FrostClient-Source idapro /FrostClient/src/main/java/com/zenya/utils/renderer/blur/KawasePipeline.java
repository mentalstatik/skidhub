package com.zenya.utils.renderer.blur;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderPass;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.FilterMode;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.textures.TextureFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.zenya.ZenyaClient;
import com.zenya.module.modules.client.GuiSettings;
import com.zenya.utils.renderer.RenderUtil;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.Framebuffer;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.UniformType;
import net.minecraft.util.Identifier;
import org.joml.Matrix4f;
import org.lwjgl.system.MemoryStack;

import java.nio.ByteBuffer;
import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalInt;

/** Shared, rate-limited backdrop with GPU and asynchronous CPU-assisted filters. */
public final class KawasePipeline {
    private static final int COMPOSITE_UNIFORM_SIZE = 176;
    private static final int BLUR_UNIFORM_SIZE = 16;
    private static final int COMPOSITE_BUFFER_COUNT = 256;

    private static RenderPipeline downsamplePipeline;
    private static RenderPipeline blurPipeline;
    private static RenderPipeline compositePipeline;
    private static boolean downsampleValid;
    private static boolean blurValid;
    private static boolean compositeValid;
    private static boolean initialized;
    private static boolean gpuInfoLogged;
    private static boolean fallbackActive;

    private static GpuBuffer horizontalUniform;
    private static GpuBuffer verticalUniform;
    private static final GpuBuffer[] compositeUniforms = new GpuBuffer[COMPOSITE_BUFFER_COUNT];
    private static int compositeBufferIndex;

    private static GpuTexture downsampleTexture;
    private static GpuTextureView downsampleView;
    private static GpuTexture pingTexture;
    private static GpuTextureView pingView;
    private static GpuTexture blurredTexture;
    private static GpuTextureView blurredView;
    private static int fullWidth;
    private static int fullHeight;
    private static int blurWidth;
    private static int blurHeight;
    private static int resourceScale;
    private static boolean frameCaptured;
    private static boolean cachedBlurValid;
    private static long successfulFrames;
    private static long lastCaptureNanos;
    private static boolean cpuModeActive;
    private static boolean outputBlurred;
    private static CpuBackdrop cpuBackdrop;

    private KawasePipeline() {}

    public static void init() {
        if (initialized) return;
        initialized = true;
        GpuDevice device = RenderSystem.getDevice();
        logGpuInfo(device);

        downsamplePipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "blur_downsample"))
                .withVertexShader(Identifier.of("zenya", "blur_downsample_vertex"))
                .withFragmentShader(Identifier.of("zenya", "blur_downsample_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withSampler("Sampler0").withoutBlend()
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false)
                .withCull(false).build();
        blurPipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "blur_separable"))
                .withVertexShader(Identifier.of("zenya", "blur_pass_vertex"))
                .withFragmentShader(Identifier.of("zenya", "blur_pass_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("BlurUniforms", UniformType.UNIFORM_BUFFER).withSampler("Sampler0")
                .withoutBlend().withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false)
                .withCull(false).build();
        compositePipeline = RenderPipeline.builder()
                .withLocation(Identifier.of("zenya", "kawase_blur"))
                .withVertexShader(Identifier.of("zenya", "kawase_blur_vertex"))
                .withFragmentShader(Identifier.of("zenya", "kawase_blur_fragment"))
                .withVertexFormat(VertexFormat.builder().build(), VertexFormat.DrawMode.TRIANGLES)
                .withUniform("Uniforms", UniformType.UNIFORM_BUFFER).withSampler("Sampler0")
                .withBlend(BlendFunction.TRANSLUCENT)
                .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withDepthWrite(false)
                .withCull(false).build();

        downsampleValid = compile(device, downsamplePipeline, "downsample");
        blurValid = compile(device, blurPipeline, "horizontal/vertical blur");
        compositeValid = compile(device, compositePipeline, "rounded composite");
        fallbackActive = !blurValid;
        if (fallbackActive) warn("Main blur shader failed; activating the downsample-only fallback.", null);

        try {
            horizontalUniform = device.createBuffer(() -> "Frost Blur Horizontal Uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, BLUR_UNIFORM_SIZE);
            verticalUniform = device.createBuffer(() -> "Frost Blur Vertical Uniforms",
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, BLUR_UNIFORM_SIZE);
        } catch (Throwable error) {
            compositeValid = false;
            warn("Could not create blur uniform buffers; glass film fallback will remain visible.", error);
        }
    }

    /** Share one small backdrop across all panels, including the module list. */
    public static void captureFramebuffer() {
        frameCaptured = false;
        try {
            if (!initialized) init();
            if (!downsampleValid || !compositeValid) {
                cachedBlurValid = false;
                return;
            }
            Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
            if (!validFramebuffer(framebuffer)) {
                cachedBlurValid = false;
                return;
            }
            boolean cpu = GuiSettings.cpuBlurEnabled();
            if (cpu != cpuModeActive) {
                cpuModeActive = cpu;
                if (cpuBackdrop != null) cpuBackdrop.invalidate();
                cachedBlurValid = outputBlurred = false;
                lastCaptureNanos = 0;
            }
            int scale = cpu ? Math.max(4, Math.max((framebuffer.textureWidth + 319) / 320,
                    (framebuffer.textureHeight + 179) / 180)) : GuiSettings.blurDownsampleScale();
            ensureTextures(framebuffer.textureWidth, framebuffer.textureHeight, scale);
            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            if (cpu) {
                if (cpuBackdrop == null) cpuBackdrop = new CpuBackdrop();
                if (cpuBackdrop.uploadCompleted(encoder, blurredTexture, blurWidth, blurHeight)) {
                    outputBlurred = true;
                }
                if (cpuBackdrop.hasFailed()) outputBlurred = false;
            }
            long now = System.nanoTime();
            if (cachedBlurValid && ((cpu && cpuBackdrop.isBusy())
                    || now - lastCaptureNanos < GuiSettings.blurRefreshIntervalNanos())) {
                frameCaptured = true;
                return;
            }
            // Source and destination are different targets. A full-resolution
            // framebuffer copy and full-resolution capture texture are unnecessary.
            renderFullscreen(encoder, "Frost Blur Downsample", downsamplePipeline,
                    framebuffer.getColorAttachmentView(), downsampleView, null);
            if (cpu) {
                cpuBackdrop.request(encoder, downsampleTexture, blurWidth, blurHeight);
                fallbackActive = !outputBlurred;
            } else if (blurValid) {
                writeDirectionUniform(encoder, horizontalUniform, 1.0f / blurWidth, 0.0f,
                        GuiSettings.blurRadiusMultiplier());
                renderFullscreen(encoder, "Frost Blur Horizontal", blurPipeline,
                        downsampleView, pingView, horizontalUniform);
                writeDirectionUniform(encoder, verticalUniform, 0.0f, 1.0f / blurHeight,
                        GuiSettings.blurRadiusMultiplier());
                renderFullscreen(encoder, "Frost Blur Vertical", blurPipeline,
                        pingView, blurredView, verticalUniform);
                outputBlurred = true;
                fallbackActive = false;
            } else {
                outputBlurred = false;
                fallbackActive = true;
            }
            cachedBlurValid = frameCaptured = true;
            lastCaptureNanos = now;
            successfulFrames++;
            if (debug() && (successfulFrames == 1 || successfulFrames % 600 == 0)) {
                ZenyaClient.LOGGER.info("[Frost Blur] cached={}x{}, CPU assist={}, fallback={}",
                        blurWidth, blurHeight, cpu, fallbackActive);
            }
        } catch (Throwable error) {
            cachedBlurValid = false;
            activateFallback("Backdrop failed; using translucent frost.", error);
        }
    }

    public static void endFramebufferCapture() { frameCaptured = false; }

    public static void invalidateCache() {
        cachedBlurValid = frameCaptured = false;
        lastCaptureNanos = 0;
    }

    public static void draw(Matrix4f matrix, float x, float y, float width, float height,
                            float radius, float strength, float z) {
        drawSurface(matrix, x, y, width, height, radius, radius, radius, radius, 0, 0, 0, z);
    }

    /** Composite the backdrop and translucent surface together, in one draw. */
    public static boolean drawSurface(Matrix4f matrix, float x, float y, float width, float height,
                                      float tl, float tr, float br, float bl,
                                      int top, int middle, int bottom, float z) {
        if (!cachedBlurValid || !compositeValid) return false;
        GpuTextureView texture = getBlurTextureView();
        if (!validView(texture)) return false;
        Framebuffer framebuffer = MinecraftClient.getInstance().getFramebuffer();
        if (!validFramebuffer(framebuffer)) return false;

        try (MemoryStack stack = MemoryStack.stackPush()) {
            GpuBuffer uniform = nextCompositeUniform();
            if (uniform == null) return false;
            ByteBuffer data = stack.malloc(COMPOSITE_UNIFORM_SIZE);
            putMatrix(data, matrix);
            data.position(64);
            data.putFloat(x).putFloat(y).putFloat(width).putFloat(height);
            data.putFloat(framebuffer.textureWidth).putFloat(framebuffer.textureHeight)
                    .putFloat(0).putFloat(0);
            data.putFloat(z).putFloat(0).putFloat(0).putFloat(0);
            data.putFloat(tl).putFloat(tr).putFloat(br).putFloat(bl);
            putColor(data, top);
            putColor(data, middle);
            putColor(data, bottom);
            data.flip();

            CommandEncoder encoder = RenderSystem.getDevice().createCommandEncoder();
            encoder.writeToBuffer(uniform.slice(), data);
            try (RenderPass pass = encoder.createRenderPass(() -> "Frost Rounded Blur Composite",
                    framebuffer.getColorAttachmentView(), OptionalInt.empty(),
                    framebuffer.getDepthAttachmentView(), OptionalDouble.empty())) {
                RenderUtil.applyScissor(pass);
                pass.setPipeline(compositePipeline);
                pass.setUniform("Uniforms", uniform);
                pass.bindTexture("Sampler0", texture, linearSampler());
                pass.draw(0, 6);
            }
            return true;
        } catch (Throwable error) {
            activateFallback("Rounded blur composite failed.", error);
            return false;
        }
    }

    private static void putColor(ByteBuffer data, int color) {
        data.putFloat(((color >>> 16) & 255) / 255f).putFloat(((color >>> 8) & 255) / 255f)
                .putFloat((color & 255) / 255f).putFloat(((color >>> 24) & 255) / 255f);
    }

    /** Shared final texture used by both blur and liquid-glass composites. */
    public static GpuTextureView getBlurTextureView() {
        if (!cachedBlurValid) return null;
        return outputBlurred ? blurredView : downsampleView;
    }

    public static int getSourceWidth() { return fullWidth; }
    public static int getSourceHeight() { return fullHeight; }
    public static boolean hasCachedBlur() { return cachedBlurValid && validView(getBlurTextureView()); }
    public static boolean isFrameCaptured() { return frameCaptured; }

    private static void renderFullscreen(CommandEncoder encoder, String label, RenderPipeline pipeline,
                                         GpuTextureView source, GpuTextureView destination, GpuBuffer uniform) {
        if (!validView(source) || !validView(destination)) {
            throw new IllegalStateException(label + " received a closed or missing texture view");
        }
        try (RenderPass pass = encoder.createRenderPass(() -> label, destination, OptionalInt.of(0))) {
            pass.setPipeline(pipeline);
            if (uniform != null) pass.setUniform("BlurUniforms", uniform);
            pass.bindTexture("Sampler0", source, linearSampler());
            pass.draw(0, 3);
        }
    }

    private static void writeDirectionUniform(CommandEncoder encoder, GpuBuffer target,
                                              float texelX, float texelY, float radius) {
        try (MemoryStack stack = MemoryStack.stackPush()) {
            ByteBuffer data = stack.malloc(BLUR_UNIFORM_SIZE);
            data.putFloat(texelX).putFloat(texelY).putFloat(Math.max(0.75f, radius)).putFloat(0.0f).flip();
            encoder.writeToBuffer(target.slice(), data);
        }
    }

    private static void ensureTextures(int width, int height, int scale) {
        int safeScale = Math.max(2, scale);
        int targetWidth = Math.max(1, width / safeScale);
        int targetHeight = Math.max(1, height / safeScale);
        if (downsampleTexture != null && !downsampleTexture.isClosed()
                && fullWidth == width && fullHeight == height
                && blurWidth == targetWidth && blurHeight == targetHeight) return;

        closeTextures();
        GpuDevice device = RenderSystem.getDevice();
        int max = device.getMaxTextureSize();
        if (width <= 0 || height <= 0 || width > max || height > max) {
            throw new IllegalArgumentException("Unsupported framebuffer dimensions " + width + "x" + height
                    + " (GPU maximum " + max + ")");
        }
        int sampleUsage = GpuTexture.USAGE_TEXTURE_BINDING | GpuTexture.USAGE_RENDER_ATTACHMENT
                | GpuTexture.USAGE_COPY_SRC | GpuTexture.USAGE_COPY_DST;
        downsampleTexture = device.createTexture(() -> "frost:blur_downsample",
                sampleUsage, TextureFormat.RGBA8, targetWidth, targetHeight, 1, 1);
        downsampleView = device.createTextureView(downsampleTexture);
        pingTexture = device.createTexture(() -> "frost:blur_ping",
                sampleUsage, TextureFormat.RGBA8, targetWidth, targetHeight, 1, 1);
        pingView = device.createTextureView(pingTexture);
        blurredTexture = device.createTexture(() -> "frost:blur_final",
                sampleUsage, TextureFormat.RGBA8, targetWidth, targetHeight, 1, 1);
        blurredView = device.createTextureView(blurredTexture);
        fullWidth = width;
        fullHeight = height;
        blurWidth = targetWidth;
        blurHeight = targetHeight;
        resourceScale = safeScale;

        if (!validView(downsampleView)
                || !validView(pingView) || !validView(blurredView)) {
            closeTextures();
            throw new IllegalStateException("GPU returned an invalid blur texture or view");
        }
        if (debug()) {
            ZenyaClient.LOGGER.info("[Frost Blur] textures created: capture={}x{} RGBA8, passes={}x{} RGBA8, scale=1/{}",
                    width, height, targetWidth, targetHeight, safeScale);
        }
    }

    private static boolean validFramebuffer(Framebuffer framebuffer) {
        return framebuffer != null && framebuffer.textureWidth > 0 && framebuffer.textureHeight > 0
                && framebuffer.getColorAttachment() != null && !framebuffer.getColorAttachment().isClosed()
                && validView(framebuffer.getColorAttachmentView());
    }

    private static boolean validView(GpuTextureView view) {
        return view != null && !view.isClosed() && view.texture() != null && !view.texture().isClosed()
                && view.getWidth(0) > 0 && view.getHeight(0) > 0;
    }

    private static GpuSampler linearSampler() {
        return RenderSystem.getSamplerCache().get(FilterMode.LINEAR);
    }

    private static GpuBuffer nextCompositeUniform() {
        int slot = compositeBufferIndex;
        GpuBuffer buffer = compositeUniforms[slot];
        if (buffer == null) {
            buffer = RenderSystem.getDevice().createBuffer(() -> "Frost Blur Composite Uniforms " + slot,
                    GpuBuffer.USAGE_UNIFORM | GpuBuffer.USAGE_COPY_DST, COMPOSITE_UNIFORM_SIZE);
            compositeUniforms[slot] = buffer;
        }
        compositeBufferIndex = (slot + 1) % compositeUniforms.length;
        return buffer;
    }

    private static void putMatrix(ByteBuffer data, Matrix4f matrix) {
        data.putFloat(matrix.m00()).putFloat(matrix.m01()).putFloat(matrix.m02()).putFloat(matrix.m03());
        data.putFloat(matrix.m10()).putFloat(matrix.m11()).putFloat(matrix.m12()).putFloat(matrix.m13());
        data.putFloat(matrix.m20()).putFloat(matrix.m21()).putFloat(matrix.m22()).putFloat(matrix.m23());
        data.putFloat(matrix.m30()).putFloat(matrix.m31()).putFloat(matrix.m32()).putFloat(matrix.m33());
    }

    private static boolean compile(GpuDevice device, RenderPipeline pipeline, String name) {
        try {
            CompiledRenderPipeline compiled = device.precompilePipeline(pipeline);
            if (compiled != null && compiled.isValid()) {
                if (debug()) ZenyaClient.LOGGER.info("[Frost Blur] {} shader compiled successfully", name);
                return true;
            }
            warn("The " + name + " shader did not compile/link. Driver messages: " + debugMessages(device), null);
        } catch (Throwable error) {
            warn("Exception while compiling/linking the " + name + " shader. Driver messages: "
                    + debugMessages(device), error);
        }
        return false;
    }

    private static void logGpuInfo(GpuDevice device) {
        if (gpuInfoLogged || !debug()) return;
        gpuInfoLogged = true;
        ZenyaClient.LOGGER.info("[Frost Blur] GPU vendor='{}', renderer='{}', backend='{}', version='{}', maxTextureSize={}",
                safe(device.getVendor()), safe(device.getRenderer()), safe(device.getBackendName()),
                safe(device.getVersion()), device.getMaxTextureSize());
        ZenyaClient.LOGGER.info("[Frost Blur] implementation: {}", safe(device.getImplementationInformation()));
    }

    private static String debugMessages(GpuDevice device) {
        try {
            List<String> messages = device.getLastDebugMessages();
            return messages == null || messages.isEmpty() ? "none reported" : String.join(" | ", messages);
        } catch (Throwable ignored) { return "unavailable"; }
    }

    private static String safe(String value) { return value == null ? "unknown" : value; }
    private static boolean debug() { return GuiSettings.blurDebugEnabled(); }

    private static void activateFallback(String message, Throwable error) {
        fallbackActive = true;
        if (debug()) warn(message + " Fallback active.", error);
    }

    private static void warn(String message, Throwable error) {
        if (error == null) ZenyaClient.LOGGER.warn("[Frost Blur] {}", message);
        else ZenyaClient.LOGGER.warn("[Frost Blur] {}", message, error);
    }

    private static void closeTextures() {
        if (cpuBackdrop != null) cpuBackdrop.invalidate();
        close(downsampleView); close(downsampleTexture);
        close(pingView); close(pingTexture);
        close(blurredView); close(blurredTexture);
        downsampleView = pingView = blurredView = null;
        downsampleTexture = pingTexture = blurredTexture = null;
        fullWidth = fullHeight = blurWidth = blurHeight = resourceScale = 0;
        cachedBlurValid = frameCaptured = outputBlurred = false;
        lastCaptureNanos = 0;
    }

    private static void close(AutoCloseable resource) {
        if (resource == null) return;
        try { resource.close(); }
        catch (Exception error) { if (debug()) warn("Failed to close an old blur GPU resource.", error); }
    }

    public static void shutdown() {
        closeTextures();
        if (cpuBackdrop != null) cpuBackdrop.close();
        cpuBackdrop = null;
        close(horizontalUniform); close(verticalUniform);
        horizontalUniform = verticalUniform = null;
        for (int i = 0; i < compositeUniforms.length; i++) {
            close(compositeUniforms[i]);
            compositeUniforms[i] = null;
        }
        downsamplePipeline = blurPipeline = compositePipeline = null;
        downsampleValid = blurValid = compositeValid = initialized = false;
        fallbackActive = false;
        compositeBufferIndex = 0;
        successfulFrames = 0;
    }
}
