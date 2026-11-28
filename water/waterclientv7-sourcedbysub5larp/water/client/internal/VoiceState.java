package water.client.internal;

public class VoiceState {
  public static final VoiceState INSTANCE = new VoiceState();

  public void initialize() {}

  public void initializeForVoiceState() {}

  public void primaryInitialize() {}

  public String getString() {
    return null;
  }

  public void acceptActivationMode(VoiceState.ActivationMode activationMode) {}

  public void secondaryInitialize() {}

  public void acceptAmount(float floatValue) {}

  public void tertiaryInitialize() {}

  public void acceptAmountWithAmount(float floatValue) {}

  public void quaternaryInitialize() {}

  public void quinaryInitialize() {}

  public void acceptAmountForVoiceState(float floatValue) {}

  public void senaryInitialize() {}

  public void septenaryInitialize() {}

  public void acceptEnabled(boolean flag) {}

  public void octonaryInitialize() {}

  public enum ActivationMode {
    VOICE,
    PTT;
  }
}
