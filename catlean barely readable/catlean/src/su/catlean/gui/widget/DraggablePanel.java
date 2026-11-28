package su.catlean.gui.widget;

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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public abstract class DraggablePanel {
   @NotNull
   private String d;
   private float S;
   private float c;
   private float F;
   private float o;
   private float A;
   private float z;
   @Nullable
   private oa K;
   private float i;
   private float k;
   private boolean q;
   private boolean e;
   private boolean L;
   private boolean r;
   private static int[] w;
   private static final long m = xf.a(4113348205518996576L, 8944398286406504434L, MethodHandles.lookup().lookupClass()).a(91456360245140L);
   private static final String[] X;
   private static final String[] ab;
   private static final Map bb = new HashMap(13);
   private static final long[] cb;
   private static final Integer[] db;
   private static final Map eb;

   public DraggablePanel(@NotNull String var1, float var2, long var3, float var5, float var6, float var7) {
      var3 = m ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"y">(30594, 4665370700777568987L ^ var3));
      super();
      this.d = var1;
      this.S = var2;
      this.c = var5;
      this.F = var6;
      this.o = var7;
      this.A = this.F;
      this.z = this.o;
   }

   public DraggablePanel(String var1, float var2, float var3, float var4, long var5, float var7, int var8, DefaultConstructorMarker var9) {
      var5 = m ^ var5;
      long ix = var5 ^ 29170917076085L;
      if ((var8 & 2) != 0) {
         var2 = 50.0F;
      }

      if ((var8 & 4) != 0) {
         var3 = 50.0F;
      }

      if ((var8 & c<"x">(8985, 3892389336670710989L ^ var5)) != 0) {
         var4 = 230.0F;
      }

      if ((var8 & c<"x">(9276, 8740722090806651883L ^ var5)) != 0) {
         var7 = 180.0F;
      }

      this(var1, var2, ix, var3, var4, var7);
   }

   @NotNull
   public final String i() {
      return this.d;
   }

   public final void B(@NotNull String var1, long var2) {
      var2 = m ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"y">(875, 4629249929182367108L ^ var2));
      this.d = var1;
   }

   public final float U() {
      return this.S;
   }

   public final void w(float var1) {
      this.S = var1;
   }

   public final float q() {
      return this.c;
   }

   public final void g(float var1) {
      this.c = var1;
   }

   public final float J() {
      return this.F;
   }

   public final void c(float var1) {
      this.F = var1;
   }

   public final float w() {
      return this.o;
   }

   public final void B(float var1) {
      this.o = var1;
   }

   @Nullable
   public final oa W() {
      return this.K;
   }

   public final void K(@Nullable oa var1) {
      this.K = var1;
   }

   public final void E() {
      this.r = true;
   }

   public abstract void l(long var1);

   public void u(@NotNull GuiGraphicsExtractor param1, int param2, long param3, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DraggablePanel.txt]
   }

   public void Z(float param1, long param2, float param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DraggablePanel.txt]
   }

   public void q(long param1, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DraggablePanel.txt]
   }

   public void b(int param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DraggablePanel.txt]
   }

   public void c(double var1, double var3, long var5, double var7) {
   }

   public final void r() {
      this.q = false;
      this.e = false;
      this.L = false;
      ConfigScreen.t.i(null);
   }

   public static void m(int[] var0) {
      w = var0;
   }

   public static int[] Q() {
      return w;
   }

   static {
      long l1 = m ^ 32035037370362L;
      xm.a<"m">(null, 7188299157568114102L, l1);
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
      String s1 = "\u0016\u009bZq;\u008c^\u00e9\u0003(\u00073H[\u00bd\u00fc 3\u00ec\u00cf\u00bb\u00b9g\u00b5\u00e8\u00ce\u00e2\u00eb.e\u00ad\u00cea\u00c9y\u00c5<&0Z\u0092\u009c;\u00fb\u00d0t}\u0013\u008a\u0010\u00a4w\u0011\u0012\u00e1o0S\u00e8\u00e7\u00f2\u001c\u00e7\u0086.a";
      int k1 = "\u0016\u009bZq;\u008c^\u00e9\u0003(\u00073H[\u00bd\u00fc 3\u00ec\u00cf\u00bb\u00b9g\u00b5\u00e8\u00ce\u00e2\u00eb.e\u00ad\u00cea\u00c9y\u00c5<&0Z\u0092\u009c;\u00fb\u00d0t}\u0013\u008a\u0010\u00a4w\u0011\u0012\u00e1o0S\u00e8\u00e7\u00f2\u001c\u00e7\u0086.a"
         .length();
      char c0 = 16;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     X = astring;
                     ab = new String[5];
                     eb = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int j = 0;
                     String s = "+\u00e6@\u00e2\u0095\u00e7\u0012\f<;\u00cdO`_\u00c3<\u00e5\u00b9C\u00d5\u00d9\u0097\u00fc\"~4\u00ab\u00e1\u00ab\u0017t\u0000\u00ea2r\\=B\u0010{*\u00b7\u00d8\u00af\u0014\u00a6f=\u00f6\u0004\u00b6\u00a5vZb%T{\u00a5\u0084he~K";
                     int kx = "+\u00e6@\u00e2\u0095\u00e7\u0012\f<;\u00cdO`_\u00c3<\u00e5\u00b9C\u00d5\u00d9\u0097\u00fc\"~4\u00ab\u00e1\u00ab\u0017t\u0000\u00ea2r\\=B\u0010{*\u00b7\u00d8\u00af\u0014\u00a6f=\u00f6\u0004\u00b6\u00a5vZb%T{\u00a5\u0084he~K"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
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
                                    cb = along;
                                    db = new Integer[10];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = ":u\u001e\n\u00fbp\u00f7:\u00d1jF\u0001\u001f\\2e";
                                 kx = ":u\u001e\n\u00fbp\u00f7:\u00d1jF\u0001\u001f\\2e".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00e4\u00c6\u00f1\u00b3\u00d5C\u00b6\u0092\u0010\u00e3S\u0018:\u0086\u00f15\u0018<s\u0090\u000b!\u00dc\u001b\u00fb\u000e\f!\u0004\bW\u00ed\u00ed\u00e8\u00a4\u00ffOW\u00ce1J";
                  k1 = "\u00e4\u00c6\u00f1\u00b3\u00d5C\u00b6\u0092\u0010\u00e3S\u0018:\u0086\u00f15\u0018<s\u0090\u000b!\u00dc\u001b\u00fb\u000e\f!\u0004\bW\u00ed\u00ed\u00e8\u00a4\u00ffOW\u00ce1J"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < j - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 258;
      if (ab[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])bb.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               bb.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/nh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = X[ix].getBytes("ISO-8859-1");
         ab[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return ab[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/nh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6723;
      if (db[ix] == null) {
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
         long j = cb[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])eb.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               eb.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/nh", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         db[ix] = kx;
      }

      return db[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = c(ix, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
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
         throw new RuntimeException("su/catlean/nh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
