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
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public final class q4 {
   private static String[] Z;
   private static final long a = xf.a(-3066042760041257644L, 3796613034328931997L, MethodHandles.lookup().lookupClass()).a(77409240135011L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   @NotNull
   public static final Identifier Q(@NotNull String var0, long var1) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var0, a<"i">(23092, 4779155242763997333L ^ var1));
      Identifier identifier = Identifier.parse(var0);
      Intrinsics.checkNotNullExpressionValue(identifier, a<"i">(6834, 8532698845934293009L ^ var1));
      return identifier;
   }

   @NotNull
   public static final Identifier f(@NotNull String var0, byte var1, int var2, int var3, @NotNull String var4) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;
      Intrinsics.checkNotNullParameter(var0, a<"i">(29071, 5179717853462973782L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"i">(4679, 1185584553604066971L ^ i));
      Identifier identifier = Identifier.fromNamespaceAndPath(var0, var4);
      Intrinsics.checkNotNullExpressionValue(identifier, a<"i">(6928, 1123931588356614094L ^ i));
      return identifier;
   }

   public static void q(String[] var0) {
      Z = var0;
   }

   public static String[] V() {
      return Z;
   }

   static {
      long l = a ^ 107536763204017L;
      xm.a<"m">(null, -4499222893218078241L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int j = 0;
      String s = "\u0091);s\u00f2\t\u0092{\u0017\u0087\u00eaN\u00be\u00f5\u007fW\u00ed\u00a6\u0012#\u0006\u00caa>\u0012\u0088\u001eT\u00f0\u00b7uJ\u0010\u00c5\u00f6\u00e0gMkF]Iu\u00d5\u00ab\u00bd\u00d0\u00d0\u00cc\u0018\u00fc\u0093\u0007\u00bbZ\u00a5A0\n\u00fe8\u0094:P\u00fc,~\u00bd\u00a5\u00f8\u0010\u00be57";
      int k = "\u0091);s\u00f2\t\u0092{\u0017\u0087\u00eaN\u00be\u00f5\u007fW\u00ed\u00a6\u0012#\u0006\u00caa>\u0012\u0088\u001eT\u00f0\u00b7uJ\u0010\u00c5\u00f6\u00e0gMkF]Iu\u00d5\u00ab\u00bd\u00d0\u00d0\u00cc\u0018\u00fc\u0093\u0007\u00bbZ\u00a5A0\n\u00fe8\u0094:P\u00fc,~\u00bd\u00a5\u00f8\u0010\u00be57"
         .length();
      char c0 = ' ';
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     b = astring;
                     c = new String[5];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "F\u00b0Z\u0004]\u0085Q\u00ce\u00e1\u00ba\u00b5\u008f\u0016\u0088DNS\u00dc\u00a7\u00f4{\u0019\u001e@\u00a6\u00e9\u009ee7\u0095\u0005\u00050\u0004\u00c0D\u00c7\u00d7\u00ef.\u00e8\u00d3\u001f\u001d\u00cf\u0013Xz\u0010\u0082\u00dbx\tB\u0086ve\u0091\u00e2\u00f4*\u00ff\u00cb\u00fdI";
                  k = "F\u00b0Z\u0004]\u0085Q\u00ce\u00e1\u00ba\u00b5\u008f\u0016\u0088DNS\u00dc\u00a7\u00f4{\u0019\u001e@\u00a6\u00e9\u009ee7\u0095\u0005\u00050\u0004\u00c0D\u00c7\u00d7\u00ef.\u00e8\u00d3\u001f\u001d\u00cf\u0013Xz\u0010\u0082\u00dbx\tB\u0086ve\u0091\u00e2\u00f4*\u00ff\u00cb\u00fdI"
                     .length();
                  c0 = '0';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1961;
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
            throw new RuntimeException("su/catlean/q4", exception);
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
         throw new RuntimeException("su/catlean/q4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
