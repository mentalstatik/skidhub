package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.toast.ChunkFoundToast;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Receive;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.Renderer3D;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.IntSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.LightUpdateS2CPacket;
import net.minecraft.util.math.ChunkPos;

public class LarpChunkfinder extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Integer> sensitivity;
   private final Setting<Integer> radius;
   private final Setting<Boolean> tracer;
   private static final Color FILL = new Color(255, 255, 255, 125);
   private static final Color LINE = new Color(255, 255, 255, 255);
   private static final Color TCLR = new Color(255, 255, 255, 255);
   private final Map<ChunkPos, Integer> counts;
   private final Map<ChunkPos, Long> pending;
   private final Set<ChunkPos> flagged;
   private final Set<ChunkPos> excluded;
   public static final ItemStack HEAD = new ItemStack(Items.PLAYER_HEAD);

   public LarpChunkfinder() {
      super(LarpAddon.BASEFINDING, "larp-chunkfinder", "finds chunks with stuff (likely patched on donut)");
      SettingGroup var17 = this.settings.getDefaultGroup();
      this.sgGeneral = var17;
      Setting var20 = this.sgGeneral
         .add(new Builder().name("sensitivity").description("2 might false positive but idk").defaultValue(5).min(2).max(10).sliderRange(2, 10).build());
      this.sensitivity = var20;
      Setting var23 = this.sgGeneral
         .add(new Builder().name("radius").description("how big the chunk visual thing is").defaultValue(1).min(0).max(2).sliderRange(0, 2).build());
      this.radius = var23;
      Setting var26 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("tracer")
               .description("you know what a tracer is...")
               .defaultValue(true)
               .build()
         );
      this.tracer = var26;
      ConcurrentHashMap var27 = new ConcurrentHashMap();
      this.counts = var27;
      ConcurrentHashMap var28 = new ConcurrentHashMap();
      this.pending = var28;
      KeySetView var29 = ConcurrentHashMap.newKeySet();
      this.flagged = var29;
      KeySetView var30 = ConcurrentHashMap.newKeySet();
      this.excluded = var30;
   }

   @EventHandler
   private void onPacket(Receive var1) {
      if (var1.packet instanceof LightUpdateS2CPacket var11) {
         int var55 = var11.getChunkX();
         int var61 = var11.getChunkZ();
         ChunkPos var12 = new ChunkPos(var55, var61);
         if (!this.excluded.contains(var12)) {
            if (this.mc.player == null) {
               return;
            }

            if (Math.abs(var12.x - this.mc.player.getChunkPos().x) <= 32) {
               if (Math.abs(var12.z - this.mc.player.getChunkPos().z) > 32) {
                  return;
               }

               if (this.counts.merge(var12, 1, Integer::sum) >= this.sensitivity.get()) {
                  this.pending.putIfAbsent(var12, System.currentTimeMillis());
                  return;
               }
            }
         }
      }
   }

   @EventHandler
   private void onTick(Post var1) {
      Iterator var16 = this.pending.entrySet().iterator();

      while (var16.hasNext()) {
         Entry var21 = (Entry)var16.next();
         if (System.currentTimeMillis() - (Long)var21.getValue() >= 1000L) {
            ChunkPos var29 = (ChunkPos)var21.getKey();
            var16.remove();
            this.flagged.add(var29);
            if (this.mc.getToastManager() != null) {
               this.mc.getToastManager().add(new ChunkFoundToast());
            }

            int var44 = this.radius.get();

            for (int var12 = -var44; var12 <= var44; var12++) {
               for (int var13 = -var44; var13 <= var44; var13++) {
                  int var69 = var29.x + var12;
                  int var75 = var29.z + var13;
                  this.excluded.add(new ChunkPos(var69, var75));
                  int var72 = var29.x + var12;
                  int var79 = var29.z + var13;
                  this.pending.remove(new ChunkPos(var72, var79));
               }
            }
         }
      }
   }

   @Override
   public void onActivate() {
      this.counts.clear();
      this.pending.clear();
      this.flagged.clear();
      this.excluded.clear();
   }

   @Override
   public void onDeactivate() {
      this.onActivate();
   }

   @EventHandler
   private void onRender(Render3DEvent var1) {
      if (this.mc.player != null && this.mc.world != null && !this.flagged.isEmpty()) {
         int var58 = this.radius.get();
         boolean var104;
         if (this.tracer.get() && RenderUtils.center != null) {
            var104 = true;
         } else {
            var104 = false;
         }

         boolean var25 = var104;

         for (ChunkPos var72 : this.flagged) {
            if (this.mc.world.isChunkLoaded(var72.x, var72.z)) {
               double var28 = (var72.x - var58) * 16.0;
               double var30 = (var72.z - var58) * 16.0;
               double var32 = var28 + (2 * var58 + 1) * 16.0;
               double var10000 = var30 + (2 * var58 + 1) * 16.0;
               Renderer3D var100 = var1.renderer;
               var100.box(var28, 63.004, var30, var32, 63.005, var10000, FILL, LINE, ShapeMode.Both, 0);
               if (var25) {
                  double var10004 = var72.x * 16 + 8;
                  double var158 = var72.z * 16 + 8;
                  var1.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var10004, 63.0045, var158, TCLR);
               }
            }
         }
      }
   }

   static {
      ProfileComponent var57 = ProfileComponent.ofDynamic("sub5larp");
      HEAD.set(DataComponentTypes.PROFILE, var57);
   }
}
