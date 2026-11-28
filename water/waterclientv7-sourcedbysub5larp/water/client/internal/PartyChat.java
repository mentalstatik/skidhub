package water.client.internal;

public final class PartyChat {
  public static void applyChatUtils(PartyState partyState) {
    PartyManager.ensureInitialized();
    if (partyState != null && partyState.matchesState()) {
      ChatUtils.append(
          "Party: " + partyState.getString() + " (Leader: " + partyState.getPrimaryString() + ")");
    } else {
      ChatUtils.append("You are not in a party.");
    }
  }

  public static void applyChatUtils(String text, String text2, String text3) {
    ChatUtils.append("Invite from " + text + " to party " + text2 + " (ID: " + text3 + ")");
  }

  public static void applyChatUtils(String text, String text2) {
    ChatUtils.append("[" + text + "] " + text2);
  }

  public static void applyChatUtilsWithStringString(String text, String text2) {
    ChatUtils.append("<" + text + "> " + text2);
  }
}
