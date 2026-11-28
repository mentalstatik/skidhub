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
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.z;
import su.catlean.gui.widget.SettingRowWidget;
import su.catlean.model.ch;
import su.catlean.model.q_;
import su.catlean.model.qd;

public final class l2 extends SettingRowWidget {
   @NotNull
   private final Setting j;
   @NotNull
   private final SettingRow d;
   @NotNull
   private final ch b;
   @NotNull
   private final z v;
   @NotNull
   private List i;
   private float K;
   private static final long c = xf.a(2393697252457918316L, 7312132149828256912L, MethodHandles.lookup().lookupClass()).a(203202922638794L);
   private static final String[] f;
   private static final String[] g;
   private static final Map k = new HashMap(13);
   private static final long[] l;
   private static final Integer[] m;
   private static final Map o;
   private static final long q;

   public l2(long var1, @NotNull Setting var3, @NotNull SettingRow var4) {
      var1 = c ^ var1;
      long ix = var1 ^ 11332416741015L;
      long jx = var1 ^ 105629435195273L;
      long kx = var1 ^ 106764421135121L;
      long lx = var1 ^ 8385583479819L;
      long i1 = var1 ^ 114447921069961L;
      long j1 = var1 ^ 13631412937494L;
      Intrinsics.checkNotNullParameter(var3, a<"n">(29845, 6860669558254348486L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"n">(3940, 1590889192990298930L ^ var1));
      super(var3, ix);
      this.j = var3;
      this.d = var4;
      this.b = new ch(j1, yr.OUT_QUINT, q);
      this.v = new z(a<"n">(32409, 8077269551436112587L ^ var1), jx, b<"k">(5860, 370840470922568403L ^ var1), b<"k">(2404, 2947444797062364498L ^ var1));
      this.i = new ArrayList();
      if (((Condition)this.K().v()).B() == ConditionMode.BOOLS) {
         float fx = 0.0F;
         fx = 2.0F;
         Iterable iterable = this.d.n().o();
         boolean flag = false;
         var arraylist = new ArrayList();
         boolean flag1 = false;

         for (Object object : iterable) {
            Setting hs = (Setting)object;
            boolean flag2 = false;
            if (var1 < 0L) {
               return;
            }

            boolean flag4 = Intrinsics.areEqual(hs.b(), this.K().v());
            if (var1 > 0L) {
               if (!flag4) {
                  continue;
               }

               arraylist.add(object);
            }

            if (var1 <= 0L) {
               break;
            }
         }

         List list = arraylist;
         iterable = list;
         flag = false;
         iterable = CollectionsKt.sortedWith(iterable, new q_());
         flag = false;

         for (Object object1 : iterable) {
            Setting hsx = (Setting)object1;
            boolean flag3 = false;
            String s = hsx.d();
            float f1 = s6.w(i1).z(s, lx) + 6.0F;
            if (var1 <= 0L) {
               break;
            }

            float f2;
            int k1 = (f2 = fx + f1 - (this.E() - 10.0F)) == 0.0F ? 0 : (f2 < 0.0F ? -1 : 1);
            if (var1 >= 0L) {
               if (k1 > 0) {
                  this.K += 12.0F;
                  fx = 2.0F;
               }

               List list1 = this.i;
               float f3 = this.K;
               Intrinsics.checkNotNull(hsx, a<"n">(9867, 4388561330990545626L ^ var1));
               list1.add(new qd(fx, f3, f1, kx, hsx, null, b<"k">(8317, 2844998897349956672L ^ var1), null));
            }

            fx += f1 + 2.0F;
            if (var1 <= 0L) {
               break;
            }
         }
      }
   }

   @NotNull
   @Override
   public Setting K() {
      return this.j;
   }

   @NotNull
   public final SettingRow A() {
      return this.d;
   }

   @Override
   public void S(@NotNull GuiGraphicsExtractor param1, long param2, int param4, int param5, float param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l2.txt]
   }

