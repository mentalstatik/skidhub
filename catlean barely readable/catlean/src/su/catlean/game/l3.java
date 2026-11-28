package su.catlean.game;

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
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class l3 {
   @NotNull
   private final Vec3 z;
   @NotNull
   private final Vec3 h;
   @NotNull
   private final Color b;
   @NotNull
   private final Color w;
   private final boolean J;
   private static final long a = xf.a(6695836776187802520L, -4602434563650422796L, MethodHandles.lookup().lookupClass()).a(56849446226318L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long f;

   public l3(@NotNull Vec3 var1, @NotNull Vec3 var2, @NotNull Color var3, @NotNull Color var4, long var5, boolean var7) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var1, a<"x">(9110, 2970708132034989402L ^ var5));
      Intrinsics.checkNotNullParameter(var2, a<"x">(19572, 3602775605850776250L ^ var5));
      Intrinsics.checkNotNullParameter(var3, a<"x">(22762, 7718380998401406503L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"x">(1190, 8250900783970839145L ^ var5));
      super();
      this.z = var1;
      this.h = var2;
      this.b = var3;
      this.w = var4;
      this.J = var7;
   }

   @NotNull
   public final Vec3 o() {
      return this.z;
   }

   @NotNull
   public final Vec3 E() {
      return this.h;
   }

   @NotNull
   public final Color v() {
      return this.b;
   }

   @NotNull
   public final Color f() {
      return this.w;
   }

   public final boolean m() {
      return this.J;
   }

   static {
      long k = a ^ 64799466162527L;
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
      String s = "\u00e4\u00f7\u00c3{\u00a49l\t!\u00d78`\u00feRFy \u00c3*\u00e5\u00e7a\u0093\u0085\u0091\u00de\u00beA<\u0085\u00fdT\u00b2\u00a4\u009cfQg\f:H\u00fd\u008c\u00eeG\u00ab\u00da\u0080\u0003";
      int j1 = "\u00e4\u00f7\u00c3{\u00a49l\t!\u00d78`\u00feRFy \u00c3*\u00e5\u00e7a\u0093\u0085\u0091\u00de\u00beA<\u0085\u00fdT\u00b2\u00a4\u009cfQg\f:H\u00fd\u008c\u00eeG\u00ab\u00da\u0080\u0003"
         .length();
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
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     c = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 706320566999044810L;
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

                  s = "\u0018\u008cJ\u00fc\u00c4\u007f\u0084\u0080(\u00a3\u0007P\u00e2\u00baZ\u00caY\u00a1\u0003\u00a0zh\u00d9y L\u00c6\u0086\u00a8\u00e3.\u00dfA/\u00b3\u00ab\\,an\u0096\u008a\u008az\u00f5!\u0002\bj]\u00e2<f\u00e6~\u001c\u000b";
                  j1 = "\u0018\u008cJ\u00fc\u00c4\u007f\u0084\u0080(\u00a3\u0007P\u00e2\u00baZ\u00caY\u00a1\u0003\u00a0zh\u00d9y L\u00c6\u0086\u00a8\u00e3.\u00dfA/\u00b3\u00ab\\,an\u0096\u008a\u008az\u00f5!\u0002\bj]\u00e2<f\u00e6~\u001c\u000b"
                     .length();
                  c0 = 24;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 30935;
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
            throw new RuntimeException("su/catlean/l3", exception);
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
         throw new RuntimeException("su/catlean/l3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
