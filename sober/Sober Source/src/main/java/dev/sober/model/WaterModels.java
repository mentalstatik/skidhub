package dev.sober.model;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.Snippet;
import dev.sober.SoberClient;
import java.util.function.Supplier;
import net.minecraft.client.gl.RenderPipelines;
import net.minecraft.client.render.OverlayTexture;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.client.render.RenderSetup;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.render.command.OrderedRenderCommandQueue;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.util.math.MatrixStack.Entry;
import net.minecraft.util.Identifier;

public final class WaterModels {
   private static final Identifier WHITE = Identifier.of("sober", "textures/models/white.png");
   private static final RenderPipeline BODY = RenderPipeline.builder(new Snippet[]{RenderPipelines.ENTITY_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/water_item"))
      .withVertexShader(Identifier.of("sober", "core/water_item"))
      .withFragmentShader(Identifier.of("sober", "core/water_item"))
      .withBlend(BlendFunction.TRANSLUCENT)
      .withDepthWrite(true)
      .withCull(true)
      .build();
   private static final RenderPipeline RIM = RenderPipeline.builder(new Snippet[]{RenderPipelines.ENTITY_SNIPPET, RenderPipelines.GLOBALS_SNIPPET})
      .withLocation(Identifier.of("sober", "pipeline/water_item_rim"))
      .withVertexShader(Identifier.of("sober", "core/water_item"))
      .withFragmentShader(Identifier.of("sober", "core/water_item"))
      .withShaderDefine("RIM")
      .withBlend(BlendFunction.LIGHTNING)
      .withDepthWrite(false)
      .withCull(true)
      .build();
   private static RenderLayer body;
   private static RenderLayer rim;
   private static volatile WaterMesh[][] meshes;
   private static boolean building;

   private WaterModels() {
   }

   public static WaterModels.Kind kind(String item) {
      if (item == null) {
         return null;
      } else if (item.equals("totem_of_undying")) {
         return WaterModels.Kind.TOTEM;
      } else if (item.equals("trident")) {
         return WaterModels.Kind.TRIDENT;
      } else if (item.endsWith("_pickaxe")) {
         return WaterModels.Kind.PICKAXE;
      } else if (item.endsWith("_sword")) {
         return WaterModels.Kind.SWORD;
      } else {
         return item.endsWith("_shovel") ? WaterModels.Kind.SHOVEL : null;
      }
   }

   private static void build() {
      if (!building) {
         building = true;
         Thread thread = new Thread(() -> {
            try {
               WaterModels.Kind[] kinds = WaterModels.Kind.values();
               WaterMesh[][] built = new WaterMesh[2][kinds.length];

               for (WaterModels.Kind kind : kinds) {
                  built[0][kind.ordinal()] = kind.body.get();
                  built[1][kind.ordinal()] = kind.glow.get();
               }

               meshes = built;
            } catch (Throwable e) {
               SoberClient.LOG.warn("Could not build the water models", e);
            }
         }, "Sober Water Models");
         thread.setDaemon(true);
         thread.setPriority(1);
         thread.start();
      }
   }

   public static WaterMesh mesh(WaterModels.Kind kind) {
      WaterMesh[][] all = meshes;
      if (all == null) {
         build();
         return null;
      } else {
         return all[0][kind.ordinal()];
      }
   }

   public static boolean ready() {
      if (meshes == null) {
         build();
      }

      return meshes != null;
   }

   public static void render(MatrixStack matrices, OrderedRenderCommandQueue queue, WaterModels.Kind kind, int color, int light, boolean glow) {
      WaterMesh[][] all = meshes;
      if (all != null) {
         WaterMesh mesh = all[0][kind.ordinal()];
         WaterMesh shell = glow ? all[1][kind.ordinal()] : null;
         if (body == null) {
            body = RenderLayer.of("sober_water_item", RenderSetup.builder(BODY).texture("Sampler0", WHITE).useLightmap().translucent().build());
            rim = RenderLayer.of("sober_water_item_rim", RenderSetup.builder(RIM).texture("Sampler0", WHITE).useLightmap().translucent().build());
         }

         queue.submitCustom(matrices, body, (entry, consumer) -> emit(entry, consumer, mesh, color, light, false));
         if (shell != null) {
            queue.submitCustom(matrices, rim, (entry, consumer) -> emit(entry, consumer, shell, color, light, true));
         }
      }
   }

   private static void emit(Entry entry, VertexConsumer consumer, WaterMesh mesh, int color, int light, boolean inside) {
      float[] p = mesh.positions;
      float[] n = mesh.normals;
      int total = mesh.quads * 4;

      for (int k = 0; k < total; k++) {
         int v = inside ? k & -4 | 3 - (k & 3) : k;
         int i = v * 3;
         float nx = n[i];
         float ny = n[i + 1];
         float nz = n[i + 2];
         float x = p[i];
         float y = p[i + 1];
         consumer.vertex(entry, x, y, p[i + 2]).color(color).texture(x, y).overlay(OverlayTexture.DEFAULT_UV).light(light).normal(entry, nx, ny, nz);
      }
   }

   public enum Kind {
      PICKAXE(WaterMesh::pickaxe, WaterMesh::pickaxeGlow),
      SWORD(WaterMesh::sword, WaterMesh::swordGlow),
      SHOVEL(WaterMesh::shovel, WaterMesh::shovelGlow),
      TRIDENT(WaterMesh::trident, WaterMesh::tridentGlow),
      TOTEM(WaterMesh::totem, WaterMesh::totemGlow);

      private final Supplier<WaterMesh> body;
      private final Supplier<WaterMesh> glow;

      Kind(Supplier<WaterMesh> body, Supplier<WaterMesh> glow) {
         this.body = body;
         this.glow = glow;
      }
   }
}
