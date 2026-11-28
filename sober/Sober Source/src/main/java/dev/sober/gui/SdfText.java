package dev.sober.gui;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.util.Identifier;

public final class SdfText {
   private static final RenderPipeline PIPELINE = RenderPipeline.builder(new Snippet[0])
      .withLocation(Identifier.of("sober", "sdf_text"))
      .withVertexShader(Identifier.ofVanilla("core/position_tex_color"))
      .withFragmentShader(Identifier.of("sober", "sdf_text"))
      .withUniform("DynamicTransforms", UniformType.UNIFORM_BUFFER)
      .withUniform("Projection", UniformType.UNIFORM_BUFFER)
      .withSampler("Sampler0")
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
      .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.QUADS)
      .build();
   private static final Identifier ATLAS = Identifier.of("sober", "textures/font/xuong_regular_sdf.png");
   private static final GuiBatch BATCH = new GuiBatch();
   private static final int[] ADVANCES = new int[]{
      2,
      2,
      3,
      7,
      6,
      6,
      7,
      2,
      2,
      2,
      4,
      4,
      2,
      4,
      2,
      3,
      6,
      4,
      6,
      5,
      6,
      5,
      6,
      5,
      6,
      6,
      2,
      2,
      4,
      4,
      4,
      5,
      8,
      6,
      6,
      6,
      6,
      6,
      5,
      6,
      6,
      2,
      5,
      6,
      4,
      7,
      6,
      6,
      6,
      6,
      5,
      6,
      5,
      6,
      6,
      9,
      6,
      5,
      6,
      2,
      3,
      2,
      6,
      4,
      4,
      6,
      6,
      6,
      6,
      6,
      5,
      6,
      6,
      2,
      5,
      6,
      4,
      7,
      6,
      6,
      6,
      6,
      5,
      6,
      5,
      6,
      6,
      9,
      6,
      5,
      6,
      3,
      2,
      3,
      5
   };

   private SdfText() {
   }

   public static boolean supports(String value) {
      return value.codePoints().allMatch(c -> c >= 32 && c < 127);
   }

   public static int width(String value) {
      int width = 0;

      for (int i = 0; i < value.length(); i++) {
         char c = value.charAt(i);
         width += c >= ' ' && c < 127 ? ADVANCES[c - ' '] : 6;
      }

      return width;
   }

   public static void draw(DrawContext context, String value, int x, int y, int color) {
      if (color >>> 24 != 0) {
         GuiBatch batch = BATCH.reset();
         int cursor = x;

         for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c >= ' ' && c < 127) {
               int index = c - ' ';
               if (c != ' ') {
                  float u = index % 16 * 96.0F;
                  float v = index / 16 * 96.0F;
                  batch.quad(cursor - 1, y - 5, cursor + 15, y + 11, (u + 0.0F) / 1536.0F, (v + 0.0F) / 576.0F, (u + 96.0F) / 1536.0F, (v + 96.0F) / 576.0F);
               }

               cursor += ADVANCES[index];
            } else {
               cursor += 6;
            }
         }

         batch.submitTextured(context, PIPELINE, ATLAS, color);
      }
   }
}
