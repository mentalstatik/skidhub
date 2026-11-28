package dev.nova.client.module.worth;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import dev.nova.client.config.NovaSettings;
import dev.nova.client.network.NetworkGuard;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.item.Item;
import net.minecraft.registry.DefaultedRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;

@Environment(value=EnvType.CLIENT)
public final class ItemWorthService {
    private static final Logger D = Logger.getLogger("NovaClient/WorthAPI");
    private static final String C = "https://api.donut.auction";
    private static final long A = 5L;
    private static final ScheduledExecutorService G = Executors.newSingleThreadScheduledExecutor(runnable -> {
        Thread thread = new Thread(runnable, "NovaClient-worth-refresh");
        thread.setDaemon(true);
        return thread;
    });
    private static final HttpClient F = HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8L)).build();
    private static final ExecutorService E = Executors.newFixedThreadPool(8, runnable -> {
        Thread thread = new Thread(runnable, "NovaClient-worth-item-fetch");
        thread.setDaemon(true);
        return thread;
    });
    private static volatile boolean B;

    private ItemWorthService() {
    }

    public static void B() {
        if (B) {
            return;
        }
        B = true;
        D.info("Worth refresh scheduler started; source=https://donut.auction full=5m fast=1s");
        G.execute(ItemWorthService::C);
        TimeUnit timeUnit = TimeUnit.MINUTES;
        ScheduledFuture<?> scheduledFuture = G.scheduleAtFixedRate(ItemWorthService::C, 5L, 5L, timeUnit);
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        ScheduledFuture<?> scheduledFuture2 = G.scheduleAtFixedRate(ItemWorthService::A, 1L, 1L, timeUnit2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void A() {
        try {
            Set<String> set = NovaSettings.\u00fb();
            if (set.isEmpty()) {
                return;
            }
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<String, String>();
            CountDownLatch countDownLatch = new CountDownLatch(set.size());
            Iterator<String> iterator = set.iterator();
            while (true) {
                boolean bl;
                if (!(bl = iterator.hasNext())) {
                    boolean bl2 = countDownLatch.await(5L, TimeUnit.SECONDS);
                    if (concurrentHashMap.isEmpty()) return;
                    NovaSettings.A(concurrentHashMap);
                    return;
                }
                String string = iterator.next();
                ExecutorService executorService = E;
                Runnable runnable = () -> {
                    try {
                        ItemWorthService.A(string, concurrentHashMap);
                        return;
                    }
                    finally {
                        countDownLatch.countDown();
                    }
                };
                Future<?> future = executorService.submit(runnable);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static void C() {
        try {
            boolean bl;
            HashSet<String> hashSet = new HashSet<String>();
            Iterator iterator = Registries.ITEM.iterator();
            while (bl = iterator.hasNext()) {
                String string2;
                boolean bl2;
                DefaultedRegistry defaultedRegistry = Registries.ITEM;
                Object e = iterator.next();
                Identifier identifier = defaultedRegistry.getId((Object)((Item)e));
                if (identifier == null || !(bl2 = "minecraft".equals(string2 = identifier.getNamespace()))) continue;
                String string3 = identifier.getPath();
                boolean bl3 = hashSet.add(string3);
            }
            ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<String, String>();
            CountDownLatch countDownLatch = new CountDownLatch(hashSet.size());
            hashSet.forEach(string -> ItemWorthService.A((Map)concurrentHashMap, countDownLatch, string));
            boolean bl4 = countDownLatch.await(4L, TimeUnit.MINUTES);
            if (!concurrentHashMap.isEmpty()) {
                NovaSettings.A(concurrentHashMap);
                D.info("Worth refresh complete: " + concurrentHashMap.size() + " item values from donut.auction");
            } else {
                D.warning("Worth refresh returned no item values; retaining previous values");
            }
        }
        catch (Exception exception) {
            D.log(Level.WARNING, "Worth API refresh failed; retaining previous values", exception);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void A(String string, Map<String, String> map) {
        try {
            boolean bl;
            JsonObject jsonObject;
            JsonElement jsonElement;
            String string2;
            boolean bl2;
            JsonElement jsonElement2;
            JsonObject jsonObject2;
            JsonObject jsonObject3;
            HttpResponse<String> httpResponse = NetworkGuard.send(F, HttpRequest.newBuilder(URI.create("https://api.donut.auction/v2/items/search?q=" + string)).timeout(Duration.ofSeconds(8L)).header("Accept", "application/json").GET().build(), HttpResponse.BodyHandlers.ofString());
            if (httpResponse.statusCode() != 200) {
                return;
            }
            JsonObject jsonObject4 = JsonParser.parseString(httpResponse.body()).getAsJsonObject();
            if (!jsonObject4.has("items")) return;
            if (!jsonObject4.get("items").isJsonArray()) return;
            JsonArray jsonArray = jsonObject4.getAsJsonArray("items");
            if (jsonArray == null) {
                return;
            }
            Iterator<JsonElement> iterator = jsonArray.iterator();
            do {
                boolean bl3;
                if (bl3 = iterator.hasNext()) continue;
                return;
            } while ((jsonObject3 = (jsonObject2 = (jsonElement2 = iterator.next()).getAsJsonObject()).getAsJsonObject("item")) == null || !(bl2 = string.equalsIgnoreCase(string2 = (jsonElement = jsonObject3.get("itemName")).getAsString())) || (jsonObject = jsonObject2.getAsJsonObject("price")) == null || !(bl = jsonObject.has("value")));
            BigDecimal bigDecimal = jsonObject.get("value").getAsBigDecimal();
            if (bigDecimal.signum() <= 0) return;
            String string3 = map.put("minecraft:" + string, ItemWorthService.A(bigDecimal));
            return;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private static String A(BigDecimal bigDecimal) {
        int n;
        int n2;
        String[] stringArray = new String[]{"", "K", "M", "B", "T", "Q"};
        BigDecimal bigDecimal2 = bigDecimal.max(BigDecimal.ZERO);
        BigDecimal bigDecimal3 = BigDecimal.valueOf(1000L);
        int n3 = 0;
        while ((n2 = bigDecimal2.compareTo(bigDecimal3)) >= 0 && n3 < (n = stringArray.length - 1)) {
            BigDecimal bigDecimal4;
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            bigDecimal2 = bigDecimal4 = bigDecimal2.divide(bigDecimal3, 6, roundingMode);
            ++n3;
        }
        String string = stringArray[n3];
        return bigDecimal2.setScale(1, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString() + string;
    }

    private static void A(Map map, CountDownLatch countDownLatch, String string) {
        Future<?> future = E.submit(() -> {
            try {
                ItemWorthService.A(string, map);
                return;
            }
            finally {
                countDownLatch.countDown();
            }
        });
    }
}

