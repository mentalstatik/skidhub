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

public final class EntityTypeList {
   @NotNull
   private final List L;
   private static final long a = xf.a(6599326638041100093L, 9064912890577639378L, MethodHandles.lookup().lookupClass()).a(120819327744719L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public EntityTypeList(@NotNull List var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"t">(13748, 3621287004760854804L ^ var2));
      super();
      this.L = var1;
   }

   @NotNull
   public final List M() {
      return this.L;
   }

   @NotNull
   public final List g() {
      return this.L;
   }

   @NotNull
   public final EntityTypeList E(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      long i = var1 ^ 52683372847514L;
      Intrinsics.checkNotNullParameter(var3, a<"t">(3880, 1925439518878212614L ^ var1));
      return new EntityTypeList(var3, i);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 78821264273476L;
      List list = this.L;
      return a<"t">(8515, 9137285798025343873L ^ i) + list + ")";
   }

   @Override
   public int hashCode() {
      return this.L.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/EntityTypeList.txt]
   }

   public EntityTypeList(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 64247249110517L;
      this(i, null, 1, null);
   }

   static {
      long i = a ^ 29111998081357L;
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
      String s = "\u009d\u0014\u0099\u00a1~\u000ex\u001c\u008a\u0001\u00e9p\u00daxK\u00e0)~\\t%\u00a1\u0089U\u00fb\u000bat\u00e3\u00c9t)\u00a3\u00fd\u008ap\u00ea\u00ff,y\u0018\u00f7\u00b1\u00d6r\u00bc1\u00bc\u00ee\u00e1\u0081\u00110\u0085\u00f6z\u00fb\u00e3# w\u008cO!B \u00dc\u00c4\u00e1\f\u00bf\u008cy\u008d\u00cf\u00fc\u00f1D\u00be\u008d\u00d2\u00ca=\u00d8\u00fc\u00e1\u00f9L\u00ae\u00b0\u00d7\u00e5\u00c1\u00b2\u00b6PW4";
      int i1 = "\u009d\u0014\u0099\u00a1~\u000ex\u001c\u008a\u0001\u00e9p\u00daxK\u00e0)~\\t%\u00a1\u0089U\u00fb\u000bat\u00e3\u00c9t)\u00a3\u00fd\u008ap\u00ea\u00ff,y\u0018\u00f7\u00b1\u00d6r\u00bc1\u00bc\u00ee\u00e1\u0081\u00110\u0085\u00f6z\u00fb\u00e3# w\u008cO!B \u00dc\u00c4\u00e1\f\u00bf\u008cy\u008d\u00cf\u00fc\u00f1D\u00be\u008d\u00d2\u00ca=\u00d8\u00fc\u00e1\u00f9L\u00ae\u00b0\u00d7\u00e5\u00c1\u00b2\u00b6PW4"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2705;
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
            throw new RuntimeException("su/catlean/z_", exception);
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
         throw new RuntimeException("su/catlean/z_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
