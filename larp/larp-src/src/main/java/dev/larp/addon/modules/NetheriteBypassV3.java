package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.esp.Pulse;
import dev.larp.addon.util.ChunkUtil;
import dev.larp.addon.util.NetheriteMethod;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.render.Render2DEvent;
import meteordevelopment.meteorclient.events.render.Render3DEvent;
import meteordevelopment.meteorclient.events.world.BlockUpdateEvent;
import meteordevelopment.meteorclient.events.world.ChunkDataEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Post;
import meteordevelopment.meteorclient.renderer.ShapeMode;
import meteordevelopment.meteorclient.renderer.text.TextRenderer;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.utils.render.NametagUtils;
import meteordevelopment.meteorclient.utils.render.RenderUtils;
import meteordevelopment.meteorclient.utils.render.color.Color;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.Block;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.ChunkPos;
import net.minecraft.world.chunk.WorldChunk;
import org.joml.Vector3d;

public final class NetheriteBypassV3 extends ChunkFinderBase {
   private final SettingGroup sgGeneral;
   private final Setting<NetheriteMethod> method;
   private final Setting<Integer> maxShown;
   private final Setting<Boolean> tracers;
   private final Setting<Boolean> scanAnimation;
   private final Object stateLock;
   private long h;
   private ClientWorld world;
   private double[] labels;
   private static final Color LABEL = new Color(255, 255, 255, 255);
   private int[] nearRaw;
   private int nearX;
   private int nearY;
   private int nearZ;
   private final Color visualFill;
   private final Color visualLine;
   private final Color whiteFill;

