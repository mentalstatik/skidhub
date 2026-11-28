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
import su.catlean.gui.widget.GuiComponent;
import su.catlean.model.ch;

public final class gw extends GuiComponent {
   @NotNull
   private zs x;
   @NotNull
   private final ch O;
   private static final long a = xf.a(-2625053369734831927L, -3482453833485968297L, MethodHandles.lookup().lookupClass()).a(89984140987331L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;
   private static final long f;

   public gw(@NotNull zs var1, int var2, char var3, char var4) {
      long i = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      long j = i ^ 114968697708597L;
      Intrinsics.checkNotNullParameter(var1, a<"a">(24801, 445379298715505505L ^ i));
      super();
      this.x = var1;
      this.O = new ch(j, yr.OUT_QUINT, f);
   }

   @NotNull
   public final zs o() {
      return this.x;
   }

   public final void j(@NotNull zs var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"a">(7506, 926166004204184172L ^ var2));
      this.x = var1;
   }

   @Override
   public void W(@NotNull GuiGraphicsExtractor param1, long param2, float param4, float param5, float param6, float param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/gw.txt]
   }

   @Override
   public boolean j(float var1, long var2, float var4, int var5) {
      return false;
   }

   static {
      long i1 = a ^ 131179987684742L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int k1 = 0;
      String s = ":\u00df@\u00d7\u0084\u00dd_\u0083\u00b4\u00d3\u0000\u00a4\u00ac>Sw\u0010u\u00a7\u0019.\u00a4\u00cf\u00e4\u0007\u009a3\u00ad\u00bbd\u008b\u00c3\u001a\u0010.\u00d3\u00d9\u00f2\u00f1\u00ec\u00a6:h8\u001c\u00ee\u008c'\u00bc\u00dd =>\u00f1>m\u00cfk\u0018\u00f1A>k\u00e0\u00f0\u000bs\u00a6\u00d8\u00d0\u00bb\u00de\u00a1\u00e8\r\u009d\u00f6\u00ec\u0001\u00eahe,";
      int l1 = ":\u00df@\u00d7\u0084\u00dd_\u0083\u00b4\u00d3\u0000\u00a4\u00ac>Sw\u0010u\u00a7\u0019.\u00a4\u00cf\u00e4\u0007\u009a3\u00ad\u00bbd\u008b\u00c3\u001a\u0010.\u00d3\u00d9\u00f2\u00f1\u00ec\u00a6:h8\u001c\u00ee\u008c'\u00bc\u00dd =>\u00f1>m\u00cfk\u0018\u00f1A>k\u00e0\u00f0\u000bs\u00a6\u00d8\u00d0\u00bb\u00de\u00a1\u00e8\r\u009d\u00f6\u00ec\u0001\u00eahe,"
         .length();
      char c0 = 16;
      int i2 = -1;

      label49:
      while (true) {
         String s1 = s.substring(++i2, i2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte2 = cipher2.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte2).intern();
            switch (b0) {
               case 0:
                  astring[k1++] = s2;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[6];
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte3[k] = (byte)(i1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long l = -3574206026104926427L;
                     byte[] abyte1 = cipher1.doFinal(
                        new byte[]{
                           (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                        }
                     );
                     long j2 = (abyte1[0] & 255L) << 56
                        | (abyte1[1] & 255L) << 48
                        | (abyte1[2] & 255L) << 40
                        | (abyte1[3] & 255L) << 32
                        | (abyte1[4] & 255L) << 24
                        | (abyte1[5] & 255L) << 16
                        | (abyte1[6] & 255L) << 8
                        | abyte1[7] & 255L;
                     b0 = -1;
                     e = j2;
                     Cipher cipher;
                     cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long j = -2302796227052640664L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
                        }
                     );
                     long k2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     f = k2;
                     return;
                  }

                  c0 = s.charAt(i2);
                  break;
               default:
                  astring[k1++] = s2;
                  if ((i2 += c0) < l1) {
                     c0 = s.charAt(i2);
                     continue label49;
                  }

                  s = "\u001c\u008d\u00cb\u00c7\u00fa\u00d3\u00ff\u00eb\u00c8\u00b1\u000e\u00ff\u00e1\u009d\u0089d\u0010\u00c6ny\u0094J\u0088\u00c1\u0016\u00fd\u000e_\u0087\t\u009d'\u00fe";
                  l1 = "\u001c\u008d\u00cb\u00c7\u00fa\u00d3\u00ff\u00eb\u00c8\u00b1\u000e\u00ff\u00e1\u009d\u0089d\u0010\u00c6ny\u0094J\u0088\u00c1\u0016\u00fd\u000e_\u0087\t\u009d'\u00fe"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s1 = s.substring(++i2, i2 + c0);
            b0 = 0;
         }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 16232;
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
            throw new RuntimeException("su/catlean/gw", exception);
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
         throw new RuntimeException("su/catlean/gw" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
