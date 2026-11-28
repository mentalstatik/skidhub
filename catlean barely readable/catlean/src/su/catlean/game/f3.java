package su.catlean.game;

import it.unimi.dsi.fastutil.chars.Char2IntArrayMap;
import it.unimi.dsi.fastutil.chars.Char2ObjectArrayMap;
import it.unimi.dsi.fastutil.objects.Object2ObjectOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectArrayList;
import it.unimi.dsi.fastutil.objects.ObjectList;
import it.unimi.dsi.fastutil.objects.ObjectListIterator;
import java.awt.Color;
import java.awt.Font;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix3x2fStack;
import su.catlean.net.su;

public final class f3 {
   @NotNull
   public static final f3 r;
   private static final char v;
   @NotNull
   private static final Char2IntArrayMap k;
   private static final long a = xf.a(6358507573354651088L, -4034794804622828807L, MethodHandles.lookup().lookupClass()).a(135817968482606L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private f3() {
   }

   @NotNull
   public final Char2IntArrayMap x() {
      return k;
   }

   public final int w(int var1, int var2) {
      return var2 * (int)Math.floor((double)var1 / var2);
   }

   @NotNull
   public final String w(@NotNull String param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   @NotNull
   public final Identifier n(long var1) {
      var1 = a ^ var1;
      long i = var1 ^ 26086449074392L;
      long i1 = var1 ^ 106677880052919L;
      int j = (int)((var1 ^ 106677880052919L) >>> 56);
      int kx = (int)((var1 ^ 106677880052919L) << 8 >>> 32);
      int l = (int)(i1 << 40 >>> 40);
      return q4.f(a<"w">(21650, 8189137572948133246L ^ var1), (byte)j, kx, l, a<"w">(15603, 526128750837968138L ^ var1) + this.Q(i));
   }

   @NotNull
   public final String Q(long var1) {
      var1 = a ^ var1;
      Object object = IntStream.range(0, b<"u">(21328, 3235174963598863615L ^ var1)).mapToObj(f3::R).collect(Collectors.joining());
      Intrinsics.checkNotNullExpressionValue(object, a<"w">(26138, 6015985755943071693L ^ var1));
      return (String)object;
   }

   @NotNull
   public final int[] E(int var1, long var2) {
      var2 = a ^ var2;
      int i = var1 >> b<"u">(29736, 3735350736188765209L ^ var2) & b<"u">(5935, 6335401249776703289L ^ var2);
      int j = var1 >> b<"u">(1784, 1447538282425452248L ^ var2) & b<"u">(25127, 2692646404896907877L ^ var2);
      int kx = var1 & b<"u">(25127, 2692646404896907877L ^ var2);
      return new int[]{i, j, kx};
   }

   public final float V(int param1, int param2, float param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   @NotNull
   public final y_ b(char var1, char var2, @NotNull Font var3, @NotNull ObjectArrayList var4, int var5, long var6) {
      var6 = a ^ var6;
      long i = var6 ^ 16076208469820L;
      long j = var6 ^ 85737162765395L;
      Intrinsics.checkNotNullParameter(var3, a<"w">(29529, 7767481774135008580L ^ var6));
      Intrinsics.checkNotNullParameter(var4, a<"w">(13458, 4797293464644721323L ^ var6));
      y_ y_ = new y_(var1, var2, var3, j, this.n(i), var5);
      var4.add(y_);
      return y_;
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   @Nullable
   public final o2 C(char var1, long var2, @NotNull ObjectArrayList var4, @NotNull Font var5, @NotNull Font var6) {
      var2 = a ^ var2;
      long i = var2 ^ 1942497583607L;
      long j = var2 ^ 130584701939369L;
      long kx = var2 ^ 103086289202168L;
      Intrinsics.checkNotNullParameter(var4, a<"w">(13458, 4797236149354659054L ^ var2));
      Intrinsics.checkNotNullParameter(var5, a<"w">(29529, 7767583063380507393L ^ var2));
      Intrinsics.checkNotNullParameter(var6, a<"w">(20895, 4830700772761049568L ^ var2));
      byte b0 = 5;
      int l = b<"u">(15760, 5703622088996324336L ^ var2);
      ObjectListIterator objectlistiterator1 = var4.iterator();
      Intrinsics.checkNotNullExpressionValue(objectlistiterator1, a<"w">(16665, 7330914638621641027L ^ var2));
      ObjectListIterator objectlistiterator = objectlistiterator1;

      label46:
      while (objectlistiterator.hasNext()) {
         Object object = objectlistiterator.next();

         do {
            y_ y_ = (y_)object;
            if (!y_.z(var1, kx)) {
               continue label46;
            }

            object = y_.o(var1, i);
         } while (var2 < 0L);

         return (o2)object;
      }

      int i1 = this.w(var1, l);
      boolean flag = var5.canDisplay(var1);
      if (var2 < 0L) {
         try {
            return flag ? this.b((char)i1, (char)(i1 + l), var6, var4, b0, j).o(var1, i) : null;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -3574134763819038865L, var2);
         }
      } else {
         if (flag) {
            o2 o2 = this.b((char)i1, (char)(i1 + l), var5, var4, b0, j).o(var1, i);

            try {
               if (var2 >= 0L && o2 != null) {
                  return o2;
               }
            } catch (NumberFormatException numberformatexception2) {
               throw xm.a<"m">(numberformatexception2, -3574134763819038865L, var2);
            }
         }

         label29:
         try {
            flag = var6.canDisplay(var1);
            break label29;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -3574134763819038865L, var2);
         }
      }
   }

   @Nullable
   public final o2 G(char var1, @NotNull Char2ObjectArrayMap var2, @NotNull ObjectArrayList var3, long var4, @NotNull Font var6, @NotNull Font var7) {
      var4 = a ^ var4;
      long i = var4 ^ 99837560545725L;

      try {
         Intrinsics.checkNotNullParameter(var2, a<"w">(2801, 5305433303955762113L ^ var4));
         Intrinsics.checkNotNullParameter(var3, a<"w">(13458, 4797253843041834431L ^ var4));
         Intrinsics.checkNotNullParameter(var6, a<"w">(29529, 7767459814496670288L ^ var4));
         Intrinsics.checkNotNullParameter(var7, a<"w">(20895, 4830788906061410481L ^ var4));
         if (var2.containsKey(var1)) {
            return (o2)var2.get(var1);
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7437535862442798654L, var4);
      }

      o2 o2 = this.C(var1, i, var3, var6, var7);
      ((Map)var2).put(var1, o2);
      return o2;
   }

   public final void G(
      @NotNull Matrix3x2fStack param1,
      @NotNull String param2,
      long param3,
      float param5,
      float param6,
      @NotNull Color param7,
      boolean param8,
      int param9,
      float param10,
      @NotNull Char2ObjectArrayMap param11,
      @NotNull ObjectArrayList param12,
      @NotNull Font param13,
      @NotNull Font param14,
      @NotNull Object2ObjectOpenHashMap param15
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   public final void Y(
      @NotNull Matrix3x2fStack param1,
      @NotNull String param2,
      float param3,
      float param4,
      @NotNull Color param5,
      boolean param6,
      int param7,
      float param8,
      @NotNull Char2ObjectArrayMap param9,
      @NotNull ObjectArrayList param10,
      @NotNull Font param11,
      long param12,
      @NotNull Font param14,
      float param15,
      @NotNull Object2ObjectOpenHashMap param16
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   public final float l(
      @NotNull String param1,
      @NotNull Char2ObjectArrayMap param2,
      @NotNull ObjectArrayList param3,
      @NotNull Font param4,
      @NotNull Font param5,
      short param6,
      int param7,
      short param8,
      float param9
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   public final void J(byte param1, int param2, @NotNull Object2ObjectOpenHashMap param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   public final float v(
      long var1, @NotNull String var3, @NotNull Char2ObjectArrayMap var4, @NotNull ObjectArrayList var5, @NotNull Font var6, @NotNull Font var7, float var8
   ) {
      var1 = a ^ var1;
      long i = var1 ^ 61434350456137L;
      long l1 = var1 ^ 65151291774717L;
      int j = (int)((var1 ^ 65151291774717L) >>> 32);
      int kx = (int)((var1 ^ 65151291774717L) << 32 >>> 48);
      int l = (int)(l1 << 48 >>> 48);
      long i1 = var1 ^ 59907013686518L;
      Intrinsics.checkNotNullParameter(var3, a<"w">(302, 7938227074618156476L ^ var1));
      Intrinsics.checkNotNullParameter(var4, a<"w">(2801, 5305436355787615844L ^ var1));
      Intrinsics.checkNotNullParameter(var5, a<"w">(13458, 4797276771978596378L ^ var1));
      Intrinsics.checkNotNullParameter(var6, a<"w">(29529, 7767463295846750197L ^ var1));
      Intrinsics.checkNotNullParameter(var7, a<"w">(20895, 4830803089916605716L ^ var1));
      String s = NameProtect.P.r(j, (char)kx, var3, (char)l);
      char[] achar1 = this.w(s, i1).toCharArray();
      Intrinsics.checkNotNullExpressionValue(achar1, a<"w">(17063, 7382972229797914147L ^ var1));
      char[] achar = achar1;
      float fx = 0.0F;
      float f1 = 0.0F;
      int j1 = 0;
      int k1 = achar.length;

      while (j1 < k1) {
         label50: {
            char c0;
            label41: {
               c0 = achar[j1];
               if (var1 >= 0L) {
                  if (c0 != b<"u">(24864, 291611634628785026L ^ var1)) {
                     break label41;
                  }

                  f1 = Math.max(fx, f1);
                  fx = 0.0F;
               }

               if (var1 >= 0L) {
                  break label50;
               }
            }

            o2 o2x = this.G(c0, var4, var5, i, var6, var7);

            label32: {
               try {
                  label30: {
                     f2 = fx;
                     if (var1 > 0L) {
                        o2 = o2x;
                        if (o2x != null) {
                           break label30;
                        }
                     }

                     f3 = 0.0F;
                     break label32;
                  }
               } catch (NumberFormatException numberformatexception) {
                  throw xm.a<"m">(numberformatexception, -2120506801147925605L, var1);
               }

               f3 = o2.y() / var8;
            }

            fx = f2 + f3;
         }

         j1++;
         if (var1 <= 0L) {
            break;
         }
      }

      return Math.max(fx, f1);
   }

   private final int G(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   private final boolean Y(short param1, char[] param2, int param3, int param4, int param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   private final Triple n(char[] param1, int param2, long param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/f3.txt]
   }

   private static final String R(int var0) {
      long i = a ^ 52130552427304L;
      return String.valueOf((char)new Random().nextInt(b<"u">(32135, 5952785269575284438L ^ i), b<"u">(31497, 4494341178511421441L ^ i)));
   }

   private static final ObjectList Y(Object var0) {
      return (ObjectList)(new ObjectArrayList());
   }

   static {
      long l1 = a ^ 51781413651968L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[35];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/f3/2.txt>";
      int k1 = 3675 /* encrypted table #0, raw/blobs/f3/0.txt */;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[35];
                     g = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[76];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/f3/3.txt>";
                     int kx = 2402 /* encrypted table #1, raw/blobs/f3/1.txt */;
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
                                 if (b0 >= kx) {
                                    e = along;
                                    f = new Integer[76];
                                    v = (char)b<"u">(12806, l1 ^ 319365552963374096L);
                                    r = new f3();
                                    k = new Char2IntArrayMap();
                                    k.put((char)b<"u">(15262, 6164268502719579628L ^ l1), 0);
                                    k.put((char)b<"u">(11606, 3424737836450403184L ^ l1), b<"u">(11290, 1272087024562557483L ^ l1));
                                    k.put((char)b<"u">(58, 644037311345655304L ^ l1), b<"u">(18954, 7697991084293469245L ^ l1));
                                    k.put((char)b<"u">(21232, 6662217635269094603L ^ l1), b<"u">(30944, 1576496338144986817L ^ l1));
                                    k.put((char)b<"u">(16200, 3049222119618134335L ^ l1), b<"u">(32416, 6594997020361031867L ^ l1));
                                    k.put((char)b<"u">(5465, 2479343262607436650L ^ l1), b<"u">(11247, 2474611841842140647L ^ l1));
                                    k.put((char)b<"u">(30858, 8854864830725523134L ^ l1), b<"u">(9983, 6422414399184394490L ^ l1));
                                    k.put((char)b<"u">(13598, 4841581275367656221L ^ l1), b<"u">(31730, 3846795785861727691L ^ l1));
                                    k.put((char)b<"u">(6555, 4957989941187733399L ^ l1), b<"u">(13198, 8765662016929058302L ^ l1));
                                    k.put((char)b<"u">(8024, 287504209752154400L ^ l1), b<"u">(8059, 8379295943275766105L ^ l1));
                                    k.put((char)b<"u">(19824, 1830714138926789382L ^ l1), b<"u">(7719, 2485814666555908131L ^ l1));
                                    k.put((char)b<"u">(23468, 1455487260370773382L ^ l1), b<"u">(14868, 2642456822905586736L ^ l1));
                                    k.put((char)b<"u">(15165, 9099914234314081552L ^ l1), b<"u">(26718, 2775128402069919299L ^ l1));
                                    k.put((char)b<"u">(11399, 7432498153955807897L ^ l1), b<"u">(30240, 1370257813421099039L ^ l1));
                                    k.put((char)b<"u">(31248, 2647658791049495653L ^ l1), b<"u">(18978, 8118254611230929976L ^ l1));
                                    k.put((char)b<"u">(21217, 7428537146782166269L ^ l1), b<"u">(28562, 3658014428202242451L ^ l1));
                                    k.put((char)b<"u">(28880, 5945414282677784282L ^ l1), b<"u">(22553, 1642801649959118348L ^ l1));
                                    k.put((char)b<"u">(23941, 4829917897439388566L ^ l1), b<"u">(20546, 1773123158368267873L ^ l1));
                                    k.put((char)b<"u">(3017, 3856063433896981969L ^ l1), b<"u">(19736, 9182169540327289655L ^ l1));
                                    k.put((char)b<"u">(31502, 6313270797021513011L ^ l1), b<"u">(21497, 398427756442627561L ^ l1));
                                    k.put((char)b<"u">(24684, 8569934504080350840L ^ l1), b<"u">(27378, 133598376628983013L ^ l1));
                                    k.put((char)b<"u">(28288, 1311658854553653383L ^ l1), b<"u">(13828, 4218924590690781193L ^ l1));
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "\u00a0\u00be\u0089c\u00cd\u00f2\u009f]\u00bf9\u00b6x.\u00c0b\u00d6";
                                 kx = "\u00a0\u00be\u0089c\u00cd\u00f2\u009f]\u00bf9\u00b6x.\u00c0b\u00d6".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u0083\u00eez\u00be\u00b26T\u00de\u00f8\u00c9\u0093h Nl/ g\u00b1N\u00df6\u0019\u00d2\u008028\u00ec\u00a1\u00ad8\u0095\u00d8\u00b6\\WX\u00a7\u0081\u00f9y\u008d\u0017\u00cb\u001e\u00c7\u00cd*\u0099";
                  k1 = "\u0083\u00eez\u00be\u00b26T\u00de\u00f8\u00c9\u0093h Nl/ g\u00b1N\u00df6\u0019\u00d2\u008028\u00ec\u00a1\u00ad8\u0095\u00d8\u00b6\\WX\u00a7\u0081\u00f9y\u008d\u0017\u00cb\u001e\u00c7\u00cd*\u0099"
                     .length();
                  c0 = 16;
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

      for (int kx = 0; kx < j; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (kx < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++kx];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[i++] = c1;
         }
      }

      return new String(achar, 0, i);
   }

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 1771;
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
            throw new RuntimeException("su/catlean/f3", exception);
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
         throw new RuntimeException("su/catlean/f3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 28892;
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
            throw new RuntimeException("su/catlean/f3", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[i] = kx;
      }

      return f[i];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long j = (Long)var3[1];
      int kx = b(i, j);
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
         throw new RuntimeException("su/catlean/f3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
