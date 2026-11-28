package su.catlean.config;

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
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.SerializationStrategy;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.model._4;
import su.catlean.model.os;
import su.catlean.net.su;

@Serializable
public final class ng {
   @NotNull
   public static final os n;
   @NotNull
   private final String h;
   @NotNull
   private Color p;
   @NotNull
   private Color P;
   @NotNull
   private Color t;
   @NotNull
   private Color f;
   @NotNull
   private Color W;
   @NotNull
   private Color m;
   @NotNull
   private Color i;
   @NotNull
   private Color S;
   @NotNull
   private Color L;
   @NotNull
   private Color I;
   @NotNull
   private Color J;
   @NotNull
   private Color C;
   @JvmField
   @NotNull
   private static final Lazy[] U;
   private static int Q;
   private static final long a = xf.a(-8621388611562226506L, 4301597922204243664L, MethodHandles.lookup().lookupClass()).a(240852207761644L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] g;
   private static final Map j;

   public ng(
      @NotNull String var1,
      @NotNull Color var2,
      @NotNull Color var3,
      @NotNull Color var4,
      @NotNull Color var5,
      @NotNull Color var6,
      @NotNull Color var7,
      @NotNull Color var8,
      @NotNull Color var9,
      @NotNull Color var10,
      @NotNull Color var11,
      @NotNull Color var12,
      long var13,
      @NotNull Color var15
   ) {
      var13 = a ^ var13;
      Intrinsics.checkNotNullParameter(var1, a<"n">(7471, 956827205489390889L ^ var13));
      Intrinsics.checkNotNullParameter(var2, a<"n">(27002, 1975512915190088001L ^ var13));
      Intrinsics.checkNotNullParameter(var3, a<"n">(14335, 7176324797897793531L ^ var13));
      Intrinsics.checkNotNullParameter(var4, a<"n">(18851, 2949084194696012190L ^ var13));
      Intrinsics.checkNotNullParameter(var5, a<"n">(21450, 4974388872008219638L ^ var13));
      Intrinsics.checkNotNullParameter(var6, a<"n">(2699, 2445064809985958578L ^ var13));
      Intrinsics.checkNotNullParameter(var7, a<"n">(21373, 1934029151562808162L ^ var13));
      Intrinsics.checkNotNullParameter(var8, a<"n">(22160, 1575308590338490012L ^ var13));
      Intrinsics.checkNotNullParameter(var9, a<"n">(21949, 5659061305741131143L ^ var13));
      Intrinsics.checkNotNullParameter(var10, a<"n">(32320, 8535047816686409288L ^ var13));
      Intrinsics.checkNotNullParameter(var11, a<"n">(920, 1960148386095262619L ^ var13));
      Intrinsics.checkNotNullParameter(var12, a<"n">(18473, 6931666175116222508L ^ var13));
      Intrinsics.checkNotNullParameter(var15, a<"n">(24087, 199832001432827395L ^ var13));
      super();
      this.h = var1;
      this.p = var2;
      this.P = var3;
      this.t = var4;
      this.f = var5;
      this.W = var6;
      this.m = var7;
      this.i = var8;
      this.S = var9;
      this.L = var10;
      this.I = var11;
      this.J = var12;
      this.C = var15;
   }

   @NotNull
   public final String X() {
      return this.h;
   }

   @NotNull
   public final Color y() {
      return this.p;
   }

