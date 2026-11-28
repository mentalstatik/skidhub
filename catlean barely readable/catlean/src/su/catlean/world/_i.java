package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.e;
import su.catlean.module.combat.AbstractBlockAuraBase;

public final class _i extends AbstractBlockAuraBase {
   @NotNull
   public static final _i P;
   static final KProperty[] J;
   @NotNull
   private static final EnumSetting n;
   @NotNull
   private static final BoolSetting U;
   private static final long c = xf.a(3203468262179302590L, -9211920889287760L, MethodHandles.lookup().lookupClass()).a(89180012110838L);
   private static final String[] e;
   private static final String[] g;
   private static final Map w = new HashMap(13);
   private static final long[] C;
   private static final Integer[] D;
   private static final Map L;

   private _i(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 121339192719111L;
      super(c<"v">(23507, 29703562765952295L ^ var1), SubCategories.s(), 0, i, false, f<"g">(21993, 7191356538326965528L ^ var1), null);
   }

   private final lb w(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 104759426129706L;
      return (lb)n.p(this, i, J[0]);
   }

   private final void F(long var1, lb var3) {
      var1 = c ^ var1;
      long i = var1 ^ 58382286064800L;
      n.E(this, i, J[0], var3);
   }

   private final boolean V(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 114569316787299L;
      return (Boolean)U.p(this, i, J[1]);
   }

   private final void u(long var1, boolean var3) {
      var1 = c ^ var1;
      long i = var1 ^ 36044910881071L;
      U.E(this, i, J[1], var3);
   }

   @Flow
   private final void r(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_i.txt]
   }

   private final void K(long param1, Player param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_i.txt]
   }

   @NotNull
   @Override
   protected List t(long var1) {
      return CollectionsKt.listOf(Blocks.SWEET_BERRY_BUSH);
   }

   @NotNull
   @Override
   protected t2 N() {
      return t2.NONE;
   }

   static {
      long l1 = c ^ 81762869542480L;
      long i2 = l1 ^ 96300748203100L;
      long j2 = l1 ^ 38721432574009L;
      long k2 = l1 ^ 55548841503692L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/_i/2.txt>";
      int k1 = 1600 /* encrypted table #0, raw/blobs/_i/0.txt */;
      char c0 = 24;
      int l2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     e = astring;
                     g = new String[13];
                     L = new HashMap(13);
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
                     String s = "\u00e4\u00d2\u00ddXIT\u008b\u00d6\u009b\u00de\u0094\u0097\u00a3\u00f4\u009ff}+\u0097\u00d4J\u00f4'O";
                     int k = "\u00e4\u00d2\u00ddXIT\u008b\u00d6\u009b\u00de\u0094\u0097\u00a3\u00f4\u009ff}+\u0097\u00d4J\u00f4'O".length();
                     byte b0 = 0;

                     do {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        i3 = j++;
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
                        long j3 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[i3] = j3;
                     } while (b0 < k);

                     C = along;
                     D = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(_i.class, c<"v">(5087, 2914568819684429540L ^ l1), c<"v">(1913, 4934270853464840775L ^ l1), 0),
                        new MutablePropertyReference1Impl(_i.class, c<"v">(31781, 4967683928417444121L ^ l1), c<"v">(10655, 3701135048169649317L ^ l1), 0)
                     };
                     J = akproperty;
                     P = new _i(k2);
                     n = SettingFactory.P(P, c<"v">(13089, 6097441943239749144L ^ l1), su.catlean.model.enums.lb.AUTO, i2, null, null, f<"g">(26518, 678017975935372448L ^ l1), null);
                     U = SettingFactory.r(P, c<"v">(19475, 2376777371749323051L ^ l1), false, null, null, f<"g">(21993, 7191399732546059998L ^ l1), j2, null);
                     return;
                  }

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label45;
                  }

                  s1 = "<encrypted string table #3 — raw/blobs/_i/3.txt>";
                  k1 = 616 /* encrypted table #1, raw/blobs/_i/1.txt */;
                  c0 = ' ';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            i3 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String c(byte[] var0) {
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

   private static String c(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 27489;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])w.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               w.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_i", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = e[i].getBytes("ISO-8859-1");
         g[i] = c(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[i];
   }

   private static Object c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = c(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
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
         throw new RuntimeException("su/catlean/_i" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 23917;
      if (D[i] == null) {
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
         long j = C[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])L.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               L.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_i", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         D[i] = k;
      }

      return D[i];
   }

   private static int f(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = f(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
   }

   private static CallSite f(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("f".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/_i" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
