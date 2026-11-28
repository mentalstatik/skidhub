package water.client.internal;

import java.util.EnumSet;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayNetworkHandler;
import net.minecraft.client.network.ServerInfo;
import water.client.legacy.LegacyModule;
import water.client.legacy.module.NotificationsModule;

public final class ServerModulePolicy {
  private static final long h = 2500L;

  private ServerModulePolicy() {}

  public static void isPrimaryEnabled(String text) {
    NotificationsModule.isPrimaryEnabled(text, h);
  }

  public static EnumSet<SupportedServer> getCurrentServerEntry() {
    var enumSet = EnumSet.noneOf(SupportedServer.class);
    MinecraftClient instance = MinecraftClient.getInstance();
    if (instance == null) {
      return enumSet;
    }
    String text = "";
    String text2 = "";
    ClientPlayNetworkHandler networkHandler = instance.getNetworkHandler();
    if (networkHandler != null) {
      ServerInfo serverInfo = networkHandler.getServerInfo();
      if (serverInfo != null && serverInfo.address != null) {
        text = serverInfo.address;
      }
      String brand = networkHandler.getBrand();
      text2 = getAppend(brand);
    }
    if (text.isEmpty()
        && instance.getCurrentServerEntry() != null
        && instance.getCurrentServerEntry().address != null) {
      text = instance.getCurrentServerEntry().address;
    }
    String text3 = text.toLowerCase().trim();
    String text4 = getAppend(text3);
    if (text3.isEmpty() && text2.isEmpty()) {
      return enumSet;
    }
    for (SupportedServer supportedServer : SupportedServer.values()) {
      if (supportedServer.matches(text3, text4, text2)) {
        enumSet.add(supportedServer);
      }
    }
    return enumSet;
  }

  private static String getAppend(String text) {
    if (text == null) {
      return "";
    }
    StringBuilder builder = new StringBuilder(text.length());
    for (int index = 0; index < text.length(); index++) {
      char character = Character.toLowerCase(text.charAt(index));
      if (character >= 'a' && character <= 'z') {
        builder.append(character);
      }
    }
    return builder.toString();
  }

  public static boolean canCurrentServerEntry(LegacyModule legacyModule) {
    return computeGetClass(legacyModule, getCurrentServerEntry()) != null;
  }

  public static boolean canClass(LegacyModule legacyModule, EnumSet<SupportedServer> enumSet) {
    if (legacyModule == null) {
      return false;
    }
    ServerRestriction annotation = legacyModule.getClass().getAnnotation(ServerRestriction.class);
    if (annotation != null
        && annotation.mode() == ServerRestriction.Rule.HIDE
        && annotation.servers().length != 0) {
      for (SupportedServer supportedServer : annotation.servers()) {
        if (enumSet.contains(supportedServer)) {
          return true;
        }
      }
      return false;
    } else {
      return false;
    }
  }

  public static String computeGetClass(
      LegacyModule legacyModule, EnumSet<SupportedServer> enumSet) {
    if (legacyModule == null) {
      return null;
    }
    if (ServerFeatureBlocklist.canClass(legacyModule)) {
      return legacyModule.getString() + " заблокирован сервером";
    }
    ServerRestriction annotation = legacyModule.getClass().getAnnotation(ServerRestriction.class);
    if (annotation != null && annotation.servers().length != 0) {
      if (annotation.mode() == ServerRestriction.Rule.HIDE) {
        for (SupportedServer supportedServer : annotation.servers()) {
          if (enumSet.contains(supportedServer)) {
            return legacyModule.getString() + " недоступен на " + supportedServer.display();
          }
        }
        return null;
      } else if (annotation.mode() == ServerRestriction.Rule.ONLY) {
        for (SupportedServer supportedServer2 : annotation.servers()) {
          if (enumSet.contains(supportedServer2)) {
            return null;
          }
        }
        String string = legacyModule.getString();
        SupportedServer[] supportedServerArray = annotation.servers();
        return "Модуль "
            + string
            + " предназначен только для сервера: "
            + getAppend(supportedServerArray);
      } else {
        for (SupportedServer supportedServer3 : annotation.servers()) {
          if (enumSet.contains(supportedServer3)) {
            return legacyModule.getString() + " запрещён на " + supportedServer3.display();
          }
        }
        return null;
      }
    } else {
      return null;
    }
  }

  private static String getAppend(SupportedServer[] supportedServerArray) {
    StringBuilder builder = new StringBuilder();
    for (int index = 0; index < supportedServerArray.length; index++) {
      if (index > 0) {
        builder.append(", ");
      }
      builder.append(supportedServerArray[index].display());
    }
    return builder.toString();
  }

  public static boolean canClassWithLegacyModuleEnumSet(
      LegacyModule legacyModule, EnumSet<SupportedServer> enumSet) {
    return computeGetClass(legacyModule, enumSet) != null;
  }

  public static void ensureInitialized() {}
}
