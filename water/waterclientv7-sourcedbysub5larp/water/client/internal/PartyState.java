package water.client.internal;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class PartyState {
  public static final PartyState INSTANCE = new PartyState(null, null, 10, Collections.emptyList());
  private final String string;
  private final String primaryString;
  private final int count;
  private final List<PartyMember> partyMembers;

  public PartyState(
      String string2, String primaryString2, int count2, List<PartyMember> partyMembers2) {
    this.string = string2;
    this.primaryString = primaryString2;
    this.count = count2;
    this.partyMembers = partyMembers2;
  }

  public String getString() {
    return this.string;
  }

  public int getCount() {
    return this.count;
  }

  public List<PartyMember> getPartyMembers() {
    return this.partyMembers;
  }

  public boolean matchesStateForPartyState() {
    return this.string != null;
  }

  public boolean matchesState() {
    return this.matchesStateForPartyState();
  }

  public String getPrimaryString() {
    return this.primaryString;
  }

  public boolean matchesString(String headAccessory) {
    PartyManager.ensureInitialized();
    if (this.primaryString != null && headAccessory != null) {
      if (this.primaryString.equalsIgnoreCase(headAccessory)) {
        return true;
      }
    }
    return false;
  }

  public static PartyState has(JsonObject jsonObject) {
    PartyManager.ensureInitialized();
    if (jsonObject != null
        && !jsonObject.isJsonNull()
        && jsonObject.has("name")
        && !jsonObject.get("name").isJsonNull()) {
      String asString = jsonObject.get("name").getAsString();
      String text = jsonObject.has("leader") ? jsonObject.get("leader").getAsString() : "";
      int intValue =
          jsonObject.has("max") && jsonObject.get("max").isJsonPrimitive()
              ? jsonObject.get("max").getAsInt()
              : 10;
      ArrayList arrayList = new ArrayList();
      if (jsonObject.has("members") && jsonObject.get("members").isJsonArray()) {
        for (JsonElement jsonElement : jsonObject.getAsJsonArray("members")) {
          if (jsonElement.isJsonObject()) {
            JsonObject asJsonObject = jsonElement.getAsJsonObject();
            String name = asJsonObject.has("name") ? asJsonObject.get("name").getAsString() : "?";
            boolean leader =
                asJsonObject.has("leader") && asJsonObject.get("leader").getAsBoolean();
            boolean online =
                asJsonObject.has("online") && asJsonObject.get("online").getAsBoolean();
            arrayList.add(new PartyMember(name, leader, online));
          }
        }
      }
      return new PartyState(asString, text, intValue, arrayList);
    } else {
      return INSTANCE;
    }
  }
}
