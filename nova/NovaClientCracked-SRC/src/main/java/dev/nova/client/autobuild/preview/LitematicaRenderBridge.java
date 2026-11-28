package dev.nova.client.autobuild.preview;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.network.NetworkGuard;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.IdentityHashMap;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.util.math.BlockPos;

@Environment(EnvType.CLIENT)
public final class LitematicaRenderBridge {
   private static final Map<Object, Boolean> A;
   private static boolean C;
   private static long B;

   private LitematicaRenderBridge() {
   }

   public static void A() {
      boolean var0 = NovaSettings.È();
      long var1 = System.currentTimeMillis();
      if (var0 != C) {
         A(var0);
         C = var0;
         B = var1;
      } else {
         if (var0 && var1 - B > 3000L) {
            A(true);
            B = var1;
         }
      }
   }

   public static void A(boolean var0) {
      boolean var1 = false;

      try {
         Class var2 = dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.config.Configs$Visuals");
         boolean var4 = false | A(var2, "ENABLE_PLACEMENT_BOXES_RENDERING", var0);
         var1 = var4;
         var1 = var4 | A(var2, "ENABLE_SCHEMATIC_FAKE_LIGHTING", var0);
      } catch (Throwable var5) {
      }

      if (!var0) {
         A.clear();
      }

      if (var1) {
         B();
      }
   }

   public static BlockState A(BlockState var0, BlockPos var1) {
      BlockState var2 = NovaSettings.A(var0);
      if (var2 == null) {
         var2 = var0;
      }

      if (NovaSettings.È() && var1 != null) {
         Object var3;
         try {
            var3 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.world.SchematicWorldHandler"), "getSchematicWorld"), null, new Object[0]);
            if (var3 == null) {
               return var2;
            }
         } catch (Throwable var15) {
            return var2;
         }

         Object var5;
         try {
            Class var8 = var3.getClass();
            Class[] var10 = new Class[]{BlockPos.class};
            Method var4 = dev.nova.client.loader.MappedReflection.getMethod(var8, "getBlockState", var10);
            Object[] var11 = new Object[]{var1};
            var5 = NetworkGuard.invoke(var4, var3, var11);
            if (!(var5 instanceof BlockState) || ((BlockState)var5).isAir() || ((BlockState)var5).isOf(Blocks.AIR)) {
               return var2;
            }
         } catch (Throwable var17) {
            return var2;
         }

         BlockState var9;
         label74: {
            BlockState var6;
            label75: {
               try {
                  var6 = NovaSettings.F((BlockState)var5);
                  if (var6 != null && !var6.isAir()) {
                     break label75;
                  }
               } catch (Throwable var16) {
                  return var2;
               }

               try {
                  var9 = var2;
                  break label74;
               } catch (Throwable var14) {
                  return var2;
               }
            }

            try {
               var9 = var6;
            } catch (Throwable var13) {
               return var2;
            }
         }

         try {
            return var9;
         } catch (Throwable var12) {
            return var2;
         }
      } else {
         return var2;
      }
   }

   private static boolean A(Class<?> var0, String var1, boolean var2) throws Exception {
      Field var3 = dev.nova.client.loader.MappedReflection.getDeclaredField(var0, var1);
      var3.setAccessible(true);
      Object var4 = var3.get(null);
      if (var4 == null) {
         return false;
      }

      Boolean var5 = A(var4);
      if (var5 == null) {
         return false;
      }

      if (var2) {
         Object var7 = A.putIfAbsent(var4, var5);
         if (var5) {
            A(var4, false);
            return true;
         } else {
            return false;
         }
      } else {
         Object var6 = A.get(var4);
         if ((Boolean)var6 != null && var5 != (Boolean)var6) {
            A(var4, (Boolean)var6);
            return true;
         } else {
            return false;
         }
      }
   }

   private static Boolean A(Object var0) {
      String[] var1 = new String[]{"getBooleanValue", "getValue"};

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var5 = var1[var2];
         String var3 = var5;

         try {
            Class var6 = var0.getClass();
            String var9 = var3;
            Class[] var10 = new Class[0];
            Method var7 = dev.nova.client.loader.MappedReflection.getMethod(var6, var9, var10);
            Object[] var11 = new Object[0];
            Object var4 = NetworkGuard.invoke(var7, var0, var11);
            if (var4 instanceof Boolean) {
               return (Boolean)var4;
            }
         } catch (Throwable var12) {
         }
      }

      return null;
   }

   private static void A(Object var0, boolean var1) {
      String[] var3 = new String[]{"setBooleanValue", "setValue"};

      for (int var4 = 0; var4 < var3.length; var4++) {
         String var6 = var3[var4];
         String var5 = var6;

         try {
            Class var7 = var0.getClass();
            String var11 = var5;
            Class[] var12 = new Class[1];
            Class var2 = boolean.class;
            var12[0] = var2;
            Method var8 = dev.nova.client.loader.MappedReflection.getMethod(var7, var11, var12);
            Object[] var13 = new Object[1];
            Boolean var14 = var1;
            var13[0] = var14;
            Object var9 = NetworkGuard.invoke(var8, var0, var13);
            return;
         } catch (Throwable var15) {
         }
      }
   }

   private static void B() {
      try {
         Object var0 = NetworkGuard.invoke(
            dev.nova.client.loader.MappedReflection.getMethod(dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.data.DataManager"), "getSchematicPlacementManager"), null, new Object[0]
         );
         A(var0, "markAllPlacementsOfAllSubRegionsForRebuild");
         A(var0, "markAllPlacementsForRebuild");
      } catch (Throwable var5) {
      }

      try {
         Object var3 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.render.LitematicaRenderer"), "getInstance"), null, new Object[0]);
         A(var3, "piecewisePrepareAndUpdate");
         A(var3, "loadRenderers");
         A(var3, "reloadRenderer");
         A(var3, "setNeedsUpdate");
      } catch (Throwable var4) {
      }
   }

   private static void A(Object var0, String var1) {
      if (var0 != null) {
         try {
            Method var2 = dev.nova.client.loader.MappedReflection.getMethod(var0.getClass(), var1);
            var2.setAccessible(true);
            Object var3 = NetworkGuard.invoke(var2, var0, new Object[0]);
         } catch (Throwable var5) {
         }
      }
   }

   static {
      IdentityHashMap var0 = new IdentityHashMap();
      A = var0;
   }
}
