package dev.sober.modules;

import dev.sober.config.FriendStore;
import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.EnumSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import java.util.Random;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;

public class TriggerBot extends Module {
   private final Setting<TriggerBot.Targets> targets = this.add(
      new EnumSetting<>("Targets", "What gets hit when it is under your crosshair.", TriggerBot.Targets.Players)
   );
   private final Setting<Integer> charge = this.add(
      new IntSetting("Charge", "Hits once your attack is charged this many percent. 100 gives full damage.", 100, 10, 100)
   );
   private final Setting<Integer> delay = this.add(
      new IntSetting("Random Delay", "Waits up to this many milliseconds more before a hit, so the timing is never the same.", 60, 0, 300)
   );
   private final Setting<Boolean> friends = this.add(new BoolSetting("Ignore Friends", "Never hits players on your friend list.", true));
   private final Setting<Boolean> weaponOnly = this.add(new BoolSetting("Weapons Only", "Only hits while you hold a sword, axe, mace or trident.", true));
   private final Random random = new Random();
   private long hitAt = -1L;

   public TriggerBot() {
      super("Trigger Bot", "Hits the player or mob under your crosshair as soon as your attack is charged.", Category.COMBAT);
   }

   @Override
   public void onDisable() {
      this.hitAt = -1L;
   }

   @Override
   public void onTick() {
      ClientPlayerEntity player = mc.player;
      LivingEntity target = this.target();
      if (target != null
         && player != null
         && mc.interactionManager != null
         && mc.currentScreen == null
         && !player.isUsingItem()
         && (!this.weaponOnly.get() || CombatItems.isWeapon(player.getMainHandStack()))
         && !(player.getAttackCooldownProgress(0.5F) * 100.0F < this.charge.get().intValue())) {
         long now = System.currentTimeMillis();
         if (this.hitAt < 0L) {
            this.hitAt = now + (this.delay.get() > 0 ? this.random.nextInt(this.delay.get() + 1) : 0);
         }

         if (now >= this.hitAt) {
            this.hitAt = -1L;
            mc.interactionManager.attackEntity(player, target);
            player.swingHand(Hand.MAIN_HAND);
         }
      } else {
         this.hitAt = -1L;
      }
   }

   private LivingEntity target() {
      if (!(mc.crosshairTarget instanceof EntityHitResult hit && hit.getEntity() instanceof LivingEntity living)) {
         return null;
      } else if (!living.isAlive() || living instanceof ArmorStandEntity) {
         return null;
      } else if (!(living instanceof PlayerEntity other)) {
         return this.targets.get() == TriggerBot.Targets.Players ? null : living;
      } else if (this.targets.get() == TriggerBot.Targets.Mobs) {
         return null;
      } else {
         return this.friends.get() && FriendStore.getInstance().isFriend(other.getGameProfile().name()) ? null : living;
      }
   }

   public enum Targets {
      Players,
      Mobs,
      All;
   }
}
