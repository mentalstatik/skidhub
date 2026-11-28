package su.catlean.render;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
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
import kotlin.ranges.RangesKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.player.LocalPlayer;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fc;

public final class ep extends ed {
   @NotNull
   public static final ep R;
   private static float i;
   private static final long b = xf.a(2749248288245623907L, 3664052607168528361L, MethodHandles.lookup().lookupClass()).a(133481994248998L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] j;
   private static final Map k;

   private ep(int var1, int var2, int var3) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long jx = ix ^ 35899502049625L;
      super(jx, b<"u">(25718, 6067652540064995785L ^ ix));
   }

   public final float q() {
      return i;
   }

   public final void o(float var1) {
      i = var1;
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long ix = var2 ^ 25977613173162L;
      long jx = var2 ^ 140039258183302L;
      long kx = var2 ^ 49540222970726L;
      long l = var2 ^ 63946784799523L;
      long i1 = var2 ^ 43431584099977L;
      long j1 = var2 ^ 21609790716019L;
      int i2 = xm.a<"m">(-3062965587387560053L, var2);
      Intrinsics.checkNotNullParameter(var1, b<"u">(1224, 5143080394099074500L ^ var2));
      int k1 = i2;
      Color color = zo.p.P(0, j1);
      float fx = lz.B(ix).getWindow().getGuiScaledWidth() / 2.0F;
      float f1 = lz.B(ix).getWindow().getGuiScaledHeight() / 2.0F;
      LocalPlayer localplayer = lz.B(ix).player;
      Intrinsics.checkNotNull(localplayer);
      float f2 = 3.0F - localplayer.getAttackStrengthScale(0.5F) * 3.0F + RangesKt.coerceIn(kk.Q.D() * 10.0F, 0.0F, 3.0F);
      float f3 = sf.q.E(i, f2, sf.q.a(jx)) + 7.0F;
      i = f2;
      VertexFormat vertexformat = DefaultVertexFormat.POSITION_COLOR;
      Intrinsics.checkNotNullExpressionValue(DefaultVertexFormat.POSITION_COLOR, b<"u">(1017, 2777355552550036214L ^ var2));
      wg wg = new wg(vertexformat, d<"m">(5464, 2114033857000160268L ^ var2), false, 4, l, null);
      sf sfxxxxxxx = sf.q;
      float f4 = fx - 1.0F;
      float f12 = f1 - 6.0F + f3;
      Color[] acolor = new Color[1];
      Color color1 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"u">(4653, 415425816504677156L ^ var2));
      acolor[0] = color1;
      sfxxxxxxx.W(wg, f4, f12, kx, 2.0F, 4.0F, acolor);
      sf sfx = sf.q;
      float f5 = fx - 0.5F;
      f12 = f1 - 5.5F + f3;
      acolor = new Color[]{color};
      sfx.W(wg, f5, f12, kx, 1.0F, 3.0F, acolor);
      sf sfxx = sf.q;
      float f6 = fx - 1.0F;
      f12 = f1 + 2.0F - f3;
      acolor = new Color[1];
      color1 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"u">(26719, 6681887970206402897L ^ var2));
      acolor[0] = color1;
      sfxx.W(wg, f6, f12, kx, 2.0F, 4.0F, acolor);
      sf sfxxx = sf.q;
      float f7 = fx - 0.5F;
      f12 = f1 + 2.5F - f3;
      acolor = new Color[]{color};
      sfxxx.W(wg, f7, f12, kx, 1.0F, 3.0F, acolor);
      sf sfxxxx = sf.q;
      float f8 = fx - 6.0F + f3;
      f12 = f1 - 1.0F;
      acolor = new Color[1];
      color1 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"u">(26719, 6681887970206402897L ^ var2));
      acolor[0] = color1;
      sfxxxx.W(wg, f8, f12, kx, 4.0F, 2.0F, acolor);
      sf sfxxxxx = sf.q;
      float f9 = fx - 5.5F + f3;
      f12 = f1 - 0.5F;
      acolor = new Color[]{color};
      sfxxxxx.W(wg, f9, f12, kx, 3.0F, 1.0F, acolor);
      sf sfxxxxxx = sf.q;
      float f10 = fx + 2.0F - f3;
      f12 = f1 - 1.0F;
      acolor = new Color[1];
      color1 = Color.BLACK;
      Intrinsics.checkNotNullExpressionValue(Color.BLACK, b<"u">(26719, 6681887970206402897L ^ var2));
      acolor[0] = color1;
      sfxxxxxx.W(wg, f10, f12, kx, 4.0F, 2.0F, acolor);
      sf sfxxxxxxx = sf.q;
      float f11 = fx + 2.5F - f3;
      f12 = f1 - 0.5F;
      acolor = new Color[]{color};
      sfxxxxxxx.W(wg, f11, f12, kx, 3.0F, 1.0F, acolor);
      wg.P(wg, l0.f.k(), null, null, null, new Matrix3x2f((Matrix3x2fc)var1.pose()), null, null, d<"m">(32567, 3475881686159971938L ^ var2), null, i1);
      if (k1 == 0) {
         int l1 = xm.a<"m">(-3148772992571055530L, var2);
         xm.a<"m">(++l1, -3118433010603041363L, var2);
      }
   }

   static {
      long l1 = b ^ 123459627425678L;
      long j3 = l1 ^ 116502771504826L;
      int i2 = (int)((l1 ^ 116502771504826L) >>> 32);
      int j2 = (int)((l1 ^ 116502771504826L) << 32 >>> 48);
      int k2 = (int)(j3 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j1 = 0;
      String s1 = "\u00aa*?t4 \u00ec\u00c9\u00e1\u0011\u00aa\u00d0\rR\u0095\u0001\u00a7\u00fbTDM\u00b4v\u00d2\u00d9W\u0010\u0002\u001a\u0013\u0097\u00a9\u0010\u0012\u00cb:\u0085\u00b4\u00df<k\u0019?C\u00e8\u00a2\u000eU\u0086\u0018\u008d\u00cdj\u00b2\u001a\u00fa\t\u0016G\u0000\u00b6\u00958\u00c4\u00a6\u00d9d\n\u00028X\u00fd\u009e5";
      int k1 = "\u00aa*?t4 \u00ec\u00c9\u00e1\u0011\u00aa\u00d0\rR\u0095\u0001\u00a7\u00fbTDM\u00b4v\u00d2\u00d9W\u0010\u0002\u001a\u0013\u0097\u00a9\u0010\u0012\u00cb:\u0085\u00b4\u00df<k\u0019?C\u00e8\u00a2\u000eU\u0086\u0018\u008d\u00cdj\u00b2\u001a\u00fa\t\u0016G\u0000\u00b6\u00958\u00c4\u00a6\u00d9d\n\u00028X\u00fd\u009e5"
         .length();
      char c0 = ' ';
      int l2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     d = astring;
                     f = new String[5];
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int jx = 0;
                     String s = "\u0086]\u00af&<a4\u00cc\u00e7b\u00abh\u0084\u00c4\u00ad\u00f6";
                     int kx = "\u0086]\u00af&<a4\u00cc\u00e7b\u00abh\u0084\u00c4\u00ad\u00f6".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int i3 = jx++;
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
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[i3] = k3;
                     } while (b0 < kx);

                     h = along;
                     j = new Integer[2];
                     R = new ep(i2, j2, k2);
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label45;
                  }

                  s1 = "r\u001b\u009d\u0090\u00d5K+\u0099o\u00dd;\u0085r\u00fa\u0004\u0001\u0010\u0098q\u00b3x6\u00fb\u00b2\u009a\u008dj<\u00ffn\u0005a\u0000";
                  k1 = "r\u001b\u009d\u0090\u00d5K+\u0099o\u00dd;\u0085r\u00fa\u0004\u0001\u0010\u0098q\u00b3x6\u00fb\u00b2\u009a\u008dj<\u00ffn\u0005a\u0000"
                     .length();
                  c0 = 16;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
         }
      }
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29835;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ep", exception);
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
         f[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/ep" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31954;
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ep", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = kx;
      }

      return j[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/ep" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
