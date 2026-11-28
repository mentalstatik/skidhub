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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.player.AttackEvent;
import su.catlean.event.events.player.UpdateCrosshairTarget;
import su.catlean.module.Module;

public final class Reach extends Module {
   @NotNull
   public static final Reach T;
   static final KProperty[] U;
   @NotNull
   private static final BoolSetting y;
   @NotNull
   private static final BoolSetting v;
   @NotNull
   private static final BoolSetting i;
   private static final long a = xf.a(3855458778189426015L, -3964401501030272422L, MethodHandles.lookup().lookupClass()).a(150610899341292L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private Reach(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 24441974822980L;
      super(b<"t">(15595, 5214027281757569216L ^ var1), SubCategories.H(), null, ix, 4, null);
   }

   private final boolean h(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 17620490024828L;
      return (Boolean)y.p(this, ix, U[0]);
   }

   private final boolean m(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 130026587384864L;
      return (Boolean)v.p(this, ix, U[1]);
   }

   private final boolean n(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 36337305875691L;
      return (Boolean)i.p(this, ix, U[2]);
   }

   @Flow
   private final void S(UpdateCrosshairTarget param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Reach.txt]
   }

   private final HitResult n(long param1, Entity param3, double param4, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Reach.txt]
   }

   @Flow
   public final void v(@NotNull AttackEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Reach.txt]
   }

   @Flow
   public final void I(@NotNull InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/Reach.txt]
   }

   static {
      long l1 = a ^ 54816035568574L;
      long i2 = l1 ^ 131611233468538L;
      long j2 = l1 ^ 112373852672117L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/Reach/1.txt>";
      int k1 = 3215 /* encrypted table #0, raw/blobs/Reach/0.txt */;
      char c0 = ' ';
      int k2 = -1;

      label47:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     c = astring;
                     d = new String[20];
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
                     String s = "\u00b1\u0084\u00c6\u0092\u0017Ebkn\u00a1ttHx\u00ac\u00c1";
                     int k = "\u00b1\u0084\u00c6\u0092\u0017Ebkn\u00a1ttHx\u00ac\u00c1".length();
                     byte b0 = 0;

                     do {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        l2 = j++;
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
                        long i3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[l2] = i3;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(Reach.class, b<"t">(31969, 556081262717994249L ^ l1), b<"t">(17967, 5603469180908650455L ^ l1), 0),
                        new PropertyReference1Impl(Reach.class, b<"t">(16970, 1041500632712985518L ^ l1), b<"t">(14338, 7941004777507275236L ^ l1), 0),
                        new PropertyReference1Impl(Reach.class, b<"t">(31927, 5681751765641561434L ^ l1), b<"t">(22993, 4671558164615012394L ^ l1), 0)
                     };
                     U = akproperty;
                     T = new Reach(i2);
                     y = SettingFactory.r(T, b<"t">(20861, 1665400632991950996L ^ l1), false, null, null, (int)along[1], j2, null);
                     v = SettingFactory.r(T, b<"t">(5938, 7886078341111443157L ^ l1), true, null, null, (int)along[0], j2, null);
                     i = SettingFactory.r(T, b<"t">(1109, 1934930752111934906L ^ l1), false, null, null, (int)along[0], j2, null);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label47;
                  }

                  s1 = "\u00d0\u00cam\u00fd\u00ea\u00b7a~\u009370\u0080\u00190\u00ce \u009at\u0094D\u00de\u001d\u00c4\u0099$\u00e5\b\u00f5AN\u009cc\u008b\u00ae{\u00e2\u00c9\u00a0q\u00cb(\u0096\u0096\u00b0\u0014\u00e0j\u00b5\u0016\u0014\u0083.\u001ac\u00b8@\u0013\u0085\u00bc\u00f0\u00c8\u00d3\u0082\u00c1d\u00bb\u00bf\u00e9D\u0003\u0083 k\u0005\u00de\u00d8\u00d8!\u00aa\u000f4";
                  k1 = "\u00d0\u00cam\u00fd\u00ea\u00b7a~\u009370\u0080\u00190\u00ce \u009at\u0094D\u00de\u001d\u00c4\u0099$\u00e5\b\u00f5AN\u009cc\u008b\u00ae{\u00e2\u00c9\u00a0q\u00cb(\u0096\u0096\u00b0\u0014\u00e0j\u00b5\u0016\u0014\u0083.\u001ac\u00b8@\u0013\u0085\u00bc\u00f0\u00c8\u00d3\u0082\u00c1d\u00bb\u00bf\u00e9D\u0003\u0083 k\u0005\u00de\u00d8\u00d8!\u00aa\u000f4"
                     .length();
                  c0 = '(';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            l2 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2046;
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
            throw new RuntimeException("su/catlean/ah", exception);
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
         throw new RuntimeException("su/catlean/ah" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
