package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.mixin.LivingEntityAccess;
import dev.larp.addon.util.TridentCharge;
import java.util.Random;
import meteordevelopment.meteorclient.events.entity.player.DoItemUseEvent;
import meteordevelopment.meteorclient.events.game.GameJoinedEvent;
import meteordevelopment.meteorclient.events.game.GameLeftEvent;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.input.Input;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;

public class AutoTrident extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> alwaysUseInRain;
   private final Setting<Boolean> tickPerfect;
   private final Setting<Boolean> fastCharge;
   private final Random rng;
   private final TridentCharge timing;
   private Hand releasedHand;
   private boolean released;

   public AutoTrident() {
      super(LarpAddon.MISC, "auto-trident", "uses riptide if you just hold right click");
      SettingGroup var15 = this.settings.getDefaultGroup();
      this.sgGeneral = var15;
      Setting var18 = this.sgGeneral
         .add(
            new Builder()
               .name("always-use-in-rain")
               .description("at the time of making this its undetected but if you get mitigated while using it then dont")
               .defaultValue(false)
               .build()
         );
      this.alwaysUseInRain = var18;
      Setting var21 = this.sgGeneral
         .add(new Builder().name("tick-perfect").description("doesnt apply delay so it might get flagged but is faster").defaultValue(false).build());
      this.tickPerfect = var21;
      SettingGroup var10000 = this.sgGeneral;
      Builder var10001 = new Builder().name("fast-charge").description("allows you to release the trident about x5 faster").defaultValue(false);
      Setting<Boolean> var76 = this.tickPerfect;
      Setting var24 = var10000.add(var10001.visible(var76::get).build());
      this.fastCharge = var24;
      Random var25 = new Random();
      this.rng = var25;
      TridentCharge var26 = new TridentCharge();
      this.timing = var26;
   }

   public boolean rainAnywhere() {
      return this.isActive() && this.alwaysUseInRain.get();
   }

   @EventHandler
   private void onTick(Pre var1) {
      AutoTrident var10000;
      if (this.mc.player != null && this.mc.world != null && this.mc.options != null) {
         boolean var79;
         if (this.mc.player.isUsingItem() && this.mc.player.getActiveItem().isOf(Items.TRIDENT)) {
            var79 = true;
         } else {
            var79 = false;
         }

         if (!this.released) {
            if (!var79) {
               this.timing.reset();
               return;
            }

            ItemStack var45 = this.mc.player.getActiveItem();
            boolean var81;
            if (this.tickPerfect.get() && this.fastCharge.get() && EnchantmentHelper.getTridentSpinAttackStrength(var45, this.mc.player) > 0.0F) {
               var81 = true;
            } else {
               var81 = false;
            }

            int var62 = this.mc.player.getItemUseTime();
            TridentCharge var102 = this.timing;
            boolean var101 = this.tickPerfect.get();
            if (!var102.shouldRelease(var62, var101, var81, this.rng)) {
               return;
            }

            this.timing.onReleased(var62);
            if (var81) {
               ((LivingEntityAccess)this.mc.player)
                  .larp$setItemUseTimeLeft(TridentCharge.chargedRemaining(var45.getMaxUseTime(this.mc.player), this.mc.player.getItemUseTimeLeft()));
            }

            Hand var95 = this.mc.player.getActiveHand();
            this.releasedHand = var95;
            this.mc.options.useKey.setPressed(false);
            this.released = true;
            return;
         }

         if (var79 || this.timing.waitBeforeRearm()) {
            this.mc.options.useKey.setPressed(false);
            return;
         }

         var10000 = this;
      } else {
         var10000 = this;
      }

      var10000.clearState();
   }

   @EventHandler
   private void onGameLeft(GameLeftEvent var1) {
      this.clearState();
   }

   @Override
   public void onActivate() {
      this.clearState();
   }

   @EventHandler
   private void onGameJoined(GameJoinedEvent var1) {
      this.clearState();
   }

   @Override
   public void onDeactivate() {
      this.clearState();
   }

   private void clearState() {
      this.restoreUseKey();
      this.released = false;
      this.releasedHand = null;
      this.timing.reset();
   }

   @EventHandler
   private void onUse(DoItemUseEvent var1) {
      if (this.released && this.releasedHand != null && this.mc.player != null && this.mc.player.getStackInHand(this.releasedHand).isOf(Items.TRIDENT)) {
         var1.cancel();
      }
   }

   private void restoreUseKey() {
      if (this.released && this.mc.options != null) {
         this.mc.options.useKey.setPressed(Input.isPressed(this.mc.options.useKey));
      }
   }
}