   @Override
   public void v(double param1, long param3, double param5, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/l2.txt]
   }

   @Override
   public void O(double var1, double var3, int var5) {
   }

   @Override
   public void z(int var1, long var2) {
   }

   @Override
   public void D(char var1, long var2) {
   }

   @Override
   public boolean S(double var1, long var3, double var5, double var7) {
      return false;
   }

   @Override
   public void o() {
   }

   static {
      long k1 = c ^ 79102594199443L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int l1 = 1; l1 < 8; l1++) {
         abyte4[l1] = (byte)(k1 << l1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[7];
      int i2 = 0;
      String s1 = "\u0086\u009d\u00ee\u00c1\u00d6\u00e04A\u0000<-\u001e\u00ab\u00f21\u0013t\u00a2y\u0005\u00a5}h\u00d52*\u00ac\u00ee-\u0001\u00a0P\u0010\u00df\u00a1\u00b9xU\u00bf\u0005 \u00f0\u00cb!\u0082N\u00dd\u0097\u0090\u0010\u00b1\u00d5Y\u00a7\u00bb\u00f6\u00b3\u00e7\u00f74\u00bcw\u00d7\u00c7uH\u0018\u00b5\u0099#n\u00b2\u00c2U\u00e7U\u00c8\u009d#;\u00ca\u0096\u000e\u00ed\u0002\u0084)\u00b0\u00a9\u00b7)\u0010\u00b6\u00b8\u00c2\u0018)$w\u00fa\u00a6_\b2\u0000\u00b5\u0085\u00ca";
      int j2 = "\u0086\u009d\u00ee\u00c1\u00d6\u00e04A\u0000<-\u001e\u00ab\u00f21\u0013t\u00a2y\u0005\u00a5}h\u00d52*\u00ac\u00ee-\u0001\u00a0P\u0010\u00df\u00a1\u00b9xU\u00bf\u0005 \u00f0\u00cb!\u0082N\u00dd\u0097\u0090\u0010\u00b1\u00d5Y\u00a7\u00bb\u00f6\u00b3\u00e7\u00f74\u00bcw\u00d7\u00c7uH\u0018\u00b5\u0099#n\u00b2\u00c2U\u00e7U\u00c8\u009d#;\u00ca\u0096\u000e\u00ed\u0002\u0084)\u00b0\u00a9\u00b7)\u0010\u00b6\u00b8\u00c2\u0018)$w\u00fa\u00a6_\b2\u0000\u00b5\u0085\u00ca"
         .length();
      char c0 = ' ';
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
                     f = astring;
                     g = new String[7];
                     o = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int kx = 1; kx < 8; kx++) {
                        abyte4[kx] = (byte)(k1 << kx * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int lx = 0;
                     String s = "\u0010\u00c7\u0081\u0088\u00a76_\u00d9#e+E:\u0082\u00e8J[J\u00ea\u0085O\u0087\u00e5T\u0019\u0015?\u0083\u00c273\u00ca\u00d9a\u00f2\u00d6${\u00fe\u00da\u00cf\u00dd$\u00bcm4g\u0081\u00d4\u00c2\u00c7\u00ac\"\u00ad\u00d0.\u00b68\u0005\u009eh\u00f4\u00d9\u00f4\u008d\u0013b\u00c8\u00f6\n\u00ca5";
                     int i1 = "\u0010\u00c7\u0081\u0088\u00a76_\u00d9#e+E:\u0082\u00e8J[J\u00ea\u0085O\u0087\u00e5T\u0019\u0015?\u0083\u00c273\u00ca\u00d9a\u00f2\u00d6${\u00fe\u00da\u00cf\u00dd$\u00bcm4g\u0081\u00d4\u00c2\u00c7\u00ac\"\u00ad\u00d0.\u00b68\u0005\u009eh\u00f4\u00d9\u00f4\u008d\u0013b\u00c8\u00f6\n\u00ca5"
                        .length();
                     byte b0 = 0;

                     label46:
                     while (true) {
                        k3 = b0;
                        b0 += 8;
                        byte[] abyte1 = s.substring(k3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        k3 = lx++;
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
                                    l = along;
                                    m = new Integer[11];
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(k1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(k1 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -8255629706382170794L;
                                    byte[] abyte = cipher.doFinal(
                                       new byte[]{
                                          (byte)(jx >>> 56),
                                          (byte)(jx >>> 48),
                                          (byte)(jx >>> 40),
                                          (byte)(jx >>> 32),
                                          (byte)(jx >>> 24),
                                          (byte)(jx >>> 16),
                                          (byte)(jx >>> 8),
                                          (byte)jx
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
                                    q = i3;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "_4\u00ea\u00b7q\u00ec\u00c3\u0097\u00b5\u0093\u00b2\u00bb!\u0080=\u00ba";
                                 i1 = "_4\u00ea\u00b7q\u00ec\u00c3\u0097\u00b5\u0093\u00b2\u00bb!\u0080=\u00ba".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte1 = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = lx++;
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

                  s1 = "\u00c1\u00e7\u00dd\u00d8\u00189\u0092G\u0014+F\u00c2\u00fbY \u00b4\u0080\u00c6;VHXx\u00c2\u001b\u00ce\u00f2D\u0093\u00de\u0014Q\u00e7\u00e9\u00b4\u00aa\u00026Q\u00a3\u00ccH\u000b8#a\u00d9\u00af\u00a0\u008eC\u00ae\u0084\u0006j))5\u00a4\u00fc\u0018f\u00dd\t\u0099?n\b\u0083,\u00f4\u008c;\u00a6\u00e6\u00e9>5\u0082\u00f5u\u001f3\u00a2\u00c6\u00ae\"vR\u00f8O\u00f8x\u00cd\u001a\u0084\u00ec\u0005\u0094)\u00b798\u00c2\u0002\u008f\r@\u00eb\u0004\u00a5\u000b\u00e9T9S\u008e+\u00cc\u00bb\u00b0\u0012i\u00c4\u00ae$$\u000e\u00f8\u0000_\u00b6\u00faj\u00eb\u009el\u00d3\u0095\u00fd<N\u00f2K/";
                  j2 = "\u00c1\u00e7\u00dd\u00d8\u00189\u0092G\u0014+F\u00c2\u00fbY \u00b4\u0080\u00c6;VHXx\u00c2\u001b\u00ce\u00f2D\u0093\u00de\u0014Q\u00e7\u00e9\u00b4\u00aa\u00026Q\u00a3\u00ccH\u000b8#a\u00d9\u00af\u00a0\u008eC\u00ae\u0084\u0006j))5\u00a4\u00fc\u0018f\u00dd\t\u0099?n\b\u0083,\u00f4\u008c;\u00a6\u00e6\u00e9>5\u0082\u00f5u\u001f3\u00a2\u00c6\u00ae\"vR\u00f8O\u00f8x\u00cd\u001a\u0084\u00ec\u0005\u0094)\u00b798\u00c2\u0002\u008f\r@\u00eb\u0004\u00a5\u000b\u00e9T9S\u008e+\u00cc\u00bb\u00b0\u0012i\u00c4\u00ae$$\u000e\u00f8\u0000_\u00b6\u00faj\u00eb\u009el\u00d3\u0095\u00fd<N\u00f2K/"
                     .length();
                  c0 = 16;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 5017;
      if (g[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])k.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l2", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = f[ix].getBytes("ISO-8859-1");
         g[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/l2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 31729;
      if (m[ix] == null) {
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
         long jx = l[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])o.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               o.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/l2", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         m[ix] = kx;
      }

      return m[ix];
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
         throw new RuntimeException("su/catlean/l2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
