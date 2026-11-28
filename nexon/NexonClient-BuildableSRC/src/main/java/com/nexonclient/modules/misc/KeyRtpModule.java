package com.nexonclient.modules.misc;

import com.nexonclient.gui.Icons;
import com.nexonclient.gui.Notifications;
import com.nexonclient.modules.ModeSetting;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType.Default;
import net.minecraft.screen.ScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Text;

public class KeyRtpModule extends KeyCommandModule {
   public final ModeSetting region = this.addSetting(
      new ModeSetting(
         "Region",
         "Where /rtp sends you. 'Menu only' just opens the /rtp menu and you pick.",
         new String[]{"Menu only", "NA East", "NA West", "EU Central", "EU West", "Asia", "Oceania"},
         "EU Central"
      )
   );
   public final ModeSetting dimension = this.addSetting(
      new ModeSetting("Dimension", "Used if the menu asks which dimension.", new String[]{"Overworld", "Nether", "End"}, "Overworld")
   );
   private static final Pattern EU = Pattern.compile("\\beu\\b|europe");
   private static final Pattern NA = Pattern.compile("\\bna\\b|\\bus\\b|\\busa\\b|north america|united states");
   private static final Pattern EAST = Pattern.compile("\\beast\\b");
   private static final Pattern WEST = Pattern.compile("\\bwest\\b");
   private static final Pattern ASIA = Pattern.compile("\\basia\\b|singapore");
   private static final Pattern OCEANIA = Pattern.compile("oceania|sydney|australia");
   private static final Pattern END = Pattern.compile("\\bthe end\\b|\\bend\\b");
   private int life;
   private int openFor;
   private int sinceClick = 999;
   private int clicks;
   private boolean sawMenu;

   public KeyRtpModule() {
      super(
         "Key RTP",
         "One key runs /rtp for your region (like /rtp eu west), so it doesn't keep you in the region you're in. Works as soon as it has a key.",
         "rtp"
      );
      ClientTickEvents.END_CLIENT_TICK.register(this::watch);
   }

   @Override
   protected String[] commands() {
      return this.region.is("Menu only") ? new String[]{"rtp"} : new String[]{"rtp " + this.region.get().toLowerCase(Locale.ROOT)};
   }

   @Override
   public void fire() {
      super.fire();
      this.life = 400;
      this.openFor = 0;
      this.sinceClick = 999;
      this.clicks = 0;
      this.sawMenu = false;
   }

   private void watch(MinecraftClient mc) {
      if (this.life > 0) {
         ClientPlayerEntity p = mc.player;
         if (p != null && mc.interactionManager != null && true && !this.region.is("Menu only")) {
            this.life--;
            this.sinceClick++;
            ScreenHandler h = p.currentScreenHandler;
            if (h != null && h != p.playerScreenHandler) {
               this.sawMenu = true;
               this.openFor++;
               if (this.openFor >= 4 && this.sinceClick >= 12) {
                  int slot = this.clicks >= 3 ? -1 : this.pick(h, p);
                  if (slot >= 0) {
                     mc.interactionManager.clickSlot(h.syncId, slot, 0, SlotActionType.PICKUP, p);
                     this.clicks++;
                     this.sinceClick = 0;
                     this.openFor = 0;
                     Notifications.push("Key RTP", "Going to " + this.region.get() + "...", Icons.Type.MAP_PIN, -9648385, 2500L);
                  } else {
                     if (this.openFor > 30) {
                        this.life = 0;
                        this.tellMissing(p, h);
                     }
                  }
               }
            } else {
               if (this.sawMenu) {
                  this.life = 0;
               } else if (this.life < 340) {
                  this.life = 0;
               }
            }
         } else {
            this.life = 0;
         }
      }
   }

   private int pick(ScreenHandler h, ClientPlayerEntity p) {
      PlayerInventory inv = p.getInventory();
      String region = this.region.get();
      String dim = this.dimension.get();

      for (int pass = 0; pass < 2; pass++) {
         for (int stage = 0; stage < 2; stage++) {
            for (int i = 0; i < h.slots.size(); i++) {
               Slot slot = h.getSlot(i);
               if (slot.inventory != inv) {
                  ItemStack st = slot.getStack();
                  if (!st.isEmpty()) {
                     String text = pass == 0 ? clean(st.getName().getString()) : clean(describe(st, p));
                     if (stage == 0 ? isRegion(region, text) : isDimension(dim, text)) {
                        return i;
                     }
                  }
               }
            }
         }
      }

      return -1;
   }

   private static boolean isRegion(String region, String t) {
      boolean eu = EU.matcher(t).find();
      boolean na = NA.matcher(t).find();
      boolean east = EAST.matcher(t).find();
      boolean west = WEST.matcher(t).find();
      boolean central = t.contains("central");

      return switch (region) {
         case "NA East" -> na && east || t.contains("ashburn");
         case "NA West" -> na && west || t.contains("hillsboro");
         case "EU Central" -> eu && central || t.contains("frankfurt");
         case "EU West" -> eu && west;
         case "Asia" -> ASIA.matcher(t).find();
         case "Oceania" -> OCEANIA.matcher(t).find();
         default -> false;
      };
   }

   private static boolean isDimension(String dim, String t) {
      return switch (dim) {
         case "Nether" -> t.contains("nether");
         case "End" -> END.matcher(t).find();
         default -> t.contains("overworld") || t.contains("over world");
      };
   }

   private static String describe(ItemStack st, ClientPlayerEntity p) {
      try {
         StringBuilder sb = new StringBuilder();

         for (Text line : st.getTooltip(TooltipContext.DEFAULT, p, Default.BASIC)) {
            sb.append(line.getString()).append('\n');
         }

         return sb.toString();
      } catch (RuntimeException var5) {
         return st.getName().getString();
      }
   }

   private static String clean(String s) {
      return s.replaceAll("§.", "").toLowerCase(Locale.ROOT).trim();
   }

   private void tellMissing(ClientPlayerEntity p, ScreenHandler h) {
      PlayerInventory inv = p.getInventory();
      Set<String> names = new LinkedHashSet<>();

      for (int i = 0; i < h.slots.size() && names.size() < 14; i++) {
         Slot slot = h.getSlot(i);
         if (slot.inventory != inv && !slot.getStack().isEmpty()) {
            names.add(slot.getStack().getName().getString().replaceAll("§.", "").trim());
         }
      }

      List<String> list = new ArrayList<>(names);
      String shows = list.isEmpty() ? "nothing" : String.join(", ", list);
      Notifications.push("Key RTP", "Couldn't find " + this.region.get() + " in that menu. Pick it yourself this time.", Icons.Type.CLOSE, -38037, 6000L);
      p.sendMessage(Text.literal("§8[§fNexon§8] §7Key RTP couldn't find §f" + this.region.get() + "§7 in the menu. The menu has: §f" + shows), false);
   }
}
