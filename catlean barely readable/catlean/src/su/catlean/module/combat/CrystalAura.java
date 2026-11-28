package su.catlean.module.combat;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;
import kotlin.reflect.KProperty;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.AfterSendPacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.module.Module;

public final class CrystalAura extends Module {
   @NotNull
   public static final CrystalAura w;
   static final KProperty[] p;
   @NotNull
   private static final IntSetting y;
   private static int L;
   private static final long a = xf.a(-2709118435896692233L, 3006177079971231370L, MethodHandles.lookup().lookupClass()).a(184303590665050L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private CrystalAura(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 124090870478354L;
      super(b<"q">(29762, 5335296726326170771L ^ var1), SubCategories.s(), null, ix, 4, null);
   }

   private final int J(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 138735225762407L;
      return ((Number)y.p(this, ix, p[0])).intValue();
   }

   @Flow
   private final void J(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalAura.txt]
   }

   @Flow
   private final void S(AfterSendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalAura.txt]
   }

   private final Vec3 x(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/CrystalAura.txt]
   }

   private static final boolean Y(ItemStack var0) {
      long ix = a ^ 119564224877533L;
      Intrinsics.checkNotNullParameter(var0, b<"q">(11119, 2260808566564534553L ^ ix));
      return Intrinsics.areEqual(var0.getItem(), Items.MACE);
   }

   static {
      long l1 = a ^ 65967933075128L;
      long i2 = l1 ^ 26054602348777L;
      long j2 = l1 ^ 30169440893738L;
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
      String s1 = "\u009f\u00e0E\u00c1\u000b\u001a\u0084\u00bc~\u0093\u00a5=\u009a\u009a\u0080D\u0018\u00a6?{\u00e5\u00cd\u0090G\u00c2\u0089\u00d5H;JT|\u00a1\u00b2\u00a77\u00d86U\u00a3b \u0091 \b\u00a4\u0015\u00b1\u00abtJJ\u00c46Q\u00f49\u00a2\u00a8\u00e2\u00ff\u00e7\u00c2Q\u00ee\u00f4W<\u00c3)r\u00da\u00942\u0010\u0013B\u00afM\u00d0H\u0089k\u00f4\u001aS\u0007\u008aaO\u00a4\u0010c\u00f6[\u0092\u00b0\u00a4/X\u00e9\u00fe\u00e0\u00f1SS\u0088Q";
      int k1 = "\u009f\u00e0E\u00c1\u000b\u001a\u0084\u00bc~\u0093\u00a5=\u009a\u009a\u0080D\u0018\u00a6?{\u00e5\u00cd\u0090G\u00c2\u0089\u00d5H;JT|\u00a1\u00b2\u00a77\u00d86U\u00a3b \u0091 \b\u00a4\u0015\u00b1\u00abtJJ\u00c46Q\u00f49\u00a2\u00a8\u00e2\u00ff\u00e7\u00c2Q\u00ee\u00f4W<\u00c3)r\u00da\u00942\u0010\u0013B\u00afM\u00d0H\u0089k\u00f4\u001aS\u0007\u008aaO\u00a4\u0010c\u00f6[\u0092\u00b0\u00a4/X\u00e9\u00fe\u00e0\u00f1SS\u0088Q"
         .length();
      char c0 = 16;
      int k2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     d = new String[7];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[4];
                     int j = 0;
                     String s = "\u00c3sr\u008e\u00adVI\u0006\u000b\u00bb\u0002\u001d\u00ad/\u000f\u00ce";
                     int k = "\u00c3sr\u008e\u00adVI\u0006\u000b\u00bb\u0002\u001d\u00ad/\u000f\u00ce".length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        j3 = j++;
                        long l2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = l2;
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
                           long i3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[j3] = i3;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[4];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          CrystalAura.class, b<"q">(29541, 3277154919073717361L ^ l1), b<"q">(8734, 7072720124763524364L ^ l1), 0
                                       )
                                    };
                                    p = akproperty;
                                    w = new CrystalAura(j2);
                                    y = SettingFactory.i(
                                       w,
                                       i2,
                                       b<"q">(14479, 4361760737023219615L ^ l1),
                                       c<"l">(19117, 1013182552238164262L ^ l1),
                                       new IntRange(0, c<"l">(1538, 519411079332808075L ^ l1)),
                                       null,
                                       null,
                                       c<"l">(29383, 5573194341768966477L ^ l1),
                                       null
                                    );
                                    L = -1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[j3] = i3;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0096w\u00a7\u00fe\u00d8\u00f1@\u00fe\u00b5\u001a\u0092\u00f0\u00a5\u00c9\u00c7\u00e7";
                                 k = "\u0096w\u00a7\u00fe\u00d8\u00f1@\u00fe\u00b5\u001a\u0092\u00f0\u00a5\u00c9\u00c7\u00e7".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           j3 = j++;
                           l2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label54;
                  }

                  s1 = "\u007f\u00bb\u009c\u00da\u00e2\u0006:.#Q\u0081\u007fV \u00a6B\u00da+j\u00a3\u008cf\u00d1\u00d7\u00f0\b\u00e6't\u00120\\ '\u0098\u0005\u0094\u0095\u00d3<\u00ce\u00c8\u001c\u00ec\u00e8Kz\u00cc8\u00c9\u00ebK \u00fe3\u0086\u0015d\u00a5eNi\u00be\u0011\u0099";
                  k1 = "\u007f\u00bb\u009c\u00da\u00e2\u0006:.#Q\u0081\u007fV \u00a6B\u00da+j\u00a3\u008cf\u00d1\u00d7\u00f0\b\u00e6't\u00120\\ '\u0098\u0005\u0094\u0095\u00d3<\u00ce\u00c8\u001c\u00ec\u00e8Kz\u00cc8\u00c9\u00ebK \u00fe3\u0086\u0015d\u00a5eNi\u00be\u0011\u0099"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            j3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13634;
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
            throw new RuntimeException("su/catlean/jg", exception);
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
         throw new RuntimeException("su/catlean/jg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 6619;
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
         long j = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/jg", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = c(ix, j);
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
         throw new RuntimeException("su/catlean/jg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
