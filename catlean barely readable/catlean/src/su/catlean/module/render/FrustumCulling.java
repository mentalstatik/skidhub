package su.catlean.module.render;

import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.w2;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class FrustumCulling extends Module {
   @NotNull
   public static final FrustumCulling Y;
   static final KProperty[] C;
   @NotNull
   private static final ColorSetting g;
   @NotNull
   private static final ColorSetting a;
   @NotNull
   private static final ColorSetting Q;
   @NotNull
   private static final IntSetting d;
   @NotNull
   private static final Color y;
   @NotNull
   private static final List P;
   private static final long c = xf.a(807878619190306168L, 3800841412356204894L, MethodHandles.lookup().lookupClass()).a(99457013146088L);
   private static final String[] e;
   private static final String[] h;
   private static final Map i = new HashMap(13);
   private static final long[] j;
   private static final Integer[] n;
   private static final Map o;

   private FrustumCulling(short var1, int var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ c;
      long jx = ix ^ 43409269332359L;
      super(b<"o">(8268, 5219359226604585036L ^ ix), SubCategories.M(), null, jx, 4, null);
   }

   private final Color i(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 76460730955041L;
      return (Color)g.p(this, ix, C[0]);
   }

   private final Color b(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 22349019510190L;
      return (Color)a.p(this, ix, C[1]);
   }

   private final Color U(long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 27732829796006L;
      return (Color)Q.p(this, ix, C[2]);
   }

   private final int O(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ c;
      long jx = ix ^ 71115080531615L;
      return ((Number)d.p(this, jx, C[3])).intValue();
   }

   @Override
   public void D(int var1, int var2) {
      P.clear();
   }

   @Override
   public void P(long var1) {
      P.clear();
   }

   @Flow
   private final void b(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FrustumCulling.txt]
   }

   private final void v(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ c;
      long jx = ix ^ 49878277067216L;
      long k = ix ^ 130330097108390L;
      long l = ix ^ 11241272234768L;
      long i1 = ix ^ 15676159656906L;
      Vec3 vec31 = this.h((Entity)lz.l(k), i1).add(lz.l(k).getDeltaMovement().scale(10.0));
      Intrinsics.checkNotNullExpressionValue(vec31, b<"o">(22017, 62890974756142991L ^ ix));
      Vec3 vec3 = vec31;
      P.add(
         new w2(
            (float)(vec3.x + sp.N(-48.0F, 48.0F, false, 4, l, null)),
            (float)(vec3.y + 4.0F + sp.N(-2.0F, 2.0F, false, 4, l, null)),
            (float)(vec3.z + sp.N(-48.0F, 48.0F, false, 4, l, null)),
            0.0F,
            0.0F,
            0.0F,
            jx,
            0.0F,
            0.0F,
            0.0F,
            0,
            0.0F,
            0.0F,
            0,
            0,
            c<"b">(14122, 5888073366370943792L ^ ix),
            null
         )
      );
   }

   @Flow(
      priority = -10
   )
   private final void U(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FrustumCulling.txt]
   }

   private final void u(
      wg param1, Matrix4f param2, float param3, float param4, float param5, float param6, int param7, float param8, float param9, char param10, short param11
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/FrustumCulling.txt]
   }

   private final Vec3 z(float var1, float var2, float var3, float var4, float var5, float var6, double var7) {
      double d0 = Math.sin(var7);
      double d1 = Math.cos(var7);
      float f = var1 - var4;
      float f1 = var3 - var6;
      float f2 = var2 - var5;
      double d2 = f * d1 + f1 * d0;
      double d3 = -f * d0 + f1 * d1;
      return new Vec3(var4 + d2, (double)var5 + f2, var6 + d3);
   }

   static {
      long l1 = c ^ 120358569382881L;
      long k4 = l1 ^ 28995431836134L;
      int i2 = (int)((l1 ^ 28995431836134L) >>> 48);
      int j2 = (int)((l1 ^ 28995431836134L) << 16 >>> 32);
      int k2 = (int)(k4 << 48 >>> 48);
      long l2 = l1 ^ 115181801688299L;
      long i3 = l1 ^ 22349303321978L;
      long j3 = l1 ^ 109830493255989L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/FrustumCulling/1.txt>";
      int k1 = 2100 /* encrypted table #0, raw/blobs/FrustumCulling/0.txt */;
      char c0 = '@';
      int k3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k3, k3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s6 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s6;
                  if ((k3 += c0) >= k1) {
                     e = astring;
                     h = new String[20];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[14];
                     int jx = 0;
                     String s = "\u0095\u000b\u00124\u009d\u00f1\u00f6\u0080%\u00ce=\u00cb\u0082\u008f\u008c y\u00a3L+\u00fag\u00f2\u00e1\u00b9\r\u00b9$\u00da>Z*\u00e0L\u0007\u0099\u0015A\u00cc\u00f4\u00f0\u008bXX\u00b5\u0013\u000b\u00f5\u00e3m\u00f5\u00ef<\u00cf\u00f9gQ\u00dd\u0089(jL\u0019 \u0084X\u009e5\u0013X\u00a9_\u00d6sb\r\u00dd\u00ab\u00f7\u00ee\u00c4Rc\u00a4\u00d7\u0096\u00f2\u0094\u0084H\u008eG\\\u00d4\u008a\u009c";
                     int k = "\u0095\u000b\u00124\u009d\u00f1\u00f6\u0080%\u00ce=\u00cb\u0082\u008f\u008c y\u00a3L+\u00fag\u00f2\u00e1\u00b9\r\u00b9$\u00da>Z*\u00e0L\u0007\u0099\u0015A\u00cc\u00f4\u00f0\u008bXX\u00b5\u0013\u000b\u00f5\u00e3m\u00f5\u00ef<\u00cf\u00f9gQ\u00dd\u0089(jL\u0019 \u0084X\u009e5\u0013X\u00a9_\u00d6sb\r\u00dd\u00ab\u00f7\u00ee\u00c4Rc\u00a4\u00d7\u0096\u00f2\u0094\u0084H\u008eG\\\u00d4\u008a\u009c"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int l3 = jx++;
                        long i4 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = i4;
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
                           long j4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[l3] = j4;
                                 if (b0 >= k) {
                                    j = along;
                                    n = new Integer[14];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          FrustumCulling.class, b<"o">(27386, 1347091489059661600L ^ l1), b<"o">(12088, 3853837403547050748L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          FrustumCulling.class, b<"o">(7091, 1987131813946693238L ^ l1), b<"o">(26400, 9043705411281808120L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          FrustumCulling.class, b<"o">(9758, 5927860692166257616L ^ l1), b<"o">(14376, 8986133458750649826L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          FrustumCulling.class, b<"o">(5571, 7877933399544567818L ^ l1), b<"o">(12267, 7663896370384937520L ^ l1), 0
                                       )
                                    };
                                    C = akproperty;
                                    Y = new FrustumCulling((short)i2, j2, k2);
                                    fh fh = Y;
                                    String s3 = b<"o">(19612, 1374827791660335444L ^ l1);
                                    Color color = Color.YELLOW;
                                    Intrinsics.checkNotNullExpressionValue(Color.YELLOW, b<"o">(1994, 2258590726664653313L ^ l1));
                                    g = SettingFactory.T(fh, s3, color, j3, null, null, c<"b">(16004, 6620791837718982361L ^ l1), null);
                                    fh fhx = Y;
                                    String s4 = b<"o">(4452, 8926911835255774375L ^ l1);
                                    sf sf = sf.q;
                                    Color color1 = Color.YELLOW;
                                    Intrinsics.checkNotNullExpressionValue(Color.YELLOW, b<"o">(7775, 4649167052427269011L ^ l1));
                                    a = SettingFactory.T(fhx, s4, sf.x(l2, color1, 0.2F), j3, null, null, c<"b">(6544, 8895176026617186758L ^ l1), null);
                                    fh fhxx = Y;
                                    String s5 = b<"o">(31184, 5503313522927432735L ^ l1);
                                    sf sfx = sf.q;
                                    Color color2 = Color.ORANGE;
                                    Intrinsics.checkNotNullExpressionValue(Color.ORANGE, b<"o">(12598, 5580482487884496113L ^ l1));
                                    Q = SettingFactory.T(fhxx, s5, sfx.x(l2, color2, 0.2F), j3, null, null, c<"b">(6544, 8895176026617186758L ^ l1), null);
                                    d = SettingFactory.i(
                                       Y,
                                       i3,
                                       b<"o">(28779, 1335809979277966761L ^ l1),
                                       c<"b">(29337, 1251362845664502469L ^ l1),
                                       new IntRange(0, c<"b">(1144, 8266835803510772783L ^ l1)),
                                       null,
                                       null,
                                       c<"b">(26267, 2179970693074515649L ^ l1),
                                       null
                                    );
                                    y = new Color(
                                       c<"b">(14054, 7797799010005886653L ^ l1),
                                       c<"b">(30417, 1183689561402926724L ^ l1),
                                       c<"b">(30417, 1183689561402926724L ^ l1)
                                    );
                                    P = new ArrayList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l3] = j4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00ee\u0092\u00c4\u0091\u00d4\u00c1Ln[2\u00bf\u00ee:\u00a0\u0001^";
                                 k = "\u00ee\u0092\u00c4\u0091\u00d4\u00c1Ln[2\u00bf\u00ee:\u00a0\u0001^".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l3 = jx++;
                           i4 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(k3);
                  break;
               default:
                  astring[j1++] = s6;
                  if ((k3 += c0) < k1) {
                     c0 = s1.charAt(k3);
                     continue label54;
                  }

                  s1 = "\u0083\u00a1\u00f4\u00d6\u008bA\u00c1\u009e\u008f\u00d8\u00d6\u00ae\u001c\u00f9zo\u001d\u0016\u00ecG-\u00d8%\u00de\u0016\u00dby\u00ddefo:x\u00f6\u00b0Rc\u00fd\u00f8?\u00f1\u0006\u00f3'\u00a4\u00bb\u0089F\u008f\u00aeI\u0010\u001b\u008a\u00dcU\u0018EV\u00d6\u00a7\u001bA\u00f0PJ\u001d\u00f1\u00fa`\u0081hz\u00e4I\u0098z\u00b2t\u00cc\u00e6";
                  k1 = "\u0083\u00a1\u00f4\u00d6\u008bA\u00c1\u009e\u008f\u00d8\u00d6\u00ae\u001c\u00f9zo\u001d\u0016\u00ecG-\u00d8%\u00de\u0016\u00dby\u00ddefo:x\u00f6\u00b0Rc\u00fd\u00f8?\u00f1\u0006\u00f3'\u00a4\u00bb\u0089F\u008f\u00aeI\u0010\u001b\u008a\u00dcU\u0018EV\u00d6\u00a7\u001bA\u00f0PJ\u001d\u00f1\u00fa`\u0081hz\u00e4I\u0098z\u00b2t\u00cc\u00e6"
                     .length();
                  c0 = '8';
                  k3 = -1;
            }

            s2 = s1.substring(++k3, k3 + c0);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6667;
      if (h[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])i.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rq", exception);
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
         throw new RuntimeException("su/catlean/rq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 1936;
      if (n[ix] == null) {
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
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/rq", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         n[ix] = k;
      }

      return n[ix];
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
         throw new RuntimeException("su/catlean/rq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
