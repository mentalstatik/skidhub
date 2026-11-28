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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

final class mg {
   @NotNull
   private final Vec3 U;
   @NotNull
   private final ch a;
   private static final long b = xf.a(7069274089208600285L, -579783612673323639L, MethodHandles.lookup().lookupClass()).a(149887432652088L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;
   private static final long g;

   public mg(@NotNull Vec3 var1, @NotNull ch var2, long var3) {
      var3 = b ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"a">(26495, 4047553888585464069L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"a">(15644, 4567298001499513699L ^ var3));
      super();
      this.U = var1;
      this.a = var2;
   }

   @NotNull
   public final Vec3 s() {
      return this.U;
   }

   @NotNull
   public final ch j() {
      return this.a;
   }

   @NotNull
   public final Vec3 f() {
      return this.U;
   }

   @NotNull
   public final ch M() {
      return this.a;
   }

   @NotNull
   public final mg H(long var1, @NotNull Vec3 var3, @NotNull ch var4) {
      var1 = b ^ var1;
      long i = var1 ^ 53797800415498L;
      Intrinsics.checkNotNullParameter(var3, a<"a">(25598, 42618480036577259L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"a">(12070, 8069372199012348722L ^ var1));
      return new mg(var3, var4, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 89795467363310L;
      Vec3 vec3 = this.U;
      ch ch = this.a;
      return a<"a">(10665, 7372406303648478025L ^ i) + vec3 + a<"a">(30414, 9070706453938416683L ^ i) + ch + ")";
   }

   @Override
   public int hashCode() {
      long i = b ^ 131538121122830L;
      int j = this.U.hashCode();
      return j * (int)f + this.a.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/mg.txt]
   }

   static {
      long i1 = b ^ 48521638829298L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s = "g\u00b6\u00dc\r!6$<\u00ab\u000b`\u00c7\u0091\u00e0\u0089@\u0087\u00fdjE\u009bv\u0010\u00a9 '/=3+\u001623*\u00d3\u009b3z\u00cahIB\u00ef\u009f2\u009a\u00dd\r6\u00cd\u00eb\u00baMd3O\u00b0\u0018=\\\u00d3\u00e3\u00c1\u00de\u00eb;\u0013\u00ae\u00ab\u00f2q*m\u0099\u00a5d\u00dd\u008c\u00c8\u00a5.\u00a1\u0010\u00a0\u00ea\u001a\u00fa\\?\u00ce\u0015\u00e5`\u00ef7\u009c(A]";
      int l1 = "g\u00b6\u00dc\r!6$<\u00ab\u000b`\u00c7\u0091\u00e0\u0089@\u0087\u00fdjE\u009bv\u0010\u00a9 '/=3+\u001623*\u00d3\u009b3z\u00cahIB\u00ef\u009f2\u009a\u00dd\r6\u00cd\u00eb\u00baMd3O\u00b0\u0018=\\\u00d3\u00e3\u00c1\u00de\u00eb;\u0013\u00ae\u00ab\u00f2q*m\u0099\u00a5d\u00dd\u008c\u00c8\u00a5.\u00a1\u0010\u00a0\u00ea\u001a\u00fa\\?\u00ce\u0015\u00e5`\u00ef7\u009c(A]"
         .length();
      char c0 = 24;
      int i2 = -1;

      label49:
      while (true) {
         String s1 = s.substring(++i2, i2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte2 = cipher2.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte2).intern();
            switch (b0) {
               case 0:
                  astring[k1++] = s2;
                  if ((i2 += c0) >= l1) {
                     c = astring;
                     d = new String[6];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte3[k] = (byte)(i1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long l = 1264790974781456657L;
                     byte[] abyte1 = cipher1.doFinal(
                        new byte[]{
                           (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                        }
                     );
                     long j2 = (abyte1[0] & 255L) << 56
                        | (abyte1[1] & 255L) << 48
                        | (abyte1[2] & 255L) << 40
                        | (abyte1[3] & 255L) << 32
                        | (abyte1[4] & 255L) << 24
                        | (abyte1[5] & 255L) << 16
                        | (abyte1[6] & 255L) << 8
                        | abyte1[7] & 255L;
                     b0 = -1;
                     f = j2;
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long j = 4323484598562964361L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     g = k2;
                     return;
                  }

                  c0 = s.charAt(i2);
                  break;
               default:
                  astring[k1++] = s2;
                  if ((i2 += c0) < l1) {
                     c0 = s.charAt(i2);
                     continue label49;
                  }

                  s = "\u0089oF\u0092\u00c1L\u000ef\"\u0081\u00e5\u00b9G\u00dc\u0083\u009cx\u00bb\u00ac\u0017\u0088\u00d0r\u00e1/\u00db\u00cdS\u0097\u00ddB*\u0010a\u00ceS\u0084\u00e6\u0090\f\u00f0.'d\u00ea\u00e7\u00f3)`";
                  l1 = "\u0089oF\u0092\u00c1L\u000ef\"\u0081\u00e5\u00b9G\u00dc\u0083\u009cx\u00bb\u00ac\u0017\u0088\u00d0r\u00e1/\u00db\u00cdS\u0097\u00ddB*\u0010a\u00ceS\u0084\u00e6\u0090\f\u00f0.'d\u00ea\u00e7\u00f3)`"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s1 = s.substring(++i2, i2 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19049;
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
            throw new RuntimeException("su/catlean/mg", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/mg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
