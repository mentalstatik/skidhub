package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.session.DisabledPaymentConcealment;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Environment(EnvType.CLIENT)
@Mixin(ClientWorld.class)
public abstract class ClientWorldHandleBlockUpdateMixin {
   @ModifyVariable(method = "handleBlockUpdate", at = @At("HEAD"), argsOnly = true)
   private BlockState onHandleBlockUpdate(BlockState var1, BlockPos var2, BlockState var3, int var4) {
      return NovaSettings.B(var1);
   }

   @Inject(method = "handleBlockUpdate", at = @At("TAIL"))
   private void onHandleBlockUpdate(BlockPos var1, BlockState var2, int var3, CallbackInfo var4) {
      NovaSettings.A((World)(Object)this, var1, var2);
      NovaSettings.A(var1, var2);
   }

   @ModifyVariable(method = "playSound", at = @At("HEAD"), argsOnly = true)
   private RegistryEntry<SoundEvent> onPlaySound(
      RegistryEntry<SoundEvent> var1,
      Entity var2,
      double var3,
      double var5,
      double var7,
      RegistryEntry<SoundEvent> var9,
      SoundCategory var10,
      float var11,
      float var12,
      long var13
   ) {
      if (var1 == null) {
         return null;
      }

      SoundEvent var15 = (SoundEvent)var1.value();
      SoundEvent var16 = NovaSettings.A((World)(Object)this, var3, var5, var7, var10, var15);
      if (var16 != null && var16 != var15) {
         return RegistryEntry.of(var16);
      }

      SoundEvent var17 = NovaSettings.A((World)(Object)this, BlockPos.ofFloored(var3, var5, var7), var10, var15);
      return var17 != null && var17 != var1.value() ? RegistryEntry.of(var17) : var1;
   }

   @Inject(method = "playSoundFromEntity", at = @At("HEAD"), cancellable = true)
   private void onPlaySoundFromEntity(
      Entity var1, Entity var2, RegistryEntry<SoundEvent> var3, SoundCategory var4, float var5, float var6, long var7, CallbackInfo var9
   ) {
      if (DisabledPaymentConcealment.E()) {
         var9.cancel();
      } else if (var2 instanceof ItemEntity && NovaSettings.A((ItemEntity)var2)) {
         var9.cancel();
      } else {
         if (var1 instanceof ItemEntity && NovaSettings.A((ItemEntity)var1)) {
            var9.cancel();
         }
      }
   }

   @Inject(method = "playSound", at = @At("HEAD"), cancellable = true)
   private void onPlaySound(
      Entity var1,
      double var2,
      double var4,
      double var6,
      RegistryEntry<SoundEvent> var8,
      SoundCategory var9,
      float var10,
      float var11,
      long var12,
      CallbackInfo var14
   ) {
      if (DisabledPaymentConcealment.E()) {
         var14.cancel();
      } else {
         if (NovaSettings.A((World)(Object)this, var1, var2, var4, var6)) {
            var14.cancel();
         }
      }
   }
}