   public NetheriteBypassV3() {
      super(LarpAddon.MISC, "netherite-bypass-v3", "finds ancient debris even with anti xray");
      SettingGroup var20 = this.settings.getDefaultGroup();
      this.sgGeneral = var20;
      Setting var23 = this.sgGeneral
         .add(((Builder)((Builder)((Builder)new Builder().name("method")).description("the method to use")).defaultValue(NetheriteMethod.Guaranteed)).build());
      this.method = var23;
      Setting var26 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("max-shown")
               .description("how many to show max nearest first")
               .defaultValue(5)
               .min(1)
               .max(1000)
               .sliderRange(1, 50)
               .build()
         );
      this.maxShown = var26;
      Setting var29 = this.sgGeneral
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("tracers").description("tracers").defaultValue(false).build());
      this.tracers = var29;
      Setting var32 = this.sgGeneral
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("scan-animation")
               .description("the white flash on sections that were scanned and had nothing; find animations always show")
               .defaultValue(true)
               .build()
         );
      this.scanAnimation = var32;
      Object var33 = new Object();
      this.stateLock = var33;
      Color var34 = new Color(190, 90, 255, 100);
      this.visualFill = var34;
      Color var35 = new Color(190, 90, 255, 255);
      this.visualLine = var35;
      Color var36 = new Color(255, 255, 255, 20);
      this.whiteFill = var36;
   }

   @Override
   public void onActivate() {
      Object var6 = this.stateLock;
      synchronized (var6) {
         if (this.h == 0L) {
            long var18 = ᓚᘏᗢ︅︂︇();
            this.h = var18;
            this.ᓚᘏᗢ︋︂︉();
         }
      }
   }

   @Override
   public void onDeactivate() {
      Object var8 = this.stateLock;
      synchronized (var8) {
         long var5 = this.h;
         this.h = 0L;
         this.world = null;
         this.labels = null;
         this.nearRaw = null;
         if (var5 != 0L) {
            ᓚᘏᗢ︇︆︇(var5);
         }
      }
   }

   @Override
   public String getInfoString() {
      return null;
   }

   private static long ᓚᘏᗢ︅︂︇() {
      return dispatch(3, 0, 0L);
   }

   private static void ᓚᘏᗢ︊︍︂(long var0) {
      dispatch(3, 2, var0);
   }

   private static native void ᓚᘏᗢ︈︅︎(long var0, double var2, double var4, int var6);

   private static native void ᓚᘏᗢ︁︃︋(long var0, int var2, int var3, int var4, int var5);

   private int[] ᓚᘏᗢ︎︊︊(double var1, double var3, double var5) {
      int var18 = (int)Math.floor(var1) - 4;
      int var24 = (int)Math.floor(var3) - 4;
      int var30 = (int)Math.floor(var5) - 4;
      if (this.nearRaw == null || var18 != this.nearX || var24 != this.nearY || var30 != this.nearZ) {
         this.nearX = var18;
         this.nearY = var24;
         this.nearZ = var30;
         int[] var54 = ChunkUtil.r(var18, var24, var30);
         this.nearRaw = var54;
      }

      return this.nearRaw;
   }

   @EventHandler
   private void ᓚᘏᗢ︈︋︃(BlockUpdateEvent var1) {
      Object var10 = this.stateLock;
      synchronized (var10) {
         if (this.world != this.mc.world) {
            this.ᓚᘏᗢ︋︂︉();
         }

         this.nearRaw = null;
         if (this.h != 0L) {
            ᓚᘏᗢ︁︃︋(this.h, var1.pos.getX(), var1.pos.getY(), var1.pos.getZ(), Block.getRawIdFromState(var1.newState));
         }
      }
   }

   @EventHandler
   private void ᓚᘏᗢ︀︎︆(ChunkDataEvent var1) {
      Object var5 = this.stateLock;
      synchronized (var5) {
         if (this.world != this.mc.world) {
            this.ᓚᘏᗢ︋︂︉();
         }

         WorldChunk var18 = var1.chunk();
         this.ᓚᘏᗢ️︌︇(var18);
      }
   }

   @EventHandler
   private void ᓚᘏᗢ︄︎︀(GameJoinedEvent var1) {
      Object var5 = this.stateLock;
      synchronized (var5) {
         this.ᓚᘏᗢ︋︂︉();
      }
   }

   private static Color ᓚᘏᗢ︋️︈(int var0) {
      int var8 = var0 >>> 16 & 0xFF;
      int var12 = var0 >>> 8 & 0xFF;
      int var15 = var0 & 0xFF;
      int var18 = var0 >>> 24 & 0xFF;
      return new Color(var8, var12, var15, var18);
   }

   private void ᓚᘏᗢ️︌︇(WorldChunk var1) {
      if (this.h != 0L && var1 != null && this.world != null && this.world == this.mc.world) {
         ChunkPos var18 = var1.getPos();
         this.nearRaw = null;
         ᓚᘏᗢ️︋︋(this.h, var18.x, var18.z, var1);
      }
   }

   private static native void ᓚᘏᗢ️︋︋(long var0, int var2, int var3, Object var4);

   private static native double[] ᓚᘏᗢ︅︅︍(
      long var0,
      double var2,
      double var4,
      double var6,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      double var13,
      double var15,
      double var17,
      long var19,
      double[] var21,
      int[] var22
   );

   private static void ᓚᘏᗢ︇︆︇(long var0) {
      dispatch(3, 1, var0);
   }

   @EventHandler
   private void ᓚᘏᗢ︃︆︀(Post var1) {
      Object var9 = this.stateLock;
      synchronized (var9) {
         if (this.world != this.mc.world) {
            this.ᓚᘏᗢ︋︂︉();
         }

         this.nearRaw = null;
         if (this.h != 0L && this.world != null && this.mc.player != null) {
            ᓚᘏᗢ︈︅︎(this.h, this.mc.player.getX(), this.mc.player.getZ(), this.mc.options.getViewDistance().getValue());
         }
      }
   }

   private void ᓚᘏᗢ︋︂︉() {
      this.world = this.mc.world;
      this.labels = null;
      this.nearRaw = null;
      if (this.h != 0L) {
         ᓚᘏᗢ︊︍︂(this.h);
      }
   }

   @EventHandler
   private void ᓚᘏᗢ︃︎︎(Render2DEvent var1) {
      double[] var10 = this.labels;
      if (var10 != null && this.mc.world == this.world && this.mc.player != null) {
         TextRenderer var23 = TextRenderer.get();
         Vector3d var24 = new Vector3d();

         for (int var13 = 0; var13 + 8 < var10.length; var13 += 9) {
            if ((int)var10[var13] == 3) {
               var24.set(var10[var13 + 1], var10[var13 + 2], var10[var13 + 3]);
               if (NametagUtils.to2D(var24, 1.5, true)) {
                  String var40 = (int)var10[var13 + 4] + "%";
                  NametagUtils.begin(var24);
                  var23.beginBig();
                  double var68 = -var23.getWidth(var40, true) / 2.0;
                  double var84 = -var23.getHeight(true) / 2.0;
                  var23.render(var40, var68, var84, LABEL, true);
                  var23.end();
                  NametagUtils.end();
               }
            }
         }
      }
   }

   private void ᓚᘏᗢ︉︂︆(Render3DEvent var1, double[] var2, int var3, int var4, long var5) {
      int var80 = var3 + 1;
      double var23 = var2[var80];
      int var82 = var3 + 2;
      double var25 = var2[var82];
      int var84 = var3 + 3;
      double var27 = var2[var84];
      int var86 = var3 + 4;
      double var29 = var2[var86];
      int var88 = var3 + 5;
      double var31 = var2[var88];
      int var90 = var3 + 6;
      double var33 = var2[var90];
      if (var4 == 6) {
         this.whiteFill.a = Pulse.whiteAlpha(var23, var25, var27, this.mc.player.getX(), this.mc.player.getY(), this.mc.player.getZ());
         if (this.whiteFill.a > 0) {
            var1.renderer.box(var23, var25, var27, var29, var31, var33, this.whiteFill, this.whiteFill, ShapeMode.Sides, 0);
         }
      } else {
         this.visualFill.a = Pulse.pulseAlpha(var5);
         var1.renderer.box(var23, var25, var27, var29, var31, var33, this.visualFill, this.visualLine, ShapeMode.Both, 0);
         if (var4 == 4) {
            double var35 = Pulse.slabY(var25, var31, var5);
            var1.renderer.box(var23, var35, var27, var29, Math.min(var31, var35 + 0.05), var33, this.visualLine, this.visualLine, ShapeMode.Sides, 0);
         }

         int var106 = var3 + 7;
         if (var2[var106] != 0.0 && RenderUtils.center != null) {
            var1.renderer
               .line(
                  RenderUtils.center.x,
                  RenderUtils.center.y,
                  RenderUtils.center.z,
                  (var23 + var29) / 2.0,
                  (var25 + var31) / 2.0,
                  (var27 + var33) / 2.0,
                  this.visualLine
               );
            return;
         }
      }
   }

   @EventHandler
   private void ᓚᘏᗢ︀︂︅(Render3DEvent param1) {
   }
}
