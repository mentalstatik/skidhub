package com.nexonclient.gui;

import com.nexonclient.NexonClient;
import com.nexonclient.modules.BooleanSetting;
import com.nexonclient.modules.ColorSetting;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

abstract class ListEditorScreen extends NexonScreen {
   protected static final int ROW_H = 24;
   protected static final int ROW_GAP = 4;
   private final Screen parent;
   protected final TextField search = new TextField(32);
   private final boolean searchable;
   private float scroll;
   private float scrollTarget;
   protected NexonScreen.Area list = new NexonScreen.Area(0.0F, 0.0F, 0.0F, 0.0F);
   private long lastScrollTime;
   private float listAnim = 1.0F;

   protected ListEditorScreen(Text title, Screen parent, boolean searchable) {
      super(title);
      this.parent = parent;
      this.searchable = searchable;
      this.search.setFocused(searchable);
   }

   protected abstract String subtitle();

   protected abstract String searchPlaceholder();

   protected abstract String hint();

   protected abstract float renderRows(DrawContext var1, float var2, float var3, float var4, int var5, int var6);

   @Override
   protected void renderScreen(DrawContext ctx, int mouseX, int mouseY) {
      float w = Math.min(this.width - 24, 340);
      float h = Math.min(this.height - 24, 320);
      float x = Math.round((this.width - w) / 2.0F);
      float y = Math.round((this.height - h) / 2.0F);
      Ui.panel(ctx, x, y, w, h, 14.0F);
      float back = 24.0F;
      float by = y + 10.0F;
      boolean backHover = Ui.inside(mouseX, mouseY, x + 12.0F, by, back, back);
      float bh = this.anim("back", backHover ? 1.0F : 0.0F, 16.0F);
      Ui.button(ctx, x + 12.0F, by, back, back, 6.0F, bh, 0.0F);
      Icons.draw(ctx, Icons.Type.CLOSE, x + 18.0F, by + 6.0F, 12.0F, 90.0F * Ui.easeOut(bh), Ui.lerp(-6644573, -1447444, bh));
      this.hit(x + 12.0F, by, back, back, (b, mx, my) -> this.close());
      Text title = Ui.fit(Ui.bold(this.getTitle().getString()), this.getTitle().getString(), true, (int)(w - 60.0F), 1.15F);
      Ui.text(ctx, title, x + 46.0F, y + 11.0F, 1.15F, -1447444);
      Ui.text(ctx, Ui.t(this.subtitle()), x + 46.0F, y + 24.0F, 0.8F, -6644573);
      Ui.hLine(ctx, x + 1.0F, x + w - 1.0F, y + 44.0F, Ui.DIVIDER);
      float listTop = y + 54.0F;
      if (this.searchable) {
         boolean hover = Ui.inside(mouseX, mouseY, x + 12.0F, listTop, w - 24.0F, 22.0F);
         this.search.render(ctx, x + 12.0F, listTop, w - 24.0F, 22.0F, this.searchPlaceholder(), hover);
         this.quietHit(null, x + 12.0F, listTop, w - 24.0F, 22.0F, (b, mx, my) -> this.search.setFocused(true));
         listTop += 30.0F;
      }

      this.list = new NexonScreen.Area(x + 12.0F, listTop, w - 24.0F, y + h - 24.0F - listTop);
      this.listAnim = Ui.approach(this.listAnim, 1.0F, this.dt, 12.0F);
      float slide = (1.0F - Ui.easeOut(this.listAnim)) * 8.0F;
      ctx.enableScissor((int)this.list.x(), (int)this.list.y(), (int)(this.list.x() + this.list.w()), (int)(this.list.y() + this.list.h()));
      float[] contentH = new float[1];
      this.withAlpha(this.listAnim, () -> contentH[0] = this.renderRows(ctx, this.list.x(), this.list.y() - this.scroll + slide, this.list.w(), mouseX, mouseY));
      ctx.disableScissor();
      float maxScroll = Math.max(0.0F, contentH[0] - this.list.h());
      this.scrollTarget = Math.max(0.0F, Math.min(maxScroll, this.scrollTarget));
      this.scroll = Ui.approach(this.scroll, this.scrollTarget, this.dt, 16.0F);
      boolean recent = System.currentTimeMillis() - this.lastScrollTime < 900L;
      float sb = this.anim("scrollbar", !(contentH[0] > this.list.h()) || !recent && !this.list.contains(mouseX, mouseY) ? 0.0F : 1.0F, 8.0F);
      if (contentH[0] > this.list.h() && sb > 0.02F) {
         float thumbH = Math.max(16.0F, this.list.h() * this.list.h() / contentH[0]);
         float thumbY = this.list.y() + (this.list.h() - thumbH) * (this.scroll / Math.max(1.0F, maxScroll));
         Ui.round(ctx, x + w - 7.0F, thumbY, 2.5F, thumbH, 1.25F, Math.round((recent ? 112 : 69) * sb) << 24 | 16777215);
      }

      Ui.text(ctx, Ui.fit(Ui.t(this.hint()), this.hint(), false, Math.round((w - 24.0F) / 0.75F), 0.75F), x + 12.0F, y + h - 15.0F, 0.75F, -10131602);
   }

