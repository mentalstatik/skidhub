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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KProperty;
import net.minecraft.world.effect.MobEffects;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.MoveEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.player.SprintEvent;
import su.catlean.module.Module;

public final class DolphinGrace extends Module {
   @NotNull
   public static final DolphinGrace i;
   static final KProperty[] o;
   @NotNull
   private static final EnumSetting D;
   @NotNull
   private static final FloatSetting c;
   private static final long a = xf.a(5402385074668924206L, 1378821607244170491L, MethodHandles.lookup().lookupClass()).a(242884641473942L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private DolphinGrace(short var1, short var2, int var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ a;
      long j = ix ^ 104489354946097L;
      super(b<"z">(23067, 4617331234979884680L ^ ix), SubCategories.k(), null, j, 4, null);
   }

   private final n v(long var1, char var3) {
      long ix = (var1 << 16 | (long)var3 << 48 >>> 48) ^ a;
      long j = ix ^ 39293221204312L;
      return (n)D.p(this, j, o[0]);
   }

   private final float s(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 137453872788027L;
      return ((Number)c.p(this, ix, o[1])).floatValue();
   }

   @Override
   public void P(long var1) {
      long ix = (var1 ^ 31595000914552L) >>> 16;
      int j = (int)((var1 ^ 31595000914552L) << 48 >>> 48);
      long k = var1 ^ 6746748052748L;

      try {
         if (this.v(ix, (char)j) == n.DolphinGrace) {
            lz.l(k).removeEffect(MobEffects.DOLPHINS_GRACE);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1329805086317347214L, var1);
      }
   }

   @Flow
   private final void u(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DolphinGrace.txt]
   }

   @Flow
   private final void q(MoveEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DolphinGrace.txt]
   }

   @Flow
   private final void Q(SprintEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/DolphinGrace.txt]
   }

   static {
      long l1 = a ^ 61561032665172L;
      long l3 = l1 ^ 62286490349029L;
      int i2 = (int)((l1 ^ 62286490349029L) >>> 48);
      int j2 = (int)((l1 ^ 62286490349029L) << 16 >>> 48);
      int k2 = (int)(l3 << 32 >>> 32);
      long l2 = l1 ^ 129966588832702L;
      long i3 = l1 ^ 3884784868770L;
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
      String s1 = "RY\u00cd\u00c0\u00a6Z\u00d9\u0018A\u009c\u00fc\u00a7\u008f\u001b\u00db]c4\u009a\u00c5S\u001dO\u0088\u001d\u0085\u00d3b!7Nx\u009d\u008bca\u0002\u00cbUQ\u00104Wc\u00c7\u00c8\u001e[\u00cfP\nr\u00ea\u0084\u0097\u00ce\u00d6\u0010\"\u0090\u001976\u009d\u001d\u009a\u00b4$\u00c6\u009f\u001a\rp\u0002\u0018s^\u001c\u0018\u00fc\u00ed\u00a7gE\u00dc\t\u0098\u007f3&S \u00c7\u00dd0\u00f0\u009e\u00c8\u0090\u0010K\u00fcTY\u0099\u00dd\u00e1\u0006\u0012n\u00ac\u00ec\u0095\u00f5\u00ecl";
      int k1 = "RY\u00cd\u00c0\u00a6Z\u00d9\u0018A\u009c\u00fc\u00a7\u008f\u001b\u00db]c4\u009a\u00c5S\u001dO\u0088\u001d\u0085\u00d3b!7Nx\u009d\u008bca\u0002\u00cbUQ\u00104Wc\u00c7\u00c8\u001e[\u00cfP\nr\u00ea\u0084\u0097\u00ce\u00d6\u0010\"\u0090\u001976\u009d\u001d\u009a\u00b4$\u00c6\u009f\u001a\rp\u0002\u0018s^\u001c\u0018\u00fc\u00ed\u00a7gE\u00dc\t\u0098\u007f3&S \u00c7\u00dd0\u00f0\u009e\u00c8\u0090\u0010K\u00fcTY\u0099\u00dd\u00e1\u0006\u0012n\u00ac\u00ec\u0095\u00f5\u00ecl"
         .length();
      char c0 = '(';
      int j3 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     d = astring;
                     e = new String[7];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "Yv\u00b8\u00d3#\u0007%D|\u0002\u0095E\u00a0\u0084\u00e8G";
                     int k = "Yv\u00b8\u00d3#\u0007%D|\u0002\u0095E\u00a0\u0084\u00e8G".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int k3 = j++;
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
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[k3] = i4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(DolphinGrace.class, b<"z">(18106, 7567152163015331364L ^ l1), b<"z">(2855, 2616129805829358523L ^ l1), 0),
                        new PropertyReference1Impl(DolphinGrace.class, b<"z">(26285, 784754109674696245L ^ l1), b<"z">(2206, 4647335715803512833L ^ l1), 0)
                     };
                     o = akproperty;
                     i = new DolphinGrace((short)i2, (short)j2, k2);
                     D = SettingFactory.P(i, b<"z">(23175, 7835416854222803486L ^ l1), n.DolphinGrace, l2, null, null, (int)along[1], null);
                     c = SettingFactory.H(i, b<"z">(8032, 1967741995694151677L ^ l1), 2.0F, RangesKt.rangeTo(1.0F, 10.0F), null, null, (int)along[0], null, i3);
                     return;
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label47;
                  }

                  s1 = "\n\u00b0\u00e1\u0080\u0003\u0080\u00b9\u00e6%\u00d6jl!\u0005\u00ae1 \u00ec\u00bd\u009e\u00b1w\u00dd\u0016\u0093\u008b\u000b7W\u00b2\u00b6\u00d6\u00d7iHf^\u00b5}>\u00a1\u00da\u009e7\u00b4O\u0002MI";
                  k1 = "\n\u00b0\u00e1\u0080\u0003\u0080\u00b9\u00e6%\u00d6jl!\u0005\u00ae1 \u00ec\u00bd\u009e\u00b1w\u00dd\u0016\u0093\u008b\u000b7W\u00b2\u00b6\u00d6\u00d7iHf^\u00b5}>\u00a1\u00da\u009e7\u00b4O\u0002MI"
                     .length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12580;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/be", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/be" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
