package dev.nova.client.mixin.rigging;

import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.OffhandStackOverride;
import dev.nova.client.module.rigging.RigInventoryTracker;
import net.minecraft.component.ComponentHolder;
import net.minecraft.component.ComponentType;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.MapIdComponent;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ComponentHolder.class)
public interface ComponentHolderGetMixin {
   @Inject(method = "get(Lnet/minecraft/component/ComponentType;)Ljava/lang/Object;", at = @At("HEAD"), cancellable = true)
   private <T> void onGet(ComponentType<? extends T> var1, CallbackInfoReturnable<T> var2) {
      if (var1 == DataComponentTypes.MAP_ID) {
         if (((Object)this) instanceof ItemStack var3) {
            if (OffhandStackOverride.C()) {
               MapIdComponent var4 = RigInventoryTracker.E(var3);
               if (var4 != null) {
                  var2.setReturnValue((T)var4);
               } else {
                  MapIdComponent var5 = OffhandStackOverride.B();
                  if (var5 != null) {
                     var2.setReturnValue((T)var5);
                  } else {
                     boolean var6 = RigInventoryTracker.A();
                     if (var6) {
                        try {
                           MapIdComponent var7 = BlackjackRig.R().M(var3);
                           if (var7 != null) {
                              var2.setReturnValue((T)(var5 == null ? var7 : var5));
                           }
                        } finally {
                           RigInventoryTracker.C();
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
