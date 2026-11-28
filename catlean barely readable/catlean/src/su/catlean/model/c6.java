package su.catlean.model;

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
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import org.jetbrains.annotations.NotNull;

public final class c6 {
   @NotNull
   public static final c6 H;
   @NotNull
   private static final Map S;
   private static Module[] T;
   private static final long a = xf.a(1306318713749807667L, 4758653883345185165L, MethodHandles.lookup().lookupClass()).a(121907244469389L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   private c6() {
   }

   @NotNull
   public final String Z(char param1, int param2, short param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/c6.txt]
   }

   static {
      long l1 = a ^ 138105796515894L;
      xm.a<"m">(null, 2580879337236124924L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[88];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/c6/2.txt>";
      int k1 = 6534 /* encrypted table #0, raw/blobs/c6/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label55:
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
                     c = new String[88];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[236];
                     int j = 0;
                     String s = "<encrypted string table #3 — raw/blobs/c6/3.txt>";
                     int k = 7720 /* encrypted table #1, raw/blobs/c6/1.txt */;
                     byte b0 = 0;

                     label37:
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
                                    H = new c6();
                                    Pair[] apair = new Pair[(int)along[135]];
                                    apair[0] = TuplesKt.to(0, a<"w">(14421, 5355713133070182045L ^ l1));
                                    apair[1] = TuplesKt.to(1, a<"w">(6824, 1716966327976150141L ^ l1));
                                    apair[2] = TuplesKt.to(2, a<"w">(2705, 2715470845822194793L ^ l1));
                                    apair[3] = TuplesKt.to(3, a<"w">(19247, 2581803093294749150L ^ l1));
                                    apair[4] = TuplesKt.to(4, a<"w">(1940, 6425610121013549423L ^ l1));
                                    apair[5] = TuplesKt.to((int)along[111], a<"w">(7133, 5177455100638971164L ^ l1));
                                    apair[(int)along[216]] = TuplesKt.to((int)along[37], a<"w">(24692, 1340493898741202607L ^ l1));
                                    apair[(int)along[115]] = TuplesKt.to((int)along[24], a<"w">(32345, 382312856014889143L ^ l1));
                                    apair[(int)along[54]] = TuplesKt.to((int)along[102], a<"w">(4661, 1733612233037335696L ^ l1));
                                    apair[(int)along[219]] = TuplesKt.to((int)along[215], a<"w">(12704, 8469775860848947038L ^ l1));
                                    apair[(int)along[42]] = TuplesKt.to((int)along[55], a<"w">(29142, 2719152079426760569L ^ l1));
                                    apair[(int)along[208]] = TuplesKt.to((int)along[142], "0");
                                    apair[(int)along[204]] = TuplesKt.to((int)along[94], "1");
                                    apair[(int)along[203]] = TuplesKt.to((int)along[43], "2");
                                    apair[(int)along[199]] = TuplesKt.to((int)along[123], "3");
                                    apair[(int)along[192]] = TuplesKt.to((int)along[66], "4");
                                    apair[(int)along[33]] = TuplesKt.to((int)along[213], "5");
                                    apair[(int)along[172]] = TuplesKt.to((int)along[196], "6");
                                    apair[(int)along[176]] = TuplesKt.to((int)along[155], "7");
                                    apair[(int)along[120]] = TuplesKt.to((int)along[72], "8");
                                    apair[(int)along[41]] = TuplesKt.to((int)along[61], "9");
                                    apair[(int)along[163]] = TuplesKt.to((int)along[80], a<"w">(27087, 77720089448265487L ^ l1));
                                    apair[(int)along[122]] = TuplesKt.to((int)along[140], a<"w">(14291, 6853983182701553962L ^ l1));
                                    apair[(int)along[59]] = TuplesKt.to((int)along[11], "A");
                                    apair[(int)along[226]] = TuplesKt.to((int)along[75], "B");
                                    apair[(int)along[12]] = TuplesKt.to((int)along[19], "C");
                                    apair[(int)along[130]] = TuplesKt.to((int)along[146], "D");
                                    apair[(int)along[210]] = TuplesKt.to((int)along[114], "E");
                                    apair[(int)along[118]] = TuplesKt.to((int)along[31], "F");
                                    apair[(int)along[109]] = TuplesKt.to((int)along[173], "G");
                                    apair[(int)along[105]] = TuplesKt.to((int)along[232], "H");
                                    apair[(int)along[38]] = TuplesKt.to((int)along[89], "I");
                                    apair[(int)along[205]] = TuplesKt.to((int)along[86], "J");
                                    apair[(int)along[217]] = TuplesKt.to((int)along[179], "K");
                                    apair[(int)along[83]] = TuplesKt.to((int)along[119], "L");
                                    apair[(int)along[20]] = TuplesKt.to((int)along[44], "M");
                                    apair[(int)along[133]] = TuplesKt.to((int)along[228], "N");
                                    apair[(int)along[166]] = TuplesKt.to((int)along[154], "O");
                                    apair[(int)along[223]] = TuplesKt.to((int)along[125], "P");
                                    apair[(int)along[10]] = TuplesKt.to((int)along[16], "Q");
                                    apair[(int)along[8]] = TuplesKt.to((int)along[4], "R");
                                    apair[(int)along[136]] = TuplesKt.to((int)along[211], "S");
                                    apair[(int)along[150]] = TuplesKt.to((int)along[97], "T");
                                    apair[(int)along[64]] = TuplesKt.to((int)along[195], "U");
                                    apair[(int)along[98]] = TuplesKt.to((int)along[21], "V");
                                    apair[(int)along[76]] = TuplesKt.to((int)along[129], "W");
                                    apair[(int)along[148]] = TuplesKt.to((int)along[143], "X");
                                    apair[(int)along[151]] = TuplesKt.to((int)along[67], "Y");
                                    apair[(int)along[149]] = TuplesKt.to((int)along[99], "Z");
                                    apair[(int)along[32]] = TuplesKt.to((int)along[106], a<"w">(8521, 9223250951356153850L ^ l1));
                                    apair[(int)along[107]] = TuplesKt.to((int)along[152], a<"w">(22552, 1957037692899493560L ^ l1));
                                    apair[(int)along[137]] = TuplesKt.to((int)along[103], a<"w">(16380, 7848117959946920232L ^ l1));
                                    apair[(int)along[139]] = TuplesKt.to((int)along[127], a<"w">(31586, 8221299813014873483L ^ l1));
                                    apair[(int)along[214]] = TuplesKt.to((int)along[63], a<"w">(2912, 6462872355093697942L ^ l1));
                                    apair[(int)along[77]] = TuplesKt.to((int)along[56], a<"w">(24565, 338310663645364548L ^ l1));
                                    apair[(int)along[79]] = TuplesKt.to((int)along[87], a<"w">(4138, 7788896934085250799L ^ l1));
                                    apair[(int)along[100]] = TuplesKt.to((int)along[189], a<"w">(15988, 6952021207895826605L ^ l1));
                                    apair[(int)along[121]] = TuplesKt.to((int)along[69], a<"w">(23641, 379918879141692093L ^ l1));
                                    apair[(int)along[104]] = TuplesKt.to((int)along[165], a<"w">(30647, 7459503587504662888L ^ l1));
                                    apair[(int)along[162]] = TuplesKt.to((int)along[78], a<"w">(29835, 3136330575055890981L ^ l1));
                                    apair[(int)along[177]] = TuplesKt.to((int)along[91], a<"w">(27411, 976736769732949499L ^ l1));
                                    apair[(int)along[13]] = TuplesKt.to((int)along[0], a<"w">(20551, 7107332942278135460L ^ l1));
                                    apair[(int)along[220]] = TuplesKt.to((int)along[221], a<"w">(32491, 7138261738674233408L ^ l1));
                                    apair[(int)along[171]] = TuplesKt.to((int)along[187], a<"w">(13343, 5068310344913742556L ^ l1));
                                    apair[(int)along[193]] = TuplesKt.to((int)along[92], a<"w">(10020, 5616901280326482377L ^ l1));
                                    apair[(int)along[144]] = TuplesKt.to((int)along[153], a<"w">(4406, 7720867322572918768L ^ l1));
                                    apair[(int)along[167]] = TuplesKt.to((int)along[218], a<"w">(21805, 357767708993096641L ^ l1));
                                    apair[(int)along[116]] = TuplesKt.to((int)along[28], a<"w">(19827, 5585635550901080988L ^ l1));
                                    apair[(int)along[26]] = TuplesKt.to((int)along[124], a<"w">(6638, 2717416852588939047L ^ l1));
                                    apair[(int)along[58]] = TuplesKt.to((int)along[18], a<"w">(1137, 5686563101193820865L ^ l1));
                                    apair[(int)along[194]] = TuplesKt.to((int)along[161], a<"w">(11608, 7318418022831059880L ^ l1));
                                    apair[(int)along[3]] = TuplesKt.to((int)along[84], a<"w">(1969, 2826080680495864141L ^ l1));
                                    apair[(int)along[90]] = TuplesKt.to((int)along[108], a<"w">(14950, 6347105806480893120L ^ l1));
                                    apair[(int)along[201]] = TuplesKt.to((int)along[158], a<"w">(24757, 2670172586020257374L ^ l1));
                                    apair[(int)along[227]] = TuplesKt.to((int)along[30], a<"w">(30922, 2289055818733463144L ^ l1));
                                    apair[(int)along[49]] = TuplesKt.to((int)along[222], a<"w">(21335, 175883520319163901L ^ l1));
                                    apair[(int)along[45]] = TuplesKt.to((int)along[22], a<"w">(8909, 2594921008067869817L ^ l1));
                                    apair[(int)along[27]] = TuplesKt.to((int)along[34], a<"w">(1301, 1384235554671549415L ^ l1));
                                    apair[(int)along[50]] = TuplesKt.to((int)along[47], a<"w">(16308, 3030027695081775376L ^ l1));
                                    apair[(int)along[23]] = TuplesKt.to((int)along[70], a<"w">(20772, 362552691055955927L ^ l1));
                                    apair[(int)along[7]] = TuplesKt.to((int)along[209], a<"w">(28822, 7595547749693632036L ^ l1));
                                    apair[(int)along[51]] = TuplesKt.to((int)along[174], a<"w">(6909, 9110914004080510044L ^ l1));
                                    apair[(int)along[52]] = TuplesKt.to((int)along[15], a<"w">(26280, 8034137813031794787L ^ l1));
                                    apair[(int)along[197]] = TuplesKt.to((int)along[145], a<"w">(11519, 4179020673013051950L ^ l1));
                                    apair[(int)along[235]] = TuplesKt.to((int)along[186], a<"w">(15068, 3765128661798347795L ^ l1));
                                    apair[(int)along[9]] = TuplesKt.to((int)along[117], a<"w">(1712, 4347300032096065642L ^ l1));
                                    apair[(int)along[147]] = TuplesKt.to((int)along[101], a<"w">(28654, 3382562478644539682L ^ l1));
                                    apair[(int)along[65]] = TuplesKt.to((int)along[156], a<"w">(14173, 7667611099223255434L ^ l1));
                                    apair[(int)along[225]] = TuplesKt.to((int)along[2], a<"w">(4989, 3036630410048982447L ^ l1));
                                    apair[(int)along[126]] = TuplesKt.to((int)along[231], a<"w">(10329, 4101030967471535779L ^ l1));
                                    apair[(int)along[17]] = TuplesKt.to((int)along[178], a<"w">(10160, 8749876611355343172L ^ l1));
                                    apair[(int)along[5]] = TuplesKt.to((int)along[60], a<"w">(2330, 6227953340564821961L ^ l1));
                                    apair[(int)along[168]] = TuplesKt.to((int)along[233], a<"w">(1510, 3682431415115471656L ^ l1));
                                    apair[(int)along[141]] = TuplesKt.to((int)along[160], a<"w">(6616, 5656422735198897965L ^ l1));
                                    apair[(int)along[110]] = TuplesKt.to((int)along[82], a<"w">(31390, 6671609243432920119L ^ l1));
                                    apair[(int)along[113]] = TuplesKt.to((int)along[6], a<"w">(23438, 5712503068523857193L ^ l1));
                                    apair[(int)along[25]] = TuplesKt.to((int)along[198], a<"w">(4453, 878426346398830504L ^ l1));
                                    apair[(int)along[93]] = TuplesKt.to((int)along[206], a<"w">(17065, 309022472903433326L ^ l1));
                                    apair[(int)along[159]] = TuplesKt.to((int)along[46], a<"w">(25436, 2253730997228912060L ^ l1));
                                    apair[(int)along[48]] = TuplesKt.to((int)along[35], a<"w">(9633, 7778540065680194306L ^ l1));
                                    apair[(int)along[112]] = TuplesKt.to((int)along[184], a<"w">(3799, 2521676864911200353L ^ l1));
                                    apair[(int)along[230]] = TuplesKt.to((int)along[200], a<"w">(17671, 8222494092698917858L ^ l1));
                                    apair[(int)along[29]] = TuplesKt.to((int)along[71], a<"w">(29958, 6375173264421825459L ^ l1));
                                    apair[(int)along[132]] = TuplesKt.to((int)along[68], a<"w">(16054, 3021797019167055978L ^ l1));
                                    apair[(int)along[14]] = TuplesKt.to((int)along[157], a<"w">(28535, 4830468659422867862L ^ l1));
                                    apair[(int)along[128]] = TuplesKt.to((int)along[73], a<"w">(12670, 4919841230079913942L ^ l1));
                                    apair[(int)along[175]] = TuplesKt.to((int)along[74], a<"w">(21535, 7647062230614739624L ^ l1));
                                    apair[(int)along[169]] = TuplesKt.to((int)along[40], a<"w">(19996, 8174099656567066817L ^ l1));
                                    apair[(int)along[81]] = TuplesKt.to((int)along[57], a<"w">(11977, 6689741782038442084L ^ l1));
                                    apair[(int)along[182]] = TuplesKt.to((int)along[170], a<"w">(16110, 8771149921525358636L ^ l1));
                                    apair[(int)along[164]] = TuplesKt.to((int)along[190], a<"w">(19382, 3636405451809297748L ^ l1));
                                    apair[(int)along[36]] = TuplesKt.to((int)along[185], a<"w">(20299, 8875984564766216630L ^ l1));
                                    apair[(int)along[131]] = TuplesKt.to((int)along[183], a<"w">(4580, 9074690922518826766L ^ l1));
                                    apair[(int)along[181]] = TuplesKt.to((int)along[224], a<"w">(27792, 6071211411643282004L ^ l1));
                                    apair[(int)along[134]] = TuplesKt.to((int)along[96], a<"w">(15160, 2066851135098840543L ^ l1));
                                    apair[(int)along[188]] = TuplesKt.to((int)along[191], a<"w">(652, 6321751206553148486L ^ l1));
                                    apair[(int)along[229]] = TuplesKt.to((int)along[180], a<"w">(14004, 899411187954051178L ^ l1));
                                    apair[(int)along[202]] = TuplesKt.to((int)along[62], a<"w">(24865, 3436136511763464135L ^ l1));
                                    apair[(int)along[212]] = TuplesKt.to((int)along[53], a<"w">(26411, 6200304751320611284L ^ l1));
                                    apair[(int)along[1]] = TuplesKt.to((int)along[88], a<"w">(1248, 7171269106337208855L ^ l1));
                                    apair[(int)along[95]] = TuplesKt.to((int)along[85], a<"w">(25979, 404814981347687341L ^ l1));
                                    apair[(int)along[39]] = TuplesKt.to((int)along[234], a<"w">(25291, 5547349036049972251L ^ l1));
                                    apair[(int)along[207]] = TuplesKt.to((int)along[138], a<"w">(12308, 4679261121090481848L ^ l1));
                                    S = MapsKt.mapOf(apair);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < k) {
                                    continue label37;
                                 }

                                 s = "0\u00b4Mjw\u00cc\u0000?\u00c4\u00ce\u0096C/\u0093I\u00c7";
                                 k = "0\u00b4Mjw\u00cc\u0000?\u00c4\u00ce\u0096C/\u0093I\u00c7".length();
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
                     continue label55;
                  }

                  s1 = "\u00b7/\u0000\u0013\u0011,QH\u008e\u000f\u000e\u00e3\u009c`\u00fc';\u0003\u0013Z\u00ed{\u008d\u00d5\u00be\u00e7\u00fb/\u00e2\u0007\u0012\u009e\u0010\u0088\u0097\u001f\u0083S\u00e4\u00a7\u00f4Gw(\b\u00b4/\u007f\u00bf";
                  k1 = "\u00b7/\u0000\u0013\u0011,QH\u008e\u000f\u000e\u00e3\u009c`\u00fc';\u0003\u0013Z\u00ed{\u008d\u00d5\u00be\u00e7\u00fb/\u00e2\u0007\u0012\u009e\u0010\u0088\u0097\u001f\u0083S\u00e4\u00a7\u00f4Gw(\b\u00b4/\u007f\u00bf"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void T(Module[] var0) {
      T = var0;
   }

   public static Module[] Q() {
      return T;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 31878;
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
            throw new RuntimeException("su/catlean/c6", exception);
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
         throw new RuntimeException("su/catlean/c6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
