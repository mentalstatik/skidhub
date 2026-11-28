package water.client.internal;

public record LyricLine(long timestampMs, String text) implements Comparable<LyricLine> {
  public int compareTo(LyricLine lyricLine) {
    return Long.compare(this.timestampMs, lyricLine.timestampMs);
  }

  public long timestampMs() {
    return this.timestampMs;
  }

  public String text() {
    return this.text;
  }
}
