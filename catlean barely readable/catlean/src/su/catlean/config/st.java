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

public final class st implements tb {
   @NotNull
   private final Json j;
   @NotNull
   private final File c;
   public gg A;
   private static final long a = xf.a(5125696282033468371L, 356873413921647553L, MethodHandles.lookup().lookupClass()).a(38581900008155L);
   private static final String[] b;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public st(long var1, @NotNull Json var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"f">(24687, 7036617923156791134L ^ var1));
      super();
      this.j = var3;
      this.c = new File(y7.b(), a<"f">(14897, 5254263854455723268L ^ var1));
   }

   @NotNull
   public final gg G(byte var1, int var2, int var3) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var3 << 40 >>> 40) ^ a;

      try {
         if (this.A != null) {
            return this.A;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -9206327371833018683L, i);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"f">(5774, 7502595013543038901L ^ i));
      return null;
   }

   public final void g(@NotNull gg var1, long var2) {
      var2 = a ^ var2;
      Intrinsics.checkNotNullParameter(var1, a<"f">(18741, 2905039091285344227L ^ var2));
      this.A = var1;
   }

   @Override
   public void b(int var1, char var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      long jx = i ^ 117284127883971L;
      long k = i ^ 109298269906475L;

      st stx;
      gg gg;
      label29: {
         try {
            stx = this;
            if (this.c.createNewFile()) {
               gg = new gg(new ArrayList(), k);
               break label29;
            }
         } catch (Exception exception1) {
            throw xm.a<"m">(exception1, -6085779923153199757L, i);
         }

         st stx = stx;

         gg ggx;
         try {
            stx = stx;
            Json json = this.j;
            String s = FilesKt.readText$default(this.c, null, 1, null);
            boolean flag = false;
            json.getSerializersModule();
            ggx = json.decodeFromString(gg.M.E(), s);
         } catch (Exception exception) {
            stx = stx;
            lz.c().warn(a<"f">(26332, 2944905260008821842L ^ i));
            ggx = new gg(new ArrayList(), k);
         }

         gg = ggx;
      }

      stx.g(gg, jx);
   }

   @Override
   public void m(long var1) {
      long l = var1 ^ 98716190877993L;
      int i = (int)((var1 ^ 98716190877993L) >>> 56);
      int jx = (int)((var1 ^ 98716190877993L) << 8 >>> 32);
      int k = (int)(l << 40 >>> 40);
      File file1 = this.c;
      Json json = this.j;
      gg gg = this.G((byte)i, jx, k);
      boolean flag = false;
      json.getSerializersModule();
      FilesKt.writeText$default(file1, json.encodeToString(gg.M.E(), gg), null, 2, null);
   }

   static {
      long i = a ^ 103605032682071L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int jx = 1; jx < 8; jx++) {
         abyte1[jx] = (byte)(i << jx * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[5];
      int k = 0;
      String s = "\u00de{\\\nA\u0087\u001f/4\u009ck\u0007P$\u0082\u0090\u0085^\u00f3\"\t0u\u00f0=\u00b7\u0019l\u00e6@\u009d(`\u0081E\u00a0$\u00d6b\u0000{l\\|\r\u00db\u00b8B\u00e1\u00e6[8V\u00ceM\u00a2\u00ab\u0080\u00b4\u00e6\u00eb\u00d4\u0003on\u00b4\u00fb\u0000~&#Y9\re4;Y\u0002\u0093aq\"\u00ee\u0091\u0099\u0095\u00f9\u0012\u00c5\u00b8\u008b\u00f3*\u008a\u0090\u0011\u00ce\u0095R\u00a9\u00a0\u00eb\u00f8\u00a1\u0012\u0019\u0093\u00a3H\u00a8\u001d9\u001a\u001f\u009emi\u00f6\u0013\u00e7\u00e8\u00f8\u00d36\u00bd\u001d\u008dP\u0010\u00ab\u00d2\u00deF\u00d6\u00c6\u00cb&v\u00abK\u00bd\u00f4\u00c4#\u0000";
      int l = "\u00de{\\\nA\u0087\u001f/4\u009ck\u0007P$\u0082\u0090\u0085^\u00f3\"\t0u\u00f0=\u00b7\u0019l\u00e6@\u009d(`\u0081E\u00a0$\u00d6b\u0000{l\\|\r\u00db\u00b8B\u00e1\u00e6[8V\u00ceM\u00a2\u00ab\u0080\u00b4\u00e6\u00eb\u00d4\u0003on\u00b4\u00fb\u0000~&#Y9\re4;Y\u0002\u0093aq\"\u00ee\u0091\u0099\u0095\u00f9\u0012\u00c5\u00b8\u008b\u00f3*\u008a\u0090\u0011\u00ce\u0095R\u00a9\u00a0\u00eb\u00f8\u00a1\u0012\u0019\u0093\u00a3H\u00a8\u001d9\u001a\u001f\u009emi\u00f6\u0013\u00e7\u00e8\u00f8\u00d36\u00bd\u001d\u008dP\u0010\u00ab\u00d2\u00deF\u00d6\u00c6\u00cb&v\u00abK\u00bd\u00f4\u00c4#\u0000"
         .length();
      char c0 = ' ';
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
                     d = new String[5];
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

                  s = "M>\u00ebdn\u00b0HJ\u0090#H>\u00bc\u00a3\u0083\u0092\u0010\u00ddM\u00ec?\u00bb\u008c'\u0012!\u0015x|\u00d4ta\u0004";
                  l = "M>\u00ebdn\u00b0HJ\u0090#H>\u00bc\u00a3\u0083\u0092\u0010\u00ddM\u00ec?\u00bb\u008c'\u0012!\u0015x|\u00d4ta\u0004".length();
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6315;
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
            throw new RuntimeException("su/catlean/st", exception);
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
         throw new RuntimeException("su/catlean/st" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
