package su.catlean.module.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import net.minecraft.ChatFormatting;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.ScreenEvent;
import su.catlean.model.e;
import su.catlean.module.Module;

public final class SignGlow extends Module {
   @NotNull
   public static final SignGlow S;
   @NotNull
   private static final StringSetting T;
   @NotNull
   private static final StringSetting a;
   @NotNull
   private static final StringSetting h;
   @NotNull
   private static final StringSetting H;
   @NotNull
   private static final StringSetting J;
   @NotNull
   private static final BoolSetting j;
   private static final long c = xf.a(3956050409363490184L, -1729844169466419352L, MethodHandles.lookup().lookupClass()).a(66796930438780L);
   private static final String[] d;
   private static final String[] e;
   private static final Map g = new HashMap(13);

   private SignGlow(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 130287839469107L;
      super(b<"s">(15899, 4541510824954066942L ^ var1), SubCategories.h(), null, i, 4, null);
   }

   private final String h(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 3322907869135L;
      return (String)T.p(this, i, X[0]);
   }

   private final String i(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 121772154323471L;
      return (String)a.p(this, i, X[1]);
   }

   private final String M(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 18351055804828L;
      return (String)h.p(this, i, X[2]);
   }

   private final String f(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 125678953984301L;
      return (String)H.p(this, i, X[3]);
   }

   private final String t(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 132123961105861L;
      return (String)J.p(this, i, X[4]);
   }

   private final boolean w(long var1) {
      var1 = c ^ var1;
      long i = var1 ^ 44610778095672L;
      return (Boolean)j.p(this, i, X[5]);
   }

