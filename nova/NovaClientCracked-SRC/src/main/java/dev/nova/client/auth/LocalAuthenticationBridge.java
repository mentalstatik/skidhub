package dev.nova.client.auth;

import com.sun.jna.platform.win32.Crypt32Util;
import com.sun.net.httpserver.HttpContext;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpServer;
import dev.nova.client.auth.KeyAuthClient;
import dev.nova.client.auth.VerifiedLicenseSession;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint;

public final class LocalAuthenticationBridge
implements PreLaunchEntrypoint {
    private static final Path B;
    private static final Path C;
    private static final Path F;
    private static final Path A;
    private static volatile HttpServer E;
    private static volatile String D;

    @Override
    public void onPreLaunch() {
        LocalAuthenticationBridge.B();
    }

    public static synchronized void B() {
        // Offline build: no local HTTP listener is started.
    }

    private static void B(HttpExchange httpExchange, String string) throws Exception {
        String string2 = LocalAuthenticationBridge.D(string, "username").trim();
        String string3 = LocalAuthenticationBridge.D(string, "passwordHash").trim();
        String string4 = LocalAuthenticationBridge.D(string, "licenseKey").trim();
        String string5 = LocalAuthenticationBridge.D(string, "hwid").trim();
        if (string2.length() < 3 || string3.isEmpty() || string4.isEmpty() || string5.isEmpty()) {
            LocalAuthenticationBridge.A(httpExchange, 400, LocalAuthenticationBridge.C("invalid_request", "Complete every registration field."));
            return;
        }
        Properties properties = LocalAuthenticationBridge.E(string2);
        if (!properties.isEmpty() && !LocalAuthenticationBridge.A(string5, properties.getProperty("hwid", ""))) {
            LocalAuthenticationBridge.A(httpExchange, 403, LocalAuthenticationBridge.C("hwid_mismatch", "This account is bound to another PC."));
            return;
        }
        RequestCredentials requestCredentials = LocalAuthenticationBridge.C(string4);
        if (!requestCredentials.D) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("invalid_key", requestCredentials.C));
            return;
        }
        if (!LocalAuthenticationBridge.A(string5, requestCredentials)) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("invalid_key", "License authorization was not current."));
            return;
        }
        String string6 = LocalAuthenticationBridge.A();
        Properties properties2 = new Properties();
        Object object = properties2.setProperty("username", string2);
        Object object2 = properties2.setProperty("passwordHash", string3);
        Object object3 = properties2.setProperty("hwid", string5);
        Object object4 = properties2.setProperty("token", string6);
        Object object5 = properties2.setProperty("licenseKey", string4);
        Object object6 = properties2.setProperty("expiresAtMs", Long.toString(requestCredentials.B));
        LocalAuthenticationBridge.A(properties2);
        LocalAuthenticationBridge.A(httpExchange, 200, LocalAuthenticationBridge.A(string6, string2, "Account created. KeyAuth license verified.", LocalAuthenticationBridge.A(requestCredentials.B)));
    }

    private static void C(HttpExchange httpExchange, String string) throws Exception {
        String string2 = LocalAuthenticationBridge.D(string, "username").trim();
        String string3 = LocalAuthenticationBridge.D(string, "passwordHash").trim();
        String string4 = LocalAuthenticationBridge.D(string, "hwid").trim();
        Properties properties = LocalAuthenticationBridge.E(string2);
        if (properties.isEmpty() || !string2.equalsIgnoreCase(properties.getProperty("username", "")) || !string3.equals(properties.getProperty("passwordHash", ""))) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("invalid_login", "Invalid username or password."));
            return;
        }
        if (string4.isEmpty() || !LocalAuthenticationBridge.A(string4, properties.getProperty("hwid", ""))) {
            LocalAuthenticationBridge.A(httpExchange, 403, LocalAuthenticationBridge.C("hwid_mismatch", "This account is bound to another PC."));
            return;
        }
        String string5 = properties.getProperty("licenseKey", "").trim();
        if (string5.isEmpty()) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("license_refresh_required", "License expiry needs refreshing. Register again with your key once."));
            return;
        }
        RequestCredentials requestCredentials = LocalAuthenticationBridge.C(string5);
        if (!LocalAuthenticationBridge.A(string4, requestCredentials)) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("license_rejected", requestCredentials.C));
            return;
        }
        String string6 = LocalAuthenticationBridge.A();
        Object object = properties.setProperty("token", string6);
        Object object2 = properties.setProperty("hwid", string4);
        Object object3 = properties.setProperty("expiresAtMs", Long.toString(requestCredentials.B));
        LocalAuthenticationBridge.A(properties);
        LocalAuthenticationBridge.A(httpExchange, 200, LocalAuthenticationBridge.A(string6, properties.getProperty("username", string2), "Authenticated.", LocalAuthenticationBridge.A(requestCredentials.B)));
    }

    private static void A(HttpExchange httpExchange, String string) throws Exception {
        String string2 = LocalAuthenticationBridge.D(string, "token").trim();
        String string3 = LocalAuthenticationBridge.D(string, "hwid").trim();
        Properties properties = LocalAuthenticationBridge.H(string2);
        if (properties.isEmpty() || string2.isEmpty() || !string2.equals(properties.getProperty("token", ""))) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("invalid_login", "Saved session expired. Sign in again."));
            return;
        }
        if (string3.isEmpty() || !LocalAuthenticationBridge.A(string3, properties.getProperty("hwid", ""))) {
            LocalAuthenticationBridge.A(httpExchange, 403, LocalAuthenticationBridge.C("hwid_mismatch", "This account is bound to another PC."));
            return;
        }
        String string4 = properties.getProperty("licenseKey", "").trim();
        if (string4.isEmpty()) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("license_refresh_required", "License expiry needs refreshing. Register again with your key once."));
            return;
        }
        RequestCredentials requestCredentials = LocalAuthenticationBridge.C(string4);
        if (!LocalAuthenticationBridge.A(string3, requestCredentials)) {
            LocalAuthenticationBridge.A(httpExchange, 401, LocalAuthenticationBridge.C("license_rejected", requestCredentials.C));
            return;
        }
        Object object = properties.setProperty("expiresAtMs", Long.toString(requestCredentials.B));
        LocalAuthenticationBridge.A(properties);
        LocalAuthenticationBridge.A(httpExchange, 200, LocalAuthenticationBridge.A(string2, properties.getProperty("username", ""), "Session revalidated.", LocalAuthenticationBridge.A(requestCredentials.B)));
    }

    private static boolean A(String string, RequestCredentials requestCredentials) {
        if (string == null || string.isBlank() || requestCredentials == null || !requestCredentials.D) {
            VerifiedLicenseSession.clearLicense();
            return false;
        }
        if (!requestCredentials.A && (requestCredentials.B <= 0L || LocalAuthenticationBridge.B(requestCredentials.B))) {
            VerifiedLicenseSession.clearLicense();
            return false;
        }
        try {
            VerifiedLicenseSession.recordVerifiedLicense(string, requestCredentials.B, requestCredentials.A);
            boolean bl = VerifiedLicenseSession.matchesHardwareId(string);
            return bl;
        }
        catch (Throwable throwable) {
            VerifiedLicenseSession.clearLicense();
            return false;
        }
    }

    private static RequestCredentials C(String string) {
        KeyAuthClient.AppSettings appSettings = KeyAuthClient.E(string);
        long l = appSettings.component3();
        return new RequestCredentials(appSettings.component1(), appSettings.component2(), l, l <= 0L);
    }

    private static Properties E(String string) {
        Properties properties = LocalAuthenticationBridge.A(LocalAuthenticationBridge.D(string));
        if (!properties.isEmpty() && string.equalsIgnoreCase(properties.getProperty("username", ""))) {
            return properties;
        }
        Properties properties2 = LocalAuthenticationBridge.A(F);
        if (string.equalsIgnoreCase(properties2.getProperty("username", ""))) {
            return properties2;
        }
        Properties properties3 = new Properties();
        return properties3;
    }

    /*
     * Exception decompiling
     */
    private static Properties H(String token) {
        if (token == null || token.isEmpty()) return new Properties();
        Properties lastAccount = A(F);
        if (token.equals(lastAccount.getProperty("token", ""))) return lastAccount;
        if (!Files.isDirectory(A)) return new Properties();
        try (java.util.stream.Stream<Path> paths = Files.list(A)) {
            return paths.filter(LocalAuthenticationBridge::B)
                .map(LocalAuthenticationBridge::A)
                .filter(account -> A(token, account))
                .findFirst().orElseGet(Properties::new);
        } catch (Exception exception) {
            return new Properties();
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Properties A(Path path) {
        Properties properties = new Properties();
        if (!Files.isRegularFile(path, new LinkOption[0])) {
            return properties;
        }
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            properties.load(inputStream);
            if (!LocalAuthenticationBridge.C(properties)) return properties;
            LocalAuthenticationBridge.A(path, properties);
            return properties;
        }
        catch (Exception exception) {
            properties.clear();
        }
        return properties;
    }

    private static void A(Properties properties) throws Exception {
        String string = properties.getProperty("username", "").trim();
        if (string.isEmpty()) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Account username is missing.");
            throw illegalArgumentException;
        }
        Path path = Files.createDirectories(A, new FileAttribute[0]);
        LocalAuthenticationBridge.A(LocalAuthenticationBridge.D(string), properties);
        if (string.equalsIgnoreCase(LocalAuthenticationBridge.A(F).getProperty("username", ""))) {
            boolean bl = Files.deleteIfExists(F);
        }
    }

    private static void A(Path path, Properties properties) throws Exception {
        Properties properties2 = new Properties();
        properties2.putAll((Map<?, ?>)properties);
        String[] stringArray = new String[]{"passwordHash", "hwid", "token", "licenseKey"};
        for (int i = 0; i < stringArray.length; ++i) {
            boolean bl;
            String string = stringArray[i];
            String string2 = string;
            String string3 = string2;
            String string4 = properties2.getProperty(string3, "");
            boolean bl2 = string4.isEmpty();
            if (bl2 || (bl = string4.startsWith("dp1:"))) continue;
            String string5 = string2;
            String string6 = LocalAuthenticationBridge.G(string4);
            Object object = properties2.setProperty(string5, string6);
        }
        Path path2 = Files.createDirectories(path.getParent(), new FileAttribute[0]);
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            properties2.store(outputStream, "Core Rigs local account (DPAPI protected)");
        }
    }

    private static boolean C(Properties properties) {
        boolean bl = false;
        String[] stringArray = new String[]{"passwordHash", "hwid", "token", "licenseKey"};
        int n = 0;
        while (true) {
            block4: {
                String string;
                block3: {
                    block2: {
                        if (n >= stringArray.length) break block2;
                        String string2 = stringArray[n];
                        String string3 = string2;
                        String string4 = string3;
                        string = properties.getProperty(string4, "");
                        boolean bl2 = string.startsWith("dp1:");
                        if (!bl2) break block3;
                        String string5 = string3;
                        String string6 = LocalAuthenticationBridge.F(string);
                        Object object = properties.setProperty(string5, string6);
                        break block4;
                    }
                    return bl;
                }
                boolean bl3 = string.isEmpty();
                if (!bl3) {
                    bl = true;
                }
            }
            ++n;
        }
    }

    private static String G(String string) {
        byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
        try {
            String string2 = "dp1:" + Base64.getEncoder().encodeToString(Crypt32Util.cryptProtectData(byArray));
            return string2;
        }
        finally {
            Arrays.fill(byArray, (byte)0);
        }
    }

    private static String F(String string) {
        byte[] encrypted = Base64.getDecoder().decode(string.substring(4));
        byte[] decrypted = null;
        try {
            decrypted = Crypt32Util.cryptUnprotectData(encrypted);
            return new String(decrypted, StandardCharsets.UTF_8);
        } finally {
            if (decrypted != null) Arrays.fill(decrypted, (byte) 0);
            Arrays.fill(encrypted, (byte) 0);
        }
    }

    private static Path D(String string) {
        return A.resolve(LocalAuthenticationBridge.B(string) + ".properties");
    }

    private static String B(String string) {
        String string2;
        if (string == null) {
            string2 = "";
        } else {
            Locale locale = Locale.ROOT;
            string2 = string.trim().toLowerCase(locale);
        }
        try {
            byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string2.getBytes(StandardCharsets.UTF_8));
            StringBuilder stringBuilder = new StringBuilder(64);
            for (int i = 0; i < byArray.length; ++i) {
                byte by;
                byte by2 = by = byArray[i];
                Object[] objectArray = new Object[1];
                byte by3 = by2;
                int n = by3 & 0xFF;
                Integer n2 = n;
                objectArray[0] = n2;
                String string3 = String.format("%02x", objectArray);
                StringBuilder stringBuilder2 = stringBuilder.append(string3);
            }
            String string4 = stringBuilder.toString();
            return string4;
        }
        catch (Exception exception) {
            return Integer.toHexString(string2.hashCode());
        }
    }

    private static boolean A(String string, String string2) {
        boolean bl = string != null && string2 != null && !string.isBlank() && !string2.isBlank() && string.equals(string2);
        return bl;
    }

    private static String A() {
        try {
            String string = System.nanoTime() + ":" + System.currentTimeMillis() + ":" + ThreadLocalRandom.current().nextLong();
            byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string.getBytes(StandardCharsets.UTF_8));
            StringBuilder stringBuilder = new StringBuilder(64);
            for (int i = 0; i < byArray.length; ++i) {
                byte by;
                byte by2 = by = byArray[i];
                Object[] objectArray = new Object[1];
                byte by3 = by2;
                int n = by3 & 0xFF;
                Integer n2 = n;
                objectArray[0] = n2;
                String string2 = String.format("%02x", objectArray);
                StringBuilder stringBuilder2 = stringBuilder.append(string2);
            }
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (Exception exception) {
            return Long.toHexString(System.nanoTime()) + Long.toHexString(System.currentTimeMillis());
        }
    }

    private static String D(String string, String string2) {
        Matcher matcher;
        if (string == null) {
            string = "";
        }
        if (!(matcher = Pattern.compile("\\\"" + Pattern.quote(string2) + "\\\"\\s*:\\s*\\\"((?:\\\\.|[^\\\"])*)\\\"").matcher(string)).find()) {
            return "";
        }
        return matcher.group(1).replace("\\\"", "\"").replace("\\\\", "\\").replace("\\n", " ").replace("\\r", " ");
    }

    private static String A(InputStream inputStream) throws Exception {
        int n;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byArray = new byte[4096];
        while ((n = inputStream.read(byArray)) >= 0) {
            byteArrayOutputStream.write(byArray, 0, n);
            int n2 = byteArrayOutputStream.size();
            if (n2 <= 65536) continue;
            IllegalStateException illegalStateException = new IllegalStateException("Request is too large.");
            throw illegalStateException;
        }
        Charset charset = StandardCharsets.UTF_8;
        String string = new String(byteArrayOutputStream.toByteArray(), charset);
        return string;
    }

    private static String A(String string, String string2, String string3) {
        return LocalAuthenticationBridge.A(string, string2, string3, "");
    }

    private static String A(String string, String string2, String string3, String string4) {
        return "{\"ok\":true,\"token\":\"" + LocalAuthenticationBridge.A(string) + "\",\"username\":\"" + LocalAuthenticationBridge.A(string2) + "\",\"licenseKey\":\"\",\"remainingLabel\":\"" + LocalAuthenticationBridge.A(string4) + "\",\"message\":\"" + LocalAuthenticationBridge.A(string3) + "\"}";
    }

    private static long B(Properties properties) {
        try {
            long l = Long.parseLong(properties.getProperty("expiresAtMs", "0"));
            return l;
        }
        catch (NumberFormatException numberFormatException) {
            return 0L;
        }
    }

    private static boolean B(long l) {
        boolean bl = l > 0L && System.currentTimeMillis() >= l;
        return bl;
    }

    private static String A(long l) {
        if (l <= 0L) {
            return "Lifetime";
        }
        long l2 = Math.max(0L, (l - System.currentTimeMillis() + 999L) / 1000L);
        long l3 = l2 / 86400L;
        long l4 = l2 % 86400L / 3600L;
        long l5 = l2 % 3600L / 60L;
        if (l3 > 0L) {
            return l3 + "d " + l4 + "h";
        }
        if (l4 > 0L) {
            return l4 + "h " + l5 + "m";
        }
        return Math.max(1L, l5) + "m";
    }

    private static String C(String string, String string2) {
        return "{\"ok\":false,\"code\":\"" + LocalAuthenticationBridge.A(string) + "\",\"message\":\"" + LocalAuthenticationBridge.A(string2) + "\"}";
    }

    private static String A(String string) {
        String string2 = string == null ? "" : string.replace("\\", "\\\\").replace("\"", "\\\"").replace("\r", " ").replace("\n", " ");
        return string2;
    }

    private static String B(String string, String string2) {
        if (string == null || string.trim().isEmpty()) {
            return string2;
        }
        String string3 = string.replace((char)13, (char)32).replace((char)10, (char)32).trim();
        String object = string3.length() > 120 ? string3.substring(0, 117) + "..." : string3;
        return object;
    }

    private static void A(HttpExchange httpExchange, int n, String string) throws Exception {
        byte[] byArray = string.getBytes(StandardCharsets.UTF_8);
        httpExchange.getResponseHeaders().set("Content-Type", "application/json; charset=utf-8");
        httpExchange.sendResponseHeaders(n, byArray.length);
        try (OutputStream outputStream = httpExchange.getResponseBody();){
            outputStream.write(byArray);
        }
    }

    private static /* synthetic */ boolean A(String string, Properties properties) {
        return string.equals(properties.getProperty("token", ""));
    }

    private static /* synthetic */ boolean B(Path path) {
        return Files.isRegularFile(path, new LinkOption[0]);
    }

    static {
        String string = System.getProperty("user.home", ".");
        String[] stringArray = new String[]{".core-client-auth"};
        B = Paths.get(string, stringArray);
        C = B.resolve("auth-base-url.txt");
        F = B.resolve("local-account.properties");
        A = B.resolve("accounts");
        D = "";
    }

    private static final class RequestHandler
    implements HttpHandler {
        private RequestHandler() {
        }

        /*
         * Enabled aggressive block sorting
         * Enabled unnecessary exception pruning
         * Enabled aggressive exception aggregation
         */
        @Override
        public void handle(HttpExchange httpExchange) {
            try {
                String string = httpExchange.getRequestURI().getPath();
                if ("/health".equals(string)) {
                    LocalAuthenticationBridge.A(httpExchange, 200, LocalAuthenticationBridge.A("", "", "Auth server reachable."));
                    return;
                }
                if (!"POST".equalsIgnoreCase(httpExchange.getRequestMethod())) {
                    LocalAuthenticationBridge.A(httpExchange, 405, LocalAuthenticationBridge.C("invalid_request", "Method not allowed."));
                    return;
                }
                String string2 = LocalAuthenticationBridge.A(httpExchange.getRequestBody());
                if ("/api/auth/register".equals(string)) {
                    LocalAuthenticationBridge.B(httpExchange, string2);
                    return;
                }
                if ("/api/auth/login".equals(string)) {
                    LocalAuthenticationBridge.C(httpExchange, string2);
                    return;
                }
                if ("/api/auth/session".equals(string)) {
                    LocalAuthenticationBridge.A(httpExchange, string2);
                    return;
                }
                if ("/api/license/activate".equals(string)) {
                    LocalAuthenticationBridge.A(httpExchange, 403, LocalAuthenticationBridge.C("unsupported", "License activation requires authenticated registration."));
                    return;
                }
                LocalAuthenticationBridge.A(httpExchange, 404, LocalAuthenticationBridge.C("not_found", "Auth endpoint not found."));
                return;
            }
            catch (Throwable throwable) {
                try {
                    LocalAuthenticationBridge.A(httpExchange, 500, LocalAuthenticationBridge.C("server_error", "Local authentication failed."));
                    return;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
        }
    }

    private static final class RequestCredentials {
        private final boolean D;
        private final String C;
        private final long B;
        private final boolean A;

        private RequestCredentials(boolean bl, String string, long l, boolean bl2) {
            this.D = bl;
            this.C = string;
            this.B = l;
            this.A = bl2;
        }
    }
}

