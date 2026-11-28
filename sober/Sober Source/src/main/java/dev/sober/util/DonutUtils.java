package dev.sober.util;

import dev.sober.mixin.PlayerListHudAccessor;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Item.TooltipContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Formatting;

public final class DonutUtils {
   private static final MinecraftClient mc = MinecraftClient.getInstance();
   private static final Pattern PRICE_LINE = Pattern.compile("(?i).*price\\s*:.*");
   private static final Pattern PRICE_NUMBER = Pattern.compile("(\\d+(?:\\.\\d+)?)\\s*([KMBT])?", 2);
   private static final TextColor WHITE = TextColor.fromFormatting(Formatting.WHITE);
   private static long donutCheckedAt;
   private static boolean donut;

   private DonutUtils() {
   }

   public static double parsePrice(String text) {
      if (text == null) {
         return -1.0;
      }

      String s = text.trim().replace(",", "").replace("$", "").toUpperCase(Locale.ROOT);
      if (s.isEmpty()) {
         return -1.0;
      }

      double multiplier = 1.0;
      char last = s.charAt(s.length() - 1);
      switch (last) {
         case 'B':
            multiplier = 1.0E9;
            break;
         case 'K':
            multiplier = 1000.0;
            break;
         case 'M':
            multiplier = 1000000.0;
            break;
         case 'T':
            multiplier = 1.0E12;
      }

      if (multiplier != 1.0) {
         s = s.substring(0, s.length() - 1).trim();
      }

      try {
         return Double.parseDouble(s) * multiplier;
      } catch (NumberFormatException e) {
         return -1.0;
      }
   }

   public static String formatPrice(double price) {
      if (price >= 1.0E9) {
         return String.format(Locale.ROOT, "%.2fB", price / 1.0E9);
      } else if (price >= 1000000.0) {
         return String.format(Locale.ROOT, "%.2fM", price / 1000000.0);
      } else {
         return price >= 1000.0 ? String.format(Locale.ROOT, "%.2fK", price / 1000.0) : String.format(Locale.ROOT, "%.2f", price);
      }
   }

   public static List<Text> tooltip(ItemStack stack) {
      return stack.getTooltip(TooltipContext.create(mc.world), mc.player, TooltipType.BASIC);
   }

   public static double extractPrice(ItemStack stack) {
      for (Text line : tooltip(stack)) {
         String text = line.getString();
         if (PRICE_LINE.matcher(text).matches()) {
            String afterColon = text.substring(text.indexOf(58) + 1).replace(",", "").replace("$", "");
            Matcher matcher = PRICE_NUMBER.matcher(afterColon);
            if (matcher.find()) {
               String unit = matcher.group(2) != null ? matcher.group(2) : "";
               return parsePrice(matcher.group(1) + unit);
            }
         }
      }

      return -1.0;
   }

   public static boolean isSortActive(ItemStack sortButton, String option) {
      for (Text line : tooltip(sortButton)) {
         if (line.getString().contains(option)) {
            AtomicBoolean white = new AtomicBoolean(false);
            line.visit((style, part) -> {
               if (part.contains(option) && WHITE.equals(style.getColor())) {
                  white.set(true);
               }

               return Optional.empty();
            }, Style.EMPTY);
            if (white.get()) {
               return true;
            }
         }
      }

      return false;
   }

   public static boolean isShulkerBox(ItemStack stack) {
      return !stack.isEmpty() && stack.getItem().toString().contains("shulker_box");
   }

   public static void click(int syncId, int slot, int button, SlotActionType action) {
      mc.interactionManager.clickSlot(syncId, slot, button, action, mc.player);
   }

   public static void command(String command) {
      if (mc.getNetworkHandler() != null) {
         mc.getNetworkHandler().sendChatCommand(command);
      }
   }

   public static String brand() {
      if (mc.getNetworkHandler() == null) {
         return "";
      }

      String brand = mc.getNetworkHandler().getBrand();
      return brand == null ? "" : brand;
   }

   public static boolean onDonut() {
      long now = System.currentTimeMillis();
      if (now - donutCheckedAt < 1000L) {
         return donut;
      } else {
         donutCheckedAt = now;
         donut = false;
         if (mc.getNetworkHandler() == null) {
            return false;
         } else {
            ServerInfo server = mc.getCurrentServerEntry();
            if (server != null && server.address != null && server.address.toLowerCase(Locale.ROOT).contains("donut")) {
               donut = true;
               return true;
            } else if (brand().toLowerCase(Locale.ROOT).contains("donut")) {
               donut = true;
               return true;
            } else {
               PlayerListHudAccessor list = (PlayerListHudAccessor)mc.inGameHud.getPlayerListHud();
               Text header = list.sober$getHeader();
               Text footer = list.sober$getFooter();
               if (header != null && header.getString().toLowerCase(Locale.ROOT).contains("donut")) {
                  donut = true;
                  return true;
               } else {
                  return donut = footer != null && footer.getString().toLowerCase(Locale.ROOT).contains("donut");
               }
            }
         }
      }
   }
}
