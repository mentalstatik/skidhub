package com.drdonut.modules;

import com.drdonut.SixSevenClient;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.system.MemoryUtil;

public final class NanoVGRenderer {

    public static final String XUONG_FONT_NAME;

    public static final String VANILLA_FONT_NAME;

    private static NanoVGRenderer instance;

    private final long context;

    private boolean xuongFontLoaded;

    private boolean vanillaFontLoaded;

    private final List<ByteBuffer> fontBuffers = new ArrayList<>();

    private String activeFont = "xuong";

    private final ArrayDeque<Float> alphaStack = new ArrayDeque<>();

    private float globalAlpha = 1.0F;

    private NanoVGRenderer() {
        this.context = NanoVGGL3.nvgCreate(1);
        if (this.context == 0L) {
            throw new IllegalStateException("Failed to create NanoVG context");
        }
        this.xuongFontLoaded = this.loadFont("xuong", "assets/sixsevenclient/fonts/Xuong-Regular.ttf");
        this.vanillaFontLoaded = this.loadFont("vanilla", "assets/sixsevenclient/fonts/Monocraft.ttf");
        if (this.xuongFontLoaded && this.vanillaFontLoaded) {
            NanoVG.nvgAddFallbackFont(this.context, "xuong", "vanilla");
        }
    }

    public static NanoVGRenderer get() {
        if (instance == null) {
            instance = new NanoVGRenderer();
        }
        return instance;
    }

    public long ctx() {
        return this.context;
    }

