package com.nexonclient.modules.misc;

import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.block.BlockState;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.hit.HitResult.Type;

public class AutoToolModule extends Module {
   public final BooleanSetting switchBack = this.addSetting(new BooleanSetting("Switch back", true));
   public final BooleanSetting saveTools = this.addSetting(new BooleanSetting("Don't break tools", true));
   public final SliderSetting minDurability = this.addSetting(new SliderSetting("Keep durability", 1.0F, 50.0F, 5.0F, 1.0F));
   private int previous = -1;
   private int idle;

   public AutoToolModule() {
      super("Auto Tool", "MISC", "Switches to the best tool in your hotbar while you mine.");
      this.minDurability.visibleWhen(this.saveTools::get);
      ClientTickEvents.END_CLIENT_TICK.register(this::tick);
   }

   private void tick(MinecraftClient mc) {
      if (this.isEnabled() && mc.player != null && mc.world != null && mc.interactionManager != null && mc.currentScreen == null) {
         PlayerInventory inv = mc.player.getInventory();
         HitResult hit = mc.crosshairTarget;
         if (mc.interactionManager.isBreakingBlock() && hit instanceof BlockHitResult bh && hit.getType() == Type.BLOCK) {
            BlockState state = mc.world.getBlockState(bh.getBlockPos());
            int current = inv.getSelectedSlot();
            int best = current;
            float bestSpeed = inv.getStack(current).getMiningSpeedMultiplier(state);

            for (int i = 0; i < 9; i++) {
               ItemStack s = inv.getStack(i);
               if (!this.saveTools.get() || !s.isDamageable() || s.getMaxDamage() - s.getDamage() > this.minDurability.getInt()) {
                  float speed = s.getMiningSpeedMultiplier(state);
                  if (speed > bestSpeed + 0.01F) {
                     bestSpeed = speed;
                     best = i;
                  }
               }
            }

            if (best != current) {
               if (this.previous == -1) {
                  this.previous = current;
               }

               inv.setSelectedSlot(best);
            }

            this.idle = 0;
         } else if (this.previous != -1 && ++this.idle > 10) {
            if (this.switchBack.get()) {
               inv.setSelectedSlot(this.previous);
            }

            this.previous = -1;
         }
      } else {
         this.previous = -1;
      }
   }
}
