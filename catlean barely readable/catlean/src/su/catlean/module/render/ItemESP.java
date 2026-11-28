package su.catlean.module.render;

import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.client.Camera;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.GofraState;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.FrameBufferEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.mixin.accessors.GameRendererAccessor;
import su.catlean.model.b;
import su.catlean.module.Module;
import su.catlean.net.su;
import su.catlean.render._m;
import su.catlean.setting.ItemList;

public final class ItemESP extends Module {
   @NotNull
   public static final ItemESP g;
   static final KProperty[] I;
   @NotNull
   private static final EnumSetting M;
   @NotNull
   private static final EnumSetting d;
   @NotNull
   private static final BoolSetting T;
   @NotNull
   private static final BoolSetting i;
   @NotNull
   private static final BoolSetting O;
   @NotNull
   private static final ColorSetting v;
   @NotNull
   private static final ColorSetting w;
   @NotNull
   private static final ColorSetting y;
   @NotNull
   private static final FloatSetting V;
   @NotNull
   private static final EnumSetting P;
   @NotNull
   private static final ItemListSetting o;
   @Nullable
   private static MainTarget N;
   private static boolean Q;
   @NotNull
   private static final _m c;
   private static final long a = xf.a(6854588213844556444L, 5905349393806134521L, MethodHandles.lookup().lookupClass()).a(26587626593735L);
   private static final String[] e;
   private static final String[] h;
   private static final Map j = new HashMap(13);
   private static final long[] n;
   private static final Integer[] p;
   private static final Map q;

   private ItemESP(long var1, byte var3) {
      long ix = (var1 << 8 | (long)var3 << 56 >>> 56) ^ a;
      long jx = ix ^ 81822357541090L;
      super(b<"r">(15354, 7099117606595557881L ^ ix), SubCategories.V(), null, jx, 4, null);
   }

