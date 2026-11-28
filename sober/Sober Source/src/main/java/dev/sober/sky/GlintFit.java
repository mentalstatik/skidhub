package dev.sober.sky;

import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.model.BakedQuad;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.util.math.MatrixStack.Entry;

public final class GlintFit implements VertexConsumer {
   private final VertexConsumer glint;
   private final VertexConsumer base;
   private float minU;
   private float minV;
   private float spanU = 1.0F;
   private float spanV = 1.0F;

   public GlintFit(VertexConsumer glint, VertexConsumer base) {
      this.glint = glint;
      this.base = base;
   }

   public void quad(Entry matrixEntry, BakedQuad quad, float[] brightnesses, float red, float green, float blue, float alpha, int[] lights, int overlay) {
      Sprite sprite = quad.sprite();
      if (sprite != null && sprite.getMaxU() > sprite.getMinU() && sprite.getMaxV() > sprite.getMinV()) {
         this.minU = sprite.getMinU();
         this.minV = sprite.getMinV();
         this.spanU = sprite.getMaxU() - this.minU;
         this.spanV = sprite.getMaxV() - this.minV;
      } else {
         this.minU = 0.0F;
         this.minV = 0.0F;
         this.spanU = 1.0F;
         this.spanV = 1.0F;
      }

      VertexConsumer.super.quad(matrixEntry, quad, brightnesses, red, green, blue, alpha, lights, overlay);
   }

   public void vertex(float x, float y, float z, int color, float u, float v, int overlay, int light, float normalX, float normalY, float normalZ) {
      this.glint.vertex(x, y, z, color, (u - this.minU) / this.spanU, (v - this.minV) / this.spanV, overlay, light, normalX, normalY, normalZ);
      this.base.vertex(x, y, z, color, u, v, overlay, light, normalX, normalY, normalZ);
   }

   public VertexConsumer vertex(float x, float y, float z) {
      this.glint.vertex(x, y, z);
      this.base.vertex(x, y, z);
      return this;
   }

   public VertexConsumer color(int red, int green, int blue, int alpha) {
      this.glint.color(red, green, blue, alpha);
      this.base.color(red, green, blue, alpha);
      return this;
   }

   public VertexConsumer color(int argb) {
      this.glint.color(argb);
      this.base.color(argb);
      return this;
   }

   public VertexConsumer texture(float u, float v) {
      this.glint.texture((u - this.minU) / this.spanU, (v - this.minV) / this.spanV);
      this.base.texture(u, v);
      return this;
   }

   public VertexConsumer overlay(int u, int v) {
      this.glint.overlay(u, v);
      this.base.overlay(u, v);
      return this;
   }

   public VertexConsumer light(int u, int v) {
      this.glint.light(u, v);
      this.base.light(u, v);
      return this;
   }

   public VertexConsumer normal(float x, float y, float z) {
      this.glint.normal(x, y, z);
      this.base.normal(x, y, z);
      return this;
   }

   public VertexConsumer lineWidth(float width) {
      this.glint.lineWidth(width);
      this.base.lineWidth(width);
      return this;
   }
}
