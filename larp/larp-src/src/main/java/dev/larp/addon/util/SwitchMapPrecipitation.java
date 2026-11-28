package dev.larp.addon.util;

import net.minecraft.world.biome.Biome.Precipitation;

public class SwitchMapPrecipitation {
   public static final int[] $SwitchMap$net$minecraft$world$biome$Biome$Precipitation = new int[Precipitation.values().length];

   public SwitchMapPrecipitation() {
   }

   static {
      try {
         int var10 = Precipitation.RAIN.ordinal();
         $SwitchMap$net$minecraft$world$biome$Biome$Precipitation[var10] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         int var12 = Precipitation.SNOW.ordinal();
         $SwitchMap$net$minecraft$world$biome$Biome$Precipitation[var12] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
