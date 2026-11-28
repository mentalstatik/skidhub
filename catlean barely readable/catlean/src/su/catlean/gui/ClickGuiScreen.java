package su.catlean.gui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.gui.widget.ModulePanel;
import su.catlean.model.ch;
import su.catlean.model.fc;

public final class ClickGuiScreen extends Screen {
   @NotNull
   public static final ClickGuiScreen C;
   private static boolean D;
   @NotNull
   private static final List X;
   @Nullable
   private static wp J;
   @NotNull
   private static ch T;
   @NotNull
   private static ch m;
   private static boolean u;
   private static boolean G;
   private static int z;
   private static int t;
   private static String[] w;
   private static final long a = xf.a(-7570458407329130567L, 2506978004526701676L, MethodHandles.lookup().lookupClass()).a(226079621422687L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map g;

   private ClickGuiScreen(byte var1, long var2) {
      long i = ((long)var1 << 56 | var2 << 8 >>> 8) ^ a;
      super(Component.nullToEmpty(a<"x">(1182, 6245143206301362145L ^ i)));
   }

   public final boolean P() {
      return D;
   }

   public final void q(boolean var1) {
      D = var1;
   }

   @Nullable
   public final wp b() {
      return J;
   }

   public final void M(@Nullable wp var1) {
      J = var1;
   }

   public void extractRenderState(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long i = a ^ 50839567580665L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(27735, 3521015828348316800L ^ i));
      z = var2;
      t = var3;
   }

