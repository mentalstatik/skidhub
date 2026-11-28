package su.catlean.module.misc;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.util.Util;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public final class LinkOpener extends Module {
   private static final long a = xf.a(6417807526218553633L, 2238978995119913742L, MethodHandles.lookup().lookupClass()).a(168515516063902L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public LinkOpener(long var1, @NotNull String var3, @NotNull SubCategory var4) {
      var1 = a ^ var1;
      long i = var1 ^ 61132972227258L;
      Intrinsics.checkNotNullParameter(var3, b<"z">(20429, 6798255183329349964L ^ var1));
      Intrinsics.checkNotNullParameter(var4, b<"z">(29475, 8560644736442887587L ^ var1));
      super(var3, var4, null, i, 4, null);
   }

   public final void R(long var1) {
      var1 = a ^ var1;
      Util.getPlatform().openUri(URI.create(b<"z">(30645, 6820595804625905574L ^ var1)));
   }

   static {
      long i = a ^ 69783295426481L;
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
      String s = "\u001eM\u00aeBF\u00cdw\u00be\u0095\u00c5\t\u00be\u0010\u0085\u007f\u0018\u000f\u00ccL?\u0016o\u00f53\u0091\u00e9\u00ae\u00d9N\u008ba\u0082\u0010\u00878\u0089+\u0005>\u009d\u00b9)t\u00ca/*E\u00bc\u00bb(\u00f3\u009crf\n\u00b0\u00be\u00b2\u00fbu#?\u00d2}\u0099\u00e3\u0082W\u00ea\u001b\u001er|S,\u00dfpF\u0083\u00d6\u00db\u00d7\u00a6W\u0006\u0013\u00cf\u00ee\u00f5\u009d";
      int i1 = "\u001eM\u00aeBF\u00cdw\u00be\u0095\u00c5\t\u00be\u0010\u0085\u007f\u0018\u000f\u00ccL?\u0016o\u00f53\u0091\u00e9\u00ae\u00d9N\u008ba\u0082\u0010\u00878\u0089+\u0005>\u009d\u00b9)t\u00ca/*E\u00bc\u00bb(\u00f3\u009crf\n\u00b0\u00be\u00b2\u00fbu#?\u00d2}\u0099\u00e3\u0082W\u00ea\u001b\u001er|S,\u00dfpF\u0083\u00d6\u00db\u00d7\u00a6W\u0006\u0013\u00cf\u00ee\u00f5\u009d"
         .length();
      char c0 = ' ';
      int k = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++k, k + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[l++] = s1;
         if ((k += c0) >= i1) {
            c = astring;
            d = new String[3];
            return;
         }

         c0 = s.charAt(k);
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 18362;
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
            throw new RuntimeException("su/catlean/eo", exception);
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
         throw new RuntimeException("su/catlean/eo" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
