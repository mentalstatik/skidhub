package su.catlean.module.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.render.Render2DEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.model.a;
import su.catlean.model.ch;
import su.catlean.module.Module;

public final class ESP extends Module {
   @NotNull
   public static final ESP e;
   static final KProperty[] Q;
   @NotNull
   private static final EnumSetting d;
   @NotNull
   private static final BoolSetting U;
   @NotNull
   private static final BoolSetting J;
   @NotNull
   private static final ColorSetting v;
   @NotNull
   private static final BoolSetting C;
   private static float q;
   @NotNull
   private static ch P;
   @NotNull
   private static ch G;
   private static final long a = xf.a(-2345985794420133760L, 6837616181137399992L, MethodHandles.lookup().lookupClass()).a(240972694653647L);
   private static final String[] c;
   private static final String[] g;
   private static final Map h = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map n;

   private ESP(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 128189994176495L;
      super(b<"u">(153, 974183828687721954L ^ var1), SubCategories.V(), null, ix, 4, null);
   }

   @NotNull
   public final _n R(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 21674072171106L;
      return (_n)d.p(this, ix, Q[0]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 113157830531259L;
      return (Boolean)U.p(this, ix, Q[1]);
   }

   private final boolean U(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36076946299179L;
      return (Boolean)J.p(this, ix, Q[2]);
   }

   private final Color C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 28855915753445L;
      return (Color)v.p(this, ix, Q[3]);
   }

   private final boolean N(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 83496095961822L;
      return (Boolean)C.p(this, jx, Q[4]);
   }

