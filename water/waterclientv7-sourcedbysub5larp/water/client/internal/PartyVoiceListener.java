package water.client.internal;

@FunctionalInterface
public interface PartyVoiceListener {
  void acceptString(String text, int intValue, byte[] bytes);
}
