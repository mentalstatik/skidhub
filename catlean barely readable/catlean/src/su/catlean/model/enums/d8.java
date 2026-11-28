package su.catlean.model.enums;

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
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

public enum d8 {
   public static final d8 AM;
   public static final d8 AR;
   public static final d8 EU;
   public static final d8 BN;
   public static final d8 BG;
   public static final d8 CA;
   public static final d8 CHR;
   public static final d8 HR;
   public static final d8 CS;
   public static final d8 DA;
   public static final d8 NL;
   public static final d8 EN;
   public static final d8 ET;
   public static final d8 FIL;
   public static final d8 FI;
   public static final d8 FR;
   public static final d8 DE;
   public static final d8 EL;
   public static final d8 GU;
   public static final d8 IW;
   public static final d8 HI;
   public static final d8 HU;
   public static final d8 IS;
   public static final d8 ID;
   public static final d8 IT;
   public static final d8 JA;
   public static final d8 KN;
   public static final d8 KO;
   public static final d8 LV;
   public static final d8 LT;
   public static final d8 MS;
   public static final d8 ML;
   public static final d8 MR;
   public static final d8 NO;
   public static final d8 PL;
   public static final d8 RO;
   public static final d8 RU;
   public static final d8 SR;
   public static final d8 SK;
   public static final d8 SL;
   public static final d8 ES;
   public static final d8 SW;
   public static final d8 SV;
   public static final d8 TA;
   public static final d8 TE;
   public static final d8 TH;
   public static final d8 TR;
   public static final d8 UR;
   public static final d8 UK;
   public static final d8 VI;
   public static final d8 CY;
   public static final d8 CN;
   private static final d8[] C;
   private static final EnumEntries j;
   private static int R;
   private static final long a = xf.a(-1598113571011564786L, 7467510605764576991L, MethodHandles.lookup().lookupClass()).a(221932620829630L);
   private static final long[] b;
   private static final Integer[] c;
   private static final Map d;

   private d8() {
   }

   @NotNull
   public static EnumEntries S() {
      return j;
   }

   private static final d8[] p(short var0, int var1, int var2) {
      long i = ((long)var0 << 48 | (long)var1 << 32 >>> 16 | (long)var2 << 48 >>> 48) ^ a;
      d8[] ad8 = new d8[a<"x">(14284, 9069520298860334485L ^ i)];
      ad8[0] = AM;
      ad8[1] = AR;
      ad8[2] = EU;
      ad8[3] = BN;
      ad8[4] = BG;
      ad8[5] = CA;
      ad8[a<"x">(15232, 3608084696799953335L ^ i)] = CHR;
      ad8[a<"x">(2254, 1837342913438216888L ^ i)] = HR;
      ad8[a<"x">(18257, 7628723580314795271L ^ i)] = CS;
      ad8[a<"x">(7319, 5042876860880610996L ^ i)] = DA;
      ad8[a<"x">(28827, 4434975583072324342L ^ i)] = NL;
      ad8[a<"x">(30924, 4542655545639535357L ^ i)] = EN;
      ad8[a<"x">(5997, 8497429826525916473L ^ i)] = ET;
      ad8[a<"x">(11523, 8510429323569583927L ^ i)] = FIL;
      ad8[a<"x">(6702, 2867392699808473097L ^ i)] = FI;
      ad8[a<"x">(21681, 2217618280438476532L ^ i)] = FR;
      ad8[a<"x">(31325, 5943865567999688726L ^ i)] = DE;
      ad8[a<"x">(8922, 2023915183198230690L ^ i)] = EL;
      ad8[a<"x">(14400, 8329823349087584880L ^ i)] = GU;
      ad8[a<"x">(12742, 2767951313871653884L ^ i)] = IW;
      ad8[a<"x">(26602, 6641664727355727306L ^ i)] = HI;
      ad8[a<"x">(19049, 3498362405660340225L ^ i)] = HU;
      ad8[a<"x">(26691, 9179572445630370340L ^ i)] = IS;
      ad8[a<"x">(3007, 8341997004735246804L ^ i)] = ID;
      ad8[a<"x">(14273, 7229521427346574768L ^ i)] = IT;
      ad8[a<"x">(32383, 3136486496822330423L ^ i)] = JA;
      ad8[a<"x">(18005, 3022187934144740365L ^ i)] = KN;
      ad8[a<"x">(7890, 3916726107969709218L ^ i)] = KO;
      ad8[a<"x">(5830, 6845635664366496948L ^ i)] = LV;
      ad8[a<"x">(19588, 3702798791069808330L ^ i)] = LT;
      ad8[a<"x">(2260, 1003127862066868893L ^ i)] = MS;
      ad8[a<"x">(18131, 297644396921830553L ^ i)] = ML;
      ad8[a<"x">(7961, 3352527694251287901L ^ i)] = MR;
      ad8[a<"x">(11223, 3328299432002769334L ^ i)] = NO;
      ad8[a<"x">(5129, 1893600722135739949L ^ i)] = PL;
      ad8[a<"x">(32641, 907770798171948498L ^ i)] = RO;
      ad8[a<"x">(4348, 8678648505039022813L ^ i)] = RU;
      ad8[a<"x">(31357, 6513054148492066817L ^ i)] = SR;
      ad8[a<"x">(17004, 5694629126258276426L ^ i)] = SK;
      ad8[a<"x">(9571, 7970924129026891599L ^ i)] = SL;
      ad8[a<"x">(29592, 629887874407172588L ^ i)] = ES;
      ad8[a<"x">(2896, 7955595219808186646L ^ i)] = SW;
      ad8[a<"x">(4934, 6374287599781603594L ^ i)] = SV;
      ad8[a<"x">(970, 554705952979384713L ^ i)] = TA;
      ad8[a<"x">(9077, 5504395415500839210L ^ i)] = TE;
      ad8[a<"x">(29525, 571155923746359611L ^ i)] = TH;
      ad8[a<"x">(22484, 2029297231056317935L ^ i)] = TR;
      ad8[a<"x">(14160, 6356583558460886274L ^ i)] = UR;
      ad8[a<"x">(24466, 3606525705935758817L ^ i)] = UK;
      ad8[a<"x">(24432, 3391197987976553737L ^ i)] = VI;
      ad8[a<"x">(37, 3327078631357348423L ^ i)] = CY;
      ad8[a<"x">(6645, 2469802456360215482L ^ i)] = CN;
      return ad8;
   }

