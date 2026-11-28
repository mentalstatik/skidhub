package water.client.internal;

public record EmotionState(
    String id,
    String name,
    String world,
    Emotion emotion,
    long startTime,
    float speed,
    boolean looping) {
  public EmotionState(String id2, long startTime2, float speed2, boolean looping2) {
    this(id2, id2, "", Emotion.WAVE, startTime2, speed2, looping2);
  }

  public String minecraftUsername() {
    return this.name;
  }

  public long startedAt() {
    return this.startTime;
  }

  public String id() {
    return this.id;
  }

  public String name() {
    return this.name;
  }

  public String world() {
    return this.world;
  }

  public Emotion emotion() {
    return this.emotion;
  }

  public long startTime() {
    return this.startTime;
  }

  public float speed() {
    return this.speed;
  }

  public boolean looping() {
    return this.looping;
  }
}
