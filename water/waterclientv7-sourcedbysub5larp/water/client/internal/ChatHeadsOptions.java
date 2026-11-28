package water.client.internal;

import java.util.Map;

public interface ChatHeadsOptions {
  boolean drawShadow();

  boolean smartHeuristics();

  boolean detectNameAliases();

  boolean offsetNonPlayerText();

  ChatSenderDetection senderDetection();

  ChatHeadPosition renderPosition();

  void addNameAlias(String text, String text2);

  Map<String, String> getNameAliases();

  float threeDeeNess();

  void setThreeDeeNess(float threeDeeNess2);

  boolean handleSystemMessages();
}
