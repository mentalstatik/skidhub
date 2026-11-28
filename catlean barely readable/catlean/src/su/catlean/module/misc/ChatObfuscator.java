package su.catlean.module.misc;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.InputEvent;
import su.catlean.event.events.network.ReceivePacket;
import su.catlean.event.events.network.SendPacket;
import su.catlean.model.f;
import su.catlean.module.Module;
import su.catlean.setting.Keybind;

public final class ChatObfuscator extends Module {
   @NotNull
   public static final ChatObfuscator o;
   static final KProperty[] G;
   @NotNull
   private static final StringSetting N;
   @NotNull
   private static final KeybindSetting B;
   @NotNull
   private static final KeybindSetting P;
   @NotNull
   private static final BoolSetting j;
   @NotNull
   private static final AtomicBoolean r;
   private static final long a = xf.a(7435623905110111999L, -7435063754172670746L, MethodHandles.lookup().lookupClass()).a(118244453332505L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;

   private ChatObfuscator(char var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 127206799878189L;
      super(b<"q">(8606, 1890676031092954302L ^ ix), SubCategories.K(), null, jx, 4, null);
   }

   private final String X(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 30631027643723L;
      return (String)N.p(this, ix, G[0]);
   }

   private final Keybind C(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 5161201126776L;
      return (dd)B.p(this, ix, G[1]);
   }

   private final Keybind a(long var1, int var3) {
      long ix = (var1 << 32 | (long)var3 << 32 >>> 32) ^ a;
      long jx = ix ^ 1839833623021L;
      return (dd)P.p(this, jx, G[2]);
   }

   private final boolean v(short var1, int var2, short var3) {
      long ix = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var3 << 48 >>> 48) ^ a;
      long jx = ix ^ 86125269087370L;
      return (Boolean)j.p(this, jx, G[3]);
   }

   @NotNull
   public final AtomicBoolean J() {
      return r;
   }

