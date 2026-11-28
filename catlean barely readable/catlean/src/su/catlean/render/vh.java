package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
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
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class vh {
   @NotNull
   private final BlockPos H;
   @NotNull
   private final Color o;
   @NotNull
   private final Color M;
   @NotNull
   private final yp k;
   @NotNull
   private final p c;
   private static final long a = xf.a(-3000824900551220504L, 2115792149903884949L, MethodHandles.lookup().lookupClass()).a(88028008142700L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;
   private static final long[] i;
   private static final Long[] j;
   private static final Map l;

   public vh(@NotNull BlockPos var1, long var2, @NotNull Color var4, @NotNull Color var5, @NotNull yp var6, @NotNull p var7) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"b">(2956, 4974976852046761125L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"b">(12165, 3605464436848781475L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"b">(10527, 2344410420967140924L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"b">(15160, 2253651276532349980L ^ var2));
      Intrinsics.checkNotNullParameter(var7, a<"b">(27214, 5174209929456954725L ^ var2));
      super();
      this.H = var1;
      this.o = var4;
      this.M = var5;
      this.k = var6;
      this.c = var7;
   }

   @NotNull
   public final BlockPos K() {
      return this.H;
   }

   @NotNull
   public final Color W() {
      return this.o;
   }

   @NotNull
   public final Color w() {
      return this.M;
   }

   @NotNull
   public final yp I() {
      return this.k;
   }

   @NotNull
   public final p h() {
      return this.c;
   }

   public final void o(long param1, long param3, @NotNull PoseStack param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vh.txt]
   }

   private final void l(float param1, AABB param2, p param3, Color param4, Color param5, char param6, int param7, int param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vh.txt]
   }

   @NotNull
   public final BlockPos g() {
      return this.H;
   }

   @NotNull
   public final Color G() {
      return this.o;
   }

   @NotNull
   public final Color J() {
      return this.M;
   }

   @NotNull
   public final yp j() {
      return this.k;
   }

   @NotNull
   public final p z() {
      return this.c;
   }

   @NotNull
   public final vh h(@NotNull BlockPos var1, @NotNull Color var2, @NotNull Color var3, @NotNull yp var4, long var5, @NotNull p var7) {
      var5 = a ^ var5;
      long ix = var5 ^ 130335153040918L;
      Intrinsics.checkNotNullParameter(var1, a<"b">(25744, 6189357644221427749L ^ var5));
      Intrinsics.checkNotNullParameter(var2, a<"b">(15668, 6851055356498405773L ^ var5));
      Intrinsics.checkNotNullParameter(var3, a<"b">(2201, 7689402970809621554L ^ var5));
      Intrinsics.checkNotNullParameter(var4, a<"b">(22602, 1765207691871358199L ^ var5));
      Intrinsics.checkNotNullParameter(var7, a<"b">(28853, 203061272941306893L ^ var5));
      return new vh(var1, ix, var2, var3, var4, var7);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/vh.txt]
   public static vh v(char var0, vh var1, BlockPos var2, Color var3, Color var4, yp var5, p var6, int var7, Object var8, long var9) {
      long ix = ((long)var0 << 48 | var9 << 16 >>> 16) ^ a;
      long jx = ix ^ 31704234418118L;
      String[] astring = xm.a<"m">(4111401279878985877L, ix);

      int kx;
      label89: {
         label88: {
            try {
               kx = var7 & 1;
               if (astring == null) {
                  break label89;
               }

               if (kx == 0) {
                  break label88;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception5) {
               throw xm.a<"m">(nowhenbranchmatchedexception5, 4169222375421992002L, ix);
            }

            var2 = var1.H;
         }

         kx = var7 & 2;
      }

      String[] astring1;
      label80: {
         label79: {
            label78: {
               try {
                  astring1 = astring;
                  if (var9 <= 0L) {
                     break label80;
                  }

                  if (astring == null) {
                     break label79;
                  }

                  if (kx == 0) {
                     break label78;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception4) {
                  throw xm.a<"m">(nowhenbranchmatchedexception4, 4169222375421992002L, ix);
               }

               var3 = var1.o;
            }

            kx = var7 & 4;
         }

         try {
            astring1 = astring;
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception1) {
            throw xm.a<"m">(nowhenbranchmatchedexception1, 4169222375421992002L, ix);
         }
      }

      label67: {
         label66: {
            label65: {
               try {
                  if (var9 < 0L) {
                     break label67;
                  }

                  if (astring1 == null) {
                     break label66;
                  }

                  if (kx == 0) {
                     break label65;
                  }
               } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception3) {
                  throw xm.a<"m">(nowhenbranchmatchedexception3, 4169222375421992002L, ix);
               }

               var4 = var1.M;
            }

            kx = var7 & b<"x">(27367, 199434255741074821L ^ ix);
         }

         try {
            astring1 = astring;
         } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception) {
            throw xm.a<"m">(nowhenbranchmatchedexception, 4169222375421992002L, ix);
         }
      }

      label54: {
         label53: {
            try {
               if (astring1 == null) {
                  break label54;
               }

               if (kx == 0) {
                  break label53;
               }
            } catch (NoWhenBranchMatchedException nowhenbranchmatchedexception2) {
               throw xm.a<"m">(nowhenbranchmatchedexception2, 4169222375421992002L, ix);
            }

            var5 = var1.k;
         }

         kx = var7 & b<"x">(29941, 4109074910902920080L ^ ix);
      }

      if (kx != 0) {
         var6 = var1.c;
      }

      return var1.h(var2, var3, var4, var5, jx, var6);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 530804284919L;
      p p = this.c;
      yp yp = this.k;
      Color color = this.M;
      Color color1 = this.o;
      BlockPos blockpos = this.H;
      return a<"b">(27888, 2454612899233415699L ^ ix)
         + blockpos
         + a<"b">(16075, 9210411515474612258L ^ ix)
         + color1
         + a<"b">(4310, 5309483140899290674L ^ ix)
         + color
         + a<"b">(15411, 8305305770074870495L ^ ix)
         + yp
         + a<"b">(26142, 6876308030221175033L ^ ix)
         + p
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 137688567412171L;
      int jx = this.H.hashCode();
      jx = jx * b<"x">(19959, 381256100465240752L ^ ix) + this.o.hashCode();
      jx = jx * b<"x">(28141, 7650887120219163309L ^ ix) + this.M.hashCode();
      jx = jx * b<"x">(28141, 7650887120219163309L ^ ix) + this.k.hashCode();
      return jx * b<"x">(28141, 7650887120219163309L ^ ix) + this.c.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vh.txt]
   }

   static {
      long i2 = a ^ 61365891200288L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[18];
      int k2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/vh/1.txt>";
      int l2 = 1830 /* encrypted table #0, raw/blobs/vh/0.txt */;
      char c0 = ' ';
      int i3 = -1;

      label72:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int i4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (i4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     b = astring;
                     d = new String[18];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[7];
                     int j1 = 0;
                     String s1 = "\u00ac]\u00a6v\u0099\u0011\u00f6\u00f7\u00c7\u00dd\u0090\u00a8\u0011t\u0089\u001aT~\u0099\u00d5\u00d4\u0087\u0089\u0096\u0001\u00a0Bb\u00bd\u00f3\u00ac\u008f\u0019\u009c\u0011\u00acY\u00beDb";
                     int k1 = "\u00ac]\u00a6v\u0099\u0011\u00f6\u00f7\u00c7\u00dd\u0090\u00a8\u0011t\u0089\u001aT~\u0099\u00d5\u00d4\u0087\u0089\u0096\u0001\u00a0Bb\u00bd\u00f3\u00ac\u008f\u0019\u009c\u0011\u00acY\u00beDb"
                        .length();
                     byte b1 = 0;

                     label54:
                     while (true) {
                        i4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(i4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        i4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = k3;
                           byte[] abyte3 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(l1 >>> 56),
                                 (byte)(l1 >>> 48),
                                 (byte)(l1 >>> 40),
                                 (byte)(l1 >>> 32),
                                 (byte)(l1 >>> 24),
                                 (byte)(l1 >>> 16),
                                 (byte)(l1 >>> 8),
                                 (byte)l1
                              }
                           );
                           long l3 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[i4] = l3;
                                 if (b1 >= k1) {
                                    f = along1;
                                    g = new Integer[7];
                                    l = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(i2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[3];
                                    int jx = 0;
                                    String s = "j\u008e'd\u00e4\r\u0093u[\u00f3.\u009eT\u00aa\u0085f\u00ea\u00a6,\u00ad\u000f\u007f\u00c2\u0099";
                                    int kx = "j\u008e'd\u00e4\r\u0093u[\u00f3.\u009eT\u00aa\u0085f\u00ea\u00a6,\u00ad\u000f\u007f\u00c2\u0099".length();
                                    byte b0 = 0;

                                    do {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(j3, b0).getBytes("ISO-8859-1");
                                       j3 = jx++;
                                       long lx = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       l3 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[j3] = l3;
                                    } while (b0 < kx);

                                    i = along;
                                    j = new Long[3];
                                    return;
                                 }
                                 break;
                              default:
                                 along2[i4] = l3;
                                 if (b1 < k1) {
                                    continue label54;
                                 }

                                 s1 = "\u00e2P\u00bc\u0015M\u00c1\u00a2\u001d\u00a1\u00f6`\u0018\u0001\u00acI)";
                                 k1 = "\u00e2P\u00bc\u0015M\u00c1\u00a2\u001d\u00a1\u00f6`\u0018\u0001\u00acI)".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           i4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[k2++] = s4;
                  if ((i3 += c0) < l2) {
                     c0 = s2.charAt(i3);
                     continue label72;
                  }

                  s2 = "re\u00d9\u00f8{\u001b\u0084%\b\u00d1i\u00a22zg\u0098\u008d\u00cex\u00d6\u0005\u0000:ij\u00b9\u008b\u00a4\r\u00a0H\u00c8 \u009b\u0081\u00d16#Rc\u00be\u0089\u001b\u00da\u0005\u00b6\u00beWm\u00c39\u0088\u00d9\u007f\u00ebk\u0085\u000fh\u009a\r\u00c9M@\u0095";
                  l2 = "re\u00d9\u00f8{\u001b\u0084%\b\u00d1i\u00a22zg\u0098\u008d\u00cex\u00d6\u0005\u0000:ij\u00b9\u008b\u00a4\r\u00a0H\u00c8 \u009b\u0081\u00d16#Rc\u00be\u0089\u001b\u00da\u0005\u00b6\u00beWm\u00c39\u0088\u00d9\u007f\u00ebk\u0085\u000fh\u009a\r\u00c9M@\u0095"
                     .length();
                  c0 = ' ';
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            i4 = 0;
         }
      }
   }

   private static NoWhenBranchMatchedException a(NoWhenBranchMatchedException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int lx;
         if ((lx = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(lx & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 3729;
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
            throw new RuntimeException("su/catlean/vh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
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
         throw new RuntimeException("su/catlean/vh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 28417;
      if (g[ix] == null) {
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
         long jx = f[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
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
            throw new RuntimeException("su/catlean/vh", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = kx;
      }

      return g[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int kx = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/vh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 26247;
      if (j[ix] == null) {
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
         long jx = i[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])l.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               l.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vh", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         j[ix] = kx;
      }

      return j[ix];
   }

   private static long c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      long kx = c(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(long.class, kx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return kx;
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
         throw new RuntimeException("su/catlean/vh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
