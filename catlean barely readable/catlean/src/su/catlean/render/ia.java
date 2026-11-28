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
import su.catlean.model.s;
import su.catlean.net.su;

public final class ia implements DynamicUniform {
   private final float x;
   private final float Z;
   private final float A;
   private final float B;
   private final float S;
   @NotNull
   private final Color C;
   @NotNull
   private final Color g;
   private final float D;
   private static final long a = xf.a(5718667130832553997L, 645916776642140765L, MethodHandles.lookup().lookupClass()).a(56350103755127L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map h;

   public ia(float var1, float var2, float var3, long var4, float var6, float var7, @NotNull Color var8, @NotNull Color var9, float var10) {
      var4 = a ^ var4;
      Intrinsics.checkNotNullParameter(var8, a<"j">(730, 1927841075783378942L ^ var4));
      Intrinsics.checkNotNullParameter(var9, a<"j">(32160, 8142571368119064707L ^ var4));
      super();
      this.x = var1;
      this.Z = var2;
      this.A = var3;
      this.B = var6;
      this.S = var7;
      this.C = var8;
      this.g = var9;
      this.D = var10;
   }

   public final float V() {
      return this.x;
   }

   public final float U() {
      return this.Z;
   }

   public final float g() {
      return this.A;
   }

   public final float c() {
      return this.B;
   }

   public final float J() {
      return this.S;
   }

   @NotNull
   public final Color y() {
      return this.C;
   }

   @NotNull
   public final Color M() {
      return this.g;
   }

   public final float h() {
      return this.D;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 17360194947047L;
      long j = i ^ 137650142056019L;
      long k = i ^ 45336946175241L;
      long l1 = i ^ 89583514460843L;
      int l = (int)((i ^ 89583514460843L) >>> 48);
      int i1 = (int)((i ^ 89583514460843L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = i ^ 34289969689385L;
      Intrinsics.checkNotNullParameter(var1, a<"j">(23063, 4439427758334046030L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.x, this.Z)
         .putFloat(this.A)
         .putFloat(this.B)
         .putVec4(sf.q.o(k1, this.C), sf.q.z(this.C, k), sf.q.Y((short)l, (short)i1, j1, this.C), sf.q.g(j, this.C))
         .putFloat(this.S)
         .putVec4(sf.q.o(k1, this.g), sf.q.z(this.g, k), sf.q.Y((short)l, (short)i1, j1, this.g), sf.q.g(j, this.g))
         .putFloat(this.D);
   }

   public final float D() {
      return this.x;
   }

   public final float w() {
      return this.Z;
   }

   public final float f() {
      return this.A;
   }

   public final float I() {
      return this.B;
   }

   public final float T() {
      return this.S;
   }

   @NotNull
   public final Color x() {
      return this.C;
   }

   @NotNull
   public final Color C() {
      return this.g;
   }

   public final float v() {
      return this.D;
   }

   @NotNull
   public final ia X(
      char var1, float var2, float var3, int var4, int var5, float var6, float var7, float var8, @NotNull Color var9, @NotNull Color var10, float var11
   ) {
      long i = ((long)var1 << 48 | (long)var4 << 32 >>> 16 | (long)var5 << 48 >>> 48) ^ a;
      long j = i ^ 52091957608664L;
      Intrinsics.checkNotNullParameter(var9, a<"j">(3311, 3519121135171843286L ^ i));
      Intrinsics.checkNotNullParameter(var10, a<"j">(13342, 8404750062379207723L ^ i));
      return new ia(var2, var3, var6, j, var7, var8, var9, var10, var11);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ia.txt]
   public static ia w(
      ia var0, float var1, float var2, float var3, float var4, float var5, long var6, Color var8, Color var9, float var10, int var11, Object var12
   ) {
      var6 = a ^ var6;
      long i1 = var6 ^ 58588465706072L;
      int i = (int)((var6 ^ 58588465706072L) >>> 48);
      int j = (int)((var6 ^ 58588465706072L) << 16 >>> 32);
      int k = (int)(i1 << 48 >>> 48);
      int[] aint = xm.a<"m">(-38154358164271627L, var6);

      int l;
      label161: {
         label160: {
            try {
               l = var11 & 1;
               if (aint == null) {
                  break label161;
               }

               if (l == 0) {
                  break label160;
               }
            } catch (NumberFormatException numberformatexception11) {
               throw xm.a<"m">(numberformatexception11, -58624967551086595L, var6);
            }

            var1 = var0.x;
         }

         l = var11 & 2;
      }

      label152: {
         label151: {
            label150: {
               try {
                  aint1 = aint;
                  if (var6 < 0L) {
                     break label152;
                  }

                  if (aint == null) {
                     break label151;
                  }

                  if (l == 0) {
                     break label150;
                  }
               } catch (NumberFormatException numberformatexception10) {
                  throw xm.a<"m">(numberformatexception10, -58624967551086595L, var6);
               }

               var2 = var0.Z;
            }

            l = var11 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, -58624967551086595L, var6);
         }
      }

      label139: {
         label138: {
            label137: {
               try {
                  if (var6 < 0L) {
                     break label139;
                  }

                  if (aint1 == null) {
                     break label138;
                  }

                  if (l == 0) {
                     break label137;
                  }
               } catch (NumberFormatException numberformatexception9) {
                  throw xm.a<"m">(numberformatexception9, -58624967551086595L, var6);
               }

               var3 = var0.A;
            }

            l = var11 & b<"y">(9071, 3379310362495155769L ^ var6);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, -58624967551086595L, var6);
         }
      }

      label126: {
         label125: {
            label124: {
               try {
                  if (var6 <= 0L) {
                     break label126;
                  }

                  if (aint1 == null) {
                     break label125;
                  }

                  if (l == 0) {
                     break label124;
                  }
               } catch (NumberFormatException numberformatexception8) {
                  throw xm.a<"m">(numberformatexception8, -58624967551086595L, var6);
               }

               var4 = var0.B;
            }

            l = var11 & b<"y">(28225, 6505640319068189459L ^ var6);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -58624967551086595L, var6);
         }
      }

      label113: {
         label112: {
            label111: {
               try {
                  if (var6 < 0L) {
                     break label113;
                  }

                  if (aint1 == null) {
                     break label112;
                  }

                  if (l == 0) {
                     break label111;
                  }
               } catch (NumberFormatException numberformatexception7) {
                  throw xm.a<"m">(numberformatexception7, -58624967551086595L, var6);
               }

               var5 = var0.S;
            }

            l = var11 & b<"y">(12168, 698355970808017629L ^ var6);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -58624967551086595L, var6);
         }
      }

      label100: {
         label99: {
            label98: {
               try {
                  if (var6 <= 0L) {
                     break label100;
                  }

                  if (aint1 == null) {
                     break label99;
                  }

                  if (l == 0) {
                     break label98;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -58624967551086595L, var6);
               }

               var8 = var0.C;
            }

            l = var11 & b<"y">(3290, 4109745636443115918L ^ var6);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -58624967551086595L, var6);
         }
      }

