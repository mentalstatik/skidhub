package su.catlean.world;

import java.lang.invoke.CallSite;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.invoke.MutableCallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkAccess;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import su.catlean.event.bus.Flow;
import su.catlean.event.events.player.PlayerUpdateEvent;
import su.catlean.model.c;
import su.catlean.model.ii;
import su.catlean.model.types.op;
import su.catlean.net.su;

public final class vg implements op {
   @NotNull
   public static final vg d;
   @NotNull
   private static final ExecutorService W;
   @Nullable
   private static Future w;
   @NotNull
   private static final ii F;
   @NotNull
   private static final Set D;
   @NotNull
   private static final Set h;
   @NotNull
   private static List K;
   @NotNull
   private static final List G;
   @NotNull
   private static final List e;
   @NotNull
   private static final List o;
   private static final long a = xf.a(7641763775867891427L, -6188740659162579819L, MethodHandles.lookup().lookupClass()).a(183650295238966L);
   private static final String[] b;
   private static final String[] c;
   private static final Map f = new HashMap(13);
   private static final long[] g;
   private static final Integer[] i;
   private static final Map j;

   private vg() {
   }

   private final int S(long var1) {
      var1 = a ^ var1;
      long ix = (var1 ^ 18191820552905L) >>> 16;
      int jx = (int)((var1 ^ 18191820552905L) << 48 >>> 48);
      long k = var1 ^ 30158210260214L;
      return Math.min(b<"b">(23402, 8561699918654988476L ^ var1), Math.max(b2.c.S(ix, (char)jx), BlockESP.s.y(k)));
   }

   private final int t(long var1) {
      var1 = a ^ var1;
      long ix = var1 ^ 33579681702765L;
      long jx = var1 ^ 26309585808158L;
      return Math.min(b<"b">(20544, 7674309008156539416L ^ var1), Math.max(b2.c.i(jx), BlockESP.s.H(ix)));
   }

