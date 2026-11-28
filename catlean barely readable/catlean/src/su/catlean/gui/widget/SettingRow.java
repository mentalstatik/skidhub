package su.catlean.gui.widget;

import java.awt.Color;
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
import java.util.NoSuchElementException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import org.jetbrains.annotations.NotNull;
import su.catlean.game.z;
import su.catlean.model.ch;
import su.catlean.model.l9;
import su.catlean.model.lf;
import su.catlean.net.su;
import su.catlean.render.l1;
import su.catlean.render.l2;
import su.catlean.render.l4;
import su.catlean.render.l6;
import su.catlean.render.l8;
import su.catlean.render.l_;
import su.catlean.render.lg;
import su.catlean.render.lj;
import su.catlean.render.ln;
import su.catlean.render.ls;
import su.catlean.render.lv;
import su.catlean.setting.ActionPayload;
import su.catlean.setting.BlockList;
import su.catlean.setting.CallbackPayload;
import su.catlean.setting.Condition;
import su.catlean.setting.EntityTypeList;
import su.catlean.setting.ItemList;
import su.catlean.setting.Keybind;

public final class SettingRow {
   @NotNull
   private final ModulePanel B;
   @NotNull
   private final Module v;
   private float g;
   private float H;
   private float T;
   private float s;
   @NotNull
   private final ch L;
   @NotNull
   private final ch i;
   @NotNull
   private final ch m;
   @NotNull
   private final ch X;
   @NotNull
   private final ch u;
   @NotNull
   private final ch Q;
   @NotNull
   private final ch j;
   @NotNull
   private final List o;
   private boolean D;
   private boolean J;
   private long O;
   private static final long a = xf.a(7262292522023805118L, 4879270428295538098L, MethodHandles.lookup().lookupClass()).a(74789069212051L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] e;
   private static final Integer[] f;
   private static final Map h;
   private static final long[] k;
   private static final Long[] l;
   private static final Map n;

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   public SettingRow(@NotNull ModulePanel var1, long var2, @NotNull Module var4, float var5, float var6) {
      var2 = a ^ var2;
      long ix = var2 ^ 105099345305707L;
      long jx = var2 ^ 127688163721605L;
      long kx = var2 ^ 19460844933183L;
      long lx = var2 ^ 76599881398929L;
      long i1 = var2 ^ 58335569683054L;
      long j1 = var2 ^ 103172034947427L;
      long k4 = var2 ^ 11859024107001L;
      int k1 = (int)((var2 ^ 11859024107001L) >>> 32);
      int l1 = (int)((var2 ^ 11859024107001L) << 32 >>> 48);
      int i2 = (int)(k4 << 48 >>> 48);
      long j2 = var2 ^ 81525708970689L;
      long k2 = var2 ^ 46700007208999L;
      long l2 = var2 ^ 107382369295244L;
      long i3 = var2 ^ 73218897992112L;
      k4 = var2 ^ 51983991575195L;
      int j3 = (int)((var2 ^ 51983991575195L) >>> 48);
      int k3 = (int)((var2 ^ 51983991575195L) << 16 >>> 32);
      int l3 = (int)(k4 << 48 >>> 48);
      long i4 = var2 ^ 107431603204354L;
      long j4 = var2 ^ 114425291503731L;
      Intrinsics.checkNotNullParameter(var1, a<"d">(16665, 6890822491885326043L ^ var2));
      Intrinsics.checkNotNullParameter(var4, a<"d">(77, 4521914150350360462L ^ var2));
      super();
      this.B = var1;
      this.v = var4;
      this.g = var5;
      this.H = var6;
      this.T = 120.0F;
      this.s = 17.0F;
      this.L = new ch(j4, yr.OUT_QUINT, c<"z">(22850, 3577412295151937240L ^ var2));
      this.i = new ch(j4, yr.OUT_QUINT, c<"z">(31836, 1352951979576705991L ^ var2));
      this.m = new ch(j4, yr.OUT_QUINT, c<"z">(14872, 1330613599776703872L ^ var2));
      this.X = new ch(j4, yr.OUT_QUINT, c<"z">(31836, 1352951979576705991L ^ var2));
      this.u = new ch(j4, yr.OUT_QUINT, c<"z">(31836, 1352951979576705991L ^ var2));
      this.Q = new ch(j4, yr.OUT_QUINT, c<"z">(31836, 1352951979576705991L ^ var2));
      this.j = new ch(j4, yr.OUT_QUINT, c<"z">(31836, 1352951979576705991L ^ var2));
      this.o = new ArrayList();
      Iterable iterable = this.v.o();
      boolean flag = false;

      for (Object object : iterable) {
         Setting hs = (Setting)object;
         boolean flag1 = false;
         Object object1 = hs.v();

         SettingRowWidget fe;
         label255: {
            label244: {
               try {
                  if (var2 <= 0L) {
                     break;
                  }

                  flag3 = object1 instanceof Boolean;
                  if (var2 <= 0L) {
                     break label244;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(8087, 5423350143950852178L ^ var2));
                     fe = new l4(lx, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception23) {
                  throw xm.a<"m">(nosuchelementexception23, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof Float;
               } catch (NoSuchElementException nosuchelementexception10) {
                  throw xm.a<"m">(nosuchelementexception10, -7708809163803566004L, var2);
               }
            }

            label234: {
               try {
                  if (var2 <= 0L) {
                     break label234;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(31631, 3717825833687577671L ^ var2));
                     fe = new lf(i1, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception22) {
                  throw xm.a<"m">(nosuchelementexception22, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof Integer;
               } catch (NoSuchElementException nosuchelementexception9) {
                  throw xm.a<"m">(nosuchelementexception9, -7708809163803566004L, var2);
               }
            }

            label224: {
               try {
                  if (var2 < 0L) {
                     break label224;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(12933, 7166616901626346838L ^ var2));
                     fe = new l9(i3, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception21) {
                  throw xm.a<"m">(nosuchelementexception21, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof Keybind;
               } catch (NoSuchElementException nosuchelementexception8) {
                  throw xm.a<"m">(nosuchelementexception8, -7708809163803566004L, var2);
               }
            }

            label214: {
               try {
                  if (var2 <= 0L) {
                     break label214;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(26481, 2655399551802239139L ^ var2));
                     fe = new lv(l2, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception20) {
                  throw xm.a<"m">(nosuchelementexception20, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof String;
               } catch (NoSuchElementException nosuchelementexception7) {
                  throw xm.a<"m">(nosuchelementexception7, -7708809163803566004L, var2);
               }
            }

            label204: {
               try {
                  if (var2 < 0L) {
                     break label204;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(1233, 3034275137893829389L ^ var2));
                     fe = new l_(hs, (char)j3, k3, l3);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception19) {
                  throw xm.a<"m">(nosuchelementexception19, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof Color;
               } catch (NoSuchElementException nosuchelementexception6) {
                  throw xm.a<"m">(nosuchelementexception6, -7708809163803566004L, var2);
               }
            }

            label194: {
               try {
                  if (var2 < 0L) {
                     break label194;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(26009, 5323367210656655952L ^ var2));
                     fe = new lj(k2, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception18) {
                  throw xm.a<"m">(nosuchelementexception18, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof Condition;
               } catch (NoSuchElementException nosuchelementexception5) {
                  throw xm.a<"m">(nosuchelementexception5, -7708809163803566004L, var2);
               }
            }

            label184: {
               try {
                  if (var2 < 0L) {
                     break label184;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(26371, 3477369464824359108L ^ var2));
                     fe = new l2(kx, hs, this);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception17) {
                  throw xm.a<"m">(nosuchelementexception17, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof BlockList;
               } catch (NoSuchElementException nosuchelementexception4) {
                  throw xm.a<"m">(nosuchelementexception4, -7708809163803566004L, var2);
               }
            }

            label174: {
               try {
                  if (var2 < 0L) {
                     break label174;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(32025, 3303383739527459534L ^ var2));
                     fe = new ls(j1, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception16) {
                  throw xm.a<"m">(nosuchelementexception16, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof EntityTypeList;
               } catch (NoSuchElementException nosuchelementexception3) {
                  throw xm.a<"m">(nosuchelementexception3, -7708809163803566004L, var2);
               }
            }

            label164: {
               try {
                  if (var2 < 0L) {
                     break label164;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(8110, 2921260252161740919L ^ var2));
                     fe = new ln(ix, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception15) {
                  throw xm.a<"m">(nosuchelementexception15, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof ItemList;
               } catch (NoSuchElementException nosuchelementexception2) {
                  throw xm.a<"m">(nosuchelementexception2, -7708809163803566004L, var2);
               }
            }

            label154: {
               try {
                  if (var2 < 0L) {
                     break label154;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(14291, 8409532089650788357L ^ var2));
                     fe = new l6(k1, (char)l1, hs, (short)i2);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception14) {
                  throw xm.a<"m">(nosuchelementexception14, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof CallbackPayload;
               } catch (NoSuchElementException nosuchelementexception1) {
                  throw xm.a<"m">(nosuchelementexception1, -7708809163803566004L, var2);
               }
            }

            label144: {
               try {
                  if (var2 <= 0L) {
                     break label144;
                  }

                  if (flag3) {
                     Intrinsics.checkNotNull(hs, a<"d">(26312, 5827935279723899144L ^ var2));
                     fe = new l8(j2, hs);
                     break label255;
                  }
               } catch (NoSuchElementException nosuchelementexception13) {
                  throw xm.a<"m">(nosuchelementexception13, -7708809163803566004L, var2);
               }

               try {
                  flag3 = object1 instanceof ActionPayload;
               } catch (NoSuchElementException nosuchelementexception) {
                  throw xm.a<"m">(nosuchelementexception, -7708809163803566004L, var2);
               }
            }

            try {
               if (flag3) {
                  Intrinsics.checkNotNull(hs, a<"d">(10321, 546478836972889984L ^ var2));
                  fe = new lg(hs, jx);
                  break label255;
               }
            } catch (NoSuchElementException nosuchelementexception12) {
               throw xm.a<"m">(nosuchelementexception12, -7708809163803566004L, var2);
            }

            Intrinsics.checkNotNull(hs, a<"d">(25784, 353091485137267571L ^ var2));
            fe = new l1(i4, hs);
         }

         SettingRowWidget fex = fe;

         label125: {
            try {
               if (var2 < 0L
                  || Intrinsics.areEqual(hs.J(), a<"d">(10175, 2770214771784001643L ^ var2))
                  || Intrinsics.areEqual(hs.J(), a<"d">(13250, 573304505615596572L ^ var2))) {
                  break label125;
               }
            } catch (NoSuchElementException nosuchelementexception11) {
               throw xm.a<"m">(nosuchelementexception11, -7708809163803566004L, var2);
            }

            boolean flag2 = false;
            this.o.add(fex);
         }

         if (var2 < 0L) {
            break;
         }
      }
   }

   @NotNull
   public final Module n() {
      return this.v;
   }

   public final float y() {
      return this.g;
   }

   public final void v(float var1) {
      this.g = var1;
   }

   public final float A() {
      return this.H;
   }

   public final void a(float var1) {
      this.H = var1;
   }

   public final float O() {
      return this.T;
   }

   public final void g(float var1) {
      this.T = var1;
   }

   public final float g() {
      return this.s;
   }

   public final void j(float var1) {
      this.s = var1;
   }

   @NotNull
   public final List T(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final void X(long var1, @NotNull List var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"d">(6985, 7360048826921281108L ^ var1));
      this.o.addAll(var3);
   }

   public final boolean W() {
      return this.D;
   }

   public final void o(boolean var1) {
      this.D = var1;
   }

   public final void j(long param1, @NotNull GuiGraphicsExtractor param3, int param4, int param5, float param6, boolean param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   private final void M(int param1, GuiGraphicsExtractor param2, char param3, int param4, int param5, int param6, Color param7, Color param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final void N(double param1, byte param3, int param4, int param5, double param6, int param8) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final void p(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 47185537726208L;
      m7.M.r().a(ix);
      this.O = System.currentTimeMillis();
   }

   public final void T(long param1, int param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final void D(char param1, long param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final boolean F(long param1, double param3, double param5, double param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   public final float g(long param1, @NotNull Condition param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SettingRow.txt]
   }

   static {
      long i2 = a ^ 63157862089798L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j2 = 1; j2 < 8; j2++) {
         abyte5[j2] = (byte)(i2 << j2 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[28];
      int k2 = 0;
      String s2 = "<encrypted string table #2 — raw/blobs/SettingRow/2.txt>";
      int l2 = 9457 /* encrypted table #0, raw/blobs/SettingRow/0.txt */;
      char c0 = 'X';
      int i3 = -1;

      label81:
      while (true) {
         String s3 = s2.substring(++i3, i3 + c0);
         int j4 = -1;

         while (true) {
            byte[] abyte4 = cipher2.doFinal(s3.getBytes("ISO-8859-1"));
            String s4 = a(abyte4).intern();
            switch (j4) {
               case 0:
                  astring[k2++] = s4;
                  if ((i3 += c0) >= l2) {
                     b = astring;
                     c = new String[28];
                     h = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i1 = 1; i1 < 8; i1++) {
                        abyte5[i1] = (byte)(i2 << i1 * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                     long[] along1 = new long[15];
                     int j1 = 0;
                     String s1 = "\u00ae_\u0087\u00d6}\u00a4\u00acH\u008e[!\u00c7k\u00c5\u0016\u0018\u00f5y,wi\u00fab>}\u00ddK7\u00eb\u009e4\u00d0K\u00c4]\u00fe\u0089\u000b\u0004\u00b2\u0098\u0099L/!\u009e \u009a\u00a3|\u00af\u00d4\u00cf\u00b3R1\u000f\u007fS\u00ff\u00c3\u00cbd\u001a\u00df?\u00a9\u0098\u00a9,\u0086Eg\u00d7N\u00c3=!|\u001d\u00f1\u001e\u001f|4r eX\u0094r\u00ff\u009a\u00af\u00de@\u0086UFD\u0099\u001e\u00f5\u0082";
                     int k1 = "\u00ae_\u0087\u00d6}\u00a4\u00acH\u008e[!\u00c7k\u00c5\u0016\u0018\u00f5y,wi\u00fab>}\u00ddK7\u00eb\u009e4\u00d0K\u00c4]\u00fe\u0089\u000b\u0004\u00b2\u0098\u0099L/!\u009e \u009a\u00a3|\u00af\u00d4\u00cf\u00b3R1\u000f\u007fS\u00ff\u00c3\u00cbd\u001a\u00df?\u00a9\u0098\u00a9,\u0086Eg\u00d7N\u00c3=!|\u001d\u00f1\u001e\u001f|4r eX\u0094r\u00ff\u009a\u00af\u00de@\u0086UFD\u0099\u001e\u00f5\u0082"
                        .length();
                     byte b1 = 0;

                     label63:
                     while (true) {
                        j4 = b1;
                        b1 += 8;
                        byte[] abyte2 = s1.substring(j4, b1).getBytes("ISO-8859-1");
                        long[] along2 = along1;
                        j4 = j1++;
                        long k3 = (abyte2[0] & 255L) << 56
                           | (abyte2[1] & 255L) << 48
                           | (abyte2[2] & 255L) << 40
                           | (abyte2[3] & 255L) << 32
                           | (abyte2[4] & 255L) << 24
                           | (abyte2[5] & 255L) << 16
                           | (abyte2[6] & 255L) << 8
                           | abyte2[7] & 255L;
                        byte b4 = -1;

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
                           long i4 = (abyte3[0] & 255L) << 56
                              | (abyte3[1] & 255L) << 48
                              | (abyte3[2] & 255L) << 40
                              | (abyte3[3] & 255L) << 32
                              | (abyte3[4] & 255L) << 24
                              | (abyte3[5] & 255L) << 16
                              | (abyte3[6] & 255L) << 8
                              | abyte3[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along2[j4] = i4;
                                 if (b1 >= k1) {
                                    e = along1;
                                    f = new Integer[15];
                                    n = new HashMap(13);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte5 = new byte[]{(byte)(i2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte5[ix] = (byte)(i2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte5)), new IvParameterSpec(new byte[8]));
                                    long[] along = new long[4];
                                    int jx = 0;
                                    String sx = "\u0005ml#v\u00b9\u00a5\u00cd\u00d1\u00e3\u00d9\u00c6\u0017\u0085|\u00db";
                                    int kx = "\u0005ml#v\u00b9\u00a5\u00cd\u00d1\u00e3\u00d9\u00c6\u0017\u0085|\u00db".length();
                                    byte b0 = 0;

                                    label47:
                                    while (true) {
                                       int j3 = b0;
                                       b0 += 8;
                                       byte[] abyte = sx.substring(j3, b0).getBytes("ISO-8859-1");
                                       long[] along3 = along;
                                       j3 = jx++;
                                       long l3 = (abyte[0] & 255L) << 56
                                          | (abyte[1] & 255L) << 48
                                          | (abyte[2] & 255L) << 40
                                          | (abyte[3] & 255L) << 32
                                          | (abyte[4] & 255L) << 24
                                          | (abyte[5] & 255L) << 16
                                          | (abyte[6] & 255L) << 8
                                          | abyte[7] & 255L;
                                       byte b5 = -1;

                                       while (true) {
                                          long lx = l3;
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
                                          i4 = (abyte1[0] & 255L) << 56
                                             | (abyte1[1] & 255L) << 48
                                             | (abyte1[2] & 255L) << 40
                                             | (abyte1[3] & 255L) << 32
                                             | (abyte1[4] & 255L) << 24
                                             | (abyte1[5] & 255L) << 16
                                             | (abyte1[6] & 255L) << 8
                                             | abyte1[7] & 255L;
                                          switch (b5) {
                                             case 0:
                                                along3[j3] = i4;
                                                if (b0 >= kx) {
                                                   k = along;
                                                   l = new Long[4];
                                                   return;
                                                }
                                                break;
                                             default:
                                                along3[j3] = i4;
                                                if (b0 < kx) {
                                                   continue label47;
                                                }

                                                sx = "\u009e[&T\u00c0\u00c5\u00a2>\u00f0,\u00db\u00eb\u00ea\u0083\u00cb:";
                                                kx = "\u009e[&T\u00c0\u00c5\u00a2>\u00f0,\u00db\u00eb\u00ea\u0083\u00cb:".length();
                                                b0 = 0;
                                          }

                                          byte b3 = b0;
                                          b0 += 8;
                                          abyte = sx.substring(b3, b0).getBytes("ISO-8859-1");
                                          along3 = along;
                                          j3 = jx++;
                                          l3 = (abyte[0] & 255L) << 56
                                             | (abyte[1] & 255L) << 48
                                             | (abyte[2] & 255L) << 40
                                             | (abyte[3] & 255L) << 32
                                             | (abyte[4] & 255L) << 24
                                             | (abyte[5] & 255L) << 16
                                             | (abyte[6] & 255L) << 8
                                             | abyte[7] & 255L;
                                          b5 = 0;
                                       }
                                    }
                                 }
                                 break;
                              default:
                                 along2[j4] = i4;
                                 if (b1 < k1) {
                                    continue label63;
                                 }

                                 s1 = "u\u00bc\u00a6\u0094\u0018k&\u008f%\u00d8f\u0095HfTi";
                                 k1 = "u\u00bc\u00a6\u0094\u0018k&\u008f%\u00d8f\u0095HfTi".length();
                                 b1 = 0;
                           }

                           byte b2 = b1;
                           b1 += 8;
                           abyte2 = s1.substring(b2, b1).getBytes("ISO-8859-1");
                           along2 = along1;
                           j4 = j1++;
                           k3 = (abyte2[0] & 255L) << 56
                              | (abyte2[1] & 255L) << 48
                              | (abyte2[2] & 255L) << 40
                              | (abyte2[3] & 255L) << 32
                              | (abyte2[4] & 255L) << 24
                              | (abyte2[5] & 255L) << 16
                              | (abyte2[6] & 255L) << 8
                              | abyte2[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s2.charAt(i3);
                  break;
               default:
                  astring[k2++] = s4;
                  if ((i3 += c0) < l2) {
                     c0 = s2.charAt(i3);
                     continue label81;
                  }

                  s2 = "<encrypted string table #3 — raw/blobs/SettingRow/3.txt>";
                  l2 = 713 /* encrypted table #1, raw/blobs/SettingRow/1.txt */;
                  c0 = ' ';
                  i3 = -1;
            }

            s3 = s2.substring(++i3, i3 + c0);
            j4 = 0;
         }
      }
   }

   private static NoSuchElementException a(NoSuchElementException var0) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7035;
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
            throw new RuntimeException("su/catlean/w3", exception);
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
      String sx = a(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(String.class, sx);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return sx;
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
         throw new RuntimeException("su/catlean/w3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 14738;
      if (f[ix] == null) {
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
            throw new RuntimeException("su/catlean/w3", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         f[ix] = kx;
      }

      return f[ix];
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
         throw new RuntimeException("su/catlean/w3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static long c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 11056;
      if (l[ix] == null) {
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
         long jx = k[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])n.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               n.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/w3", exception);
         }

         long kx = (abyte2[0] & 255L) << 56
            | (abyte2[1] & 255L) << 48
            | (abyte2[2] & 255L) << 40
            | (abyte2[3] & 255L) << 32
            | (abyte2[4] & 255L) << 24
            | (abyte2[5] & 255L) << 16
            | (abyte2[6] & 255L) << 8
            | abyte2[7] & 255L;
         l[ix] = kx;
      }

      return l[ix];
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
         throw new RuntimeException("su/catlean/w3" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
