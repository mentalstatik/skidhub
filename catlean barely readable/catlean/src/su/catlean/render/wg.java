package su.catlean.render;

import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2f;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.system.MemoryUtil;
import su.catlean.model.enums.i;
import su.catlean.net.su;

public final class wg {
   @NotNull
   private final VertexFormat p;
   private final boolean h;
   @NotNull
   private ByteBuffer s;
   private final int J;
   @NotNull
   private ByteBuffer m;
   private long A;
   private long C;
   @NotNull
   private final ByteBuffer N;
   private long D;
   @NotNull
   private final int[] v;
   private int z;
   private int P;
   private int O;
   private final boolean T;
   private final boolean k;
   @NotNull
   private final Vector3f e;
   private static int[] R;
   private static final long a = xf.a(2473571945281876618L, 374917214152609424L, MethodHandles.lookup().lookupClass()).a(84760281796674L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map i;
   private static final long[] j;
   private static final Long[] l;
   private static final Map n;

   public wg(byte var1, int var2, int var3, @NotNull VertexFormat var4, int var5, boolean var6) {
      long ix = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      boolean flag1 = xm.a<"m">(642901581222399323L, ix);
      Intrinsics.checkNotNullParameter(var4, a<"u">(24977, 1417546292224526758L ^ ix));
      super();
      boolean flag = flag1;

      int jx;
      label22: {
         label21: {
            try {
               this.p = var4;
               this.h = var6;
               ByteBuffer bytebuffer2 = BufferUtils.createByteBuffer(this.p.getVertexSize() * var5 * 4);
               Intrinsics.checkNotNullExpressionValue(bytebuffer2, a<"u">(26865, 1596570251894456516L ^ ix));
               this.s = bytebuffer2;
               wg = this;
               jx = this.h;
               if (!flag) {
                  break label22;
               }

               if (this.h) {
                  break label21;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 621840547814404494L, ix);
            }

            jx = b<"l">(7939, 1950289119343442486L ^ ix);
            break label22;
         }

         jx = 2;
      }

      wg.J = jx;
      ByteBuffer bytebuffer = BufferUtils.createByteBuffer(var5 * this.J * 4);
      Intrinsics.checkNotNullExpressionValue(bytebuffer, a<"u">(26865, 1596570251894456516L ^ ix));
      this.m = bytebuffer;
      this.A = MemoryUtil.memAddress0(this.s);
      this.C = MemoryUtil.memAddress0(this.m);
      ByteBuffer bytebuffer1 = MemoryUtil.memAlloc(b<"l">(12975, 8030922007987935108L ^ ix));
      Intrinsics.checkNotNullExpressionValue(bytebuffer1, a<"u">(4316, 2318764730251081982L ^ ix));
      this.N = bytebuffer1;
      this.D = this.A;
      this.v = new int[4];
      this.T = Intrinsics.areEqual(this.p, DefaultVertexFormat.POSITION);
      this.k = Intrinsics.areEqual(this.p, DefaultVertexFormat.POSITION_TEX);
      this.e = new Vector3f();
   }

   public wg(VertexFormat var1, int var2, boolean var3, int var4, long var5, DefaultConstructorMarker var7) {
      var5 = a ^ var5;
      long lx = var5 ^ 124319727658806L;
      int ix = (int)((var5 ^ 124319727658806L) >>> 56);
      int jx = (int)((var5 ^ 124319727658806L) << 8 >>> 32);
      int kx = (int)(lx << 40 >>> 40);
      if ((var4 & 1) != 0) {
         VertexFormat vertexformat = DefaultVertexFormat.POSITION;
         Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION, a<"u">(7903, 8722618097509814775L ^ var5));
         var1 = vertexformat;
      }

      if ((var4 & 2) != 0) {
         var2 = 1;
      }

      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this((byte)ix, jx, kx, var1, var2, var3);
   }

   public final boolean r() {
      return this.h;
   }

   @NotNull
   public final wg v(long var1) {
      var1 = a ^ var1;
      long lx = var1 ^ 58879374354805L;
      int ix = (int)((var1 ^ 58879374354805L) >>> 32);
      int jx = (int)((var1 ^ 58879374354805L) << 32 >>> 48);
      int kx = (int)(lx << 48 >>> 48);
      return this.L(-1.0F, -1.0F, ix, jx, 0.0F, (char)kx)
         .L(-1.0F, 1.0F, ix, jx, 0.0F, (char)kx)
         .L(1.0F, 1.0F, ix, jx, 0.0F, (char)kx)
         .L(1.0F, -1.0F, ix, jx, 0.0F, (char)kx);
   }

