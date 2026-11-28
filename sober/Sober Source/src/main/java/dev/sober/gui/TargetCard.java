package dev.sober.gui;

import dev.sober.fx.CombatFx;
import dev.sober.modules.TargetHud;
import it.unimi.dsi.fastutil.ints.IntIterator;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.PlayerSkinDrawer;
import net.minecraft.client.network.AbstractClientPlayerEntity;
import net.minecraft.client.render.Camera;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.tag.ItemTags;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix3x2fStack;

public final class TargetCard {
   private static final int W = 158;
   private static final int H = 62;
   private static final String FONT = "geist-semibold.ttf";
   private static final int CARD = -351005672;
   private static final int EDGE = 536870911;
   private static final int TEXT = -723723;
   private static final int MUTED = -6645082;
   private static final int FAINT = -9539974;
   private static final int VIOLET = -7643914;
   private static final int MAGENTA = -2537745;
   private static final int LILAC = -2575106;
   private static final int PILL = -532996754;
   private static final int PILL_TEXT = -1319425;
   private static final int HEART = -757066;
   private static final int DAMAGE = -298619;
   private static final int MINT = -5770288;
   private static final int AMBER = -208051;
   private static final int STAT = 318767103;
   private static final int TRACK = 788529151;
   private static final int FLAME = -290244;
   private static final int SWORDS = -4160260;
   private static final int AHEAD = -13315175;
   private static final int BEHIND = -757066;
   private static final int GONE_CARD = -349893600;
   private static final int GONE_EDGE = 1727296182;
   private static final int GONE_TEXT = -415532;
   private static float appear;
   private static float seen;
   private static float side;
   private static float bar = -1.0F;
   private static float ghost = -1.0F;
   private static float scale = 1.0F;
   private static long last;
   private static long ghostHold;
   private static LivingEntity shownFor;
   private static int shownId = -1;

   private TargetCard() {
   }

   private static float clamp(float v) {
      return Math.max(0.0F, Math.min(1.0F, v));
   }

   private static int fade(int color, float alpha) {
      return MenuKit.alpha(color, alpha);
   }

   private static void text(DrawContext context, String value, float x, float top, float em, int color) {
      if (CrispText.canDisplay(value, "geist-semibold.ttf")) {
         CrispText.draw(context, value, "geist-semibold.ttf", x, top + em * 0.866F, em, 0.1F, color);
      } else {
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(x, top);
         matrices.scale(em / 9.0F, em / 9.0F);
         context.drawText(MinecraftClient.getInstance().textRenderer, value, 0, 0, color, false);
         matrices.popMatrix();
      }
   }

   private static float width(String value, float em) {
      return CrispText.canDisplay(value, "geist-semibold.ttf")
         ? CrispText.width(value, "geist-semibold.ttf", em, 0.1F)
         : MinecraftClient.getInstance().textRenderer.getWidth(value) * em / 9.0F;
   }

   private static void label(DrawContext context, String value, float x, float top, float em, int color) {
      CrispText.draw(context, value, "geist-semibold.ttf", x, top + em * 0.866F, em, 0.16F, color);
   }

   private static float labelWidth(String value, float em) {
      return CrispText.width(value, "geist-semibold.ttf", em, 0.16F);
   }

   private static String fit(String value, float room, float em) {
      if (width(value, em) <= room) {
         return value;
      }

      String cut = value;

      while (cut.length() > 1 && width(cut + "..", em) > room) {
         cut = cut.substring(0, cut.length() - 1);
      }

      return cut + "..";
   }

   static String number(float value) {
      float rounded = Math.round(value * 10.0F) / 10.0F;
      return Math.abs(rounded - Math.round(rounded)) < 0.05F ? String.valueOf(Math.round(rounded)) : String.format(Locale.ROOT, "%.1f", rounded);
   }

   public static boolean showing(int entity) {
      return shownId == entity && appear * seen > 0.05F;
   }

   public static void render(DrawContext context, float tickDelta) {
      MinecraftClient mc = MinecraftClient.getInstance();
      long now = System.nanoTime();
      float delta = last == 0L ? 0.0F : Math.min(0.1F, (float)(now - last) / 1.0E9F);
      last = now;

      try {
         card(context, mc, tickDelta, delta);
      } finally {
         shields(context, mc, tickDelta);
      }
   }

