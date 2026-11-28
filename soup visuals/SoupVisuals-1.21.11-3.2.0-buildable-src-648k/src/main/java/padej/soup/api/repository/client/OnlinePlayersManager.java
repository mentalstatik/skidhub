package padej.soup.api.repository.client;

import java.util.ArrayList;
import java.util.List;

public class OnlinePlayersManager {
    public static List<String> getOnlinePlayers() {
        return new ArrayList<>();
    }

    public static boolean isPlayerOnline(String nickname) {
        return false;
    }

    public static int getOnlineCount() {
        return 0;
    }

    public static String getPlayerRole(String nickname) {
        return "user";
    }
}

