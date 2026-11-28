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
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import su.catlean.net.su;

public final class d1 implements DynamicUniform {
   @NotNull
   private final Vec2 j;
   @NotNull
   private final Vec2 A;
   private final float y;
   private final float l;
   @NotNull
   private final Matrix4f u;
   @NotNull
   private final Color b;
   private static final long a = xf.a(8288263900583314335L, 2327221622620748291L, MethodHandles.lookup().lookupClass()).a(115215683835114L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] f;
   private static final Integer[] g;
   private static final Map h;

   public d1(@NotNull Vec2 var1, @NotNull Vec2 var2, long var3, float var5, float var6, @NotNull Matrix4f var7, @NotNull Color var8) {
      var3 = a ^ var3;
      Intrinsics.checkNotNullParameter(var1, a<"x">(20964, 6876073588633866334L ^ var3));
      Intrinsics.checkNotNullParameter(var2, a<"x">(5038, 2681226322486022673L ^ var3));
      Intrinsics.checkNotNullParameter(var7, a<"x">(11527, 4942909698837441726L ^ var3));
      Intrinsics.checkNotNullParameter(var8, a<"x">(12958, 1933105464935510821L ^ var3));
      super();
      this.j = var1;
      this.A = var2;
      this.y = var5;
      this.l = var6;
      this.u = var7;
      this.b = var8;
   }

   @NotNull
   public final Vec2 z() {
      return this.j;
   }

   @NotNull
   public final Vec2 f() {
      return this.A;
   }

   public final float r() {
      return this.y;
   }

   public final float I() {
      return this.l;
   }

   @NotNull
   public final Matrix4f P() {
      return this.u;
   }

   @NotNull
   public final Color M() {
      return this.b;
   }

