package dev.nova.client.auth;

import dev.nova.client.auth.LicenseExpiryParser;
import dev.nova.client.network.NetworkGuard;
import java.io.InputStream;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(value=EnvType.CLIENT)
public final class KeyAuthClient {
    private static final String B = "https://keyauth.win/api/1.3/";
    private static final String H = "Oblivion";
    private static final String I = "9XjEPpQlvK";
    private static final String C = "1.0";
    private static final Pattern A = Pattern.compile("\"success\"\\s*:\\s*(true|false)", 2);
    private static final Pattern D = Pattern.compile("\"message\"\\s*:\\s*\"([^\"]*)\"", 2);
    private static final Pattern E = Pattern.compile("\"sessionid\"\\s*:\\s*\"([^\"]+)\"", 2);
    private static final Pattern G = Pattern.compile("\"expiry\"\\s*:\\s*\"?(\\d{10,13})\"?", 2);
    private static final HttpClient F = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();

    private KeyAuthClient() {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AppSettings E(String string) {
        String string2 = string == null ? "" : string.trim();
        if (string2.isEmpty()) {
            return new AppSettings(false, "Key is empty.", 0L);
        }
        LicenseResponse licenseResponse = KeyAuthClient.A();
        if (!licenseResponse.component1() || licenseResponse.component3().isBlank()) {
            String string3 = licenseResponse.component2().isBlank() ? "Initialization failed." : licenseResponse.component2();
            return new AppSettings(false, string3, 0L);
        }
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string4 = linkedHashMap.put("type", "license");
        String string5 = linkedHashMap.put("key", string2);
        String string6 = linkedHashMap.put("sessionid", licenseResponse.component3());
        String string7 = linkedHashMap.put("name", H);
        String string8 = linkedHashMap.put("ownerid", I);
        String string9 = linkedHashMap.put("hwid", KeyAuthClient.B());
        String string10 = linkedHashMap.put("code", "");
        try {
            String string11 = KeyAuthClient.A(linkedHashMap);
            if (!KeyAuthClient.C(string11)) return new AppSettings(false, KeyAuthClient.A(string11, "Invalid key."), 0L);
            return new AppSettings(true, "Key verified.", KeyAuthClient.D(string11));
        }
        catch (Exception exception) {
            return new AppSettings(false, "Auth failed: " + exception.getMessage(), 0L);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static LicenseResponse A() {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        String string = linkedHashMap.put("type", "init");
        String string2 = linkedHashMap.put("ver", C);
        String string3 = linkedHashMap.put("name", H);
        String string4 = linkedHashMap.put("ownerid", I);
        String string5 = linkedHashMap.put("hash", "undefined");
        String string6 = linkedHashMap.put("token", "undefined");
        String string7 = linkedHashMap.put("thash", "undefined");
        try {
            String string8 = KeyAuthClient.A(linkedHashMap);
            if (!KeyAuthClient.C(string8)) {
                return new LicenseResponse(false, KeyAuthClient.A(string8, "Initialization failed."), "");
            }
            String string9 = KeyAuthClient.B(string8);
            if (!string9.isBlank()) return new LicenseResponse(true, "Initialized", string9);
            return new LicenseResponse(false, "Missing KeyAuth session.", "");
        }
        catch (Exception exception) {
            return new LicenseResponse(false, "Initialization error: " + exception.getMessage(), "");
        }
    }

    private static String A(Map<String, String> map) throws Exception {
        boolean bl;
        StringBuilder stringBuilder = new StringBuilder();
        Iterator<Map.Entry<String, String>> iterator = map.entrySet().iterator();
        while (bl = iterator.hasNext()) {
            Map.Entry<String, String> entry = iterator.next();
            boolean bl2 = stringBuilder.isEmpty();
            if (!bl2) {
                StringBuilder stringBuilder2 = stringBuilder.append((char)38);
            }
            String string = entry.getKey();
            StringBuilder stringBuilder3 = stringBuilder.append(string);
            StringBuilder stringBuilder4 = stringBuilder3.append((char)61);
            String string2 = entry.getValue();
            Charset charset = StandardCharsets.UTF_8;
            String string3 = URLEncoder.encode(string2, charset);
            StringBuilder stringBuilder5 = stringBuilder4.append(string3);
        }
        HttpResponse<String> httpResponse = NetworkGuard.send(F, HttpRequest.newBuilder().uri(URI.create("https://keyauth.win/api/1.3/?" + String.valueOf(stringBuilder))).timeout(Duration.ofSeconds(12L)).header("Accept", "application/json").GET().build(), HttpResponse.BodyHandlers.ofString(StandardCharsets.UTF_8));
        if (httpResponse.statusCode() < 200 || httpResponse.statusCode() >= 300) {
            IllegalStateException illegalStateException = new IllegalStateException("HTTP " + httpResponse.statusCode());
            throw illegalStateException;
        }
        String string = httpResponse.body() == null ? "" : httpResponse.body();
        return string;
    }

    private static boolean C(String string) {
        Matcher matcher;
        if (string == null) {
            string = "";
        }
        if (!(matcher = A.matcher(string)).find()) {
            return false;
        }
        return "true".equalsIgnoreCase(matcher.group(1));
    }

    private static String A(String string, String string2) {
        Matcher matcher;
        if (string == null) {
            string = "";
        }
        if (!(matcher = D.matcher(string)).find()) {
            return string2;
        }
        return matcher.group(1).replace("\\n", " ").replace("\\\"", "\"");
    }

    private static String B(String string) {
        Matcher matcher;
        if (string == null) {
            string = "";
        }
        if (!(matcher = E.matcher(string)).find()) {
            return "";
        }
        return matcher.group(1).trim();
    }

    private static long D(String string) {
        return LicenseExpiryParser.A(string);
    }

    private static String B() {
        Object object = KeyAuthClient.C();
        if (((String)object).isBlank()) {
            object = System.getProperty("os.name", "") + "|" + System.getProperty("os.arch", "") + "|" + System.getenv().getOrDefault("PROCESSOR_IDENTIFIER", "") + "|" + System.getenv().getOrDefault("PROCESSOR_ARCHITECTURE", "") + "|" + System.getenv().getOrDefault("NUMBER_OF_PROCESSORS", "") + "|" + System.getenv().getOrDefault("COMPUTERNAME", "");
        }
        return KeyAuthClient.A((String)object);
    }

    private static String C() {
        ArrayList<String> arrayList = new ArrayList<String>();
        String[] stringArray = new String[]{"wmic", "cpu", "get", "ProcessorId,Name,Manufacturer,NumberOfCores,NumberOfLogicalProcessors", "/value"};
        KeyAuthClient.A(arrayList, KeyAuthClient.A(stringArray));
        String[] stringArray2 = new String[]{"powershell", "-NoProfile", "-Command", "(Get-CimInstance Win32_Processor | Select-Object ProcessorId,Name,Manufacturer,NumberOfCores,NumberOfLogicalProcessors | Format-List | Out-String).Trim()"};
        KeyAuthClient.A(arrayList, KeyAuthClient.A(stringArray2));
        KeyAuthClient.A(arrayList, System.getenv().getOrDefault("PROCESSOR_IDENTIFIER", ""));
        KeyAuthClient.A(arrayList, System.getenv().getOrDefault("PROCESSOR_ARCHITECTURE", ""));
        KeyAuthClient.A(arrayList, System.getenv().getOrDefault("NUMBER_OF_PROCESSORS", ""));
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
    private static String A(String ... stringArray) {
        try {
            ProcessBuilder processBuilder = new ProcessBuilder(stringArray);
            Process process = NetworkGuard.start(processBuilder.redirectErrorStream(true));
            Throwable throwable = null;
            try {
                String string;
                InputStream inputStream = process.getInputStream();
                try {
                    Charset charset = StandardCharsets.UTF_8;
                    String string2 = new String(inputStream.readAllBytes(), charset);
                    string = string2.trim();
                    int n = process.waitFor();
                    if (inputStream == null) return string;
                }
                catch (Throwable throwable2) {
                    throwable = throwable2;
                    if (inputStream != null) {
                        inputStream.close();
                        throwable = throwable2;
                    }
                    throwable = throwable2;
                    throw throwable2;
                }
                inputStream.close();
                return string;
            }
            catch (Throwable throwable3) {
                if (throwable == null) {
                    throwable = throwable3;
                    throw dev.nova.client.util.ReconstructedExceptions.rethrow(throwable);
                }
                if (throwable == throwable3) throw dev.nova.client.util.ReconstructedExceptions.rethrow(throwable);
                throwable.addSuppressed(throwable3);
                throw dev.nova.client.util.ReconstructedExceptions.rethrow(throwable);
            }
        }
        catch (Exception exception) {
            return "";
        }
    }

    private static String A(String string) {
        try {
            byte[] byArray = MessageDigest.getInstance("SHA-256").digest(string.getBytes(StandardCharsets.UTF_8));
            StringBuilder stringBuilder = new StringBuilder(byArray.length * 2);
            int n = 0;
            while (n < byArray.length) {
                byte by;
                byte by2 = by = byArray[n];
                Object[] objectArray = new Object[1];
                byte by3 = by2;
                Byte by4 = by3;
                objectArray[0] = by4;
                String string2 = String.format("%02x", objectArray);
                StringBuilder stringBuilder2 = stringBuilder.append(string2);
                ++n;
            }
            String string3 = stringBuilder.toString();
            return string3;
        }
        catch (Exception exception) {
            return string;
        }
    }

    @Environment(value=EnvType.CLIENT)
    private static final class LicenseResponse {
      private final boolean component1;
      private final String component2;
      private final String component3;

      private LicenseResponse(boolean component1, String component2, String component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public boolean component1() { return this.component1; }

      public String component2() { return this.component2; }

      public String component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != LicenseResponse.class) return false;
         LicenseResponse other = (LicenseResponse) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2)
            && java.util.Objects.equals(this.component3, other.component3);
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Boolean.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + java.util.Objects.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("LicenseResponse[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

    }

    @Environment(value=EnvType.CLIENT)
    public static final class AppSettings {
      private final boolean component1;
      private final String component2;
      private final long component3;

      public AppSettings(boolean component1, String component2, long component3) {
         this.component1 = component1;
         this.component2 = component2;
         this.component3 = component3;
      }

      public boolean component1() { return this.component1; }

      public String component2() { return this.component2; }

      public long component3() { return this.component3; }

      @Override public final boolean equals(Object candidate) {
         if (this == candidate) return true;
         if (candidate == null || candidate.getClass() != AppSettings.class) return false;
         AppSettings other = (AppSettings) candidate;
         return this.component1 == other.component1
            && java.util.Objects.equals(this.component2, other.component2)
            && this.component3 == other.component3;
      }

      @Override public final int hashCode() {
         int hash = 0;
         hash = 31 * hash + Boolean.hashCode(this.component1);
         hash = 31 * hash + java.util.Objects.hashCode(this.component2);
         hash = 31 * hash + Long.hashCode(this.component3);
         return hash;
      }

      @Override public final String toString() {
         StringBuilder text = new StringBuilder("AppSettings[");
         text.append("component1=").append((Object) this.component1);
         text.append(", component2=").append((Object) this.component2);
         text.append(", component3=").append((Object) this.component3);
         return text.append(']').toString();
      }

    }
}

