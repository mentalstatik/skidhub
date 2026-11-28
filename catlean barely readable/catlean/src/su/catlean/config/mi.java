package su.catlean.config;

import java.io.File;
import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

public final class mi implements tb {
   @NotNull
   private final Json T;
   @NotNull
   private final File h;
   public _g E;
   private static final long a = xf.a(4454287650937427991L, -5859299242145267733L, MethodHandles.lookup().lookupClass()).a(215807838634335L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public mi(long var1, @NotNull Json var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"i">(3227, 10146962839134007L ^ var1));
      super();
      this.T = var3;
      this.h = new File(y7.b(), a<"i">(22023, 3723487644974908846L ^ var1));
   }

   @NotNull
   public final _g y(long var1) {
      var1 = a ^ var1;

      try {
         if (this.E != null) {
            return this.E;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, 7360196929748403164L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"i">(5968, 51584781579287055L ^ var1));
      return null;
   }

   public final void K(@NotNull _g var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"i">(27575, 7525947646040341797L ^ var2));
      this.E = var1;
   }

   @Override
   public void b(int var1, char var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long j = i ^ 79232765740095L;
      long k = i ^ 102684591609099L;

      mi mix;
      _g _g;
      label29: {
         try {
            mix = this;
            if (this.h.createNewFile()) {
               _g = new _g(k, new ArrayList());
               break label29;
            }
         } catch (Exception exception1) {
            throw xm.a<"m">(exception1, -6056220694260101621L, i);
         }

         mi mix = mix;

         _g _gx;
         try {
            mix = mix;
            Json json = this.T;
            String s = FilesKt.readText$default(this.h, null, 1, null);
            boolean flag = false;
            json.getSerializersModule();
            _gx = json.decodeFromString(_g.l.M(), s);
         } catch (Exception exception) {
            mix = mix;
            lz.c().warn(a<"i">(16225, 7851048498250129384L ^ i));
            _gx = new _g(k, new ArrayList());
         }

         _g = _gx;
      }

      mix.K(_g, j);
   }

   @Override
   public void m(long var1) {
      long i = var1 ^ 59931810282487L;
      File file1 = this.h;
      Json json = this.T;
      _g _g = this.y(i);
      boolean flag = false;
      json.getSerializersModule();
      FilesKt.writeText$default(file1, json.encodeToString(_g.l.M(), _g), null, 2, null);
   }

   static {
      long i = a ^ 6236620608734L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k = 0;
      String s = "2\u00d9xi\u0097\u001b\u00d3\u0017\u00a1\u00fd,LB\u008a\u00aaS\u0010]2\u00db\u00b0\u00d0\u00a2\u00dc4O\u00db\u00f5\u00bf\u0001\u00d3\u00c4sX\u00a8f\u00c9\u00a9z~\u0089\u000f\u00a1[\u00a2\u0016\u00d2\u00d2.bc~\f\u0000\u00b1\u00f7\u0005C\u00c7\u000f\u00ed\u00ce\u00e2.\u00d5\u0002\u0001\u0005\u0097c\u00feI\u00c2\u0082\u001d\u00d9U\u001eW\u0085\u00c4u\u00ca\u0081A3\u00a5\u0094[\\\u00ed*um\u00ed\u0081\u000bC `\u00b4#\u00aa\u00d7\u00be:\u00bc\u00d5\u00df\u001d\u00edKGLgF\u0090\u00c0\u00b4z\u0090S";
      int l = "2\u00d9xi\u0097\u001b\u00d3\u0017\u00a1\u00fd,LB\u008a\u00aaS\u0010]2\u00db\u00b0\u00d0\u00a2\u00dc4O\u00db\u00f5\u00bf\u0001\u00d3\u00c4sX\u00a8f\u00c9\u00a9z~\u0089\u000f\u00a1[\u00a2\u0016\u00d2\u00d2.bc~\f\u0000\u00b1\u00f7\u0005C\u00c7\u000f\u00ed\u00ce\u00e2.\u00d5\u0002\u0001\u0005\u0097c\u00feI\u00c2\u0082\u001d\u00d9U\u001eW\u0085\u00c4u\u00ca\u0081A3\u00a5\u0094[\\\u00ed*um\u00ed\u0081\u000bC `\u00b4#\u00aa\u00d7\u00be:\u00bc\u00d5\u00df\u001d\u00edKGLgF\u0090\u00c0\u00b4z\u0090S"
         .length();
      char c0 = 16;
      int i1 = -1;

      label27:
      while (true) {
         String s1 = s.substring(++i1, i1 + c0);
         byte b0 = -1;

         while (true) {
            byte[] abyte = cipher.doFinal(s1.getBytes("ISO-8859-1"));
            String s2 = a(abyte).intern();
            switch (b0) {
               case 0:
                  astring[k++] = s2;
                  if ((i1 += c0) >= l) {
                     b = astring;
                     c = new String[5];
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[k++] = s2;
                  if ((i1 += c0) < l) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\u00a0&\u008bVU\n\u0080}\u00dfA\u00b2\u00ce\u00dd\u00c7W\u00b6\u0018c\u0006\u00d7\u001bP0\u00b9C\u00ee\u00d2\u00bd\u00efC\u00d7\u0081W\u008d-\u00be\u00be\u00df\u00f1\u00d3\u00b0";
                  l = "\u00a0&\u008bVU\n\u0080}\u00dfA\u00b2\u00ce\u00dd\u00c7W\u00b6\u0018c\u0006\u00d7\u001bP0\u00b9C\u00ee\u00d2\u00bd\u00efC\u00d7\u0081W\u008d-\u00be\u00be\u00df\u00f1\u00d3\u00b0"
                     .length();
                  c0 = 16;
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   private static Exception a(Exception var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 2735;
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
            throw new RuntimeException("su/catlean/mi", exception);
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
         throw new RuntimeException("su/catlean/mi" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
