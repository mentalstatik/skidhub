package water.client.internal;

import java.util.LinkedHashMap;
import java.util.Map;

public class AdvancedChatHeadsOptions implements ChatHeadsOptions {
  public static final ChatHeadPosition renderPosition = ChatHeadPosition.BEFORE_NAME;
  public static final ChatSenderDetection senderDetection = ChatSenderDetection.UUID_AND_HEURISTIC;
  public Map<String, String> nameAliases = new LinkedHashMap<>();

  @Override
  public boolean drawShadow() {
    return true;
  }

  @Override
  public boolean smartHeuristics() {
    return true;
  }

  @Override
  public boolean detectNameAliases() {
    return true;
  }

  @Override
  public boolean offsetNonPlayerText() {
    return true;
  }

  @Override
  public ChatSenderDetection senderDetection() {
    return senderDetection;
  }

  @Override
  public ChatHeadPosition renderPosition() {
    return renderPosition;
  }

  @Override
  public void addNameAlias(String val$block, String text) {
    this.nameAliases.put(val$block, text);
  }

  @Override
  public Map<String, String> getNameAliases() {
    return this.nameAliases;
  }

  @Override
  public float threeDeeNess() {
    return 0.0F;
  }

  @Override
  public void setThreeDeeNess(float threeDeeNess2) {
    throw new UnsupportedOperationException();
  }

  @Override
  public boolean handleSystemMessages() {
    return true;
  }
}