    private boolean loadFont(String fontName, String resourcePath) {
        try (InputStream inputStream = NanoVGRenderer.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                SixSevenClient.LOGGER.warn("Font resource missing: {}", resourcePath);
                return false;
            } else {
                byte[] fontBytes = inputStream.readAllBytes();
                ByteBuffer byteBuffer = MemoryUtil.memAlloc(fontBytes.length);
                byteBuffer.put(fontBytes).flip();
                int fontId = NanoVG.nvgCreateFontMem(this.context, fontName, byteBuffer, false);
                if (fontId == -1) {
                    MemoryUtil.memFree(byteBuffer);
                    SixSevenClient.LOGGER.warn("NanoVG rejected font {}", resourcePath);
                    return false;
                } else {
                    this.fontBuffers.add(byteBuffer);
                    return true;
                }
            }
        } catch (IOException exception) {
            SixSevenClient.LOGGER.error("Failed to load font {}", resourcePath, exception);
            return false;
        }
    }

    public void setFontMode(String mode) {
        this.activeFont = "Xuong".equals(mode) && this.xuongFontLoaded ? "xuong" : (this.vanillaFontLoaded ? "vanilla" : (this.xuongFontLoaded ? "xuong" : null));
    }

    public boolean hasFont() {
        return this.activeFont != null;
    }

    public void beginFrame(float width, float height, float pixelRatio) {
        this.alphaStack.clear();
        this.globalAlpha = 1.0F;
        NanoVG.nvgBeginFrame(this.context, width, height, pixelRatio);
    }

    public void endFrame() {
        NanoVG.nvgEndFrame(this.context);
    }

    public void save() {
        this.alphaStack.push(this.globalAlpha);
        NanoVG.nvgSave(this.context);
    }

    public void restore() {
        if (!this.alphaStack.isEmpty()) {
            this.globalAlpha = this.alphaStack.pop();
        }
        NanoVG.nvgRestore(this.context);
    }

    public void scale(float factor) {
        NanoVG.nvgScale(this.context, factor, factor);
    }

    public void translate(float x, float y) {
        NanoVG.nvgTranslate(this.context, x, y);
    }

    public void alpha(float alpha) {
        this.globalAlpha = this.globalAlpha * Math.clamp(alpha, 0.0F, 1.0F);
        NanoVG.nvgGlobalAlpha(this.context, this.globalAlpha);
    }

    public void scissor(float x, float y, float width, float height) {
        NanoVG.nvgIntersectScissor(this.context, x, y, width, height);
    }

    public void rect(float x, float y, float width, float height, float radius, int fillColor) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgRoundedRect(this.context, x, y, width, height, radius);
            NanoVG.nvgFillColor(this.context, color(stack, fillColor));
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void rectGradient(float x, float y, float width, float height, float radius, int startColor, int endColor, boolean vertical) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NVGPaint paint = NVGPaint.malloc(stack);
            float endX = vertical ? x : x + width;
            float endY = vertical ? y + height : y;
            NanoVG.nvgLinearGradient(this.context, x, y, endX, endY, color(stack, startColor), color(stack, endColor), paint);
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgRoundedRect(this.context, x, y, width, height, radius);
            NanoVG.nvgFillPaint(this.context, paint);
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void rectVaryingGradient(float x, float y, float width, float height, float topLeftRadius, float topRightRadius, float bottomRightRadius, float bottomLeftRadius, int startColor, int endColor) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NVGPaint paint = NVGPaint.malloc(stack);
            NanoVG.nvgLinearGradient(this.context, x, y, x, y + height, color(stack, startColor), color(stack, endColor), paint);
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgRoundedRectVarying(this.context, x, y, width, height, topLeftRadius, topRightRadius, bottomRightRadius, bottomLeftRadius);
            NanoVG.nvgFillPaint(this.context, paint);
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void chevron(float x, float y, float size, float thickness, int color, boolean pointUp) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            if (pointUp) {
                NanoVG.nvgMoveTo(this.context, x - size, y - size / 2.0F);
                NanoVG.nvgLineTo(this.context, x, y + size / 2.0F);
                NanoVG.nvgLineTo(this.context, x + size, y - size / 2.0F);
            } else {
                NanoVG.nvgMoveTo(this.context, x - size / 2.0F, y - size);
                NanoVG.nvgLineTo(this.context, x + size / 2.0F, y);
                NanoVG.nvgLineTo(this.context, x - size / 2.0F, y + size);
            }
            NanoVG.nvgStrokeColor(this.context, color(stack, color));
            NanoVG.nvgStrokeWidth(this.context, thickness);
            NanoVG.nvgLineCap(this.context, 1);
            NanoVG.nvgLineJoin(this.context, 1);
            NanoVG.nvgStroke(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void triangle(float x1, float y1, float x2, float y2, float x3, float y3, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgMoveTo(this.context, x1, y1);
            NanoVG.nvgLineTo(this.context, x2, y2);
            NanoVG.nvgLineTo(this.context, x3, y3);
            NanoVG.nvgClosePath(this.context);
            NanoVG.nvgFillColor(this.context, color(stack, color));
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void rectOutline(float x, float y, float width, float height, float radius, float thickness, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgRoundedRect(this.context, x + thickness / 2.0F, y + thickness / 2.0F, width - thickness, height - thickness, radius);
            NanoVG.nvgStrokeColor(this.context, color(stack, color));
            NanoVG.nvgStrokeWidth(this.context, thickness);
            NanoVG.nvgStroke(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void glow(float x, float y, float width, float height, float radius, float spread, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NVGPaint paint = NVGPaint.malloc(stack);
            NanoVG.nvgBoxGradient(this.context, x, y, width, height, radius, spread * 2.0F, color(stack, color), color(stack, ArgbColorMath.withAlpha(color, 0)), paint);
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgRoundedRect(this.context, x - spread, y - spread, width + spread * 2.0F, height + spread * 2.0F, radius + spread);
            NanoVG.nvgFillPaint(this.context, paint);
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void circle(float x, float y, float radius, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgCircle(this.context, x, y, radius);
            NanoVG.nvgFillColor(this.context, color(stack, color));
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void circleGlow(float x, float y, float radius, float spread, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NVGPaint paint = NVGPaint.malloc(stack);
            NanoVG.nvgRadialGradient(this.context, x, y, radius * 0.25F, radius + spread, color(stack, color), color(stack, ArgbColorMath.withAlpha(color, 0)), paint);
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgCircle(this.context, x, y, radius + spread);
            NanoVG.nvgFillPaint(this.context, paint);
            NanoVG.nvgFill(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void line(float x1, float y1, float x2, float y2, float thickness, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgMoveTo(this.context, x1, y1);
            NanoVG.nvgLineTo(this.context, x2, y2);
            NanoVG.nvgStrokeColor(this.context, color(stack, color));
            NanoVG.nvgStrokeWidth(this.context, thickness);
            NanoVG.nvgLineCap(this.context, 1);
            NanoVG.nvgStroke(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void checkmark(float x, float y, float size, float thickness, int color) {
        float startX = x + size * 0.22F;
        float startY = y + size * 0.55F;
        float midX = x + size * 0.42F;
        float midY = y + size * 0.74F;
        float endX = x + size * 0.78F;
        float endY = y + size * 0.3F;
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgMoveTo(this.context, startX, startY);
            NanoVG.nvgLineTo(this.context, midX, midY);
            NanoVG.nvgLineTo(this.context, endX, endY);
            NanoVG.nvgStrokeColor(this.context, color(stack, color));
            NanoVG.nvgStrokeWidth(this.context, thickness);
            NanoVG.nvgLineCap(this.context, 1);
            NanoVG.nvgLineJoin(this.context, 1);
            NanoVG.nvgStroke(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void cross(float x, float y, float size, float thickness, int color) {
        float inset = size * 0.3F;
        this.line(x + inset, y + inset, x + size - inset, y + size - inset, thickness, color);
        this.line(x + size - inset, y + inset, x + inset, y + size - inset, thickness, color);
    }

    public float text(String text, float x, float y, float fontSize, int color) {
        return this.text(text, x, y, fontSize, color, this.activeFont);
    }

    public float text(String text, float x, float y, float fontSize, int color, String fontName) {
        if (fontName == null) {
            return 0.0F;
        }
        MemoryStack stack = MemoryStack.stackPush();
        float advance;
        try {
            NanoVG.nvgFontFace(this.context, fontName);
            NanoVG.nvgFontSize(this.context, fontSize);
            NanoVG.nvgTextAlign(this.context, 17);
            NanoVG.nvgFillColor(this.context, color(stack, color));
            advance = NanoVG.nvgText(this.context, x, y, text) - x;
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
        return advance;
    }

    public float textGradient(String text, float x, float y, float fontSize, int startColor, int endColor) {
        if (this.activeFont == null) {
            return 0.0F;
        }
        MemoryStack stack = MemoryStack.stackPush();
        float advance;
        try {
            NVGPaint paint = NVGPaint.malloc(stack);
            NanoVG.nvgLinearGradient(this.context, x, y - fontSize / 2.0F, x, y + fontSize / 2.0F, color(stack, startColor), color(stack, endColor), paint);
            NanoVG.nvgFontFace(this.context, this.activeFont);
            NanoVG.nvgFontSize(this.context, fontSize);
            NanoVG.nvgTextAlign(this.context, 17);
            NanoVG.nvgFillPaint(this.context, paint);
            advance = NanoVG.nvgText(this.context, x, y, text) - x;
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
        return advance;
    }

    public void textGlow(String text, float x, float y, float fontSize, int color) {
        if (this.activeFont != null) {
            MemoryStack stack = MemoryStack.stackPush();
            try {
                NanoVG.nvgFontFace(this.context, this.activeFont);
                NanoVG.nvgFontSize(this.context, fontSize);
                NanoVG.nvgTextAlign(this.context, 17);
                NanoVG.nvgFontBlur(this.context, 4.0F);
                NanoVG.nvgFillColor(this.context, color(stack, color));
                NanoVG.nvgText(this.context, x, y, text);
                NanoVG.nvgFontBlur(this.context, 0.0F);
            } catch (Throwable exception) {
                if (stack != null) {
                    try {
                        stack.close();
                    } catch (Throwable suppressed) {
                        exception.addSuppressed(suppressed);
                    }
                }
                throw exception;
            }
            if (stack != null) {
                stack.close();
            }
        }
    }

    public float textTruncated(String text, float x, float y, float fontSize, int color, float maxWidth) {
        if (this.textWidth(text, fontSize) <= maxWidth) {
            return this.text(text, x, y, fontSize, color);
        }
        String truncated = text;
        while (truncated.length() > 1 && this.textWidth(truncated + "…", fontSize) > maxWidth) {
            truncated = truncated.substring(0, truncated.length() - 1);
        }
        return this.text(truncated + "…", x, y, fontSize, color);
    }

    public float textWidth(String text, float fontSize) {
        if (this.activeFont == null) {
            return 0.0F;
        }
        NanoVG.nvgFontFace(this.context, this.activeFont);
        NanoVG.nvgFontSize(this.context, fontSize);
        NanoVG.nvgTextAlign(this.context, 17);
        return NanoVG.nvgTextBounds(this.context, 0.0F, 0.0F, text, (FloatBuffer) null);
    }

    public void rotate(float radians) {
        NanoVG.nvgRotate(this.context, radians);
    }

    public void imagePattern(int imageId, float offsetX, float offsetY, float extentX, float extentY, float x, float y, float width, float height, float alpha) {
        if (imageId > 0) {
            MemoryStack stack = MemoryStack.stackPush();
            try {
                NVGPaint paint = NVGPaint.malloc(stack);
                NanoVG.nvgImagePattern(this.context, offsetX, offsetY, extentX, extentY, 0.0F, imageId, alpha, paint);
                NanoVG.nvgBeginPath(this.context);
                NanoVG.nvgRect(this.context, x, y, width, height);
                NanoVG.nvgFillPaint(this.context, paint);
                NanoVG.nvgFill(this.context);
            } catch (Throwable exception) {
                if (stack != null) {
                    try {
                        stack.close();
                    } catch (Throwable suppressed) {
                        exception.addSuppressed(suppressed);
                    }
                }
                throw exception;
            }
            if (stack != null) {
                stack.close();
            }
        }
    }

    public void circleOutline(float x, float y, float radius, float thickness, int color) {
        MemoryStack stack = MemoryStack.stackPush();
        try {
            NanoVG.nvgBeginPath(this.context);
            NanoVG.nvgCircle(this.context, x, y, radius);
            NanoVG.nvgStrokeColor(this.context, color(stack, color));
            NanoVG.nvgStrokeWidth(this.context, thickness);
            NanoVG.nvgStroke(this.context);
        } catch (Throwable exception) {
            if (stack != null) {
                try {
                    stack.close();
                } catch (Throwable suppressed) {
                    exception.addSuppressed(suppressed);
                }
            }
            throw exception;
        }
        if (stack != null) {
            stack.close();
        }
    }

    public void image(int textureId, float x, float y, float width, float height, int color) {
        if (textureId > 0) {
            MemoryStack stack = MemoryStack.stackPush();
            try {
                NVGPaint paint = NVGPaint.malloc(stack);
                NanoVG.nvgImagePattern(this.context, x, y, width, height, 0.0F, textureId, 1.0F, paint);
                paint.innerColor(color(stack, color));
                NanoVG.nvgBeginPath(this.context);
                NanoVG.nvgRect(this.context, x, y, width, height);
                NanoVG.nvgFillPaint(this.context, paint);
                NanoVG.nvgFill(this.context);
            } catch (Throwable exception) {
                if (stack != null) {
                    try {
                        stack.close();
                    } catch (Throwable suppressed) {
                        exception.addSuppressed(suppressed);
                    }
                }
                throw exception;
            }
            if (stack != null) {
                stack.close();
            }
        }
    }

    private static NVGColor color(MemoryStack stack, int argb) {
        return NanoVG.nvgRGBA((byte) ArgbColorMath.red(argb), (byte) ArgbColorMath.green(argb), (byte) ArgbColorMath.blue(argb), (byte) ArgbColorMath.alpha(argb), NVGColor.malloc(stack));
    }

    static {
        VANILLA_FONT_NAME = "vanilla";
        XUONG_FONT_NAME = "xuong";
    }
}
