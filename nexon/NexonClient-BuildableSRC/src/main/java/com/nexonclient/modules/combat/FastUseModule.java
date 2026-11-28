package com.nexonclient.modules.combat;

import com.nexonclient.mixin.MinecraftAccessor;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import net.minecraft.client.MinecraftClient;
import net.minecraft.item.Item;
import net.minecraft.item.Items;

public class FastUseModule extends Module {
   public final ModeSetting items = this.addSetting(new ModeSetting("Items", "What to speed up", new String[]{"All", "Pearls", "XP Bottles"}, "All"));
   private static FastUseModule instance;

   public FastUseModule() {
      super("Fast Use", "COMBAT", "Removes item use cooldowns.");
      instance = this;
   }

   public static FastUseModule getInstance() {
      return instance;
   }

   @Override
   public void onTick() {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         if (this.appliesTo(mc)) {
            ((MinecraftAccessor)mc).setItemUseCooldown(0);
         }
      }
   }

   private boolean appliesTo(MinecraftClient mc) {
      if (this.items.is("All")) {
         return true;
      } else {
         Item speedItem = this.items.is("Pearls") ? Items.ENDER_PEARL : Items.EXPERIENCE_BOTTLE;
         return mc.player.getMainHandStack().isOf(speedItem) || mc.player.getOffHandStack().isOf(speedItem);
      }
   }
}
