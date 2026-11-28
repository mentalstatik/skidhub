package su.catlean.module.misc;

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
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.SendPacket;
import su.catlean.module.Module;

public final class ChatItemShare extends Module {
   @NotNull
   public static final ChatItemShare h;
   @NotNull
   private static final StringSetting g;
   @NotNull
   private static final StringSetting G;
   @NotNull
   private static final BoolSetting n;
   @NotNull
   private static final String[] T;
   @Nullable
   private static String t;
   private static final long a = xf.a(-4081152948390097395L, 3460545251942009172L, MethodHandles.lookup().lookupClass()).a(194366621419928L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long[] i;
   private static final Integer[] j;
   private static final Map o;

   private ChatItemShare(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 57748603389477L;
      super(b<"a">(16074, 5013734213788398579L ^ var1), SubCategories.K(), null, ix, 4, null);
   }

   private final String r(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 114106375616846L;
      return (String)g.p(this, ix, Y[0]);
   }

   private final String y(short var1, long var2) {
      long ix = ((long)var1 << 48 | var2 << 16 >>> 16) ^ a;
      long jx = ix ^ 22348629927877L;
      return (String)G.p(this, jx, Y[1]);
   }

   private final boolean c(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 20128152200199L;
      return (Boolean)n.p(this, ix, Y[2]);
   }

   @NotNull
   public final String[] w() {
      return T;
   }

   @Flow
   private final void D(SendPacket param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ChatItemShare.txt]
   }

