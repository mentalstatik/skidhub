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
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.io.FilesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;

public final class oq implements tb {
   @NotNull
   private final Json C;
   @NotNull
   private final File N;
   public List W;
   private static final long a = xf.a(3377972417595739767L, -4737091073057776369L, MethodHandles.lookup().lookupClass()).a(246392720208940L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public oq(short var1, int var2, @NotNull Json var3, char var4) {
      long i = ((long)var1 << 48 | (long)var2 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var3, a<"x">(6897, 2931087066386572090L ^ i));
      super();
      this.C = var3;
      this.N = new File(y7.b(), a<"x">(14833, 8268850454200746040L ^ i));
   }

   @NotNull
   public final List V(int var1, char var2, int var3) {
      long i = ((long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48) ^ a;

      try {
         if (this.W != null) {
            return this.W;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -547608955089535965L, i);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"x">(32181, 119630783260471340L ^ i));
      return null;
   }

   public final void L(char var1, @NotNull List var2, int var3, int var4) {
      long i = ((long)var1 << 48 | (long)var3 << 32 >>> 16 | (long)var4 << 48 >>> 48) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"x">(32420, 5757898065491327408L ^ i));
      this.W = var2;
   }

   @Override
   public void b(int var1, char var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long i1 = i ^ 19332922014937L;
      int j = (int)((i ^ 19332922014937L) >>> 48);
      int k = (int)((i ^ 19332922014937L) << 16 >>> 32);
      int l = (int)(i1 << 48 >>> 48);

      oq oqx;
      label29: {
         try {
            oqx = this;
            if (this.N.createNewFile()) {
               list2 = new ArrayList();
               break label29;
            }
         } catch (Exception exception1) {
            throw xm.a<"m">(exception1, -6135905464829940067L, i);
         }

         oq oqx = oqx;

         List list1;
         try {
            oqx = oqx;
            Json json = this.C;
            String s = FilesKt.readText$default(this.N, null, 1, null);
            boolean flag = false;
            json.getSerializersModule();
            list1 = json.decodeFromString(new ArrayListSerializer<>(StringSerializer.INSTANCE), s);
         } catch (Exception exception) {
            oqx = oqx;
            lz.c().warn(a<"x">(2431, 7813880302977685082L ^ i));
            list1 = new ArrayList();
         }

         list2 = list1;
      }

      List list = list2;
      oqx.L((char)j, list, k, l);
   }

   @Override
   public void m(long var1) {
      long l = var1 ^ 60547708564054L;
      int i = (int)((var1 ^ 60547708564054L) >>> 32);
      int j = (int)((var1 ^ 60547708564054L) << 32 >>> 48);
      int k = (int)(l << 48 >>> 48);
      File file1 = this.N;
      Json json = this.C;
      List list = this.V(i, (char)j, k);
      boolean flag = false;
      json.getSerializersModule();
      FilesKt.writeText$default(file1, json.encodeToString(new ArrayListSerializer<>(StringSerializer.INSTANCE), list), null, 2, null);
   }

   static {
      long i = a ^ 13976223109348L;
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
      String s = "^\u000fO\u0095S.\u00a4\u0081\u00ab\u00ae:\u00b1'\u000e\u00a8\u0016\u0010=\u00cd\u00bej\u00d0\u00e4bu\u0080\u00de\u00a8\u001eDK-p`\u00ee\u00ca\u000bm:\u0092h\u00a5\u0091c\u0081Usi\u00cc\u0016\u00e6-\u00ae\u00ed\u0017\u00d1\u00fb\u00c0\u0081\u001b\u00ef\u0082\u0094X\u009a\u00fd\tHL\u00f6\u00ae\u008b\u000b=iJ\u00c9\u00fe\u00c2\u00f2;|S\u00e8\u0004\u00eb\n]\u00e7E\u00d2\u00e2\u00ae\u00ba\u00e2 [^v\u0089 y\u00b2)\u00aam\u00e9,-^5\u00df\u00bb\u008fa57\u009d\u009e\tQ\u009b3\u00c7\u00bf~Q\u00be\u00a5\n";
      int l = "^\u000fO\u0095S.\u00a4\u0081\u00ab\u00ae:\u00b1'\u000e\u00a8\u0016\u0010=\u00cd\u00bej\u00d0\u00e4bu\u0080\u00de\u00a8\u001eDK-p`\u00ee\u00ca\u000bm:\u0092h\u00a5\u0091c\u0081Usi\u00cc\u0016\u00e6-\u00ae\u00ed\u0017\u00d1\u00fb\u00c0\u0081\u001b\u00ef\u0082\u0094X\u009a\u00fd\tHL\u00f6\u00ae\u008b\u000b=iJ\u00c9\u00fe\u00c2\u00f2;|S\u00e8\u0004\u00eb\n]\u00e7E\u00d2\u00e2\u00ae\u00ba\u00e2 [^v\u0089 y\u00b2)\u00aam\u00e9,-^5\u00df\u00bb\u008fa57\u009d\u009e\tQ\u009b3\u00c7\u00bf~Q\u00be\u00a5\n"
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

                  s = "\t\u00d3L\u00ee\u00a2\u00ee\u0091O\u0001*\u0094`\u00a3/\u00f5B\\U\u0013\u0010\u00d0\u00ba\u009e\u0005\u0010\u00a3xz\u009dU\u00fb\u001df\u00f5\u00e53\u00f7|\u00b3G\u00a5";
                  l = "\t\u00d3L\u00ee\u00a2\u00ee\u0091O\u0001*\u0094`\u00a3/\u00f5B\\U\u0013\u0010\u00d0\u00ba\u009e\u0005\u0010\u00a3xz\u009dU\u00fb\u001df\u00f5\u00e53\u00f7|\u00b3G\u00a5"
                     .length();
                  c0 = 24;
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 13571;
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
            throw new RuntimeException("su/catlean/oq", exception);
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
         throw new RuntimeException("su/catlean/oq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
