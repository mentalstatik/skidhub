package su.catlean.game;

import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.font.FontRenderContext;
import java.awt.geom.AffineTransform;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model.o2;

public final class y_ {
   private final char i;
   private final char A;
   @NotNull
   private final Font y;
   @NotNull
   private final Identifier v;
   private final int K;
   @NotNull
   private final Char2ObjectArrayMap e;
   private int x;
   private int B;
   private boolean h;
   private static final long a = xf.a(5705212870405143938L, -3989086442080488318L, MethodHandles.lookup().lookupClass()).a(152662800700077L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map j;

   public y_(char var1, char var2, @NotNull Font var3, long var4, @NotNull Identifier var6, int var7) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var3, a<"t">(3554, 1573227141642317990L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"t">(1637, 1321637852850944800L ^ var4));
      super();
      this.i = var1;
      this.A = var2;
      this.y = var3;
      this.v = var6;
      this.K = var7;
      this.e = new Char2ObjectArrayMap();
   }

   @NotNull
   public final Font H() {
      return this.y;
   }

   @NotNull
   public final Identifier l() {
      return this.v;
   }

   public final int Y() {
      return this.x;
   }

   public final void t(int var1) {
      this.x = var1;
   }

   public final int E() {
      return this.B;
   }

   public final void J(int var1) {
      this.B = var1;
   }

   @Nullable
   public final o2 o(char var1, long var2) {
      var2 = a ^ var2;
      long ix = var2 ^ 72065249820347L;

      try {
         if (!this.h) {
            this.L(ix);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8216534324448237669L, var2);
      }

      return (o2)this.e.get(var1);
   }

   public final void e(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 6751215450143L;
      lz.B(ix).getTextureManager().release(this.v);
      this.e.clear();
      this.x = -1;
      this.B = -1;
      this.h = false;
   }

   public final boolean z(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/y_.txt]
   }

   private final Font d(long var1, char var3) {
      var1 = a ^ var1;

      try {
         if (this.y.canDisplay(var3)) {
            return this.y;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4954462976111914658L, var1);
      }

      return this.y;
   }

   private final void L(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 129974534047868L;
      long jx = var1 ^ 38701959849531L;
      long k = var1 ^ 8104072911726L;

      try {
         if (this.h) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -8044658316727649736L, var1);
      }

      int l = this.A - this.i - 1;
      int i1 = (int)(Math.ceil(Math.sqrt(l)) * 1.5);
      this.e.clear();
      int j1 = 0;
      int k1 = 0;
      int l1 = 0;
      int i2 = 0;
      int j2 = 0;
      int k2 = 0;
      int l2 = 0;
      List list = new ArrayList();
      AffineTransform affinetransform = new AffineTransform();
      FontRenderContext fontrendercontext = new FontRenderContext(affinetransform, true, false);

      while (j1 <= l) {
         char c0 = (char)(this.i + j1);
         Font font = this.d(ix, c0);
         Rectangle2D rectangle2d = font.getStringBounds(String.valueOf(c0), fontrendercontext);
         int i3 = (int)Math.ceil(rectangle2d.getWidth());
         int j3 = (int)Math.ceil(rectangle2d.getHeight());
         j1++;
         l1 = (int)Math.max((double)l1, (double)(j2 + i3));
         i2 = (int)Math.max((double)i2, (double)(k2 + j3));
         int k3 = k1;
         int l3 = i1;
         if (var1 >= 0L) {
            if (k1 >= i1) {
               j2 = 0;
               k2 += l2 + this.K;
               k1 = 0;
               l2 = 0;
            }

            l2 = (int)Math.max((double)l2, (double)j3);
            list.add(new o2(j2, k2, i3, j3, c0, this, k));
            k3 = j2;
            l3 = i3 + this.K;
         }

         j2 = k3 + l3;
         k1++;
         if (var1 < 0L) {
            break;
         }
      }

      BufferedImage bufferedimage = new BufferedImage((int)Math.max((double)(l1 + this.K), 1.0), (int)Math.max((double)(i2 + this.K), 1.0), 2);
      this.x = bufferedimage.getWidth();
      this.B = bufferedimage.getHeight();
      Graphics2D graphics2d = bufferedimage.createGraphics();
      graphics2d.setColor(
         new Color(b<"r">(22774, 2205208030711539905L ^ var1), b<"r">(26035, 8962717565545993605L ^ var1), b<"r">(26035, 8962717565545993605L ^ var1), 0)
      );
      graphics2d.fillRect(0, 0, this.x, this.B);
      graphics2d.setColor(Color.WHITE);
      graphics2d.setRenderingHint(RenderingHints.KEY_FRACTIONALMETRICS, RenderingHints.VALUE_FRACTIONALMETRICS_OFF);
      graphics2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_OFF);
      graphics2d.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
      Iterator iterator = list.iterator();

      while (true) {
         if (iterator.hasNext()) {
            o2 o2 = (o2)iterator.next();
            graphics2d.setFont(this.d(ix, o2.h()));
            graphics2d.drawString(String.valueOf(o2.h()), o2.K(), o2.P() + graphics2d.getFontMetrics().getAscent());
            this.e.put(o2.h(), o2);
            if (var1 <= 0L) {
               break;
            }

            if (var1 >= 0L) {
               continue;
            }
         }

         sf.q.F(this.v, jx, bufferedimage);
         this.h = true;
         break;
      }
   }

   static {
      long i1 = a ^ 90838536401625L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[2];
      int l1 = 0;
      String s1 = "wE\u00a0\u008d\u00e8'\u00c0\u00a9\u008f0\u00c3Uf\u00bdm\u0016\u0018\u00e3\u00d8I\u0014C\u0011X\u00bc\u00d1\u0097\u00c9\u00f92\u00d6\u00af]q\u00a9\u008e\u00ea\u0097\u00b3k\u00eb";
      int i2 = "wE\u00a0\u008d\u00e8'\u00c0\u00a9\u008f0\u00c3Uf\u00bdm\u0016\u0018\u00e3\u00d8I\u0014C\u0011X\u00bc\u00d1\u0097\u00c9\u00f92\u00d6\u00af]q\u00a9\u008e\u00ea\u0097\u00b3k\u00eb"
         .length();
      char c0 = 16;
      int k1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++k1, k1 + c0).getBytes("ISO-8859-1"));
         String s2 = a(abyte2).intern();
         int j2 = -1;
         astring[l1++] = s2;
         if ((k1 += c0) >= i2) {
            b = astring;
            c = new String[2];
            j = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[2];
            int jx = 0;
            String s = "c\u00a9\u00e0\u00d162\u0004\u00b8\u00df\u00134\u00fbn\u0006\u00c2*";
            int k = "c\u00a9\u00e0\u00d162\u0004\u00b8\u00df\u00134\u00fbn\u0006\u00c2*".length();
            byte b0 = 0;

            do {
               j2 = b0;
               b0 += 8;
               byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
               j2 = jx++;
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
                     (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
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
               byte b1 = -1;
               along[j2] = k2;
            } while (b0 < k);

            f = along;
            g = new Integer[2];
            return;
         }

         c0 = s1.charAt(k1);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 32039;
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
            throw new RuntimeException("su/catlean/y_", exception);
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
      String s = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/y_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8681;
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
            throw new RuntimeException("su/catlean/y_", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/y_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
