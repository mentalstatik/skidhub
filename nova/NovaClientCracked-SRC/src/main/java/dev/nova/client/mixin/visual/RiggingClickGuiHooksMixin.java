package dev.nova.client.mixin.visual;

import dev.nova.client.network.NetworkGuard;
import dev.nova.client.screen.RiggingClickGui;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.util.ArrayList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RiggingClickGui.class)
public abstract class RiggingClickGuiHooksMixin {
   private static boolean A;

   @Inject(method = "<init>*", at = @At("TAIL"))
   private void A(CallbackInfo var1) {
      if (!A) {
         try {
            Class var2 = dev.nova.client.loader.MappedReflection.forName("dev.nova.client.screen.RiggingClickGui$Section");
            Field var3 = dev.nova.client.loader.MappedReflection.getDeclaredField(var2, "$VALUES");
            var3.setAccessible(true);
            Object var4 = var3.get(null);
            ArrayList var5 = new ArrayList();

            for (int var6 = 0; var6 < Array.getLength(var4); var6++) {
               Object var7 = Array.get(var4, var6);
               String var8 = ((Enum)var7).name();
               if (!"LARPING".equals(var8) && !"EXTRAS".equals(var8)) {
                  var5.add(var7);
               }
            }

            Object var10 = Array.newInstance(var2, var5.size());

            for (int var11 = 0; var11 < var5.size(); var11++) {
               Array.set(var10, var11, var5.get(var11));
            }

            A(var3, var10);
            A = true;
            System.out.println("[Core Rigs] Removed Larping and Extras pages.");
         } catch (Throwable var9) {
            System.err.println("[Core Rigs] Failed to remove Larping and Extras pages: " + var9);
            var9.printStackTrace();
         }
      }
   }

   private static void A(Field var0, Object var1) throws Exception {
      Class var2 = dev.nova.client.loader.MappedReflection.forName("sun.misc.Unsafe");
      Field var3 = dev.nova.client.loader.MappedReflection.getDeclaredField(var2, "theUnsafe");
      var3.setAccessible(true);
      Object var4 = var3.get(null);
      Object var5 = NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var2, "staticFieldBase", Field.class), var4, new Object[]{var0});
      long var6 = (Long)NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var2, "staticFieldOffset", Field.class), var4, new Object[]{var0});
      NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(var2, "putObjectVolatile", Object.class, long.class, Object.class), var4, new Object[]{var5, var6, var1});
   }
}
