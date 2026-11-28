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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.Module;
import su.catlean.module.combat.AbstractBlockAuraBase;
import su.catlean.net.su;
import su.catlean.setting.BlockList;

public final class bv extends AbstractBlockAuraBase {
   @NotNull
   public static final bv L;
   @NotNull
   private static final BlockListSetting Z;
   private static final long c = xf.a(-5704679111260582464L, -3269256897764804385L, MethodHandles.lookup().lookupClass()).a(270504243947903L);
   private static final String[] e;
   private static final String[] g;
   private static final Map n = new HashMap(13);
   private static final long[] w;
   private static final Integer[] C;
   private static final Map D;

   private bv(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 40885631440615L;
      super(c<"q">(12597, 6965684445433247368L ^ var1), SubCategories.K(), 0, i, false, f<"s">(15574, 6639356316651229414L ^ var1), null);
   }

   private final BlockList H(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 1725873893157L;
      return (yt)Z.p(this, i, P[0]);
   }

   private final void z(long var1, yt var3) {
      var1 = c ^ var1;
      long i = var1 ^ 31799166990382L;
      Z.E(this, i, P[0], var3);
   }

   @Flow
   private final void V(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/bv.txt]
   }

   public final boolean m(long var1, @NotNull BlockPos var3) {
      var1 = c ^ var1;
      long i = var1 ^ 72204805898796L;
      long j = var1 ^ 131097800628202L;
      long k = var1 ^ 92908342636749L;
      int l = (int)((var1 ^ 41622026926247L) >>> 32);
      int i1 = (int)((var1 ^ 41622026926247L) << 32 >>> 32);
      xm.a<"m">(6843894391599592681L, var1);
      Intrinsics.checkNotNullParameter(var3, c<"q">(26253, 4124882371874163224L ^ var1));

      try {
         boolean flag = w4.W.D(var3, this.Y(i), this.N(), k, this.R(j), this.O(l, i1));
         if (xm.a<"m">(6816012432229001356L, var1) == 0) {
            xm.a<"m">(new Module[2], 6890991310798370899L, var1);
         }

         return flag;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 6829662841064586904L, var1);
      }
   }

   @NotNull
   @Override
   protected List t(long var1) {
      long i = var1 ^ 1879074252136L;
      return this.H(i).W();
   }

   static {
      long l1 = c ^ 131700613675027L;
      long i2 = l1 ^ 37808002938639L;
      int j2 = (int)((l1 ^ 139889340452344L) >>> 48);
      long k2 = (l1 ^ 139889340452344L) << 16 >>> 16;
      long l2 = l1 ^ 75224079158383L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/bv/1.txt>";
      int k1 = 1276 /* encrypted table #0, raw/blobs/bv/0.txt */;
      char c0 = 16;
      int i3 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i3, i3 + c0);
         int j3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s4 = c(abyte2).intern();
            switch (j3) {
               case 0:
                  astring[j1++] = s4;
                  if ((i3 += c0) >= k1) {
                     e = astring;
                     g = new String[9];
                     D = new HashMap(13);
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
                     String s = "_wfG\u0011[\u00ac\u00f6\u0001\u00b0\u0093\u00c2\u00b2\u0002\u00de\u00db\u00a3\u0002e#9\u00e2F\u00c9";
                     int k = "_wfG\u0011[\u00ac\u00f6\u0001\u00b0\u0093\u00c2\u00b2\u0002\u00de\u00db\u00a3\u0002e#9\u00e2F\u00c9".length();
                     byte b0 = 0;

                     do {
                        j3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                        j3 = j++;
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
                        byte b1 = -1;
                        along[j3] = k3;
                     } while (b0 < k);

                     w = along;
                     C = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new MutablePropertyReference1Impl(bv.class, c<"q">(3291, 910137833973091066L ^ l1), c<"q">(30885, 6091906895683223173L ^ l1), 0)
                     };
                     P = akproperty;
                     L = new bv(l2);
                     fh fh = L;
                     String s3 = c<"q">(11593, 6481299226190949228L ^ l1);
                     Block[] ablock = new Block[1];
                     Block block = Blocks.OBSIDIAN;
                     Intrinsics.checkNotNullExpressionValue(Blocks.OBSIDIAN, c<"q">(15913, 7744750165519251467L ^ l1));
                     ablock[0] = block;
                     Z = SettingFactory.w(fh, s3, new BlockList((short)j2, CollectionsKt.mutableListOf(ablock), k2), null, null, f<"s">(3346, 1467473647637668017L ^ l1), null, i2);
                     return;
                  }

                  c0 = s1.charAt(i3);
                  break;
               default:
                  astring[j1++] = s4;
                  if ((i3 += c0) < k1) {
                     c0 = s1.charAt(i3);
                     continue label45;
                  }

                  s1 = "\u00ec\u001d+\u0019v\u008dW\u00a5\u009d\u00dc\u001bGS.\u00d0\u00c7i\u0082N\u00d2\u0005\u0016\u00a1|\u00c3\u009a\u00f7)\u00a4\u00baQ\u00a6 q\u00e3\u0010]\u0092\u00f0ZG\u00b3M_z^\u0005\u00b8\u00a3E\u009c}3\u001c\u0006p\u00f4_j2\u0097\u000eL\u00f0\u00ff";
                  k1 = "\u00ec\u001d+\u0019v\u008dW\u00a5\u009d\u00dc\u001bGS.\u00d0\u00c7i\u0082N\u00d2\u0005\u0016\u00a1|\u00c3\u009a\u00f7)\u00a4\u00baQ\u00a6 q\u00e3\u0010]\u0092\u00f0ZG\u00b3M_z^\u0005\u00b8\u00a3E\u009c}3\u001c\u0006p\u00f4_j2\u0097\u000eL\u00f0\u00ff"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s2 = s1.substring(++i3, i3 + c0);
            j3 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13257;
      if (g[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])n.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bv", exception);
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
         throw new RuntimeException("su/catlean/bv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 6220;
      if (C[i] == null) {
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
         long j = w[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])D.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               D.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/bv", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         C[i] = k;
      }

      return C[i];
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
         throw new RuntimeException("su/catlean/bv" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
