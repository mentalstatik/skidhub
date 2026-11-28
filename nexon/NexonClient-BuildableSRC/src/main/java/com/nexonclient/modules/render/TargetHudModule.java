package com.nexonclient.modules.render;

import com.nexonclient.gui.Gfx;
import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.gui.screen.ChatScreen;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public class TargetHudModule extends Module implements HudWidget {
   public final BooleanSetting armor;
   public final BooleanSetting status;
   public final SliderSetting keep;
   public final SliderSetting opacity;
   private final SliderSetting xPercent;
   private final SliderSetting yPercent;
   private final SliderSetting size;
   private static TargetHudModule instance;
   private static boolean registered;
   private static LivingEntity lastAttacked;
   private static long lastAttackMs;
   private LivingEntity shown;
   private float healthAnim = -1.0F;
   private float damageAnim = -1.0F;
   private float appear;
   private final float[] bounds = new float[4];

   public TargetHudModule() {
      super("Target HUD", "RENDER", "Shows the health, armor and distance of whoever you are fighting.");
      this.armor = this.addSetting(new BooleanSetting("Show armor", true));
      this.status = this.addSetting(new BooleanSetting("Winning / losing", true));
      this.keep = this.addSetting(new SliderSetting("Keep showing", 1.0F, 15.0F, 5.0F, 0.5F, "s"));
      this.opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.7F, 0.05F));
      this.xPercent = this.addSetting(new SliderSetting("Target X", 0.0F, 100.0F, 58.0F, 0.5F));
      this.yPercent = this.addSetting(new SliderSetting("Target Y", 0.0F, 100.0F, 62.0F, 0.5F));
      this.size = this.addSetting(new SliderSetting("Target size", 0.5F, 2.5F, 1.0F, 0.05F));
      this.xPercent.visibleWhen(() -> false);
      this.yPercent.visibleWhen(() -> false);
      this.size.visibleWhen(() -> false);
      instance = this;
   }

   public static void init() {
      if (instance != null && !registered) {
         registered = true;
         HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "target_hud"), instance::render);
      }
   }

   public static void onAttack(Entity target) {
      if (target instanceof LivingEntity living) {
         lastAttacked = living;
         lastAttackMs = System.currentTimeMillis();
      }
   }

   private LivingEntity pickTarget(MinecraftClient mc) {
      long keepMs = (long)(this.keep.getFloat() * 1000.0F);
      if (lastAttacked != null
         && lastAttacked.isAlive()
         && !lastAttacked.isRemoved()
         && System.currentTimeMillis() - lastAttackMs < keepMs
         && mc.player.squaredDistanceTo(lastAttacked) < 576.0) {
         return lastAttacked;
      } else if (mc.targetedEntity instanceof LivingEntity l && l.isAlive()) {
         return l;
      } else {
         return mc.currentScreen instanceof ChatScreen ? mc.player : null;
      }
   }

   private void render(DrawContext ctx, RenderTickCounter tickCounter) {
      if (this.isEnabled()) {
         MinecraftClient mc = MinecraftClient.getInstance();
         if (mc.player != null && !mc.options.hudHidden) {
            HudStyle.frame();
            float dt = HudStyle.dt();
            LivingEntity target = this.pickTarget(mc);
            if (target != null && target != this.shown) {
               this.shown = target;
               this.healthAnim = this.damageAnim = target.getHealth();
            }

            this.appear = Ui.approach(this.appear, target != null ? 1.0F : 0.0F, dt, 10.0F);
            if (!(this.appear < 0.01F) && this.shown != null) {
               LivingEntity t = this.shown;
               float s = this.size.getFloat();
               boolean showArmor = this.armor.get();
               float pad = 6.0F * s;
               float w = 150.0F * s;
               float h = (showArmor ? 56 : 42) * s;
               float head = h - pad * 2.0F;
               float sw = ctx.getScaledWindowWidth();
               float sh = ctx.getScaledWindowHeight();
               float x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
               float y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
               this.bounds[0] = x;
               this.bounds[1] = y;
               this.bounds[2] = w;
               this.bounds[3] = h;
               float e = Ui.easeOut(this.appear);
               float prevAlpha = Gfx.alpha;
               Gfx.alpha = prevAlpha * e;
               int accent = HudStyle.accent() | 0xFF000000;
               float max = Math.max(1.0F, t.getMaxHealth());
               float hp = Math.max(0.0F, t.getHealth() + t.getAbsorptionAmount());
               this.healthAnim = Ui.approach(this.healthAnim, hp, dt, 12.0F);
               this.damageAnim = this.damageAnim < this.healthAnim ? this.healthAnim : Ui.approach(this.damageAnim, this.healthAnim, dt, 3.0F);
               HudStyle.panel(ctx, x, y, w, h, 8.0F * s, this.opacity.getFloat());
               float hx = x + pad;
               float hy = y + pad;
               Ui.round(ctx, hx - 1.0F, hy - 1.0F, head + 2.0F, head + 2.0F, 5.0F * s, Colors.withAlpha(accent, 0.85F));
               if (t instanceof AbstractClientPlayerEntity p) {
                  PlayerSkinDrawer.draw(ctx, p.getSkin(), Math.round(hx), Math.round(hy), Math.round(head));
               } else {
                  Ui.round(ctx, hx, hy, head, head, 4.0F * s, -15000285);
                  Text letter = Ui.bold(t.getName().getString().substring(0, 1).toUpperCase());
                  Ui.text(ctx, letter, hx + (head - Ui.width(letter) * 1.6F * s) / 2.0F, hy + (head - 12.8F * s) / 2.0F, 1.6F * s, accent);
               }

               if (t.hurtTime > 0) {
                  Ui.round(ctx, hx, hy, head, head, 4.0F * s, Colors.withAlpha(-45747, 0.45F * t.hurtTime / 10.0F));
               }

               float tx = hx + head + 7.0F * s;
               float right = x + w - pad;
               Text name = Ui.bold(t.getName().getString());
               name = Ui.fit(name, t.getName().getString(), true, (int)((right - tx - 30.0F * s) / (0.95F * s)), 1.0F);
               Ui.text(ctx, name, tx, hy + 1.0F * s, 0.95F * s, -1447444);
               double dist = Math.sqrt(mc.player.squaredDistanceTo(t));
               String sub = t == mc.player ? "Preview" : String.format("%.1fm", dist);
               if (this.status.get() && t != mc.player) {
                  float mine = mc.player.getHealth() + mc.player.getAbsorptionAmount();
                  float diff = mine - hp;
                  sub = sub + (diff >= 0.0F ? "   Winning" : "   Losing");
               }

               Ui.text(ctx, Ui.t(sub), tx, hy + 11.0F * s, 0.72F * s, -6644573);
               float frac = Math.min(1.0F, this.healthAnim / max);
               int hpColor = Ui.lerp(-41892, -10300533, Math.min(1.0F, frac * 1.25F));
               Text hpText = Ui.bold(String.format(hp % 1.0F == 0.0F ? "%.0f" : "%.1f", hp));
               Ui.text(ctx, hpText, right - Ui.width(hpText) * 0.95F * s, hy + 1.0F * s, 0.95F * s, hpColor);
               float by = hy + (showArmor ? 21.0F : head - 5.0F) * s;
               float bw = right - tx;
               float bh = 4.5F * s;
               if (!showArmor) {
                  by = hy + head - bh;
               }

               Ui.round(ctx, tx, by, bw, bh, bh / 2.0F, 822083583);
               float dmgW = bw * Math.min(1.0F, this.damageAnim / max);
               if (dmgW > 1.0F) {
                  Ui.round(ctx, tx, by, dmgW, bh, bh / 2.0F, -1862270977);
               }

               float hpW = bw * frac;
               if (hpW > 1.0F) {
                  Ui.round(ctx, tx, by, hpW, bh, bh / 2.0F, hpColor);
                  Ui.round(ctx, tx + 1.0F * s, by + 0.8F * s, Math.max(0.0F, hpW - 2.0F * s), 1.2F * s, 0.6F * s, 1090519039);
               }

               if (showArmor) {
                  float slot = 12.5F * s;
                  float gap = 1.5F * s;
                  float iy = by + bh + 3.5F * s;
                  float ix = tx;
                  EquipmentSlot[] slots = new EquipmentSlot[]{
                     EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET, EquipmentSlot.MAINHAND, EquipmentSlot.OFFHAND
                  };

                  for (EquipmentSlot slotType : slots) {
                     ItemStack stack = t.getEquippedStack(slotType);
                     if (!stack.isEmpty()) {
                        if (ix + slot > right + 0.5F) {
                           break;
                        }

                        Ui.round(ctx, ix, iy, slot, slot, 3.0F * s, 520093695);
                        Matrix3x2fStack m = ctx.getMatrices();
                        m.pushMatrix();
                        float k = slot / 16.0F * 0.86F;
                        m.translate(ix + (slot - 16.0F * k) / 2.0F, iy + (slot - 16.0F * k) / 2.0F);
                        m.scale(k, k);
                        ctx.drawItem(stack, 0, 0);
                        m.popMatrix();
                        ix += slot + gap;
                     }
                  }
               }

               Gfx.alpha = prevAlpha;
            } else {
               if (target == null) {
                  this.bounds[2] = 0.0F;
               }
            }
         }
      }
   }

   @Override
   public String widgetName() {
      return "Target HUD";
   }

   @Override
   public boolean widgetVisible() {
      return this.isEnabled() && this.bounds[2] > 0.0F;
   }

   @Override
   public float[] widgetBounds() {
      return this.bounds;
   }

   @Override
   public void widgetMoveTo(float x, float y, float sw, float sh) {
      float w = this.bounds[2];
      float h = this.bounds[3];
      this.xPercent.setValue(Math.max(0.0F, Math.min(100.0F, x / Math.max(1.0F, sw - w) * 100.0F)));
      this.yPercent.setValue(Math.max(0.0F, Math.min(100.0F, y / Math.max(1.0F, sh - h) * 100.0F)));
   }

   @Override
   public void widgetScale(float amount) {
      this.size.setValue(Math.max(0.5F, Math.min(2.5F, Math.round((this.size.getFloat() + amount) * 100.0F) / 100.0F)));
   }
}
