package su.catlean.module.misc;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.render.Render3DEvent;
import su.catlean.module.Module;

public final class Unknown4 extends Module {
   @NotNull
   public static final Unknown4 P;
   private static final long a = xf.a(5672493776071865519L, -2732970682242196656L, MethodHandles.lookup().lookupClass()).a(246891909213414L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private Unknown4(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 34545233965686L;
      super(b<"q">(22470, 397760505210807135L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   @Flow
   public final void F(@NotNull PlayerUpdateEvent var1) {
      Intrinsics.checkNotNullParameter(var1, "e");
   }

   @Flow
   private final void V(Render3DEvent var1) {
      long ix = a ^ 42029686340070L;
      long j = ix ^ 36988730352708L;
      long k = ix ^ 129104953190145L;
      int l = (int)((ix ^ 73664016760952L) >>> 32);
      int i1 = (int)((ix ^ 73664016760952L) << 32 >>> 32);
      long j1 = ix ^ 98594451928357L;
      BlockPos blockpos2 = BlockPos.containing((Position)lz.l(k).getEyePosition());
      Intrinsics.checkNotNullExpressionValue(blockpos2, b<"q">(19848, 8291595367055882695L ^ ix));
      BlockPos blockpos1 = blockpos2;
      int k1 = c<"y">(19871, 1830736139741228493L ^ ix);
      IntRange intrange = new IntRange(blockpos1.getX() - k1, blockpos1.getX() + k1);
      IntRange intrange1 = new IntRange(blockpos1.getY() - k1, blockpos1.getY() + k1);
      IntRange intrange2 = new IntRange(blockpos1.getZ() - k1, blockpos1.getZ() + k1);
      long l3 = 0L;
      long i4 = 0L;
      int[] aint1 = xm.a<"m">(-3387796879356781065L, ix);
      Iterable iterable = intrange;
      boolean flag = false;
      Collection collection = new ArrayList();
      boolean flag1 = false;
      int[] aint = aint1;
      Iterator iterator = iterable.iterator();

      label77:
      while (true) {
         Iterator iterator3 = iterator;

         label74:
         while (true) {
            if (!iterator3.hasNext()) {
               break label77;
            }

            int l1 = ((IntIterator)iterator).nextInt();
            int i2 = l1;
            boolean flag2 = false;
            Iterable iterable1 = intrange1;
            boolean flag3 = false;
            var arraylist = new ArrayList();
            boolean flag4 = false;
            if (aint == null) {
               break label77;
            }

            Iterator iterator1 = iterable1.iterator();

            label71:
            while (true) {
               int k4 = iterator1.hasNext();

               label69:
               while (true) {
                  if (!k4) {
                     break label71;
                  }

                  int j2 = ((IntIterator)iterator1).nextInt();
                  int k2 = j2;
                  boolean flag5 = false;
                  Iterable iterable2 = intrange2;
                  boolean flag6 = false;
                  var arraylist1 = new ArrayList();
                  boolean flag7 = false;
                  boolean flag8 = false;
                  iterator3 = iterable2.iterator();
                  if (aint == null) {
                     continue label74;
                  }

                  Iterator iterator2 = iterator3;

                  while (iterator2.hasNext()) {
                     int l2 = ((IntIterator)iterator2).nextInt();
                     boolean flag9 = false;
                     int i3 = l2;
                     boolean flag10 = false;
                     qh.C.c(false);
                     float f = 0.0F;
                     boolean flag11 = false;
                     long j3 = lz.S();
                     boolean flag12 = false;
                     qh qhx = qh.C;
                     BlockPos blockpos = new BlockPos(i2, k2, l2);
                     Vec3 vec3 = n0.V(l, blockpos, i1).add(0.0, 0.5, 0.0);
                     Intrinsics.checkNotNullExpressionValue(vec3, b<"q">(10943, 4545630893790437107L ^ ix));
                     f = qh.A(qhx, vec3, null, 0, j, true, null, null, c<"y">(1149, 8364956603987731500L ^ ix), null);
                     Unit unit = Unit.INSTANCE;
                     i4 += TuplesKt.to(unit, lz.S() - j3).getSecond().longValue();
                     qh.C.c(true);
                     float f1 = 0.0F;
                     boolean flag13 = false;
                     long k3 = lz.S();
                     boolean flag14 = false;
                     qh qhx = qh.C;
                     blockpos = new BlockPos(i2, k2, l2);
                     vec3 = n0.V(l, blockpos, i1).add(0.0, 0.5, 0.0);
                     Intrinsics.checkNotNullExpressionValue(vec3, b<"q">(22001, 7788355741218562488L ^ ix));
                     float f2 = qh.A(qhx, vec3, null, 0, j, true, null, null, c<"y">(369, 3312280721762099489L ^ ix), null);
                     unit = Unit.INSTANCE;
                     l3 += TuplesKt.to(unit, lz.S() - k3).getSecond().longValue();
                     float f3;
                     k4 = (f3 = f - f2) == 0.0F ? 0 : (f3 < 0.0F ? -1 : 1);
                     if (aint == null) {
                        continue label69;
                     }

                     label63: {
                        label62: {
                           try {
                              if (aint == null) {
                                 break label63;
                              }

                              if (!k4) {
                                 break label62;
                              }
                           } catch (NumberFormatException numberformatexception1) {
                              throw xm.a<"m">(numberformatexception1, -3446250939785840811L, ix);
                           }

                           k4 = 0;
                           break label63;
                        }

                        k4 = 1;
                     }

                     try {
                        if (!k4) {
                           da.T(P, new BlockPos(i2, k2, i3) + " " + f + b<"q">(29189, 479749832619312712L ^ ix) + f2, false, j1, 2, null);
                        }
                     } catch (NumberFormatException numberformatexception) {
                        throw xm.a<"m">(numberformatexception, -3446250939785840811L, ix);
                     }

                     Unit unit1 = Unit.INSTANCE;
                     boolean flag15 = false;
                     arraylist1.add(unit1);
                     if (aint == null) {
                        break;
                     }
                  }

                  var iterable3 = arraylist1;
                  CollectionsKt.addAll(arraylist, iterable3);
                  if (aint == null) {
                     break label71;
                  }
                  break;
               }
            }

            var iterable4 = arraylist;
            CollectionsKt.addAll(collection, iterable4);
            if (aint != null) {
               break;
            }
            break label77;
         }
      }

      int j4 = (int)((float)(i4 - l3) / (float)Math.max(i4, 1L) * 100.0F);
      da.T(
         this,
         b<"q">(11446, 1335822892787210493L ^ ix) + i4 + b<"q">(22555, 3868556792385432661L ^ ix) + l3 + b<"q">(6608, 8375887591570681240L ^ ix) + j4 + "%",
         false,
         j1,
         2,
         null
      );
   }

   static {
      long l1 = a ^ 112473136934246L;
      long i2 = l1 ^ 45574644677776L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/Unknown4/1.txt>";
      int k1 = 605 /* encrypted table #0, raw/blobs/Unknown4/0.txt */;
      char c0 = ' ';
      int j2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++j2, j2 + c0);
         int k2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (k2) {
               case 0:
                  astring[j1++] = s3;
                  if ((j2 += c0) >= k1) {
                     c = astring;
                     d = new String[8];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int j = 0;
                     String s = "<\u008en\u001c\u00a2K\u00a8G\u00dc\u00e8\u0010\u0016#V\u00df\u0094\u001f\u00ebEt\u008d\u001fpH";
                     int k = "<\u008en\u001c\u00a2K\u00a8G\u00dc\u00e8\u0010\u0016#V\u00df\u0094\u001f\u00ebEt\u008d\u001fpH".length();
                     byte b0 = 0;

                     do {
                        k2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(k2, b0).getBytes("ISO-8859-1");
                        k2 = j++;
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
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[k2] = l2;
                     } while (b0 < k);

                     g = along;
                     h = new Integer[3];
                     P = new Unknown4(i2);
                     return;
                  }

                  c0 = s1.charAt(j2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j2 += c0) < k1) {
                     c0 = s1.charAt(j2);
                     continue label45;
                  }

                  s1 = "a\u0088\u0091\u00f1\u0015\u0001\u007f\u00b1`\u00f9\u00df\u00ad\\Z\u00ae\u0082h\u00a8XK\u0095N\u00e1O\u00c6\u00b9Au`\u0086\u009b\u009b <\u00a9\u0095X\u0018\u00f5\u0018f\u0000\u0001\u00cc\u00d7\u00e5h\u00f02g\u00d4*_\u00d7\u00a5\u009eI\\\u00ed\u00e4~\u00f7\u00b5:\u00b0";
                  k1 = "a\u0088\u0091\u00f1\u0015\u0001\u007f\u00b1`\u00f9\u00df\u00ad\\Z\u00ae\u0082h\u00a8XK\u0095N\u00e1O\u00c6\u00b9Au`\u0086\u009b\u009b <\u00a9\u0095X\u0018\u00f5\u0018f\u0000\u0001\u00cc\u00d7\u00e5h\u00f02g\u00d4*_\u00d7\u00a5\u009eI\\\u00ed\u00e4~\u00f7\u00b5:\u00b0"
                     .length();
                  c0 = ' ';
                  j2 = -1;
            }

            s2 = s1.substring(++j2, j2 + c0);
            k2 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25963;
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
            throw new RuntimeException("su/catlean/ri", exception);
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
         throw new RuntimeException("su/catlean/ri" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 29045;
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
            throw new RuntimeException("su/catlean/ri", exception);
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
         throw new RuntimeException("su/catlean/ri" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
