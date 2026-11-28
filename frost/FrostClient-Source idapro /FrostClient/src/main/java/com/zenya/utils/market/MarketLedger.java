package com.zenya.utils.market;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Shared, bounded market history. Prices are total-listing prices on disk and unit prices in memory. */
public final class MarketLedger {
    public static final MarketLedger INSTANCE = new MarketLedger();
    private static final int WINDOW = 256;
    private static final Gson JSON = new Gson();
    private final Map<String, ArrayDeque<Sample>> samples = new HashMap<>();
    private final Map<String, Long> seen = new HashMap<>();
    private Map<String,Integer> lastPage = Map.of();
    private String lastQuery = null;

    /** Page departures are observations, not confirmed purchases. Multiplicity preserves identical listings. */
    public synchronized void recordAuctionPage(String query, List<RecentAuctionScanner.Listing> listings) {
        Map<String,Integer> page=new HashMap<>();
        for(var listing:listings)page.merge(listing.fingerprint(),1,Integer::sum);
        boolean baseline=!query.equals(lastQuery);
        Map<String,Integer> appeared=new HashMap<>(),departed=new HashMap<>();
        page.forEach((key,count)->{int delta=count-(baseline?0:lastPage.getOrDefault(key,0));if(delta>0)appeared.put(key,delta);});
        if(!baseline)lastPage.forEach((key,count)->{int delta=count-page.getOrDefault(key,0);if(delta>0)departed.put(key,delta);});
        lastPage=Map.copyOf(page);lastQuery=query;
        if(!baseline&&appeared.isEmpty()&&departed.isEmpty())return;
        JsonObject row=new JsonObject();
        row.addProperty("time",Instant.now().toString());row.addProperty("query",query);
        row.addProperty("event",baseline?"page-baseline":"page-change");
        row.addProperty("departureMeaning","left visible page; sale, cancellation, expiry or page displacement unknown");
        row.add("appeared",JSON.toJsonTree(appeared));row.add("departed",JSON.toJsonTree(departed));
        String line=JSON.toJson(row)+System.lineSeparator();
        writer.execute(()->{try{
            Path dir=FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("market");
            Files.createDirectories(dir);
            Files.writeString(dir.resolve("auction-events-"+LocalDate.now()+".jsonl"),line,StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        }catch(IOException e){com.zenya.ZenyaClient.LOGGER.warn("Could not write auction event log",e);}});
    }
    private final ExecutorService writer = Executors.newSingleThreadExecutor(r -> {
        Thread t = new Thread(r, "frost-market-log"); t.setDaemon(true); return t;
    });

    public record Sample(long time, BigDecimal unitPrice, int count, String source) {}
    public record Stats(int samples, BigDecimal median, BigDecimal mad, BigDecimal ema,
                        double trend, double confidence) {
        public boolean usable(int minimum) { return samples >= minimum && median.signum() > 0; }
        public BigDecimal conservativeSale() {
            BigDecimal noise = mad.multiply(BigDecimal.valueOf(1.25));
            return median.subtract(noise).max(median.multiply(BigDecimal.valueOf(0.72)));
        }
    }

    private MarketLedger() { loadRecent(); }

    public synchronized boolean record(String key, int count, BigDecimal total, String source, String fingerprint) {
        if (key == null || key.isBlank() || count <= 0 || total == null || total.signum() <= 0) return false;
        long now = System.currentTimeMillis();
        String dedupe = source + '|' + fingerprint;
        Long previous = seen.put(dedupe, now);
        if (previous != null && now - previous < 120_000L) return false;
        if (seen.size() > 8_000) seen.entrySet().removeIf(e -> now - e.getValue() > 600_000L);
        BigDecimal unit = total.divide(BigDecimal.valueOf(count), 4, RoundingMode.HALF_UP);
        ArrayDeque<Sample> queue = samples.computeIfAbsent(key, ignored -> new ArrayDeque<>());
        queue.addLast(new Sample(now, unit, count, source));
        while (queue.size() > WINDOW) queue.removeFirst();
        persist(key, count, total, unit, source, fingerprint, now);
        return true;
    }

    public synchronized Stats stats(String key) {
        ArrayDeque<Sample> queue = samples.get(key);
        if (queue == null || queue.isEmpty()) return new Stats(0, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, 0, 0);
        List<BigDecimal> values = queue.stream().map(Sample::unitPrice).sorted().toList();
        BigDecimal median = median(values);
        List<BigDecimal> deviations = values.stream().map(v -> v.subtract(median).abs()).sorted().toList();
        BigDecimal mad = median(deviations);
        BigDecimal ema = queue.getFirst().unitPrice();
        for (Sample sample : queue) ema = ema.multiply(BigDecimal.valueOf(.82)).add(sample.unitPrice().multiply(BigDecimal.valueOf(.18)));
        int split = Math.max(1, values.size() / 3);
        List<Sample> chronological = new ArrayList<>(queue);
        BigDecimal old = chronological.subList(0, split).stream().map(Sample::unitPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(split), 4, RoundingMode.HALF_UP);
        BigDecimal recent = chronological.subList(chronological.size() - split, chronological.size()).stream().map(Sample::unitPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add).divide(BigDecimal.valueOf(split), 4, RoundingMode.HALF_UP);
        double trend = old.signum() == 0 ? 0 : recent.subtract(old).divide(old, 6, RoundingMode.HALF_UP).doubleValue();
        double dispersion = median.signum() == 0 ? 1 : mad.divide(median, 6, RoundingMode.HALF_UP).doubleValue();
        double confidence = Math.min(1, queue.size() / 32.0) * Math.max(0, 1 - Math.min(.8, dispersion * 3));
        return new Stats(queue.size(), median, mad, ema, trend, confidence);
    }

    public synchronized List<Map.Entry<String, Stats>> strongest() {
        return samples.keySet().stream().map(k -> Map.entry(k, stats(k)))
                .sorted(Comparator.<Map.Entry<String,Stats>>comparingDouble(e -> e.getValue().confidence()).reversed())
                .limit(30).toList();
    }

    private static BigDecimal median(List<BigDecimal> values) {
        if (values.isEmpty()) return BigDecimal.ZERO;
        int n = values.size();
        return n % 2 == 1 ? values.get(n / 2)
                : values.get(n / 2 - 1).add(values.get(n / 2)).divide(BigDecimal.valueOf(2), 4, RoundingMode.HALF_UP);
    }

    private void persist(String key, int count, BigDecimal total, BigDecimal unit, String source, String fingerprint, long now) {
        JsonObject row = new JsonObject();
        row.addProperty("time", Instant.ofEpochMilli(now).toString()); row.addProperty("source", source);
        row.addProperty("item", key); row.addProperty("count", count); row.addProperty("total", total);
        row.addProperty("unit", unit); row.addProperty("fingerprint", fingerprint);
        String line = JSON.toJson(row) + System.lineSeparator();
        writer.execute(() -> {
            try {
                Path dir = FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("market");
                Files.createDirectories(dir);
                Files.writeString(dir.resolve("market-" + LocalDate.now() + ".jsonl"), line, StandardCharsets.UTF_8,
                        StandardOpenOption.CREATE, StandardOpenOption.APPEND);
            } catch (IOException ignored) { }
        });
    }

    private void loadRecent() {
        try {
            Path dir=FabricLoader.getInstance().getConfigDir().resolve("frost").resolve("market");
            if(!Files.isDirectory(dir))return;
            try(var paths=Files.list(dir)){
                List<Path> recent=paths.filter(p->p.getFileName().toString().startsWith("market-")&&p.getFileName().toString().endsWith(".jsonl"))
                        .sorted(Comparator.reverseOrder()).limit(7).sorted().toList();
                recent.forEach(path->{
                            try(var lines=Files.lines(path,StandardCharsets.UTF_8)){
                                lines.forEach(line->{try{
                                    JsonObject row=JSON.fromJson(line,JsonObject.class);
                                    String key=row.get("item").getAsString(),source=row.get("source").getAsString();
                                    int count=row.get("count").getAsInt();BigDecimal unit=row.get("unit").getAsBigDecimal();
                                    long time=Instant.parse(row.get("time").getAsString()).toEpochMilli();
                                    ArrayDeque<Sample> q=samples.computeIfAbsent(key,ignored->new ArrayDeque<>());
                                    q.addLast(new Sample(time,unit,count,source));while(q.size()>WINDOW)q.removeFirst();
                                }catch(RuntimeException ignored){}});
                            }catch(IOException ignored){}
                        });
            }
        } catch(IOException|RuntimeException ignored) { }
    }
}
