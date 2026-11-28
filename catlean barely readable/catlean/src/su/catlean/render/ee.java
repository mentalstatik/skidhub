package su.catlean.render;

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
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public final class ee extends ed {
   @NotNull
   public static final ee H;
   private static final long b = xf.a(-1376426307147844786L, -1291125905899784637L, MethodHandles.lookup().lookupClass()).a(97059756025609L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private ee(long var1, short var3) {
      long i = (var1 << 16 | (long)var3 << 48 >>> 48) ^ b;
      long j = i ^ 40709952679195L;
      super(j, b<"r">(21884, 3019236939570078749L ^ i));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 32057407268791L;
      long j = var2 ^ 75781569429737L;
      Intrinsics.checkNotNullParameter(var1, b<"r">(31594, 6689682312612348665L ^ var2));
      this.U(var1, i, ws.w(ws.K, null, 1, j, null) + b<"r">(12019, 7697606550657881955L ^ var2));
   }

   static {
      long i1 = b ^ 57880893722760L;
      long j1 = (i1 ^ 44771548237310L) >>> 16;
      int k1 = (int)((i1 ^ 44771548237310L) << 48 >>> 48);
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
      String s = "\u0096\u00bcH\u0014\u0001\u00c7\u00a7\u00db\u00e6\u0095E\u00c4\u00aei.[)\u001b\u00d0\u00a9\u00fa\u0084\u00ce\u009e\u0001\u00fc\u0092WS\u00ea`k\u0010\u00e22Sx\u00bc\u00b4\u00b7\u00ff(\u00ffC{P\u00e7h\u00db\u0010t\u008dT\u00d7.:\u00aa\u0018A\u00a7o=\u0005\u00fb\u0000+";
      int l = "\u0096\u00bcH\u0014\u0001\u00c7\u00a7\u00db\u00e6\u0095E\u00c4\u00aei.[)\u001b\u00d0\u00a9\u00fa\u0084\u00ce\u009e\u0001\u00fc\u0092WS\u00ea`k\u0010\u00e22Sx\u00bc\u00b4\u00b7\u00ff(\u00ffC{P\u00e7h\u00db\u0010t\u008dT\u00d7.:\u00aa\u0018A\u00a7o=\u0005\u00fb\u0000+"
         .length();
      char c0 = ' ';
      int j = -1;

      while (true) {
         byte[] abyte = cipher.doFinal(s.substring(++j, j + c0).getBytes("ISO-8859-1"));
         String s1 = b(abyte).intern();
         byte b0 = -1;
         astring[k++] = s1;
         if ((j += c0) >= l) {
            d = astring;
            f = new String[3];
            H = new ee(j1, (short)k1);
            return;
         }

         c0 = s.charAt(j);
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 11287;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ee", exception);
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
         f[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/ee" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
