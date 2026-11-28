package su.catlean.gui;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.CharacterEvent;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.gui.widget.DraggablePanel;
import su.catlean.net.su;

public final class ConfigScreen extends Screen {
   @NotNull
   public static final ConfigScreen t;
   @NotNull
   private static Set C;
   @Nullable
   private static GuiComponent E;
   @Nullable
   private static DraggablePanel Q;
   private static final long a = xf.a(8397868098766130087L, -7614295941696925435L, MethodHandles.lookup().lookupClass()).a(83751443859298L);
   private static final String[] b;
   private static final String[] c;
   private static final Map d = new HashMap(13);
   private static final long e;

   private ConfigScreen(long var1) {
      var1 = a ^ var1;
      super(Component.nullToEmpty(a<"h">(8446, 509812175759097574L ^ var1)));
   }

   @NotNull
   public final Set L() {
      return C;
   }

   public final void z(long var1, @NotNull Set var3) {
      var1 = a ^ var1;
      Intrinsics.checkNotNullParameter(var3, a<"h">(25367, 8143654816217680896L ^ var1));
      C = var3;
   }

   @Nullable
   public final GuiComponent H() {
      return E;
   }

   public final void Y(@Nullable GuiComponent var1) {
      E = var1;
   }

   @Nullable
   public final DraggablePanel Y() {
      return Q;
   }

   public final void i(@Nullable DraggablePanel var1) {
      Q = var1;
   }

   protected void init() {
      long i = a ^ 113778909329246L;
      Iterable iterable = C;
      int[] aint1 = xm.a<"m">(4136636865555576398L, i);
      boolean flag = false;
      Iterator iterator = iterable.iterator();
      int[] aint = aint1;

      while (iterator.hasNext()) {
         Object object = iterator.next();
         DraggablePanel nh = (DraggablePanel)object;
         boolean flag1 = false;

         try {
            nh.E();
            if (aint == null && aint == null) {
               continue;
            }
            break;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 4173997132935153812L, i);
         }
      }
   }

   public void extractRenderState(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long i = a ^ 4502489531845L;
      long j1 = i ^ 37228000292256L;
      int j = (int)((i ^ 37228000292256L) >>> 32);
      int k = (int)((i ^ 37228000292256L) << 32 >>> 56);
      int l = (int)(j1 << 40 >>> 40);
      long i1 = i ^ 46582287191334L;
      int[] aint1 = xm.a<"m">(861078324876313813L, i);
      Intrinsics.checkNotNullParameter(var1, a<"h">(1268, 8067617570829932983L ^ i));
      int[] aint = aint1;
      o5.k.N(var1, var2, j, (byte)k, var3, l);
      E = null;
      Iterable iterable = C;
      boolean flag = false;

      for (Object object : iterable) {
         DraggablePanel nh = (DraggablePanel)object;
         boolean flag1 = false;

         try {
            nh.u(var1, var2, i1, var3);
            if (aint == null && aint == null) {
               continue;
            }
            break;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, 825960987934489103L, i);
         }
      }
   }

   public boolean isPauseScreen() {
      return false;
   }

   public boolean mouseClicked(@NotNull MouseButtonEvent param1, boolean param2) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ConfigScreen.txt]
   }

   public boolean mouseReleased(@NotNull MouseButtonEvent var1) {
      long i = a ^ 57208178209618L;
      long j = i ^ 72999440751510L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(12665, 5050371529167100579L ^ i));
      double d0 = var1.x();
      double d1 = var1.y();
      int k = var1.button();
      Iterable iterable = C;
      int[] aint1 = xm.a<"m">(-187996477587230142L, i);
      boolean flag = false;
      int[] aint = aint1;
      Iterator iterator = iterable.iterator();

      while (true) {
         if (iterator.hasNext()) {
            Object object = iterator.next();
            DraggablePanel nh = (DraggablePanel)object;
            boolean flag1 = false;

            try {
               nh.r();
               if (aint != null) {
                  break;
               }

               if (aint == null) {
                  continue;
               }
            } catch (NumberFormatException numberformatexception) {
               throw xm.a<"m">(numberformatexception, -152744997341131624L, i);
            }
         }

         o5.k.U(d0, d1, k, j);
         break;
      }

      return super.mouseReleased(var1);
   }

   public boolean mouseScrolled(double var1, double var3, double var5, double var7) {
      long i = a ^ 27837845117737L;
      long j = i ^ 112182436524445L;
      Iterable iterable = C;
      int[] aint1 = xm.a<"m">(-7701375929513272775L, i);
      boolean flag = false;
      int[] aint = aint1;

      for (Object object : iterable) {
         DraggablePanel nh = (DraggablePanel)object;
         boolean flag1 = false;

         try {
            nh.c(var1, var3, j, var7);
            if (aint == null && aint == null) {
               continue;
            }
            break;
         } catch (NumberFormatException numberformatexception) {
            throw xm.a<"m">(numberformatexception, -7666680804294073117L, i);
         }
      }

      return super.mouseScrolled(var1, var3, var5, var7);
   }

   public boolean keyPressed(@NotNull KeyEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ConfigScreen.txt]
   }

   public boolean charTyped(@NotNull CharacterEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/ConfigScreen.txt]
   }

   public void extractBackground(@NotNull GuiGraphicsExtractor var1, int var2, int var3, float var4) {
      long i = a ^ 5390654968866L;
      Intrinsics.checkNotNullParameter(var1, a<"h">(18301, 4149084234388458461L ^ i));
   }

   static {
      long j1 = a ^ 4513222786996L;
      long k1 = j1 ^ 66166914447048L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int k = 1; k < 8; k++) {
         abyte2[k] = (byte)(j1 << k * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[11];
      int l = 0;
      String s = "<encrypted string table #1 — raw/blobs/ConfigScreen/1.txt>";
      int i1 = 1700 /* encrypted table #0, raw/blobs/ConfigScreen/0.txt */;
      char c0 = '(';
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
                     c = new String[11];
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte2 = new byte[]{(byte)(j1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int i = 1; i < 8; i++) {
                        abyte2[i] = (byte)(j1 << i * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte2)), new IvParameterSpec(new byte[8]));
                     long j = 3729274646647513817L;
                     byte[] abyte = cipher.doFinal(
                        new byte[]{
                           (byte)(j >>> 56), (byte)(j >>> 48), (byte)(j >>> 40), (byte)(j >>> 32), (byte)(j >>> 24), (byte)(j >>> 16), (byte)(j >>> 8), (byte)j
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
                     e = i2;
                     t = new ConfigScreen(k1);
                     DraggablePanel[] anh = new DraggablePanel[]{ny.T, k8.Z, ks.f, kv.D, ne.s};
                     C = SetsKt.setOf(anh);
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

                  s = "K_\"\u00b2\u0098\u0086\u00be\u001a\u00fa-\u00bb\u00b3\u0001\u00d9\u00b3\u0085\u0010\u001ddV\u00f6H~hUG\u0088\\\u00e4p=1\u009e";
                  i1 = "K_\"\u00b2\u0098\u0086\u00be\u001a\u00fa-\u00bb\u00b3\u0001\u00d9\u00b3\u0085\u0010\u001ddV\u00f6H~hUG\u0088\\\u00e4p=1\u009e".length();
                  c0 = 16;
                  l1 = -1;
            }

            s1 = s.substring(++l1, l1 + c0);
            b0 = 0;
         }
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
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
      int i = var0 ^ (int)(var1 & 32767L) ^ 5990;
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
            throw new RuntimeException("su/catlean/ly", exception);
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
         throw new RuntimeException("su/catlean/ly" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
