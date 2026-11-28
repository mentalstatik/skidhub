package su.catlean.module.movement;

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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.module.Module;

public final class NoLevitation extends Module {
   @NotNull
   public static final NoLevitation i;
   static final KProperty[] O;
   @NotNull
   private static final EnumSetting y;
   private static final long a = xf.a(1679207037640928725L, -1553678004554966423L, MethodHandles.lookup().lookupClass()).a(168862074071378L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private NoLevitation(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 19662542587017L;
      super(b<"g">(29980, 7397527384629251134L ^ var1), SubCategories.k(), null, ix, 4, null);
   }

   private final mk O(char var1, char var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = ix ^ 119783904267742L;
      return (mk)y.p(this, j, O[0]);
   }

   @Flow
   public final void z(@NotNull MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/NoLevitation.txt]
   }

   static {
      long k1 = a ^ 17782180073562L;
      long l1 = k1 ^ 70618045618140L;
      long i2 = k1 ^ 89735219590995L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l = 1; l < 8; l++) {
         abyte2[l] = (byte)(k1 << l * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int i1 = 0;
      String s = "w\u00c9O\u009d\u00f8 \u00ee\u0007@& +0\u00bdD\u00d9\u0095\u00c0\u00b1K)\u008f\u0010e\u00b1\u001ap~\u00a1\u00b4Pl9\u00cbwp\u00cd\u0080~\u0019\u0010A\"\u00db\u00f4^i\u009f(\u00d1>\u00f6\u00da\u0095\u00f8g\u00e3";
      int j1 = "w\u00c9O\u009d\u00f8 \u00ee\u0007@& +0\u00bdD\u00d9\u0095\u00c0\u00b1K)\u008f\u0010e\u00b1\u001ap~\u00a1\u00b4Pl9\u00cbwp\u00cd\u0080~\u0019\u0010A\"\u00db\u00f4^i\u009f(\u00d1>\u00f6\u00da\u0095\u00f8g\u00e3"
         .length();
      char c0 = '(';
      int j2 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++j2, j2 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = b(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[i1++] = s2;
                  if ((j2 += c0) >= j1) {
                     c = astring;
                     d = new String[4];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int j = 1; j < 8; j++) {
                        abyte2[j] = (byte)(k1 << j * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long k = -8892737775212162843L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(k >>> 56), (byte)(k >>> 48), (byte)(k >>> 40), (byte)(k >>> 32), (byte)(k >>> 24), (byte)(k >>> 16), (byte)(k >>> 8), (byte)k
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
                     long ix = k2;
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(NoLevitation.class, b<"g">(13480, 5387707994186149720L ^ k1), b<"g">(32129, 1563039976454399603L ^ k1), 0)
                     };
                     O = akproperty;
                     i = new NoLevitation(i2);
                     y = SettingFactory.P(i, b<"g">(4289, 5159678230768470834L ^ k1), mk.NCP, l1, null, null, (int)ix, null);
                     return;
                  }

                  c0 = s.charAt(j2);
                  break;
               default:
                  astring[i1++] = s2;
                  if ((j2 += c0) < j1) {
                     c0 = s.charAt(j2);
                     continue label37;
                  }

                  s = "\u00e3\u00b8MN\u00ba\u00dc&\u0012a\u000e\u0001O\u00d3\u008f\u00aa\u00a00\u0097\u00c1\u00c0\u008a\u00ad[\u00d0\u0084\u00e8\u00e8e\u00b3\u00e5\u0089\u00c0\u00b4s\u0095\u00c3[\u00d9 hf\u00d3\u00d6\u000f_\u00e7p)\u00a5\u00ba\u00b6Mv\u00f1X\u00b3\u00da\u00f9\u00c4\u001c\u00a2'x[\u00d2";
                  j1 = "\u00e3\u00b8MN\u00ba\u00dc&\u0012a\u000e\u0001O\u00d3\u008f\u00aa\u00a00\u0097\u00c1\u00c0\u008a\u00ad[\u00d0\u0084\u00e8\u00e8e\u00b3\u00e5\u0089\u00c0\u00b4s\u0095\u00c3[\u00d9 hf\u00d3\u00d6\u000f_\u00e7p)\u00a5\u00ba\u00b6Mv\u00f1X\u00b3\u00da\u00f9\u00c4\u001c\u00a2'x[\u00d2"
                     .length();
                  c0 = 16;
                  j2 = -1;
            }

            s1 = s.substring(++j2, j2 + c0);
            b0 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7723;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/b3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = b(ix, j);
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
         throw new RuntimeException("su/catlean/b3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
