/*
 * Decompiled with CFR 0.152.
 */
package com.zenya.module.modules.donut;

import com.zenya.ZenyaClient;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.ChunkSection;
import net.minecraft.world.chunk.WorldChunk;

public final class ElytraFindEvidence {
    private static final ThreadPoolExecutor WRITER = new ThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, new ArrayBlockingQueue<Runnable>(2), r -> {
        Thread t = new Thread(r, "Frost-find-evidence");
        t.setDaemon(true);
        return t;
    });

    private ElytraFindEvidence() {
    }

    public static void capture(ClientWorld world, BlockPos at, Path directory, String scope, String found, String assessment) {
        ArrayList<Snapshot> snapshots = new ArrayList<Snapshot>();
        ArrayList<String> missing = new ArrayList<>();
        int cx = at.getX() >> 4;
        int cz = at.getZ() >> 4;
        for (int z = cz - 1; z <= cz + 1; ++z) {
            for (int x = cx - 1; x <= cx + 1; ++x) {
                WorldChunk chunk = world.getChunkManager().getWorldChunk(x, z, false);
                if (chunk == null) {
                    missing.add(x + "," + z);
                    continue;
                }
                ChunkSection[] copy = (ChunkSection[])Arrays.stream(chunk.getSectionArray()).map(ChunkSection::copy).toArray(ChunkSection[]::new);
                snapshots.add(new Snapshot(x, z, world.getBottomY(), copy));
            }
        }
        String name = "find-" + System.currentTimeMillis() + "-" + at.getX() + "-" + at.getZ() + ".zip";
        String metadata = "world=" + scope + "\nfind=" + found + "\nposition=" + at.toShortString() + "\nassessment=" + assessment + "\ncoverage=3x3 chunks centered on find; all client-visible states including air\nmissing=" + String.valueOf(missing) + "\nServer-hidden blocks are unknown. No inventory contents captured. This is an observation, not a confirmed training label.\n";
        WRITER.execute(() -> {
            Path temp = directory.resolve(name + ".tmp");
            Path output = directory.resolve(name);
            try {
                Files.createDirectories(directory, new FileAttribute[0]);
            }
            catch (IOException ex) {
                ZenyaClient.LOGGER.warn("Cannot create find report directory", (Throwable)ex);
                return;
            }
            try (ZipOutputStream zip = new ZipOutputStream(Files.newOutputStream(temp, new OpenOption[0]));){
                zip.putNextEntry(new ZipEntry("metadata.txt"));
                zip.write(metadata.getBytes(StandardCharsets.UTF_8));
                zip.closeEntry();
                for (Snapshot snapshot : snapshots) {
                    zip.putNextEntry(new ZipEntry("chunk-" + snapshot.x + "-" + snapshot.z + ".csv"));
                    BufferedWriter writer = new BufferedWriter(new OutputStreamWriter((OutputStream)zip, StandardCharsets.UTF_8));
                    writer.write("x,y,z,client_block_state\n");
                    for (int section = 0; section < snapshot.sections.length; ++section) {
                        for (int y = 0; y < 16; ++y) {
                            for (int z = 0; z < 16; ++z) {
                                for (int x = 0; x < 16; ++x) {
                                    String state = snapshot.sections[section].getBlockState(x, y, z).toString().replace("\"", "\"\"");
                                    writer.write(snapshot.x * 16 + x + "," + (snapshot.bottom + section * 16 + y) + "," + (snapshot.z * 16 + z) + ",\"" + state + "\"\n");
                                }
                            }
                        }
                    }
                    writer.flush();
                    zip.closeEntry();
                }
            }
            catch (Exception ex) {
                ZenyaClient.LOGGER.warn("Could not save Elytra Base Finder evidence", (Throwable)ex);
                return;
            }
            try {
                Files.move(temp, output, StandardCopyOption.REPLACE_EXISTING);
            }
            catch (IOException ex) {
                ZenyaClient.LOGGER.warn("Could not finalize find evidence", (Throwable)ex);
            }
        });
    }

    private record Snapshot(int x, int z, int bottom, ChunkSection[] sections) {
    }
}
