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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.module.combat.AbstractBlockAuraBase;

public final class _y extends AbstractBlockAuraBase {
   @NotNull
   public static final _y U;
   static final KProperty[] D;
   @NotNull
   private static final EnumSetting w;
   @NotNull
   private static final EnumSetting L;
   private static final long c = xf.a(6801109127117498092L, 3843523020631937047L, MethodHandles.lookup().lookupClass()).a(250576518898954L);
   private static final String[] e;
   private static final String[] g;
   private static final Map n = new HashMap(13);
   private static final long[] C;
   private static final Integer[] J;
   private static final Map P;

   private _y(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 116981888839785L;
      super(c<"z">(4214, 6477384248735434452L ^ var1), SubCategories.s(), 0, i, false, f<"j">(20688, 2807187556740407282L ^ var1), null);
   }

   private final cs L(short var1, char var2, int var3) {
      long i = ((long)var1 << 48 | (long)var2 << 48 >>> 16 | (long)var3 << 32 >>> 32) ^ c;
      long j = i ^ 24192962696053L;
      return (cs)w.p(this, j, D[0]);
   }

   private final ow c(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 68791520287825L;
      return (ow)L.p(this, i, D[1]);
   }

   @Flow
   private final void C(PlayerUpdateEvent var1) {
      long i = c ^ 28735557618534L;
      long j = i ^ 106535500248269L;
      long k = i ^ 114707569415313L;
      AbstractBlockAuraBase.s(this, this.b(k), j, false, false, null, false, f<"j">(14278, 5933115645687283794L ^ i), null);
   }

   private final List b(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_y.txt]
   }

   private final List w(int param1, short param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/_y.txt]
   }

   @NotNull
   @Override
   protected List t(long var1) {
      long i = var1 ^ 0L;
      long j = var1 ^ 51596592380611L;
      long k = var1 ^ 92618480764415L;
      Module[] a_7 = xm.a<"m">(-2951532467254303428L, var1);

      _y _y;
      label32: {
         label36: {
            try {
               _y = this;
               if (a_7 != null) {
                  break label32;
               }

               if (this.c(j) != ow.WEB) {
                  break label36;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -2900441539191996435L, var1);
            }

            p2 p2 = p2.N;
            Block[] ablock = new Block[1];

            try {
               Block block = Blocks.COBWEB;
               Intrinsics.checkNotNullExpressionValue(Blocks.COBWEB, c<"z">(5672, 5484179980836750381L ^ var1));
               ablock[0] = block;
               if (p2.t(k, ablock).b()) {
                  return CollectionsKt.listOf(Blocks.COBWEB);
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -2900441539191996435L, var1);
            }
         }

         _y = this;
      }

      List list = _y.t(i);
      if (a_7 != null) {
         int l = xm.a<"m">(-2910324436146101881L, var1);
         xm.a<"m">(++l, -2925046933220401540L, var1);
      }

      return list;
   }

   static {
      long l1 = c ^ 88388950093076L;
      long i2 = l1 ^ 55690138312243L;
      long j2 = l1 ^ 48952784453606L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/_y/1.txt>";
      int k1 = 961 /* encrypted table #0, raw/blobs/_y/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = c(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[j1++] = s3;
                  if ((k2 += c0) >= k1) {
                     e = astring;
                     g = new String[10];
                     P = new HashMap(13);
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
                     String s = "\u0003\u00fa=>\u00a37\u00932\u00b5\u0083J\u00cf\u00fd\u00cc\u00f0v\u0014mq\u00d7\u00a4\u00a1\u00ce\u00c9";
                     int k = "\u0003\u00fa=>\u00a37\u00932\u00b5\u0083J\u00cf\u00fd\u00cc\u00f0v\u0014mq\u00d7\u00a4\u00a1\u00ce\u00c9".length();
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

                     C = along;
                     J = new Integer[3];
                     KProperty[] akproperty = new KProperty[]{
                        new PropertyReference1Impl(_y.class, c<"z">(8043, 6068825370923833097L ^ l1), c<"z">(509, 8903247863737190809L ^ l1), 0),
                        new PropertyReference1Impl(_y.class, c<"z">(24422, 4869376382586050311L ^ l1), c<"z">(13229, 7679541162087136205L ^ l1), 0)
                     };
                     D = akproperty;
                     U = new _y(j2);
                     w = SettingFactory.P(U, c<"z">(24347, 2884465015055538040L ^ l1), cs.AROUND_PLAYERS, i2, null, null, f<"j">(3007, 3279094690099911256L ^ l1), null);
                     L = SettingFactory.P(U, c<"z">(27210, 3426686201315549740L ^ l1), ow.OBBY, i2, null, null, f<"j">(20688, 2807269131045536053L ^ l1), null);
                     return;
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((k2 += c0) < k1) {
                     c0 = s1.charAt(k2);
                     continue label45;
                  }

                  s1 = "v\u0094\u00ef\u00f8\u0000\u00fa\u00f4U\u0094\u00b6'\u009b\u001ev\u00bb\u00f7\u009b\u00a5\u00da~\u00a3\u0010\u0013Uxr\u008d\u00ee\u00e5\u00a9\u00b5P \u00af5L\u00b4\u0080M@\u0086\u00cd\u00c1\u0015\u0096&\\\u00f5\u00c5)Q\u0007B\u00f2+\u00a1\u000f\u00f3\b\u00c3<\u00caF\u009c\u009c";
                  k1 = "v\u0094\u00ef\u00f8\u0000\u00fa\u00f4U\u0094\u00b6'\u009b\u001ev\u00bb\u00f7\u009b\u00a5\u00da~\u00a3\u0010\u0013Uxr\u008d\u00ee\u00e5\u00a9\u00b5P \u00af5L\u00b4\u0080M@\u0086\u00cd\u00c1\u0015\u0096&\\\u00f5\u00c5)Q\u0007B\u00f2+\u00a1\u000f\u00f3\b\u00c3<\u00caF\u009c\u009c"
                     .length();
                  c0 = ' ';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 1111;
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
            throw new RuntimeException("su/catlean/_y", exception);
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
         throw new RuntimeException("su/catlean/_y" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int f(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 24018;
      if (J[i] == null) {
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
         Object[] aobject = (Object[])P.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               P.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/_y", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         J[i] = k;
      }

      return J[i];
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
         throw new RuntimeException("su/catlean/_y" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