   public void write(@NotNull ByteBuffer var1) {
      long i = a ^ 126428492032608L;
      long jx = i ^ 54631327982858L;
      long k = i ^ 111760009168464L;
      long l1 = i ^ 32878959872498L;
      int lx = (int)((i ^ 32878959872498L) >>> 48);
      int i1 = (int)((i ^ 32878959872498L) << 16 >>> 48);
      int j1 = (int)(l1 << 32 >>> 32);
      long k1 = i ^ 92020517476464L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(12471, 5030442885209382093L ^ i));
      Std140Builder.intoBuffer(var1)
         .putVec2(this.j.x, this.j.y)
         .putVec2(this.A.x, this.A.y)
         .putFloat(this.y)
         .putFloat(this.l)
         .putMat4f((Matrix4fc)this.u)
         .putVec4(sf.q.o(k1, this.b), sf.q.z(this.b, k), sf.q.Y((short)lx, (short)i1, j1, this.b), sf.q.g(jx, this.b));
   }

   @NotNull
   public final Vec2 N() {
      return this.j;
   }

   @NotNull
   public final Vec2 m() {
      return this.A;
   }

   public final float s() {
      return this.y;
   }

   public final float J() {
      return this.l;
   }

   @NotNull
   public final Matrix4f v() {
      return this.u;
   }

   @NotNull
   public final Color U() {
      return this.b;
   }

   @NotNull
   public final d1 h(@NotNull Vec2 var1, long var2, @NotNull Vec2 var4, float var5, float var6, @NotNull Matrix4f var7, @NotNull Color var8) {
      var2 = a ^ var2;
      long i = var2 ^ 71904408368027L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(17845, 820347442345880708L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"x">(22606, 7148589438351651190L ^ var2));
      Intrinsics.checkNotNullParameter(var7, a<"x">(24137, 7362142562879879034L ^ var2));
      Intrinsics.checkNotNullParameter(var8, a<"x">(21404, 3536374571630967457L ^ var2));
      return new d1(var1, var4, i, var5, var6, var7, var8);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/d1.txt]
   public static d1 U(d1 var0, Vec2 var1, long var2, Vec2 var4, float var5, float var6, Matrix4f var7, Color var8, int var9, Object var10) {
      var2 = a ^ var2;
      long i = var2 ^ 134243644268894L;
      int[] aint = xm.a<"m">(1139496406998039901L, var2);

      int jx;
      label113: {
         label112: {
            try {
               jx = var9 & 1;
               if (aint == null) {
                  break label113;
               }

               if (jx == 0) {
                  break label112;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, 1083082614736269557L, var2);
            }

            var1 = var0.j;
         }

         jx = var9 & 2;
      }

      int[] aint1;
      label104: {
         label103: {
            label102: {
               try {
                  aint1 = aint;
                  if (var2 < 0L) {
                     break label104;
                  }

                  if (aint == null) {
                     break label103;
                  }

                  if (jx == 0) {
                     break label102;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, 1083082614736269557L, var2);
               }

               var4 = var0.A;
            }

            jx = var9 & 4;
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 1083082614736269557L, var2);
         }
      }

      label91: {
         label90: {
            label89: {
               try {
                  if (var2 <= 0L) {
                     break label91;
                  }

                  if (aint1 == null) {
                     break label90;
                  }

                  if (jx == 0) {
                     break label89;
                  }
               } catch (NumberFormatException numberformatexception5) {
                  throw xm.a<"m">(numberformatexception5, 1083082614736269557L, var2);
               }

               var5 = var0.y;
            }

            jx = var9 & b<"w">(12615, 8880075386670792886L ^ var2);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 1083082614736269557L, var2);
         }
      }

      label78: {
         label77: {
            label76: {
               try {
                  if (var2 < 0L) {
                     break label78;
                  }

                  if (aint1 == null) {
                     break label77;
                  }

                  if (jx == 0) {
                     break label76;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, 1083082614736269557L, var2);
               }

               var6 = var0.l;
            }

            jx = var9 & b<"w">(18627, 8352431896158681392L ^ var2);
         }

         try {
            aint1 = aint;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 1083082614736269557L, var2);
         }
      }

      label65: {
         label64: {
            try {
               if (aint1 == null) {
                  break label65;
               }

               if (jx == 0) {
                  break label64;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 1083082614736269557L, var2);
            }

            var7 = var0.u;
         }

         jx = var9 & b<"w">(18084, 5104619410338166612L ^ var2);
      }

      if (jx != 0) {
         var8 = var0.b;
      }

      return var0.h(var1, i, var4, var5, var6, var7, var8);
   }

   @NotNull
   @Override
   public String toString() {
      long i = a ^ 117424205339278L;
      Color color = this.b;
      Matrix4f matrix4f = this.u;
      float fx = this.l;
      float f1 = this.y;
      Vec2 vec2 = this.A;
      Vec2 vec21 = this.j;
      return a<"x">(30276, 1259242979627068116L ^ i)
         + vec21
         + a<"x">(24341, 7068582615130981250L ^ i)
         + vec2
         + a<"x">(30010, 6967155727945689515L ^ i)
         + f1
         + a<"x">(29153, 9204726124402142579L ^ i)
         + fx
         + a<"x">(1215, 4758835821820287009L ^ i)
         + matrix4f
         + a<"x">(324, 8982169809917255135L ^ i)
         + color
         + ")";
   }

   @Override
   public int hashCode() {
      long i = a ^ 101452416774052L;
      int jx = this.j.hashCode();
      jx = jx * b<"w">(1917, 6758151129700027461L ^ i) + this.A.hashCode();
      jx = jx * b<"w">(866, 5125290811783104604L ^ i) + Float.hashCode(this.y);
      jx = jx * b<"w">(866, 5125290811783104604L ^ i) + Float.hashCode(this.l);
      jx = jx * b<"w">(866, 5125290811783104604L ^ i) + this.u.hashCode();
      return jx * b<"w">(866, 5125290811783104604L ^ i) + this.b.hashCode();
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/d1.txt]
   }

   static {
      long i1 = a ^ 99091324027622L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/d1/1.txt>";
      int l1 = 1457 /* encrypted table #0, raw/blobs/d1/0.txt */;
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
                     c = astring;
                     d = new String[15];
                     h = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[5];
                     int jx = 0;
                     String s = "u\u00c1Q\u00f7\r\u00e5\u00b7\u00dcR\u00f0\u00f5\u00bcu{*\u00c2\u000e\u00e2E\u00ef\u0000\u00fa\u00ac\u00f4";
                     int k = "u\u00c1Q\u00f7\r\u00e5\u00b7\u00dcR\u00f0\u00f5\u00bcu{*\u00c2\u000e\u00e2E\u00ef\u0000\u00fa\u00ac\u00f4".length();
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
                                    f = along;
                                    g = new Integer[5];
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "%u\u00ae\u0015O\u00beH\u00f7m\u0088T\u0087\u00cb\u00da\u0013\u0016";
                                 k = "%u\u00ae\u0015O\u00beH\u00f7m\u0088T\u0087\u00cb\u00da\u0013\u0016".length();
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

                  s1 = "\u0010\u00b7\u0002\u00b3\u00af_m\u00b7u\u000f\u00a4\u008dA:\u0083\u001c\u00e5\u0094A\u00bbC,\u0096\u009f\u0010\u00b4\u00f4\u00b7\u00f4u\u0090&\u0001<\u00ac\u00ea\u00d9\u0017\u00c2\u00950";
                  l1 = "\u0010\u00b7\u0002\u00b3\u00af_m\u00b7u\u000f\u00a4\u008dA:\u0083\u001c\u00e5\u0094A\u00bbC,\u0096\u009f\u0010\u00b4\u00f4\u00b7\u00f4u\u0090&\u0001<\u00ac\u00ea\u00d9\u0017\u00c2\u00950"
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
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int lx;
         if ((lx = 255 & var0[k]) < 192) {
            achar[i++] = (char)lx;
         } else if (lx < 224) {
            char c0 = (char)((char)(lx & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 23810;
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
            throw new RuntimeException("su/catlean/d1", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/d1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 32654;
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
         long jx = f[i];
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
            throw new RuntimeException("su/catlean/d1", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[i] = k;
      }

      return g[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(i, jx);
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
         throw new RuntimeException("su/catlean/d1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
