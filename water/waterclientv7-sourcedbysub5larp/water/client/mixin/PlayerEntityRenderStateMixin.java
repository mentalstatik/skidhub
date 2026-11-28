package water.client.mixin;

import net.minecraft.client.render.entity.state.PlayerEntityRenderState;
import org.spongepowered.asm.mixin.Unique;
import water.client.internal.Emotion;
import water.client.internal.EmotionRenderAccess;

@org.spongepowered.asm.mixin.Mixin(PlayerEntityRenderState.class)
public abstract class PlayerEntityRenderStateMixin implements EmotionRenderAccess {
  @Unique private Emotion waterclient_emotion;
  @Unique private float waterclient_emotionTime;
  @Unique private float waterclient_emotionWeight;

  @Override
  public Emotion waterclient_getEmotion() {
    return this.waterclient_emotion;
  }

  @Override
  public float waterclient_getEmotionTime() {
    return this.waterclient_emotionTime;
  }

  @Override
  public float waterclient_getEmotionWeight() {
    return this.waterclient_emotionWeight;
  }

  @Override
  public void waterclient_setEmotion(
      Emotion waterclient_emotion2,
      float waterclient_emotionTime2,
      float waterclient_emotionWeight2) {
    this.waterclient_emotion = waterclient_emotion2;
    this.waterclient_emotionTime = waterclient_emotionTime2;
    this.waterclient_emotionWeight = waterclient_emotionWeight2;
  }
}
