package dev.sober.modules;

import dev.sober.module.Category;
import dev.sober.module.Module;
import dev.sober.setting.BoolSetting;
import dev.sober.setting.IntSetting;
import dev.sober.setting.Setting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;

public class TargetHud extends Module {
   private static volatile TargetHud instance;
   public final Setting<Boolean> mobs = this.add(new BoolSetting("Mobs", "Also shows the card for mobs you fight, not only players.", false));
   public final Setting<Integer> size = this.add(new IntSetting("Size", "Size of the card in percent.", 100, 60, 160));
   public final Setting<Integer> linger = this.add(new IntSetting("Linger", "Seconds the card stays after the last hit.", 6, 2, 15));
   private LivingEntity target;
   private boolean fighting;
   private long lastFight;
   private int hits;
   private int taken;
   private int combo;
   private long comboAt;
   private float health = -1.0F;
   private float damage;
   private long damageAt;
   private boolean eliminated;
   private long eliminatedAt;

   public TargetHud() {
      super("Target HUD", "A card pinned right beside whoever you fight, with health, weapon, distance, combo and hits.", Category.VISUALS);
      instance = this;
   }

   public static TargetHud active() {
      TargetHud module = instance;
      return module != null && module.isActive() ? module : null;
   }

   @Override
   public void onDisable() {
      this.target = null;
      this.fighting = false;
   }

   @Override
   public void onGameLeft() {
      this.target = null;
      this.fighting = false;
   }

   private boolean accepts(Entity entity) {
      return entity instanceof PlayerEntity || entity instanceof LivingEntity && this.mobs.get();
   }

   private void focus(LivingEntity living) {
      if (this.target != living) {
         this.target = living;
         this.hits = this.taken = this.combo = 0;
         this.health = living.getHealth();
         this.damage = 0.0F;
         this.damageAt = 0L;
         this.eliminated = false;
      }

      this.fighting = true;
      this.lastFight = System.currentTimeMillis();
   }

   public static void onDamage(int victim, int attacker) {
      TargetHud module = active();
      MinecraftClient mc = MinecraftClient.getInstance();
      if (module != null && mc.player != null && mc.world != null && attacker >= 0) {
         int me = mc.player.getId();
         if (attacker == me && victim != me) {
            if (mc.world.getEntityById(victim) instanceof LivingEntity living && module.accepts(living)) {
               module.focus(living);
               module.hits++;
               module.combo++;
               module.comboAt = System.currentTimeMillis();
            }
         } else if (victim == me && mc.world.getEntityById(attacker) instanceof LivingEntity living && module.accepts(living)) {
            boolean free = module.target == null || !module.fighting || module.eliminated;
            if (free || module.target == living) {
               module.focus(living);
               module.taken++;
               module.combo = 0;
            }
         }
      }
   }

   @Override
   public void onTick() {
      if (this.target != null) {
         long now = System.currentTimeMillis();
         if (this.target.isRemoved() && !this.eliminated) {
            this.fighting = false;
         } else {
            float hp = this.target.getHealth();
            if (this.health >= 0.0F && hp < this.health - 0.05F) {
               this.damage = this.health - hp;
               this.damageAt = now;
            }

            this.health = hp;
            if (!this.eliminated && (this.target.isDead() || hp <= 0.0F)) {
               this.eliminated = true;
               this.eliminatedAt = now;
            }

            if (this.eliminated && now - this.eliminatedAt > 3400L) {
               this.fighting = false;
            }

            if (!this.eliminated && now - this.lastFight > this.linger.get().intValue() * 1000L) {
               this.fighting = false;
            }
         }
      }
   }

   public LivingEntity target() {
      return this.target;
   }

   public boolean fighting() {
      return this.fighting && this.target != null;
   }

   public void release() {
      if (!this.fighting) {
         this.target = null;
      }
   }

   public int hits() {
      return this.hits;
   }

   public int taken() {
      return this.taken;
   }

   public int combo() {
      return this.combo;
   }

   public long comboAt() {
      return this.comboAt;
   }

   public float damage() {
      return this.damage;
   }

   public long damageAt() {
      return this.damageAt;
   }

   public boolean eliminated() {
      return this.eliminated;
   }

   public long eliminatedAt() {
      return this.eliminatedAt;
   }

   @Override
   public boolean showInHud() {
      return false;
   }
}
