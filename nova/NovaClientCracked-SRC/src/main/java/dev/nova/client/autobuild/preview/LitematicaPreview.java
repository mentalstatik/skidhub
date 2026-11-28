package dev.nova.client.autobuild.preview;

import dev.nova.client.autobuild.schematic.MaterialPalette;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.math.BlockPos;

public final class LitematicaPreview {
   private static Boolean C;
   private static BlockPos A;
   private static MaterialPalette B;

   private LitematicaPreview() {
   }

   public static BlockPos C() {
      return A;
   }

   public static BlockPos B(MaterialPalette var0) {
      BlockPos var1;
      if (var0 != null && var0 == B) {
         var1 = A;
      } else {
         var1 = null;
      }

      return var1;
   }

   public static void A(int var0) {
      if (B() && SchematicPreview.A()) {
         SchematicPreview.A(var0);
      }
   }

   public static boolean B() {
      if (C == null) {
         boolean var0;
         if (FabricLoader.getInstance().isModLoaded("litematica") && FabricLoader.getInstance().isModLoaded("malilib")) {
            var0 = true;
         } else {
            var0 = false;
         }

         C = var0;
      }

      return C;
   }

   public static boolean A() {
      return B() && SchematicPreview.A() ? true : MapArtOptions.A();
   }

   public static void D() {
      if (B()) {
         SchematicPreview.C();
      }
   }

   public static String B(MaterialPalette var0, BlockPos var1) {
      boolean var3 = A();
      if (!var3) {
         var1 = A(var0, var1);
      }

      String var2;
      if (B()) {
         try {
            var2 = SchematicPreview.A(var0, var1);
         } catch (Throwable var5) {
            var2 = A(var0, var1, "Litematica preview failed (" + var5 + "); used wireframe.");
         }
      } else {
         var2 = A(var0, var1, null);
      }

      if (!var3 && A()) {
         A = var1;
         B = var0;
      }

      return var2;
   }

   public static BlockPos A(MaterialPalette var0, BlockPos var1) {
      if (var0 != null && var1 != null && var0.E()) {
         MinecraftClient var2 = MinecraftClient.getInstance();
         if (var2 != null && var2.world != null) {
            BlockState var3 = var2.world.getBlockState(var1);
            return var3 != null && !var3.isAir() && !var3.isReplaceable() ? var1.add(0, 1 - var0.G(), 0) : var1;
         } else {
            return var1;
         }
      } else {
         return var1;
      }
   }

   public static void A(MaterialPalette var0) {
      if (var0 != null && var0 == B && A != null && A()) {
         if (B() && SchematicPreview.A()) {
            SchematicPreview.B();
            String var1 = SchematicPreview.A(var0, A);
         } else {
            MapArtOptions.A(var0, A);
            MapArtOptions.A(var0, A);
         }
      }
   }

   private static String A(MaterialPalette var0, BlockPos var1, String var2) {
      MapArtOptions.A(var0, var1);
      String var3;
      if (MapArtOptions.A()) {
         var3 = "Preview enabled: " + var0.B() + " at " + var1.toShortString();
      } else {
         var3 = "Preview disabled.";
      }

      if (var2 != null) {
         var3 = var2 + " " + var3;
      }

      return var3;
   }
}
