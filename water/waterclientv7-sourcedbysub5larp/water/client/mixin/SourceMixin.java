package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.sound.Source;
import org.spongepowered.asm.mixin.gen.Accessor;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(Source.class)
public interface SourceMixin {
  @Accessor("pointer")
  int rtx$getSourceId();
}
