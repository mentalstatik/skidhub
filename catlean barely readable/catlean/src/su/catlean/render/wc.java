package su.catlean.render;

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
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.net.su;

public final class wc extends wp {
   @NotNull
   private final List Z;
   @NotNull
   private final Function1 h;
   @NotNull
   private final Function1 F;
   @Nullable
   private String i;
   private boolean w;
   @NotNull
   private String M;
   private boolean J;
   private boolean V;
   private static final long a = xf.a(-3317667833272871259L, -7234266783231338710L, MethodHandles.lookup().lookupClass()).a(56067060995253L);
   private static final String[] b;
   private static final String[] d;
   private static final Map m = new HashMap(13);
   private static final long[] o;
   private static final Integer[] p;
   private static final Map q;
   private static final long r;

   public wc(@NotNull List var1, int var2, short var3, @NotNull Function1 var4, char var5, @NotNull Function1 var6) {
      long ix = ((long)var2 << 32 | (long)var3 << 48 >>> 32 | (long)var5 << 48 >>> 48) ^ a;
      long j = ix ^ 29365020686525L;
      Intrinsics.checkNotNullParameter(var1, b<"g">(24741, 1153724650167802197L ^ ix));
      Intrinsics.checkNotNullParameter(var4, b<"g">(8282, 6693111736358558116L ^ ix));
      Intrinsics.checkNotNullParameter(var6, b<"g">(31965, 1967017907523650853L ^ ix));
      super(j);
      this.Z = var1;
      this.h = var4;
      this.F = var6;
      this.M = "";
   }

   @NotNull
   public final List d() {
      return this.Z;
   }

   @NotNull
   public final Function1 v() {
      return this.h;
   }

   @NotNull
   public final Function1 s() {
      return this.F;
   }

