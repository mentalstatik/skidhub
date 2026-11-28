package com.zenya.utils.market;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.math.BigDecimal;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/** Optional Donut API history feed. The key is used only in the request header and is never logged. */
public final class DonutApiMarketClient {
    private final HttpClient http=HttpClient.newBuilder().connectTimeout(Duration.ofSeconds(8)).build();
    private final AtomicBoolean busy=new AtomicBoolean();
    private int page=1;
    public boolean busy(){return busy.get();}

    public void poll(String key, Consumer<String> status){
        if(key==null||key.isBlank()||!busy.compareAndSet(false,true))return;
        int requested=page; page=page>=10?1:page+1;
        HttpRequest request=HttpRequest.newBuilder(URI.create("https://api.donutsmp.net/v1/auction/transactions/"+requested))
                .timeout(Duration.ofSeconds(12)).header("Authorization","Bearer "+key.trim()).GET().build();
        http.sendAsync(request,HttpResponse.BodyHandlers.ofString()).thenAccept(response->{
            if(response.statusCode()/100!=2){status.accept("API returned "+response.statusCode());return;}
            int rows=ingest(response.body(),"api-transaction");status.accept("API page "+requested+" · "+rows+" sales learned");
        }).exceptionally(error->{status.accept("API unavailable · using in-game data");return null;}).whenComplete((a,b)->busy.set(false));
    }

    private static int ingest(String body,String source){
        try{
            JsonElement root=JsonParser.parseString(body);JsonArray rows=findArray(root);
            if(rows==null)return 0;int accepted=0;
            for(JsonElement element:rows){if(!element.isJsonObject())continue;JsonObject row=element.getAsJsonObject();
                JsonObject item=object(row,"item");if(item==null)item=row;
                String id=string(item,"id",string(row,"item_id",""));
                int count=number(item,"count",number(row,"count",1)).intValue();
                BigDecimal price=decimal(row,"price",decimal(row,"amount",BigDecimal.ZERO));
                String saleId=string(row,"id",string(row,"unixMillisDateSold",Integer.toHexString(row.hashCode())));
                if(!id.isBlank()&&price.signum()>0&&MarketLedger.INSTANCE.record(id,count,price,source,saleId))accepted++;
            }return accepted;
        }catch(RuntimeException ignored){return 0;}
    }
    private static JsonArray findArray(JsonElement e){
        if(e==null)return null;if(e.isJsonArray())return e.getAsJsonArray();if(!e.isJsonObject())return null;
        JsonObject o=e.getAsJsonObject();for(String k:new String[]{"result","transactions","data","items"})if(o.has(k)){JsonArray a=findArray(o.get(k));if(a!=null)return a;}return null;
    }
    private static JsonObject object(JsonObject o,String k){return o.has(k)&&o.get(k).isJsonObject()?o.getAsJsonObject(k):null;}
    private static String string(JsonObject o,String k,String fallback){try{return o.has(k)?o.get(k).getAsString():fallback;}catch(Exception ignored){return fallback;}}
    private static Number number(JsonObject o,String k,Number fallback){try{return o.has(k)?o.get(k).getAsNumber():fallback;}catch(Exception ignored){return fallback;}}
    private static BigDecimal decimal(JsonObject o,String k,BigDecimal fallback){try{return o.has(k)?o.get(k).getAsBigDecimal():fallback;}catch(Exception ignored){return fallback;}}
}
