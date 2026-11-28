package water.client.internal;

public interface EmotionRenderAccess {
  float waterclient_getEmotionTime();

  void waterclient_setEmotion(Emotion emotion, float floatValue, float floatValue2);

  Emotion waterclient_getEmotion();

  float waterclient_getEmotionWeight();
}
