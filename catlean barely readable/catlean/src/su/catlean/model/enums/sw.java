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
import su.catlean.model.ot;

@Serializable
public enum sw {
   @NotNull
   public static final ot Companion;
   @NotNull
   private static final Lazy c;
   public static final sw ERROR;
   public static final sw READY;
   private static final sw[] x;
   private static final EnumEntries q;
   private static final long a = xf.a(-1424421355638013610L, 4703698143874970736L, MethodHandles.lookup().lookupClass()).a(178478475535736L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private sw() {
   }

   @NotNull
   public static EnumEntries m() {
      return q;
   }

   private static final sw[] J() {
      return new sw[]{ERROR, READY};
   }

   private static final KSerializer j() {
      long i = a ^ 97536465771025L;
      return EnumsKt.createSimpleEnumSerializer(a<"a">(5214, 3479260319440702347L ^ i), values());
   }

   public static final Lazy T() {
      return c;
   }

   static {
      long i1 = a ^ 7588594659860L;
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
      String s = "s\u00bd\u00a0\u00b1\u0096qzz@\u0016\u00a1\u00fd\u00f4$\u008c\u0081\u0010\u00e8\u00db\u0017\u0014\"\u001f\u0018\u00fd\u00e6\u00f9\b\u00f5\u00e3\u0081V\u00e9\u0018\u008dU\u00eb\u00fcq\u008f0\u0092\u00e2\u00f2\u00e9\u008d\u00ca\u00e1\u00a5\u0080\u008c\u0091\u00dbe\u00a2\u00f4\u00f2|";
      int l = "s\u00bd\u00a0\u00b1\u0096qzz@\u0016\u00a1\u00fd\u00f4$\u008c\u0081\u0010\u00e8\u00db\u0017\u0014\"\u001f\u0018\u00fd\u00e6\u00f9\b\u00f5\u00e3\u0081V\u00e9\u0018\u008dU\u00eb\u00fcq\u008f0\u0092\u00e2\u00f2\u00e9\u008d\u00ca\u00e1\u00a5\u0080\u008c\u0091\u00dbe\u00a2\u00f4\u00f2|"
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
            d = new String[3];
            ERROR = new sw();
            READY = new sw();
            x = J();
            q = EnumEntriesKt.enumEntries(x);
            Companion = new ot(null);
            c = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, sw::j);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 27271;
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
            throw new RuntimeException("su/catlean/sw", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/sw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
