package su.catlean.model;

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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class kr {
   private final float q;
   private final float w;
   private final boolean O;
   private final boolean z;
   private final boolean p;
   private final boolean v;
   private final boolean K;
   private final boolean o;
   private final boolean s;
   private final boolean u;
   private static int d;
   private static final long a = xf.a(-2806783899436355148L, -4393579014177147013L, MethodHandles.lookup().lookupClass()).a(127273038458561L);
   private static final String[] b;
   private static final String[] c;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public kr(float var1, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      this.q = var1;
      this.w = var2;
      this.O = var3;
      this.z = var4;
      this.p = var5;
      this.v = var6;
      this.K = var7;
      this.o = var8;
      this.s = var9;
      this.u = var10;
   }

   public final float z() {
      return this.q;
   }

   public final float L() {
      return this.w;
   }

   public final boolean b() {
      return this.O;
   }

   public final boolean e() {
      return this.z;
   }

   public final boolean h() {
      return this.p;
   }

   public final boolean O() {
      return this.v;
   }

   public final boolean g() {
      return this.K;
   }

   public final boolean o() {
      return this.o;
   }

   public final boolean E() {
      return this.s;
   }

   public final boolean l() {
      return this.u;
   }

   public final float Y() {
      return this.q;
   }

   public final float m() {
      return this.w;
   }

   public final boolean k() {
      return this.O;
   }

   public final boolean x() {
      return this.z;
   }

   public final boolean N() {
      return this.p;
   }

   public final boolean t() {
      return this.v;
   }

   public final boolean B() {
      return this.K;
   }

   public final boolean D() {
      return this.o;
   }

   public final boolean i() {
      return this.s;
   }

   public final boolean Q() {
      return this.u;
   }

   @NotNull
   public final kr F(float var1, float var2, boolean var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10) {
      return new kr(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static kr Y(
      int param0,
      kr param1,
      float param2,
      short param3,
      float param4,
      boolean param5,
      boolean param6,
      boolean param7,
      short param8,
      boolean param9,
      boolean param10,
      boolean param11,
      boolean param12,
      boolean param13,
      int param14,
      Object param15
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kr.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 108448572907500L;
      boolean flag = this.u;
      boolean flag1 = this.s;
      boolean flag2 = this.o;
      boolean flag3 = this.K;
      boolean flag4 = this.v;
      boolean flag5 = this.p;
      boolean flag6 = this.z;
      boolean flag7 = this.O;
      float fx = this.w;
      float f1 = this.q;
      return a<"z">(2201, 9121806075246755364L ^ i)
         + f1
         + a<"z">(19051, 2669535790453095636L ^ i)
         + fx
         + a<"z">(28498, 347141653937379820L ^ i)
         + flag7
         + a<"z">(10218, 8624090368359272784L ^ i)
         + flag6
         + a<"z">(27159, 5695466577935916203L ^ i)
         + flag5
         + a<"z">(9988, 7152013554943365565L ^ i)
         + flag4
         + a<"z">(3651, 8575473793810413811L ^ i)
         + flag3
         + a<"z">(3545, 2709906228070792033L ^ i)
         + flag2
         + a<"z">(9188, 7347706884495250783L ^ i)
         + flag1
         + a<"z">(15566, 1914545445454613119L ^ i)
         + flag
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 19978206036900L;
      int l = Float.hashCode(this.q);
      int i1 = xm.a<"m">(7897167076987006737L, i);
      l = l * b<"z">(16093, 4069490323678719218L ^ i) + Float.hashCode(this.w);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.O);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.z);
      int j = i1;
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.p);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.v);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.K);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.o);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.s);
      l = l * b<"z">(4021, 6029390278659104151L ^ i) + Boolean.hashCode(this.u);
      if (j == 0) {
         int k = xm.a<"m">(7894014565365242774L, i);
         xm.a<"m">(++k, 7888470894707270765L, i);
      }

      return l;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/kr.txt]
   }

   public static void b(int var0) {
      d = var0;
   }

   public static int A() {
      return d;
   }

   public static int K() {
      int i = A();

      try {
         return i == 0 ? 124 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   static {
      long l1 = a ^ 92294729565224L;
      xm.a<"m">(0, -6180210666064477750L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/kr/1.txt>";
      int k1 = 795 /* encrypted table #0, raw/blobs/kr/0.txt */;
      char c0 = ' ';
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
                     b = astring;
                     c = new String[10];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int j = 0;
                     String sx = "8\u0086\u0081=\r\u00a7\u000e\u009am\u00a0~\u00c5\u00b19\u0015(,Rl\u0006\u00fb\u00ac]\u00cfb\u00dfGn\u0001\u00ae\u00d1\u00cc[\u00eaYaEM\u0011b\u0017\u00b2\u0087AZs9\u00bf*\u00da%\u0012$\u0003\u00bc\u0019";
                     int k = "8\u0086\u0081=\r\u00a7\u000e\u009am\u00a0~\u00c5\u00b19\u0015(,Rl\u0006\u00fb\u00ac]\u00cfb\u00dfGn\u0001\u00ae\u00d1\u00cc[\u00eaYaEM\u0011b\u0017\u00b2\u0087AZs9\u00bf*\u00da%\u0012$\u0003\u00bc\u0019"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = sx.substring(l2, b0).getBytes("ISO-8859-1");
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
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[9];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 sx = "\u00a2C.X*\u00ec\u00f6\u0099\u00ca\u001a\u00f8q\r\u00e6\u00d9\\";
                                 k = "\u00a2C.X*\u00ec\u00f6\u0099\u00ca\u001a\u00f8q\r\u00e6\u00d9\\".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = sx.substring(b1, b0).getBytes("ISO-8859-1");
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

                  s1 = "\u00bax \u008c\u00f40\u00e2\u00ab\u00b4\u0090/\u0014\u001fA`\u00da\u00c1I\u00ca\u00c6\b\u00d7\u00aa\u00bc\u0015\u0082\u0010X\u00c8\u0097Yl ch\u00ae\u00c9\u0016X\u00dbF\u00de\b\u0086l\u00f4\u00e3H#\u00c4|)\u00f46\u0088\u00f6\u0095Zm7\\aps\u0082";
                  k1 = "\u00bax \u008c\u00f40\u00e2\u00ab\u00b4\u0090/\u0014\u001fA`\u00da\u00c1I\u00ca\u00c6\b\u00d7\u00aa\u00bc\u0015\u0082\u0010X\u00c8\u0097Yl ch\u00ae\u00c9\u0016X\u00dbF\u00de\b\u0086l\u00f4\u00e3H#\u00c4|)\u00f46\u0088\u00f6\u0095Zm7\\aps\u0082"
                     .length();
                  c0 = ' ';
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
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1719;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kr", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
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
      long j = (Long)var3[1];
      String sx = a(i, j);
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
         throw new RuntimeException("su/catlean/kr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15980;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kr", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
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
         throw new RuntimeException("su/catlean/kr" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
