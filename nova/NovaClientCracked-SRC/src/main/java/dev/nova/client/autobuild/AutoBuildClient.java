package dev.nova.client.autobuild;

import dev.nova.client.autobuild.AutoBuildConfig;
import dev.nova.client.autobuild.builder.AutoBuildController;
import dev.nova.client.autobuild.debug.InstanceTraceRecorder;
import dev.nova.client.autobuild.mining.AutoMineController;
import dev.nova.client.autobuild.preview.LitematicaPreview;
import dev.nova.client.autobuild.preview.MapArtOptions;
import dev.nova.client.autobuild.preview.PreviewBounds;
import dev.nova.client.autobuild.price.DonutAuctionPrices;
import dev.nova.client.autobuild.price.PriceCollectionController;
import dev.nova.client.autobuild.purchase.AuctionBuyController;
import dev.nova.client.autobuild.schematic.MaterialPalette;
import dev.nova.client.autobuild.schematic.SchematicLibrary;
import dev.nova.client.autobuild.screen.AutoBuildScreen;
import dev.nova.client.network.NetworkGuard;
import java.lang.reflect.Constructor;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class AutoBuildClient
implements ClientModInitializer {
    public static KeyBinding G;
    public static KeyBinding E;
    public static KeyBinding C;
    public static AutoBuildConfig D;
    public static SchematicLibrary F;
    private static boolean B;
    private static final int A = 10;
    private static boolean H;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void onInitializeClient() {
        try {
            SchematicLibrary schematicLibrary;
            D = AutoBuildConfig.A();
            if (D == null) {
                AutoBuildConfig autoBuildConfig;
                D = autoBuildConfig = new AutoBuildConfig();
            }
            if (AutoBuildClient.D.W) {
                AutoBuildClient.D.W = false;
                D.B();
            }
            String string = AutoBuildClient.D.R != null ? AutoBuildClient.D.R : "config/autobuild/schematics";
            F = schematicLibrary = new SchematicLibrary(string);
            MaterialPalette.A(AutoBuildClient.D.T);
            AutoBuildController.C(AutoBuildClient.D.Q);
            if (AutoBuildClient.D.P != null && AutoBuildClient.D.P.equalsIgnoreCase("DRILL")) {
                AutoMineController.A(AutoMineController.MiningMode.DRILL);
            } else {
                AutoMineController.A(AutoMineController.MiningMode.NORMAL);
            }
            G = AutoBuildClient.A("key.autobuild.open", 44);
            int n = AutoBuildClient.D.U > 0 ? AutoBuildClient.D.U : 66;
            E = AutoBuildClient.A("key.autobuild.auto_buy", n);
            int n2 = AutoBuildClient.D.D > 0 ? AutoBuildClient.D.D : 71;
            C = AutoBuildClient.A("key.autobuild.collect_prices", n2);
            try {
                F.B();
            }
            catch (Throwable throwable) {
                // empty catch block
            }
            DonutAuctionPrices.A();
            MapArtOptions.B();
            PreviewBounds.B();
            ClientTickEvents.END_CLIENT_TICK.register(minecraftClient -> {
                try {
                    boolean bl = G != null && G.wasPressed();
                    boolean bl2 = bl;
                    boolean bl3 = false;
                    try {
                        boolean bl4 = GLFW.glfwGetKey(minecraftClient.getWindow().getHandle(), 44) == 1;
                        bl3 = bl4;
                    }
                    catch (Throwable throwable) {
                        // empty catch block
                    }
                    if (!bl && bl3 && !B) {
                        bl2 = true;
                    }
                    B = bl3;
                    if (bl2) {
                        AutoBuildClient.A();
                    }
                    if (E != null && E.wasPressed() && F != null) {
                        AuctionBuyController.A(AutoBuildClient.F.D);
                    }
                    if (C != null && C.wasPressed() && F != null) {
                        PriceCollectionController.B(AutoBuildClient.F.D);
                    }
                    try {
                        AutoMineController.o(minecraftClient);
                    }
                    catch (Throwable throwable) {
                        System.err.println("[AutoBuild] AutoMine tick exception: " + String.valueOf(throwable));
                        throwable.printStackTrace();
                        AutoMineController.A();
                    }
                    try {
                        AutoBuildController.b(minecraftClient);
                    }
                    catch (Throwable throwable) {
                        System.err.println("[AutoBuild] AutoBuild tick exception: " + String.valueOf(throwable));
                        throwable.printStackTrace();
                        AutoBuildController.f();
                    }
                    try {
                        InstanceTraceRecorder.A(minecraftClient);
                        return;
                    }
                    catch (Throwable throwable) {
                        System.err.println("[AutoBuild] telemetry tick exception: " + String.valueOf(throwable));
                        return;
                    }
                }
                catch (Throwable throwable) {
                    System.err.println("[AutoBuild] tick exception: " + String.valueOf(throwable));
                    throwable.printStackTrace();
                }
            });
            ClientPlayConnectionEvents.JOIN.register((clientPlayNetworkHandler, packetSender, minecraftClient) -> {
                try {
                    LitematicaPreview.D();
                    DonutAuctionPrices.A();
                    return;
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            });
            ClientPlayConnectionEvents.DISCONNECT.register((clientPlayNetworkHandler, minecraftClient) -> {
                try {
                    AutoMineController.A();
                    AutoBuildController.f();
                    PriceCollectionController.A();
                    AuctionBuyController.B();
                }
                catch (Throwable throwable) {
                    // empty catch block
                }
            });
            return;
        }
        catch (Throwable throwable) {
            AutoBuildConfig autoBuildConfig;
            System.err.println("[AutoBuild] Failed to initialize: " + String.valueOf(throwable));
            throwable.printStackTrace();
            if (D != null) {
                return;
            }
            D = autoBuildConfig = new AutoBuildConfig();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void A() {
        MinecraftClient minecraftClient;
        block4: {
            minecraftClient = MinecraftClient.getInstance();
            try {
                if (Boolean.TRUE.equals(NetworkGuard.invoke(dev.nova.client.loader.MappedReflection.getMethod(dev.nova.client.loader.MappedReflection.forName("dev.nova.client.auth.AuthenticationState"), "isAuthenticated", new Class[0]), null, new Object[0]))) {
                    Class<?> clazz = dev.nova.client.loader.MappedReflection.forName("dev.nova.client.screen.NovaClickGui");
                    Class[] classArray = new Class[]{Integer.TYPE};
                    Constructor<?> constructor = clazz.getConstructor(classArray);
                    Object[] objectArray = new Object[]{10};
                    minecraftClient.setScreen((Screen)NetworkGuard.construct(constructor, objectArray));
                    return;
                }
                if (!H) {
                    H = true;
                    System.out.println("[AutoBuild] Nova UI is not authenticated; using the built-in AutoBuild screen.");
                }
            }
            catch (Throwable throwable) {
                if (H) break block4;
                H = true;
                System.out.println("[AutoBuild] Nova UI unavailable (" + throwable.getClass().getSimpleName() + "); using the built-in AutoBuild screen.");
            }
        }
        AutoBuildScreen autoBuildScreen = new AutoBuildScreen();
        minecraftClient.setScreen((Screen)autoBuildScreen);
    }

    private static KeyBinding A(String string, int n) {
        KeyBinding keyBinding = new KeyBinding(string, InputUtil.Type.KEYSYM, n, KeyBinding.Category.MISC);
        return keyBinding;
    }
}

