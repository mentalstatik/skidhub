package com.nexonclient.render;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.render.ESPModule;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.MappableRingBuffer;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;

public final class EntityEspRenderer {
   private static VertexConsumer boxBuffer;
   private static VertexConsumer lineBuffer;
   private static final MappableRingBuffer[] boxVertexBuffer = new MappableRingBuffer[1];
   private static final MappableRingBuffer[] lineVertexBuffer = new MappableRingBuffer[1];

   private EntityEspRenderer() {
   }

   public static void render(WorldRenderContext context) {
      ESPModule module = (ESPModule)NexonClient.moduleManager.find("ESP").orElse(null);
      if (module != null && module.isEnabled()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Vec3d camera = client.gameRenderer.getCamera().getCameraPos();
            Matrix4f matrix = Esp3D.matrix(context);
            if (boxBuffer == null) {
               boxBuffer = Esp3D.quads(context);
            }

            if (lineBuffer == null) {
               lineBuffer = Esp3D.lines(context);
            }

            float range = module.range.getFloat();
            double rangeSq = range * range;
            int color = module.color.get();
            boolean throughWalls = module.throughWalls.get();
            boolean drawBox = false;
            float tick = client.getRenderTickCounter().getTickProgress(true);
            double farSq = 576.0;

            for (Entity entity : client.world.getEntities()) {
               if (entity instanceof LivingEntity living
                  && living != client.player
                  && !(living instanceof ArmorStandEntity)
                  && !living.isDead()
                  && !(living.getHealth() <= 0.0F)) {
                  double distSq = client.player.squaredDistanceTo(living);
                  if (!(distSq > rangeSq)) {
                     Vec3d pos = living.getLerpedPos(tick);
                     Box box = living.getBoundingBox().offset(pos.subtract(living.getX(), living.getY(), living.getZ()));
                     boolean wrap = module.style.is("Wrap");
                     boolean far = wrap && module.boxWhenFar.get() && distSq > farSq;
                     if (!wrap) {
                        EspBoxRenderer.fill(boxBuffer, matrix, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, color);
                        EspBoxRenderer.outline(lineBuffer, matrix, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, color, 1.5F);
                     } else if (far) {
                        EspBoxRenderer.outline(lineBuffer, matrix, box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, color | 0xFF000000, 1.3F);
                     }

                     if (module.tracers.get()) {
                        EspBoxRenderer.tracerFromEye(lineBuffer, matrix, pos.x, pos.y + living.getHeight() * 0.5, pos.z, color, 1.2F);
                     }

                     drawBox = true;
                  }
               }
            }

            if (drawBox) {
               boxBuffer = null;
               lineBuffer = null;
            }
         }
      }
   }
}
