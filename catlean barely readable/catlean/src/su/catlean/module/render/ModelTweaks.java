package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.client.model.geom.ModelPart.Cube;
import net.minecraft.client.model.geom.ModelPart.Polygon;
import net.minecraft.client.model.geom.ModelPart.Vertex;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.mixin.accessors.ModelPartAccessor;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class ModelTweaks extends Module {
   @NotNull
   public static final ModelTweaks s;
   static final KProperty[] t;
   @NotNull
   private static final BoolSetting c;
   @NotNull
   private static final IntSetting O;
   @NotNull
   private static final List F;
   @NotNull
   private static final List J;
   private static final long a = xf.a(1257061252636965157L, 7657599550048901213L, MethodHandles.lookup().lookupClass()).a(33156899964035L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private ModelTweaks(int var1, int var2, char var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 123300815854228L;
      super(b<"e">(10451, 6732995747925377326L ^ ix), SubCategories.M(), null, jx, 4, null);
   }

   public final boolean N(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 56913026837359L;
      return (Boolean)c.p(this, ix, t[0]);
   }

   public final int t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 95364731281964L;
      return ((Number)O.p(this, ix, t[1])).intValue();
   }

   @NotNull
   public final List v() {
      return F;
   }

   @NotNull
   public final List d() {
      return J;
   }

   @Flow
   private final void T(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModelTweaks.txt]
   }

   @Flow
   private final void q(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModelTweaks.txt]
   }

   private final void J(long param1, Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModelTweaks.txt]
   }

   public final void H(
      @NotNull PoseStack var1,
      @NotNull PlayerModel var2,
      @NotNull wg var3,
      double var4,
      double var6,
      double var8,
      double var10,
      long var12,
      double var14,
      double var16,
      @NotNull zz var18,
      @NotNull Color var19
   ) {
      var12 = a ^ var12;
      long ix = var12 ^ 124404125648747L;
      Intrinsics.checkNotNullParameter(var1, b<"e">(29594, 6284783571168406203L ^ var12));
      Intrinsics.checkNotNullParameter(var2, b<"e">(24769, 8813778329369295342L ^ var12));
      Intrinsics.checkNotNullParameter(var3, b<"e">(5230, 5610124792930553162L ^ var12));
      Intrinsics.checkNotNullParameter(var18, b<"e">(13112, 358942669512632843L ^ var12));
      Intrinsics.checkNotNullParameter(var19, b<"e">(20795, 5998502207143938060L ^ var12));
      var1.pushPose();
      var1.translate(var4, var6, var8);
      var1.scale(0.0555F, 0.0555F, 0.0555F);
      var1.mulPose((Quaternionfc)Axis.XP.rotationDegrees((float)var10));
      var1.mulPose((Quaternionfc)Axis.YP.rotationDegrees((float)var14));
      var1.mulPose((Quaternionfc)Axis.ZP.rotationDegrees((float)var16));
      Matrix4f matrix4f = var1.last().pose();
      boolean flag = false;
      ModelTweaks rt = s;
      ModelPart modelpart = (ModelPart)var18.h().invoke(var2);
      Intrinsics.checkNotNull(matrix4f);
      ModelTweaks.y(modelpart, var3, ix, var19, matrix4f);
      s.y((ModelPart)var18.l().invoke(var2), var3, ix, var19, matrix4f);
      var1.popPose();
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModelTweaks.txt]
   public final void y(@NotNull ModelPart var1, @NotNull wg var2, long var3, @NotNull Color var5, @NotNull Matrix4f var6) {
      var3 = a ^ var3;
      long ix = var3 ^ 25065886271610L;
      int jx = (int)((var3 ^ 74187493042951L) >>> 32);
      long k = (var3 ^ 74187493042951L) << 32 >>> 32;
      long l = var3 ^ 101107921229454L;
      String s1 = xm.a<"m">(-4058607289862085968L, var3);
      Intrinsics.checkNotNullParameter(var1, b<"e">(1084, 2054570185346896598L ^ var3));
      Intrinsics.checkNotNullParameter(var2, b<"e">(20058, 6080239513802021033L ^ var3));
      String sx = s1;
      Intrinsics.checkNotNullParameter(var5, b<"e">(14890, 7228649696108965069L ^ var3));
      Intrinsics.checkNotNullParameter(var6, b<"e">(11232, 6792399099771485461L ^ var3));
      List list = ((ModelPartAccessor)var1).getCuboidsList();
      Intrinsics.checkNotNullExpressionValue(list, b<"e">(28715, 5579635125898323651L ^ var3));
      Iterable iterable = list;
      boolean flag = false;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            Cube cube = (Cube)object;
            boolean flag1 = false;
            Polygon[] apolygon = cube.polygons;
            Intrinsics.checkNotNullExpressionValue(cube.polygons, b<"e">(28887, 4126125315472500276L ^ var3));
            Object[] aobject = apolygon;
            boolean flag2 = false;
            int i1 = 0;
            if (sx == null) {
               break;
            }

            int j1 = aobject.length;

            label48: {
               label47:
               while (i1 < j1) {
                  Object object1 = aobject[i1];
                  Polygon polygon = (Polygon)object1;
                  boolean flag3 = false;
                  Vertex[] avertex = polygon.vertices();
                  boolean flag4 = false;

                  try {
                     var2.U(var6, avertex[0].x(), jx, avertex[0].y(), avertex[0].z(), k).J(ix, avertex[0].u(), avertex[0].v()).q(var5, l);
                     var2.U(var6, avertex[1].x(), jx, avertex[1].y(), avertex[1].z(), k).J(ix, avertex[1].u(), avertex[1].v()).q(var5, l);
                     var2.U(var6, avertex[2].x(), jx, avertex[2].y(), avertex[2].z(), k).J(ix, avertex[2].u(), avertex[2].v()).q(var5, l);
                     var2.U(var6, avertex[3].x(), jx, avertex[3].y(), avertex[3].z(), k).J(ix, avertex[3].u(), avertex[3].v()).q(var5, l);
                     i1++;
                  } catch (NumberFormatException numberformatexception) {
                     throw xm.a<"m">(numberformatexception, -4053981982959563398L, var3);
                  }

                  while (true) {
                     try {
                        s1 = sx;
                        if (var3 <= 0L) {
                           break label48;
                        }

                        if (sx == null) {
                           break label47;
                        }

                        if (sx != null) {
                           break;
                        }
                     } catch (NumberFormatException numberformatexception1) {
                        throw xm.a<"m">(numberformatexception1, -4053981982959563398L, var3);
                     }

                     if (var3 >= 0L) {
                        break label47;
                     }
                  }
               }

               s1 = sx;
            }

            if (s1 != null) {
               continue;
            }
         }

         if (var3 > 0L) {
         }
         break;
      }
   }

   private static final boolean v(Player param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ModelTweaks.txt]
   }

   private static final boolean s(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   private static final boolean m(mz var0) {
      long ix = a ^ 41529652622131L;
      long jx = ix ^ 129804671756690L;
      Intrinsics.checkNotNullParameter(var0, b<"e">(32065, 5503148149325076010L ^ ix));
      return var0.L(jx);
   }

   private static final boolean I(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long l1 = a ^ 133284857828904L;
      long j4 = l1 ^ 98199401836348L;
      int i2 = (int)((l1 ^ 98199401836348L) >>> 32);
      int j2 = (int)((l1 ^ 98199401836348L) << 32 >>> 48);
      int k2 = (int)(j4 << 48 >>> 48);
      long l2 = l1 ^ 80045220666425L;
      long i3 = l1 ^ 87502914679009L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[26];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ModelTweaks/1.txt>";
      int k1 = 3894 /* encrypted table #0, raw/blobs/ModelTweaks/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     d = astring;
                     e = new String[26];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String sx = "\u00f7.=*\u008eq\u00c8\u0096^\u00ed:\u00e6g\u00a2Y\u00f5&~}t\u00a6\u00a7\u00d1\u00b5";
                     int k = "\u00f7.=*\u008eq\u00c8\u0096^\u00ed:\u00e6g\u00a2Y\u00f5&~}t\u00a6\u00a7\u00d1\u00b5".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k3 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k3] = i4;
                                 if (b0 >= k) {
                                    h = along;
                                    i = new Integer[5];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          ModelTweaks.class, b<"e">(13440, 4997570861124106979L ^ l1), b<"e">(22492, 6052265470737471926L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ModelTweaks.class, b<"e">(11883, 4679935525400485904L ^ l1), b<"e">(18487, 6653812261668308548L ^ l1), 0
                                       )
                                    };
                                    t = akproperty;
                                    s = new ModelTweaks(i2, j2, (char)k2);
                                    c = SettingFactory.r(s, b<"e">(29022, 8519642980829167419L ^ l1), true, null, null, c<"h">(25577, 6374369571608350022L ^ l1), i3, null);
                                    O = SettingFactory.i(
                                       s,
                                       l2,
                                       b<"e">(11276, 2254991565790388832L ^ l1),
                                       c<"h">(7220, 4007984455312454301L ^ l1),
                                       new IntRange(3, c<"h">(1866, 3937461882227861984L ^ l1)),
                                       null,
                                       null,
                                       c<"h">(30480, 3902803987356539320L ^ l1),
                                       null
                                    );
                                    F = new ArrayList();
                                    J = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00b7I\u00ca\u00e4\u00ab:a\u0099K\u0014H\u0005\u0012u\u00aa\u0001";
                                 k = "\u00b7I\u00ca\u00e4\u00ab:a\u0099K\u0014H\u0005\u0012u\u00aa\u0001".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           l3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = ")jf^Y\u0019\u008eb\u009bx\u008eU\u0016\u00d6\u001f\u009eF\u008a\u0091\u00fe)#eL\u00f7\u00e5\u00fa\u00d6\u00b0\u00de\u00b9\u001d\u0018\u00d9\u0082\u0005\u00c1\u00bfzN\u00a8x\n\u009e\u007fo\u0082\u00a3H\u008a\u0015&,\u0006\u00e1\u00a77";
                  k1 = ")jf^Y\u0019\u008eb\u009bx\u008eU\u0016\u00d6\u001f\u009eF\u008a\u0091\u00fe)#eL\u00f7\u00e5\u00fa\u00d6\u00b0\u00de\u00b9\u001d\u0018\u00d9\u0082\u0005\u00c1\u00bfzN\u00a8x\n\u009e\u007fo\u0082\u00a3H\u008a\u0015&,\u0006\u00e1\u00a77"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4320;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rt", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String sx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/rt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12329;
      if (i[ix] == null) {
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
         long jx = h[ix];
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
            throw new RuntimeException("su/catlean/rt", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/rt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
