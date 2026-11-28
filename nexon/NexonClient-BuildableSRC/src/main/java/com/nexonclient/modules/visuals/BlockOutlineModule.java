package com.nexonclient.modules.visuals;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.util.Colors;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.shape.VoxelShape;
import org.joml.Matrix4f;

public class BlockOutlineModule extends Module {
   private static BlockOutlineModule instance;
   public final ModeSetting mode = this.addSetting(new ModeSetting("Mode", new String[]{"Outline", "Fill", "Both"}, "Both"));
   public final ColorSetting color = this.addSetting(new ColorSetting("Color", -8626945));
   public final BooleanSetting rainbow = this.addSetting(new BooleanSetting("Rainbow", false));
   public final SliderSetting width = this.addSetting(new SliderSetting("Line width", 1.0F, 6.0F, 2.2F, 0.1F));
   public final SliderSetting fillOpacity = this.addSetting(new SliderSetting("Fill opacity", 0.0F, 80.0F, 18.0F, 1.0F, "%"));
   public final BooleanSetting glow = this.addSetting(new BooleanSetting("Glow", true));
   public final SliderSetting glowStrength = this.addSetting(new SliderSetting("Glow strength", 0.1F, 1.0F, 0.45F, 0.05F));
   public final BooleanSetting smooth = this.addSetting(new BooleanSetting("Smooth movement", true));
   public final BooleanSetting throughWalls = this.addSetting(new BooleanSetting("Show through blocks", false));
   private BlockPos shownPos;
   private double ox;
   private double oy;
   private double oz;
   private float alpha;
   private List<double[]> edges = new ArrayList<>();
   private List<Box> boxes = new ArrayList<>();
   private long lastFrame;

   public BlockOutlineModule() {
      super("Block Outline", "VISUALS", "Your own outline on the block you're looking at: colour, thickness, fill and glow.");
      instance = this;
      this.width.visibleWhen(() -> !this.mode.is("Fill"));
      this.fillOpacity.visibleWhen(() -> !this.mode.is("Outline"));
      this.color.visibleWhen(() -> !this.rainbow.get());
      this.glowStrength.visibleWhen(this.glow::get);
      WorldRenderEvents.BEFORE_BLOCK_OUTLINE.register((context, state) -> !this.isEnabled());
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
   }

   public static BlockOutlineModule getInstance() {
      return instance;
   }

   private void render(WorldRenderContext context) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         ClientWorld world = mc.world;
         if (world != null && mc.player != null) {
            long now = System.nanoTime();
            float dt = this.lastFrame == 0L ? 0.016F : Math.min(0.1F, (float)(now - this.lastFrame) / 1.0E9F);
            this.lastFrame = now;
            HitResult hit = mc.crosshairTarget;
            BlockPos target = null;
            if (hit instanceof BlockHitResult bh && hit.getType() == Type.BLOCK && !mc.options.hudHidden) {
               BlockPos pos = bh.getBlockPos();
               BlockState state = world.getBlockState(pos);
               if (!state.isAir()) {
                  target = pos;
               }
            }

            if (target != null) {
               VoxelShape shape = world.getBlockState(target).getOutlineShape(world, target);
               if (shape.isEmpty()) {
                  target = null;
               } else if (!target.equals(this.shownPos)) {
                  int jx = this.shownPos == null ? 99 : this.shownPos.getX() - target.getX();
                  int jy = this.shownPos == null ? 99 : this.shownPos.getY() - target.getY();
                  int jz = this.shownPos == null ? 99 : this.shownPos.getZ() - target.getZ();
                  if (this.alpha > 0.05F && this.smooth.get() && jx * jx + jy * jy + jz * jz < 9) {
                     this.ox = this.ox + (this.shownPos.getX() - target.getX());
                     this.oy = this.oy + (this.shownPos.getY() - target.getY());
                     this.oz = this.oz + (this.shownPos.getZ() - target.getZ());
                  } else {
                     this.ox = this.oy = this.oz = 0.0;
                  }

                  this.shownPos = target;
                  this.edges = new ArrayList<>();
                  List<double[]> e = this.edges;
                  shape.forEachEdge((x1x, y1x, z1x, x2x, y2x, z2x) -> e.add(new double[]{x1x, y1x, z1x, x2x, y2x, z2x}));
                  this.boxes = shape.getBoundingBoxes();
               }
            }

            float wantAlpha = target != null ? 1.0F : 0.0F;
            this.alpha = this.alpha + (wantAlpha - this.alpha) * Math.min(1.0F, dt * 18.0F);
            double k = 1.0 - Math.exp(-dt * 22.0);
            this.ox = this.ox - this.ox * k;
            this.oy = this.oy - this.oy * k;
            this.oz = this.oz - this.oz * k;
            if (this.shownPos != null && !(this.alpha < 0.01F)) {
               Matrix4f m = Esp3D.matrix(context);
               boolean walls = this.throughWalls.get();
               VertexConsumer lines = walls ? Esp3D.lines(context) : Esp3D.softLines(context);
               VertexConsumer quads = walls ? Esp3D.quads(context) : Esp3D.soft(context);
               int rgb = this.rainbow.get() ? Color.HSBtoRGB((float)(System.currentTimeMillis() % 4000L) / 4000.0F, 0.75F, 1.0F) : this.color.get();
               rgb |= -16777216;
               double bx = this.shownPos.getX() + this.ox;
               double by = this.shownPos.getY() + this.oy;
               double bz = this.shownPos.getZ() + this.oz;
               double grow = 0.002;
               if (!this.mode.is("Outline") && this.fillOpacity.getFloat() > 0.0F) {
                  int fill = Colors.withAlpha(rgb, this.fillOpacity.getFloat() / 100.0F * this.alpha);

                  for (Box b : this.boxes) {
                     EspBoxRenderer.fill(
                        quads, m, bx + b.minX - grow, by + b.minY - grow, bz + b.minZ - grow, bx + b.maxX + grow, by + b.maxY + grow, bz + b.maxZ + grow, fill
                     );
                  }
               }

               if (!this.mode.is("Fill") || this.glow.get()) {
                  float w = this.width.getFloat();
                  int line = Colors.withAlpha(rgb, 0.95F * this.alpha);
                  int halo = Colors.withAlpha(rgb, this.glowStrength.getFloat() * 0.45F * this.alpha);

                  for (double[] e : this.edges) {
                     double x1 = bx + e[0];
                     double y1 = by + e[1];
                     double z1 = bz + e[2];
                     double x2 = bx + e[3];
                     double y2 = by + e[4];
                     double z2 = bz + e[5];
                     if (this.glow.get()) {
                        EspBoxRenderer.tracer(lines, m, x1, y1, z1, x2, y2, z2, halo, Math.min(6.0F, w * 2.6F + 2.0F));
                     }

                     if (!this.mode.is("Fill")) {
                        EspBoxRenderer.tracer(lines, m, x1, y1, z1, x2, y2, z2, line, w);
                     }
                  }
               }
            }
         }
      }
   }
}
