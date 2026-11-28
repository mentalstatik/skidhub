package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.ElytraMode;
import dev.larp.addon.util.SwapState;
import java.util.ArrayList;
import java.util.List;
import meteordevelopment.meteorclient.events.packets.PacketEvent.Send;
import meteordevelopment.meteorclient.events.world.TickEvent.Pre;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import meteordevelopment.meteorclient.utils.misc.Keybind;
import meteordevelopment.meteorclient.utils.player.FindItemResult;
import meteordevelopment.meteorclient.utils.player.InvUtils;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FireworksComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.network.packet.c2s.play.PlayerInteractItemC2SPacket;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.ActionResult.Success;
import net.minecraft.util.ActionResult.SwingSource;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;

public class ElytraHelper extends Module {
   private static final double FIREWORK_SPEED = 33.5;
   private final SettingGroup sgGeneral;
   private final SettingGroup sgSwitch;
   private final SettingGroup sgAuto;
   private final SettingGroup sgAutoCorrect;
   private final Setting<ElytraMode> mode;
   private final Setting<List<Item>> items;
   private final Setting<Boolean> silentSwap;
   private final Setting<Integer> swapDelay;
   private final Setting<Integer> useDelay;
   private final Setting<Integer> speed;
   private final Setting<Boolean> autoCorrect;
   private final Setting<Integer> tolerance;
   private final Setting<Keybind> correctKey;
   private boolean armed;
   private boolean lastAttack;
   private boolean lastUse;
   private boolean lastCorrect;
   private int lastSlot;
   private int ticksSinceFire;
   private Vec3d lastPos;
   private boolean ourUse;
   private SwapState phase;
   private int phaseTimer;
   private boolean ownsUse;
   private boolean correcting;
   private float correctFrom;
   private int correctTick;

