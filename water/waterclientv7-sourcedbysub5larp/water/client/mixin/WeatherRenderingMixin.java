package water.client.mixin;

import net.minecraft.client.render.WeatherRendering;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.biome.Biome.Precipitation;
import org.spongepowered.asm.mixin.gen.Invoker;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import water.client.module.features.NoRenderModule;

@org.spongepowered.asm.mixin.Mixin(WeatherRendering.class)
public abstract class WeatherRenderingMixin {
  @Invoker("getPrecipitationAt")
  protected abstract Precipitation water$getPrecipitationAt(World world, BlockPos blockPos);

  @Redirect(
      method = "buildPrecipitationPieces",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/WeatherRendering;getPrecipitationAt(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome$Precipitation;"))
  private Precipitation water$filterRenderedPrecipitation(
      WeatherRendering weatherRendering, World world, BlockPos blockPos) {
    return NoRenderModule.isEnabled(this.water$getPrecipitationAt(world, blockPos));
  }

  @Redirect(
      method = "addParticlesAndSound",
      at =
          @At(
              value = "INVOKE",
              target =
                  "Lnet/minecraft/client/render/WeatherRendering;getPrecipitationAt(Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;)Lnet/minecraft/world/biome/Biome$Precipitation;"))
  private Precipitation water$filterWeatherParticlesAndSounds(
      WeatherRendering weatherRendering, World world, BlockPos blockPos) {
    return NoRenderModule.isEnabled(this.water$getPrecipitationAt(world, blockPos));
  }
}
