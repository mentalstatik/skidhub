package su.catlean.render;

import com.mojang.blaze3d.pipeline.MainTarget;
import com.mojang.blaze3d.vertex.PoseStack;
import java.awt.Color;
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
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class fn {
   @Nullable
   private MainTarget t;
   @Nullable
   private MainTarget O;
   private boolean b;
   private static final long a = xf.a(-3105606151389117723L, 6422975701626789819L, MethodHandles.lookup().lookupClass()).a(36389131316672L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   public fn() {
   }

   @Nullable
   public final MainTarget R() {
      return this.t;
   }

   public final void j(@Nullable MainTarget var1) {
      this.t = var1;
   }

   @Nullable
   public final MainTarget X() {
      return this.O;
   }

   public final void V(@Nullable MainTarget var1) {
      this.O = var1;
   }

   public final boolean Q() {
      return this.b;
   }

   public final void x(boolean var1) {
      this.b = var1;
   }

   public final void X(@NotNull PoseStack var1, boolean var2, int var3, long var4, int var6) {
      var4 = a ^ var4;
      long i = var4 ^ 116496123689720L;
      int j = (int)((var4 ^ 122810456195628L) >>> 56);
      long k = (var4 ^ 122810456195628L) << 8 >>> 8;
      Intrinsics.checkNotNullParameter(var1, a<"b">(19985, 274818641231655367L ^ var4));
      this.b = true;
      this.V(i);
      this.h(var1, var2, var3, var6, (byte)j, k);
      this.b = false;
   }

   public final void w(
      @NotNull kl param1,
      @NotNull Color param2,
      boolean param3,
      boolean param4,
      float param5,
      long param6,
      float param8,
      float param9,
      float param10,
      int param11,
      @NotNull Color param12,
      @NotNull Color param13,
      int param14,
      float param15,
      float param16,
      float param17,
      float param18,
      float param19,
      float param20
   ) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fn.txt]
   }

   private final void V(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fn.txt]
   }

   private final void h(PoseStack param1, boolean param2, int param3, int param4, byte param5, long param6) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/fn.txt]
   }

   static {
      long i = a ^ 7243559186355L;
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(i >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int j = 1; j < 8; j++) {
         abyte1[j] = (byte)(i << j * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[12];
      int k = 0;
      String s = "<encrypted string table #1 — raw/blobs/fn/1.txt>";
      int l = 1391 /* encrypted table #0, raw/blobs/fn/0.txt */;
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
                     c = astring;
                     d = new String[12];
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

                  s = "\u00c77+)\u00fb*\u00ca9\"\u00a2\u00eb{h\u00e0\u00bf\u00cd\u00e96\u000e\u0003\u00f6\u001e\u00b5\u0018\u000fE\u0016\u0081\u00af\u00a9\u00b51\u0095\u00b4\u00dfn(9\t\u00c2\u00d0l\n\u007f\u001c\u00fa\u009e3\u00c8=\r\u008b|\u00f6\u00a3z(\u0081V\u001f%\u0018\u0014?:\u0092%\u001d\u00dc~\u00cd\b3\u00ca??\u00cb\u00f9\u00be,\u001bi\u001f\u0081q\u00b9S\u0084\u00b5\u00ac\u00a1\u00d3D\u00bfT\u00c3s";
                  l = "\u00c77+)\u00fb*\u00ca9\"\u00a2\u00eb{h\u00e0\u00bf\u00cd\u00e96\u000e\u0003\u00f6\u001e\u00b5\u0018\u000fE\u0016\u0081\u00af\u00a9\u00b51\u0095\u00b4\u00dfn(9\t\u00c2\u00d0l\n\u007f\u001c\u00fa\u009e3\u00c8=\r\u008b|\u00f6\u00a3z(\u0081V\u001f%\u0018\u0014?:\u0092%\u001d\u00dc~\u00cd\b3\u00ca??\u00cb\u00f9\u00be,\u001bi\u001f\u0081q\u00b9S\u0084\u00b5\u00ac\u00a1\u00d3D\u00bfT\u00c3s"
                     .length();
                  c0 = '8';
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 12059;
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
            throw new RuntimeException("su/catlean/fn", exception);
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
         throw new RuntimeException("su/catlean/fn" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
