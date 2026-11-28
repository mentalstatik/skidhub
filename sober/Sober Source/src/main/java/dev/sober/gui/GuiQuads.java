package dev.sober.gui;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Arrays;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.ScreenRect;
import net.minecraft.client.gui.render.state.SimpleGuiElementRenderState;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.texture.AbstractTexture;
import net.minecraft.client.texture.TextureSetup;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2f;

final class GuiQuads {
   private float[] xy = new float[128];
   private float[] uv = new float[128];
   private int[] colors = new int[64];
   private int count;
   private float minX;
   private float minY;
   private float maxX;
   private float maxY;

   GuiQuads reset() {
      this.count = 0;
      this.minX = this.minY = Float.MAX_VALUE;
      this.maxX = this.maxY = -Float.MAX_VALUE;
      return this;
   }

   void quad(float[] corners, float[] coords, int[] tints) {
      if (this.count * 8 + 8 > this.xy.length) {
         this.xy = Arrays.copyOf(this.xy, this.xy.length * 2);
         this.uv = Arrays.copyOf(this.uv, this.uv.length * 2);
         this.colors = Arrays.copyOf(this.colors, this.colors.length * 2);
      }

      float area = 0.0F;

      for (int k = 0; k < 4; k++) {
         int n = (k + 1) % 4;
         area += corners[k * 2] * corners[n * 2 + 1] - corners[n * 2] * corners[k * 2 + 1];
      }

      int[] order = area > 0.0F ? new int[]{0, 3, 2, 1} : new int[]{0, 1, 2, 3};

      for (int k = 0; k < 4; k++) {
         int from = order[k];
         int o = this.count * 8 + k * 2;
         this.xy[o] = corners[from * 2];
         this.xy[o + 1] = corners[from * 2 + 1];
         this.uv[o] = coords[from * 2];
         this.uv[o + 1] = coords[from * 2 + 1];
         this.colors[this.count * 4 + k] = tints[from];
         this.minX = Math.min(this.minX, this.xy[o]);
         this.minY = Math.min(this.minY, this.xy[o + 1]);
         this.maxX = Math.max(this.maxX, this.xy[o]);
         this.maxY = Math.max(this.maxY, this.xy[o + 1]);
      }

      this.count++;
   }

   void submit(DrawContext context, RenderPipeline pipeline, Identifier texture) {
      if (this.count != 0) {
         AbstractTexture abstractTexture = MinecraftClient.getInstance().getTextureManager().getTexture(texture);
         Matrix3x2f pose = new Matrix3x2f(context.getMatrices());
         ScreenRect scissor = context.scissorStack.peekLast();
         int left = (int)Math.floor(this.minX);
         int top = (int)Math.floor(this.minY);
         ScreenRect area = new ScreenRect(left, top, Math.max(1, (int)Math.ceil(this.maxX) - left), Math.max(1, (int)Math.ceil(this.maxY) - top))
            .transformEachVertex(pose);
         ScreenRect bounds = scissor != null ? scissor.intersection(area) : area;
         context.state
            .addSimpleElement(
               new GuiQuads.Element(
                  pipeline,
                  TextureSetup.of(abstractTexture.getGlTextureView(), abstractTexture.getSampler()),
                  pose,
                  Arrays.copyOf(this.xy, this.count * 8),
                  Arrays.copyOf(this.uv, this.count * 8),
                  Arrays.copyOf(this.colors, this.count * 4),
                  this.count,
                  scissor,
                  bounds
               )
            );
         this.count = 0;
      }
   }

   private record Element(
      RenderPipeline pipeline,
      TextureSetup textureSetup,
      Matrix3x2f pose,
      float[] xy,
      float[] uv,
      int[] colors,
      int quads,
      ScreenRect scissorArea,
      ScreenRect bounds
   ) implements SimpleGuiElementRenderState {
      public void setupVertices(VertexConsumer vertices) {
         for (int i = 0; i < this.quads; i++) {
            for (int k = 0; k < 4; k++) {
               int o = i * 8 + k * 2;
               vertices.vertex(this.pose, this.xy[o], this.xy[o + 1]).texture(this.uv[o], this.uv[o + 1]).color(this.colors[i * 4 + k]);
            }
         }
      }
   }
}
