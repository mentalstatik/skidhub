package su.catlean.model;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.client.ScreenEvent;
import su.catlean.module.Module;

public final class t9 {
   @NotNull
   public static final t9 a;
   @NotNull
   private static pf f;
   private static Module[] G;
   private static final long b = xf.a(-8990938988905316369L, -8406982262817705696L, MethodHandles.lookup().lookupClass()).a(58189415501252L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);
   private static final long g;

   private t9() {
   }

   @Flow
   private final void w(ScreenEvent var1) {
      long i = b ^ 111571913548995L;
      long j = i ^ 41965167519713L;
      Module[] a_7 = xm.a<"m">(3638770857357748357L, i);
      if (!Intrinsics.areEqual(lz.B(j).options.languageCode, f.G())) {
         Iterable iterable = pf.b();
         boolean flag = false;
         Iterator iterator = iterable.iterator();

         Object object1;
         label34:
         while (true) {
            if (!iterator.hasNext()) {
               object1 = null;
               break;
            }

            Object object = iterator.next();
            object1 = object;

            while (true) {
               pf pf = (pf)object1;
               boolean flag1 = false;
               if (!Intrinsics.areEqual(pf.G(), lz.B(j).options.languageCode)) {
                  break;
               }

               object1 = object;
               if (a_7 != null) {
                  break label34;
               }
            }
         }

         try {
            object1 = (pf)object1;
            if ((pf)object1 == null) {
               object1 = pf.EN;
            }
         } catch (IllegalFormatException illegalformatexception) {
            throw xm.a<"m">(illegalformatexception, 3669208704908845164L, i);
         }

         f = (pf)object1;
      }
   }