   public final void l(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450347323455364295L ^ var1));
      this.p = var3;
   }

   @NotNull
   public final Color h() {
      return this.P;
   }

   public final void U(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"n">(16389, 8450307130085030162L ^ var2));
      this.P = var1;
   }

   @NotNull
   public final Color J() {
      return this.t;
   }

   public final void y(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"n">(16389, 8450432058300632917L ^ var2));
      this.t = var1;
   }

   @NotNull
   public final Color z() {
      return this.f;
   }

   public final void X(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450426517432788117L ^ var1));
      this.f = var3;
   }

   @NotNull
   public final Color m() {
      return this.W;
   }

   public final void c(short var1, int var2, short var3, @NotNull Color var4) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"n">(4025, 6196187559520014519L ^ ix));
      this.W = var4;
   }

   @NotNull
   public final Color T() {
      return this.m;
   }

   public final void h(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450355756721953332L ^ var1));
      this.m = var3;
   }

   @NotNull
   public final Color P() {
      return this.i;
   }

   public final void B(int var1, @NotNull Color var2, byte var3, int var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 56 >>> 32 | (long)var4 << 40 >>> 40) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"n">(16389, 8450412708608942494L ^ ix));
      this.i = var2;
   }

   @NotNull
   public final Color c() {
      return this.S;
   }

   public final void j(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450438139999291080L ^ var1));
      this.S = var3;
   }

   @NotNull
   public final Color D() {
      return this.L;
   }

   public final void H(@NotNull Color var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"n">(16389, 8450321005841064050L ^ var2));
      this.L = var1;
   }

   @NotNull
   public final Color G() {
      return this.I;
   }

   public final void S(long var1, @NotNull Color var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450389267959635698L ^ var1));
      this.I = var3;
   }

   @NotNull
   public final Color l() {
      return this.J;
   }

   public final void M(int var1, char var2, @NotNull Color var3, short var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var3, a<"n">(16389, 8450411762248268830L ^ ix));
      this.J = var3;
   }

   @NotNull
   public final Color N() {
      return this.C;
   }

   public final void Q(int var1, int var2, int var3, @NotNull Color var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, a<"n">(16389, 8450368085461880160L ^ ix));
      this.C = var4;
   }

   @NotNull
   public final String K() {
      return this.h;
   }

   @NotNull
   public final Color e() {
      return this.p;
   }

   @NotNull
   public final Color f() {
      return this.P;
   }

   @NotNull
   public final Color r() {
      return this.t;
   }

   @NotNull
   public final Color b() {
      return this.f;
   }

   @NotNull
   public final Color g() {
      return this.W;
   }

   @NotNull
   public final Color n() {
      return this.m;
   }

   @NotNull
   public final Color v() {
      return this.i;
   }

   @NotNull
   public final Color x() {
      return this.S;
   }

   @NotNull
   public final Color C() {
      return this.L;
   }

   @NotNull
   public final Color V() {
      return this.I;
   }

   @NotNull
   public final Color B() {
      return this.J;
   }

   @NotNull
   public final Color k() {
      return this.C;
   }

   @NotNull
   public final ng j(
      @NotNull String var1,
      int var2,
      @NotNull Color var3,
      @NotNull Color var4,
      @NotNull Color var5,
      @NotNull Color var6,
      @NotNull Color var7,
      short var8,
      @NotNull Color var9,
      @NotNull Color var10,
      @NotNull Color var11,
      @NotNull Color var12,
      @NotNull Color var13,
      @NotNull Color var14,
      @NotNull Color var15,
      int var16
   ) {
      long ix = ((long)var2 << 32 | (long)var8 << 48 >>> 32 | (long)var16 << 48 >>> 48) ^ a;
      long jx = ix ^ 92224119596897L;
      Intrinsics.checkNotNullParameter(var1, a<"n">(603, 7947961635024501148L ^ ix));
      Intrinsics.checkNotNullParameter(var3, a<"n">(5301, 3346552496030347110L ^ ix));
      Intrinsics.checkNotNullParameter(var4, a<"n">(16484, 9101842205457202048L ^ ix));
      Intrinsics.checkNotNullParameter(var5, a<"n">(22150, 1388173004567424327L ^ ix));
      Intrinsics.checkNotNullParameter(var6, a<"n">(29381, 2051224921751161098L ^ ix));
      Intrinsics.checkNotNullParameter(var7, a<"n">(3201, 1482482475339151215L ^ ix));
      Intrinsics.checkNotNullParameter(var9, a<"n">(13117, 6280647790528710888L ^ ix));
      Intrinsics.checkNotNullParameter(var10, a<"n">(28270, 5130711236356478382L ^ ix));
      Intrinsics.checkNotNullParameter(var11, a<"n">(19793, 6580271828698838675L ^ ix));
      Intrinsics.checkNotNullParameter(var12, a<"n">(27876, 8004097991700125503L ^ ix));
      Intrinsics.checkNotNullParameter(var13, a<"n">(15606, 7386980047754938155L ^ ix));
      Intrinsics.checkNotNullParameter(var14, a<"n">(18987, 8653460281910800878L ^ ix));
      Intrinsics.checkNotNullParameter(var15, a<"n">(22160, 540696430144302451L ^ ix));
      return new ng(var1, var3, var4, var5, var6, var7, var9, var10, var11, var12, var13, var14, jx, var15);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ng.txt]
   public static ng A(
      byte var0,
      ng var1,
      String var2,
      Color var3,
      Color var4,
      int var5,
      Color var6,
      Color var7,
      int var8,
      Color var9,
      Color var10,
      Color var11,
      Color var12,
      Color var13,
      Color var14,
      Color var15,
      Color var16,
      int var17,
      Object var18
   ) {
      long ix = ((long)var0 << 56 | (long)var5 << 32 >>> 8 | (long)var8 << 40 >>> 40) ^ a;
      long l1 = ix ^ 137596652718678L;
      int jx = (int)((ix ^ 137596652718678L) >>> 32);
      int k = (int)((ix ^ 137596652718678L) << 32 >>> 48);
      int l = (int)(l1 << 48 >>> 48);
      int i1 = xm.a<"m">(-6255084093857205282L, ix);

      int k1;
      label281: {
         label280: {
            try {
               k1 = var17 & 1;
               if (i1 == 0) {
                  break label281;
               }

               if (k1 == 0) {
                  break label280;
               }
            } catch (NumberFormatException numberformatexception21) {
               throw xm.a<"m">(numberformatexception21, -6210984321263261105L, ix);
            }

            var2 = var1.h;
         }

         k1 = var17 & 2;
      }

      label272: {
         label271: {
            label270: {
               try {
                  j1 = i1;
                  if (var8 <= 0) {
                     break label272;
                  }

                  if (i1 == 0) {
                     break label271;
                  }

                  if (k1 == 0) {
                     break label270;
                  }
               } catch (NumberFormatException numberformatexception20) {
                  throw xm.a<"m">(numberformatexception20, -6210984321263261105L, ix);
               }

               var3 = var1.p;
            }

            k1 = var17 & 4;
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception9) {
            throw xm.a<"m">(numberformatexception9, -6210984321263261105L, ix);
         }
      }

      label259: {
         label258: {
            label257: {
               try {
                  if (var5 <= 0) {
                     break label259;
                  }

                  if (j1 == 0) {
                     break label258;
                  }

                  if (k1 == 0) {
                     break label257;
                  }
               } catch (NumberFormatException numberformatexception19) {
                  throw xm.a<"m">(numberformatexception19, -6210984321263261105L, ix);
               }

               var4 = var1.P;
            }

            k1 = var17 & b<"m">(27030, 782275531980702453L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception8) {
            throw xm.a<"m">(numberformatexception8, -6210984321263261105L, ix);
         }
      }

      label246: {
         label245: {
            label244: {
               try {
                  if (var8 < 0) {
                     break label246;
                  }

                  if (j1 == 0) {
                     break label245;
                  }

                  if (k1 == 0) {
                     break label244;
                  }
               } catch (NumberFormatException numberformatexception18) {
                  throw xm.a<"m">(numberformatexception18, -6210984321263261105L, ix);
               }

               var6 = var1.t;
            }

            k1 = var17 & b<"m">(9757, 3970648870172118369L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception7) {
            throw xm.a<"m">(numberformatexception7, -6210984321263261105L, ix);
         }
      }

      label233: {
         label232: {
            label231: {
               try {
                  if (var5 < 0) {
                     break label233;
                  }

                  if (j1 == 0) {
                     break label232;
                  }

                  if (k1 == 0) {
                     break label231;
                  }
               } catch (NumberFormatException numberformatexception17) {
                  throw xm.a<"m">(numberformatexception17, -6210984321263261105L, ix);
               }

               var7 = var1.f;
            }

            k1 = var17 & b<"m">(464, 8737279377682066103L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception6) {
            throw xm.a<"m">(numberformatexception6, -6210984321263261105L, ix);
         }
      }

      label220: {
         label219: {
            label218: {
               try {
                  if (var0 < 0) {
                     break label220;
                  }

                  if (j1 == 0) {
                     break label219;
                  }

                  if (k1 == 0) {
                     break label218;
                  }
               } catch (NumberFormatException numberformatexception16) {
                  throw xm.a<"m">(numberformatexception16, -6210984321263261105L, ix);
               }

               var9 = var1.W;
            }

            k1 = var17 & b<"m">(11954, 6205294038675441114L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception5) {
            throw xm.a<"m">(numberformatexception5, -6210984321263261105L, ix);
         }
      }

      label207: {
         label206: {
            label205: {
               try {
                  if (var0 < 0) {
                     break label207;
                  }

                  if (j1 == 0) {
                     break label206;
                  }

                  if (k1 == 0) {
                     break label205;
                  }
               } catch (NumberFormatException numberformatexception15) {
                  throw xm.a<"m">(numberformatexception15, -6210984321263261105L, ix);
               }

               var10 = var1.m;
            }

            k1 = var17 & b<"m">(9751, 1061931010365803897L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception4) {
            throw xm.a<"m">(numberformatexception4, -6210984321263261105L, ix);
         }
      }

      label194: {
         label193: {
            label192: {
               try {
                  if (var0 < 0) {
                     break label194;
                  }

                  if (j1 == 0) {
                     break label193;
                  }

                  if (k1 == 0) {
                     break label192;
                  }
               } catch (NumberFormatException numberformatexception14) {
                  throw xm.a<"m">(numberformatexception14, -6210984321263261105L, ix);
               }

               var11 = var1.i;
            }

            k1 = var17 & b<"m">(13301, 1730555089405892750L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception3) {
            throw xm.a<"m">(numberformatexception3, -6210984321263261105L, ix);
         }
      }

      label181: {
         label180: {
            label179: {
               try {
                  if (var0 < 0) {
                     break label181;
                  }

                  if (j1 == 0) {
                     break label180;
                  }

                  if (k1 == 0) {
                     break label179;
                  }
               } catch (NumberFormatException numberformatexception13) {
                  throw xm.a<"m">(numberformatexception13, -6210984321263261105L, ix);
               }

               var12 = var1.S;
            }

            k1 = var17 & b<"m">(18168, 3501163273421237661L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception2) {
            throw xm.a<"m">(numberformatexception2, -6210984321263261105L, ix);
         }
      }

      label168: {
         label167: {
            label166: {
               try {
                  if (var5 < 0) {
                     break label168;
                  }

                  if (j1 == 0) {
                     break label167;
                  }

                  if (k1 == 0) {
                     break label166;
                  }
               } catch (NumberFormatException numberformatexception12) {
                  throw xm.a<"m">(numberformatexception12, -6210984321263261105L, ix);
               }

               var13 = var1.L;
            }

            k1 = var17 & b<"m">(28634, 7954154847667094699L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception1) {
            throw xm.a<"m">(numberformatexception1, -6210984321263261105L, ix);
         }
      }

      label155: {
         label154: {
            label153: {
               try {
                  if (var0 < 0) {
                     break label155;
                  }

                  if (j1 == 0) {
                     break label154;
                  }

                  if (k1 == 0) {
                     break label153;
                  }
               } catch (NumberFormatException numberformatexception11) {
                  throw xm.a<"m">(numberformatexception11, -6210984321263261105L, ix);
               }

               var14 = var1.I;
            }

            k1 = var17 & b<"m">(21982, 7857654611724943038L ^ ix);
         }

         try {
            j1 = i1;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -6210984321263261105L, ix);
         }
      }

      label142: {
         label141: {
            try {
               if (j1 == 0) {
                  break label142;
               }

               if (k1 == 0) {
                  break label141;
               }
            } catch (NumberFormatException numberformatexception10) {
               throw xm.a<"m">(numberformatexception10, -6210984321263261105L, ix);
            }

            var15 = var1.J;
         }

         k1 = var17 & b<"m">(3176, 7738384269001418523L ^ ix);
      }

      if (k1 != 0) {
         var16 = var1.C;
      }

      return var1.j(var2, jx, var3, var4, var6, var7, var9, (short)k, var10, var11, var12, var13, var14, var15, var16, l);
   }

   @NotNull
   @Override
   public String toString() {
      long ix = a ^ 131315529982140L;
      Color color = this.C;
      Color color1 = this.J;
      Color color2 = this.I;
      Color color3 = this.L;
      Color color4 = this.S;
      Color color5 = this.i;
      Color color6 = this.m;
      Color color7 = this.W;
      Color color8 = this.f;
      Color color9 = this.t;
      Color color10 = this.P;
      Color color11 = this.p;
      String s = this.h;
      return a<"n">(25087, 2523605489833908409L ^ ix)
         + s
         + a<"n">(6319, 528927239782523387L ^ ix)
         + color11
         + a<"n">(19341, 2760942177816556238L ^ ix)
         + color10
         + a<"n">(17827, 9065740610833857761L ^ ix)
         + color9
         + a<"n">(17812, 5264854060913900746L ^ ix)
         + color8
         + a<"n">(14932, 7030005183378014997L ^ ix)
         + color7
         + a<"n">(3430, 66644180496938018L ^ ix)
         + color6
         + a<"n">(13382, 7280681724936506652L ^ ix)
         + color5
         + a<"n">(2569, 2894720371685684067L ^ ix)
         + color4
         + a<"n">(28815, 3877677943955491267L ^ ix)
         + color3
         + a<"n">(22476, 8079733528283295379L ^ ix)
         + color2
         + a<"n">(796, 3183858543663839818L ^ ix)
         + color1
         + a<"n">(2295, 7293108021058531762L ^ ix)
         + color
         + ")";
   }

   @Override
   public int hashCode() {
      long ix = a ^ 60393796005283L;
      int k = this.h.hashCode();
      k = k * b<"m">(10524, 8569934743807718145L ^ ix) + this.p.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.P.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.t.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.f.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.W.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.m.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.i.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.S.hashCode();
      int l = xm.a<"m">(1751074215965967010L, ix);
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.L.hashCode();
      int jx = l;
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.I.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.J.hashCode();
      k = k * b<"m">(13296, 9022676309624285665L ^ ix) + this.C.hashCode();

      try {
         if (xm.a<"m">(1789431290696019662L, ix) == 0) {
            xm.a<"m">(++jx, 1781418473078237691L, ix);
         }

         return k;
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 1779568616251562803L, ix);
      }
   }

   @Override
   public boolean equals(@Nullable Object param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ng.txt]
   }

   @JvmStatic
   public static final void F(ng var0, CompositeEncoder var1, SerialDescriptor var2, long var3) {
      var3 = a ^ var3;
      Lazy[] alazy = U;
      int k = xm.a<"m">(2479612004709529734L, var3);
      var1.encodeStringElement(var2, 0, var0.h);
      var1.encodeSerializableElement(var2, 1, (SerializationStrategy<? super Color>)alazy[1].getValue(), var0.p);
      var1.encodeSerializableElement(var2, 2, (SerializationStrategy<? super Color>)alazy[2].getValue(), var0.P);
      var1.encodeSerializableElement(var2, 3, (SerializationStrategy<? super Color>)alazy[3].getValue(), var0.t);
      var1.encodeSerializableElement(var2, 4, (SerializationStrategy<? super Color>)alazy[4].getValue(), var0.f);
      int ix = k;
      var1.encodeSerializableElement(var2, 5, (SerializationStrategy<? super Color>)alazy[5].getValue(), var0.W);
      var1.encodeSerializableElement(
         var2,
         b<"m">(24339, 8722368640952483633L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(17042, 3531068856043348643L ^ var3)].getValue(),
         var0.m
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(882, 4170966796956132161L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(25054, 5751635760993731065L ^ var3)].getValue(),
         var0.i
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(12571, 2465151179843195195L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(27030, 782237243430406573L ^ var3)].getValue(),
         var0.S
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(2408, 2327360102381545801L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(2734, 2736493213523208836L ^ var3)].getValue(),
         var0.L
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(20903, 3260593054344950145L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(27484, 4310940328036666228L ^ var3)].getValue(),
         var0.I
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(4895, 7636101658786853690L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(26128, 828720383574705698L ^ var3)].getValue(),
         var0.J
      );
      var1.encodeSerializableElement(
         var2,
         b<"m">(25053, 8117472753656234471L ^ var3),
         (SerializationStrategy<? super Color>)alazy[b<"m">(2776, 89987381649533668L ^ var3)].getValue(),
         var0.C
      );
      if (ix == 0) {
         int jx = xm.a<"m">(2517827772871185642L, var3);
         xm.a<"m">(++jx, 2451445920001927953L, var3);
      }
   }

   public ng(
      int var1,
      String var2,
      Color var3,
      Color var4,
      Color var5,
      Color var6,
      Color var7,
      Color var8,
      Color var9,
      Color var10,
      Color var11,
      Color var12,
      Color var13,
      Color var14,
      SerializationConstructorMarker var15,
      long var16
   ) {
      var16 = a ^ var16;
      if (b<"m">(26894, 8249207957519337563L ^ var16) != (b<"m">(2106, 1265607851437320556L ^ var16) & var1)) {
         PluginExceptionsKt.throwMissingFieldException(var1, b<"m">(2106, 1265607851437320556L ^ var16), sn.Q.getDescriptor());
      }

      super();
      this.h = var2;
      this.p = var3;
      this.P = var4;
      this.t = var5;
      this.f = var6;
      this.W = var7;
      this.m = var8;
      this.i = var9;
      this.S = var10;
      this.L = var11;
      this.I = var12;
      this.J = var13;
      this.C = var14;
   }

   private static final KSerializer U() {
      long ix = a ^ 53607655754686L;
      long i1 = ix ^ 123449758823301L;
      int jx = (int)((ix ^ 123449758823301L) >>> 32);
      int k = (int)((ix ^ 123449758823301L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer i() {
      long ix = a ^ 14518373771359L;
      long i1 = ix ^ 85432012378212L;
      int jx = (int)((ix ^ 85432012378212L) >>> 32);
      int k = (int)((ix ^ 85432012378212L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer a() {
      long ix = a ^ 45387669987448L;
      long i1 = ix ^ 116276604213315L;
      int jx = (int)((ix ^ 116276604213315L) >>> 32);
      int k = (int)((ix ^ 116276604213315L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer w() {
      long ix = a ^ 90911599153826L;
      long i1 = ix ^ 19964682578585L;
      int jx = (int)((ix ^ 19964682578585L) >>> 32);
      int k = (int)((ix ^ 19964682578585L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer p() {
      long ix = a ^ 92451986181291L;
      long i1 = ix ^ 22620611900560L;
      int jx = (int)((ix ^ 22620611900560L) >>> 32);
      int k = (int)((ix ^ 22620611900560L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer A() {
      long ix = a ^ 133368181251993L;
      long i1 = ix ^ 63545405581218L;
      int jx = (int)((ix ^ 63545405581218L) >>> 32);
      int k = (int)((ix ^ 63545405581218L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer j() {
      long ix = a ^ 106861634258187L;
      long i1 = ix ^ 37073277091120L;
      int jx = (int)((ix ^ 37073277091120L) >>> 32);
      int k = (int)((ix ^ 37073277091120L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer F() {
      long ix = a ^ 58127204984092L;
      long i1 = ix ^ 127932733676839L;
      int jx = (int)((ix ^ 127932733676839L) >>> 32);
      int k = (int)((ix ^ 127932733676839L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer q() {
      long ix = a ^ 76171094033028L;
      long i1 = ix ^ 6328990988991L;
      int jx = (int)((ix ^ 6328990988991L) >>> 32);
      int k = (int)((ix ^ 6328990988991L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer Z() {
      long ix = a ^ 138240684741535L;
      long i1 = ix ^ 67335568927652L;
      int jx = (int)((ix ^ 67335568927652L) >>> 32);
      int k = (int)((ix ^ 67335568927652L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer s() {
      long ix = a ^ 75957119489055L;
      long i1 = ix ^ 6125821029412L;
      int jx = (int)((ix ^ 6125821029412L) >>> 32);
      int k = (int)((ix ^ 6125821029412L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   private static final KSerializer O() {
      long ix = a ^ 17047431863603L;
      long i1 = ix ^ 86888402396424L;
      int jx = (int)((ix ^ 86888402396424L) >>> 32);
      int k = (int)((ix ^ 86888402396424L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return new _4(jx, (short)k, (char)l);
   }

   public static final Lazy[] u() {
      return U;
   }

   static {
      long l1 = a ^ 117529291597103L;
      xm.a<"m">(32, -3392478440467209645L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[41];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ng/2.txt>";
      int k1 = 5284 /* encrypted table #0, raw/blobs/ng/0.txt */;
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
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[41];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[28];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ng/3.txt>";
                     int k = 886 /* encrypted table #1, raw/blobs/ng/1.txt */;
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
                                    e = along;
                                    g = new Integer[28];
                                    n = new os(null);
                                    Lazy[] alazy = new Lazy[b<"m">(18234, 480121611362489772L ^ l1)];
                                    alazy[0] = null;
                                    alazy[1] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::U);
                                    alazy[2] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::i);
                                    alazy[3] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::a);
                                    alazy[4] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::w);
                                    alazy[5] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::p);
                                    alazy[b<"m">(17042, 3531091628816748555L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::A);
                                    alazy[b<"m">(25054, 5751658619664200529L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::j);
                                    alazy[b<"m">(27030, 782225466446772997L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::F);
                                    alazy[b<"m">(2734, 2736481437611169836L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::q);
                                    alazy[b<"m">(27484, 4310960969868835292L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::Z);
                                    alazy[b<"m">(26128, 828699192523912330L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::s);
                                    alazy[b<"m">(2776, 89973319036442700L ^ l1)] = LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, ng::O);
                                    U = alazy;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "0\u00b9kV\u00f2\u008f\u00f4\"\u00dc\u00db\u00dcn\u00c7n\u00bf\u0004";
                                 k = "0\u00b9kV\u00f2\u008f\u00f4\"\u00dc\u00db\u00dcn\u00c7n\u00bf\u0004".length();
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
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "z\u00f2\u0007\u00fe;\u00e6\u00b9\u0011\u00d9\u00ab\r\u0001\u00ea\u00b8\u00056\u00b2\u00c3\u0087\u008b\u0094\u00b9\u00b60xei.\u0080\u00ff\u00cd\u00d0 Z\u00fdM2]!\u00f3\u007f\u008d\">-Je\u00d3\u00cd,\u00fb\u0092\u00d3d/\r\u0016\u00cd';\u00a6e*\u0081\u000b";
                  k1 = "z\u00f2\u0007\u00fe;\u00e6\u00b9\u0011\u00d9\u00ab\r\u0001\u00ea\u00b8\u00056\u00b2\u00c3\u0087\u008b\u0094\u00b9\u00b60xei.\u0080\u00ff\u00cd\u00d0 Z\u00fdM2]!\u00f3\u007f\u008d\">-Je\u00d3\u00cd,\u00fb\u0092\u00d3d/\r\u0016\u00cd';\u00a6e*\u0081\u000b"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void H(int var0) {
      Q = var0;
   }

   public static int S() {
      return Q;
   }

   public static int Q() {
      int ix = S();

      try {
         return ix == 0 ? 83 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11599;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])d.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ng", exception);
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
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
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
         throw new RuntimeException("su/catlean/ng" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 17163;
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
         long jx = e[ix];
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
            throw new RuntimeException("su/catlean/ng", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         g[ix] = k;
      }

      return g[ix];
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
         throw new RuntimeException("su/catlean/ng" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