   private static void card(DrawContext context, MinecraftClient mc, float tickDelta, float delta) {
      TargetHud module = TargetHud.active();
      LivingEntity target = module == null ? null : module.target();
      if (target != null && mc.player != null && mc.world != null && !mc.options.hudHidden) {
         if (target != shownFor) {
            shownFor = target;
            shownId = target.getId();
            ghost = -1.0F;
            bar = -1.0F;
         }

         boolean fighting = module.fighting();
         appear = MenuKit.approach(appear, fighting ? 1.0F : 0.0F, fighting ? 11.0F : 6.0F, delta);
         if (!fighting && appear <= 0.004F) {
            appear = 0.0F;
            module.release();
            shownFor = null;
            shownId = -1;
         } else {
            float sw = context.getScaledWindowWidth();
            float sh = context.getScaledWindowHeight();
            Vec3d base = target.getLerpedPos(tickDelta);
            Vec3d head = base.add(0.0, target.getHeight() * 0.8, 0.0);
            float[] anchor = WorldLabel.project(mc, head, sw, sh);
            seen = MenuKit.approach(seen, anchor != null ? 1.0F : 0.0F, anchor != null ? 12.0F : 18.0F, delta);
            if (anchor != null) {
               Camera camera = mc.gameRenderer.getCamera();
               Vec3d right = Vec3d.fromPolar(0.0F, camera.getYaw() + 90.0F).multiply(target.getWidth() * 0.5 + 0.3);
               float[] edge = WorldLabel.project(mc, head.add(right), sw, sh);
               float reach = edge == null ? 30.0F : Math.abs(edge[0] - anchor[0]);
               double distance = camera.getCameraPos().distanceTo(head);
               float wanted = module.size.get().intValue() / 100.0F * Math.max(0.6F, Math.min(1.0F, (float)(1.08 - distance * 0.035)));
               scale = bar < 0.0F ? wanted : MenuKit.approach(scale, wanted, 10.0F, delta);
               float s = scale * (0.94F + 0.06F * MenuKit.quint(appear));
               float width = 158.0F * s;
               float height = 62.0F * s;
               float rightX = anchor[0] + reach + 4.0F;
               float leftX = anchor[0] - reach - 4.0F - width;
               boolean flip = rightX + width > sw - 6.0F && leftX > 6.0F;
               side = bar < 0.0F ? (flip ? 1.0F : 0.0F) : MenuKit.approach(side, flip ? 1.0F : 0.0F, 9.0F, delta);
               float x = rightX + (leftX - rightX) * side;
               float y = Math.max(4.0F, Math.min(sh - height - 22.0F, anchor[1] - height * 0.5F)) + (1.0F - appear) * 5.0F;
               float alpha = clamp(appear * seen);
               if (!(alpha <= 0.01F)) {
                  Matrix3x2fStack matrices = context.getMatrices();
                  matrices.pushMatrix();
                  matrices.translate(x, y);
                  matrices.scale(s, s);
                  body(context, mc, module, target, alpha, delta);
                  float remaining = CombatFx.shieldRemaining(target.getId());
                  if (remaining > -0.5F) {
                     float pillAlpha = alpha * clamp((remaining + 0.5F) / 0.5F);
                     float pw = shieldWidth(remaining);
                     shieldPill(context, 151.0F - pw, 66.0F, remaining, pillAlpha);
                  }

                  matrices.popMatrix();
               }
            }
         }
      } else {
         appear = 0.0F;
         shownFor = null;
         shownId = -1;
      }
   }

