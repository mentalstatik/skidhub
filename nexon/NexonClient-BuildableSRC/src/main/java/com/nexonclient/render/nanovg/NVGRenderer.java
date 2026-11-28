package com.nexonclient.render.nanovg;

import com.nexonclient.util.Colors;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;
import org.lwjgl.nanovg.NVGColor;
import org.lwjgl.nanovg.NVGPaint;
import org.lwjgl.nanovg.NanoVG;
import org.lwjgl.nanovg.NanoVGGL3;
import org.lwjgl.system.MemoryUtil;

public final class NVGRenderer {
   private static NVGRenderer instance;
   private final long ctx;
   private String activeFont;

   private NVGRenderer() {
      long c = NanoVGGL3.nvgCreate(3);
      this.ctx = c;
      if (c != 0L) {
         this.loadFont();
      }
   }

   public static NVGRenderer get() {
      if (instance == null) {
         instance = new NVGRenderer();
      }

      return instance;
   }

   public long ctx() {
      return this.ctx;
   }

   public boolean hasFont() {
      return this.activeFont != null;
   }

   private void loadFont() {
      try {
         Identifier id = Identifier.of("nexonclient", "fonts/minecraft-ten.ttf");
         InputStream in = MinecraftClient.getInstance().getResourceManager().getResource(id).orElseThrow().getInputStream();
         byte[] bytes = in.readAllBytes();
         in.close();
         ByteBuffer buffer = MemoryUtil.memAlloc(bytes.length);
         buffer.put(bytes).flip();
         int fontId = NanoVG.nvgCreateFontMem(this.ctx, "nexon", buffer, true);
         if (fontId >= 0) {
            this.activeFont = "nexon";
         } else {
            this.activeFont = null;
         }
      } catch (Exception var6) {
         this.activeFont = null;
      }
   }

   public void beginFrame(float w, float h, float scale) {
      NanoVG.nvgBeginFrame(this.ctx, w, h, scale);
   }

   public void endFrame() {
      NanoVG.nvgEndFrame(this.ctx);
   }

   public void save() {
      NanoVG.nvgSave(this.ctx);
   }

   public void restore() {
      NanoVG.nvgRestore(this.ctx);
   }

   public void scale(float s) {
      NanoVG.nvgScale(this.ctx, s, s);
   }

   public void translate(float x, float y) {
      NanoVG.nvgTranslate(this.ctx, x, y);
   }

   public void alpha(float a) {
      NanoVG.nvgGlobalAlpha(this.ctx, a);
   }

   public void scissor(float x, float y, float w, float h) {
      NanoVG.nvgIntersectScissor(this.ctx, x, y, w, h);
   }

   public void rect(float x, float y, float w, float h, float r, int color) {
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgRoundedRect(this.ctx, x, y, w, h, r);
      NanoVG.nvgFillColor(this.ctx, color(color));
      NanoVG.nvgFill(this.ctx);
   }

   public void rectGradient(float x, float y, float w, float h, float r, int c1, int c2, boolean horizontal) {
      NVGPaint paint = NVGPaint.malloc();
      float x2 = horizontal ? x : x + w;
      float y2 = horizontal ? y + h : y;
      NanoVG.nvgLinearGradient(this.ctx, x, y, x2, y2, color(c1), color(c2), paint);
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgRoundedRect(this.ctx, x, y, w, h, r);
      NanoVG.nvgFillPaint(this.ctx, paint);
      NanoVG.nvgFill(this.ctx);
      paint.free();
   }

   public void rectOutline(float x, float y, float w, float h, float r, float thick, int color) {
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgRoundedRect(this.ctx, x + thick / 2.0F, y + thick / 2.0F, w - thick, h - thick, r);
      NanoVG.nvgStrokeColor(this.ctx, color(color));
      NanoVG.nvgStrokeWidth(this.ctx, thick);
      NanoVG.nvgStroke(this.ctx);
   }

   public void glow(float x, float y, float w, float h, float r, float blur, int color) {
      NVGPaint paint = NVGPaint.malloc();
      NanoVG.nvgBoxGradient(this.ctx, x, y, w, h, r, blur * 2.0F, color(color), color(Colors.withAlpha(color, 0)), paint);
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgRoundedRect(this.ctx, x - blur, y - blur, w + blur * 2.0F, h + blur * 2.0F, r + blur);
      NanoVG.nvgFillPaint(this.ctx, paint);
      NanoVG.nvgFill(this.ctx);
      paint.free();
   }

