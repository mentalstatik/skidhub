package su.catlean.render;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.functions.Function1;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.model.ch;
import su.catlean.net.su;

public final class eq extends ed {
   @NotNull
   public static final eq w;
   @NotNull
   private static final List o;
   @NotNull
   private static final ch L;
   private static final long b = xf.a(282422902263758389L, 3495760048960367246L, MethodHandles.lookup().lookupClass()).a(44366997766996L);
   private static final String[] d;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   private eq(long var1) {
      var1 = b ^ var1;
      long ix = var1 ^ 116149004405241L;
      super(ix, b<"v">(6412, 5887464799689389707L ^ var1));
   }

   @NotNull
   public final List h() {
      return o;
   }

   @Override
   public void x(@NotNull GuiGraphicsExtractor param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/eq.txt]
   }

   private static final boolean P(ye param0) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/eq.txt]
   }

   private static final boolean s(Function1 var0, Object var1) {
      return (Boolean)var0.invoke(var1);
   }

   static {
      long k2 = b ^ 71979506536L;
      long l2 = k2 ^ 88686948786940L;
      long i3 = k2 ^ 117307609042194L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k2 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[6];
      int i2 = 0;
      String s1 = "\u00c7u\u00af/\u00ce\u00b1\u001a\u00ff\u000e\u00ecf\u00964\u00b3h\u0007'`\u00d7w\u0096\u00c8\u00a1\u0012\u0015\u00ae\u009f\u0096(\u00fa\u0097,\u0018\u00f0\\\u0080\u00f2\u00da\u00c5e|\u00d1\u0099I\n\u00f6\u00b8w]\u00abZ\u00f0\u0094\u0007`\u00ccp\u0010\u00b16\u00ab0\u0097B\u00f8\u00e8p\u00ab\u00a8\u00f4\u00fb\u009bg\u0084 \u00d8\u00c2\u00a6\u00c1h\u009e\u0015T\"\r\u00d42\u00d3D!+\u00d3+\u00b1Vs=]\u00f1voN\bJ\u0080\u009c\u0006";
      int j2 = "\u00c7u\u00af/\u00ce\u00b1\u001a\u00ff\u000e\u00ecf\u00964\u00b3h\u0007'`\u00d7w\u0096\u00c8\u00a1\u0012\u0015\u00ae\u009f\u0096(\u00fa\u0097,\u0018\u00f0\\\u0080\u00f2\u00da\u00c5e|\u00d1\u0099I\n\u00f6\u00b8w]\u00abZ\u00f0\u0094\u0007`\u00ccp\u0010\u00b16\u00ab0\u0097B\u00f8\u00e8p\u00ab\u00a8\u00f4\u00fb\u009bg\u0084 \u00d8\u00c2\u00a6\u00c1h\u009e\u0015T\"\r\u00d42\u00d3D!+\u00d3+\u00b1Vs=]\u00f1voN\bJ\u0080\u009c\u0006"
         .length();
      char c0 = ' ';
      int j3 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (j4) {
               case 0:
                  astring[i2++] = s3;
                  if ((j3 += c0) >= j2) {
                     d = astring;
                     f = new String[6];
                     j = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int l = 1; l < 8; l++) {
                        abyte4[l] = (byte)(k2 << l * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int i1 = 0;
                     String s = "\u00de\u0092\u0094n\u00dbk\n\u001cy'\u0003\u0083(\u00f5\\\u00c2\u0092j\u0084,\u00ad\u00f4\u00f7\u00b1";
                     int j1 = "\u00de\u0092\u0094n\u00dbk\n\u001cy'\u0003\u0083(\u00f5\\\u00c2\u0092j\u0084,\u00ad\u00f4\u00f7\u00b1".length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        j4 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(j4, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j4 = i1++;
                        long k3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long k1 = k3;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(k1 >>> 56),
                                 (byte)(k1 >>> 48),
                                 (byte)(k1 >>> 40),
                                 (byte)(k1 >>> 32),
                                 (byte)(k1 >>> 24),
                                 (byte)(k1 >>> 16),
                                 (byte)(k1 >>> 8),
                                 (byte)k1
                              }
                           );
                           long i4 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[j4] = i4;
                                 if (b0 >= j1) {
                                    h = along;
                                    i = new Integer[5];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int jx = 1; jx < 8; jx++) {
                                       abyte4[jx] = (byte)(k2 << jx * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long k = -1712416792873856307L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(k >>> 56),
                                          (byte)(k >>> 48),
                                          (byte)(k >>> 40),
                                          (byte)(k >>> 32),
                                          (byte)(k >>> 24),
                                          (byte)(k >>> 16),
                                          (byte)(k >>> 8),
                                          (byte)k
                                       }
                                    );
                                    long l3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    long ix = l3;
                                    w = new eq(l2);
                                    o = new ArrayList();
                                    L = new ch(i3, yr.OUT_BACK, ix);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j4] = i4;
                                 if (b0 < j1) {
                                    continue label46;
                                 }

                                 s = "\u00f5\u00e4.\u00f2\u00e0-H\u0088y\u0011^\u00f7;\u00e4=o";
                                 j1 = "\u00f5\u00e4.\u00f2\u00e0-H\u0088y\u0011^\u00f7;\u00e4=o".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j4 = i1++;
                           k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((j3 += c0) < j2) {
                     c0 = s1.charAt(j3);
                     continue label64;
                  }

                  s1 = "\u007f\u00a3B\u00ffJ\u00d6\u00b5\np\u00ae\u00cez\u0081\u0098f\u00a7\u00aa\u000f\u0081\u00d1\u00e4m@*\u007f\u00f2\u0011\u00cd\u0006\u00a6\u00db\u00b9\u0010\u00ea\u0003\u00d0\u00dbH\u008a\b~\u008c\u00c4\u00bb\u0013\u000e\u00b9\u0095D";
                  j2 = "\u007f\u00a3B\u00ffJ\u00d6\u00b5\np\u00ae\u00cez\u0081\u0098f\u00a7\u00aa\u000f\u0081\u00d1\u00e4m@*\u007f\u00f2\u0011\u00cd\u0006\u00a6\u00db\u00b9\u0010\u00ea\u0003\u00d0\u00dbH\u008a\b~\u008c\u00c4\u00bb\u0013\u000e\u00b9\u0095D"
                     .length();
                  c0 = ' ';
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            j4 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String b(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5655;
      if (f[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/eq", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         f[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/eq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int d(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22594;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/eq", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int d(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = d(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite d(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("d".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/eq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