   private static void body(DrawContext context, MinecraftClient mc, TargetHud module, LivingEntity target, float alpha, float delta) {
      long nowMs = System.currentTimeMillis();
      boolean gone = module.eliminated();
      float goneMix = gone ? clamp((float)(nowMs - module.eliminatedAt()) / 350.0F) : 0.0F;
      Smooth.rect(context, 0, 0, 158, 62, 8, fade(MenuKit.lerp(-351005672, -349893600, goneMix), alpha));
      Smooth.outline(context, 0, 0, 158, 62, 8, fade(MenuKit.lerp(536870911, 1727296182, goneMix), alpha));
      if (gone) {
         Smooth.rect(context, 7, 7, 22, 22, 5, fade(-12905168, alpha));
         Icons.draw(context, Icons.Icon.SKULL, 10, 10, 16, fade(-415532, alpha * goneMix + alpha * (1.0F - goneMix) * 0.4F));
      } else if (target instanceof AbstractClientPlayerEntity player) {
         PlayerSkinDrawer.draw(context, player.getSkin(), 7, 7, 22, fade(-1, alpha));
         Smooth.outline(context, 6, 6, 24, 24, 4, fade(822083583, alpha));
      } else {
         Smooth.rect(context, 7, 7, 22, 22, 5, fade(-14277076, alpha));
         Icons.draw(context, Icons.Icon.PERSON, 11, 11, 14, fade(-6645082, alpha));
      }

      String name = target.getName().getString();
      String weapon = weapon(target.getMainHandStack());
      float pillW = 15.0F + labelWidth(weapon, 6.2F);
      float nameRoom = 116.0F - pillW - 6.0F;
      String shownName = fit(name, nameRoom, 8.6F);
      int nameColor = gone ? fade(MenuKit.lerp(-723723, -6645082, goneMix), alpha) : fade(-723723, alpha);
      text(context, shownName, 35.0F, 7.0F, 8.6F, nameColor);
      float nameW = width(shownName, 8.6F);
      if (gone) {
         context.fill(35, 12, Math.round(35.0F + nameW * goneMix), 13, fade(-415532, alpha * 0.85F));
      }

      float since = (float)(nowMs - module.damageAt()) / 1000.0F;
      if (module.damage() > 0.04F && since < 1.4F) {
         float pop = since < 0.12F ? since / 0.12F : 1.0F;
         float out = since > 0.9F ? 1.0F - (since - 0.9F) / 0.5F : 1.0F;
         String value = "-" + number(module.damage());
         float vx = 35.0F + nameW + 4.0F;
         if (vx + width(value, 7.6F) < 148.0F - pillW) {
            text(context, value, vx, 7.6F - pop * 1.4F + (1.0F - pop) * 2.0F, 7.6F, fade(-298619, alpha * clamp(pop) * clamp(out)));
         }
      }

      float hp = Math.max(0.0F, target.getHealth());
      float max = Math.max(1.0F, target.getMaxHealth());
      Icons.draw(context, Icons.Icon.HEART, 35, 20, 8, fade(gone ? -9539974 : -757066, alpha));
      text(context, number(hp), 46.0F, 19.4F, 8.6F, fade(-723723, alpha));
      int px = Math.round(151.0F - pillW);
      Smooth.rect(context, px, 7, Math.round(pillW), 11, 5, fade(-532996754, alpha));
      Icons.draw(context, Icons.Icon.SWORD, px + 4, 9, 7, fade(-2575106, alpha));
      label(context, weapon, px + 12.5F, 9.2F, 6.2F, fade(-1319425, alpha));
      String distance = number(mc.player.distanceTo(target)) + " m";
      text(context, distance, 151.0F - width(distance, 7.6F), 20.4F, 7.6F, fade(-6645082, alpha));
      float fraction = clamp(hp / max);
      if (bar < 0.0F) {
         ghost = fraction;
         bar = fraction;
      }

      bar = MenuKit.approach(bar, fraction, 14.0F, delta);
      if (fraction < ghost - 0.001F) {
         if (ghostHold == 0L) {
            ghostHold = nowMs + 380L;
         }

         if (nowMs > ghostHold) {
            ghost = MenuKit.approach(ghost, fraction, 4.5F, delta);
         }
      } else {
         ghost = Math.max(fraction, bar);
         ghostHold = 0L;
      }

      int bx = 7;
      int by = 33;
      int bw = 144;
      Smooth.rect(context, bx, by, bw, 4, 2, fade(788529151, alpha));
      int ghostW = Math.round(bw * ghost);
      int fillW = Math.round(bw * bar);
      if (ghostW > fillW) {
         Smooth.rect(context, bx, by, Math.max(4, ghostW), 4, 2, fade(-1930384388, alpha));
      }

      if (fillW > 0) {
         boolean low = fraction < 0.3F;
         int from = low ? -770210 : -7643914;
         int to = low ? -298619 : -2537745;
         int end = MenuKit.lerp(from, to, bar);
         Smooth.rect(context, bx, by, Math.max(4, fillW), 4, 2, fade(end, alpha));
         Smooth.rect(context, bx, by, 4, 4, 2, fade(from, alpha));
         if (fillW > 4) {
            Smooth.horizontalGradient(context, bx + 2, by, bx + fillW - 2, by + 4, fade(from, alpha), fade(end, alpha));
         }
      }

      EquipmentSlot[] slots = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
      float segment = (bw - 9) / 4.0F;

      for (int i = 0; i < 4; i++) {
         int sx = Math.round(bx + i * (segment + 3.0F));
         int segW = Math.round(segment);
         Smooth.rect(context, sx, 40, segW, 2, 1, fade(536870911, alpha));
         ItemStack armor = target.getEquippedStack(slots[i]);
         if (!armor.isEmpty()) {
            float left = armor.isDamageable() ? 1.0F - (float)armor.getDamage() / Math.max(1, armor.getMaxDamage()) : 1.0F;
            int color = left > 0.5F ? -5770288 : (left > 0.25F ? -208051 : -298619);
            Smooth.rect(context, sx, 40, Math.max(2, Math.round(segW * left)), 2, 1, fade(gone ? -1579542 : color, alpha));
         }
      }

      if (gone) {
         Smooth.rect(context, 7, 46, 144, 11, 4, fade(1089761974, alpha * goneMix));
         int sweep = Math.round(144.0F * clamp((float)(nowMs - module.eliminatedAt()) / 700.0F));
         Smooth.horizontalGradient(context, 9, 46, 7 + Math.max(2, sweep), 57, fade(1442083510, alpha * goneMix), fade(16020150, alpha * goneMix));
         Icons.draw(context, Icons.Icon.SKULL, 11, 48, 7, fade(-415532, alpha * goneMix));
         label(context, "ELIMINATED", 21.0F, 48.3F, 6.2F, fade(-415532, alpha * goneMix));
         String total = module.hits() + " hits";
         text(context, total, 147.0F - width(total, 7.0F), 47.6F, 7.0F, fade(-274456, alpha * goneMix));
      } else {
         float statW = 46.0F;
         float comboPop = Math.max(0.0F, 1.0F - (float)(nowMs - module.comboAt()) / 220.0F);
         stat(context, 7.0F, statW, Icons.Icon.FLAME, -290244, String.valueOf(module.combo()), "combo", fade(-723723, alpha), alpha, comboPop);
         stat(context, 7.0F + statW + 3.0F, statW, Icons.Icon.SWORDS, -4160260, module.hits() + "-" + module.taken(), "hits", fade(-723723, alpha), alpha, 0.0F);
         float diff = mc.player.getHealth() - hp;
         Icons.Icon trend = diff >= 0.0F ? Icons.Icon.TREND_UP : Icons.Icon.TREND_DOWN;
         int tone = Math.abs(diff) < 0.05F ? -6645082 : (diff > 0.0F ? -13315175 : -757066);
         String value = Math.abs(diff) < 0.05F ? "" : (diff > 0.0F ? "+" : "-") + number(Math.abs(diff));
         String word = Math.abs(diff) < 0.05F ? "Even" : (diff > 0.0F ? "ahead" : "behind");
         stat(context, 7.0F + (statW + 3.0F) * 2.0F, statW, trend, tone, value, word, fade(tone, alpha), alpha, 0.0F);
      }
   }