   static {
      long l1 = a ^ 20555989020991L;
      long i2 = l1 ^ 130174438446234L;
      long j2 = l1 ^ 16300999166449L;
      long j4 = l1 ^ 89732147163148L;
      int k2 = (int)((l1 ^ 89732147163148L) >>> 48);
      int l2 = (int)((l1 ^ 89732147163148L) << 16 >>> 32);
      int i3 = (int)(j4 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[78];
      int j1 = 0;
      String s1 = "<encrypted string table #2 — raw/blobs/ChatItemShare/2.txt>";
      int k1 = 5913 /* encrypted table #0, raw/blobs/ChatItemShare/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++j3, j3 + c0);
         byte b1 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = b(abyte2).intern();
            switch (b1) {
               case 0:
                  astring[j1++] = s3;
                  if ((j3 += c0) >= k1) {
                     c = astring;
                     d = new String[78];
                     o = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[61];
                     int jx = 0;
                     String s = "<encrypted string table #3 — raw/blobs/ChatItemShare/3.txt>";
                     int k = 1887 /* encrypted table #1, raw/blobs/ChatItemShare/1.txt */;
                     byte b0 = 0;

                     label36:
                     while (true) {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        int k3 = jx++;
                        long l3 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b4 = -1;

                        while (true) {
                           long l = l3;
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
                           long i4 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b4) {
                              case 0:
                                 along1[k3] = i4;
                                 if (b0 >= k) {
                                    i = along;
                                    j = new Integer[61];
                                    KProperty[] akproperty = new KProperty[]{
                                       new PropertyReference1Impl(
                                          ChatItemShare.class, b<"a">(20029, 8972952892651258123L ^ l1), b<"a">(19087, 5853376886457320835L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ChatItemShare.class, b<"a">(24798, 1017936382341312422L ^ l1), b<"a">(9247, 5691055852574944030L ^ l1), 0
                                       ),
                                       new PropertyReference1Impl(
                                          ChatItemShare.class, b<"a">(25828, 5709525193147968509L ^ l1), b<"a">(23751, 4531066683340444659L ^ l1), 0
                                       )
                                    };
                                    Y = akproperty;
                                    h = new ChatItemShare(i2);
                                    g = SettingFactory.r(
                                       h,
                                       (char)k2,
                                       b<"a">(1058, 1390871274378595104L ^ l1),
                                       b<"a">(6968, 7209828329609696278L ^ l1),
                                       l2,
                                       null,
                                       null,
                                       c<"f">(19047, 9014280335254038483L ^ l1),
                                       null,
                                       (short)i3
                                    );
                                    G = SettingFactory.r(
                                       h,
                                       (char)k2,
                                       b<"a">(18788, 6421329483356947993L ^ l1),
                                       b<"a">(3217, 9091154682514080653L ^ l1),
                                       l2,
                                       null,
                                       null,
                                       c<"f">(15483, 528576826364973526L ^ l1),
                                       null,
                                       (short)i3
                                    );
                                    n = SettingFactory.r(h, b<"a">(9569, 7821741901416606289L ^ l1), true, null, null, c<"f">(15483, 528576826364973526L ^ l1), j2, null);
                                    String[] astring1 = new String[c<"f">(24768, 5367560788613893496L ^ l1)];
                                    astring1[0] = b<"a">(2250, 391642197577795525L ^ l1);
                                    astring1[1] = b<"a">(12534, 8851511941408669671L ^ l1);
                                    astring1[2] = b<"a">(15583, 7594885149021615068L ^ l1);
                                    astring1[3] = b<"a">(9617, 8553318014244629125L ^ l1);
                                    astring1[4] = b<"a">(13059, 5383247078858079262L ^ l1);
                                    astring1[5] = b<"a">(32506, 6867348256643281374L ^ l1);
                                    astring1[c<"f">(13886, 5395145345120328577L ^ l1)] = b<"a">(23669, 4687185237061129054L ^ l1);
                                    astring1[c<"f">(22215, 4254078071590566753L ^ l1)] = b<"a">(16329, 4496260099385766098L ^ l1);
                                    astring1[c<"f">(2741, 5717428198688220963L ^ l1)] = b<"a">(28230, 7894899871432368500L ^ l1);
                                    astring1[c<"f">(4316, 4646152136242167154L ^ l1)] = b<"a">(32466, 6346450346974867946L ^ l1);
                                    astring1[c<"f">(23566, 1912368206985605567L ^ l1)] = b<"a">(221, 7541184816349614042L ^ l1);
                                    astring1[c<"f">(31424, 3630490594125092673L ^ l1)] = b<"a">(6241, 3425404539449317214L ^ l1);
                                    astring1[c<"f">(15483, 528576826364973526L ^ l1)] = b<"a">(14230, 7012375492482021539L ^ l1);
                                    astring1[c<"f">(2170, 4694975713285629397L ^ l1)] = b<"a">(31956, 7849719603000538059L ^ l1);
                                    astring1[c<"f">(26945, 8823144730258113789L ^ l1)] = b<"a">(16223, 5812396664182419578L ^ l1);
                                    astring1[c<"f">(32493, 2555165629121991539L ^ l1)] = b<"a">(1571, 5364334298509281550L ^ l1);
                                    astring1[c<"f">(15406, 4154619304655180221L ^ l1)] = b<"a">(3995, 2281567120070115506L ^ l1);
                                    astring1[c<"f">(30645, 5517345378653116939L ^ l1)] = b<"a">(27976, 653695271589798472L ^ l1);
                                    astring1[c<"f">(23098, 7355447469221132213L ^ l1)] = b<"a">(8241, 1178945800911564621L ^ l1);
                                    astring1[c<"f">(1328, 6955770399678326922L ^ l1)] = b<"a">(13310, 8108662911631244505L ^ l1);
                                    astring1[c<"f">(11864, 7781062663710360532L ^ l1)] = b<"a">(4455, 6717840696683437680L ^ l1);
                                    astring1[c<"f">(32460, 6349650850667434820L ^ l1)] = b<"a">(14311, 6774039147086788863L ^ l1);
                                    astring1[c<"f">(1430, 7809106161878886422L ^ l1)] = b<"a">(24962, 6456988668980129521L ^ l1);
                                    astring1[c<"f">(28945, 6865616302648597684L ^ l1)] = b<"a">(31914, 7729524150463067056L ^ l1);
                                    astring1[c<"f">(8556, 1933141311466818783L ^ l1)] = b<"a">(17257, 5735231657336163398L ^ l1);
                                    astring1[c<"f">(15723, 3495250149912269054L ^ l1)] = b<"a">(26476, 4640407881992300567L ^ l1);
                                    astring1[c<"f">(7412, 3774509438706577737L ^ l1)] = b<"a">(17332, 8054872926840671363L ^ l1);
                                    astring1[c<"f">(29339, 5114520258398625551L ^ l1)] = b<"a">(15040, 7225689621337814486L ^ l1);
                                    astring1[c<"f">(12832, 5514763305748520878L ^ l1)] = b<"a">(26506, 1070793313577887989L ^ l1);
                                    astring1[c<"f">(1745, 5278166363047095122L ^ l1)] = b<"a">(6799, 8834690914487768499L ^ l1);
                                    astring1[c<"f">(6848, 8619114031376922438L ^ l1)] = b<"a">(29966, 5558829670372997683L ^ l1);
                                    astring1[c<"f">(30590, 1872629831856593607L ^ l1)] = b<"a">(7426, 6244618230442594875L ^ l1);
                                    astring1[c<"f">(21425, 7171218446806433286L ^ l1)] = b<"a">(26639, 6742198356973315846L ^ l1);
                                    astring1[c<"f">(22801, 1344354147574920331L ^ l1)] = b<"a">(13424, 4704281623824415574L ^ l1);
                                    astring1[c<"f">(22156, 7928847434236214027L ^ l1)] = b<"a">(29253, 7848823665543544142L ^ l1);
                                    astring1[c<"f">(21142, 6996252736468074259L ^ l1)] = b<"a">(6315, 3915363572577048457L ^ l1);
                                    astring1[c<"f">(25257, 5194021214443671353L ^ l1)] = b<"a">(17639, 2620828435387763682L ^ l1);
                                    astring1[c<"f">(11699, 5246212781824393247L ^ l1)] = b<"a">(13329, 1121687588736940827L ^ l1);
                                    astring1[c<"f">(5261, 7624291961387579669L ^ l1)] = b<"a">(22977, 781764293440526011L ^ l1);
                                    astring1[c<"f">(23080, 4124809594355922851L ^ l1)] = b<"a">(3566, 4134407473687462594L ^ l1);
                                    astring1[c<"f">(20054, 7022847515992826852L ^ l1)] = b<"a">(27224, 6181120918412944715L ^ l1);
                                    astring1[c<"f">(30458, 1427632041628375897L ^ l1)] = b<"a">(18861, 5103544636101379804L ^ l1);
                                    astring1[c<"f">(30638, 4268763043329808951L ^ l1)] = b<"a">(12855, 8596735946525949218L ^ l1);
                                    astring1[c<"f">(29673, 9158532881760296512L ^ l1)] = b<"a">(25843, 639814734253484935L ^ l1);
                                    astring1[c<"f">(4444, 6644953865333177566L ^ l1)] = b<"a">(22125, 1229584607046949207L ^ l1);
                                    astring1[c<"f">(21452, 8382145865418849883L ^ l1)] = b<"a">(23161, 4607038101607109962L ^ l1);
                                    astring1[c<"f">(13263, 948735630981455426L ^ l1)] = b<"a">(31767, 3910775419560981286L ^ l1);
                                    astring1[c<"f">(13617, 1994686343926339771L ^ l1)] = b<"a">(22770, 6124502417710241664L ^ l1);
                                    astring1[c<"f">(27357, 6485836372635649862L ^ l1)] = b<"a">(16213, 9121614158973579380L ^ l1);
                                    astring1[c<"f">(2104, 1856534386026472874L ^ l1)] = b<"a">(24287, 3764244972210508277L ^ l1);
                                    astring1[c<"f">(1359, 8334676095897987310L ^ l1)] = b<"a">(10377, 1808126205334529933L ^ l1);
                                    astring1[c<"f">(25266, 7862179173012148013L ^ l1)] = b<"a">(15373, 2317679971459445624L ^ l1);
                                    astring1[c<"f">(13252, 7554911471177260632L ^ l1)] = b<"a">(19632, 2387699190761866176L ^ l1);
                                    astring1[c<"f">(12355, 327532442289987061L ^ l1)] = b<"a">(27523, 2301307038143079613L ^ l1);
                                    astring1[c<"f">(24407, 3336233482393596656L ^ l1)] = b<"a">(530, 7856319300900425009L ^ l1);
                                    astring1[c<"f">(12686, 2781632677815737375L ^ l1)] = b<"a">(21147, 2445377577945390493L ^ l1);
                                    astring1[c<"f">(5627, 872239214099822670L ^ l1)] = b<"a">(28235, 8325413296103580011L ^ l1);
                                    astring1[c<"f">(761, 2483961478748827504L ^ l1)] = b<"a">(14495, 8072226450763626470L ^ l1);
                                    astring1[c<"f">(10645, 2962462504437990455L ^ l1)] = b<"a">(2160, 6879623902372398968L ^ l1);
                                    astring1[c<"f">(11295, 6249800907108303295L ^ l1)] = b<"a">(27607, 7875235083874624748L ^ l1);
                                    astring1[c<"f">(182, 4158805859052383506L ^ l1)] = b<"a">(5871, 114034134210648546L ^ l1);
                                    astring1[c<"f">(20805, 723772531545357557L ^ l1)] = b<"a">(13765, 4556177368675990229L ^ l1);
                                    astring1[c<"f">(22395, 78950007250565887L ^ l1)] = b<"a">(10088, 4207810466828199958L ^ l1);
                                    astring1[c<"f">(18799, 3743025234965275860L ^ l1)] = b<"a">(19404, 2219393856580797650L ^ l1);
                                    T = astring1;
                                    return;
                                 }
                                 break;
                              default:
                                 along1[k3] = i4;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "4;w\u000f<\u0095\u00c6\u00a17\u00f3\u008a\u00c9*\u00c7\\\u00f0";
                                 k = "4;w\u000f<\u0095\u00c6\u00a17\u00f3\u008a\u00c9*\u00c7\\\u00f0".length();
                                 b0 = 0;
                           }

                           byte b3 = b0;
                           b0 += 8;
                           abyte = s.substring(b3, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           k3 = jx++;
                           l3 = (abyte[0] & 255L) << 56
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

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label54;
                  }

                  s1 = "I:\u00b8\u000b\u00ba\u0084V\u00f9\n\u009f\u00b0\u00b4\u00beikU\u0010\u00a4o\u00d9<Pp.\u00adi=\u0093\u00d1\u00d9H\t\u00e3";
                  k1 = "I:\u00b8\u000b\u00ba\u0084V\u00f9\n\u009f\u00b0\u00b4\u00beikU\u0010\u00a4o\u00d9<Pp.\u00adi=\u0093\u00d1\u00d9H\t\u00e3".length();
                  c0 = 16;
                  j3 = -1;
            }

            s2 = s1.substring(++j3, j3 + c0);
            b1 = 0;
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 10411;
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
            throw new RuntimeException("su/catlean/a1", exception);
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
         throw new RuntimeException("su/catlean/a1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int c(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 18951;
      if (j[ix] == null) {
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
         long jx = i[ix];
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
            throw new RuntimeException("su/catlean/a1", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         j[ix] = k;
      }

      return j[ix];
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
         throw new RuntimeException("su/catlean/a1" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
