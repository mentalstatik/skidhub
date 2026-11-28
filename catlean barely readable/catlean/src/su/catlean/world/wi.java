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
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

final class wi {
   @NotNull
   private final EquipmentSlot h;
   private final int E;
   private int y;
   private int G;
   private int V;
   private static final long a = xf.a(-3205500321566173708L, -3907331051752733301L, MethodHandles.lookup().lookupClass()).a(30063481765057L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public wi(@NotNull EquipmentSlot var1, int var2, int var3, int var4, long var5, int var7) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"c">(31351, 4934387646073075087L ^ var5));
      super();
      this.h = var1;
      this.E = var2;
      this.y = var3;
      this.G = var4;
      this.V = var7;
   }

   @NotNull
   public final EquipmentSlot e() {
      return this.h;
   }

   public final int n() {
      return this.E;
   }

   public final int c() {
      return this.y;
   }

   public final void m(int var1) {
      this.y = var1;
   }

   public final int u() {
      return this.G;
   }

   public final void L(int var1) {
      this.G = var1;
   }

   public final int a() {
      return this.V;
   }

   public final void o(int var1) {
      this.V = var1;
   }

   public final void W(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 93624411141059L;
      long j = var1 ^ 16780524532305L;
      AutoArmor j5 = j5.X;
      ItemStack itemstack = lz.l(i).getInventory().getItem(this.E);
      Intrinsics.checkNotNullExpressionValue(itemstack, a<"c">(10790, 9151526808952966389L ^ var1));
      this.y = j5.E(j5, j, itemstack);
      this.G = -1;
      this.V = -1;
   }

   @NotNull
   public final EquipmentSlot g() {
      return this.h;
   }

   public final int A() {
      return this.E;
   }

   public final int w() {
      return this.y;
   }

   public final int l() {
      return this.G;
   }

   public final int y() {
      return this.V;
   }

   @NotNull
   public final wi G(@NotNull EquipmentSlot var1, int var2, int var3, int var4, long var5, int var7) {
      var5 = a ^ var5;
      long i = var5 ^ 130824810592285L;
      Intrinsics.checkNotNullParameter(var1, a<"c">(3932, 258669948146795870L ^ var5));
      return new wi(var1, var2, var3, var4, i, var7);
   }

   public static wi R(
      wi param0, short param1, EquipmentSlot param2, int param3, int param4, int param5, int param6, int param7, Object param8, int param9, int param10
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wi.txt]
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 2727565869143L;
      int j = this.V;
      int k = this.G;
      int l = this.y;
      int i1 = this.E;
      EquipmentSlot equipmentslot = this.h;
      return a<"c">(32084, 207194969364095956L ^ i)
         + equipmentslot
         + a<"c">(27967, 7967536321202680762L ^ i)
         + i1
         + a<"c">(28826, 4002672155741777437L ^ i)
         + l
         + a<"c">(6829, 2051149447532708905L ^ i)
         + k
         + a<"c">(7961, 4350234996197196187L ^ i)
         + j
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 16819264424456L;
      String s1 = xm.a<"m">(-5287812430290168281L, i);
      int k = this.h.hashCode();
      k = k * b<"q">(26006, 5367177761263136062L ^ i) + Integer.hashCode(this.E);
      k = k * b<"q">(13274, 5058390047010061171L ^ i) + Integer.hashCode(this.y);
      String s = s1;
      k = k * b<"q">(13274, 5058390047010061171L ^ i) + Integer.hashCode(this.G);
      k = k * b<"q">(13274, 5058390047010061171L ^ i) + Integer.hashCode(this.V);
      if (s != null) {
         int j = xm.a<"m">(-5322342399298305992L, i);
         xm.a<"m">(++j, -5271626233484853309L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wi.txt]
   }

   static {
      long i1 = a ^ 116028800112180L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/wi/1.txt>";
      int l1 = 735 /* encrypted table #0, raw/blobs/wi/0.txt */;
      char c0 = 24;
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
                     c = new String[8];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u00f8\u0095U<C\u001d\u00ab\u0089{\u0014\u00fc\u00b7\u0013,\u00ecJ";
                     int k = "\u00f8\u0095U<C\u001d\u00ab\u0089{\u0014\u00fc\u00b7\u0013,\u00ecJ".length();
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
                                 if (b0 >= k) {
                                    e = along;
                                    f = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "x\u0007\u00bbJ_D7L\u00d0\u001b\u00d53\u00e5\u00d4\u00fe#";
                                 k = "x\u0007\u00bbJ_D7L\u00d0\u001b\u00d53\u00e5\u00d4\u00fe#".length();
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
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00b3\u001d\u00f2\u00c0\u00a4\u00caP\u0002\u00dc\u00ae\u0088m\u0007\u00e7?\u008d\u00df_\u00be[=\u00b9\u0001\u00fd\u00c4\u00f7\u00b2\u00d4\u00f1\u0004\u00a8\rxy!\u00bf:\u00165\u00f4\u00dbh[\u0014\u000f f\u00fcrH^\u00f9%\u008d\u00c5\u00df z\u008d]6\u0016]\u00bf\u0095\u00a6\u00a2\u00c3P\u00d2\u00d1\u00c05\u00e62M1W\u008eDre[5\u0080\u00b8\u00eeC\u0094";
                  l1 = "\u00b3\u001d\u00f2\u00c0\u00a4\u00caP\u0002\u00dc\u00ae\u0088m\u0007\u00e7?\u008d\u00df_\u00be[=\u00b9\u0001\u00fd\u00c4\u00f7\u00b2\u00d4\u00f1\u0004\u00a8\rxy!\u00bf:\u00165\u00f4\u00dbh[\u0014\u000f f\u00fcrH^\u00f9%\u008d\u00c5\u00df z\u008d]6\u0016]\u00bf\u0095\u00a6\u00a2\u00c3P\u00d2\u00d1\u00c05\u00e62M1W\u008eDre[5\u0080\u00b8\u00eeC\u0094"
                     .length();
                  c0 = '8';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 25393;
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
            throw new RuntimeException("su/catlean/wi", exception);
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
         throw new RuntimeException("su/catlean/wi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 32579;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wi", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/wi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
