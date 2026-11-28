package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.net.su;

public final class w7 {
   @NotNull
   public static final w7 g;
   @NotNull
   private static final ArrayList t;
   private static int[] P;
   private static final long a = xf.a(2636572173783904131L, 8063375329791906846L, MethodHandles.lookup().lookupClass()).a(225865466396755L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   private w7() {
   }

   @Flow
   private final void O(Render3DEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/w7.txt]
   }

   @Flow
   private final void g(PlayerUpdateEvent var1) {
      t.removeIf(w7::r);
   }

   public final boolean s(@NotNull cx var1) {
      Intrinsics.checkNotNullParameter(var1, "p");
      return t.add(var1);
   }

   private static final boolean B(cx var0) {
      long i = a ^ 84643624568862L;
      long i1 = i ^ 105810901903858L;
      int j = (int)((i ^ 105810901903858L) >>> 56);
      int k = (int)((i ^ 105810901903858L) << 8 >>> 32);
      int l = (int)(i1 << 40 >>> 40);
      Intrinsics.checkNotNullParameter(var0, a<"x">(13873, 4535413327694426861L ^ i));
      return var0.w((byte)j, k, l);
   }

   private static final boolean r(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long j1 = a ^ 66512425946056L;
      int[] aint = new int[1];
      xm.a<"m">(aint, -3628243318981372214L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int l = 0;
      String s = "\u00b9\u00caX0b,y\u00a7\u00b88\u00ef\u008f\u00fe@\u00b5!Ky\u009b\u000b\u00b4\u0086\u00b7\u00fe\u00bb\u00da\t\u0081\u00aa.\u00b4\\\u00cfA\u0093/\u00f3:C[ 8\u00f9D\u00a2\u00cf\u00c2\u001c\u0018\u00a3\u00e28\u00e8\u00e2\u0003\u00f6\u0007\u00b10g5;\u00bc\u00d0\u00e9\u00b5 \u00be5\u0010m\u00dd~(\u00c0H\u00f8\u00fc\u009eDP\u00e5\u00c7\u00dc\u00c7\u00d5\n\u0000\u00b5K\u0010\u0094\u00a7_\u00164&\u00e8\",\u001f\u0098\u00d8\u00c9\u00dd[V\u00e5\u00aa\u00e5\u00e1\u00bdl< \u0097)?ME\u009b\u00edxb\u0099\u00bf<%\u0004\u00f5\n\u00ea\u00ab%5\u00a1\f\u00a8\u00efOkL!\u00d6\u00c3M\n";
      int i1 = "\u00b9\u00caX0b,y\u00a7\u00b88\u00ef\u008f\u00fe@\u00b5!Ky\u009b\u000b\u00b4\u0086\u00b7\u00fe\u00bb\u00da\t\u0081\u00aa.\u00b4\\\u00cfA\u0093/\u00f3:C[ 8\u00f9D\u00a2\u00cf\u00c2\u001c\u0018\u00a3\u00e28\u00e8\u00e2\u0003\u00f6\u0007\u00b10g5;\u00bc\u00d0\u00e9\u00b5 \u00be5\u0010m\u00dd~(\u00c0H\u00f8\u00fc\u009eDP\u00e5\u00c7\u00dc\u00c7\u00d5\n\u0000\u00b5K\u0010\u0094\u00a7_\u00164&\u00e8\",\u001f\u0098\u00d8\u00c9\u00dd[V\u00e5\u00aa\u00e5\u00e1\u00bdl< \u0097)?ME\u009b\u00edxb\u0099\u00bf<%\u0004\u00f5\n\u00ea\u00ab%5\u00a1\f\u00a8\u00efOkL!\u00d6\u00c3M\n"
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
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     b = astring;
                     c = new String[6];
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 3501439958762772869L;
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
                     g = new w7();
                     t = new ArrayList();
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

                  s = "\u00f9\u00ee\u009a<\r\u00e2\u00f9\u001b\u00d2\u008c(xn\u0088\u00f0B \u0095\f\u00d9\u0092\u00a2\u00d3\u00aa&\u00e3\u00f2\u00e3\u00ad ~\u0017:pvb\u001aarmj\u00b63\u008c\u0086Mw\u00c4\u00e1";
                  i1 = "\u00f9\u00ee\u009a<\r\u00e2\u00f9\u001b\u00d2\u008c(xn\u0088\u00f0B \u0095\f\u00d9\u0092\u00a2\u00d3\u00aa&\u00e3\u00f2\u00e3\u00ad ~\u0017:pvb\u001aarmj\u00b63\u008c\u0086Mw\u00c4\u00e1"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void v(int[] var0) {
      P = var0;
   }

   public static int[] j() {
      return P;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 19289;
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
            throw new RuntimeException("su/catlean/w7", exception);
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
         throw new RuntimeException("su/catlean/w7" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