   private final ie t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 69715456550535L;
      return (ie)M.p(this, ix, I[0]);
   }

   private final tt f(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36127086211914L;
      return (tt)d.p(this, ix, I[1]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 97525623782268L;
      return (Boolean)T.p(this, ix, I[2]);
   }

   private final boolean T(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 49240947554610L;
      return (Boolean)i.p(this, ix, I[3]);
   }

   private final boolean M(char var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 73500880337976L;
      return (Boolean)O.p(this, jx, I[4]);
   }

   private final Color U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33199849766048L;
      return (Color)v.p(this, ix, I[5]);
   }

   private final Color R(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 129563269134951L;
      return (Color)w.p(this, jx, I[c<"d">(31018, 6686161877881390939L ^ ix)]);
   }

   private final Color y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 53150180731579L;
      return (Color)y.p(this, ix, I[c<"d">(15325, 3294652016594441575L ^ var1)]);
   }

   private final float a(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 119874384079089L;
      return ((Number)V.p(this, ix, I[c<"d">(27057, 7129952662450357568L ^ var1)])).floatValue();
   }

   private final void k(short var1, int var2, char var3, float var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 45009454183022L;
      V.E(this, jx, I[c<"d">(27057, 7130037078585252435L ^ ix)], var4);
   }

   private final i2 v(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 66187869553904L;
      return (i2)P.p(this, ix, I[c<"d">(18650, 8321374544341452835L ^ var1)]);
   }

   private final ItemList L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 120372515710421L;
      return (s4)o.p(this, ix, I[c<"d">(5721, 5164859629411743631L ^ var1)]);
   }

   @Flow
   private final void l(FrameBufferEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   @Flow
   private final void I(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   @Flow
   private final void Y(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private final List Q(byte param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private final void E(GuiGraphicsExtractor param1, ItemStack param2, float param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   private final void I(long var1, PoseStack var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 54346046232969L;
      int jx = (int)((var1 ^ 71124319049915L) >>> 56);
      long k = (var1 ^ 71124319049915L) << 8 >>> 8;
      long l = var1 ^ 118741649674070L;
      Camera camera1 = lz.B(ix).gameRenderer.mainCamera();
      Intrinsics.checkNotNullExpressionValue(camera1, b<"r">(6115, 7059195087275682588L ^ var1));
      Camera camera = camera1;
      double d0 = h3.M.I((byte)jx, k);
      camera1 = (Camera)lz.B(ix).options.entityShadows().get();
      Intrinsics.checkNotNullExpressionValue(camera1, b<"r">(10305, 5001720725138724019L ^ var1));
      boolean flag = (Boolean)camera1;
      lz.B(ix).options.entityShadows().set(false);
      GofraState.INSTANCE.setModifyBuffer(true);
      Q = true;
      Module[] a_71 = xm.a<"m">(-3746709048651710607L, var1);
      RenderSystem.backupProjectionMatrix();
      RenderSystem.setProjectionMatrix(q6.B.N().getBuffer(h3.M.E()), RenderSystem.getProjectionType());
      SubmitNodeStorage submitnodestorage = new SubmitNodeStorage();
      Iterator iterator = this.A(l).iterator();
      Module[] a_7 = a_71;

      label79:
      while (true) {
         if (iterator.hasNext()) {
            camera1 = (Camera)iterator.next();
         } else {
            camera1 = RenderSystem.outputColorTextureOverride;
            if (var1 > 0L) {
               GpuTextureView gputextureview1 = RenderSystem.outputColorTextureOverride;
               GpuTextureView gputextureview3 = RenderSystem.outputDepthTextureOverride;

               try {
                  MainTarget maintarget2 = N;
                  Intrinsics.checkNotNull(N);
                  RenderSystem.outputColorTextureOverride = maintarget2.getColorTextureView();
                  MainTarget maintarget3 = N;
                  Intrinsics.checkNotNull(N);
                  RenderSystem.outputDepthTextureOverride = maintarget3.getDepthTextureView();
                  lz.B(ix).gameRenderer.featureRenderDispatcher().renderAllFeatures(submitnodestorage);
               } catch (Throwable var32) {
                  RenderSystem.outputColorTextureOverride = gputextureview1;
                  RenderSystem.outputDepthTextureOverride = gputextureview3;
               }

               RenderSystem.restoreProjectionMatrix();
               Q = false;
               GofraState.INSTANCE.setModifyBuffer(false);
               lz.B(ix).options.entityShadows().set(flag);
               return;
            }
         }

         do {
            ItemEntity itementity = (ItemEntity)camera1;

            try {
               if (!lz.B(ix)
                     .getEntityRenderDispatcher()
                     .shouldRender((Entity)itementity, h3.M.Z(), camera.position().x, camera.position().y, camera.position().z)
                  && a_7 == null) {
                  continue label79;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -3680915938861088514L, var1);
            }

            double d1 = Mth.lerp(d0, itementity.xOld, itementity.getX()) - camera.position().x;
            double d2 = Mth.lerp(d0, itementity.yOld, itementity.getY()) - camera.position().y;
            double d3 = Mth.lerp(d0, itementity.zOld, itementity.getZ()) - camera.position().z;
            EntityRenderState entityrenderstate = lz.B(ix)
               .getEntityRenderDispatcher()
               .getRenderer((Entity)itementity)
               .createRenderState((Entity)itementity, h3.M.I((byte)jx, k));
            Intrinsics.checkNotNull(entityrenderstate, b<"r">(25148, 7276640543299772102L ^ var1));
            var itementityrenderstate = (ItemEntityRenderState & EntityRenderState)entityrenderstate;
            GameRenderer gamerenderer = lz.B(ix).gameRenderer;
            Intrinsics.checkNotNull(gamerenderer, b<"r">(2992, 1478090313780819784L ^ var1));
            CameraRenderState camerarenderstate1 = ((GameRendererAccessor)gamerenderer).catlean$getGameRenderState().levelRenderState.cameraRenderState;
            Intrinsics.checkNotNullExpressionValue(camerarenderstate1, b<"r">(25671, 7328903140177090742L ^ var1));
            CameraRenderState camerarenderstate = camerarenderstate1;
            lz.B(ix)
               .getEntityRenderDispatcher()
               .submit((EntityRenderState)itementityrenderstate, camerarenderstate, d1, d2, d3, var3, (SubmitNodeCollector)submitnodestorage);
            if (a_7 == null) {
               continue label79;
            }

            camera1 = RenderSystem.outputColorTextureOverride;
         } while (var1 <= 0L);

         GpuTextureView gputextureview = RenderSystem.outputColorTextureOverride;
         GpuTextureView gputextureview2 = RenderSystem.outputDepthTextureOverride;

         try {
            MainTarget maintarget = N;
            Intrinsics.checkNotNull(N);
            RenderSystem.outputColorTextureOverride = maintarget.getColorTextureView();
            MainTarget maintarget1 = N;
            Intrinsics.checkNotNull(N);
            RenderSystem.outputDepthTextureOverride = maintarget1.getDepthTextureView();
            lz.B(ix).gameRenderer.featureRenderDispatcher().renderAllFeatures(submitnodestorage);
         } finally {
            RenderSystem.outputColorTextureOverride = gputextureview;
            RenderSystem.outputDepthTextureOverride = gputextureview2;
         }

         RenderSystem.restoreProjectionMatrix();
         Q = false;
         GofraState.INSTANCE.setModifyBuffer(false);
         lz.B(ix).options.entityShadows().set(flag);
         return;
      }
   }

   private final void i(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private final List A(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private final boolean b(byte param1, int param2, ItemStack param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private static final boolean H() {
      long ix = a ^ 55772663948051L;
      long jx = ix ^ 81856873976944L;

      try {
         if (g.t(jx) == ie.SHADER) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -540481223132138389L, ix);
      }

      return false;
   }

   private static final boolean c() {
      long ix = a ^ 137848222788977L;
      long jx = ix ^ 108031434115049L;
      return g.m(jx);
   }

   private static final boolean k() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemESP.txt]
   }

   private static final boolean V() {
      long ix = a ^ 1236179978164L;
      long jx = ix ^ 134698686190240L;

      try {
         if (g.v(jx) != i2.NONE) {
            return true;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2533027852715847476L, ix);
      }

      return false;
   }

   static {
      long l1 = a ^ 53523864727771L;
      long i2 = (l1 ^ 46815475385273L) >>> 8;
      int j2 = (int)((l1 ^ 46815475385273L) << 56 >>> 56);
      long k2 = l1 ^ 136097090731058L;
      long l2 = l1 ^ 122241198897695L;
      long i3 = l1 ^ 66472425076990L;
      long j3 = l1 ^ 81125928881890L;
      long k3 = l1 ^ 80086570108059L;
      long l3 = l1 ^ 61844316537868L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[48];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ItemESP/2.txt>";
      int k1 = 7341 /* encrypted table #0, raw/blobs/ItemESP/0.txt */;
      char c0 = '@';
      int i4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i4, i4 + c0);
         int l4 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l4) {
               case 0:
                  astring[j1++] = s3;
                  if ((i4 += c0) >= k1) {
                     e = astring;
                     h = new String[48];
                     q = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[24];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ItemESP/3.txt>";
                     int k = 687 /* encrypted table #1, raw/blobs/ItemESP/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l4 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l4 = jx++;
                        long j4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j4;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(l >>> 56),
                                 (byte)(l >>> 48),
                                 (byte)(l >>> 40),
                                 (byte)(l >>> 32),
                                 (byte)(l >>> 24),
                                 (byte)(l >>> 16),
                                 (byte)(l >>> 8),
                                 (byte)l
                              }
                           );
                           long k4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l4] = k4;
                                 if (b0 >= k) {
                                    n = along;
                                    p = new Integer[24];
                                    KProperty[] akproperty = new KProperty[c<"d">(2416, 3672072002317481596L ^ l1)];
                                    akproperty[0] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(24307, 1384215445751563644L ^ l1), b<"r">(879, 2458476191780133114L ^ l1), 0
                                    );
                                    akproperty[1] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(13885, 929558013598756256L ^ l1), b<"r">(12981, 3375122970407528749L ^ l1), 0
                                    );
                                    akproperty[2] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(1771, 6201353458987654475L ^ l1), b<"r">(2814, 3768449991268323692L ^ l1), 0
                                    );
                                    akproperty[3] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(2829, 5172478793783267470L ^ l1), b<"r">(14742, 793528442269917757L ^ l1), 0
                                    );
                                    akproperty[4] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(4484, 237793910916729352L ^ l1), b<"r">(19481, 33430639210764221L ^ l1), 0
                                    );
                                    akproperty[5] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(2707, 9209346706702389527L ^ l1), b<"r">(13714, 3051280854467538463L ^ l1), 0
                                    );
                                    akproperty[c<"d">(7607, 2984594165061083833L ^ l1)] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(10073, 6007955720766717122L ^ l1), b<"r">(8242, 698007543088544693L ^ l1), 0
                                    );
                                    akproperty[c<"d">(23430, 5824947804958958751L ^ l1)] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(26430, 5625837934292614327L ^ l1), b<"r">(32485, 6039823521160832359L ^ l1), 0
                                    );
                                    akproperty[c<"d">(3927, 3484479044795396169L ^ l1)] = new MutablePropertyReference1Impl(
                                       ItemESP.class, b<"r">(16257, 6757563050288899094L ^ l1), b<"r">(13611, 5056093372836933290L ^ l1), 0
                                    );
                                    akproperty[c<"d">(1531, 8082715929757022966L ^ l1)] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(15325, 2429976056450637909L ^ l1), b<"r">(27195, 7625334076796940705L ^ l1), 0
                                    );
                                    akproperty[c<"d">(11517, 1072634481920005094L ^ l1)] = new PropertyReference1Impl(
                                       ItemESP.class, b<"r">(22512, 5523712053349485667L ^ l1), b<"r">(30849, 759152166919873287L ^ l1), 0
                                    );
                                    I = akproperty;
                                    g = new ItemESP(i2, (byte)j2);
                                    M = SettingFactory.P(g, b<"r">(21053, 3176423449455102391L ^ l1), ie.OFF, i3, null, null, c<"d">(7952, 7595124007472455684L ^ l1), null);
                                    d = SettingFactory.P(g, b<"r">(12790, 1362698553469266557L ^ l1), tt.DEFAULT, i3, null, ItemESP::H, 4, null);
                                    T = SettingFactory.r(g, b<"r">(5470, 5446312179796463348L ^ l1), true, null, null, c<"d">(28149, 4088088571054232301L ^ l1), k3, null);
                                    i = SettingFactory.r(g, b<"r">(25155, 5869374338612738499L ^ l1), true, null, ItemESP::c, 4, k3, null);
                                    O = SettingFactory.r(g, b<"r">(6236, 2617313211997570036L ^ l1), true, null, null, c<"d">(28149, 4088088571054232301L ^ l1), k3, null);
                                    v = SettingFactory.T(
                                       g,
                                       b<"r">(21194, 5888511836006779241L ^ l1),
                                       new Color(
                                          c<"d">(26086, 4542855422414199535L ^ l1),
                                          c<"d">(21881, 5331241730642193001L ^ l1),
                                          c<"d">(21881, 5331241730642193001L ^ l1),
                                          c<"d">(26517, 8118282252525115546L ^ l1)
                                       ),
                                       l3,
                                       null,
                                       null,
                                       c<"d">(28149, 4088088571054232301L ^ l1),
                                       null
                                    );
                                    w = SettingFactory.T(
                                       g,
                                       b<"r">(26275, 4172225824661290301L ^ l1),
                                       new Color(-1),
                                       l3,
                                       null,
                                       null,
                                       c<"d">(28149, 4088088571054232301L ^ l1),
                                       null
                                    );
                                    y = SettingFactory.T(
                                       g,
                                       b<"r">(16923, 3339057062645864853L ^ l1),
                                       new Color(-1),
                                       l3,
                                       null,
                                       null,
                                       c<"d">(28149, 4088088571054232301L ^ l1),
                                       null
                                    );
                                    V = SettingFactory.H(
                                       g,
                                       b<"r">(356, 8062180796546603764L ^ l1),
                                       4.0F,
                                       RangesKt.rangeTo(1.0F, 4.0F),
                                       null,
                                       ItemESP::k,
                                       c<"d">(27057, 7129964461637703341L ^ l1),
                                       null,
                                       j3
                                    );
                                    P = SettingFactory.P(
                                       g, b<"r">(21030, 7803958359968582051L ^ l1), i2.NONE, i3, null, null, c<"d">(28149, 4088088571054232301L ^ l1), null
                                    );
                                    o = SettingFactory.h(g, b<"r">(245, 3109511931875580756L ^ l1), new ItemList(null, 1, null, k2), l2, null, ItemESP::V, 4, null);
                                    c = new _m();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l4] = k4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00d6\u0001\"Y\u00bb_\u00f8R0hK\u0098\u00f1\n\u008eV";
                                 k = "\u00d6\u0001\"Y\u00bb_\u00f8R0hK\u0098\u00f1\n\u008eV".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l4 = jx++;
                           j4 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i4 += c0) < k1) {
                     c0 = s1.charAt(i4);
                     continue label54;
                  }

                  s1 = "\u001e\u00ad\u001d-\u00bb\u00fb\u00fd\u00a5a\u009b\u001a\u00a9\u00ff#j\u008d\u000e\u00ca\u00c2\u00b0R!?p`\u001a\u00d5M\u00b77)\u00e4 \u0002\u00a6\u0098\u008e_\u00c5\u00cf\u0084F\u00ce\u00d1v\u0001\u0099\u00c4\u00d0\u00b1\u0016Q\u0004g~\u0001\u00e8G\u001c\u00ed\u0006\u001c\u0090^\u00fb";
                  k1 = "\u001e\u00ad\u001d-\u00bb\u00fb\u00fd\u00a5a\u009b\u001a\u00a9\u00ff#j\u008d\u000e\u00ca\u00c2\u00b0R!?p`\u001a\u00d5M\u00b77)\u00e4 \u0002\u00a6\u0098\u008e_\u00c5\u00cf\u0084F\u00ce\u00d1v\u0001\u0099\u00c4\u00d0\u00b1\u0016Q\u0004g~\u0001\u00e8G\u001c\u00ed\u0006\u001c\u0090^\u00fb"
                     .length();
                  c0 = ' ';
                  i4 = -1;
            }

            s2 = s1.substring(++i4, i4 + c0);
            l4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12671;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])j.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/en", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[ix].getBytes("ISO-8859-1");
         h[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return h[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite b(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("b".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/en" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5604;
      if (p[ix] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long jx = n[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/en", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/en" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
