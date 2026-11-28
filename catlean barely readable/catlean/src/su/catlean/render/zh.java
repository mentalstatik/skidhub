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
import net.minecraft.world.phys.Vec2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class zh implements DynamicUniform {
   private final float v;
   @NotNull
   private final Color g;
   @NotNull
   private final Color Q;
   private final int U;
   private final int H;
   private final float a;
   private final float z;
   private final int u;
   private final float Z;
   @NotNull
   private final Vec2 I;
   private final float c;
   private final float P;
   private static final long b = xf.a(8946130791393193105L, 1117530708376900797L, MethodHandles.lookup().lookupClass()).a(188875417848211L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map j;

   public zh(
      float var1,
      @NotNull Color var2,
      @NotNull Color var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      long var9,
      float var11,
      @NotNull Vec2 var12,
      float var13,
      float var14
   ) {
      var9 = b ^ var9;
      Intrinsics.checkNotNullParameter(var2, a<"j">(5597, 5089100136475293043L ^ var9));
      Intrinsics.checkNotNullParameter(var3, a<"j">(23435, 4501865294841789230L ^ var9));
      Intrinsics.checkNotNullParameter(var12, a<"j">(26192, 8725333786620692208L ^ var9));
      super();
      this.v = var1;
      this.g = var2;
      this.Q = var3;
      this.U = var4;
      this.H = var5;
      this.a = var6;
      this.z = var7;
      this.u = var8;
      this.Z = var11;
      this.I = var12;
      this.c = var13;
      this.P = var14;
   }

   public final float R() {
      return this.v;
   }

   @NotNull
   public final Color y() {
      return this.g;
   }

   @NotNull
   public final Color i() {
      return this.Q;
   }

   public final int j() {
      return this.U;
   }

   public final int G() {
      return this.H;
   }

   public final float w() {
      return this.a;
   }

   public final float k() {
      return this.z;
   }

   public final int l() {
      return this.u;
   }

   public final float g() {
      return this.Z;
   }

   @NotNull
   public final Vec2 B() {
      return this.I;
   }

   public final float Y() {
      return this.c;
   }

   public final float x() {
      return this.P;
   }

   public void write(@NotNull ByteBuffer var1) {
      long ix = b ^ 131388610534016L;
      long jx = ix ^ 125490166011534L;
      long k = ix ^ 41966318712276L;
      long l1 = ix ^ 103805443652214L;
      int l = (int)((ix ^ 103805443652214L) >>> 48);
      int i1 = (int)((ix ^ 103805443652214L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = ix ^ 17863278652404L;
      Intrinsics.checkNotNullParameter(var1, a<"j">(14510, 6137061754737774535L ^ ix));
      Std140Builder.intoBuffer(var1)
         .putFloat(this.v)
         .putVec4(sf.q.o(k1, this.g), sf.q.z(this.g, k), sf.q.Y((short)l, (short)i1, j1, this.g), sf.q.g(jx, this.g))
         .putVec4(sf.q.o(k1, this.Q), sf.q.z(this.Q, k), sf.q.Y((short)l, (short)i1, j1, this.Q), sf.q.g(jx, this.Q))
         .putInt(this.U)
         .putInt(this.H)
         .putFloat(this.a)
         .putFloat(this.z)
         .putInt(this.u)
         .putFloat(this.Z)
         .putVec2(this.I.x, this.I.y)
         .putFloat(this.c)
         .putFloat(this.P);
   }

   public final float Z() {
      return this.v;
   }

   @NotNull
   public final Color M() {
      return this.g;
   }

   @NotNull
   public final Color o() {
      return this.Q;
   }

   public final int v() {
      return this.U;
   }

   public final int S() {
      return this.H;
   }

   public final float b() {
      return this.a;
   }

   public final float C() {
      return this.z;
   }

   public final int p() {
      return this.u;
   }

   public final float L() {
      return this.Z;
   }

   @NotNull
   public final Vec2 V() {
      return this.I;
   }

   public final float r() {
      return this.c;
   }

   public final float q() {
      return this.P;
   }

   @NotNull
   public final zh s(
      float var1,
      @NotNull Color var2,
      @NotNull Color var3,
      int var4,
      int var5,
      float var6,
      long var7,
      float var9,
      int var10,
      float var11,
      @NotNull Vec2 var12,
      float var13,
      float var14
   ) {
      var7 = b ^ var7;
      long ix = var7 ^ 66678050777219L;
      Intrinsics.checkNotNullParameter(var2, a<"j">(7547, 8398985178218433837L ^ var7));
      Intrinsics.checkNotNullParameter(var3, a<"j">(1489, 5182216723554801035L ^ var7));
      Intrinsics.checkNotNullParameter(var12, a<"j">(8793, 6883409874948796951L ^ var7));
      return new zh(var1, var2, var3, var4, var5, var6, var9, var10, ix, var11, var12, var13, var14);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/zh.txt]
   public static zh I(
      zh var0,
      float var1,
      Color var2,
      Color var3,
      int var4,
      int var5,
      float var6,
      float var7,
      int var8,
      byte var9,
      float var10,
      int var11,
      Vec2 var12,
      float var13,
      float var14,
      int var15,
      Object var16,
      int var17
   ) {
      long ix = ((long)var9 << 56 | (long)var11 << 32 >>> 8 | (long)var17 << 40 >>> 40) ^ b;
      long jx = ix ^ 83225720106846L;
      int[] aint = xm.a<"m">(1393390874786898395L, ix);

      int k;
      label257: {
         label256: {
            try {
               k = var15 & 1;
               if (aint == null) {
                  break label257;
               }

               if (k == 0) {
                  break label256;
               }
            } catch (NumberFormatException numberformatexception19) {
               throw xm.a<"m">(numberformatexception19, 1378269308051573619L, ix);
            }

            var1 = var0.v;
         }

         k = var15 & 2;
      }

      int[] aint1;
      label248: {
         label247: {
            label246: {
               try {
                  aint1 = aint;
                  if (var17 <= 0) {
                     break label248;
                  }

                  if (aint == null) {
                     break label247;
                  }

                  if (k == 0) {
                     break label246;
                  }
               } catch (NumberFormatException numberformatexception18) {
                  throw xm.a<"m">(numberformatexception18, 1378269308051573619L, ix);
               }

               var2 = var0.g;
            }

            k = var15 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception8) {
            throw xm.a<"m">(numberformatexception8, 1378269308051573619L, ix);
         }
      }

      label235: {
         label234: {
            label233: {
               try {
                  if (var17 <= 0) {
                     break label235;
                  }

                  if (aint1 == null) {
                     break label234;
                  }

                  if (k == 0) {
                     break label233;
                  }
               } catch (NumberFormatException numberformatexception17) {
                  throw xm.a<"m">(numberformatexception17, 1378269308051573619L, ix);
               }

               var3 = var0.Q;
            }

            k = var15 & b<"f">(3921, 5915072344655894519L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception7) {
            throw xm.a<"m">(numberformatexception7, 1378269308051573619L, ix);
         }
      }

      label222: {
         label221: {
            label220: {
               try {
                  if (var17 < 0) {
                     break label222;
                  }

                  if (aint1 == null) {
                     break label221;
                  }

                  if (k == 0) {
                     break label220;
                  }
               } catch (NumberFormatException numberformatexception16) {
                  throw xm.a<"m">(numberformatexception16, 1378269308051573619L, ix);
               }

               var4 = var0.U;
            }

            k = var15 & b<"f">(578, 2021868983805582048L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception6) {
            throw xm.a<"m">(numberformatexception6, 1378269308051573619L, ix);
         }
      }

      label209: {
         label208: {
            label207: {
               try {
                  if (var11 <= 0) {
                     break label209;
                  }

                  if (aint1 == null) {
                     break label208;
                  }

                  if (k == 0) {
                     break label207;
                  }
               } catch (NumberFormatException numberformatexception15) {
                  throw xm.a<"m">(numberformatexception15, 1378269308051573619L, ix);
               }

               var5 = var0.H;
            }

            k = var15 & b<"f">(22004, 8877382147573206359L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception5) {
            throw xm.a<"m">(numberformatexception5, 1378269308051573619L, ix);
         }
      }

      label196: {
         label195: {
            label194: {
               try {
                  if (var17 < 0) {
                     break label196;
                  }

                  if (aint1 == null) {
                     break label195;
                  }

                  if (k == 0) {
                     break label194;
                  }
               } catch (NumberFormatException numberformatexception14) {
                  throw xm.a<"m">(numberformatexception14, 1378269308051573619L, ix);
               }

               var6 = var0.a;
            }

            k = var15 & b<"f">(17150, 6085458625758583387L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, 1378269308051573619L, ix);
         }
      }

      label183: {
         label182: {
            label181: {
               try {
                  if (var9 < 0) {
                     break label183;
                  }

                  if (aint1 == null) {
                     break label182;
                  }

                  if (k == 0) {
                     break label181;
                  }
               } catch (NumberFormatException numberformatexception13) {
                  throw xm.a<"m">(numberformatexception13, 1378269308051573619L, ix);
               }

               var7 = var0.z;
            }

            k = var15 & b<"f">(11454, 7040428974705194014L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, 1378269308051573619L, ix);
         }
      }

      label170: {
         label169: {
            label168: {
               try {
                  if (var17 < 0) {
                     break label170;
                  }

                  if (aint1 == null) {
                     break label169;
                  }

                  if (k == 0) {
                     break label168;
                  }
               } catch (NumberFormatException numberformatexception12) {
                  throw xm.a<"m">(numberformatexception12, 1378269308051573619L, ix);
               }

               var8 = var0.u;
            }

            k = var15 & b<"f">(3919, 1324319710702344163L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 1378269308051573619L, ix);
         }
      }

      label157: {
         label156: {
            label155: {
               try {
                  if (var11 < 0) {
                     break label157;
                  }

                  if (aint1 == null) {
                     break label156;
                  }

                  if (k == 0) {
                     break label155;
                  }
               } catch (NumberFormatException numberformatexception11) {
                  throw xm.a<"m">(numberformatexception11, 1378269308051573619L, ix);
               }

               var10 = var0.Z;
            }

            k = var15 & b<"f">(23236, 6658209033631318624L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 1378269308051573619L, ix);
         }
      }

      label144: {
         label143: {
            label142: {
               try {
                  if (var17 <= 0) {
                     break label144;
                  }

                  if (aint1 == null) {
                     break label143;
                  }

                  if (k == 0) {
                     break label142;
                  }
               } catch (NumberFormatException numberformatexception10) {
                  throw xm.a<"m">(numberformatexception10, 1378269308051573619L, ix);
               }

               var12 = var0.I;
            }

            k = var15 & b<"f">(24921, 3481297690796390900L ^ ix);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 1378269308051573619L, ix);
         }
      }

      label131: {
         label130: {
            try {
               if (aint1 == null) {
                  break label131;
               }

               if (k == 0) {
                  break label130;
               }
            } catch (NumberFormatException numberformatexception9) {
               throw xm.a<"m">(numberformatexception9, 1378269308051573619L, ix);
            }

            var13 = var0.c;
         }

         k = var15 & b<"f">(14433, 3650701826641862863L ^ ix);
      }

      if (k != 0) {
         var14 = var0.P;
      }

      return var0.s(var1, var2, var3, var4, var5, var6, jx, var7, var8, var10, var12, var13, var14);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = b ^ 66206158780947L;
      float fx = this.P;
      float f1 = this.c;
      Vec2 vec2 = this.I;
      float f2 = this.Z;
      int jx = this.u;
      float f3 = this.z;
      float f4 = this.a;
      int k = this.H;
      int l = this.U;
      Color color = this.Q;
      Color color1 = this.g;
      float f5 = this.v;
      return a<"j">(24904, 2530482717846222502L ^ ix)
         + f5
         + a<"j">(30080, 5016448717735076448L ^ ix)
         + color1
         + a<"j">(3560, 8167458235101731329L ^ ix)
         + color
         + a<"j">(26149, 922020507060711886L ^ ix)
         + l
         + a<"j">(2286, 1351375275170029323L ^ ix)
         + k
         + a<"j">(7208, 6069440574943251407L ^ ix)
         + f4
         + a<"j">(20684, 3728973078249965364L ^ ix)
         + f3
         + a<"j">(25127, 5282487294802113999L ^ ix)
         + jx
         + a<"j">(3552, 3247005822838790658L ^ ix)
         + f2
         + a<"j">(22115, 2640695178158604677L ^ ix)
         + vec2
         + a<"j">(23316, 3702132822159396089L ^ ix)
         + f1
         + a<"j">(8982, 7154170531383571706L ^ ix)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = b ^ 80545014364242L;
      xm.a<"m">(-6805447450032794877L, ix);
      int jx = Float.hashCode(this.v);
      jx = jx * b<"f">(26907, 2030609857529693028L ^ ix) + this.g.hashCode();
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + this.Q.hashCode();
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Integer.hashCode(this.U);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Integer.hashCode(this.H);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Float.hashCode(this.a);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Float.hashCode(this.z);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Integer.hashCode(this.u);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Float.hashCode(this.Z);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + this.I.hashCode();
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Float.hashCode(this.c);
      jx = jx * b<"f">(20710, 1313117817498401439L ^ ix) + Float.hashCode(this.P);

      try {
         if (xm.a<"m">(-6840824106382401958L, ix) != 0) {
            xm.a<"m">(new int[2], -6814967727268233467L, ix);
         }

         return jx;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6775392247648585301L, ix);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/zh.txt]
   }

   static {
      long i1 = b ^ 66265164137279L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[19];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/zh/1.txt>";
      int l1 = 1902 /* encrypted table #0, raw/blobs/zh/0.txt */;
      char c0 = 16;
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
                     d = astring;
                     e = new String[19];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(i1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int jx = 0;
                     String s = "\u00bf5\u00c1\u00ca\u00fd3\u0084P\u0006eU\u00d0\u00f4\u00ebW\u00b5\u00ca~5\u00c3=_\u0080\u0007\u00ef\u0004\u00b5vEyW\u0080'\u00e7\u00eb\u0096pc\u00a5\u0085\u0099\u0083\u00b8\u00aai$\u00dc\u00a6r23(\u00f9\u00b9\b&\u00b5\u00a1\u000b\u00c0@\u0094\u00a9\u00f5w\t\u00afP\u00c7\u00abNU";
                     int k = "\u00bf5\u00c1\u00ca\u00fd3\u0084P\u0006eU\u00d0\u00f4\u00ebW\u00b5\u00ca~5\u00c3=_\u0080\u0007\u00ef\u0004\u00b5vEyW\u0080'\u00e7\u00eb\u0096pc\u00a5\u0085\u0099\u0083\u00b8\u00aai$\u00dc\u00a6r23(\u00f9\u00b9\b&\u00b5\u00a1\u000b\u00c0@\u0094\u00a9\u00f5w\t\u00afP\u00c7\u00abNU"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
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
                                    h = along;
                                    i = new Integer[11];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "J\u0098\u00fa\u00c5\u00eb\u00ac\u001ae_\u0081\u008dl\u00ae\u0018\u0019\u00a5";
                                 k = "J\u0098\u00fa\u00c5\u00eb\u00ac\u001ae_\u0081\u008dl\u00ae\u0018\u0019\u00a5".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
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

                  s1 = "\u00ef\u00ae\u009e\u00d6\u0088Z\u008b%\u0016e~\b\u00b4Ub\u0088\u0098\u00cb\u00cd\u00e1O\u00a5;}\u00aa711\u00d6\u009a\u00ac\u000f(\u0082Z\u0088\u008b\u001e\u00e6\u00ed\u00f7\u00e3\u008f\u000b\u00cen\u0090\u00ed:\u00a4\u00c1\u00dcd)\u0096\u00c3m\u0096\u008c\u0082v\u0014\u00c2\u00bf\u0094\u0099K\u0004\u00d5\u0097\u00d4\u00b0h";
                  l1 = "\u00ef\u00ae\u009e\u00d6\u0088Z\u008b%\u0016e~\b\u00b4Ub\u0088\u0098\u00cb\u00cd\u00e1O\u00a5;}\u00aa711\u00d6\u009a\u00ac\u000f(\u0082Z\u0088\u008b\u001e\u00e6\u00ed\u00f7\u00e3\u008f\u000b\u00cen\u0090\u00ed:\u00a4\u00c1\u00dcd)\u0096\u00c3m\u0096\u008c\u0082v\u0014\u00c2\u00bf\u0094\u0099K\u0004\u00d5\u0097\u00d4\u00b0h"
                     .length();
                  c0 = ' ';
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
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 13707;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(ix, jx);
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
         throw new RuntimeException("su/catlean/zh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 2652;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zh", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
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
         throw new RuntimeException("su/catlean/zh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
