package su.catlean.world;

import com.google.common.collect.ImmutableList.Builder;
import com.google.common.collect.ImmutableList;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.border.WorldBorder;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public final class wf {
   @NotNull
   private final Player p;
   @NotNull
   private final ArrayList R;
   private static final long a = xf.a(-3218822977364667378L, -365459331817853719L, MethodHandles.lookup().lookupClass()).a(67257414591388L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public wf(@NotNull Player var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"w">(30501, 763787807339081627L ^ var2));
      super();
      this.p = var1;
      this.R = new ArrayList();
   }

   @NotNull
   public final Player o() {
      return this.p;
   }

   @NotNull
   public final synchronized ArrayList A() {
      return this.R;
   }

   public final void i(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wf.txt]
   }

   public final double O(double var1) {
      return (var1 - 0.08) * 0.98;
   }

   public final boolean z(@NotNull Player var1, long var2, @NotNull AABB var4) {
      var2 = a ^ var2;
      long i = var2 ^ 26863326048883L;
      Intrinsics.checkNotNullParameter(var1, a<"w">(13849, 5361256337135970986L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"w">(17963, 3003047928018754192L ^ var2));
      return lz.M(i).getBlockCollisions((Entity)var1, var4).iterator().hasNext();
   }

   @NotNull
   public final AABB t(long var1, @NotNull Player var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"w">(32192, 6750410804913038329L ^ var1));
      int i = xm.a<"m">(-6669460534481423958L, var1);
      AABB aabb2 = var3.getBoundingBox();
      Intrinsics.checkNotNullExpressionValue(aabb2, a<"w">(17700, 8613563127328791315L ^ var1));
      AABB aabb = aabb2;
      boolean flag = (boolean)i;
      Vec3 vec3 = new Vec3(var3.xo, var3.yo, var3.zo);

      label32: {
         label31: {
            try {
               double d1;
               i = (d1 = vec3.lengthSqr() - 0.0) == 0.0 ? 0 : (d1 < 0.0 ? -1 : 1);
               if (flag) {
                  break label32;
               }

               if (!i) {
                  break label31;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -6739151077404568115L, var1);
            }

            i = 0;
            break label32;
         }

         i = 1;
      }

      try {
         if (i) {
            AABB aabb1 = var3.getBoundingBox();
            Intrinsics.checkNotNullExpressionValue(aabb1, a<"w">(2708, 7392130139123094693L ^ var1));
            return aabb1;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6739151077404568115L, var1);
      }

      double d0 = aabb.getXsize() / 2.0;
      return new AABB(-d0 + vec3.x, vec3.y, -d0 + vec3.z, d0 + vec3.x, aabb.getYsize() + vec3.y, d0 + vec3.z);
   }

   private final List v(Entity var1, List var2, long var3, AABB var5) {
      var3 = a ^ var3;
      long i = var3 ^ 20077990153L;
      Builder builder1 = ImmutableList.builderWithExpectedSize(var2.size() + 1);
      Intrinsics.checkNotNullExpressionValue(builder1, a<"w">(28555, 5630155523506802761L ^ var3));
      Builder builder = builder1;

      try {
         if (!var2.isEmpty()) {
            builder.addAll(var2);
         }
      } catch (NumberFormatException numberformatexception1) {
         throw xm.a<"m">(numberformatexception1, 4867749826149610553L, var3);
      }

      WorldBorder worldborder1 = lz.M(i).getWorldBorder();
      Intrinsics.checkNotNullExpressionValue(worldborder1, a<"w">(820, 642065865449241842L ^ var3));
      WorldBorder worldborder = worldborder1;
      boolean flag = worldborder.isInsideCloseToBorder(var1, var5);

      try {
         if (var3 > 0L && flag) {
            builder.add(worldborder.getCollisionShape());
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 4867749826149610553L, var3);
      }

      ImmutableList immutablelist = builder.addAll(lz.M(i).getBlockCollisions(var1, var5)).build();
      Intrinsics.checkNotNullExpressionValue(immutablelist, a<"w">(29, 4940381752075255773L ^ var3));
      return (List)immutablelist;
   }

   @NotNull
   public final AABB x(@NotNull AABB param1, double param2, double param4, char param6, double param7, long param9) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wf.txt]
   }

   static {
      long i1 = a ^ 50614105083054L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/wf/1.txt>";
      int l1 = 1674 /* encrypted table #0, raw/blobs/wf/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label45:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int j2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (j2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     c = new String[14];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[2];
                     int j = 0;
                     String s = "\u00b8\u0012\u00fdFH\u00a9p\u00cf\u00afZ\u00f3\u00d8\u00a9\t\u0016\u00fd";
                     int k = "\u00b8\u0012\u00fdFH\u00a9p\u00cf\u00afZ\u00f3\u00d8\u00a9\t\u0016\u00fd".length();
                     byte b0 = 0;

                     do {
                        j2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(j2, b0).getBytes("ISO-8859-1");
                        j2 = j++;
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
                        long k2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b1 = -1;
                        along[j2] = k2;
                     } while (b0 < k);

                     e = along;
                     f = new Integer[2];
                     return;
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label45;
                  }

                  s1 = "\u00d5W\u00c0\u009d\u00a1\u008a\u00d7 \u00f5bSH\u00d8\u0015wR\u0010i\u0096\u0085O\u00d1\u00a1\u00aa\u00e4\u00d3\u00c5\u009bR2\u001c|p";
                  l1 = "\u00d5W\u00c0\u009d\u00a1\u008a\u00d7 \u00f5bSH\u00d8\u0015wR\u0010i\u0096\u0085O\u00d1\u00a1\u00aa\u00e4\u00d3\u00c5\u009bR2\u001c|p"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            j2 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 15796;
      if (c[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wf", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         c[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(i, j);
      MethodHandle methodhandle = MethodHandles.constant(String.class, s);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return s;
   }

   private static CallSite a(Lookup var0, String var1, MethodType var2) {
      MutableCallSite mutablecallsite = new MutableCallSite(var2);

      try {
         mutablecallsite.setTarget(
            MethodHandles.explicitCastArguments(
               MethodHandles.insertArguments("a".asCollector(Object[].class, var2.parameterCount()), 0, var0, mutablecallsite, var1), var2
            )
         );
         return mutablecallsite;
      } catch (Exception exception) {
         throw new RuntimeException("su/catlean/wf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 18314;
      if (f[i] == null) {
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
         long j = e[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])g.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wf", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = k;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int k = b(i, j);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/wf" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