   protected void resetScroll() {
      this.scroll = 0.0F;
      this.scrollTarget = 0.0F;
      this.listAnim = 0.0F;
   }

   protected void renderToggleRow(
      DrawContext ctx,
      Object key,
      float x,
      float y,
      float w,
      ItemStack icon,
      ColorSetting color,
      BooleanSetting enabled,
      String label,
      float rightReserved,
      int mouseX,
      int mouseY
   ) {
      boolean inView = this.list.contains(mouseX, mouseY);
      boolean hover = inView && Ui.inside(mouseX, mouseY, x, y, w, 24.0F);
      float rh = this.anim("row:" + key, hover ? 1.0F : 0.0F, 14.0F);
      float on = this.anim("on:" + key, enabled.get() ? 1.0F : 0.0F, 16.0F);
      Ui.round(ctx, x, y, w, 24.0F, 7.0F, Ui.lerp(Ui.CARD_BG, Ui.CARD_BG_HOVER, rh));
      Ui.outline(ctx, x, y, w, 24.0F, 7.0F, Ui.lerp(Ui.lerp(Ui.CARD_BORDER, Ui.CARD_BORDER_HOVER, rh), -2133864492, on));
      this.hit(this.list, x, y, w, 24.0F, (b, mx, my) -> {
         enabled.setValue(!enabled.get());
         NexonClient.moduleManager.save();
      });
      ctx.drawItem(icon, Math.round(x + 5.0F), Math.round(y + 4.0F));
      float swX = x + 26.0F;
      float swY = y + 7.0F;
      boolean swHover = inView && Ui.inside(mouseX, mouseY, swX - 2.0F, swY - 2.0F, 14.0F, 14.0F);
      float sh = this.anim("sw:" + key, swHover ? 1.0F : 0.0F, 16.0F);
      Ui.round(ctx, swX - sh, swY - sh, 10.0F + sh * 2.0F, 10.0F + sh * 2.0F, 3.0F, color.get() | 0xFF000000);
      Ui.outline(ctx, swX - sh, swY - sh, 10.0F + sh * 2.0F, 10.0F + sh * 2.0F, 3.0F, Ui.lerp(1090519039, -1593835521, sh));
      this.hit(this.list, swX - 2.0F, swY - 2.0F, 14.0F, 14.0F, (b, mx, my) -> this.openColorPicker(color, swX + 5.0F, swY + 10.0F));
      float labelX = swX + 16.0F;
      float checkX = x + w - rightReserved - 12.0F - 8.0F;
      Text name = Ui.fit(Ui.t(label), label, false, (int)(checkX - labelX - 6.0F), 1.0F);
      Ui.text(ctx, name, labelX, y + 8.0F, Ui.lerp(-6644573, -1447444, Math.max(on, rh)));
      Ui.checkbox(ctx, checkX, y + 6.0F, 12.0F, on, rh);
   }

   @Override
   public boolean mouseClicked(Click click, boolean doubled) {
      int button = click.button();
      if (button == 0 || button == 1) {
         this.search.setFocused(false);
         if (this.dispatchClick(click.x(), click.y(), button)) {
            return true;
         }
      }

      return super.mouseClicked(click, doubled);
   }

   @Override
   public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
      this.scrollTarget -= (float)verticalAmount * 30.0F;
      this.lastScrollTime = System.currentTimeMillis();
      return true;
   }

   @Override
   public boolean keyPressed(KeyInput input) {
      int key = input.key();
      if (key == 256) {
         if (this.searchable && !this.search.isEmpty()) {
            this.search.clear();
            this.onSearchChanged();
            return true;
         } else {
            this.close();
            return true;
         }
      } else if (this.searchable && this.search.isFocused() && this.search.keyPressed(key, input.modifiers())) {
         this.onSearchChanged();
         return true;
      } else {
         return super.keyPressed(input);
      }
   }

   @Override
   public boolean charTyped(CharInput input) {
      if (this.searchable) {
         this.search.setFocused(true);
         if (this.search.charTyped(input.codepoint())) {
            this.onSearchChanged();
            return true;
         }
      }

      return super.charTyped(input);
   }

   protected void onSearchChanged() {
      this.resetScroll();
   }

   @Override
   protected void finishClose() {
      NexonClient.moduleManager.save();
      MinecraftClient.getInstance().setScreen(this.parent);
   }
}
