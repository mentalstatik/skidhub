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

public final class ItemList {
   @NotNull
   private final List V;
   private static String J;
   private static final long a = xf.a(7020675064679824662L, -7792150066265190048L, MethodHandles.lookup().lookupClass()).a(181358315699500L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public ItemList(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(11329, 7300927219571667679L ^ var1));
      super();
      this.V = var3;
   }

   @NotNull
   public final List a() {
      return this.V;
   }

   @NotNull
   public final List m() {
      return this.V;
   }

   @NotNull
   public final ItemList G(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      long i = var1 ^ 128454614480337L;
      Intrinsics.checkNotNullParameter(var3, a<"n">(27513, 4103936212592843255L ^ var1));
      return new ItemList(i, var3);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 58066421467231L;
      List list = this.V;
      return a<"n">(19626, 4748273111603454583L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.V.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ItemList.txt]
   }

   public ItemList(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 40766061196828L;
      this(null, 1, null, i);
   }

   public static void A(String var0) {
      J = var0;
   }

   public static String C() {
      return J;
   }

   static {
      long i1 = a ^ 32839808825733L;
      xm.a<"m">("zD1bqb", -2221867670544331876L, i1);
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
      String s = "\u001c\u00f7\u008d\u00c0/\u00fd\u0087\u0088^\u0000\u00e7E\u00e3\u00be\u00aal\u0010\u00e9V\u0099'\u001ed\u0092\u0005\bw\u00a0\u000e\u008d'\u00dde(\\a\u00df\u00f3tT\u0099\u0084\u00e5;\u00eaG%q\u001b-\u000e\u00fb\u00c61\u0094\u009c\u009b\u00ea1\u008f)\u0081\u0001-\u0015\u00f8\u00fb\u009b\u00f0\u00f2\u00cb\u00ebw\u00b3";
      int l = "\u001c\u00f7\u008d\u00c0/\u00fd\u0087\u0088^\u0000\u00e7E\u00e3\u00be\u00aal\u0010\u00e9V\u0099'\u001ed\u0092\u0005\bw\u00a0\u000e\u008d'\u00dde(\\a\u00df\u00f3tT\u0099\u0084\u00e5;\u00eaG%q\u001b-\u000e\u00fb\u00c61\u0094\u009c\u009b\u00ea1\u008f)\u0081\u0001-\u0015\u00f8\u00fb\u009b\u00f0\u00f2\u00cb\u00ebw\u00b3"
         .length();
      char c0 = 16;
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 32576;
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
            throw new RuntimeException("su/catlean/s4", exception);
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
         throw new RuntimeException("su/catlean/s4" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
