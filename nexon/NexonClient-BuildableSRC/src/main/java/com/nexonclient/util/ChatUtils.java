package com.nexonclient.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

public final class ChatUtils {
   public static final String PREFIX = "§d[67]§f ";

   private ChatUtils() {
   }

   public static void send(Text text) {
      MinecraftClient mc = MinecraftClient.getInstance();
      if (mc.player != null) {
         mc.player.sendMessage(text, false);
      }
   }

   public static void raw(String message) {
      send(Text.literal(message));
   }

   public static void info(String message) {
      send(Text.literal("§d[67]§f §7" + message));
   }

   public static void success(String message) {
      send(Text.literal("§d[67]§f §a" + message));
   }

   public static void warn(String message) {
      send(Text.literal("§d[67]§f §e" + message));
   }

   public static void error(String message) {
      send(Text.literal("§d[67]§f §c" + message));
   }

   public static MutableText prefix() {
      return Text.literal("§d[67]§f ").setStyle(Style.EMPTY);
   }
}
