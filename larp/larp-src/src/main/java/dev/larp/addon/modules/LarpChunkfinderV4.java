package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.scan.FinderView;
import dev.larp.addon.scan.NativeFinderWorker;
import dev.larp.addon.toast.ChunkFoundToastV4;
import dev.larp.addon.util.FinderPrecision;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ProfileComponent;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.math.ChunkPos;

public class LarpChunkfinderV4 extends ChunkFinderBase {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> toast;
   private final Setting<Boolean> stopMoving;
   private final Setting<FinderPrecision> method;
   private volatile ItemStack ᓚᘏᗢ︍︃︋;
   private volatile NativeFinderWorker worker;

   public static MinecraftClient access$100(LarpChunkfinderV4 var0) {
      return var0.mc;
   }

   public LarpChunkfinderV4() {
      super(LarpAddon.BASEFINDING, "larp-chunkfinder-v4", "new and improved chunkfinder");
      SettingGroup var14 = this.settings.getDefaultGroup();
      this.sgGeneral = var14;
      Setting var17 = this.sgGeneral.add(new Builder().name("tracers").description("tracer").defaultValue(false).build());
      this.tracers = var17;
      Setting var20 = this.sgGeneral.add(new Builder().name("toast").description("toast").defaultValue(true).build());
      this.toast = var20;
      Setting var23 = this.sgGeneral
         .add(new Builder().name("stop moving!").description("puts a limit on relocations so it deoesnt follow you").defaultValue(false).build());
      this.stopMoving = var23;
      Setting var26 = this.sgGeneral
         .add(
            ((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)((meteordevelopment.meteorclient.settings.EnumSetting.Builder)new meteordevelopment.meteorclient.settings.EnumSetting.Builder()
                        .name("method"))
                     .description("the method to use for finding stuff"))
                  .defaultValue(FinderPrecision.Always))
               .build()
         );
      this.method = var26;
   }

   public static MinecraftClient access$200(LarpChunkfinderV4 var0) {
      return var0.mc;
   }

   public static MinecraftClient access$300(LarpChunkfinderV4 var0) {
      return var0.mc;
   }

   public static MinecraftClient access$400(LarpChunkfinderV4 var0) {
      return var0.mc;
   }

   public static MinecraftClient access$000(LarpChunkfinderV4 var0) {
      return var0.mc;
   }

   @Override
   public void onActivate() {
      this.onDeactivate();
      if (this.mc.world != null && this.mc.player != null) {
         ClientWorld var18 = this.mc.world;
         ChunkPos var21 = this.mc.player.getChunkPos();
         int var27 = this.mc.options.getViewDistance().getValue();
         NativeFinderWorker var13 = new NativeFinderWorker(this, var18, var21, var27);
         this.worker = var13;
         var13.start();
      }
   }

   @Override
   public void onDeactivate() {
      NativeFinderWorker var3 = this.worker;
      this.worker = null;
      if (var3 != null) {
         var3.close();
      }
   }

   private void drawRows(Render3DEvent var1, double[] var2, boolean var3) {
      if (var2 != null) {
         for (int var31 = 0; var31 + 7 < var2.length; var31 += 8) {
            int var53 = (int)var2[var31];
            int var100 = var31 + 7;
            int var57 = (int)var2[var100];
            int var133 = var57 >> 16 & 0xFF;
            int var143 = var57 >> 8 & 0xFF;
            int var157 = var57 & 0xFF;
            int var160 = var57 >> 24 & 0xFF;
            Color var58 = new Color(var133, var143, var157, var160);
            int var102 = var31 + 1;
            double var35 = var2[var102];
            int var104 = var31 + 2;
            double var37 = var2[var104];
            int var106 = var31 + 3;
            double var39 = var2[var106];
            int var108 = var31 + 4;
            double var41 = var2[var108];
            int var110 = var31 + 5;
            double var43 = var2[var110];
            int var112 = var31 + 6;
            double var45 = var2[var112];
            if (var53 == 0 || var53 == 3) {
               var1.renderer.boxSides(var35, var37, var39, var41, var43, var45, var58, 120);
            } else if (var53 == 1 || var53 == 4) {
               var1.renderer.boxSides(var35, var37, var39, var41, var43, var45, var58, 6);
            } else if (var53 == 2 || var53 == 5) {
               var1.renderer.boxLines(var35, var37, var39, var41, var43, var45, var58, 0);
            } else if (var53 == 6 && var3) {
               var1.renderer.line(RenderUtils.center.x, RenderUtils.center.y, RenderUtils.center.z, var41, var43, var45, var58);
            } else if (var53 == 7) {
               var1.renderer.quad(var35, var37, var39, var35, var37, var45, var41, var37, var45, var41, var37, var39, var58);
            }
         }
      }
   }

   public static native int ᓚᘏᗢ︈︄︄(long var0);

   @EventHandler
   private void ᓚᘏᗢ︅︅︄(GameJoinedEvent var1) {
      this.onActivate();
   }

   @EventHandler
   private void ᓚᘏᗢ️︇︈(ChunkDataEvent var1) {
      NativeFinderWorker var4 = this.worker;
      if (var4 != null && var4.world == this.mc.world) {
         var4.offer(var1.chunk());
      }
   }

   public ItemStack ᓚᘏᗢ︍︃︋() {
      ItemStack var4 = this.ᓚᘏᗢ︍︃︋;
      if (var4 == null) {
         var4 = new ItemStack(Items.PLAYER_HEAD);
         ProfileComponent var16 = ProfileComponent.ofDynamic("sub5larp");
         var4.set(DataComponentTypes.PROFILE, var16);
         this.ᓚᘏᗢ︍︃︋ = var4;
      }

      return var4;
   }

   public static native void ᓚᘏᗢ︈︊︋(long var0, int var2, int var3, int[] var4, int[] var5, int var6, int var7, String var8);

   public static native double[] ᓚᘏᗢ︈︍︉(long var0, double var2, int var4, int var5, int var6, int var7, double var8, double var10, double var12, long var14);

   public static native int ᓚᘏᗢ︌️︋(long var0);

   public static void ᓚᘏᗢ︀︊︎(long var0) {
      dispatch(2, 1, var0);
   }

   @EventHandler
   private void ᓚᘏᗢ︍︅︆(Render3DEvent var1) {
      if (this.mc.world != null && this.mc.player != null) {
         NativeFinderWorker var14 = this.worker;
         if (var14 == null || var14.world != this.mc.world) {
            this.onActivate();
         } else if (!var14.loop.isClosed()) {
            ChunkPos var74;
            if (this.mc.player == null) {
               var74 = null;
            } else {
               var74 = this.mc.player.getChunkPos();
            }

            boolean var69;
            if (this.tracers.get() && RenderUtils.center != null) {
               var69 = true;
            } else {
               var69 = false;
            }

            byte var68;
            if (this.method.get() == FinderPrecision.Precise) {
               var68 = 1;
            } else if (this.method.get() == FinderPrecision.extraprecise) {
               var68 = 2;
            } else {
               var68 = 0;
            }

            int var88;
            if (var74 == null) {
               var88 = 0;
            } else {
               var88 = var74.x;
            }

            int var92;
            if (var74 == null) {
               var92 = 0;
            } else {
               var92 = var74.z;
            }

            int var98 = this.mc.options.getViewDistance().getValue();
            boolean var102 = this.stopMoving.get();
            boolean var106 = this.toast.get();
            double var108;
            if (var69) {
               var108 = RenderUtils.center.x;
            } else {
               var108 = 0.0;
            }

            double var111;
            if (var69) {
               var111 = RenderUtils.center.y;
            } else {
               var111 = 0.0;
            }

            double var113;
            if (var69) {
               var113 = RenderUtils.center.z;
            } else {
               var113 = 0.0;
            }

            FinderView var78 = new FinderView(var88, var92, var98, var68, var102, var106, var69, var108, var111, var113);
            var14.view = var78;
            int var48 = var14.announcements.getAndSet(0);
            if (this.toast.get() && this.mc.getToastManager() != null) {
               for (int var19 = 0; var19 < Math.min(var48, 5); var19++) {
                  this.mc.getToastManager().add(new ChunkFoundToastV4(this));
               }
            }

            double[] var86 = var14.rows;
            this.drawRows(var1, var86, var69);
         }
      }
   }

   public static native void ᓚᘏᗢ︈︇︁(long var0, long var2, int var4, int var5);

   public static long ᓚᘏᗢ︀︄︇() {
      return dispatch(2, 0, 0L);
   }
}
