package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ButtonSetting;
import com.nexonclient.modules.ColorSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.render.ChunkPaint;
import com.nexonclient.render.Esp3D;
import com.nexonclient.render.EspBoxRenderer;
import com.nexonclient.util.Colors;
import com.nexonclient.util.ModuleClipboard;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.VertexConsumer;
import net.minecraft.text.Text;
import net.minecraft.util.math.ChunkPos;
import org.joml.Matrix4f;

public class SusChunkFinderModule extends Module {
   private static SusChunkFinderModule instance;
   public final BooleanSetting showInHud = this.addSetting(new BooleanSetting("Show in HUD", true));
   public final BooleanSetting toggleMessage = this.addSetting(new BooleanSetting("Toggle Message", true));
   public final ModeSetting method = this.addSetting(new ModeSetting("Method", new String[]{"Classic"}, "Classic"));
   public final SliderSetting simulationDistance = this.addSetting(new SliderSetting("Simulation Distance", 1.0F, 16.0F, 4.0F, 1.0F));
   public final ColorSetting chunkColor = this.addSetting(new ColorSetting("Chunk Color", -5038034));
   public final SliderSetting areaSize = this.addSetting(
      new SliderSetting(
         "Max area size",
         "The biggest one area can get, in chunks across. Finds further apart become their own areas, so nothing keeps growing as you move.",
         1.0F,
         8.0F,
         4.0F,
         1.0F,
         " chunks"
      )
   );
   public final BooleanSetting smartAdjust = this.addSetting(
      new BooleanSetting("Smart adjust", "Keeps every area shrunk to the spot where the geodes are thickest (3x3 chunks at most).", false)
   );
   public final BooleanSetting tracers = this.addSetting(new BooleanSetting("Tracers", false));
   public final ButtonSetting copyConfig = this.addSetting(
      new ButtonSetting("Copy Config", "Copies these settings to share.", () -> ModuleClipboard.copy(this))
   );
   public final ButtonSetting pasteConfig = this.addSetting(
      new ButtonSetting("Paste Config", "Loads settings someone copied.", () -> ModuleClipboard.paste(this))
   );
   private Set<Long> shown = Set.of();
   private volatile List<ChunkPaint.Area> areas = List.of();
   private Set<Long> areasFor = Set.of();
   private int areasSize = -1;
   private boolean areasSmart;
   private final Map<Long, Integer> nearSeconds = new HashMap<>();
   private final Set<Long> selfGrown = new HashSet<>();
   private final Set<Long> known = new HashSet<>();
   private int tick;

   public SusChunkFinderModule() {
      super("Sus Chunk Finder", "DONUT", "Finds chunks with fully grown amethyst geodes, the same as Chunk Finder, shown as floating red areas.");
      instance = this;
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
      WorldRenderEvents.AFTER_ENTITIES.register(this::render);
   }

   static boolean active() {
      SusChunkFinderModule m = instance;
      return m != null && m.isEnabled();
   }

   static boolean wantsMined() {
      SusChunkFinderModule m = instance;
      return false;
   }

   @Override
   protected void onEnable() {
      this.message("§aenabled");
   }

   @Override
   protected void onDisable() {
      this.message("§cdisabled");
      this.shown = Set.of();
      this.areas = List.of();
      this.areasFor = Set.of();
      SusChunkFinderModuleWrapper.releaseScan();
   }

   private void message(String state) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.toggleMessage.get() && mc.player != null) {
         mc.player.sendMessage(Text.literal("§8[§fNexon§8] §7Sus Chunk Finder " + state), false);
      }
   }

   private void tick(MinecraftClient mc) {
      this.copyConfig.poll();
      this.pasteConfig.poll();
      if (this.isEnabled() && mc.player != null && mc.world != null) {
         if (++this.tick % 10 == 0) {
            ChunkPos here = mc.player.getChunkPos();
            int sim = this.simulationDistance.getInt();
            if (this.tick % 20 == 0) {
               for (int dx = -sim; dx <= sim; dx++) {
                  for (int dz = -sim; dz <= sim; dz++) {
                     this.nearSeconds.merge(ChunkPos.toLong(here.x + dx, here.z + dz), 1, Integer::sum);
                  }
               }

               if (this.nearSeconds.size() > 20000) {
                  this.nearSeconds.clear();
               }
            }

            Set<Long> flagged = SusChunkFinderModuleWrapper.geodeChunks();
            Set<Long> out = new HashSet<>();

            for (long k : flagged) {
               if (this.known.add(k) && this.nearSeconds.getOrDefault(k, 0) >= 60) {
                  this.selfGrown.add(k);
               }

               if (!this.selfGrown.contains(k)) {
                  out.add(k);
               }
            }

            this.known.retainAll(flagged);
            this.shown = out;
            int size = this.areaSize.getInt();
            boolean smart = this.smartAdjust.get();
            if (!out.equals(this.areasFor) || size != this.areasSize || smart != this.areasSmart) {
               this.areasFor = out;
               this.areasSize = size;
               this.areasSmart = smart;
               this.rebuildAreas();
            }
         }
      } else {
         this.shown = Set.of();
      }
   }

   private void rebuildAreas() {
      List<ChunkPaint.Area> list = ChunkPaint.compact(this.areasFor, this.areaSize.getInt());
      if (this.smartAdjust.get()) {
         List<ChunkPaint.Area> tight = new ArrayList<>();

         for (ChunkPaint.Area a : list) {
            List<ChunkPaint.Area> core = ChunkPaint.compact(a.chunks(), Math.min(3, this.areaSize.getInt()));
            if (!core.isEmpty()) {
               tight.add(core.get(0));
            }
         }

         list = tight;
      }

      this.areas = list;
   }

   private void render(WorldRenderContext context) {
      List<ChunkPaint.Area> list = this.areas;
      if (this.isEnabled() && !list.isEmpty()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.world != null && mc.player != null) {
            Matrix4f m = Esp3D.matrix(context);
            VertexConsumer quads = Esp3D.quads(context);
            VertexConsumer lines = Esp3D.lines(context);
            int base = this.chunkColor.get() | 0xFF000000;
            int fill = Colors.withAlpha(base, 0.42F);
            int edge = Colors.withAlpha(Colors.lighten(base, 0.2F), 0.95F);
            double px = mc.player.getX();
            double pz = mc.player.getZ();
            double view = (mc.options.getClampedViewDistance() + 2) * 16.0;

            for (ChunkPaint.Area a : list) {
               double x1 = a.x1() * 16.0;
               double z1 = a.z1() * 16.0;
               double x2 = (a.x2() + 1) * 16.0;
               double z2 = (a.z2() + 1) * 16.0;
               double cx = (x1 + x2) / 2.0;
               double cz = (z1 + z2) / 2.0;
               if (!((cx - px) * (cx - px) + (cz - pz) * (cz - pz) > view * view)) {
                  double y = ChunkPaint.level(mc.world, a.chunks());
                  if (!Double.isNaN(y)) {
                     ChunkPaint.flatRect(quads, m, x1, z1, x2, z2, y, fill);
                     ChunkPaint.flatOutline(lines, m, x1, z1, x2, z2, y, edge, 2.0F);
                     if (this.tracers.get()) {
                        EspBoxRenderer.tracerFromEye(lines, m, cx, y, cz, edge, 1.2F);
                     }
                  }
               }
            }
         }
      }
   }
}
