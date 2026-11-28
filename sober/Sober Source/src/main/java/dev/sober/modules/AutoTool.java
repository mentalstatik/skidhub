package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.block.BlockState;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;

public class AutoTool extends Module {
   private final Setting<Boolean> switchBack = this.add(new BoolSetting("Switch Back", "Goes back to your old slot when you stop mining.", true));
   private final Setting<Boolean> antiBreak = this.add(new BoolSetting("Anti Break", "Never uses tools that are about to break.", true));
   private final Setting<Integer> minDurability = this.add(new IntSetting("Min Durability", "Durability a tool needs to still be used.", 10, 1, 100))
      .visible(this.antiBreak::get);
   private final Setting<Boolean> preferSilk = this.add(new BoolSetting("Prefer Silk Touch", "Takes silk touch tools when they mine just as fast.", false));
   private int previousSlot = -1;

   public AutoTool() {
      super("Auto Tool", "Switches to the best tool in your hotbar while mining.", Category.DONUT);
   }

   @Override
   public void onDisable() {
      this.restore();
   }

   @Override
   public void onGameLeft() {
      this.previousSlot = -1;
   }

   @Override
   public void onTick() {
      if (mc.player != null && mc.world != null && mc.interactionManager != null) {
         boolean mining = mc.options.attackKey.isPressed()
            && mc.currentScreen == null
            && mc.crosshairTarget != null
            && mc.crosshairTarget.getType() == Type.BLOCK;
         if (mining && !mc.player.isCreative()) {
            BlockState state = mc.world.getBlockState(((BlockHitResult)mc.crosshairTarget).getBlockPos());
            if (!state.isAir()) {
               int current = mc.player.getInventory().getSelectedSlot();
               int best = current;
               double bestScore = this.score(mc.player.getInventory().getStack(current), state);

               for (int i = 0; i < 9; i++) {
                  double score = this.score(mc.player.getInventory().getStack(i), state);
                  if (score > bestScore + 0.001) {
                     bestScore = score;
                     best = i;
                  }
               }

               if (best != current) {
                  if (this.previousSlot == -1) {
                     this.previousSlot = current;
                  }

                  mc.player.getInventory().setSelectedSlot(best);
               }
            }
         } else {
            this.restore();
         }
      }
   }

   private double score(ItemStack stack, BlockState state) {
      if (this.antiBreak.get() && stack.isDamageable() && stack.getMaxDamage() - stack.getDamage() <= this.minDurability.get()) {
         return -1.0;
      }

      double score = stack.getMiningSpeedMultiplier(state);
      if (score <= 1.0) {
         return stack.isDamageable() ? 0.5 : 1.0;
      }

      if (stack.isSuitableFor(state)) {
         score += 1000.0;
      }

      Registry<Enchantment> registry = mc.world.getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT);
      int efficiency = EnchantmentHelper.getLevel(registry.getOrThrow(Enchantments.EFFICIENCY), stack);
      if (efficiency > 0) {
         score += efficiency * efficiency + 1;
      }

      if (this.preferSilk.get() && EnchantmentHelper.getLevel(registry.getOrThrow(Enchantments.SILK_TOUCH), stack) > 0) {
         score += 0.5;
      }

      return score;
   }

   private void restore() {
      if (this.previousSlot != -1 && this.switchBack.get() && mc.player != null) {
         mc.player.getInventory().setSelectedSlot(this.previousSlot);
      }

      this.previousSlot = -1;
   }
}
