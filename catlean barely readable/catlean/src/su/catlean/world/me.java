package su.catlean.world;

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
import net.minecraft.core.BlockPos;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class me {
   @NotNull
   private final BlockPos c;
   @NotNull
   private final Color F;
   private static final long a = xf.a(-8769390977812891617L, -3210778041127915020L, MethodHandles.lookup().lookupClass()).a(133909998156959L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;

   public me(long var1, @NotNull BlockPos var3, @NotNull Color var4) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"m">(18138, 5898459028870238292L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"m">(28773, 6201674250882557674L ^ var1));
      super();
      this.c = var3;
      this.F = var4;
   }

   @NotNull
   public final BlockPos b() {
      return this.c;
   }

   @NotNull
   public final Color k() {
      return this.F;
   }

   @NotNull
   public final BlockPos C() {
      return this.c;
   }

   @NotNull
   public final Color K() {
      return this.F;
   }

   @NotNull
   public final me z(@NotNull BlockPos var1, @NotNull Color var2, long var3) {
      var3 = a ^ var3;
      long i = var3 ^ 56472534179553L;
      Intrinsics.checkNotNullParameter(var1, a<"m">(8123, 3829360125665842100L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"m">(8057, 315502719879287666L ^ var3));
      return new me(i, var1, var2);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 114834737156717L;
      BlockPos blockpos = this.c;
      Color color = this.F;
      return a<"m">(31687, 1983857035589610615L ^ i) + blockpos + a<"m">(17434, 6059900762718491566L ^ i) + color + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 1417492052948L;
      int j = this.c.hashCode();
      return j * (int)f + this.F.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/me.txt]
   }

   static {
      long k = a ^ 7225195603341L;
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
      String s = "@\u00ff\u00a6\u00fb&\u0083@\u00d8\u00c31\u0002O\u008a\u00e1O\u00f7\u00e3\u00ff\u0012G\u00d3\"\u00fc\u00ccc\u00bf\u00f7\u00b8\u0011`c\u00b2\u00bc\u00c7}+\u00a3/\u0018|\u0010\u00d5\u009a\u00fe\u0092(\u00b3\u00d4^\u00ec\u00edO-\u008f[p\u00c7\u0010\u00ef\u00ae\u00b0\u00e1G\u0018RCa$\u00d2\u00ad\u00fc\u00bd\u00e5\u0017\u0010I\u0091$\u00c0\u00ab\u00a6\u00f5\u00e2\u00d1{\u0081\u00f4\u001a\"\u00ff\u0094";
      int j1 = "@\u00ff\u00a6\u00fb&\u0083@\u00d8\u00c31\u0002O\u008a\u00e1O\u00f7\u00e3\u00ff\u0012G\u00d3\"\u00fc\u00ccc\u00bf\u00f7\u00b8\u0011`c\u00b2\u00bc\u00c7}+\u00a3/\u0018|\u0010\u00d5\u009a\u00fe\u0092(\u00b3\u00d4^\u00ec\u00edO-\u008f[p\u00c7\u0010\u00ef\u00ae\u00b0\u00e1G\u0018RCa$\u00d2\u00ad\u00fc\u00bd\u00e5\u0017\u0010I\u0091$\u00c0\u00ab\u00a6\u00f5\u00e2\u00d1{\u0081\u00f4\u001a\"\u00ff\u0094"
         .length();
      char c0 = '(';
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
                     d = new String[6];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 8748131721929402967L;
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
                     f = l1;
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

                  s = "\u00e6^jf\u00af\u0081\u0018J3\u00f1\u00d5\u00c3\u0019\u00195\u00c8\u00d7\u00e8\u0090>\u00b8\u00e7\u00e8\u00d5R\u0016\u00a5\u00fe;P!M\u0010Z\u00e3u\u00f0\u0093\u00df\u0010\u0092\u00bf1\u00ceYbn\u00bf9";
                  j1 = "\u00e6^jf\u00af\u0081\u0018J3\u00f1\u00d5\u00c3\u0019\u00195\u00c8\u00d7\u00e8\u0090>\u00b8\u00e7\u00e8\u00d5R\u0016\u00a5\u00fe;P!M\u0010Z\u00e3u\u00f0\u0093\u00df\u0010\u0092\u00bf1\u00ceYbn\u00bf9"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16827;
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
            throw new RuntimeException("su/catlean/me", exception);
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
         throw new RuntimeException("su/catlean/me" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