   private static void stat(
      DrawContext context, float x, float w, Icons.Icon icon, int iconColor, String value, String word, int valueColor, float alpha, float pop
   ) {
      Smooth.rect(context, Math.round(x), 46, Math.round(w), 11, 4, fade(318767103, alpha));
      Icons.draw(context, icon, Math.round(x + 3.0F), 48, 7, fade(iconColor, alpha));
      float tx = x + 12.0F;
      if (!value.isEmpty()) {
         Matrix3x2fStack matrices = context.getMatrices();
         float grow = 1.0F + 0.22F * pop * pop;
         float vw = width(value, 7.4F);
         matrices.pushMatrix();
         matrices.translate(tx + vw / 2.0F, 51.5F);
         matrices.scale(grow, grow);
         text(context, value, -vw / 2.0F, -4.3F, 7.4F, valueColor);
         matrices.popMatrix();
         tx += vw + 2.5F;
      }

      if (tx + width(word, 6.4F) <= x + w - 2.0F) {
         text(context, word, tx, 48.6F, 6.4F, fade(-9539974, alpha));
      }
   }

   private static String weapon(ItemStack stack) {
      if (stack.isEmpty()) {
         return "FIST";
      } else if (stack.isIn(ItemTags.SWORDS)) {
         return "SWORD";
      } else if (stack.isIn(ItemTags.AXES)) {
         return "AXE";
      } else if (stack.isOf(Items.MACE)) {
         return "MACE";
      } else if (stack.isOf(Items.TRIDENT)) {
         return "TRIDENT";
      } else if (stack.isOf(Items.BOW)) {
         return "BOW";
      } else if (stack.isOf(Items.CROSSBOW)) {
         return "CROSSBOW";
      } else if (stack.isOf(Items.SHIELD)) {
         return "SHIELD";
      } else if (stack.isIn(ItemTags.PICKAXES)) {
         return "PICKAXE";
      } else if (stack.isIn(ItemTags.SHOVELS)) {
         return "SHOVEL";
      } else if (stack.isIn(ItemTags.HOES)) {
         return "HOE";
      } else {
         String path = Registries.ITEM.getId(stack.getItem()).getPath();
         if (path.contains("spear")) {
            return "SPEAR";
         } else {
            return path.contains("totem") ? "TOTEM" : "ITEM";
         }
      }
   }

