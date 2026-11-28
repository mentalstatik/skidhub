package water.client.internal;

import java.io.BufferedReader;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.List;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;

@Environment(EnvType.CLIENT)
public class FriendManager {
  public static MinecraftClient instance = MinecraftClient.getInstance();
  public static final List<FriendEntry> FRIEND_ENTRYS = new ArrayList<>();
  public static final File FILE =
      new File(ClientBootstrap.INSTANCE.root + "\\configs", "friend.cfg");

  public static void getParent() {
    try {
      Path parent = FILE.toPath().getParent();
      FileAttribute[] fileAttributeArray = new FileAttribute[0];
      Files.createDirectories(parent, fileAttributeArray);
      if (!FILE.exists()) {
        FILE.createNewFile();
      } else {
        FRIEND_ENTRYS.clear();
        readFriends();
      }
    } catch (Exception failure) {
      failure.printStackTrace();
    }
  }

  public void isFriendForFRIEND_ENTRYS(String text) {
    String text2 = text == null ? "" : text.trim();
    if (!text2.isEmpty() && !this.isFriend(text2)) {
      FRIEND_ENTRYS.add(new FriendEntry(text2));
      this.updateFile();
    }
  }

  public FriendEntry getFriend(String text) {
    return FRIEND_ENTRYS.stream()
        .filter(friendEntry -> friendEntry.getString().equalsIgnoreCase(text))
        .findFirst()
        .get();
  }

  public boolean isFriend(String text) {
    return text != null
        && FRIEND_ENTRYS.stream()
            .anyMatch(friendEntry -> friendEntry.getString().equalsIgnoreCase(text));
  }

  public void remove(String text) {
    FRIEND_ENTRYS.removeIf(friendEntry -> friendEntry.getString().equalsIgnoreCase(text));
    this.updateFile();
  }

  public void clear() {
    FRIEND_ENTRYS.clear();
    this.updateFile();
  }

  public static List<FriendEntry> getFRIEND_ENTRYS() {
    return FRIEND_ENTRYS;
  }

  public static boolean getNearFriends(String text) {
    return instance.world.getPlayers().stream()
        .anyMatch(
            abstractClientPlayerEntity ->
                abstractClientPlayerEntity.getName().getString().equals(text));
  }

  public void updateFile() {
    try {
      StringBuilder builder = new StringBuilder();
      FRIEND_ENTRYS.forEach(friendEntry -> builder.append(friendEntry.getString()).append("\n"));
      Path path = FILE.toPath();
      String text = builder.toString();
      Charset UTF_8 = StandardCharsets.UTF_8;
      OpenOption[] openOptionArray = new OpenOption[0];
      Files.writeString(path, text, UTF_8, openOptionArray);
    } catch (Exception failure) {
      failure.printStackTrace();
    }
  }

  public static void readFriends() {
    String text;
    try (BufferedReader bufferedReader =
        new BufferedReader(
            new InputStreamReader(
                new DataInputStream(new FileInputStream(FILE.getAbsolutePath())),
                StandardCharsets.UTF_8))) {
      while ((text = bufferedReader.readLine()) != null) {
        String text2 = text.trim();
        if (!text2.isEmpty()
            && FRIEND_ENTRYS.stream()
                .noneMatch(friendEntry -> friendEntry.getString().equalsIgnoreCase(text2))) {
          FRIEND_ENTRYS.add(new FriendEntry(text2));
        }
      }
    } catch (Exception failure) {
      failure.printStackTrace();
    }
  }

  public static void ensureInitialized() {}
}