   public ElytraHelper() {
      super(LarpAddon.MISC, "elytra-helper", "placeholder");
      SettingGroup var24 = this.settings.getDefaultGroup();
      this.sgGeneral = var24;
      SettingGroup var27 = this.settings.createGroup("Switch");
      this.sgSwitch = var27;
      SettingGroup var30 = this.settings.createGroup("Auto");
      this.sgAuto = var30;
      SettingGroup var33 = this.settings.createGroup("Auto Correct");
      this.sgAutoCorrect = var33;
      Setting var36 = this.sgGeneral.add(((Builder)((Builder)((Builder)new Builder().name("mode")).description("idk")).defaultValue(ElytraMode.Both)).build());
      this.mode = var36;
      Setting var39 = this.sgSwitch
         .add(
            new meteordevelopment.meteorclient.settings.ItemListSetting.Builder()
               .name("items")
               .description("yea")
               .defaultValue(new ArrayList<>())
               .visible(() -> this.mode.get() != ElytraMode.Auto)
               .build()
         );
      this.items = var39;
      Setting var42 = this.sgSwitch
         .add(
            new meteordevelopment.meteorclient.settings.BoolSetting.Builder()
               .name("silent-swap")
               .description("pretty easily detectable feature")
               .defaultValue(false)
               .visible(() -> this.mode.get() != ElytraMode.Auto)
               .build()
         );
      this.silentSwap = var42;
      Setting var45 = this.sgSwitch
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("swap-delay")
               .description("yes")
               .defaultValue(2)
               .min(0)
               .max(20)
               .sliderRange(0, 20)
               .visible(() -> this.mode.get() != ElytraMode.Auto && !this.silentSwap.get())
               .build()
         );
      this.swapDelay = var45;
      Setting var48 = this.sgSwitch
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("use-delay")
               .description("okay")
               .defaultValue(2)
               .min(0)
               .max(20)
               .sliderRange(0, 20)
               .visible(() -> this.mode.get() != ElytraMode.Auto && !this.silentSwap.get())
               .build()
         );
      this.useDelay = var48;
      Setting var51 = this.sgAuto
         .add(
            new meteordevelopment.meteorclient.settings.IntSetting.Builder()
               .name("speed")
               .description("its the speed that it goes under the firework sppeed when it re uses a new rocket so its 33.5 i think")
               .defaultValue(80)
               .min(50)
               .max(100)
               .sliderRange(50, 100)
               .visible(() -> this.mode.get() != ElytraMode.Switch)
               .build()
         );
      this.speed = var51;
      Setting var54 = this.sgAutoCorrect
         .add(new meteordevelopment.meteorclient.settings.BoolSetting.Builder().name("auto-correct").description("placeholder").defaultValue(false).build());
      this.autoCorrect = var54;
      SettingGroup var10000 = this.sgAutoCorrect;
      meteordevelopment.meteorclient.settings.IntSetting.Builder var10001 = new meteordevelopment.meteorclient.settings.IntSetting.Builder()
         .name("tolerance")
         .description("pitch")
         .defaultValue(10)
         .min(0)
         .max(25)
         .sliderRange(0, 25);
      Setting<Boolean> var243 = this.autoCorrect;
      Setting var57 = var10000.add(var10001.visible(var243::get).build());
      this.tolerance = var57;
      var10000 = this.sgAutoCorrect;
      meteordevelopment.meteorclient.settings.KeybindSetting.Builder var253 = new meteordevelopment.meteorclient.settings.KeybindSetting.Builder()
         .name("correct-key")
         .description("placeholder")
         .defaultValue(Keybind.none());
      Setting<Boolean> var251 = this.autoCorrect;
      Setting var60 = var10000.add(var253.visible(var251::get).build());
      this.correctKey = var60;
      this.lastSlot = -1;
      this.phase = SwapState.IDLE;
   }

   @EventHandler
   private void onTick(Pre var1) {
      if (this.mc.player != null && this.mc.options != null && this.mc.interactionManager != null) {
         ElytraMode var25 = this.mode.get();
         boolean var29 = this.mc.player.isGliding();
         int var34 = this.mc.player.getInventory().getSelectedSlot();
         double var63 = this.mc.player.getX();
         double var71 = this.mc.player.getY();
         double var75 = this.mc.player.getZ();
         Vec3d var35 = new Vec3d(var63, var71, var75);
         double var38;
         if (this.lastPos == null) {
            var38 = 0.0;
         } else {
            var38 = var35.distanceTo(this.lastPos) * 20.0;
         }

         this.lastPos = var35;
         int var53 = this.ticksSinceFire + 1;
         this.ticksSinceFire = var53;
         this.tickCorrect();
         if (var25 != ElytraMode.Switch) {
            this.tickAuto(var29, var34, var38);
         }

         if (var25 != ElytraMode.Auto) {
            this.tickSwitch(var29);
         }

         this.lastSlot = var34;
      }
   }

   @Override
   public void onActivate() {
      this.armed = false;
      this.lastCorrect = false;
      this.lastUse = false;
      this.lastAttack = false;
      this.lastSlot = -1;
      this.ticksSinceFire = 0;
      this.lastPos = null;
      this.phase = SwapState.IDLE;
      this.phaseTimer = 0;
      this.ownsUse = false;
      this.correcting = false;
   }

   @Override
   public void onDeactivate() {
      this.armed = false;
      this.correcting = false;
      this.phase = SwapState.IDLE;
      this.ownsUse = false;
   }

   private void tickSwitch(boolean var1) {
      boolean var14 = this.mc.options.useKey.isPressed();
      boolean var18;
      if (var14 && !this.lastUse) {
         var18 = true;
      } else {
         var18 = false;
      }

      this.lastUse = var14;
      if (!var14) {
         this.ownsUse = false;
      }

      ElytraHelper var10000;
      int var10001;
      if (this.phase != SwapState.IDLE) {
         if (this.phaseTimer <= 0) {
            if (this.phase == SwapState.SWAPPED) {
               Hand var32 = this.fireworkHand();
               if (var32 != null) {
                  this.useFirework(var32);
               }

               this.phase = SwapState.USED;
               int var91 = this.useDelay.get();
               this.phaseTimer = var91;
               return;
            }

            InvUtils.swapBack();
            this.phase = SwapState.IDLE;
            return;
         }

         int var82 = this.phaseTimer - 1;
         var10000 = this;
         var10001 = var82;
      } else {
         if (!var18 || !var1) {
            return;
         }

         if (this.mc.currentScreen != null) {
            return;
         }

         ItemStack var45 = this.mc.player.getMainHandStack();
         if (var45.isEmpty()) {
            return;
         }

         if (!this.items.get().contains(var45.getItem())) {
            return;
         }

         Item[] var54 = new Item[]{Items.FIREWORK_ROCKET};
         FindItemResult var55 = InvUtils.findInHotbar(var54);
         if (!var55.found()) {
            return;
         }

         if (!var55.isHotbar()) {
            return;
         }

         this.ownsUse = true;
         if (this.silentSwap.get()) {
            InvUtils.swap(var55.slot(), true);
            Hand var70 = this.fireworkHand();
            if (var70 != null) {
               this.useFirework(var70);
            }

            InvUtils.swapBack();
            return;
         }

         InvUtils.swap(var55.slot(), true);
         this.phase = SwapState.SWAPPED;
         int var103 = this.swapDelay.get();
         var10000 = this;
         var10001 = var103;
      }

      var10000.phaseTimer = var10001;
   }

   @EventHandler
   private void onSend(Send var1) {
      if (!this.ourUse && this.mc.player != null && var1.packet instanceof PlayerInteractItemC2SPacket var15) {
         if (this.ownsUse) {
            var1.cancel();
            return;
         }

         if (this.armed && this.mc.player.getStackInHand(var15.getHand()).isOf(Items.FIREWORK_ROCKET)) {
            var1.cancel();
            return;
         }
      }
   }

   private void tickAuto(boolean var1, int var2, double var3) {
      Hand var15 = this.fireworkHand();
      boolean var20 = this.mc.options.attackKey.isPressed();
      boolean var56;
      if (var20 && !this.lastAttack) {
         var56 = true;
      } else {
         var56 = false;
      }

      this.lastAttack = var20;
      if (var56 && var15 != null && var1 && this.mc.currentScreen == null) {
         boolean var66;
         if (!this.armed) {
            var66 = true;
         } else {
            var66 = false;
         }

         this.armed = var66;
      }

      label50:
      if (this.armed) {
         if (var15 != null) {
            if (this.lastSlot == -1) {
               break label50;
            }

            int var61 = this.lastSlot;
            if (var2 == var61) {
               break label50;
            }
         }

         this.armed = false;
      }

      if (this.armed && var15 != null && var1 && this.mc.currentScreen == null) {
         double var73 = this.speed.get().intValue() / 100.0;
         double var13 = 33.5 * var73;
         if (this.ticksSinceFire >= this.boostDuration(var15) && var3 < var13) {
            this.useFirework(var15);
            return;
         }
      }
   }

   private void tickCorrect() {
      if (!this.autoCorrect.get()) {
         this.correcting = false;
      } else {
         boolean var17 = this.correctKey.get().isPressed();
         boolean var52;
         if (var17 && !this.lastCorrect) {
            var52 = true;
         } else {
            var52 = false;
         }

         this.lastCorrect = var17;
         if (var52 && !this.correcting && Math.abs(this.mc.player.getPitch()) <= this.tolerance.get().intValue()) {
            this.correcting = true;
            float var63 = this.mc.player.getPitch();
            this.correctFrom = var63;
            this.correctTick = 0;
         }

         if (!this.correcting) {
            return;
         }

         int var66 = this.correctTick + 1;
         this.correctTick = var66;
         float var70 = this.correctTick / 15.0F;
         float var7 = Math.min(1.0F, var70);
         float var10000 = var7 * var7;
         float var82 = 2.0F * var7;
         var10000 *= 3.0F - var82;
         ClientPlayerEntity var44 = this.mc.player;
         float var75 = MathHelper.lerp(var10000, this.correctFrom, 0.0F);
         var44.setPitch(var75);
         if (var7 >= 1.0F) {
            this.mc.player.setPitch(0.0F);
            this.correcting = false;
            return;
         }
      }
   }

   private int boostDuration(Hand var1) {
      FireworksComponent var12 = this.mc.player.getStackInHand(var1).get(DataComponentTypes.FIREWORKS);
      int var19;
      if (var12 != null) {
         var19 = var12.flightDuration();
      } else {
         var19 = 1;
      }

      int var17 = var19 + 1;
      return 10 * var17;
   }

   private Hand fireworkHand() {
      if (this.mc.player == null) {
         return null;
      } else if (this.mc.player.getMainHandStack().isOf(Items.FIREWORK_ROCKET)) {
         return Hand.MAIN_HAND;
      } else {
         return this.mc.player.getOffHandStack().isOf(Items.FIREWORK_ROCKET) ? Hand.OFF_HAND : null;
      }
   }

   private void useFirework(Hand var1) {
      this.ourUse = true;

      try {
         ActionResult var11 = this.mc.interactionManager.interactItem(this.mc.player, var1);
         if (var11 instanceof Success && ((Success)var11).swingSource() == SwingSource.CLIENT) {
            this.mc.player.swingHand(var1);
         }
      } catch (Throwable var3) {
         this.ourUse = false;
         throw var3;
      }

      this.ourUse = false;
      this.ticksSinceFire = 0;
   }
}