   private static float shieldWidth(float remaining) {
      return 18.0F + width(String.format(Locale.ROOT, "%.1fs", Math.max(0.0F, remaining)), 7.6F) + 6.0F;
   }

   public static void shieldPill(DrawContext context, float x, float y, float remaining, float alpha) {
      if (!(alpha <= 0.01F)) {
         String value = String.format(Locale.ROOT, "%.1fs", Math.max(0.0F, remaining));
         int w = Math.round(shieldWidth(remaining));
         int h = 14;
         Matrix3x2fStack matrices = context.getMatrices();
         matrices.pushMatrix();
         matrices.translate(x, y);
         Smooth.rect(context, 0, 0, w, h, 7, fade(-351005672, alpha));
         Smooth.outline(context, 0, 0, w, h, 7, fade(536870911, alpha));
         float cx = 8.0F;
         float cy = 7.0F;
         float radius = 4.6F;
         Smooth.ring(context, 8, 7, 5, fade(654311423, alpha));
         float left = clamp(remaining / 5.0F);
         int steps = Math.max(2, Math.round(28.0F * left));
         if (left > 0.01F) {
            float[] xs = new float[steps + 1];
            float[] ys = new float[steps + 1];
            float[] ws = new float[steps + 1];
            int[] cs = new int[steps + 1];

            for (int i = 0; i <= steps; i++) {
               double a = (-Math.PI / 2) + (Math.PI * 2) * left * i / steps;
               xs[i] = cx + (float)Math.cos(a) * radius;
               ys[i] = cy + (float)Math.sin(a) * radius;
               ws[i] = 1.4F;
               cs[i] = fade(-4160260, alpha);
            }

            Smooth.polyline(context, xs, ys, ws, cs, steps + 1);
         }

         Icons.draw(context, Icons.Icon.SHIELD_OFF, 5, 4, 6, fade(remaining > 0.0F ? -2575106 : -9539974, alpha));
         text(context, value, 17.0F, 3.2F, 7.6F, fade(remaining > 0.0F ? -723723 : -6645082, alpha));
         matrices.popMatrix();
      }
   }

   private static void shields(DrawContext context, MinecraftClient mc, float tickDelta) {
      if (mc.world != null && mc.player != null && !mc.options.hudHidden) {
         float sw = context.getScaledWindowWidth();
         float sh = context.getScaledWindowHeight();
         IntIterator it = CombatFx.shieldEntities().iterator();

         while (it.hasNext()) {
            int id = it.nextInt();
            if (!showing(id)) {
               float remaining = CombatFx.shieldRemaining(id);
               if (!(remaining <= -0.5F) && mc.world.getEntityById(id) instanceof LivingEntity living) {
                  Vec3d top = living.getLerpedPos(tickDelta).add(0.0, living.getHeight() + 0.55, 0.0);
                  float[] p = WorldLabel.project(mc, top, sw, sh);
                  if (p != null) {
                     float alpha = clamp((remaining + 0.5F) / 0.5F) * clamp((5.0F - remaining) / 0.2F);
                     float w = shieldWidth(remaining);
                     shieldPill(context, p[0] - w / 2.0F, p[1] - 7.0F, remaining, alpha);
                  }
               }
            }
         }
      }
   }
}
