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

public final class _8 {
   @NotNull
   private final BlockPos y;
   @NotNull
   private final Direction C;
   private static final long a = xf.a(1967246094760654761L, -8996163763204400201L, MethodHandles.lookup().lookupClass()).a(83324459533108L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public _8(@NotNull BlockPos var1, long var2, @NotNull Direction var4) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"h">(21490, 3972228513319228892L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"h">(29362, 4587121320572105882L ^ var2));
      super();
      this.y = var1;
      this.C = var4;
   }

   @NotNull
   public final BlockPos N() {
      return this.y;
   }

   @NotNull
   public final Direction i() {
      return this.C;
   }

   @NotNull
   public final BlockPos g() {
      return this.y;
   }

   @NotNull
   public final Direction F() {
      return this.C;
   }

   @NotNull
   public final _8 i(@NotNull BlockPos var1, long var2, @NotNull Direction var4) {
      var2 = a ^ var2;
      long i = var2 ^ 88333926187034L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(6840, 1132461502671788143L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"h">(4856, 6612544995929165869L ^ var2));
      return new _8(var1, i, var4);
   }

   public static _8 y(_8 var0, BlockPos var1, long var2, Direction var4, int var5, Object var6) {
      var2 = a ^ var2;
      long i = var2 ^ 128971691077187L;
      String s = xm.a<"m">(5829376165465958330L, var2);

      int j;
      label25: {
         label24: {
            try {
               j = var5 & 1;
               if (s == null) {
                  break label25;
               }

               if (j == 0) {
                  break label24;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5844859926387732202L, var2);
            }

            var1 = var0.y;
         }

         j = var5 & 2;
      }

      if (j != 0) {
         var4 = var0.C;
      }

      return var0.i(var1, i, var4);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 129203796052549L;
      BlockPos blockpos = this.y;
      Direction direction = this.C;
      return a<"h">(30608, 4620970465543749794L ^ i) + blockpos + a<"h">(16454, 4693085846319445873L ^ i) + direction + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 115491362937848L;
      int j = this.y.hashCode();
      return j * (int)e + this.C.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_8.txt]
   }

   static {
      long k = a ^ 107918173069977L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i1 = 0;
      String s = "\u00c8ysCO\u00d4\u00da\u00ae\u00c5:x\u00b6\u0016\u00df\u0002\n\u00ad{O1\u00a4\u00dfx$\u001a0m3j]%\u00b8 9\u0088\u0015\u00db\u0088#\u0095\u00a4Au\u00fe\u0086\u0002e\u009f\u0087=\u00f8\u00e5LP\u0097\u00c5\u0003\u00ca\u00d9]N\u00f5*\u0086\u00ba\u0010\u00dfp\r^,\u0092$\u00c0\u0085\u000f\u00be\u000e\u00e1+S\u00ed\u0010[Q\u0087+{D\u00feAR\t\u009c5\u008bf\u00d3}";
      int j1 = "\u00c8ysCO\u00d4\u00da\u00ae\u00c5:x\u00b6\u0016\u00df\u0002\n\u00ad{O1\u00a4\u00dfx$\u001a0m3j]%\u00b8 9\u0088\u0015\u00db\u0088#\u0095\u00a4Au\u00fe\u0086\u0002e\u009f\u0087=\u00f8\u00e5LP\u0097\u00c5\u0003\u00ca\u00d9]N\u00f5*\u0086\u00ba\u0010\u00dfp\r^,\u0092$\u00c0\u0085\u000f\u00be\u000e\u00e1+S\u00ed\u0010[Q\u0087+{D\u00feAR\t\u009c5\u008bf\u00d3}"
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
                     c = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 4815989389563905686L;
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

                  s = "\u00167\u00e8\u008b\u009cc)\u000e?\u00a2T\u00f2\u00aa\u00b9\u00e7HZ\u0086\u00c4e\u00a2\u00ac\u00b2}\u0019'\u0011c%D\u00c6\u00db\u00bd\u00aa\u00fd)ERO6\u00be&\u0006\u0081\\\u00861\u008f\u0018\u0006L\u00d2\u00b8Y\u0016\u0084\u00baH\u00a6\u00f7:`n\u00e2\"<\u00b2\u00ba\u00e6\u00ae\u0097\u00b34";
                  j1 = "\u00167\u00e8\u008b\u009cc)\u000e?\u00a2T\u00f2\u00aa\u00b9\u00e7HZ\u0086\u00c4e\u00a2\u00ac\u00b2}\u0019'\u0011c%D\u00c6\u00db\u00bd\u00aa\u00fd)ERO6\u00be&\u0006\u0081\\\u00861\u008f\u0018\u0006L\u00d2\u00b8Y\u0016\u0084\u00baH\u00a6\u00f7:`n\u00e2\"<\u00b2\u00ba\u00e6\u00ae\u0097\u00b34"
                     .length();
                  c0 = '0';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31125;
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
            throw new RuntimeException("su/catlean/_8", exception);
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
         throw new RuntimeException("su/catlean/_8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
