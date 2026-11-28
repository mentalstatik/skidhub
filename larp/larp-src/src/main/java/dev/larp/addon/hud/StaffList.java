package dev.larp.addon.hud;

import dev.larp.addon.LarpAddon;
import dev.larp.addon.mixin.PlayerListHudAccessor;
import dev.larp.addon.util.NamedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;
import meteordevelopment.meteorclient.MeteorClient;
import meteordevelopment.meteorclient.settings.Setting;
import meteordevelopment.meteorclient.settings.SettingGroup;
import meteordevelopment.meteorclient.settings.DoubleSetting.Builder;
import meteordevelopment.meteorclient.systems.hud.HudElement;
import meteordevelopment.meteorclient.systems.hud.HudElementInfo;
import meteordevelopment.meteorclient.systems.hud.HudGroup;
import meteordevelopment.meteorclient.systems.hud.HudRenderer;
import meteordevelopment.meteorclient.utils.render.color.Color;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.StringVisitable.StyledVisitor;

public class StaffList extends HudElement {
   public static final HudElementInfo<StaffList> INFO;
   private final SettingGroup sgGeneral;
   private final Setting<Double> scale;
   private static final Color C1 = new Color(255, 255, 255);
   private static final Color C2 = new Color(255, 200, 60);
   private static final Color C3 = new Color(0, 0, 0, 120);
   private static final double CO = 3.0;
   private static final double PD = 3.0;
   private final List<NamedValue> s;
   private final Color rc;

   public StaffList() {
      super(INFO);
      SettingGroup var15 = this.settings.getDefaultGroup();
      this.sgGeneral = var15;
      Setting var18 = this.sgGeneral
         .add(new Builder().name("scale").description("placeholder").defaultValue(1.0).min(0.5).max(5.0).sliderRange(0.5, 5.0).build());
      this.scale = var18;
      ArrayList var19 = new ArrayList();
      this.s = var19;
      Color var20 = new Color(255, 255, 255, 255);
      this.rc = var20;
   }

   private Color cf(NamedValue var1) {
      if (var1.c()) {
         int var44 = C1.a;
         this.rc.set(85, 170, 255, var44);
         return this.rc;
      } else if (var1.b() != null && var1.b() != -1) {
         int var17 = var1.b();
         this.rc.set(var17 >> 16 & 0xFF, var17 >> 8 & 0xFF, var17 & 0xFF, C1.a);
         return this.rc;
      } else {
         return C1;
      }
   }

   private String tt() {
      int var5 = this.s.size();
      return "Staff (" + var5 + ")";
   }

   @Override
   public void tick(HudRenderer var1) {
      this.s.clear();
      if (MeteorClient.mc.world != null && MeteorClient.mc.inGameHud != null) {
         PlayerListHud var25 = MeteorClient.mc.inGameHud.getPlayerListHud();

         for (PlayerListEntry var34 : ((PlayerListHudAccessor)var25).collectPlayerEntries()) {
            Text var36 = var25.getPlayerName(var34);
            Integer var11 = this.mo(var36);
            String var43;
            if (var34.getProfile() != null) {
               var43 = var34.getProfile().name();
            } else {
               var43 = null;
            }

            boolean var47 = "DrDonutt".equalsIgnoreCase(var43);
            if (var47 || var11 != null) {
               String var14 = var36.getString().strip();
               if (var47) {
                  var11 = 5614335;
                  if (var14.indexOf(9733) < 0) {
                     var14 = "\u2605 " + var14;
                  }
               }

               this.s.add(new NamedValue(var14, var11, var47));
            }
         }

         double var140 = this.scale.get();
         double var142 = var1.textHeight(true, var140);
         String var100 = this.tt();
         double var144 = var1.textWidth(var100, true, var140);
         int var146 = 1;

         for (Iterator var78 = this.s.iterator(); var78.hasNext(); var146++) {
            String var131 = ((NamedValue)var78.next()).a();
            double var113 = var1.textWidth(var131, true, var140);
            var144 = Math.max(var144, var113);
         }

         if (var146 == 0) {
            this.setSize(1.0, 1.0);
         } else {
            double var105 = Math.max(var144, 1.0) + 6.0;
            double var126 = var142 * var146 + 6.0;
            this.setSize(var105, var126);
         }
      }
   }

   private Integer mo(Text var1) {
      if (!"\u2605\u272a\u2b50".isEmpty()) {
         StyledVisitor<Integer> var16 = (var1x, var2x) -> {
            int var5 = 0;

            while (var5 < "\u2605\u272a\u2b50".length()) {
               int var10 = "\u2605\u272a\u2b50".codePointAt(var5);
               if (var2x.indexOf(var10) >= 0) {
                  int var21;
                  if (var1x.getColor() != null) {
                     var21 = var1x.getColor().getRgb();
                  } else {
                     var21 = -1;
                  }

                  return Optional.of(var21);
               }

               var5 += Character.charCount(var10);
            }

            return Optional.empty();
         };
         return var1.<Integer>visit(var16, Style.EMPTY).orElse(null);
      } else {
         return null;
      }
   }

   @Override
   public void render(HudRenderer var1) {
      boolean var27 = this.isInEditor();
      if (!this.s.isEmpty() || var27) {
         double var19 = this.scale.get();
         double var21 = var1.textHeight(true, var19);
         double var23 = this.y + 3.0;
         double var79 = this.x;
         double var113 = this.y;
         double var126 = this.getWidth();
         double var132 = this.getHeight();
         HudDraw.fill(var1, var79, var113, var126, var132, 3.0, C3);
         String var82 = this.tt();
         double var93 = this.x + 3.0;
         var1.text(var82, var93, var23, C2, true, var19);
         double var144 = var23 + var21;

         for (NamedValue var62 : this.s) {
            String var84 = var62.a();
            double var101 = this.x + 3.0;
            Color var129 = this.cf(var62);
            var1.text(var84, var101, var144, var129, true, var19);
            var144 += var21;
         }

         if (this.s.isEmpty() && var27) {
            double var110 = this.x + 3.0;
            Color var130 = new Color(160, 160, 160);
            var1.text("no staff online", var110, var144, var130, true, var19);
            return;
         }
      }
   }

   static {
      HudGroup var55 = LarpAddon.HUD_GROUP;
      INFO = new HudElementInfo<>(var55, "staff-list", "its in the name", StaffList::new);
   }
}
