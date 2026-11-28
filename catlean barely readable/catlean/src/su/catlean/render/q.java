package su.catlean.render;

import com.mojang.blaze3d.buffers.Std140Builder;
import java.awt.Color;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.renderer.DynamicUniformStorage.DynamicUniform;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class q implements DynamicUniform {
   private final float P;
   private final float W;
   private final float U;
   private final float X;
   private final float F;
   @NotNull
   private final Color u;
   @NotNull
   private final Color t;
   private final float c;
   private static final long a = xf.a(-3835814818646360880L, -8381444670240947068L, MethodHandles.lookup().lookupClass()).a(45942338592190L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public q(float var1, float var2, float var3, float var4, long var5, float var7, @NotNull Color var8, @NotNull Color var9, float var10) {
      var5 = a ^ var5;
      Intrinsics.checkNotNullParameter(var8, a<"s">(20330, 6424367234906211647L ^ var5));
      Intrinsics.checkNotNullParameter(var9, a<"s">(21635, 6733603159352368849L ^ var5));
      super();
      this.P = var1;
      this.W = var2;
      this.U = var3;
      this.X = var4;
      this.F = var7;
      this.u = var8;
      this.t = var9;
      this.c = var10;
   }

   public final float A() {
      return this.P;
   }

   public final float n() {
      return this.W;
   }

   public final float W() {
      return this.U;
   }

   public final float V() {
      return this.X;
   }

   public final float O() {
      return this.F;
   }

   @NotNull
   public final Color G() {
      return this.u;
   }

   @NotNull
   public final Color Q() {
      return this.t;
   }

   public final float t() {
      return this.c;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 97474565493976L;
      long j = i ^ 68044713010173L;
      long k = i ^ 116445618028711L;
      long l1 = i ^ 19421954182917L;
      int l = (int)((i ^ 19421954182917L) >>> 48);
      int i1 = (int)((i ^ 19421954182917L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = i ^ 105536176971399L;
      Intrinsics.checkNotNullParameter(var1, a<"s">(1030, 4883440280917241510L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec4(this.W, this.P, this.X, this.U)
         .putFloat(this.F)
         .putVec4(sf.q.o(k1, this.u), sf.q.z(this.u, k), sf.q.Y((short)l, (short)i1, j1, this.u), sf.q.g(j, this.u))
         .putVec4(sf.q.o(k1, this.t), sf.q.z(this.t, k), sf.q.Y((short)l, (short)i1, j1, this.t), sf.q.g(j, this.t))
         .putFloat(this.c);
   }

   public final float w() {
      return this.P;
   }

   public final float b() {
      return this.W;
   }

   public final float K() {
      return this.U;
   }

   public final float C() {
      return this.X;
   }

   public final float Z() {
      return this.F;
   }

   @NotNull
   public final Color q() {
      return this.u;
   }

   @NotNull
   public final Color T() {
      return this.t;
   }

   public final float x() {
      return this.c;
   }

   @NotNull
   public final q S(float var1, float var2, float var3, float var4, float var5, int var6, @NotNull Color var7, @NotNull Color var8, int var9, float var10) {
      long i = ((long)var6 << 32 | (long)var9 << 32 >>> 32) ^ a;
      long j = i ^ 73062962555885L;
      Intrinsics.checkNotNullParameter(var7, a<"s">(25052, 8596987592566481715L ^ i));
      Intrinsics.checkNotNullParameter(var8, a<"s">(7339, 3015122378743602764L ^ i));
      return new q(var1, var2, var3, var4, j, var5, var7, var8, var10);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/q.txt]
   public static q M(
      long var0, q var2, float var3, float var4, float var5, float var6, float var7, Color var8, Color var9, float var10, int var11, Object var12
   ) {
      var0 = a ^ var0;
      int i = (int)((var0 ^ 24090247103088L) >>> 32);
      int j = (int)((var0 ^ 24090247103088L) << 32 >>> 32);
      int[] aint = xm.a<"m">(-52253674153947701L, var0);

      int k;
      label161: {
         label160: {
            try {
               k = var11 & 1;
               if (aint == null) {
                  break label161;
               }

               if (k == 0) {
                  break label160;
               }
            } catch (NumberFormatException numberformatexception11) {
               throw xm.a<"m">(numberformatexception11, -3380562509717730L, var0);
            }

            var3 = var2.P;
         }

         k = var11 & 2;
      }

      int[] aint1;
      label152: {
         label151: {
            label150: {
               try {
                  aint1 = aint;
                  if (var0 <= 0L) {
                     break label152;
                  }

                  if (aint == null) {
                     break label151;
                  }

                  if (k == 0) {
                     break label150;
                  }
               } catch (NumberFormatException numberformatexception10) {
                  throw xm.a<"m">(numberformatexception10, -3380562509717730L, var0);
               }

               var4 = var2.W;
            }

            k = var11 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, -3380562509717730L, var0);
         }
      }

      label139: {
         label138: {
            label137: {
               try {
                  if (var0 < 0L) {
                     break label139;
                  }

                  if (aint1 == null) {
                     break label138;
                  }

                  if (k == 0) {
                     break label137;
                  }
               } catch (NumberFormatException numberformatexception9) {
                  throw xm.a<"m">(numberformatexception9, -3380562509717730L, var0);
               }

               var5 = var2.U;
            }

            k = var11 & b<"u">(12353, 317038871907996559L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, -3380562509717730L, var0);
         }
      }

      label126: {
         label125: {
            label124: {
               try {
                  if (var0 <= 0L) {
                     break label126;
                  }

                  if (aint1 == null) {
                     break label125;
                  }

                  if (k == 0) {
                     break label124;
                  }
               } catch (NumberFormatException numberformatexception8) {
                  throw xm.a<"m">(numberformatexception8, -3380562509717730L, var0);
               }

               var6 = var2.X;
            }

            k = var11 & b<"u">(28231, 1173151257735482767L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -3380562509717730L, var0);
         }
      }

      label113: {
         label112: {
            label111: {
               try {
                  if (var0 <= 0L) {
                     break label113;
                  }

                  if (aint1 == null) {
                     break label112;
                  }

                  if (k == 0) {
                     break label111;
                  }
               } catch (NumberFormatException numberformatexception7) {
                  throw xm.a<"m">(numberformatexception7, -3380562509717730L, var0);
               }

               var7 = var2.F;
            }

            k = var11 & b<"u">(25296, 1384945650411389210L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -3380562509717730L, var0);
         }
      }

      label100: {
         label99: {
            label98: {
               try {
                  if (var0 < 0L) {
                     break label100;
                  }

                  if (aint1 == null) {
                     break label99;
                  }

                  if (k == 0) {
                     break label98;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -3380562509717730L, var0);
               }

               var8 = var2.u;
            }

            k = var11 & b<"u">(25985, 3712130801677846094L ^ var0);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3380562509717730L, var0);
         }
      }

      label87: {
         label86: {
            try {
               if (aint1 == null) {
                  break label87;
               }

               if (k == 0) {
                  break label86;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, -3380562509717730L, var0);
            }

            var9 = var2.t;
         }

         k = var11 & b<"u">(10175, 7768858286244332659L ^ var0);
      }

      if (k != 0) {
         var10 = var2.c;
      }

      return var2.S(var3, var4, var5, var6, var7, i, var8, var9, j, var10);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 97619166651523L;
      float fx = this.c;
      Color color = this.t;
      Color color1 = this.u;
      float f1 = this.F;
      float f2 = this.X;
      float f3 = this.U;
      float f4 = this.W;
      float f5 = this.P;
      return a<"s">(6785, 6358762154252124286L ^ i)
         + f5
         + a<"s">(27679, 3597204817796052713L ^ i)
         + f4
         + a<"s">(12483, 19446259490384435L ^ i)
         + f3
         + a<"s">(912, 5063996864885741925L ^ i)
         + f2
         + a<"s">(12457, 8771230450044463697L ^ i)
         + f1
         + a<"s">(15085, 817082645885280282L ^ i)
         + color1
         + a<"s">(2329, 5770807018663760864L ^ i)
         + color
         + a<"s">(28978, 7078420624137399244L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 54718830769246L;
      int j = Float.hashCode(this.P);
      j = j * b<"u">(1997, 6193728245928660463L ^ i) + Float.hashCode(this.W);
      j = j * b<"u">(25439, 4835078554095479161L ^ i) + Float.hashCode(this.U);
      j = j * b<"u">(25439, 4835078554095479161L ^ i) + Float.hashCode(this.X);
      j = j * b<"u">(25439, 4835078554095479161L ^ i) + Float.hashCode(this.F);
      j = j * b<"u">(25439, 4835078554095479161L ^ i) + this.u.hashCode();
      j = j * b<"u">(25439, 4835078554095479161L ^ i) + this.t.hashCode();
      return j * b<"u">(25439, 4835078554095479161L ^ i) + Float.hashCode(this.c);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/q.txt]
   }

   static {
      long i1 = a ^ 119658479824127L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[13];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/q/1.txt>";
      int l1 = 1163 /* encrypted table #0, raw/blobs/q/0.txt */;
      char c0 = ' ';
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int l2 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (l2) {
               case 0:
                  astring[k1++] = s3;
                  if ((i2 += c0) >= l1) {
                     b = astring;
                     d = new String[13];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[7];
                     int j = 0;
                     String s = "@\u00ea\u008e\u00a7c\u00a7\u00b3w\r\u00f6\b\u00df\u00b0\u0012M\u008a[\u0011\u00a6\u0007\u0081\n\tyYj\u000e@+\u00da\u00dc\u009a\u00aa\u00e1)Y\u00f7B63";
                     int k = "@\u00ea\u008e\u00a7c\u00a7\u00b3w\r\u00f6\b\u00df\u00b0\u0012M\u008a[\u0011\u00a6\u0007\u0081\n\tyYj\u000e@+\u00da\u00dc\u009a\u00aa\u00e1)Y\u00f7B63"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = j++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = j2;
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
                           switch (b2) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= k) {
                                    f = along;
                                    g = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00fac\u001d\u00bf\u00c5\u00e6\u00cb\u0015\u001c\u001c\u0085\t6\u008f\u0017B";
                                 k = "\u00fac\u001d\u00bf\u00c5\u00e6\u00cb\u0015\u001c\u001c\u0085\t6\u008f\u0017B".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = j++;
                           j2 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[k1++] = s3;
                  if ((i2 += c0) < l1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "U-BG|!\u00ac\t\u0084\u00abT\u001b()*\u00c6\u00b4\u00ae\u00f7z,\u008d\u00d3+ +\u00d7\u009ae\u00db\u00f6\u00e6T]U4h\u0002i\u00069\tU\u00a5\u000eW-\u00e3a\u00b7a\u00d6F\u00b4\u0089-\u0085";
                  l1 = "U-BG|!\u00ac\t\u0084\u00abT\u001b()*\u00c6\u00b4\u00ae\u00f7z,\u008d\u00d3+ +\u00d7\u009ae\u00db\u00f6\u00e6T]U4h\u0002i\u00069\tU\u00a5\u000eW-\u00e3a\u00b7a\u00d6F\u00b4\u0089-\u0085"
                     .length();
                  c0 = 24;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 7462;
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
            throw new RuntimeException("su/catlean/q", exception);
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
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/q" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 23844;
      if (g[i] == null) {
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
         long j = f[i];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])h.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               h.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/q", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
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
         throw new RuntimeException("su/catlean/q" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
