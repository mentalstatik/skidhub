package dev.larp.addon.modules;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.util.DonutRole;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.EnumSetting.Builder;
import meteordevelopment.meteorclient.systems.modules.Module;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

public class FakeRoles extends Module {
   private final SettingGroup sgGeneral;
   private final Setting<DonutRole> role;

   public FakeRoles() {
      super(LarpAddon.MISC, "fake-roles", "gives you donut roles");
      SettingGroup var11 = this.settings.getDefaultGroup();
      this.sgGeneral = var11;
      Setting var14 = this.sgGeneral
         .add(((Builder)((Builder)((Builder)new Builder().name("role")).description("role to show")).defaultValue(DonutRole.Staff)).build());
      this.role = var14;
   }

   public Text decorate(Text var1, String var2) {
      DonutRole var11 = this.role.get();
      MutableText var10000 = Text.literal(var11.glyph);
      TextColor var29 = TextColor.fromRgb(var11.rgb);
      MutableText var15 = var10000.setStyle(Style.EMPTY.withColor(var29));
      Object var22;
      if (var1 != null) {
         var22 = var1;
      } else {
         var10000 = Text.literal(var2);
         TextColor var31 = TextColor.fromRgb(16777215);
         var22 = var10000.setStyle(Style.EMPTY.withColor(var31));
      }

      return Text.empty().append(var15).append((Text)var22);
   }
}
