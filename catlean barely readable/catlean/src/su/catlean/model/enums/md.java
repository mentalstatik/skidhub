package su.catlean.model.enums;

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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.EnumsKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.d9;

@Serializable
public enum md {
   @NotNull
   public static final d9 Companion;
   @NotNull
   private static final Lazy b;
   public static final md DISPATCH;
   public static final md SET_ACTIVITY;
   private static final md[] G;
   private static final EnumEntries c;
   private static final long a = xf.a(-4788897379096147968L, -4867506561630329751L, MethodHandles.lookup().lookupClass()).a(15281042174503L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);

   private md() {
   }

   @NotNull
   public static EnumEntries t() {
      return c;
   }

   private static final md[] I() {
      return new md[]{DISPATCH, SET_ACTIVITY};
   }

   private static final KSerializer r() {
      long i = a ^ 86020801165091L;
      return EnumsKt.createSimpleEnumSerializer(a<"j">(19818, 5259419459612180279L ^ i), values());
   }

   public static final Lazy V() {
      return b;
   }

   static {
      long i1 = a ^ 9791863629516L;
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
      String s = "<\u00df$\u00b2\u0087\u00dflnh\b\u009e\u0002\u000f\u00fe\u00ceo\u00ce\u00f7%\u00c3\u00ab\u0005\u0086[i(+n|4\u0001T\u0018S_^\u0014lp\u0004\u00e9R\u00e1d\u007f\u0096\u00cf>\u0098\u00fc\u00b0r\u00ac\u00a8\u00e5S\u009c \u009d\u00c1=\u00c8|\u00ab+\u00a3%\u008e\u00f8%\u00bf\u0018\u0099\u00db\u00a8\u0003gd\u0081v\u00ac\u00eb\u0086\u00d7?\u0096P\u00b4\u0085Y";
      int l = "<\u00df$\u00b2\u0087\u00dflnh\b\u009e\u0002\u000f\u00fe\u00ceo\u00ce\u00f7%\u00c3\u00ab\u0005\u0086[i(+n|4\u0001T\u0018S_^\u0014lp\u0004\u00e9R\u00e1d\u007f\u0096\u00cf>\u0098\u00fc\u00b0r\u00ac\u00a8\u00e5S\u009c \u009d\u00c1=\u00c8|\u00ab+\u00a3%\u008e\u00f8%\u00bf\u0018\u0099\u00db\u00a8\u0003gd\u0081v\u00ac\u00eb\u0086\u00d7?\u0096P\u00b4\u0085Y"
         .length();
      char c0 = ' ';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = a(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            d = astring;
            e = new String[3];
            DISPATCH = new md();
            SET_ACTIVITY = new md();
            G = I();
            c = EnumEntriesKt.enumEntries(G);
            Companion = new d9(null);
            b = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, md::r);
            return;
         }

         c0 = s.charAt(j);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23822;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/md", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         e[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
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
         throw new RuntimeException("su/catlean/md" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