   @Flow
   private final void v(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatObfuscator.txt]
   }

   @Flow
   private final void l(InputEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatObfuscator.txt]
   }

   @Flow
   private final void s(ReceivePacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatObfuscator.txt]
   }

   @NotNull
   public final String A(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 126576969044046L;
      long l1 = var1 ^ 65577222593158L;
      int jx = (int)((var1 ^ 65577222593158L) >>> 32);
      int k = (int)((var1 ^ 65577222593158L) << 32 >>> 48);
      int l = (int)(l1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var3, b<"q">(24098, 4683982782782310981L ^ var1));
      Module[] a_7 = xm.a<"m">(-1455349180822448831L, var1);
      byte[] abyte3 = var3.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(abyte3, b<"q">(29614, 8402394459824400378L ^ var1));
      byte[] abyte = abyte3;
      String s = this.X(ix);
      abyte3 = s.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(abyte3, b<"q">(5327, 5742514105540165772L ^ var1));
      byte[] abyte1 = abyte3;
      byte[] abyte2 = new byte[abyte.length];
      int j1 = 0;
      int k1 = abyte.length;

      while (j1 < k1) {
         abyte2[j1] = (byte)(abyte[j1] ^ abyte1[j1 % abyte1.length]);
         j1++;

         while (a_7 == null) {
            int i1 = xm.a<"m">(-1449325465205435224L, var1);
            i1++;
            if (var1 > 0L) {
               xm.a<"m">(i1, -1446373520716897543L, var1);
               return b<"q">(19517, 3092409988076640357L ^ var1) + this.E(jx, (short)k, l, abyte2) + b<"q">(7551, 2505230203224869124L ^ var1);
            }
         }
      }

      return b<"q">(19517, 3092409988076640357L ^ var1) + this.E(jx, (short)k, l, abyte2) + b<"q">(7551, 2505230203224869124L ^ var1);
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatObfuscator.txt]
   @NotNull
   public final String E(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      long ix = var1 ^ 114989260156823L;
      long jx = var1 ^ 39530254839282L;
      Intrinsics.checkNotNullParameter(var3, b<"q">(18635, 6383233489835549530L ^ var1));
      byte[] abyte = this.J(jx, var3);
      Module[] a_71 = xm.a<"m">(1446944290644945560L, var1);
      String s = this.X(ix);
      byte[] abyte3 = s.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(abyte3, b<"q">(5327, 5742539966490328917L ^ var1));
      byte[] abyte1 = abyte3;
      byte[] abyte2 = new byte[abyte.length];
      int k = 0;
      int l = abyte.length;
      Module[] a_7 = a_71;

      while (true) {
         if (k < l) {
            abyte2[k] = (byte)(abyte[k] ^ abyte1[k % abyte1.length]);
            k++;
            if (a_7 != null) {
               continue;
            }
         }

         do {
            try {
               if (var1 >= 0L) {
                  String s1 = new String(abyte2, Charsets.UTF_8);
                  int i1 = xm.a<"m">(1458020179790752625L, var1);
                  if (var1 > 0L) {
                     if (i1 == 0) {
                        return s1;
                     }

                     i1 = 1;
                  }

                  xm.a<"m">(new Module[i1], 1471566486378061978L, var1);
                  return s1;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, 1458780574344799904L, var1);
            }
         } while (a_7 != null);
      }
   }

   @NotNull
   public final String E(int var1, short var2, int var3, @NotNull byte[] var4) {
      long ix = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var4, b<"q">(15834, 6585723773072510253L ^ ix));
      String s = Base64.getEncoder().encodeToString(var4);
      Intrinsics.checkNotNullExpressionValue(s, b<"q">(6308, 2988926140865063022L ^ ix));
      return StringsKt.replace$default(
         StringsKt.replace$default(
            StringsKt.replace$default(s, (char)c<"a">(9438, 9177395058867499601L ^ ix), (char)c<"a">(3432, 5200750386698935279L ^ ix), false, 4, null),
            (char)c<"a">(4323, 4348820011361584747L ^ ix),
            (char)c<"a">(12588, 1363973190235285418L ^ ix),
            false,
            4,
            null
         ),
         (char)c<"a">(23591, 5717074518617492142L ^ ix),
         (char)c<"a">(6221, 22759592748273359L ^ ix),
         false,
         4,
         null
      );
   }

   @NotNull
   public final byte[] J(long var1, @NotNull String var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, b<"q">(12263, 6246807935466837926L ^ var1));
      byte[] abyte = Base64.getDecoder()
         .decode(
            StringsKt.replace$default(
               StringsKt.replace$default(
                  StringsKt.replace$default(
                     var3, (char)c<"a">(8130, 6134020467413664236L ^ var1), (char)c<"a">(29184, 5886836362158779424L ^ var1), false, 4, null
                  ),
                  (char)c<"a">(14816, 5901633107125954502L ^ var1),
                  (char)c<"a">(962, 2183559530463682027L ^ var1),
                  false,
                  4,
                  null
               ),
               (char)c<"a">(18781, 1704936540154173301L ^ var1),
               (char)c<"a">(9839, 7105148343605852232L ^ var1),
               false,
               4,
               null
            )
         );
      Intrinsics.checkNotNullExpressionValue(abyte, b<"q">(13085, 6256192277433650044L ^ var1));
      return abyte;
   }

   @NotNull
   public final String M(short param1, short param2, @NotNull String param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatObfuscator.txt]
   }

   static {
      long l1 = a ^ 24643547485811L;
      long l5 = l1 ^ 28535393124092L;
      int i2 = (int)((l1 ^ 28535393124092L) >>> 32);
      int j2 = (int)((l1 ^ 28535393124092L) << 32 >>> 48);
      int k2 = (int)(l5 << 48 >>> 48);
      long l2 = l1 ^ 136834859260288L;
      long i3 = l1 ^ 51725288244771L;
      l5 = l1 ^ 58872396144094L;
      int j3 = (int)((l1 ^ 58872396144094L) >>> 48);
      int k3 = (int)((l1 ^ 58872396144094L) << 16 >>> 32);
      int l3 = (int)(l5 << 48 >>> 48);
      l5 = l1 ^ 123437375619038L;
      int i4 = (int)((l1 ^ 123437375619038L) >>> 48);
      int j4 = (int)((l1 ^ 123437375619038L) << 16 >>> 32);
      int k4 = (int)(l5 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[49];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/ChatObfuscator/1.txt>";
      int k1 = 6210 /* encrypted table #0, raw/blobs/ChatObfuscator/0.txt */;
      char c0 = '8';
      int l4 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++l4, l4 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l4 += c0) >= k1) {
                     c = astring;
                     d = new String[49];
                     i = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[16];
                     int jx = 0;
                     String s = "\u00a2G\u00bb\u00f1`\u0080\u000ev\u0080\u00de\u0016P\u00fa\u001d\u008d\u0093\u0010\u00ab\u00c2\u0006\u0005\u00d6)\u00aa\u00f5{\u00da\u00efj\u0006\f\u0095}\u00ea:\u00e2\u00ff\u00f5S%c\u0081V\u00a6\f\u008bn[\u00fc\u0082C:\u00ea,|m~W\u0014\u0081\u0016`\u0086\u0095\u00e9\u00e5b\u00a38\u00c0\u008bR\u00dcg\u00c5<\u009f\u00e7\u00dak#\u00e3\u0013\u00be\u00c5\u0095\u0089\u00a0\u0091\u00f7Dw+\u00f9\u00aen\u0007_\u009d\u00c8\u00eb\u00ce\n\u008cZ\u00e7\u00ba\u00b7)sq\u00e2";
                     int k = "\u00a2G\u00bb\u00f1`\u0080\u000ev\u0080\u00de\u0016P\u00fa\u001d\u008d\u0093\u0010\u00ab\u00c2\u0006\u0005\u00d6)\u00aa\u00f5{\u00da\u00efj\u0006\f\u0095}\u00ea:\u00e2\u00ff\u00f5S%c\u0081V\u00a6\f\u008bn[\u00fc\u0082C:\u00ea,|m~W\u0014\u0081\u0016`\u0086\u0095\u00e9\u00e5b\u00a38\u00c0\u008bR\u00dcg\u00c5<\u009f\u00e7\u00dak#\u00e3\u0013\u00be\u00c5\u0095\u0089\u00a0\u0091\u00f7Dw+\u00f9\u00aen\u0007_\u009d\u00c8\u00eb\u00ce\n\u008cZ\u00e7\u00ba\u00b7)sq\u00e2"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i5 = jx++;
                        long j5 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j5;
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
                           long k5 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i5] = k5;
                                 if (b0 >= k) {
                                    g = along;
                                    h = new Integer[16];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          ChatObfuscator.class, b<"q">(5541, 8337929051279639396L ^ l1), b<"q">(14888, 4387169870486695152L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ChatObfuscator.class, b<"q">(23991, 1992655327390075729L ^ l1), b<"q">(17408, 6954895997662139077L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ChatObfuscator.class, b<"q">(23068, 3814457956177743091L ^ l1), b<"q">(26138, 6163941902856368346L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ChatObfuscator.class, b<"q">(12360, 2288491975234152065L ^ l1), b<"q">(27524, 3131892950628842834L ^ l1), 0
                                       )
                                    };
                                    G = akproperty;
                                    o = new ChatObfuscator((char)j3, k3, (short)l3);
                                    N = SettingFactory.r(
                                       o,
                                       (char)i4,
                                       b<"q">(9368, 4988559468409090637L ^ l1),
                                       b<"q">(24378, 4274321872844687849L ^ l1),
                                       j4,
                                       null,
                                       null,
                                       c<"a">(25179, 1412938982604460797L ^ l1),
                                       null,
                                       (short)k4
                                    );
                                    B = SettingFactory.B(
                                       i2,
                                       o,
                                       b<"q">(7810, 2960483616578488412L ^ l1),
                                       new Keybind(0, l2, false, false, c<"a">(3211, 4319859440726686752L ^ l1), null),
                                       (char)j2,
                                       null,
                                       null,
                                       c<"a">(31146, 6492291102041884931L ^ l1),
                                       (short)k2,
                                       null
                                    );
                                    P = SettingFactory.B(
                                       i2,
                                       o,
                                       b<"q">(32192, 5261782056547658531L ^ l1),
                                       new Keybind(0, l2, false, false, c<"a">(10860, 2142198772780243659L ^ l1), null),
                                       (char)j2,
                                       null,
                                       null,
                                       c<"a">(31146, 6492291102041884931L ^ l1),
                                       (short)k2,
                                       null
                                    );
                                    j = SettingFactory.r(o, b<"q">(205, 2427895464213796354L ^ l1), false, null, null, c<"a">(31146, 6492291102041884931L ^ l1), i3, null);
                                    r = new AtomicBoolean(false);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i5] = k5;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "h\r\u00c3\u00a4\u0013\u00d4\u00bb'D\u0003J\u0012.Sr\u00bf";
                                 k = "h\r\u00c3\u00a4\u0013\u00d4\u00bb'D\u0003J\u0012.Sr\u00bf".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i5 = jx++;
                           j5 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b4 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(l4);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l4 += c0) < k1) {
                     c0 = s1.charAt(l4);
                     continue label54;
                  }

                  s1 = "7\u00d2\u00c7\u00ee\u00acS$\u00df\u0081\u0092]\u00be=\u00f5\u009bGe\u00c7\u0017\u0003rf\u00e1\u00067\u00b3\u00d6\u00a0\\\u00c6\u00f8u\u0010\u00dd`\u00b2b\u00c5J\u00d0r\u0094+v\u001a\u0001\u00be\u00ee\u0004";
                  k1 = "7\u00d2\u00c7\u00ee\u00acS$\u00df\u0081\u0092]\u00be=\u00f5\u009bGe\u00c7\u0017\u0003rf\u00e1\u00067\u00b3\u00d6\u00a0\\\u00c6\u00f8u\u0010\u00dd`\u00b2b\u00c5J\u00d0r\u0094+v\u001a\u0001\u00be\u00ee\u0004"
                     .length();
                  c0 = ' ';
                  l4 = -1;
            }

            s2 = s1.substring(++l4, l4 + c0);
            b1 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
      return var0;
   }

   private static String b(byte[] var0) {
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

   private static String b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 16005;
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
            throw new RuntimeException("su/catlean/ao", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(ix, jx);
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
         throw new RuntimeException("su/catlean/ao" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 22754;
      if (h[ix] == null) {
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])i.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               i.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/ao", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
   }

   private static int c(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = c(ix, jx);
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
         throw new RuntimeException("su/catlean/ao" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