   public void circle(float cx, float cy, float r, int color) {
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgCircle(this.ctx, cx, cy, r);
      NanoVG.nvgFillColor(this.ctx, color(color));
      NanoVG.nvgFill(this.ctx);
   }

   public void circleGlow(float cx, float cy, float r, float blur, int color) {
      NVGPaint paint = NVGPaint.malloc();
      NanoVG.nvgRadialGradient(this.ctx, cx, cy, r * 0.25F, r + blur, color(color), color(Colors.withAlpha(color, 0)), paint);
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgCircle(this.ctx, cx, cy, r + blur);
      NanoVG.nvgFillPaint(this.ctx, paint);
      NanoVG.nvgFill(this.ctx);
      paint.free();
   }

   public void line(float x1, float y1, float x2, float y2, float thick, int color) {
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgMoveTo(this.ctx, x1, y1);
      NanoVG.nvgLineTo(this.ctx, x2, y2);
      NanoVG.nvgStrokeColor(this.ctx, color(color));
      NanoVG.nvgStrokeWidth(this.ctx, thick);
      NanoVG.nvgStroke(this.ctx);
   }

   public float text(String s, float x, float y, float size, int color) {
      NanoVG.nvgFontFace(this.ctx, this.activeFont);
      NanoVG.nvgFontSize(this.ctx, size);
      NanoVG.nvgTextAlign(this.ctx, 17);
      NanoVG.nvgFillColor(this.ctx, color(color));
      return NanoVG.nvgText(this.ctx, x, y, s) - x;
   }

   public float textWidth(String s, float size) {
      NanoVG.nvgFontFace(this.ctx, this.activeFont);
      NanoVG.nvgFontSize(this.ctx, size);
      NanoVG.nvgTextAlign(this.ctx, 17);
      return NanoVG.nvgTextBounds(this.ctx, 0.0F, 0.0F, s, (FloatBuffer)null);
   }

   public void rotate(float angle) {
      NanoVG.nvgRotate(this.ctx, angle);
   }

   public void rectVaryingGradient(float x, float y, float w, float h, float rTL, float rTR, float rBR, float rBL, int c1, int c2) {
      NVGPaint paint = NVGPaint.malloc();
      NanoVG.nvgLinearGradient(this.ctx, x, y, x, y + h, color(c1), color(c2), paint);
      NanoVG.nvgBeginPath(this.ctx);
      NanoVG.nvgRoundedRectVarying(this.ctx, x, y, w, h, rTL, rTR, rBR, rBL);
      NanoVG.nvgFillPaint(this.ctx, paint);
      NanoVG.nvgFill(this.ctx);
      paint.free();
   }

   public void chevron(float x, float y, float size, float thickness, int color, boolean down) {
      NanoVG.nvgBeginPath(this.ctx);
      if (down) {
         NanoVG.nvgMoveTo(this.ctx, x - size, y - size);
         NanoVG.nvgLineTo(this.ctx, x, y + size);
         NanoVG.nvgLineTo(this.ctx, x + size, y - size);
      } else {
         NanoVG.nvgMoveTo(this.ctx, x - size, y + size);
         NanoVG.nvgLineTo(this.ctx, x, y - size);
         NanoVG.nvgLineTo(this.ctx, x + size, y + size);
      }

      NanoVG.nvgStrokeColor(this.ctx, color(color));
      NanoVG.nvgStrokeWidth(this.ctx, thickness);
      NanoVG.nvgStroke(this.ctx);
   }

   public void textGradient(String s, float x, float y, float size, int top, int bottom) {
      NanoVG.nvgFontFace(this.ctx, this.activeFont);
      NanoVG.nvgFontSize(this.ctx, size);
      NanoVG.nvgTextAlign(this.ctx, 17);
      float[] ascender = new float[1];
      float[] descender = new float[1];
      float[] lineh = new float[1];
      NanoVG.nvgTextMetrics(this.ctx, ascender, descender, lineh);
      NVGPaint paint = NVGPaint.malloc();
      NanoVG.nvgLinearGradient(this.ctx, x, y - lineh[0] / 2.0F, x, y + lineh[0] / 2.0F, color(top), color(bottom), paint);
      NanoVG.nvgFillPaint(this.ctx, paint);
      NanoVG.nvgText(this.ctx, x, y, s);
      paint.free();
   }

   private static NVGColor color(int c) {
      return NanoVG.nvgRGBA((byte)Colors.red(c), (byte)Colors.green(c), (byte)Colors.blue(c), (byte)Colors.alpha(c), NVGColor.malloc());
   }
}
