package su.catlean.mixin.accessors;

import net.minecraft.client.MouseHandler;
import net.minecraft.client.input.MouseButtonInfo;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({MouseHandler.class})
public interface MouseHandlerAccessor {
   @Invoker("onButton")
   void iMouseClick(long var1, MouseButtonInfo var3, int var4);
}
