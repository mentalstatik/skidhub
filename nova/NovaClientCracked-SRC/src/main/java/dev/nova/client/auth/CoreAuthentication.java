package dev.nova.client.auth;

import dev.nova.client.network.NetworkGuard;
import dev.nova.client.platform.WindowCaptureProtection;
import dev.nova.client.platform.WindowsTaskbarOverlay;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Desktop.Action;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.LinearGradientPaint;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.RadialGradientPaint;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.RoundRectangle2D.Double;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.Key;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Base64;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.imageio.ImageIO;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class CoreAuthentication
implements PreLaunchEntrypoint {
    private static <T extends Throwable> RuntimeException rethrowUnchecked(Throwable cause) throws T {
        throw (T) cause;
    }
    private static final Pattern H;
    private static final Pattern U;
    private static final int S = 15000;
    private static final String I = "Connection timed out. Auth server did not respond.";
    private static final String J = "assets/core-client/core-client-logo.png";
    private static final String T = "assets/core-client/discord-logo.png";
    private static final Color Y;
    private static final Color L;
    private static final Color Q;
    private static final Color W;
    private static final Color R;
    private static final Color N;
    private static final Color C;
    private static final Color K;
    private static final Color X;
    private static final int E = 980;
    private static final int P = 620;
    private static final String G = "Inter";
    private static final Path V;
    private static final Path M;
    private static final Path B;
    private static final Path O;
    private static final Path D;
    private static final String A = "************";
    private static volatile String F;

    @Override
    public void onPreLaunch() {
        LicenseConfig licenseConfig = CoreAuthentication.G();
        boolean bl = licenseConfig.component1() != null && !licenseConfig.component1().isBlank();
        if (bl && !State5.A(licenseConfig.component3())) {
            System.err.println("[CoreAuth] Integrity check failed. Blocking launch.");
            State.A(false);
            System.exit(0);
            return;
        }
        State4 state4 = new State4(licenseConfig);
        if (!state4.D()) {
            State.A(false);
            System.exit(0);
            return;
        }
    }

    private static AuthResponse A(String string, String string2, String string3) {
        return CoreAuthentication.A(string, string2, string3, CoreAuthentication.L());
    }

    private static AuthResponse A(String string, String string2, String string3, long l) {
        return CoreAuthentication.A(string, string2, "POST", string3, l);
    }

    private static AuthResponse A(String string, long l) {
        return CoreAuthentication.A(string, "/health", "GET", "", l);
    }

    private static AuthResponse A(String string, String string2, String string3, String string4, long l) {
        AuthResponse authResponse;
        block2: {
            boolean bl;
            authResponse = null;
            Iterator<String> iterator = CoreAuthentication.J(string).iterator();
            while (bl = iterator.hasNext()) {
                String string5 = iterator.next();
                long l2 = System.nanoTime();
                if (l2 >= l) break;
                long l3 = System.nanoTime();
                long l4 = l3 + 5000000000L;
                long l5 = Math.min(l, l4);
                authResponse = CoreAuthentication.B(string5, string2, string3, string4, l5);
                String string6 = authResponse.component6();
                boolean bl2 = CoreAuthentication.E(string6);
                if (!bl2) {
                    CoreAuthentication.K(string5);
                    return authResponse;
                }
                PrintStream printStream = System.err;
                String string7 = CoreAuthentication.D(string5);
                String string8 = "[CoreAuth] Endpoint failed; trying fallback. host=" + string7;
                printStream.println(string8);
            }
            if (authResponse != null) break block2;
            authResponse = new AuthResponse(false, "", "", "", "", I);
        }
        return authResponse;
    }

    /*
     * Exception decompiling
     */
    private static AuthResponse B(String baseUrl, String path, String method, String requestBody, long deadline) {
        HttpURLConnection connection = null;
        String url = H(baseUrl) + path;
        try {
            System.err.println("[CoreAuth] " + method + " " + url + " request=" + O(requestBody));
            connection = (HttpURLConnection) NetworkGuard.openConnection(new URL(url));
            connection.setRequestMethod(method);
            connection.setConnectTimeout(A(deadline));
            connection.setReadTimeout(A(deadline));
            connection.setUseCaches(false);
            connection.setRequestProperty("Accept", "application/json");
            if ("POST".equals(method)) {
                connection.setDoOutput(true);
                connection.setRequestProperty("Content-Type", "application/json");
                byte[] requestBytes = requestBody.getBytes(StandardCharsets.UTF_8);
                try (java.io.OutputStream output = connection.getOutputStream()) {
                    output.write(requestBytes);
                }
            }
            connection.setReadTimeout(A(deadline));
            int status = connection.getResponseCode();
            String body = A(connection, status);
            System.err.println("[CoreAuth] " + method + " " + url + " -> HTTP " + status + " body=" + A(body));
            Boolean ok = A(body, "ok");
            if (!M(body) || ok == null) {
                String message = status == 404 ? "Auth endpoint not found. Check the API URL."
                    : status >= 500 ? "Auth server error. HTTP " + status + "." : A(status, body);
                return new AuthResponse(false, "", "", "", "", message);
            }
            boolean success = status >= 200 && status < 300 && ok;
            String code = B(body, "code");
            String message = B(body, "message");
            if (message.isBlank()) message = success ? "Authenticated." : A(status, body);
            return new AuthResponse(success, B(body, "token"), B(body, "username"), B(body, "licenseKey"),
                B(body, "remainingLabel"), A(status, code, message));
        } catch (java.net.UnknownHostException exception) {
            A(method, url, exception);
            return new AuthResponse(false, "", "", "", "", "Auth server domain could not be resolved (" + D(url)
                + "). Set AUTH_BASE_URL or ~/.core-client-auth/auth-base-url.txt.");
        } catch (java.net.ConnectException exception) {
            A(method, url, exception);
            return new AuthResponse(false, "", "", "", "", "Auth server unavailable.");
        } catch (SocketTimeoutException exception) {
            A(method, url, exception);
            return new AuthResponse(false, "", "", "", "", I);
        } catch (javax.net.ssl.SSLException exception) {
            A(method, url, exception);
            return new AuthResponse(false, "", "", "", "", "Cannot connect to auth server. HTTPS/TLS failed.");
        } catch (Exception exception) {
            A(method, url, exception);
            String message = exception instanceof java.net.MalformedURLException
                ? "Auth server unavailable. Check the API URL." : "Server returned invalid response.";
            return new AuthResponse(false, "", "", "", "", message);
        } finally {
            if (connection != null) connection.disconnect();
        }
    }

    private static List<String> J(String string) {
        return List.of();
    }

    private static String P(String string) {
        return "";
    }

    private static boolean E(String string) {
        if (string == null) {
            return true;
        }
        String string2 = string.toLowerCase();
        boolean bl = string2.contains("could not be resolved") || string2.contains("unavailable") || string2.contains("timed out") || string2.contains("tls failed") || string2.contains("endpoint not found") || string2.contains("server error") || string2.contains("invalid response") || string2.contains("empty response");
        return bl;
    }

    private static void K(String string) {
        String string2 = CoreAuthentication.P(string);
        if (string2.isBlank() || string2.equals(CoreAuthentication.I())) {
            return;
        }
        try {
            Path path = Files.createDirectories(D.getParent(), new FileAttribute[0]);
            Path path2 = Files.writeString(D, (CharSequence)string2, StandardCharsets.UTF_8, new OpenOption[0]);
            System.err.println("[CoreAuth] Saved reachable auth endpoint: " + CoreAuthentication.D(string2));
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not save reachable auth endpoint: " + String.valueOf(exception));
        }
    }

    private static long L() {
        return System.nanoTime() + 15000000000L;
    }

    private static int A(long l) throws SocketTimeoutException {
        long l2 = l - System.nanoTime();
        if (l2 <= 0L) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(I);
            throw socketTimeoutException;
        }
        return (int)Math.min(15000L, Math.max(1L, (l2 + 999999L) / 1000000L));
    }

    private static void A(String string, String string2, Throwable throwable) {
        System.err.println("[CoreAuth] " + string + " " + string2 + " failed: " + String.valueOf(throwable));
        throwable.printStackTrace(System.err);
    }

    private static String A(int n, String string, String string2) {
        if ("invalid_key".equals(string)) {
            return "Invalid key.";
        }
        if ("expired_key".equals(string)) {
            return "Key expired.";
        }
        if ("username_taken".equals(string)) {
            return "Username already exists.";
        }
        if ("invalid_password".equals(string)) {
            return "Password too weak.";
        }
        if ("account_not_found".equals(string)) {
            return "Account not found.";
        }
        if ("invalid_login".equals(string)) {
            return "Invalid username or password.";
        }
        if ("hwid_mismatch".equals(string) || "device_mismatch".equals(string) || "hardware_mismatch".equals(string)) {
            return "This account is already bound to another PC.";
        }
        if ("rate_limited".equals(string)) {
            return "Too many attempts. Try again shortly.";
        }
        if ("server_error".equals(string) || n >= 500) {
            return "Auth server error. Try again later.";
        }
        if (n == 404) {
            return "Auth endpoint not found. Check the API URL.";
        }
        if (n == 401 || n == 403) {
            if (string2.isBlank()) {
                string2 = "Authentication rejected.";
            }
        } else {
            if (n >= 400) {
                if (string2.isBlank()) {
                    string2 = "Authentication failed.";
                }
                return string2;
            }
            return string2;
        }
        return string2;
    }

    private static String A(int n, String string) {
        if (string == null || string.isBlank()) {
            return "Server returned empty response. HTTP " + n + ".";
        }
        return "Server returned invalid response. HTTP " + n + ".";
    }

    private static String A(String string) {
        if (string == null) {
            return "";
        }
        String string2 = string.replaceAll("\"token\"\\s*:\\s*\"[^\"]+\"", "\"token\":\"<redacted>\"").replaceAll("\"licenseKey\"\\s*:\\s*\"[^\"]+\"", "\"licenseKey\":\"<redacted>\"");
        String object = string2.length() > 600 ? string2.substring(0, 600) + "..." : string2;
        return object;
    }

    private static String O(String string) {
        if (string == null || string.isBlank()) {
            return "{}";
        }
        return string.replaceAll("\"password(?:Hash)?\"\\s*:\\s*\"[^\"]*\"", "\"passwordHash\":\"<redacted>\"").replaceAll("\"licenseKey\"\\s*:\\s*\"[^\"]*\"", "\"licenseKey\":\"<redacted>\"").replaceAll("\"token\"\\s*:\\s*\"[^\"]*\"", "\"token\":\"<redacted>\"").replaceAll("\"hwid\"\\s*:\\s*\"[^\"]*\"", "\"hwid\":\"<redacted>\"");
    }

    private static String D(String string) {
        try {
            URL uRL = new URL(string);
            String string2 = uRL.getHost();
            return string2;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not parse auth server host: " + String.valueOf(exception));
            return string;
        }
    }

    private static SavedCredentials B(String string, String string2, String string3) {
        return CoreAuthentication.B(string, string2, string3, CoreAuthentication.L());
    }

    private static SavedCredentials B(String string, String string2, String string3, long l) {
        AuthResponse authResponse = CoreAuthentication.A(string, "/api/license/activate", "{\"token\":\"" + CoreAuthentication.C(string2) + "\",\"hwid\":\"" + CoreAuthentication.C(string3) + "\"}", l);
        SavedCredentials savedCredentials = new SavedCredentials(authResponse.component1(), authResponse.component6());
        return savedCredentials;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static LicenseConfig G() {
        LicenseConfig licenseConfig;
        InputStream inputStream = CoreAuthentication.class.getClassLoader().getResourceAsStream("core-license.json");
        try {
            if (inputStream == null) {
                IllegalStateException illegalStateException = new IllegalStateException("Missing personalized license metadata.");
                throw illegalStateException;
            }
            Charset charset = StandardCharsets.UTF_8;
            String string = new String(CoreAuthentication.A(inputStream), charset);
            String string2 = CoreAuthentication.B(string, "licenseToken");
            F = CoreAuthentication.B(string, "activationUrl");
            String string3 = CoreAuthentication.I(F);
            String string4 = CoreAuthentication.B(string, "integrityHash");
            if (string3.isBlank() || string4.isBlank()) {
                IllegalStateException illegalStateException = new IllegalStateException("Incomplete personalized license metadata.");
                throw illegalStateException;
            }
            licenseConfig = new LicenseConfig(string2, string3, string4);
            if (inputStream == null) return licenseConfig;
        }
        catch (Throwable throwable) {
            try {
                if (inputStream == null) throw throwable;
                try {
                    inputStream.close();
                    throw throwable;
                }
                catch (Throwable throwable2) {
                    throwable.addSuppressed(throwable2);
                }
                throw throwable;
            }
            catch (Exception exception) {
                if (exception instanceof IllegalStateException) {
                    throw (IllegalStateException)exception;
                }
                IllegalStateException illegalStateException = new IllegalStateException("Could not read personalized license metadata.", exception);
                throw illegalStateException;
            }
        }
        CoreAuthentication.B(inputStream);
        return licenseConfig;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String D() {
        try {
            String string;
            if (Files.exists(V, new LinkOption[0]) && Files.exists(B, new LinkOption[0]) && (string = Files.readString(B, StandardCharsets.UTF_8).trim()).matches("[0-9a-fA-F]{64}")) {
                return string.toLowerCase();
            }
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not reuse existing device binding: " + String.valueOf(exception));
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        String[] stringArray = new String[]{"powershell", "-NoProfile", "-NonInteractive", "-Command", "(Get-ItemProperty -Path 'HKLM:\\SOFTWARE\\Microsoft\\Cryptography' -Name MachineGuid -ErrorAction SilentlyContinue).MachineGuid"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray));
        String[] stringArray2 = new String[]{"powershell", "-NoProfile", "-NonInteractive", "-Command", "(Get-CimInstance Win32_ComputerSystemProduct -ErrorAction SilentlyContinue).UUID"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray2));
        String[] stringArray3 = new String[]{"powershell", "-NoProfile", "-NonInteractive", "-Command", "(Get-CimInstance Win32_BaseBoard -ErrorAction SilentlyContinue).SerialNumber"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray3));
        String[] stringArray4 = new String[]{"powershell", "-NoProfile", "-NonInteractive", "-Command", "(Get-CimInstance Win32_Processor -ErrorAction SilentlyContinue | Select-Object -First 1 -ExpandProperty ProcessorId)"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray4));
        if (arrayList.isEmpty()) {
            CoreAuthentication.A(arrayList, CoreAuthentication.J());
        }
        if (!arrayList.isEmpty()) return CoreAuthentication.L("core-client-hwid-v2|" + String.join((CharSequence)"|", arrayList).trim().toLowerCase());
        CharSequence[] charSequenceArray = new CharSequence[]{CoreAuthentication.Q("PROCESSOR_IDENTIFIER"), CoreAuthentication.Q("PROCESSOR_ARCHITECTURE"), CoreAuthentication.R("os.arch"), CoreAuthentication.Q("COMPUTERNAME"), CoreAuthentication.R("os.name")};
        boolean bl = arrayList.add(String.join((CharSequence)"|", charSequenceArray));
        return CoreAuthentication.L("core-client-hwid-v2|" + String.join((CharSequence)"|", arrayList).trim().toLowerCase());
    }

    private static String J() {
        ArrayList<String> arrayList = new ArrayList<String>();
        String[] stringArray = new String[]{"wmic", "cpu", "get", "ProcessorId,Name,Manufacturer,NumberOfCores,NumberOfLogicalProcessors", "/value"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray));
        String[] stringArray2 = new String[]{"powershell", "-NoProfile", "-Command", "(Get-CimInstance Win32_Processor | Select-Object ProcessorId,Name,Manufacturer,NumberOfCores,NumberOfLogicalProcessors | Format-List | Out-String).Trim()"};
        CoreAuthentication.A(arrayList, CoreAuthentication.B(stringArray2));
        CoreAuthentication.A(arrayList, CoreAuthentication.Q("PROCESSOR_IDENTIFIER"));
        CoreAuthentication.A(arrayList, CoreAuthentication.Q("PROCESSOR_ARCHITECTURE"));
        CoreAuthentication.A(arrayList, CoreAuthentication.Q("PROCESSOR_ARCHITEW6432"));
        CoreAuthentication.A(arrayList, CoreAuthentication.Q("NUMBER_OF_PROCESSORS"));
        return String.join((CharSequence)"|", arrayList);
    }

    private static void A(List<String> list, String string) {
        String string2 = string == null ? "" : string.trim();
        if (!string2.isBlank()) {
            boolean bl = list.add(string2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String B(String ... stringArray) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(stringArray);
            Process process = NetworkGuard.start(processBuilder.redirectErrorStream(true));
            if (!process.waitFor(4L, TimeUnit.SECONDS)) {
                Process process2 = process.destroyForcibly();
                return "";
            }
            try (InputStream inputStream = process.getInputStream();){
                Charset charset = StandardCharsets.UTF_8;
                String string = new String(CoreAuthentication.A(inputStream), charset);
                String string2 = string.trim();
                return string2;
            }
        }
        catch (Exception exception) {
            return "";
        }
    }

    private static String A(char[] cArray) {
        String string = new String(cArray);
        return CoreAuthentication.L(string);
    }

    private static String L(String string) {
        try {
            byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string.getBytes(StandardCharsets.UTF_8));
            StringBuilder stringBuilder = new StringBuilder(byArray.length * 2);
            for (int i = 0; i < byArray.length; ++i) {
                byte by;
                byte by2 = by = byArray[i];
                Object[] objectArray = new Object[1];
                byte by3 = by2;
                Byte by4 = by3;
                objectArray[0] = by4;
                String string2 = String.format("%02x", objectArray);
                StringBuilder stringBuilder2 = stringBuilder.append(string2);
            }
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (Exception exception) {
            IllegalStateException illegalStateException = new IllegalStateException("Could not calculate hash.", exception);
            throw illegalStateException;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void N(String string) {
        if (string == null) return;
        if (string.isBlank()) {
            return;
        }
        try {
            Path path = Files.createDirectories(V.getParent(), new FileAttribute[0]);
            Path path2 = Files.writeString(V, (CharSequence)string, StandardCharsets.UTF_8, new OpenOption[0]);
            return;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not save session token: " + String.valueOf(exception));
        }
    }

    private static void B() {
        try {
            boolean bl = Files.deleteIfExists(V);
            boolean bl2 = Files.deleteIfExists(B);
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not clear session token: " + String.valueOf(exception));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void S(String string) {
        if (string == null) return;
        if (string.isBlank()) {
            return;
        }
        try {
            Path path = Files.createDirectories(B.getParent(), new FileAttribute[0]);
            Path path2 = Files.writeString(B, (CharSequence)string, StandardCharsets.UTF_8, new OpenOption[0]);
            return;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not save session hwid: " + String.valueOf(exception));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean H() {
        try {
            if (!Files.exists(B, new LinkOption[0])) {
                return false;
            }
            String string = Files.readString(B, StandardCharsets.UTF_8).trim();
            if (string.isBlank()) return false;
            if (!string.equals(CoreAuthentication.D())) return false;
            return true;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not read session hwid: " + String.valueOf(exception));
            return false;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void F(String string) {
        String string2 = string == null ? "" : string.trim();
        try {
            if (string2.isBlank()) {
                boolean bl = Files.deleteIfExists(M);
                return;
            }
            Path path = Files.createDirectories(M.getParent(), new FileAttribute[0]);
            Path path2 = Files.writeString(M, (CharSequence)string2, StandardCharsets.UTF_8, new OpenOption[0]);
            return;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not save remembered username: " + String.valueOf(exception));
        }
    }

    private static String C() {
        try {
            if (Files.exists(M, new LinkOption[0])) {
                String string = Files.readString(M, StandardCharsets.UTF_8).trim();
                return string;
            }
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not read remembered username: " + String.valueOf(exception));
        }
        return "";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void G(String string) {
        try {
            if (string != null && !string.isBlank()) {
                byte[] byArray = new byte[12];
                SecureRandom secureRandom = new SecureRandom();
                secureRandom.nextBytes(byArray);
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                SecretKeySpec secretKeySpec = CoreAuthentication.A();
                GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, byArray);
                cipher.init(1, (Key)secretKeySpec, gCMParameterSpec);
                byte[] byArray2 = cipher.doFinal(string.getBytes(StandardCharsets.UTF_8));
                byte[] byArray3 = new byte[byArray.length + byArray2.length];
                System.arraycopy(byArray, 0, byArray3, 0, byArray.length);
                System.arraycopy(byArray2, 0, byArray3, byArray.length, byArray2.length);
                Path path = Files.createDirectories(O.getParent(), new FileAttribute[0]);
                Path path2 = Files.writeString(O, (CharSequence)Base64.getEncoder().encodeToString(byArray3), StandardCharsets.UTF_8, new OpenOption[0]);
                return;
            }
            boolean bl = Files.deleteIfExists(O);
            return;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not save remembered password: " + String.valueOf(exception));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String K() {
        try {
            if (!Files.exists(O, new LinkOption[0])) {
                return "";
            }
            byte[] byArray = Base64.getDecoder().decode(Files.readString(O, StandardCharsets.UTF_8).trim());
            if (byArray.length <= 28) {
                IllegalStateException illegalStateException = new IllegalStateException("Stored credential is incomplete.");
                throw illegalStateException;
            }
            byte[] byArray2 = Arrays.copyOfRange(byArray, 0, 12);
            byte[] byArray3 = Arrays.copyOfRange(byArray, 12, byArray.length);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            SecretKeySpec secretKeySpec = CoreAuthentication.A();
            GCMParameterSpec gCMParameterSpec = new GCMParameterSpec(128, byArray2);
            cipher.init(2, (Key)secretKeySpec, gCMParameterSpec);
            Charset charset = StandardCharsets.UTF_8;
            String string = new String(cipher.doFinal(byArray3), charset);
            String string2 = string.trim();
            if (!string2.matches("[0-9a-fA-F]{64}")) return "";
            return string2;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not read remembered password; clearing it: " + String.valueOf(exception));
            CoreAuthentication.G("");
            return "";
        }
    }

    private static SecretKeySpec A() throws Exception {
        Charset charset = StandardCharsets.UTF_8;
        SecretKeySpec secretKeySpec = new SecretKeySpec(MessageDigest.getInstance("SHA-256").digest(("core-rigs-remembered-credential|" + CoreAuthentication.D()).getBytes(charset)), "AES");
        return secretKeySpec;
    }

    private static void F() {
        CoreAuthentication.F("");
        CoreAuthentication.G("");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static String E() {
        try {
            if (!Files.exists(V, new LinkOption[0])) return "";
            return Files.readString(V, StandardCharsets.UTF_8).trim();
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not read session token: " + String.valueOf(exception));
        }
        return "";
    }

    private static String B(String string, String string2) {
        Matcher matcher;
        block3: {
            boolean bl;
            if (string == null) {
                string = "";
            }
            matcher = H.matcher(string);
            while (bl = matcher.find()) {
                String string3 = matcher.group(1);
                boolean bl2 = string2.equals(string3);
                if (!bl2) {
                    continue;
                }
                break block3;
            }
            return "";
        }
        return matcher.group(2).replace("\\\"", "\"").replace("\\\\", "\\").replace("\\/", "/");
    }

    private static Boolean A(String string, String string2) {
        Matcher matcher;
        block3: {
            boolean bl;
            if (string == null) {
                string = "";
            }
            matcher = U.matcher(string);
            while (bl = matcher.find()) {
                String string3 = matcher.group(1);
                boolean bl2 = string2.equals(string3);
                if (!bl2) {
                    continue;
                }
                break block3;
            }
            return null;
        }
        return Boolean.valueOf(matcher.group(2));
    }

    private static boolean M(String string) {
        String string2 = string == null ? "" : string.trim();
        boolean bl = string2.startsWith("{") && string2.endsWith("}");
        return bl;
    }

    private static String A(HttpURLConnection httpURLConnection, int n) throws Exception {
        InputStream inputStream = n >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
        if (inputStream == null) {
            return "";
        }
        try {
            Charset charset = StandardCharsets.UTF_8;
            String string = new String(CoreAuthentication.A(inputStream), charset);
            return string;
        }
        finally {
            if (inputStream != null) {
                inputStream.close();
            }
        }
    }

    private static byte[] A(InputStream inputStream) throws Exception {
        int n;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[4096];
        while ((n = inputStream.read(byArray)) >= 0) {
            byteArrayOutputStream.write(byArray, 0, n);
        }
        return byteArrayOutputStream.toByteArray();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void B(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        try {
            inputStream.close();
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static String R(String string) {
        return System.getProperty(string, "");
    }

    private static String Q(String string) {
        return System.getenv().getOrDefault(string, "");
    }

    private static String I(String string) {
        return "";
    }

    private static String I() {
        try {
            String string = Files.exists(D, new LinkOption[0]) ? Files.readString(D, StandardCharsets.UTF_8).trim() : "";
            return string;
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Could not read auth URL override: " + String.valueOf(exception));
            return "";
        }
    }

    private static String A(String ... stringArray) {
        int n = 0;
        while (true) {
            if (n < stringArray.length) {
                String string;
                boolean bl;
                String string2 = stringArray[n];
                String string3 = string2;
                String string4 = string3;
                if (string4 != null && !(bl = (string = string3).isBlank())) {
                    return string3.trim();
                }
            } else {
                return "";
            }
            ++n;
        }
    }

    private static String H(String string) {
        if (string.endsWith("/")) {
            string = string.substring(0, string.length() - 1);
        }
        return string;
    }

    private static String C(String string) {
        return string.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean B(String string) {
        if (string == null) return false;
        if (string.isBlank()) {
            return false;
        }
        try {
            Path path = Path.of(CoreAuthentication.class.getProtectionDomain().getCodeSource().getLocation().toURI());
            if (Files.isDirectory(path, new LinkOption[0])) {
                return true;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            try (ZipFile zipFile = new ZipFile(path.toFile());){
                boolean bl;
                byte[] byArray = new byte[8192];
                Iterator<? extends ZipEntry> iterator = zipFile.stream().filter(zipEntry -> {
                    return !zipEntry.isDirectory();
                }).filter(zipEntry -> {
                    return !zipEntry.getName().equals("core-license.json");
                }).filter(zipEntry -> zipEntry.getName().endsWith(".class")).sorted(Comparator.comparing(ZipEntry::getName)).toList().iterator();
                block10: while (bl = iterator.hasNext()) {
                    ZipEntry zipEntry2 = iterator.next();
                    String string2 = zipEntry2.getName();
                    Charset charset = StandardCharsets.UTF_8;
                    byte[] byArray2 = string2.getBytes(charset);
                    messageDigest.update(byArray2);
                    InputStream inputStream = zipFile.getInputStream(zipEntry2);
                    try {
                        while (true) {
                            int n;
                            if ((n = inputStream.read(byArray)) < 0) continue block10;
                            messageDigest.update(byArray, 0, n);
                        }
                    }
                    finally {
                        if (inputStream == null) continue;
                        CoreAuthentication.B(inputStream);
                    }
                }
                return CoreAuthentication.A(messageDigest.digest()).equalsIgnoreCase(string.trim());
            }
        }
        catch (Exception exception) {
            System.err.println("[CoreAuth] Integrity verification failed: " + String.valueOf(exception));
            return false;
        }
    }

    private static String A(byte[] byArray) {
        StringBuilder stringBuilder = new StringBuilder(byArray.length * 2);
        for (int i = 0; i < byArray.length; ++i) {
            byte by;
            byte by2 = by = byArray[i];
            Object[] objectArray = new Object[1];
            byte by3 = by2;
            Byte by4 = by3;
            objectArray[0] = by4;
            String string = String.format("%02x", objectArray);
            StringBuilder stringBuilder2 = stringBuilder.append(string);
        }
        return stringBuilder.toString();
    }

    private static JLabel A(String string, int n, Color color, int n2) {
        JLabel jLabel = new JLabel(string);
        jLabel.setForeground(color);
        jLabel.setFont(CoreAuthentication.A(G, n2, n));
        return jLabel;
    }

    private static Font A(String string, int n, int n2) {
        Font font = new Font(string, n, n2);
        if ("Dialog".equals(font.getFamily())) {
            Font font2 = new Font("Segoe UI", n, n2);
            return font2;
        }
        return font;
    }

    private static float A(float f) {
        float f2 = Math.max(0.0f, Math.min(1.0f, f));
        return 1.0f - (1.0f - f2) * (1.0f - f2);
    }

    static {
        Color color;
        Color color2;
        Color color3;
        Color color4;
        Color color5;
        Color color6;
        Color color7;
        Color color8;
        Color color9;
        H = Pattern.compile("\"([^\"]+)\"\\s*:\\s*\"((?:\\\\.|[^\"])*)\"");
        U = Pattern.compile("\"([^\"]+)\"\\s*:\\s*(true|false)");
        Y = color9 = new Color(6, 7, 10);
        L = color8 = new Color(15, 17, 22, 238);
        Q = color7 = new Color(10, 12, 17, 244);
        W = color6 = new Color(244, 247, 250);
        R = color5 = new Color(166, 172, 181);
        N = color4 = new Color(138, 66, 255);
        C = color3 = new Color(64, 23, 145);
        K = color2 = new Color(188, 143, 255);
        X = color = new Color(68, 224, 124);
        String string = System.getProperty("user.home", ".");
        String[] stringArray = new String[]{".core-client-auth", "session.token"};
        V = Path.of(string, stringArray);
        String string2 = System.getProperty("user.home", ".");
        String[] stringArray2 = new String[]{".core-client-auth", "remembered.username"};
        M = Path.of(string2, stringArray2);
        String string3 = System.getProperty("user.home", ".");
        String[] stringArray3 = new String[]{".core-client-auth", "session.hwid"};
        B = Path.of(string3, stringArray3);
        String string4 = System.getProperty("user.home", ".");
        String[] stringArray4 = new String[]{".core-client-auth", "remembered-password.dat"};
        O = Path.of(string4, stringArray4);
        String string5 = System.getProperty("user.home", ".");
        String[] stringArray5 = new String[]{".core-client-auth", "auth-base-url.txt"};
        D = Path.of(string5, stringArray5);
        F = "";
    }

   private static final class LicenseConfig {
      private final String component1;
      private final String component2;
      private final String component3;

      private LicenseConfig(String component1, String component2, String component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public String component1() { return this.component1; }

      public String component2() { return this.component2; }

      public String component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != LicenseConfig.class) return false;
         LicenseConfig other = (LicenseConfig) candidate;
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
         StringBuilder text = new StringBuilder("LicenseConfig[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

   }

   private static final class State5 {
      private static boolean A(String var0) {
         return CoreAuthentication.B(var0);
      }
   }

   private static final class State {
      private static volatile boolean A;

      private static boolean A() {
         return A;
      }

      private static void A(boolean var0) {
         A = var0;
      }
   }

   private static final class State4 {
      private final CoreAuthentication.LicenseConfig D;
      private final CountDownLatch E;
      private volatile boolean F;
      private JFrame C;
      private CoreAuthentication.LoginWindow B;
      private CoreAuthentication.CredentialsPanel A;

      private State4(CoreAuthentication.LicenseConfig var1) {
         CountDownLatch var2 = new CountDownLatch(1);
         this.E = var2;
         this.D = var1;
      }

      private boolean D() {
         return true;
      }

      private void A() {
         JFrame var1 = new JFrame();
         this.C = var1;
         this.C.setUndecorated(true);
         this.C.setAlwaysOnTop(true);
         this.C.setDefaultCloseOperation(0);
         this.C.setSize(980, 620);
         JFrame var3 = this.C;
         Dimension var7 = new Dimension(980, 620);
         var3.setMinimumSize(var7);
         this.C.setBackground(CoreAuthentication.Y);
         JFrame var4 = this.C;
         Double var8 = new Double(0.0, 0.0, 980.0, 620.0, 20.0, 20.0);
         var4.setShape(var8);

         try {
            this.C.setOpacity(0.0F);
         } catch (Exception var11) {
            System.err.println("[CoreAuth] Window opacity is unavailable: " + var11);
         }

         CoreAuthentication.LoginWindow var9 = new CoreAuthentication.LoginWindow(this.C);
         this.B = var9;
         CoreAuthentication.CredentialsPanel var10 = new CoreAuthentication.CredentialsPanel(this.D, this::B);
         this.A = var10;
         this.B.A(this.A);
         this.C.setContentPane(this.B);
         this.C.setLocationRelativeTo(null);
         this.A.B(CoreAuthentication.C());
         JFrame var5 = this.C;
         WindowCaptureProtection.A(this.C);
         WindowsTaskbarOverlay.C(var5);
         var5.setVisible(true);
         WindowCaptureProtection.A(this.C);
         this.C.toFront();
         this.C.requestFocus();
         boolean var6 = this.C.requestFocusInWindow();
         this.C();
      }

      private void B() {
         this.F = true;
         Timer var1 = new Timer(760, var1x -> {
            this.C.dispose();
            this.E.countDown();
         });
         var1.setRepeats(false);
         var1.start();
      }

      private void C() {
         Timer var1 = new Timer(16, null);
         var1.addActionListener(var2 -> {
            try {
               float var3 = Math.min(1.0F, this.C.getOpacity() + 0.08F);
               this.C.setOpacity(var3);
               if (var3 >= 1.0F) {
                  var1.stop();
               }
            } catch (Exception var5) {
               System.err.println("[CoreAuth] Window fade failed: " + var5);
               var1.stop();
            }
         });
         var1.start();
      }
   }

   private static final class AuthResponse {
      private final boolean component1;
      private final String component2;
      private final String component3;
      private final String component4;
      private final String component5;
      private final String component6;

      private AuthResponse(boolean component1, String component2, String component3, String component4, String component5, String component6) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
         this.component4 = component4;
         this.component5 = component5;
         this.component6 = component6;
      }

      public boolean component1() { return this.component1; }

      public String component2() { return this.component2; }

      public String component3() { return this.component3; }

      public String component4() { return this.component4; }

      public String component5() { return this.component5; }

      public String component6() { return this.component6; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != AuthResponse.class) return false;
         AuthResponse other = (AuthResponse) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3)
            && java.util.Objects.equals(this.component4, other.component4)
            && java.util.Objects.equals(this.component5, other.component5)
            && java.util.Objects.equals(this.component6, other.component6);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Boolean.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         hash = 31 * hash + java.util.Objects.hashCode(this.component4);
         hash = 31 * hash + java.util.Objects.hashCode(this.component5);
         hash = 31 * hash + java.util.Objects.hashCode(this.component6);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("AuthResponse[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         text.append(", component4=").append((Object) this.component4);
         text.append(", component5=").append((Object) this.component5);
         text.append(", component6=").append((Object) this.component6);
         return text.append(']').toString();
      }

   }

   private static final class SavedCredentials {
      private final boolean component1;
      private final String component2;

      private SavedCredentials(boolean component1, String component2) {
         this.component1 = component1;
         this.component2 = component2;
      }

      public boolean component1() { return this.component1; }

      public String component2() { return this.component2; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != SavedCredentials.class) return false;
         SavedCredentials other = (SavedCredentials) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Boolean.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("SavedCredentials[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         return text.append(']').toString();
      }

   }

   private static final class CloseButton extends JButton {
      private final String B;
      private boolean A;

      private CloseButton(String var1) {
         this.B = var1;
         this.setOpaque(false);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         this.setCursor(Cursor.getPredefinedCursor(12));
         MouseAdapter var2 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               CloseButton.this.A = true;
               CloseButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               CloseButton.this.A = false;
               CloseButton.this.repaint();
            }
         };
         this.addMouseListener(var2);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var4;
         if (this.A) {
            var4 = new Color(255, 255, 255, 34);
         } else {
            var4 = new Color(255, 255, 255, 12);
         }

         ((Graphics2D)var3).setColor(var4);
         ((Graphics2D)var3).fillOval(2, 2, this.getWidth() - 4, this.getHeight() - 4);
         Color var5;
         if (this.A && "x".equals(this.B)) {
            var5 = CoreAuthentication.K;
         } else {
            var5 = new Color(210, 222, 228);
         }

         ((Graphics2D)var3).setColor(var5);
         ((Graphics2D)var3).setFont(CoreAuthentication.A("Inter", 1, 13));
         FontMetrics var2 = ((Graphics2D)var3).getFontMetrics();
         ((Graphics2D)var3)
            .drawString(this.B, (this.getWidth() - var2.stringWidth(this.B)) / 2, (this.getHeight() + var2.getAscent() - var2.getDescent()) / 2 - 1);
         ((Graphics2D)var3).dispose();
      }
   }

   private static final class TextLabel extends JLabel {
      private TextLabel(String var1) {
         super(var1);
         this.setFont(CoreAuthentication.A("Inter", 1, 12));
         Color var2 = new Color(196, 204, 213);
         this.setForeground(var2);
         this.setHorizontalAlignment(0);
         EmptyBorder var3 = new EmptyBorder(7, 14, 7, 14);
         this.setBorder(var3);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var2 = var1.create();
         ((Graphics2D)var2).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var3 = new Color(255, 255, 255, 12);
         ((Graphics2D)var2).setColor(var3);
         ((Graphics2D)var2).fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 16, 16);
         Color var4 = new Color(255, 255, 255, 18);
         ((Graphics2D)var2).setColor(var4);
         ((Graphics2D)var2).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, 16, 16);
         super.paintComponent((Graphics2D)var2);
         ((Graphics2D)var2).dispose();
      }
   }

   private static final class State6 {
      private static void B(String var0) {
         CoreAuthentication.N(var0);
      }

      private static void A() {
         CoreAuthentication.B();
      }

      private static String B() {
         return CoreAuthentication.E();
      }

      private static void A(String var0) {
         CoreAuthentication.F(var0);
      }

      private static String C() {
         return CoreAuthentication.C();
      }
   }

   private static final class SubmitButton extends JButton {
      private boolean A;

      private SubmitButton(String var1) {
         super(var1);
         this.setOpaque(false);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         this.setFont(CoreAuthentication.A("Inter", 1, 12));
         Color var2 = new Color(160, 183, 195);
         this.setForeground(var2);
         this.setCursor(Cursor.getPredefinedCursor(12));
         MouseAdapter var3 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               SubmitButton.this.A = true;
               SubmitButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               SubmitButton.this.A = false;
               SubmitButton.this.repaint();
            }
         };
         this.addMouseListener(var3);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var7;
         if (this.A) {
            var7 = new Color(205, 52, 62);
         } else {
            var7 = this.getForeground();
         }

         ((Graphics2D)var3).setColor(var7);
         ((Graphics2D)var3).setFont(this.getFont());
         FontMetrics var2 = ((Graphics2D)var3).getFontMetrics();
         int var4 = this.getWidth();
         int var5 = this.getHeight();
         int var6 = var2.getAscent();
         ((Graphics2D)var3).drawString(this.getText(), (var4 - var2.stringWidth(this.getText())) / 2, (var5 + var6 - var2.getDescent()) / 2);
         ((Graphics2D)var3).dispose();
      }
   }

   private static final class LoginWindow extends JPanel {
      private final JFrame B;
      private final Image D;
      private float A;
      private final Timer E;
      private Point C;

      private LoginWindow(final JFrame var1) {
         this.B = var1;
         this.D = this.A();
         this.setOpaque(true);
         this.setBackground(CoreAuthentication.Y);
         BorderLayout var7 = new BorderLayout();
         this.setLayout(var7);
         Timer var8 = new Timer(33, var1x -> {
            this.A = (this.A + 0.006F) % 1.0F;
            this.repaint();
         });
         this.E = var8;
         this.E.start();
         MouseAdapter var9 = new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent var1) {
               LoginWindow.this.C = var1.getPoint();
            }
         };
         this.addMouseListener(var9);
         MouseAdapter var10 = new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent var1x) {
               if (LoginWindow.this.C != null) {
                  Point var2 = var1.getLocation();
                  int var3 = var2.y;
                  var1.setLocation(var2.x + var1x.getX() - LoginWindow.this.C.x, var3 + var1x.getY() - LoginWindow.this.C.y);
               }
            }
         };
         this.addMouseMotionListener(var10);
         FlowLayout var14 = new FlowLayout(2, 8, 14);
         JPanel var2 = new JPanel(var14);
         var2.setOpaque(false);
         EmptyBorder var11 = new EmptyBorder(0, 0, 0, 22);
         var2.setBorder(var11);
         CoreAuthentication.CloseButton var3 = new CoreAuthentication.CloseButton("-");
         Dimension var12 = new Dimension(28, 28);
         var3.setPreferredSize(var12);
         var3.addActionListener(var1x -> var1.setState(1));
         Component var5 = var2.add(var3);
         CoreAuthentication.CloseButton var4 = new CoreAuthentication.CloseButton("x");
         Dimension var13 = new Dimension(28, 28);
         var4.setPreferredSize(var13);
         var4.addActionListener(var1x -> {
            var1.dispose();
            System.exit(0);
         });
         Component var6 = var2.add(var4);
         this.add(var2, "North");
      }

      private void A(CoreAuthentication.CredentialsPanel var1) {
         BorderLayout var2 = new BorderLayout(20, 0);
         JPanel var3 = new JPanel(var2);
         var3.setOpaque(false);
         EmptyBorder var5 = new EmptyBorder(0, 32, 48, 32);
         var3.setBorder(var5);
         CoreAuthentication.BrandingPanel var4 = new CoreAuthentication.BrandingPanel(this.D);
         Dimension var6 = new Dimension(375, 524);
         var4.setPreferredSize(var6);
         Dimension var7 = new Dimension(375, 0);
         var4.setMinimumSize(var7);
         Dimension var8 = new Dimension(375, 2);
         var4.setMaximumSize(var8);
         var3.add(var4, "West");
         Dimension var9 = new Dimension(525, 524);
         var1.setPreferredSize(var9);
         var3.add(var1, "Center");
         this.add(var3, "Center");
      }

      @Override
      protected void paintComponent(Graphics var1) {
         super.paintComponent(var1);
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Double var2 = new Double(0.0, 0.0, this.getWidth(), this.getHeight(), 20.0, 20.0);
         ((Graphics2D)var3).setClip(var2);
         int var5 = this.getWidth();
         int var6 = this.getHeight();
         float[] var7 = new float[]{0.0F, 0.54F, 1.0F};
         Color[] var8 = new Color[]{CoreAuthentication.Y, null, null};
         Color var9 = new Color(10, 16, 25);
         var8[1] = var9;
         Color var10 = new Color(5, 9, 14);
         var8[2] = var10;
         LinearGradientPaint var4 = new LinearGradientPaint(0.0F, 0.0F, var5, var6, var7, var8);
         ((Graphics2D)var3).setPaint(var4);
         ((Graphics2D)var3).fill(var2);
         this.C((Graphics2D)var3);
         this.B((Graphics2D)var3);
         ((Graphics2D)var3).dispose();
      }

      private void C(Graphics2D var1) {
         var1.setComposite(AlphaComposite.getInstance(3, 0.42F));
         int var4 = Math.round((float)Math.sin(this.A * Math.PI * 2.0) * 18.0F);
         Point var2 = new Point(135 + var4, 108);
         float[] var23 = new float[]{0.0F, 1.0F};
         Color[] var27 = new Color[2];
         Color var3 = new Color(75, 30, 160, 160);
         var27[0] = var3;
         Color var36 = new Color(0, 0, 0, 0);
         var27[1] = var36;
         RadialGradientPaint var8 = new RadialGradientPaint(var2, 300.0F, var23, var27);
         var1.setPaint(var8);
         java.awt.geom.Ellipse2D.Double var9 = new java.awt.geom.Ellipse2D.Double(-150.0, -155.0, 580.0, 430.0);
         var1.fill(var9);
         Point var18 = new Point(760 - var4, 478);
         float[] var24 = new float[]{0.0F, 1.0F};
         Color[] var28 = new Color[2];
         Color var37 = new Color(48, 19, 120, 138);
         var28[0] = var37;
         Color var38 = new Color(0, 0, 0, 0);
         var28[1] = var38;
         RadialGradientPaint var10 = new RadialGradientPaint(var18, 360.0F, var24, var28);
         var1.setPaint(var10);
         java.awt.geom.Ellipse2D.Double var11 = new java.awt.geom.Ellipse2D.Double(500.0, 285.0, 560.0, 390.0);
         var1.fill(var11);
         Point var19 = new Point(535, 130);
         float[] var25 = new float[]{0.0F, 1.0F};
         Color[] var29 = new Color[2];
         Color var39 = new Color(34, 35, 42, 150);
         var29[0] = var39;
         Color var40 = new Color(0, 0, 0, 0);
         var29[1] = var40;
         RadialGradientPaint var12 = new RadialGradientPaint(var19, 260.0F, var25, var29);
         var1.setPaint(var12);
         java.awt.geom.Ellipse2D.Double var13 = new java.awt.geom.Ellipse2D.Double(316.0, -42.0, 450.0, 260.0);
         var1.fill(var13);
         var1.setComposite(AlphaComposite.getInstance(3, 0.34F));
         float[] var34 = new float[]{0.0F, 0.5F, 1.0F};
         Color[] var35 = new Color[3];
         Color var43 = new Color(0, 0, 0, 0);
         var35[0] = var43;
         Color var44 = new Color(255, 18, 26, 130);
         var35[1] = var44;
         Color var45 = new Color(0, 0, 0, 0);
         var35[2] = var45;
         LinearGradientPaint var14 = new LinearGradientPaint(0.0F, 0.0F, 1.0F, 0.0F, var34, var35);
         var1.setPaint(var14);

         for (int var5 = -1; var5 < 5; var5++) {
            int var16 = var5 * 86;
            int var6 = 90 + var16;
            int[] var17 = new int[]{25, 610, 584, -8};
            int[] var21 = new int[4];
            var21[0] = var6;
            int var31 = var6 - 58;
            var21[1] = var31;
            int var32 = var6 - 38;
            var21[2] = var32;
            int var33 = var6 + 22;
            var21[3] = var33;
            Polygon var7 = new Polygon(var17, var21, 4);
            var1.fill(var7);
         }

         var1.setComposite(AlphaComposite.SrcOver);
         Point var20 = new Point(this.getWidth() / 2, this.getHeight() / 2);
         int var22 = Math.max(this.getWidth(), this.getHeight());
         float[] var26 = new float[]{0.0F, 1.0F};
         Color[] var30 = new Color[2];
         Color var41 = new Color(0, 0, 0, 0);
         var30[0] = var41;
         Color var42 = new Color(0, 0, 0, 126);
         var30[1] = var42;
         RadialGradientPaint var15 = new RadialGradientPaint(var20, var22 / 2.0F, var26, var30);
         var1.setPaint(var15);
         var1.fillRect(0, 0, this.getWidth(), this.getHeight());
      }

      private void B(Graphics2D var1) {
         var1.setComposite(AlphaComposite.getInstance(3, 0.07F));
         var1.setColor(Color.WHITE);
         int var2 = Math.round(this.A * 17.0F);
         byte var3 = 4;

         while (true) {
            int var11 = this.getHeight();
            if (var3 >= var11) {
               var1.setComposite(AlphaComposite.SrcOver);
               return;
            }

            int var5 = var3 * 13;
            int var6 = var5 + var2;
            int var7 = var6 % 17;
            int var4 = var7;

            while (true) {
               int var12 = this.getWidth();
               if (var4 >= var12) {
                  var3 += 9;
                  break;
               }

               int var8 = var4 * 31;
               int var13 = var3 * 7;
               int var9 = var8 + var13;
               int var10 = var9 & 3;
               if (var10 == 0) {
                  var1.fillRect(var4, var3, 1, 1);
               }

               var4 += 17;
            }
         }
      }

      private void A(Graphics2D var1) {
         Color var2 = new Color(255, 255, 255, 12);
         var1.setColor(var2);
         var1.drawRoundRect(48, 48, 386, 524, 28, 28);
         float[] var11 = new float[]{0.0F, 1.0F};
         Color[] var13 = new Color[2];
         Color var3 = new Color(255, 255, 255, 18);
         var13[0] = var3;
         Color var15 = new Color(255, 255, 255, 4);
         var13[1] = var15;
         LinearGradientPaint var4 = new LinearGradientPaint(48, 48, 48 + 386, 48 + 524, var11, var13);
         var1.setPaint(var4);
         var1.fillRoundRect(48, 48, 386, 524, 28, 28);
         var1.setComposite(AlphaComposite.getInstance(3, 0.9F));
         if (this.D != null) {
            this.A(var1, this.D, 48 + 46, 48 + 28, 386 - 92, 148);
         } else {
            this.A(var1, 48 + 92, 48 + 46);
         }

         var1.setComposite(AlphaComposite.SrcOver);
         var1.setColor(CoreAuthentication.W);
         var1.setFont(CoreAuthentication.A("Inter", 1, 31));
         var1.drawString("NOVA CLIENT", 48 + (386 - var1.getFontMetrics().stringWidth("NOVA CLIENT")) / 2, 48 + 220);
         var1.setColor(CoreAuthentication.R);
         var1.setFont(CoreAuthentication.A("Inter", 1, 14));
         var1.drawString("FAST  ·  CLEAN  ·  POWERFUL", 48 + (386 - var1.getFontMetrics().stringWidth("FAST  ·  CLEAN  ·  POWERFUL")) / 2, 48 + 250);
         float[] var12 = new float[]{0.0F, 0.5F, 1.0F};
         Color[] var14 = new Color[3];
         Color var16 = new Color(0, 0, 0, 0);
         var14[0] = var16;
         Color var17 = new Color(175, 86, 255, 150);
         var14[1] = var17;
         Color var18 = new Color(0, 0, 0, 0);
         var14[2] = var18;
         LinearGradientPaint var5 = new LinearGradientPaint(48 + 90, 48 + 274, 48 + 386 - 90, 48 + 274, var12, var14);
         var1.setPaint(var5);
         var1.fillRoundRect(48 + 90, 48 + 274, 386 - 180, 2, 2, 2);
         var1.setFont(CoreAuthentication.A("Inter", 1, 13));
         Color var6 = new Color(195, 209, 218);
         var1.setColor(var6);
         var1.fillOval(48 + 28, 48 + 524 - 40, 18, 18);
         Color var7 = new Color(12, 13, 18);
         var1.setColor(var7);
         var1.setFont(CoreAuthentication.A("Inter", 1, 12));
         var1.drawString("D", 48 + 33, 48 + 524 - 26);
         var1.setFont(CoreAuthentication.A("Inter", 1, 13));
         Color var8 = new Color(200, 209, 218);
         var1.setColor(var8);
         var1.drawString("trillium.solutions", 48 + 56, 48 + 524 - 25);
         Color var9 = new Color(255, 255, 255, 12);
         var1.setColor(var9);
         var1.fillRoundRect(48 + 386 - 98, 48 + 524 - 46, 70, 28, 14, 14);
         Color var10 = new Color(190, 199, 208);
         var1.setColor(var10);
         var1.drawString("v1.0.0", 48 + 386 - 63 - var1.getFontMetrics().stringWidth("v1.0.0") / 2, 48 + 524 - 27);
      }

      private void A(Graphics2D var1, Image var2, int var3, int var4, int var5, int var6) {
         int var7 = Math.max(1, var2.getWidth(null));
         int var8 = Math.max(1, var2.getHeight(null));
         double var9 = Math.min((double)var5 / var7, (double)var6 / var8);
         int var11 = Math.max(1, (int)Math.round(var7 * var9));
         int var12 = Math.max(1, (int)Math.round(var8 * var9));
         boolean var13 = var1.drawImage(var2, var3 + (var5 - var11) / 2, var4 + (var6 - var12) / 2, var11, var12, null);
      }

      private Image A() {
         InputStream var1 = CoreAuthentication.class.getClassLoader().getResourceAsStream("assets/core-client/core-client-logo.png");

         Image var2;
         label86: {
            Throwable var4;
            label83: {
               BufferedImage var3;
               label84: {
                  try {
                     if (var1 == null) {
                        var3 = null;
                        break label84;
                     }
                  } catch (Throwable var14) {
                     var4 = var14;
                     break label83;
                  }

                  try {
                     var3 = ImageIO.read(var1);
                  } catch (Throwable var13) {
                     var4 = var13;
                     break label83;
                  }
               }

               label85: {
                  try {
                     if (var3 == null) {
                        var2 = null;
                        break label85;
                     }
                  } catch (Throwable var12) {
                     var4 = var12;
                     break label83;
                  }

                  try {
                     var2 = this.A(var3);
                  } catch (Throwable var11) {
                     var4 = var11;
                     break label83;
                  }
               }

               try {
                  if (var1 == null) {
                     return var2;
                  }
                  break label86;
               } catch (Throwable var10) {
                  var4 = var10;
               }
            }

            try {
               if (var1 != null) {
                  try {
                     var1.close();
                  } catch (Throwable var8) {
                     var4.addSuppressed(var8);
                  }
               }
            } catch (Exception var9) {
               System.err.println("[CoreAuth] Could not load Core Client logo: " + var9);
               return null;
            }

            try {
               throw CoreAuthentication.rethrowUnchecked(var4);
            } catch (Exception var7) {
               System.err.println("[CoreAuth] Could not load Core Client logo: " + var7);
               return null;
            }
         }

         CoreAuthentication.B(var1);
         return var2;
      }

      private Image A(BufferedImage var1) {
         BufferedImage var2 = new BufferedImage(var1.getWidth(), var1.getHeight(), 2);
         int var3 = 0;

         while (true) {
            int var13 = var1.getHeight();
            if (var3 >= var13) {
               return this.B(var2);
            }

            int var4 = 0;

            while (true) {
               int var14 = var1.getWidth();
               if (var4 >= var14) {
                  var3++;
                  break;
               }

               int var5 = var1.getRGB(var4, var3);
               int var10 = var5 >>> 24;
               int var6 = var10 & 0xFF;
               int var11 = var5 >>> 16;
               int var7 = var11 & 0xFF;
               int var12 = var5 >>> 8;
               int var8 = var12 & 0xFF;
               int var9 = var5 & 0xFF;
               if (var6 > 0 && var7 < 34 && var8 < 34 && var9 < 34) {
                  var2.setRGB(var4, var3, 0);
               } else {
                  var2.setRGB(var4, var3, var5);
               }

               var4++;
            }
         }
      }

      private Image B(BufferedImage var1) {
         int var2 = var1.getWidth();
         int var3 = var1.getHeight();
         int var4 = -1;
         int var5 = -1;
         int var6 = 0;

         while (true) {
            int var15 = var1.getHeight();
            if (var6 >= var15) {
               if (var4 >= var2 && var5 >= var3) {
                  return var1.getSubimage(var2, var3, var4 - var2 + 1, var5 - var3 + 1);
               }

               return var1;
            }

            int var7 = 0;

            while (true) {
               int var16 = var1.getWidth();
               if (var7 >= var16) {
                  var6++;
                  break;
               }

               int var8 = var1.getRGB(var7, var6);
               int var9 = var8 >>> 24;
               int var10 = var9 & 0xFF;
               if (var10 > 8) {
                  int var11 = Math.min(var2, var7);
                  var2 = var11;
                  int var12 = Math.min(var3, var6);
                  var3 = var12;
                  int var13 = Math.max(var4, var7);
                  var4 = var13;
                  int var14 = Math.max(var5, var6);
                  var5 = var14;
               }

               var7++;
            }
         }
      }

      private void A(Graphics2D var1, int var2, int var3) {
         float[] var6 = new float[]{0.0F, 1.0F};
         Color[] var7 = new Color[2];
         Color var5 = new Color(255, 22, 30);
         var7[0] = var5;
         Color var8 = new Color(255, 255, 255);
         var7[1] = var8;
         LinearGradientPaint var4 = new LinearGradientPaint(var2, var3, var2 + 220, var3 + 120, var6, var7);
         var1.setPaint(var4);
         var1.fillRoundRect(var2, var3, 220, 118, 24, 24);
         var1.setColor(Color.BLACK);
         var1.setFont(CoreAuthentication.A("Inter", 1, 64));
         var1.drawString("CORE", var2 + 22, var3 + 76);
      }
   }

   private static final class SecondaryButton extends JButton {
      private boolean B;
      private boolean A;

      private SecondaryButton(String var1) {
         super(var1);
         this.setOpaque(false);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         this.setFont(CoreAuthentication.A("Inter", 1, 12));
         this.setCursor(Cursor.getPredefinedCursor(12));
         MouseAdapter var2 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               SecondaryButton.this.A = true;
               SecondaryButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               SecondaryButton.this.A = false;
               SecondaryButton.this.repaint();
            }
         };
         this.addMouseListener(var2);
      }

      private void A(boolean var1) {
         this.B = var1;
         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var4 = var1.create();
         ((Graphics2D)var4).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var7;
         if (this.B) {
            var7 = CoreAuthentication.W;
         } else {
            var7 = new Color(158, 166, 174);
         }

         ((Graphics2D)var4).setColor(var7);
         ((Graphics2D)var4).setFont(this.getFont());
         FontMetrics var3 = ((Graphics2D)var4).getFontMetrics();
         ((Graphics2D)var4)
            .drawString(
               this.getText(), (this.getWidth() - var3.stringWidth(this.getText())) / 2, (this.getHeight() + var3.getAscent() - var3.getDescent()) / 2 - 3
            );
         if (this.B) {
            float[] var8 = new float[]{0.0F, 0.5F, 1.0F};
            Color[] var9 = new Color[3];
            Color var2 = new Color(0, 0, 0, 0);
            var9[0] = var2;
            Color var10 = new Color(185, 112, 255);
            var9[1] = var10;
            Color var11 = new Color(0, 0, 0, 0);
            var9[2] = var11;
            LinearGradientPaint var6 = new LinearGradientPaint(28.0F, this.getHeight() - 5, this.getWidth() - 28, this.getHeight() - 5, var8, var9);
            ((Graphics2D)var4).setPaint(var6);
            ((Graphics2D)var4).fillRoundRect(28, this.getHeight() - 5, this.getWidth() - 56, 3, 3, 3);
         } else if (this.A) {
            Color var5 = new Color(255, 255, 255, 26);
            ((Graphics2D)var4).setColor(var5);
            ((Graphics2D)var4).fillRoundRect(28, this.getHeight() - 5, this.getWidth() - 56, 2, 2, 2);
         }

         ((Graphics2D)var4).dispose();
      }
   }

   private static final class BackgroundPanel extends JPanel {
      private final Image A;

      private BackgroundPanel(Image var1) {
         this.A = var1;
         this.setOpaque(false);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         super.paintComponent(var1);
         if (this.A != null) {
            Graphics var8 = var1.create();
            ((Graphics2D)var8).setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            int var2 = Math.max(1, this.A.getWidth(null));
            int var3 = Math.max(1, this.A.getHeight(null));
            double var4 = Math.min((double)this.getWidth() / var2, (double)this.getHeight() / var3);
            int var6 = Math.max(1, (int)Math.round(var2 * var4));
            int var7 = Math.max(1, (int)Math.round(var3 * var4));
            boolean var9 = ((Graphics2D)var8).drawImage(this.A, (this.getWidth() - var6) / 2, (this.getHeight() - var7) / 2, var6, var7, null);
            ((Graphics2D)var8).dispose();
         }
      }
   }

   private static final class State2 {
      private static CoreAuthentication.AuthResponse B(String var0, String var1, String var2) {
         return CoreAuthentication.A(var0, var1, var2);
      }

      private static CoreAuthentication.SavedCredentials A(String var0, String var1, String var2) {
         return CoreAuthentication.B(var0, var1, var2);
      }
   }

   private static final class ToggleButton extends JButton {
      private float A;
      private float B;
      private boolean E;
      private float D;
      private final Timer C;

      private ToggleButton(String var1) {
         super(var1);
         this.setOpaque(false);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         Color var2 = new Color(255, 255, 255);
         this.setForeground(var2);
         this.setFont(CoreAuthentication.A("Inter", 1, 14));
         this.setCursor(Cursor.getPredefinedCursor(12));
         Timer var3 = new Timer(16, var1x -> {
            this.D = (this.D + 10.0F) % 360.0F;
            this.repaint();
         });
         this.C = var3;
         MouseAdapter var4 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               ToggleButton.this.A = 1.0F;
               ToggleButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               ToggleButton.this.A = 0.0F;
               ToggleButton.this.B = 0.0F;
               ToggleButton.this.repaint();
            }

            @Override
            public void mousePressed(MouseEvent var1) {
               ToggleButton.this.B = 1.0F;
               ToggleButton.this.repaint();
            }

            @Override
            public void mouseReleased(MouseEvent var1) {
               ToggleButton.this.B = 0.0F;
               ToggleButton.this.repaint();
            }
         };
         this.addMouseListener(var4);
      }

      private void A(boolean var1) {
         this.E = var1;
         if (var1 && !this.C.isRunning()) {
            this.C.start();
         } else if (!var1) {
            this.C.stop();
         }

         this.repaint();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         byte var4;
         if (this.B > 0.0F) {
            var4 = 2;
         } else {
            var4 = 0;
         }

         if (this.isEnabled()) {
            Color var7 = new Color(111, 48, 220, Math.round(24.0F + this.A * 34.0F));
            ((Graphics2D)var3).setColor(var7);
            ((Graphics2D)var3).fillRoundRect(8 - var4, 10 - var4, this.getWidth() - 16 + var4 * 2, this.getHeight() - 12 + var4 * 2, 22, 22);
            LinearGradientPaint var8;
            int var14 = this.getWidth();
            int var16 = this.getHeight();
            float[] var19 = new float[]{0.0F, 1.0F};
            Color[] var22 = new Color[2];
            Color var29;
            if (this.A > 0.0F) {
               var29 = new Color(174, 100, 255);
            } else {
               var29 = new Color(133, 65, 235);
            }

            var22[0] = var29;
            Color var26;
            if (this.A > 0.0F) {
               var26 = new Color(89, 40, 177);
            } else {
               var26 = new Color(68, 25, 145);
            }

            var22[1] = var26;
            var8 = new LinearGradientPaint(0.0F, 0.0F, var14, var16, var19, var22);
            ((Graphics2D)var3).setPaint(var8);
         } else {
            int var15 = this.getWidth();
            int var18 = this.getHeight();
            float[] var21 = new float[]{0.0F, 1.0F};
            Color[] var24 = new Color[2];
            Color var27 = new Color(72, 48, 50);
            var24[0] = var27;
            Color var28 = new Color(42, 34, 36);
            var24[1] = var28;
            LinearGradientPaint var13 = new LinearGradientPaint(0.0F, 0.0F, var15, var18, var21, var24);
            ((Graphics2D)var3).setPaint(var13);
         }

         ((Graphics2D)var3).fillRoundRect(var4, var4, this.getWidth() - var4 * 2, this.getHeight() - var4 * 2, 18, 18);
         if (this.isEnabled()) {
            ((Graphics2D)var3).setComposite(AlphaComposite.getInstance(3, 0.1F + this.A * 0.06F));
            int var17 = this.getHeight();
            float[] var20 = new float[]{0.0F, 1.0F};
            Color[] var23 = new Color[]{Color.WHITE, null};
            Color var25 = new Color(255, 255, 255, 0);
            var23[1] = var25;
            LinearGradientPaint var9 = new LinearGradientPaint(0.0F, 0.0F, 0.0F, var17 / 2.0F, var20, var23);
            ((Graphics2D)var3).setPaint(var9);
            ((Graphics2D)var3).fillRoundRect(var4 + 2, var4 + 2, this.getWidth() - var4 * 2 - 4, this.getHeight() / 2, 16, 16);
            ((Graphics2D)var3).setComposite(AlphaComposite.SrcOver);
         }

         if (this.E) {
            int var30 = (this.getWidth() - 20) / 2;
            int var31 = (this.getHeight() - 20) / 2;
            BasicStroke var11 = new BasicStroke(3.0F, 1, 1);
            ((Graphics2D)var3).setStroke(var11);
            Color var12 = new Color(255, 255, 255, 70);
            ((Graphics2D)var3).setColor(var12);
            ((Graphics2D)var3).drawArc(var30, var31, 20, 20, 0, 360);
            ((Graphics2D)var3).setColor(Color.WHITE);
            ((Graphics2D)var3).drawArc(var30, var31, 20, 20, (int)this.D, 105);
         } else {
            ((Graphics2D)var3).setColor(this.getForeground());
            ((Graphics2D)var3).setFont(this.getFont());
            FontMetrics var2 = ((Graphics2D)var3).getFontMetrics();
            int var5 = this.getWidth();
            int var6 = this.getHeight();
            int var10 = var2.getAscent();
            ((Graphics2D)var3).drawString(this.getText(), (var5 - var2.stringWidth(this.getText())) / 2, (var6 + var10 - var2.getDescent()) / 2);
         }

         ((Graphics2D)var3).dispose();
      }
   }

   private static final class PasswordField extends JPasswordField {
      private final String E;
      private final boolean B;
      private final String C;
      private boolean D;
      private int A;

      private PasswordField(String var1, boolean var2) {
         this.E = var1;
         this.B = var2;
         String var5;
         if (var1.toLowerCase().contains("password")) {
            var5 = "*";
         } else if (var1.toLowerCase().contains("license")) {
            var5 = "#";
         } else {
            var5 = "@";
         }

         this.C = var5;
         this.setOpaque(false);
         EmptyBorder var3 = new EmptyBorder(0, 58, 0, 18);
         this.setBorder(var3);
         this.setForeground(CoreAuthentication.W);
         this.setCaretColor(CoreAuthentication.N);
         this.setFont(CoreAuthentication.A("Inter", 1, 14));
         if (!var2) {
            this.setEchoChar((char)0);
         }

         FocusAdapter var4 = new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent var1) {
               PasswordField.this.D = true;
               PasswordField.this.repaint();
            }

            @Override
            public void focusLost(FocusEvent var1) {
               PasswordField.this.D = false;
               PasswordField.this.repaint();
            }
         };
         this.addFocusListener(var4);
      }

      private String B() {
         String var1 = new String(this.getPassword());
         return var1.trim();
      }

      private char[] A() {
         return this.getPassword();
      }

      private void C() {
         Timer var1 = new Timer(18, null);
         final int[] var1x = new int[1];
         var1.addActionListener(var2 -> {
            int[] var3 = new int[]{-4, 4, -3, 3, -2, 2, 0};
            int var5 = var1x[0];
            int var4 = var3[Math.min(var5, var3.length - 1)];
            this.A = var4;
            int var6 = var1x[0]++;
            if (var1x[0] >= var3.length) {
               ((Timer)var2.getSource()).stop();
            }

            this.repaint();
         });
         var1.start();
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var4 = var1.create();
         ((Graphics2D)var4).translate(this.A, 0);
         ((Graphics2D)var4).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         LinearGradientPaint var5;
         int var20 = this.getWidth();
         int var21 = this.getHeight();
         float[] var22 = new float[]{0.0F, 1.0F};
         Color[] var23 = new Color[2];
         Color var24;
         if (this.D) {
            var24 = new Color(17, 18, 24, 248);
         } else {
            var24 = CoreAuthentication.Q;
         }

         var23[0] = var24;
         Color var25 = new Color(8, 9, 13, 246);
         var23[1] = var25;
         var5 = new LinearGradientPaint(0.0F, 0.0F, var20, var21, var22, var23);
         ((Graphics2D)var4).setPaint(var5);
         ((Graphics2D)var4).fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 20, 20);
         if (this.D) {
            Color var6 = new Color(120, 58, 220, 28);
            ((Graphics2D)var4).setColor(var6);
            ((Graphics2D)var4).fillRoundRect(4, 4, this.getWidth() - 8, this.getHeight() - 8, 16, 16);
         }

         if (this.D) {
            Color var7 = new Color(150, 84, 245, 105);
            ((Graphics2D)var4).setColor(var7);
            BasicStroke var8 = new BasicStroke(1.2F);
            ((Graphics2D)var4).setStroke(var8);
         } else {
            Color var14 = new Color(91, 94, 103, 82);
            ((Graphics2D)var4).setColor(var14);
            BasicStroke var15 = new BasicStroke(1.0F);
            ((Graphics2D)var4).setStroke(var15);
         }

         ((Graphics2D)var4).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, 20, 20);
         Color var13;
         if (this.D) {
            var13 = new Color(214, 68, 78);
         } else {
            var13 = new Color(112, 120, 130);
         }

         ((Graphics2D)var4).setColor(var13);
         ((Graphics2D)var4).setFont(CoreAuthentication.A("Inter", 1, 13));
         FontMetrics var2 = ((Graphics2D)var4).getFontMetrics();
         String var9 = this.C;
         String var17 = this.C;
         int var16 = this.getHeight();
         int var18 = var2.getAscent();
         int var19 = var2.getDescent();
         ((Graphics2D)var4).drawString(var9, 29 - var2.stringWidth(var17) / 2, (var16 + var18 - var19) / 2);
         Color var10 = new Color(255, 255, 255, 12);
         ((Graphics2D)var4).setColor(var10);
         ((Graphics2D)var4).drawLine(48, 14, 48, this.getHeight() - 14);
         if (this.B().isEmpty() && !this.D) {
            Color var11 = new Color(124, 132, 142);
            ((Graphics2D)var4).setColor(var11);
            ((Graphics2D)var4).setFont(this.getFont());
            FontMetrics var3 = ((Graphics2D)var4).getFontMetrics();
            ((Graphics2D)var4).drawString(this.E, 60, (this.getHeight() + var3.getAscent() - var3.getDescent()) / 2);
         } else if (this.B().isEmpty()) {
            Color var12 = new Color(183, 106, 114);
            ((Graphics2D)var4).setColor(var12);
            ((Graphics2D)var4).setFont(CoreAuthentication.A("Inter", 1, 10));
            ((Graphics2D)var4).drawString(this.E, 60, 13);
         }

         ((Graphics2D)var4).dispose();
         super.paintComponent(var1);
      }
   }

   private static final class RememberCheckBox extends JCheckBox {
      private float A;

      private RememberCheckBox(String var1) {
         super(var1);
         this.setOpaque(false);
         Color var2 = new Color(198, 210, 219);
         this.setForeground(var2);
         this.setFont(CoreAuthentication.A("Inter", 1, 13));
         this.setCursor(Cursor.getPredefinedCursor(12));
         MouseAdapter var3 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               RememberCheckBox.this.A = 1.0F;
               RememberCheckBox.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               RememberCheckBox.this.A = 0.0F;
               RememberCheckBox.this.repaint();
            }
         };
         this.addMouseListener(var3);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var2 = var1.create();
         ((Graphics2D)var2).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         Color var3 = new Color(15, 24, 35);
         ((Graphics2D)var2).setColor(var3);
         ((Graphics2D)var2).fillRoundRect(1, 5, 18, 18, 7, 7);
         Color var5;
         if (this.isSelected()) {
            var5 = new Color(167, 98, 255);
         } else {
            var5 = new Color(95, 98, 106 + Math.round(16.0F * this.A));
         }

         ((Graphics2D)var2).setColor(var5);
         ((Graphics2D)var2).drawRoundRect(1, 5, 18, 18, 7, 7);
         if (this.isSelected()) {
            BasicStroke var4 = new BasicStroke(2.0F, 1, 1);
            ((Graphics2D)var2).setStroke(var4);
            ((Graphics2D)var2).drawLine(6, 14, 10, 18);
            ((Graphics2D)var2).drawLine(10, 18, 17, 9);
         }

         ((Graphics2D)var2).setColor(this.getForeground());
         ((Graphics2D)var2).setFont(this.getFont());
         ((Graphics2D)var2).drawString(this.getText(), 29, 20);
         ((Graphics2D)var2).dispose();
      }
   }

   private static final class WebsiteButton extends JButton {
      private final Image B = A();
      private boolean A;

      private WebsiteButton() {
         super("trillium.solutions");
         this.setOpaque(false);
         this.setContentAreaFilled(false);
         this.setBorderPainted(false);
         this.setFocusPainted(false);
         this.setHorizontalAlignment(2);
         this.setCursor(Cursor.getPredefinedCursor(12));
         Dimension var1 = new Dimension(180, 32);
         this.setPreferredSize(var1);
         this.setFont(CoreAuthentication.A("Inter", 1, 12));
         this.addActionListener(var0 -> B());
         MouseAdapter var2 = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent var1) {
               WebsiteButton.this.A = true;
               WebsiteButton.this.repaint();
            }

            @Override
            public void mouseExited(MouseEvent var1) {
               WebsiteButton.this.A = false;
               WebsiteButton.this.repaint();
            }
         };
         this.addMouseListener(var2);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BICUBIC);
         if (this.B != null) {
            boolean var4 = ((Graphics2D)var3).drawImage(this.B, 0, 4, 24, 24, null);
         }

         ((Graphics2D)var3).setFont(this.getFont());
         Color var5;
         if (this.A) {
            var5 = new Color(235, 239, 245);
         } else {
            var5 = new Color(205, 213, 221);
         }

         ((Graphics2D)var3).setColor(var5);
         FontMetrics var2 = ((Graphics2D)var3).getFontMetrics();
         ((Graphics2D)var3).drawString(this.getText(), 32, (this.getHeight() + var2.getAscent() - var2.getDescent()) / 2);
         ((Graphics2D)var3).dispose();
      }

      private static Image A() {
         InputStream var0 = CoreAuthentication.class.getClassLoader().getResourceAsStream("assets/core-client/discord-logo.png");

         BufferedImage var2;
         label70: {
            Throwable var3;
            label62: {
               label69: {
                  try {
                     if (var0 == null) {
                        var2 = null;
                        break label69;
                     }
                  } catch (Throwable var10) {
                     var3 = var10;
                     break label62;
                  }

                  try {
                     var2 = ImageIO.read(var0);
                  } catch (Throwable var9) {
                     var3 = var9;
                     break label62;
                  }
               }

               try {
                  if (var0 == null) {
                     return var2;
                  }
                  break label70;
               } catch (Throwable var8) {
                  var3 = var8;
               }
            }

            try {
               if (var0 != null) {
                  try {
                     var0.close();
                  } catch (Throwable var6) {
                     var3.addSuppressed(var6);
                  }
               }
            } catch (Exception var7) {
               System.err.println("[CoreAuth] Could not load logo: " + var7);
               return null;
            }

            try {
               throw CoreAuthentication.rethrowUnchecked(var3);
            } catch (Exception var5) {
               System.err.println("[CoreAuth] Could not load logo: " + var5);
               return null;
            }
         }

         CoreAuthentication.B(var0);
         return var2;
      }

      private static void B() {
         try {
            if (Desktop.isDesktopSupported() && Desktop.getDesktop().isSupported(Action.BROWSE)) {
               Desktop var1 = Desktop.getDesktop();
               URI var2 = new URI("https://trillium.solutions");
               NetworkGuard.browse(var1, var2);
            }
         } catch (Exception var3) {
            System.err.println("[CoreAuth] Could not open link: " + var3);
         }
      }
   }

   private static final class BrandingPanel extends JPanel {
      private BrandingPanel(Image var1) {
         this.setOpaque(false);
         GridBagLayout var10 = new GridBagLayout();
         this.setLayout(var10);
         EmptyBorder var11 = new EmptyBorder(56, 24, 28, 24);
         this.setBorder(var11);
         GridBagConstraints var2 = new GridBagConstraints();
         var2.gridx = 0;
         var2.gridy = 0;
         var2.weightx = 1.0;
         var2.fill = 2;
         var2.anchor = 10;
         CoreAuthentication.BackgroundPanel var3 = new CoreAuthentication.BackgroundPanel(var1);
         Dimension var12 = new Dimension(150, 78);
         var3.setPreferredSize(var12);
         this.add(var3, var2);
         JLabel var4 = CoreAuthentication.A("NOVA CLIENT", 20, CoreAuthentication.W, 1);
         var4.setHorizontalAlignment(0);
         var2.gridy++;
         Insets var13 = new Insets(24, 0, 0, 0);
         var2.insets = var13;
         this.add(var4, var2);
         JLabel var5 = CoreAuthentication.A("FAST  ·  CLEAN  ·  POWERFUL", 11, CoreAuthentication.R, 1);
         var5.setHorizontalAlignment(0);
         var2.gridy++;
         Insets var14 = new Insets(8, 0, 0, 0);
         var2.insets = var14;
         this.add(var5, var2);
         Color var20 = new Color(184, 192, 202);
         JLabel var6 = CoreAuthentication.A(
            "<html><div style='text-align:center;'>Secure authentication required<br>before launching Minecraft.</div></html>", 11, var20, 1
         );
         var6.setHorizontalAlignment(0);
         var2.gridy++;
         Insets var15 = new Insets(32, 0, 0, 0);
         var2.insets = var15;
         this.add(var6, var2);
         var2.gridy++;
         var2.weighty = 1.0;
         Insets var16 = new Insets(0, 0, 0, 0);
         var2.insets = var16;
         JPanel var17 = new JPanel() {
            {
               this.setOpaque(false);
            }
         };
         this.add(var17, var2);
         FlowLayout var21 = new FlowLayout(1, 12, 0);
         JPanel var7 = new JPanel(var21);
         var7.setOpaque(false);
         CoreAuthentication.WebsiteButton var18 = new CoreAuthentication.WebsiteButton();
         Component var8 = var7.add(var18);
         CoreAuthentication.TextLabel var19 = new CoreAuthentication.TextLabel("v1.0.0");
         Component var9 = var7.add(var19);
         var2.gridy++;
         var2.weighty = 0.0;
         var2.fill = 2;
         this.add(var7, var2);
      }

      @Override
      protected void paintComponent(Graphics var1) {
         Graphics var3 = var1.create();
         ((Graphics2D)var3).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
         int var6 = this.getWidth();
         int var7 = this.getHeight();
         float[] var8 = new float[]{0.0F, 1.0F};
         Color[] var9 = new Color[2];
         Color var2 = new Color(255, 255, 255, 12);
         var9[0] = var2;
         Color var10 = new Color(255, 255, 255, 3);
         var9[1] = var10;
         LinearGradientPaint var4 = new LinearGradientPaint(0.0F, 0.0F, var6, var7, var8, var9);
         ((Graphics2D)var3).setPaint(var4);
         ((Graphics2D)var3).fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 26, 26);
         Color var5 = new Color(255, 255, 255, 12);
         ((Graphics2D)var3).setColor(var5);
         ((Graphics2D)var3).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, 26, 26);
         ((Graphics2D)var3).dispose();
         super.paintComponent(var1);
      }
   }

   private static final class State3 {
      private static boolean A() {
         return CoreAuthentication.State.A();
      }

      private static void C() {
         CoreAuthentication.State.A(true);
      }

      private static void B() {
         CoreAuthentication.State.A(false);
      }
   }

    private static final class CredentialsPanel
    extends JPanel {
        private final LicenseConfig S;
        private final Runnable H;
        private final RoundedPanel N;
        private final RoundedPanel M;
        private final PasswordField E;
        private final PasswordField F;
        private final PasswordField R;
        private final PasswordField V;
        private final PasswordField C;
        private final PasswordField W;
        private final RememberCheckBox T;
        private final ToggleButton U;
        private final ToggleButton O;
        private final SecondaryButton P;
        private final SecondaryButton Y;
        private final SubmitButton X;
        private final SubmitButton I;
        private final JLabel Z;
        private final JLabel G;
        private final Timer a;
        private final Timer J;
        private boolean A;
        private boolean b;
        private boolean L;
        private float recoveredState;
        private float B;
        private int K;
        private int D;
        private String Q;

        private CredentialsPanel(LicenseConfig licenseConfig, Runnable runnable) {
            Timer timer;
            Timer timer2;
            SubmitButton submitButton;
            SubmitButton submitButton2;
            SecondaryButton secondaryButton;
            SecondaryButton secondaryButton2;
            ToggleButton toggleButton;
            ToggleButton toggleButton2;
            RememberCheckBox rememberCheckBox;
            PasswordField passwordField;
            PasswordField passwordField2;
            PasswordField passwordField3;
            PasswordField passwordField4;
            PasswordField passwordField5;
            PasswordField passwordField6;
            RoundedPanel roundedPanel;
            RoundedPanel roundedPanel2;
            this.N = roundedPanel2 = new RoundedPanel();
            this.M = roundedPanel = new RoundedPanel();
            this.E = passwordField6 = new PasswordField("Username", false);
            this.F = passwordField5 = new PasswordField("Password", true);
            this.R = passwordField4 = new PasswordField("Username", false);
            this.V = passwordField3 = new PasswordField("Password", true);
            this.C = passwordField2 = new PasswordField("Confirm Password", true);
            this.W = passwordField = new PasswordField("License Key", true);
            this.T = rememberCheckBox = new RememberCheckBox("Remember Me");
            this.U = toggleButton2 = new ToggleButton("LOGIN");
            this.O = toggleButton = new ToggleButton("REGISTER");
            this.P = secondaryButton2 = new SecondaryButton("LOGIN");
            this.Y = secondaryButton = new SecondaryButton("REGISTER");
            this.X = submitButton2 = new SubmitButton("Create an account");
            this.I = submitButton = new SubmitButton("Already have an account? Login");
            this.Z = CoreAuthentication.A("Welcome back.", 13, CoreAuthentication.R, 1);
            this.G = CoreAuthentication.A(" ", 13, CoreAuthentication.N, 1);
            this.Q = "";
            this.S = licenseConfig;
            this.H = runnable;
            this.setOpaque(false);
            this.setDoubleBuffered(true);
            this.setLayout(null);
            this.W.setText(licenseConfig.component1());
            this.T.setSelected(true);
            this.P.setBounds(60, 42, 200, 38);
            this.Y.setBounds(280, 42, 200, 38);
            this.P.addActionListener(actionEvent -> this.A(false));
            this.Y.addActionListener(actionEvent -> this.A(true));
            Component component = this.add(this.P);
            Component component2 = this.add(this.Y);
            this.P.A(true);
            this.Y.A(false);
            this.E();
            this.A();
            Component component3 = this.add(this.N);
            Component component4 = this.add(this.M);
            this.N.setBounds(60, 122, 420, 332);
            this.M.setBounds(60, 96, 420, 358);
            this.M.A(0.0f);
            this.M.setVisible(false);
            this.Z.setBounds(60, 458, 420, 24);
            this.Z.setHorizontalAlignment(0);
            this.G.setBounds(60, 482, 420, 24);
            this.G.setHorizontalAlignment(0);
            Component component5 = this.add(this.Z);
            Component component6 = this.add(this.G);
            this.X.addActionListener(actionEvent -> this.A(true));
            this.I.addActionListener(actionEvent -> this.A(false));
            this.U.addActionListener(actionEvent -> this.D());
            this.O.addActionListener(actionEvent -> this.B());
            this.a = timer2 = new Timer(16, actionEvent -> this.C());
            this.J = timer = new Timer(16, actionEvent -> {
                this.B = (this.B + 8.0f) % 360.0f;
                this.repaint();
            });
            if ("true".equalsIgnoreCase(CoreAuthentication.Q("CORE_AUTH_TEST_MODE")) || Boolean.getBoolean("core.auth.testMode")) {
                SwingUtilities.invokeLater(this::G);
            }
        }

        @Override
        public void doLayout() {
            int n = Math.max(420, this.getWidth() - 96);
            int n2 = Math.max(40, (this.getWidth() - n) / 2);
            int n3 = n / 2;
            this.P.setBounds(n2, 42, n3, 38);
            this.Y.setBounds(n2 + n3, 42, n - n3, 38);
            this.N.setBounds(n2, 132, n, 326);
            this.M.setBounds(n2, 108, n, 356);
            this.Z.setBounds(n2, 466, n, 24);
            this.G.setBounds(n2, 490, n, 24);
            this.B(n);
            this.A(n);
        }

        private void B(int n) {
            this.A(this.N, n);
            this.E.setBounds(0, 92, n, 48);
            this.F.setBounds(0, 164, n, 48);
            this.T.setBounds(0, 228, Math.min(180, n), 28);
            this.U.setBounds(0, 272, n, 48);
            this.X.setBounds((n - 172) / 2, 336, 172, 24);
        }

        private void A(int n) {
            this.A(this.M, n);
            this.R.setBounds(0, 66, n, 48);
            this.V.setBounds(0, 120, n, 48);
            this.C.setBounds(0, 174, n, 48);
            this.W.setBounds(0, 228, n, 48);
            this.O.setBounds(0, 296, n, 48);
            this.I.setBounds((n - 220) / 2, 350, 220, 24);
        }

        private void A(JPanel jPanel, int n) {
            int n2 = 0;
            Component[] componentArray = jPanel.getComponents();
            int n3 = 0;
            while (true) {
                block3: {
                    block5: {
                        Component component;
                        block4: {
                            block2: {
                                if (n3 >= componentArray.length) break block2;
                                Component component2 = componentArray[n3];
                                Component component3 = component2;
                                Component component4 = component3;
                                if (!(component4 instanceof JLabel)) break block3;
                                component = component3;
                                if (n2 != 0) break block4;
                                ((JLabel)component).setBounds(0, 0, n, 34);
                                break block5;
                            }
                            return;
                        }
                        if (n2 == 1) {
                            ((JLabel)component).setBounds(0, 38, n, 22);
                        }
                    }
                    ++n2;
                }
                ++n3;
            }
        }

        private void E() {
            this.N.setLayout(null);
            this.A(this.N, "Sign in", "Continue to Core Client", 0);
            this.E.setBounds(0, 84, 420, 48);
            this.F.setBounds(0, 150, 420, 48);
            this.T.setBounds(0, 212, 158, 28);
            this.U.setBounds(0, 250, 420, 48);
            this.X.setBounds(124, 306, 172, 24);
            Component component = this.N.add(this.E);
            Component component2 = this.N.add(this.F);
            Component component3 = this.N.add(this.T);
            Component component4 = this.N.add(this.U);
            Component component5 = this.N.add(this.X);
        }

        private void A() {
            this.M.setLayout(null);
            this.A(this.M, "Create account", "Bind this key to your account", 0);
            this.R.setBounds(0, 62, 420, 44);
            this.V.setBounds(0, 112, 420, 44);
            this.C.setBounds(0, 162, 420, 44);
            this.W.setBounds(0, 212, 420, 44);
            this.O.setBounds(0, 274, 420, 48);
            this.I.setBounds(100, 328, 220, 24);
            Component component = this.M.add(this.R);
            Component component2 = this.M.add(this.V);
            Component component3 = this.M.add(this.C);
            Component component4 = this.M.add(this.W);
            Component component5 = this.M.add(this.O);
            Component component6 = this.M.add(this.I);
        }

        private void A(JPanel jPanel, String string, String string2, int n) {
            JLabel jLabel = CoreAuthentication.A(string, 26, CoreAuthentication.W, 1);
            jLabel.setBounds(0, n, 420, 34);
            jLabel.setHorizontalAlignment(0);
            JLabel jLabel2 = CoreAuthentication.A(string2, 13, CoreAuthentication.R, 1);
            jLabel2.setBounds(0, n + 38, 420, 22);
            jLabel2.setHorizontalAlignment(0);
            Component component = jPanel.add(jLabel);
            Component component2 = jPanel.add(jLabel2);
        }

        private void D(String string) {
            if (!CoreAuthentication.H()) {
                CoreAuthentication.B();
                return;
            }
            this.A(true, "Checking saved session...");
            this.A((long l) -> {
                AuthResponse authResponse = CoreAuthentication.A(this.S.component2(), "/api/auth/session", "{\"token\":\"" + CoreAuthentication.C(string) + "\",\"hwid\":\"" + CoreAuthentication.C(CoreAuthentication.D()) + "\"}", l);
                if (!authResponse.component1()) {
                    CoreAuthentication.B();
                    return authResponse;
                }
                return this.A(authResponse, string, true, l);
            });
        }

        private void C(String string) {
            String string2 = string == null ? "" : string.trim();
            if (string2.isBlank()) {
                return;
            }
            this.E.setText(string2);
            this.R.setText(string2);
        }

        private void B(String string) {
            this.C(string);
            this.Q = CoreAuthentication.K();
            if (!string.isBlank() && !this.Q.isBlank()) {
                this.F.setText(CoreAuthentication.A);
                this.T.setSelected(true);
            }
        }

        private void D() {
            if (this.b) {
                System.err.println("[CoreAuth] Login click ignored because an auth request is already running.");
                return;
            }
            System.err.println("[CoreAuth] Login button clicked.");
            String string = this.E.B();
            char[] cArray = this.F.A();
            if (string.length() < 3 || cArray.length < 4) {
                this.A("Invalid username or password.");
                Arrays.fill(cArray, (char)0);
                return;
            }
            String string2 = new String(cArray);
            boolean bl = CoreAuthentication.A.equals(string2) && !this.Q.isBlank();
            String string3 = bl ? this.Q : CoreAuthentication.A(cArray);
            Arrays.fill(cArray, (char)0);
            this.A(true, "Authenticating...");
            this.A((long l) -> {
                AuthResponse authResponse = CoreAuthentication.A(this.S.component2(), "/api/auth/login", "{\"username\":\"" + CoreAuthentication.C(string) + "\",\"passwordHash\":\"" + string3 + "\",\"hwid\":\"" + CoreAuthentication.C(CoreAuthentication.D()) + "\"}", l);
                if (!authResponse.component1()) {
                    return authResponse;
                }
                AuthResponse authResponse2 = this.A(authResponse, authResponse.component2(), this.T.isSelected(), l);
                if (authResponse2.component1() && this.T.isSelected()) {
                    CoreAuthentication.F(string);
                    CoreAuthentication.G(string3);
                    this.Q = string3;
                }
                return authResponse2;
            });
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private void B() {
            String string;
            char[] cArray;
            char[] cArray2;
            String string2;
            char[] cArray3;
            char[] cArray4;
            block12: {
                block11: {
                    block10: {
                        block9: {
                            if (this.b) {
                                System.err.println("[CoreAuth] Register click ignored because an auth request is already running.");
                                return;
                            }
                            System.err.println("[CoreAuth] Register button clicked.");
                            cArray4 = new char[]{};
                            cArray3 = new char[]{};
                            try {
                                System.err.println("[CoreAuth] Register step 1/5: reading fields.");
                                string2 = this.R.B();
                                cArray2 = this.V.A();
                                cArray = this.C.A();
                                cArray4 = cArray2;
                                string = this.W.B();
                                System.err.println("[CoreAuth] Register fields read. username=" + string2 + " password=<redacted> licenseKey=<redacted>");
                                System.err.println("[CoreAuth] Register step 2/5: validating fields.");
                                cArray4 = cArray2;
                                cArray3 = cArray;
                                if (string2.length() >= 3) break block9;
                                this.A("Username must be at least 3 characters.");
                                System.err.println("[CoreAuth] Register validation failed: username too short.");
                                cArray4 = cArray2;
                                cArray3 = cArray;
                            }
                            catch (Throwable throwable) {
                                Arrays.fill(cArray4, (char)0);
                                Arrays.fill(cArray3, (char)0);
                                System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
                                throw throwable;
                            }
                            Arrays.fill(cArray2, (char)0);
                            Arrays.fill(cArray, (char)0);
                            System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
                            return;
                        }
                        cArray4 = cArray2;
                        cArray3 = cArray;
                        if (cArray2.length >= 4) break block10;
                        this.A("Password is too short.");
                        System.err.println("[CoreAuth] Register validation failed: password too short.");
                        cArray4 = cArray2;
                        cArray3 = cArray;
                        Arrays.fill(cArray2, (char)0);
                        Arrays.fill(cArray, (char)0);
                        System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
                        return;
                    }
                    cArray4 = cArray2;
                    cArray3 = cArray;
                    if (Arrays.equals(cArray2, cArray)) break block11;
                    this.A("Passwords do not match.");
                    System.err.println("[CoreAuth] Register validation failed: passwords do not match.");
                    cArray4 = cArray2;
                    cArray3 = cArray;
                    Arrays.fill(cArray2, (char)0);
                    Arrays.fill(cArray, (char)0);
                    System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
                    return;
                }
                cArray4 = cArray2;
                cArray3 = cArray;
                if (!string.isBlank()) break block12;
                this.A("Enter a valid license key.");
                System.err.println("[CoreAuth] Register validation failed: license key is empty.");
                cArray4 = cArray2;
                cArray3 = cArray;
                Arrays.fill(cArray2, (char)0);
                Arrays.fill(cArray, (char)0);
                System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
                return;
            }
            try {
                System.err.println("[CoreAuth] Register field validation passed.");
                System.err.println("[CoreAuth] Register step 3/5: hashing password.");
                String string3 = CoreAuthentication.A(cArray2);
                System.err.println("[CoreAuth] Register password hash created.");
                this.A(true, "Creating account...");
                System.err.println("[CoreAuth] Register UI locked; spinner started.");
                this.A((long l) -> {
                    AuthResponse authResponse;
                    try {
                        System.err.println("[CoreAuth] Register step 4/5: checking auth server health.");
                        System.err.println("[CoreAuth] Register step 5/5: sending register request.");
                        authResponse = CoreAuthentication.A(this.S.component2(), "/api/auth/register", "{\"username\":\"" + CoreAuthentication.C(string2) + "\",\"passwordHash\":\"" + string3 + "\",\"licenseKey\":\"" + CoreAuthentication.C(string) + "\",\"hwid\":\"" + CoreAuthentication.C(CoreAuthentication.D()) + "\"}", l);
                        System.err.println("[CoreAuth] Register request finished. success=" + authResponse.component1() + " message=" + authResponse.component6());
                        if (!authResponse.component1()) {
                            System.err.println("[CoreAuth] Register network flow finished.");
                            return authResponse;
                        }
                    }
                    catch (Throwable throwable) {
                        try {
                            System.err.println("[CoreAuth] Register flow exception: " + String.valueOf(throwable));
                            throwable.printStackTrace(System.err);
                            AuthResponse authResponse2 = new AuthResponse(false, "", "", "", "", this.A(throwable));
                            return authResponse2;
                        }
                        finally {
                            System.err.println("[CoreAuth] Register network flow finished.");
                        }
                    }
                    {
                        System.err.println("[CoreAuth] Register activation started.");
                        AuthResponse authResponse3 = this.A(authResponse, authResponse.component2(), this.T.isSelected(), l);
                        if (authResponse3.component1() && this.T.isSelected()) {
                            CoreAuthentication.F(string2);
                            CoreAuthentication.G(string3);
                            this.Q = string3;
                        }
                        System.err.println("[CoreAuth] Register activation finished. success=" + authResponse3.component1() + " message=" + authResponse3.component6());
                        System.err.println("[CoreAuth] Register network flow finished.");
                        return authResponse3;
                    }
                });
                cArray4 = cArray2;
                cArray3 = cArray;
                cArray4 = cArray2;
                cArray3 = cArray;
            }
            catch (Throwable throwable) {
                System.err.println("[CoreAuth] Register click handler exception: " + String.valueOf(throwable));
                throwable.printStackTrace(System.err);
                this.A(this.A(throwable));
                this.F();
                cArray4 = cArray2;
                cArray3 = cArray;
            }
            Arrays.fill(cArray2, (char)0);
            Arrays.fill(cArray, (char)0);
            System.err.println("[CoreAuth] Register click handler returned; password buffers cleared.");
        }

        private AuthResponse A(AuthResponse authResponse, String string, boolean bl, long l) {
            SavedCredentials savedCredentials;
            String string2 = this.S.component1();
            if (!string2.isBlank() && !(savedCredentials = CoreAuthentication.B(this.S.component2(), string2, CoreAuthentication.D(), l)).component1()) {
                AuthResponse authResponse2 = new AuthResponse(false, "", "", "", "", savedCredentials.component2());
                return authResponse2;
            }
            if (bl) {
                CoreAuthentication.N(string);
                CoreAuthentication.S(CoreAuthentication.D());
                CoreAuthentication.F(authResponse.component3());
            } else {
                CoreAuthentication.B();
                CoreAuthentication.F();
                this.Q = "";
            }
            return authResponse;
        }

        private void A(State state) {
            this.A(state, true);
        }

        private void G() {
            if (this.b) {
                return;
            }
            this.A(true, "Testing auth server...");
            this.A((long l) -> CoreAuthentication.A(this.S.component2(), l), false);
        }

        private void A(State state, boolean bl) {
            long l = CoreAuthentication.L();
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            Timer timer = new Timer(15000, actionEvent -> {
                if (!atomicBoolean.compareAndSet(false, true)) {
                    return;
                }
                System.err.println("[CoreAuth] Request timeout after 15000 ms.");
                AuthResponse authResponse = new AuthResponse(false, "", "", "", "", CoreAuthentication.I);
                this.A(authResponse, bl);
            });
            timer.setRepeats(false);
            timer.start();
            Thread thread = new Thread(() -> {
                AuthResponse authResponse;
                try {
                    System.err.println("[CoreAuth] Auth task started. Server=" + this.S.component2());
                    authResponse = state.A(l);
                    System.err.println("[CoreAuth] Auth task completed. success=" + authResponse.component1() + " message=" + authResponse.component6());
                }
                catch (Throwable throwable) {
                    AuthResponse authResponse2;
                    System.err.println("[CoreAuth] Unhandled auth task exception: " + String.valueOf(throwable));
                    throwable.printStackTrace(System.err);
                    authResponse = authResponse2 = new AuthResponse(false, "", "", "", "", this.A(throwable));
                }
                final AuthResponse completedResponse = authResponse;
                SwingUtilities.invokeLater(() -> {
                    if (!atomicBoolean.compareAndSet(false, true)) {
                        System.err.println("[CoreAuth] Ignoring late auth result after timeout.");
                        return;
                    }
                    timer.stop();
                    this.A(completedResponse, bl);
                });
            }, "CoreClientAuth");
            thread.setDaemon(true);
            thread.start();
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        private void A(AuthResponse authResponse, boolean bl) {
            try {
                if (!bl) {
                    JLabel jLabel = this.Z;
                    Color color = authResponse.component1() ? CoreAuthentication.X : CoreAuthentication.K;
                    jLabel.setForeground(color);
                    JLabel jLabel2 = this.Z;
                    String string = authResponse.component1() ? "Auth server reachable." : authResponse.component6();
                    jLabel2.setText(string);
                    this.G.setText(" ");
                    return;
                }
                if (authResponse.component1()) {
                    CoreAuthentication.State.A(true);
                    this.L = true;
                    this.Z.setForeground(CoreAuthentication.X);
                    this.Z.setText("Authenticated. Launching Minecraft...");
                    JLabel jLabel = this.G;
                    Object object = authResponse.component5().isBlank() ? "License active" : "Time left: " + authResponse.component5();
                    jLabel.setText((String)object);
                    this.repaint();
                    this.H.run();
                    return;
                }
                try {
                    CoreAuthentication.State.A(false);
                    this.A(authResponse.component6());
                    return;
                }
                catch (Throwable throwable) {
                    CoreAuthentication.State.A(false);
                    System.err.println("[CoreAuth] Failed to apply auth result on UI thread: " + String.valueOf(throwable));
                    throwable.printStackTrace(System.err);
                    this.A(this.A(throwable));
                    return;
                }
            }
            finally {
                System.err.println("[CoreAuth] Auth UI cleanup started.");
                this.F();
                System.err.println("[CoreAuth] Auth UI cleanup finished. spinner=stopped inputs=enabled buttons=enabled.");
            }
        }

        private String A(Throwable throwable) {
            String string;
            block1: {
                if (throwable instanceof SocketTimeoutException) {
                    return CoreAuthentication.I;
                }
                string = throwable == null ? "" : String.valueOf(throwable.getMessage()).trim();
                if (!string.isBlank()) break block1;
                string = "Authentication failed. Check the launcher log.";
            }
            return string;
        }

        private void A(boolean bl) {
            if (this.b || this.A == bl) {
                return;
            }
            this.A = bl;
            boolean bl2 = !this.A;
            this.P.A(bl2);
            this.Y.A(this.A);
            this.recoveredState = 0.0f;
            this.M.setVisible(true);
            this.N.setVisible(true);
            this.a.start();
            this.Z.setForeground(CoreAuthentication.R);
            JLabel jLabel = this.Z;
            String string = bl ? "Create your Core account." : "Welcome back.";
            jLabel.setText(string);
            this.G.setText(" ");
        }

        private void C() {
            this.recoveredState = Math.min(1.0f, this.recoveredState + 0.12f);
            float f = CoreAuthentication.A(this.recoveredState);
            float f2 = this.A ? 1.0f - f : f;
            float f3 = this.A ? f : 1.0f - f;
            this.N.A(f2);
            this.M.A(f3);
            this.doLayout();
            if (this.recoveredState >= 1.0f) {
                boolean bl = !this.A;
                this.N.setVisible(bl);
                this.M.setVisible(this.A);
                this.a.stop();
            }
            this.repaint();
        }

        private void A(boolean bl, String string) {
            this.b = bl;
            boolean bl2 = bl && !this.A;
            this.U.A(bl2);
            ToggleButton toggleButton = this.O;
            boolean bl3 = bl && this.A;
            toggleButton.A(bl3);
            ToggleButton toggleButton2 = this.U;
            boolean bl4 = !bl;
            toggleButton2.setEnabled(bl4);
            ToggleButton toggleButton3 = this.O;
            boolean bl5 = !bl;
            toggleButton3.setEnabled(bl5);
            SubmitButton submitButton = this.I;
            boolean bl6 = !bl;
            submitButton.setEnabled(bl6);
            SubmitButton submitButton2 = this.X;
            boolean bl7 = !bl;
            submitButton2.setEnabled(bl7);
            PasswordField[] passwordFieldArray = new PasswordField[]{this.E, this.F, this.R, this.V, this.C, this.W};
            for (int i = 0; i < passwordFieldArray.length; ++i) {
                PasswordField passwordField;
                PasswordField passwordField2;
                PasswordField passwordField3 = passwordField2 = (passwordField = passwordFieldArray[i]);
                boolean bl8 = !bl;
                passwordField3.setEnabled(bl8);
            }
            boolean bl9 = !bl;
            this.T.setEnabled(bl9);
            JLabel jLabel = this.Z;
            Color color = bl ? CoreAuthentication.N : CoreAuthentication.R;
            jLabel.setForeground(color);
            this.Z.setText(string);
            if (bl && !this.J.isRunning()) {
                this.J.start();
            } else if (!bl) {
                this.J.stop();
            }
            this.repaint();
        }

        private void F() {
            this.b = false;
            this.U.A(false);
            this.O.A(false);
            this.U.setText("LOGIN");
            this.O.setText("REGISTER");
            this.U.setEnabled(true);
            this.O.setEnabled(true);
            this.I.setEnabled(true);
            this.X.setEnabled(true);
            PasswordField[] passwordFieldArray = new PasswordField[]{this.E, this.F, this.R, this.V, this.C, this.W};
            for (int i = 0; i < passwordFieldArray.length; ++i) {
                PasswordField passwordField;
                PasswordField passwordField2;
                PasswordField passwordField3 = passwordField2 = (passwordField = passwordFieldArray[i]);
                passwordField3.setEnabled(true);
            }
            this.T.setEnabled(true);
            this.J.stop();
            this.repaint();
        }

        private void A(String string) {
            this.Z.setForeground(CoreAuthentication.K);
            JLabel jLabel = this.Z;
            if (string == null || string.isBlank()) {
                string = "Authentication failed.";
            }
            jLabel.setText(string);
            this.G.setText(" ");
            if (this.A) {
                this.V.C();
            } else {
                this.F.C();
            }
            this.K = 0;
            this.repaint();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            Graphics graphics2 = graphics.create();
            ((Graphics2D)graphics2).setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            Color color = new Color(0, 0, 0, 82);
            ((Graphics2D)graphics2).setColor(color);
            ((Graphics2D)graphics2).fillRoundRect(0 + 10, 14, this.getWidth() - 20, this.getHeight() - 8, 30, 30);
            int n = this.getWidth();
            int n2 = this.getHeight();
            float[] fArray = new float[]{0.0f, 1.0f};
            Color color2 = new Color(23, 24, 30, 236);
            Color color3 = new Color(8, 9, 13, 244);
            Color[] colorArray = new Color[]{color2, color3};
            LinearGradientPaint linearGradientPaint = new LinearGradientPaint(0.0f, 0.0f, n, n2, fArray, colorArray);
            ((Graphics2D)graphics2).setPaint(linearGradientPaint);
            ((Graphics2D)graphics2).fillRoundRect(0, 0, this.getWidth(), this.getHeight(), 34, 34);
            Color color4 = new Color(125, 67, 235, 42);
            ((Graphics2D)graphics2).setColor(color4);
            ((Graphics2D)graphics2).drawRoundRect(0, 0, this.getWidth() - 1, this.getHeight() - 1, 34, 34);
            float[] fArray2 = new float[]{0.0f, 0.5f, 1.0f};
            Color color5 = new Color(0, 0, 0, 0);
            Color color6 = new Color(125, 67, 235, 80);
            Color color7 = new Color(0, 0, 0, 0);
            Color[] colorArray2 = new Color[]{color5, color6, color7};
            LinearGradientPaint linearGradientPaint2 = new LinearGradientPaint(0 + 40, 0.0f, 0 + this.getWidth() - 40, 0.0f, fArray2, colorArray2);
            ((Graphics2D)graphics2).setPaint(linearGradientPaint2);
            ((Graphics2D)graphics2).fillRoundRect(0 + 44, 0, this.getWidth() - 88, 3, 3, 3);
            int n3 = Math.max(420, this.getWidth() - 96);
            int n4 = Math.max(40, (this.getWidth() - n3) / 2);
            int n5 = n3 / 2;
            Color color8 = new Color(0, 0, 0, 58);
            ((Graphics2D)graphics2).setColor(color8);
            ((Graphics2D)graphics2).fillRoundRect(0 + n4 - 6, 34, n3 + 12, 54, 27, 27);
            Color color9 = new Color(255, 255, 255, 14);
            ((Graphics2D)graphics2).setColor(color9);
            ((Graphics2D)graphics2).drawRoundRect(0 + n4 - 6, 34, n3 + 11, 53, 27, 27);
            int n6 = this.A ? 0 + n4 + n5 : 0 + n4;
            float[] fArray3 = new float[]{0.0f, 1.0f};
            Color color10 = new Color(83, 40, 170, 170);
            Color color11 = new Color(25, 18, 22, 124);
            Color[] colorArray3 = new Color[]{color10, color11};
            LinearGradientPaint linearGradientPaint3 = new LinearGradientPaint(n6, 40.0f, n6 + n5, 82.0f, fArray3, colorArray3);
            ((Graphics2D)graphics2).setPaint(linearGradientPaint3);
            ((Graphics2D)graphics2).fillRoundRect(n6, 38, n5, 46, 24, 24);
            if (this.b) {
                this.A((Graphics2D)graphics2, 0 + this.getWidth() - 48, 30);
            }
            if (this.L) {
                Color color12 = new Color(125, 67, 235, 28);
                ((Graphics2D)graphics2).setColor(color12);
                ((Graphics2D)graphics2).fillRoundRect(0 + 28, this.getHeight() - 58, this.getWidth() - 56, 34, 17, 17);
            }
            ((Graphics2D)graphics2).dispose();
        }

        @Override
        protected void paintChildren(Graphics graphics) {
            Graphics graphics2 = graphics.create();
            super.paintChildren((Graphics2D)graphics2);
            ((Graphics2D)graphics2).dispose();
        }

        private void A(Graphics2D graphics2D, int n, int n2) {
            BasicStroke basicStroke = new BasicStroke(3.0f, 1, 1);
            graphics2D.setStroke(basicStroke);
            Color color = new Color(185, 98, 255, 48);
            graphics2D.setColor(color);
            graphics2D.drawArc(n, n2, 24, 24, 0, 360);
            Color color2 = new Color(167, 98, 255);
            graphics2D.setColor(color2);
            graphics2D.drawArc(n, n2, 24, 24, (int)this.B, 95);
        }

        private static interface State {
            public AuthResponse A(long var1);
        }
    }

   private static final class RoundedPanel extends JPanel {
      private float A = 1.0F;

      private RoundedPanel() {
         this.setOpaque(false);
      }

      private void A(float var1) {
         this.A = Math.max(0.0F, Math.min(1.0F, var1));
         this.repaint();
      }

      @Override
      protected void paintChildren(Graphics var1) {
         Graphics var2 = var1.create();
         ((Graphics2D)var2).setComposite(AlphaComposite.getInstance(3, this.A));
         super.paintChildren((Graphics2D)var2);
         ((Graphics2D)var2).dispose();
      }
   }
}

