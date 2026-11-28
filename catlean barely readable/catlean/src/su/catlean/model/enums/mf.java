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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.module.Module;

public enum mf {
   public static final mf VANILLA;
   public static final mf NCP;
   public static final mf GRIM;
   public static final mf MATRIX;
   public static final mf GRIM_V3;
   public static final mf GRIM_2;
   public static final mf GRIM_3;
   private static final mf[] V;
   private static final EnumEntries b;
   private static Module[] C;
   private static final long a = xf.a(-7266160661328067104L, 2591341297126721840L, MethodHandles.lookup().lookupClass()).a(94905856431663L);
   private static final long[] c;
   private static final Integer[] d;
   private static final Map e;

   private mf() {
   }

   @NotNull
   public static EnumEntries A() {
      return b;
   }

   private static final mf[] d(int var0, short var1, char var2) {
      long i = ((long)var0 << 32 | (long)var1 << 48 >>> 32 | (long)var2 << 48 >>> 48) ^ a;
      mf[] amf = new mf[a<"x">(29383, 5188557513849071103L ^ i)];
      amf[0] = VANILLA;
      amf[1] = NCP;
      amf[2] = GRIM;
      amf[3] = MATRIX;
      amf[4] = GRIM_V3;
      amf[5] = GRIM_2;
      amf[a<"x">(14489, 2086144345920122787L ^ i)] = GRIM_3;
      return amf;
   }

   static {
      long l1 = a ^ 28891197187909L;
      long j3 = l1 ^ 135986845950117L;
      int i2 = (int)((l1 ^ 135986845950117L) >>> 32);
      int j2 = (int)((l1 ^ 135986845950117L) << 32 >>> 48);
      int k2 = (int)(j3 << 48 >>> 48);
      if (xm.a<"m">(4581245146170629167L, l1) == null) {
         xm.a<"m">(new Module[3], 4582381930842722604L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int j1 = 0;
      String s1 = "_.e'Q\u00ddBb\b\u00a8\u00a3\u009b\u00f3\u00aa5\u0080Q\b\u00a3\u00a6\u00ceM\u00a7\u0099\u00c9W\b\u0017\u0003\u0089\u0087\u00df\u00a4w\u0000\bz\u0005\u00d0a&\u00adk\u008b";
      int k1 = "_.e'Q\u00ddBb\b\u00a8\u00a3\u009b\u00f3\u00aa5\u0080Q\b\u00a3\u00a6\u00ceM\u00a7\u0099\u00c9W\b\u0017\u0003\u0089\u0087\u00df\u00a4w\u0000\bz\u0005\u00d0a&\u00adk\u008b"
         .length();
      char c0 = '\b';
      int l2 = -1;

      label49:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     e = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "2\u00f0P\b\u00c8\u00ac\u00188\u00c7\u00bc\u00b1Z\u00b3oM\u009f#h\u00dd\u00c70\u00fe\u0006b";
                     int k = "2\u00f0P\b\u00c8\u00ac\u00188\u00c7\u00bc\u00b1Z\u00b3oM\u009f#h\u00dd\u00c70\u00fe\u0006b".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int i3 = j++;
                        long l = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte[] abyte1 = cipher.doFinal(
                           new byte[]{
                              (byte)(l >>> 56),
                              (byte)(l >>> 48),
                              (byte)(l >>> 40),
                              (byte)(l >>> 32),
                              (byte)(l >>> 24),
                              (byte)(l >>> 16),
                              (byte)(l >>> 8),
                              (byte)l
                           }
                        );
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[i3] = k3;
                     } while (b0 < k);

                     c = along;
                     d = new Integer[3];
                     VANILLA = new mf();
                     NCP = new mf();
                     GRIM = new mf();
                     MATRIX = new mf();
                     GRIM_V3 = new mf();
                     GRIM_2 = new mf();
                     GRIM_3 = new mf();
                     V = d(i2, (short)j2, (char)k2);
                     b = EnumEntriesKt.enumEntries(V);
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label49;
                  }

                  s1 = "\u0091\u008d\u00b5\u001ft\u00fcx*\b\u00d4C\u008fa\u00c0qO\f";
                  k1 = "\u0091\u008d\u00b5\u001ft\u00fcx*\b\u00d4C\u008fa\u00c0qO\f".length();
                  c0 = '\b';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
         }
      }
   }

   public static void F(Module[] var0) {
      C = var0;
   }

   public static Module[] F() {
      return C;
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 4314;
      if (d[i] == null) {
         byte[] abyte = new byte[]{
            (byte)(var1 >>> 56),
            (byte)(var1 >>> 48),
            (byte)(var1 >>> 40),
            (byte)(var1 >>> 32),
            (byte)(var1 >>> 24),
            (byte)(var1 >>> 16),
            (byte)(var1 >>> 8),
            (byte)var1
         };
         long j = c[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])e.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/mf", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         d[i] = k;
      }

      return d[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/mf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
