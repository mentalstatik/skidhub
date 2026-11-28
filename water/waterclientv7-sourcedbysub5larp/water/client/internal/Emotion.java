package water.client.internal;

public enum Emotion {
  WAVE("Помахать", 3.6F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float leftArmRoll = (float) Math.sin(floatValue * 12.0F) * 0.6F;
      emotionPose.leftArmPitch = -0.5F;
      emotionPose.leftArmRoll = leftArmRoll;
    }
  },
  JERK("Фапать", 3.0F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float floatValue2 = (float) Math.sin(floatValue * 16.0F) * 0.3F;
      emotionPose.leftArmPitch = -0.8F + floatValue2;
      emotionPose.bodyPitch = 0.1F * floatValue2;
    }
  },
  SHY("Стеснение", 3.4F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      emotionPose.headPitch = 0.3F;
      emotionPose.rightArmPitch = -0.5F;
      emotionPose.leftArmPitch = -0.5F;
    }
  },
  DANCE("Танец", 4.2F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float floatValue2 = (float) Math.sin(floatValue * 8.0F);
      emotionPose.bodyYaw = floatValue2 * 0.4F;
      emotionPose.rightArmPitch = floatValue2 * 0.6F;
      emotionPose.leftArmPitch = -floatValue2 * 0.6F;
    }
  },
  CLAP("Аплодисменты", 3.0F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float rightArmYaw = (float) Math.abs(Math.sin(floatValue * 14.0F)) * 0.4F;
      emotionPose.rightArmPitch = -0.8F;
      emotionPose.leftArmPitch = -0.8F;
      emotionPose.rightArmYaw = rightArmYaw;
      emotionPose.leftArmYaw = -rightArmYaw;
    }
  },
  BOW("Поклон", 4.2F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float bodyPitch = (float) Math.sin(floatValue * Math.PI) * 0.8F;
      emotionPose.bodyPitch = bodyPitch;
      emotionPose.headPitch = bodyPitch * 0.5F;
    }
  },
  FACEPALM("Фейспалм", 3.4F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      emotionPose.leftArmPitch = -1.6F;
      emotionPose.leftArmYaw = -0.3F;
      emotionPose.headPitch = 0.4F;
    }
  },
  POINT("Указать", 2.6F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      emotionPose.leftArmPitch = -1.4F;
    }
  },
  TWERK("Твёрк", 3.6F) {
    @Override
    public void apply(EmotionPose emotionPose, float floatValue) {
      float bodyYaw = (float) Math.abs(Math.sin(floatValue * 12.0F)) * 0.5F;
      emotionPose.bodyPitch = 0.4F;
      emotionPose.bodyYaw = bodyYaw;
    }
  };

  private final String displayName;
  private final float duration;

  Emotion(String displayName2, float duration2) {
    this.displayName = displayName2;
    this.duration = duration2;
  }

  public String displayName() {
    return this.displayName;
  }

  public float duration() {
    return this.duration;
  }

  public static String[] getStringArray() {
    Emotion[] emotionArray = values();
    String[] textArray = new String[emotionArray.length];
    for (int index = 0; index < emotionArray.length; index++) {
      Emotion emotion = emotionArray[index];
      textArray[index] = emotion.displayName;
    }
    return textArray;
  }

  public abstract void apply(EmotionPose emotionPose, float floatValue);
  // Please report this to the Vineflower issue tracker, at
  // https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the
  // rights to distribute it!)
}
