package su.catlean.setting;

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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class EnumSetting extends Setting {
   private static String[] z;
   private static final long b = xf.a(6151356456235344877L, -2910568673791361968L, MethodHandles.lookup().lookupClass()).a(109522311602751L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long m;

   public EnumSetting(@NotNull String var1, @NotNull Enum var2, @Nullable Condition var3, @NotNull Function0 var4, long var5) {
      var5 = b ^ var5;
      long i = var5 ^ 125072830712464L;
      Intrinsics.checkNotNullParameter(var1, b<"q">(9309, 4906050733596806366L ^ var5));
      Intrinsics.checkNotNullParameter(var2, b<"q">(21850, 8755780513847836123L ^ var5));
      Intrinsics.checkNotNullParameter(var4, b<"q">(21222, 1410635748914494052L ^ var5));
      super(var1, var2, null, var3, var4, i, 4, null);
   }

   @Override
   public void e(@NotNull String param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EnumSetting.txt]
   }

   @NotNull
   @Override
   public String toString() {
      return ((Enum)this.v()).name();
   }

   private static final boolean W() {
      return true;
   }

   public static void V(String[] var0) {
      z = var0;
   }

   public static String[] R() {
      return z;
   }

   static {
      long j1 = b ^ 90178957467256L;
      xm.a<"m">(null, -5784080444582507258L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int kx = 1; kx < 8; kx++) {
         abyte2[kx] = (byte)(j1 << kx * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l = 0;
      String s = "\u00ec^5\u00b4\u009d\u00d9-l\u0001\u0084?\u009e\u0088O\u00db4\u0010~\u00b0\u00e5\u00c3\u00deL\u00e6\u0093hN\u001d\u00d1\u0084\u00f4\u00f8>\u0010\u00e2\u00f1\u00f8p\u009em\u00f5g\u00c8\u008c]=\u0006\u00d3\u0013l";
      int i1 = "\u00ec^5\u00b4\u009d\u00d9-l\u0001\u0084?\u009e\u0088O\u00db4\u0010~\u00b0\u00e5\u00c3\u00deL\u00e6\u0093hN\u001d\u00d1\u0084\u00f4\u00f8>\u0010\u00e2\u00f1\u00f8p\u009em\u00f5g\u00c8\u008c]=\u0006\u00d3\u0013l"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     f = astring;
                     g = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -8386777262248778921L;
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
                     m = l1;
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

                  s = "A\u008d%\u00d7\u00c8\u00ed#\u00b3^<u\u0000\u00e6\u001bu\u0002\u00e1\u00ea\u00ec\u00a2\u00b2E\u0099\u0001\u00d2'\u00b4\u00b0\u0006\u0089\u0003\u00c1(\u00df\u0082\u00e4\u0093\u00d6@**Hv9\u00da\u0080&\u0095>\u00f5\u00dd\u00a1B\u0099\u00be\u00cf\u00f8f{\u00f9s\u00b7\u0098H\n\u001fqK\u008c3\u0003\u00d0\u0003";
                  i1 = "A\u008d%\u00d7\u00c8\u00ed#\u00b3^<u\u0000\u00e6\u001bu\u0002\u00e1\u00ea\u00ec\u00a2\u00b2E\u0099\u0001\u00d2'\u00b4\u00b0\u0006\u0089\u0003\u00c1(\u00df\u0082\u00e4\u0093\u00d6@**Hv9\u00da\u0080&\u0095>\u00f5\u00dd\u00a1B\u0099\u00be\u00cf\u00f8f{\u00f9s\u00b7\u0098H\n\u001fqK\u008c3\u0003\u00d0\u0003"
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

   private static String b(byte[] var0) {
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 24494;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/hg", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[i].getBytes("ISO-8859-1");
         g[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/hg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