   @Flow
   public final void K(@NotNull Render2DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ESP.txt]
   }

   public final void Y(@NotNull PoseStack var1, float var2, float var3, long var4, float var6, @NotNull Color var7) {
      var4 = a ^ var4;
      long ix = var4 ^ 131972861206337L;
      long j1 = var4 ^ 73300373094744L;
      int jx = (int)((var4 ^ 73300373094744L) >>> 32);
      int k = (int)((var4 ^ 73300373094744L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      int[] aint1 = xm.a<"m">(-4497830502654876121L, var4);
      Intrinsics.checkNotNullParameter(var1, b<"u">(20369, 9128271686524909077L ^ var4));
      int[] aint = aint1;
      Intrinsics.checkNotNullParameter(var7, b<"u">(8518, 7817809030210902208L ^ var4));
      Matrix4f matrix4f1 = var1.last().pose();
      Intrinsics.checkNotNullExpressionValue(matrix4f1, b<"u">(11933, 1641174571245819661L ^ var4));
      Matrix4f matrix4f = matrix4f1;
      sf.q
         .L(
            matrix4f,
            hh.S(),
            var2,
            var3,
            var6,
            var6,
            var7,
            var7,
            var7,
            var7,
            true,
            this.R(ix).Y().R(),
            this.R(ix).Y().N(),
            this.R(ix).Y().A(),
            jx,
            k,
            this.R(ix).Y().b(),
            (short)l
         );
      if (aint == null) {
         int i1 = xm.a<"m">(-4520738684520532136L, var4);
         xm.a<"m">(++i1, -4488037097602856797L, var4);
      }
   }

   @Flow
   public final void e(@NotNull Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ESP.txt]
   }

   private final float d(float var1, float var2, float var3, long var4) {
      var4 = a ^ var4;

      float f1;
      label17: {
         try {
            if (zi.N.a() > 5) {
               f1 = 1.0F / zi.N.a();
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -4841170675007760141L, var4);
         }

         f1 = 0.016F;
      }

      float f = Math.clamp(f1 * var3, 0.0F, 1.0F);
      return (1.0F - f) * var1 + f * var2;
   }

   static {
      long l2 = a ^ 98865183680053L;
      long i3 = l2 ^ 137642873080410L;
      long j3 = l2 ^ 52388196161660L;
      long k3 = l2 ^ 100089264219161L;
      long l3 = l2 ^ 48301237789838L;
      long i4 = l2 ^ 88849296467618L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/ESP/1.txt>";
      int k2 = 2483 /* encrypted table #0, raw/blobs/ESP/0.txt */;
      char c0 = ' ';
      int j4 = -1;

      label74:
      while (true) {
         String s3 = s2.substring(++j4, j4 + c0);
         int j5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s5 = b(abyte4).intern();
            switch (j5) {
               case 0:
                  astring[j2++] = s5;
                  if ((j4 += c0) >= k2) {
                     c = astring;
                     g = new String[23];
                     n = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[6];
                     int j1 = 0;
                     String s1 = "\u00c2\u009b\u008e`\u00e0 \u009e\u00a6'D\u00ed\u00e2\u00ce\u00a6{\u0001^\u00c6i\u00e5\u0085)\u00c3\u00af\u00c6\u000b'\u00f2U\u00d4\u0013\u00c7";
                     int k1 = "\u00c2\u009b\u008e`\u00e0 \u009e\u00a6'D\u00ed\u00e2\u00ce\u00a6{\u0001^\u00c6i\u00e5\u0085)\u00c3\u00af\u00c6\u000b'\u00f2U\u00d4\u0013\u00c7"
                        .length();
                     byte b1 = 0;

                     label56:
                     while (true) {
                        j5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(j5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        j5 = j1++;
                        long l4 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = l4;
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
                           long i5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[j5] = i5;
                                 if (b1 >= k1) {
                                    i = along1;
                                    j = new Integer[6];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(l2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int jx = 0;
                                    String s = "H\u00067\u00ac\u00d3\u00d6\u00de#H\u00067\u00ac\u00d3\u00d6\u00de#";
                                    int k = "H\u00067\u00ac\u00d3\u00d6\u00de#H\u00067\u00ac\u00d3\u00d6\u00de#".length();
                                    byte b0 = 0;

                                    do {
                                       int k4 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(k4, b0).getBytes("ISO-8859-1");
                                       k4 = jx++;
                                       long l = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       i5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[k4] = i5;
                                    } while (b0 < k);

                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          ESP.class, b<"u">(16582, 8856219326545867693L ^ l2), b<"u">(18203, 9052559079296054395L ^ l2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ESP.class, b<"u">(15475, 8703589140381093648L ^ l2), b<"u">(10279, 6492302913716607831L ^ l2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ESP.class, b<"u">(32715, 4910621617778855086L ^ l2), b<"u">(24843, 4459734128063877738L ^ l2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ESP.class, b<"u">(23685, 8442764082455752695L ^ l2), b<"u">(23417, 6153048752959170579L ^ l2), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ESP.class, b<"u">(27900, 4963730359600258955L ^ l2), b<"u">(15157, 6587957140637468754L ^ l2), 0
                                       )
                                    };
                                    Q = akproperty;
                                    e = new ESP(i3);
                                    d = SettingFactory.P(
                                       e, b<"u">(1244, 5311405794913941427L ^ l2), _n.ARROWS_1, j3, null, null, c<"p">(10242, 6118492804941624388L ^ l2), null
                                    );
                                    U = SettingFactory.r(e, b<"u">(12025, 1679924417087364490L ^ l2), false, null, null, c<"p">(28098, 7506128347074687366L ^ l2), k3, null);
                                    J = SettingFactory.r(e, b<"u">(19634, 4511603890785599450L ^ l2), false, null, null, c<"p">(28098, 7506128347074687366L ^ l2), k3, null);
                                    fh fh = e;
                                    String s4 = b<"u">(6011, 5152281645581198358L ^ l2);
                                    Color color = Color.GREEN;
                                    Intrinsics.checkNotNullExpressionValue(Color.GREEN, b<"u">(5959, 3390275553930339371L ^ l2));
                                    v = SettingFactory.T(fh, s4, color, l3, null, null, c<"p">(28098, 7506128347074687366L ^ l2), null);
                                    C = SettingFactory.r(e, b<"u">(1442, 8480037890429417175L ^ l2), false, null, null, c<"p">(28098, 7506128347074687366L ^ l2), k3, null);
                                    P = new ch(i4, yr.OUT_QUINT, along[1]);
                                    G = new ch(i4, yr.OUT_QUINT, along[0]);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[j5] = i5;
                                 if (b1 < k1) {
                                    continue label56;
                                 }

                                 s1 = "\u00d4\u0090\\e\u00b4\u001e\u0095l\u00abv\u009b=\u0098\u00c4\u0086\b";
                                 k1 = "\u00d4\u0090\\e\u00b4\u001e\u0095l\u00abv\u009b=\u0098\u00c4\u0086\b".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           j5 = j1++;
                           l4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(j4);
                  break;
               default:
                  astring[j2++] = s5;
                  if ((j4 += c0) < k2) {
                     c0 = s2.charAt(j4);
                     continue label74;
                  }

                  s2 = "\u00c1(|\u001c\u00d6\u00bc\u008e\u008b\u00e2\u00f01\u00de5\u00f0m\u0001\u0018\u008d\u00e2}\u00d7IE\u00da\u00aes\u00af\u00ef\u00db\u0090Y\u00d5\u00d4\u0090\u00e7\u0091\u001d)\u00cd\u0017P";
                  k2 = "\u00c1(|\u001c\u00d6\u00bc\u008e\u008b\u00e2\u00f01\u00de5\u00f0m\u0001\u0018\u008d\u00e2}\u00d7IE\u00da\u00aes\u00af\u00ef\u00db\u0090Y\u00d5\u00d4\u0090\u00e7\u0091\u001d)\u00cd\u0017P"
                     .length();
                  c0 = 16;
                  j4 = -1;
            }

            s3 = s2.substring(++j4, j4 + c0);
            j5 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14620;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])h.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/e9", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/e9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22079;
      if (j[ix] == null) {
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
         long jx = i[ix];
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
            throw new RuntimeException("su/catlean/e9", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/e9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
