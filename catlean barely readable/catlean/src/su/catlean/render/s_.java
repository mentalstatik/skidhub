package su.catlean.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.model.geom.ModelPart;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Quaternionfc;
import su.catlean.net.su;

public final class s_ {
   @NotNull
   public static final s_ O;
   private static final long a = xf.a(2272831094780882292L, -1113168909382687541L, MethodHandles.lookup().lookupClass()).a(89897722226532L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private s_() {
   }

   public final void Y(short param1, @NotNull PoseStack param2, @NotNull Color param3, @NotNull Color param4, long param5, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/s_.txt]
   }

   private final void v(int var1, ModelPart var2, float var3, PoseStack var4, Color var5, wg var6, int var7, short var8) {
      long i = ((long)var1 << 32 | (long)var7 << 48 >>> 32 | (long)var8 << 48 >>> 48) ^ a;
      long j = i ^ 16096526259851L;
      int k = (int)((i ^ 6064498734858L) >>> 32);
      long l = (i ^ 6064498734858L) << 32 >>> 32;
      long i1 = i ^ 31920647506563L;
      this.K(j, var4, var2);
      Matrix4f matrix4f = var4.last().pose();
      Intrinsics.checkNotNullExpressionValue(matrix4f, a<"v">(4661, 1782287484200862820L ^ i));
      wg wg = var6.U(matrix4f, 0.0F, k, 0.0F, 0.0F, l).q(var5, i1);
      matrix4f = var4.last().pose();
      Intrinsics.checkNotNullExpressionValue(matrix4f, a<"v">(4661, 1782287484200862820L ^ i));
      wg.U(matrix4f, 0.0F, k, var3, 0.0F, l).q(var5, i1);
      var4.popPose();
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/s_.txt]
   private final void K(long var1, PoseStack var3, ModelPart var4) {
      var1 = a ^ var1;
      boolean flag = xm.a<"m">(1158829824993480728L, var1);

      int i;
      label100: {
         label99: {
            try {
               float fx;
               i = (fx = var4.zRot - 0.0F) == 0.0F ? 0 : (fx < 0.0F ? -1 : 1);
               if (flag) {
                  break label100;
               }

               if (!i) {
                  break label99;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, 1184345090251088403L, var1);
            }

            i = 0;
            break label100;
         }

         i = 1;
      }

      label91: {
         try {
            if (var1 < 0L) {
               break label91;
            }

            if (!i) {
               var3.mulPose((Quaternionfc)Axis.ZP.rotation(var4.zRot));
            }
         } catch (NumberFormatException numberformatexception6) {
            throw xm.a<"m">(numberformatexception6, 1184345090251088403L, var1);
         }

         try {
            float f1;
            i = (f1 = var4.yRot - 0.0F) == 0.0F ? 0 : (f1 < 0.0F ? -1 : 1);
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, 1184345090251088403L, var1);
         }
      }

      label82: {
         label81: {
            try {
               if (flag) {
                  break label82;
               }

               if (!i) {
                  break label81;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, 1184345090251088403L, var1);
            }

            i = 0;
            break label82;
         }

         i = 1;
      }

      label73: {
         try {
            if (var1 < 0L) {
               break label73;
            }

            if (!i) {
               var3.mulPose((Quaternionfc)Axis.YN.rotation(var4.yRot));
            }
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, 1184345090251088403L, var1);
         }

         try {
            float f2;
            i = (f2 = var4.xRot - 0.0F) == 0.0F ? 0 : (f2 < 0.0F ? -1 : 1);
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, 1184345090251088403L, var1);
         }
      }

      label64: {
         label63: {
            try {
               if (flag) {
                  break label64;
               }

               if (!i) {
                  break label63;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, 1184345090251088403L, var1);
            }

            i = 0;
            break label64;
         }

         i = 1;
      }

      try {
         if (!i) {
            var3.mulPose((Quaternionfc)Axis.XN.rotation(var4.xRot));
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1184345090251088403L, var1);
      }
   }

   static {
      long i1 = a ^ 13893301590189L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j1 = 1; j1 < 8; j1++) {
         abyte3[j1] = (byte)(i1 << j1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[16];
      int k1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/s_/1.txt>";
      int l1 = 3075 /* encrypted table #0, raw/blobs/s_/0.txt */;
      char c0 = 256;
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
                     c = new String[16];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(i1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(i1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int j = 0;
                     String s = "|\u00f2IO\u009e\u00eeq\b\u00a4\u00d5\u00a18H \u00cfm\u0005,\u0014Pz\u00f4\u000f\u0089sPzs\u0080\u0089\u0083Jc\r\u00caZ\u00a2D\u00ee\u00e9\u0014\u00d6\u00c6w\u00ac\u00d0\u00ee\u0019E\u00d8\u00caX\u00b3W\u009c\u0094\u00faU2*\u00dfc\u0018\u0093";
                     int k = "|\u00f2IO\u009e\u00eeq\b\u00a4\u00d5\u00a18H \u00cfm\u0005,\u0014Pz\u00f4\u000f\u0089sPzs\u0080\u0089\u0083Jc\r\u00caZ\u00a2D\u00ee\u00e9\u0014\u00d6\u00c6w\u00ac\u00d0\u00ee\u0019E\u00d8\u00caX\u00b3W\u009c\u0094\u00faU2*\u00dfc\u0018\u0093"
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
                                    f = new Integer[10];
                                    O = new s_();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "qC\f\u00d57\u00c1K\u00bc8\u000e3\u008b\u000f\u00f4^\u009f";
                                 k = "qC\f\u00d57\u00c1K\u00bc8\u000e3\u008b\u000f\u00f4^\u009f".length();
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

                  s1 = "I\u00d3\bm\u00edLS\u00ba5\u00fb-Z\u00c5\\\u00deDA\u00f9\u00a5\u0092\u00ad\u00ea\u0082i\u0016\u00e0\u00e7\u00d3\u001b\u00f7R\u00e2\u0018$\u00f3N\u00d9\u00c7\u00aa\u00c5\u0085\u0095\u00ff\u0012'J\u00ddF\u00c35\u009f\u00acF\u0090\u00d71U";
                  l1 = "I\u00d3\bm\u00edLS\u00ba5\u00fb-Z\u00c5\\\u00deDA\u00f9\u00a5\u0092\u00ad\u00ea\u0082i\u0016\u00e0\u00e7\u00d3\u001b\u00f7R\u00e2\u0018$\u00f3N\u00d9\u00c7\u00aa\u00c5\u0085\u0095\u00ff\u0012'J\u00ddF\u00c35\u009f\u00acF\u0090\u00d71U"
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 3154;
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
            throw new RuntimeException("su/catlean/s_", exception);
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
         throw new RuntimeException("su/catlean/s_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 2961;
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
            throw new RuntimeException("su/catlean/s_", exception);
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
         throw new RuntimeException("su/catlean/s_" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
