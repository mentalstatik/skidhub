package water.client.internal;

import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class ChatUtils {
  public static MutableText formatted() {
    return Text.literal("[WaterClient] ").formatted(Formatting.DARK_PURPLE, Formatting.BOLD);
  }

  public static void append(String string) {
    append(Text.literal(string));
  }

  public static void append(Text text) {
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null) {
      MutableText message = formatted().append(text);
      instance.player.sendMessage(message, false);
    }
  }

  public static String computeString(String text) {
    return text;
  }

  public static void applyChatUtils(String string) {
    append(string);
  }

  public static void appendWithString(String string) {
    append(Text.literal(string).formatted(Formatting.RED));
  }
}
