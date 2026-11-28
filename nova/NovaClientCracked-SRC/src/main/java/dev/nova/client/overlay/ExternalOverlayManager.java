package dev.nova.client.overlay;

import dev.nova.client.core.CasinoRiggerClient;
import dev.nova.client.network.NetworkGuard;
import dev.nova.client.overlay.OverlayWindowState;
import dev.nova.client.overlay.StandaloneOverlay;
import dev.nova.client.platform.WindowsTaskbarOverlay;
import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Window;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.Properties;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public final class ExternalOverlayManager {
    private static final String A = "[LarpTabs/OverlayManager] ";
    private static final ExternalOverlayManager D;
    private final ExecutorService E = Executors.newSingleThreadExecutor(runnable -> {
        Thread thread = new Thread(runnable, "larp-tabs-overlay-state");
        thread.setDaemon(true);
        return thread;
    });
    private final AtomicReference<OverlayWindowState> C;
    private final AtomicBoolean B;

    static {
        ExternalOverlayManager externalOverlayManager;
        D = externalOverlayManager = new ExternalOverlayManager();
    }

    private ExternalOverlayManager() {
        AtomicBoolean atomicBoolean;
        AtomicReference atomicReference = new AtomicReference();
        this.C = atomicReference;
        this.B = atomicBoolean = new AtomicBoolean();
        ExternalOverlayManager.A("initialized");
    }

    public static ExternalOverlayManager F() {
        return D;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String H() {
        if (this.B.get()) {
            return "External overlay is shutting down.";
        }
        this.A();
        try {
            Window window = ExternalOverlayManager.B();
            if (window != null && window.isDisplayable()) {
                ExternalOverlayManager.A(window);
                ExternalOverlayManager.A("brought existing overlay to foreground");
                return "External overlay focused";
            }
            Path path = ExternalOverlayManager.E();
            StandaloneOverlay.C(path);
            ExternalOverlayManager.A("overlay opened using " + String.valueOf(path));
            return "External overlay opened";
        }
        catch (Throwable throwable) {
            ExternalOverlayManager.A("overlay initialization failed", throwable);
            return "External overlay failed to open.";
        }
    }

    public void C() {
        try {
            Window window = ExternalOverlayManager.B();
            if (window != null) {
                Class<?> clazz = window.getClass();
                EventQueue.invokeLater(window::dispose);
                ExternalOverlayManager.A("overlay closed");
            }
        }
        catch (Throwable throwable) {
            ExternalOverlayManager.A("overlay shutdown failed", throwable);
        }
    }

    public void A() {
        if (this.B.get()) {
            return;
        }
        CasinoRiggerClient casinoRiggerClient = CasinoRiggerClient.getInstance();
        if (casinoRiggerClient == null) {
            ExternalOverlayManager.A("state update skipped because the client is not initialized");
            return;
        }
        this.E.execute(() -> this.C(casinoRiggerClient));
    }

    public OverlayWindowState G() {
        return this.C.get();
    }

    public void D() {
        if (this.B.compareAndSet(false, true)) {
            this.C();
            this.E.shutdown();
            ExternalOverlayManager.A("shutdown complete");
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void C(CasinoRiggerClient casinoRiggerClient) {
        try {
            Path path;
            OverlayWindowState overlayWindowState;
            Path path2;
            block18: {
                Properties properties;
                block17: {
                    ExternalOverlayManager.A(casinoRiggerClient);
                    path2 = ExternalOverlayManager.E();
                    properties = new Properties();
                    if (Files.exists(path2, new LinkOption[0])) {
                        Throwable throwable = null;
                        try {
                            BufferedReader bufferedReader = Files.newBufferedReader(path2);
                            try {
                                properties.load(bufferedReader);
                                if (bufferedReader == null) break block17;
                            }
                            catch (Throwable throwable2) {
                                throwable = throwable2;
                                if (bufferedReader != null) {
                                    bufferedReader.close();
                                    throwable = throwable2;
                                }
                                throwable = throwable2;
                                throw throwable2;
                            }
                            bufferedReader.close();
                        }
                        catch (Throwable throwable3) {
                            if (throwable == null) {
                                throwable = throwable3;
                                throw throwable;
                            }
                            if (throwable == throwable3) throw throwable;
                            throwable.addSuppressed(throwable3);
                            throw throwable;
                        }
                    }
                }
                if ((overlayWindowState = OverlayWindowState.A(properties)).equals(this.C.getAndSet(overlayWindowState))) return;
                path = path2.resolveSibling(String.valueOf(path2.getFileName()) + ".sync");
                Throwable throwable = null;
                try {
                    BufferedWriter bufferedWriter = Files.newBufferedWriter(path, new OpenOption[0]);
                    try {
                        properties.store(bufferedWriter, "CasinoRigger external overlay state");
                        if (bufferedWriter == null) break block18;
                    }
                    catch (Throwable throwable4) {
                        throwable = throwable4;
                        if (bufferedWriter != null) {
                            bufferedWriter.close();
                            throwable = throwable4;
                        }
                        throwable = throwable4;
                        throw throwable4;
                    }
                    bufferedWriter.close();
                }
                catch (Throwable throwable5) {
                    if (throwable == null) {
                        throwable = throwable5;
                        throw throwable;
                    }
                    if (throwable == throwable5) throw throwable;
                    throwable.addSuppressed(throwable5);
                    throw throwable;
                }
            }
            try {
                CopyOption[] copyOptionArray = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE};
                Path path3 = Files.move(path, path2, copyOptionArray);
            }
            catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                CopyOption[] copyOptionArray = new CopyOption[]{StandardCopyOption.REPLACE_EXISTING};
                Path path4 = Files.move(path, path2, copyOptionArray);
            }
            ExternalOverlayManager.A("state updated (" + overlayWindowState.A().size() + " values)");
            return;
        }
        catch (Throwable throwable) {
            ExternalOverlayManager.A("state synchronization failed", throwable);
        }
    }

    private static void A(CasinoRiggerClient casinoRiggerClient) throws Exception {
        Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(CasinoRiggerClient.class, "lastExternalOverlayStateWriteMs");
        field.setAccessible(true);
        field.setLong(casinoRiggerClient, 0L);
        Method method = dev.nova.client.loader.MappedReflection.getDeclaredMethod(CasinoRiggerClient.class, "writeExternalOverlayState", new Class[0]);
        method.setAccessible(true);
        Object object = NetworkGuard.invoke(method, casinoRiggerClient, new Object[0]);
    }

    private static Path E() throws Exception {
        Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(CasinoRiggerClient.class, "EXTERNAL_OVERLAY_STATE_PATH");
        field.setAccessible(true);
        Object object = field.get(null);
        if (((Path)object).getParent() != null) {
            Path path = Files.createDirectories(((Path)object).getParent(), new FileAttribute[0]);
        }
        return (Path)object;
    }

    private static Window B() throws Exception {
        Field field = dev.nova.client.loader.MappedReflection.getDeclaredField(StandaloneOverlay.class, "frame");
        field.setAccessible(true);
        return (Window)field.get(null);
    }

    private static void A(Window window) {
        EventQueue.invokeLater(() -> {
            if (window instanceof Frame) {
                ((Frame)window).setState(0);
            }
            WindowsTaskbarOverlay.C(window);
            window.setVisible(true);
            window.toFront();
            window.requestFocus();
        });
    }

    private static void A(String string) {
        System.out.println(A + string);
    }

    private static void A(String string, Throwable throwable) {
        System.err.println(A + string + ": " + String.valueOf(throwable));
        throwable.printStackTrace();
    }
}

