package su.catlean.module.combat;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Unit;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket.Action;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.net.su;

public final class AutoTippedArrow extends Module {
   @NotNull
   public static final AutoTippedArrow N;
   private static final long a = xf.a(-4762722692926997130L, -2634849390316719182L, MethodHandles.lookup().lookupClass()).a(250487827592706L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private AutoTippedArrow(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 96845890813475L;
      super(b<"k">(17536, 5244190619991725642L ^ var1), SubCategories.l(), null, ix, 4, null);
   }

   @Flow
   private final void U(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTippedArrow.txt]
   }

   private final boolean c(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTippedArrow.txt]
   }

   private final boolean X(wm param1, short param2, char param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/AutoTippedArrow.txt]
   }

   private static final Unit q() {
      long ix = a ^ 133427923474694L;
      long j = ix ^ 32185889526745L;
      long j1 = ix ^ 26825029938253L;
      int k = (int)((ix ^ 26825029938253L) >>> 32);
      int l = (int)((ix ^ 26825029938253L) << 32 >>> 48);
      int i1 = (int)(j1 << 48 >>> 48);
      Packet packet = (Packet)(new ServerboundPlayerActionPacket(Action.RELEASE_USE_ITEM, BlockPos.ZERO, lz.l(j).getDirection()));
      lh.r(k, packet, l, i1);
      lz.l(j).releaseUsingItem();
      return Unit.INSTANCE;
   }

   static {
      long i2 = a ^ 101799202900302L;
      long j2 = i2 ^ 93262597625069L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(i2 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[3];
      int k1 = 0;
      String s1 = "\ro{\u00e2Z\r\u0002\u00f1J\u00fd\u001azL\u001a\u00022\u00f7@$\u008cT\u00ca(\u0003\u00d5\u0087\u00d5W\u00be\u00f0Ty\u0010\u00f8w\u00afBN\u00c5\u00da\u0005\u00cb\rD\u0095\u00da\u00cb{G(\u00ae\u00b1\u0086\u00dd\u00af}\u00b2\u00bds\u00003Y\u00824\u00dc\u0098\u00156[\u00e6\u00935e\u0090C\u00a6-\u00c0\u000e\u00f6\"#\u0087\u00d9\u0085F\u00eb\u00a8\u00c9\u00a0";
      int l1 = "\ro{\u00e2Z\r\u0002\u00f1J\u00fd\u001azL\u001a\u00022\u00f7@$\u008cT\u00ca(\u0003\u00d5\u0087\u00d5W\u00be\u00f0Ty\u0010\u00f8w\u00afBN\u00c5\u00da\u0005\u00cb\rD\u0095\u00da\u00cb{G(\u00ae\u00b1\u0086\u00dd\u00af}\u00b2\u00bds\u00003Y\u00824\u00dc\u0098\u00156[\u00e6\u00935e\u0090C\u00a6-\u00c0\u000e\u00f6\"#\u0087\u00d9\u0085F\u00eb\u00a8\u00c9\u00a0"
         .length();
      char c0 = ' ';
      int j1 = -1;

      while (true) {
         byte[] abyte2 = cipher1.doFinal(s1.substring(++j1, j1 + c0).getBytes("ISO-8859-1"));
         String s2 = b(abyte2).intern();
         int i3 = -1;
         astring[k1++] = s2;
         if ((j1 += c0) >= l1) {
            c = astring;
            d = new String[3];
            i = new HashMap(13);
            Cipher cipher;
            cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
            secretkeyfactory = SecretKeyFactory.getInstance("DES");
            abyte3 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

            for (int ix = 1; ix < 8; ix++) {
               abyte3[ix] = (byte)(i2 << ix * 8 >>> 56);
            }

            cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
            long[] along = new long[6];
            int j = 0;
            String s = "\u0002\u00b3\u00bd\u00c9\u0097\u00bb\u00c6(\u00cf\u0080L\u008d\u0099\u001f?\"\u00d3\u00a9%0\u0017\u00ad\u00a7s\u0086E\u00a7f\u00d1\u00ed0\u0082";
            int k = "\u0002\u00b3\u00bd\u00c9\u0097\u00bb\u00c6(\u00cf\u0080L\u008d\u0099\u001f?\"\u00d3\u00a9%0\u0017\u00ad\u00a7s\u0086E\u00a7f\u00d1\u00ed0\u0082"
               .length();
            byte b0 = 0;

            label32:
            while (true) {
               i3 = b0;
               b0 += 8;
               byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
               long[] along1 = along;
               i3 = j++;
               long k2 = (abyte[0] & 255L) << 56
                  | (abyte[1] & 255L) << 48
                  | (abyte[2] & 255L) << 40
                  | (abyte[3] & 255L) << 32
                  | (abyte[4] & 255L) << 24
                  | (abyte[5] & 255L) << 16
                  | (abyte[6] & 255L) << 8
                  | abyte[7] & 255L;
               byte b2 = -1;

               while (true) {
                  long l = k2;
                  byte[] abyte1 = cipher.doFinal(
                     new byte[]{
                        (byte)(l >>> 56), (byte)(l >>> 48), (byte)(l >>> 40), (byte)(l >>> 32), (byte)(l >>> 24), (byte)(l >>> 16), (byte)(l >>> 8), (byte)l
                     }
                  );
                  long l2 = (abyte1[0] & 255L) << 56
                     | (abyte1[1] & 255L) << 48
                     | (abyte1[2] & 255L) << 40
                     | (abyte1[3] & 255L) << 32
                     | (abyte1[4] & 255L) << 24
                     | (abyte1[5] & 255L) << 16
                     | (abyte1[6] & 255L) << 8
                     | abyte1[7] & 255L;
                  switch (b2) {
                     case 0:
                        along1[i3] = l2;
                        if (b0 >= k) {
                           g = along;
                           h = new Integer[6];
                           N = new AutoTippedArrow(j2);
                           return;
                        }
                        break;
                     default:
                        along1[i3] = l2;
                        if (b0 < k) {
                           continue label32;
                        }

                        s = "\u0082~\u001d5[h\u00165\u00bcDI\u00b3\u0017P\u00d0\u0018";
                        k = "\u0082~\u001d5[h\u00165\u00bcDI\u00b3\u0017P\u00d0\u0018".length();
                        b0 = 0;
                  }

                  byte b1 = b0;
                  b0 += 8;
                  abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                  along1 = along;
                  i3 = j++;
                  k2 = (abyte[0] & 255L) << 56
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

         c0 = s1.charAt(j1);
      }
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20328;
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
            throw new RuntimeException("su/catlean/jt", exception);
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
         throw new RuntimeException("su/catlean/jt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 4981;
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
            throw new RuntimeException("su/catlean/jt", exception);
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
         throw new RuntimeException("su/catlean/jt" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
