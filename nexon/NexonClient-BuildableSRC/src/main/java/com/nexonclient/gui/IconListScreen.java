package com.nexonclient.gui;

import com.nexonclient.modules.IconListSetting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;

public class IconListScreen extends ListEditorScreen {
   private final IconListSetting setting;

   public IconListScreen(IconListSetting setting, Screen parent) {
      super(Text.literal(setting.getName()), parent, false);
      this.setting = setting;
   }

   @Override
   protected String subtitle() {
      return this.setting.size() + " entries, " + this.setting.enabledCount() + " on";
   }

   @Override
   protected String searchPlaceholder() {
      return "";
   }

   @Override
   protected String hint() {
      return "Click a row to toggle - click the colour to change it - Esc to go back";
   }

   @Override
   protected float renderRows(DrawContext ctx, float x, float y, float w, int mouseX, int mouseY) {
      List<IconListSetting.Entry> entries = new ArrayList<>(this.setting.entries());
      if (entries.isEmpty()) {
         Ui.centered(ctx, Ui.t("Nothing to configure here."), x + w / 2.0F, y + 12.0F, 0.9F, -6644573);
         return 30.0F;
      } else {
         float top = y;

         for (IconListSetting.Entry e : entries) {
            ItemStack icon = e.icon() == null ? ItemStack.EMPTY : new ItemStack(e.icon());
            this.renderToggleRow(ctx, e.key(), x, y, w, icon, e.color, e.enabled, e.label(), 0.0F, mouseX, mouseY);
            y += 28.0F;
         }

         return y - top - 4.0F;
      }
   }
}
