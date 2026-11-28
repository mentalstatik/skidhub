package water.client.internal;

import java.util.stream.IntStream;
import net.minecraft.client.Keyboard;
import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;

public class TextComponent extends SettingComponent {
  private static TextComponent INSTANCE;
  private final TextSettingView textSettingView;
  private int count;
  private int primaryCount;
  private float amount;

  public TextComponent(GuiThemeState guiThemeState, TextSettingView textSettingView2) {
    super(guiThemeState, textSettingView2);
    this.textSettingView = textSettingView2;
  }

  public static void resetINSTANCE() {
    INSTANCE = null;
  }

  @Override
  public float height(GuiRenderer guiRenderer) {
    return 43.0F;
  }

  private String getStringForTextSettingView() {
    String object = this.textSettingView.getObject();
    return object == null ? "" : object;
  }

  private boolean matchesAmountWithAmountAmount(float floatValue, float floatValue2) {
    return floatValue >= this.x
        && floatValue <= this.x + this.amount
        && floatValue2 >= this.y + 18.0F
        && floatValue2 <= this.y + 40.0F;
  }

  @Override
  public void render(GuiRenderer guiRenderer, float floatValue, float floatValue2) {
    GuiTheme guiTheme = this.getGuiTheme();
    String stringForTextSettingView = this.getStringForTextSettingView();
    this.count = Math.min(this.count, stringForTextSettingView.length());
    this.primaryCount = Math.min(this.primaryCount, stringForTextSettingView.length());
    boolean listening = this.isListening();
    float x = this.x;
    float y = this.y + 18.0F;
    float amount2 = this.amount;
    guiRenderer.text(
        this.textSettingView.getString(), this.x, this.y + 8.0F, 12.5F, guiTheme.clampAndRGB());
    guiRenderer.applyGuiRenderer(
        x,
        y,
        amount2,
        22.0F,
        Math.min(5.0F, guiTheme.computeHashCode()),
        GuiColorMath.clamp(guiTheme.getRGB(), 0.8F));
    guiRenderer.rectOutline(
        x,
        y,
        amount2,
        22.0F,
        Math.min(5.0F, guiTheme.computeHashCode()),
        1.0F,
        GuiColorMath.clamp(guiTheme.getAlpha(), listening ? 0.9F : 0.35F));
    float floatValue3 = Math.max(1.0F, amount2 - 16.0F);
    float floatValue4 =
        guiRenderer.matchesStateWithStringAmount(
            stringForTextSettingView.substring(0, this.count), 12.0F);
    if (listening) {
      this.amount =
          Math.max(
              0.0F, Math.max(floatValue4 - floatValue3 + 2.0F, Math.min(this.amount, floatValue4)));
    } else {
      this.amount = 0.0F;
    }
    float floatValue5 = x + 8.0F - this.amount;
    guiRenderer.getMatrices();
    guiRenderer.scissor(x + 6.0F, y + 2.0F, amount2 - 12.0F, 18.0F);
    if (stringForTextSettingView.isEmpty() && !listening) {
      String stringForString = this.textSettingView.getStringForString();
      if (stringForString == null || stringForString.isBlank()) {
        stringForString =
            this.textSettingView.getString().equals("Spotify Client ID")
                ? "Paste Spotify Client ID"
                : "Enter text...";
      }
      guiRenderer.textLiteral(
          stringForString, x + 8.0F, (y + 11.0F), 11.0F, guiTheme.primaryGetCount());
    } else {
      if (listening && this.primaryCount != this.count) {
        int intValue = Math.min(this.primaryCount, this.count);
        int intValue2 = Math.max(this.primaryCount, this.count);
        float floatValue6 =
            guiRenderer.matchesStateWithStringAmount(
                stringForTextSettingView.substring(0, intValue), 12.0F);
        float floatValue7 =
            guiRenderer.matchesStateWithStringAmount(
                stringForTextSettingView.substring(0, intValue2), 12.0F);
        guiRenderer.applyGuiRenderer(
            floatValue5 + floatValue6,
            y + 3.0F,
            floatValue7 - floatValue6,
            16.0F,
            1.0F,
            GuiColorMath.clamp(guiTheme.getAlpha(), 0.3F));
      }
      guiRenderer.textLiteral(
          stringForTextSettingView, floatValue5, (y + 11.0F), 12.0F, guiTheme.getRGBForGuiTheme());
      if (listening && System.nanoTime() / 400000000L % 2L == 0L) {
        guiRenderer.applyGuiRenderer(
            floatValue5 + floatValue4, y + 5.0F, 1.2F, 12.0F, 0.5F, guiTheme.computeCount());
      }
    }
    guiRenderer.getMatricesForBooleanValues();
  }

