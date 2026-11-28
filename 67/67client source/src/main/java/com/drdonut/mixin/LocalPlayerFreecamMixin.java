package com.drdonut.mixin;

import com.drdonut.modules.Freecam;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerEntity.class)
public abstract class LocalPlayerFreecamMixin {

    @Inject(method = "method_6007", at = @At("HEAD"))
    private void sixsevenclient$freecamReapplyBeforeAiStep(CallbackInfo ci) {
        this.sixsevenclient$reapply();
    }

    @Inject(method = "method_3136", at = @At("HEAD"))
    private void sixsevenclient$freecamReapplyBeforeSendPosition(CallbackInfo ci) {
        this.sixsevenclient$reapply();
    }

    private void sixsevenclient$reapply() {
        ClientPlayerEntity self = (ClientPlayerEntity) (Object) this;
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == self) {
            Freecam f = Freecam.get();
            if (f != null && f.isActive()) {
                Freecam.reapplyBodyInput(mc);
            }
        }
    }
}
