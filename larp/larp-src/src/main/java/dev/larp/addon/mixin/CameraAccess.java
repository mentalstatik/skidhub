package dev.larp.addon.mixin;

import net.minecraft.client.render.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Camera.class})
public interface CameraAccess {
   @Accessor("thirdPerson")
   void larp$setThirdPerson(boolean var1);

   @Invoker("setRotation")
   void larp$setRotation(float var1, float var2);

   @Invoker("setPos")
   void larp$setPos(double var1, double var3, double var5);
}