   @Flow
   private final void c(PlayerUpdateEvent param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   @NotNull
   public final List m(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   public final boolean u(byte param1, long param2, @NotNull BlockPos param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   @NotNull
   public final BlockState u(short param1, int param2, int param3, int param4, long param5) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   private final BlockState Z(int var1, long var2, int var4, int var5) {
      var2 = a ^ var2;
      int ix = (int)((var2 ^ 59852121487528L) >>> 48);
      long jx = (var2 ^ 59852121487528L) << 16 >>> 16;
      return this.u((short)ix, var1, var4, var5, jx);
   }

   private final boolean O(int var1, int var2, byte var3, int var4, int var5, int var6) {
      long ix = ((long)var3 << 56 | (long)var5 << 32 >>> 8 | (long)var6 << 40 >>> 40) ^ a;
      long jx = ix ^ 19637666569106L;
      return this.Z(var1, jx, var2, var4).canBeReplaced();
   }

   private final boolean Y(ChunkAccess param1, long param2, int param4, char param5, int param6, int param7) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   private final boolean z(int var1, int var2, long var3, int var5) {
      var3 = a ^ var3;
      int ix = (int)((var3 ^ 88485125520507L) >>> 48);
      long jx = (var3 ^ 88485125520507L) << 16 >>> 16;
      return h.contains(this.u((short)ix, var1, var2, var5, jx).getBlock());
   }

   private final boolean j(int var1, int var2, int var3, int var4, int var5, char var6) {
      long ix = ((long)var4 << 32 | (long)var5 << 48 >>> 32 | (long)var6 << 48 >>> 48) ^ a;
      int jx = (int)((ix ^ 132148377942847L) >>> 48);
      long k = (ix ^ 132148377942847L) << 16 >>> 16;
      return D.contains(this.u((short)jx, var1, var2, var3, k).getBlock());
   }

   private final vl E(int param1, int param2, int param3, long param4) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   private final List v(long param1) {
      // [body not decompilable by Vineflower — bytecode: raw/bytecode/vg.txt]
   }

   private static final List H() {
      long ix = a ^ 83978895512811L;
      long jx = ix ^ 35511465096904L;
      return d.v(jx);
   }

   private static final List i(Throwable var0) {
      return CollectionsKt.emptyList();
   }

   static {
      long l1 = a ^ 11625096468091L;
      Cipher cipher1;
      Cipher cipher2 = cipher1 = Cipher.getInstance("DES/CBC/PKCS5Padding");
      SecretKeyFactory secretkeyfactory = SecretKeyFactory.getInstance("DES");
      byte[] abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

      for (int i1 = 1; i1 < 8; i1++) {
         abyte3[i1] = (byte)(l1 << i1 * 8 >>> 56);
      }

      cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
      String[] astring = new String[10];
      int j1 = 0;
      String s1 = "<encrypted string table #1 — raw/blobs/vg/1.txt>";
      int k1 = 967 /* encrypted table #0, raw/blobs/vg/0.txt */;
      char c0 = 16;
      int i2 = -1;

      label54:
      while (true) {
         String s2 = s1.substring(++i2, i2 + c0);
         int i3 = -1;

         while (true) {
            byte[] abyte2 = cipher1.doFinal(s2.getBytes("ISO-8859-1"));
            String s3 = a(abyte2).intern();
            switch (i3) {
               case 0:
                  astring[j1++] = s3;
                  if ((i2 += c0) >= k1) {
                     b = astring;
                     c = new String[10];
                     j = new HashMap(13);
                     Cipher cipher;
                     cipher2 = cipher = Cipher.getInstance("DES/CBC/NoPadding");
                     secretkeyfactory = SecretKeyFactory.getInstance("DES");
                     abyte3 = new byte[]{(byte)(l1 >>> 56), 0, 0, 0, 0, 0, 0, 0};

                     for (int ix = 1; ix < 8; ix++) {
                        abyte3[ix] = (byte)(l1 << ix * 8 >>> 56);
                     }

                     cipher2.init(2, secretkeyfactory.generateSecret(new DESKeySpec(abyte3)), new IvParameterSpec(new byte[8]));
                     long[] along = new long[9];
                     int jx = 0;
                     String s = "\u0002!\u00eb 3^\u0087\u0089\u00bf\bk\u00da\u00b0\u00e4\u00b9\u000e\u00a0\u00a9\u00fe\u00d3k\u00ee\u00d8\u00e1\u000e\u00f0\u00dfR\u00ea`\u000e\u000bxCE\u00b6<\u00b9iU\u0081\u00b9#P\r\u00de\u00ce2AaE\u00b7\u00a3(P\u009d";
                     int k = "\u0002!\u00eb 3^\u0087\u0089\u00bf\bk\u00da\u00b0\u00e4\u00b9\u000e\u00a0\u00a9\u00fe\u00d3k\u00ee\u00d8\u00e1\u000e\u00f0\u00dfR\u00ea`\u000e\u000bxCE\u00b6<\u00b9iU\u0081\u00b9#P\r\u00de\u00ce2AaE\u00b7\u00a3(P\u009d"
                        .length();
                     byte b0 = 0;

                     label36:
                     while (true) {
                        i3 = b0;
                        b0 += 8;
                        byte[] abyte = s.substring(i3, b0).getBytes("ISO-8859-1");
                        long[] along1 = along;
                        i3 = jx++;
                        long k2 = (abyte[0] & 255L) << 56
                           | (abyte[1] & 255L) << 48
                           | (abyte[2] & 255L) << 40
                           | (abyte[3] & 255L) << 32
                           | (abyte[4] & 255L) << 24
                           | (abyte[5] & 255L) << 16
                           | (abyte[6] & 255L) << 8
                           | abyte[7] & 255L;
                        byte b2 = -1;

                        while (true) {
                           long l = k2;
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
                           long l2 = (abyte1[0] & 255L) << 56
                              | (abyte1[1] & 255L) << 48
                              | (abyte1[2] & 255L) << 40
                              | (abyte1[3] & 255L) << 32
                              | (abyte1[4] & 255L) << 24
                              | (abyte1[5] & 255L) << 16
                              | (abyte1[6] & 255L) << 8
                              | abyte1[7] & 255L;
                           switch (b2) {
                              case 0:
                                 along1[i3] = l2;
                                 if (b0 >= k) {
                                    g = along;
                                    i = new Integer[9];
                                    d = new vg();
                                    ExecutorService executorservice = Executors.newVirtualThreadPerTaskExecutor();
                                    Intrinsics.checkNotNullExpressionValue(executorservice, a<"p">(1019, 2844703916870657247L ^ l1));
                                    W = executorservice;
                                    long j2 = 297178341715725783L ^ l1;
                                    F = new ii();
                                    Block[] ablock = new Block[]{Blocks.OBSIDIAN, Blocks.ENDER_CHEST, Blocks.ANCIENT_DEBRIS, Blocks.NETHERITE_BLOCK};
                                    D = SetsKt.setOf(ablock);
                                    ablock = new Block[]{Blocks.BEDROCK, Blocks.BARRIER};
                                    h = SetsKt.setOf(ablock);
                                    K = CollectionsKt.emptyList();
                                    Vec3i[] avec3i = new Vec3i[b<"b">(5001, j2)];
                                    avec3i[0] = new Vec3i(-1, 0, 1);
                                    avec3i[1] = new Vec3i(0, 0, 2);
                                    avec3i[2] = new Vec3i(1, 0, 2);
                                    avec3i[3] = new Vec3i(2, 0, 1);
                                    avec3i[4] = new Vec3i(2, 0, 0);
                                    avec3i[5] = new Vec3i(1, 0, -1);
                                    G = CollectionsKt.listOf(avec3i);
                                    Vec3i[] avec3i1 = new Vec3i[]{new Vec3i(-1, 0, 1), new Vec3i(0, 0, 2), new Vec3i(1, 0, 1), new Vec3i(1, 0, 0)};
                                    e = CollectionsKt.listOf(avec3i1);
                                    Vec3i[] avec3i2 = new Vec3i[]{new Vec3i(0, 0, 1), new Vec3i(1, 0, 1), new Vec3i(2, 0, 0), new Vec3i(1, 0, -1)};
                                    o = CollectionsKt.mutableListOf(avec3i2);
                                    return;
                                 }
                                 break;
                              default:
                                 along1[i3] = l2;
                                 if (b0 < k) {
                                    continue label36;
                                 }

                                 s = "\u00fb\u00a9*\u00fc\u00a84\u00f8\u001f\u00f8E\u00d5|\u000e\u00ec?a";
                                 k = "\u00fb\u00a9*\u00fc\u00a84\u00f8\u001f\u00f8E\u00d5|\u000e\u00ec?a".length();
                                 b0 = 0;
                           }

                           byte b1 = b0;
                           b0 += 8;
                           abyte = s.substring(b1, b0).getBytes("ISO-8859-1");
                           along1 = along;
                           i3 = jx++;
                           k2 = (abyte[0] & 255L) << 56
                              | (abyte[1] & 255L) << 48
                              | (abyte[2] & 255L) << 40
                              | (abyte[3] & 255L) << 32
                              | (abyte[4] & 255L) << 24
                              | (abyte[5] & 255L) << 16
                              | (abyte[6] & 255L) << 8
                              | abyte[7] & 255L;
                           b2 = 0;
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

                  s1 = "\u00f2\u00f5&\u00ac\u000b\u0007\u00b8\u00deZ-<g\u0004\u0010)\u00fc\u00c7/]K\t\u00f7\u00ab\u00b1#\u00aeG\u0013R\u00a5\u00f8\u00d7@9\u00c5PV\u008c[g\u0001\u0019\u00b3\u00fe\u001eC\u00e3\u009c\u00a2\u00fe\u00d4\u00b3\u0017\u0097\u00eb\u00de7c'*\u00e8\u001a\u00f7\u00f1\u00f7l\u00064\u00ff\u00db\u00b2\u00d6\u00fec\u001as\u00b1`?\u00f4\u009d=\u00e0\u00ae\u0006g\u00b0\u00d2Yb\u0085\u00d0\u001f\u00a9\u0010\u0017G";
                  k1 = "\u00f2\u00f5&\u00ac\u000b\u0007\u00b8\u00deZ-<g\u0004\u0010)\u00fc\u00c7/]K\t\u00f7\u00ab\u00b1#\u00aeG\u0013R\u00a5\u00f8\u00d7@9\u00c5PV\u008c[g\u0001\u0019\u00b3\u00fe\u001eC\u00e3\u009c\u00a2\u00fe\u00d4\u00b3\u0017\u0097\u00eb\u00de7c'*\u00e8\u001a\u00f7\u00f1\u00f7l\u00064\u00ff\u00db\u00b2\u00d6\u00fec\u001as\u00b1`?\u00f4\u009d=\u00e0\u00ae\u0006g\u00b0\u00d2Yb\u0085\u00d0\u001f\u00a9\u0010\u0017G"
                     .length();
                  c0 = ' ';
                  i2 = -1;
            }

            s2 = s1.substring(++i2, i2 + c0);
            i3 = 0;
         }
      }
   }

   private static Throwable a(Throwable var0) {
      return var0;
   }

   private static String a(byte[] var0) {
      int ix = 0;
      int jx;
      char[] achar = new char[jx = var0.length];

      for (int k = 0; k < jx; k++) {
         int l;
         if ((l = 255 & var0[k]) < 192) {
            achar[ix++] = (char)l;
         } else if (l < 224) {
            char c0 = (char)((char)(l & 31) << 6);
            byte b0 = var0[++k];
            c0 = (char)(c0 | (char)(b0 & 63));
            achar[ix++] = c0;
         } else if (k < jx - 2) {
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
      int ix = var0 ^ (int)(var1 & 32767L) ^ 27063;
      if (c[ix] == null) {
         Object[] aobject;
         try {
            Long olong = Thread.currentThread().threadId();
            aobject = (Object[])f.get(olong);
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/PKCS5Padding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               f.put(olong, aobject);
            }
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vg", exception);
         }

         byte[] abyte = new byte[8];
         abyte[0] = (byte)(var1 >>> 56);

         for (int jx = 1; jx < 8; jx++) {
            abyte[jx] = (byte)(var1 << jx * 8 >>> 56);
         }

         DESKeySpec deskeyspec = new DESKeySpec(abyte);
         SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
         ((Cipher)aobject[0]).init(2, secretkey, (IvParameterSpec)aobject[2]);
         byte[] abyte1 = b[ix].getBytes("ISO-8859-1");
         c[ix] = a(((Cipher)aobject[0]).doFinal(abyte1));
      }

      return c[ix];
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
         throw new RuntimeException("su/catlean/vg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }

   private static int b(int var0, long var1) {
      int ix = var0 ^ (int)(var1 & 32767L) ^ 20679;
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
         long jx = g[ix];
         byte[] abyte1 = new byte[]{
            (byte)(jx >>> 56), (byte)(jx >>> 48), (byte)(jx >>> 40), (byte)(jx >>> 32), (byte)(jx >>> 24), (byte)(jx >>> 16), (byte)(jx >>> 8), (byte)jx
         };
         Long olong = Thread.currentThread().threadId();
         Object[] aobject = (Object[])j.get(olong);

         byte[] abyte2;
         try {
            if (aobject == null) {
               aobject = new Object[]{Cipher.getInstance("DES/CBC/NoPadding"), SecretKeyFactory.getInstance("DES"), new IvParameterSpec(new byte[8])};
               j.put(olong, aobject);
            }

            DESKeySpec deskeyspec = new DESKeySpec(abyte);
            SecretKey secretkey = ((SecretKeyFactory)aobject[1]).generateSecret(deskeyspec);
            Cipher cipher = (Cipher)aobject[0];
            cipher.init(2, secretkey, (IvParameterSpec)aobject[2]);
            abyte2 = cipher.doFinal(abyte1);
         } catch (Exception exception) {
            throw new RuntimeException("su/catlean/vg", exception);
         }

         int k = (abyte2[4] & 255) << 24 | (abyte2[5] & 255) << 16 | (abyte2[6] & 255) << 8 | abyte2[7] & 255;
         i[ix] = k;
      }

      return i[ix];
   }

   private static int b(Lookup var0, MutableCallSite var1, String var2, Object[] var3) {
      int ix = (Integer)var3[0];
      long jx = (Long)var3[1];
      int k = b(ix, jx);
      MethodHandle methodhandle = MethodHandles.constant(int.class, k);
      var1.setTarget(MethodHandles.dropArguments(methodhandle, 0, int.class, long.class));
      return k;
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
         throw new RuntimeException("su/catlean/vg" + " : " + var1 + " : " + var2.toString(), exception);
      }
   }
}
