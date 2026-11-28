package su.catlean.world;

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
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class or {
   @NotNull
   private final BlockPos e;
   @NotNull
   private final Direction C;
   private final float U;
   private final float R;
   private static final long a = xf.a(-3951773389088930625L, 7841695918577575104L, MethodHandles.lookup().lookupClass()).a(54621157643464L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public or(@NotNull BlockPos var1, long var2, @NotNull Direction var4, float var5, float var6) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"l">(5136, 5682081682239131073L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"l">(7783, 5004311286527723442L ^ var2));
      super();
      this.e = var1;
      this.C = var4;
      this.U = var5;
      this.R = var6;
   }

   @NotNull
   public final BlockPos E() {
      return this.e;
   }

   @NotNull
   public final Direction K() {
      return this.C;
   }

   public final float Z() {
      return this.U;
   }

   public final float h() {
      return this.R;
   }

   @NotNull
   public final BlockPos x() {
      return this.e;
   }

   @NotNull
   public final Direction o() {
      return this.C;
   }

   public final float Q() {
      return this.U;
   }

   public final float t() {
      return this.R;
   }

   @NotNull
   public final or Z(@NotNull BlockPos var1, long var2, @NotNull Direction var4, float var5, float var6) {
      var2 = a ^ var2;
      long i = var2 ^ 10931090011548L;
      Intrinsics.checkNotNullParameter(var1, a<"l">(12935, 260106512191443678L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"l">(30735, 2117290283782740051L ^ var2));
      return new or(var1, i, var4, var5, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 55705021147316L;
      float fx = this.R;
      float f1 = this.U;
      Direction direction = this.C;
      BlockPos blockpos = this.e;
      return a<"l">(2944, 6083242083716565812L ^ i)
         + blockpos
         + a<"l">(29748, 2770720508272309380L ^ i)
         + direction
         + a<"l">(12852, 8953984559718511239L ^ i)
         + f1
         + a<"l">(12562, 4007351073266020772L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 56125639887997L;
      int j = this.e.hashCode();
      j = j * b<"r">(15695, 2367322710812337613L ^ i) + this.C.hashCode();
      j = j * b<"r">(3972, 6671058054255023876L ^ i) + Float.hashCode(this.U);
      return j * b<"r">(3972, 6671058054255023876L ^ i) + Float.hashCode(this.R);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/or.txt]
   }

   static {
      long i1 = a ^ 42819707971630L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int k1 = 0;
      String s1 = "V:\u0013{ow\u00a5\u0013\u00e1\u0090\u00ea\u00e8\u0004\u00ed\u0082\u00b0^r\u00ee\u00fd\u00e1\u008b\u0004$vw\u0015*\u00f7\u00dc\u00f0;\u0010\u0090\u008c\u00cbz\u0082\\\u00b4\u00b1\u0099\u00fd#\u00f0n\u00ad\u0018\u00b3\u0010^<\u00b9\u00c3-f\u00fa\u00e9\u0089v\f>\u00df\u00ba\u00e2\u0017\u0010\u00a2$\u00b2]7WE\u00a2\u0083D\u000b\u00a4E\u00a11\u00fe\u0010\u008etJ#\u00f0\u00fa\u0003p\u00a2\u001f5#\u00f23\u00f4j \u001fF{\u00ff\u0000\u00f1\u0007\u0084\u0019\u0015\u00b9\u00bcM\u00ae\u00fc\u001e2\u00de\u0004\u0092\u009c\u00db\u0083\u00eb\u00ab\u0089\u00d10\u0092r3\u0099";
      int l1 = "V:\u0013{ow\u00a5\u0013\u00e1\u0090\u00ea\u00e8\u0004\u00ed\u0082\u00b0^r\u00ee\u00fd\u00e1\u008b\u0004$vw\u0015*\u00f7\u00dc\u00f0;\u0010\u0090\u008c\u00cbz\u0082\\\u00b4\u00b1\u0099\u00fd#\u00f0n\u00ad\u0018\u00b3\u0010^<\u00b9\u00c3-f\u00fa\u00e9\u0089v\f>\u00df\u00ba\u00e2\u0017\u0010\u00a2$\u00b2]7WE\u00a2\u0083D\u000b\u00a4E\u00a11\u00fe\u0010\u008etJ#\u00f0\u00fa\u0003p\u00a2\u001f5#\u00f23\u00f4j \u001fF{\u00ff\u0000\u00f1\u0007\u0084\u0019\u0015\u00b9\u00bcM\u00ae\u00fc\u001e2\u00de\u0004\u0092\u009c\u00db\u0083\u00eb\u00ab\u0089\u00d10\u0092r3\u0099"
         .length();
      char c0 = ' ';
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[8];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "\u00c7\u00bd\u00a3,\u00c1\u0001|T\u00b7o\u00cf\u0082\u0096\u00b4l\u00ac\n,I\u0017\u00a7\u00e8\u001b\u0089";
                     int k = "\u00c7\u00bd\u00a3,\u00c1\u0001|T\u00b7o\u00cf\u0082\u0096\u00b4l\u00ac\n,I\u0017\u00a7\u00e8\u001b\u0089".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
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
                     g = new Integer[3];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "hFl\u00d8\u00c4\u00b9~\u00ff\u008d\u0082\u00b2\u00d3\u00f1Q\u00e8\u00d9(V#6\u00c3\u008d\u00de7\u00ed\u001d\u00b8?\u000b\u00d9\u0085\u00d0\u009biU\u00ff=!\u0091VFy\u00f2\u001d;\u0086x\u0086\u008c\u00e6\u00ae\u00be@\u0015\u0001\u00c5\u0097";
                  l1 = "hFl\u00d8\u00c4\u00b9~\u00ff\u008d\u0082\u00b2\u00d3\u00f1Q\u00e8\u00d9(V#6\u00c3\u008d\u00de7\u00ed\u001d\u00b8?\u000b\u00d9\u0085\u00d0\u009biU\u00ff=!\u0091VFy\u00f2\u001d;\u0086x\u0086\u008c\u00e6\u00ae\u00be@\u0015\u0001\u00c5\u0097"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 9236;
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
            throw new RuntimeException("su/catlean/or", exception);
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
      String s = a(i, j);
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
         throw new RuntimeException("su/catlean/or" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22764;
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
            throw new RuntimeException("su/catlean/or", exception);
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
         throw new RuntimeException("su/catlean/or" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
