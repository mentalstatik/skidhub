package su.catlean.game;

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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.player.PlayerModel;
import org.jetbrains.annotations.NotNull;

public enum zz {
   @NotNull
   private final Function1 t;
   @NotNull
   private final Function1 y;
   private final double Z;
   private final double j;
   public static final zz HEAD;
   public static final zz BODY;
   public static final zz LEFT_ARM;
   public static final zz RIGHT_ARM;
   public static final zz LEFT_LEG;
   public static final zz RIGHT_LEG;
   private static String O;
   private static final long a = xf.a(-9172175526781837378L, 6161491664434890498L, MethodHandles.lookup().lookupClass()).a(61515848313989L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long g;

   private zz(Function1 var3, Function1 var4, double var5, double var7) {
      this.t = var3;
      this.y = var4;
      this.Z = var5;
      this.j = var7;
   }

   @NotNull
   public final Function1 h() {
      return this.t;
   }

   @NotNull
   public final Function1 l() {
      return this.y;
   }

   public final double H() {
      return this.Z;
   }

   public final double g() {
      return this.j;
   }

   @NotNull
   public static EnumEntries z() {
      return f;
   }

   private static final ModelPart M(PlayerModel var0) {
      long i = a ^ 118451703199185L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926678555958526160L ^ i));
      ModelPart modelpart = var0.head;
      Intrinsics.checkNotNullExpressionValue(var0.head, a<"r">(9623, 6168848614870380174L ^ i));
      return modelpart;
   }

   private static final ModelPart s(PlayerModel var0) {
      long i = a ^ 95933092264752L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926665039735328305L ^ i));
      ModelPart modelpart = var0.hat;
      Intrinsics.checkNotNullExpressionValue(var0.hat, a<"r">(21265, 7400581011459331809L ^ i));
      return modelpart;
   }

   private static final ModelPart P(PlayerModel var0) {
      long i = a ^ 104796381826811L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926656235539577850L ^ i));
      ModelPart modelpart = var0.body;
      Intrinsics.checkNotNullExpressionValue(var0.body, a<"r">(28331, 6075100576037854858L ^ i));
      return modelpart;
   }

   private static final ModelPart V(PlayerModel var0) {
      long i = a ^ 130326041813124L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926701625398859141L ^ i));
      ModelPart modelpart = var0.jacket;
      Intrinsics.checkNotNullExpressionValue(var0.jacket, a<"r">(2563, 717320030054782024L ^ i));
      return modelpart;
   }

   private static final ModelPart b(PlayerModel var0) {
      long i = a ^ 67038205433126L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926761278585413671L ^ i));
      ModelPart modelpart = var0.leftArm;
      Intrinsics.checkNotNullExpressionValue(var0.leftArm, a<"r">(29341, 8278043374480218493L ^ i));
      return modelpart;
   }

   private static final ModelPart y(PlayerModel var0) {
      long i = a ^ 97461972577095L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926659971814350406L ^ i));
      ModelPart modelpart = var0.leftSleeve;
      Intrinsics.checkNotNullExpressionValue(var0.leftSleeve, a<"r">(27189, 8078898080793509820L ^ i));
      return modelpart;
   }

   private static final ModelPart H(PlayerModel var0) {
      long i = a ^ 133991799991130L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926694094178377307L ^ i));
      ModelPart modelpart = var0.rightArm;
      Intrinsics.checkNotNullExpressionValue(var0.rightArm, a<"r">(15362, 6181517244849383829L ^ i));
      return modelpart;
   }

   private static final ModelPart l(PlayerModel var0) {
      long i = a ^ 26687652927474L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926729930014909171L ^ i));
      ModelPart modelpart = var0.rightSleeve;
      Intrinsics.checkNotNullExpressionValue(var0.rightSleeve, a<"r">(29297, 3794200725439519560L ^ i));
      return modelpart;
   }

   private static final ModelPart z(PlayerModel var0) {
      long i = a ^ 68233249858874L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926762609053454395L ^ i));
      ModelPart modelpart = var0.leftLeg;
      Intrinsics.checkNotNullExpressionValue(var0.leftLeg, a<"r">(10822, 2990465199205282224L ^ i));
      return modelpart;
   }

   private static final ModelPart q(PlayerModel var0) {
      long i = a ^ 19260007476292L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926737897816004933L ^ i));
      ModelPart modelpart = var0.leftPants;
      Intrinsics.checkNotNullExpressionValue(var0.leftPants, a<"r">(12308, 2490116763098587796L ^ i));
      return modelpart;
   }

   private static final ModelPart O(PlayerModel var0) {
      long i = a ^ 7076826018354L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(15219, 1688499542933714818L ^ i));
      ModelPart modelpart = var0.rightLeg;
      Intrinsics.checkNotNullExpressionValue(var0.rightLeg, a<"r">(5941, 950235020101360589L ^ i));
      return modelpart;
   }

   private static final ModelPart x(PlayerModel var0) {
      long i = a ^ 68585481238572L;
      Intrinsics.checkNotNullParameter(var0, a<"r">(3032, 2926763029870054701L ^ i));
      ModelPart modelpart = var0.rightPants;
      Intrinsics.checkNotNullExpressionValue(var0.rightPants, a<"r">(27531, 7126496030951468386L ^ i));
      return modelpart;
   }

   static {
      long j1 = a ^ 103295683829618L;
      long k1 = j1 ^ 74002821297761L;
      xm.a<"m">("aHB9Wc", -4054838192057578156L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[20];
      int l = 0;
      String s = "<encrypted string table #1 — raw/blobs/zz/1.txt>";
      int i1 = 1727 /* encrypted table #0, raw/blobs/zz/0.txt */;
      char c0 = ' ';
      int l1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++l1, l1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((l1 += c0) >= i1) {
                     b = astring;
                     d = new String[20];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long jx = 4774827712277112120L;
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
                     long i2 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     g = i2;
                     HEAD = new zz(zz::M, zz::s, 0.5, 0.25);
                     BODY = new zz(zz::P, zz::V, 0.7, 0.2);
                     LEFT_ARM = new zz(zz::b, zz::y, 0.6, 0.2);
                     RIGHT_ARM = new zz(zz::H, zz::l, 0.6, 0.2);
                     LEFT_LEG = new zz(zz::z, zz::q, 0.7, 0.2);
                     RIGHT_LEG = new zz(zz::O, zz::x, 0.7, 0.2);
                     f = EnumEntriesKt.enumEntries(c);
                     return;
                  }

                  c0 = s.charAt(l1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((l1 += c0) < i1) {
                     c0 = s.charAt(l1);
                     continue label37;
                  }

                  s = "B\u0080\u00a02\u00df|V\"(>\u00e7k\u00e1f~5\u0010!3\u00c3\u0085\u00b1\u0006\u00ec\u0084*\u009c\u0095_e\u00cb\u008d1";
                  i1 = "B\u0080\u00a02\u00df|V\"(>\u00e7k\u00e1f~5\u0010!3\u00c3\u0085\u00b1\u0006\u00ec\u0084*\u009c\u0095_e\u00cb\u008d1".length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   public static void o(String var0) {
      O = var0;
   }

   public static String o() {
      return O;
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

   private static String a(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 10211;
      if (d[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/zz", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = a(i, jx);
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
         throw new RuntimeException("su/catlean/zz" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
