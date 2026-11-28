package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.toast.SpawnerToast;
import dev.larp.addon.util.Choice;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.MobSpawnerBlockEntity;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Vector3d;

public class Spawners extends Module {
   private static final Color BEAM_FILL = new Color(255, 0, 0, 200);
   private static final Color BEAM_EDGE = new Color(255, 0, 0, 255);
   private static final double LABEL_SCALE = 3.0;
   private final Map<BlockPos, Choice> found;
   private final Set<BlockPos> announced;
   private long windowStart;
   private int windowCount;
   private int timer;

   public Spawners() {
      super(LarpAddon.MISC, "spawners", "also known as spawner notifier");
      HashMap var9 = new HashMap();
      this.found = var9;
      HashSet var10 = new HashSet();
      this.announced = var10;
   }

   private Choice read(MobSpawnerBlockEntity var1) {
      try {
         Entity var8 = var1.getLogic().getRenderedEntity(this.mc.world, var1.getPos());
         if (var8 != null) {
            String var19 = var8.getType().getName().getString();
            String var24 = EntityType.getId(var8.getType()).getPath();
            return new Choice(var19, var24);
         }
      } catch (Throwable var5) {
      }

      return new Choice("spawner", "");
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.mc.world != null && this.mc.player != null) {
         int var79 = this.timer + 1;
         this.timer = var79;
         if (var79 < 20) {
            return;
         }

         this.timer = 0;
         this.found.clear();
         int var30 = this.mc.options.getViewDistance().getValue();
         int var35 = this.mc.player.getChunkPos().x;
         int var40 = this.mc.player.getChunkPos().z;

         for (int var7 = -var30; var7 <= var30; var7++) {
            for (int var8 = -var30; var8 <= var30; var8++) {
               WorldChunk var51 = this.mc.world.getChunkManager().getWorldChunk(var35 + var7, var40 + var8);
               if (var51 != null) {
                  for (BlockEntity var61 : var51.getBlockEntities().values()) {
                     if (var61 instanceof MobSpawnerBlockEntity var65) {
                        BlockPos var68 = var61.getPos().toImmutable();
                        Choice var70 = this.read(var65);
                        this.found.put(var68, var70);
                        if (this.announced.add(var68)) {
                           this.announce(var70);
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void onActivate() {
      this.found.clear();
      this.announced.clear();
      this.windowStart = 0L;
      this.windowCount = 0;
      this.timer = 0;
   }

   @EventHandler
   private void onRender3D(Render3DEvent var1) {
      if (!this.found.isEmpty() && this.mc.world != null) {
         double var18 = this.mc.world.getBottomY();
         double var20 = var18 + this.mc.world.getHeight();

         for (BlockPos var47 : this.found.keySet()) {
            var1.renderer.box(var47.getX(), var18, var47.getZ(), var47.getX() + 1, var20, var47.getZ() + 1, BEAM_FILL, BEAM_EDGE, ShapeMode.Both, 0);
         }
      }
   }

   @EventHandler
   private void onRender2D(Render2DEvent var1) {
      if (!this.found.isEmpty() && this.mc.world != null && this.mc.player != null) {
         TextRenderer var12 = this.mc.textRenderer;

         for (Entry var37 : this.found.entrySet()) {
            BlockPos var40 = (BlockPos)var37.getKey();
            double var61 = var40.getX() + 0.5;
            double var72 = var40.getY() + 1.5;
            double var86 = var40.getZ() + 0.5;
            Vector3d var41 = new Vector3d(var61, var72, var86);
            if (NametagUtils.to2D(var41, 3.0, true)) {
               String var47 = ((Choice)var37.getValue()).label();
               NametagUtils.begin(var41, var1.drawContext);
               DrawContext var10000 = var1.drawContext;
               int var67 = -var12.getWidth(var47) / 2;
               Objects.requireNonNull(var12);
               var10000.drawText(var12, var47, var67, -4, -1, true);
               NametagUtils.end(var1.drawContext);
            }
         }
      }
   }

   @Override
   public void onDeactivate() {
      this.found.clear();
   }

   private void announce(Choice var1) {
      long var7 = System.currentTimeMillis();
      if (var7 - this.windowStart >= 5000L) {
         this.windowStart = var7;
         this.windowCount = 0;
      }

      int var25 = this.windowCount + 1;
      this.windowCount = var25;
      if (var25 <= 10 && this.mc.getToastManager() != null) {
         this.mc.getToastManager().add(new SpawnerToast(var1));
      }
   }
}
