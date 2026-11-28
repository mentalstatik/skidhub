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
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.gui.widget.GuiComponent;

public final class gm extends GuiComponent {
   @NotNull
   private Function0 j;
   private float A;
   @NotNull
   private KMutableProperty0 J;
   private static final long a = xf.a(-9087452740014020139L, -7554389207763250162L, MethodHandles.lookup().lookupClass()).a(204512435026038L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   public gm(@NotNull Function0 var1, int var2, float var3, @NotNull KMutableProperty0 var4, int var5, byte var6) {
      long i = ((long)var2 << 32 | (long)var5 << 40 >>> 32 | (long)var6 << 56 >>> 56) ^ a;
      Intrinsics.checkNotNullParameter(var1, a<"v">(20418, 1117994444501600211L ^ i));
      Intrinsics.checkNotNullParameter(var4, a<"v">(23804, 3413046740529534190L ^ i));
      super();
      this.j = var1;
      this.A = var3;
      this.J = var4;
   }

   public final float x() {
      return this.A;
   }

   public final void B(float var1) {
      this.A = var1;
   }

   @Override
   public void W(@NotNull GuiGraphicsExtractor param1, long param2, float param4, float param5, float param6, float param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gm.txt]
   }

   @Override
   public boolean j(float var1, long var2, float var4, int var5) {
      this.j.invoke();
      return true;
   }

   static {
      long k = a ^ 52612946063949L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int i1 = 0;
      String s = "L\u00ab\u0011:\u00d7\u00be'\u00ab<\b1\u00ee\u00ca;E\u00b5 \u0084\u00b6\u008a\u00f5\u00db\u00bdK-\u000e\u00ea~\u00b7\u00fd\u009dQOb\u00b0\u00e4\u00d4-\u00c6\u00e7\u0007\u0093DR\u00a4\u00c5#\u00ed\u009a\u0010){\u0089R\u00dc&^\u00b3\u0095\u00d8\u00ffdF\u00e3/[\u0010'\u00d6\nx\u00aa,t\u00ec>\u00a6V\u0004\u00a9\u00c0\u008ce \u0013\u008c\u00ab\u00989,\u000b\u0086\u00b8f\u0001\u00cd\u00d6\u00d5}\u00d2\u00ee\u00fe\u00b3o\u0096\u0015L\u0095\u008f\u0081\u00bc\u00eb\u00a7\u00c9\u00dfA\u0010\u007fa\u00f4a?\u0004\u00d6\u00c9\u00fb\u0015,\u00d0\u0085\u0096\u0086\u00a0";
      int j1 = "L\u00ab\u0011:\u00d7\u00be'\u00ab<\b1\u00ee\u00ca;E\u00b5 \u0084\u00b6\u008a\u00f5\u00db\u00bdK-\u000e\u00ea~\u00b7\u00fd\u009dQOb\u00b0\u00e4\u00d4-\u00c6\u00e7\u0007\u0093DR\u00a4\u00c5#\u00ed\u009a\u0010){\u0089R\u00dc&^\u00b3\u0095\u00d8\u00ffdF\u00e3/[\u0010'\u00d6\nx\u00aa,t\u00ec>\u00a6V\u0004\u00a9\u00c0\u008ce \u0013\u008c\u00ab\u00989,\u000b\u0086\u00b8f\u0001\u00cd\u00d6\u00d5}\u00d2\u00ee\u00fe\u00b3o\u0096\u0015L\u0095\u008f\u0081\u00bc\u00eb\u00a7\u00c9\u00dfA\u0010\u007fa\u00f4a?\u0004\u00d6\u00c9\u00fb\u0015,\u00d0\u0085\u0096\u0086\u00a0"
         .length();
      char c0 = 16;
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((k1 += c0) >= j1) {
                     b = astring;
                     c = new String[8];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(k << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long jx = -7615679236052540695L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(jx >>> 56),
                           (byte)(jx >>> 48),
                           (byte)(jx >>> 40),
                           (byte)(jx >>> 32),
                           (byte)(jx >>> 24),
                           (byte)(jx >>> 16),
                           (byte)(jx >>> 8),
                           (byte)jx
                        }
                     );
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     e = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((k1 += c0) < j1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "Qx\u00cf\u0001\u0092\u00c3\u00db\u0000!!\u00cd\u0006\u0010\u00197|\u0018\u009a\u00ffID\u00cfi\u00a0Y\u00b9\u00a2\u00fd`]m\u00fd?\u0093\u00a7\u00fdU7q_\u00f0";
                  j1 = "Qx\u00cf\u0001\u0092\u00c3\u00db\u0000!!\u00cd\u0006\u0010\u00197|\u0018\u009a\u00ffID\u00cfi\u00a0Y\u00b9\u00a2\u00fd`]m\u00fd?\u0093\u00a7\u00fdU7q_\u00f0"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 22033;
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
            throw new RuntimeException("su/catlean/gm", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/gm" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
