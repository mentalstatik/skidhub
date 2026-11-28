package su.catlean.render;

import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.Camera;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.lwjgl.opengl.GL32C;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.net.su;

public final class fz {
   @NotNull
   public static final fz w;
   @NotNull
   private static List s;
   @NotNull
   private static List i;
   @NotNull
   private static List f;
   @NotNull
   private static List W;
   @NotNull
   private static List C;
   @NotNull
   private static List e;
   @NotNull
   private static List v;
   @Nullable
   private static MainTarget T;
   @Nullable
   private static MainTarget k;
   private static boolean N;
   private static boolean M;
   private static final long a = xf.a(7499963996993191699L, 6391740000331975556L, MethodHandles.lookup().lookupClass()).a(9593380317406L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private fz() {
   }

   @NotNull
   public final List o() {
      return s;
   }

   public final void t(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"g">(20393, 4795127192123671122L ^ var2));
      s = var1;
   }

   @NotNull
   public final List U() {
      return i;
   }

   public final void Y(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(11527, 1297866537037359683L ^ var1));
      i = var3;
   }

   @NotNull
   public final List E() {
      return f;
   }

   public final void D(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(11527, 1297778094877614419L ^ var1));
      f = var3;
   }

   @NotNull
   public final List D() {
      return W;
   }

   public final void v(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"g">(11527, 1297785503110221126L ^ var2));
      W = var1;
   }

   @NotNull
   public final List L() {
      return C;
   }

   public final void F(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"g">(11527, 1297833761540835018L ^ var1));
      C = var3;
   }

   @NotNull
   public final List K() {
      return e;
   }

   public final void M(@NotNull List var1, long var2, int var4) {
      long ix = (var2 << 32 | (long)var4 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"g">(11527, 1297851908355581667L ^ ix));
      e = var1;
   }

   @NotNull
   public final List d() {
      return v;
   }

   public final void d(short var1, char var2, int var3, @NotNull List var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"g">(11527, 1297865144203854204L ^ ix));
      v = var4;
   }

   @Flow(
      priority = -10
   )
   private final void r(Render3DEvent var1) {
      long ix = a ^ 120525001201243L;
      long jx = ix ^ 45982536072446L;
      long i2 = ix ^ 123326793304366L;
      int kx = (int)((ix ^ 123326793304366L) >>> 32);
      int l = (int)((ix ^ 123326793304366L) << 32 >>> 48);
      int i1 = (int)(i2 << 48 >>> 48);
      long j1 = ix ^ 8858976813078L;
      long k1 = ix ^ 91183237175300L;
      long l1 = ix ^ 95510295545523L;
      z3.W.f(var1.getStack(), j1);
      this.k(l1, var1.getStack());
      this.q(k1, var1.getStack());
      this.F(kx, l, var1.getStack(), i1);
      this.z(var1.getStack(), jx);
      s.clear();
      i.clear();
      f.clear();
      W.clear();
      C.clear();
      e.clear();
      v.clear();
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   private final void z(PoseStack var1, long var2) {
      var2 = a ^ var2;
      long k1 = var2 ^ 108015152692268L;
      int ix = (int)((var2 ^ 108015152692268L) >>> 32);
      int jx = (int)((var2 ^ 108015152692268L) << 32 >>> 48);
      int kx = (int)(k1 << 48 >>> 48);
      long l = var2 ^ 118975578523706L;
      long i1 = var2 ^ 131518984012800L;
      long j1 = var2 ^ 116777326662058L;
      String sx = xm.a<"m">(7740731194237353086L, var2);

      boolean flag2;
      label61: {
         label60: {
            try {
               flag2 = i.isEmpty();
               if (sx == null) {
                  break label61;
               }

               if (!flag2) {
                  break label60;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
               throw xm.a<"m">(nowhenbranchmatchedexception2, 7729649065376765615L, var2);
            }

            flag2 = false;
            break label61;
         }

         flag2 = true;
      }

      if (flag2) {
         this.x(ix, (char)jx, (short)kx);
         VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
         Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"g">(11699, 9149522310457936178L ^ var2));
         wg wg = new wg(vertexformat, i.size() * b<"n">(7859, 6535177637933147811L ^ var2), false, 4, i1, null);
         Iterable iterable = i;
         boolean flag = false;
         Iterator iterator = iterable.iterator();

         label49: {
            label48:
            while (true) {
               if (iterator.hasNext()) {
                  Object object = iterator.next();
                  gb gb = (gb)object;
                  flag2 = false;
                  if (var2 <= 0L) {
                     break label49;
                  }

                  boolean flag1 = false;

                  try {
                     w.Z(wg, l, gb.K(), gb.o(), gb.o());
                  } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
                     throw xm.a<"m">(nowhenbranchmatchedexception, 7729649065376765615L, var2);
                  }

                  do {
                     try {
                        if (sx == null) {
                           break label48;
                        }

                        if (sx != null) {
                           continue label48;
                        }
                     } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
                        throw xm.a<"m">(nowhenbranchmatchedexception1, 7729649065376765615L, var2);
                     }
                  } while (var2 < 0L);
               }

               RenderPipeline renderpipeline = l0.f.N0();
               MainTarget maintarget = T;
               Intrinsics.checkNotNull(T);
               wg.P(
                  wg,
                  renderpipeline,
                  (RenderTarget)maintarget,
                  null,
                  var1.last().pose(),
                  null,
                  null,
                  null,
                  b<"n">(14649, 9033065861149344037L ^ var2),
                  null,
                  j1
               );
               break;
            }

            flag2 = true;
         }

         N = flag2;
      }
   }

   private final void k(long param1, PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   private final void F(int var1, int var2, PoseStack var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long jx = ix ^ 4318126132057L;
      long kx = ix ^ 41016601811027L;
      long l = ix ^ 56956402033786L;
      long i2 = ix ^ 99788269115102L;
      int i1 = (int)((ix ^ 99788269115102L) >>> 56);
      int j1 = (int)((ix ^ 99788269115102L) << 8 >>> 32);
      int k1 = (int)(i2 << 40 >>> 40);
      String sx = xm.a<"m">(-2396825422432843346L, ix);

      boolean flag3;
      label61: {
         label60: {
            try {
               flag3 = v.isEmpty();
               if (sx == null) {
                  break label61;
               }

               if (!flag3) {
                  break label60;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
               throw xm.a<"m">(nowhenbranchmatchedexception2, -2407909404571016321L, ix);
            }

            flag3 = 0;
            break label61;
         }

         flag3 = 1;
      }

      if (flag3) {
         GL32C.glEnable(b<"n">(19750, 9156391102056136935L ^ ix));
         GL32C.glHint(b<"n">(31595, 6147220799135102648L ^ ix), b<"n">(16393, 1906490701562613186L ^ ix));
         VertexFormat vertexformat1 = DefaultVertexFormat.POSITION_COLOR;
         Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, a<"g">(31032, 8497501913406318689L ^ ix));
         int j2 = v.size();
         boolean flag = true;
         int l1 = j2;
         VertexFormat vertexformat = vertexformat1;
         wg wg = new wg((byte)i1, j1, k1, vertexformat, l1, flag);
         Iterable iterable = v;
         boolean flag1 = false;
         Iterator iterator = iterable.iterator();

         label49: {
            label48:
            while (true) {
               if (iterator.hasNext()) {
                  Object object = iterator.next();
                  l3 l3 = (l3)object;
                  flag3 = 0;
                  if (var1 < 0) {
                     break label49;
                  }

                  boolean flag2 = false;

                  try {
                     N(w, wg, l3.o(), l3.E(), l3.v(), l3.f(), kx, false, b<"n">(10012, 4943889772331985614L ^ ix), null);
                  } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
                     throw xm.a<"m">(nowhenbranchmatchedexception, -2407909404571016321L, ix);
                  }

                  do {
                     try {
                        if (sx == null) {
                           break label48;
                        }

                        if (sx != null) {
                           continue label48;
                        }
                     } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
                        throw xm.a<"m">(nowhenbranchmatchedexception1, -2407909404571016321L, ix);
                     }
                  } while (var4 < 0);
               }

               RenderPipeline renderpipeline = l0.f.A();
               RenderTarget rendertarget = lz.B(jx).gameRenderer.mainRenderTarget();
               Intrinsics.checkNotNullExpressionValue(rendertarget, a<"g">(17591, 934080775328830954L ^ ix));
               wg.P(wg, renderpipeline, rendertarget, null, var3.last().pose(), null, null, null, b<"n">(19349, 1945837171464373851L ^ ix), null, l);
               break;
            }

            flag3 = b<"n">(20363, 3933958075245527628L ^ ix);
         }

         GL32C.glDisable(flag3);
      }
   }

   private final void q(long param1, PoseStack param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   @Flow
   private final void L(Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   private final void i(wg param1, char param2, Vec3 param3, Vec3 param4, long param5, Color param7, Color param8, boolean param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   static void N(fz var0, wg var1, Vec3 var2, Vec3 var3, Color var4, Color var5, long var6, boolean var8, int var9, Object var10) {
      var6 = a ^ var6;
      int ix = (int)((var6 ^ 19863973568463L) >>> 48);
      long jx = (var6 ^ 19863973568463L) << 16 >>> 16;
      String sx = xm.a<"m">(8998473217683188722L, var6);

      int kx;
      label37: {
         label36: {
            try {
               kx = var9 & b<"n">(17785, 2479599906411326183L ^ var6);
               if (sx == null) {
                  break label37;
               }

               if (kx == 0) {
                  break label36;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
               throw xm.a<"m">(nowhenbranchmatchedexception1, 8991823042017771811L, var6);
            }

            var5 = var4;
         }

         kx = var9 & b<"n">(19202, 2553788124492702870L ^ var6);
      }

      label28: {
         label27: {
            try {
               if (sx == null) {
                  break label27;
               }

               if (kx == 0) {
                  break label28;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
               throw xm.a<"m">(nowhenbranchmatchedexception, 8991823042017771811L, var6);
            }

            kx = 0;
         }

         var8 = kx;
      }

      var0.i(var1, (char)ix, var2, var3, jx, var4, var5, (boolean)var8);
   }

   private final void j(AABB var1, wg var2, Color var3, Color var4, long var5) {
      var5 = a ^ var5;
      long ix = var5 ^ 140302714719017L;
      long j1 = var5 ^ 12321570722454L;
      int jx = (int)((var5 ^ 12321570722454L) >>> 32);
      int kx = (int)((var5 ^ 12321570722454L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = var5 ^ 125929713143694L;
      Camera camera = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      Vec3 vec31 = camera.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"g">(23481, 4939407942219532957L ^ var5));
      Vec3 vec3 = vec31;
      float fx = (float)(var1.minX - vec3.x());
      float f1 = (float)(var1.minY - vec3.y());
      float f2 = (float)(var1.minZ - vec3.z());
      float f3 = (float)(var1.maxX - vec3.x());
      float f4 = (float)(var1.maxY - vec3.y());
      float f5 = (float)(var1.maxZ - vec3.z());
      var2.L(fx, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(fx, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(fx, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(f3, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(f3, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(f3, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(f3, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(fx, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(fx, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(fx, f4, jx, kx, f5, (char)l).q(var4, i1);
      var2.L(fx, f4, jx, kx, f5, (char)l).q(var4, i1);
      var2.L(f3, f4, jx, kx, f5, (char)l).q(var4, i1);
      var2.L(f3, f4, jx, kx, f5, (char)l).q(var4, i1);
      var2.L(f3, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(f3, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(fx, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(fx, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(fx, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(f3, f1, jx, kx, f2, (char)l).q(var3, i1);
      var2.L(f3, f4, jx, kx, f2, (char)l).q(var4, i1);
      var2.L(f3, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(f3, f4, jx, kx, f5, (char)l).q(var4, i1);
      var2.L(fx, f1, jx, kx, f5, (char)l).q(var3, i1);
      var2.L(fx, f4, jx, kx, f5, (char)l).q(var4, i1);
   }

   private final void X(AABB param1, wg param2, long param3, Color param5, Direction param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   private final void t(short param1, int param2, char param3, AABB param4, wg param5, Color param6, Direction param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   public final void Z(@NotNull wg var1, long var2, @NotNull AABB var4, @NotNull Color var5, @NotNull Color var6) {
      var2 = a ^ var2;
      long ix = var2 ^ 51817776843964L;
      long j1 = var2 ^ 100669059945731L;
      int jx = (int)((var2 ^ 100669059945731L) >>> 32);
      int kx = (int)((var2 ^ 100669059945731L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      long i1 = var2 ^ 37599394121755L;

      try {
         Intrinsics.checkNotNullParameter(var1, a<"g">(7896, 1697857421831145570L ^ var2));
         Intrinsics.checkNotNullParameter(var4, a<"g">(19624, 3518125744888568344L ^ var2));
         Intrinsics.checkNotNullParameter(var5, "c");
         Intrinsics.checkNotNullParameter(var6, a<"g">(26060, 5132450890147820402L ^ var2));
         if (!h3.M.Z().isVisible(var4)) {
            return;
         }
      } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
         throw xm.a<"m">(nowhenbranchmatchedexception, -7390319118428560230L, var2);
      }

      Camera camera = lz.B(ix).getEntityRenderDispatcher().camera;
      Intrinsics.checkNotNull(camera);
      Vec3 vec31 = camera.position();
      Intrinsics.checkNotNullExpressionValue(vec31, a<"g">(23481, 4939355741206826248L ^ var2));
      Vec3 vec3 = vec31;
      float fx = (float)(var4.minX - vec3.x());
      float f1 = (float)(var4.minY - vec3.y());
      float f2 = (float)(var4.minZ - vec3.z());
      float f3 = (float)(var4.maxX - vec3.x());
      float f4 = (float)(var4.maxY - vec3.y());
      float f5 = (float)(var4.maxZ - vec3.z());
      var1.L(fx, f1, jx, kx, f2, (char)l).q(var5, i1);
      var1.L(fx, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(f3, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(f3, f1, jx, kx, f2, (char)l).q(var5, i1);
      var1.L(f3, f1, jx, kx, f2, (char)l).q(var5, i1);
      var1.L(f3, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(f3, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(f3, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(fx, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(f3, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(f3, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(fx, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(fx, f1, jx, kx, f2, (char)l).q(var5, i1);
      var1.L(fx, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(fx, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(fx, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(fx, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(fx, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(f3, f4, jx, kx, f5, (char)l).q(var6, i1);
      var1.L(f3, f4, jx, kx, f2, (char)l).q(var6, i1);
      var1.L(fx, f1, jx, kx, f2, (char)l).q(var5, i1);
      var1.L(fx, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(f3, f1, jx, kx, f5, (char)l).q(var5, i1);
      var1.L(f3, f1, jx, kx, f2, (char)l).q(var5, i1);
   }

   private final void x(int param1, char param2, short param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   private final void C(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fz.txt]
   }

   static {
      long i1 = a ^ 108190709532350L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/fz/1.txt>";
      int l1 = 1105 /* encrypted table #0, raw/blobs/fz/0.txt */;
      char c0 = '(';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[13];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[19];
                     int jx = 0;
                     String sx = "\u00c1zA4\u00d4\u00c0\u00c1\u00f6\u0094a\u009f\u00d4d\u00e6\u0014{\u0082\u00ba\u00e8\u00a1\u0013\u0080\u0095\u001e+\u00f4\u0084s\u0002\u00fb\u00d2\u0018\u00ab+M\u00f7P\u000b\u00de\u0097\u0085\tm\u00d5\u00e80\u00efL\u00fd\u00c0.`\u00cb\u0019\u00fd\u0096q\u00d8\u00ec(\u0006N\u00a8\u00c6\u00d8\u00e7\u00c1\u00da\u00a3\u00ed\u00a1\u00a1\u00c3]\u001fh\u0082\u00aenW\u00b1!\u00b3\u009a\u00cb\u0007\u00a9\u00f7\feRl0\u0080\u0098*\u00d1\u0010\u0086H\u00eeXYo\u0089v\u00a1L\u00fd\u0097\u0087\u00ee5\u00ae\u00d1xV\u00a9\u00d1\u001b\u0096Ry\\ \u00a2J%\u0095\u0006@&\u00bftR\u0018";
                     int kx = "\u00c1zA4\u00d4\u00c0\u00c1\u00f6\u0094a\u009f\u00d4d\u00e6\u0014{\u0082\u00ba\u00e8\u00a1\u0013\u0080\u0095\u001e+\u00f4\u0084s\u0002\u00fb\u00d2\u0018\u00ab+M\u00f7P\u000b\u00de\u0097\u0085\tm\u00d5\u00e80\u00efL\u00fd\u00c0.`\u00cb\u0019\u00fd\u0096q\u00d8\u00ec(\u0006N\u00a8\u00c6\u00d8\u00e7\u00c1\u00da\u00a3\u00ed\u00a1\u00a1\u00c3]\u001fh\u0082\u00aenW\u00b1!\u00b3\u009a\u00cb\u0007\u00a9\u00f7\feRl0\u0080\u0098*\u00d1\u0010\u0086H\u00eeXYo\u0089v\u00a1L\u00fd\u0097\u0087\u00ee5\u00ae\u00d1xV\u00a9\u00d1\u001b\u0096Ry\\ \u00a2J%\u0095\u0006@&\u00bftR\u0018"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           long k2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    g = along;
                                    h = new Integer[19];
                                    w = new fz();
                                    s = new ArrayList();
                                    i = new ArrayList();
                                    f = new ArrayList();
                                    W = new ArrayList();
                                    C = new ArrayList();
                                    e = new ArrayList();
                                    v = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 sx = "\u00eb\u0011\u007f\u00ea<\u009dE_\u0085\u00e9\\JA\u00b5\r\u00b5";
                                 kx = "\u00eb\u0011\u007f\u00ea<\u009dE_\u0085\u00e9\\JA\u00b5\r\u00b5".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u0019\u00fe\u0083q\u009b0\u00b6\u00dfc\u0083du\u00da\r~l>cY\u001f\u00bcR\u00a10\u00b7\u00bb/qeyJ\u001e T\u00b3\u0080\u0097<\u00b1\u0010ATne64\u00f0\u009c\u00d3J\u00ec\u00d0\u001a\u0000K\u00ac2\u00bd\u009ddk\u001am^D";
                  l1 = "\u0019\u00fe\u0083q\u009b0\u00b6\u00dfc\u0083du\u00da\r~l>cY\u001f\u00bcR\u00a10\u00b7\u00bb/qeyJ\u001e T\u00b3\u0080\u0097<\u00b1\u0010ATne64\u00f0\u009c\u00d3J\u00ec\u00d0\u001a\u0000K\u00ac2\u00bd\u009ddk\u001am^D"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3624;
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
            throw new RuntimeException("su/catlean/fz", exception);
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
         throw new RuntimeException("su/catlean/fz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4791;
      if (h[ix] == null) {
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/fz", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = kx;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/fz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
