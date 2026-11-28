package dev.nova.client.module.balance;

import dev.nova.client.config.NovaSettings;
import dev.nova.client.module.balance.PlayerListBalanceText;
import dev.nova.client.render.NovaHud;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.runtime.ObjectMethods;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;

@Environment(value=EnvType.CLIENT)
public final class BalanceUpdater {
    private static final int L = 65280;
    private static final Pattern A = Pattern.compile("(?i)(\\$\\s*)?\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?");
    private static final Pattern H = Pattern.compile("(?i)(?:(?<=\\$)\\s*\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq]?|(?<![A-Za-z0-9_])\\d[\\d,.]*(?:\\.\\d+)?\\s*[kmbtq](?![A-Za-z0-9_]))");
    private static final Pattern G = Pattern.compile("(?i)^\\s*([A-Za-z0-9_]{2,16})\\s+has\\s+");
    private static final long J = 30L;
    private static final List<Snapshot> E;
    private static boolean K;
    private static boolean I;
    private static String D;
    private static String C;
    private static String B;
    private static long F;

    private BalanceUpdater() {
    }

    public static boolean B(String command) {
        if (A(command)) {
            I = NovaSettings.P(command);
            D = I ? F(command) : null;
            return true;
        }
        if (!NovaSettings.£() || !E(command)) return true;
        K = false;
        D();
        return false;
    }

    public static void A() {
        boolean bl;
        if (E.isEmpty()) {
            PlayerListBalanceText.updateFooter();
            return;
        }
        long l = System.currentTimeMillis();
        Iterator<Snapshot> iterator = E.iterator();
        while (bl = iterator.hasNext()) {
            Snapshot snapshot = iterator.next();
            long l2 = snapshot.component2();
            if (l < l2) continue;
            iterator.remove();
            String string = snapshot.component1();
            BalanceUpdater.G(string);
        }
        PlayerListBalanceText.updateFooter();
    }

    public static Text B(Text text, boolean bl) {
        String string;
        if (I) {
            Pattern pattern = H;
            string = NovaSettings.A(text.getString(), pattern);
        } else {
            string = null;
        }
        if (string != null) {
            I = false;
            String string2 = BalanceUpdater.B(text.getString(), string);
            String string3 = BalanceUpdater.I(text.getString());
            MutableText mutableText = BalanceUpdater.C(string3, string2);
            BalanceUpdater.A(string3, string2);
            D = null;
            BalanceUpdater.A((Text)mutableText);
            return mutableText;
        }
        MutableText mutableText = BalanceUpdater.A(text, bl);
        if (mutableText != null) {
            return mutableText;
        }
        if (!NovaSettings.\u00a3()) {
            return text;
        }
        if (!K && !BalanceUpdater.C(text.getString())) {
            return text;
        }
        K = false;
        String string4 = text.getString();
        Matcher matcher = A.matcher(string4);
        if (!matcher.find()) {
            BalanceUpdater.D();
            return BalanceUpdater.C();
        }
        String string5 = BalanceUpdater.B();
        String string6 = string4.substring(0, matcher.start()) + string5 + string4.substring(matcher.end());
        NovaHud.A(string5);
        return Text.literal((String)string6).fillStyle(text.getStyle());
    }

    private static MutableText A(Text text, String string, Pattern pattern) {
        String string2 = text.getString();
        Matcher matcher = pattern.matcher(string2);
        if (!matcher.find()) {
            return Text.literal((String)string2).fillStyle(text.getStyle());
        }
        int n = matcher.start();
        int n2 = matcher.end();
        MutableText mutableText = Text.empty().fillStyle(text.getStyle());
        Optional optional = text.visit((arg_0, arg_1) -> BalanceUpdater.A(new int[1], n, n2, mutableText, new boolean[1], string, arg_0, arg_1), Style.EMPTY);
        return mutableText;
    }

    private static boolean E(String string) {
        Locale locale = Locale.ROOT;
        String string2 = string.trim().toLowerCase(locale);
        boolean bl = string2.equals("bal") || string2.equals("balance") || string2.equals("money") || string2.startsWith("bal ") || string2.startsWith("balance ") || string2.startsWith("money ");
        return bl;
    }

    private static boolean A(String string) {
        String[] stringArray = string.trim().split("\\s+");
        if (stringArray.length < 2) {
            return false;
        }
        String string2 = stringArray[0].toLowerCase(Locale.ROOT);
        boolean bl = string2.equals("bal") || string2.equals("balance") || string2.equals("money");
        return bl;
    }

