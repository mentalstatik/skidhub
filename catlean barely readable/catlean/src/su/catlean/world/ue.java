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
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ue {
   @NotNull
   private final EndCrystal H;
   private final boolean r;
   private static Module[] c;
   private static final long a = xf.a(1810680365205135241L, 8614406692759414766L, MethodHandles.lookup().lookupClass()).a(106181330860466L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;

   public ue(@NotNull EndCrystal var1, boolean var2, long var3) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"e">(3709, 1471241932667008912L ^ var3));
      super();
      this.H = var1;
      this.r = var2;
   }

   @NotNull
   public final EndCrystal M() {
      return this.H;
   }

   public final boolean s() {
      return this.r;
   }

   @NotNull
   public final EndCrystal k() {
      return this.H;
   }

   public final boolean h() {
      return this.r;
   }

   @NotNull
   public final ue k(long var1, @NotNull EndCrystal var3, boolean var4) {
      var1 = a ^ var1;
      long i = var1 ^ 35233600283025L;
      Intrinsics.checkNotNullParameter(var3, a<"e">(30432, 4500154428510888667L ^ var1));
      return new ue(var3, var4, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 115344132492638L;
      EndCrystal endcrystal = this.H;
      boolean flag = this.r;
      return a<"e">(7604, 3549617936551439500L ^ i) + endcrystal + a<"e">(22486, 2628295964039554799L ^ i) + flag + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 24286807731615L;
      int k = this.H.hashCode();
      Module[] a_71 = xm.a<"m">(-6858971447661551565L, i);
      k = k * (int)f + Boolean.hashCode(this.r);
      Module[] a_7 = a_71;
      if (a_7 != null) {
         int j = xm.a<"m">(-6912403316644833783L, i);
         xm.a<"m">(++j, -6852679999079241230L, i);
      }

      return k;
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ue.txt]
   }

   public static void r(Module[] var0) {
      c = var0;
   }

   public static Module[] P() {
      return c;
   }

   static {
      long j1 = a ^ 56083922081258L;
      xm.a<"m">(null, 6374093146132542569L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int l = 0;
      String s = "\u00a2`\u001ab\u00fdw\u0019N\u00fcr\u009e\\\u00a4m\u00ebF\u0010\u0083\u00ca\u00d6\u0006\u00df\u0016\u00adH9;\u00f4$\u00f8t\u00e2`";
      int i1 = "\u00a2`\u001ab\u00fdw\u0019N\u00fcr\u009e\\\u00a4m\u00ebF\u0010\u0083\u00ca\u00d6\u0006\u00df\u0016\u00adH9;\u00f4$\u00f8t\u00e2`".length();
      char c0 = 16;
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
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 516111980905219984L;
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
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00bd?\u001d\u00d6:\u001ca\u0019\u00fc\u00a0\u00cf\u00a3\u00aeu\u00aa\u0095\u008blq\u00bd\u0093\f\u0088\u0080rSG\u00ab\u00fb@\u00e7\u00bd\u00e9\u008b\u0081/\u00ed\u00d73\u00c7\u0018\u008a\u0019$'\u0086\u00cb\"\u00c6\u008f\u00f5b/X\u00f2\u00d5\u00e1|\u0089\u001esx\u008b\u0007\u008b";
                  i1 = "\u00bd?\u001d\u00d6:\u001ca\u0019\u00fc\u00a0\u00cf\u00a3\u00aeu\u00aa\u0095\u008blq\u00bd\u0093\f\u0088\u0080rSG\u00ab\u00fb@\u00e7\u00bd\u00e9\u008b\u0081/\u00ed\u00d73\u00c7\u0018\u008a\u0019$'\u0086\u00cb\"\u00c6\u008f\u00f5b/X\u00f2\u00d5\u00e1|\u0089\u001esx\u008b\u0007\u008b"
                     .length();
                  c0 = '(';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12322;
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
            throw new RuntimeException("su/catlean/ue", exception);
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
         throw new RuntimeException("su/catlean/ue" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
