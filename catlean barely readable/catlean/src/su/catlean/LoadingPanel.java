package su.catlean;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Graphics;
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
import javax.swing.JPanel;
import kotlin.jvm.internal.Intrinsics;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import org.jetbrains.annotations.NotNull;
import su.catlean.annotation.ExcludeCommon;
import su.catlean.model.a;

@ExcludeCommon
public final class LoadingPanel extends JPanel {
   @NotNull
   public static final LoadingPanel INSTANCE;
   @NotNull
   private static final ModContainer X;
   private static final int f;
   private static final int e;
   private static final long a = xf.a(7156059059460739485L, 8165187847288477227L, MethodHandles.lookup().lookupClass()).a(94625406038716L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long[] g;
   private static final Integer[] h;
   private static final Map i;
   private static final long j;

   private LoadingPanel() {
   }

   @NotNull
   public final ModContainer B() {
      return X;
   }

   private final Object readResolve() {
      return INSTANCE;
   }

   @Override
   protected void paintComponent(@NotNull Graphics var1) {
      long ix = a ^ 118084209083384L;
      Intrinsics.checkNotNullParameter(var1, "g");
      super.paintComponent(var1);
      Graphics2D graphics2d = (Graphics2D)var1;
      graphics2d.setColor(Color.GREEN);
      graphics2d.setFont(new Font(a<"r">(17234, 8129503733969435153L ^ ix), 1, b<"l">(3047, 6993047133647994269L ^ ix)));
      graphics2d.drawString(a<"r">(31749, 6127175090348721473L ^ ix), b<"l">(3342, 5526487963335530L ^ ix), b<"l">(488, 6703764700408838078L ^ ix));
      graphics2d.drawString(a<"r">(8873, 4869689805468883955L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(26363, 6921031832675553408L ^ ix));
      graphics2d.drawString(a<"r">(10108, 3308182649215999536L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(9285, 8728777615104299566L ^ ix));
      graphics2d.drawString(a<"r">(15371, 1007239131133658488L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(6607, 3776023603375828893L ^ ix));
      graphics2d.drawString(a<"r">(2428, 6666826832453890101L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(23985, 7821824087583173611L ^ ix));
      graphics2d.drawString(a<"r">(27217, 931540716800480012L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(27354, 7038666013591182479L ^ ix));
      graphics2d.drawString(a<"r">(13895, 8578781432751312698L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(6675, 3402677967805213764L ^ ix));
      graphics2d.drawString(a<"r">(23793, 7001353375546090934L ^ ix), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(18933, 3489726743922884516L ^ ix));
      int jx = b<"l">(3285, 4828011659002018485L ^ ix);
      int k = b<"l">(10550, 6021215461343453029L ^ ix);

      try {
         graphics2d.drawString("v" + X.getMetadata().getVersion(), b<"l">(20450, 7266213063599962555L ^ ix), b<"l">(1043, 5987950234649883238L ^ ix));
         graphics2d.drawString(
            a<"r">(5203, 4842158976932867373L ^ ix) + System.getProperty(a<"r">(27279, 7526607417328899015L ^ ix)) + a<"r">(27762, 2755313575727830324L ^ ix),
            b<"l">(20450, 7266213063599962555L ^ ix),
            b<"l">(1966, 3680612077106885073L ^ ix)
         );
         if (System.currentTimeMillis() % b<"l">(7832, 1744710415551785192L ^ ix) > j) {
            graphics2d.drawString(a<"r">(6333, 2455526501606351331L ^ ix), jx, k);
            graphics2d.drawString(a<"r">(10843, 1107485919487120160L ^ ix), jx, k + b<"l">(20450, 7266213063599962555L ^ ix));
            graphics2d.drawString(a<"r">(16694, 4479498335942916201L ^ ix), jx, k + b<"l">(15060, 5556558416564505782L ^ ix));
            graphics2d.drawString(a<"r">(4776, 1210753168349555706L ^ ix), jx, k + b<"l">(26674, 1591996653286497866L ^ ix));
            graphics2d.drawString(a<"r">(15309, 6738836810957800113L ^ ix), jx, k + b<"l">(1807, 6992291927534367073L ^ ix));
            graphics2d.drawString(a<"r">(5262, 421123729493683669L ^ ix), jx, k + b<"l">(6304, 7594184178651492045L ^ ix));
            graphics2d.drawString(a<"r">(15513, 2163774137040553423L ^ ix), jx, k + b<"l">(4063, 1931449712459676089L ^ ix));
            graphics2d.drawString(a<"r">(3663, 3778751617347024654L ^ ix), jx, k + b<"l">(23224, 7315868798343556298L ^ ix));
            graphics2d.drawString(a<"r">(17236, 5445584567595219487L ^ ix), jx, k + b<"l">(6719, 324989295920442435L ^ ix));
            graphics2d.drawString(a<"r">(1466, 2062153620277427435L ^ ix), jx, k + b<"l">(13200, 523128862982260160L ^ ix));
            graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k + b<"l">(10760, 4540656737234738281L ^ ix));
            graphics2d.drawString(a<"r">(19454, 7925031861041836732L ^ ix), jx, k + b<"l">(1043, 5987950234649883238L ^ ix));
            graphics2d.drawString(a<"r">(15815, 4696739404024169619L ^ ix), jx, k + b<"l">(239, 2427809476257052312L ^ ix));
            graphics2d.drawString(a<"r">(27433, 7891959377080160873L ^ ix), jx, k + b<"l">(25674, 5344015164974764596L ^ ix));
            graphics2d.drawString(a<"r">(3832, 7306262687258638255L ^ ix), jx, k + b<"l">(23248, 7832321210872310965L ^ ix));
            graphics2d.drawString(a<"r">(14363, 3475174293302591810L ^ ix), jx, k + b<"l">(11694, 5077124244704975815L ^ ix));
            graphics2d.drawString(a<"r">(24868, 8279330925827233884L ^ ix), jx, k + b<"l">(18587, 1870929166723432173L ^ ix));
            graphics2d.drawString(a<"r">(18856, 7000238733789081830L ^ ix), jx, k + b<"l">(5138, 5827323431749411453L ^ ix));
            graphics2d.drawString(a<"r">(18329, 9149919984589553376L ^ ix), jx, k + b<"l">(7083, 1399340242110115272L ^ ix));
            return;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -2784142076363528507L, ix);
      }

      graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k);
      graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k + b<"l">(20450, 7266213063599962555L ^ ix));
      graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k + b<"l">(15060, 5556558416564505782L ^ ix));
      graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k + b<"l">(26674, 1591996653286497866L ^ ix));
      graphics2d.drawString(a<"r">(7230, 1227885842100610372L ^ ix), jx, k + b<"l">(1807, 6992291927534367073L ^ ix));
      graphics2d.drawString(a<"r">(10507, 4451321034162360407L ^ ix), jx, k + b<"l">(6304, 7594184178651492045L ^ ix));
      graphics2d.drawString(a<"r">(27455, 5209940707946959468L ^ ix), jx, k + b<"l">(4063, 1931449712459676089L ^ ix));
      graphics2d.drawString(a<"r">(164, 5078694408301738473L ^ ix), jx, k + b<"l">(23224, 7315868798343556298L ^ ix));
      graphics2d.drawString(a<"r">(4741, 3098056559038786496L ^ ix), jx, k + b<"l">(6719, 324989295920442435L ^ ix));
      graphics2d.drawString(a<"r">(20604, 3105520657498122532L ^ ix), jx, k + b<"l">(13200, 523128862982260160L ^ ix));
      graphics2d.drawString(a<"r">(17569, 660348762501103086L ^ ix), jx, k + b<"l">(28538, 5987563467799599389L ^ ix));
      graphics2d.drawString(a<"r">(24292, 6391245263111071637L ^ ix), jx, k + b<"l">(1043, 5987950234649883238L ^ ix));
      graphics2d.drawString(a<"r">(3522, 6934605465799750832L ^ ix), jx, k + b<"l">(12476, 203849708830967524L ^ ix));
      graphics2d.drawString(a<"r">(19394, 4857081358865740477L ^ ix), jx, k + b<"l">(19194, 3546656453385862288L ^ ix));
      graphics2d.drawString(a<"r">(18856, 7000238733789081830L ^ ix), jx, k + b<"l">(25064, 8734343865575446428L ^ ix));
      graphics2d.drawString(a<"r">(24868, 8279330925827233884L ^ ix), jx, k + b<"l">(30107, 4784113805435536375L ^ ix));
      graphics2d.drawString(a<"r">(24868, 8279330925827233884L ^ ix), jx, k + b<"l">(11937, 2095005638911088841L ^ ix));
      graphics2d.drawString(a<"r">(18856, 7000238733789081830L ^ ix), jx, k + b<"l">(4572, 3284493804557199279L ^ ix));
      graphics2d.drawString(a<"r">(8595, 79703190741309638L ^ ix), jx, k + b<"l">(3952, 4532046764112378113L ^ ix));
   }

   static {
      long j2 = a ^ 119460949404183L;
      Cipher cipher2;
      Cipher cipher3 = cipher2 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k1 = 1; k1 < 8; k1++) {
         abyte4[k1] = (byte)(j2 << k1 * 8 >>> 56);
      }

      cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[43];
      int l1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/LoadingPanel/2.txt>";
      int i2 = 11553 /* encrypted table #0, raw/blobs/LoadingPanel/0.txt */;
      char c0 = '@';
      int k2 = -1;

      label64:
      while (true) {
         String s2 = s1.substring(++k2, k2 + c0);
         int k3 = -1;

         while (true) {
            byte[] abyte3 = cipher2.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte3).intern();
            switch (k3) {
               case 0:
                  astring[l1++] = s3;
                  if ((k2 += c0) >= i2) {
                     b = astring;
                     c = new String[43];
                     i = new HashMap(13);
                     Cipher cipher1;
                     cipher3 = cipher1 = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int k = 1; k < 8; k++) {
                        abyte4[k] = (byte)(j2 << k * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[44];
                     int l = 0;
                     String s = "<encrypted string table #3 — raw/blobs/LoadingPanel/3.txt>";
                     int i1 = 1381 /* encrypted table #1, raw/blobs/LoadingPanel/1.txt */;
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
                                    g = along;
                                    h = new Integer[44];
                                    f = b<"l">(1196, j2 ^ 9070745395780508474L);
                                    e = b<"l">(8522, j2 ^ 4313625381547081457L);
                                    Cipher cipher;
                                    cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                                    secretkeyfactory = SecretKeyFactory.getInstance("DES");
                                    abyte4 = new byte[]{(byte)(j2 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                                    for (int ix = 1; ix < 8; ix++) {
                                       abyte4[ix] = (byte)(j2 << ix * 8 >>> 56);
                                    }

                                    cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte4)), new IvParameterSpec(new byte[8]));
                                    long jx = -8591654819856976788L;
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
                                    j = i3;
                                    INSTANCE = new LoadingPanel();
                                    Object object = FabricLoader.getInstance().getModContainer(a<"r">(7268, 7340707554884013249L ^ j2)).orElseThrow();
                                    Intrinsics.checkNotNullExpressionValue(object, a<"r">(17019, 807484183399273156L ^ j2));
                                    X = (ModContainer)object;
                                    INSTANCE.setPreferredSize(new Dimension(b<"l">(12981, 8669682132394667265L ^ j2), b<"l">(23320, 5038611621660787850L ^ j2)));
                                    INSTANCE.setBackground(
                                       new Color(
                                          b<"l">(20450, 7266207852393369684L ^ j2),
                                          b<"l">(20450, 7266207852393369684L ^ j2),
                                          b<"l">(20450, 7266207852393369684L ^ j2)
                                       )
                                    );
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = j3;
                                 if (b0 < i1) {
                                    continue label46;
                                 }

                                 s = "\u00ff\u00bf\u00f4\u0084\u00bf\u00f4\u00a8\u00c8\u00d9oZ\u00e4\u00d5\u00ec\u00a1\u0087";
                                 i1 = "\u00ff\u00bf\u00f4\u0084\u00bf\u00f4\u00a8\u00c8\u00d9oZ\u00e4\u00d5\u00ec\u00a1\u0087".length();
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
                  astring[l1++] = s3;
                  if ((k2 += c0) < i2) {
                     c0 = s1.charAt(k2);
                     continue label64;
                  }

                  s1 = "\u00ecx*\u0090\u00e0$\u00cb\u00bd\u009f\u00db\n\u00bb5\u0083&b\u00e1\r\r\u00aa\r\u008e\u00ed\u001d\u00ddQ9=w\u008d~\u00cbI\u0093\u0099\u001b\u00d7\u00c6\u00b1\u00aaL\u00e4R\u009bf\u00f6\u00c9\u009e\u00ad\u0099\u00fb8\u00fe\u0096\u00e3\u00a9q0\u00af\u007fy\u0099\u009d$@\u000fB\u00c0\u00ab\u00d8\u00c1\u0006U[\u00a8\u00fd\u00ba\u00bd\u00f3c\u00ff\u00d9\u008a\u00ee)C\u00b1\u00d0)\u00b3\u00db\u0000\u00dc\u0017\u00d5\\\bs\u00ef4\u009f\u008d'\u00e0\u00ec\u009a\u00c7iWi\u007fx%\u00e6\u00d0\u00b4\u00e7\u000b\u00e8<v\u00c6\u0010\u008eTm\u00c69~";
                  i2 = "\u00ecx*\u0090\u00e0$\u00cb\u00bd\u009f\u00db\n\u00bb5\u0083&b\u00e1\r\r\u00aa\r\u008e\u00ed\u001d\u00ddQ9=w\u008d~\u00cbI\u0093\u0099\u001b\u00d7\u00c6\u00b1\u00aaL\u00e4R\u009bf\u00f6\u00c9\u009e\u00ad\u0099\u00fb8\u00fe\u0096\u00e3\u00a9q0\u00af\u007fy\u0099\u009d$@\u000fB\u00c0\u00ab\u00d8\u00c1\u0006U[\u00a8\u00fd\u00ba\u00bd\u00f3c\u00ff\u00d9\u008a\u00ee)C\u00b1\u00d0)\u00b3\u00db\u0000\u00dc\u0017\u00d5\\\bs\u00ef4\u009f\u008d'\u00e0\u00ec\u009a\u00c7iWi\u007fx%\u00e6\u00d0\u00b4\u00e7\u000b\u00e8<v\u00c6\u0010\u008eTm\u00c69~"
                     .length();
                  c0 = '@';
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 8439;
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
            throw new RuntimeException("su/catlean/LoadingPanel", exception);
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
         throw new RuntimeException("su/catlean/LoadingPanel" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 12252;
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
            throw new RuntimeException("su/catlean/LoadingPanel", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         h[ix] = k;
      }

      return h[ix];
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
         throw new RuntimeException("su/catlean/LoadingPanel" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
