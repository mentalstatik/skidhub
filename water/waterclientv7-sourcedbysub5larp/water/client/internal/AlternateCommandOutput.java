package water.client.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;

@Environment(EnvType.CLIENT)
public final class AlternateCommandOutput {
  private final AlternateCommand alternateCommand;
  private final String string;
  private final String primaryString;
  private final String secondaryString;

  AlternateCommandOutput(
      AlternateCommand alternateCommand2,
      String string2,
      String primaryString2,
      String secondaryString2) {
    this.alternateCommand = alternateCommand2;
    this.string = string2;
    this.primaryString = primaryString2;
    this.secondaryString = secondaryString2;
  }

  public AlternateCommand getAlternateCommand() {
    return this.alternateCommand;
  }

  public String getString() {
    return this.string;
  }

  public String getPrimaryString() {
    return this.primaryString;
  }

  public String getSecondaryString() {
    return this.secondaryString;
  }

  public MinecraftClient getMinecraftClient() {
    return MinecraftClient.getInstance();
  }

  public void append(String string2) {
    MutableText mutableText = Text.literal(string2);
    Text text = mutableText;
    this.append(text, 16748784, 8104191);
  }

  public void appendWithString(String string2) {
    MutableText mutableText = Text.literal(string2);
    Text text = mutableText;
    this.append(text, 16739179, 16723555);
  }

  public void appendAndLiteral(String string2) {
    MutableText mutableText = Text.literal(string2);
    Text text = mutableText;
    this.append(text, 16757759, 8119295);
  }

  public void append(Text text) {
    this.append(text, 16757759, 8119295);
  }

  private void append(Text text, int intValue, int intValue2) {
    AlternateCommandOutput alternateCommandOutput = this;
    MutableText style = this.getStyle("[waterclient]", intValue, intValue2);
    MutableText message = style.append(Text.literal(" ")).append(text.copy());
    alternateCommandOutput = this;
    this.getMinecraftClient(message);
  }

  private MutableText getStyle(String text, int intValue, int intValue2) {
    MutableText mutableText = Text.empty();
    int[] intValues = text.codePoints().toArray();
    int length = intValues.length;
    CommandException.ensureInitialized();
    for (int index = 0; index < length; index++) {
      double fly = length <= 1 ? 0.0 : (double) index / (length - 1);
      int count = this.computeCount(intValue, intValue2, fly);
      String string2 = new String(Character.toChars(intValues[index]));
      MutableText text2 =
          Text.literal(string2).setStyle(Style.EMPTY.withColor(TextColor.fromRgb(count)));
      mutableText = mutableText.append(text2);
    }
    return mutableText;
  }

  private int computeCount(int intValue, int intValue2, double fly) {
    double doubleValue = Math.max(0.0, Math.min(1.0, fly));
    int intValue3 =
        (int)
            Math.round(
                (intValue >> 16 & 0xFF)
                    + ((intValue2 >> 16 & 0xFF) - (intValue >> 16 & 0xFF)) * doubleValue);
    int intValue4 =
        (int)
            Math.round(
                (intValue >> 8 & 0xFF)
                    + ((intValue2 >> 8 & 0xFF) - (intValue >> 8 & 0xFF)) * doubleValue);
    int intValue5 =
        (int)
            Math.round((intValue & 0xFF) + ((intValue2 & 0xFF) - (intValue & 0xFF)) * doubleValue);
    return (intValue3 & 0xFF) << 16 | (intValue4 & 0xFF) << 8 | intValue5 & 0xFF;
  }

  private void getMinecraftClient(MutableText message) {
    CommandException.ensureInitialized();
    MinecraftClient minecraftClient = this.getMinecraftClient();
    if (minecraftClient != null) {
      if (minecraftClient.player != null) {
        minecraftClient.player.sendMessage(message, false);
      } else if (minecraftClient.inGameHud != null) {
        minecraftClient.inGameHud.getChatHud().addMessage(message);
      }
    }
  }
}
