package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

public abstract class kh {
   private static int[] C;
   private static final long a = xf.a(-1856003260063841622L, 2401059248692588488L, MethodHandles.lookup().lookupClass()).a(255870973113990L);
   private static final String[] c;
   private static final String[] f;
   private static final Map g = new HashMap(13);
   private static final long j;

   public kh() {
   }

   public final void Y(char var1, @NotNull f2 var2, char var3, int var4, @NotNull JsonElement var5) {
      long i = ((long)var1 << 48 | (long)var3 << 48 >>> 16 | (long)var4 << 32 >>> 32) ^ a;
      long j1 = i ^ 91442071036960L;
      int jx = (int)((i ^ 91442071036960L) >>> 32);
      int k = (int)((i ^ 91442071036960L) << 32 >>> 48);
      int l = (int)(j1 << 48 >>> 48);
      Intrinsics.checkNotNullParameter(var2, a<"u">(9922, 1768917701458750480L ^ i));
      Intrinsics.checkNotNullParameter(var5, a<"u">(6573, 8286198320064648060L ^ i));
      Map map = MapsKt.toMutableMap(JsonElementKt.getJsonObject(var5));
      map.put(a<"u">(10912, 1402398138127933555L ^ i), JsonElementKt.JsonPrimitive(UUID.randomUUID().toString()));
      Json json = ic.K();
      JsonObject jsonobject = new JsonObject(map);
      boolean flag = false;
      json.getSerializersModule();
      String s = json.encodeToString(JsonObject.Companion.serializer(), jsonobject);
      byte[] abyte1 = s.getBytes(Charsets.UTF_8);
      Intrinsics.checkNotNullExpressionValue(abyte1, a<"u">(13300, 7626161015571675424L ^ i));
      byte[] abyte = abyte1;
      int[] aint = xm.a<"m">(8753137453624774889L, i);
      flag = false;
      ByteBuffer bytebuffer = ByteBuffer.allocate(abyte.length + (int)j);
      boolean flag1 = false;
      bytebuffer.putInt(yo.J(var2.ordinal()));
      bytebuffer.putInt(yo.J(abyte.length));
      bytebuffer.put(abyte);
      bytebuffer.flip();
      Intrinsics.checkNotNullExpressionValue(bytebuffer, a<"u">(14875, 7019684457590812875L ^ i));
      this.n(jx, (char)k, bytebuffer, (short)l);
      if (aint == null) {
         int i1 = xm.a<"m">(8751079390920167273L, i);
         xm.a<"m">(++i1, 8756759371760529554L, i);
      }
   }

   protected abstract void n(int var1, char var2, @NotNull ByteBuffer var3, short var4);

   public abstract void S();

   public static void c(int[] var0) {
      C = var0;
   }

   public static int[] d() {
      return C;
   }

   static {
      long j1 = a ^ 97309144580325L;
      int[] aint = new int[1];
      xm.a<"m">(aint, 3445359431040910826L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int l = 0;
      String s = "\u00de]\u00a6;i\u00a0\u00b2(D\u00e5X\u0014\u00c3\u00ae\u00da\u00b5O\u00a8\u008fNZ\u00e9\u00ca#XU1U\u00afL-\u001a\u0010a\u00bf0\u00b7\u00ce\n'Y\u00edm\u00c2\u00ce\u00e0?\u00b0y\u0010Q\u008d\u00c4\u00e9oDg\u00c1y\u001aU\u0095\u001eWBv";
      int i1 = "\u00de]\u00a6;i\u00a0\u00b2(D\u00e5X\u0014\u00c3\u00ae\u00da\u00b5O\u00a8\u008fNZ\u00e9\u00ca#XU1U\u00afL-\u001a\u0010a\u00bf0\u00b7\u00ce\n'Y\u00edm\u00c2\u00ce\u00e0?\u00b0y\u0010Q\u008d\u00c4\u00e9oDg\u00c1y\u001aU\u0095\u001eWBv"
         .length();
      char c0 = ' ';
      int k1 = -1;

      label37:
      while (true) {
         String s1 = s.substring(++k1, k1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte1 = cipher1.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte1).intern();
            switch (b0) {
               case 0:
                  astring[l++] = s2;
                  if ((k1 += c0) >= i1) {
                     c = astring;
                     f = new String[5];
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long jx = -4445254948072000054L;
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
                     long l1 = (abyte[0] & 255L) << 56
                        | (abyte[1] & 255L) << 48
                        | (abyte[2] & 255L) << 40
                        | (abyte[3] & 255L) << 32
                        | (abyte[4] & 255L) << 24
                        | (abyte[5] & 255L) << 16
                        | (abyte[6] & 255L) << 8
                        | abyte[7] & 255L;
                     b0 = -1;
                     j = l1;
                     return;
                  }

                  c0 = s.charAt(k1);
                  break;
               default:
                  astring[l++] = s2;
                  if ((k1 += c0) < i1) {
                     c0 = s.charAt(k1);
                     continue label37;
                  }

                  s = "\u00ef\u008d\u00b9\t\u00e3\u000b\u008f\u00ac\u000fd\u00c9U)\u00d4Ci\u0018D\u00f9\u00df\u00a4-\u00e9V1\u00c4p\u00f9]\u0005\u00b2u\u00ac\u0082u\u001c\u009d\b\u000faH";
                  i1 = "\u00ef\u008d\u00b9\t\u00e3\u000b\u008f\u00ac\u000fd\u00c9U)\u00d4Ci\u0018D\u00f9\u00df\u00a4-\u00e9V1\u00c4p\u00f9]\u0005\u00b2u\u00ac\u0082u\u001c\u009d\b\u000faH"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12905;
      if (f[i] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])g.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               g.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/kh", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         f[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return f[i];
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
         throw new RuntimeException("su/catlean/kh" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
