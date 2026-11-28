package su.catlean.module.movement;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class ClientSettings extends Module {
   @NotNull
   public static final ClientSettings u;
   static final KProperty[] y;
   @NotNull
   private static final EnumSetting L;
   private static String[] G;
   private static final long a = xf.a(2217933078220406831L, 9124321831649411470L, MethodHandles.lookup().lookupClass()).a(104344645610905L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private ClientSettings(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 91405791479548L;
      super(b<"z">(27557, 6514008788781215911L ^ var1), SubCategories.T(), null, i, 4, null);
   }

   @NotNull
   public final yz y(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 4995142716861L;
      int[] aint = xm.a<"m">(2090312351861908756L, var1);
      yz yz = (yz)L.p(this, i, y[0]);
      if (aint == null) {
         int j = xm.a<"m">(2130771588694190985L, var1);
         xm.a<"m">(++j, 2118472414719284338L, var1);
      }

      return yz;
   }

   static {
      long k1 = a ^ 36015189957952L;
      long l1 = k1 ^ 39240106375228L;
      long i2 = k1 ^ 95389297602331L;
      xm.a<"m">(null, -4881225291730041977L, k1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "\u0004\u0095UD\u00e1\u00e9o\u0096\u00de$\u009a\u0098\u00a8\u00f9o\u00df8WJ*P\u00e3\u00de\u0083\u00b5\u00fd!\u0083IA\u0018\u001e\u00cbw\u0015\u00e8\u0014\u00f3\u008e\u00c4\u00af\u000f *a\u0018\u00f3\u0098C\u0097\u00f6\u00d1\u00f9\u00ed\u00aa\u008e]\u00d3\u00b4\u00cc\u00faQ\u0092\u009d\u00d4\u00ea\u00ca\u0017\u00e8\u0083\u00e6\u00a4\u00cd";
      int j1 = "\u0004\u0095UD\u00e1\u00e9o\u0096\u00de$\u009a\u0098\u00a8\u00f9o\u00df8WJ*P\u00e3\u00de\u0083\u00b5\u00fd!\u0083IA\u0018\u001e\u00cbw\u0015\u00e8\u0014\u00f3\u008e\u00c4\u00af\u000f *a\u0018\u00f3\u0098C\u0097\u00f6\u00d1\u00f9\u00ed\u00aa\u008e]\u00d3\u00b4\u00cc\u00faQ\u0092\u009d\u00d4\u00ea\u00ca\u0017\u00e8\u0083\u00e6\u00a4\u00cd"
         .length();
      char c0 = 16;
      int j2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((j2 += c0) >= j1) {
                     c = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = 8950313713939518225L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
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
                     long i = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(ClientSettings.class, b<"z">(22352, 2323822534955291698L ^ k1), b<"z">(27264, 8412225816685832672L ^ k1), 0)
                     };
                     y = akproperty;
                     u = new ClientSettings(l1);
                     L = SettingFactory.P(u, b<"z">(21393, 6367226292847661296L ^ k1), yz.FREE, i2, null, null, (int)i, null);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = s.charAt(j2);
                     continue label37;
                  }

                  s = "\u008d\u00c9fF\u00166c\u0090\u00ac\u00c2\f\u00cf\u000fqT\u00c5)\u00f5\u00f4!\u00bdc~\u0013\u0017\u0000\u0097\u00e6ycy\u0090\u0010G\u0099{\u0081\u00ad\u00d7\u00ef\u00e6\u00d3\u00a6\u00ce\u00a6\u00db\u009en\u00f8";
                  j1 = "\u008d\u00c9fF\u00166c\u0090\u00ac\u00c2\f\u00cf\u000fqT\u00c5)\u00f5\u00f4!\u00bdc~\u0013\u0017\u0000\u0097\u00e6ycy\u0090\u0010G\u0099{\u0081\u00ad\u00d7\u00ef\u00e6\u00d3\u00a6\u00ce\u00a6\u00db\u009en\u00f8"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   public static void F(String[] var0) {
      G = var0;
   }

   public static String[] x() {
      return G;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 15996;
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
            throw new RuntimeException("su/catlean/bg", exception);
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
         throw new RuntimeException("su/catlean/bg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
