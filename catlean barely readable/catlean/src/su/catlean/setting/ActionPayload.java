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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class ActionPayload {
   @NotNull
   private final String y;
   private static final long a = xf.a(-4809888587836719217L, -1059550741311240145L, MethodHandles.lookup().lookupClass()).a(210372758066500L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public ActionPayload(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"e">(16974, 1335896567652164682L ^ var2));
      super();
      this.y = var1;
   }

   @NotNull
   public final String e() {
      return this.y;
   }

   @NotNull
   public final String d() {
      return this.y;
   }

   @NotNull
   public final ActionPayload l(@NotNull String var1, long var2) {
      var2 = a ^ var2;
      long i = var2 ^ 108375951029686L;
      Intrinsics.checkNotNullParameter(var1, a<"e">(31407, 3073142940399900018L ^ var2));
      return new ActionPayload(var1, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 70416661319009L;
      String s = this.y;
      return a<"e">(17401, 8007108536767040609L ^ i) + s + ")";
   }

   @Override
   public int hashCode() {
      return this.y.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ActionPayload.txt]
   }

   static {
      long i = a ^ 87189633725912L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int l = 0;
      String s = "\u00e7;\u00c8\u00e6\u00c9\u0082\u00120gg+b\u00d3HT\u00b7\u00a1g\f\u0018\u0018q\u00e0D\u0019\u0000\u0098Kq\u00e9caY\u00a2$f\"\u0093\u00d2\u009e\u0010\u00e4i\u0000\u00e0\u00dc\u00ba\u0012\u00a6\u0098\u0082\u00e3\u00f9\u0019\u0087\u0092\u00d2\u0010\u008e\u00a5\u00af\u00ff\u00cdB\u00b1CZ\u00da\u008e\u00b8\u0000\u00f9\u0005/";
      int i1 = "\u00e7;\u00c8\u00e6\u00c9\u0082\u00120gg+b\u00d3HT\u00b7\u00a1g\f\u0018\u0018q\u00e0D\u0019\u0000\u0098Kq\u00e9caY\u00a2$f\"\u0093\u00d2\u009e\u0010\u00e4i\u0000\u00e0\u00dc\u00ba\u0012\u00a6\u0098\u0082\u00e3\u00f9\u0019\u0087\u0092\u00d2\u0010\u008e\u00a5\u00af\u00ff\u00cdB\u00b1CZ\u00da\u008e\u00b8\u0000\u00f9\u0005/"
         .length();
      char c0 = '(';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            b = astring;
            c = new String[3];
            return;
         }

         c0 = s.charAt(k);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16021;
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
            throw new RuntimeException("su/catlean/g6", exception);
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
         throw new RuntimeException("su/catlean/g6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
