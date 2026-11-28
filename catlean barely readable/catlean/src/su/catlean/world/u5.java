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
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.v1;
import su.catlean.net.su;

public final class u5 extends ud {
   @NotNull
   public static final u5 N;
   private static int c;
   @NotNull
   private static v1 o;
   private static final long a = xf.a(-6815167571792568907L, -1766395106456576879L, MethodHandles.lookup().lookupClass()).a(37425153487759L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   private u5(short var1, long var2) {
      long i = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long j = i ^ 56172961700938L;
      super(j);
   }

   @NotNull
   @Override
   public v1 c(@NotNull Entity param1, long param2, @NotNull v1 param4, boolean param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u5.txt]
   }

   private final float o(long var1, boolean var3) {
      var1 = a ^ var1;
      long i = var1 ^ 130963411108533L;
      Module[] a_7 = xm.a<"m">(8477194228551410583L, var1);

      label22: {
         int j;
         label21: {
            try {
               j = var3;
               if (a_7 != null) {
                  break label21;
               }

               if (var3 != 0) {
                  break label22;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 8386818160902805039L, var1);
            }

            j = lz.l(i).tickCount;
         }

         float f3 = j + 2.0F;
         float f4 = (float)Math.sin(f3);
         double d0 = 0.2 * Math.sin(0.4 * f3 * 0.7 + 1.23);
         double d1 = 1 + 0.3 * Math.sin(0.4 * f3 * 0.5 + 2.45);
         float f2 = (float)(d1 * f4 + d0);
         return f2 * 6.0F;
      }

      float fx = lz.l(i).tickCount;
      float f1 = (float)Math.sin(fx) + sp.A(-0.1F, 0.1F, false);
      return f1 * 15.0F;
   }

   @NotNull
   @Override
   public Vec3 j(@NotNull Entity var1, long var2, int var4) {
      long i = var2 << 32 | (long)var4 << 32 >>> 32;
      Intrinsics.checkNotNullParameter(var1, b<"e">(14512, 4802877801476875016L ^ i));
      Vec3 vec31 = var1.getBoundingBox().getCenter();
      Intrinsics.checkNotNullExpressionValue(vec31, b<"e">(27699, 2802138587125495689L ^ i));
      Vec3 vec3 = vec31;
      return new Vec3(vec3.x, vec3.y, vec3.z);
   }

   static {
      long l1 = a ^ 119797760326981L;
      int i2 = (int)((l1 ^ 89173441716309L) >>> 48);
      long j2 = (l1 ^ 89173441716309L) << 16 >>> 16;
      long k2 = l1 ^ 116387795223092L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "R\u00d2rx\u0015T\\\u00b9\u0090\u00fa\u001e\u0011\u00b1\u008fQN \u0002 R\u0098\u00fc>=XO\u0002\u0011\u00de\u00f0\r,\u00b6-\u00be\u00d8\u00918N\u00ac\u008a\u0012\u00d0\u00b0\u0098\u00e5k\u0084D";
      int k1 = "R\u00d2rx\u0015T\\\u00b9\u0090\u00fa\u001e\u0011\u00b1\u008fQN \u0002 R\u0098\u00fc>=XO\u0002\u0011\u00de\u00f0\r,\u00b6-\u00be\u00d8\u00918N\u00ac\u008a\u0012\u00d0\u00b0\u0098\u00e5k\u0084D"
         .length();
      char c0 = 16;
      int l2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     b = astring;
                     d = new String[4];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[6];
                     int j = 0;
                     String s = "K\u00bb\u0003\u00da$\u0002\u00d6\u00b4\u000fE\u00935\u00c3\u001f\u009a\u00b1\u00c2\u00efe\u009e|\u008a@\u000f6\u00bc\u00c8\u00b7G\u00ea\u00b2P";
                     int k = "K\u00bb\u0003\u00da$\u0002\u00d6\u00b4\u000fE\u00935\u00c3\u001f\u009a\u00b1\u00c2\u00efe\u009e|\u008a@\u000f6\u00bc\u00c8\u00b7G\u00ea\u00b2P"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = j++;
                        long i3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = i3;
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
                           long j3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[6];
                                    N = new u5((short)i2, j2);
                                    o = new v1(0.0F, 0.0F, false, k2, null, c<"c">(28887, 3624985226918679001L ^ l1), null);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0007\u0000k\u00eau\u00b9\u0010\u00ff;\u00da\u00f6\u00bc0\u00e5,\u000b";
                                 k = "\u0007\u0000k\u00eau\u00b9\u0010\u00ff;\u00da\u00f6\u00bc0\u00e5,\u000b".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = j++;
                           i3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label54;
                  }

                  s1 = "\u00c7\u001b\u00e1j\u00af\u00d4\u00ae\u00ff\u0015\u00e7\u00e4[\u0000\u009c\u00d1\u00c0\u00df\u00dd\u0002\u009aku\u00ce\u007f\u00104\u00b4e\u00ba<I.\u00f1\u00afz\u00c3\u001d\u00fb\u00cb\u0004m";
                  k1 = "\u00c7\u001b\u00e1j\u00af\u00d4\u00ae\u00ff\u0015\u00e7\u00e4[\u0000\u009c\u00d1\u00c0\u00df\u00dd\u0002\u009aku\u00ce\u007f\u00104\u00b4e\u00ba<I.\u00f1\u00afz\u00c3\u001d\u00fb\u00cb\u0004m"
                     .length();
                  c0 = 24;
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            k3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16604;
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
            throw new RuntimeException("su/catlean/u5", exception);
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
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(i, j);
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
         throw new RuntimeException("su/catlean/u5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16623;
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
            throw new RuntimeException("su/catlean/u5", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(i, j);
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
         throw new RuntimeException("su/catlean/u5" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
