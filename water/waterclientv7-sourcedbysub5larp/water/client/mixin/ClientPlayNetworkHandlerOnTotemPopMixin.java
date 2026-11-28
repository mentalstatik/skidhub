package water.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.s2c.play.EntityStatusS2CPacket;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import water.client.internal.EventBus;
import water.client.internal.LivingEntityRenderEvent;

@org.spongepowered.asm.mixin.Mixin(ClientPlayNetworkHandler.class)
public abstract class ClientPlayNetworkHandlerOnTotemPopMixin {
  @Inject(method = "onEntityStatus", at = @At("HEAD"), require = 0)
  private void waterclient_onTotemPop(
      EntityStatusS2CPacket entityStatusS2CPacket, CallbackInfo callbackInfo) {
    if (entityStatusS2CPacket.getStatus() == 35) {
      MinecraftClient instance = MinecraftClient.getInstance();
      if (instance.world != null) {
        if (entityStatusS2CPacket.getEntity(instance.world) instanceof LivingEntity livingEntity) {
          ItemStack itemStack = this.waterclient_findTotem(livingEntity);
          boolean flag = !itemStack.isEmpty() && itemStack.hasEnchantments();
          EventBus.getINSTANCE().isEnabled(new LivingEntityRenderEvent(livingEntity, flag));
        }
      }
    }
  }

  @Unique
  private ItemStack waterclient_findTotem(LivingEntity livingEntity) {
    for (Hand hand : Hand.values()) {
      ItemStack stackInHand = livingEntity.getStackInHand(hand);
      if (stackInHand.contains(DataComponentTypes.DEATH_PROTECTION)
          || stackInHand.isOf(Items.TOTEM_OF_UNDYING)) {
        return stackInHand;
      }
    }
    return ItemStack.EMPTY;
  }
}