   @NotNull
   public final wg Y(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 69286548729508L;
      long k1 = var1 ^ 83193982072603L;
      int jx = (int)((var1 ^ 83193982072603L) >>> 32);
      int kx = (int)((var1 ^ 83193982072603L) << 32 >>> 48);
      int lx = (int)(k1 << 48 >>> 48);
      long i1 = var1 ^ 139842393699575L;
      long j1 = var1 ^ 55072330787331L;
      float fx = lz.B(ix).getWindow().getGuiScaledWidth();
      float f1 = lz.B(ix).getWindow().getGuiScaledHeight();
      wg wg = this.L(0.0F, f1, jx, kx, 0.0F, (char)lx).J(i1, 0.0F, 0.0F);
      Color color = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"u">(14922, 7468560600229192033L ^ var1));
      wg = wg.q(color, j1).L(0.0F, 0.0F, jx, kx, 0.0F, (char)lx).J(i1, 0.0F, 1.0F);
      Color color1 = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"u">(3540, 8643669275514279666L ^ var1));
      wg = wg.q(color1, j1).L(fx, 0.0F, jx, kx, 0.0F, (char)lx).J(i1, 1.0F, 1.0F);
      Color color2 = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"u">(3540, 8643669275514279666L ^ var1));
      wg = wg.q(color2, j1).L(fx, f1, jx, kx, 0.0F, (char)lx).J(i1, 1.0F, 0.0F);
      Color color3 = Color.WHITE;
      Intrinsics.checkNotNullExpressionValue(Color.WHITE, a<"u">(3540, 8643669275514279666L ^ var1));
      return wg.q(color3, j1);
   }

   @NotNull
   public final wg Q(long var1, @NotNull Matrix4f var3, float var4, float var5, float var6, float var7, float var8, @NotNull Color var9) {
      var1 = a ^ var1;
      long ix = var1 ^ 130592015061828L;
      Intrinsics.checkNotNullParameter(var3, a<"u">(23325, 8076847597667665175L ^ var1));
      Intrinsics.checkNotNullParameter(var9, a<"u">(16189, 2123085354945421622L ^ var1));
      var3.transformPosition(var4, var5, var6, this.e);
      this.t(this.e.x, ix, this.e.y, this.e.z, var7, var8, var9);
      return this;
   }

   @NotNull
   public final wg t(float var1, long var2, float var4, float var5, float var6, float var7, @NotNull Color var8) {
      var2 = a ^ var2;
      int ix = (int)((var2 ^ 114114265461720L) >>> 48);
      long jx = (var2 ^ 114114265461720L) << 16 >>> 16;
      long j1 = var2 ^ 29280924425322L;
      int kx = (int)((var2 ^ 29280924425322L) >>> 32);
      int lx = (int)((var2 ^ 29280924425322L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var8, a<"u">(18889, 7232569070092960933L ^ var2));
      this.Q(b<"l">(19834, 7510764514367524109L ^ var2), kx, (char)lx, (char)i1);
      this.N.putFloat(0, var1);
      this.N.putFloat(4, var4);
      this.N.putFloat(b<"l">(27212, 1764721119664204330L ^ var2), var5);
      this.N.putFloat(b<"l">(13368, 5452853857377891398L ^ var2), var6);
      this.N.putFloat(b<"l">(27568, 855463802829859795L ^ var2), var7);
      this.N.put(b<"l">(22633, 9146636263184881681L ^ var2), (byte)var8.getRed());
      this.N.put(b<"l">(242, 7163337905387339917L ^ var2), (byte)var8.getGreen());
      this.N.put(b<"l">(17948, 5021608112028632686L ^ var2), (byte)var8.getBlue());
      this.N
         .put(
            b<"l">(7340, 4571979396467399884L ^ var2),
            (byte)RangesKt.coerceIn((int)(var8.getAlpha() * sf.q.u()), new IntRange(0, b<"l">(31045, 4318170809626655024L ^ var2)))
         );
      MemoryUtil.memCopy(MemoryUtil.memAddress(this.N), this.D, c<"c">(13046, 1120435490226591161L ^ var2));
      this.D = this.D + b<"l">(12975, 8030991448891699917L ^ var2);
      this.N((char)ix, jx);
      return this;
   }

   @NotNull
   public final wg L(float param1, float param2, int param3, int param4, float param5, char param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   }

   public static wg e(wg var0, long var1, float var3, float var4, float var5, int var6, Object var7, short var8) {
      long ix = (var1 << 16 | (long)var8 << 48 >>> 48) ^ a;
      long i1 = ix ^ 118303855623918L;
      int jx = (int)((ix ^ 118303855623918L) >>> 32);
      int kx = (int)((ix ^ 118303855623918L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      if ((var6 & 4) != 0) {
         var5 = 0.0F;
      }

      return var0.L(var3, var4, jx, kx, var5, (char)lx);
   }

   @NotNull
   public final wg U(@NotNull Matrix4f var1, float var2, int var3, float var4, float var5, long var6) {
      long ix = ((long)var3 << 32 | var6 << 32 >>> 32) ^ a;
      long i1 = ix ^ 110526447575209L;
      int jx = (int)((ix ^ 110526447575209L) >>> 32);
      int kx = (int)((ix ^ 110526447575209L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"u">(3108, 4806293597655285927L ^ ix));
      var1.transformPosition(var2, var4, var5, this.e);
      return this.L(this.e.x, this.e.y, jx, kx, this.e.z, (char)lx);
   }

   @NotNull
   public final wg K(long var1, @NotNull Matrix3x2f var3, float var4, float var5, float var6) {
      var1 = a ^ var1;
      long lx = var1 ^ 63840137243816L;
      int ix = (int)((var1 ^ 63840137243816L) >>> 32);
      int jx = (int)((var1 ^ 63840137243816L) << 32 >>> 48);
      int kx = (int)(lx << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, a<"u">(23325, 8076812822792608650L ^ var1));
      this.L(var3).transformPosition(var4, var5, var6, this.e);
      return this.L(this.e.x, this.e.y, ix, jx, this.e.z, (char)kx);
   }

   @NotNull
   public final wg J(long param1, float param3, float param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   }

   @NotNull
   public final wg q(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      long lx = var2 ^ 20465552471049L;
      int ix = (int)((var2 ^ 20465552471049L) >>> 32);
      int jx = (int)((var2 ^ 20465552471049L) << 32 >>> 48);
      int kx = (int)(lx << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, "c");
      return this.Q(var1.getRed(), ix, jx, (short)kx, var1.getGreen(), var1.getBlue(), var1.getAlpha());
   }

   @NotNull
   public final wg e(short var1, float var2, char var3, int var4, float var5, float var6, float var7) {
      long ix = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      long i1 = ix ^ 55670993214675L;
      int jx = (int)((ix ^ 55670993214675L) >>> 32);
      int kx = (int)((ix ^ 55670993214675L) << 32 >>> 48);
      int lx = (int)(i1 << 48 >>> 48);
      return this.Q(
         (int)(var2 * b<"l">(27286, 1759012075327962718L ^ ix)),
         jx,
         kx,
         (short)lx,
         (int)(var5 * b<"l">(27286, 1759012075327962718L ^ ix)),
         (int)(var6 * b<"l">(27286, 1759012075327962718L ^ ix)),
         (int)(var7 * b<"l">(27286, 1759012075327962718L ^ ix))
      );
   }

   @NotNull
   public final wg Q(int param1, int param2, int param3, short param4, int param5, int param6, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   }

   private final void Q(int var1, int var2, char var3, char var4) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      int jx = (int)(this.D - this.A);
      if (jx + var1 > this.s.capacity()) {
         ByteBuffer bytebuffer = this.s;
         int kx = Math.max(bytebuffer.capacity() * 2, jx + var1);
         ByteBuffer bytebuffer2 = BufferUtils.createByteBuffer(kx);
         Intrinsics.checkNotNullExpressionValue(bytebuffer2, a<"u">(26865, 1596655892208269791L ^ ix));
         ByteBuffer bytebuffer1 = bytebuffer2;
         MemoryUtil.memCopy(MemoryUtil.memAddress0(bytebuffer), MemoryUtil.memAddress0(bytebuffer1), jx);
         this.s = bytebuffer1;
         this.A = MemoryUtil.memAddress0(this.s);
         this.D = this.A + jx;
      }
   }

   private final void c(int var1, long var2) {
      var2 = a ^ var2;
      int ix = this.O * 4;
      if (ix + var1 > this.m.capacity()) {
         ByteBuffer bytebuffer = this.m;
         int jx = Math.max(bytebuffer.capacity() * 2, ix + var1);
         ByteBuffer bytebuffer2 = BufferUtils.createByteBuffer(jx);
         Intrinsics.checkNotNullExpressionValue(bytebuffer2, a<"u">(20540, 1279118082696016267L ^ var2));
         ByteBuffer bytebuffer1 = bytebuffer2;
         MemoryUtil.memCopy(MemoryUtil.memAddress0(bytebuffer), MemoryUtil.memAddress0(bytebuffer1), ix);
         this.m = bytebuffer1;
         this.C = MemoryUtil.memAddress0(this.m);
      }
   }

   private final wg N(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   }

   @NotNull
   public final Matrix4f L(@NotNull Matrix3x2f var1) {
      Intrinsics.checkNotNullParameter(var1, "m");
      Matrix4f matrix4f = new Matrix4f();
      boolean flag = false;
      matrix4f.m00(var1.m00());
      matrix4f.m01(var1.m01());
      matrix4f.m10(var1.m10());
      matrix4f.m11(var1.m11());
      matrix4f.m30(var1.m20());
      matrix4f.m31(var1.m21());
      return matrix4f;
   }

   public final void D(
      @NotNull RenderPipeline var1,
      @NotNull RenderTarget var2,
      int var3,
      @Nullable GpuBufferSlice var4,
      @Nullable Matrix4f var5,
      char var6,
      @Nullable Matrix3x2f var7,
      @NotNull Map var8,
      @Nullable v8 var9,
      int var10
   ) {
      long ix = ((long)var3 << 32 | (long)var6 << 48 >>> 32 | (long)var10 << 48 >>> 48) ^ a;
      long jx = ix ^ 67403622062926L;
      Intrinsics.checkNotNullParameter(var1, a<"u">(31598, 336909348428178907L ^ ix));
      Intrinsics.checkNotNullParameter(var2, a<"u">(16704, 585782528174841824L ^ ix));
      Intrinsics.checkNotNullParameter(var8, a<"u">(8762, 7155076035316006018L ^ ix));
      this.H(var1, var2.getColorTextureView(), var2.getDepthTextureView(), var4, var5, var7, var8, jx, var9);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   public static void P(
      wg var0,
      RenderPipeline var1,
      RenderTarget var2,
      GpuBufferSlice var3,
      Matrix4f var4,
      Matrix3x2f var5,
      Map var6,
      v8 var7,
      int var8,
      Object var9,
      long var10
   ) {
      var10 = a ^ var10;
      long ix = var10 ^ 58914611539739L;
      long j1 = var10 ^ 75271108838424L;
      int jx = (int)((var10 ^ 75271108838424L) >>> 32);
      int kx = (int)((var10 ^ 75271108838424L) << 32 >>> 48);
      int lx = (int)(j1 << 48 >>> 48);
      boolean flag = xm.a<"m">(4199715057497899007L, var10);

      int i1;
      label113: {
         label112: {
            try {
               i1 = var8 & 2;
               if (!flag) {
                  break label113;
               }

               if (i1 == 0) {
                  break label112;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, 4180837585463034666L, var10);
            }

            RenderTarget rendertarget = lz.B(ix).gameRenderer.mainRenderTarget();
            Intrinsics.checkNotNullExpressionValue(rendertarget, a<"u">(30362, 477404865514712076L ^ var10));
            var2 = rendertarget;
         }

         i1 = var8 & 4;
      }

      label104: {
         label103: {
            label102: {
               try {
                  flag1 = flag;
                  if (var10 < 0L) {
                     break label104;
                  }

                  if (!flag) {
                     break label103;
                  }

                  if (i1 == 0) {
                     break label102;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, 4180837585463034666L, var10);
               }

               var3 = null;
            }

            i1 = var8 & b<"l">(27212, 1764747664670375367L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 4180837585463034666L, var10);
         }
      }

      label91: {
         label90: {
            label89: {
               try {
                  if (var10 <= 0L) {
                     break label91;
                  }

                  if (!flag1) {
                     break label90;
                  }

                  if (i1 == 0) {
                     break label89;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, 4180837585463034666L, var10);
               }

               var4 = null;
            }

            i1 = var8 & b<"l">(27568, 855437567094864958L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 4180837585463034666L, var10);
         }
      }

      label78: {
         label77: {
            label76: {
               try {
                  if (var10 < 0L) {
                     break label78;
                  }

                  if (!flag1) {
                     break label77;
                  }

                  if (i1 == 0) {
                     break label76;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 4180837585463034666L, var10);
               }

               var5 = null;
            }

            i1 = var8 & b<"l">(13279, 3225484499606824011L ^ var10);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 4180837585463034666L, var10);
         }
      }

      label65: {
         label64: {
            try {
               if (!flag1) {
                  break label65;
               }

               if (i1 == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 4180837585463034666L, var10);
            }

            var6 = MapsKt.emptyMap();
         }

         i1 = var8 & b<"l">(23017, 2484868483342241401L ^ var10);
      }

      if (i1 != 0) {
         var7 = ha.l.w();
      }

      var0.D(var1, var2, jx, var3, var4, (char)kx, var5, var6, var7, lx);
   }

   public final void H(
      @NotNull RenderPipeline param1,
      @Nullable GpuTextureView param2,
      @Nullable GpuTextureView param3,
      @Nullable GpuBufferSlice param4,
      @Nullable Matrix4f param5,
      @Nullable Matrix3x2f param6,
      @NotNull Map param7,
      long param8,
      @Nullable v8 param10
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wg.txt]
   public static void H(
      wg var0,
      RenderPipeline var1,
      GpuTextureView var2,
      GpuTextureView var3,
      GpuBufferSlice var4,
      Matrix4f var5,
      Matrix3x2f var6,
      Map var7,
      v8 var8,
      int var9,
      Object var10,
      long var11
   ) {
      var11 = a ^ var11;
      long ix = var11 ^ 38945009373081L;
      boolean flag = xm.a<"m">(-1513762362456895658L, var11);

      int jx;
      label65: {
         label64: {
            try {
               jx = var9 & b<"l">(32511, 5201687821261994399L ^ var11);
               if (flag) {
                  break label65;
               }

               if (jx == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -1517134438659943459L, var11);
            }

            var5 = null;
         }

         jx = var9 & b<"l">(25841, 293823728982844319L ^ var11);
      }

      boolean flag1;
      label56: {
         label55: {
            label54: {
               try {
                  flag1 = flag;
                  if (var11 < 0L) {
                     break label56;
                  }

                  if (flag) {
                     break label55;
                  }

                  if (jx == 0) {
                     break label54;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -1517134438659943459L, var11);
               }

               var6 = null;
            }

            jx = var9 & b<"l">(20019, 2773509237079689544L ^ var11);
         }

         try {
            flag1 = flag;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -1517134438659943459L, var11);
         }
      }

      label43: {
         label42: {
            try {
               if (flag1) {
                  break label43;
               }

               if (jx == 0) {
                  break label42;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -1517134438659943459L, var11);
            }

            var7 = MapsKt.emptyMap();
         }

         jx = var9 & b<"l">(27684, 5093052774088993615L ^ var11);
      }

      if (jx != 0) {
         var8 = ha.l.w();
      }

      var0.H(var1, var2, var3, var4, var5, var6, var7, ix, var8);
   }

   public wg(int var1, short var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 78691709515651L;
      this(null, 0, false, b<"l">(28125, 991694357458704454L ^ ix), jx, null);
   }

   private static final String i() {
      long ix = a ^ 77368748597870L;
      return a<"u">(21830, 8846687523202782882L ^ ix);
   }

   private static final String t() {
      long ix = a ^ 47687439210979L;
      return a<"u">(13474, 8416775631493434588L ^ ix);
   }

   private static final String Q() {
      long ix = a ^ 877437632227L;
      return a<"u">(29589, 7498184652617985266L ^ ix);
   }

   public static void c(int[] var0) {
      R = var0;
   }

   public static int[] x() {
      return R;
   }

   static {
      long l2 = a ^ 71994818903936L;
      int[] aint = new int[3];
      xm.a<"m">(aint, -4659255644875556164L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[28];
      int j2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/wg/2.txt>";
      int k2 = 3255 /* encrypted table #0, raw/blobs/wg/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label81:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (j4) {
               case 0:
                  astring[j2++] = s4;
                  if ((i3 += c0) >= k2) {
                     b = astring;
                     c = new String[28];
                     i = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[22];
                     int j1 = 0;
                     String s1 = "<encrypted string table #3 — raw/blobs/wg/3.txt>";
                     int k1 = 668 /* encrypted table #1, raw/blobs/wg/1.txt */;
                     byte b1 = 0;

                     label63:
                     while (true) {
                        j4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(j4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        j4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l1 = k3;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long i4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along2[j4] = i4;
                                 if (b1 >= k1) {
                                    f = along1;
                                    g = new Integer[22];
                                    n = new HashMap(13);
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[5];
                                    int jx = 0;
                                    String sx = "\u00a9\u00f1`\u00ablj\f\u00ec\u00e3s\u008d\u00eb\u00a5 \u00ef\u00b5\u00ac\u00ff\u001d\u00c3\u00f6E#\u0006";
                                    int kx = "\u00a9\u00f1`\u00ablj\f\u00ec\u00e3s\u008d\u00eb\u00a5 \u00ef\u00b5\u00ac\u00ff\u001d\u00c3\u00f6E#\u0006"
                                       .length();
                                    byte b0 = 0;

                                    label47:
                                    while (true) {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j3, b0).getBytes("ISO-8859-1");
                                       long[] along3 = along;
                                       j3 = jx++;
                                       long l3 = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte b5 = -1;

                                       while (true) {
                                          long lx = l3;
                                          byte[] abyte1 = cipher.doFinal(
                                             new byte[]{
                                                (byte)(lx >>> 56),
                                                (byte)(lx >>> 48),
                                                (byte)(lx >>> 40),
                                                (byte)(lx >>> 32),
                                                (byte)(lx >>> 24),
                                                (byte)(lx >>> 16),
                                                (byte)(lx >>> 8),
                                                (byte)lx
                                             }
                                          );
                                          i4 = (abyte1[0] & 255L) << 56
                                             | (abyte1[1] & 255L) << 48
                                             | (abyte1[2] & 255L) << 40
                                             | (abyte1[3] & 255L) << 32
                                             | (abyte1[4] & 255L) << 24
                                             | (abyte1[5] & 255L) << 16
                                             | (abyte1[6] & 255L) << 8
                                             | abyte1[7] & 255L;
                                          switch (b5) {
                                             case 0:
                                                along3[j3] = i4;
                                                if (b0 >= kx) {
                                                   j = along;
                                                   l = new Long[5];
                                                   return;
                                                }
                                                break;
                                             default:
                                                along3[j3] = i4;
                                                if (b0 < kx) {
                                                   continue label47;
                                                }

                                                sx = "\u001d\\\u00f1\u00c8\u00db\u00a0B\u00971J;\u008a\u00e5xR\u00fe";
                                                kx = "\u001d\\\u00f1\u00c8\u00db\u00a0B\u00971J;\u008a\u00e5xR\u00fe".length();
                                                b0 = 0;
                                          }

                                          byte b3 = b0;
                                          b0 += 8;
                                          abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                                          along3 = along;
                                          j3 = jx++;
                                          l3 = (abyte[0] & 255L) << 56
                                             | (abyte[1] & 255L) << 48
                                             | (abyte[2] & 255L) << 40
                                             | (abyte[3] & 255L) << 32
                                             | (abyte[4] & 255L) << 24
                                             | (abyte[5] & 255L) << 16
                                             | (abyte[6] & 255L) << 8
                                             | abyte[7] & 255L;
                                          b5 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 along2[j4] = i4;
                                 if (b1 < k1) {
                                    continue label63;
                                 }

                                 s1 = "\u00e2n^\u00ddg\u00e5\u0019]\u00fd\u00d7\u00cd\u0081Zum\u0005";
                                 k1 = "\u00e2n^\u00ddg\u00e5\u0019]\u00fd\u00d7\u00cd\u0081Zum\u0005".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           j4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((i3 += c0) < k2) {
                     c0 = s2.charAt(i3);
                     continue label81;
                  }

                  s2 = "\u00e80W<\u00fe\u00cd_h/\u00a1J\u009d\u00b6\"\u00cd\u0095 J\u0004\u0011\u00df\u0080h\u00afTO{'\u00c0\u009b\u00a9k\u0081\u00d3T\u001dz\ba\u0084Q\u00bf\u0089\u00d8\u00cc\u00f1H\u00eeg";
                  k2 = "\u00e80W<\u00fe\u00cd_h/\u00a1J\u009d\u00b6\"\u00cd\u0095 J\u0004\u0011\u00df\u0080h\u00afTO{'\u00c0\u009b\u00a9k\u0081\u00d3T\u001dz\ba\u0084Q\u00bf\u0089\u00d8\u00cc\u00f1H\u00eeg"
                     .length();
                  c0 = 16;
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            j4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25012;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wg", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = a(ix, jx);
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
         throw new RuntimeException("su/catlean/wg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27817;
      if (g[ix] == null) {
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wg", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = kx;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/wg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2965;
      if (l[ix] == null) {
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
         long jx = j[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wg", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         l[ix] = kx;
      }

      return l[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long kx = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/wg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
