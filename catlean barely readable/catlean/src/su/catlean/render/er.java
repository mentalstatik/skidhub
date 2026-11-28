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

public final class er extends ed {
   @NotNull
   public static final er q;
   private static int h;
   private static final long b = xf.a(7439955842561689603L, -7450128361114942014L, MethodHandles.lookup().lookupClass()).a(196353465149044L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private er(long var1) {
      var1 = b ^ var1;
      long i = var1 ^ 36148080549281L;
      super(i, b<"v">(1383, 6250062243379384719L ^ var1));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 25977613173162L;
      long j = var2 ^ 32057407268791L;

      er er;
      GuiGraphicsExtractor guigraphicsextractor;
      int k;
      String s;
      label17: {
         try {
            Intrinsics.checkNotNullParameter(var1, b<"v">(31456, 8410695187510564417L ^ var2));
            er = this;
            guigraphicsextractor = var1;
            k = h;
            if ((Boolean)lz.B(i).options.enableVsync().get()) {
               s = b<"v">(16291, 5526616885715260163L ^ var2);
               break label17;
            }
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3151786923638218074L, var2);
         }

         s = b<"v">(14066, 2930849687292893777L ^ var2);
      }

      er.U(guigraphicsextractor, j, k + " " + s);
   }

   @Override
   public void D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/er.txt]
   }

   static {
      long l = b ^ 10975117487032L;
      long i1 = l ^ 17600542705268L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j = 0;
      String s = ")\u00aa\u00bd\u00cc\u00c8\u0016>CHz\u00f1(\u00a6\u00aa\u0015\u00f5\u00103}\u00aeD4\u00eb\u008dY\u001c\u00ac\u00e2>\u008a\u00ef\u0085\u0083";
      int k = ")\u00aa\u00bd\u00cc\u00c8\u0016>CHz\u00f1(\u00a6\u00aa\u0015\u00f5\u00103}\u00aeD4\u00eb\u008dY\u001c\u00ac\u00e2>\u008a\u00ef\u0085\u0083"
         .length();
      char c0 = 16;
      int j1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++j1, j1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[j++] = s2;
                  if ((j1 += c0) >= k) {
                     d = astring;
                     f = new String[4];
                     q = new er(i1);
                     return;
                  }

                  c0 = s.charAt(j1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((j1 += c0) < k) {
                     c0 = s.charAt(j1);
                     continue label27;
                  }

                  s = ";\u00b7\u00e7\u00e4N\u00a6\u008b>\u00f1\"\u00a4\u00e7\u00b4H\u00e03 jb\u0017\u00b3\u0082\u0097\u0007\u00e3w6\u00e6P\u0018\u0085+=qnH\u00a0\u00c7\u0093\u00da2SX\u0010\u00be\u0094\u00ba\u009cJ";
                  k = ";\u00b7\u00e7\u00e4N\u00a6\u008b>\u00f1\"\u00a4\u00e7\u00b4H\u00e03 jb\u0017\u00b3\u0082\u0097\u0007\u00e3w6\u00e6P\u0018\u0085+=qnH\u00a0\u00c7\u0093\u00da2SX\u0010\u00be\u0094\u00ba\u009cJ"
                     .length();
                  c0 = 16;
                  j1 = -1;
            }

            s1 = s.substring(++j1, j1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 14631;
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
            throw new RuntimeException("su/catlean/er", exception);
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
         throw new RuntimeException("su/catlean/er" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