  @Override
  public boolean mouseClicked(float floatValue, float floatValue2, int intValue) {
    if (intValue == 0) {
      if (this.matchesAmountWithAmountAmount(floatValue, floatValue2)) {
        INSTANCE = this;
        String stringForTextSettingView = this.getStringForTextSettingView();
        float floatValue3 = floatValue - this.x - 8.0F + this.amount;
        GuiRenderer guiRenderer = GuiRenderer.getGuiRenderer();
        this.count = 0;
        while (this.count < stringForTextSettingView.length()) {
          int count2 = stringForTextSettingView.offsetByCodePoints(this.count, 1);
          float floatValue4 =
              (guiRenderer.matchesStateWithStringAmount(
                          stringForTextSettingView.substring(0, this.count), 12.0F)
                      + guiRenderer.matchesStateWithStringAmount(
                          stringForTextSettingView.substring(0, count2), 12.0F))
                  / 2.0F;
          if (floatValue3 < floatValue4) {
            break;
          }
          this.count = count2;
        }
        this.primaryCount = this.count;
        return true;
      }
    }
    return false;
  }

  private boolean canWindow(int key) {
    return GLFW.glfwGetKey(MinecraftClient.getInstance().getWindow().getHandle(), key) == 1;
  }

  private void insert(String text) {
    String stringForTextSettingView = this.getStringForTextSettingView();
    int intValue = Math.min(this.primaryCount, this.count);
    int intValue2 = Math.max(this.primaryCount, this.count);
    StringBuilder builder = new StringBuilder();
    int intValue3 =
        Math.max(
            0,
            this.textSettingView.getCount()
                - (stringForTextSettingView.length() - (intValue2 - intValue)));
    IntStream intStream = text.codePoints().filter(intValue4 -> !Character.isISOControl(intValue4));
    intStream.forEach(
        intValue5 -> {
          if (builder.length() + Character.charCount(intValue5) <= intValue3) {
            builder.appendCodePoint(intValue5);
          }
        });
    this.textSettingView.resetTertiaryEnabled(
        stringForTextSettingView.substring(0, intValue)
            + builder
            + stringForTextSettingView.substring(intValue2));
    this.count = intValue + builder.length();
    this.primaryCount = this.count;
  }

  @Override
  public boolean keyPressed(int intValue) {
    if (!this.isListening()) {
      return false;
    }
    String stringForTextSettingView = this.getStringForTextSettingView();
    this.count = Math.min(this.count, stringForTextSettingView.length());
    this.primaryCount = Math.min(this.primaryCount, stringForTextSettingView.length());
    boolean flag = this.canWindow(341) || this.canWindow(345);
    boolean flag2 = this.canWindow(340) || this.canWindow(344);
    Keyboard keyboard = MinecraftClient.getInstance().keyboard;
    if (flag && intValue == 65) {
      this.primaryCount = 0;
      this.count = stringForTextSettingView.length();
      return true;
    }
    if (!flag || intValue != 67 && intValue != 88) {
      if (flag && intValue == 86) {
        String clipboard = keyboard.getClipboard();
        this.insert(clipboard);
        return true;
      }
      switch (intValue) {
        case 256:
        case 257:
        case 335:
          resetINSTANCE();
          break;
        case 259:
          if (this.count == this.primaryCount && this.count > 0) {
            this.primaryCount = stringForTextSettingView.offsetByCodePoints(this.count, -1);
          }
          String text = "";
          this.insert(text);
          break;
        case 261:
          if (this.count == this.primaryCount && this.count < stringForTextSettingView.length()) {
            this.primaryCount = stringForTextSettingView.offsetByCodePoints(this.count, 1);
          }
          String text2 = "";
          this.insert(text2);
          break;
        case 262:
          this.count =
              !flag2 && this.primaryCount != this.count
                  ? Math.max(this.primaryCount, this.count)
                  : (this.count < stringForTextSettingView.length()
                      ? stringForTextSettingView.offsetByCodePoints(this.count, 1)
                      : stringForTextSettingView.length());
          if (!flag2) {
            this.primaryCount = this.count;
          }
          break;
        case 263:
          this.count =
              !flag2 && this.primaryCount != this.count
                  ? Math.min(this.primaryCount, this.count)
                  : (this.count > 0
                      ? stringForTextSettingView.offsetByCodePoints(this.count, -1)
                      : 0);
          if (!flag2) {
            this.primaryCount = this.count;
          }
          break;
        case 268:
          this.count = 0;
          if (!flag2) {
            this.primaryCount = this.count;
          }
          break;
        case 269:
          this.count = stringForTextSettingView.length();
          if (!flag2) {
            this.primaryCount = this.count;
          }
      }
      return true;
    } else {
      if (this.primaryCount != this.count) {
        keyboard.setClipboard(
            stringForTextSettingView.substring(
                Math.min(this.primaryCount, this.count), Math.max(this.primaryCount, this.count)));
        if (intValue == 88) {
          this.insert("");
        }
      }
      return true;
    }
  }

  @Override
  public boolean charTyped(int intValue) {
    if (!this.isListening()) {
      return false;
    }
    if (Character.isValidCodePoint(intValue) && !Character.isISOControl(intValue)) {
      String text = new String(Character.toChars(intValue));
      this.insert(text);
    }
    return true;
  }

  @Override
  public boolean isListening() {
    return INSTANCE == this && this.matchesState();
  }
}
