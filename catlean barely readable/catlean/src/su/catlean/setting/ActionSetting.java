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

public final class ActionSetting extends Setting {
   private static final long b = xf.a(-7210404451868978389L, -8704725674007196219L, MethodHandles.lookup().lookupClass()).a(80757516776469L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long m;

   public ActionSetting(@NotNull String var1, int var2, @NotNull ActionPayload var3, char var4, short var5, @Nullable Condition var6, @NotNull Function0 var7) {
      long i = ((long)var2 << 32 | (long)var4 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ b;
      long j = i ^ 114559607682866L;
      Intrinsics.checkNotNullParameter(var1, b<"j">(17789, 167685502532893771L ^ i));
      Intrinsics.checkNotNullParameter(var3, b<"j">(10580, 6988996914843340901L ^ i));
      Intrinsics.checkNotNullParameter(var7, b<"j">(12258, 1091994346142357202L ^ i));
      super(var1, var3, null, var6, var7, j, 4, null);
   }

   @Override
   public void e(@NotNull String var1, long var2) {
      Intrinsics.checkNotNullParameter(var1, b<"j">(5177, 6118435467568757468L ^ var2));
   }

   @NotNull
   @Override
   public String toString() {
      long i = b ^ 54536716660228L;
      return b<"j">(12817, 6182408633012980212L ^ i);
   }

   private static final boolean P() {
      return true;
   }

   static {
      long kx = b ^ 22264721703475L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(kx << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int i1 = 0;
      String s = "\u0096]\u0001\u009b\u00d6\u00fcL\u00b8\u0003\u00d8[\u00e1\u00e24\u008ad qM'\u0091\u009d(\u0083c\u0096n\u0082\u0000Th(\u00d5\u00f2\u0010\u0097\u00ab9\u00c1QXv\u00cbS\u0015\u00f8'\u00e22\u0010\u00des\u00e6C\u001c(\u001c\u000b\u0002\u0002\u00ceH\u00d2\u00e9M\u0005";
      int j1 = "\u0096]\u0001\u009b\u00d6\u00fcL\u00b8\u0003\u00d8[\u00e1\u00e24\u008ad qM'\u0091\u009d(\u0083c\u0096n\u0082\u0000Th(\u00d5\u00f2\u0010\u0097\u00ab9\u00c1QXv\u00cbS\u0015\u00f8'\u00e22\u0010\u00des\u00e6C\u001c(\u001c\u000b\u0002\u0002\u00ceH\u00d2\u00e9M\u0005"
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
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     f = astring;
                     g = new String[5];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(kx >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(kx << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 1981492067840490566L;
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
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u007fB\u0080\u008e\u0088h\u009b\u00bc\u00ea\u0088\u00cd\u0019\u00b5\u00a1\u001fD^\u00d0]\u00c4zex\u00b2N\u00ac\u00ddUn\u009cP\u00b3\u0010\u00d7v\u0001\u00da\u000b\u0011\u009d\u00f4\u001f\u00f8\u00abf08\u001c?";
                  j1 = "\u007fB\u0080\u008e\u0088h\u009b\u00bc\u00ea\u0088\u00cd\u0019\u00b5\u00a1\u001fD^\u00d0]\u00c4zex\u00b2N\u00ac\u00ddUn\u009cP\u00b3\u0010\u00d7v\u0001\u00da\u000b\u0011\u009d\u00f4\u001f\u00f8\u00abf08\u001c?"
                     .length();
                  c0 = ' ';
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 29628;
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
            throw new RuntimeException("su/catlean/hx", exception);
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
         throw new RuntimeException("su/catlean/hx" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
