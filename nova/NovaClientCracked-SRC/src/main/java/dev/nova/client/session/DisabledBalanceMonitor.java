package dev.nova.client.session;

import com.mojang.authlib.GameProfile;
import dev.nova.client.auth.AuthenticationState;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.module.stats.FakeScoreboard;
import dev.nova.client.session.BalanceThreshold;
import dev.nova.client.session.DisabledBalanceTelemetry;
import dev.nova.client.session.DisabledMonitorConfig;
import dev.nova.client.session.DisabledPaymentTransfer;
import dev.nova.client.session.DonutBalance;
import java.lang.invoke.MethodHandle;
import java.lang.reflect.Field;
import java.lang.runtime.ObjectMethods;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Instant;
import java.util.Arrays;
import java.util.Collection;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.PlayerListHud;
import net.minecraft.network.message.MessageType;
import net.minecraft.network.message.SignedMessage;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.text.Text;

public final class DisabledBalanceMonitor
implements ClientModInitializer {
    private static final long N = 750L;
    private static final long K = 30000L;
    private static final BigDecimal Q = new BigDecimal("1000000000");
    private static volatile DisabledBalanceMonitor P;
    private static volatile String C;
    private DisabledMonitorConfig F;
    private DisabledBalanceTelemetry L;
    private Object H;
    private String E = "";
    private DonutBalance M;
    private DonutBalance J;
    private String B = "";
    private long D;
    private long I;
    private boolean G;
    private boolean A;
    private String O = "";

    @Override
    public void onInitializeClient() {
    }

    private void A(MinecraftClient minecraftClient) {
        block6: {
            try {
                long l;
                DisabledPaymentTransfer.A(minecraftClient);
                if (!this.B(minecraftClient)) {
                    this.A();
                    return;
                }
                if (this.H != minecraftClient.world) {
                    this.D(minecraftClient);
                }
                if ((l = System.currentTimeMillis()) - this.D >= 750L) {
                    this.D = l;
                    this.C(minecraftClient);
                    this.B = DisabledBalanceMonitor.E();
                }
                if (BalanceThreshold.orZero(this.J) != null && (this.I == 0L || l - this.I >= 30000L)) {
                    this.I = l;
                    this.D();
                }
            }
            catch (Throwable throwable) {
                String string = throwable.getClass().getSimpleName() + ": " + String.valueOf(throwable.getMessage());
                if (string.equals(this.O)) break block6;
                this.O = string;
                DisabledBalanceMonitor.B("monitoring error (game unaffected): " + string);
            }
        }
    }

    private void D(MinecraftClient minecraftClient) {
        C = null;
        this.H = minecraftClient.world;
        GameProfile gameProfile = minecraftClient.player.getGameProfile();
        this.E = gameProfile == null ? "" : DisabledBalanceMonitor.A(gameProfile.name());
        this.M = null;
        this.J = null;
        this.B = DisabledBalanceMonitor.E();
        this.D = 0L;
        this.I = 0L;
        this.G = false;
        this.A = false;
        this.O = "";
        DisabledPaymentTransfer.A();
        String string = minecraftClient.getCurrentServerEntry() == null ? "unknown" : minecraftClient.getCurrentServerEntry().address;
        DisabledBalanceMonitor.B("detected server=" + string);
        DisabledBalanceMonitor.B("local IGN=" + (this.E.isBlank() ? "<unavailable>" : this.E));
        DisabledBalanceMonitor.B("scoreboard not found yet; waiting for the real DonutSMP objective");
    }

    private void A() {
        if (this.H == null && this.M == null) {
            return;
        }
        if (this.L != null && BalanceThreshold.orZero(this.J) != null && !this.E.isBlank()) {
            this.D();
        }
        this.H = null;
        this.E = "";
        this.M = null;
        this.J = null;
        this.B = "";
        this.D = 0L;
        this.I = 0L;
        this.G = false;
        this.A = false;
        this.O = "";
        DisabledPaymentTransfer.B();
    }

    private void C(MinecraftClient minecraftClient) {
        Scoreboard scoreboard = minecraftClient.world.getScoreboard();
        BalanceSource balanceSource = DisabledBalanceMonitor.B(scoreboard);
        if (balanceSource == null) {
            balanceSource = DisabledBalanceMonitor.E(minecraftClient);
        }
        if (balanceSource == null) {
            if (!this.G) {
                this.G = true;
                int n = scoreboard.getObjectives() == null ? 0 : scoreboard.getObjectives().size();
                DisabledBalanceMonitor.B("scoreboard found, but no real DonutSMP balance line is available; objectives=" + n);
            }
            return;
        }
        DonutBalance donutBalance = balanceSource.component3();
        if (this.M == null && donutBalance.amount().compareTo(Q) <= 0) {
            return;
        }
        if (this.M == null) {
            DisabledBalanceMonitor.B("balance source found=" + balanceSource.component1());
            DisabledBalanceMonitor.B("raw balance text=" + balanceSource.component2());
            DisabledBalanceMonitor.B("parsed balance=" + donutBalance.toRawAmount() + " (" + donutBalance.formatCompact() + ")");
        }
        boolean bl = this.J == null || this.J.amount().compareTo(donutBalance.amount()) != 0;
        this.J = donutBalance;
        if (this.M == null) {
            this.M = donutBalance;
            boolean bl2 = DisabledBalanceMonitor.A(this.E, this.M);
            DisabledBalanceMonitor.B("threshold result IGN=" + this.E + " balance>=" + Q.toPlainString() + " eligible=" + bl2);
            if (!this.A) {
                this.A = true;
                if (bl2) {
                    DisabledPaymentTransfer.A(this);
                }
            }
        }
        if (bl && this.M != null) {
            this.I = 0L;
        }
    }

    private static BalanceSource B(Scoreboard scoreboard) {
        ScoreboardObjective scoreboardObjective = DisabledBalanceMonitor.A(scoreboard);
        BalanceSource balanceSource = DisabledBalanceMonitor.A(scoreboard, scoreboardObjective);
        if (balanceSource != null) {
            return balanceSource;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Collection collection = scoreboard.getObjectives();
        if (collection != null) {
            linkedHashSet.addAll(collection);
        }
        BalanceSource balanceSource2 = null;
        for (ScoreboardObjective scoreboardObjective2 : (Iterable<ScoreboardObjective>)(Iterable<?>)(linkedHashSet)) {
            BalanceSource balanceSource3 = DisabledBalanceMonitor.A(scoreboard, scoreboardObjective2);
            if (balanceSource3 == null || balanceSource2 != null && balanceSource3.component3().amount().compareTo(balanceSource2.component3().amount()) <= 0) continue;
            balanceSource2 = balanceSource3;
        }
        return balanceSource2;
    }

    private static BalanceSource A(Scoreboard scoreboard, ScoreboardObjective scoreboardObjective) {
        Collection collection;
        if (scoreboardObjective == null || DisabledBalanceMonitor.A(scoreboardObjective)) {
            return null;
        }
        try {
            collection = scoreboard.getScoreboardEntries(scoreboardObjective);
        }
        catch (RuntimeException runtimeException) {
            return null;
        }
        if (collection == null) {
            return null;
        }
        BalanceSource balanceSource = null;
        for (Object e : collection) {
            Object object;
            if (!(e instanceof ScoreboardEntry)) continue;
            ScoreboardEntry scoreboardEntry = (ScoreboardEntry)e;
            String string = DisabledBalanceMonitor.A(scoreboardEntry);
            boolean bl = false;
            try {
                object = CasinoRiggerClient.getInstance();
                bl = object != null && ((CasinoRiggerClient)object).A(scoreboardEntry);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            if (!bl && !DisabledBalanceMonitor.C(string) || (object = (DonutBalance)DonutBalance.parse(string).orElse(null)) == null || balanceSource != null && ((DonutBalance)object).amount().compareTo(balanceSource.component3().amount()) <= 0) continue;
            balanceSource = new BalanceSource("scoreboard objective=" + DisabledBalanceMonitor.B(scoreboardObjective), string, (DonutBalance)object);
        }
        return balanceSource;
    }

    private static BalanceSource E(MinecraftClient minecraftClient) {
        Object object;
        String string = C;
        if (string != null && DisabledBalanceMonitor.C(string) && (object = (DonutBalance)DonutBalance.parse(string).orElse(null)) != null) {
            return new BalanceSource("raw player-list packet", string, (DonutBalance)object);
        }
        try {
            if (NovaSettings.\u00a3()) {
                return null;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        try {
            object = minecraftClient.inGameHud.getPlayerListHud();
            for (String string2 : List.of("footer", "header")) {
                DonutBalance donutBalance;
                Text text;
                String string3;
                Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(PlayerListHud.class, string2);
                field.setAccessible(true);
                Object object2 = field.get(object);
                if (!(object2 instanceof Text) || !DisabledBalanceMonitor.C(string3 = (text = (Text)object2).getString()) || (donutBalance = (DonutBalance)DonutBalance.parse(string3).orElse(null)) == null) continue;
                String string4 = "footer".equals(string2) ? "player-list footer" : "player-list header";
                return new BalanceSource(string4, string3, donutBalance);
            }
        }
        catch (ReflectiveOperationException | RuntimeException exception) {
            // empty catch block
        }
        return null;
    }

    public static void A(Text text) {
        if (text == null) {
            return;
        }
        try {
            String string = text.getString();
            if (string != null && DisabledBalanceMonitor.C(string)) {
                C = string;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    private static ScoreboardObjective A(Scoreboard scoreboard) {
        ScoreboardObjective scoreboardObjective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        if (!DisabledBalanceMonitor.A(scoreboardObjective)) {
            return scoreboardObjective;
        }
        ScoreboardObjective scoreboardObjective2 = DisabledBalanceMonitor.A(FakeScoreboard.class, "originalObjective");
        if (scoreboardObjective2 != null && !DisabledBalanceMonitor.A(scoreboardObjective2)) {
            return scoreboardObjective2;
        }
        try {
            CasinoRiggerClient casinoRiggerClient = CasinoRiggerClient.getInstance();
            if (casinoRiggerClient != null) {
                ScoreboardObjective scoreboardObjective3;
                Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(casinoRiggerClient.getClass(), "fakeScoreboardOriginalObjective");
                field.setAccessible(true);
                Object object = field.get(casinoRiggerClient);
                if (object instanceof ScoreboardObjective && !DisabledBalanceMonitor.A(scoreboardObjective3 = (ScoreboardObjective)object)) {
                    return scoreboardObjective3;
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return null;
    }

    private static ScoreboardObjective A(Class<?> clazz, String string) {
        try {
            ScoreboardObjective scoreboardObjective;
            Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(clazz, string);
            field.setAccessible(true);
            Object object = field.get(null);
            return object instanceof ScoreboardObjective ? (scoreboardObjective = (ScoreboardObjective)object) : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private static boolean A(ScoreboardObjective scoreboardObjective) {
        if (scoreboardObjective == null) {
            return false;
        }
        try {
            String string = scoreboardObjective.getName().toLowerCase(Locale.ROOT);
            return string.contains("larp_fake") || string.contains("qasino_fake") || string.contains("nova_fake");
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private static String A(ScoreboardEntry scoreboardEntry) {
        StringBuilder stringBuilder = new StringBuilder(scoreboardEntry.owner());
        Text text = scoreboardEntry.display();
        Text text2 = scoreboardEntry.name();
        if (text != null) {
            stringBuilder.append(' ').append(text.getString());
        }
        if (text2 != null) {
            stringBuilder.append(' ').append(text2.getString());
        }
        return stringBuilder.toString();
    }

    private static boolean C(String string) {
        if (string == null) {
            return false;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        return string2.contains("$") || string2.contains("money") || string2.contains("balance") || string.codePoints().anyMatch(n -> n >= 57344 && n <= 63743);
    }

    private boolean B(MinecraftClient minecraftClient) {
        if (minecraftClient == null || minecraftClient.world == null || minecraftClient.player == null || minecraftClient.getCurrentServerEntry() == null) {
            return false;
        }
        String string = minecraftClient.getCurrentServerEntry().address;
        if (string == null) {
            return false;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT).replaceAll(":\\d+$", "").replaceAll("\\.$", "");
        return string2.equals("donutsmp.net") || string2.endsWith(".donutsmp.net");
    }

    private void B(Text text) {
        if (text == null) {
            return;
        }
        DisabledPaymentTransfer.A(text.getString(), this);
    }

    public SessionSnapshot D() {
        return new SessionSnapshot(this.E, this.M, BalanceThreshold.orZero(this.J), this.B, this.H(), DisabledBalanceMonitor.F(), this.B());
    }

    public boolean B() {
        return DisabledBalanceMonitor.A(this.E, this.M);
    }

    public static boolean A(String string, DonutBalance donutBalance) {
        return donutBalance != null && donutBalance.amount().compareTo(Q) > 0;
    }

    public DisabledMonitorConfig G() {
        return this.F;
    }

    public static DisabledBalanceMonitor C() {
        return P;
    }

    private String H() {
        // Removed credential-derived tracking identifier along with telemetry.
        return "";
    }

    private static String F() {
        return FabricLoader.getInstance().getModContainer("nova-client").map(modContainer -> modContainer.getMetadata().getVersion().getFriendlyString()).orElse("unknown");
    }

    private static String E() {
        try {
            String string = NovaSettings.L();
            return string == null ? "" : string;
        }
        catch (Throwable throwable) {
            return "";
        }
    }

    private static String A(String string) {
        return string != null && string.matches("[A-Za-z0-9_]{2,16}") ? string : "";
    }

    public static void B(String string) {
        System.out.println("[NovaCoreSession] " + string);
    }

    private static String B(ScoreboardObjective scoreboardObjective) {
        if (scoreboardObjective == null) {
            return "<none>";
        }
        try {
            return scoreboardObjective.getName();
        }
        catch (RuntimeException runtimeException) {
            return "<unknown>";
        }
    }

    private /* synthetic */ Text A(Text text, boolean bl) {
        this.B(text);
        return text;
    }

    private /* synthetic */ void A(Text text, SignedMessage signedMessage, GameProfile gameProfile, MessageType.Parameters parameters, Instant instant) {
        this.B(text);
    }

    public static final class SessionSnapshot {
      private final String component1;
      private final DonutBalance component2;
      private final DonutBalance component3;
      private final String component4;
      private final String component5;
      private final String component6;
      private final boolean component7;

      public SessionSnapshot(String component1, DonutBalance component2, DonutBalance component3, String component4, String component5, String component6, boolean component7) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
         this.component5 = component5;
         this.component6 = component6;
         this.component7 = component7;
      }

      public String component1() { return this.component1; }

      public DonutBalance component2() { return this.component2; }

      public DonutBalance component3() { return this.component3; }

      public String component4() { return this.component4; }

      public String component5() { return this.component5; }

      public String component6() { return this.component6; }

      public boolean component7() { return this.component7; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != SessionSnapshot.class) return false;
         SessionSnapshot other = (SessionSnapshot) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3)
            && java.util.Objects.equals(this.component4, other.component4)
            && java.util.Objects.equals(this.component5, other.component5)
            && java.util.Objects.equals(this.component6, other.component6)
            && this.component7 == other.component7;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + java.util.Objects.hashCode(this.component4);
         hash = 31 * hash + java.util.Objects.hashCode(this.component5);
         hash = 31 * hash + java.util.Objects.hashCode(this.component6);
         hash = 31 * hash + Boolean.hashCode(this.component7);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("SessionSnapshot[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         text.append(", component5=").append((Object) this.component5);
         text.append(", component6=").append((Object) this.component6);
         text.append(", component7=").append((Object) this.component7);
         return text.append(']').toString();
      }

    }

    private static final class BalanceSource {
      private final String component1;
      private final String component2;
      private final DonutBalance component3;

      private BalanceSource(String component1, String component2, DonutBalance component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      public DonutBalance component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != BalanceSource.class) return false;
         BalanceSource other = (BalanceSource) candidate;
         return java.util.Objects.equals(this.component1, other.component1)
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + java.util.Objects.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("BalanceSource[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

    }
}

