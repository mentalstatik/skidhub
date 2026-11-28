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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

final class qn {
   @NotNull
   private final BlockPos x;
   private final float G;
   private static final long a = xf.a(2825066024399213472L, 7255033675187900697L, MethodHandles.lookup().lookupClass()).a(201969823898515L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public qn(@NotNull BlockPos var1, short var2, int var3, float var4, char var5) {
      long i = ((long)var2 << 48 | (long)var3 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"u">(30601, 5922347943593276519L ^ i));
      super();
      this.x = var1;
      this.G = var4;
   }

   @NotNull
   public final BlockPos k() {
      return this.x;
   }

   public final float N() {
      return this.G;
   }

   @NotNull
   public final BlockPos m() {
      return this.x;
   }

   public final float y() {
      return this.G;
   }

   @NotNull
   public final qn i(@NotNull BlockPos var1, float var2, long var3) {
      var3 = a ^ var3;
      long l = var3 ^ 82842533613481L;
      int i = (int)((var3 ^ 82842533613481L) >>> 48);
      int j = (int)((var3 ^ 82842533613481L) << 16 >>> 32);
      int k = (int)(l << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"u">(1373, 1995259119847409229L ^ var3));
      return new qn(var1, (short)i, j, var2, (char)k);
   }

   public static qn j(qn var0, BlockPos var1, float var2, int var3, long var4, Object var6) {
      var4 = a ^ var4;
      long i = var4 ^ 132712159330241L;
      boolean flag = xm.a<"m">(543807572031766661L, var4);

      int j;
      label25: {
         label24: {
            try {
               j = var3 & 1;
               if (flag) {
                  break label25;
               }

               if (j == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 535627580634821028L, var4);
            }

            var1 = var0.x;
         }

         j = var3 & 2;
      }

      if (j != 0) {
         var2 = var0.G;
      }

      return var0.i(var1, var2, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 58063908027585L;
      BlockPos blockpos = this.x;
      float f = this.G;
      return a<"u">(25177, 7309085517218767906L ^ i) + blockpos + a<"u">(7408, 2006789057458903688L ^ i) + f + ")";
   }

   @Override
   public int hashCode() {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qn.txt]
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/qn.txt]
   }

   static {
      long k = a ^ 86420489202160L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u00c9.k.\u0084\u00b4\u00ffC\u00f88\u0002\u00c8\u00d4N}Z\u00bf76mJ\u00d0\u0081\u00fehW\f\u008a\u00ce'\u00c0Z \u00e6-\u0097\u00b9`]/\u008b\u0080q<4\u00c78Y%\u000b\u00cb\u00a1\u00e7\u0000\u0084G\u00c4{\u000bM\u0087\u00e6\u0099\u00b2U";
      int j1 = "\u00c9.k.\u0084\u00b4\u00ffC\u00f88\u0002\u00c8\u00d4N}Z\u00bf76mJ\u00d0\u0081\u00fehW\f\u008a\u00ce'\u00c0Z \u00e6-\u0097\u00b9`]/\u008b\u0080q<4\u00c78Y%\u000b\u00cb\u00a1\u00e7\u0000\u0084G\u00c4{\u000bM\u0087\u00e6\u0099\u00b2U"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 2493626344953558820L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "_\u0081V\u00ef]\u00a4fK\u00d2=b\u0010\u00f0\u00b9s8\u00f4\u001f\u00d7\u0006\u00a4\u0084j\u0001(g)n\u009d\f1\u0005\u0006%\u00fb\u0010\u001a\u008d\u00ea\u009e\u00b4<:: \n\u009d\u00c6)\u008b\u00cfp\u0089\u0096\u00b6\u00bd\u00ac\u0015q1?\u00eeI6\u00b2";
                  j1 = "_\u0081V\u00ef]\u00a4fK\u00d2=b\u0010\u00f0\u00b9s8\u00f4\u001f\u00d7\u0006\u00a4\u0084j\u0001(g)n\u009d\f1\u0005\u0006%\u00fb\u0010\u001a\u008d\u00ea\u009e\u00b4<:: \n\u009d\u00c6)\u008b\u00cfp\u0089\u0096\u00b6\u00bd\u00ac\u0015q1?\u00eeI6\u00b2"
                     .length();
                  c0 = 24;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30189;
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
            throw new RuntimeException("su/catlean/qn", exception);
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
         throw new RuntimeException("su/catlean/qn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
