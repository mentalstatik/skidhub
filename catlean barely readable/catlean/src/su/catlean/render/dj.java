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

public final class dj implements DynamicUniform {
   private final float y;
   private final float Z;
   @NotNull
   private final Color z;
   @NotNull
   private final Color l;
   @NotNull
   private final Color w;
   @NotNull
   private final Color M;
   private final float H;
   private final float A;
   private static final long a = xf.a(1254898530971996498L, 4177811214698502438L, MethodHandles.lookup().lookupClass()).a(123951848923646L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   public dj(float var1, float var2, @NotNull Color var3, long var4, @NotNull Color var6, @NotNull Color var7, @NotNull Color var8, float var9, float var10) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var3, a<"x">(24012, 6574154175498963465L ^ var4));
      Intrinsics.checkNotNullParameter(var6, a<"x">(11638, 2645129759142197945L ^ var4));
      Intrinsics.checkNotNullParameter(var7, a<"x">(13522, 683709291161101083L ^ var4));
      Intrinsics.checkNotNullParameter(var8, a<"x">(6611, 4440031717199351321L ^ var4));
      super();
      this.y = var1;
      this.Z = var2;
      this.z = var3;
      this.l = var6;
      this.w = var7;
      this.M = var8;
      this.H = var9;
      this.A = var10;
   }

   public final float o() {
      return this.y;
   }

   public final float j() {
      return this.Z;
   }

   @NotNull
   public final Color m() {
      return this.z;
   }

   @NotNull
   public final Color V() {
      return this.l;
   }

   @NotNull
   public final Color I() {
      return this.w;
   }

   @NotNull
   public final Color q() {
      return this.M;
   }

   public final float n() {
      return this.H;
   }

   public final float Q() {
      return this.A;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 96178289659608L;
      long j = i ^ 11803871390315L;
      long k = i ^ 104138777020721L;
      long i2 = i ^ 42832363718291L;
      int lx = (int)((i ^ 42832363718291L) >>> 48);
      int i1 = (int)((i ^ 42832363718291L) << 16 >>> 48);
      int j1 = (int)(i2 << 32 >>> 32);
      long k1 = i ^ 115047798658833L;
      int[] aint1 = xm.a<"m">(-19853630442877644L, i);
      Intrinsics.checkNotNullParameter(var1, a<"x">(26248, 477646557275661606L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.y, this.Z)
         .putVec4(sf.q.o(k1, this.z), sf.q.z(this.z, k), sf.q.Y((short)lx, (short)i1, j1, this.z), sf.q.g(j, this.z))
         .putVec4(sf.q.o(k1, this.l), sf.q.z(this.l, k), sf.q.Y((short)lx, (short)i1, j1, this.l), sf.q.g(j, this.l))
         .putVec4(sf.q.o(k1, this.w), sf.q.z(this.w, k), sf.q.Y((short)lx, (short)i1, j1, this.w), sf.q.g(j, this.w))
         .putVec4(sf.q.o(k1, this.M), sf.q.z(this.M, k), sf.q.Y((short)lx, (short)i1, j1, this.M), sf.q.g(j, this.M))
         .putFloat(this.H)
         .putFloat(this.A);
      int[] aint = aint1;
      if (aint == null) {
         int l1 = xm.a<"m">(-60864447104450451L, i);
         xm.a<"m">(++l1, -60727389826550212L, i);
      }
   }

   public final float z() {
      return this.y;
   }

   public final float S() {
      return this.Z;
   }

   @NotNull
   public final Color c() {
      return this.z;
   }

   @NotNull
   public final Color v() {
      return this.l;
   }

   @NotNull
   public final Color Y() {
      return this.w;
   }

   @NotNull
   public final Color M() {
      return this.M;
   }

   public final float d() {
      return this.H;
   }

   public final float N() {
      return this.A;
   }

   @NotNull
   public final dj i(
      float var1, float var2, @NotNull Color var3, @NotNull Color var4, @NotNull Color var5, @NotNull Color var6, long var7, float var9, float var10
   ) {
      var7 = a ^ var7;
      long i = var7 ^ 130252074283669L;
      Intrinsics.checkNotNullParameter(var3, a<"x">(23034, 2057429969905781863L ^ var7));
      Intrinsics.checkNotNullParameter(var4, a<"x">(5713, 8732229432908891081L ^ var7));
      Intrinsics.checkNotNullParameter(var5, a<"x">(26867, 2636171213394885986L ^ var7));
      Intrinsics.checkNotNullParameter(var6, a<"x">(2104, 7291477103291981217L ^ var7));
      return new dj(var1, var2, var3, i, var4, var5, var6, var9, var10);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/dj.txt]
   public static dj P(
      dj var0, float var1, float var2, Color var3, Color var4, Color var5, Color var6, long var7, float var9, float var10, int var11, Object var12
   ) {
      var7 = a ^ var7;
      long i = var7 ^ 47437591027264L;
      int[] aint = xm.a<"m">(5117808397955626379L, var7);

      int j;
      label161: {
         label160: {
            try {
               j = var11 & 1;
               if (aint == null) {
                  break label161;
               }

               if (j == 0) {
                  break label160;
               }
            } catch (NumberFormatException numberformatexception11) {
               throw xm.a<"m">(numberformatexception11, 5153080005716816296L, var7);
            }

            var1 = var0.y;
         }

         j = var11 & 2;
      }

      int[] aint1;
      label152: {
         label151: {
            label150: {
               try {
                  aint1 = aint;
                  if (var7 <= 0L) {
                     break label152;
                  }

                  if (aint == null) {
                     break label151;
                  }

                  if (j == 0) {
                     break label150;
                  }
               } catch (NumberFormatException numberformatexception10) {
                  throw xm.a<"m">(numberformatexception10, 5153080005716816296L, var7);
               }

               var2 = var0.Z;
            }

            j = var11 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, 5153080005716816296L, var7);
         }
      }

      label139: {
         label138: {
            label137: {
               try {
                  if (var7 <= 0L) {
                     break label139;
                  }

                  if (aint1 == null) {
                     break label138;
                  }

                  if (j == 0) {
                     break label137;
                  }
               } catch (NumberFormatException numberformatexception9) {
                  throw xm.a<"m">(numberformatexception9, 5153080005716816296L, var7);
               }

               var3 = var0.z;
            }

            j = var11 & b<"g">(4295, 5595428796596959379L ^ var7);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, 5153080005716816296L, var7);
         }
      }

      label126: {
         label125: {
            label124: {
               try {
                  if (var7 < 0L) {
                     break label126;
                  }

                  if (aint1 == null) {
                     break label125;
                  }

                  if (j == 0) {
                     break label124;
                  }
               } catch (NumberFormatException numberformatexception8) {
                  throw xm.a<"m">(numberformatexception8, 5153080005716816296L, var7);
               }

               var4 = var0.l;
            }

            j = var11 & b<"g">(23242, 3920715450960999065L ^ var7);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 5153080005716816296L, var7);
         }
      }

      label113: {
         label112: {
            label111: {
               try {
                  if (var7 < 0L) {
                     break label113;
                  }

                  if (aint1 == null) {
                     break label112;
                  }

                  if (j == 0) {
                     break label111;
                  }
               } catch (NumberFormatException numberformatexception7) {
                  throw xm.a<"m">(numberformatexception7, 5153080005716816296L, var7);
               }

               var5 = var0.w;
            }

            j = var11 & b<"g">(1796, 9071397427240841041L ^ var7);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 5153080005716816296L, var7);
         }
      }

      label100: {
         label99: {
            label98: {
               try {
                  if (var7 < 0L) {
                     break label100;
                  }

                  if (aint1 == null) {
                     break label99;
                  }

                  if (j == 0) {
                     break label98;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, 5153080005716816296L, var7);
               }

               var6 = var0.M;
            }

            j = var11 & b<"g">(2932, 7433673680792953636L ^ var7);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 5153080005716816296L, var7);
         }
      }

      label87: {
         label86: {
            try {
               if (aint1 == null) {
                  break label87;
               }

               if (j == 0) {
                  break label86;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, 5153080005716816296L, var7);
            }

            var9 = var0.H;
         }

         j = var11 & b<"g">(14720, 5769912163094434258L ^ var7);
      }

      if (j != 0) {
         var10 = var0.A;
      }

      return var0.i(var1, var2, var3, var4, var5, var6, i, var9, var10);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 109000397164115L;
      float fx = this.A;
      float f1 = this.H;
      Color color = this.M;
      Color color1 = this.w;
      Color color2 = this.l;
      Color color3 = this.z;
      float f2 = this.Z;
      float f3 = this.y;
      return a<"x">(32765, 8818754927575006413L ^ i)
         + f3
         + a<"x">(31154, 3342227255789943445L ^ i)
         + f2
         + a<"x">(29951, 2820422550359242710L ^ i)
         + color3
         + a<"x">(10853, 5017556183304644932L ^ i)
         + color2
         + a<"x">(26737, 7911096507687299921L ^ i)
         + color1
         + a<"x">(18326, 6241003355700544698L ^ i)
         + color
         + a<"x">(13216, 6144282617406271631L ^ i)
         + f1
         + a<"x">(15414, 1730099474893684507L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 58416777726176L;
      int j = Float.hashCode(this.y);
      j = j * b<"g">(14159, 1246737676492464537L ^ i) + Float.hashCode(this.Z);
      j = j * b<"g">(28330, 8497107397915424891L ^ i) + this.z.hashCode();
      j = j * b<"g">(28330, 8497107397915424891L ^ i) + this.l.hashCode();
      j = j * b<"g">(28330, 8497107397915424891L ^ i) + this.w.hashCode();
      j = j * b<"g">(28330, 8497107397915424891L ^ i) + this.M.hashCode();
      j = j * b<"g">(28330, 8497107397915424891L ^ i) + Float.hashCode(this.H);
      return j * b<"g">(28330, 8497107397915424891L ^ i) + Float.hashCode(this.A);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/dj.txt]
   }

   static {
      long i1 = a ^ 78846237563139L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[17];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/dj/1.txt>";
      int l1 = 1394 /* encrypted table #0, raw/blobs/dj/0.txt */;
      char c0 = 24;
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
                     c = new String[17];
                     g = new HashMap(13);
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
                     String s = "[\u00b9\u00f4F%\n\u00bfI\u0090n:@\u00c0i1f}7W\u00d9\u00c0\u00c9/\u00ca\u00e5\u00fe\u0097LV=\u000f\u00e9\u00a6{\u00ebeb\u001e\u00d24";
                     int k = "[\u00b9\u00f4F%\n\u00bfI\u0090n:@\u00c0i1f}7W\u00d9\u00c0\u00c9/\u00ca\u00e5\u00fe\u0097LV=\u000f\u00e9\u00a6{\u00ebeb\u001e\u00d24"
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
                           long lx = j2;
                           byte[] abyte1 = cipher.doFinal(
                              new byte[]{
                                 (byte)(lx >>> 56),
                                 (byte)(lx >>> 48),
                                 (byte)(lx >>> 40),
                                 (byte)(lx >>> 32),
                                 (byte)(lx >>> 24),
                                 (byte)(lx >>> 16),
                                 (byte)(lx >>> 8),
                                 (byte)lx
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
                                    e = along;
                                    f = new Integer[7];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u0002\u00cd&\u0097\u00ce\u00e9\u00ef\u0086L\u0002&D\u007fz\u00b9\u009f";
                                 k = "\u0002\u00cd&\u0097\u00ce\u00e9\u00ef\u0086L\u0002&D\u007fz\u00b9\u009f".length();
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

                  s1 = "\u008dVK\u00ec\u00d0\u00d9\u008c\u00beN\u00c6\u0086V^:\u00a1\u00a2\u001d\u00cf\fMu[\u001d\u00b73lr\u00e6[](G8v\u00de\u00c9\u00b0\u00dc\u00f3\u008d\u0096:Q\r\u00f1\u00f7hA\u00eb &\u00ba\u00de\u00c1\u00a0cqE\r*\u00f8\u00ca?\u00be*\u00b5\u008eu\b\u0015\u001a@\u0095\u0087\u00f8\u00f1f\u00daV\u00ad\u0092xs\u00d1\u000b\u009cQ\u00c7\u00b3";
                  l1 = "\u008dVK\u00ec\u00d0\u00d9\u008c\u00beN\u00c6\u0086V^:\u00a1\u00a2\u001d\u00cf\fMu[\u001d\u00b73lr\u00e6[](G8v\u00de\u00c9\u00b0\u00dc\u00f3\u008d\u0096:Q\r\u00f1\u00f7hA\u00eb &\u00ba\u00de\u00c1\u00a0cqE\r*\u00f8\u00ca?\u00be*\u00b5\u008eu\b\u0015\u001a@\u0095\u0087\u00f8\u00f1f\u00daV\u00ad\u0092xs\u00d1\u000b\u009cQ\u00c7\u00b3"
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
      int i = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 15804;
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
            throw new RuntimeException("su/catlean/dj", exception);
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
         throw new RuntimeException("su/catlean/dj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 28408;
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
            throw new RuntimeException("su/catlean/dj", exception);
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
         throw new RuntimeException("su/catlean/dj" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
