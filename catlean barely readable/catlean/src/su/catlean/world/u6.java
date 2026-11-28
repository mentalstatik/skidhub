package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.network.DisconnectEvent;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.event.events.world.EntityRemove;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class u6 implements op {
   @NotNull
   public static final u6 H;
   public static final double h = -0.0784;
   public static final double o = 0.2837;
   public static final double p = 0.08511;
   public static final double b = 0.45392000000000005;
   public static final double u = 0.056740000000000006;
   @NotNull
   private static final Map R;
   private static int i;
   private static final long a = xf.a(-211471629590990990L, 2407137797308461543L, MethodHandles.lookup().lookupClass()).a(11164265637269L);
   private static final String[] c;
   private static final String[] d;
   private static final Map e = new HashMap(13);

   private u6() {
   }

   @NotNull
   public final Map B() {
      return R;
   }

   @Flow(
      priority = 20
   )
   private final void B(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u6.txt]
   }

   // [body not decompilable by Vineflower — bytecode: raw/bytecode/u6.txt]
   @Flow
   private final void f(EntityRemove var1) {
      long ix = a ^ 31365841298074L;
      if (var1.getEntity() != null) {
         Map map = R;
         synchronized (map) {
            boolean flag = false;
            Map map1 = R;
            Entity entity = var1.getEntity();
            Intrinsics.checkNotNull(entity);
            wf wf = (wf)map1.remove(entity.getId());
         }
      }
   }

   @Flow
   private final void A(DisconnectEvent var1) {
      R.clear();
   }

   @NotNull
   public final synchronized Vec3 Q(long var1, @NotNull Player var3, int var4) {
      var1 = a ^ var1;
      int ix = (int)((var1 ^ 49549126509953L) >>> 48);
      long j = (var1 ^ 49549126509953L) << 16 >>> 16;
      Intrinsics.checkNotNullParameter(var3, a<"x">(16200, 1533307513566083231L ^ var1));
      Vec3 vec3 = this.G(var3, var4, (short)ix, j).getCenter().add(0.0, -var3.getBoundingBox().getYsize() / 2.0, 0.0);
      Intrinsics.checkNotNullExpressionValue(vec3, a<"x">(30716, 6459225175128043564L ^ var1));
      return vec3;
   }

   @NotNull
   public final synchronized AABB G(@NotNull Player param1, int param2, short param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u6.txt]
   }

   @NotNull
   public final Vec3 a(int param1, @NotNull Player param2, int param3, int param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/u6.txt]
   }

   static {
      long l = a ^ 14995292055858L;
      xm.a<"m">(51, -8143915528442925466L, l);
      Cipher cipher;
      Cipher cipher1 = cipher = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte1 = new byte[]{(byte)(l >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int ix = 1; ix < 8; ix++) {
         abyte1[ix] = (byte)(l << ix * 8 >>> 56);
      }

      cipher1.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte1)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[9];
      int j = 0;
      String s = "<encrypted string table #1 — raw/blobs/u6/1.txt>";
      int k = 696 /* encrypted table #0, raw/blobs/u6/0.txt */;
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
                  astring[j++] = s2;
                  if ((i1 += c0) >= k) {
                     c = astring;
                     d = new String[9];
                     H = new u6();
                     Map map = Collections.synchronizedMap(new HashMap());
                     Intrinsics.checkNotNullExpressionValue(map, a<"x">(1613, 539891749751613690L ^ l));
                     R = map;
                     return;
                  }

                  c0 = s.charAt(i1);
                  break;
               default:
                  astring[j++] = s2;
                  if ((i1 += c0) < k) {
                     c0 = s.charAt(i1);
                     continue label27;
                  }

                  s = "\r\u009d|\u00cd\u00c1\u0017\b+\r\u0006\u00c2\t\"\u00bb\u00d9]<\u00dd\u00a4h2\u009b.`\u00e7\u00ba\u0015\u00fc\u009aV\u0094s(\u008f\u00fcC\u00c9\u0018k\u00902\u009e\u00a8\u00f7\u00fet\t[\u00ef\u00fc\u00dd\u00a8bS\n\u00ebR@,\u008f.\u0093\u00c6[\u00c9\u00de\u00b2\u0004\u00bb\u00a8\u00e7i\u00bc";
                  k = "\r\u009d|\u00cd\u00c1\u0017\b+\r\u0006\u00c2\t\"\u00bb\u00d9]<\u00dd\u00a4h2\u009b.`\u00e7\u00ba\u0015\u00fc\u009aV\u0094s(\u008f\u00fcC\u00c9\u0018k\u00902\u009e\u00a8\u00f7\u00fet\t[\u00ef\u00fc\u00dd\u00a8bS\n\u00ebR@,\u008f.\u0093\u00c6[\u00c9\u00de\u00b2\u0004\u00bb\u00a8\u00e7i\u00bc"
                     .length();
                  c0 = ' ';
                  i1 = -1;
            }

            s1 = s.substring(++i1, i1 + c0);
            b0 = 0;
         }
      }
   }

   public static void o(int var0) {
      i = var0;
   }

   public static int f() {
      return i;
   }

   public static int x() {
      int ix = f();

      try {
         return ix == 0 ? 32 : 0;
      } catch (NumberFormatException numberformatexception) {
         throw a(numberformatexception);
      }
   }

   private static NumberFormatException a(NumberFormatException var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int j;
      char[] achar = new char[j = var0.length];

      for (int k = 0; k < j; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < j - 2) {
            char c1 = (char)((char)(l & 15) << '\f');
            byte b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63) << 6);
            b1 = var0[++k];
            c1 = (char)(c1 | (char)(b1 & 63));
            achar[ix++] = c1;
         }
      }

      return new String(achar, 0, ix);
   }

   private static String a(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 25064;
      if (d[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])e.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               e.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/u6", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int j = 1; j < 8; j++) {
            abyte[j] = (byte)(var1 << j * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = c[ix].getBytes("ISO-8859-1");
         d[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return d[ix];
   }

   private static Object a(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long j = (Long)var3[1];
      String s = a(ix, j);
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
         throw new RuntimeException("su/catlean/u6" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
