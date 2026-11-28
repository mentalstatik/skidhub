package water.client.internal;

public class FontWarmup {
  public static volatile boolean enabled = false;
  public static volatile boolean primaryEnabled = false;

  public static void isBlank() {
    String text =
        "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789"
            + " .,:;!?-_()[]{}<>/\\|@#$%^&*+=\"'`~";
    GuiResourceWarmup.ensureInitialized();
    String text2 = text + "АБВГДЕЁЖЗИЙКЛМНОПРСТУФХЦЧШЩЪЫЬЭЮЯабвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    String[] textArray =
        new String[] {
          "montserrat-medium",
          "montserrat-regular",
          "montserrat-semibold",
          "montserrat-bold",
          "sf",
          "sf-medium",
          "waterclient",
          "mainmenu"
        };
    for (int index = 0; index < 8; index++) {
      String id = textArray[index];
      try {
        Render2D.isBlank(id, text2, 8.0F);
      } catch (Throwable failure) {
      }
      try {
        Render2D.width(id, text2, 8.0F);
      } catch (Throwable failure2) {
      }
    }
  }

  public static void isBlankForFontWarmup() {
    GuiResourceWarmup.ensureInitialized();
    if (!enabled) {
      enabled = true;
      isBlank();
    }
  }
}
