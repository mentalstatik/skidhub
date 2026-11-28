package com.nexonclient.render;

import com.nexonclient.modules.render.PlayerESPModuleWrapper;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class PlayerEspRenderer {
   private PlayerEspRenderer() {
   }

   public static void render(WorldRenderContext context) {
      PlayerESPModuleWrapper m = PlayerESPModuleWrapper.getActive();
      MinecraftClient client = MinecraftClient.getInstance();
      if (m != null && client.world != null && client.player != null) {
         if (m.tracers.get()) {
            Matrix4f matrix = Esp3D.matrix(context);
            VertexConsumer lines = Esp3D.lines(context);
            int color = m.color.get() | 0xFF000000;
            double rangeSq = m.range.getFloat() * m.range.getFloat();
            float tick = client.getRenderTickCounter().getTickProgress(true);

            for (PlayerEntity p : client.world.getPlayers()) {
               if (p != client.player && !p.isSpectator() && !(client.player.squaredDistanceTo(p) > rangeSq)) {
                  Vec3d pos = p.getLerpedPos(tick);
                  EspBoxRenderer.tracerFromEye(lines, matrix, pos.x, pos.y + p.getHeight() * 0.5, pos.z, color, 1.2F);
               }
            }
         }
      }
   }
}