   @Flow
   public final void j(@NotNull ScreenEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SignGlow.txt]
   }

   private final String E(long var1, String var3) {
      var1 = c ^ var1;
      long i = var1 ^ 48112733228002L;
      long jx = var1 ^ 53568341812120L;
      long k = var1 ^ 41833974201294L;
      String s = b<"s">(31276, 2353161842688184737L ^ var1);

      try {
         String s1 = new SimpleDateFormat(this.t(jx)).format(new Date());
         Intrinsics.checkNotNullExpressionValue(s1, b<"s">(23429, 1181953282359390235L ^ var1));
         s = s1;
      } catch (Exception exception) {
         da.T(this, ChatFormatting.RED.toString() + b<"s">(7499, 7764917030028687070L ^ var1), false, k, 2, null);
      }

      String s2 = b<"s">(10121, 4187180698570394630L ^ var1);
      String s3 = lz.B(i).getUser().getName();
      Intrinsics.checkNotNullExpressionValue(s3, b<"s">(30179, 1881304375097679465L ^ var1));
      return StringsKt.replace$default(StringsKt.replace$default(var3, s2, s3, false, 4, null), b<"s">(28345, 4207429857287882043L ^ var1), s, false, 4, null);
   }

   private final boolean v(int param1, int param2, char param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/SignGlow.txt]
   }

   private static final boolean y() {
      long i = c ^ 24516696281871L;
      long i1 = i ^ 5566217711752L;
      int jx = (int)((i ^ 5566217711752L) >>> 32);
      int k = (int)((i ^ 5566217711752L) << 32 >>> 48);
      int l = (int)(i1 << 48 >>> 48);
      return S.v(jx, k, (char)l);
   }

   static {
      long l1 = c ^ 126483834713540L;
      long i2 = l1 ^ 67202888002512L;
      long j2 = l1 ^ 93619513084023L;
      long l3 = l1 ^ 108103786172973L;
      int k2 = (int)((l1 ^ 108103786172973L) >>> 48);
      int l2 = (int)((l1 ^ 108103786172973L) << 16 >>> 32);
      int i3 = (int)(l3 << 48 >>> 48);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[33];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/SignGlow/1.txt>";
      int k1 = 4043 /* encrypted table #0, raw/blobs/SignGlow/0.txt */;
      char c0 = 16;
      int j3 = -1;

      label47:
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
                     d = astring;
                     e = new String[33];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte3[i] = (byte)(l1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[3];
                     int jx = 0;
                     String s = "\u00a1\u00d1\u001e\u001aP\u00c0=\u00b9\u00c9\u00d8ZS\u00f8X\u0082WEh\u0092\u0016\u00e4{\u00d4\u000b";
                     int k = "\u00a1\u00d1\u001e\u001aP\u00c0=\u00b9\u00c9\u00d8ZS\u00f8X\u0082WEh\u0092\u0016\u00e4{\u00d4\u000b".length();
                     byte b0 = 0;

                     do {
                        byte b2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                        int k3 = jx++;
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
                        long i4 = (abyte1[0] & 255L) << 56
                           | (abyte1[1] & 255L) << 48
                           | (abyte1[2] & 255L) << 40
                           | (abyte1[3] & 255L) << 32
                           | (abyte1[4] & 255L) << 24
                           | (abyte1[5] & 255L) << 16
                           | (abyte1[6] & 255L) << 8
                           | abyte1[7] & 255L;
                        byte b3 = -1;
                        along[k3] = i4;
                     } while (b0 < k);

                     KProperty[] akproperty = new KProperty[(int)along[2]];
                     akproperty[0] = new PropertyReference1Impl(SignGlow.class, b<"s">(3837, 2377621890466627351L ^ l1), b<"s">(31783, 2723573983592500692L ^ l1), 0);
                     akproperty[1] = new PropertyReference1Impl(SignGlow.class, b<"s">(6186, 2338031026450901448L ^ l1), b<"s">(10875, 1208012173766007694L ^ l1), 0);
                     akproperty[2] = new PropertyReference1Impl(SignGlow.class, b<"s">(15646, 7256941908810960099L ^ l1), b<"s">(23290, 3536685930198002454L ^ l1), 0);
                     akproperty[3] = new PropertyReference1Impl(SignGlow.class, b<"s">(22191, 8180967579343546195L ^ l1), b<"s">(9526, 5654088872177145042L ^ l1), 0);
                     akproperty[4] = new PropertyReference1Impl(SignGlow.class, b<"s">(11393, 3464856400443645286L ^ l1), b<"s">(19146, 1534456841219603250L ^ l1), 0);
                     akproperty[5] = new PropertyReference1Impl(SignGlow.class, b<"s">(25389, 5630322315869541079L ^ l1), b<"s">(3034, 3234020701247617589L ^ l1), 0);
                     X = akproperty;
                     S = new SignGlow(j2);
                     T = SettingFactory.r(
                        S,
                        (char)k2,
                        b<"s">(32199, 1334073732721560627L ^ l1),
                        b<"s">(31248, 4418090816899468273L ^ l1),
                        l2,
                        null,
                        null,
                        (int)along[1],
                        null,
                        (short)i3
                     );
                     a = SettingFactory.r(
                        S,
                        (char)k2,
                        b<"s">(5614, 2501210206685537311L ^ l1),
                        b<"s">(7255, 4252621292172848556L ^ l1),
                        l2,
                        null,
                        null,
                        (int)along[0],
                        null,
                        (short)i3
                     );
                     h = SettingFactory.r(
                        S,
                        (char)k2,
                        b<"s">(22265, 2922233452499789588L ^ l1),
                        b<"s">(1869, 6258362236153411245L ^ l1),
                        l2,
                        null,
                        null,
                        (int)along[0],
                        null,
                        (short)i3
                     );
                     H = SettingFactory.r(
                        S,
                        (char)k2,
                        b<"s">(29867, 1675414815712429389L ^ l1),
                        b<"s">(32667, 7364514295695363698L ^ l1),
                        l2,
                        null,
                        null,
                        (int)along[0],
                        null,
                        (short)i3
                     );
                     J = SettingFactory.r(S, (char)k2, b<"s">(3736, 207308412266921838L ^ l1), b<"s">(9443, 2183889136298136861L ^ l1), l2, null, SignGlow::y, 4, null, (short)i3);
                     j = SettingFactory.r(S, b<"s">(20328, 9213528060579872387L ^ l1), false, null, null, (int)along[0], i2, null);
                     return;
                  }

                  c0 = s1.charAt(j3);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((j3 += c0) < k1) {
                     c0 = s1.charAt(j3);
                     continue label47;
                  }

                  s1 = "\\\u00fd]\u00a1\u009d4O\u00a3\u009b\u0093\u009f\u00db\u00b7.\u00ba\u0082\u0084k\u00bd\u00d9$\u00e0P\u0093 \u00e7uO\u00bc\u0085\u0097\u00ef\u0004\u0098\u00df\u0086\u00ca\u00aa\u0081s\u00b7\u000b!\u009c\u00e3\u00bd_\u00aa0\u00df\u0012\u00afm(Q\u001ch";
                  k1 = "\\\u00fd]\u00a1\u009d4O\u00a3\u009b\u0093\u009f\u00db\u00b7.\u00ba\u0082\u0084k\u00bd\u00d9$\u00e0P\u0093 \u00e7uO\u00bc\u0085\u0097\u00ef\u0004\u0098\u00df\u0086\u00ca\u00aa\u0081s\u00b7\u000b!\u009c\u00e3\u00bd_\u00aa0\u00df\u0012\u00afm(Q\u001ch"
                     .length();
                  c0 = 24;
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

   private static String b(int var0, long var1) {
      int i = var0 ^ (int)(var1 & 32767L) ^ 13402;
      if (e[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/r2", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[i].getBytes("ISO-8859-1");
         e[i] = b(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[i];
   }

   private static Object b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int i = (Integer)var3[0];
      long jx = (Long)var3[1];
      String s = b(i, jx);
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
         throw new RuntimeException("su/catlean/r2" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
