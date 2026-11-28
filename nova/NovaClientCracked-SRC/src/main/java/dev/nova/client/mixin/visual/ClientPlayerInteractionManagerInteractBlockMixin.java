package dev.nova.client.mixin.visual;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.spawner.FakeSpawnerInventory;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Environment(EnvType.CLIENT)
@Mixin(ClientPlayerInteractionManager.class)
public abstract class ClientPlayerInteractionManagerInteractBlockMixin {
   private static long C;
   private static final TextColor G = TextColor.fromRgb(16711680);
   private static final Style B = Style.EMPTY.withColor(G).withItalic(Boolean.FALSE).withBold(Boolean.FALSE);
   @Unique
   private boolean F;
   @Unique
   private BlockPos A;
   @Unique
   private int E;
   @Unique
   private Hand D = Hand.MAIN_HAND;

   @Inject(method = "interactBlock", at = @At("HEAD"), cancellable = true)
   private void onInteractBlock(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      this.A();
      MinecraftClient var5 = MinecraftClient.getInstance();
      if (var5.world != null && var3 != null && NovaSettings.D()) {
         ItemStack var6 = var1.getStackInHand(var2);
         BlockState var7 = var5.world.getBlockState(var3.getBlockPos());
         if (NovaSettings.G(var7)) {
            BlockPos var14 = var3.getBlockPos().toImmutable();
            if (var1.isSneaking() && NovaSettings.G(var6)) {
               long var15 = System.currentTimeMillis();
               if (var15 - C < 175L) {
                  var4.setReturnValue(ActionResult.SUCCESS);
               } else {
                  C = var15;
                  int var11 = NovaSettings.A(var1, var2, var14, var6);
                  if (var11 <= 0) {
                     var4.setReturnValue(ActionResult.SUCCESS);
                  } else {
                     int var12 = NovaSettings.A(var14, var11);
                     String var13 = "You just added a spawner! There are now " + var12 + " spawners\nin the stack.";
                     var1.sendMessage(Text.literal(var13).fillStyle(B), false);
                     var4.setReturnValue(ActionResult.SUCCESS);
                  }
               }
            } else {
               var5.execute(() -> FakeSpawnerInventory.A(var14));
               var4.setReturnValue(ActionResult.SUCCESS);
            }
         } else {
            BlockPos var8 = var3.getBlockPos().offset(var3.getSide()).toImmutable();
            if (var1.isSneaking() && NovaSettings.G(var6)) {
               int var9 = Math.max(1, var6.getCount());
               NovaSettings.B(var8, var6, var9);
               this.F = true;
               this.A = var8;
               this.E = var9;
               this.D = var2;
            } else {
               NovaSettings.A(var8, var6);
            }
         }
      }
   }

   @Inject(method = "interactBlock", at = @At("RETURN"))
   private void onInteractBlock2(ClientPlayerEntity var1, Hand var2, BlockHitResult var3, CallbackInfoReturnable<ActionResult> var4) {
      if (this.F && var2 == this.D && this.A != null) {
         ActionResult var5 = (ActionResult)var4.getReturnValue();
         if (var5 != null && var5.isAccepted()) {
            ItemStack var6 = var1.getStackInHand(var2);
            NovaSettings.A(var1, var2, this.A, var6, Math.max(1, this.E));
         }

         this.A();
      }
   }

   @Inject(method = "breakBlock", at = @At("HEAD"), cancellable = true)
   private void onBreakBlock(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      MinecraftClient var3 = MinecraftClient.getInstance();
      if (var3.world != null && var1 != null && NovaSettings.D()) {
         BlockPos var4 = var1.toImmutable();
         BlockState var5 = var3.world.getBlockState(var1);
         if (NovaSettings.G(var5)) {
            NovaSettings.F(var4);
         }
      }
   }

   @Inject(method = "breakBlock", at = @At("RETURN"))
   private void onBreakBlock2(BlockPos var1, CallbackInfoReturnable<Boolean> var2) {
      if (!Boolean.TRUE.equals(var2.getReturnValue())) {
         NovaSettings.C(var1);
      } else {
         MinecraftClient var3 = MinecraftClient.getInstance();
         if (var3.player != null && var3.world != null && var1 != null && NovaSettings.D()) {
            BlockPos var4 = var1.toImmutable();
            if (NovaSettings.D(var4)) {
               NovaSettings.A(var3.player, var3.world, var4);
            }
         }
      }
   }

   @Unique
   private void A() {
      this.F = false;
      this.A = null;
      this.E = 0;
      this.D = Hand.MAIN_HAND;
   }
}
