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
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class dk {
   @NotNull
   public static final dk f;
   @NotNull
   private static final Float[] z;
   private static final long a = xf.a(-1653334952372596990L, 5313417725138010878L, MethodHandles.lookup().lookupClass()).a(95818404953098L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private dk() {
   }

   @NotNull
   public final Float[] b() {
      return z;
   }

   public final boolean j(@NotNull Vec3 param1, @NotNull Vec3 param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dk.txt]
   }

   public static boolean x(dk var0, Vec3 var1, Vec3 var2, int var3, Object var4, long var5) {
      var5 = a ^ var5;
      long i = var5 ^ 102477729027932L;
      int[] aint = xm.a<"m">(8661139004074543135L, var5);

      try {
         int j = var3 & 2;
         if (aint == null) {
            return (boolean)j;
         }

         if (j == 0) {
            return var0.j(var1, var2, i);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 8744228440586595843L, var5);
      }

      return var0.j(var1, var1, i);
   }

   static {
      long i = a ^ 105068810716260L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k = 0;
      String s = "r\u00ea\u00ff\u0097\u00fc\u00e4I\u00db\u00a0\u00bf\u0082\u001d7p\u0093\u00efm*\u00cb4\u0093\u0090\u0011\u00d5\u0018\u00f0\u0083`\u00a0\u00e0\u00b0\u00e5~\u0094g\u00e6\u00d6\u00c8\u00e0\u00bb\u009ct\u00d2JR\u0084\u00d9\"\u0004 \u00bb\u0094\u008f,$\u0018\u00dd\u00ee\u00d0\u00f2\u001e\u0016\u0010\u00c7\u00b8{\u00cb\u00b6\u0010F7\u00b3\u00d9\u00fdw\u00dd28\u00e5\u00b25\u008a";
      int l = "r\u00ea\u00ff\u0097\u00fc\u00e4I\u00db\u00a0\u00bf\u0082\u001d7p\u0093\u00efm*\u00cb4\u0093\u0090\u0011\u00d5\u0018\u00f0\u0083`\u00a0\u00e0\u00b0\u00e5~\u0094g\u00e6\u00d6\u00c8\u00e0\u00bb\u009ct\u00d2JR\u0084\u00d9\"\u0004 \u00bb\u0094\u008f,$\u0018\u00dd\u00ee\u00d0\u00f2\u001e\u0016\u0010\u00c7\u00b8{\u00cb\u00b6\u0010F7\u00b3\u00d9\u00fdw\u00dd28\u00e5\u00b25\u008a"
         .length();
      char c0 = 24;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[5];
                     f = new dk();
                     Float[] afloat = new Float[]{1.62F, 0.4F};
                     z = afloat;
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u008b\u00b7\u001d\u0085\u00a2K\u00d3\u0002\u00f4\u0096.=.\u00df\u00c8[\u00c5p\u00f6 \u00cf\u0091\u00f8e\u00aa\u00aco\u0082\u00f8\u00a5\u00bbU\u0010x91\u008frN6\u00b5!dRb\u00d49\u00d6.";
                  l = "\u008b\u00b7\u001d\u0085\u00a2K\u00d3\u0002\u00f4\u0096.=.\u00df\u00c8[\u00c5p\u00f6 \u00cf\u0091\u00f8e\u00aa\u00aco\u0082\u00f8\u00a5\u00bbU\u0010x91\u008frN6\u00b5!dRb\u00d49\u00d6."
                     .length();
                  c0 = ' ';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 4620;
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
            throw new RuntimeException("su/catlean/dk", exception);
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
         throw new RuntimeException("su/catlean/dk" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
