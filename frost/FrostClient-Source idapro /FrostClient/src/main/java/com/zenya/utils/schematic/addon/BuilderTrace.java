package com.zenya.utils.schematic.addon;

import net.minecraft.client.MinecraftClient;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Instant;
import java.util.concurrent.*;

/** Low-overhead, session-scoped physical builder trace for real-world diagnosis. */
public final class BuilderTrace {
    private static final MinecraftClient MC=MinecraftClient.getInstance();
    private static final ExecutorService IO=Executors.newSingleThreadExecutor(r->{
        Thread t=new Thread(r,"frost-builder-trace");t.setDaemon(true);return t;
    });
    private static volatile Path file;
    private static String last="";
    private BuilderTrace(){}
    public static void start(String schematic,String origin){
        file=MC.runDirectory.toPath().resolve("logs/frost-builder-trace.log");last="";
        String header="Frost Auto Builder trace\nstarted="+Instant.now()+"\nschematic="+clean(schematic)+"\norigin="+clean(origin)+"\n";
        write(header,true);
    }
    public static void event(String kind,String message){write(System.currentTimeMillis()+"\t"+clean(kind)+"\t"+clean(message)+"\n",false);}
    public static void snapshot(String value){
        value=clean(value);if(value.equals(last))return;last=value;
        write(System.currentTimeMillis()+"\tTICK\t"+value+"\n",false);
    }
    private static String clean(String value){return value==null?"":value.replace('\n',' ').replace('\r',' ').replace('\t',' ');}
    private static void write(String text,boolean truncate){
        Path target=file;if(target==null)return;
        IO.execute(()->{try{Files.createDirectories(target.getParent());
            if(truncate)Files.writeString(target,text,StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.TRUNCATE_EXISTING);
            else Files.writeString(target,text,StandardCharsets.UTF_8,StandardOpenOption.CREATE,StandardOpenOption.APPEND);
        }catch(Exception ignored){}});
    }
}