   @Override
   public void k(@NotNull GuiGraphicsExtractor param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wc.txt]
   }

   @Override
   public void i(int param1, int param2, char param3, int param4, int param5, int param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wc.txt]
   }

   @Override
   public void J(int param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wc.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/wc.txt]
   private final void C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 57493911585297L;
      long j = var1 ^ 17594539899302L;
      long k = var1 ^ 9924979708731L;
      long l = var1 ^ 10684129638987L;
      String s = xm.a<"m">(2701367063194445970L, var1);

      boolean flag3;
      label60: {
         label59: {
            try {
               flag3 = StringsKt.isBlank(this.M);
               if (s == null) {
                  break label60;
               }

               if (!flag3) {
                  break label59;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, 2682569671125051915L, var1);
            }

            flag3 = false;
            break label60;
         }

         flag3 = true;
      }

      if (flag3) {
         Iterable iterable = un.W.a().E(k);
         boolean flag = false;
         var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, c<"p">(16014, 1611784998345644155L ^ var1)));
         boolean flag1 = false;

         label48:
         for (Object object : iterable) {
            wx wxx = (wx)object;
            ArrayList arraylist1 = arraylist;
            boolean flag2 = false;

            try {
               arraylist1.add(wxx.K());
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 2682569671125051915L, var1);
            }

            while (true) {
               try {
                  String s1 = s;
                  if (var1 >= 0L) {
                     if (s == null) {
                        return;
                     }

                     s1 = s;
                  }

                  if (s1 != null) {
                     break;
                  }
               } catch (NumberFormatException numberformatexception1) {
                  throw xm.a<"m">(numberformatexception1, 2682569671125051915L, var1);
               }

               if (var1 > 0L) {
                  break label48;
               }
            }
         }

         if (!arraylist.contains(this.M)) {
            wx wx = ChestStealer.a.y(this.M, l);
            un.W.a().E(k).add(wx);
            un.W.a().H(j, wx);
            this.M = "";
            this.w = false;
            this.s(true);
            ClickGuiScreen.C.M(new w0(ix));
         }
      }
   }

   @Override
   public void u(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/wc.txt]
   }

   static {
      long k1 = a ^ 22637039478297L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[14];
      int i2 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/wc/1.txt>";
      int j2 = 1101 /* encrypted table #0, raw/blobs/wc/0.txt */;
      char c0 = 16;
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[i2++] = s3;
                  if ((k2 += c0) >= j2) {
                     b = astring;
                     d = new String[14];
                     q = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(k1 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[10];
                     int l = 0;
                     String s = "A\u00d5\u00deV\u00cdrd\u00f4\u0005)Ui\u008f*\u00e6\u00af\u00af{\u00b6\u00c1\u00ffR\u0002\u00e0\u00a2\u0089\u00d5\u00f8\u00b0\u00f5\u00f6W\u00d1\u00c2\u0089S\u00b0\b\u000eK~35\u009a\u00b7\u0088\u00de\u00e9\u00c4\u0086\u00b94\u0010~\u008c\u00ab<\u00db\u001d\u00ac\u0004\u00b1=\u0006";
                     int i1 = "A\u00d5\u00deV\u00cdrd\u00f4\u0005)Ui\u008f*\u00e6\u00af\u00af{\u00b6\u00c1\u00ffR\u0002\u00e0\u00a2\u0089\u00d5\u00f8\u00b0\u00f5\u00f6W\u00d1\u00c2\u0089S\u00b0\b\u000eK~35\u009a\u00b7\u0088\u00de\u00e9\u00c4\u0086\u00b94\u0010~\u008c\u00ab<\u00db\u001d\u00ac\u0004\u00b1=\u0006"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = l++;
                        long l2 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long j1 = l2;
                           byte[] abyte2 = cipher1.doFinal(
                              new byte[]{
                                 (byte)(j1 >>> 56),
                                 (byte)(j1 >>> 48),
                                 (byte)(j1 >>> 40),
                                 (byte)(j1 >>> 32),
                                 (byte)(j1 >>> 24),
                                 (byte)(j1 >>> 16),
                                 (byte)(j1 >>> 8),
                                 (byte)j1
                              }
                           );
                           long j3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along1[k3] = j3;
                                 if (b0 >= i1) {
                                    o = along;
                                    p = new Integer[10];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long j = -4228675515168253359L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(j >>> 56),
                                          (byte)(j >>> 48),
                                          (byte)(j >>> 40),
                                          (byte)(j >>> 32),
                                          (byte)(j >>> 24),
                                          (byte)(j >>> 16),
                                          (byte)(j >>> 8),
                                          (byte)j
                                       }
                                    );
                                    long i3 = (abyte[0] & 255L) << 56
                                       | (abyte[1] & 255L) << 48
                                       | (abyte[2] & 255L) << 40
                                       | (abyte[3] & 255L) << 32
                                       | (abyte[4] & 255L) << 24
                                       | (abyte[5] & 255L) << 16
                                       | (abyte[6] & 255L) << 8
                                       | abyte[7] & 255L;
                                    byte b2 = -1;
                                    r = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "F|\u00e5\u0099\u00cd\u0010\u00e2\u00ba\u00c3\u00cf%+\u00e8J[\u000e";
                                 i1 = "F|\u00e5\u0099\u00cd\u0010\u00e2\u00ba\u00c3\u00cf%+\u00e8J[\u000e".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = l++;
                           l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(k2);
                  break;
               default:
                  astring[i2++] = s3;
                  if ((k2 += c0) < j2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00f9\u00c8\u00f3\u00fdG\u00af\u00a2\u00b0\u0091t\u009eV\u00f5\u00eaa\u0081K;J\u0092\u0016<\u00c7\u0096\u00fci\u000fZ(\u00163\u00bf\u0018yZ\u00ef\u00f9\u0013U\u0092\u00cd|@`\u00a4\u00c3\u00a7;\u007f\u00a2t\u00ef$\u00c8d\u00d8\u00f8";
                  j2 = "\u00f9\u00c8\u00f3\u00fdG\u00af\u00a2\u00b0\u0091t\u009eV\u00f5\u00eaa\u0081K;J\u0092\u0016<\u00c7\u0096\u00fci\u000fZ(\u00163\u00bf\u0018yZ\u00ef\u00f9\u0013U\u0092\u00cd|@`\u00a4\u00c3\u00a7;\u007f\u00a2t\u00ef$\u00c8d\u00d8\u00f8"
                     .length();
                  c0 = ' ';
                  k2 = -1;
            }

            s2 = s1.substring(++k2, k2 + c0);
            k3 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 19180;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])m.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               m.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wc", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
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
         throw new RuntimeException("su/catlean/wc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 553;
      if (p[ix] == null) {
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
         long j = o[ix];
         byte[] abyte1 = new byte[]{
            (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])q.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               q.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/wc", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         p[ix] = k;
      }

      return p[ix];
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
         throw new RuntimeException("su/catlean/wc" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
