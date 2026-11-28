package com.nexonclient.render;

import com.nexonclient.NexonClient;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.render.SpawnerNametagsModule;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class SpawnerNametagsRenderer {
   private static final int FULL_BRIGHT = 15728880;

   private SpawnerNametagsRenderer() {
   }

   private static void rounded(
      WorldRenderContext context, MatrixStack matrices, TextRenderer font, float x, float y, float w, float h, int color, TextLayerType layer
   ) {
      panel(context, matrices, font, x, y + 1.0F, w, h - 2.0F, color, layer);
      panel(context, matrices, font, x + 1.0F, y, w - 2.0F, 1.0F, color, layer);
      panel(context, matrices, font, x + 1.0F, y + h - 1.0F, w - 2.0F, 1.0F, color, layer);
   }

   private static void panel(
      WorldRenderContext context, MatrixStack matrices, TextRenderer font, float x, float y, float w, float h, int color, TextLayerType layer
   ) {
      if (color >>> 24 != 0) {
         String blank = "    ";
         int bw = font.getWidth(blank) + 2;
         matrices.push();
         matrices.translate(x, y, 0.0F);
         matrices.scale(w / bw, h / 10.0F, 1.0F);
         context.commandQueue().submitText(matrices, 1.0F, 1.0F, Text.literal(blank).asOrderedText(), false, layer, 15728880, 16777215, color, 0);
         matrices.pop();
      }
   }

   public static void render(WorldRenderContext context) {
      SpawnerNametagsModule module = (SpawnerNametagsModule)NexonClient.moduleManager.find("Spawner Nametags").orElse(null);
      if (module != null && module.isEnabled() && !module.getSpawners().isEmpty()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Camera camera = client.gameRenderer.getCamera();
            Vec3d cam = camera.getCameraPos();
            MatrixStack matrices = context.matrices();
            TextRenderer font = client.textRenderer;
            int bg = Math.round(module.background.getFloat() / 100.0F * 255.0F) << 24;
            TextLayerType layer = module.throughWalls.get() ? TextLayerType.SEE_THROUGH : TextLayerType.NORMAL;
            float size = module.scale.getFloat();
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer glow = Esp3D.glow(context);
            double time = System.currentTimeMillis() % 100000L / 1000.0;

            for (SpawnerNametagsModule.Spawner s : module.getSpawners()) {
               double bx = s.pos().getX();
               double by = s.pos().getY();
               double bz = s.pos().getZ();
               int c = s.color();
               double phase = bx * 0.37 + bz * 0.21;
               double bob = Math.sin(time * 1.8 + phase) * 0.06;
               double pulse = 0.5 + 0.5 * Math.sin(time * 2.4 + phase);
               Glow.groundRing(glow, m, bx + 0.5, by + 1.01, bz + 0.5, 0.62 + 0.04 * pulse, 0.14, -1342177280 | c & 16777215, 36);
               Glow.groundDashes(glow, m, bx + 0.5, by + 1.012, bz + 0.5, 0.45, 0.035, -1879048192 | c & 16777215, 6, 0.5, time * 0.9);
               double x = bx + 0.5;
               double y = by + 1.55 + bob;
               double z = bz + 0.5;
               double dist = Math.sqrt(cam.squaredDistanceTo(x, y, z));
               float k = 0.025F * size * (float)Math.max(1.0, dist / 12.0);
               Text name = Ui.t(s.mob());
               Text rest = Ui.t(module.distance.get() ? "Spawner  " + Math.round(dist) + "m" : "Spawner");
               matrices.push();
               matrices.translate(x - cam.x, y - cam.y, z - cam.z);
               matrices.multiply(camera.getRotation());
               matrices.scale(k, -k, k);
               int nw = font.getWidth(name);
               int rw = font.getWidth(rest);
               float dot = 4.0F;
               float gap = 4.0F;
               float padX = 6.0F;
               float h = 15.0F;
               float w = padX + dot + gap + nw + gap + rw + padX;
               float left = -w / 2.0F;
               float top = -h / 2.0F;
               rounded(context, matrices, font, left, top, w, h, bg | 1053206, layer);
               rounded(context, matrices, font, left + padX, top + (h - dot) / 2.0F, dot, dot, 0xFF000000 | c, layer);
               float tx = left + padX + dot + gap;
               float ty = top + (h - 8.0F) / 2.0F;
               context.commandQueue().submitText(matrices, tx, ty, name.asOrderedText(), false, layer, 15728880, -1, 0, 0);
               context.commandQueue().submitText(matrices, tx + nw + gap, ty, rest.asOrderedText(), false, layer, 15728880, -6381144, 0, 0);
               matrices.pop();
            }
         }
      }
   }
}
