package dev.nova.client.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSyntaxException;
import dev.nova.client.autobuild.preview.LitematicaRenderBridge;
import dev.nova.client.core.CasinoRiggerClient$ClientSettings;
import dev.nova.client.module.media.FakeMediaSettings;
import dev.nova.client.module.pay.LegacyFakePay;
import dev.nova.client.module.rigging.BaccaratRig;
import dev.nova.client.module.rigging.BlackjackRig;
import dev.nova.client.module.rigging.DispenserRoles;
import dev.nova.client.module.rigging.FiftyFiftyRig;
import dev.nova.client.module.rigging.FortyFiveRig;
import dev.nova.client.module.rigging.PaperWinnerTracker;
import dev.nova.client.module.rigging.RussianRouletteRig;
import dev.nova.client.module.spawner.FakeSkeletonSpawner;
import dev.nova.client.module.spawner.SpawnerTooltipValues;
import dev.nova.client.network.NetworkGuard;
import dev.nova.client.overlay.BlackjackOverlayState;
import dev.nova.client.overlay.DispenserStateSnapshot;
import dev.nova.client.screen.RiggingClickGui;
import dev.nova.client.session.DisabledPaymentConcealment;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientReceiveMessageEvents;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.KeyInput;
import net.minecraft.client.util.InputUtil;
import net.minecraft.client.util.Window;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.ItemEnchantmentsComponent;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.scoreboard.ScoreAccess;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.scoreboard.Scoreboard;
import net.minecraft.scoreboard.ScoreboardCriterion;
import net.minecraft.scoreboard.ScoreboardDisplaySlot;
import net.minecraft.scoreboard.ScoreboardEntry;
import net.minecraft.scoreboard.ScoreboardObjective;
import net.minecraft.scoreboard.Team;
import net.minecraft.scoreboard.number.BlankNumberFormat;
import net.minecraft.scoreboard.number.NumberFormat;
import net.minecraft.text.MutableText;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.text.TextColor;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.BlockView;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Environment(value=EnvType.CLIENT)
public class CasinoRiggerClient
implements ClientModInitializer {
    private static CasinoRiggerClient \u00ee;
    private static final Gson \u00da;
    private static final Path \u00a5;
    private static final Path \u0115;
    private static final Path \u0111;
    private static final Path h;
    private static final Path \u011e;
    private static final int \u00de = 20;
    private static final int \u00d8 = 720;
    private static final int \u00c8 = 240;
    private static final int \u0104 = 6;
    private static final int \u00d6 = 79;
    private static final int \u00fc = 74;
    private static final int \u00e6 = 75;
    private static final int \u00ed = 66;
    private static final int K = 341;
    private static final int X = 80;
    private static final int a = 76;
    private static final int \u00dc = 71;
    private static final int N = 86;
    private static final int U = 78;
    private static final int z = 1000;
    private static final String \u0118 = "qasino_fake";
    private static final Logger \u00f1;
    private static final Pattern I;
    private static final String[] \u00e7;
    private static final char[] T;
    private volatile boolean d;
    private String M = "";
    private int \u00fa = 79;
    private int \u00a2 = 79;
    private int Y = 89;
    private int l = 85;
    private int c = 266;
    private int \u011d = 267;
    private int \u00e5 = 73;
    private int \u00c7 = -1;
    private int J = 74;
    private int x = 72;
    private int \u00c4 = 77;
    private int \u0106 = 80;
    private int \u00cc = -1;
    private int \u00e3 = 76;
    private int \u00eb = 71;
    private int b = 86;
    private int \u00c1 = 78;
    private int i = 75;
    private int V = 66;
    private int[] \u00f4 = CasinoRiggerClient.\u00da();
    private int[] \u00ea = CasinoRiggerClient.\u00e0();
    private boolean \u00fe;
    private boolean \u00b5;
    private boolean k;
    private boolean w;
    private boolean o;
    private boolean B;
    private boolean \u0109;
    private boolean \u00d0;
    private boolean W;
    private boolean \u00a3;
    private boolean \u00ce;
    private Screen \u00c9;
    private boolean \u0113;
    private boolean \u00d5;
    private boolean \u00ec;
    private boolean \u00ef;
    private boolean m;
    private boolean \u00c6;
    private boolean \u00c0;
    private boolean g;
    private final boolean[] \u00d1 = new boolean[10];
    private int j = -1;
    private int \u00df = -1;
    private int \u00fd;
    private int \u010c = -1;
    private boolean \u0114;
    private boolean \u00d4 = true;
    private boolean u = true;
    private boolean \u010a = false;
    private boolean F = false;
    private String \u00aa = "10K";
    private boolean \u0116 = false;
    private boolean \u00e9 = true;
    private boolean Z = true;
    private boolean \u00f2 = false;
    private boolean n = true;
    private boolean v = true;
    private boolean \u00ca = true;
    private String r = "YourName";
    private boolean R;
    private int D = 1;
    private String C = "\u00a7dSpawner";
    private String \u0103 = "minecraft:cobblestone";
    private List<String> G = CasinoRiggerClient.a();
    private boolean \u011f;
    private boolean e;
    private double \u00c5;
    private boolean \u011b;
    private String \u010f = "HT_5";
    private String \u00f5 = "181.76K";
    private String p = "220";
    private String \u00d3 = "37";
    private String \u0110 = "4";
    private String q = "59m 59s";
    private String \u0101 = "3h 12m";
    private String H = "CoreRigsTeam!";
    private String \u0108 = "REGION HERE";
    private String \u00c3 = "";
    private String \u00a4 = "";
    private boolean \u0100;
    private boolean \u00ff;
    private String \u00db = "";
    private boolean \u00e1;
    private final List<State2> \u00cb = new ArrayList<State2>();
    private final Map<Item, Item> \u00f0 = new HashMap<Item, Item>();
    private final Map<Block, Block> \u00d9 = new HashMap<Block, Block>();
    private final Set<Long> \u0102 = new HashSet<Long>();
    private final Map<Long, BlockState> E = new HashMap<Long, BlockState>();
    private final Map<Long, Integer> \u010e = new HashMap<Long, Integer>();
    private ClientWorld \u00f8;
    private int \u00e0 = 240;
    private long s;
    private boolean \u010b;
    private RigMode \u0117 = RigMode.PAPER;
    private RigMode \u011c = RigMode.PAPER;
    private String S = "Nova Client";
    private String \u00e4 = "Default";
    private int \u00dd;
    private final List<Profile> \u00cf = new ArrayList<Profile>();
    private PaperWinnerTracker \u010d;
    private RussianRouletteRig \u0105;
    private FortyFiveRig \u00f6;
    private DispenserRoles \u00cd;
    private ScoreboardObjective t;
    private ScoreboardObjective recoveredState;
    private final List<String> P = new ArrayList<String>();
    private long A;
    private long \u00c2 = 3599L;
    private long L;
    private int \u0112;
    private int \u011a = 1;
    private long f;
    private boolean y;
    private long Q;
    private long \u00fb;
    private final Map<String, Double> \u0119 = new HashMap<String, Double>();
    private final Map<String, Boolean> \u00f9 = new HashMap<String, Boolean>();
    private final Map<Object, List<State4>> \u00ba = new IdentityHashMap<Object, List<State4>>();
    private boolean \u00e2;
    private boolean \u00e8;
    private long \u00d2;
    private long \u0107;
    private String \u00f3 = "";

    static {
        \u00da = new GsonBuilder().setPrettyPrinting().create();
        \u00a5 = FabricLoader.getInstance().getConfigDir().resolve("Casinorigger-keys.json");
        \u0115 = FabricLoader.getInstance().getConfigDir().resolve("Casinorigger-items.json");
        \u0111 = FabricLoader.getInstance().getConfigDir().resolve("Casinorigger-loot.json");
        h = FabricLoader.getInstance().getConfigDir().resolve("Casinorigger-profiles.json");
        \u011e = FabricLoader.getInstance().getConfigDir().resolve("Casinorigger-external-overlay.properties");
        \u00f1 = LoggerFactory.getLogger("Casinorigger");
        I = Pattern.compile("[-+]?\\d[\\d,]*(?:\\.\\d+)?(?:[KMBkmb])?");
        \u00e7 = new String[]{"openMenuKeyCode", "openExternalOverlayKeyCode", "togglePaperKeyCode", "switchSideKeyCode", "cycleModeKeyCode", "cycleModeUpKeyCode", "cycleModeDownKeyCode", "toggleFiftyFiftyKeyCode", "fiftyQuickMoveKeyCode", "triggerRussianRouletteKeyCode", "toggleOverlayKeyCode", "toggleAllRigsKeyCode", "toggleBlackjackKeyCode", "toggleBaccaratKeyCode", "toggleFakePayKeyCode", "toggleFortyFiveTenKeyCode", "switchFortyFiveTenKeyCode", "clearBlackjackForceKeyCode", "universalFromHandKeyCode", "blackjackForceKeyCodes", "blackjackForcePrimaryKeyCodes", "blackjackForceSecondaryKeyCodes", "overlayEnabled", "riggingEnabled", "fakePayEnabled", "safetyPayEnabled", "safetyPayThreshold", "fakeMediaEnabled", "fakeMediaMasterEnabled", "fakeMediaUseCustomName", "fakeMediaBadgeEnabled", "fakeMediaChatReplacementEnabled", "fakeMediaGameProfileEnabled", "fakeMediaPlayerListEnabled", "fakeMediaCustomName", "toggleFakeSkeletonSpawnerKeyCode", "fakeSkeletonSpawnerEnabled", "fakeSkeletonSpawnerCount", "fakeSkeletonSpawnerItemName", "fakeSkeletonSpawnerSourceItem", "fakeSkeletonSpawnerItemLore", "fakeSkeletonSpawnerEnchantGlint", "scoreboardRigEnabled", "scoreboardMoneyAdd", "fakeScoreboardEnabled", "fakeScoreboardTitle", "fakeScoreboardMoney", "fakeScoreboardShards", "fakeScoreboardKills", "fakeScoreboardDeaths", "fakeScoreboardKeyall", "fakeScoreboardPlaytime", "fakeScoreboardTeam", "fakeScoreboardFooter", "solidSchematicEnabled", "hideSnowLayer", "schematicFilePath", "spoofRateHz", "activeRigMode", "customTitle", "activeProfileName", "uiThemeIndex", "legacyLocalKey", "donutApiKey", "donutApiUser"};
        T = new char[]{'l', 'I', '1', 'O', '0'};
    }

    public static int[] \u00da() {
        return new int[]{49, 50, 51, 52, 53, 54, 55, 56, 57, 48};
    }

    public static int[] \u00e0() {
        int[] nArray = new int[10];
        int n = 0;
        while (n < nArray.length) {
            nArray[n] = 341;
            ++n;
        }
        return nArray;
    }

    public static CasinoRiggerClient getInstance() {
        return \u00ee;
    }

    @Override
    public void onInitializeClient() {
        \u00ee = this;
        this.\u010d = PaperWinnerTracker.I();
        this.\u0105 = RussianRouletteRig.D();
        this.\u00f6 = FortyFiveRig.E();
        this.\u00cd = DispenserRoles.A();
        this.e();
        this.m();
        this.\u00dd();
        this.U();
        this.\u00e7();
        ClientLifecycleEvents.CLIENT_STOPPING.register(minecraftClient -> {
            this.\u00fe();
            this.w();
            this.r();
        });
        HudRenderCallback.EVENT.register((drawContext, renderTickCounter) -> {});
        ClientPlayConnectionEvents.JOIN.register((clientPlayNetworkHandler, packetSender, minecraftClient) -> FakeMediaSettings.A());
        WorldRenderEvents.AFTER_ENTITIES.register(SpawnerTooltipValues::A);
        ClientSendMessageEvents.ALLOW_COMMAND.register(string -> !this.K(string));
        ClientSendMessageEvents.ALLOW_CHAT.register(string -> !this.j(string));
        ClientReceiveMessageEvents.MODIFY_GAME.register((text, bl) -> FakeMediaSettings.A(text));
        ClientReceiveMessageEvents.ALLOW_GAME.register((text, bl) -> !this.A(text, bl));
        ClientReceiveMessageEvents.ALLOW_CHAT.register((text, signedMessage, gameProfile, parameters, instant) -> {
            if (this.A(text, false)) {
                return false;
            }
            if (!FakeMediaSettings.L()) {
                return true;
            }
            MinecraftClient minecraftClient = MinecraftClient.getInstance();
            if (minecraftClient == null || minecraftClient.player == null) {
                return true;
            }
            Text text2 = FakeMediaSettings.A(text);
            if (text2 == text) {
                return true;
            }
            minecraftClient.player.sendMessage(text2, false);
            return false;
        });
        ClientTickEvents.START_CLIENT_TICK.register(minecraftClient -> {
            boolean bl;
            boolean bl2;
            boolean bl3;
            this.I(minecraftClient);
            this.C(minecraftClient);
            boolean bl4 = this.A(minecraftClient, this.\u00fa);
            if (bl4 && !this.\u00fe) {
                if (this.A(minecraftClient.currentScreen)) {
                    minecraftClient.setScreen(null);
                } else if (minecraftClient.currentScreen == null) {
                    this.openValidatedMenu(minecraftClient);
                }
            }
            this.\u00fe = bl4;
            if (this.d) {
                this.\u00cd();
                return;
            }
            boolean bl5 = this.A(minecraftClient, this.\u00a2);
            if (bl5) {
                \u00f1.info("External overlay key pressed. Was down: " + this.\u00b5 + ", Screen: " + String.valueOf(minecraftClient.currentScreen));
            }
            if (bl5 && !this.\u00b5 && minecraftClient.currentScreen == null) {
                \u00f1.info("Triggering external overlay launch...");
                this.f();
            }
            this.\u00b5 = bl5;
            boolean bl6 = this.A(minecraftClient, this.Y);
            boolean bl7 = this.A(minecraftClient, this.c);
            boolean bl8 = this.A(minecraftClient, this.\u011d);
            boolean bl9 = bl3 = bl7 || bl8;
            if (bl6 && !bl3 && !this.k && minecraftClient.currentScreen == null) {
                this.\u00de();
            }
            this.k = bl6;
            boolean bl10 = this.A(minecraftClient, this.l);
            if (bl10 && !this.w && minecraftClient.currentScreen == null) {
                this.c();
            }
            this.w = bl10;
            if (bl7 && !this.o && minecraftClient.currentScreen == null) {
                this.\u00a5();
            }
            this.o = bl7;
            if (bl8 && !this.B && minecraftClient.currentScreen == null) {
                this.\u00d4();
            }
            this.B = bl8;
            boolean bl11 = this.A(minecraftClient, this.\u00e5);
            if (bl11 && !this.\u0109 && minecraftClient.currentScreen == null) {
                this.\u00d9();
            }
            this.\u0109 = bl11;
            boolean bl12 = this.A(minecraftClient, this.\u00c7);
            if (bl12 && !this.\u00d0 && minecraftClient.currentScreen != null) {
                FiftyFiftyRig.D().A(minecraftClient);
            }
            this.\u00d0 = bl12;
            boolean bl13 = this.A(minecraftClient, this.J);
            if (bl13 && !this.W) {
                BaccaratRig baccaratRig = BaccaratRig.D();
                baccaratRig.A();
            }
            this.W = bl13;
            boolean bl14 = this.A(minecraftClient, this.x);
            if (bl14 && !this.\u00a3 && minecraftClient.currentScreen == null) {
                this.\u00d4 = !this.\u00d4;
                this.w();
            }
            this.\u00a3 = bl14;
            boolean bl15 = this.A(minecraftClient, this.\u00c4);
            if (bl15 && !this.\u00ce && minecraftClient.currentScreen == null) {
                this.N(false);
            }
            this.\u00ce = bl15;
            boolean bl16 = this.A(minecraftClient, this.\u00c1);
            if (bl16 && !this.\u00c6 && minecraftClient.currentScreen == null) {
                this.U(!this.R);
            }
            this.\u00c6 = bl16;
            boolean bl17 = this.A(minecraftClient, this.\u00eb);
            if (bl17 && !this.\u00ef && minecraftClient.currentScreen == null) {
                this.\u00e8();
            }
            this.\u00ef = bl17;
            boolean bl18 = this.A(minecraftClient, this.b);
            if (bl18 && !this.m && minecraftClient.currentScreen == null) {
                this.T();
            }
            this.m = bl18;
            boolean bl19 = this.A(minecraftClient, this.\u0106);
            if (bl19 && !this.\u0113 && minecraftClient.currentScreen == null) {
                this.\u00e2();
            }
            this.\u0113 = bl19;
            boolean bl20 = this.A(minecraftClient, this.\u00cc);
            if (bl20 && !this.\u00d5 && minecraftClient.currentScreen == null) {
                this.\u00fb();
            }
            this.\u00d5 = bl20;
            int n = this.j;
            int n2 = 0;
            while (n2 < this.\u00d1.length) {
                boolean bl21 = bl2 = minecraftClient.currentScreen == null && this.A(minecraftClient, this.\u00f4[n2], this.\u00ea[n2]);
                if (bl2 && !this.\u00d1[n2] && (this.\u0105.A || this.\u00f6.A)) {
                    \u00f1.warn("[CasinoRigger BlackjackKeys] force value={} primary={} secondary={} restoreSlot={}", n2 + 1, this.C(this.\u00f4[n2]), this.C(this.\u00ea[n2]), n + 1);
                    if (this.\u00f6.A) {
                        this.\u00f6.A(n2 + 1);
                    } else {
                        this.\u0105.A(n2 + 1);
                    }
                    this.K(n);
                }
                this.\u00d1[n2] = bl2;
                ++n2;
            }
            if (minecraftClient.player != null) {
                this.j = minecraftClient.player.getInventory().getSelectedSlot();
            }
            if ((bl = this.A(minecraftClient, this.i)) && !this.\u00c0 && minecraftClient.currentScreen == null) {
                if (this.\u00f6.A) {
                    this.\u00f6.C();
                } else {
                    this.\u0105.C();
                }
            }
            this.\u00c0 = bl;
            int n3 = n2 = this.A(minecraftClient, this.\u00e3) ? 1 : 0;
            if (n2 != 0 && !this.\u00ec && minecraftClient.currentScreen == null) {
                this.I(!this.\u010a);
            }
            this.\u00ec = n2 != 0;
            bl2 = this.A(minecraftClient, this.V);
            if (bl2 && !this.g && minecraftClient.currentScreen == null) {
                this.\u00ee();
            }
            this.g = bl2;
            this.L(minecraftClient);
            FakeSkeletonSpawner.D().J();
            this.E(minecraftClient);
            this.A(minecraftClient);
            this.\u00cd();
            this.\u00fc();
        });
        ClientTickEvents.END_CLIENT_TICK.register(this::H);
    }

    private void A(DrawContext drawContext) {
        if (this.d) {
            return;
        }
        if (!this.\u00d4) {
            return;
        }
        FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
        BaccaratRig baccaratRig = BaccaratRig.D();
        ItemStack itemStack = this.\u010d.G() ? this.\u010d.M() : ItemStack.EMPTY;
        Item item = fiftyFiftyRig.E ? fiftyFiftyRig.M : fiftyFiftyRig.K;
        String string = this.\u0105.A && this.\u0105.B() != -1 ? this.\u0105.G() : "";
        String string2 = this.\u00f6.A && this.\u00f6.B() != -1 ? this.\u00f6.F() : "";
        int n = 6;
        int n2 = 6;
        this.A(drawContext, "trillium.solutions", n, n2, -30131);
        this.A(drawContext, "Nova Client", n, n2 + 10, -1);
        this.A(drawContext, n, n2 + 26, "Paper:", this.\u010d.J, itemStack, this.\u010d.B());
        this.A(drawContext, n, n2 + 46, "50/50:", fiftyFiftyRig.L, new ItemStack((ItemConvertible)item), null);
        DispenserRoles dispenserRoles = DispenserRoles.A();
        this.A(drawContext, n, n2 + 66, "45/45/10:", dispenserRoles.I, new ItemStack((ItemConvertible)dispenserRoles.D()), dispenserRoles.E.A);
        this.A(drawContext, n, n2 + 86, "Blackjack:", this.\u0105.A, string);
        this.A(drawContext, n, n2 + 106, "Baccarat:", this.\u00f6.A, string2);
        this.A(drawContext, n, n2 + 126, "Russian:", baccaratRig.H, baccaratRig.B ? "ARMED" : "");
        this.A(drawContext, n, n2 + 146, "Fake Pay:", this.\u010a, "");
        this.A(drawContext, n, n2 + 166, "Safety Pay:", this.F, this.F ? this.\u00aa : "");
        Object object = "";
        if (this.e) {
            object = this.B(this.\u00c5);
            if (this.\u00c5 > 0.0 && !((String)object).startsWith("+")) {
                object = "+" + (String)object;
            }
        }
        this.A(drawContext, n, n2 + 186, "Scoreboard:", this.\u011b, "");
    }

    private void A(DrawContext drawContext, String string, int n, int n2, int n3) {
        drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, string, n, n2, n3);
    }

    private void A(DrawContext drawContext, int n, int n2, String string, boolean bl, ItemStack itemStack, String string2) {
        boolean bl2;
        drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, string, n, n2 + 4, -1);
        int n3 = n + 56;
        int n4 = n2 + 2;
        int n5 = bl ? -13710223 : -1618884;
        drawContext.fill(n3, n4, n3 + 10, n4 + 10, n5);
        if (itemStack == null) {
            itemStack = ItemStack.EMPTY;
        }
        boolean bl3 = bl2 = !itemStack.isEmpty();
        if (bl2) {
            drawContext.drawItem(itemStack, n3 + 16, n2 - 1);
            drawContext.drawStackOverlay(MinecraftClient.getInstance().textRenderer, itemStack, n3 + 16, n2 - 1);
        }
        String string3 = string2 != null ? string2 : itemStack.getName().getString();
        int n6 = bl2 ? n3 + 36 : n3 + 16;
        drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, string3, n6, n2 + 4, -1);
    }

    private void A(DrawContext drawContext, int n, int n2, String string, boolean bl, String string2) {
        drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, string, n, n2 + 4, -1);
        int n3 = n + 56;
        int n4 = n2 + 2;
        int n5 = bl ? -13710223 : -1618884;
        drawContext.fill(n3, n4, n3 + 10, n4 + 10, n5);
        if (string2 != null && !string2.isBlank()) {
            drawContext.drawTextWithShadow(MinecraftClient.getInstance().textRenderer, string2, n3 + 16, n2 + 4, -1);
        }
    }

    private boolean A(MinecraftClient minecraftClient, int n) {
        if (minecraftClient == null || minecraftClient.getWindow() == null) {
            return false;
        }
        if (CasinoRiggerClient.T(n)) {
            int n2 = CasinoRiggerClient.Z(n);
            if (n2 < 0) {
                return false;
            }
            return GLFW.glfwGetMouseButton(minecraftClient.getWindow().getHandle(), n2) == 1;
        }
        return n >= 0 && InputUtil.isKeyPressed((Window)minecraftClient.getWindow(), (int)n);
    }

    private boolean A(Screen screen) {
        return screen instanceof RiggingClickGui;
    }

    private void C(MinecraftClient minecraftClient) {
        this.\u00c9 = minecraftClient != null ? minecraftClient.currentScreen : null;
    }

    private void openValidatedMenu(MinecraftClient minecraftClient) {
        this.openOptimizationScreenDirect(minecraftClient);
    }

    private void openOptimizationScreenDirect(MinecraftClient minecraftClient) {
        block2: {
            try {
                minecraftClient.setScreen((Screen)new RiggingClickGui(minecraftClient.currentScreen));
            }
            catch (Exception exception) {
                \u00f1.error("Failed to open OptimizationSettingsScreen", exception);
                if (minecraftClient.player == null) break block2;
                minecraftClient.player.sendMessage((Text)Text.literal((String)"\u00a7cGUI failed to open - check logs"), false);
            }
        }
    }

    private void \u00f5() {
        this.k = false;
        this.w = false;
        this.o = false;
        this.B = false;
        this.\u0109 = false;
        this.\u00d0 = false;
        this.W = false;
        this.\u00a3 = false;
        this.\u00ce = false;
        this.\u0113 = false;
        this.\u00ec = false;
        this.\u00ef = false;
        this.m = false;
        this.\u00c6 = false;
        this.\u00c0 = false;
        this.g = false;
        int n = 0;
        while (n < this.\u00d1.length) {
            this.\u00d1[n] = false;
            ++n;
        }
        if (this.\u0105 != null) {
            this.\u0105.C();
        }
        BaccaratRig.D().B = false;
    }

    private void \u00c7() {
        PaperWinnerTracker paperWinnerTracker = PaperWinnerTracker.I();
        int n = 0;
        while (n < 9) {
            paperWinnerTracker.A(true, n, Items.COBBLESTONE);
            paperWinnerTracker.A(false, n, Items.COBBLESTONE);
            ++n;
        }
        paperWinnerTracker.K = Items.COBBLESTONE;
        paperWinnerTracker.I = Items.COBBLESTONE;
        FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
        fiftyFiftyRig.M = Items.COBBLESTONE;
        fiftyFiftyRig.K = Items.COBBLESTONE;
        DispenserRoles dispenserRoles = DispenserRoles.A();
        dispenserRoles.K = Items.COBBLESTONE;
        dispenserRoles.L = Items.COBBLESTONE;
        dispenserRoles.B = Items.COBBLESTONE;
        BaccaratRig baccaratRig = BaccaratRig.D();
        baccaratRig.G = Items.COBBLESTONE;
        baccaratRig.F = Items.COBBLESTONE;
        BlackjackRig blackjackRig = BlackjackRig.R();
        int n2 = 1;
        while (n2 <= 10) {
            blackjackRig.D(n2, -1);
            ++n2;
        }
    }

    private boolean A(MinecraftClient minecraftClient, int n, int n2) {
        if (n < 0) {
            return false;
        }
        if (!this.A(minecraftClient, n)) {
            return false;
        }
        if (n2 < 0 || n2 == n) {
            return true;
        }
        if (n2 == 341 || n2 == 345) {
            return this.A(minecraftClient, 341) || this.A(minecraftClient, 345);
        }
        return this.A(minecraftClient, n2);
    }

    private void B(MinecraftClient minecraftClient, int n) {
        if (minecraftClient == null || minecraftClient.player == null || n < 0 || n > 8) {
            return;
        }
        minecraftClient.player.getInventory().setSelectedSlot(n);
    }

    private void K(int n) {
        if (n < 0 || n > 8) {
            return;
        }
        this.\u00df = n;
        this.\u00fd = 2;
    }

    private void H(MinecraftClient minecraftClient) {
        if (this.\u00fd <= 0) {
            return;
        }
        this.B(minecraftClient, this.\u00df);
        --this.\u00fd;
        if (this.\u00fd <= 0) {
            this.\u00df = -1;
        }
        if (minecraftClient != null && minecraftClient.player != null) {
            this.j = minecraftClient.player.getInventory().getSelectedSlot();
        }
    }

    private void A(MinecraftClient minecraftClient) {
        if (this.d) {
            return;
        }
        this.\u010d.A(minecraftClient);
        FiftyFiftyRig.D().B(minecraftClient);
        DispenserRoles.A().A(minecraftClient);
        BaccaratRig.D().B(minecraftClient);
        this.\u0105.A(minecraftClient);
        this.\u00f6.A(minecraftClient);
    }

    private void \u00fc() {
        boolean bl;
        int n = this.\u0105.B();
        if (n != this.\u010c) {
            this.\u010c = n;
        }
        if ((bl = BaccaratRig.D().B) != this.\u0114) {
            this.\u0114 = bl;
        }
    }

    private void \u00cf() {
        if (!this.u || this.\u00e0 <= 20) {
            return;
        }
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient == null || minecraftClient.player == null) {
            return;
        }
        long l = System.nanoTime();
        long l2 = 1000000000L / (long)this.\u00e0;
        if (!this.\u010b) {
            this.s = l;
            this.\u010b = true;
            return;
        }
        if (l - this.s >= l2) {
            this.s = l;
            this.A(minecraftClient);
        }
    }

    public void \u00de() {
        this.A(RigMode.PAPER);
    }

    public void \u00d9() {
        this.A(RigMode.FIFTY);
    }

    public void \u00e8() {
        this.A(RigMode.FORTYFIVE_TEN);
    }

    public void \u00e2() {
        this.A(RigMode.BLACKJACK);
    }

    public void \u00fb() {
        this.A(RigMode.BACCARAT);
    }

    public void \u00ba() {
        this.A(RigMode.RUSSIAN);
    }

    private void A(RigMode rigMode) {
        this.\u0117 = rigMode;
        this.\u011c = rigMode;
        this.u = rigMode != RigMode.OFF;
        this.\u00e7();
        this.w();
    }

    public void \u00a5() {
        if (this.g()) {
            return;
        }
        this.O(true);
    }

    public void \u00d4() {
        if (this.g()) {
            return;
        }
        this.O(false);
    }

    private boolean g() {
        long l = System.currentTimeMillis();
        if (l - this.\u00fb < 200L) {
            return true;
        }
        this.\u00fb = l;
        return false;
    }

    private void O(boolean bl) {
        this.\u011c = bl ? this.\u011c.B() : this.\u011c.A();
        this.\u0117 = this.\u011c;
        this.u = this.\u0117 != RigMode.OFF;
        this.\u00e7();
        this.w();
    }

    private void c() {
        RigMode rigMode = this.\u0117;
        if (rigMode == RigMode.OFF) {
            return;
        }
        if (rigMode == RigMode.PAPER) {
            this.\u010d.D = !this.\u010d.D;
            this.\u00fe();
            return;
        }
        if (rigMode == RigMode.FIFTY) {
            FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
            fiftyFiftyRig.E = !fiftyFiftyRig.E;
            this.\u00fe();
            return;
        }
        if (rigMode == RigMode.FORTYFIVE_TEN) {
            DispenserRoles dispenserRoles = DispenserRoles.A();
            dispenserRoles.E();
            this.\u00fe();
        }
    }

    private void T() {
        DispenserRoles dispenserRoles = DispenserRoles.A();
        dispenserRoles.E();
        this.\u00fe();
    }

    private RigMode B(RigMode rigMode) {
        return rigMode;
    }

    private void C(RigMode rigMode) {
        this.\u010d.J = rigMode == RigMode.PAPER;
        FiftyFiftyRig.D().L = rigMode == RigMode.FIFTY;
        DispenserRoles.A().I = rigMode == RigMode.FORTYFIVE_TEN;
        this.\u0105.A = rigMode == RigMode.BLACKJACK;
        boolean bl = this.\u00f6.A = rigMode == RigMode.BACCARAT;
        if (this.\u0105.A || this.\u00f6.A) {
            BlackjackRig.R().C(this.\u00f6.A);
            BlackjackRig.R().A(true);
        } else {
            BlackjackRig.R().A(false);
        }
        BaccaratRig baccaratRig = BaccaratRig.D();
        boolean bl2 = baccaratRig.H = rigMode == RigMode.RUSSIAN;
        if (!baccaratRig.H) {
            baccaratRig.B = false;
        }
    }

    private void \u00e7() {
        if (!this.d && this.u && this.\u0117 != RigMode.OFF) {
            this.C(this.\u0117);
        } else {
            this.\u010d.J = false;
            FiftyFiftyRig.D().L = false;
            DispenserRoles.A().I = false;
            this.\u0105.A = false;
            this.\u00f6.A = false;
            BlackjackRig.R().A(false);
            BaccaratRig baccaratRig = BaccaratRig.D();
            baccaratRig.H = false;
            baccaratRig.B = false;
        }
    }

    private RigMode c(String string) {
        if (string == null) {
            return RigMode.PAPER;
        }
        try {
            return RigMode.valueOf(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return RigMode.PAPER;
        }
    }

    private DispenserRoles.RigSide A(String string, DispenserRoles.RigSide rigSide) {
        if (string == null) {
            return rigSide;
        }
        try {
            return DispenserRoles.RigSide.valueOf(string);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return rigSide;
        }
    }

    private int b(int n) {
        if (n < 20) {
            return 20;
        }
        if (n > 720) {
            return 720;
        }
        return n;
    }

    private void e() {
        if (!Files.exists(\u00a5, new LinkOption[0])) {
            this.w();
            return;
        }
        try {
            CasinoRiggerClient$ClientSettings casinoRiggerClient$ClientSettings;
            String string = Files.readString(\u00a5);
            boolean bl = CasinoRiggerClient.n(string);
            try {
                casinoRiggerClient$ClientSettings = \u00da.fromJson(string, CasinoRiggerClient$ClientSettings.class);
            }
            catch (JsonSyntaxException jsonSyntaxException) {
                casinoRiggerClient$ClientSettings = this.I(string);
            }
            if (casinoRiggerClient$ClientSettings != null) {
                this.\u00fa = 79;
                this.\u00a2 = casinoRiggerClient$ClientSettings.openExternalOverlayKeyCode != 0 ? casinoRiggerClient$ClientSettings.openExternalOverlayKeyCode : 79;
                \u00f1.info("[KeyConfig] Loaded external overlay key code: " + this.\u00a2);
                this.Y = casinoRiggerClient$ClientSettings.togglePaperKeyCode;
                this.l = casinoRiggerClient$ClientSettings.switchSideKeyCode;
                this.c = casinoRiggerClient$ClientSettings.cycleModeUpKeyCode != 0 ? casinoRiggerClient$ClientSettings.cycleModeUpKeyCode : (casinoRiggerClient$ClientSettings.cycleModeKeyCode != 0 ? casinoRiggerClient$ClientSettings.cycleModeKeyCode : 266);
                this.\u011d = casinoRiggerClient$ClientSettings.cycleModeDownKeyCode != 0 ? casinoRiggerClient$ClientSettings.cycleModeDownKeyCode : 267;
                this.\u00e5 = casinoRiggerClient$ClientSettings.toggleFiftyFiftyKeyCode;
                this.\u00c7 = casinoRiggerClient$ClientSettings.fiftyQuickMoveKeyCode;
                this.J = casinoRiggerClient$ClientSettings.triggerRussianRouletteKeyCode;
                this.x = casinoRiggerClient$ClientSettings.toggleOverlayKeyCode;
                this.\u00c4 = casinoRiggerClient$ClientSettings.toggleAllRigsKeyCode;
                this.\u0106 = casinoRiggerClient$ClientSettings.toggleBlackjackKeyCode != 0 ? casinoRiggerClient$ClientSettings.toggleBlackjackKeyCode : 80;
                this.\u00cc = casinoRiggerClient$ClientSettings.A;
                this.\u00e3 = casinoRiggerClient$ClientSettings.toggleFakePayKeyCode != 0 ? casinoRiggerClient$ClientSettings.toggleFakePayKeyCode : 76;
                this.\u00eb = casinoRiggerClient$ClientSettings.toggleFortyFiveTenKeyCode != 0 ? casinoRiggerClient$ClientSettings.toggleFortyFiveTenKeyCode : 71;
                this.b = casinoRiggerClient$ClientSettings.switchFortyFiveTenKeyCode != 0 ? casinoRiggerClient$ClientSettings.switchFortyFiveTenKeyCode : 86;
                this.\u00c1 = casinoRiggerClient$ClientSettings.toggleFakeSkeletonSpawnerKeyCode != 0 ? casinoRiggerClient$ClientSettings.toggleFakeSkeletonSpawnerKeyCode : 78;
                this.i = casinoRiggerClient$ClientSettings.clearBlackjackForceKeyCode;
                int n = this.V = casinoRiggerClient$ClientSettings.universalFromHandKeyCode != 0 ? casinoRiggerClient$ClientSettings.universalFromHandKeyCode : 66;
                this.\u00f4 = casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes != null && casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes.length == 10 ? (int[])casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes.clone() : (casinoRiggerClient$ClientSettings.blackjackForceKeyCodes != null && casinoRiggerClient$ClientSettings.blackjackForceKeyCodes.length == 10 ? (int[])casinoRiggerClient$ClientSettings.blackjackForceKeyCodes.clone() : CasinoRiggerClient.\u00da());
                this.\u00ea = casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes != null && casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes.length == 10 ? (int[])casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes.clone() : CasinoRiggerClient.\u00e0();
                this.\u00d4 = casinoRiggerClient$ClientSettings.overlayEnabled;
                this.u = casinoRiggerClient$ClientSettings.riggingEnabled;
                this.\u010a = casinoRiggerClient$ClientSettings.fakePayEnabled;
                this.F = casinoRiggerClient$ClientSettings.safetyPayEnabled;
                this.\u00aa = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.safetyPayThreshold, this.\u00aa);
                this.\u0116 = casinoRiggerClient$ClientSettings.fakeMediaEnabled;
                this.\u00e9 = casinoRiggerClient$ClientSettings.fakeMediaMasterEnabled;
                this.Z = casinoRiggerClient$ClientSettings.fakeMediaUseCustomName;
                this.\u00f2 = casinoRiggerClient$ClientSettings.fakeMediaBadgeEnabled;
                this.n = casinoRiggerClient$ClientSettings.fakeMediaChatReplacementEnabled;
                this.v = casinoRiggerClient$ClientSettings.fakeMediaGameProfileEnabled;
                this.\u00ca = casinoRiggerClient$ClientSettings.fakeMediaPlayerListEnabled;
                this.r = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeMediaCustomName, this.r);
                this.R = casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnabled;
                this.D = CasinoRiggerClient.V(casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerCount);
                this.C = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemName, this.C);
                this.\u0103 = CasinoRiggerClient.A(casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerSourceItem, this.\u0103);
                this.G = CasinoRiggerClient.A(casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemLore, CasinoRiggerClient.a());
                this.\u011f = casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnchantGlint;
                this.e = casinoRiggerClient$ClientSettings.scoreboardRigEnabled;
                this.\u00c5 = casinoRiggerClient$ClientSettings.scoreboardMoneyAdd;
                this.\u011b = casinoRiggerClient$ClientSettings.fakeScoreboardEnabled;
                this.\u010f = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardTitle, this.\u010f);
                this.\u00f5 = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardMoney, this.\u00f5);
                this.p = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardShards, this.p);
                this.\u00d3 = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardKills, this.\u00d3);
                this.\u0110 = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardDeaths, this.\u0110);
                this.q = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardKeyall, this.q);
                this.\u0101 = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardPlaytime, this.\u0101);
                this.H = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardTeam, this.H);
                this.\u0108 = CasinoRiggerClient.D(casinoRiggerClient$ClientSettings.fakeScoreboardFooter, this.\u0108);
                this.V();
                this.\u0100 = casinoRiggerClient$ClientSettings.solidSchematicEnabled;
                this.\u00ff = casinoRiggerClient$ClientSettings.hideSnowLayer;
                this.\u00db = casinoRiggerClient$ClientSettings.schematicFilePath != null ? casinoRiggerClient$ClientSettings.schematicFilePath : "";
                this.\u00e0 = this.b(casinoRiggerClient$ClientSettings.spoofRateHz);
                this.\u0117 = this.c(casinoRiggerClient$ClientSettings.activeRigMode);
                this.\u011c = this.B(this.\u0117);
                if (this.\u0117 == RigMode.OFF) {
                    this.u = false;
                }
                if (casinoRiggerClient$ClientSettings.customTitle != null && !casinoRiggerClient$ClientSettings.customTitle.isBlank()) {
                    this.S = casinoRiggerClient$ClientSettings.customTitle;
                }
                if (casinoRiggerClient$ClientSettings.activeProfileName != null && !casinoRiggerClient$ClientSettings.activeProfileName.isBlank()) {
                    this.\u00e4 = casinoRiggerClient$ClientSettings.activeProfileName.trim();
                }
                this.\u00dd = casinoRiggerClient$ClientSettings.uiThemeIndex;
                this.M = casinoRiggerClient$ClientSettings.legacyLocalKey != null ? casinoRiggerClient$ClientSettings.legacyLocalKey : "";
                this.\u00c3 = casinoRiggerClient$ClientSettings.donutApiKey != null ? casinoRiggerClient$ClientSettings.donutApiKey : "";
                String string2 = this.\u00a4 = casinoRiggerClient$ClientSettings.donutApiUser != null ? casinoRiggerClient$ClientSettings.donutApiUser : "";
                if (bl) {
                    this.w();
                }
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to read key config, using defaults", iOException);
        }
    }

    private CasinoRiggerClient$ClientSettings I(String string) {
        try {
            JsonElement jsonElement = JsonParser.parseString(string);
            if (jsonElement == null || !jsonElement.isJsonObject()) {
                return new CasinoRiggerClient$ClientSettings();
            }
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            jsonObject = CasinoRiggerClient.A(jsonObject);
            CasinoRiggerClient$ClientSettings casinoRiggerClient$ClientSettings = new CasinoRiggerClient$ClientSettings();
            casinoRiggerClient$ClientSettings.openMenuKeyCode = CasinoRiggerClient.A(jsonObject, "openMenuKeyCode", casinoRiggerClient$ClientSettings.openMenuKeyCode);
            casinoRiggerClient$ClientSettings.openExternalOverlayKeyCode = CasinoRiggerClient.A(jsonObject, "openExternalOverlayKeyCode", casinoRiggerClient$ClientSettings.openExternalOverlayKeyCode);
            casinoRiggerClient$ClientSettings.togglePaperKeyCode = CasinoRiggerClient.A(jsonObject, "togglePaperKeyCode", casinoRiggerClient$ClientSettings.togglePaperKeyCode);
            casinoRiggerClient$ClientSettings.switchSideKeyCode = CasinoRiggerClient.A(jsonObject, "switchSideKeyCode", casinoRiggerClient$ClientSettings.switchSideKeyCode);
            casinoRiggerClient$ClientSettings.cycleModeKeyCode = CasinoRiggerClient.A(jsonObject, "cycleModeKeyCode", casinoRiggerClient$ClientSettings.cycleModeKeyCode);
            casinoRiggerClient$ClientSettings.cycleModeUpKeyCode = CasinoRiggerClient.A(jsonObject, "cycleModeUpKeyCode", casinoRiggerClient$ClientSettings.cycleModeUpKeyCode);
            casinoRiggerClient$ClientSettings.cycleModeDownKeyCode = CasinoRiggerClient.A(jsonObject, "cycleModeDownKeyCode", casinoRiggerClient$ClientSettings.cycleModeDownKeyCode);
            casinoRiggerClient$ClientSettings.toggleFiftyFiftyKeyCode = CasinoRiggerClient.A(jsonObject, "toggleFiftyFiftyKeyCode", casinoRiggerClient$ClientSettings.toggleFiftyFiftyKeyCode);
            casinoRiggerClient$ClientSettings.fiftyQuickMoveKeyCode = CasinoRiggerClient.A(jsonObject, "fiftyQuickMoveKeyCode", casinoRiggerClient$ClientSettings.fiftyQuickMoveKeyCode);
            casinoRiggerClient$ClientSettings.triggerRussianRouletteKeyCode = CasinoRiggerClient.A(jsonObject, "triggerRussianRouletteKeyCode", casinoRiggerClient$ClientSettings.triggerRussianRouletteKeyCode);
            casinoRiggerClient$ClientSettings.toggleOverlayKeyCode = CasinoRiggerClient.A(jsonObject, "toggleOverlayKeyCode", casinoRiggerClient$ClientSettings.toggleOverlayKeyCode);
            casinoRiggerClient$ClientSettings.toggleAllRigsKeyCode = CasinoRiggerClient.A(jsonObject, "toggleAllRigsKeyCode", casinoRiggerClient$ClientSettings.toggleAllRigsKeyCode);
            casinoRiggerClient$ClientSettings.toggleBlackjackKeyCode = CasinoRiggerClient.A(jsonObject, "toggleBlackjackKeyCode", casinoRiggerClient$ClientSettings.toggleBlackjackKeyCode);
            casinoRiggerClient$ClientSettings.A = CasinoRiggerClient.A(jsonObject, "toggleBaccaratKeyCode", casinoRiggerClient$ClientSettings.A);
            casinoRiggerClient$ClientSettings.toggleFakePayKeyCode = CasinoRiggerClient.A(jsonObject, "toggleFakePayKeyCode", casinoRiggerClient$ClientSettings.toggleFakePayKeyCode);
            casinoRiggerClient$ClientSettings.toggleFortyFiveTenKeyCode = CasinoRiggerClient.A(jsonObject, "toggleFortyFiveTenKeyCode", casinoRiggerClient$ClientSettings.toggleFortyFiveTenKeyCode);
            casinoRiggerClient$ClientSettings.switchFortyFiveTenKeyCode = CasinoRiggerClient.A(jsonObject, "switchFortyFiveTenKeyCode", casinoRiggerClient$ClientSettings.switchFortyFiveTenKeyCode);
            casinoRiggerClient$ClientSettings.toggleFakeSkeletonSpawnerKeyCode = CasinoRiggerClient.A(jsonObject, "toggleFakeSkeletonSpawnerKeyCode", casinoRiggerClient$ClientSettings.toggleFakeSkeletonSpawnerKeyCode);
            casinoRiggerClient$ClientSettings.clearBlackjackForceKeyCode = CasinoRiggerClient.A(jsonObject, "clearBlackjackForceKeyCode", casinoRiggerClient$ClientSettings.clearBlackjackForceKeyCode);
            casinoRiggerClient$ClientSettings.universalFromHandKeyCode = CasinoRiggerClient.A(jsonObject, "universalFromHandKeyCode", casinoRiggerClient$ClientSettings.universalFromHandKeyCode);
            casinoRiggerClient$ClientSettings.blackjackForceKeyCodes = CasinoRiggerClient.A(jsonObject, "blackjackForceKeyCodes", casinoRiggerClient$ClientSettings.blackjackForceKeyCodes);
            casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes = CasinoRiggerClient.A(jsonObject, "blackjackForcePrimaryKeyCodes", casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes);
            casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes = CasinoRiggerClient.A(jsonObject, "blackjackForceSecondaryKeyCodes", casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes);
            casinoRiggerClient$ClientSettings.overlayEnabled = CasinoRiggerClient.A(jsonObject, "overlayEnabled", casinoRiggerClient$ClientSettings.overlayEnabled);
            casinoRiggerClient$ClientSettings.riggingEnabled = CasinoRiggerClient.A(jsonObject, "riggingEnabled", casinoRiggerClient$ClientSettings.riggingEnabled);
            casinoRiggerClient$ClientSettings.fakePayEnabled = CasinoRiggerClient.A(jsonObject, "fakePayEnabled", casinoRiggerClient$ClientSettings.fakePayEnabled);
            casinoRiggerClient$ClientSettings.safetyPayEnabled = CasinoRiggerClient.A(jsonObject, "safetyPayEnabled", casinoRiggerClient$ClientSettings.safetyPayEnabled);
            casinoRiggerClient$ClientSettings.safetyPayThreshold = CasinoRiggerClient.A(jsonObject, "safetyPayThreshold", casinoRiggerClient$ClientSettings.safetyPayThreshold);
            casinoRiggerClient$ClientSettings.fakeMediaEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaEnabled", casinoRiggerClient$ClientSettings.fakeMediaEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaMasterEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaMasterEnabled", casinoRiggerClient$ClientSettings.fakeMediaMasterEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaUseCustomName = CasinoRiggerClient.A(jsonObject, "fakeMediaUseCustomName", casinoRiggerClient$ClientSettings.fakeMediaUseCustomName);
            casinoRiggerClient$ClientSettings.fakeMediaBadgeEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaBadgeEnabled", casinoRiggerClient$ClientSettings.fakeMediaBadgeEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaChatReplacementEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaChatReplacementEnabled", casinoRiggerClient$ClientSettings.fakeMediaChatReplacementEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaGameProfileEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaGameProfileEnabled", casinoRiggerClient$ClientSettings.fakeMediaGameProfileEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaPlayerListEnabled = CasinoRiggerClient.A(jsonObject, "fakeMediaPlayerListEnabled", casinoRiggerClient$ClientSettings.fakeMediaPlayerListEnabled);
            casinoRiggerClient$ClientSettings.fakeMediaCustomName = CasinoRiggerClient.A(jsonObject, "fakeMediaCustomName", casinoRiggerClient$ClientSettings.fakeMediaCustomName);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnabled = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerEnabled", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnabled);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerCount = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerCount", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerCount);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemName = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerItemName", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemName);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerSourceItem = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerSourceItem", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerSourceItem);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemLore = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerItemLore", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemLore);
            casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnchantGlint = CasinoRiggerClient.A(jsonObject, "fakeSkeletonSpawnerEnchantGlint", casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnchantGlint);
            casinoRiggerClient$ClientSettings.scoreboardRigEnabled = CasinoRiggerClient.A(jsonObject, "scoreboardRigEnabled", casinoRiggerClient$ClientSettings.scoreboardRigEnabled);
            casinoRiggerClient$ClientSettings.scoreboardMoneyAdd = CasinoRiggerClient.A(jsonObject, "scoreboardMoneyAdd", casinoRiggerClient$ClientSettings.scoreboardMoneyAdd);
            casinoRiggerClient$ClientSettings.fakeScoreboardEnabled = CasinoRiggerClient.A(jsonObject, "fakeScoreboardEnabled", casinoRiggerClient$ClientSettings.fakeScoreboardEnabled);
            casinoRiggerClient$ClientSettings.fakeScoreboardTitle = CasinoRiggerClient.A(jsonObject, "fakeScoreboardTitle", casinoRiggerClient$ClientSettings.fakeScoreboardTitle);
            casinoRiggerClient$ClientSettings.fakeScoreboardMoney = CasinoRiggerClient.A(jsonObject, "fakeScoreboardMoney", casinoRiggerClient$ClientSettings.fakeScoreboardMoney);
            casinoRiggerClient$ClientSettings.fakeScoreboardShards = CasinoRiggerClient.A(jsonObject, "fakeScoreboardShards", casinoRiggerClient$ClientSettings.fakeScoreboardShards);
            casinoRiggerClient$ClientSettings.fakeScoreboardKills = CasinoRiggerClient.A(jsonObject, "fakeScoreboardKills", casinoRiggerClient$ClientSettings.fakeScoreboardKills);
            casinoRiggerClient$ClientSettings.fakeScoreboardDeaths = CasinoRiggerClient.A(jsonObject, "fakeScoreboardDeaths", casinoRiggerClient$ClientSettings.fakeScoreboardDeaths);
            casinoRiggerClient$ClientSettings.fakeScoreboardKeyall = CasinoRiggerClient.A(jsonObject, "fakeScoreboardKeyall", casinoRiggerClient$ClientSettings.fakeScoreboardKeyall);
            casinoRiggerClient$ClientSettings.fakeScoreboardPlaytime = CasinoRiggerClient.A(jsonObject, "fakeScoreboardPlaytime", casinoRiggerClient$ClientSettings.fakeScoreboardPlaytime);
            casinoRiggerClient$ClientSettings.fakeScoreboardTeam = CasinoRiggerClient.A(jsonObject, "fakeScoreboardTeam", casinoRiggerClient$ClientSettings.fakeScoreboardTeam);
            casinoRiggerClient$ClientSettings.fakeScoreboardFooter = CasinoRiggerClient.A(jsonObject, "fakeScoreboardFooter", casinoRiggerClient$ClientSettings.fakeScoreboardFooter);
            casinoRiggerClient$ClientSettings.solidSchematicEnabled = CasinoRiggerClient.A(jsonObject, "solidSchematicEnabled", casinoRiggerClient$ClientSettings.solidSchematicEnabled);
            casinoRiggerClient$ClientSettings.hideSnowLayer = CasinoRiggerClient.A(jsonObject, "hideSnowLayer", casinoRiggerClient$ClientSettings.hideSnowLayer);
            casinoRiggerClient$ClientSettings.schematicFilePath = CasinoRiggerClient.A(jsonObject, "schematicFilePath", casinoRiggerClient$ClientSettings.schematicFilePath);
            casinoRiggerClient$ClientSettings.spoofRateHz = CasinoRiggerClient.A(jsonObject, "spoofRateHz", casinoRiggerClient$ClientSettings.spoofRateHz);
            casinoRiggerClient$ClientSettings.activeRigMode = CasinoRiggerClient.A(jsonObject, "activeRigMode", casinoRiggerClient$ClientSettings.activeRigMode);
            casinoRiggerClient$ClientSettings.customTitle = CasinoRiggerClient.A(jsonObject, "customTitle", casinoRiggerClient$ClientSettings.customTitle);
            casinoRiggerClient$ClientSettings.activeProfileName = CasinoRiggerClient.A(jsonObject, "activeProfileName", casinoRiggerClient$ClientSettings.activeProfileName);
            casinoRiggerClient$ClientSettings.uiThemeIndex = CasinoRiggerClient.A(jsonObject, "uiThemeIndex", casinoRiggerClient$ClientSettings.uiThemeIndex);
            casinoRiggerClient$ClientSettings.legacyLocalKey = CasinoRiggerClient.A(jsonObject, "legacyLocalKey", casinoRiggerClient$ClientSettings.legacyLocalKey);
            casinoRiggerClient$ClientSettings.donutApiKey = CasinoRiggerClient.A(jsonObject, "donutApiKey", casinoRiggerClient$ClientSettings.donutApiKey);
            casinoRiggerClient$ClientSettings.donutApiUser = CasinoRiggerClient.A(jsonObject, "donutApiUser", casinoRiggerClient$ClientSettings.donutApiUser);
            return casinoRiggerClient$ClientSettings;
        }
        catch (Exception exception) {
            return new CasinoRiggerClient$ClientSettings();
        }
    }

    private static JsonObject A(JsonObject jsonObject) {
        String string;
        if (jsonObject == null) {
            return jsonObject;
        }
        String[] stringArray = \u00e7;
        int n = stringArray.length;
        int n2 = 0;
        while (n2 < n) {
            string = stringArray[n2];
            if (jsonObject.has(string)) {
                return jsonObject;
            }
            ++n2;
        }
        boolean bl = false;
        for (String object2 : jsonObject.keySet()) {
            if (object2 == null || !object2.matches("[lI1O0]+")) continue;
            bl = true;
            break;
        }
        if (!bl) {
            return jsonObject;
        }
        JsonObject jsonObject2 = new JsonObject();
        n2 = 0;
        while (n2 < \u00e7.length) {
            string = CasinoRiggerClient.g(n2);
            if (jsonObject.has(string)) {
                jsonObject2.add(\u00e7[n2], jsonObject.get(string));
            }
            ++n2;
        }
        return jsonObject2;
    }

    private static boolean n(String string) {
        if (string == null || string.isBlank()) {
            return false;
        }
        if (string.contains("\"openMenuKeyCode\"") || string.contains("\"activeRigMode\"")) {
            return false;
        }
        return string.contains("\"l\"") || string.contains("\"I\"") || string.contains("\"1\"") || string.contains("\"O\"") || string.contains("\"0\"");
    }

    private static String g(int n) {
        int n2 = n;
        StringBuilder stringBuilder = new StringBuilder();
        do {
            stringBuilder.append(T[n2 % T.length]);
        } while ((n2 /= T.length) != 0);
        return stringBuilder.toString();
    }

    private static int A(JsonObject jsonObject, String string, int n) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return n;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return n;
        }
        try {
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (jsonPrimitive.isNumber()) {
                    return jsonPrimitive.getAsInt();
                }
                if (jsonPrimitive.isString()) {
                    String string2 = jsonPrimitive.getAsString();
                    return Integer.parseInt(string2.trim());
                }
                if (jsonPrimitive.isBoolean()) {
                    return jsonPrimitive.getAsBoolean() ? 1 : 0;
                }
            }
        }
        catch (Exception exception) {}
        return n;
    }

    private static double A(JsonObject jsonObject, String string, double d) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return d;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return d;
        }
        try {
            if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
                if (jsonPrimitive.isNumber()) {
                    return jsonPrimitive.getAsDouble();
                }
                if (jsonPrimitive.isString()) {
                    String string2 = jsonPrimitive.getAsString();
                    return Double.parseDouble(string2.trim());
                }
            }
        }
        catch (Exception exception) {}
        return d;
    }

    private static boolean A(JsonObject jsonObject, String string, boolean bl) {
        block8: {
            String string2 = "";
            block9: {
                if (jsonObject == null || string == null || !jsonObject.has(string)) {
                    return bl;
                }
                JsonElement jsonElement = jsonObject.get(string);
                if (jsonElement == null || jsonElement.isJsonNull()) {
                    return bl;
                }
                try {
                    if (!jsonElement.isJsonPrimitive()) break block8;
                    JsonPrimitive jsonPrimitive = jsonElement.getAsJsonPrimitive();
                    if (jsonPrimitive.isBoolean()) {
                        return jsonPrimitive.getAsBoolean();
                    }
                    if (jsonPrimitive.isNumber()) {
                        return jsonPrimitive.getAsInt() != 0;
                    }
                    if (!jsonPrimitive.isString()) break block8;
                    string2 = jsonPrimitive.getAsString().trim();
                    if (!"true".equalsIgnoreCase(string2)) break block9;
                    return true;
                }
                catch (Exception exception) {}
            }
            if ("false".equalsIgnoreCase(string2)) {
                return false;
            }
        }
        return bl;
    }

    private static boolean A(JsonObject jsonObject, String string, String string2, boolean bl) {
        if (jsonObject != null && string != null && jsonObject.has(string)) {
            return CasinoRiggerClient.A(jsonObject, string, bl);
        }
        if (jsonObject != null && string2 != null && jsonObject.has(string2)) {
            return CasinoRiggerClient.A(jsonObject, string2, bl);
        }
        return bl;
    }

    private static String A(JsonObject jsonObject, String string, String string2) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return string2;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return string2;
        }
        try {
            return jsonElement.getAsString();
        }
        catch (Exception exception) {
            return string2;
        }
    }

    private static String A(JsonObject jsonObject, String string, String string2, String string3) {
        if (jsonObject != null && string != null && jsonObject.has(string)) {
            return CasinoRiggerClient.A(jsonObject, string, string3);
        }
        if (jsonObject != null && string2 != null && jsonObject.has(string2)) {
            return CasinoRiggerClient.A(jsonObject, string2, string3);
        }
        return string3;
    }

    private static int[] A(JsonObject jsonObject, String string, int[] nArray) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return nArray;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || !jsonElement.isJsonArray()) {
            return nArray;
        }
        JsonArray jsonArray = jsonElement.getAsJsonArray();
        if (nArray != null && jsonArray.size() != nArray.length) {
            return nArray;
        }
        int[] nArray2 = new int[jsonArray.size()];
        int n = 0;
        while (n < jsonArray.size()) {
            block11: {
                JsonElement jsonElement2 = jsonArray.get(n);
                if (jsonElement2 == null || jsonElement2.isJsonNull()) {
                    return nArray;
                }
                try {
                    if (jsonElement2.isJsonPrimitive()) {
                        JsonPrimitive jsonPrimitive = jsonElement2.getAsJsonPrimitive();
                        if (jsonPrimitive.isNumber()) {
                            nArray2[n] = jsonPrimitive.getAsInt();
                            break block11;
                        }
                        if (jsonPrimitive.isString()) {
                            nArray2[n] = Integer.parseInt(jsonPrimitive.getAsString().trim());
                            break block11;
                        }
                        if (jsonPrimitive.isBoolean()) {
                            nArray2[n] = jsonPrimitive.getAsBoolean() ? 1 : 0;
                            break block11;
                        }
                        return nArray;
                    }
                    return nArray;
                }
                catch (Exception exception) {
                    return nArray;
                }
            }
            ++n;
        }
        return nArray2;
    }

    private static int[] A(JsonObject jsonObject, String string, String string2, int[] nArray) {
        if (jsonObject != null && string != null && jsonObject.has(string)) {
            return CasinoRiggerClient.A(jsonObject, string, nArray);
        }
        if (jsonObject != null && string2 != null && jsonObject.has(string2)) {
            return CasinoRiggerClient.A(jsonObject, string2, nArray);
        }
        return nArray;
    }

    private static String[] A(JsonObject jsonObject, String string, String[] stringArray) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return stringArray;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return stringArray;
        }
        if (jsonElement.isJsonArray()) {
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            if (stringArray != null && jsonArray.size() != stringArray.length) {
                return stringArray;
            }
            String[] stringArray2 = new String[jsonArray.size()];
            int n = 0;
            while (n < jsonArray.size()) {
                JsonElement jsonElement2 = jsonArray.get(n);
                if (jsonElement2 == null || jsonElement2.isJsonNull()) {
                    return stringArray;
                }
                try {
                    stringArray2[n] = jsonElement2.getAsString();
                }
                catch (Exception exception) {
                    return stringArray;
                }
                ++n;
            }
            return stringArray2;
        }
        if (jsonElement.isJsonPrimitive()) {
            try {
                return new String[]{jsonElement.getAsString()};
            }
            catch (Exception exception) {
                return stringArray;
            }
        }
        return stringArray;
    }

    private static String[] A(JsonObject jsonObject, String string, String string2, String[] stringArray) {
        if (jsonObject != null && string != null && jsonObject.has(string)) {
            return CasinoRiggerClient.A(jsonObject, string, stringArray);
        }
        if (jsonObject != null && string2 != null && jsonObject.has(string2)) {
            return CasinoRiggerClient.A(jsonObject, string2, stringArray);
        }
        return stringArray;
    }

    private static List<String> A(JsonObject jsonObject, String string, List<String> list) {
        if (jsonObject == null || string == null || !jsonObject.has(string)) {
            return list;
        }
        JsonElement jsonElement = jsonObject.get(string);
        if (jsonElement == null || jsonElement.isJsonNull()) {
            return list;
        }
        if (jsonElement.isJsonArray()) {
            ArrayList<String> arrayList = new ArrayList<String>();
            JsonArray jsonArray = jsonElement.getAsJsonArray();
            for (JsonElement jsonElement2 : jsonArray) {
                if (jsonElement2 == null || jsonElement2.isJsonNull()) continue;
                try {
                    arrayList.add(jsonElement2.getAsString());
                }
                catch (Exception exception) {
                    return list;
                }
            }
            return arrayList;
        }
        if (jsonElement.isJsonPrimitive()) {
            try {
                return List.of(jsonElement.getAsString());
            }
            catch (Exception exception) {
                return list;
            }
        }
        return list;
    }

    private static List<String> A(List<String> list, List<String> list2) {
        if (list == null) {
            return new ArrayList<String>(list2);
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string : list) {
            arrayList.add(string == null ? "" : string);
        }
        return arrayList.isEmpty() ? new ArrayList<String>(list2) : arrayList;
    }

    public static List<String> a() {
        return List.of("", "\u00a7fInteract with Spawn Egg:", " \u00a7eSets Mob Type", "\u00a7fSkeleton", "\u00a77Worth: \u00a7a$0");
    }

    private static int V(int n) {
        return Math.max(1, Math.min(5000, n));
    }

    private static String A(String string, String string2) {
        Object object;
        Object object2 = object = string == null || string.isBlank() ? string2 : string.trim();
        if (object == null || ((String)object).isBlank()) {
            object = "minecraft:cobblestone";
        }
        if (!((String)object).contains(":")) {
            object = "minecraft:" + (String)object;
        }
        return ((String)object).toLowerCase(Locale.ROOT);
    }

    private void w() {
        CasinoRiggerClient$ClientSettings casinoRiggerClient$ClientSettings = new CasinoRiggerClient$ClientSettings();
        casinoRiggerClient$ClientSettings.openMenuKeyCode = 79;
        casinoRiggerClient$ClientSettings.openExternalOverlayKeyCode = this.\u00a2;
        casinoRiggerClient$ClientSettings.togglePaperKeyCode = this.Y;
        casinoRiggerClient$ClientSettings.switchSideKeyCode = this.l;
        casinoRiggerClient$ClientSettings.cycleModeKeyCode = this.c;
        casinoRiggerClient$ClientSettings.cycleModeUpKeyCode = this.c;
        casinoRiggerClient$ClientSettings.cycleModeDownKeyCode = this.\u011d;
        casinoRiggerClient$ClientSettings.toggleFiftyFiftyKeyCode = this.\u00e5;
        casinoRiggerClient$ClientSettings.fiftyQuickMoveKeyCode = this.\u00c7;
        casinoRiggerClient$ClientSettings.triggerRussianRouletteKeyCode = this.J;
        casinoRiggerClient$ClientSettings.toggleOverlayKeyCode = this.x;
        casinoRiggerClient$ClientSettings.toggleAllRigsKeyCode = this.\u00c4;
        casinoRiggerClient$ClientSettings.toggleBlackjackKeyCode = this.\u0106;
        casinoRiggerClient$ClientSettings.A = this.\u00cc;
        casinoRiggerClient$ClientSettings.toggleFakePayKeyCode = this.\u00e3;
        casinoRiggerClient$ClientSettings.toggleFortyFiveTenKeyCode = this.\u00eb;
        casinoRiggerClient$ClientSettings.switchFortyFiveTenKeyCode = this.b;
        casinoRiggerClient$ClientSettings.toggleFakeSkeletonSpawnerKeyCode = this.\u00c1;
        casinoRiggerClient$ClientSettings.clearBlackjackForceKeyCode = this.i;
        casinoRiggerClient$ClientSettings.universalFromHandKeyCode = this.V;
        casinoRiggerClient$ClientSettings.blackjackForceKeyCodes = (int[])this.\u00f4.clone();
        casinoRiggerClient$ClientSettings.blackjackForcePrimaryKeyCodes = (int[])this.\u00f4.clone();
        casinoRiggerClient$ClientSettings.blackjackForceSecondaryKeyCodes = (int[])this.\u00ea.clone();
        casinoRiggerClient$ClientSettings.overlayEnabled = this.\u00d4;
        casinoRiggerClient$ClientSettings.riggingEnabled = this.u;
        casinoRiggerClient$ClientSettings.fakePayEnabled = this.\u010a;
        casinoRiggerClient$ClientSettings.safetyPayEnabled = this.F;
        casinoRiggerClient$ClientSettings.safetyPayThreshold = this.\u00aa;
        casinoRiggerClient$ClientSettings.fakeMediaEnabled = this.\u0116;
        casinoRiggerClient$ClientSettings.fakeMediaMasterEnabled = this.\u00e9;
        casinoRiggerClient$ClientSettings.fakeMediaUseCustomName = this.Z;
        casinoRiggerClient$ClientSettings.fakeMediaBadgeEnabled = this.\u00f2;
        casinoRiggerClient$ClientSettings.fakeMediaChatReplacementEnabled = this.n;
        casinoRiggerClient$ClientSettings.fakeMediaGameProfileEnabled = this.v;
        casinoRiggerClient$ClientSettings.fakeMediaPlayerListEnabled = this.\u00ca;
        casinoRiggerClient$ClientSettings.fakeMediaCustomName = this.r;
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnabled = this.R;
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerCount = this.D;
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemName = this.C;
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerSourceItem = this.\u0103;
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerItemLore = new ArrayList<String>(this.G);
        casinoRiggerClient$ClientSettings.fakeSkeletonSpawnerEnchantGlint = this.\u011f;
        casinoRiggerClient$ClientSettings.scoreboardRigEnabled = this.e;
        casinoRiggerClient$ClientSettings.scoreboardMoneyAdd = this.\u00c5;
        casinoRiggerClient$ClientSettings.fakeScoreboardEnabled = this.\u011b;
        casinoRiggerClient$ClientSettings.fakeScoreboardTitle = this.\u010f;
        casinoRiggerClient$ClientSettings.fakeScoreboardMoney = this.\u00f5;
        casinoRiggerClient$ClientSettings.fakeScoreboardShards = this.p;
        casinoRiggerClient$ClientSettings.fakeScoreboardKills = this.\u00d3;
        casinoRiggerClient$ClientSettings.fakeScoreboardDeaths = this.\u0110;
        casinoRiggerClient$ClientSettings.fakeScoreboardKeyall = this.q;
        casinoRiggerClient$ClientSettings.fakeScoreboardPlaytime = this.\u0101;
        casinoRiggerClient$ClientSettings.fakeScoreboardTeam = this.H;
        casinoRiggerClient$ClientSettings.fakeScoreboardFooter = this.\u0108;
        casinoRiggerClient$ClientSettings.solidSchematicEnabled = this.\u0100;
        casinoRiggerClient$ClientSettings.hideSnowLayer = this.\u00ff;
        casinoRiggerClient$ClientSettings.schematicFilePath = this.\u00db;
        casinoRiggerClient$ClientSettings.spoofRateHz = this.\u00e0;
        casinoRiggerClient$ClientSettings.activeRigMode = this.\u0117.name();
        casinoRiggerClient$ClientSettings.customTitle = this.S;
        casinoRiggerClient$ClientSettings.activeProfileName = this.\u00e4;
        casinoRiggerClient$ClientSettings.uiThemeIndex = this.\u00dd;
        casinoRiggerClient$ClientSettings.legacyLocalKey = this.M;
        casinoRiggerClient$ClientSettings.donutApiKey = this.\u00c3;
        casinoRiggerClient$ClientSettings.donutApiUser = this.\u00a4;
        try {
            Throwable throwable = null;
            Object var3_5 = null;
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(\u00a5, new OpenOption[0]);){
                \u00da.toJson((Object)casinoRiggerClient$ClientSettings, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to save key config", iOException);
        }
    }

    public void i() {
        this.w();
    }

    private void m() {
        if (!Files.exists(\u0115, new LinkOption[0])) {
            this.\u00fe();
            return;
        }
        try {
            String string = Files.readString(\u0115);
            JsonElement jsonElement = JsonParser.parseString(string);
            if (jsonElement == null || !jsonElement.isJsonObject()) {
                \u00f1.warn("Item config was not a JSON object, using defaults.");
                return;
            }
            JsonObject jsonObject = jsonElement.getAsJsonObject();
            ItemSettings itemSettings = new ItemSettings();
            itemSettings.paperHostWins = CasinoRiggerClient.A(jsonObject, "paperHostWins", "l", itemSettings.paperHostWins);
            itemSettings.paperUniversalItems = CasinoRiggerClient.A(jsonObject, "paperUniversalItems", "I", itemSettings.paperUniversalItems);
            itemSettings.paperSingleItem = CasinoRiggerClient.A(jsonObject, "paperSingleItem", "1", itemSettings.paperSingleItem);
            itemSettings.paperHostSuffix = CasinoRiggerClient.A(jsonObject, "paperHostSuffix", "O", itemSettings.paperHostSuffix);
            itemSettings.paperViewerSuffix = CasinoRiggerClient.A(jsonObject, "paperViewerSuffix", "0", itemSettings.paperViewerSuffix);
            itemSettings.paperSingleLeftItemId = CasinoRiggerClient.A(jsonObject, "paperSingleLeftItemId", "lI", itemSettings.paperSingleLeftItemId);
            itemSettings.paperSingleRightItemId = CasinoRiggerClient.A(jsonObject, "paperSingleRightItemId", "II", itemSettings.paperSingleRightItemId);
            itemSettings.paperHostItemIds = CasinoRiggerClient.A(jsonObject, "paperHostItemIds", "1I", itemSettings.paperHostItemIds);
            itemSettings.paperViewerItemIds = CasinoRiggerClient.A(jsonObject, "paperViewerItemIds", "OI", itemSettings.paperViewerItemIds);
            itemSettings.fiftyLeftItemId = CasinoRiggerClient.A(jsonObject, "fiftyLeftItemId", "0I", itemSettings.fiftyLeftItemId);
            itemSettings.fiftyRightItemId = CasinoRiggerClient.A(jsonObject, "fiftyRightItemId", "l1", itemSettings.fiftyRightItemId);
            itemSettings.fortyFiveTenFirstItemId = CasinoRiggerClient.A(jsonObject, "fortyFiveTenFirstItemId", "I1", itemSettings.fortyFiveTenFirstItemId);
            itemSettings.fortyFiveTenSecondItemId = CasinoRiggerClient.A(jsonObject, "fortyFiveTenSecondItemId", "11", itemSettings.fortyFiveTenSecondItemId);
            itemSettings.fortyFiveTenMiddleItemId = CasinoRiggerClient.A(jsonObject, "fortyFiveTenMiddleItemId", "O1", itemSettings.fortyFiveTenMiddleItemId);
            itemSettings.fortyFiveTenWinner = CasinoRiggerClient.A(jsonObject, "fortyFiveTenWinner", "01", itemSettings.fortyFiveTenWinner);
            itemSettings.fortyFiveTenSlotTargets = CasinoRiggerClient.A(jsonObject, "fortyFiveTenSlotTargets", "lO", itemSettings.fortyFiveTenSlotTargets);
            itemSettings.russianTriggerItemId = CasinoRiggerClient.A(jsonObject, "russianTriggerItemId", "IO", itemSettings.russianTriggerItemId);
            itemSettings.russianNormalItemId = CasinoRiggerClient.A(jsonObject, "russianNormalItemId", "1O", itemSettings.russianNormalItemId);
            itemSettings.blackjackMapTemplateIds = CasinoRiggerClient.A(jsonObject, "blackjackMapTemplateIds", "OO", itemSettings.blackjackMapTemplateIds);
            itemSettings.A = CasinoRiggerClient.A(jsonObject, "baccaratMapTemplateIds", itemSettings.A);
            PaperWinnerTracker paperWinnerTracker = PaperWinnerTracker.I();
            FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
            DispenserRoles dispenserRoles = DispenserRoles.A();
            BaccaratRig baccaratRig = BaccaratRig.D();
            paperWinnerTracker.D = itemSettings.paperHostWins;
            paperWinnerTracker.B(itemSettings.paperHostSuffix);
            paperWinnerTracker.A(itemSettings.paperViewerSuffix);
            paperWinnerTracker.A(itemSettings.paperSingleItem);
            paperWinnerTracker.K = this.A(itemSettings.paperSingleLeftItemId, paperWinnerTracker.K);
            paperWinnerTracker.I = this.A(itemSettings.paperSingleRightItemId, paperWinnerTracker.I);
            paperWinnerTracker.C(itemSettings.paperUniversalItems);
            this.A(paperWinnerTracker, itemSettings.paperHostItemIds, true);
            if (!itemSettings.paperUniversalItems) {
                this.A(paperWinnerTracker, itemSettings.paperViewerItemIds, false);
            }
            fiftyFiftyRig.M = this.A(itemSettings.fiftyLeftItemId, fiftyFiftyRig.M);
            fiftyFiftyRig.K = this.A(itemSettings.fiftyRightItemId, fiftyFiftyRig.K);
            dispenserRoles.K = this.A(itemSettings.fortyFiveTenFirstItemId, dispenserRoles.K);
            dispenserRoles.L = this.A(itemSettings.fortyFiveTenSecondItemId, dispenserRoles.L);
            dispenserRoles.B = this.A(itemSettings.fortyFiveTenMiddleItemId, dispenserRoles.B);
            dispenserRoles.E = this.A(itemSettings.fortyFiveTenWinner, dispenserRoles.E);
            dispenserRoles.A(itemSettings.fortyFiveTenSlotTargets);
            baccaratRig.G = this.A(itemSettings.russianTriggerItemId, baccaratRig.G);
            baccaratRig.F = this.A(itemSettings.russianNormalItemId, baccaratRig.F);
            this.A(itemSettings.blackjackMapTemplateIds);
            this.B(itemSettings.A);
        }
        catch (Exception exception) {
            \u00f1.warn("Failed to read item config, using defaults", exception);
        }
    }

    private void \u00dd() {
        if (!Files.exists(\u0111, new LinkOption[0])) {
            this.r();
            return;
        }
        try {
            Throwable throwable = null;
            Object var2_4 = null;
            try (BufferedReader bufferedReader = Files.newBufferedReader(\u0111);){
                State5 state5 = \u00da.fromJson((Reader)bufferedReader, State5.class);
                this.\u00cb.clear();
                if (state5 != null) {
                    this.\u00e1 = state5.enabled;
                    if (state5.entries != null) {
                        this.\u00cb.addAll(state5.entries);
                    }
                }
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to read loot config, using defaults", iOException);
        }
        this.I();
    }

    private void r() {
        State5 state5 = new State5();
        state5.enabled = this.\u00e1;
        state5.entries = new ArrayList<State2>(this.\u00cb);
        try {
            Throwable throwable = null;
            Object var3_5 = null;
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(\u0111, new OpenOption[0]);){
                \u00da.toJson((Object)state5, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to save loot config", iOException);
        }
    }

    public void f() {
        \u00f1.info("launchExternalOverlay() called. License locked: " + this.d);
        if (this.d) {
            \u00f1.warn("External overlay launch blocked: license feature is locked");
            return;
        }
        try {
            \u00f1.info("Attempting to launch external overlay process with state path: " + String.valueOf(\u011e));
            boolean bl = DispenserStateSnapshot.B(\u011e);
            if (!bl) {
                \u00f1.warn("External overlay process launch failed; falling back to in-process overlay.");
                bl = DispenserStateSnapshot.A(\u011e);
            }
            if (!bl) {
                \u00f1.warn("Failed to launch external overlay.");
            } else {
                \u00f1.info("External overlay launched successfully");
            }
        }
        catch (Exception exception) {
            \u00f1.error("Error launching external overlay", exception);
        }
    }

    public void \u00fe() {
        if (this.d) {
            return;
        }
        ItemSettings itemSettings = new ItemSettings();
        this.A(itemSettings);
        try {
            if (\u0115.getParent() != null) {
                Files.createDirectories(\u0115.getParent(), new FileAttribute[0]);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to create config directory for item config", iOException);
        }
        try {
            Throwable throwable = null;
            Object var3_6 = null;
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(\u0115, new OpenOption[0]);){
                \u00da.toJson((Object)itemSettings, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to save item config", iOException);
        }
        this.q();
    }

    private void A(ItemSettings itemSettings) {
        if (itemSettings == null) {
            return;
        }
        PaperWinnerTracker paperWinnerTracker = PaperWinnerTracker.I();
        FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
        DispenserRoles dispenserRoles = DispenserRoles.A();
        BaccaratRig baccaratRig = BaccaratRig.D();
        itemSettings.paperHostWins = paperWinnerTracker.D;
        itemSettings.paperUniversalItems = paperWinnerTracker.A();
        itemSettings.paperSingleItem = paperWinnerTracker.G();
        itemSettings.paperHostSuffix = paperWinnerTracker.K();
        itemSettings.paperViewerSuffix = paperWinnerTracker.F();
        itemSettings.paperSingleLeftItemId = this.C(paperWinnerTracker.K);
        itemSettings.paperSingleRightItemId = this.C(paperWinnerTracker.I);
        itemSettings.paperHostItemIds = this.A(paperWinnerTracker, true);
        itemSettings.paperViewerItemIds = this.A(paperWinnerTracker, false);
        itemSettings.fiftyLeftItemId = this.C(fiftyFiftyRig.M);
        itemSettings.fiftyRightItemId = this.C(fiftyFiftyRig.K);
        itemSettings.fortyFiveTenFirstItemId = this.C(dispenserRoles.K);
        itemSettings.fortyFiveTenSecondItemId = this.C(dispenserRoles.L);
        itemSettings.fortyFiveTenMiddleItemId = this.C(dispenserRoles.B);
        itemSettings.fortyFiveTenWinner = dispenserRoles.E.name();
        itemSettings.fortyFiveTenSlotTargets = dispenserRoles.C();
        itemSettings.russianTriggerItemId = this.C(baccaratRig.G);
        itemSettings.russianNormalItemId = this.C(baccaratRig.F);
        itemSettings.blackjackMapTemplateIds = this.\u00c2();
        itemSettings.A = this.J();
    }

    private void B(ItemSettings itemSettings) {
        if (itemSettings == null) {
            return;
        }
        PaperWinnerTracker paperWinnerTracker = PaperWinnerTracker.I();
        FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
        DispenserRoles dispenserRoles = DispenserRoles.A();
        BaccaratRig baccaratRig = BaccaratRig.D();
        paperWinnerTracker.D = itemSettings.paperHostWins;
        paperWinnerTracker.B(itemSettings.paperHostSuffix);
        paperWinnerTracker.A(itemSettings.paperViewerSuffix);
        paperWinnerTracker.A(itemSettings.paperSingleItem);
        paperWinnerTracker.K = this.A(itemSettings.paperSingleLeftItemId, paperWinnerTracker.K);
        paperWinnerTracker.I = this.A(itemSettings.paperSingleRightItemId, paperWinnerTracker.I);
        paperWinnerTracker.C(itemSettings.paperUniversalItems);
        this.A(paperWinnerTracker, itemSettings.paperHostItemIds, true);
        if (!itemSettings.paperUniversalItems) {
            this.A(paperWinnerTracker, itemSettings.paperViewerItemIds, false);
        }
        fiftyFiftyRig.M = this.A(itemSettings.fiftyLeftItemId, fiftyFiftyRig.M);
        fiftyFiftyRig.K = this.A(itemSettings.fiftyRightItemId, fiftyFiftyRig.K);
        dispenserRoles.K = this.A(itemSettings.fortyFiveTenFirstItemId, dispenserRoles.K);
        dispenserRoles.L = this.A(itemSettings.fortyFiveTenSecondItemId, dispenserRoles.L);
        dispenserRoles.B = this.A(itemSettings.fortyFiveTenMiddleItemId, dispenserRoles.B);
        dispenserRoles.E = this.A(itemSettings.fortyFiveTenWinner, dispenserRoles.E);
        dispenserRoles.A(itemSettings.fortyFiveTenSlotTargets);
        baccaratRig.G = this.A(itemSettings.russianTriggerItemId, baccaratRig.G);
        baccaratRig.F = this.A(itemSettings.russianNormalItemId, baccaratRig.F);
        this.A(itemSettings.blackjackMapTemplateIds);
        this.B(itemSettings.A);
    }

    private void U() {
        this.\u00cf.clear();
        if (!Files.exists(h, new LinkOption[0])) {
            this.\u00f0();
            this.\u00aa();
            return;
        }
        try {
            Throwable throwable = null;
            Object var2_4 = null;
            try (BufferedReader bufferedReader = Files.newBufferedReader(h);){
                KeyProfile keyProfile = \u00da.fromJson((Reader)bufferedReader, KeyProfile.class);
                if (keyProfile != null && keyProfile.profiles != null) {
                    this.\u00cf.addAll(keyProfile.profiles);
                }
                if (keyProfile != null && keyProfile.activeProfileName != null && !keyProfile.activeProfileName.isBlank()) {
                    this.\u00e4 = keyProfile.activeProfileName.trim();
                }
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to read profiles config", iOException);
        }
        this.\u00f0();
        this.recoveredHelper();
    }

    private void \u00aa() {
        KeyProfile keyProfile = new KeyProfile();
        keyProfile.activeProfileName = this.\u00e4;
        keyProfile.profiles = new ArrayList<Profile>(this.\u00cf);
        try {
            Throwable throwable = null;
            Object var3_5 = null;
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(h, new OpenOption[0]);){
                \u00da.toJson((Object)keyProfile, (Appendable)bufferedWriter);
            }
            catch (Throwable throwable2) {
                if (throwable == null) {
                    throwable = throwable2;
                } else if (throwable != throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow(throwable);
            }
        }
        catch (IOException iOException) {
            \u00f1.warn("Failed to save profiles config", iOException);
        }
    }

    private void \u00f0() {
        if (this.\u00cf.isEmpty()) {
            Profile profile = new Profile();
            profile.name = this.\u00e4 == null || this.\u00e4.isBlank() ? "Default" : this.\u00e4;
            profile.itemConfig = new ItemSettings();
            this.A(profile.itemConfig);
            this.\u00cf.add(profile);
        }
        if (this.\u00e4 == null || this.\u00e4.isBlank()) {
            this.\u00e4 = this.\u00cf.get((int)0).name;
        }
    }

    private void recoveredHelper() {
        Profile profile = this.Z(this.\u00e4);
        if (profile == null || profile.itemConfig == null) {
            return;
        }
        this.B(profile.itemConfig);
        this.\u00fe();
    }

    private void q() {
        Profile profile = this.Z(this.\u00e4);
        if (profile == null) {
            return;
        }
        if (profile.itemConfig == null) {
            profile.itemConfig = new ItemSettings();
        }
        this.A(profile.itemConfig);
        this.\u00aa();
    }

    private Profile Z(String string) {
        if (string == null) {
            return null;
        }
        for (Profile profile : this.\u00cf) {
            if (profile == null || !string.equalsIgnoreCase(profile.name)) continue;
            return profile;
        }
        return null;
    }

    private Item A(String string, Item item) {
        if (string == null || string.isBlank()) {
            return item;
        }
        try {
            Identifier identifier = Identifier.of((String)string);
            return (Item)Registries.ITEM.get(identifier);
        }
        catch (Exception exception) {
            return item;
        }
    }

    private String C(Item item) {
        return Registries.ITEM.getId(item).toString();
    }

    private void A(PaperWinnerTracker paperWinnerTracker, String[] stringArray, boolean bl) {
        if (paperWinnerTracker == null || stringArray == null || stringArray.length < 9) {
            return;
        }
        int n = 0;
        while (n < 9) {
            Item item = paperWinnerTracker.A(bl, n);
            Item item2 = this.A(stringArray[n], item);
            paperWinnerTracker.A(bl, n, item2);
            ++n;
        }
    }

    private String[] A(PaperWinnerTracker paperWinnerTracker, boolean bl) {
        String[] stringArray = new String[9];
        int n = 0;
        while (n < 9) {
            Item item = paperWinnerTracker != null ? paperWinnerTracker.A(bl, n) : Items.PAPER;
            stringArray[n] = this.C(item);
            ++n;
        }
        return stringArray;
    }

    private void A(int[] nArray) {
        this.A(nArray, false);
    }

    private void B(int[] nArray) {
        this.A(nArray, true);
    }

    private void A(int[] nArray, boolean bl) {
        BlackjackRig blackjackRig = BlackjackRig.R();
        int n = 1;
        while (n <= 10) {
            int n2 = nArray != null && nArray.length >= n ? nArray[n - 1] : -1;
            blackjackRig.A(n, n2, bl);
            ++n;
        }
    }

    private int[] \u00c2() {
        return this.S(false);
    }

    private int[] J() {
        return this.S(true);
    }

    private int[] S(boolean bl) {
        BlackjackRig blackjackRig = BlackjackRig.R();
        int[] nArray = new int[10];
        int n = 1;
        while (n <= 10) {
            nArray[n - 1] = blackjackRig.A(n, bl);
            ++n;
        }
        return nArray;
    }

    public void v() {
        this.\u00fa = 79;
        this.\u00a2 = 79;
        this.Y = 89;
        this.l = 85;
        this.c = 266;
        this.\u011d = 267;
        this.\u00e5 = 73;
        this.\u00c7 = -1;
        this.J = 74;
        this.x = 72;
        this.\u00c4 = 77;
        this.\u0106 = 80;
        this.\u00cc = -1;
        this.\u00e3 = 76;
        this.\u00eb = 71;
        this.b = 86;
        this.\u00c1 = 78;
        this.i = 75;
        this.V = 66;
        this.\u00f4 = CasinoRiggerClient.\u00da();
        this.\u00ea = CasinoRiggerClient.\u00e0();
        this.\u00d4 = true;
        this.u = true;
        this.\u010a = false;
        this.F = false;
        this.\u00aa = "10K";
        this.\u0116 = false;
        this.e = false;
        this.\u00c5 = 0.0;
        this.\u011b = false;
        this.\u010f = "HT_5";
        this.\u00f5 = "181.76K";
        this.p = "220";
        this.\u00d3 = "37";
        this.\u0110 = "4";
        this.q = "59m 59s";
        this.\u0101 = "3h 12m";
        this.H = "CoreRigsTeam!";
        this.\u0108 = "REGION HERE";
        this.\u00c3 = "";
        this.\u00a4 = "";
        this.\u0100 = false;
        this.\u00ff = false;
        this.\u00e0 = 240;
        this.\u010b = false;
        this.\u0117 = RigMode.PAPER;
        this.\u011c = RigMode.PAPER;
        this.S = "Nova Client";
        this.\u00e4 = "Default";
        this.\u00dd = 0;
        this.\u00e7();
        this.w();
    }

    public int \u00ec() {
        return this.\u00fa;
    }

    public void B(int n) {
        this.\u00fa = 79;
        this.w();
    }

    public int s() {
        return this.\u00a2;
    }

    public void Y(int n) {
        this.\u00a2 = n;
        this.w();
    }

    public int E() {
        return this.Y;
    }

    public void X(int n) {
        this.Y = n;
        this.w();
    }

    public int \u00c8() {
        return this.l;
    }

    public void E(int n) {
        this.l = n;
        this.w();
    }

    public int C() {
        return this.c;
    }

    public void R(int n) {
        this.c = n;
        this.w();
    }

    public int S() {
        return this.\u011d;
    }

    public void J(int n) {
        this.\u011d = n;
        this.w();
    }

    public int \u00e6() {
        return this.\u00e5;
    }

    public void D(int n) {
        this.\u00e5 = n;
        this.w();
    }

    public int \u00f9() {
        return this.\u00c7;
    }

    public void Q(int n) {
        this.\u00c7 = n;
        this.w();
    }

    public String C(int n) {
        if (n < 0) {
            int n2;
            if (CasinoRiggerClient.T(n) && (n2 = CasinoRiggerClient.Z(n)) >= 0) {
                return "Mouse" + (n2 + 1);
            }
            return "UNBOUND";
        }
        KeyInput keyInput = new KeyInput(n, 0, 0);
        return InputUtil.fromKeyCode((KeyInput)keyInput).getLocalizedText().getString();
    }

    public static int e(int n) {
        if (n < 0) {
            return -1;
        }
        return -(1000 + n);
    }

    private static int Z(int n) {
        if (!CasinoRiggerClient.T(n)) {
            return -1;
        }
        return -n - 1000;
    }

    private static boolean T(int n) {
        return n <= -1000;
    }

    public int W() {
        return this.J;
    }

    public void A(int n) {
        this.J = n;
        this.w();
    }

    public int A() {
        return this.x;
    }

    public void F(int n) {
        this.x = n;
        this.w();
    }

    public boolean z() {
        return !this.d && this.\u00d4;
    }

    public void C(boolean bl) {
        if (this.\u00d4 == bl) {
            return;
        }
        this.\u00d4 = bl;
        this.w();
    }

    public int G() {
        return this.\u00e3;
    }

    public void recoveredHelper(int n) {
        this.\u00e3 = n;
        this.w();
    }

    public boolean \u00a4() {
        return this.\u010a;
    }

    public void I(boolean bl) {
        if (this.\u010a == bl) {
            return;
        }
        this.\u010a = bl;
        this.w();
        this.\u00cd();
    }

    public boolean \u00d2() {
        return this.F;
    }

    public void M(boolean bl) {
        if (this.F == bl) {
            return;
        }
        this.F = bl;
        this.w();
        this.\u00cd();
    }

    public String \u00d1() {
        return this.\u00aa;
    }

    public void i(String string) {
        String string2 = CasinoRiggerClient.D(string, this.\u00aa);
        if (string2 == null || string2.isBlank()) {
            string2 = "10K";
        }
        this.\u00aa = string2;
        this.w();
    }

    public boolean j() {
        return this.\u0116;
    }

    public void F(boolean bl) {
        this.\u0116 = bl;
        if (!bl) {
            this.\u00e9 = false;
        } else if (!this.\u00e9) {
            this.\u00e9 = true;
        }
        this.w();
    }

    public boolean \u00e5() {
        return this.\u00e9;
    }

    public void K(boolean bl) {
        this.\u00e9 = bl;
        this.w();
    }

    public boolean \u00fd() {
        return this.Z;
    }

    public void D(boolean bl) {
        this.Z = bl;
        this.w();
    }

    public boolean \u00c5() {
        return this.\u00f2;
    }

    public void G(boolean bl) {
        this.\u00f2 = bl;
        this.w();
    }

    public boolean M() {
        return this.n;
    }

    public void E(boolean bl) {
        this.n = bl;
        this.w();
    }

    public boolean \u00d8() {
        return this.v;
    }

    public void A(boolean bl) {
        this.v = bl;
        this.w();
    }

    public boolean u() {
        return this.\u00ca;
    }

    public void Q(boolean bl) {
        this.\u00ca = bl;
        this.w();
    }

    public String l() {
        return this.r;
    }

    public void B(String string) {
        String string2 = CasinoRiggerClient.D(string, "YourName");
        this.r = string2 == null || string2.isBlank() ? "YourName" : string2;
        this.w();
    }

    public boolean \u00ef() {
        return this.R;
    }

    public void U(boolean bl) {
        this.R = bl;
        this.w();
    }

    public int x() {
        return this.\u00c1;
    }

    public void O(int n) {
        this.\u00c1 = n;
        this.w();
    }

    public int \u00f3() {
        return this.D;
    }

    public void I(int n) {
        this.D = CasinoRiggerClient.V(n);
        this.w();
    }

    public String p() {
        return this.C;
    }

    public void V(String string) {
        String string2 = CasinoRiggerClient.D(string, "\u00a7dSpawner");
        this.C = string2 == null || string2.isBlank() ? "\u00a7dSpawner" : string2;
        this.w();
    }

    public String o() {
        return this.\u0103;
    }

    public void F(String string) {
        this.\u0103 = CasinoRiggerClient.A(string, "minecraft:cobblestone");
        this.w();
    }

    public List<String> \u00e4() {
        return new ArrayList<String>(this.G);
    }

    public void A(List<String> list) {
        this.G = CasinoRiggerClient.A(list, CasinoRiggerClient.a());
        this.w();
    }

    public boolean P() {
        return this.\u011f;
    }

    public void V(boolean bl) {
        this.\u011f = bl;
        this.w();
    }

    public int \u00b5() {
        return this.\u00eb;
    }

    public void L(int n) {
        this.\u00eb = n;
        this.w();
    }

    public int \u00d6() {
        return this.b;
    }

    public void W(int n) {
        this.b = n;
        this.w();
    }

    public boolean \u00c0() {
        return !this.d && this.u;
    }

    public void N(boolean bl) {
        if (this.u == bl) {
            return;
        }
        this.u = bl;
        this.\u00e7();
        this.w();
    }

    public int \u00d3() {
        return this.\u00c4;
    }

    public void H(int n) {
        this.\u00c4 = n;
        this.w();
    }

    public int \u00ca() {
        return this.\u0106;
    }

    public void f(int n) {
        this.\u0106 = n;
        this.w();
    }

    public int h() {
        return this.\u00cc;
    }

    public void M(int n) {
        this.\u00cc = n;
        this.w();
    }

    public int \u00c6() {
        return this.i;
    }

    public void a(int n) {
        this.i = n;
        this.w();
    }

    public int Q() {
        return this.V;
    }

    public void U(int n) {
        this.V = n;
        this.w();
    }

    public int N(int n) {
        if (n < 1 || n > 10) {
            return -1;
        }
        return this.\u00f4[n - 1];
    }

    public int c(int n) {
        if (n < 1 || n > 10) {
            return -1;
        }
        return this.\u00ea[n - 1];
    }

    public void A(int n, int n2, int n3) {
        if (n < 1 || n > 10) {
            return;
        }
        this.\u00f4[n - 1] = n2;
        this.\u00ea[n - 1] = n3;
        this.w();
    }

    public void D() {
        this.\u00f4 = CasinoRiggerClient.\u00da();
        this.\u00ea = CasinoRiggerClient.\u00e0();
        this.w();
    }

    public int \u00e1() {
        return this.\u00dd;
    }

    public void G(int n) {
        this.\u00dd = n;
        this.w();
    }

    public int Z() {
        return this.\u00e0;
    }

    public int \u00f1() {
        return 20;
    }

    public int R() {
        return 720;
    }

    public void S(int n) {
        int n2 = this.b(n);
        if (n2 == this.\u00e0) {
            return;
        }
        this.\u00e0 = n2;
        this.\u010b = false;
        this.w();
    }

    public boolean K() {
        return false;
    }

    public void L(boolean bl) {
        this.e = false;
        this.\u00c5 = 0.0;
        this.\u011b = false;
        this.N(MinecraftClient.getInstance());
        this.w();
    }

    public double \u00f4() {
        return this.\u00c5;
    }

    public void D(double d) {
        this.\u00c5 = 0.0;
        this.w();
    }

    public boolean \u00a3() {
        return this.\u011b;
    }

    public void P(boolean bl) {
        this.\u011b = bl;
        if (bl) {
            this.J(true);
        } else {
            this.N(MinecraftClient.getInstance());
        }
        this.w();
    }

    public String \u00d5() {
        return this.\u010f;
    }

    public boolean A(ScoreboardObjective scoreboardObjective) {
        return scoreboardObjective != null && \u0118.equals(scoreboardObjective.getName());
    }

    public Text \u00c4() {
        String string = this.\u010f;
        if (string == null || string.isBlank()) {
            return Text.empty();
        }
        return this.e(string);
    }

    public void d(String string) {
        this.\u010f = CasinoRiggerClient.D(string, this.\u010f);
        this.w();
        this.J(false);
    }

    public String \u00c9() {
        return this.\u00f5;
    }

    public void R(String string) {
        this.\u00f5 = CasinoRiggerClient.D(string, this.\u00f5);
        this.w();
        this.J(false);
    }

    public void C(double d) {
        double d2;
        if (!this.\u011b || !Double.isFinite(d) || Math.abs(d) < 1.0E-7) {
            return;
        }
        double d3 = this.S(this.\u00f5);
        if (!Double.isFinite(d3)) {
            d3 = 0.0;
        }
        if (!Double.isFinite(d2 = d3 + d)) {
            return;
        }
        if (d2 < 0.0) {
            d2 = 0.0;
        }
        this.\u00f5 = this.B(d2);
        this.w();
        this.J(false);
    }

    public boolean j(String string) {
        if (FakeSkeletonSpawner.D().A(string)) {
            return true;
        }
        return LegacyFakePay.B(string, this);
    }

    public boolean K(String string) {
        if (DisabledPaymentConcealment.C()) {
            return false;
        }
        if (FakeSkeletonSpawner.D().A("/" + string)) {
            return true;
        }
        return LegacyFakePay.B("/" + string, this);
    }

    public boolean A(Text text, boolean bl) {
        if (text == null) {
            return false;
        }
        LegacyFakePay.A(text);
        return LegacyFakePay.A(text, bl);
    }

    public boolean D(Text text) {
        return this.A(text, true);
    }

    public void A(Text text) {
    }

    private long Q(String string) {
        if (string == null || string.isEmpty()) {
            return 0L;
        }
        String string2 = string.trim().toUpperCase(Locale.ROOT);
        try {
            if (string2.endsWith("B")) {
                return (long)(Double.parseDouble(string2.substring(0, string2.length() - 1)) * 1.0E9);
            }
            if (string2.endsWith("M")) {
                return (long)(Double.parseDouble(string2.substring(0, string2.length() - 1)) * 1000000.0);
            }
            if (string2.endsWith("K")) {
                return (long)(Double.parseDouble(string2.substring(0, string2.length() - 1)) * 1000.0);
            }
            return Long.parseLong(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return 0L;
        }
    }

    public String b() {
        return this.p;
    }

    public void J(String string) {
        this.p = CasinoRiggerClient.D(string, this.p);
        this.w();
        this.J(false);
    }

    public String Y() {
        return this.\u00d3;
    }

    public void D(String string) {
        this.\u00d3 = CasinoRiggerClient.D(string, this.\u00d3);
        this.w();
        this.J(false);
    }

    public String d() {
        return this.\u0110;
    }

    public void g(String string) {
        this.\u0110 = CasinoRiggerClient.D(string, this.\u0110);
        this.w();
        this.J(false);
    }

    public String \u00ea() {
        return this.q;
    }

    public void H(String string) {
        this.q = CasinoRiggerClient.D(string, this.q);
        this.\u00c2 = this.O(this.q);
        this.A = System.currentTimeMillis();
        this.w();
        this.J(true);
    }

    public String \u00a2() {
        return this.\u0101;
    }

    public void b(String string) {
        this.\u0101 = CasinoRiggerClient.D(string, this.\u0101);
        this.w();
        this.J(false);
    }

    public String \u00f6() {
        return this.H;
    }

    public void W(String string) {
        this.H = CasinoRiggerClient.D(string, this.H);
        this.w();
        this.J(false);
    }

    public String \u00f8() {
        return this.\u0108;
    }

    public void L(String string) {
        this.\u0108 = CasinoRiggerClient.D(string, this.\u0108);
        this.w();
        this.J(false);
    }

    public boolean \u00dc() {
        return this.\u0100;
    }

    public void B(boolean bl) {
        if (this.\u0100 == bl) {
            return;
        }
        this.\u0100 = bl;
        this.w();
        this.R(bl);
        this.y = bl;
        this.Q = System.currentTimeMillis();
        if (!bl) {
            this.\u0102.clear();
            this.\u00f9.clear();
            this.\u0119.clear();
        }
    }

    public boolean \u00c1() {
        return this.\u00ff;
    }

    public void T(boolean bl) {
        if (this.\u00ff == bl) {
            return;
        }
        this.\u00ff = bl;
        this.w();
    }

    public String \u00d0() {
        return this.\u00db;
    }

    public void M(String string) {
        this.\u00db = string != null ? string : "";
        this.w();
    }

    public boolean k() {
        return this.\u00e1;
    }

    public void H(boolean bl) {
        if (this.\u00e1 == bl) {
            return;
        }
        this.\u00e1 = bl;
        if (!bl) {
            this.\u0102.clear();
        }
        this.r();
    }

    public List<State2> H() {
        return this.\u00cb;
    }

    public void B(String string, String string2) {
        State2 state2 = new State2();
        state2.sourceId = string != null ? string : "";
        state2.targetId = string2 != null ? string2 : "";
        state2.enabled = true;
        this.\u00cb.add(state2);
        this.I();
        this.r();
    }

    public void A(int n, String string, String string2) {
        if (n < 0 || n >= this.\u00cb.size()) {
            return;
        }
        State2 state2 = this.\u00cb.get(n);
        state2.sourceId = string != null ? string : "";
        state2.targetId = string2 != null ? string2 : "";
        this.I();
        this.r();
    }

    public void A(int n, boolean bl) {
        if (n < 0 || n >= this.\u00cb.size()) {
            return;
        }
        State2 state2 = this.\u00cb.get(n);
        state2.enabled = bl;
        this.I();
        this.r();
    }

    public void d(int n) {
        if (n < 0 || n >= this.\u00cb.size()) {
            return;
        }
        this.\u00cb.remove(n);
        this.I();
        this.r();
    }

    public ItemStack B(ItemStack itemStack) {
        if (!this.\u00e1 || itemStack == null || itemStack.isEmpty()) {
            return itemStack;
        }
        Item item = this.\u00f0.get(itemStack.getItem());
        if (item == null || item == itemStack.getItem()) {
            return itemStack;
        }
        ItemStack itemStack2 = new ItemStack((ItemConvertible)item, itemStack.getCount());
        Text text = (Text)itemStack.get(DataComponentTypes.CUSTOM_NAME);
        if (text != null) {
            itemStack2.set(DataComponentTypes.CUSTOM_NAME, text);
        }
        CasinoRiggerClient.A(itemStack, itemStack2);
        return itemStack2;
    }

    public Item B(Item item) {
        if (item == null) {
            return item;
        }
        Item item2 = this.\u00f0.get(item);
        return item2 != null ? item2 : item;
    }

    public ItemStack A(ItemStack itemStack) {
        if (itemStack == null || itemStack.isEmpty()) {
            return itemStack;
        }
        Item item = this.B(itemStack.getItem());
        if (item == null || item == itemStack.getItem()) {
            return itemStack;
        }
        ItemStack itemStack2 = new ItemStack((ItemConvertible)item, itemStack.getCount());
        Text text = (Text)itemStack.get(DataComponentTypes.CUSTOM_NAME);
        if (text != null) {
            itemStack2.set(DataComponentTypes.CUSTOM_NAME, text);
        }
        CasinoRiggerClient.A(itemStack, itemStack2);
        return itemStack2;
    }

    private static void A(ItemStack itemStack, ItemStack itemStack2) {
        Boolean bl;
        ItemEnchantmentsComponent itemEnchantmentsComponent = (ItemEnchantmentsComponent)itemStack.get(DataComponentTypes.ENCHANTMENTS);
        if (itemEnchantmentsComponent != null) {
            itemStack2.set(DataComponentTypes.ENCHANTMENTS, itemEnchantmentsComponent);
        }
        if ((bl = (Boolean)itemStack.get(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE)) != null) {
            itemStack2.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, bl);
        } else if (itemStack.hasGlint()) {
            itemStack2.set(DataComponentTypes.ENCHANTMENT_GLINT_OVERRIDE, Boolean.TRUE);
        }
    }

    public void A(BlockPos blockPos) {
        if (blockPos == null) {
            return;
        }
        this.\u0102.add(blockPos.asLong());
    }

    public void E(BlockPos blockPos) {
        if (blockPos == null || this.\u0102.isEmpty()) {
            return;
        }
        this.\u0102.remove(blockPos.asLong());
    }

    public void A(BlockPos blockPos, BlockState blockState) {
        if (blockPos == null || blockState == null) {
            return;
        }
        long l = blockPos.asLong();
        this.\u0102.remove(l);
        this.E.put(l, this.B(blockState));
        this.\u010e.put(l, 6);
    }

    public void C(BlockPos blockPos) {
        if (blockPos == null) {
            return;
        }
        long l = blockPos.asLong();
        this.\u010e.remove(l);
        this.E.remove(l);
    }

    public boolean D(BlockPos blockPos) {
        if (blockPos == null || this.\u010e.isEmpty()) {
            return false;
        }
        return this.\u010e.containsKey(blockPos.asLong());
    }

    public boolean B(BlockPos blockPos) {
        if (blockPos == null || this.\u0102.isEmpty()) {
            return false;
        }
        return this.\u0102.contains(blockPos.asLong());
    }

    public Item A(Item item) {
        if (!this.\u00e1 || item == null) {
            return item;
        }
        Item item2 = this.\u00f0.get(item);
        return item2 != null ? item2 : item;
    }

    public Block A(Block block) {
        if (!this.\u00e1 || block == null) {
            return block;
        }
        Block block2 = this.\u00d9.get(block);
        return block2 != null ? block2 : block;
    }

    public BlockState A(BlockState blockState) {
        if (blockState == null) {
            return blockState;
        }
        if (this.\u00ff && blockState.isOf(Blocks.SNOW)) {
            return Blocks.AIR.getDefaultState();
        }
        if (this.R && blockState.isOf(Blocks.COBBLESTONE)) {
            return Blocks.SPAWNER.getDefaultState();
        }
        if (!this.\u00e1) {
            return blockState;
        }
        Block block = this.\u00d9.get(blockState.getBlock());
        if (block == null || block == blockState.getBlock()) {
            return blockState;
        }
        return block.getDefaultState();
    }

    public BlockState B(BlockState blockState) {
        if (blockState == null) {
            return blockState;
        }
        if (this.\u00ff && blockState.isOf(Blocks.SNOW)) {
            return Blocks.AIR.getDefaultState();
        }
        Block block = this.\u00d9.get(blockState.getBlock());
        if (block == null || block == blockState.getBlock()) {
            return blockState;
        }
        return block.getDefaultState();
    }

    private void I() {
        this.\u00f0.clear();
        this.\u00d9.clear();
        for (State2 state2 : this.\u00cb) {
            if (state2 == null || !state2.enabled) continue;
            Item item = this.A(state2.sourceId, (Item)null);
            Item item2 = this.A(state2.targetId, (Item)null);
            if (item == null || item2 == null || item == Items.HOPPER && item2 == Items.SPAWNER) continue;
            this.\u00f0.put(item, item2);
            if (!(item instanceof BlockItem)) continue;
            BlockItem blockItem = (BlockItem)item;
            if (!(item2 instanceof BlockItem)) continue;
            BlockItem blockItem2 = (BlockItem)item2;
            this.\u00d9.put(blockItem.getBlock(), blockItem2.getBlock());
        }
    }

    private void I(MinecraftClient minecraftClient) {
        if (minecraftClient == null) {
            return;
        }
        if (minecraftClient.world != this.\u00f8) {
            this.\u00f8 = minecraftClient.world;
            this.\u0102.clear();
            this.E.clear();
            this.\u010e.clear();
            return;
        }
        if (this.\u010e.isEmpty()) {
            return;
        }
        this.\u010e.entrySet().removeIf(entry -> {
            boolean bl;
            boolean bl2 = bl = entry.setValue((Integer)entry.getValue() - 1) <= 0;
            if (bl) {
                this.E.remove(entry.getKey());
            }
            return bl;
        });
    }

    public BlockState A(BlockState blockState, BlockPos blockPos) {
        if (blockState == null || blockPos == null) {
            return blockState;
        }
        if (!this.D(blockPos)) {
            return this.A(blockState);
        }
        BlockState blockState2 = this.E.get(blockPos.asLong());
        return blockState2 != null ? blockState2 : this.A(this.B(blockState));
    }

    public boolean A(ClientWorld clientWorld, BlockPos blockPos) {
        if (clientWorld == null || blockPos == null) {
            return false;
        }
        BlockState blockState = clientWorld.getBlockState(blockPos);
        if (blockState == null || blockState.isAir()) {
            return false;
        }
        BlockState blockState2 = this.A(blockState, blockPos);
        if (blockState2 == null || blockState2.getBlock() == blockState.getBlock()) {
            return false;
        }
        return blockState2.getHardness((BlockView)clientWorld, blockPos) < 0.0f && blockState.getHardness((BlockView)clientWorld, blockPos) >= 0.0f;
    }

    private void E(MinecraftClient minecraftClient) {
        if (minecraftClient == null) {
            return;
        }
        this.F(minecraftClient);
        long l = System.currentTimeMillis();
        if (this.\u0100 != this.y) {
            this.R(this.\u0100);
            this.y = this.\u0100;
            this.Q = l;
            return;
        }
        if (this.\u0100) {
            try {
                Class<?> clazz = dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.config.Configs$Visuals");
                Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(clazz, "ENABLE_SCHEMATIC_RENDERING");
                field.setAccessible(true);
                Object object = field.get(null);
                Boolean bl = this.B(object);
                if (bl != null && !bl.booleanValue()) {
                    this.B(false);
                    return;
                }
            }
            catch (Throwable throwable) {}
            if (l - this.Q > 3000L) {
                this.R(true);
                this.Q = l;
            }
        }
    }

    private void F(MinecraftClient minecraftClient) {
        boolean bl;
        boolean bl2 = bl = this.\u0100 && this.G(minecraftClient);
        if (bl == this.\u00e2) {
            return;
        }
        this.\u00e2 = bl;
        if (bl) {
            this.y();
        } else {
            this.\u00fa();
        }
    }

    private boolean G(MinecraftClient minecraftClient) {
        if (minecraftClient == null || minecraftClient.currentScreen == null) {
            return false;
        }
        String string = minecraftClient.currentScreen.getClass().getName().toLowerCase(Locale.ROOT);
        if (!string.contains("litematica")) {
            return false;
        }
        return string.contains("placement") || string.contains("loadedschematic") || string.contains("schematicloaded") || string.contains("schematicsloaded");
    }

    private void y() {
        this.C(this.C("fi.dy.masa.litematica.data.DataManager", "getSchematicPlacementManager"));
        this.C(this.C("fi.dy.masa.litematica.data.DataManager", "getSchematicHolder"));
    }

    private void \u00fa() {
        if (this.\u00ba.isEmpty()) {
            return;
        }
        for (List<State4> list : this.\u00ba.values()) {
            if (list == null) continue;
            for (State4 state4 : list) {
                if (state4 == null) continue;
                try {
                    Object object;
                    Object object2 = state4.E.get(state4.D);
                    if (state4.C && object2 instanceof Map) {
                        object = (Map)object2;
                        ((Map)object).clear();
                        ((Map)object).putAll(state4.B);
                        continue;
                    }
                    if (state4.C || !(object2 instanceof Collection)) continue;
                    object = (Collection)object2;
                    ((Collection)object).clear();
                    ((Collection)object).addAll(state4.A);
                }
                catch (Throwable throwable) {}
            }
        }
        this.\u00ba.clear();
        this.n();
    }

    private void C(Object object) {
        if (object == null || this.\u00ba.containsKey(object)) {
            return;
        }
        ArrayList<State4> arrayList = new ArrayList<State4>();
        Field[] fieldArray = object.getClass().getDeclaredFields();
        int n = fieldArray.length;
        int n2 = 0;
        while (n2 < n) {
            Field field = fieldArray[n2];
            if (!Modifier.isStatic(field.getModifiers())) {
                try {
                    Collection collection;
                    Map map;
                    field.setAccessible(true);
                    Object object2 = field.get(object);
                    if (object2 instanceof Map && !(map = (Map)object2).isEmpty()) {
                        arrayList.add(new State4(field, object, map));
                        ((Map)object2).clear();
                    } else if (object2 instanceof Collection && !(collection = (Collection)object2).isEmpty()) {
                        arrayList.add(new State4(field, object, collection));
                        ((Collection)object2).clear();
                    }
                }
                catch (Throwable throwable) {}
            }
            ++n2;
        }
        if (!arrayList.isEmpty()) {
            this.\u00ba.put(object, arrayList);
        }
    }

    private Object C(String string, String string2) {
        try {
            Class<?> clazz = dev.nova.client.loader.MappedReflection.forName(string);
            Method method = dev.nova.client.loader.MappedReflection.getMethod(clazz, string2, new Class[0]);
            return NetworkGuard.invoke(method, null, new Object[0]);
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void R(boolean bl) {
        LitematicaRenderBridge.A(bl);
    }

    private void n() {
        Object object;
        Method method;
        Class<?> clazz;
        try {
            clazz = dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.data.DataManager");
            method = dev.nova.client.loader.MappedReflection.getMethod(clazz, "getSchematicPlacementManager", new Class[0]);
            object = NetworkGuard.invoke(method, null, new Object[0]);
            if (object != null) {
                this.A(object, "markAllPlacementsOfAllSubRegionsForRebuild");
                this.A(object, "markAllPlacementsForRebuild");
            }
        }
        catch (Throwable throwable) {}
        try {
            clazz = dev.nova.client.loader.MappedReflection.forName("fi.dy.masa.litematica.render.LitematicaRenderer");
            method = dev.nova.client.loader.MappedReflection.getMethod(clazz, "getInstance", new Class[0]);
            object = NetworkGuard.invoke(method, null, new Object[0]);
            if (object != null) {
                this.A(object, "piecewisePrepareAndUpdate");
                this.A(object, "loadRenderers");
                this.A(object, "reloadRenderer");
                this.A(object, "setNeedsUpdate");
            }
        }
        catch (Throwable throwable) {}
    }

    private void A(Object object, String string) {
        if (object == null || string == null || string.isBlank()) {
            return;
        }
        try {
            Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), string, new Class[0]);
            method.setAccessible(true);
            NetworkGuard.invoke(method, object, new Object[0]);
        }
        catch (Throwable throwable) {}
    }

    private Double A(Object object) {
        Object object2;
        Method method;
        try {
            method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "getDoubleValue", new Class[0]);
            object2 = NetworkGuard.invoke(method, object, new Object[0]);
            if (object2 instanceof Number) {
                Number number = (Number)object2;
                return number.doubleValue();
            }
        }
        catch (Throwable throwable) {}
        try {
            method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "getFloatValue", new Class[0]);
            object2 = NetworkGuard.invoke(method, object, new Object[0]);
            if (object2 instanceof Number) {
                Number number = (Number)object2;
                return number.doubleValue();
            }
        }
        catch (Throwable throwable) {}
        try {
            method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "getValue", new Class[0]);
            object2 = NetworkGuard.invoke(method, object, new Object[0]);
            if (object2 instanceof Number) {
                Number number = (Number)object2;
                return number.doubleValue();
            }
        }
        catch (Throwable throwable) {}
        return null;
    }

    private void A(Object object, double d) {
        try {
            Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "setDoubleValue", Double.TYPE);
            NetworkGuard.invoke(method, object, new Object[]{d});
            return;
        }
        catch (Throwable throwable) {
            try {
                Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "setFloatValue", Float.TYPE);
                NetworkGuard.invoke(method, object, new Object[]{Float.valueOf((float)d)});
                return;
            }
            catch (Throwable throwable2) {
                try {
                    Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "setValue", Double.TYPE);
                    NetworkGuard.invoke(method, object, new Object[]{d});
                }
                catch (Throwable throwable3) {}
                return;
            }
        }
    }

    private Boolean B(Object object) {
        Object object2;
        Method method;
        try {
            method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "getBooleanValue", new Class[0]);
            object2 = NetworkGuard.invoke(method, object, new Object[0]);
            if (object2 instanceof Boolean) {
                Boolean bl = (Boolean)object2;
                return bl;
            }
        }
        catch (Throwable throwable) {}
        try {
            method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "getValue", new Class[0]);
            object2 = NetworkGuard.invoke(method, object, new Object[0]);
            if (object2 instanceof Boolean) {
                Boolean bl = (Boolean)object2;
                return bl;
            }
        }
        catch (Throwable throwable) {}
        return null;
    }

    private void A(Object object, boolean bl) {
        try {
            Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "setBooleanValue", Boolean.TYPE);
            NetworkGuard.invoke(method, object, new Object[]{bl});
            return;
        }
        catch (Throwable throwable) {
            try {
                Method method = dev.nova.client.loader.MappedReflection.getMethod(object.getClass(), "setValue", Boolean.TYPE);
                NetworkGuard.invoke(method, object, new Object[]{bl});
            }
            catch (Throwable throwable2) {}
            return;
        }
    }

    public boolean O() {
        return false;
    }

    public Text B(ScoreboardEntry scoreboardEntry, Text text) {
        if (text == null) {
            return text;
        }
        if (this.\u00e8) {
            return text;
        }
        if (this.\u011b) {
            return text;
        }
        if (!this.e || scoreboardEntry == null) {
            return text;
        }
        if (!this.A(scoreboardEntry) && !this.E(text)) {
            return text;
        }
        return this.A(text, 0);
    }

    public Text A(ScoreboardEntry scoreboardEntry, Text text) {
        if (text == null) {
            return text;
        }
        if (this.\u00e8) {
            return text;
        }
        if (this.\u011b) {
            return text;
        }
        if (!this.e || scoreboardEntry == null) {
            return text;
        }
        if (!this.A(scoreboardEntry) && !this.E(scoreboardEntry.name())) {
            return text;
        }
        return this.A(text, 0);
    }

    public boolean E(Text text) {
        if (text == null) {
            return false;
        }
        return this.C(text.getString());
    }

    public boolean A(ScoreboardEntry scoreboardEntry) {
        if (scoreboardEntry == null) {
            return false;
        }
        this.\u00e8 = true;
        try {
            boolean bl;
            if (this.C(scoreboardEntry.name().getString())) {
                boolean bl2;
                boolean bl3 = bl2 = true;
                return bl3;
            }
            Text text = scoreboardEntry.display();
            if (text != null && this.C(text.getString())) {
                boolean bl4;
                boolean bl5 = bl4 = true;
                return bl5;
            }
            boolean bl6 = bl = this.C(scoreboardEntry.owner());
            return bl6;
        }
        finally {
            this.\u00e8 = false;
        }
    }

    public double S(String string) {
        if (string == null) {
            return Double.NaN;
        }
        String string2 = string.trim();
        if (string2.isEmpty() || string2.equals("+") || string2.equals("-")) {
            return Double.NaN;
        }
        try {
            return this.m(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return Double.NaN;
        }
    }

    public String B(double d) {
        return this.A(d);
    }

    public Text F(Text text) {
        if (this.\u011b || !this.e || text == null) {
            return text;
        }
        return this.A(text, 0);
    }

    public Text B(Text text) {
        if (this.\u011b || !this.e || text == null) {
            return text;
        }
        String string = text.getString();
        if (string.isEmpty()) {
            return text;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        int n = string2.indexOf("money");
        if (n < 0) {
            return text;
        }
        return this.A(text, n);
    }

    private Text A(Text text, int n) {
        String string = text.getString();
        Matcher matcher = I.matcher(string);
        while (matcher.find()) {
            double d;
            if (matcher.start() < n) continue;
            String string2 = matcher.group();
            try {
                d = this.m(string2);
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            double d2 = d + this.\u00c5;
            String string3 = this.A(d2);
            if (string3.equals(string2)) {
                return text;
            }
            String string4 = string.substring(0, matcher.start()) + string3 + string.substring(matcher.end());
            return Text.literal((String)string4).setStyle(text.getStyle());
        }
        return text;
    }

    private double m(String string) {
        String string2 = string.trim().replace(",", "").replace(" ", "");
        if (string2.isEmpty()) {
            throw new NumberFormatException("empty token");
        }
        double d = 1.0;
        char c = string2.charAt(string2.length() - 1);
        char c2 = Character.toUpperCase(c);
        if (c2 == 'K' || c2 == 'M' || c2 == 'B') {
            string2 = string2.substring(0, string2.length() - 1);
            if (c2 == 'K') {
                d = 1000.0;
            } else {
                double d2 = d = c2 == 'M' ? 1000000.0 : 1.0E9;
            }
        }
        if (string2.isEmpty() || string2.equals("+") || string2.equals("-")) {
            throw new NumberFormatException("invalid token");
        }
        return Double.parseDouble(string2) * d;
    }

    private boolean C(String string) {
        if (string == null || string.isEmpty()) {
            return false;
        }
        String string2 = string.toLowerCase(Locale.ROOT);
        return string2.contains("money") || string2.contains("cash") || string2.contains("balance") || string2.contains("bank") || string2.contains("coin") || string2.contains("coins") || string2.contains("token") || string2.contains("tokens") || string2.contains("gem") || string2.contains("gems") || string2.contains("$");
    }

    private static String D(String string, String string2) {
        if (string == null) {
            return string2;
        }
        String string3 = string.trim();
        if (string3.isEmpty()) {
            return string2;
        }
        return string;
    }

    private void V() {
        if ("DonutSMP".equals(this.\u010f) || "Donut SMP".equals(this.\u010f) || "Server Stats".equals(this.\u010f)) {
            this.\u010f = "HT_5";
        }
        if ("core is cool".equals(this.H) || "Oceania".equals(this.H)) {
            this.H = "CoreRigsTeam!";
        }
        if ("AUTO".equalsIgnoreCase(this.\u0108) || "Oceania".equals(this.\u0108)) {
            this.\u0108 = "REGION HERE";
        }
    }

    private String A(double d) {
        String string;
        if (Math.abs(d) < 1.0E-7) {
            return "0";
        }
        double d2 = Math.abs(d);
        double d3 = d;
        String string2 = "";
        if (d2 >= 1.0E9) {
            d3 = d / 1.0E9;
            string2 = "B";
        } else if (d2 >= 1000000.0) {
            d3 = d / 1000000.0;
            string2 = "M";
        } else if (d2 >= 1000.0) {
            d3 = d / 1000.0;
            string2 = "K";
        }
        double d4 = (double)Math.round(d3 * 100.0) / 100.0;
        if (Math.abs(d4) >= 1000.0) {
            if (string2.isEmpty()) {
                d4 /= 1000.0;
                string2 = "K";
            } else if (string2.equals("K")) {
                d4 /= 1000.0;
                string2 = "M";
            } else if (string2.equals("M")) {
                d4 /= 1000.0;
                string2 = "B";
            }
        }
        if ((string = String.format(Locale.US, "%.2f", d4)).endsWith(".00")) {
            string = string.substring(0, string.length() - 3);
        } else if (string.endsWith("0")) {
            string = string.substring(0, string.length() - 1);
        }
        if (string.equals("-0")) {
            string = "0";
        }
        return string + string2;
    }

    private void L(MinecraftClient minecraftClient) {
        if (!this.\u011b) {
            if (this.t != null) {
                this.N(minecraftClient);
            }
            return;
        }
        if (minecraftClient == null || minecraftClient.world == null || minecraftClient.player == null) {
            if (this.t != null) {
                this.N(minecraftClient);
            }
            return;
        }
        long l = System.currentTimeMillis();
        if (this.t == null) {
            this.\u00c2 = this.O(this.q);
            this.A = l;
            this.f = 0L;
            this.D(minecraftClient);
        }
        if (l - this.f >= 1000L) {
            this.J(minecraftClient);
            this.f = l;
        }
    }

    private void \u00c3() {
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient == null || minecraftClient.world == null || minecraftClient.player == null) {
            return;
        }
        this.D(minecraftClient);
    }

    private void D(MinecraftClient minecraftClient) {
        if (minecraftClient == null || minecraftClient.world == null) {
            return;
        }
        try {
            Scoreboard scoreboard = minecraftClient.world.getScoreboard();
            if (this.recoveredState == null) {
                this.recoveredState = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
            }
            if (this.\u0112 == 0) {
                this.\u0112 = 50 + (int)(Math.random() * 50.0);
                this.\u011a = Math.random() < 0.5 ? 1 : -1;
            }
            this.J(minecraftClient);
        }
        catch (Exception exception) {}
    }

    private void N(MinecraftClient minecraftClient) {
        try {
            if (minecraftClient == null || minecraftClient.world == null) {
                this.t = null;
                this.recoveredState = null;
                this.P.clear();
                return;
            }
            Scoreboard scoreboard = minecraftClient.world.getScoreboard();
            this.A(scoreboard);
            if (this.t != null) {
                try {
                    scoreboard.removeObjective(this.t);
                }
                catch (Exception exception) {}
                this.t = null;
            }
            if (this.recoveredState != null) {
                try {
                    scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.recoveredState);
                }
                catch (Exception exception) {
                    scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
                }
            } else {
                scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, null);
            }
            this.recoveredState = null;
        }
        catch (Exception exception) {}
    }

    private void A(Scoreboard scoreboard) {
        for (String string : this.P) {
            try {
                Team team = scoreboard.getTeam(string);
                if (team == null) continue;
                scoreboard.removeTeam(team);
            }
            catch (Exception exception) {}
        }
        this.P.clear();
    }

    private void J(MinecraftClient minecraftClient) {
        if (minecraftClient == null || minecraftClient.world == null || minecraftClient.player == null) {
            return;
        }
        try {
            Scoreboard scoreboard = minecraftClient.world.getScoreboard();
            this.A(scoreboard);
            if (this.t != null) {
                scoreboard.removeObjective(this.t);
            }
            this.t = scoreboard.addObjective(\u0118, ScoreboardCriterion.DUMMY, (Text)this.e(this.\u010f), ScoreboardCriterion.RenderType.INTEGER, false, (NumberFormat)BlankNumberFormat.INSTANCE);
            scoreboard.setObjectiveSlot(ScoreboardDisplaySlot.SIDEBAR, this.t);
            List<MutableText> list = this.\u00eb();
            int n = 0;
            while (n < list.size()) {
                String string = "qasino_fake_team_" + n;
                this.P.add(string);
                Team team = scoreboard.getTeam(string);
                if (team != null) {
                    scoreboard.removeTeam(team);
                }
                team = scoreboard.addTeam(string);
                team.setPrefix((Text)list.get(n));
                String string2 = "\u00a7" + Integer.toHexString(n);
                ScoreHolder scoreHolder = ScoreHolder.fromName((String)string2);
                scoreboard.removeScore(scoreHolder, this.t);
                ScoreAccess scoreAccess = scoreboard.getOrCreateScore(scoreHolder, this.t);
                scoreAccess.setScore(list.size() - n);
                scoreboard.addScoreHolderToTeam(string2, team);
                ++n;
            }
        }
        catch (Exception exception) {}
    }

    private List<MutableText> \u00eb() {
        return List.of(this.\u00cb());
    }

    private MutableText \u00cb() {
        return this.A("$ ", 65280).append((Text)this.A(this.E(this.\u00f5), 0xFFFFFF));
    }

    private String E(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.startsWith("$")) {
            string2 = string2.substring(1).trim();
        }
        if (string2.isEmpty()) {
            return "0";
        }
        double d = this.S(string2);
        if (!Double.isNaN(d)) {
            return this.A(d);
        }
        return string2;
    }

    private String X() {
        long l = Math.max(1L, this.\u00c2);
        long l2 = Math.max(0L, System.currentTimeMillis() - this.A);
        long l3 = l2 / 1000L;
        long l4 = l + 1L;
        long l5 = l3 % l4;
        long l6 = l - l5;
        long l7 = l6 / 60L;
        long l8 = l6 % 60L;
        return String.format("%dm %ds", l7, l8);
    }

    private String \u00db() {
        long l = System.currentTimeMillis();
        if (l - this.L > 2000L + (long)(Math.random() * 2000.0)) {
            int n = 1 + (int)(Math.random() * 5.0);
            this.\u0112 += this.\u011a * n;
            if (this.\u0112 < 20) {
                this.\u0112 = 20;
                this.\u011a = 1;
            } else if (this.\u0112 > 150) {
                this.\u0112 = 150;
                this.\u011a = -1;
            }
            if (Math.random() < 0.1) {
                this.\u011a *= -1;
            }
            this.L = l;
        }
        String string = this.t();
        return string + "(" + this.\u0112 + "ms)";
    }

    private MutableText \u00e9() {
        String string = this.\u00db();
        int n = string.indexOf(40);
        int n2 = string.indexOf(41);
        if (n == -1 || n2 == -1 || n2 <= n) {
            return this.C(string, 0xA0A0A0);
        }
        String string2 = string.substring(0, n).trim();
        String string3 = string.substring(n + 1, n2).trim();
        return this.C(string2 + " ", 0xA0A0A0).append((Text)this.C("(", 0xA0A0A0)).append((Text)this.C(string3, 41727)).append((Text)this.C(")", 0xA0A0A0));
    }

    private String t() {
        String string;
        String string2;
        String string3 = string2 = this.\u0108 != null ? this.\u0108.trim() : "";
        if (!string2.isBlank() && !"AUTO".equalsIgnoreCase(string2)) {
            int n = string2.indexOf(40);
            if (n > 0) {
                string2 = string2.substring(0, n).trim();
            }
            return string2;
        }
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        String string4 = this.K(minecraftClient);
        if (string4 != null) {
            return string4;
        }
        if (minecraftClient != null && minecraftClient.getCurrentServerEntry() != null && (string = minecraftClient.getCurrentServerEntry().address) != null && !string.isBlank()) {
            String[] stringArray;
            String string5 = string.trim();
            int n = string5.indexOf(58);
            if (n > 0) {
                string5 = string5.substring(0, n);
            }
            if ((stringArray = string5.split("\\.")).length >= 2) {
                String string6 = stringArray[stringArray.length - 2];
                if (string6.equalsIgnoreCase("co") && stringArray.length >= 3) {
                    string6 = stringArray[stringArray.length - 3];
                }
                if (!string6.isBlank()) {
                    return string6.toUpperCase(Locale.ROOT);
                }
            }
            if (stringArray.length > 0 && !stringArray[0].isBlank()) {
                return stringArray[0].toUpperCase(Locale.ROOT);
            }
            return string5.toUpperCase(Locale.ROOT);
        }
        return "REGION";
    }

    private String K(MinecraftClient minecraftClient) {
        Collection collection;
        if (minecraftClient == null || minecraftClient.world == null) {
            return null;
        }
        Scoreboard scoreboard = minecraftClient.world.getScoreboard();
        ScoreboardObjective scoreboardObjective = this.recoveredState;
        if (scoreboardObjective == null) {
            scoreboardObjective = scoreboard.getObjectiveForSlot(ScoreboardDisplaySlot.SIDEBAR);
        }
        if (scoreboardObjective == null) {
            return null;
        }
        if (\u0118.equals(scoreboardObjective.getName())) {
            return null;
        }
        try {
            collection = scoreboard.getScoreboardEntries(scoreboardObjective);
        }
        catch (Exception exception) {
            return null;
        }
        if (collection == null) {
            return null;
        }
        ArrayList<ScoreboardEntry> arrayList = new ArrayList<ScoreboardEntry>();
        for (Object e : collection) {
            if (e == null) continue;
            arrayList.add((ScoreboardEntry)e);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        arrayList.sort((scoreboardEntry, scoreboardEntry2) -> Integer.compare(scoreboardEntry2.value(), scoreboardEntry.value()));
        int n = Math.min(8, arrayList.size() - 1);
        ScoreboardEntry scoreboardEntry3 = (ScoreboardEntry)arrayList.get(n);
        String string = this.C(scoreboardEntry3.display());
        if (string != null) {
            return string;
        }
        string = this.C(scoreboardEntry3.name());
        if (string != null) {
            return string;
        }
        string = this.C((Text)Text.literal((String)scoreboardEntry3.owner()));
        if (string != null) {
            return string;
        }
        for (ScoreboardEntry scoreboardEntry4 : arrayList) {
            String string2 = this.C(scoreboardEntry4.display());
            if (string2 != null) {
                return string2;
            }
            string2 = this.C(scoreboardEntry4.name());
            if (string2 != null) {
                return string2;
            }
            string2 = this.C((Text)Text.literal((String)scoreboardEntry4.owner()));
            if (string2 == null) continue;
            return string2;
        }
        return null;
    }

    private String C(Text text) {
        String string;
        String string2;
        if (text == null) {
            return null;
        }
        String string3 = text.getString();
        if (string3 == null) {
            return null;
        }
        String string4 = string3.trim();
        if (string4.isEmpty()) {
            return null;
        }
        int n = string4.indexOf(40);
        if (n > 0 && (string2 = this.P(string4.substring(0, n).trim())) != null) {
            return string2;
        }
        String string5 = string4.toLowerCase(Locale.ROOT);
        if (string5.contains("region") && (string2 = this.k(string4)) != null) {
            return string2;
        }
        int n2 = 0;
        while (n2 < string4.length()) {
            String string6;
            int n3;
            char c = string4.charAt(n2);
            if ((c == '[' || c == '(') && (n3 = string4.indexOf(c == '[' ? 93 : 41, n2 + 1)) > n2 + 1 && (string6 = this.P(string4.substring(n2 + 1, n3).trim())) != null) {
                return string6;
            }
            ++n2;
        }
        if ((string5.contains("server") || string5.contains("realm") || string5.contains("location")) && (string = this.k(string4)) != null) {
            return string;
        }
        String string7 = this.P(string4);
        if (string7 != null) {
            return string7;
        }
        return null;
    }

    private String k(String string) {
        String string2;
        int n = string.indexOf(58);
        if (n >= 0 && n + 1 < string.length() && (string2 = this.P(string.substring(n + 1).trim())) != null) {
            return string2;
        }
        String[] stringArray = string.split("\\s+");
        int n2 = stringArray.length;
        int n3 = 0;
        while (n3 < n2) {
            String string3 = stringArray[n3];
            String string4 = this.P(string3);
            if (string4 != null) {
                return string4;
            }
            ++n3;
        }
        return null;
    }

    private String P(String string) {
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toUpperCase(Locale.ROOT);
        if (string2.isEmpty()) {
            return null;
        }
        string2 = string2.replaceAll("[^A-Z ]", "");
        String string3 = string2 = string2.replaceAll("\\s+", " ").trim();
        int n = -1;
        switch (string2.hashCode()) {
            case -1974853197: {
                if (string3.equals("NORTH AMERICA")) {
                    n = 1;
                }
                break;
            }
            case -1896588726: {
                if (string3.equals("NA EAST")) {
                    n = 2;
                }
                break;
            }
            case -1896048644: {
                if (string3.equals("NA WEST")) {
                    n = 3;
                }
                break;
            }
            case -917763466: {
                if (string3.equals("OCEANIA")) {
                    n = 4;
                }
                break;
            }
            case -684113334: {
                if (string3.equals("NORTH AMERICA EAST")) {
                    n = 2;
                }
                break;
            }
            case -683573252: {
                if (string3.equals("NORTH AMERICA WEST")) {
                    n = 3;
                }
                break;
            }
            case -574449312: {
                if (string3.equals("AUSTRALIA")) {
                    n = 5;
                }
                break;
            }
            case -242787717: {
                if (string3.equals("SOUTH AMERICA")) {
                    n = 6;
                }
                break;
            }
            case 2085: {
                if (string3.equals("AF")) {
                    n = 7;
                }
                break;
            }
            case 2098: {
                if (string3.equals("AS")) {
                    n = 8;
                }
                break;
            }
            case 2100: {
                if (string3.equals("AU")) {
                    n = 5;
                }
                break;
            }
            case 2128: {
                if (string3.equals("BR")) {
                    n = 9;
                }
                break;
            }
            case 2142: {
                if (string3.equals("CA")) {
                    n = 9;
                }
                break;
            }
            case 2224: {
                if (string3.equals("EU")) {
                    n = 10;
                }
                break;
            }
            case 2374: {
                if (string3.equals("JP")) {
                    n = 9;
                }
                break;
            }
            case 2407: {
                if (string3.equals("KR")) {
                    n = 9;
                }
                break;
            }
            case 2483: {
                if (string3.equals("NA")) {
                    n = 1;
                }
                break;
            }
            case 2516: {
                if (string3.equals("OC")) {
                    n = 9;
                }
                break;
            }
            case 2638: {
                if (string3.equals("SA")) {
                    n = 6;
                }
                break;
            }
            case 2644: {
                if (string3.equals("SG")) {
                    n = 9;
                }
                break;
            }
            case 2710: {
                if (string3.equals("UK")) {
                    n = 9;
                }
                break;
            }
            case 2718: {
                if (string3.equals("US")) {
                    n = 9;
                }
                break;
            }
            case 65183: {
                if (string3.equals("AUS")) {
                    n = 5;
                }
                break;
            }
            case 77042: {
                if (string3.equals("NAE")) {
                    n = 2;
                }
                break;
            }
            case 77060: {
                if (string3.equals("NAW")) {
                    n = 3;
                }
                break;
            }
            case 78065: {
                if (string3.equals("OCE")) {
                    n = 4;
                }
                break;
            }
            case 81967: {
                if (string3.equals("SEA")) {
                    n = 11;
                }
                break;
            }
            case 2018506: {
                if (string3.equals("ASIA")) {
                    n = 8;
                }
                break;
            }
            case 25303040: {
                if (string3.equals("SOUTHEAST ASIA")) {
                    n = 11;
                }
                break;
            }
            case 32070503: {
                if (string3.equals("OCEANIA EAST")) {
                    n = 4;
                }
                break;
            }
            case 0x1F19919: {
                if (string3.equals("OCEANIA WEST")) {
                    n = 4;
                }
                break;
            }
            case 1928056442: {
                if (string3.equals("AFRICA")) {
                    n = 7;
                }
                break;
            }
            case 2056432034: {
                if (string3.equals("EUROPE")) {
                    n = 10;
                }
                break;
            }
        }
        switch (n) {
            case 1: {
                return "NA";
            }
            case 3: {
                return "NA-W";
            }
            case 2: {
                return "NA-E";
            }
            case 10: {
                return "EU";
            }
            case 4: {
                return "OCE";
            }
            case 5: {
                return "AU";
            }
            case 8: {
                return "AS";
            }
            case 6: {
                return "SA";
            }
            case 7: {
                return "AF";
            }
            case 11: {
                return "SEA";
            }
            case 9: {
                return string2;
            }
        }
        return null;
    }

    private MutableText C(String string, int n) {
        return Text.literal((String)string).setStyle(Style.EMPTY.withColor(TextColor.fromRgb((int)n)));
    }

    private MutableText A(String string, int n) {
        return Text.literal((String)string).setStyle(Style.EMPTY.withColor(TextColor.fromRgb((int)n)).withBold(Boolean.valueOf(false)));
    }

    private MutableText B(String string, int n) {
        return Text.literal((String)string).setStyle(Style.EMPTY.withColor(TextColor.fromRgb((int)n)).withBold(Boolean.valueOf(true)));
    }

    private MutableText Y(String string) {
        return Text.literal((String)string);
    }

    private MutableText e(String string) {
        String string2 = string == null ? "" : string.trim();
        return this.A(string2, 0xFFFFFF);
    }

    private MutableText A(String string) {
        return this.A(string, 31993, 50937);
    }

    private MutableText A(String string, int n, int n2) {
        int n3 = n >> 16 & 0xFF;
        int n4 = n >> 8 & 0xFF;
        int n5 = n & 0xFF;
        int n6 = n2 >> 16 & 0xFF;
        int n7 = n2 >> 8 & 0xFF;
        int n8 = n2 & 0xFF;
        MutableText mutableText = Text.empty();
        int n9 = Math.max(1, string.length());
        int n10 = 0;
        while (n10 < n9) {
            float f = (float)n10 / (float)Math.max(n9 - 1, 1);
            int n11 = Math.round((float)n3 + (float)(n6 - n3) * f);
            int n12 = Math.round((float)n4 + (float)(n7 - n4) * f);
            int n13 = Math.round((float)n5 + (float)(n8 - n5) * f);
            mutableText.append((Text)Text.literal((String)String.valueOf(string.charAt(n10))).setStyle(Style.EMPTY.withColor(TextColor.fromRgb((int)(n11 << 16 | n12 << 8 | n13))).withBold(Boolean.valueOf(true))));
            ++n10;
        }
        return mutableText;
    }

    private void J(boolean bl) {
        if (bl) {
            this.A = System.currentTimeMillis();
        }
        this.f = 0L;
        if (this.\u011b) {
            this.\u00c3();
        }
    }

    private long O(String string) {
        Matcher matcher;
        Matcher matcher2;
        if (string == null) {
            return 3599L;
        }
        String string2 = string.trim().toLowerCase(Locale.ROOT);
        if (string2.isEmpty()) {
            return 3599L;
        }
        long l = 0L;
        Matcher matcher3 = Pattern.compile("(\\d+)\\s*h").matcher(string2);
        if (matcher3.find()) {
            l += Long.parseLong(matcher3.group(1)) * 3600L;
        }
        if ((matcher2 = Pattern.compile("(\\d+)\\s*m").matcher(string2)).find()) {
            l += Long.parseLong(matcher2.group(1)) * 60L;
        }
        if ((matcher = Pattern.compile("(\\d+)\\s*s").matcher(string2)).find()) {
            l += Long.parseLong(matcher.group(1));
        }
        if (l > 0L) {
            return l;
        }
        if (string2.contains(":")) {
            String[] stringArray = string2.split(":");
            try {
                if (stringArray.length == 2) {
                    long l2 = Long.parseLong(stringArray[0].trim());
                    long l3 = Long.parseLong(stringArray[1].trim());
                    return Math.max(0L, l2 * 60L + l3);
                }
                if (stringArray.length == 3) {
                    long l4 = Long.parseLong(stringArray[0].trim());
                    long l5 = Long.parseLong(stringArray[1].trim());
                    long l6 = Long.parseLong(stringArray[2].trim());
                    return Math.max(0L, l4 * 3600L + l5 * 60L + l6);
                }
            }
            catch (NumberFormatException numberFormatException) {}
        }
        try {
            return Math.max(0L, Long.parseLong(string2));
        }
        catch (NumberFormatException numberFormatException) {
            return 3599L;
        }
    }

    public State3 \u00ee() {
        MinecraftClient minecraftClient = MinecraftClient.getInstance();
        if (minecraftClient == null || minecraftClient.player == null) {
            return new State3(false, "From Hand failed: no player");
        }
        ItemStack itemStack = minecraftClient.player.getMainHandStack();
        if (itemStack == null || itemStack.isEmpty()) {
            return new State3(false, "From Hand failed: main hand is empty");
        }
        Item item = itemStack.getItem();
        String string = Registries.ITEM.getId(item).toString();
        switch (this.\u0117.ordinal()) {
            case 0: {
                int n = this.\u010d.B;
                if (n < 1 || n > 9) {
                    n = 1;
                }
                boolean bl = this.\u010d.D;
                this.\u010d.A(bl, n - 1, item);
                this.\u010d.B = n;
                this.\u00fe();
                return new State3(true, "Paper: " + (bl ? "Host" : "Viewer") + " #" + n + " item <- " + string);
            }
            case 1: {
                FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
                if (fiftyFiftyRig.E) {
                    fiftyFiftyRig.M = item;
                    this.\u00fe();
                    return new State3(true, "50/50: 1st item <- " + string);
                }
                fiftyFiftyRig.K = item;
                this.\u00fe();
                return new State3(true, "50/50: 2nd item <- " + string);
            }
            case 2: {
                DispenserRoles dispenserRoles = DispenserRoles.A();
                switch (dispenserRoles.E) {
                    case FIRST: {
                        dispenserRoles.K = item;
                        break;
                    }
                    case SECOND: {
                        dispenserRoles.L = item;
                        break;
                    }
                    case MIDDLE: {
                        dispenserRoles.B = item;
                    }
                }
                this.\u00fe();
                return new State3(true, "45/45/10: " + dispenserRoles.E.A + " item <- " + string);
            }
            case 5: {
                BaccaratRig baccaratRig = BaccaratRig.D();
                if (baccaratRig.B) {
                    baccaratRig.G = item;
                    this.\u00fe();
                    return new State3(true, "Russian: trigger item <- " + string);
                }
                baccaratRig.F = item;
                this.\u00fe();
                return new State3(true, "Russian: normal item <- " + string);
            }
            case 3: {
                return new State3(false, "Blackjack uses map hotbar import");
            }
            case 4: {
                return new State3(false, "Baccarat uses map hotbar import");
            }
            case 6: {
                return new State3(false, "From Hand unavailable (rigs are off)");
            }
        }
        return new State3(false, "From Hand unavailable");
    }

    public String \u00df() {
        return switch (this.\u0117.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                int var1_1 = this.\u010d.B;
                if (var1_1 < 1 || var1_1 > 9) {
                    var1_1 = 1;
                }
                if (this.\u010d.D) {
                    yield "Paper Host #" + var1_1 + " item";
                }
                yield "Paper Viewer #" + var1_1 + " item";
            }
            case 1 -> {
                if (FiftyFiftyRig.D().E) {
                    yield "50/50 1st item";
                }
                yield "50/50 2nd item";
            }
            case 2 -> {
                DispenserRoles var1_2 = DispenserRoles.A();
                yield "45/45/10 " + var1_2.E.A + " item";
            }
            case 3 -> "Blackjack map templates";
            case 4 -> "Baccarat map templates";
            case 5 -> {
                if (BaccaratRig.D().B) {
                    yield "Russian trigger item";
                }
                yield "Russian normal item";
            }
            case 6 -> "Rigs Off";
        };
    }

    public String B() {
        return this.\u0117.C;
    }

    public String \u00f2() {
        return this.S;
    }

    public void l(String string) {
        String string2 = string == null ? "" : string.trim();
        this.S = string2.isEmpty() ? "Nova Client" : string2;
        this.w();
    }

    public String \u00ce() {
        return this.\u00e4;
    }

    public List<Profile> F() {
        return this.\u00cf;
    }

    public void h(String string) {
        String string2 = this.N(string);
        if (string2.isBlank() || this.Z(string2) != null) {
            return;
        }
        Profile profile = new Profile();
        profile.name = string2;
        profile.itemConfig = new ItemSettings();
        this.A(profile.itemConfig);
        this.\u00cf.add(profile);
        this.\u00e4 = string2;
        this.\u00aa();
        this.w();
    }

    public void f(String string) {
        String string2 = this.N(string);
        if (string2.isBlank()) {
            return;
        }
        Profile profile = this.Z(this.\u00e4);
        if (profile == null) {
            return;
        }
        Profile profile2 = this.Z(string2);
        if (profile2 != null && profile2 != profile) {
            return;
        }
        profile.name = string2;
        this.\u00e4 = string2;
        this.\u00aa();
        this.w();
    }

    public void U(String string) {
        Profile profile = this.Z(string);
        if (profile == null) {
            return;
        }
        this.\u00e4 = profile.name;
        this.B(profile.itemConfig);
        this.\u00fe();
        this.\u00aa();
        this.w();
    }

    public void P(int n) {
        if (this.\u00cf.isEmpty()) {
            return;
        }
        int n2 = 0;
        int n3 = 0;
        while (n3 < this.\u00cf.size()) {
            Profile profile = this.\u00cf.get(n3);
            if (profile != null && profile.name.equalsIgnoreCase(this.\u00e4)) {
                n2 = n3;
                break;
            }
            ++n3;
        }
        Profile profile = this.\u00cf.get(Math.floorMod(n2 + n, this.\u00cf.size()));
        if (profile != null) {
            this.U(profile.name);
        }
    }

    public void \u00ed() {
        if (this.\u00cf.size() <= 1) {
            return;
        }
        this.\u00cf.removeIf(profile -> profile != null && profile.name.equalsIgnoreCase(this.\u00e4));
        if (this.\u00cf.isEmpty()) {
            this.\u00f0();
        }
        this.\u00e4 = this.\u00cf.get((int)0).name;
        this.recoveredHelper();
        this.\u00aa();
        this.w();
    }

    private String N(String string) {
        String string2;
        String string3 = string2 = string == null ? "" : string.trim();
        if (string2.length() > 32) {
            string2 = string2.substring(0, 32);
        }
        return string2;
    }

    public String \u00e3() {
        return this.\u00c3;
    }

    public void X(String string) {
        this.\u00c3 = string != null ? string.trim() : "";
        this.w();
    }

    public String N() {
        return this.\u00a4;
    }

    public void recoveredHelper(String string) {
        this.\u00a4 = string != null ? string.trim() : "";
        this.w();
    }

    private void \u00cd() {
        long l = System.currentTimeMillis();
        if (l - this.\u0107 < 150L) {
            return;
        }
        this.\u0107 = l;
        Properties properties = new Properties();
        properties.setProperty("title", "Nova Client");
        FiftyFiftyRig fiftyFiftyRig = FiftyFiftyRig.D();
        DispenserRoles dispenserRoles = DispenserRoles.A();
        BaccaratRig baccaratRig = BaccaratRig.D();
        properties.setProperty("paper.enabled", Boolean.toString(this.\u010d.J));
        properties.setProperty("paper.info", CasinoRiggerClient.a(this.\u010d.B()));
        properties.setProperty("fifty.enabled", Boolean.toString(fiftyFiftyRig.L));
        properties.setProperty("fifty.info", CasinoRiggerClient.a((fiftyFiftyRig.E ? fiftyFiftyRig.M : fiftyFiftyRig.K).getName().getString()));
        properties.setProperty("forty.enabled", Boolean.toString(dispenserRoles.I));
        properties.setProperty("forty.info", CasinoRiggerClient.a(dispenserRoles.D().getName().getString()));
        properties.setProperty("blackjack.enabled", Boolean.toString(this.\u0105.A));
        properties.setProperty("blackjack.info", BlackjackOverlayState.G(this.\u0105));
        properties.setProperty("baccarat.enabled", Boolean.toString(this.\u00f6.A));
        properties.setProperty("baccarat.info", BlackjackOverlayState.G(this.\u00f6));
        properties.setProperty("russian.enabled", Boolean.toString(baccaratRig.H));
        properties.setProperty("russian.info", CasinoRiggerClient.a((baccaratRig.B ? baccaratRig.G : baccaratRig.F).getName().getString()));
        properties.setProperty("scoreboard.enabled", Boolean.toString(this.\u011b));
        properties.setProperty("fakepay.enabled", Boolean.toString(this.\u010a));
        properties.setProperty("safetypay.enabled", Boolean.toString(this.F));
        properties.setProperty("safetypay.info", CasinoRiggerClient.a(this.F ? this.\u00aa : ""));
        try {
            String string;
            Object object;
            Object object2 = null;
            Path path = null;
            try {
                object = new StringWriter();
                try {
                    properties.store((Writer)object, "NovaClient external overlay state");
                    string = ((StringWriter)object).toString();
                }
                finally {
                    if (object != null) {
                        ((StringWriter)object).close();
                    }
                }
            }
            catch (Throwable throwable) {
                if (object2 == null) {
                    object2 = throwable;
                } else if (object2 != throwable) {
                    ((Throwable)object2).addSuppressed(throwable);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow((Throwable)object2);
            }
            if (string.equals(this.\u00f3)) {
                return;
            }
            object2 = \u011e.getParent();
            if (object2 != null) {
                Files.createDirectories((Path)object2, new FileAttribute[0]);
            }
            path = \u011e.resolveSibling(\u011e.getFileName().toString() + ".tmp");
            object = null;
            Object var11_14 = null;
            try (BufferedWriter bufferedWriter = Files.newBufferedWriter(path, new OpenOption[0]);){
                bufferedWriter.write(string);
            }
            catch (Throwable throwable) {
                if (object == null) {
                    object = throwable;
                } else if (object != throwable) {
                    ((Throwable)object).addSuppressed(throwable);
                }
                throw dev.nova.client.util.ReconstructedExceptions.<IOException>rethrow((Throwable)object);
            }
            try {
                Files.move(path, \u011e, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE);
            }
            catch (IOException iOException) {
                Files.move(path, \u011e, StandardCopyOption.REPLACE_EXISTING);
            }
            this.\u00f3 = string;
        }
        catch (IOException iOException) {
            \u00f1.debug("Failed to write external overlay state", iOException);
        }
    }

    private static String a(String string) {
        return string == null ? "" : string.replace("\n", " ").replace("\r", " ");
    }

    public static final class Profile {
        public String name = "Default";
        public ItemSettings itemConfig = new ItemSettings();
    }

    public static final class State2 {
        public String sourceId = "";
        public String targetId = "";
        public boolean enabled = true;
    }

    public static final class State3 {
        public final boolean B;
        public final String A;

        public State3(boolean bl, String string) {
            this.B = bl;
            this.A = string;
        }
    }

    public static final class ItemSettings {
        public boolean paperHostWins = true;
        public boolean paperUniversalItems = true;
        public boolean paperSingleItem = false;
        public String paperHostSuffix = "Host";
        public String paperViewerSuffix = "Viewer";
        public String paperSingleLeftItemId = "minecraft:apple";
        public String paperSingleRightItemId = "minecraft:diamond";
        public String[] paperHostItemIds;
        public String[] paperViewerItemIds;
        public String fiftyLeftItemId = "minecraft:apple";
        public String fiftyRightItemId = "minecraft:diamond";
        public String fortyFiveTenFirstItemId = "minecraft:stone";
        public String fortyFiveTenSecondItemId = "minecraft:cobblestone";
        public String fortyFiveTenMiddleItemId = "minecraft:diamond";
        public String fortyFiveTenWinner = DispenserRoles.RigSide.FIRST.name();
        public int[] fortyFiveTenSlotTargets;
        public String russianTriggerItemId = "minecraft:tnt";
        public String russianNormalItemId = "minecraft:paper";
        public int[] blackjackMapTemplateIds = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public int[] A = new int[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
    }

    private static final class State4 {
        private final Field E;
        private final Object D;
        private final boolean C;
        private final Map<Object, Object> B;
        private final List<Object> A;

        private State4(Field field, Object object, Map<?, ?> map) {
            this.E = field;
            this.D = object;
            this.C = true;
            this.B = new LinkedHashMap<Object, Object>();
            if (map != null) {
                this.B.putAll(map);
            }
            this.A = null;
        }

        private State4(Field field, Object object, Collection<?> collection) {
            this.E = field;
            this.D = object;
            this.C = false;
            this.B = null;
            this.A = collection == null ? List.of() : new ArrayList(collection);
        }
    }

    public static final class State5 {
        public boolean enabled = false;
        public List<State2> entries = new ArrayList<State2>();
    }

    public static final class KeyProfile {
        public String activeProfileName = "Default";
        public List<Profile> profiles = new ArrayList<Profile>();
    }

    private static enum RigMode {
        PAPER("Paper"),
        FIFTY("50/50"),
        FORTYFIVE_TEN("45/45/10"),
        BLACKJACK("Blackjack"),
        BACCARAT("Baccarat"),
        RUSSIAN("Russian"),
        OFF("Off");

        public final String C;

        private RigMode(String string2) {
            this.C = string2;
        }

        public RigMode B() {
            return switch (this.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> FIFTY;
                case 1 -> FORTYFIVE_TEN;
                case 2 -> BLACKJACK;
                case 3 -> BACCARAT;
                case 4 -> RUSSIAN;
                case 5 -> OFF;
                case 6 -> PAPER;
            };
        }

        public RigMode A() {
            return switch (this.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> OFF;
                case 1 -> PAPER;
                case 2 -> FIFTY;
                case 3 -> FORTYFIVE_TEN;
                case 4 -> BLACKJACK;
                case 5 -> BACCARAT;
                case 6 -> RUSSIAN;
            };
        }
    }
}

