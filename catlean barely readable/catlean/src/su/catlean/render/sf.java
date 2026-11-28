package su.catlean.render;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.WritableRaster;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Supplier;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.SubmitNodeStorage;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.joml.Matrix3x2fc;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector4d;
import org.lwjgl.system.MemoryUtil;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.render.FlipFrameEvent;
import su.catlean.event.events.render.Release2DEvent;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.RenderScreenEvent;
import su.catlean.game.z;
import su.catlean.mixin.accessors.GuiGraphicsAccessor;
import su.catlean.mixin.accessors.NativeImageAccessor;
import su.catlean.net.su;

public final class sf {
   @NotNull
   public static final sf q;
   @NotNull
   private static SubmitNodeStorage R;
   @NotNull
   private static z h;
   @NotNull
   private static final CopyOnWriteArrayList Y;
   @NotNull
   private static final Matrix4f s;
   @NotNull
   private static final Matrix4f U;
   @NotNull
   private static int[] H;
   private static int m;
   private static float A;
   @NotNull
   private static final ArrayDeque P;
   private static boolean j;
   private static final long a = xf.a(3953287548957455738L, -7940313863792193765L, MethodHandles.lookup().lookupClass()).a(256101866465953L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private sf() {
   }

   @NotNull
   public final SubmitNodeStorage U() {
      return R;
   }

   public final void O(long var1, @NotNull SubmitNodeStorage var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(18344, 3181096968558945142L ^ var1));
      R = var3;
   }

   @NotNull
   public final z b() {
      return h;
   }

