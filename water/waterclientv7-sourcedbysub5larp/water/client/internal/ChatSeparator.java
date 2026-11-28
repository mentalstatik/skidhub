package water.client.internal;

import java.util.List;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

public final class ChatSeparator {
  public static int computeCount(List<String> list) {
    return list != null ? list.size() : 0;
  }

  public static Text formatted(String text) {
    return Text.literal("------- " + text + " -------").formatted(Formatting.GRAY);
  }

  public static Text formatted() {
    return Text.literal("---------------------------").formatted(Formatting.GRAY);
  }
}
