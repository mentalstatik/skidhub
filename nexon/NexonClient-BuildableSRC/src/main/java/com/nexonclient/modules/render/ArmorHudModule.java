package com.nexonclient.modules.render;

import com.nexonclient.gui.HudStyle;
import com.nexonclient.gui.HudText;
import com.nexonclient.gui.HudWidget;
import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Ui;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ModeSetting;
import com.nexonclient.modules.Module;
import com.nexonclient.modules.SliderSetting;
import com.nexonclient.util.Colors;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import net.minecraft.text.MutableText;
import net.minecraft.util.Identifier;
import org.joml.Matrix3x2fStack;

public class ArmorHudModule extends Module implements HudWidget {
   public final ModeSetting layout = this.addSetting(new ModeSetting("Layout", new String[]{"Vertical", "Horizontal"}, "Vertical"));
   public final ModeSetting durability = this.addSetting(new ModeSetting("Durability", new String[]{"Bar + %", "Bar", "Percent", "Uses left"}, "Bar + %"));
   public final BooleanSetting hands = this.addSetting(new BooleanSetting("Show hands", "Main hand and offhand too.", false));
   public final BooleanSetting warn = this.addSetting(new BooleanSetting("Low durability warning", "Pieces under 10% pulse red.", true));
   public final SliderSetting opacity = this.addSetting(new SliderSetting("Background opacity", 0.1F, 1.0F, 0.7F, 0.05F));
   private final SliderSetting xPercent = this.addSetting(new SliderSetting("Armor X", 0.0F, 100.0F, 98.0F, 0.5F));
   private final SliderSetting yPercent = this.addSetting(new SliderSetting("Armor Y", 0.0F, 100.0F, 60.0F, 0.5F));
   private final SliderSetting size = this.addSetting(new SliderSetting("Armor size", 0.5F, 2.5F, 1.0F, 0.05F));
   private final float[] bounds = new float[4];
   private static final EquipmentSlot[] ARMOR = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};

   public ArmorHudModule() {
      super("Armor HUD", "RENDER", "Your armor with durability, in the same style as the other HUD cards.");
      this.xPercent.visibleWhen(() -> false);
      this.yPercent.visibleWhen(() -> false);
      this.size.visibleWhen(() -> false);
      HudElementRegistry.attachElementAfter(VanillaHudElements.CHAT, Identifier.of("nexonclient", "armor_hud"), this::renderHud);
   }

   private void renderHud(DrawContext ctx, RenderTickCounter tick) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (this.isEnabled() && mc.player != null && !mc.options.hudHidden) {
         this.render(ctx, mc.player);
      }
   }

   private void render(DrawContext ctx, ClientPlayerEntity p) {
      HudStyle.frame();
      float s = this.size.getFloat();
      boolean vertical = this.layout.is("Vertical");
      List<ItemStack> items = new ArrayList<>();

      for (EquipmentSlot slot : ARMOR) {
         items.add(p.getEquippedStack(slot));
      }

      if (this.hands.get()) {
         items.add(p.getEquippedStack(EquipmentSlot.MAINHAND));
         items.add(p.getEquippedStack(EquipmentSlot.OFFHAND));
      }

      boolean showBar = !this.durability.is("Percent") && !this.durability.is("Uses left");
      boolean showText = !this.durability.is("Bar");
      float pad = 7.0F * s;
      float headH = 18.0F * s;
      float icon = 16.0F * s;
      float rowH = 19.0F * s;
      float cellW = 26.0F * s;
      float textW = showText ? 26.0F * s : 0.0F;
      float barW = showBar ? 34.0F * s : 0.0F;
      float rowW = icon + 6.0F * s + Math.max(barW, 0.0F) + (showBar && showText ? 5.0F * s : 0.0F) + textW;
      float w = vertical ? rowW + pad * 2.0F : Math.max(items.size() * cellW, 86.0F * s) + pad * 2.0F;
      float h = vertical
         ? pad + headH + items.size() * rowH + pad - 3.0F * s
         : pad + headH + icon + (showBar ? 6.0F * s : 0.0F) + (showText ? 9.0F * s : 0.0F) + pad;
      w = HudStyle.anim("armor:w", w, 14.0F);
      h = HudStyle.anim("armor:h", h, 14.0F);
      float sw = ctx.getScaledWindowWidth();
      float sh = ctx.getScaledWindowHeight();
      float x = HudStyle.clamp(this.xPercent.getFloat() / 100.0F * (sw - w), w, sw);
      float y = HudStyle.clamp(this.yPercent.getFloat() / 100.0F * (sh - h), h, sh);
      this.bounds[0] = x;
      this.bounds[1] = y;
      this.bounds[2] = w;
      this.bounds[3] = h;
      int accent = HudStyle.accent() | 0xFF000000;
      HudStyle.panel(ctx, x, y, w, h, 8.0F * s, this.opacity.getFloat());
      Icons.draw(ctx, Icons.Type.SHIELD, x + pad, y + pad - 1.0F * s, 10.0F * s, accent);
      Ui.text(ctx, HudText.bold("Armor"), x + pad + 14.0F * s, y + pad, HudText.s(s), -1447444);
      MutableText points = HudText.bold(String.valueOf(p.getArmor()));
      float bw = Ui.width(points) * HudText.s(0.8F * s) + 10.0F * s;
      Ui.round(ctx, x + w - pad - bw, y + pad - 2.0F * s, bw, 12.0F * s, 6.0F * s, Colors.withAlpha(accent, 0.85F));
      Ui.text(ctx, points, x + w - pad - bw + 5.0F * s, y + pad + HudText.s(0.5F * s), HudText.s(0.8F * s), -15592681);
      float pulse = (float)(0.5 + 0.5 * Math.sin(System.currentTimeMillis() / 160.0));

      for (int i = 0; i < items.size(); i++) {
         ItemStack st = items.get(i);
         float ix;
         float iy;
         if (vertical) {
            ix = x + pad;
            iy = y + pad + headH + i * rowH;
         } else {
            ix = x + pad + i * cellW + (cellW - icon) / 2.0F;
            iy = y + pad + headH;
         }

         boolean damageable = !st.isEmpty() && st.isDamageable();
         float frac = damageable ? 1.0F - (float)st.getDamage() / Math.max(1, st.getMaxDamage()) : 1.0F;
         boolean low = damageable && frac < 0.1F && this.warn.get();
         if (low) {
            float rx = vertical ? x + pad - 3.0F * s : ix - 3.0F * s;
            float rw = vertical ? w - pad * 2.0F + 6.0F * s : icon + 6.0F * s;
            float rh = vertical ? rowH - 2.0F * s : icon + 4.0F * s;
            Ui.round(ctx, rx, iy - 2.0F * s, rw, rh, 4.0F * s, Colors.withAlpha(-45747, 0.12F + 0.22F * pulse));
         }

         Ui.round(ctx, ix, iy, icon, icon, 3.0F * s, Colors.withAlpha(16777215, st.isEmpty() ? 0.04F : 0.07F));
         if (!st.isEmpty()) {
            drawItem(ctx, st, ix, iy, s);
         }

         int barColor = damageable ? 0xFF000000 | st.getItemBarColor() : Colors.withAlpha(16777215, 0.25F);
         String label = st.isEmpty()
            ? "-"
            : (
               !damageable
                  ? (st.getCount() > 1 ? "x" + st.getCount() : "")
                  : (this.durability.is("Uses left") ? String.valueOf(st.getMaxDamage() - st.getDamage()) : Math.round(frac * 100.0F) + "%")
            );
         int textColor = low ? Ui.lerp(-1, -38037, pulse) : (st.isEmpty() ? -10131602 : -1447444);
         if (vertical) {
            float bx = ix + icon + 6.0F * s;
            float by = iy + icon / 2.0F - 1.5F * s;
            if (showBar) {
               Ui.round(ctx, bx, by, barW, 3.0F * s, 1.5F * s, Colors.withAlpha(16777215, 0.1F));
               if (damageable || !st.isEmpty()) {
                  Ui.round(ctx, bx, by, barW * Math.max(0.04F, frac), 3.0F * s, 1.5F * s, barColor);
               }
            }

            if (showText) {
               MutableText t = HudText.bold(label);
               float tx = bx + (showBar ? barW + 5.0F * s : 0.0F);
               Ui.text(ctx, t, tx + textW - Ui.width(t) * HudText.s(0.75F * s), iy + icon / 2.0F - 3.5F * s, HudText.s(0.75F * s), textColor);
            }
         } else {
            float byx = iy + icon + 3.0F * s;
            if (showBar) {
               Ui.round(ctx, ix, byx, icon, 2.5F * s, 1.25F * s, Colors.withAlpha(16777215, 0.1F));
               if (damageable || !st.isEmpty()) {
                  Ui.round(ctx, ix, byx, icon * Math.max(0.04F, frac), 2.5F * s, 1.25F * s, barColor);
               }

               byx += 5.0F * s;
            }

            if (showText) {
               MutableText t = HudText.bold(label);
               Ui.text(ctx, t, ix + icon / 2.0F - Ui.width(t) * HudText.s(0.62F * s) / 2.0F, byx, HudText.s(0.62F * s), textColor);
            }
         }
      }
   }

   private static void drawItem(DrawContext ctx, ItemStack st, float x, float y, float s) {
      Matrix3x2fStack m = ctx.getMatrices();
      m.pushMatrix();
      m.translate(x, y);
      m.scale(s, s);
      ctx.drawItem(st, 0, 0);
      m.popMatrix();
   }

   @Override
   public String widgetName() {
      return "Armor HUD";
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