   public final void r(long param1, @NotNull GuiGraphicsExtractor param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public void tick() {
      long i = a ^ 78207853672636L;
      long j = i ^ 40579789568592L;
      boolean flag9 = xm.a<"m">(-2434559248724331427L, i);
      super.tick();
      boolean flag = flag9;

      try {
         if (J != null) {
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2395843719661394625L, i);
      }

      label144: {
         label148: {
            try {
               flag9 = qo.a(j, b<"g">(2396, 544884779198166856L ^ i));
               if (!flag) {
                  break label144;
               }

               if (!flag9) {
                  break label148;
               }
            } catch (NumberFormatException numberformatexception7) {
               throw xm.a<"m">(numberformatexception7, -2395843719661394625L, i);
            }

            Iterable iterable = X;
            boolean flag1 = false;

            for (Object object : iterable) {
               ModulePanel ffxx = (ModulePanel)object;
               boolean flag2 = false;

               try {
                  ffxx.m(ffxx.v() - b<"g">(3036, 4651916350270322123L ^ i));
                  if (!flag || !flag) {
                     break;
                  }
               } catch (NumberFormatException numberformatexception6) {
                  throw xm.a<"m">(numberformatexception6, -2395843719661394625L, i);
               }
            }
         }

         flag9 = qo.a(j, b<"g">(5733, 5789810237690488944L ^ i));
      }

      label123: {
         label150: {
            try {
               if (!flag) {
                  break label123;
               }

               if (!flag9) {
                  break label150;
               }
            } catch (NumberFormatException numberformatexception5) {
               throw xm.a<"m">(numberformatexception5, -2395843719661394625L, i);
            }

            Iterable iterable1 = X;
            boolean flag3 = false;

            for (Object object1 : iterable1) {
               ModulePanel ffx = (ModulePanel)object1;
               boolean flag6 = false;

               try {
                  ffx.m(ffx.v() + b<"g">(32100, 1542603722894263158L ^ i));
                  if (!flag || !flag) {
                     break;
                  }
               } catch (NumberFormatException numberformatexception4) {
                  throw xm.a<"m">(numberformatexception4, -2395843719661394625L, i);
               }
            }
         }

         flag9 = qo.a(j, b<"g">(5116, 8950438119770861037L ^ i));
      }

      label102: {
         label152: {
            try {
               if (!flag) {
                  break label102;
               }

               if (!flag9) {
                  break label152;
               }
            } catch (NumberFormatException numberformatexception3) {
               throw xm.a<"m">(numberformatexception3, -2395843719661394625L, i);
            }

            Iterable iterable2 = X;
            boolean flag4 = false;

            for (Object object2 : iterable2) {
               ModulePanel ffxxx = (ModulePanel)object2;
               boolean flag7 = false;

               try {
                  ffxxx.W(ffxxx.w() - b<"g">(32100, 1542603722894263158L ^ i));
                  if (!flag || !flag) {
                     break;
                  }
               } catch (NumberFormatException numberformatexception2) {
                  throw xm.a<"m">(numberformatexception2, -2395843719661394625L, i);
               }
            }
         }

         flag9 = qo.a(j, b<"g">(6853, 501839696577930454L ^ i));
      }

      if (flag9) {
         Iterable iterable3 = X;
         boolean flag5 = false;

         for (Object object3 : iterable3) {
            ModulePanel ff = (ModulePanel)object3;
            boolean flag8 = false;

            try {
               ff.W(ff.w() + b<"g">(32100, 1542603722894263158L ^ i));
               if (!flag || !flag) {
                  break;
               }
            } catch (NumberFormatException numberformatexception1) {
               throw xm.a<"m">(numberformatexception1, -2395843719661394625L, i);
            }
         }
      }
   }

   private final void N(int param1, int param2, int param3, SubCategory param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public final void r(@NotNull Module var1, long var2) {
      var2 = a ^ var2;
      boolean flag5 = xm.a<"m">(-1353196878905815520L, var2);
      Intrinsics.checkNotNullParameter(var1, a<"x">(2306, 2452203915980111605L ^ var2));
      Iterable iterable = X;
      boolean flag = flag5;
      boolean flag1 = false;
      Iterator iterator = iterable.iterator();

      label74:
      while (true) {
         flag5 = iterator.hasNext();

         label71:
         while (flag5) {
            Object object = iterator.next();
            ModulePanel ff = (ModulePanel)object;
            boolean flag2 = false;
            Iterable iterable1 = ff.b();
            boolean flag3 = false;
            flag5 = flag;

            label68:
            while (true) {
               if (flag5) {
                  return;
               }

               Iterator iterator1 = iterable1.iterator();

               while (true) {
                  if (!iterator1.hasNext()) {
                     break label68;
                  }

                  Object object1 = iterator1.next();
                  SettingRow w3 = (SettingRow)object1;
                  boolean flag4 = false;

                  label63: {
                     label82: {
                        try {
                           flag5 = flag;
                           if (var2 <= 0L) {
                              break label63;
                           }

                           if (flag) {
                              break label82;
                           }

                           flag5 = Intrinsics.areEqual(w3.n(), var1);
                           if (flag) {
                              continue label71;
                           }
                        } catch (NumberFormatException numberformatexception1) {
                           throw xm.a<"m">(numberformatexception1, -1394881005319792805L, var2);
                        }

                        if (var2 <= 0L) {
                           break;
                        }

                        try {
                           if (flag5) {
                              ff.t(w3);
                           }
                        } catch (NumberFormatException numberformatexception) {
                           throw xm.a<"m">(numberformatexception, -1394881005319792805L, var2);
                        }
                     }

                     flag5 = flag;
                  }

                  if (flag5) {
                     break label68;
                  }
               }
            }

            flag5 = flag;
            if (var2 >= 0L) {
               if (!flag) {
                  continue label74;
               }
               break;
            }
         }

         if (var2 >= 0L) {
         }
         break;
      }
   }

   public final void J(@NotNull Module var1, long var2) {
      var2 = a ^ var2;
      long i1 = var2 ^ 68500708601447L;
      int i = (int)((var2 ^ 68500708601447L) >>> 32);
      int j = (int)((var2 ^ 68500708601447L) << 32 >>> 48);
      int k = (int)(i1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var1, a<"x">(19215, 1876704967500897333L ^ var2));
      this.N(i, j, k, var1.Z());
      tf tf = tf.a;
      int l = b<"g">(25090, 7148582804275613365L ^ var2);
      boolean flag = false;
      tf.r().execute(new fc(l, var1));
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseClicked(@NotNull MouseButtonEvent param1, boolean param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public boolean mouseReleased(@NotNull MouseButtonEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public boolean keyPressed(@NotNull KeyEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public boolean charTyped(@NotNull CharacterEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public boolean mouseScrolled(double param1, double param3, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ClickGuiScreen.txt]
   }

   public void onClose() {
      long i = a ^ 96771266162031L;
      long j = i ^ 106679155807749L;
      boolean flag3 = xm.a<"m">(5468964657786216846L, i);
      Iterable iterable = X;
      boolean flag1 = false;
      boolean flag = flag3;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            ModulePanel ff = (ModulePanel)object;
            boolean flag2 = false;

            try {
               ff.l(j);
               if (!flag) {
                  break;
               }

               if (flag) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 5409773091186077932L, i);
            }
         }

         D = false;
         u = true;
         G = false;
         break;
      }
   }

   public void extractBackground(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long i = a ^ 100117044214386L;
      Intrinsics.checkNotNullParameter(var1, a<"x">(29509, 9003781697448621085L ^ i));
   }

   public static final List l() {
      return X;
   }

   static {
      long l2 = a ^ 23536511065511L;
      int i3 = (int)((l2 ^ 34220871495120L) >>> 48);
      long j3 = (l2 ^ 34220871495120L) << 16 >>> 16;
      int k3 = (int)((l2 ^ 18718495007979L) >>> 56);
      long l3 = (l2 ^ 18718495007979L) << 8 >>> 8;
      long i4 = l2 ^ 13718047921760L;
      String[] astring1 = new String[2];
      xm.a<"m">(astring1, 8873279804817943335L, l2);
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i2 = 1; i2 < 8; i2++) {
         abyte5[i2] = (byte)(l2 << i2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[15];
      int j2 = 0;
      String s2 = "<encrypted string table #1 — raw/blobs/ClickGuiScreen/1.txt>";
      int k2 = 2327 /* encrypted table #0, raw/blobs/ClickGuiScreen/0.txt */;
      char c0 = 256;
      int l4 = -1;

      label96:
      while (true) {
         String s3 = s2.substring(++l4, l4 + c0);
         int l5 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (l5) {
               case 0:
                  astring[j2++] = s4;
                  if ((l4 += c0) >= k2) {
                     b = astring;
                     c = new String[15];
                     g = new HashMap(13);
                     Cipher cipher1;
                     Cipher cipher4 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(l2 << i1 * 8 >>> 56);
                     }

                     cipher4.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[7];
                     int j1 = 0;
                     String s1 = "$o\u00b9\u009e\bQy\u0001H)k.\u0081\u001b\u00cb\u00c0*\u0092\u0018\u008a\u0000\u00b1'\u00bc\u00e0*\u00cc\u000f-;\u00e2)\r\u00fdo\u001bV\u00b8\u00e3l";
                     int k1 = "$o\u00b9\u009e\bQy\u0001H)k.\u0081\u001b\u00cb\u00c0*\u0092\u0018\u008a\u0000\u00b1'\u00bc\u00e0*\u00cc\u000f-;\u00e2)\r\u00fdo\u001bV\u00b8\u00e3l"
                        .length();
                     byte b1 = 0;

                     label78:
                     while (true) {
                        l5 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(l5, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        l5 = j1++;
                        long j5 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b3 = -1;

                        while (true) {
                           long l1 = j5;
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
                           long k5 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b3) {
                              case 0:
                                 along2[l5] = k5;
                                 if (b1 >= k1) {
                                    e = along1;
                                    f = new Integer[7];
                                    Cipher cipher;
                                    Cipher cipher5 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(l2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int i = 1; i < 8; i++) {
                                       abyte5[i] = (byte)(l2 << i * 8 >>> 56);
                                    }

                                    cipher5.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[2];
                                    int j = 0;
                                    String s = "\u0093\u0004\u00dfB}\u0011\u0088\u009fA\u00a4\u0087-_E\u00f82";
                                    int k = "\u0093\u0004\u00dfB}\u0011\u0088\u009fA\u00a4\u0087-_E\u00f82".length();
                                    byte b0 = 0;

                                    do {
                                       int i5 = b0;
                                       b0 += 8;
                                       byte[] abyte = s.substring(i5, b0).getBytes("ISO-8859-1");
                                       i5 = j++;
                                       long l = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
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
                                       k5 = (abyte1[0] & 255L) << 56
                                          | (abyte1[1] & 255L) << 48
                                          | (abyte1[2] & 255L) << 40
                                          | (abyte1[3] & 255L) << 32
                                          | (abyte1[4] & 255L) << 24
                                          | (abyte1[5] & 255L) << 16
                                          | (abyte1[6] & 255L) << 8
                                          | abyte1[7] & 255L;
                                       byte b4 = -1;
                                       along[i5] = k5;
                                    } while (b0 < k);

                                    C = new ClickGuiScreen((byte)k3, l3);
                                    D = true;
                                    Iterable iterable = cb.Y.Y();
                                    boolean flag = false;
                                    var arraylist = new ArrayList(CollectionsKt.collectionSizeOrDefault(iterable, b<"g">(32100, 1542552831460468333L ^ l2)));
                                    boolean flag1 = false;
                                    int j4 = 0;

                                    for (Object object : iterable) {
                                       int k4 = j4++;

                                       try {
                                          if (k4 < 0) {
                                             CollectionsKt.throwIndexOverflow();
                                          }
                                       } catch (NumberFormatException numberformatexception) {
                                          throw xm.a<"m">(numberformatexception, 8924747554265808932L, l2);
                                       }

                                       Category category = (Category)object;
                                       boolean flag2 = false;
                                       arraylist.add(new ModulePanel(category, (char)i3, j3, k4));
                                    }

                                    X = arraylist;
                                    T = new ch(i4, yr.OUT_BACK, along[1]);
                                    m = new ch(i4, yr.IN_QUAD, along[0]);
                                    return;
                                 }
                                 break;
                              default:
                                 along2[l5] = k5;
                                 if (b1 < k1) {
                                    continue label78;
                                 }

                                 s1 = "X\u0002\u008drAK\u00e9\u00d3\u00e4\u00cb\u00c9\u0002\u00ac.\u001a\u0013";
                                 k1 = "X\u0002\u008drAK\u00e9\u00d3\u00e4\u00cb\u00c9\u0002\u00ac.\u001a\u0013".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           l5 = j1++;
                           j5 = (abyte2[0] & 255L) << 56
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

                  c0 = s2.charAt(l4);
                  break;
               default:
                  astring[j2++] = s4;
                  if ((l4 += c0) < k2) {
                     c0 = s2.charAt(l4);
                     continue label96;
                  }

                  s2 = "\u00a32:<8\u00116\u0014k3#\u00f0'\u00a2d\u0003\u0010\u00f3k\u009fm\u00e7\u008b\u00c3\u00ffV\u00b2>\u00d8\u00c1\u00ca\u00ef\u00b0";
                  k2 = "\u00a32:<8\u00116\u0014k3#\u00f0'\u00a2d\u0003\u0010\u00f3k\u009fm\u00e7\u008b\u00c3\u00ffV\u00b2>\u00d8\u00c1\u00ca\u00ef\u00b0"
                     .length();
                  c0 = 16;
                  l4 = -1;
            }

            s3 = s2.substring(++l4, l4 + c0);
            l5 = 0;
         }
      }
   }

   public static void S(String[] var0) {
      w = var0;
   }

   public static String[] I() {
      return w;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6713;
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
            throw new RuntimeException("su/catlean/f8", exception);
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
         throw new RuntimeException("su/catlean/f8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 25012;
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
            throw new RuntimeException("su/catlean/f8", exception);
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
         throw new RuntimeException("su/catlean/f8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