    private static boolean C(String string) {
        String string2 = string.toLowerCase(Locale.ROOT);
        boolean bl = (string2.contains("balance") || string2.contains("bal")) && A.matcher(string).find();
        return bl;
    }

    private static void D() {
        List<Snapshot> list = E;
        Snapshot snapshot = new Snapshot(BalanceUpdater.B(), System.currentTimeMillis() + 30L);
        boolean bl = list.add(snapshot);
    }

    private static void G(String string) {
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient.player == null) {
            return;
        }
        MutableText mutableText = BalanceUpdater.D(string);
        minecraftClient.player.sendMessage((Text)mutableText, false);
        minecraftClient.player.sendMessage((Text)mutableText, true);
    }

    private static MutableText C() {
        return BalanceUpdater.D(BalanceUpdater.B());
    }

    private static MutableText D(String string) {
        String string2 = string == null ? "0" : string.replace("$", "").trim();
        return Text.empty().append((Text)Text.literal((String)"You have ").withColor(0xFFFFFF)).append((Text)Text.literal((String)"$").withColor(65280)).append((Text)Text.literal((String)(" " + string2)).withColor(0xFFFFFF));
    }

    private static String E() {
        String string;
        String string2 = NovaSettings.l();
        if (string2 == null || string2.isBlank()) {
            string2 = NovaSettings.\u0123();
        }
        String string3 = (string = string2.trim()).startsWith("$") ? string.substring(1).trim() : string;
        return "$ " + string3;
    }

    private static String F(String string) {
        String[] stringArray = string == null ? new String[]{} : string.trim().split("\\s+");
        String string2 = stringArray.length < 2 ? null : stringArray[1].toLowerCase(Locale.ROOT);
        return string2;
    }

    private static String I(String string) {
        Matcher matcher;
        if (string == null) {
            string = "";
        }
        if ((matcher = G.matcher(string)).find()) {
            return matcher.group(1);
        }
        String string2 = D == null || D.isBlank() ? "Player" : D;
        return string2;
    }

    private static MutableText C(String string, String string2) {
        return Text.empty().append((Text)Text.literal((String)string).withColor(0xFFFFFF)).append((Text)Text.literal((String)" has ").withColor(0xFFFFFF)).append((Text)Text.literal((String)"$").withColor(65280)).append((Text)Text.literal((String)(" " + string2)).withColor(0xFFFFFF));
    }

    private static void A(Text text) {
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient != null && minecraftClient.player != null) {
            minecraftClient.player.sendMessage(text, true);
        }
    }

    private static void A(String string, String string2) {
        String string3 = string == null ? null : string.trim().toLowerCase(Locale.ROOT);
        C = string3;
        String string4 = string2 == null ? null : string2.replace("$", "").trim();
        B = string4;
        F = System.currentTimeMillis() + 5000L;
    }

    private static MutableText A(Text text, boolean bl) {
        Matcher matcher;
        block6: {
            block5: {
                if (!bl || text == null || C == null || B == null) {
                    return null;
                }
                if (System.currentTimeMillis() > F) {
                    C = null;
                    B = null;
                    F = 0L;
                    return null;
                }
                Pattern pattern = G;
                String string = text.getString();
                String string2 = string == null ? "" : string;
                matcher = pattern.matcher(string2);
                if (!matcher.find()) break block5;
                String string3 = C;
                if (matcher.group(1).equalsIgnoreCase(string3) && H.matcher(string).find()) break block6;
            }
            return null;
        }
        String string = B;
        return BalanceUpdater.C(matcher.group(1), string);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String B(String string, String string2) {
        try {
            Matcher matcher = H.matcher(string);
            if (!matcher.find()) return string2.replace("$", "").trim();
            if (D == null) {
                return string2.replace("$", "").trim();
            }
            Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(NovaSettings.class, "BAL_UPDATER_PAYMENTS");
            field.setAccessible(true);
            Object object = field.get(null);
            if (!(object instanceof Map)) {
                return string2.replace("$", "").trim();
            }
            Object v = ((Map)object).get(D);
            if (v instanceof String) return BalanceUpdater.A(BalanceUpdater.H(matcher.group()).add(BalanceUpdater.H((String)v)));
            return string2.replace("$", "").trim();
        }
        catch (Exception exception) {
            return string2.replace("$", "").trim();
        }
    }

    private static BigDecimal H(String string) {
        char c;
        if (string == null || string.isBlank()) {
            return BigDecimal.ZERO;
        }
        String string2 = string.replace("$", "").replace(",", "").replace(" ", "").trim();
        BigDecimal bigDecimal = BigDecimal.ONE;
        if (!(string2.isEmpty() || (c = Character.toUpperCase(string2.charAt(string2.length() - 1))) != 'K' && c != 'M' && c != 'B' && c != 'T' && c != 'Q')) {
            BigDecimal bigDecimal2;
            String string3 = c == 'K' ? "1000" : (c == 'M' ? "1000000" : (c == 'B' ? "1000000000" : (c == 'T' ? "1000000000000" : "1000000000000000")));
            bigDecimal = bigDecimal2 = new BigDecimal(string3);
            string2 = string2.substring(0, string2.length() - 1);
        }
        try {
            BigDecimal bigDecimal3 = new BigDecimal(string2);
            BigDecimal bigDecimal4 = bigDecimal3.multiply(bigDecimal);
            return bigDecimal4;
        }
        catch (NumberFormatException numberFormatException) {
            return BigDecimal.ZERO;
        }
    }

    private static String B(BigDecimal bigDecimal) {
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        String string = bigDecimal.max(BigDecimal.ZERO).setScale(2, roundingMode).stripTrailingZeros().toPlainString();
        int n = string.indexOf(46);
        String string2 = n < 0 ? string : string.substring(0, n);
        String string3 = n < 0 ? "" : string.substring(n);
        StringBuilder stringBuilder = new StringBuilder(string2);
        for (int i = stringBuilder.length() - 3; i > 0; i += -3) {
            StringBuilder stringBuilder2 = stringBuilder.insert(i, (char)44);
        }
        return String.valueOf(stringBuilder) + string3;
    }

    private static String A(BigDecimal bigDecimal) {
        int n;
        int n2;
        int n3;
        String[] stringArray = new String[]{"", "K", "M", "B", "T", "Q"};
        BigDecimal bigDecimal2 = bigDecimal == null ? BigDecimal.ZERO : bigDecimal.max(BigDecimal.ZERO);
        BigDecimal bigDecimal3 = bigDecimal2;
        BigDecimal bigDecimal4 = new BigDecimal("1000");
        for (n3 = 0; (n2 = bigDecimal3.compareTo(bigDecimal4)) >= 0 && n3 < (n = stringArray.length - 1); ++n3) {
            BigDecimal bigDecimal5;
            RoundingMode roundingMode = RoundingMode.DOWN;
            bigDecimal3 = bigDecimal5 = bigDecimal3.divide(bigDecimal4, 8, roundingMode);
        }
        String string = stringArray[n3];
        return bigDecimal3.setScale(1, RoundingMode.DOWN).stripTrailingZeros().toPlainString() + string;
    }

    private static String B() {
        return NovaSettings.L();
    }

    private static /* synthetic */ Optional A(int[] nArray, int n, int n2, MutableText mutableText, boolean[] blArray, String string, Style style, String string2) {
        int n3 = nArray[0];
        int n4 = n3 + string2.length();
        if (n4 <= n || n3 >= n2) {
            MutableText mutableText2 = mutableText.append((Text)Text.literal((String)string2).fillStyle(style));
        } else {
            int n5;
            int n6 = Math.max(0, n - n3);
            if (n6 > 0) {
                MutableText mutableText3 = mutableText.append((Text)Text.literal((String)string2.substring(0, n6)).fillStyle(style));
            }
            if (!blArray[0]) {
                MutableText mutableText4 = mutableText.append((Text)Text.literal((String)string).fillStyle(style));
                blArray[0] = true;
            }
            if ((n5 = Math.max(0, n2 - n3)) < string2.length()) {
                MutableText mutableText5 = mutableText.append((Text)Text.literal((String)string2.substring(n5)).fillStyle(style));
            }
        }
        nArray[0] = n4;
        return Optional.empty();
    }

    static {
        ArrayList<Snapshot> arrayList = new ArrayList<Snapshot>();
        E = arrayList;
    }

    private static final class Snapshot {
      private final String component1;
      private final long component2;

      private Snapshot(String component1, long component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public String component1() { return this.component1; }

      public long component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != Snapshot.class) return false;
         Snapshot other = (Snapshot) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && this.component2 == other.component2;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + Long.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("Snapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

    }
}

