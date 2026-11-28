package su.catlean.model;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest.BodyPublishers;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.TickEvent;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class cn implements op {
   @NotNull
   public static final cn z;
   @NotNull
   private static final String g;
   @NotNull
   private static final String U;
   private static int H;
   private static boolean N;
   private static boolean b;
   @NotNull
   private static final ii x;
   @NotNull
   private static final ii O;
   @NotNull
   private static CopyOnWriteArrayList a;
   @NotNull
   private static CopyOnWriteArrayList Q;
   @NotNull
   private static ConcurrentHashMap M;
   @NotNull
   private static ConcurrentHashMap j;
   @NotNull
   private static volatile List W;
   private static String[] q;
   private static final long c = xf.a(-1295470377296295555L, 6267127279121567971L, MethodHandles.lookup().lookupClass()).a(145616777484312L);
   private static final String[] d;
   private static final String[] e;
   private static final Map f = new HashMap(13);
   private static final long[] h;
   private static final Integer[] i;
   private static final Map k;

   private cn() {
   }

   @NotNull
   public final List L() {
      return W;
   }

   private final List D(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cn.txt]
   }

   @Flow
   private final void c(TickEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cn.txt]
   }

   public final void Z(int var1, @NotNull String var2, short var3, short var4) {
      long ix = ((long)var1 << 32 | (long)var3 << 48 >>> 32 | (long)var4 << 48 >>> 48) ^ c;
      Intrinsics.checkNotNullParameter(var2, a<"i">(25278, 5113043608832759441L ^ ix));
      String s = a<"i">(31022, 6330175401221442838L ^ ix) + var2 + a<"i">(25917, 4673554236026835200L ^ ix);
      HttpRequest httprequest = HttpRequest.newBuilder(URI.create(a<"i">(694, 3804145691423717020L ^ ix)))
         .header(a<"i">(15436, 2480438093408438368L ^ ix), a<"i">(28019, 7467145107353393480L ^ ix))
         .POST(BodyPublishers.ofString(s))
         .build();

      try {
         HttpClient.newHttpClient().send(httprequest, BodyHandlers.ofString());
      } catch (Throwable throwable) {
      }
   }

   @NotNull
   public final List j(long var1, @NotNull String var3) {
      var1 = c ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"i">(1505, 962764357547736236L ^ var1));
      HttpRequest httprequest = HttpRequest.newBuilder(URI.create(a<"i">(30232, 1717159857993371475L ^ var1) + var3)).GET().build();

      List list;
      try {
         HttpResponse httpresponse = HttpClient.newHttpClient().send(httprequest, BodyHandlers.ofString());
         List list1;
         if (httpresponse.statusCode() == b<"y">(32424, 5996487373452687137L ^ var1)) {
            Json json = f1.l();
            list1 = (List)httpresponse.body();
            Intrinsics.checkNotNullExpressionValue(list1, a<"i">(29548, 9089001015183428141L ^ var1));
            String s = (String)list1;
            boolean flag = false;
            json.getSerializersModule();
            list1 = json.decodeFromString(new ArrayListSerializer<>(StringSerializer.INSTANCE), s);
         } else {
            list1 = new ArrayList();
         }

         list = list1;
      } catch (Exception exception) {
         list = new ArrayList();
      }

      return list;
   }

   public final boolean w(long param1, @NotNull String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cn.txt]
   }

   public final boolean c(long param1, @NotNull String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cn.txt]
   }

   private final String I(long param1, String param3) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cn.txt]
   }

   private final String Q(byte[] var1, long var2) {
      var2 = c ^ var2;
      String s = Base64.getEncoder().encodeToString(var1);
      Intrinsics.checkNotNullExpressionValue(s, a<"i">(159, 7165547179742470285L ^ var2));
      return StringsKt.replace$default(
         StringsKt.replace$default(
            StringsKt.replace$default(s, (char)b<"y">(29157, 1176879433226625343L ^ var2), (char)b<"y">(20717, 6566995767874879540L ^ var2), false, 4, null),
            (char)b<"y">(9878, 8313883169986278982L ^ var2),
            (char)b<"y">(20507, 7678955156848541891L ^ var2),
            false,
            4,
            null
         ),
         (char)b<"y">(119, 7381620055235776684L ^ var2),
         (char)b<"y">(15804, 4577136986317385057L ^ var2),
         false,
         4,
         null
      );
   }

   public static final String p(cn var0, String var1, long var2) {
      var2 = c ^ var2;
      long ix = var2 ^ 101167767335805L;
      return var0.I(ix, var1);
   }

   public static final int u() {
      return H;
   }

   public static final CopyOnWriteArrayList H() {
      return a;
   }

   public static final CopyOnWriteArrayList A() {
      return Q;
   }

   public static final void X(List var0) {
      W = var0;
   }

   public static final List N(cn var0, long var1) {
      var1 = c ^ var1;
      long ix = var1 ^ 137757826055015L;
      return var0.D(ix);
   }

   static {
      long l1 = c ^ 80097408381081L;
      xm.a<"m">(null, -5172190075300678643L, l1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[23];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/cn/1.txt>";
      int k1 = 2669 /* encrypted table #0, raw/blobs/cn/0.txt */;
      char c0 = '0';
      int i2 = -1;

      label54:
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
                     d = astring;
                     e = new String[23];
                     g = a<"i">(23843, 4531543707960408417L ^ l1);
                     U = a<"i">(23572, 6290248921411254361L ^ l1);
                     k = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[11];
                     int jx = 0;
                     String s = "\u0005&%\u007f~\u0087\u00cc\u00daa\u0001\u0089\u0086I\u00b4SJ?v9s\u0080=\u0096\u00cfitH\u0012{\u008aC(.\\\u00f7WG\u00bb\u00ba\u00b8N\u0006\u0092\u00ca}\u00b4X}042\u00ac\u00c4Y\u00bb\u00d0\u0081p\u0091\u00a0\u00e4\u009c^B\u00b9\u00aaN-S\u00df\u0014}";
                     int kx = "\u0005&%\u007f~\u0087\u00cc\u00daa\u0001\u0089\u0086I\u00b4SJ?v9s\u0080=\u0096\u00cfitH\u0012{\u008aC(.\\\u00f7WG\u00bb\u00ba\u00b8N\u0006\u0092\u00ca}\u00b4X}042\u00ac\u00c4Y\u00bb\u00d0\u0081p\u0091\u00a0\u00e4\u009c^B\u00b9\u00aaN-S\u00df\u0014}"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        l2 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(l2, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        l2 = jx++;
                        long j2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b3 = -1;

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
                           switch (b3) {
                              case 0:
                                 along1[l2] = k2;
                                 if (b0 >= kx) {
                                    h = along;
                                    i = new Integer[11];
                                    z = new cn();
                                    H = -1;
                                    x = new ii();
                                    O = new ii();
                                    a = new CopyOnWriteArrayList();
                                    Q = new CopyOnWriteArrayList();
                                    M = new ConcurrentHashMap();
                                    j = new ConcurrentHashMap();
                                    H = Random.Default.nextInt(0, b<"y">(20920, 5075226108575876410L ^ l1));
                                    tf tf = tf.a;
                                    byte b1 = 0;
                                    boolean flag = false;
                                    tf.r().execute(new qw(b1));
                                    W = CollectionsKt.emptyList();
                                    return;
                                 }
                                 break;
                              default:
                                 along1[l2] = k2;
                                 if (b0 < kx) {
                                    continue label36;
                                 }

                                 s = "d\u00b1\u0099\u00c4\u0088<\u008c\u00e0aj8u^9\u0019\u008e";
                                 kx = "d\u00b1\u0099\u00c4\u0088<\u008c\u00e0aj8u^9\u0019\u008e".length();
                                 b0 = 0;
                           }

                           byte b2 = b0;
                           b0 += 8;
                           abyte = s.substring(b2, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           l2 = jx++;
                           j2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b3 = 0;
                        }
                     }
                  }

                  c0 = s1.charAt(i2);
                  break;
               default:
                  astring[j1++] = s3;
                  if ((i2 += c0) < k1) {
                     c0 = s1.charAt(i2);
                     continue label54;
                  }

                  s1 = "\u00d3\u0017\u00c0\u0002\u0092\u00b7&\u00b02\u009f\u0097w\t|\u0086\u00d4 $B\u00bc\u00eb8\u00ef\u0097\u00f3|J\u00f0\u00b9{\u00b0\u0000~\u00c5+\u001f\u00d8\u00d6\u008f\u001c\u008b\u00bfF\fr\u00d7\u000f\u00bc\u00a1";
                  k1 = "\u00d3\u0017\u00c0\u0002\u0092\u00b7&\u00b02\u009f\u0097w\t|\u0086\u00d4 $B\u00bc\u00eb8\u00ef\u0097\u00f3|J\u00f0\u00b9{\u00b0\u0000~\u00c5+\u001f\u00d8\u00d6\u008f\u001c\u008b\u00bfF\fr\u00d7\u000f\u00bc\u00a1"
                     .length();
                  c0 = 16;
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            l2 = 0;
         }
      }
   }

   public static void D(String[] var0) {
      q = var0;
   }

   public static String[] v() {
      return q;
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int kx = 0; kx < jx; kx++) {
         int l;
         if ((l = 255 & var0[kx]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++kx];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (kx < jx - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 7660;
      if (e[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cn", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = d[ix].getBytes("ISO-8859-1");
         e[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return e[ix];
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
         throw new RuntimeException("su/catlean/cn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27943;
      if (i[ix] == null) {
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
         long jx = h[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])k.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               k.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/cn", exception);
         }

         int kx = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = kx;
      }

      return i[ix];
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
         throw new RuntimeException("su/catlean/cn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
