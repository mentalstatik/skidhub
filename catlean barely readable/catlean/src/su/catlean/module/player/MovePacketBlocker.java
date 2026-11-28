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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.module.Module;

public final class MovePacketBlocker extends Module {
   @NotNull
   public static final MovePacketBlocker p;
   static final KProperty[] D;
   @NotNull
   private static final BoolSetting M;
   @NotNull
   private static final BoolSetting v;
   private static final long a = xf.a(3516314084922688684L, 4068722455763382749L, MethodHandles.lookup().lookupClass()).a(60658533888293L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private MovePacketBlocker(int var1, char var2, short var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      long j = i ^ 13324027128080L;
      super(b<"f">(27326, 7433114470826852632L ^ i), SubCategories.H(), null, j, 4, null);
   }

   private final boolean X(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 55138820395519L;
      return (Boolean)M.p(this, i, D[0]);
   }

   private final boolean t(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 19987053442999L;
      return (Boolean)v.p(this, i, D[1]);
   }

   @Flow
   private final void B(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/MovePacketBlocker.txt]
   }

   static {
      long l1 = a ^ 19217850568156L;
      long i2 = l1 ^ 96863906154813L;
      long k3 = l1 ^ 84901059053388L;
      int j2 = (int)((l1 ^ 84901059053388L) >>> 32);
      int k2 = (int)((l1 ^ 84901059053388L) << 32 >>> 48);
      int l2 = (int)(k3 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/MovePacketBlocker/2.txt>";
      int k1 = 689 /* encrypted table #0, raw/blobs/MovePacketBlocker/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label47:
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
                     d = new String[8];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u0010\u0090\u00bb\u008c\u00a5\u00c8X*\u00de\u00ddjL\u00f1a\u008a'";
                     int k = "\u0010\u0090\u00bb\u008c\u00a5\u00c8X*\u00de\u00ddjL\u00f1a\u008a'".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int j3 = j++;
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
                        long l3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[j3] = l3;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(MovePacketBlocker.class, b<"f">(28173, 170658597147551843L ^ l1), b<"f">(24474, 7152493062127491575L ^ l1), 0),
                        new PropertyReference1Impl(MovePacketBlocker.class, b<"f">(26707, 2523602878147210809L ^ l1), b<"f">(16227, 5112551886497446159L ^ l1), 0)
                     };
                     D = akproperty;
                     p = new MovePacketBlocker(j2, (char)k2, (short)l2);
                     M = SettingFactory.r(p, b<"f">(5657, 5547705684831359088L ^ l1), true, null, null, (int)along[0], i2, null);
                     v = SettingFactory.r(p, b<"f">(3856, 2325152681724791167L ^ l1), true, null, null, (int)along[1], i2, null);
                     return;
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label47;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/MovePacketBlocker/3.txt>";
                  k1 = 641 /* encrypted table #1, raw/blobs/MovePacketBlocker/1.txt */;
                  c0 = 16;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 24882;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/a3", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/a3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
