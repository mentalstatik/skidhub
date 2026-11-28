package su.catlean.setting;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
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

public final class BlockList {
   @NotNull
   private final List l;
   private static String B;
   private static final long a = xf.a(-557231159112612085L, -7901424134564947899L, MethodHandles.lookup().lookupClass()).a(111507694367603L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public BlockList(short var1, @NotNull List var2, long var3) {
      long i = ((long)var1 << 48 | var3 << 16 >>> 16) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"e">(7102, 6707734858693281270L ^ i));
      super();
      this.l = var2;
   }

   @NotNull
   public final List W() {
      return this.l;
   }

   @NotNull
   public final List Y() {
      return this.l;
   }

   @NotNull
   public final BlockList a(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      int i = (int)((var1 ^ 47603735575076L) >>> 48);
      long j = (var1 ^ 47603735575076L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var3, a<"e">(25003, 5377141652098289609L ^ var1));
      return new BlockList((short)i, var3, j);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 49896065795408L;
      List list = this.l;
      return a<"e">(5086, 301874958319431890L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.l.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/BlockList.txt]
   }

   public BlockList(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 12060512288124L;
      this(null, i, 1, null);
   }

   public static void d(String var0) {
      B = var0;
   }

   public static String C() {
      return B;
   }

   static {
      long i1 = a ^ 42801480432393L;
      xm.a<"m">("K9gyIc", 3485497280831641976L, i1);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(i1 << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k = 0;
      String s = "UO0|_\u0093ElL\u00fa-\u00a3#\u008d\u0081J\u00d2%<\u0001\u00a6\u00c4\u00f8\u00d4U\u00ed\u0005\u00de\u0081\u001f\u00b5=\u00bd\u00d1&H\u00cfW\u00daN\u0010\u00d1\u00dbd~\u001a\u001f\b\u00f8\u0084\u0014\u001f\u00d2\u00df\u00d6\u00ee=\u0010\u0005M\u00d6b\u00f1<\u0017\u00b8A\u00b7\u00bb,\u00c7q\u00ea\u0013";
      int lx = "UO0|_\u0093ElL\u00fa-\u00a3#\u008d\u0081J\u00d2%<\u0001\u00a6\u00c4\u00f8\u00d4U\u00ed\u0005\u00de\u0081\u001f\u00b5=\u00bd\u00d1&H\u00cfW\u00daN\u0010\u00d1\u00dbd~\u001a\u001f\b\u00f8\u0084\u0014\u001f\u00d2\u00df\u00d6\u00ee=\u0010\u0005M\u00d6b\u00f1<\u0017\u00b8A\u00b7\u00bb,\u00c7q\u00ea\u0013"
         .length();
      char c0 = '(';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= lx) {
            b = astring;
            c = new String[3];
            return;
         }

         c0 = s.charAt(j);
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
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27729;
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
            throw new RuntimeException("su/catlean/yt", exception);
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
         throw new RuntimeException("su/catlean/yt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
