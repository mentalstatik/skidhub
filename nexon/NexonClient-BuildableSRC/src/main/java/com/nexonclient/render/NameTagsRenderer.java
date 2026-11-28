package com.nexonclient.render;

import com.nexonclient.gui.Ui;
import com.nexonclient.modules.render.NameTagsModule;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.font.TextRenderer.TextLayerType;
import net.minecraft.client.render.Camera;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.math.Vec3d;

public final class NameTagsRenderer {
   private static final int CARD = -938799854;

   public static void render(WorldRenderContext context) {
      if (NameTagsModule.isActive()) {
         MinecraftClient client = MinecraftClient.getInstance();
         if (client.world != null && client.player != null) {
            Camera camera = client.gameRenderer.getCamera();
            Vec3d cam = camera.getCameraPos();
            TextRenderer font = client.textRenderer;
            MatrixStack matrices = context.matrices();
            float tick = client.getRenderTickCounter().getTickProgress(true);
            float opacity = Math.max(0.0F, Math.min(1.0F, NameTagsModule.opacity / 100.0F));
            int textAlpha = Math.round(opacity * 255.0F) << 24;
            int card = Math.round(200.0F * opacity) << 24 | 724242;
            double rangeSq = NameTagsModule.range * NameTagsModule.range;

            for (Entity entity : client.world.getEntities()) {
               if ((entity != client.player || NameTagsModule.self)
                  && (!(entity instanceof PlayerEntity) || NameTagsModule.players)
                  && (!(entity instanceof ItemEntity) || NameTagsModule.items)
                  && !(client.player.squaredDistanceTo(entity) > rangeSq)) {
                  Text text = build(entity, textAlpha);
                  if (text != null) {
                     Vec3d at = entity.getLerpedPos(tick);
                     double x = at.x;
                     double y = at.y + entity.getHeight() + 0.55;
                     double z = at.z;
                     double dist = Math.sqrt(cam.squaredDistanceTo(x, y, z));
                     float k = 0.025F * NameTagsModule.scale * (float)Math.max(1.0, dist / 10.0);
                     matrices.push();
                     matrices.translate(x - cam.x, y - cam.y, z - cam.z);
                     matrices.multiply(camera.getRotation());
                     matrices.scale(k, -k, k);
                     float w = font.getWidth(text) + 10.0F;
                     float h = 13.0F;
                     WorldLabel.rounded(context, matrices, font, -w / 2.0F, -h / 2.0F, w, h, card, TextLayerType.SEE_THROUGH);
                     context.commandQueue()
                        .submitText(
                           matrices,
                           -w / 2.0F + 5.0F,
                           -h / 2.0F + 3.0F,
                           text.asOrderedText(),
                           false,
                           TextLayerType.SEE_THROUGH,
                           15728880,
                           textAlpha | 16777215,
                           0,
                           0
                        );
                     matrices.pop();
                  }
               }
            }
         }
      }
   }

   private static Text build(Entity entity, int alpha) {
      double distance = entity.distanceTo(MinecraftClient.getInstance().player);
      if (entity instanceof LivingEntity living) {
         String name = entity instanceof PlayerEntity player ? player.getName().getString() : living.getDisplayName().getString();
         MutableText out = Ui.t(name);
         if (NameTagsModule.health) {
            float max = Math.max(1.0F, living.getMaxHealth());
            float hp = living.getHealth();
            float f = Math.max(0.0F, Math.min(1.0F, hp / max));
            int c = f > 0.6F ? 4906624 : (f > 0.3F ? 16436245 : 16281969);
            out.append(Ui.t("  " + (int)Math.ceil(hp)).withColor(c));
         }

         if (entity instanceof PlayerEntity && NameTagsModule.distance) {
            out.append(Ui.t("  " + (int)distance + "m").withColor(10265519));
         }

         return out;
      } else if (entity instanceof ItemEntity item) {
         String namex = item.getStack().getName().getString();
         int count = item.getStack().getCount();
         MutableText outx = Ui.t(namex);
         if (NameTagsModule.itemAmount && count > 1) {
            outx.append(Ui.t("  x" + count).withColor(10265519));
         }

         return outx;
      } else {
         return null;
      }
   }
}