   static {
      long l1 = a ^ 20022154614943L;
      long l3 = l1 ^ 55843618153279L;
      int i2 = (int)((l1 ^ 55843618153279L) >>> 48);
      int j2 = (int)((l1 ^ 55843618153279L) << 16 >>> 32);
      int k2 = (int)(l3 << 48 >>> 48);
      if (xm.a<"m">(3205553174526779572L, l1) != 0) {
         xm.a<"m">(83, 3248447218592859207L, l1);
      }

      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[52];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/d8/2.txt>";
      int k1 = 1704 /* encrypted table #0, raw/blobs/d8/0.txt */;
      char c0 = '\b';
      int l2 = -1;

      label58:
      while (true) {
         String s2 = s1.substring(++l2, l2 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((l2 += c0) >= k1) {
                     d = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[93];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/d8/3.txt>";
                     int k = 2888 /* encrypted table #1, raw/blobs/d8/1.txt */;
                     byte b0 = 0;

                     label40:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int i3 = jx++;
                        long j3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = j3;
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
                           long k3 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[i3] = k3;
                                 if (b0 >= k) {
                                    b = along;
                                    c = new Integer[93];
                                    AM = new d8();
                                    AR = new d8();
                                    EU = new d8();
                                    BN = new d8();
                                    BG = new d8();
                                    CA = new d8();
                                    CHR = new d8();
                                    HR = new d8();
                                    CS = new d8();
                                    DA = new d8();
                                    NL = new d8();
                                    EN = new d8();
                                    ET = new d8();
                                    FIL = new d8();
                                    FI = new d8();
                                    FR = new d8();
                                    DE = new d8();
                                    EL = new d8();
                                    GU = new d8();
                                    IW = new d8();
                                    HI = new d8();
                                    HU = new d8();
                                    IS = new d8();
                                    ID = new d8();
                                    IT = new d8();
                                    JA = new d8();
                                    KN = new d8();
                                    KO = new d8();
                                    LV = new d8();
                                    LT = new d8();
                                    MS = new d8();
                                    ML = new d8();
                                    MR = new d8();
                                    NO = new d8();
                                    PL = new d8();
                                    RO = new d8();
                                    RU = new d8();
                                    SR = new d8();
                                    SK = new d8();
                                    SL = new d8();
                                    ES = new d8();
                                    SW = new d8();
                                    SV = new d8();
                                    TA = new d8();
                                    TE = new d8();
                                    TH = new d8();
                                    TR = new d8();
                                    UR = new d8();
                                    UK = new d8();
                                    VI = new d8();
                                    CY = new d8();
                                    CN = new d8();
                                    C = p((short)i2, j2, k2);
                                    j = EnumEntriesKt.enumEntries(C);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = k3;
                                 if (b0 < k) {
                                    continue label40;
                                 }

                                 s = "\u009c\u00fa^\u00dev\u00fe\u00c7J\u0093\u00dc\r\u00db\u0001\u00fb\u0015\u00b6";
                                 k = "\u009c\u00fa^\u00dev\u00fe\u00c7J\u0093\u00dc\r\u00db\u0001\u00fb\u0015\u00b6".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
                           j3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(l2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((l2 += c0) < k1) {
                     c0 = s1.charAt(l2);
                     continue label58;
                  }

                  s1 = "AN\u0004\u00ca\u0086r\u000b\u00a9\b \u009b\u00bf!\u0003\u00e7\u00bf\u00cb";
                  k1 = "AN\u0004\u00ca\u0086r\u000b\u00a9\b \u009b\u00bf!\u0003\u00e7\u00bf\u00cb".length();
                  c0 = '\b';
                  l2 = -1;
            }

            s2 = s1.substring(++l2, l2 + c0);
            b1 = 0;
         }
      }
   }

   public static void L(int var0) {
      R = var0;
   }

   public static int t() {
      return R;
   }

   public static int e() {
      int i = t();

      try {
         return i == 0 ? 102 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int i = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[i++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[i++] = c0;
         } else if (k < jx - 2) {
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

   private static int a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 16832;
      if (c[i] == null) {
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
         long jx = b[i];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])d.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               d.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/d8", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         c[i] = k;
      }

      return c[i];
   }

   private static int a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = a(i, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/d8" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