   public final void U(@NotNull z var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(18344, 3181141083286276508L ^ var2));
      h = var1;
   }

   @NotNull
   public final Matrix4f M() {
      return s;
   }

   @NotNull
   public final Matrix4f B() {
      return U;
   }

   @NotNull
   public final int[] k() {
      return H;
   }

   public final void V(long var1, @NotNull int[] var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(29879, 2860040182090249636L ^ var1));
      H = var3;
   }

   public final float u() {
      return A;
   }

   public final void r(float var1) {
      A = var1;
   }

   @NotNull
   public final ArrayDeque E() {
      return P;
   }

   public final void Q(int var1, short var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      boolean flag = xm.a<"m">(4879660995728844304L, i);

      while (true) {
         boolean flag1;
         if (!P.isEmpty()) {
            try {
               flag1 = true;
               if (var3 > 0 && !flag) {
               }
            } catch (IllegalArgumentException illegalargumentexception) {
               throw xm.a<"m">(illegalargumentexception, 4830704668391418957L, i);
            }
         } else {
            flag1 = false;
         }

         try {
            if (var3 >= 0) {
               if (!flag1) {
                  break;
               }

               ((GpuBuffer)P.removeFirst()).close();
               flag1 = flag;
            }

            if (!flag1) {
               continue;
            }
         } catch (IllegalArgumentException illegalargumentexception1) {
            throw xm.a<"m">(illegalargumentexception1, 4830704668391418957L, i);
         }

         if (var1 > 0) {
         }
         break;
      }
   }

   @Flow
   private final void J(TickEvent var1) {
      long i = a ^ 108827644311881L;
      long jx = i ^ 72133195754646L;
      long k = i ^ 10210511796420L;
      boolean flag3 = xm.a<"m">(8756161848313846828L, i);
      int l = lz.B(jx).getWindow().getGuiScale();
      boolean flag = flag3;
      if (l != m) {
         Iterable iterable = s6.E();
         boolean flag1 = false;

         for (Object object : iterable) {
            k4 k4 = (k4)object;
            boolean flag2 = false;

            try {
               k4.close();
               k4.m(k);
               if (flag || flag) {
                  break;
               }
            } catch (IllegalArgumentException illegalargumentexception) {
               throw xm.a<"m">(illegalargumentexception, 8734229345551685233L, i);
            }
         }

         m = l;
      }
   }

   @Flow
   private final void R(Release2DEvent var1) {
      long i = a ^ 133915843063938L;
      long i1 = i ^ 14391594856964L;
      int jx = (int)((i ^ 14391594856964L) >>> 32);
      int k = (int)((i ^ 14391594856964L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      this.Q(jx, (short)k, l);
   }

   @Flow(
      priority = 20
   )
   private final void z(Render2DEvent var1) {
      long i = a ^ 52676734644786L;
      long jx = i ^ 124306422759519L;
      qa.c.T(jx);
      Iterable iterable = Y;
      boolean flag3 = xm.a<"m">(-5566911461069687031L, i);
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();
      boolean flag = flag3;

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            Function0 function0 = (Function0)object;
            boolean flag2 = false;

            try {
               function0.invoke();
               if (!flag) {
                  break;
               }

               if (flag) {
                  continue;
               }
            } catch (IllegalArgumentException illegalargumentexception) {
               throw xm.a<"m">(illegalargumentexception, -5598684333780214518L, i);
            }
         }

         Y.clear();
         break;
      }
   }

   @Flow
   private final void V(RenderScreenEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   @Flow
   private final void i(FlipFrameEvent var1) {
      so.D.J().endFrame();
      h7.k.d().endFrame();
      cm.K.Q().endFrame();
      fr.i.B().endFrame();
      nf.M.R().endFrame();
      qk.w.X().endFrame();
      s5.H.h().endFrame();
      w9.C.d().endFrame();
      u8.j.o().endFrame();
   }

   public final void W(@NotNull wg param1, float param2, float param3, long param4, float param6, float param7, @NotNull Color[] param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   public final void x(
      byte param1, @NotNull Matrix3x2fStack param2, float param3, float param4, long param5, float param7, float param8, @NotNull Color[] param9
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   public final void e(@Nullable Matrix3x2fStack var1, float var2, float var3, long var4, float var6, float var7, @NotNull Color var8) {
      var4 = a ^ var4;
      long i = (var4 ^ 73592778018284L) >>> 16;
      int jx = (int)((var4 ^ 73592778018284L) << 48 >>> 48);
      long k = var4 ^ 114681397118374L;
      long l = var4 ^ 94006350114338L;
      long l1 = var4 ^ 1381397772034L;
      int i1 = (int)((var4 ^ 1381397772034L) >>> 56);
      int j1 = (int)((var4 ^ 1381397772034L) << 8 >>> 32);
      int k1 = (int)(l1 << 40 >>> 40);
      Intrinsics.checkNotNullParameter(var8, "c");
      VertexFormat vertexformat1 = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"f">(7569, 3433918505838458909L ^ var4));
      VertexFormat vertexformat = vertexformat1;
      wg.P(
         wg.e(
               wg.e(
                     wg.e(
                           wg.e(
                                 wg.e(
                                       wg.e(
                                             wg.e(
                                                   wg.e(new wg((byte)i1, j1, k1, vertexformat, 4, true), i, var2, var3, 0.0F, 4, null, (short)jx).q(var8, l),
                                                   i,
                                                   var2,
                                                   var3 + var7,
                                                   0.0F,
                                                   4,
                                                   null,
                                                   (short)jx
                                                )
                                                .q(var8, l),
                                             i,
                                             var2,
                                             var3 + var7,
                                             0.0F,
                                             4,
                                             null,
                                             (short)jx
                                          )
                                          .q(var8, l),
                                       i,
                                       var2 + var6,
                                       var3 + var7,
                                       0.0F,
                                       4,
                                       null,
                                       (short)jx
                                    )
                                    .q(var8, l),
                                 i,
                                 var2 + var6,
                                 var3 + var7,
                                 0.0F,
                                 4,
                                 null,
                                 (short)jx
                              )
                              .q(var8, l),
                           i,
                           var2 + var6,
                           var3,
                           0.0F,
                           4,
                           null,
                           (short)jx
                        )
                        .q(var8, l),
                     i,
                     var2 + var6,
                     var3,
                     0.0F,
                     4,
                     null,
                     (short)jx
                  )
                  .q(var8, l),
               i,
               var2,
               var3,
               0.0F,
               4,
               null,
               (short)jx
            )
            .q(var8, l),
         l0.f.T(),
         null,
         null,
         null,
         new Matrix3x2f((Matrix3x2fc)var1),
         null,
         null,
         b<"x">(28296, 7515363057488011828L ^ var4),
         null,
         k
      );
   }

   public final void F(int var1, @NotNull GuiGraphicsExtractor var2, int var3, @NotNull _z var4, byte var5) {
      long i = ((long)var1 << 32 | (long)var3 << 40 >>> 32 | (long)var5 << 56 >>> 56) ^ a;
      long jx = i ^ 96887671645222L;
      Intrinsics.checkNotNullParameter(var2, a<"f">(22674, 6630522829495551660L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"f">(20020, 7301803929101684757L ^ i));
      Vector2f vector2f = new Vector2f();
      Vector2f vector2f1 = new Vector2f();
      boolean flag1 = xm.a<"m">(-8911144632525405726L, i);
      var2.pose().transformPosition(var4.M(), var4.c(), vector2f);
      boolean flag = flag1;

      label27: {
         ScreenRectangle screenrectangle;
         try {
            var2.pose().transformPosition(var4.b(), var4.m(), vector2f1);
            var2.enableScissor((int)var4.M(), (int)var4.c(), (int)var4.b(), (int)var4.m());
            if (!flag) {
               return;
            }

            ha = ha.l;
            screenrectangle = ((GuiGraphicsAccessor)var2).getScissorStack().peek();
            if (screenrectangle == null) {
               break label27;
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, -8888310247074141215L, i);
         }

         ha.x(screenrectangle, jx);
         return;
      }

      String sx = a<"f">(14176, 6470133597277268346L ^ i);
      throw new IllegalArgumentException(sx.toString());
   }

   public final void X(@NotNull GuiGraphicsExtractor var1, long var2) {
      var2 = a ^ var2;
      long l = var2 ^ 100564400081288L;
      int i = (int)((var2 ^ 100564400081288L) >>> 32);
      int jx = (int)((var2 ^ 100564400081288L) << 32 >>> 40);
      int k = (int)(l << 56 >>> 56);
      Intrinsics.checkNotNullParameter(var1, a<"f">(14683, 2460939225576979483L ^ var2));
      var1.disableScissor();
      ha.l.h(i, jx, (byte)k);
   }

   private final void p(wg var1, float var2, float var3, float var4, float var5, Color var6, long var7) {
      var7 = a ^ var7;
      long i1 = var7 ^ 58239147026195L;
      int i = (int)((var7 ^ 58239147026195L) >>> 32);
      int jx = (int)((var7 ^ 58239147026195L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      long l = var7 ^ 84985702955531L;
      var1.L(var2, var3, i, jx, 0.0F, (char)k).q(var6, l);
      var1.L(var2, var5, i, jx, 0.0F, (char)k).q(var6, l);
      var1.L(var4, var5, i, jx, 0.0F, (char)k).q(var6, l);
      var1.L(var4, var3, i, jx, 0.0F, (char)k).q(var6, l);
   }

   public final void E(
      @NotNull Matrix3x2f var1,
      @NotNull Identifier var2,
      float var3,
      float var4,
      float var5,
      float var6,
      @NotNull Color var7,
      @NotNull Color var8,
      @NotNull Color var9,
      @NotNull Color var10,
      long var11,
      float var13,
      float var14,
      float var15,
      float var16,
      boolean var17
   ) {
      var11 = a ^ var11;
      long i = var11 ^ 20296739959941L;
      long jx = (var11 ^ 9853010334700L) >>> 16;
      int k = (int)((var11 ^ 9853010334700L) << 48 >>> 48);
      long l = var11 ^ 90564281577174L;
      long i1 = var11 ^ 70356211207692L;
      long j1 = var11 ^ 37752321743782L;
      long k1 = var11 ^ 34528270807074L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(26485, 8641677552114392269L ^ var11));
      Intrinsics.checkNotNullParameter(var2, a<"f">(933, 3123758144082163762L ^ var11));
      Intrinsics.checkNotNullParameter(var7, a<"f">(11163, 6393609193516371981L ^ var11));
      Intrinsics.checkNotNullParameter(var8, a<"f">(13865, 598733466768215478L ^ var11));
      Intrinsics.checkNotNullParameter(var9, a<"f">(24507, 3306622673410417705L ^ var11));
      Intrinsics.checkNotNullParameter(var10, a<"f">(6582, 7005471608710275621L ^ var11));
      GpuTextureView gputextureview1 = lz.B(i).getTextureManager().getTexture(var2).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"f">(32356, 5556043746104722917L ^ var11));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"f">(27033, 4117293255509365290L ^ var11));
      wg wg = new wg(vertexformat, 0, false, b<"x">(298, 720030512606368671L ^ var11), i1, null);

      RenderPipeline renderpipeline;
      label17: {
         try {
            wg.e(wg, jx, var3 + 0, var4 + var6, 0.0F, 4, null, (short)k).J(l, var13, var16).q(var7, k1);
            wg.e(wg, jx, var3 + var5, var4 + var6, 0.0F, 4, null, (short)k).J(l, var15, var16).q(var8, k1);
            wg.e(wg, jx, var3 + var5, var4 + 0, 0.0F, 4, null, (short)k).J(l, var15, var14).q(var9, k1);
            wg.e(wg, jx, var3 + 0, var4 + 0, 0.0F, 4, null, (short)k).J(l, var13, var14).q(var10, k1);
            wgx = wg;
            if (var17) {
               renderpipeline = l0.f.r();
               break label17;
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, -6834946086988329374L, var11);
         }

         renderpipeline = l0.f.s();
      }

      RenderTarget rendertarget = lz.B(i).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, a<"f">(28359, 7553394280951338323L ^ var11));
      wg.P(
         wgx,
         renderpipeline,
         rendertarget,
         null,
         null,
         var1,
         MapsKt.mapOf(TuplesKt.to(a<"f">(18038, 4478607398992379331L ^ var11), gputextureview)),
         null,
         b<"x">(23646, 8409902322467835642L ^ var11),
         null,
         j1
      );
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   public static void B(
      sf var0,
      Matrix3x2f var1,
      Identifier var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      Color var8,
      Color var9,
      long var10,
      Color var12,
      float var13,
      float var14,
      float var15,
      float var16,
      boolean var17,
      int var18,
      Object var19
   ) {
      var10 = a ^ var10;
      long i = var10 ^ 20718262912865L;
      boolean flag = xm.a<"m">(-1799928237833026899L, var10);

      int jx;
      label205: {
         label204: {
            try {
               jx = var18 & b<"x">(20593, 385875119382905973L ^ var10);
               if (flag) {
                  break label205;
               }

               if (jx == 0) {
                  break label204;
               }
            } catch (IllegalArgumentException illegalargumentexception15) {
               throw xm.a<"m">(illegalargumentexception15, -1749847112130950928L, var10);
            }

            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"f">(7371, 5734040839635001847L ^ var10));
            var7 = color;
         }

         jx = var18 & b<"x">(23589, 8943015453454452745L ^ var10);
      }

      boolean flag1;
      label196: {
         label195: {
            label194: {
               try {
                  flag1 = flag;
                  if (var10 <= 0L) {
                     break label196;
                  }

                  if (flag) {
                     break label195;
                  }

                  if (jx == 0) {
                     break label194;
                  }
               } catch (IllegalArgumentException illegalargumentexception14) {
                  throw xm.a<"m">(illegalargumentexception14, -1749847112130950928L, var10);
               }

               var8 = var7;
            }

            jx = var18 & b<"x">(28975, 8419328146017674502L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception6) {
            throw xm.a<"m">(illegalargumentexception6, -1749847112130950928L, var10);
         }
      }

      label183: {
         label182: {
            label181: {
               try {
                  if (var10 < 0L) {
                     break label183;
                  }

                  if (flag1) {
                     break label182;
                  }

                  if (jx == 0) {
                     break label181;
                  }
               } catch (IllegalArgumentException illegalargumentexception13) {
                  throw xm.a<"m">(illegalargumentexception13, -1749847112130950928L, var10);
               }

               var9 = var8;
            }

            jx = var18 & b<"x">(1173, 626488682222850219L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception5) {
            throw xm.a<"m">(illegalargumentexception5, -1749847112130950928L, var10);
         }
      }

      label170: {
         label169: {
            label168: {
               try {
                  if (var10 < 0L) {
                     break label170;
                  }

                  if (flag1) {
                     break label169;
                  }

                  if (jx == 0) {
                     break label168;
                  }
               } catch (IllegalArgumentException illegalargumentexception12) {
                  throw xm.a<"m">(illegalargumentexception12, -1749847112130950928L, var10);
               }

               var12 = var9;
            }

            jx = var18 & b<"x">(637, 3219882676357043797L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception4) {
            throw xm.a<"m">(illegalargumentexception4, -1749847112130950928L, var10);
         }
      }

      label157: {
         label156: {
            label155: {
               try {
                  if (var10 < 0L) {
                     break label157;
                  }

                  if (flag1) {
                     break label156;
                  }

                  if (jx == 0) {
                     break label155;
                  }
               } catch (IllegalArgumentException illegalargumentexception11) {
                  throw xm.a<"m">(illegalargumentexception11, -1749847112130950928L, var10);
               }

               var13 = 0.0F;
            }

            jx = var18 & b<"x">(14820, 2169709544635772357L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception3) {
            throw xm.a<"m">(illegalargumentexception3, -1749847112130950928L, var10);
         }
      }

      label144: {
         label143: {
            label142: {
               try {
                  if (var10 <= 0L) {
                     break label144;
                  }

                  if (flag1) {
                     break label143;
                  }

                  if (jx == 0) {
                     break label142;
                  }
               } catch (IllegalArgumentException illegalargumentexception10) {
                  throw xm.a<"m">(illegalargumentexception10, -1749847112130950928L, var10);
               }

               var14 = 0.0F;
            }

            jx = var18 & b<"x">(24608, 5511593335887983632L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception2) {
            throw xm.a<"m">(illegalargumentexception2, -1749847112130950928L, var10);
         }
      }

      label131: {
         label130: {
            label129: {
               try {
                  if (var10 <= 0L) {
                     break label131;
                  }

                  if (flag1) {
                     break label130;
                  }

                  if (jx == 0) {
                     break label129;
                  }
               } catch (IllegalArgumentException illegalargumentexception9) {
                  throw xm.a<"m">(illegalargumentexception9, -1749847112130950928L, var10);
               }

               var15 = 1.0F;
            }

            jx = var18 & b<"x">(7659, 7607529149343959507L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception1) {
            throw xm.a<"m">(illegalargumentexception1, -1749847112130950928L, var10);
         }
      }

      label118: {
         label117: {
            label116: {
               try {
                  if (var10 <= 0L) {
                     break label118;
                  }

                  if (flag1) {
                     break label117;
                  }

                  if (jx == 0) {
                     break label116;
                  }
               } catch (IllegalArgumentException illegalargumentexception8) {
                  throw xm.a<"m">(illegalargumentexception8, -1749847112130950928L, var10);
               }

               var16 = 1.0F;
            }

            jx = var18 & b<"x">(31666, 2435925482223628176L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, -1749847112130950928L, var10);
         }
      }

      label105: {
         label104: {
            try {
               if (flag1) {
                  break label104;
               }

               if (jx == 0) {
                  break label105;
               }
            } catch (IllegalArgumentException illegalargumentexception7) {
               throw xm.a<"m">(illegalargumentexception7, -1749847112130950928L, var10);
            }

            jx = 0;
         }

         var17 = jx;
      }

      var0.E(var1, var2, var3, var4, var5, var6, var7, var8, var9, var12, i, var13, var14, var15, var16, (boolean)var17);
   }

   public final void a(
      @NotNull wg var1,
      float var2,
      float var3,
      float var4,
      float var5,
      @NotNull Color var6,
      @NotNull Color var7,
      @NotNull Color var8,
      long var9,
      @NotNull Color var11,
      float var12,
      float var13,
      float var14,
      float var15
   ) {
      var9 = a ^ var9;
      long i = (var9 ^ 125334800838745L) >>> 16;
      int jx = (int)((var9 ^ 125334800838745L) << 48 >>> 48);
      long k = var9 ^ 47648345378147L;
      long l = var9 ^ 112617804174231L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(11145, 521313969676481415L ^ var9));
      Intrinsics.checkNotNullParameter(var6, a<"f">(22316, 260336016663842621L ^ var9));
      Intrinsics.checkNotNullParameter(var7, a<"f">(25892, 2852720641749663019L ^ var9));
      Intrinsics.checkNotNullParameter(var8, a<"f">(13315, 5111615355371711504L ^ var9));
      Intrinsics.checkNotNullParameter(var11, a<"f">(2729, 4168079307295216308L ^ var9));
      wg.e(var1, i, var2 + 0, var3 + var5, 0.0F, 4, null, (short)jx).J(k, var12, var15).q(var6, l);
      wg.e(var1, i, var2 + var4, var3 + var5, 0.0F, 4, null, (short)jx).J(k, var14, var15).q(var7, l);
      wg.e(var1, i, var2 + var4, var3 + 0, 0.0F, 4, null, (short)jx).J(k, var14, var13).q(var8, l);
      wg.e(var1, i, var2 + 0, var3 + 0, 0.0F, 4, null, (short)jx).J(k, var12, var13).q(var11, l);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   public static void C(
      sf var0,
      wg var1,
      float var2,
      float var3,
      float var4,
      char var5,
      float var6,
      Color var7,
      Color var8,
      short var9,
      Color var10,
      int var11,
      Color var12,
      float var13,
      float var14,
      float var15,
      float var16,
      int var17,
      Object var18
   ) {
      long i = ((long)var5 << 48 | (long)var9 << 48 >>> 16 | (long)var11 << 32 >>> 32) ^ a;
      long jx = i ^ 4104018951131L;
      boolean flag = xm.a<"m">(8668025149178265084L, i);

      int k;
      label161: {
         label160: {
            try {
               k = var17 & b<"x">(21010, 329265833091160344L ^ i);
               if (!flag) {
                  break label161;
               }

               if (k == 0) {
                  break label160;
               }
            } catch (IllegalArgumentException illegalargumentexception11) {
               throw xm.a<"m">(illegalargumentexception11, 8698741391233357823L, i);
            }

            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"f">(8434, 7391446367699256041L ^ i));
            var7 = color;
         }

         k = var17 & b<"x">(6355, 2467975149549425651L ^ i);
      }

      boolean flag1;
      label152: {
         label151: {
            label150: {
               try {
                  flag1 = flag;
                  if (var11 < 0) {
                     break label152;
                  }

                  if (!flag) {
                     break label151;
                  }

                  if (k == 0) {
                     break label150;
                  }
               } catch (IllegalArgumentException illegalargumentexception10) {
                  throw xm.a<"m">(illegalargumentexception10, 8698741391233357823L, i);
               }

               var8 = var7;
            }

            k = var17 & b<"x">(13232, 5003407883614369933L ^ i);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception4) {
            throw xm.a<"m">(illegalargumentexception4, 8698741391233357823L, i);
         }
      }

      label139: {
         label138: {
            label137: {
               try {
                  if (var9 <= 0) {
                     break label139;
                  }

                  if (!flag1) {
                     break label138;
                  }

                  if (k == 0) {
                     break label137;
                  }
               } catch (IllegalArgumentException illegalargumentexception9) {
                  throw xm.a<"m">(illegalargumentexception9, 8698741391233357823L, i);
               }

               var10 = var8;
            }

            k = var17 & b<"x">(27424, 5920130536795987970L ^ i);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception3) {
            throw xm.a<"m">(illegalargumentexception3, 8698741391233357823L, i);
         }
      }

      label126: {
         label125: {
            label124: {
               try {
                  if (var5 < 0) {
                     break label126;
                  }

                  if (!flag1) {
                     break label125;
                  }

                  if (k == 0) {
                     break label124;
                  }
               } catch (IllegalArgumentException illegalargumentexception8) {
                  throw xm.a<"m">(illegalargumentexception8, 8698741391233357823L, i);
               }

               var12 = var10;
            }

            k = var17 & b<"x">(3224, 5602700129064191924L ^ i);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception2) {
            throw xm.a<"m">(illegalargumentexception2, 8698741391233357823L, i);
         }
      }

      label113: {
         label112: {
            label111: {
               try {
                  if (var11 < 0) {
                     break label113;
                  }

                  if (!flag1) {
                     break label112;
                  }

                  if (k == 0) {
                     break label111;
                  }
               } catch (IllegalArgumentException illegalargumentexception7) {
                  throw xm.a<"m">(illegalargumentexception7, 8698741391233357823L, i);
               }

               var13 = 0.0F;
            }

            k = var17 & b<"x">(14866, 6703146929600377121L ^ i);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception1) {
            throw xm.a<"m">(illegalargumentexception1, 8698741391233357823L, i);
         }
      }

      label100: {
         label99: {
            label98: {
               try {
                  if (var11 <= 0) {
                     break label100;
                  }

                  if (!flag1) {
                     break label99;
                  }

                  if (k == 0) {
                     break label98;
                  }
               } catch (IllegalArgumentException illegalargumentexception6) {
                  throw xm.a<"m">(illegalargumentexception6, 8698741391233357823L, i);
               }

               var14 = 0.0F;
            }

            k = var17 & b<"x">(11010, 4123712423248044090L ^ i);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, 8698741391233357823L, i);
         }
      }

      label87: {
         label86: {
            try {
               if (!flag1) {
                  break label87;
               }

               if (k == 0) {
                  break label86;
               }
            } catch (IllegalArgumentException illegalargumentexception5) {
               throw xm.a<"m">(illegalargumentexception5, 8698741391233357823L, i);
            }

            var15 = 1.0F;
         }

         k = var17 & b<"x">(12841, 3986682279542077708L ^ i);
      }

      if (k != 0) {
         var16 = 1.0F;
      }

      var0.a(var1, var2, var3, var4, var6, var7, var8, var10, jx, var12, var13, var14, var15, var16);
   }

   public final void L(
      @NotNull Matrix4f var1,
      @NotNull Identifier var2,
      float var3,
      float var4,
      float var5,
      float var6,
      @NotNull Color var7,
      @NotNull Color var8,
      @NotNull Color var9,
      @NotNull Color var10,
      boolean var11,
      float var12,
      float var13,
      float var14,
      int var15,
      int var16,
      float var17,
      short var18
   ) {
      long i = ((long)var15 << 32 | (long)var16 << 48 >>> 32 | (long)var18 << 48 >>> 48) ^ a;
      long jx = i ^ 65470970942479L;
      long k = (i ^ 36318295929702L) >>> 16;
      int l = (int)((i ^ 36318295929702L) << 48 >>> 48);
      long i1 = i ^ 135928028581468L;
      long j1 = i ^ 24202190319238L;
      long k1 = i ^ 12833156037420L;
      long l1 = i ^ 60031485481128L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(26485, 8641649076178271303L ^ i));
      Intrinsics.checkNotNullParameter(var2, a<"f">(29392, 3881627129393785290L ^ i));
      Intrinsics.checkNotNullParameter(var7, a<"f">(22316, 260283881206680578L ^ i));
      Intrinsics.checkNotNullParameter(var8, a<"f">(25892, 2852668327816412692L ^ i));
      Intrinsics.checkNotNullParameter(var9, a<"f">(13315, 5111669004761853743L ^ i));
      Intrinsics.checkNotNullParameter(var10, a<"f">(2729, 4167992386662977931L ^ i));
      float fx = var6 / 2.0F;
      float f1 = var5 / 2.0F;
      GpuTextureView gputextureview1 = lz.B(jx).getTextureManager().getTexture(var2).getTextureView();
      Intrinsics.checkNotNullExpressionValue(gputextureview1, a<"f">(4986, 7192139308038441041L ^ i));
      GpuTextureView gputextureview = gputextureview1;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_TEX_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_TEX_COLOR, a<"f">(5370, 5534386779293306817L ^ i));
      wg wgx = new wg(vertexformat, 0, false, b<"x">(3102, 2076013127372586528L ^ i), j1, null);

      RenderPipeline renderpipeline;
      label17: {
         try {
            wg.e(wgx, k, var3 - fx, var4 + fx, 0.0F, 4, null, (short)l).J(i1, var12, var17).q(var7, l1);
            wg.e(wgx, k, var3 + f1, var4 + fx, 0.0F, 4, null, (short)l).J(i1, var14, var17).q(var8, l1);
            wg.e(wgx, k, var3 + f1, var4 - fx, 0.0F, 4, null, (short)l).J(i1, var14, var13).q(var9, l1);
            wg.e(wgx, k, var3 - f1, var4 - fx, 0.0F, 4, null, (short)l).J(i1, var12, var13).q(var10, l1);
            wg = wgx;
            if (var11) {
               renderpipeline = l0.f.r();
               break label17;
            }
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, 4733086675697381096L, i);
         }

         renderpipeline = l0.f.s();
      }

      RenderTarget rendertarget = lz.B(jx).gameRenderer.mainRenderTarget();
      Intrinsics.checkNotNullExpressionValue(rendertarget, a<"f">(20167, 7139575943473796559L ^ i));
      wg.P(
         wg,
         renderpipeline,
         rendertarget,
         null,
         var1,
         (Matrix3x2f)(new Matrix3x2fStack()),
         MapsKt.mapOf(TuplesKt.to(a<"f">(11148, 5673481207048859805L ^ i), gputextureview)),
         null,
         b<"x">(3815, 226947739661122752L ^ i),
         null,
         k1
      );
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   public static void H(
      sf var0,
      Matrix4f var1,
      Identifier var2,
      float var3,
      float var4,
      float var5,
      float var6,
      Color var7,
      Color var8,
      Color var9,
      long var10,
      Color var12,
      boolean var13,
      float var14,
      float var15,
      float var16,
      float var17,
      int var18,
      Object var19
   ) {
      var10 = a ^ var10;
      long i1 = var10 ^ 74141953693303L;
      int i = (int)((var10 ^ 74141953693303L) >>> 32);
      int jx = (int)((var10 ^ 74141953693303L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      boolean flag = xm.a<"m">(-7577285677922659473L, var10);

      int l;
      label185: {
         label184: {
            try {
               l = var18 & b<"x">(6355, 2467992878015413600L ^ var10);
               if (!flag) {
                  break label185;
               }

               if (l == 0) {
                  break label184;
               }
            } catch (IllegalArgumentException illegalargumentexception13) {
               throw xm.a<"m">(illegalargumentexception13, -7625945375037425300L, var10);
            }

            Color color = Color.WHITE;
            Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"f">(8434, 7391428914079280250L ^ var10));
            var7 = color;
         }

         l = var18 & b<"x">(13232, 5003425341630764574L ^ var10);
      }

      label176: {
         label175: {
            label174: {
               try {
                  flag1 = flag;
                  if (var10 < 0L) {
                     break label176;
                  }

                  if (!flag) {
                     break label175;
                  }

                  if (l == 0) {
                     break label174;
                  }
               } catch (IllegalArgumentException illegalargumentexception12) {
                  throw xm.a<"m">(illegalargumentexception12, -7625945375037425300L, var10);
               }

               var8 = var7;
            }

            l = var18 & b<"x">(27424, 5920148267408363153L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception5) {
            throw xm.a<"m">(illegalargumentexception5, -7625945375037425300L, var10);
         }
      }

      label163: {
         label162: {
            label161: {
               try {
                  if (var10 < 0L) {
                     break label163;
                  }

                  if (!flag1) {
                     break label162;
                  }

                  if (l == 0) {
                     break label161;
                  }
               } catch (IllegalArgumentException illegalargumentexception11) {
                  throw xm.a<"m">(illegalargumentexception11, -7625945375037425300L, var10);
               }

               var9 = var8;
            }

            l = var18 & b<"x">(3224, 5602717861824424231L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception4) {
            throw xm.a<"m">(illegalargumentexception4, -7625945375037425300L, var10);
         }
      }

      label150: {
         label149: {
            label148: {
               try {
                  if (var10 < 0L) {
                     break label150;
                  }

                  if (!flag1) {
                     break label149;
                  }

                  if (l == 0) {
                     break label148;
                  }
               } catch (IllegalArgumentException illegalargumentexception10) {
                  throw xm.a<"m">(illegalargumentexception10, -7625945375037425300L, var10);
               }

               var12 = var9;
            }

            l = var18 & b<"x">(14866, 6703129478160932786L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception3) {
            throw xm.a<"m">(illegalargumentexception3, -7625945375037425300L, var10);
         }
      }

      label137: {
         label136: {
            label135: {
               try {
                  if (var10 < 0L) {
                     break label137;
                  }

                  if (!flag1) {
                     break label136;
                  }

                  if (l == 0) {
                     break label135;
                  }
               } catch (IllegalArgumentException illegalargumentexception9) {
                  throw xm.a<"m">(illegalargumentexception9, -7625945375037425300L, var10);
               }

               var13 = false;
            }

            l = var18 & b<"x">(11010, 4123694967346384553L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception2) {
            throw xm.a<"m">(illegalargumentexception2, -7625945375037425300L, var10);
         }
      }

      label124: {
         label123: {
            label122: {
               try {
                  if (var10 < 0L) {
                     break label124;
                  }

                  if (!flag1) {
                     break label123;
                  }

                  if (l == 0) {
                     break label122;
                  }
               } catch (IllegalArgumentException illegalargumentexception8) {
                  throw xm.a<"m">(illegalargumentexception8, -7625945375037425300L, var10);
               }

               var14 = 0.0F;
            }

            l = var18 & b<"x">(12841, 3986699737592813471L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception1) {
            throw xm.a<"m">(illegalargumentexception1, -7625945375037425300L, var10);
         }
      }

      label111: {
         label110: {
            label109: {
               try {
                  if (var10 <= 0L) {
                     break label111;
                  }

                  if (!flag1) {
                     break label110;
                  }

                  if (l == 0) {
                     break label109;
                  }
               } catch (IllegalArgumentException illegalargumentexception7) {
                  throw xm.a<"m">(illegalargumentexception7, -7625945375037425300L, var10);
               }

               var15 = 0.0F;
            }

            l = var18 & b<"x">(13511, 6778974980887826814L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (IllegalArgumentException illegalargumentexception) {
            throw xm.a<"m">(illegalargumentexception, -7625945375037425300L, var10);
         }
      }

      label98: {
         label97: {
            try {
               if (!flag1) {
                  break label98;
               }

               if (l == 0) {
                  break label97;
               }
            } catch (IllegalArgumentException illegalargumentexception6) {
               throw xm.a<"m">(illegalargumentexception6, -7625945375037425300L, var10);
            }

            var16 = 1.0F;
         }

         l = var18 & b<"x">(10285, 5889060979227676042L ^ var10);
      }

      if (l != 0) {
         var17 = 1.0F;
      }

      var0.L(var1, var2, var3, var4, var5, var6, var7, var8, var9, var12, var13, var14, var15, var16, i, jx, var17, (short)k);
   }

   public final void s(@NotNull Matrix3x2fStack var1, float var2, float var3, long var4, float var6, float var7, @NotNull Color var8, @NotNull Color var9) {
      var4 = a ^ var4;
      long i = (var4 ^ 62736074395171L) >>> 16;
      int jx = (int)((var4 ^ 62736074395171L) << 48 >>> 48);
      long k = var4 ^ 15418407883715L;
      long l = var4 ^ 21634051835497L;
      long i1 = var4 ^ 51263808171501L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(26485, 8641657862042239234L ^ var4));
      Intrinsics.checkNotNullParameter(var8, a<"f">(30755, 5134219672634285693L ^ var4));
      Intrinsics.checkNotNullParameter(var9, a<"f">(25892, 2852659536593699665L ^ var4));
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"f">(21200, 6612330781526914207L ^ var4));
      wg.P(
         wg.e(wg.e(new wg(vertexformat, 0, true, 2, k, null), i, var2, var3, 0.0F, 4, null, (short)jx).q(var8, i1), i, var6, var7, 0.0F, 4, null, (short)jx)
            .q(var9, i1),
         l0.f.T(),
         null,
         null,
         null,
         new Matrix3x2f((Matrix3x2fc)var1),
         null,
         null,
         b<"x">(16794, 5797058728403078900L ^ var4),
         null,
         l
      );
   }

   public static void E(
      long var0, sf var2, Matrix3x2fStack var3, float var4, float var5, float var6, float var7, Color var8, Color var9, int var10, Object var11
   ) {
      var0 = a ^ var0;
      long i = var0 ^ 86166003366873L;
      if ((var10 & b<"x">(6355, 2467980585022631307L ^ var0)) != 0) {
         var9 = var8;
      }

      var2.s(var3, var4, var5, i, var6, var7, var8, var9);
   }

   private final int E(int var1, int var2, float var3) {
      return MathKt.roundToInt(var1 + (var2 - var1) * var3);
   }

   public final double Y(double var1, double var3, float var5) {
      return var1 + (var3 - var1) * var5;
   }

   public final double v(double var1, double var3, double var5) {
      return var1 + (var3 - var1) * var5;
   }

   public final float E(float var1, float var2, float var3) {
      return var1 + (var2 - var1) * var3;
   }

   @NotNull
   public final Vec3 m(long param1, @NotNull Vec3 param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   public final void C(long var1, @NotNull PoseStack var3, @NotNull ItemStack var4) {
      var1 = a ^ var1;
      long i = var1 ^ 41127516392681L;
      long jx = var1 ^ 5890808073145L;
      boolean flag1 = xm.a<"m">(-2401713764705191165L, var1);
      Intrinsics.checkNotNullParameter(var3, a<"f">(8051, 4936916801933106124L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"f">(23164, 7787716710085172970L ^ var1));
      boolean flag = flag1;

      label31: {
         label36: {
            try {
               if (flag) {
                  break label36;
               }

               if (var4.isEmpty()) {
                  return;
               }
            } catch (Throwable throwable2) {
               throw xm.a<"m">(throwable2, -2442794256157298338L, var1);
            }

            var3.pushPose();
            var3.translate(8.0F, 8.0F, 150.0F);

            try {
               var3.scale(16.0F, -16.0F, 16.0F);
            } catch (Throwable throwable1) {
               break label31;
            }
         }

         try {
            ItemStackRenderState itemstackrenderstate = new ItemStackRenderState();
            lz.B(jx).getItemModelResolver().updateForTopItem(itemstackrenderstate, var4, ItemDisplayContext.GUI, (Level)lz.M(i), null, 0);
            itemstackrenderstate.submit(var3, (SubmitNodeCollector)R, b<"x">(28275, 7617162787130131453L ^ var1), OverlayTexture.NO_OVERLAY, 0);
         } catch (Throwable throwable) {
         }
      }

      var3.popPose();
   }

   public final void F(@NotNull Identifier var1, long var2, @NotNull BufferedImage var4) {
      var2 = a ^ var2;
      long i = var2 ^ 48471343424059L;
      long jx = var2 ^ 72839992519597L;
      long j1 = var2 ^ 76233038499083L;
      int k = (int)((var2 ^ 76233038499083L) >>> 48);
      int l = (int)((var2 ^ 76233038499083L) << 16 >>> 32);
      int i1 = (int)(j1 << 48 >>> 48);

      try {
         Intrinsics.checkNotNullParameter(var1, "i");
         Intrinsics.checkNotNullParameter(var4, a<"f">(27554, 8908566635591993011L ^ var2));
         if (RenderSystem.isOnRenderThread()) {
            lz.B(i).getTextureManager().register(var1, (AbstractTexture)this.a(var4, jx));
            return;
         }
      } catch (IllegalArgumentException illegalargumentexception) {
         throw xm.a<"m">(illegalargumentexception, -604789810777810724L, var2);
      }

      this.Z(sf::N, (char)k, l, (short)i1);
   }

   public final boolean Z(@NotNull Function0 var1, char var2, int var3, short var4) {
      long i = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"f">(10802, 8302638071817767876L ^ i));
      return Y.add(var1);
   }

   @NotNull
   public final DynamicTexture a(@NotNull BufferedImage var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(220, 330302967688071072L ^ var2));
      int i = var1.getWidth();
      int jx = var1.getHeight();
      NativeImage nativeimage = new NativeImage(Format.RGBA, i, jx, false);
      long k = ((NativeImageAccessor)nativeimage).getPixels();
      IntBuffer intbuffer1 = MemoryUtil.memIntBuffer(k, nativeimage.getWidth() * nativeimage.getHeight());
      Intrinsics.checkNotNullExpressionValue(intbuffer1, a<"f">(22732, 402352322678742939L ^ var2));
      IntBuffer intbuffer = intbuffer1;
      Object object = null;
      WritableRaster writableraster = var1.getRaster();
      ColorModel colormodel = var1.getColorModel();
      int l = writableraster.getNumBands();
      int i1 = writableraster.getDataBuffer().getDataType();

      label58: {
         label57: {
            label56: {
               label55: {
                  try {
                     switch (i1) {
                        case 0:
                           intbuffer1 = new byte[l];
                           break label58;
                        case 1:
                           break label57;
                        case 2:
                        default:
                           throw new IllegalArgumentException(a<"f">(6579, 8770796684009447110L ^ var2) + i1);
                        case 3:
                           break label56;
                        case 4:
                           break label55;
                        case 5:
                     }
                  } catch (IllegalArgumentException illegalargumentexception) {
                     throw xm.a<"m">(illegalargumentexception, 2145162415773250178L, var2);
                  }

                  intbuffer1 = new double[l];
                  break label58;
               }

               intbuffer1 = new float[l];
               break label58;
            }

            intbuffer1 = new int[l];
            break label58;
         }

         intbuffer1 = new short[l];
      }

      object = intbuffer1;
      int j1 = 0;

      while (j1 < jx) {
         int k1 = 0;

         while (true) {
            if (k1 < i) {
               writableraster.getDataElements(k1, j1, object);
               int l1 = colormodel.getAlpha(object);
               int i2 = colormodel.getRed(object);
               int j2 = colormodel.getGreen(object);
               int k2 = colormodel.getBlue(object);
               int l2 = l1 << b<"x">(3175, 7660520594466726447L ^ var2)
                  | k2 << b<"x">(21859, 7853420037735332661L ^ var2)
                  | j2 << b<"x">(9318, 3752990999381232169L ^ var2)
                  | i2;
               intbuffer.put(l2);
               k1++;
               if (var2 < 0L) {
                  break;
               }

               if (var2 >= 0L) {
                  continue;
               }
            }

            j1++;
            break;
         }

         if (var2 < 0L) {
            break;
         }
      }

      Supplier supplier = sf::l;
      DynamicTexture dynamictexture = new DynamicTexture(supplier, nativeimage);
      dynamictexture.upload();
      return dynamictexture;
   }

   @Nullable
   public final Vector4d H(@NotNull Entity var1, float var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 21573183723183L;
      long jx = var3 ^ 29224247664494L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(14124, 6245129081318783405L ^ var3));
      return this.d(
         this.Y(var1.xo, var1.getX(), this.a(i)),
         jx,
         this.Y(var1.yo, var1.getY(), this.a(i)) + var1.getEyeHeight(var1.getPose()) + var2,
         this.Y(var1.zo, var1.getZ(), this.a(i))
      );
   }

   public static Vector4d l(sf var0, Entity var1, float var2, int var3, Object var4, long var5) {
      var5 = a ^ var5;
      long i = var5 ^ 87432640720120L;
      if ((var3 & 2) != 0) {
         var2 = 0.4F;
      }

      return var0.H(var1, var2, i);
   }

   @Nullable
   public final Vector4d b(@NotNull Vec3 var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 85849935698910L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(13236, 1614894816279820709L ^ var2));
      return this.d(var1.x, i, var1.y, var1.z);
   }

   @Nullable
   public final Vector4d d(double param1, long param3, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   @NotNull
   public final Color x(long var1, @NotNull Color var3, float var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(10976, 8246937264182733615L ^ var1));
      return new Color(var3.getRed(), var3.getGreen(), var3.getBlue(), (int)(255.0F * Math.clamp(var4, 0.0F, 1.0F)));
   }

   @NotNull
   public final Color P(@NotNull Color var1, @NotNull Color var2, float var3, long var4) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var1, a<"f">(24321, 4178478090267342395L ^ var4));
      Intrinsics.checkNotNullParameter(var2, a<"f">(271, 2659674228809623599L ^ var4));
      float fx = Math.clamp(var3, 0.0F, 1.0F);
      return new Color(
         this.E(var1.getRed(), var2.getRed(), fx),
         this.E(var1.getGreen(), var2.getGreen(), fx),
         this.E(var1.getBlue(), var2.getBlue(), fx),
         this.E(var1.getAlpha(), var2.getAlpha(), fx)
      );
   }

   public final float o(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(10976, 8246995737443490051L ^ var1));
      return var3.getRed() / 255.0F;
   }

   public final float z(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(10976, 8246936415709873955L ^ var2));
      return var1.getGreen() / 255.0F;
   }

   public final float Y(short var1, short var2, int var3, @NotNull Color var4) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"f">(10976, 8247068090597247105L ^ i));
      return var4.getBlue() / 255.0F;
   }

   public final float g(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(10976, 8247028745984975993L ^ var1));
      return var3.getAlpha() / 255.0F;
   }

   public final float a(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 94315213035231L;
      return lz.B(i).getDeltaTracker().getGameTimeDeltaPartialTick(true);
   }

   public final float e(float var1, long var2, float var4) {
      var2 = a ^ var2;
      long i = var2 ^ 67294893687559L;
      return this.E(var1, var4, this.a(i));
   }

   public final double w(double var1, int var3, double var4, short var6, short var7) {
      long i = ((long)var3 << 32 | (long)var6 << 48 >>> 32 | (long)var7 << 48 >>> 48) ^ a;
      long jx = i ^ 97380751583938L;
      return this.Y(var1, var4, this.a(jx));
   }

   @NotNull
   public final Vec3[] L(int var1, int var2, @NotNull Entity var3, short var4) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = i ^ 74744478670020L;
      Intrinsics.checkNotNullParameter(var3, a<"f">(28802, 4662173809787965114L ^ i));
      AABB aabb = h3.M.W(jx, var3);
      Vec3[] avec3 = new Vec3[b<"x">(9318, 3752926798797681513L ^ i)];
      avec3[0] = new Vec3(aabb.minX, aabb.minY, aabb.minZ);
      avec3[1] = new Vec3(aabb.minX, aabb.maxY, aabb.minZ);
      avec3[2] = new Vec3(aabb.maxX, aabb.minY, aabb.minZ);
      avec3[3] = new Vec3(aabb.maxX, aabb.maxY, aabb.minZ);
      avec3[4] = new Vec3(aabb.minX, aabb.minY, aabb.maxZ);
      avec3[5] = new Vec3(aabb.minX, aabb.maxY, aabb.maxZ);
      avec3[b<"x">(3102, 2075961583343770378L ^ i)] = new Vec3(aabb.maxX, aabb.minY, aabb.maxZ);
      avec3[b<"x">(19879, 6567102318316378814L ^ i)] = new Vec3(aabb.maxX, aabb.maxY, aabb.maxZ);
      return avec3;
   }

   public final void j(@NotNull wg var1, long var2, float var4, float var5, float var6, float var7, @NotNull Color var8) {
      var2 = a ^ var2;
      long i = var2 ^ 96045461064252L;
      Intrinsics.checkNotNullParameter(var1, a<"f">(13343, 747666996696600141L ^ var2));
      Intrinsics.checkNotNullParameter(var8, a<"f">(23109, 1158725360506871811L ^ var2));
      Color color = Color.BLACK;
      float fx = var4 - 1.0F;
      float f1 = var4 + 0.5F;
      float f2 = var7 + 0.5F;
      Intrinsics.checkNotNull(color);
      this.p(var1, fx, var5, f1, f2, color, i);
      this.p(var1, var4 - 1.0F, var5 - 0.5F, var6 + 0.5F, var5 + 1.0F, color, i);
      this.p(var1, var6 - 1.0F, var5, var6 + 0.5F, var7 + 0.5F, color, i);
      this.p(var1, var4 - 1.0F, var7 - 1.0F, var6 + 0.5F, var7 + 0.5F, color, i);
      this.p(var1, var4 - 0.5F, var5, var4, var7, var8, i);
      this.p(var1, var4, var7 - 0.5F, var6, var7, var8, i);
      this.p(var1, var4 - 0.5F, var5, var6, var5 + 0.5F, var8, i);
      this.p(var1, var6 - 0.5F, var5, var6, var7, var8, i);
   }

   @NotNull
   public final Color v(long var1, int var3, int var4, float var5, float var6) {
      var1 = a ^ var1;
      int i = (int)((lz.S() / var3 + var4) % b<"x">(7680, 8983544681196984426L ^ var1));
      float fx = i / 360.0F;
      Color color = new Color(Color.HSBtoRGB(fx, var5, var6));
      return new Color(color.getRed(), color.getGreen(), color.getBlue(), b<"x">(14624, 128620224373374795L ^ var1));
   }

   @NotNull
   public final Color O(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/sf.txt]
   }

   private final boolean c(long var1) {
      var1 = a ^ var1;
      String sx = RenderSystem.getDevice().getDeviceInfo().vendorName();
      Intrinsics.checkNotNullExpressionValue(sx, a<"f">(19131, 6411166774979003733L ^ var1));
      return StringsKt.contains$default(sx, a<"f">(31743, 4011372253100651529L ^ var1), false, 2, null);
   }

   private static final Unit N(Identifier var0, BufferedImage var1) {
      long i = a ^ 64730719784914L;
      long jx = i ^ 28312208005645L;
      long k = i ^ 131482098865051L;
      lz.B(jx).getTextureManager().register(var0, (AbstractTexture)q.a(var1, k));
      return Unit.INSTANCE;
   }

   private static final String l(BufferedImage var0) {
      long i = a ^ 27359575677985L;
      return a<"f">(26923, 3394228819932786658L ^ i) + var0.hashCode();
   }

   static {
      long l1 = a ^ 24764018898243L;
      long i2 = l1 ^ 62344230687991L;
      xm.a<"m">(false, 8377470284571212968L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[57];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/sf/2.txt>";
      int k1 = 5584 /* encrypted table #0, raw/blobs/sf/0.txt */;
      char c0 = 16;
      int j2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     b = astring;
                     c = new String[57];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[34];
                     int jx = 0;
                     String sx = "<encrypted string table #3 — raw/blobs/sf/3.txt>";
                     int k = 1005 /* encrypted table #1, raw/blobs/sf/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = jx++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[34];
                                    q = new sf();
                                    R = new SubmitNodeStorage();
                                    h = new z(
                                       a<"f">(31441, 5132734758274012534L ^ l1),
                                       i2,
                                       b<"x">(14894, 7474483783998553244L ^ l1),
                                       b<"x">(9318, 3752953812978705104L ^ l1)
                                    );
                                    Y = new CopyOnWriteArrayList();
                                    s = new Matrix4f();
                                    U = new Matrix4f();
                                    H = new int[4];
                                    m = -1;
                                    A = 1.0F;
                                    P = new ArrayDeque();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00a4*\u00a9}\u00c8v\u00be\u0004\u00d47WB\u009f\u00e3:<";
                                 k = "\u00a4*\u00a9}\u00c8v\u00be\u0004\u00d47WB\u009f\u00e3:<".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
                           k2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label54;
                  }

                  s1 = "\u00d5\u0080\u00f8\u001c\u00c5\u0015\u0003V\u00b6\u0096\u0010\u00cai\u0011N.\u00aa\u0000,[Q\n\u00c5\u0088\u00f7\u0085\u001a\u008a+\u00a0y\u00d2 3\u00acUP\u00af2_\u00af3\u0093\u00ae\u001e\u009b\u00b3T\u00fc?\u00d1\u00dbW\u00ce\u0015,X0S\u001e\u0096b=\u000e\u0010";
                  k1 = "\u00d5\u0080\u00f8\u001c\u00c5\u0015\u0003V\u00b6\u0096\u0010\u00cai\u0011N.\u00aa\u0000,[Q\n\u00c5\u0088\u00f7\u0085\u001a\u008a+\u00a0y\u00d2 3\u00acUP\u00af2_\u00af3\u0093\u00ae\u001e\u009b\u00b3T\u00fc?\u00d1\u00dbW\u00ce\u0015,X0S\u001e\u0096b=\u000e\u0010"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            i3 = 0;
         }
      }
   }

   public static void L(boolean var0) {
      j = var0;
   }

   public static boolean V() {
      return j;
   }

   public static boolean H() {
      boolean flag = V();

      try {
         return !flag;
      } catch (IllegalArgumentException illegalargumentexception) {
         throw a(illegalargumentexception);
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6941;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/sf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = a(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/sf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 29215;
      if (f[i] == null) {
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
         long jx = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/sf", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/sf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
