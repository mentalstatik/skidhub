package su.catlean.game;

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
import net.minecraft.world.item.Item;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class y5 {
   @NotNull
   private final Item c;
   private final boolean L;
   private final boolean k;
   @NotNull
   private final String B;
   private static final long a = xf.a(2155255795283755944L, -5287341994069449348L, MethodHandles.lookup().lookupClass()).a(103139254049218L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public y5(@NotNull Item var1, boolean var2, boolean var3, @NotNull String var4, long var5) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"n">(16096, 5711461991135460080L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"n">(15503, 3903976617932306589L ^ var5));
      super();
      this.c = var1;
      this.L = var2;
      this.k = var3;
      this.B = var4;
   }

   public y5(Item var1, long var2, boolean var4, boolean var5, String var6, int var7, DefaultConstructorMarker var8) {
      var2 = a ^ var2;
      long i = var2 ^ 63940388778124L;
      if ((var7 & 2) != 0) {
         var4 = false;
      }

      if ((var7 & 4) != 0) {
         var5 = false;
      }

      if ((var7 & b<"e">(2302, 1425367550512472327L ^ var2)) != 0) {
         var6 = "";
      }

      this(var1, var4, var5, var6, i);
   }

   @NotNull
   public final Item F() {
      return this.c;
   }

   public final boolean a() {
      return this.L;
   }

   public final boolean T() {
      return this.k;
   }

   @NotNull
   public final String J() {
      return this.B;
   }

   @NotNull
   public final Item E() {
      return this.c;
   }

   public final boolean p() {
      return this.L;
   }

   public final boolean v() {
      return this.k;
   }

   @NotNull
   public final String O() {
      return this.B;
   }

   @NotNull
   public final y5 B(@NotNull Item var1, long var2, boolean var4, boolean var5, @NotNull String var6) {
      var2 = a ^ var2;
      long i = var2 ^ 41376429301485L;
      Intrinsics.checkNotNullParameter(var1, a<"n">(23479, 1986915708165202589L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"n">(9938, 3391723945052954618L ^ var2));
      return new y5(var1, var4, var5, var6, i);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/y5.txt]
   public static y5 L(y5 var0, Item var1, boolean var2, boolean var3, String var4, long var5, int var7, Object var8) {
      var5 = a ^ var5;
      long i = var5 ^ 138966066029888L;
      Module[] a_7 = xm.a<"m">(6027409902057069520L, var5);

      int kx;
      label79: {
         label78: {
            try {
               kx = var7 & 1;
               if (a_7 != null) {
                  break label79;
               }

               if (kx == 0) {
                  break label78;
               }
            } catch (NumberFormatException numberformatexception4) {
               throw xm.a<"m">(numberformatexception4, 5983534666858722072L, var5);
            }

            var1 = var0.c;
         }

         kx = var7 & 2;
      }

      Module[] a_71;
      label70: {
         label69: {
            label68: {
               try {
                  a_71 = a_7;
                  if (var5 <= 0L) {
                     break label70;
                  }

                  if (a_7 != null) {
                     break label69;
                  }

                  if (kx == 0) {
                     break label68;
                  }
               } catch (NumberFormatException numberformatexception3) {
                  throw xm.a<"m">(numberformatexception3, 5983534666858722072L, var5);
               }

               var2 = var0.L;
            }

            kx = var7 & 4;
         }

         try {
            a_71 = a_7;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 5983534666858722072L, var5);
         }
      }

      label57: {
         label56: {
            try {
               if (a_71 != null) {
                  break label57;
               }

               if (kx == 0) {
                  break label56;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 5983534666858722072L, var5);
            }

            var3 = var0.k;
         }

         kx = var7 & b<"e">(6323, 7331102243887602104L ^ var5);
      }

      if (kx != 0) {
         var4 = var0.B;
      }

      try {
         y5 y5 = var0.B(var1, i, var2, var3, var4);
         int j = xm.a<"m">(6033251471855248801L, var5);
         if (var5 >= 0L) {
            if (j != 0) {
               return y5;
            }

            j = 3;
         }

         xm.a<"m">(new Module[j], 6002686698928673726L, var5);
         return y5;
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, 5983534666858722072L, var5);
      }
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 90841527539815L;
      String s = this.B;
      boolean flag = this.k;
      boolean flag1 = this.L;
      Item item = this.c;
      return a<"n">(4759, 8159402580721534186L ^ i)
         + item
         + a<"n">(18971, 2832071368917998688L ^ i)
         + flag1
         + a<"n">(10304, 750412039874395705L ^ i)
         + flag
         + a<"n">(26923, 4203231293353688916L ^ i)
         + s
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 75803896250192L;
      Module[] a_71 = xm.a<"m">(6725505601037112608L, i);
      int kx = this.c.hashCode();
      Module[] a_7 = a_71;
      kx = kx * b<"e">(30546, 1866663771852978346L ^ i) + Boolean.hashCode(this.L);
      kx = kx * b<"e">(18902, 5423971935260050988L ^ i) + Boolean.hashCode(this.k);
      kx = kx * b<"e">(18902, 5423971935260050988L ^ i) + this.B.hashCode();
      if (a_7 != null) {
         int j = xm.a<"m">(6722195106737679185L, i);
         xm.a<"m">(++j, 6754940682439611562L, i);
      }

      return kx;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/y5.txt]
   }

   static {
      long i1 = a ^ 88305339240307L;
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
      String s1 = "\u0087\u0081\u00c0\u001eM\u00f9\u00134\u00a7\u00e2\u00c0\u00b9A\u00e5\u00b5<\u0010\u00c2x\u00f5\u00e7\u00e8\u00a4%\u00ce^\u00d1^\u000f.*\u0006y\u0010\u00160\u00c9f\u0019t\u009d\u00e0\u0099\u008f\u00c2?\n\u008c\u00f5^(/\u00b7\u008e\u0012\b\u00b9R\u0019\u00f1\t\u00e9dG\u0003\u00d2\u001b\u0095\u00fa=\u00c8%\u00e6V*\u0093`\u00c2\u009d\u00d5\u0019y\u009fjN\u00c5\u009e\u00015\u0096\u00c3\u0010acQ\u00f8A\u00c7\u001a]\u00cd4Y\u00b1\u00a7\u00b3\u00a3? \u001b?)4\u0088\u0007\u001c\u00e9Ny\u00fe\u00b8\u00af\u00e5\u007f\u0001\u0018xW\u00f8\u00d6\u00f3\u00ca\u00ba\u00b6\u00b6\u00e0(o0x\u00fb";
      int l1 = "\u0087\u0081\u00c0\u001eM\u00f9\u00134\u00a7\u00e2\u00c0\u00b9A\u00e5\u00b5<\u0010\u00c2x\u00f5\u00e7\u00e8\u00a4%\u00ce^\u00d1^\u000f.*\u0006y\u0010\u00160\u00c9f\u0019t\u009d\u00e0\u0099\u008f\u00c2?\n\u008c\u00f5^(/\u00b7\u008e\u0012\b\u00b9R\u0019\u00f1\t\u00e9dG\u0003\u00d2\u001b\u0095\u00fa=\u00c8%\u00e6V*\u0093`\u00c2\u009d\u00d5\u0019y\u009fjN\u00c5\u009e\u00015\u0096\u00c3\u0010acQ\u00f8A\u00c7\u001a]\u00cd4Y\u00b1\u00a7\u00b3\u00a3? \u001b?)4\u0088\u0007\u001c\u00e9Ny\u00fe\u00b8\u00af\u00e5\u007f\u0001\u0018xW\u00f8\u00d6\u00f3\u00ca\u00ba\u00b6\u00b6\u00e0(o0x\u00fb"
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
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     d = new String[8];
                     h = new HashMap(13);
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
                     String s = "i\u00ed\u00d9\u00bbO\u00cb_\u00f8\u0094V\u00b6\u00f2\u00f3\u0006\u00b5)";
                     int kx = "i\u00ed\u00d9\u00bbO\u00cb_\u00f8\u0094V\u00b6\u00f2\u00f3\u0006\u00b5)".length();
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
                                    f = along;
                                    g = new Integer[4];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "i\u0002N\u00c2\u00c1Ux3\u00e4+\u009b\u0085\u008e\u008f\u009fg";
                                 kx = "i\u0002N\u00c2\u00c1Ux3\u00e4+\u009b\u0085\u008e\u008f\u009fg".length();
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

                  s1 = "\r\u00c4\u00f0\u009ej\u008bJ\u0087\u00eb\u00ad\u0087\u0096\u00d5t\u00c3\u0003\u0018\u009bdx\u00b0\u00d4P\u00f9v\u008d\u00cdW\u00f7@\u00d1V)$G\u000eq=\u00a0\u0014D";
                  l1 = "\r\u00c4\u00f0\u009ej\u008bJ\u0087\u00eb\u00ad\u0087\u0096\u00d5t\u00c3\u0003\u0018\u009bdx\u00b0\u00d4P\u00f9v\u008d\u00cdW\u00f7@\u00d1V)$G\u000eq=\u00a0\u0014D"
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
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 28104;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/y5", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/y5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4987;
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
            throw new RuntimeException("su/catlean/y5", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = kx;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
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
         throw new RuntimeException("su/catlean/y5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
