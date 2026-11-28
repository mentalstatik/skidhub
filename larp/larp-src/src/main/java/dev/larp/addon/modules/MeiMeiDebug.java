package dev.larp.addon.modules;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.VertexFormat.DrawMode;
import dev.larp.addon.LarpAddon;
import dev.larp.addon.scan.ChunkCapture;
import dev.larp.addon.scan.ChunkDetector;
import dev.larp.addon.scan.ChunkSnapshot;
import dev.larp.addon.scan.EngineRequest;
import dev.larp.addon.scan.NoiseEngine;
import dev.larp.addon.scan.Suspect;
import dev.larp.addon.toast.ToastStyle;
import dev.larp.addon.util.IntList;
import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.game.ResourcePacksReloadedEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.MeshBuilder;
import meteordevelopment.meteorclient.renderer.MeshRenderer;
import meteordevelopment.meteorclient.renderer.MeteorRenderPipelines;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gl.GpuSampler;
import net.minecraft.client.gl.UniformType;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexFormats;
import net.minecraft.client.texture.NativeImage;
import net.minecraft.client.texture.NativeImageBackedTexture;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.network.packet.s2c.play.ChunkDataS2CPacket;
import net.minecraft.network.packet.s2c.play.LightData;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;

public abstract class MeiMeiDebug extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> tracers;
   public final Setting<Boolean> toast;
   private static final double RENDER_HEIGHT = 63.0;
   private final Color SAND;
   private final Color SAND_EDGE;
   private final Color RED;
   private final Color SAND_FADE;
   private final Color RED_FADE;
   private final Color decalTint;
   private final ArrayList<Suspect> visible;
   public ClientWorld world;
   public volatile ChunkDetector session;
   private long tick;
   private Renderer3D shapes;
   private MeshBuilder images;
   private RenderPipeline imagePipeline;
   private NativeImageBackedTexture image;
   private boolean imageFailed;
   private volatile boolean pipelineDirty;
   private double imageAspect;
   private final double[] corners;

   public static MinecraftClient access$100(MeiMeiDebug var0) {
      return var0.mc;
   }

   protected MeiMeiDebug(String var1) {
      super(LarpAddon.BASEFINDING, var1, "a few different methods in 1 debug, finds are slightly rare");
      SettingGroup var25 = this.settings.getDefaultGroup();
      this.sgGeneral = var25;
      Setting var28 = this.sgGeneral.add(new Builder().name("tracers").description("tracers").defaultValue(true).build());
      this.tracers = var28;
      Setting var31 = this.sgGeneral.add(new Builder().name("toast").description("toast").defaultValue(true).build());
      this.toast = var31;
      Color var32 = new Color(255, 255, 255, 255);
      this.decalTint = var32;
      ArrayList var33 = new ArrayList();
      this.visible = var33;
      this.pipelineDirty = true;
      this.imageAspect = 1.0873362445414847;
      double[] var38 = new double[8];
      this.corners = var38;
      Color var39 = new Color(174, 145, 100, 150);
      this.SAND = var39;
      Color var40 = new Color(174, 145, 100, 255);
      this.SAND_EDGE = var40;
      Color var41 = new Color(235, 70, 60, 255);
      this.RED = var41;
      int var80 = this.SAND.r;
      int var94 = this.SAND.g;
      int var103 = this.SAND.b;
      Color var42 = new Color(var80, var94, var103, 0);
      this.SAND_FADE = var42;
      int var83 = this.RED.r;
      int var97 = this.RED.g;
      int var106 = this.RED.b;
      Color var43 = new Color(var83, var97, var106, 0);
      this.RED_FADE = var43;
   }

   private void reset(ClientWorld var1) {
      ChunkDetector var6 = this.session;
      this.session = null;
      if (var6 != null) {
         var6.stop();
      }

      this.world = var1;
      this.visible.clear();
      this.tick = 0L;
      if (var1 != null) {
         ChunkDetector var20 = new ChunkDetector(this, var1);
         this.session = var20;
      }
   }

   public static MinecraftClient access$200(MeiMeiDebug var0) {
      return var0.mc;
   }

   public static MinecraftClient access$300(MeiMeiDebug var0) {
      return var0.mc;
   }

   public static MinecraftClient access$000(MeiMeiDebug var0) {
      return var0.mc;
   }

   @EventHandler
   private void onJoin(GameJoinedEvent var1) {
      this.reset(this.mc.world);
   }

   @EventHandler
   private void onLeave(GameLeftEvent var1) {
      this.reset(null);
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      ChunkDetector var3 = this.session;
      if (var3 != null) {
         LinkedHashSet var9 = var3.dirty;
         synchronized (var9) {
            var3.dirty.add(var1.chunk().getPos());
         }
      }
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      ChunkDetector var4 = this.session;
      if (var4 != null) {
         LinkedHashSet var10 = var4.dirty;
         synchronized (var10) {
            var4.dirty.add(new ChunkPos(var1.pos));
         }
      }
   }

   @EventHandler
   private void onPacket(Receive var1) {
      ChunkDetector var10 = this.session;
      if (var10 != null && !var10.closed) {
         ChunkDetector var129;
         EngineRequest var131;
         label42: {
            int var119;
            int var120;
            boolean var121;
            LightData var122;
            if (var1.packet instanceof ChunkDataS2CPacket var58) {
               var119 = var58.getChunkX();
               var120 = var58.getChunkZ();
               var121 = true;
               var122 = var58.getLightData();
            } else {
               if (!(var1.packet instanceof LightUpdateS2CPacket var28)) {
                  if (!(var1.packet instanceof UnloadChunkS2CPacket var55)) {
                     return;
                  }

                  var129 = var10;
                  int[] var31 = new int[2];
                  int var32 = var55.pos().x;
                  var31[0] = var32;
                  int var33 = var55.pos().z;
                  var31[1] = var33;
                  double[] var35 = new double[0];
                  var131 = new EngineRequest(4, var31, var35, null, null);
                  break label42;
               }

               var119 = var28.getChunkX();
               var120 = var28.getChunkZ();
               var121 = false;
               var122 = var28.getData();
            }

            int var37 = var10.sectionCount;
            int var39 = var10.bottom;
            if (var37 < 1) {
               return;
            }

            if (var37 > 64) {
               return;
            }

            int var68 = var37 + 2;
            byte[][] var44 = new byte[2 * var68][];
            BitSet var10000 = var122.getInitedBlock();
            BitSet var10001 = var122.getUninitedBlock();
            List var10002 = var122.getBlockNibbles();
            int var88 = var37 + 2;
            copyLight(var10000, var10001, var10002, var44, 0, var88);
            BitSet var128 = var122.getInitedSky();
            BitSet var130 = var122.getUninitedSky();
            var10002 = var122.getSkyNibbles();
            int var83 = var37 + 2;
            int var91 = var37 + 2;
            copyLight(var128, var130, var10002, var44, var83, var91);
            int[] var85 = new int[]{var119, var120, var39, var37, 0};
            byte var111;
            if (var121) {
               var111 = 1;
            } else {
               var111 = 0;
            }

            var85[4] = var111;
            double[] var93 = new double[0];
            EngineRequest var73 = new EngineRequest(2, var85, var93, var44, null);
            var129 = var10;
            var131 = var73;
         }

         var129.offer(var131);
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.world != this.mc.world) {
         this.reset(this.mc.world);
      }

      ChunkDetector var8 = this.session;
      if (var8 != null && !var8.closed && this.mc.player != null) {
         int var47 = this.mc.player.getChunkPos().x;
         int var52 = this.mc.player.getChunkPos().z;
         int var345 = this.mc.options.getViewDistance().getValue();
         int var262 = Math.min(32, var345);
         int var54 = Math.max(0, var262);
         int var56 = var54 + 4;
         IntList var57 = new IntList();

         for (int var14 = var47 - var56; var14 <= var47 + var56; var14++) {
            for (int var501 = var52 - var56; var501 <= var52 + var56; var501++) {
               if (this.world.getChunkManager().getWorldChunk(var14, var501, false) != null) {
                  var57.add(var14);
                  var57.add(var501);
               }
            }
         }

         ClientPlayerEntity var500 = this.mc.player;
         Box var65 = var500.getBoundingBox();
         List<AbstractClientPlayerEntity> var68 = this.world.getPlayers();
         ArrayList var69 = new ArrayList();
         int var18 = 0;
         Iterator var72 = var68.iterator();

         while (var72.hasNext()) {
            if ((AbstractClientPlayerEntity)var72.next() != var500) {
               var18++;
            }
         }

         double[] var76 = new double[13];
         long var475 = this.tick + 1L;
         this.tick = var475;
         double var389 = var475;
         var76[0] = var389;
         double var395 = System.nanoTime() / 1000000L;
         var76[1] = var395;
         double var398 = var500.getX();
         var76[2] = var398;
         double var401 = var500.getY();
         var76[3] = var401;
         double var404 = var500.getZ();
         var76[4] = var404;
         double var407 = var54;
         var76[5] = var407;
         double var410 = var65.minX;
         var76[6] = var410;
         double var413 = var65.minY;
         var76[7] = var413;
         double var416 = var65.minZ;
         var76[8] = var416;
         double var419 = var65.maxX;
         var76[9] = var419;
         double var422 = var65.maxY;
         var76[10] = var422;
         double var425 = var65.maxZ;
         var76[11] = var425;
         double var428 = var18;
         var76[12] = var428;
         int var78 = var76.length;

         for (int var21 = 0; var21 < var78; var21++) {
            Double var271 = var76[var21];
            var69.add(var271);
         }

         for (AbstractClientPlayerEntity var92 : var68) {
            if (var92 != var500) {
               var69.add(var92.getX());
               var69.add(var92.getZ());
            }
         }

         int var99 = var69.size();
         var69.add(0.0);
         int var506 = 0;

         for (Entity var228 : this.world.getEntities()) {
            Box var230 = var228.getBoundingBox();
            var506++;
            double[] var232 = new double[11];
            EntityType var486 = var228.getType();
            double var439 = Registries.ENTITY_TYPE.getRawId(var486);
            var232[0] = var439;
            double var443;
            if (var228.isAlive()) {
               var443 = 1.0;
            } else {
               var443 = 0.0;
            }

            var232[1] = var443;
            double var446 = var228.getX();
            var232[2] = var446;
            double var449 = var228.getY();
            var232[3] = var449;
            double var452 = var228.getZ();
            var232[4] = var452;
            double var455 = var230.minX;
            var232[5] = var455;
            double var458 = var230.minY;
            var232[6] = var458;
            double var461 = var230.minZ;
            var232[7] = var461;
            double var464 = var230.maxX;
            var232[8] = var464;
            double var467 = var230.maxY;
            var232[9] = var467;
            double var470 = var230.maxZ;
            var232[10] = var470;
            double[] var517 = var232;
            int var234 = var232.length;

            for (int var521 = 0; var521 < var234; var521++) {
               Double var332 = var517[var521];
               var69.add(var332);
            }
         }

         var69.set(var99, (double)var506);
         double[] var113 = new double[var69.size()];

         for (int var510 = 0; var510 < var113.length; var510++) {
            var113[var510] = (Double)var69.get(var510);
         }

         int[] var478 = var57.array();
         var8.context = new EngineRequest(0, var478, var113, null, null);
         if (var8.overflow) {
            var8.queue.clear();
            var8.pending.clear();
            int[] var480 = new int[0];
            double[] var491 = new double[0];
            var8.offer(new EngineRequest(5, var480, var491, null, null));
            var8.sweep.clear();
            var8.overflow = false;
         }

         if (var8.sweep.isEmpty() || var8.cx != var47 || var8.cz != var52 || var8.range != var56) {
            var8.cx = var47;
            var8.cz = var52;
            var8.range = var56;
            var8.sweep.clear();

            for (int var511 = 0; var511 <= var56; var511++) {
               for (int var24 = -var511; var24 <= var511; var24++) {
                  for (int var25 = -var511; var25 <= var511; var25++) {
                     if (Math.max(Math.abs(var24), Math.abs(var25)) == var511) {
                        int var433 = var47 + var24;
                        int var483 = var52 + var25;
                        var8.sweep.addLast(new ChunkPos(var433, var483));
                     }
                  }
               }
            }
         }

         long var512 = System.nanoTime() + 2000000L;

         for (int var516 = 0; var516 < 64 && System.nanoTime() < var512; var516++) {
            LinkedHashSet var164 = var8.dirty;
            ChunkPos var26;
            synchronized (var164) {
               ChunkPos var255;
               if (var8.dirty.isEmpty()) {
                  var255 = var8.sweep.pollFirst();
               } else {
                  var255 = var8.dirty.removeFirst();
               }

               var26 = var255;
            }

            if (var26 == null) {
               return;
            }

            if (Math.abs(var26.x - var47) <= var56 && Math.abs(var26.z - var52) <= var56) {
               if (!var8.pending.add(var26.toLong())) {
                  LinkedHashSet var185 = var8.dirty;
                  synchronized (var185) {
                     var8.dirty.add(var26);
                  }
               } else {
                  WorldChunk var196 = this.world.getChunkManager().getWorldChunk(var26.x, var26.z, false);
                  if (var196 == null) {
                     var8.pending.remove(var26.toLong());
                  } else {
                     ChunkSnapshot var200 = var8.input.capture(this.world, var196);
                     if (!var8.queue.offer(new EngineRequest(1, null, null, null, var200))) {
                        var8.pending.remove(var26.toLong());
                        LinkedHashSet var208 = var8.dirty;
                        synchronized (var208) {
                           var8.dirty.add(var26);
                           return;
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
      this.reset(this.mc.world);
      this.imageFailed = false;
      this.pipelineDirty = true;
   }

   public abstract NoiseEngine createEngine(ChunkCapture var1);

   @Override
   public void onDeactivate() {
      this.reset(null);
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private void rim(double var1, double var3, double var5, double var7, double var9, double var11, double var13, Color var15, Color var16) {
      double var50 = var13 + 0.1;
      double var52 = var50 + 1.0;
      double var148 = var5 + var9;
      double var170 = var7 + var11;
      double var180 = var1 + var9;
      double var198 = var3 + var11;
      this.shapes.quad(var1, var50, var3, var5, var50, var7, var148, var50, var170, var180, var50, var198, var15);
      this.shapes.quadVertical(var1, var13, var3, var5, var50, var7, var15);
      double var10001 = var1 + var9;
      double var100 = var3 + var11;
      double var114 = var5 + var9;
      double var140 = var7 + var11;
      this.shapes.quadVertical(var10001, var13, var100, var114, var50, var140, var15);
      this.shapes.quad(var1, var50, var3, var1, var52, var3, var5, var52, var7, var5, var50, var7, var16, var16, var15, var15);
      this.shapes
         .quad(
            var1 + var9,
            var50,
            var3 + var11,
            var1 + var9,
            var52,
            var3 + var11,
            var5 + var9,
            var52,
            var7 + var11,
            var5 + var9,
            var50,
            var7 + var11,
            var16,
            var16,
            var15,
            var15
         );
   }

   private static void copyLight(BitSet var0, BitSet var1, List<byte[]> var2, byte[][] var3, int var4, int var5) {
      int var9 = 0;
      int var10 = var0.nextSetBit(0);

      while (var10 >= 0 && var10 < var5) {
         byte[] var25;
         if (var9 < var2.size()) {
            var25 = var2.get(var9);
         } else {
            var25 = null;
         }

         var9++;
         if (var25 != null && var25.length == 2048) {
            int var39 = var4 + var10;
            byte[] var50 = (byte[])var25.clone();
            var3[var39] = var50;
         }

         int var41 = var10 + 1;
         var10 = var0.nextSetBit(var41);
      }

      int var56 = var1.nextSetBit(0);

      while (var56 >= 0 && var56 < var5) {
         int var45 = var4 + var56;
         byte[] var54 = new byte[0];
         var3[var45] = var54;
         int var47 = var56 + 1;
         var56 = var1.nextSetBit(var47);
      }
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.world != null && this.world == this.mc.world && this.mc.player != null) {
         int var68 = Math.min(this.mc.options.getViewDistance().getValue(), 32);
         int var73 = this.mc.player.getChunkPos().x;
         int var78 = this.mc.player.getChunkPos().z;
         this.visible.clear();
         ChunkDetector var34 = this.session;
         if (var34 != null) {
            double[] var35 = var34.frame;

            for (int var36 = 0; var36 + 4 < var35.length; var36 += 5) {
               int var292 = (int)var35[var36];
               int var342 = (int)var35[var36 + 1];
               double var382 = var35[var36 + 2];
               boolean var451;
               if (var35[var36 + 3] != 0.0) {
                  var451 = true;
               } else {
                  var451 = false;
               }

               Suspect var37 = new Suspect(var292, var342, var382, var451);
               if (Math.abs((long)var37.cx - var73) <= var68 && Math.abs((long)var37.cz - var78) <= var68 && this.world.isChunkLoaded(var37.cx, var37.cz)) {
                  this.visible.add(var37);
               }
            }

            this.visible.sort(Comparator.comparingDouble(var1x -> {
               double var6x = var1x.centerX() - this.mc.player.getX();
               double var8x = var1x.centerZ() - this.mc.player.getZ();
               return var6x * var6x + var8x * var8x;
            }));
            int var119 = Math.min(this.visible.size(), 32);
            if (var119 != 0) {
               if (this.shapes == null) {
                  Renderer3D var239 = new Renderer3D(MeteorRenderPipelines.WORLD_COLORED_LINES, MeteorRenderPipelines.WORLD_COLORED);
                  this.shapes = var239;
               }

               this.shapes.begin();

               for (int var38 = 0; var38 < var119; var38++) {
                  Suspect var133 = this.visible.get(var38);
                  this.shapes
                     .quad(
                        var133.centerX() - 24.0,
                        63.02,
                        var133.centerZ() - 24.0,
                        var133.centerX() - 24.0,
                        63.02,
                        var133.centerZ() + 24.0,
                        var133.centerX() + 24.0,
                        63.02,
                        var133.centerZ() + 24.0,
                        var133.centerX() + 24.0,
                        63.02,
                        var133.centerZ() - 24.0,
                        this.SAND
                     );
               }

               this.shapes.render(var1.matrices);
               if (this.ensureImage()) {
                  this.images.begin();

                  for (int var606 = 0; var606 < var119; var606++) {
                     ToastStyle.imageCorners(this.visible.get(var606), this.imageAspect, this.corners);
                     this.decalTint.a = ToastStyle.imageAlpha(this.corners, 63.12, this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ());
                     this.images.ensureQuadCapacity();
                     this.images
                        .quad(
                           this.images.vec3(this.corners[0], 63.12, this.corners[1]).vec2(0.0, 0.0).color(this.decalTint).next(),
                           this.images.vec3(this.corners[2], 63.12, this.corners[3]).vec2(1.0, 0.0).color(this.decalTint).next(),
                           this.images.vec3(this.corners[4], 63.12, this.corners[5]).vec2(1.0, 1.0).color(this.decalTint).next(),
                           this.images.vec3(this.corners[6], 63.12, this.corners[7]).vec2(0.0, 1.0).color(this.decalTint).next()
                        );
                  }

                  MeshRenderer var10000 = MeshRenderer.begin()
                     .attachments(this.mc.getFramebuffer())
                     .pipeline(this.imagePipeline)
                     .mesh(this.images, var1.matrices);
                  GpuTextureView var312 = this.image.getGlTextureView();
                  GpuSampler var352 = this.image.getSampler();
                  var10000.sampler("u_Texture", var312, var352).end();
               }

               this.shapes.begin();

               for (int var607 = 0; var607 < var119; var607++) {
                  Suspect var158 = this.visible.get(var607);
                  double var40 = var158.centerX() - 24.0;
                  double var42 = var158.centerX() + 24.0;
                  double var44 = var158.centerZ() - 24.0;
                  double var46 = var158.centerZ() + 24.0;
                  Color var182;
                  if (var158.highSuspicion()) {
                     var182 = this.RED;
                  } else {
                     var182 = this.SAND_EDGE;
                  }

                  Color var48 = var182;
                  Color var214;
                  if (var158.highSuspicion()) {
                     var214 = this.RED_FADE;
                  } else {
                     var214 = this.SAND_FADE;
                  }

                  Color var49 = var214;

                  for (int var50 = 0; var50 < 4; var50++) {
                     if (var50 == 0) {
                        this.rim(var40, var44, var42, var44, 0.0, 0.12, 63.0, var48, var49);
                     }

                     if (var50 == 1) {
                        this.rim(var42, var44, var42, var46, -0.12, 0.0, 63.0, var48, var49);
                     }

                     if (var50 == 2) {
                        this.rim(var42, var46, var40, var46, 0.0, -0.12, 63.0, var48, var49);
                     }

                     if (var50 == 3) {
                        this.rim(var40, var46, var40, var44, 0.12, 0.0, 63.0, var48, var49);
                     }
                  }

                  if (this.tracers.get() && RenderUtils.center != null) {
                     double var609 = RenderUtils.center.x;
                     double var51 = RenderUtils.center.y;
                     Renderer3D var204 = this.shapes;
                     double var422 = RenderUtils.center.z;
                     double var479 = var158.centerX();
                     double var522 = 63.12;
                     double var547 = var158.centerZ();
                     var204.line(var609, var51, var422, var479, var522, var547, var48);
                  }
               }

               this.shapes.render(var1.matrices);
            }
         }
      }
   }

   private boolean ensureImage() {
      if (this.image != null && !this.pipelineDirty) {
         return true;
      } else if (this.imageFailed) {
         return false;
      } else {
         NativeImage var7 = null;

         try {
            if (this.image == null) {
               try (InputStream var23 = MeiMeiDebug.class.getResourceAsStream("/assets/larp_addon/textures/mei_mei.png")) {
                  if (var23 == null) {
                     throw new IOException("Missing mei mei texture");
                  }

                  var7 = NativeImage.read(var23);
                  double var76 = (double)var7.getWidth() / var7.getHeight();
                  this.imageAspect = var76;
               }
            }

            if (this.imagePipeline == null) {
               RenderPipeline var91 = RenderPipeline.builder()
                  .withLocation(Identifier.of("larp_addon", "pipeline/mei_mei"))
                  .withVertexFormat(VertexFormats.POSITION_TEXTURE_COLOR, DrawMode.TRIANGLES)
                  .withVertexShader(Identifier.of("meteor-client", "shaders/pos_tex_color.vert"))
                  .withFragmentShader(Identifier.of("meteor-client", "shaders/pos_tex_color.frag"))
                  .withUniform("MeshData", UniformType.UNIFORM_BUFFER)
                  .withSampler("u_Texture")
                  .withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST)
                  .withDepthWrite(false)
                  .withBlend(BlendFunction.TRANSLUCENT)
                  .withCull(false)
                  .build();
               this.imagePipeline = var91;
            }

            if (!RenderSystem.getDevice().precompilePipeline(this.imagePipeline, (var1x, var2x) -> {
               try {
                  String var16;
                  try (InputStream var15 = this.mc.getResourceManager().getResource(var1x).orElseThrow().getInputStream()) {
                     byte[] var29 = var15.readAllBytes();
                     Charset var6x = StandardCharsets.UTF_8;
                     var16 = new String(var29, var6x);
                  }

                  return var16;
               } catch (IOException var9x) {
                  throw new UncheckedIOException(var9x);
               }
            }).isValid()) {
               throw new IOException("Mei mei shader compilation failed");
            } else {
               if (this.image == null) {
                  NativeImageBackedTexture var94 = new NativeImageBackedTexture(() -> "mei mei debug", var7);
                  this.image = var94;
                  var7 = null;
               }

               if (this.images == null) {
                  MeshBuilder var95 = new MeshBuilder(this.imagePipeline);
                  this.images = var95;
               }

               this.pipelineDirty = false;
               return true;
            }
         } catch (Exception var7x) {
            if (var7 != null) {
               var7.close();
            }

            if (this.image != null) {
               this.image.close();
               this.image = null;
            }

            this.imageFailed = true;
            Object[] var101 = new Object[1];
            String var151 = var7x.getMessage();
            var101[0] = var151;
            this.error("Could not load mei mei image: %s", var101);
            return false;
         }
      }
   }

   @EventHandler
   private void onResources(ResourcePacksReloadedEvent var1) {
      this.pipelineDirty = true;
   }
}
