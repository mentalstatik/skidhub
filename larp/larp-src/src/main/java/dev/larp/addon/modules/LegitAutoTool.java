package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.BoolSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Items;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult.Type;
import net.minecraft.util.math.BlockPos;

public class LegitAutoTool extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<Boolean> useDrillForInstabreak;
   private final Setting<Boolean> delaySetting;
   private BlockPos target;
   private int pending;
   private int delay;
   private int origin;
   private int ourSlot;
   private int returnDelay;

   public LegitAutoTool() {
      super(LarpAddon.MISC, "legit-auto-tool", "auto tool but using legit packets so its undetected");
      SettingGroup var15 = this.settings.getDefaultGroup();
      this.sgGeneral = var15;
      Setting var18 = this.sgGeneral
         .add(new Builder().name("use-drill-for-instabreak").description("uses a drill to mine stuff such as kelp or seagrass").defaultValue(true).build());
      this.useDrillForInstabreak = var18;
      Setting var21 = this.sgGeneral
         .add(
            new Builder()
               .name("delay")
               .description("wait 2 ticks before swapping and before handing the hand back; off swaps at once")
               .defaultValue(true)
               .build()
         );
      this.delaySetting = var21;
      this.pending = -1;
      this.origin = -1;
      this.ourSlot = -1;
   }

   private void reset() {
      this.target = null;
      this.pending = -1;
      this.delay = 0;
      this.origin = -1;
      this.ourSlot = -1;
      this.returnDelay = 0;
   }

   private void select(int var1) {
      if (this.origin == -1) {
         int var16 = this.mc.player.getInventory().getSelectedSlot();
         this.origin = var16;
      }

      this.mc.player.getInventory().setSelectedSlot(var1);
      this.ourSlot = var1;
      int var20 = this.switchDelay();
      this.returnDelay = var20;
   }

   private BlockPos aimedBlock() {
      if (this.mc.crosshairTarget instanceof BlockHitResult var11) {
         return this.mc.crosshairTarget.getType() != Type.BLOCK ? null : var11.getBlockPos();
      } else {
         return null;
      }
   }

   private void giveBack() {
      if (this.origin != -1) {
         if (this.returnDelay > 0) {
            int var14 = this.returnDelay - 1;
            this.returnDelay = var14;
         } else {
            int var10 = this.origin;
            this.select(var10);
            this.origin = -1;
         }
      }
   }

   private int drillSlot(BlockState var1, BlockPos var2) {
      for (int var7 = 0; var7 < 9; var7++) {
         if (this.mc.player.getInventory().getStack(var7).isOf(Items.NETHERITE_PICKAXE) && this.breakingDelta(var7, var1, var2) >= 1.0F) {
            return var7;
         }
      }

      return -1;
   }

   @EventHandler
   private void onTick(Pre var1) {
      if (this.mc.player != null && this.mc.world != null) {
         int var19 = this.mc.player.getInventory().getSelectedSlot();
         if (this.origin != -1 && var19 != this.ourSlot) {
            this.origin = -1;
         }

         BlockPos var75;
         if (this.mc.currentScreen == null && this.mc.options.attackKey.isPressed()) {
            var75 = this.aimedBlock();
         } else {
            var75 = null;
         }

         BlockState var74;
         if (var75 == null) {
            var74 = null;
         } else {
            var74 = this.mc.world.getBlockState(var75);
         }

         if (var75 != null && !var74.isAir()) {
            if (!var75.equals(this.target)) {
               BlockPos var83 = var75.toImmutable();
               this.target = var83;
               this.pending = -1;
               this.delay = 0;
            }

            LegitAutoTool var10000;
            label51: {
               if (this.useDrillForInstabreak.get()) {
                  int var50 = this.drillSlot(var74, var75);
                  if (var50 != -1) {
                     if (var50 != var19) {
                        this.select(var50);
                     }

                     var10000 = this;
                     break label51;
                  }
               }

               int var56 = this.bestSlot(var74, var75, var19);
               if (var56 == var19) {
                  var10000 = this;
               } else {
                  if (this.pending != var56) {
                     this.pending = var56;
                     int var96 = this.switchDelay();
                     this.delay = var96;
                  }

                  if (this.delay > 0) {
                     int var100 = this.delay - 1;
                     this.delay = var100;
                     return;
                  }

                  this.select(var56);
                  var10000 = this;
               }
            }

            var10000.pending = -1;
         } else {
            this.target = null;
            this.pending = -1;
            this.delay = 0;
            this.giveBack();
         }
      } else {
         this.reset();
      }
   }

   @Override
   public void onActivate() {
      this.reset();
   }

   private int bestSlot(BlockState var1, BlockPos var2, int var3) {
      int var8 = var3;
      float var9 = this.breakingDelta(var3, var1, var2);

      for (int var10 = 0; var10 < 9; var10++) {
         if (var10 != var3 && !this.mc.player.getInventory().getStack(var10).isEmpty()) {
            float var11 = this.breakingDelta(var10, var1, var2);
            if (var11 > var9) {
               var9 = var11;
               var8 = var10;
            }
         }
      }

      return var8;
   }

   private int switchDelay() {
      return this.delaySetting.get() ? 2 : 0;
   }

   @Override
   public void onDeactivate() {
      if (this.origin != -1 && this.mc.player != null) {
         int var10 = this.origin;
         this.select(var10);
      }

      this.reset();
   }

   private float breakingDelta(int var1, BlockState var2, BlockPos var3) {
      PlayerInventory var14 = this.mc.player.getInventory();
      int var16 = var14.getSelectedSlot();

      float var10;
      try {
         var14.setSelectedSlot(var1);
         var10 = var2.calcBlockBreakingDelta(this.mc.player, this.mc.world, var3);
      } catch (Throwable var8) {
         var14.setSelectedSlot(var16);
         throw var8;
      }

      var14.setSelectedSlot(var16);
      return var10;
   }
}
