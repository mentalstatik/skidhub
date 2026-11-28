package water.client.internal;

import com.mojang.authlib.GameProfile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.stream.Stream;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.util.Formatting;
import water.client.legacy.LegacyModuleManager;
import water.client.legacy.module.PartyModule;
import water.client.module.FeatureModule;

public final class PartyCommand extends Command {
  public PartyCommand() {
    super("party", "Система Party: create / invite / info / kick / leave / disband.", "p");
  }

  @Override
  public void execute(String text, String[] textArray) {
    if (textArray.length == 0) {
      this.append();
    } else {
      switch (textArray[0].toLowerCase()) {
        case "create":
          String[] textArray2 = textArray;
          this.copyOfRange(textArray2);
          break;
        case "invite":
          String[] textArray3 = textArray;
          this.isEnabled(textArray3);
          break;
        case "leave":
          this.isEnabledForINSTANCE();
          break;
        case "disband":
          this.isEnabled();
          break;
        case "info":
          this.getPartyStateForINSTANCE();
          break;
        case "chat":
        case "c":
        case "msg":
          String[] textArray4 = textArray;
          this.copyOfRangeForINSTANCE(textArray4);
          break;
        case "kick":
          String[] textArray5 = textArray;
          this.isEnabledForINSTANCE(textArray5);
          break;
        case "accept":
          String[] textArray6 = textArray;
          this.isEnabled(textArray6, true);
          break;
        case "decline":
          String[] textArray7 = textArray;
          this.isEnabled(textArray7, false);
          break;
        default:
          this.append();
      }
    }
  }

  @Override
  public List<String> getLongDesc() {
    var list =
        Arrays.asList(
            "Система Party для друзей (до 10 человек).",
            "> party create <название>",
            "> party invite <ник>",
            "> party info",
            "> party chat <сообщение>",
            "> party kick <ник>",
            "> party leave",
            "> party disband");
    FeatureModule.ensureInitialized();
    return list;
  }

  @Override
  public Stream<String> tabComplete(String text, String[] textArray) {
    if (textArray.length == 1) {
      return Stream.of("create", "invite", "info", "chat", "kick", "leave", "disband")
          .filter(text2 -> text2.startsWith(textArray[0].toLowerCase()));
    }
    if (textArray.length == 2) {
      String text3 = textArray[0].toLowerCase();
      String text4 = textArray[1].toLowerCase();
      if (text3.equals("invite")) {
        return this.getSession().stream()
            .filter(value -> ((java.lang.String) value).toLowerCase().startsWith(text4));
      }
      if (text3.equals("kick")) {
        return this.getPartyState().stream()
            .filter(value2 -> ((java.lang.String) value2).toLowerCase().startsWith(text4));
      }
    }
    return Stream.empty();
  }

  private void isEnabled() {
    if (this.isEnabledAndINSTANCE()) {
      PartyManager.INSTANCE.primaryCanAddProperty();
    }
  }

  private List getPartyState() {
    ArrayList arrayList = new ArrayList();
    PartyState partyState = PartyManager.INSTANCE.getPartyState();
    for (PartyMember partyMember : partyState.getPartyMembers()) {
      if (!partyMember.leader()) {
        arrayList.add(partyMember.name());
      }
    }
    return arrayList;
  }

  private void isEnabled(String[] textArray, boolean flag) {
    if (textArray.length < 2) {
      this.applyChatUtils("Нет идентификатора приглашения.", Formatting.RED);
    } else {
      if (this.isEnabledAndINSTANCE()) {
        PartyManager.INSTANCE.respondInvite(textArray[1].trim(), flag);
      }
    }
  }

  private void isEnabled(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Использование: party invite <ник>", Formatting.RED);
    } else {
      String text = textArray[1].trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Укажите ник игрока.", Formatting.RED);
      } else {
        if (this.isEnabledAndINSTANCE()) {
          PartyManager.INSTANCE.inviteUser(text);
        }
      }
    }
  }

  private void copyOfRange(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Использование: party create <название>", Formatting.RED);
    } else {
      String text = String.join(" ", Arrays.copyOfRange(textArray, 1, textArray.length)).trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Укажите название Party.", Formatting.RED);
      } else {
        if (this.isEnabledAndINSTANCE()) {
          PartyManager.INSTANCE.create(text);
        }
      }
    }
  }

  private List getSession() {
    LinkedHashSet linkedHashSet = new LinkedHashSet();
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance.player != null && instance.player.networkHandler != null) {
      for (PlayerListEntry playerListEntry : instance.player.networkHandler.getPlayerList()) {
        GameProfile profile = playerListEntry.getProfile();
        if (profile != null && profile.name() != null) {
          linkedHashSet.add(profile.name());
        }
      }
    }
    linkedHashSet.addAll(ModuleLookup.emptyList());
    if (instance.getSession() != null && instance.getSession().getUsername() != null) {
      linkedHashSet.remove(instance.getSession().getUsername());
    }
    return new ArrayList(linkedHashSet);
  }

  private void isEnabledForINSTANCE() {
    if (this.isEnabledAndINSTANCE()) {
      PartyManager.INSTANCE.canAddPropertyForPartyManager();
    }
  }

  private void getPartyStateForINSTANCE() {
    PartyChat.applyChatUtils(PartyManager.INSTANCE.getPartyState());
  }

  private void copyOfRangeForINSTANCE(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Использование: party chat <сообщение>", Formatting.RED);
    } else {
      String text = String.join(" ", Arrays.copyOfRange(textArray, 1, textArray.length)).trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Введите сообщение.", Formatting.RED);
      } else {
        if (this.isEnabledAndINSTANCE()) {
          PartyManager.INSTANCE.sendChat(text);
        }
      }
    }
  }

  private void isEnabledForINSTANCE(String[] textArray) {
    if (textArray.length < 2) {
      this.applyChatUtils("Использование: party kick <ник>", Formatting.RED);
    } else {
      String text = textArray[1].trim();
      if (text.isEmpty()) {
        this.applyChatUtils("Укажите ник игрока.", Formatting.RED);
      } else {
        if (this.isEnabledAndINSTANCE()) {
          PartyManager.INSTANCE.kick(text);
        }
      }
    }
  }

  private boolean isEnabledAndINSTANCE() {
    if (PartyManager.INSTANCE.isEnabled()) {
      return true;
    }
    PartyModule instance = LegacyModuleManager.getINSTANCE().isInstance(PartyModule.class);
    if (instance != null && !instance.isEnabled()) {
      instance.getINSTANCEAndAllowEnable();
      this.applyChatUtils(
          "Модуль Party включён — подключаюсь к серверу. Повторите команду через пару секунд.",
          Formatting.YELLOW);
    } else {
      this.applyChatUtils("Нет связи с Party-сервером. Попробуйте позже.", Formatting.RED);
    }
    return false;
  }
}
