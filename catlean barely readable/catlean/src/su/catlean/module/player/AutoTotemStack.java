package su.catlean.module.player;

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
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.game.oy;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoTotemStack extends Module {
   @NotNull
   public static final AutoTotemStack I;
   @NotNull
   private static final oy i;
   private static int L;
   private static int O;
   private static final long a = xf.a(-7526857588612009851L, -6041436923935716193L, MethodHandles.lookup().lookupClass()).a(184463364974972L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map j;

   private AutoTotemStack(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 50128202720107L;
      super(b<"x">(3103, 521774974065989286L ^ var1), SubCategories.J(), null, ix, 4, null);
   }

   public final int i() {
      return L;
   }

   public final void o(int var1) {
      L = var1;
   }

   public final int h() {
      return O;
   }

   public final void V(int var1) {
      O = var1;
   }

   @Flow
   private final void k(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTotemStack.txt]
   }

   private final boolean a(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTotemStack.txt]
   }

   private final boolean Q(ItemStack param1, ItemStack param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTotemStack.txt]
   }

   static {
      long l1 = a ^ 82949826301244L;
      long i2 = l1 ^ 60151266610647L;
      long i4 = l1 ^ 106070939127911L;
      int j2 = (int)((l1 ^ 106070939127911L) >>> 48);
      int k2 = (int)((l1 ^ 106070939127911L) << 16 >>> 32);
      int l2 = (int)(i4 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[4];
      int j1 = 0;
      String s1 = "\u001f\"i\u00a4&|\t\u00e7\n\u00fc\u00f0\u009f\u0010\u00ba\u00d5\u0004\u0084\u0007\u008b\u0093WZ\u00a0S Z3B\u00e1\u0001\u00fd\u00b3*7\u008b\u0085\u000b|E\u00c98_\u00a70\u001f\u0007\u00fd\u00f5\u00cf\u00a0s\n\u001d\u00d8\u0097Iy";
      int k1 = "\u001f\"i\u00a4&|\t\u00e7\n\u00fc\u00f0\u009f\u0010\u00ba\u00d5\u0004\u0084\u0007\u008b\u0093WZ\u00a0S Z3B\u00e1\u0001\u00fd\u00b3*7\u008b\u0085\u000b|E\u00c98_\u00a70\u001f\u0007\u00fd\u00f5\u00cf\u00a0s\n\u001d\u00d8\u0097Iy"
         .length();
      char c0 = 24;
      int i3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((i3 += c0) >= k1) {
                     c = astring;
                     d = new String[4];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[13];
                     int jx = 0;
                     String s = "J\u00f1\b\u008e\u0094\u00d7\u00cd\u00f1U\u008c\u008a\u008cM0\u007f\u00aa%k\u00af/K\u001c\u00a6\n\u00be]J\u00cc\u0004\u00dc\"\u00af\u00ce\u0003\u00a6\u00ed\u009f\u00aa\u00f9\u001d\u00fde\u00cf\u0017dt\u008f\f\u001az\u00eeD\u00a4\u00f4\u0091\u00e9+6\u008c\u0012\u007fy\u00991\u0089\u009f\u0081)\u0017\u00c5\u00ee\u0018\u00aa)\u00c8\u00c5W&\u00b13\u00d8\u00cf\u00a02\u000e\u00b8\f\u0090";
                     int k = "J\u00f1\b\u008e\u0094\u00d7\u00cd\u00f1U\u008c\u008a\u008cM0\u007f\u00aa%k\u00af/K\u001c\u00a6\n\u00be]J\u00cc\u0004\u00dc\"\u00af\u00ce\u0003\u00a6\u00ed\u009f\u00aa\u00f9\u001d\u00fde\u00cf\u0017dt\u008f\f\u001az\u00eeD\u00a4\u00f4\u0091\u00e9+6\u008c\u0012\u007fy\u00991\u0089\u009f\u0081)\u0017\u00c5\u00ee\u0018\u00aa)\u00c8\u00c5W&\u00b13\u00d8\u00cf\u00a02\u000e\u00b8\f\u0090"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int j3 = jx++;
                        long k3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = k3;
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
                           long l3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[j3] = l3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[13];
                                    I = new AutoTotemStack(i2);
                                    i = new oy((short)j2, k2, (char)l2);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = l3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "f\u00aa>\u00e9M\u0012\u00f8X\u0091\u00f6\u00d9\u0091\u00f6@\u00c9x";
                                 k = "f\u00aa>\u00e9M\u0012\u00f8X\u0091\u00f6\u00d9\u0091\u00f6@\u00c9x".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = jx++;
                           k3 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label54;
                  }

                  s1 = "\u0097\u001d\u00bb\u00d9\u00ba\u00b11\u00ac\u00d9\u00ac\u00fe\u00d5!\u0091V\u0086\u00c5,fMZ<\u0084\u00d5(\u00bfx\u00a3u<6r\u00c3\u001e\u00d9\u00c8\u00debF\u00ef\u00a0\u009d\u0001@)\u009f\u00ff\u00f646\u00f2\u00f1\u00ee.\u00af\u000b4\u008e\u00e80o\u0091h9M";
                  k1 = "\u0097\u001d\u00bb\u00d9\u00ba\u00b11\u00ac\u00d9\u00ac\u00fe\u00d5!\u0091V\u0086\u00c5,fMZ<\u0084\u00d5(\u00bfx\u00a3u<6r\u00c3\u001e\u00d9\u00c8\u00debF\u00ef\u00a0\u009d\u0001@)\u009f\u00ff\u00f646\u00f2\u00f1\u00ee.\u00af\u000b4\u008e\u00e80o\u0091h9M"
                     .length();
                  c0 = 24;
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6736;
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
            throw new RuntimeException("su/catlean/jh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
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
         throw new RuntimeException("su/catlean/jh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6815;
      if (h[ix] == null) {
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
         long jx = g[ix];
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
            throw new RuntimeException("su/catlean/jh", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite c(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("c".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/jh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
