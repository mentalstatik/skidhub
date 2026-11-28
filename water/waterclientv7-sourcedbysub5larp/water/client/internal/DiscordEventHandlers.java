package water.client.internal;

import com.sun.jna.Structure;
import java.util.Arrays;
import java.util.List;
import water.client.module.FeatureModule;

public class DiscordEventHandlers extends Structure {
  public DiscordDisconnectedCallback disconnected;
  public DiscordJoinRequestCallback joinRequest;
  public DiscordSpectateCallback spectateGame;
  public DiscordReadyCallback ready;
  public DiscordErrorCallback errored;
  public DiscordJoinGameCallback joinGame;

  @Override
  protected List<String> getFieldOrder() {
    DiscordImage.ensureInitialized();
    String[] textArray = new String[6];
    textArray[0] = "ready";
    textArray[1] = "disconnected";
    textArray[2] = "errored";
    textArray[3] = "joinGame";
    textArray[4] = "spectateGame";
    textArray[5] = "joinRequest";
    var list = Arrays.asList(textArray);
    FeatureModule.ensureInitialized();
    return list;
  }

  public static class Builder {
    private final DiscordEventHandlers discordEventHandlers = new DiscordEventHandlers();

    public DiscordEventHandlers getDiscordEventHandlers() {
      return this.discordEventHandlers;
    }

    public DiscordEventHandlers.Builder setReady(DiscordReadyCallback ready2) {
      this.discordEventHandlers.ready = ready2;
      return this;
    }

    public DiscordEventHandlers.Builder setDisconnected(DiscordDisconnectedCallback disconnected2) {
      this.discordEventHandlers.disconnected = disconnected2;
      return this;
    }

    public DiscordEventHandlers.Builder setErrored(DiscordErrorCallback errored2) {
      this.discordEventHandlers.errored = errored2;
      return this;
    }

    public DiscordEventHandlers.Builder setJoinGame(DiscordJoinGameCallback joinGame2) {
      this.discordEventHandlers.joinGame = joinGame2;
      return this;
    }

    public DiscordEventHandlers.Builder setJoinRequest(DiscordJoinRequestCallback joinRequest2) {
      this.discordEventHandlers.joinRequest = joinRequest2;
      return this;
    }

    public DiscordEventHandlers.Builder setSpectateGame(DiscordSpectateCallback spectateGame2) {
      this.discordEventHandlers.spectateGame = spectateGame2;
      return this;
    }
  }
}
