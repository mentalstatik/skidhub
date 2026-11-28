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
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import su.catlean.net.su;

public final class cq implements tb {
   @NotNull
   private final Json A;
   @NotNull
   private final File m;
   public List G;
   private static final long a = xf.a(2819748941051530423L, -4238668894938804913L, MethodHandles.lookup().lookupClass()).a(126111767282156L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);

   public cq(byte var1, int var2, @NotNull Json var3, int var4) {
      long i = ((long)var1 << 56 | (long)var2 << 32 >>> 8 | (long)var4 << 40 >>> 40) ^ a;
      Intrinsics.checkNotNullParameter(var3, a<"m">(31156, 5970691636757838868L ^ i));
      super();
      this.A = var3;
      this.m = new File(y7.b(), a<"m">(3631, 5985899260131855246L ^ i));
   }

   @NotNull
   public final List i(long var1) {
      var1 = a ^ var1;

      try {
         if (this.G != null) {
            return this.G;
         }
      } catch (NumberFormatException numberformatexception) {
         throw xm.a<"m">(numberformatexception, -6415167389617635134L, var1);
      }

      Intrinsics.throwUninitializedPropertyAccessException(a<"m">(4266, 4897171907623431492L ^ var1));
      return null;
   }

   public final void j(short var1, @NotNull List var2, long var3) {
      long i = ((long)var1 << 48 | var3 << 16 >>> 16) ^ a;
      Intrinsics.checkNotNullParameter(var2, a<"m">(17339, 8008476273678803839L ^ i));
      this.G = var2;
   }

   @Override
   public void b(int var1, char var2, short var3) {
      long i = (long)var1 << 32 | (long)var2 << 48 >>> 32 | (long)var3 << 48 >>> 48;
      int j = (int)((i ^ 95772408998315L) >>> 48);
      long k = (i ^ 95772408998315L) << 16 >>> 16;

      cq cqx;
      List list3;
      label29: {
         try {
            cqx = this;
            if (this.m.createNewFile()) {
               list3 = new ArrayList();
               break label29;
            }
         } catch (Exception exception1) {
            throw xm.a<"m">(exception1, -6059150832402772525L, i);
         }

         cq cqx = cqx;

         List list1;
         try {
            Json json = this.A;
            String s = FilesKt.readText$default(this.m, null, 1, null);
            boolean flag = false;
            json.getSerializersModule();
            te te = json.decodeFromString(te.O.X(), s);
            List list2 = new ArrayList();
            flag = false;
            list2.addAll(te.H());
            list2.addAll(te.O());
            list2.addAll(te.s());
            cqx = cqx;
            list1 = list2;
         } catch (Exception exception) {
            cqx = cqx;
            lz.c().warn(a<"m">(15968, 1345031181622152862L ^ i));
            list1 = new ArrayList();
         }

         list3 = list1;
      }

      List list = list3;
      cqx.j((short)j, list, k);
   }

   @Override
   public void m(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/cq.txt]
   }

   static {
      long i = a ^ 108003861084226L;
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
      String s = "  4\u008bt;'$\u00d9\u009fQ\f 3\u00ac\u0000 <d\u00ef\u00b2\u00fa\u0093\u00fc6\u00b4\u00db\u0099z\u00b5o\u00c49\n\u0099<\u0092/\u00c4n\u00a7\u008a\u0004;.\u00ab\u00ea\u0099B\u0010\u0082\u00a44\u0019\u0084c\u0003y[\u00ad\u00d7'\u00e3b\rF";
      int l = "  4\u008bt;'$\u00d9\u009fQ\f 3\u00ac\u0000 <d\u00ef\u00b2\u00fa\u0093\u00fc6\u00b4\u00db\u0099z\u00b5o\u00c49\n\u0099<\u0092/\u00c4n\u00a7\u008a\u0004;.\u00ab\u00ea\u0099B\u0010\u0082\u00a44\u0019\u0084c\u0003y[\u00ad\u00d7'\u00e3b\rF"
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

                  s = "\u0007T\u00a8A#4zu\u0019\u008c\u00e9\u00c8\u00d6&s@\u00c0\u00b1\u008a?\u00d7\u0097\u00efV\u00b2R\u00dfCzR;T\u00ff \u0018\u00c4\u009d\u00d2W:\u001e\u00fb\f\u00b7\u009c2\u00c1\u0012\u0014/\u00caA\n;\f(\u00e1\u009bL\u00c5\u007f\u008f\u001a\n\u00e2\u0080>\u007f\u00b5uy\u00af\u00c5\u000e\u0001G9d\u008d.\b\u0012`\u0004l\u00bdi\u000f\u0010\u007f\u00a7G9\u00e6\u00bf\u00f8\u00bb\u000e\u00b0\u00d8\u00b6\u00b0\u00ca\u00b65";
                  l = "\u0007T\u00a8A#4zu\u0019\u008c\u00e9\u00c8\u00d6&s@\u00c0\u00b1\u008a?\u00d7\u0097\u00efV\u00b2R\u00dfCzR;T\u00ff \u0018\u00c4\u009d\u00d2W:\u001e\u00fb\f\u00b7\u009c2\u00c1\u0012\u0014/\u00caA\n;\f(\u00e1\u009bL\u00c5\u007f\u008f\u001a\n\u00e2\u0080>\u007f\u00b5uy\u00af\u00c5\u000e\u0001G9d\u008d.\b\u0012`\u0004l\u00bdi\u000f\u0010\u007f\u00a7G9\u00e6\u00bf\u00f8\u00bb\u000e\u00b0\u00d8\u00b6\u00b0\u00ca\u00b65"
                     .length();
                  c0 = 'X';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 6873;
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
            throw new RuntimeException("su/catlean/cq", exception);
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
         throw new RuntimeException("su/catlean/cq" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
