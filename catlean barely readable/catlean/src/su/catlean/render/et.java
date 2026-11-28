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
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;

public final class et extends ed {
   @NotNull
   public static final et j;
   private static final long b = xf.a(5677445126956258887L, 2491178282132142885L, MethodHandles.lookup().lookupClass()).a(176399571620264L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);

   private et(int var1, short var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ b;
      long jx = i ^ 65783594879365L;
      super(jx, b<"i">(23301, 1807388827653496167L ^ i));
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor var1, long var2) {
      long i = var2 ^ 32057407268791L;
      long jx = var2 ^ 110116839602524L;
      Intrinsics.checkNotNullParameter(var1, b<"i">(26702, 6142201969721311809L ^ var2));
      Pair pair = this.l(jx);
      boolean flag = false;
      String s = b<"i">(5790, 3629901667708042387L ^ var2) + pair.getFirst() + b<"i">(14394, 325318144046846513L ^ var2) + pair.getSecond();
      this.U(var1, i, s);
   }

   private final Pair l(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/et.txt]
   }

   static {
      long l = b ^ 9326035267853L;
      long i2 = l ^ 11775871863013L;
      int i1 = (int)((l ^ 11775871863013L) >>> 32);
      int j1 = (int)((l ^ 11775871863013L) << 32 >>> 48);
      int k1 = (int)(i2 << 48 >>> 48);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i = 1; i < 8; i++) {
         abyte1[i] = (byte)(l << i * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int jx = 0;
      String s = "\u0091\u00b9\u00b9&\u00b0\u00be\u0084#\u00f4\u0097\u00ef\u00fee\u00cd\u00d3\u00ff \u00a2\u0002Py\u00edIM\u00d2\u00b2\u008f\u00de\u00d3_\u00e7\u00d5e\u0091\u0014\u0099\u001e\u000f$\u00a0K\u00fe\u00d9\u00ffq\u00ff\u00cd\u00bf\u00bc \u00c7\u00b7\u00b6\u00d8\u00ddj\u00da\u00eb\u00ee\u00ff\u00e8\u00df;7\u008b\u00adq2\u00eee\u001c7T-\u009a\u00f2-32\u00e7\n\u00f3";
      int k = "\u0091\u00b9\u00b9&\u00b0\u00be\u0084#\u00f4\u0097\u00ef\u00fee\u00cd\u00d3\u00ff \u00a2\u0002Py\u00edIM\u00d2\u00b2\u008f\u00de\u00d3_\u00e7\u00d5e\u0091\u0014\u0099\u001e\u000f$\u00a0K\u00fe\u00d9\u00ffq\u00ff\u00cd\u00bf\u00bc \u00c7\u00b7\u00b6\u00d8\u00ddj\u00da\u00eb\u00ee\u00ff\u00e8\u00df;7\u008b\u00adq2\u00eee\u001c7T-\u009a\u00f2-32\u00e7\n\u00f3"
         .length();
      char c0 = 16;
      int l1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte).intern();
            switch (b0) {
               case 0:
                  astring[jx++] = s2;
                  if ((l1 += c0) >= k) {
                     d = astring;
                     f = new String[5];
                     j = new et(i1, (short)j1, (short)k1);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[jx++] = s2;
                  if ((l1 += c0) < k) {
                     c0 = s.charAt(l1);
                     continue label27;
                  }

                  s = "#\u00ab\u008do%\u00de`O\u00ba$]\u00c6SQ\u00edM\u008c\u0018\u00f4\u00d5t\u00ec\u0004\u00cb}\u00c8/E\u00d9v\u0087\u00e90\u001f\u00d2x\u00ec\u009b\u00c9\u00d7\u0010*\u00069y\u0093\u00a2\u0092\u00e6\u00b2\u00f7\u00c5A\u000ev\u00eeZ";
                  k = "#\u00ab\u008do%\u00de`O\u00ba$]\u00c6SQ\u00edM\u008c\u0018\u00f4\u00d5t\u00ec\u0004\u00cb}\u00c8/E\u00d9v\u0087\u00e90\u001f\u00d2x\u00ec\u009b\u00c9\u00d7\u0010*\u00069y\u0093\u00a2\u0092\u00e6\u00b2\u00f7\u00c5A\u000ev\u00eeZ"
                     .length();
                  c0 = '(';
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16265;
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
            throw new RuntimeException("su/catlean/et", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = b(i, jx);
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
         throw new RuntimeException("su/catlean/et" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