   @NotNull
   public final String u(@NotNull String param1, long param2, @NotNull Object[] param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/t9.txt]
   }

   public final void x(long var1) {
      var1 = b ^ var1;
      Module[] a_71 = xm.a<"m">(5609172250603968301L, var1);
      t9 t9 = this;
      Module[] a_7 = a_71;

      try {
         t9 t9x = t9;
         boolean flag = false;
         Iterator iterator = pf.b().iterator();

         label105:
         while (true) {
            boolean flag1 = iterator.hasNext();

            label102:
            while (flag1) {
               a_71 = (Module[])iterator.next();

               label100:
               while (true) {
                  pf pf = (pf)a_71;
                  ClassLoader classloader = CatLean.class.getClassLoader();
                  String s1 = pf.name().toLowerCase(Locale.ROOT);
                  Intrinsics.checkNotNullExpressionValue(s1, a<"e">(10882, 7231148660122076727L ^ var1));
                  InputStream inputstream = classloader.getResourceAsStream(
                     a<"e">(4976, 2064005257048883137L ^ var1) + s1 + a<"e">(31901, 8192353994457124905L ^ var1)
                  );

                  label98:
                  while (true) {
                     label122: {
                        json$default = Json.Default;
                        Intrinsics.checkNotNull(inputstream);
                        Charset charset = Charsets.UTF_8;
                        Reader reader = new InputStreamReader(inputstream, charset);
                        int j = (int)g;
                        reader1 = reader;
                        label68:
                        if (a_7 != null) {
                           try {
                              if (reader1 instanceof BufferedReader) {
                                 reader1 = reader;
                                 break label68;
                              }
                           } catch (Throwable throwable) {
                              throw xm.a<"m">(throwable, 5567556630506938308L, var1);
                           }

                           bufferedreader = new BufferedReader(reader, j);
                           break label122;
                        }

                        bufferedreader = (BufferedReader)reader1;
                     }

                     JsonElement jsonelement = json$default.parseToJsonElement(TextStreamsKt.readText(bufferedreader));

                     label82: {
                        try {
                           jsonelement2 = jsonelement;
                           if (a_7 == null) {
                              break label82;
                           }

                           flag1 = jsonelement instanceof JsonObject;
                           if (var1 < 0L) {
                              continue label102;
                           }

                           if (!flag1) {
                              continue label105;
                           }
                        } catch (Throwable throwable1) {
                           throw xm.a<"m">(throwable1, 5567556630506938308L, var1);
                        }

                        jsonelement2 = jsonelement;
                     }

                     Iterator iterator1 = ((Map)jsonelement2).entrySet().iterator();

                     label96:
                     while (true) {
                        if (!iterator1.hasNext()) {
                           continue label105;
                        }

                        Entry entry = (Entry)iterator1.next();
                        String s = (String)entry.getKey();
                        JsonElement jsonelement1 = (JsonElement)entry.getValue();
                        pf.d().put(s, JsonElementKt.getJsonPrimitive(jsonelement1).getContent());

                        do {
                           a_71 = a_7;
                           if (var1 <= 0L) {
                              continue label100;
                           }

                           if (a_7 == null) {
                              continue label98;
                           }

                           try {
                              a_71 = a_7;
                              if (var1 <= 0L) {
                                 return;
                              }

                              if (var1 > 0L) {
                                 if (a_7 == null) {
                                    return;
                                 }

                                 a_71 = a_7;
                              }

                              if (a_71 != null) {
                                 continue label96;
                              }
                           } catch (Throwable throwable2) {
                              throw xm.a<"m">(throwable2, 5567556630506938308L, var1);
                           }
                        } while (var1 < 0L);

                        int i = xm.a<"m">(5572613280165540383L, var1);
                        xm.a<"m">(++i, 5573875902343267406L, var1);
                        break label102;
                     }
                  }
               }
            }

            Result.constructor-impl(Unit.INSTANCE);
            break;
         }
      } catch (Throwable throwable3) {
         Object object = Result.constructor-impl(ResultKt.createFailure(throwable3));
      }
   }

   static {
      long j1 = b ^ 9974178314985L;
      Module[] a_7 = new Module[2];
      xm.a<"m">(a_7, -1388060418059951256L, j1);
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[8];
      int l = 0;
      String s = "<encrypted string table #1 — raw/blobs/t9/1.txt>";
      int i1 = 755 /* encrypted table #0, raw/blobs/t9/0.txt */;
      char c0 = '0';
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
                     d = new String[8];
                     Cipher cipher;
                     Cipher cipher3 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher3.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = -8415582316960837639L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
                     g = l1;
                     a = new t9();
                     f = pf.EN;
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

                  s = "\u0006\u0088\u0093%f\u0084\u00ef\u00a2\u00a2[\u0090\u0084Q\u00ba\u0006S \u00e6\u00df\u00a3\u00c9\u00c6\u0095\u008a\u00ec\u000bZ\u0011\u0000\u00fe\u00ae\u00f4\u007fa\u00c84\u00a1X\u009a;\u00ac\u00b2\u00b5:rR\u009f\u00ee\u0005";
                  i1 = "\u0006\u0088\u0093%f\u0084\u00ef\u00a2\u00a2[\u0090\u0084Q\u00ba\u0006S \u00e6\u00df\u00a3\u00c9\u00c6\u0095\u008a\u00ec\u000bZ\u0011\u0000\u00fe\u00ae\u00f4\u007fa\u00c84\u00a1X\u009a;\u00ac\u00b2\u00b5:rR\u009f\u00ee\u0005"
                     .length();
                  c0 = 16;
                  k1 = -1;
            }

            s1 = s.substring(++k1, k1 + c0);
            b0 = 0;
         }
      }
   }

   public static void o(Module[] var0) {
      G = var0;
   }

   public static Module[] o() {
      return G;
   }

   private static Throwable a(Throwable var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 8404;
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
            throw new RuntimeException("su/catlean/t9", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[i].getBytes("ISO-8859-1");
         d[i] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[i];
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
         throw new RuntimeException("su/catlean/t9" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