      label87: {
         label86: {
            try {
               if (aint1 == null) {
                  break label87;
               }

               if (l == 0) {
                  break label86;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, -58624967551086595L, var6);
            }

            var9 = var0.g;
         }

         l = var11 & b<"y">(8517, 6725635556416846866L ^ var6);
      }

      if (l != 0) {
         var10 = var0.D;
      }

      return var0.X((char)i, var1, var2, j, k, var3, var4, var5, var8, var9, var10);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 84045165503922L;
      float fx = this.D;
      Color color = this.g;
      Color color1 = this.C;
      float f1 = this.S;
      float f2 = this.B;
      float f3 = this.A;
      float f4 = this.Z;
      float f5 = this.x;
      return a<"j">(23516, 6094268278767717590L ^ i)
         + f5
         + a<"j">(5621, 9134570501794120438L ^ i)
         + f4
         + a<"j">(13498, 5532154960229426108L ^ i)
         + f3
         + a<"j">(364, 7381186878843606625L ^ i)
         + f2
         + a<"j">(31487, 1494758508032568820L ^ i)
         + f1
         + a<"j">(9855, 6147000098594910584L ^ i)
         + color1
         + a<"j">(10759, 1996230991567027459L ^ i)
         + color
         + a<"j">(17699, 4465625647621280301L ^ i)
         + fx
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 77903144393048L;
      int j = Float.hashCode(this.x);
      j = j * b<"y">(20158, 6319763356522768808L ^ i) + Float.hashCode(this.Z);
      j = j * b<"y">(14717, 3776902228741758570L ^ i) + Float.hashCode(this.A);
      j = j * b<"y">(14717, 3776902228741758570L ^ i) + Float.hashCode(this.B);
      j = j * b<"y">(14717, 3776902228741758570L ^ i) + Float.hashCode(this.S);
      j = j * b<"y">(14717, 3776902228741758570L ^ i) + this.C.hashCode();
      j = j * b<"y">(14717, 3776902228741758570L ^ i) + this.g.hashCode();
      return j * b<"y">(14717, 3776902228741758570L ^ i) + Float.hashCode(this.D);
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ia.txt]
   }

   static {
      long i1 = a ^ 94668714549263L;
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
      String s1 = "<encrypted string table #1 — raw/blobs/ia/1.txt>";
      int l1 = 1266 /* encrypted table #0, raw/blobs/ia/0.txt */;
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
                     c = new String[13];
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
                     String s = "\u0086\u00ad\u00cd\u001f#\u00009\u00fe\u00a9\u00b6\u0015\u00d0n\u00da\u001f\u00ab7\u00f47\u008a\u00efB\u00c8\u00d7\u00f1\u00014\r;\u00e8\u00fe|g\u00ae>G\u001dz}\u00be";
                     int k = "\u0086\u00ad\u00cd\u001f#\u00009\u00fe\u00a9\u00b6\u0015\u00d0n\u00da\u001f\u00ab7\u00f47\u008a\u00efB\u00c8\u00d7\u00f1\u00014\r;\u00e8\u00fe|g\u00ae>G\u001dz}\u00be"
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

                                 s = "T\u00c9\u0086\u00cc?!\u00f5\r\u00d2\u001d`\u00f4\u008fd\u00ae\u00c5";
                                 k = "T\u00c9\u0086\u00cc?!\u00f5\r\u00d2\u001d`\u00f4\u008fd\u00ae\u00c5".length();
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

                  s1 = "\u00fe\u0081\u00d2~\n\u00a2!\u00d9\u0097\u000e\u00a9B\u0087PbW\u0090\u00e4W\u00c3\u00ad>\u001b4\u00e6\u00ed\u0087,\u00b0c\u001b< \u00efQs\u0095]\u00bf\u00d8\u0096z\u00d8x\u00e2\u000b'\u00c7\u00e17\u001em\u00d8\u00a2\u00f8\u00b6\u00b4^i\rA\u008406\u00c6";
                  l1 = "\u00fe\u0081\u00d2~\n\u00a2!\u00d9\u0097\u000e\u00a9B\u0087PbW\u0090\u00e4W\u00c3\u00ad>\u001b4\u00e6\u00ed\u0087,\u00b0c\u001b< \u00efQs\u0095]\u00bf\u00d8\u0096z\u00d8x\u00e2\u000b'\u00c7\u00e17\u001em\u00d8\u00a2\u00f8\u00b6\u00b4^i\rA\u008406\u00c6"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 28533;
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
            throw new RuntimeException("su/catlean/ia", exception);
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
         throw new RuntimeException("su/catlean/ia" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 9090;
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
            throw new RuntimeException("su/catlean/ia", exception);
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
         throw new RuntimeException("su/catlean/ia" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
