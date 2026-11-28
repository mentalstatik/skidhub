package com.zenya.utils.water;

import com.google.gson.*;
import java.nio.file.*;
import java.io.*;
import java.util.*;

/** Reports and explicit, seed/version/settings-scoped pristine-world references. */
public final class WaterReports {
    private static final Gson JSON=new GsonBuilder().setPrettyPrinting().serializeNulls().create();
    public record Config(long seed,String version,String generator,WaterAnalysis.Thresholds thresholds) {}
    public static Path referencePath(Path root,Config c,int x,int z) {
        return root.resolve(Long.toString(c.seed())).resolve(safe(c.version())).resolve(safe(c.generator())).resolve(x+"_"+z+".json");
    }
    private static String safe(String value) {return value.replaceAll("[^A-Za-z0-9._-]","_");}
    public static JsonObject report(Config c,WaterAnalysis.Snapshot s,WaterAnalysis.Prediction p,WaterAnalysis.Result r) {
        JsonObject root=new JsonObject();root.addProperty("seed",c.seed());root.addProperty("dimension","minecraft:overworld");
        root.addProperty("minecraft_version",c.version());root.addProperty("generator_settings",c.generator());
        JsonObject chunk=new JsonObject();chunk.addProperty("x",s.chunkX());chunk.addProperty("z",s.chunkZ());root.add("chunk",chunk);
        JsonObject observed=new JsonObject();observed.addProperty("water_blocks",s.water().size());
        observed.addProperty("source_blocks",s.water().stream().filter(WaterAnalysis.Water::source).count());
        observed.addProperty("flowing_blocks",s.water().stream().filter(WaterAnalysis.Water::flowing).count());
        observed.addProperty("waterlogged_blocks",s.water().stream().filter(WaterAnalysis.Water::waterlogged).count());
        observed.addProperty("bubble_column_blocks",s.water().stream().filter(w->w.blockId().equals("minecraft:bubble_column")).count());
        observed.addProperty("highest_water_y",s.water().stream().mapToInt(WaterAnalysis.Water::y).max().stream().boxed().findFirst().orElse(null));
        observed.addProperty("lowest_water_y",s.water().stream().mapToInt(WaterAnalysis.Water::y).min().stream().boxed().findFirst().orElse(null));
        observed.addProperty("bottom_y",s.bottom());observed.addProperty("height",s.height());
        JsonArray blocks=new JsonArray();
        for(var w:s.water()) {
            JsonObject b=new JsonObject();b.addProperty("x",w.x());b.addProperty("y",w.y());b.addProperty("z",w.z());
            b.addProperty("block_id",w.blockId());b.addProperty("source",w.source());b.addProperty("flowing",w.flowing());b.addProperty("waterlogged",w.waterlogged());
            b.addProperty("neighbours_known",w.neighboursKnown());b.addProperty("water_neighbours",w.waterNeighbours());b.addProperty("solid_neighbours",w.solidNeighbours());blocks.add(b);
        }
        observed.add("blocks",blocks);root.add("observed",observed);
        JsonObject prediction=new JsonObject();prediction.addProperty("expected_water",r.expectedWater());
        prediction.addProperty("biome_water_probability",r.biomeProbability());prediction.addProperty("surface_water_probability",r.surfaceProbability());
        prediction.addProperty("aquifer_likelihood",r.aquiferLikelihood());prediction.addProperty("sea_level",p.available()?p.seaLevel():null);
        prediction.addProperty("available",p.available());prediction.addProperty("complete",p.complete());prediction.addProperty("provider",p.provider());
        prediction.addProperty("limitation",p.reason());prediction.add("samples",JSON.toJsonTree(p.samples()));root.add("prediction",prediction);
        JsonObject analysis=new JsonObject();analysis.addProperty("anomaly_score",r.score());analysis.addProperty("classification",r.classification().name());
        analysis.addProperty("confidence",r.confidence());analysis.addProperty("confidence_calibrated",false);
        analysis.add("thresholds",JSON.toJsonTree(c.thresholds()));analysis.add("water_areas",JSON.toJsonTree(r.areas()));root.add("analysis",analysis);
        root.add("reasons",JSON.toJsonTree(r.reasons()));
        if(r.anomaly())root.addProperty("message",WaterAnalysis.ANOMALY_MESSAGE);
        return root;
    }
    public static void write(Path path,JsonObject data) throws IOException {
        Files.createDirectories(path.getParent());Path temp=Files.createTempFile(path.getParent(),"water-",".tmp");
        try {
            try(var writer=Files.newBufferedWriter(temp)){JSON.toJson(data,writer);}
            try {Files.move(temp,path,StandardCopyOption.ATOMIC_MOVE,StandardCopyOption.REPLACE_EXISTING);}
            catch(AtomicMoveNotSupportedException ex){Files.move(temp,path,StandardCopyOption.REPLACE_EXISTING);}
        } finally {Files.deleteIfExists(temp);}
    }
    public static void saveReference(Path path,Config c,WaterAnalysis.Snapshot s,WaterAnalysis.Prediction p) throws IOException {
        JsonObject ref=report(c,s,p,WaterAnalysis.analyse(s,p,c.thresholds()));
        ref.addProperty("reference_kind","user-supplied-pristine-world");
        ref.addProperty("reference_warning","User must verify this chunk is unmodified; the exporter cannot prove that.");
        write(path,ref);
    }
    public static WaterAnalysis.Prediction readReference(Path path,Config c,WaterAnalysis.Snapshot snapshot,WaterAnalysis.Prediction nativePrediction) throws IOException {
        if(!Files.isRegularFile(path))return nativePrediction;
        if(!nativePrediction.available())return nativePrediction;
        if(Files.size(path)>64L*1024*1024)throw new IOException("Reference exceeds 64 MiB limit");
        try(var reader=Files.newBufferedReader(path)) {
            JsonObject root=JsonParser.parseReader(reader).getAsJsonObject();
            if(!"user-supplied-pristine-world".equals(root.get("reference_kind").getAsString())
                    ||Long.parseLong(root.get("seed").getAsString())!=c.seed()
                    ||!root.get("minecraft_version").getAsString().equals(c.version())
                    ||!root.get("dimension").getAsString().equals("minecraft:overworld")
                    ||!root.get("generator_settings").getAsString().equals(c.generator()))throw new IOException("Reference metadata mismatch");
            JsonObject chunk=root.getAsJsonObject("chunk"),observed=root.getAsJsonObject("observed");
            if(chunk.get("x").getAsInt()!=snapshot.chunkX()||chunk.get("z").getAsInt()!=snapshot.chunkZ()
                    ||observed.get("bottom_y").getAsInt()!=snapshot.bottom()||observed.get("height").getAsInt()!=snapshot.height())
                throw new IOException("Reference coordinate/height mismatch");
            BitSet water=new BitSet(snapshot.height()*256);
            for(var element:observed.getAsJsonArray("blocks")) {
                var b=element.getAsJsonObject();int x=b.get("x").getAsInt(),y=b.get("y").getAsInt(),z=b.get("z").getAsInt();
                if(Math.floorDiv(x,16)!=snapshot.chunkX()||Math.floorDiv(z,16)!=snapshot.chunkZ()||y<snapshot.bottom()||y>=snapshot.bottom()+snapshot.height())
                    throw new IOException("Reference block is outside chunk bounds");
                water.set(WaterAnalysis.index(Math.floorMod(x,16),y-snapshot.bottom(),Math.floorMod(z,16)));
            }
            if(water.cardinality()!=observed.get("water_blocks").getAsInt())throw new IOException("Reference block count mismatch");
            return new WaterAnalysis.Prediction(true,true,"pristine-world-reference",
                    "Complete water occupancy from a user-supplied local reference; confidence depends on matching seed, generation settings and an unmodified reference world. Structure attribution is not available.",
                    snapshot.bottom(),snapshot.height(),nativePrediction.seaLevel(),water,new BitSet(),nativePrediction.terrain(),nativePrediction.biomes(),nativePrediction.samples());
        }catch(RuntimeException ex){throw new IOException("Invalid water reference: "+ex.getMessage(),ex);}
    }
}


