package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.esp.AmethystRenderer;
import dev.larp.addon.geode.GeodeFinder;
import dev.larp.addon.scan.AmethystScanner;
import dev.larp.addon.util.AmethystMethod;
import it.unimi.dsi.fastutil.longs.LongIterator;
import it.unimi.dsi.fastutil.longs.LongOpenHashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.render.Camera;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.network.packet.s2c.play.UnloadChunkS2CPacket;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.util.math.Vec3d;

public class AmethystBypass extends Module {
   private static final Color FILL = new Color(180, 100, 255, 255);
   private static final Color LINE = new Color(180, 100, 255, 255);
   private final SettingGroup sgGeneral;
   private final Setting<AmethystMethod> method;
   private final Setting<Boolean> tracer;
   private int[] hits;
   private ClientWorld scanWorld;
   private volatile AmethystScanner lightScan;
   private final ExecutorService scanExecutor;
   private final GeodeFinder paletteScan;

   public AmethystBypass() {
      super(LarpAddon.BASEFINDING, "amethyst-bypass", "shows amethyst on donut");
      SettingGroup var15 = this.settings.getDefaultGroup();
      this.sgGeneral = var15;
      Setting var18 = this.sgGeneral
         .add(
            ((Builder)((Builder)((Builder)((Builder)new Builder().name("method")).description("the method of finding amethyst to use"))
                     .defaultValue(AmethystMethod.Bypass))
                  .onChanged(var1x -> {
                     if (this.isActive()) {
                        this.restart();
                     }
                  }))
               .build()
         );
      this.method = var18;
      Setting var21 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("tracer").description("tracer").defaultValue(true).build());
      this.tracer = var21;
      int[] var23 = new int[0];
      this.hits = var23;
      ExecutorService var25 = Executors.newSingleThreadExecutor(var0 -> {
         Thread var1x = new Thread(var0, "amethyst-scan");
         var1x.setDaemon(true);
         var1x.setPriority(4);
         return var1x;
      });
      this.scanExecutor = var25;
      GeodeFinder var26 = new GeodeFinder(true);
      this.paletteScan = var26;
   }

   public AmethystMethod method() {
      return this.method.get();
   }

   private void clear() {
      if (this.lightScan != null) {
         this.lightScan.close();
         this.lightScan = null;
      }

      this.paletteScan.clear();
      int[] var11 = new int[0];
      this.hits = var11;
   }

   private void dirty(int var1, int var2) {
      AmethystScanner var7 = this.lightScan;
      if (var7 != null) {
         var7.enqueueChunk(var1, var2);
         var7.kick();
      }

      this.paletteScan.requestChunk(this.mc.world, var1, var2);
   }

   @EventHandler
   private void onJoin(GameJoinedEvent var1) {
      this.restart();
   }

   @EventHandler
   private void onLeave(GameLeftEvent var1) {
      this.clear();
      this.scanWorld = null;
   }

   @EventHandler
   private void onChunkData(ChunkDataEvent var1) {
      ChunkPos var7 = var1.chunk().getPos();
      int var9 = var7.x;
      int var10 = var7.z;
      this.dirty(var9, var10);
   }

   @EventHandler
   private void onBlockUpdate(BlockUpdateEvent var1) {
      int var8 = var1.pos.getX() >> 4;
      int var12 = var1.pos.getZ() >> 4;
      this.dirty(var8, var12);
   }

   private static int[] uniqueHits(Map<ChunkPos, long[]> var0) {
      LongOpenHashSet var1 = new LongOpenHashSet();
      Iterator var15 = var0.values().iterator();

      while (var15.hasNext()) {
         for (long var55 : (long[])var15.next()) {
            var1.add(var55);
         }
      }

      int[] var21 = new int[var1.size() * 3];
      int var6 = 0;
      LongIterator var24 = var1.iterator();

      while (var24.hasNext()) {
         long var8 = var24.next();
         int var65 = var6 + 1;
         var21[var6] = BlockPos.unpackLongX(var8);
         int var66 = var65 + 1;
         int var60 = BlockPos.unpackLongY(var8);
         var21[var65] = var60;
         var6 = var66 + 1;
         int var63 = BlockPos.unpackLongZ(var8);
         var21[var66] = var63;
      }

      return var21;
   }

   @EventHandler
   private void onPacket(Receive var1) {
      if (var1.packet instanceof UnloadChunkS2CPacket var12) {
         AmethystScanner var31 = this.lightScan;
         if (var31 != null) {
            var31.unload(var12.pos().x, var12.pos().z);
         }

         this.paletteScan.requestChunk(this.mc.world, var12.pos().x, var12.pos().z);
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      if (this.scanWorld != this.mc.world) {
         this.restart();
      }

      if (this.mc.world != null && this.mc.player != null) {
         ChunkPos var19 = this.mc.player.getChunkPos();
         if (this.method.get() == AmethystMethod.Light) {
            if (this.lightScan == null) {
               this.restart();
            }

            this.lightScan.tick(var19.x, var19.z);
            return;
         }

         if (this.paletteScan.advance(this.mc.world, var19.x, var19.z, 32)) {
            int[] var41 = uniqueHits(this.paletteScan.results());
            this.hits = var41;
            return;
         }
      }
   }

   @Override
   public void onActivate() {
      this.restart();
   }

   private void restart() {
      this.clear();
      this.scanWorld = this.mc.world;
      if (this.scanWorld != null && this.mc.player != null && this.method.get() == AmethystMethod.Light) {
         ChunkPos var20 = this.mc.player.getChunkPos();
         ClientWorld var32 = this.scanWorld;
         ExecutorService var33 = this.scanExecutor;
         int var34 = var20.x;
         int var35 = var20.z;
         AmethystScanner var27 = new AmethystScanner(var32, var33, var34, var35);
         this.lightScan = var27;
         this.lightScan.enqueueFullScan(var20.x, var20.z);
      }
   }

   @Override
   public void onDeactivate() {
      this.clear();
      this.scanWorld = null;
   }

   @Override
   public String getInfoString() {
      return null;
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.world != null && this.mc.player != null && this.mc.world == this.scanWorld) {
         ChunkPos var36 = this.mc.player.getChunkPos();
         Vec3d var21 = RenderUtils.center;
         if (var21 == null) {
            Camera var42 = this.mc.gameRenderer.getCamera();
            var21 = var42.getCameraPos().add(Vec3d.fromPolar(var42.getPitch(), var42.getYaw()).multiply(0.1));
         }

         if (this.method.get() == AmethystMethod.Light) {
            if (this.lightScan != null) {
               if (this.lightScan.foundPositions.isEmpty()) {
                  return;
               }

               AmethystRenderer.render(var1.renderer, this.lightScan.foundPositions, var21, var36.x, var36.z, this.tracer.get());
               return;
            }
         } else {
            int[] var222 = this.hits;
            if (var222.length == 0) {
               return;
            }

            boolean var57 = this.tracer.get();

            for (int var24 = 0; var24 < var222.length; var24 += 3) {
               if (this.mc.world.isChunkLoaded(var222[var24] >> 4, var222[var24 + 2] >> 4)
                  && AmethystScanner.inRange(var222[var24] >> 4, var222[var24 + 2] >> 4, var36.x, var36.z)) {
                  var1.renderer
                     .box(
                        var222[var24] + 0.25,
                        var222[var24 + 1] + 0.25,
                        var222[var24 + 2] + 0.25,
                        var222[var24] + 0.75,
                        var222[var24 + 1] + 0.75,
                        var222[var24 + 2] + 0.75,
                        FILL,
                        LINE,
                        ShapeMode.Both,
                        0
                     );
                  if (var57) {
                     var1.renderer.line(var21.x, var21.y, var21.z, var222[var24] + 0.5, var222[var24 + 1] + 0.5, var222[var24 + 2] + 0.5, LINE);
                  }
               }
            }
         }
      }
   }
}
