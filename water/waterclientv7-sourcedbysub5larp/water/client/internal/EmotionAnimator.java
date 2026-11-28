package water.client.internal;

public class EmotionAnimator {
  private static Emotion emotion;
  private static boolean enabled = false;
  private static float amount = 1.0F;
  private static boolean primaryEnabled = false;
  private static float primaryAmount = 0.0F;

  public static void updateEmotion(Emotion emotion2) {
    emotion = emotion2;
    enabled = true;
    primaryAmount = 0.0F;
  }

  public static void resetEnabledForEmotionAnimator() {
    enabled = false;
    Object value = null;
    emotion = (Emotion) value;
    primaryAmount = 0.0F;
  }

  public static void resetEnabled() {
    resetEnabledForEmotionAnimator();
  }

  public static void initialize() {}

  public static void initializeForEmotionAnimator() {}

  public static void setAmount(float amount2) {
    amount = amount2;
  }

  public static void setPrimaryEnabled(boolean primaryEnabled2) {
    primaryEnabled = primaryEnabled2;
  }

  public static void primaryInitialize() {}

  public static boolean isEnabled() {
    return enabled;
  }

  public static Emotion getEmotion() {
    return emotion;
  }

  public static Emotion getEmotionForEmotion() {
    return emotion;
  }

  public static float getPrimaryAmount() {
    return primaryAmount;
  }

  public static void secondaryInitialize() {}

  public static void tertiaryInitialize() {}

  public static void quaternaryInitialize() {}

  public static void quinaryInitialize() {}

  static {
    Object value = null;
    emotion = (Emotion) value;
  }
}
