package water.client.mixin;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.render.entity.EntityRenderManager;

@Environment(EnvType.CLIENT)
@org.spongepowered.asm.mixin.Mixin(EntityRenderManager.class)
public interface EntityRenderManagerAccessorsMixin {}
